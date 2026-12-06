package org.helex.forge.gen;

import com.squareup.javapoet.AnnotationSpec;
import com.squareup.javapoet.ClassName;
import com.squareup.javapoet.FieldSpec;
import com.squareup.javapoet.JavaFile;
import com.squareup.javapoet.TypeName;
import com.squareup.javapoet.TypeSpec;
import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import javax.lang.model.element.Modifier;
import tools.jackson.databind.JsonNode;

/**
 * Emits a Lombok POJO for one FHIR Extension StructureDefinition.
 *
 * <p>Handles two shapes produced by FHIR IGs:
 *
 * <ul>
 *   <li><b>Simple</b> — {@code Extension.value[x]} is typed directly. Emitted class carries a
 *       single {@code private T value;} field.
 *   <li><b>Complex</b> — {@code Extension.extension} is sliced into named sub-extensions, each
 *       carrying its own {@code value[x]}. Emitted class has one inner static class per slice
 *       and a top-level field per slice referencing the inner class.
 * </ul>
 *
 * <p>All emitted classes extend {@link org.helex.forge.extension.ExtensionModel} and carry
 * {@code @TypeForged(url = ...)}. Sibling to {@link JavaEmitter} (which handles resource SDs);
 * the two emitters share {@link FhirTypeMap} for primitive / datatype resolution.
 */
final class ExtensionEmitter {

    private static final String DATATYPE_PKG = "org.helex.forge.datatype";
    private static final String EXTENSION_MODEL_PKG = "org.helex.forge.extension";
    private static final String VALIDATION_PKG = "org.helex.forge.validation";
    private static final String GENERATED_PKG_ANNOTATION = "javax.annotation.processing";

    private final Path outputRoot;
    private final String targetPackage;

    ExtensionEmitter(Path outputRoot, String targetPackage) {
        this.outputRoot = outputRoot;
        this.targetPackage = targetPackage;
    }

    /**
     * Emit a Java source file for {@code sd}. Returns {@code true} on write, {@code false} if the
     * target file already exists and is hand-written, or if the SD is not an Extension.
     */
    Result emit(SdDocument sd, JsonNode rawNode) throws IOException {
        if (!"Extension".equals(sd.type())) {
            return Result.skipped(sd.name(), "not an Extension");
        }
        ExtensionSpec spec = ExtensionSpec.parse(sd, rawNode);
        if (spec == null) {
            return Result.skipped(sd.name(), "no value[x] slots");
        }

        String className = pascalCase(spec.name) + "Extension";
        Path targetFile = outputRoot.resolve(targetPackage.replace('.', '/')).resolve(className + ".java");

        if (JavaEmitter.isHandWrittenPath(targetFile)) {
            return Result.preserved(className);
        }

        TypeSpec.Builder cls = TypeSpec.classBuilder(className)
                .addModifiers(Modifier.PUBLIC)
                .superclass(ClassName.get(EXTENSION_MODEL_PKG, "ExtensionModel"))
                .addAnnotation(lombokGetter())
                .addAnnotation(lombokSetter())
                .addAnnotation(lombokChainAccessors())
                .addAnnotation(generatedMarker())
                .addAnnotation(typeForged(spec.url))
                .addJavadoc("$L\n\n<p>Canonical URL: {@code $L}.\n", escapeJavadoc(spec.description), spec.url);

        if (spec.simpleValueType != null) {
            TypeName valueType = FhirTypeMap.resolve(spec.simpleValueType);
            if (valueType == null) {
                return Result.skipped(spec.name, "unknown value[x] type: " + spec.simpleValueType);
            }
            cls.addField(FieldSpec.builder(valueType, "value", Modifier.PRIVATE)
                    .addJavadoc("FHIR {@code value$L}.\n", capitalise(spec.simpleValueType))
                    .build());
        } else {
            for (SubSlice sub : spec.subs) {
                TypeName valueType = FhirTypeMap.resolve(sub.valueType);
                if (valueType == null) {
                    continue;
                }
                ClassName innerType = ClassName.get(targetPackage, className, sub.innerClassName);
                cls.addField(FieldSpec.builder(innerType, sub.fieldName, Modifier.PRIVATE)
                        .addJavadoc(
                                "{@code extension[$L]} ($L..$L) — value[x] = {@code $L}.\n",
                                sub.rawSliceName,
                                sub.min,
                                sub.max,
                                sub.valueType)
                        .build());
                cls.addType(TypeSpec.classBuilder(sub.innerClassName)
                        .addModifiers(Modifier.PUBLIC, Modifier.STATIC)
                        .superclass(ClassName.get(EXTENSION_MODEL_PKG, "ExtensionModel"))
                        .addAnnotation(lombokGetter())
                        .addAnnotation(lombokSetter())
                        .addAnnotation(lombokChainAccessors())
                        .addJavadoc("{@code extension[$L].value[x]} ({@code $L}).\n", sub.rawSliceName, sub.valueType)
                        .addField(FieldSpec.builder(valueType, "value", Modifier.PRIVATE)
                                .build())
                        .build());
            }
        }

        JavaFile file = JavaFile.builder(targetPackage, cls.build())
                .indent("    ")
                .skipJavaLangImports(true)
                .build();
        file.writeTo(outputRoot);
        return Result.written(className, spec.url);
    }

    // -----------------------------------------------------------------------------------------

    private static AnnotationSpec lombokGetter() {
        return AnnotationSpec.builder(ClassName.get("lombok", "Getter")).build();
    }

    private static AnnotationSpec lombokSetter() {
        return AnnotationSpec.builder(ClassName.get("lombok", "Setter")).build();
    }

    private static AnnotationSpec lombokChainAccessors() {
        return AnnotationSpec.builder(ClassName.get("lombok.experimental", "Accessors"))
                .addMember("chain", "$L", "true")
                .build();
    }

    private static AnnotationSpec generatedMarker() {
        return AnnotationSpec.builder(ClassName.get(GENERATED_PKG_ANNOTATION, "Generated"))
                .addMember("value", "$S", "forge-gen")
                .build();
    }

    private static AnnotationSpec typeForged(String url) {
        AnnotationSpec.Builder b = AnnotationSpec.builder(ClassName.get(VALIDATION_PKG, "TypeForged"));
        if (url != null && !url.isEmpty()) {
            b.addMember("url", "$S", url);
        }
        return b.build();
    }

    static String pascalCase(String id) {
        StringBuilder sb = new StringBuilder();
        boolean upper = true;
        for (int i = 0; i < id.length(); i++) {
            char c = id.charAt(i);
            if (c == '-' || c == '_' || c == ' ') {
                upper = true;
                continue;
            }
            if (upper) {
                sb.append(Character.toUpperCase(c));
                upper = false;
            } else {
                sb.append(c);
            }
        }
        String name = sb.toString();
        if (!name.isEmpty() && Character.isDigit(name.charAt(0))) {
            name = "X" + name;
        }
        return name;
    }

    static String camelCase(String raw) {
        // Strip [x] → X, split on non-identifier chars, camelCase.
        String pre = raw.replace("[x]", "X");
        StringBuilder sb = new StringBuilder();
        boolean upper = false;
        boolean first = true;
        for (int i = 0; i < pre.length(); i++) {
            char c = pre.charAt(i);
            if (!Character.isJavaIdentifierPart(c)) {
                upper = true;
                continue;
            }
            if (first) {
                sb.append(Character.toLowerCase(c));
                first = false;
                continue;
            }
            if (upper) {
                sb.append(Character.toUpperCase(c));
                upper = false;
            } else {
                sb.append(c);
            }
        }
        String out = sb.toString();
        if (!out.isEmpty() && Character.isDigit(out.charAt(0))) {
            out = "x" + out;
        }
        if (JAVA_KEYWORDS.contains(out)) {
            out = out + "_";
        }
        // ExtensionModel.getUrl() is a String — a covariant inner-class return would break
        // compilation. Rename to avoid collision.
        if ("url".equals(out)) {
            out = "urlSub";
        }
        return out;
    }

    private static String capitalise(String s) {
        if (s == null || s.isEmpty()) return s;
        return Character.toUpperCase(s.charAt(0)) + s.substring(1);
    }

    private static String escapeJavadoc(String s) {
        if (s == null) return "Generated extension.";
        String out = s.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("*/", "* /")
                .replaceAll("\\s+", " ")
                .trim();
        if (out.isEmpty()) return "Generated extension.";
        return out.length() > 500 ? out.substring(0, 500) : out;
    }

    private static final Set<String> JAVA_KEYWORDS = Set.of(
            "abstract",
            "assert",
            "boolean",
            "break",
            "byte",
            "case",
            "catch",
            "char",
            "class",
            "const",
            "continue",
            "default",
            "do",
            "double",
            "else",
            "enum",
            "extends",
            "final",
            "finally",
            "float",
            "for",
            "goto",
            "if",
            "implements",
            "import",
            "instanceof",
            "int",
            "interface",
            "long",
            "native",
            "new",
            "package",
            "private",
            "protected",
            "public",
            "return",
            "short",
            "static",
            "strictfp",
            "super",
            "switch",
            "synchronized",
            "this",
            "throw",
            "throws",
            "transient",
            "try",
            "void",
            "volatile",
            "while",
            "record",
            "yield",
            "sealed",
            "permits");

    // -----------------------------------------------------------------------------------------

    record ExtensionSpec(String name, String url, String description, String simpleValueType, List<SubSlice> subs) {

        static ExtensionSpec parse(SdDocument sd, JsonNode node) {
            if (!"Extension".equals(sd.type())) {
                return null;
            }
            String id = textOr(node, "id", sd.name());
            String url = sd.url();
            String description = textOr(node, "description", textOr(node, "title", id));

            JsonNode differential = node.path("differential").path("element");
            JsonNode snapshot = node.path("snapshot").path("element");
            JsonNode elements = differential.isArray() && differential.size() > 0 ? differential : snapshot;

            List<SubSlice> subs = new ArrayList<>();
            String topValueType = null;
            Set<String> usedFieldNames = new LinkedHashSet<>();
            SubSlice current = null;

            if (elements.isArray()) {
                for (JsonNode el : elements) {
                    String path = el.path("path").asString("");
                    if ("Extension.value[x]".equals(path)) {
                        JsonNode types = el.path("type");
                        if (types.isArray() && types.size() > 0) {
                            topValueType = types.get(0).path("code").asString(null);
                        }
                    } else if ("Extension.extension".equals(path) && el.has("sliceName")) {
                        String sliceName = el.path("sliceName").asString();
                        String fieldName = camelCase(sliceName);
                        String unique = fieldName;
                        int attempt = 2;
                        while (unique.isEmpty() || usedFieldNames.contains(unique)) {
                            if (unique.isEmpty()) unique = "sub" + attempt;
                            else unique = fieldName + "_" + attempt;
                            attempt++;
                        }
                        usedFieldNames.add(unique);
                        String innerName = capitalise(unique);
                        current = new SubSlice(
                                sliceName,
                                unique,
                                innerName,
                                null,
                                el.path("min").asInt(0),
                                el.path("max").asString("1"),
                                textOr(el, "short", textOr(el, "definition", "")));
                        subs.add(current);
                    } else if ("Extension.extension.value[x]".equals(path) && current != null) {
                        JsonNode types = el.path("type");
                        if (types.isArray() && types.size() > 0) {
                            SubSlice updated = current.withValueType(
                                    types.get(0).path("code").asString(null));
                            subs.set(subs.size() - 1, updated);
                            current = updated;
                        }
                    }
                }
            }

            // Prune slices whose value type never got assigned (the differential was incomplete).
            subs.removeIf(s -> s.valueType == null);

            if (!subs.isEmpty()) {
                return new ExtensionSpec(id, url, description, null, subs);
            }
            if (topValueType != null) {
                return new ExtensionSpec(id, url, description, topValueType, List.of());
            }
            return null;
        }

        private static String textOr(JsonNode node, String field, String fallback) {
            JsonNode v = node.path(field);
            return v.isString() ? v.asString() : fallback;
        }
    }

    record SubSlice(
            String rawSliceName,
            String fieldName,
            String innerClassName,
            String valueType,
            int min,
            String max,
            String shortDoc) {

        SubSlice withValueType(String vt) {
            return new SubSlice(rawSliceName, fieldName, innerClassName, vt, min, max, shortDoc);
        }
    }

    /** Outcome of a single emit call — consumed by {@link ForgeGenerator} for reporting. */
    record Result(Kind kind, String className, String url, String reason) {
        enum Kind {
            WRITTEN,
            PRESERVED,
            SKIPPED
        }

        static Result written(String name, String url) {
            return new Result(Kind.WRITTEN, name, url, null);
        }

        static Result preserved(String name) {
            return new Result(Kind.PRESERVED, name, null, null);
        }

        static Result skipped(String name, String reason) {
            return new Result(Kind.SKIPPED, name, null, reason);
        }
    }
}
