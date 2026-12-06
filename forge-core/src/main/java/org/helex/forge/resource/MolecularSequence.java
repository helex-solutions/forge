package org.helex.forge.resource;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.math.BigDecimal;
import java.util.List;
import javax.annotation.processing.Generated;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Attachment;
import org.helex.forge.datatype.BackboneElement;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.datatype.Identifier;
import org.helex.forge.datatype.Quantity;
import org.helex.forge.datatype.Range;
import org.helex.forge.datatype.Reference;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

@Getter
@Setter
@Accessors(chain = true)
@Generated("forge-gen")
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/MolecularSequence")
public abstract class MolecularSequence extends DomainResource {
    private List<Identifier> identifier;

    private String type;

    private Reference specimen;

    private Reference device;

    private Reference performer;

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/MolecularSequence", fhirVersion = "4.0.1")
    @ElementOrder({
        "identifier",
        "type",
        "coordinateSystem",
        "patient",
        "specimen",
        "device",
        "performer",
        "quantity",
        "referenceSeq",
        "variant",
        "observedSeq",
        "quality",
        "readCoverage",
        "repository",
        "pointer",
        "structureVariant"
    })
    public static class R4 extends MolecularSequence {
        private Integer coordinateSystem;

        private Reference patient;

        private Quantity quantity;

        private ReferenceSeq referenceSeq;

        private List<Variant> variant;

        private String observedSeq;

        private List<Quality> quality;

        private Integer readCoverage;

        private List<Repository> repository;

        private List<Reference> pointer;

        private List<StructureVariant> structureVariant;

        @Override
        public R4 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
            return this;
        }

        @Override
        public R4 setType(String type) {
            super.setType(type);
            return this;
        }

        @Override
        public R4 setSpecimen(Reference specimen) {
            super.setSpecimen(specimen);
            return this;
        }

        @Override
        public R4 setDevice(Reference device) {
            super.setDevice(device);
            return this;
        }

        @Override
        public R4 setPerformer(Reference performer) {
            super.setPerformer(performer);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class ReferenceSeq extends BackboneElement {
            private CodeableConcept chromosome;

            private String genomeBuild;

            private String orientation;

            private CodeableConcept referenceSeqId;

            private Reference referenceSeqPointer;

            private String referenceSeqString;

            private String strand;

            private Integer windowStart;

            private Integer windowEnd;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Variant extends BackboneElement {
            private Integer start;

            private Integer end;

            private String observedAllele;

            private String referenceAllele;

            private String cigar;

            private Reference variantPointer;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Quality extends BackboneElement {
            private String type;

            private CodeableConcept standardSequence;

            private Integer start;

            private Integer end;

            private Quantity score;

            private CodeableConcept method;

            private BigDecimal truthTP;

            private BigDecimal queryTP;

            private BigDecimal truthFN;

            private BigDecimal queryFP;

            private BigDecimal gtFP;

            private BigDecimal precision;

            private BigDecimal recall;

            @JsonProperty("fScore")
            @Getter(onMethod_ = @JsonProperty("fScore"))
            @Setter(onMethod_ = @JsonProperty("fScore"))
            private BigDecimal fScore;

            private Roc roc;

            @Getter
            @Setter
            @Accessors(chain = true)
            public static class Roc extends BackboneElement {
                private List<Integer> score;

                private List<Integer> numTP;

                private List<Integer> numFP;

                private List<Integer> numFN;

                private List<BigDecimal> precision;

                private List<BigDecimal> sensitivity;

                @JsonProperty("fMeasure")
                @Getter(onMethod_ = @JsonProperty("fMeasure"))
                @Setter(onMethod_ = @JsonProperty("fMeasure"))
                private List<BigDecimal> fMeasure;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Repository extends BackboneElement {
            private String type;

            private String url;

            private String name;

            private String datasetId;

            private String variantsetId;

            private String readsetId;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class StructureVariant extends BackboneElement {
            private CodeableConcept variantType;

            private Boolean exact;

            private Integer length;

            private Outer outer;

            private Inner inner;

            @Getter
            @Setter
            @Accessors(chain = true)
            public static class Outer extends BackboneElement {
                private Integer start;

                private Integer end;
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            public static class Inner extends BackboneElement {
                private Integer start;

                private Integer end;
            }
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/MolecularSequence", fhirVersion = "5.0.0")
    @ElementOrder({
        "identifier",
        "type",
        "subject",
        "focus",
        "specimen",
        "device",
        "performer",
        "literal",
        "formatted",
        "relative"
    })
    public static class R5 extends MolecularSequence {
        private Reference subject;

        private List<Reference> focus;

        private String literal;

        private List<Attachment> formatted;

        private List<Relative> relative;

        @Override
        public R5 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
            return this;
        }

        @Override
        public R5 setType(String type) {
            super.setType(type);
            return this;
        }

        @Override
        public R5 setSpecimen(Reference specimen) {
            super.setSpecimen(specimen);
            return this;
        }

        @Override
        public R5 setDevice(Reference device) {
            super.setDevice(device);
            return this;
        }

        @Override
        public R5 setPerformer(Reference performer) {
            super.setPerformer(performer);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Relative extends BackboneElement {
            private CodeableConcept coordinateSystem;

            private Integer ordinalPosition;

            private Range sequenceRange;

            private StartingSequence startingSequence;

            private List<Edit> edit;

            @Getter
            @Setter
            @Accessors(chain = true)
            public static class StartingSequence extends BackboneElement {
                private CodeableConcept genomeAssembly;

                private CodeableConcept chromosome;

                private CodeableConcept sequenceCodeableConcept;

                private String sequenceString;

                private Reference sequenceReference;

                private Integer windowStart;

                private Integer windowEnd;

                private String orientation;

                private String strand;
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            public static class Edit extends BackboneElement {
                private Integer start;

                private Integer end;

                private String replacementSequence;

                private String replacedSequence;
            }
        }
    }
}
