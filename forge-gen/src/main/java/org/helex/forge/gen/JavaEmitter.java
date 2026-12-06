package org.helex.forge.gen;

import com.squareup.javapoet.AnnotationSpec;
import com.squareup.javapoet.ClassName;
import com.squareup.javapoet.FieldSpec;
import com.squareup.javapoet.JavaFile;
import com.squareup.javapoet.ParameterizedTypeName;
import com.squareup.javapoet.TypeName;
import com.squareup.javapoet.TypeSpec;
import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.lang.model.element.Modifier;

/**
 * Emits a Lombok POJO for one StructureDefinition.
 *
 * <p>Conventions:
 *
 * <ul>
 *   <li>Package: {@code org.helex.forge.datatype} for complex types,
 *       {@code org.helex.forge.resource} for resources.
 *   <li>Base class: {@code Element} for complex types, {@code DomainResource} for resources.
 *   <li>Annotations: {@code @Getter}, {@code @Setter}, {@code @Accessors(chain = true)},
 *       {@code @Generated("forge-gen")}, {@code @TypeForged(url = ...)}.
 *   <li>A {@code BackboneElement} element carrying sub-elements: a nested
 *       {@code public static class} extending {@code BackboneElement}, to any depth.
 * </ul>
 *
 * <p>A nested class carries the three Lombok annotations and no {@code @Generated} or
 * {@code @TypeForged} of its own — matching {@code forge-model-gen}'s {@code PojoWriter}, whose
 * committed wearable output is the regression test for that shape. Neither is load-bearing for a
 * nested type: {@code @Generated} is read off the file header, and {@code AnvilBeanProcessor} (commons-anvil)
 * routes a field to a JSONB column when its type is assignable to {@code Element}, which every
 * {@code BackboneElement} subclass is, so the JSONB mapping needs no annotation. {@code
 * ForgeUrls} registers whole resources by canonical URL and a backbone has none.
 *
 * <p>The emitter refuses to overwrite hand-written classes. The detection looks specifically
 * for the literal annotation {@code @Generated("forge-gen")} in the first 16 KB of the file —
 * a substring match on {@code "forge-gen"} alone is unsafe because Javadoc comments on
 * hand-written classes sometimes mention the tool by name. Only files that carry the actual
 * generator marker annotation are considered regeneratable.
 */
final class JavaEmitter {

    private static final String DATATYPE_PKG = "org.helex.forge.datatype";
    private static final String RESOURCE_PKG = "org.helex.forge.resource";
    private static final String VALIDATION_PKG = "org.helex.forge.validation";

    private final Path outputRoot;

    JavaEmitter(Path outputRoot) {
        this.outputRoot = outputRoot;
    }

    /**
     * The elements of {@code sd} a class generated from it will not hold, each with the reason:
     * those the walk made no field of ({@link SdDocument#leftOut()}) and those whose type Forge has
     * no class for. What a round trip through the class would lose, known before one is made.
     */
    static List<String> leftOut(SdDocument sd, Set<String> knowableTypes) {
        List<String> out = new java.util.ArrayList<>(sd.leftOut());
        Root root = new Root(ClassName.get(RESOURCE_PKG, sd.name()), sd.name(), sd.elements());
        unmodelled(root, sd.name(), sd.elements(), knowableTypes, out);
        return out;
    }

    private static void unmodelled(
            Root root, String path, List<SdElement> fields, Set<String> knowable, List<String> out) {
        for (SdElement element : fields) {
            String at = path + "." + element.fieldName();
            if (element.isGroup()) {
                unmodelled(root, at, element.children(), knowable, out);
            } else if (buildField(root, path, element, knowable) == null) {
                out.add(at
                        + (element.fhirType().startsWith("#")
                                ? ": defined by reference to " + element.fhirType() + ", which has no class"
                                : ": Forge has no class for " + element.fhirType()));
            }
        }
    }

    /**
     * The class being emitted and its elements: what an element defined by reference to another
     * ({@code #Questionnaire.item}) is looked up in.
     *
     * @param base for a release class that extends its base and adds to it, the base's class
     * @param shared the elements that base has
     */
    private record Root(
            ClassName type,
            String name,
            List<SdElement> elements,
            ClassName base,
            List<SdElement> shared,
            String release) {

        Root(ClassName type, String name, List<SdElement> elements) {
            this(type, name, elements, null, List.of(), null);
        }

        Root(ClassName type, String name, List<SdElement> elements, String release) {
            this(type, name, elements, null, List.of(), release);
        }

        /** The nested class emitted for the backbone element at {@code reference}, or {@code null}. */
        ClassName referenced(String reference) {
            String path = reference.substring(1);
            if (!path.startsWith(name + ".")) {
                return null;
            }
            String[] segments = path.substring(name.length() + 1).split("\\.");
            // A release class that only adds to its base declares the classes of what it adds; the
            // class of an element the base has is the base's.
            boolean inBase = base != null
                    && shared.stream()
                            .anyMatch(e -> e.isGroup() && e.fieldName().equals(segments[0]));
            ClassName found = inBase ? base : type;
            List<SdElement> level = inBase ? shared : elements;
            for (String segment : segments) {
                SdElement group = level.stream()
                        .filter(e -> e.isGroup() && e.fieldName().equals(segment))
                        .findFirst()
                        .orElse(null);
                if (group == null) {
                    return null;
                }
                found = found.nestedClass(group.nestedName());
                level = group.children();
            }
            return found;
        }
    }

    /**
     * Emit Java source for {@code sd}. Returns {@code true} if a file was written, {@code false}
     * if the target file already exists as hand-written code and was preserved.
     *
     * @param sd the parsed StructureDefinition to emit
     * @param knowableTypes the set of simple class names (both datatype and resource) that are
     *     guaranteed to exist in {@code forge-core} after the full generation run. Fields whose
     *     type resolves to a class outside this set are silently dropped — this is what keeps the
     *     generator from emitting imports for unmodelled abstract types like {@code
     *     BackboneElement} (when it is not hand-written) or {@code DataType}.
     */
    boolean emit(SdDocument sd, Set<String> knowableTypes) throws IOException {
        return emit(sd, knowableTypes, Map.of());
    }

    /**
     * As {@link #emit(SdDocument, Set)} for a type every release of which is known: the class of the
     * type is abstract and holds what all of them share, and nests one class per release, named after
     * it ({@code Observation.R4}, {@code .R5}, {@code .R6}), extending it and holding the rest of that
     * release. See {@link ReleaseSplit} for what is shared, and {@link #releaseClass} for a release's
     * class.
     *
     * <p>With no further release the type has one release, which shares everything with itself: the
     * class still is abstract and still nests the class of its release.
     *
     * @param releases the type's StructureDefinition in each further release, by the nested class's
     *     name ({@code R4}); a release that has no such type is simply not in the map
     */
    boolean emit(SdDocument sd, Set<String> knowableTypes, Map<String, SdDocument> releases) throws IOException {
        if (sd.name() == null || sd.name().isEmpty()) {
            return false;
        }

        String packageName = sd.isResource() ? RESOURCE_PKG : DATATYPE_PKG;
        ClassName self = ClassName.get(packageName, sd.name());

        Path targetFile = outputRoot.resolve(packageName.replace('.', '/')).resolve(sd.name() + ".java");
        if (isHandWritten(targetFile)) {
            return false;
        }

        // Every release of the type, the one --input is of first: its order is the base's.
        Map<String, SdDocument> all = new java.util.LinkedHashMap<>();
        all.put(releaseNameOr(sd, "R5"), sd);
        new java.util.TreeMap<>(releases).forEach(all::putIfAbsent);
        Map<String, List<SdElement>> elements = new java.util.LinkedHashMap<>();
        all.forEach((release, doc) -> elements.put(release, doc.elements()));
        ReleaseSplit.Level top = new ReleaseSplit(sd.name(), elements, RELEASE_DATATYPES).top();

        TypeSpec.Builder cls = TypeSpec.classBuilder(self)
                .addModifiers(Modifier.PUBLIC, Modifier.ABSTRACT)
                .superclass(baseClass(sd))
                .addAnnotation(lombokGetter())
                .addAnnotation(lombokSetter())
                .addAnnotation(lombokChainAccessors())
                .addAnnotation(generatedMarker())
                .addAnnotation(typeForged(sd.url()));

        Root baseRoot = new Root(self, sd.name(), sd.elements(), null, top.common(), null);
        addShared(baseRoot, cls, self, sd.name(), sd.elements(), top, knowableTypes);
        for (Map.Entry<String, SdDocument> release : new java.util.TreeMap<>(all).entrySet()) {
            cls.addType(releaseClass(self, baseRoot, top, release.getKey(), release.getValue(), knowableTypes));
        }

        JavaFile file = JavaFile.builder(packageName, cls.build())
                .indent("    ")
                .skipJavaLangImports(true)
                .build();

        file.writeTo(outputRoot);
        return true;
    }

    /**
     * Declare on the abstract class (or an abstract backbone class) what its releases share at this
     * level: the common elements as fields; for a backbone shared in part, an abstract class nested
     * here holding what is shared in it, and an abstract getter; for an element defined by reference
     * to one shared in part, an abstract getter of that class.
     */
    private static void addShared(
            Root root,
            TypeSpec.Builder owner,
            ClassName ownerType,
            String path,
            List<SdElement> order,
            ReleaseSplit.Level level,
            Set<String> knowable) {
        addFields(root, owner, ownerType, path, level.common(), knowable);
        for (SdElement element : order) {
            ReleaseSplit.Level inner = level.partly().get(element.fieldName());
            if (inner != null) {
                ClassName nestedType = ownerType.nestedClass(element.nestedName());
                TypeSpec.Builder nested = TypeSpec.classBuilder(element.nestedName())
                        .addModifiers(Modifier.PUBLIC, Modifier.STATIC, Modifier.ABSTRACT)
                        .superclass(ClassName.get(DATATYPE_PKG, "BackboneElement"))
                        .addAnnotation(lombokGetter())
                        .addAnnotation(lombokSetter())
                        .addAnnotation(lombokChainAccessors());
                addShared(
                        root,
                        nested,
                        nestedType,
                        path + "." + element.fieldName(),
                        element.children(),
                        inner,
                        knowable);
                owner.addType(nested.build());
                owner.addMethod(abstractGetter(element, nestedType));
            }
            SdElement reference = level.partlyReferences().get(element.fieldName());
            if (reference != null) {
                ClassName target = abstractClassOf(root, reference.fhirType());
                if (target != null) {
                    owner.addMethod(abstractGetter(element, target));
                }
            }
        }
    }

    /** {@code public abstract List<? extends ReferenceRange> getReferenceRange();} */
    private static com.squareup.javapoet.MethodSpec abstractGetter(SdElement element, ClassName type) {
        TypeName returns = element.list()
                ? ParameterizedTypeName.get(
                        ClassName.get(List.class), com.squareup.javapoet.WildcardTypeName.subtypeOf(type))
                : type;
        return com.squareup.javapoet.MethodSpec.methodBuilder("get" + capitalize(element.javaName()))
                .addModifiers(Modifier.PUBLIC, Modifier.ABSTRACT)
                .returns(returns)
                .build();
    }

    /** The abstract class the base declares for the backbone at {@code reference}. */
    private static ClassName abstractClassOf(Root root, String reference) {
        String path = reference.substring(1);
        if (!path.startsWith(root.name() + ".")) {
            return null;
        }
        ClassName found = root.type();
        List<SdElement> level = root.elements();
        for (String segment : path.substring(root.name().length() + 1).split("\\.")) {
            SdElement group = level.stream()
                    .filter(e -> e.isGroup() && e.fieldName().equals(segment))
                    .findFirst()
                    .orElse(null);
            if (group == null) {
                return null;
            }
            found = found.nestedClass(group.nestedName());
            level = group.children();
        }
        return found;
    }

    private static String capitalize(String name) {
        return name.isEmpty() ? name : Character.toUpperCase(name.charAt(0)) + name.substring(1);
    }

    /**
     * The hand-written datatypes with a class of their own for a release, nested in the datatype and
     * named after the release ({@code Dosage.R4}): those whose shape there cannot be held by the one
     * class the releases otherwise share. A field of a release class with that type is of that class,
     * and an element of that type is another type in that release ({@link ReleaseSplit}).
     */
    static final Map<String, Set<String>> RELEASE_DATATYPES =
            Map.of("R4", Set.of("Dosage", "RelatedArtifact", "SampledData"), "R6", Set.of("Dosage"));

    /** {@code R4} for a definition of FHIR 4.0.x, {@code R4B} for 4.3, {@code R5}, {@code R6}; else {@code ""}. */
    static String releaseName(SdDocument sd) {
        String version = sd.fhirVersion() == null ? "" : sd.fhirVersion();
        if (version.startsWith("4.0")) {
            return "R4";
        }
        if (version.startsWith("4.3")) {
            return "R4B";
        }
        return version.isEmpty() ? "" : "R" + version.charAt(0);
    }

    private static String releaseNameOr(SdDocument sd, String otherwise) {
        String name = releaseName(sd);
        return name.isEmpty() ? otherwise : name;
    }

    /**
     * The class of one type in one FHIR release, nested in the abstract class of the type and named
     * after the release: {@code Observation.R6 extends Observation}. It declares every element of the
     * release the base does not: those the base shares in part as a class of its own extending the
     * base's ({@code R6.ReferenceRange extends Observation.ReferenceRange}), the rest as the release
     * defines them. {@code @ElementOrder} names the release's elements in its order, since the
     * declarations are split between two classes.
     *
     * <p>It carries the Lombok trio and a {@code @TypeForged} that names the release, and no {@code
     * @Generated}: that marks the file.
     */
    private static TypeSpec releaseClass(
            ClassName outer,
            Root baseRoot,
            ReleaseSplit.Level top,
            String name,
            SdDocument release,
            Set<String> knowable) {
        ClassName self = outer.nestedClass(name);
        AnnotationSpec.Builder forged = AnnotationSpec.builder(ClassName.get(VALIDATION_PKG, "TypeForged"));
        if (release.url() != null && !release.url().isEmpty()) {
            forged.addMember("url", "$S", release.url());
        }
        if (release.fhirVersion() != null && !release.fhirVersion().isEmpty()) {
            forged.addMember("fhirVersion", "$S", release.fhirVersion());
        }
        TypeSpec.Builder cls = TypeSpec.classBuilder(name)
                .addModifiers(Modifier.PUBLIC, Modifier.STATIC)
                .superclass(outer)
                .addAnnotation(lombokGetter())
                .addAnnotation(lombokSetter())
                .addAnnotation(lombokChainAccessors())
                .addAnnotation(forged.build());
        Root root = new Root(self, release.name(), release.elements(), outer, top.common(), name);
        cls.addAnnotation(elementOrder(root, release.name(), release.elements(), knowable));
        addOwn(root, baseRoot, cls, self, outer, release.name(), release.elements(), top, knowable);
        covariantSetters(baseRoot, cls, self, outer, release.name(), top.common(), knowable);
        return cls.build();
    }

    /**
     * Declare on a release's class (or one of its backbone classes) the elements of {@code fields}
     * the base does not declare at this level.
     */
    private static void addOwn(
            Root root,
            Root baseRoot,
            TypeSpec.Builder owner,
            ClassName ownerType,
            ClassName baseType,
            String path,
            List<SdElement> fields,
            ReleaseSplit.Level level,
            Set<String> knowable) {
        List<SdElement> own = new java.util.ArrayList<>();
        for (SdElement element : fields) {
            if (level.common().stream().anyMatch(e -> e.fieldName().equals(element.fieldName()))) {
                continue;
            }
            ReleaseSplit.Level inner = level.partly().get(element.fieldName());
            if (inner == null) {
                own.add(element);
                continue;
            }
            // Flush what comes before, so the fields keep the release's order.
            addFields(root, owner, ownerType, path, own, knowable);
            own.clear();
            ClassName nestedType = ownerType.nestedClass(element.nestedName());
            ClassName sharedType = baseType.nestedClass(level.nestedName(element.fieldName()));
            TypeSpec.Builder nested = TypeSpec.classBuilder(element.nestedName())
                    .addModifiers(Modifier.PUBLIC, Modifier.STATIC)
                    .superclass(sharedType)
                    .addAnnotation(lombokGetter())
                    .addAnnotation(lombokSetter())
                    .addAnnotation(lombokChainAccessors())
                    .addAnnotation(elementOrder(root, path + "." + element.fieldName(), element.children(), knowable));
            String inPath = path + "." + element.fieldName();
            addOwn(root, baseRoot, nested, nestedType, sharedType, inPath, element.children(), inner, knowable);
            covariantSetters(baseRoot, nested, nestedType, sharedType, inPath, inner.common(), knowable);
            owner.addType(nested.build());
            TypeName fieldType =
                    element.list() ? ParameterizedTypeName.get(ClassName.get(List.class), nestedType) : nestedType;
            owner.addField(named(FieldSpec.builder(fieldType, element.javaName(), Modifier.PRIVATE), element)
                    .build());
        }
        addFields(root, owner, ownerType, path, own, knowable);
    }

    /**
     * Setters for what the release's class inherits from the type's class at this level, returning
     * the release's class: Lombok's chained setters on the abstract class return that class, which
     * would end a chain at the first inherited element ({@code new Encounter.R5.Participant()
     * .setType(…).setActor(…)} could not call {@code setActor}). Each one sets the field through the
     * inherited setter and returns {@code this}.
     */
    private static void covariantSetters(
            Root baseRoot,
            TypeSpec.Builder owner,
            ClassName self,
            ClassName shared,
            String path,
            List<SdElement> common,
            Set<String> knowable) {
        TypeSpec.Builder declared = TypeSpec.classBuilder("Declared");
        addFields(baseRoot, declared, shared, path, common, knowable);
        for (FieldSpec field : declared.fieldSpecs) {
            String setter = "set" + capitalize(field.name);
            owner.addMethod(com.squareup.javapoet.MethodSpec.methodBuilder(setter)
                    .addAnnotation(Override.class)
                    .addModifiers(Modifier.PUBLIC)
                    .returns(self)
                    .addParameter(field.type, field.name)
                    .addStatement("super.$N($N)", setter, field.name)
                    .addStatement("return this")
                    .build());
        }
    }

    /** {@code @ElementOrder({"identifier", "basedOn", …})}: the elements of one level, as the release orders them. */
    private static AnnotationSpec elementOrder(Root root, String path, List<SdElement> elements, Set<String> knowable) {
        AnnotationSpec.Builder order = AnnotationSpec.builder(ClassName.get(VALIDATION_PKG, "ElementOrder"));
        StringBuilder names = new StringBuilder("{");
        List<Object> args = new java.util.ArrayList<>();
        for (SdElement e : elements) {
            // Only what is a field: an element of a type Forge has no class for is left out.
            if (!e.isGroup() && buildField(root, path, e, knowable) == null) {
                continue;
            }
            names.append(args.isEmpty() ? "" : ", ").append("$S");
            args.add(e.fieldName());
        }
        names.append('}');
        return order.addMember("value", names.toString(), args.toArray()).build();
    }

    /**
     * Declare {@code fields} on {@code owner}, emitting a nested {@code public static class} for
     * every group and recursing into it. The recursion is the point: a backbone inside a backbone
     * is ordinary in FHIR — {@code ExplanationOfBenefit.item.detail.subDetail} — and a walk that
     * stops at one level drops the inner one.
     *
     * <p>A group whose children all resolve to types Forge cannot name yields no fields, and an
     * empty nested class says less than the untyped element it replaced. So the field falls back to
     * {@code BackboneElement}, which is exactly what it was before nesting existed, and no empty
     * class is emitted.
     *
     * @param ownerType the type being built, so a nested class can be named relative to it
     * @param path the element path of {@code owner}, for {@link #FIELD_TYPE_OVERRIDES} lookups
     * @return how many fields were declared on {@code owner}
     */
    private static int addFields(
            Root root,
            TypeSpec.Builder owner,
            ClassName ownerType,
            String path,
            List<SdElement> fields,
            Set<String> knowable) {
        int declared = 0;
        for (SdElement element : fields) {
            if (element.isGroup()) {
                ClassName nestedType = ownerType.nestedClass(element.nestedName());
                TypeSpec.Builder nested = TypeSpec.classBuilder(element.nestedName())
                        .addModifiers(Modifier.PUBLIC, Modifier.STATIC)
                        .superclass(ClassName.get(DATATYPE_PKG, "BackboneElement"))
                        .addAnnotation(lombokGetter())
                        .addAnnotation(lombokSetter())
                        .addAnnotation(lombokChainAccessors());
                int inner = addFields(
                        root, nested, nestedType, path + "." + element.fieldName(), element.children(), knowable);
                if (inner > 0) {
                    owner.addType(nested.build());
                    TypeName fieldType = element.list()
                            ? ParameterizedTypeName.get(ClassName.get(List.class), nestedType)
                            : nestedType;
                    owner.addField(named(FieldSpec.builder(fieldType, element.javaName(), Modifier.PRIVATE), element)
                            .build());
                    declared++;
                    continue;
                }
                element = SdElement.leaf(element.fieldName(), "BackboneElement", element.list());
            }
            FieldSpec field = buildField(root, path, element, knowable);
            if (field != null) {
                owner.addField(field);
                declared++;
            }
        }
        return declared;
    }

    private static TypeName baseClass(SdDocument sd) {
        if (sd.isResource()) {
            return ClassName.get(RESOURCE_PKG, "DomainResource");
        }
        return ClassName.get(DATATYPE_PKG, "Element");
    }

    /**
     * Fields whose Java type is not the one their FHIR type maps to by default, keyed by {@code
     * Resource.field}. A {@code date} is a {@code LocalDate} and a {@code dateTime} an {@code
     * OffsetDateTime} everywhere else; these few are dates people know only in part — a birth year,
     * the month an illness began — so they hold the value with the precision it came with.
     */
    static final Map<String, TypeName> FIELD_TYPE_OVERRIDES = Map.of(
            "Person.birthDate", ClassName.get(DATATYPE_PKG, "FhirDate"),
            "Condition.onsetDateTime", ClassName.get(DATATYPE_PKG, "FhirDateTime"));

    private static FieldSpec buildField(Root root, String path, SdElement element, Set<String> knowableTypes) {
        TypeName override = FIELD_TYPE_OVERRIDES.get(path + "." + element.fieldName());
        if (override == null
                && root.release() != null
                && element.fhirType() != null
                && RELEASE_DATATYPES.getOrDefault(root.release(), Set.of()).contains(element.fhirType())) {
            override = ClassName.get(DATATYPE_PKG, element.fhirType()).nestedClass(root.release());
        }
        TypeName raw = override != null
                ? override
                : element.fhirType().startsWith("#")
                        ? root.referenced(element.fhirType())
                        : FhirTypeMap.resolve(element.fhirType());
        if (raw == null) {
            return null;
        }
        // If the resolved type lands in one of Forge's own packages, verify the class will
        // actually exist. Anything else (primitives, java.util.*, java.math.*) is always safe.
        if (raw instanceof ClassName cn && !element.fhirType().startsWith("#")) {
            String pkg = cn.packageName();
            if ((pkg.equals(DATATYPE_PKG) || pkg.equals(RESOURCE_PKG))
                    && !knowableTypes.contains(cn.topLevelClassName().simpleName())) {
                return null;
            }
        }
        TypeName fieldType = element.list() ? ParameterizedTypeName.get(ClassName.get(List.class), raw) : raw;
        return named(FieldSpec.builder(fieldType, element.javaName(), Modifier.PRIVATE), element)
                .build();
    }

    /**
     * Names the JSON property when the Java field could not take the element's name: {@code
     * @JsonProperty("class") private … class_} — or when the name, one lower-case letter and then
     * an upper-case one ({@code fScore}), is not the one Jackson derives from Lombok's getter. It is the one Jackson annotation a generated model
     * carries, and every mapper — Jackson 3 too — reads it the same way.
     */
    private static FieldSpec.Builder named(FieldSpec.Builder field, SdElement element) {
        String name = element.fieldName();
        // fScore: Lombok's getter is getFScore, which Jackson takes for the property "fscore".
        boolean lowerThenUpper =
                name.length() > 1 && Character.isLowerCase(name.charAt(0)) && Character.isUpperCase(name.charAt(1));
        ClassName jsonProperty = ClassName.get("com.fasterxml.jackson.annotation", "JsonProperty");
        if (!element.javaName().equals(name) || lowerThenUpper) {
            field.addAnnotation(AnnotationSpec.builder(jsonProperty)
                    .addMember("value", "$S", element.fieldName())
                    .build());
        }
        if (lowerThenUpper) {
            // The getter and setter Lombok writes need the name too, or Jackson finds a second
            // property under the getter's ("FScore").
            for (String accessor : List.of("Getter", "Setter")) {
                field.addAnnotation(AnnotationSpec.builder(ClassName.get("lombok", accessor))
                        .addMember("onMethod_", "@$T($S)", jsonProperty, name)
                        .build());
            }
        }
        return field;
    }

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
        return AnnotationSpec.builder(ClassName.get("javax.annotation.processing", "Generated"))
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

    /**
     * Marker annotation literal that {@link #emit(SdDocument)} writes into every generated
     * source file. The exact string must appear somewhere in the file header for the file to be
     * recognized as regeneratable.
     */
    static final String GENERATED_MARKER = "@Generated(\"forge-gen\")";

    /**
     * Report whether a file exists at the target location for {@code sd} and was not produced
     * by an earlier {@code forge-gen} run. Used by the dry-run path so its output matches the
     * real run's preservation decisions.
     */
    boolean wouldPreserveHandWritten(SdDocument sd) throws IOException {
        if (sd.name() == null || sd.name().isEmpty()) {
            return false;
        }
        String packageName = sd.isResource() ? RESOURCE_PKG : DATATYPE_PKG;
        Path targetFile = outputRoot.resolve(packageName.replace('.', '/')).resolve(sd.name() + ".java");
        return isHandWritten(targetFile);
    }

    private static boolean isHandWritten(Path file) throws IOException {
        return isHandWrittenPath(file);
    }

    /**
     * Package-private mirror of {@link #isHandWritten} so sibling emitters ({@link
     * ExtensionEmitter}) share one file-preservation rule.
     */
    static boolean isHandWrittenPath(Path file) throws IOException {
        if (!java.nio.file.Files.exists(file)) {
            return false;
        }
        byte[] buf = new byte[16 * 1024];
        try (var in = java.nio.file.Files.newInputStream(file)) {
            int read = in.read(buf);
            if (read <= 0) {
                return false;
            }
            String head = new String(buf, 0, read, java.nio.charset.StandardCharsets.UTF_8);
            return !head.contains(GENERATED_MARKER);
        }
    }
}
