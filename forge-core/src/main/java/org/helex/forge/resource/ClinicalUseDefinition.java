package org.helex.forge.resource;

import java.util.List;
import javax.annotation.processing.Generated;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.BackboneElement;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.datatype.CodeableReference;
import org.helex.forge.datatype.Expression;
import org.helex.forge.datatype.Identifier;
import org.helex.forge.datatype.Range;
import org.helex.forge.datatype.Reference;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

@Getter
@Setter
@Accessors(chain = true)
@Generated("forge-gen")
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/ClinicalUseDefinition")
public abstract class ClinicalUseDefinition extends DomainResource {
    private List<Identifier> identifier;

    private String type;

    private List<CodeableConcept> category;

    private CodeableConcept status;

    private List<Reference> population;

    private List<String> library;

    private Warning warning;

    public abstract Contraindication getContraindication();

    public abstract Indication getIndication();

    public abstract Interaction getInteraction();

    public abstract UndesirableEffect getUndesirableEffect();

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Warning extends BackboneElement {
        private String description;

        private CodeableConcept code;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class Contraindication extends BackboneElement {
        private CodeableReference diseaseSymptomProcedure;

        private CodeableReference diseaseStatus;

        private List<CodeableReference> comorbidity;

        private Expression applicability;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class Indication extends BackboneElement {
        private CodeableReference diseaseSymptomProcedure;

        private CodeableReference diseaseStatus;

        private List<CodeableReference> comorbidity;

        private Range durationRange;

        private String durationString;

        private Expression applicability;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class Interaction extends BackboneElement {
        private CodeableConcept type;

        private CodeableReference effect;

        private CodeableConcept incidence;

        private List<CodeableConcept> management;

        public abstract List<? extends Interactant> getInteractant();

        @Getter
        @Setter
        @Accessors(chain = true)
        public abstract static class Interactant extends BackboneElement {
            private Reference itemReference;

            private CodeableConcept itemCodeableConcept;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class UndesirableEffect extends BackboneElement {
        private CodeableReference symptomConditionEffect;

        private CodeableConcept classification;

        private CodeableConcept frequencyOfOccurrence;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/ClinicalUseDefinition", fhirVersion = "5.0.0")
    @ElementOrder({
        "identifier",
        "type",
        "category",
        "subject",
        "status",
        "contraindication",
        "indication",
        "interaction",
        "population",
        "library",
        "undesirableEffect",
        "warning"
    })
    public static class R5 extends ClinicalUseDefinition {
        private List<Reference> subject;

        private Contraindication contraindication;

        private Indication indication;

        private Interaction interaction;

        private UndesirableEffect undesirableEffect;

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
        public R5 setCategory(List<CodeableConcept> category) {
            super.setCategory(category);
            return this;
        }

        @Override
        public R5 setStatus(CodeableConcept status) {
            super.setStatus(status);
            return this;
        }

        @Override
        public R5 setPopulation(List<Reference> population) {
            super.setPopulation(population);
            return this;
        }

        @Override
        public R5 setLibrary(List<String> library) {
            super.setLibrary(library);
            return this;
        }

        @Override
        public R5 setWarning(Warning warning) {
            super.setWarning(warning);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({
            "diseaseSymptomProcedure",
            "diseaseStatus",
            "comorbidity",
            "indication",
            "applicability",
            "otherTherapy"
        })
        public static class Contraindication extends ClinicalUseDefinition.Contraindication {
            private List<Reference> indication;

            private List<OtherTherapy> otherTherapy;

            @Override
            public Contraindication setDiseaseSymptomProcedure(CodeableReference diseaseSymptomProcedure) {
                super.setDiseaseSymptomProcedure(diseaseSymptomProcedure);
                return this;
            }

            @Override
            public Contraindication setDiseaseStatus(CodeableReference diseaseStatus) {
                super.setDiseaseStatus(diseaseStatus);
                return this;
            }

            @Override
            public Contraindication setComorbidity(List<CodeableReference> comorbidity) {
                super.setComorbidity(comorbidity);
                return this;
            }

            @Override
            public Contraindication setApplicability(Expression applicability) {
                super.setApplicability(applicability);
                return this;
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            public static class OtherTherapy extends BackboneElement {
                private CodeableConcept relationshipType;

                private CodeableReference treatment;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({
            "diseaseSymptomProcedure",
            "diseaseStatus",
            "comorbidity",
            "intendedEffect",
            "durationRange",
            "durationString",
            "undesirableEffect",
            "applicability",
            "otherTherapy"
        })
        public static class Indication extends ClinicalUseDefinition.Indication {
            private CodeableReference intendedEffect;

            private List<Reference> undesirableEffect;

            private List<Contraindication.OtherTherapy> otherTherapy;

            @Override
            public Indication setDiseaseSymptomProcedure(CodeableReference diseaseSymptomProcedure) {
                super.setDiseaseSymptomProcedure(diseaseSymptomProcedure);
                return this;
            }

            @Override
            public Indication setDiseaseStatus(CodeableReference diseaseStatus) {
                super.setDiseaseStatus(diseaseStatus);
                return this;
            }

            @Override
            public Indication setComorbidity(List<CodeableReference> comorbidity) {
                super.setComorbidity(comorbidity);
                return this;
            }

            @Override
            public Indication setDurationRange(Range durationRange) {
                super.setDurationRange(durationRange);
                return this;
            }

            @Override
            public Indication setDurationString(String durationString) {
                super.setDurationString(durationString);
                return this;
            }

            @Override
            public Indication setApplicability(Expression applicability) {
                super.setApplicability(applicability);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"interactant", "type", "effect", "incidence", "management"})
        public static class Interaction extends ClinicalUseDefinition.Interaction {
            private List<Interactant> interactant;

            @Override
            public Interaction setType(CodeableConcept type) {
                super.setType(type);
                return this;
            }

            @Override
            public Interaction setEffect(CodeableReference effect) {
                super.setEffect(effect);
                return this;
            }

            @Override
            public Interaction setIncidence(CodeableConcept incidence) {
                super.setIncidence(incidence);
                return this;
            }

            @Override
            public Interaction setManagement(List<CodeableConcept> management) {
                super.setManagement(management);
                return this;
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            @ElementOrder({"itemReference", "itemCodeableConcept"})
            public static class Interactant extends ClinicalUseDefinition.Interaction.Interactant {
                @Override
                public Interactant setItemReference(Reference itemReference) {
                    super.setItemReference(itemReference);
                    return this;
                }

                @Override
                public Interactant setItemCodeableConcept(CodeableConcept itemCodeableConcept) {
                    super.setItemCodeableConcept(itemCodeableConcept);
                    return this;
                }
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"symptomConditionEffect", "classification", "frequencyOfOccurrence"})
        public static class UndesirableEffect extends ClinicalUseDefinition.UndesirableEffect {
            @Override
            public UndesirableEffect setSymptomConditionEffect(CodeableReference symptomConditionEffect) {
                super.setSymptomConditionEffect(symptomConditionEffect);
                return this;
            }

            @Override
            public UndesirableEffect setClassification(CodeableConcept classification) {
                super.setClassification(classification);
                return this;
            }

            @Override
            public UndesirableEffect setFrequencyOfOccurrence(CodeableConcept frequencyOfOccurrence) {
                super.setFrequencyOfOccurrence(frequencyOfOccurrence);
                return this;
            }
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/ClinicalUseDefinition", fhirVersion = "6.0.0-snapshot1")
    @ElementOrder({
        "identifier",
        "type",
        "category",
        "subject",
        "status",
        "undesirableEffect",
        "indication",
        "contraindication",
        "interaction",
        "population",
        "library",
        "warning"
    })
    public static class R6 extends ClinicalUseDefinition {
        private List<CodeableReference> subject;

        private UndesirableEffect undesirableEffect;

        private Indication indication;

        private Contraindication contraindication;

        private Interaction interaction;

        @Override
        public R6 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
            return this;
        }

        @Override
        public R6 setType(String type) {
            super.setType(type);
            return this;
        }

        @Override
        public R6 setCategory(List<CodeableConcept> category) {
            super.setCategory(category);
            return this;
        }

        @Override
        public R6 setStatus(CodeableConcept status) {
            super.setStatus(status);
            return this;
        }

        @Override
        public R6 setPopulation(List<Reference> population) {
            super.setPopulation(population);
            return this;
        }

        @Override
        public R6 setLibrary(List<String> library) {
            super.setLibrary(library);
            return this;
        }

        @Override
        public R6 setWarning(Warning warning) {
            super.setWarning(warning);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"symptomConditionEffect", "classification", "frequencyOfOccurrence", "management"})
        public static class UndesirableEffect extends ClinicalUseDefinition.UndesirableEffect {
            private List<CodeableConcept> management;

            @Override
            public UndesirableEffect setSymptomConditionEffect(CodeableReference symptomConditionEffect) {
                super.setSymptomConditionEffect(symptomConditionEffect);
                return this;
            }

            @Override
            public UndesirableEffect setClassification(CodeableConcept classification) {
                super.setClassification(classification);
                return this;
            }

            @Override
            public UndesirableEffect setFrequencyOfOccurrence(CodeableConcept frequencyOfOccurrence) {
                super.setFrequencyOfOccurrence(frequencyOfOccurrence);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({
            "diseaseSymptomProcedure",
            "diseaseStatus",
            "comorbidity",
            "intendedEffect",
            "durationRange",
            "durationString",
            "undesirableEffect",
            "applicability",
            "otherTherapy"
        })
        public static class Indication extends ClinicalUseDefinition.Indication {
            private List<CodeableReference> intendedEffect;

            private List<UndesirableEffect> undesirableEffect;

            private List<OtherTherapy> otherTherapy;

            @Override
            public Indication setDiseaseSymptomProcedure(CodeableReference diseaseSymptomProcedure) {
                super.setDiseaseSymptomProcedure(diseaseSymptomProcedure);
                return this;
            }

            @Override
            public Indication setDiseaseStatus(CodeableReference diseaseStatus) {
                super.setDiseaseStatus(diseaseStatus);
                return this;
            }

            @Override
            public Indication setComorbidity(List<CodeableReference> comorbidity) {
                super.setComorbidity(comorbidity);
                return this;
            }

            @Override
            public Indication setDurationRange(Range durationRange) {
                super.setDurationRange(durationRange);
                return this;
            }

            @Override
            public Indication setDurationString(String durationString) {
                super.setDurationString(durationString);
                return this;
            }

            @Override
            public Indication setApplicability(Expression applicability) {
                super.setApplicability(applicability);
                return this;
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            public static class OtherTherapy extends BackboneElement {
                private CodeableConcept relationshipType;

                private CodeableReference treatment;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({
            "diseaseSymptomProcedure",
            "diseaseStatus",
            "comorbidity",
            "indication",
            "applicability",
            "management",
            "otherTherapy"
        })
        public static class Contraindication extends ClinicalUseDefinition.Contraindication {
            private List<Indication> indication;

            private List<CodeableConcept> management;

            private List<Indication.OtherTherapy> otherTherapy;

            @Override
            public Contraindication setDiseaseSymptomProcedure(CodeableReference diseaseSymptomProcedure) {
                super.setDiseaseSymptomProcedure(diseaseSymptomProcedure);
                return this;
            }

            @Override
            public Contraindication setDiseaseStatus(CodeableReference diseaseStatus) {
                super.setDiseaseStatus(diseaseStatus);
                return this;
            }

            @Override
            public Contraindication setComorbidity(List<CodeableReference> comorbidity) {
                super.setComorbidity(comorbidity);
                return this;
            }

            @Override
            public Contraindication setApplicability(Expression applicability) {
                super.setApplicability(applicability);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"interactant", "type", "effect", "incidence", "management", "severity"})
        public static class Interaction extends ClinicalUseDefinition.Interaction {
            private List<Interactant> interactant;

            private CodeableConcept severity;

            @Override
            public Interaction setType(CodeableConcept type) {
                super.setType(type);
                return this;
            }

            @Override
            public Interaction setEffect(CodeableReference effect) {
                super.setEffect(effect);
                return this;
            }

            @Override
            public Interaction setIncidence(CodeableConcept incidence) {
                super.setIncidence(incidence);
                return this;
            }

            @Override
            public Interaction setManagement(List<CodeableConcept> management) {
                super.setManagement(management);
                return this;
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            @ElementOrder({"itemReference", "itemCodeableConcept", "route"})
            public static class Interactant extends ClinicalUseDefinition.Interaction.Interactant {
                private CodeableConcept route;

                @Override
                public Interactant setItemReference(Reference itemReference) {
                    super.setItemReference(itemReference);
                    return this;
                }

                @Override
                public Interactant setItemCodeableConcept(CodeableConcept itemCodeableConcept) {
                    super.setItemCodeableConcept(itemCodeableConcept);
                    return this;
                }
            }
        }
    }
}
