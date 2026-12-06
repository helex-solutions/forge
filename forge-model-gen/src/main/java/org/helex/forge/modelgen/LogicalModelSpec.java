package org.helex.forge.modelgen;

import com.squareup.javapoet.ClassName;
import java.nio.file.Path;
import java.util.Objects;
import java.util.regex.Pattern;

/**
 * Everything one generation run needs: where the SDs are, where the Java goes, what identifies a
 * model of ours, and which carrier to emit.
 *
 * <p>Build with {@link #builder()}. The defaults are the FHIR base types Forge ships, so a caller
 * that emits POJOs only has to name the generator, the base package, the URL pattern and the two
 * directories.
 */
public final class LogicalModelSpec {

    private final String generatorName;
    private final String basePackage;
    private final Pattern urlPattern;
    private final TypeNaming typeNaming;
    private final Path inputDir;
    private final Path outputDir;
    private final ModelStyle style;
    private final ClassName fallbackSuperclass;
    private final ClassName backboneSuperclass;
    private final String datatypePackage;
    private final ClassName typeForgedAnnotation;
    private final WireOptions wireOptions;

    private LogicalModelSpec(Builder b) {
        this.generatorName = require(b.generatorName, "generatorName");
        this.basePackage = require(b.basePackage, "basePackage");
        this.urlPattern = Objects.requireNonNull(b.urlPattern, "urlPattern");
        this.typeNaming = Objects.requireNonNull(b.typeNaming, "typeNaming");
        this.inputDir = Objects.requireNonNull(b.inputDir, "inputDir");
        this.outputDir = Objects.requireNonNull(b.outputDir, "outputDir");
        this.style = Objects.requireNonNull(b.style, "style");
        this.fallbackSuperclass = b.fallbackSuperclass;
        this.backboneSuperclass = b.backboneSuperclass;
        this.datatypePackage = b.datatypePackage;
        this.typeForgedAnnotation = b.typeForgedAnnotation;
        this.wireOptions = b.wireOptions;
        if (style == ModelStyle.WIRE_RECORD && wireOptions == null) {
            throw new IllegalArgumentException("WIRE_RECORD style needs wireOptions");
        }
    }

    private static String require(String v, String name) {
        if (v == null || v.isEmpty()) throw new IllegalArgumentException(name + " is required");
        return v;
    }

    /** Value of the {@code @Generated} marker, e.g. {@code forge-wearable-gen}. */
    public String generatorName() {
        return generatorName;
    }

    /** The exact text searched for when deciding whether a target file is ours to overwrite. */
    public String generatedMarker() {
        return "@Generated(\"" + generatorName + "\")";
    }

    public String basePackage() {
        return basePackage;
    }

    public Pattern urlPattern() {
        return urlPattern;
    }

    public TypeNaming typeNaming() {
        return typeNaming;
    }

    public Path inputDir() {
        return inputDir;
    }

    public Path outputDir() {
        return outputDir;
    }

    public ModelStyle style() {
        return style;
    }

    /** Superclass for a model whose {@code baseDefinition} is not another model in the run. */
    public ClassName fallbackSuperclass() {
        return fallbackSuperclass;
    }

    /** Superclass for the nested class emitted for a {@code BackboneElement}-typed element. */
    public ClassName backboneSuperclass() {
        return backboneSuperclass;
    }

    /** Package a capitalised, unrecognised type code is assumed to name a datatype in. */
    public String datatypePackage() {
        return datatypePackage;
    }

    /** Annotation recording the SD canonical on the emitted type, or {@code null} to omit it. */
    public ClassName typeForgedAnnotation() {
        return typeForgedAnnotation;
    }

    public WireOptions wireOptions() {
        return wireOptions;
    }

    public Builder toBuilder() {
        return new Builder()
                .generatorName(generatorName)
                .basePackage(basePackage)
                .urlPattern(urlPattern)
                .typeNaming(typeNaming)
                .inputDir(inputDir)
                .outputDir(outputDir)
                .style(style)
                .fallbackSuperclass(fallbackSuperclass)
                .backboneSuperclass(backboneSuperclass)
                .datatypePackage(datatypePackage)
                .typeForgedAnnotation(typeForgedAnnotation)
                .wireOptions(wireOptions);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Mutable builder for {@link LogicalModelSpec}. */
    public static final class Builder {

        private String generatorName;
        private String basePackage;
        private Pattern urlPattern;
        private TypeNaming typeNaming = TypeNaming.fromGroups(1, 2);
        private Path inputDir;
        private Path outputDir;
        private ModelStyle style = ModelStyle.LOMBOK_POJO;
        private ClassName fallbackSuperclass = ClassName.get("org.helex.forge.datatype", "Element");
        private ClassName backboneSuperclass = ClassName.get("org.helex.forge.datatype", "BackboneElement");
        private String datatypePackage = "org.helex.forge.datatype";
        private ClassName typeForgedAnnotation = ClassName.get("org.helex.forge.validation", "TypeForged");
        private WireOptions wireOptions;

        public Builder generatorName(String v) {
            this.generatorName = v;
            return this;
        }

        public Builder basePackage(String v) {
            this.basePackage = v;
            return this;
        }

        public Builder urlPattern(Pattern v) {
            this.urlPattern = v;
            return this;
        }

        public Builder urlPattern(String regex) {
            this.urlPattern = Pattern.compile(regex);
            return this;
        }

        public Builder typeNaming(TypeNaming v) {
            this.typeNaming = v;
            return this;
        }

        public Builder inputDir(Path v) {
            this.inputDir = v;
            return this;
        }

        public Builder outputDir(Path v) {
            this.outputDir = v;
            return this;
        }

        public Builder style(ModelStyle v) {
            this.style = v;
            return this;
        }

        public Builder fallbackSuperclass(ClassName v) {
            this.fallbackSuperclass = v;
            return this;
        }

        public Builder backboneSuperclass(ClassName v) {
            this.backboneSuperclass = v;
            return this;
        }

        public Builder datatypePackage(String v) {
            this.datatypePackage = v;
            return this;
        }

        public Builder typeForgedAnnotation(ClassName v) {
            this.typeForgedAnnotation = v;
            return this;
        }

        public Builder wireOptions(WireOptions v) {
            this.wireOptions = v;
            return this;
        }

        public LogicalModelSpec build() {
            return new LogicalModelSpec(this);
        }
    }
}
