package org.helex.forge.resource;

import com.fasterxml.jackson.annotation.JsonProperty;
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
import org.helex.forge.datatype.SubstanceAmount;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

@Getter
@Setter
@Accessors(chain = true)
@Generated("forge-gen")
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/SubstancePolymer")
public abstract class SubstancePolymer extends DomainResource {
    @JsonProperty("class")
    private CodeableConcept class_;

    private CodeableConcept geometry;

    private List<CodeableConcept> copolymerConnectivity;

    public abstract List<? extends MonomerSet> getMonomerSet();

    public abstract List<? extends Repeat> getRepeat();

    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class MonomerSet extends BackboneElement {
        private CodeableConcept ratioType;

        public abstract List<? extends StartingMaterial> getStartingMaterial();

        @Getter
        @Setter
        @Accessors(chain = true)
        public abstract static class StartingMaterial extends BackboneElement {
            private Boolean isDefining;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class Repeat extends BackboneElement {
        private String averageMolecularFormula;

        private CodeableConcept repeatUnitAmountType;

        public abstract List<? extends RepeatUnit> getRepeatUnit();

        @Getter
        @Setter
        @Accessors(chain = true)
        public abstract static class RepeatUnit extends BackboneElement {
            public abstract List<? extends StructuralRepresentation> getStructuralRepresentation();

            @Getter
            @Setter
            @Accessors(chain = true)
            public abstract static class StructuralRepresentation extends BackboneElement {
                private CodeableConcept type;

                private String representation;

                private Attachment attachment;
            }
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/SubstancePolymer", fhirVersion = "4.0.1")
    @ElementOrder({"class", "geometry", "copolymerConnectivity", "modification", "monomerSet", "repeat"})
    public static class R4 extends SubstancePolymer {
        private List<String> modification;

        private List<MonomerSet> monomerSet;

        private List<Repeat> repeat;

        @Override
        public R4 setClass_(CodeableConcept class_) {
            super.setClass_(class_);
            return this;
        }

        @Override
        public R4 setGeometry(CodeableConcept geometry) {
            super.setGeometry(geometry);
            return this;
        }

        @Override
        public R4 setCopolymerConnectivity(List<CodeableConcept> copolymerConnectivity) {
            super.setCopolymerConnectivity(copolymerConnectivity);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"ratioType", "startingMaterial"})
        public static class MonomerSet extends SubstancePolymer.MonomerSet {
            private List<StartingMaterial> startingMaterial;

            @Override
            public MonomerSet setRatioType(CodeableConcept ratioType) {
                super.setRatioType(ratioType);
                return this;
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            @ElementOrder({"material", "type", "isDefining", "amount"})
            public static class StartingMaterial extends SubstancePolymer.MonomerSet.StartingMaterial {
                private CodeableConcept material;

                private CodeableConcept type;

                private SubstanceAmount amount;

                @Override
                public StartingMaterial setIsDefining(Boolean isDefining) {
                    super.setIsDefining(isDefining);
                    return this;
                }
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"numberOfUnits", "averageMolecularFormula", "repeatUnitAmountType", "repeatUnit"})
        public static class Repeat extends SubstancePolymer.Repeat {
            private Integer numberOfUnits;

            private List<RepeatUnit> repeatUnit;

            @Override
            public Repeat setAverageMolecularFormula(String averageMolecularFormula) {
                super.setAverageMolecularFormula(averageMolecularFormula);
                return this;
            }

            @Override
            public Repeat setRepeatUnitAmountType(CodeableConcept repeatUnitAmountType) {
                super.setRepeatUnitAmountType(repeatUnitAmountType);
                return this;
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            @ElementOrder({
                "orientationOfPolymerisation",
                "repeatUnit",
                "amount",
                "degreeOfPolymerisation",
                "structuralRepresentation"
            })
            public static class RepeatUnit extends SubstancePolymer.Repeat.RepeatUnit {
                private CodeableConcept orientationOfPolymerisation;

                private String repeatUnit;

                private SubstanceAmount amount;

                private List<DegreeOfPolymerisation> degreeOfPolymerisation;

                private List<StructuralRepresentation> structuralRepresentation;

                @Getter
                @Setter
                @Accessors(chain = true)
                public static class DegreeOfPolymerisation extends BackboneElement {
                    private CodeableConcept degree;

                    private SubstanceAmount amount;
                }

                @Getter
                @Setter
                @Accessors(chain = true)
                @ElementOrder({"type", "representation", "attachment"})
                public static class StructuralRepresentation
                        extends SubstancePolymer.Repeat.RepeatUnit.StructuralRepresentation {
                    @Override
                    public StructuralRepresentation setType(CodeableConcept type) {
                        super.setType(type);
                        return this;
                    }

                    @Override
                    public StructuralRepresentation setRepresentation(String representation) {
                        super.setRepresentation(representation);
                        return this;
                    }

                    @Override
                    public StructuralRepresentation setAttachment(Attachment attachment) {
                        super.setAttachment(attachment);
                        return this;
                    }
                }
            }
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/SubstancePolymer", fhirVersion = "5.0.0")
    @ElementOrder({"identifier", "class", "geometry", "copolymerConnectivity", "modification", "monomerSet", "repeat"})
    public static class R5 extends SubstancePolymer {
        private Identifier identifier;

        private String modification;

        private List<MonomerSet> monomerSet;

        private List<Repeat> repeat;

        @Override
        public R5 setClass_(CodeableConcept class_) {
            super.setClass_(class_);
            return this;
        }

        @Override
        public R5 setGeometry(CodeableConcept geometry) {
            super.setGeometry(geometry);
            return this;
        }

        @Override
        public R5 setCopolymerConnectivity(List<CodeableConcept> copolymerConnectivity) {
            super.setCopolymerConnectivity(copolymerConnectivity);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"ratioType", "startingMaterial"})
        public static class MonomerSet extends SubstancePolymer.MonomerSet {
            private List<StartingMaterial> startingMaterial;

            @Override
            public MonomerSet setRatioType(CodeableConcept ratioType) {
                super.setRatioType(ratioType);
                return this;
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            @ElementOrder({"code", "category", "isDefining", "amount"})
            public static class StartingMaterial extends SubstancePolymer.MonomerSet.StartingMaterial {
                private CodeableConcept code;

                private CodeableConcept category;

                private Quantity amount;

                @Override
                public StartingMaterial setIsDefining(Boolean isDefining) {
                    super.setIsDefining(isDefining);
                    return this;
                }
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"averageMolecularFormula", "repeatUnitAmountType", "repeatUnit"})
        public static class Repeat extends SubstancePolymer.Repeat {
            private List<RepeatUnit> repeatUnit;

            @Override
            public Repeat setAverageMolecularFormula(String averageMolecularFormula) {
                super.setAverageMolecularFormula(averageMolecularFormula);
                return this;
            }

            @Override
            public Repeat setRepeatUnitAmountType(CodeableConcept repeatUnitAmountType) {
                super.setRepeatUnitAmountType(repeatUnitAmountType);
                return this;
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            @ElementOrder({"unit", "orientation", "amount", "degreeOfPolymerisation", "structuralRepresentation"})
            public static class RepeatUnit extends SubstancePolymer.Repeat.RepeatUnit {
                private String unit;

                private CodeableConcept orientation;

                private Integer amount;

                private List<DegreeOfPolymerisation> degreeOfPolymerisation;

                private List<StructuralRepresentation> structuralRepresentation;

                @Getter
                @Setter
                @Accessors(chain = true)
                public static class DegreeOfPolymerisation extends BackboneElement {
                    private CodeableConcept type;

                    private Integer average;

                    private Integer low;

                    private Integer high;
                }

                @Getter
                @Setter
                @Accessors(chain = true)
                @ElementOrder({"type", "representation", "format", "attachment"})
                public static class StructuralRepresentation
                        extends SubstancePolymer.Repeat.RepeatUnit.StructuralRepresentation {
                    private CodeableConcept format;

                    @Override
                    public StructuralRepresentation setType(CodeableConcept type) {
                        super.setType(type);
                        return this;
                    }

                    @Override
                    public StructuralRepresentation setRepresentation(String representation) {
                        super.setRepresentation(representation);
                        return this;
                    }

                    @Override
                    public StructuralRepresentation setAttachment(Attachment attachment) {
                        super.setAttachment(attachment);
                        return this;
                    }
                }
            }
        }
    }
}
