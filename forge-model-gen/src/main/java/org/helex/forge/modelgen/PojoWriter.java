package org.helex.forge.modelgen;

import com.squareup.javapoet.AnnotationSpec;
import com.squareup.javapoet.ClassName;
import com.squareup.javapoet.FieldSpec;
import com.squareup.javapoet.JavaFile;
import com.squareup.javapoet.TypeSpec;
import java.io.IOException;
import java.util.List;
import javax.lang.model.element.Modifier;

/**
 * Emits a logical model as a Lombok POJO extending a FHIR base type.
 *
 * <p>Byte-for-byte the emitter {@code forge-wearable} has used since the wearable IG landed: the
 * same five annotations in the same order, fields in SD order, a nested static class per
 * {@code BackboneElement} element, JavaPoet with a four-space indent and {@code java.lang} imports
 * skipped. {@code forge-wearable}'s committed output is the regression test for that claim — see
 * {@code WearableOutputByteIdentityTest} in that module.
 *
 * <p>Javadoc is the one addition, and it is additive by construction: an SD that carries no
 * {@code title} / {@code description} / {@code short} / {@code definition} yields no javadoc at all,
 * so output generated from a prose-free SD is unchanged.
 */
final class PojoWriter implements ModelWriter {

    private final LogicalModelSpec spec;

    PojoWriter(LogicalModelSpec spec) {
        this.spec = spec;
    }

    @Override
    public void write(LogicalModel model) throws IOException {
        String pkg = model.type().packageName();

        TypeSpec.Builder cls = TypeSpec.classBuilder(model.type().simpleName())
                .addModifiers(Modifier.PUBLIC)
                .superclass(model.superClass())
                .addAnnotation(lombokGetter())
                .addAnnotation(lombokSetter())
                .addAnnotation(lombokChainAccessors())
                .addAnnotation(generatedMarker());
        if (model.doc() != null) cls.addJavadoc("$L", JavadocText.render(model.doc()) + "\n");
        AnnotationSpec typeForged = typeForged(model.url());
        if (typeForged != null) cls.addAnnotation(typeForged);
        if (model.isAbstract()) {
            cls.addModifiers(Modifier.ABSTRACT);
        }

        addFields(cls, model.fields());

        JavaFile file = JavaFile.builder(pkg, cls.build())
                .indent("    ")
                .skipJavaLangImports(true)
                .build();
        file.writeTo(spec.outputDir());
    }

    /**
     * Add {@code fields} to {@code owner}, declaring a nested class for each group and recursing
     * into it. The recursion is the point: a group inside a group is an ordinary shape in a wire
     * schema, and a walk that stops at one level drops the inner one.
     */
    private void addFields(TypeSpec.Builder owner, List<ModelField> fields) {
        for (ModelField field : fields) {
            if (field.isGroup()) {
                TypeSpec.Builder nested = TypeSpec.classBuilder(field.nestedName())
                        .addModifiers(Modifier.PUBLIC, Modifier.STATIC)
                        .superclass(spec.backboneSuperclass())
                        .addAnnotation(lombokGetter())
                        .addAnnotation(lombokSetter())
                        .addAnnotation(lombokChainAccessors());
                // The group element's prose describes the backbone, so it belongs on the nested type
                // as well as on the field: one is what a reader opens, the other what they see at
                // the use site.
                if (field.doc() != null) nested.addJavadoc("$L", JavadocText.render(field.doc()) + "\n");
                addFields(nested, field.children());
                owner.addType(nested.build());
            }
            owner.addField(javadoc(
                    FieldSpec.builder(LogicalModelEmitter.fieldType(field), field.name(), Modifier.PRIVATE), field));
        }
    }

    private static FieldSpec javadoc(FieldSpec.Builder field, ModelField source) {
        // "$L" and not the text itself: a literal '$' in FHIR prose is a JavaPoet format specifier.
        // The trailing newline is JavaPoet's: without it the closing " */" lands on the last line.
        if (source.doc() != null) field.addJavadoc("$L", JavadocText.render(source.doc()) + "\n");
        return field.build();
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

    private AnnotationSpec generatedMarker() {
        return AnnotationSpec.builder(ClassName.get("javax.annotation.processing", "Generated"))
                .addMember("value", "$S", spec.generatorName())
                .build();
    }

    private AnnotationSpec typeForged(String url) {
        if (spec.typeForgedAnnotation() == null) return null;
        AnnotationSpec.Builder b = AnnotationSpec.builder(spec.typeForgedAnnotation());
        if (url != null && !url.isEmpty()) b.addMember("url", "$S", url);
        return b.build();
    }
}
