package org.helex.forge.resource;

import java.util.List;
import javax.annotation.processing.Generated;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Annotation;
import org.helex.forge.datatype.Attachment;
import org.helex.forge.datatype.BackboneElement;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.datatype.CodeableReference;
import org.helex.forge.datatype.Duration;
import org.helex.forge.datatype.Identifier;
import org.helex.forge.datatype.Money;
import org.helex.forge.datatype.Period;
import org.helex.forge.datatype.Quantity;
import org.helex.forge.datatype.Range;
import org.helex.forge.datatype.Ratio;
import org.helex.forge.datatype.Reference;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

@Getter
@Setter
@Accessors(chain = true)
@Generated("forge-gen")
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/MedicationKnowledge")
public abstract class MedicationKnowledge extends DomainResource {
    private CodeableConcept code;

    private String status;

    private List<RelatedMedicationKnowledge> relatedMedicationKnowledge;

    private List<Reference> associatedMedication;

    private List<CodeableConcept> productType;

    private List<Monograph> monograph;

    private String preparationInstruction;

    private List<MonitoringProgram> monitoringProgram;

    public abstract List<? extends Cost> getCost();

    public abstract List<? extends MedicineClassification> getMedicineClassification();

    public abstract List<? extends Regulatory> getRegulatory();

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class RelatedMedicationKnowledge extends BackboneElement {
        private CodeableConcept type;

        private List<Reference> reference;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Monograph extends BackboneElement {
        private CodeableConcept type;

        private Reference source;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class MonitoringProgram extends BackboneElement {
        private CodeableConcept type;

        private String name;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class Cost extends BackboneElement {
        private CodeableConcept type;

        private String source;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class MedicineClassification extends BackboneElement {
        private CodeableConcept type;

        private List<CodeableConcept> classification;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class Regulatory extends BackboneElement {
        private Reference regulatoryAuthority;

        private List<Substitution> substitution;

        private MaxDispense maxDispense;

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Substitution extends BackboneElement {
            private CodeableConcept type;

            private Boolean allowed;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class MaxDispense extends BackboneElement {
            private Quantity quantity;

            private Duration period;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/MedicationKnowledge", fhirVersion = "4.0.1")
    @ElementOrder({
        "code",
        "status",
        "manufacturer",
        "doseForm",
        "amount",
        "synonym",
        "relatedMedicationKnowledge",
        "associatedMedication",
        "productType",
        "monograph",
        "ingredient",
        "preparationInstruction",
        "intendedRoute",
        "cost",
        "monitoringProgram",
        "administrationGuidelines",
        "medicineClassification",
        "packaging",
        "drugCharacteristic",
        "contraindication",
        "regulatory",
        "kinetics"
    })
    public static class R4 extends MedicationKnowledge {
        private Reference manufacturer;

        private CodeableConcept doseForm;

        private Quantity amount;

        private List<String> synonym;

        private List<Ingredient> ingredient;

        private List<CodeableConcept> intendedRoute;

        private List<Cost> cost;

        private List<AdministrationGuidelines> administrationGuidelines;

        private List<MedicineClassification> medicineClassification;

        private Packaging packaging;

        private List<DrugCharacteristic> drugCharacteristic;

        private List<Reference> contraindication;

        private List<Regulatory> regulatory;

        private List<Kinetics> kinetics;

        @Override
        public R4 setCode(CodeableConcept code) {
            super.setCode(code);
            return this;
        }

        @Override
        public R4 setStatus(String status) {
            super.setStatus(status);
            return this;
        }

        @Override
        public R4 setRelatedMedicationKnowledge(List<RelatedMedicationKnowledge> relatedMedicationKnowledge) {
            super.setRelatedMedicationKnowledge(relatedMedicationKnowledge);
            return this;
        }

        @Override
        public R4 setAssociatedMedication(List<Reference> associatedMedication) {
            super.setAssociatedMedication(associatedMedication);
            return this;
        }

        @Override
        public R4 setProductType(List<CodeableConcept> productType) {
            super.setProductType(productType);
            return this;
        }

        @Override
        public R4 setMonograph(List<Monograph> monograph) {
            super.setMonograph(monograph);
            return this;
        }

        @Override
        public R4 setPreparationInstruction(String preparationInstruction) {
            super.setPreparationInstruction(preparationInstruction);
            return this;
        }

        @Override
        public R4 setMonitoringProgram(List<MonitoringProgram> monitoringProgram) {
            super.setMonitoringProgram(monitoringProgram);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Ingredient extends BackboneElement {
            private CodeableConcept itemCodeableConcept;

            private Reference itemReference;

            private Boolean isActive;

            private Ratio strength;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"type", "source", "cost"})
        public static class Cost extends MedicationKnowledge.Cost {
            private Money cost;

            @Override
            public Cost setType(CodeableConcept type) {
                super.setType(type);
                return this;
            }

            @Override
            public Cost setSource(String source) {
                super.setSource(source);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class AdministrationGuidelines extends BackboneElement {
            private List<Dosage> dosage;

            private CodeableConcept indicationCodeableConcept;

            private Reference indicationReference;

            private List<PatientCharacteristics> patientCharacteristics;

            @Getter
            @Setter
            @Accessors(chain = true)
            public static class Dosage extends BackboneElement {
                private CodeableConcept type;

                private List<org.helex.forge.datatype.Dosage.R4> dosage;
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            public static class PatientCharacteristics extends BackboneElement {
                private CodeableConcept characteristicCodeableConcept;

                private Quantity characteristicQuantity;

                private List<String> value;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"type", "classification"})
        public static class MedicineClassification extends MedicationKnowledge.MedicineClassification {
            @Override
            public MedicineClassification setType(CodeableConcept type) {
                super.setType(type);
                return this;
            }

            @Override
            public MedicineClassification setClassification(List<CodeableConcept> classification) {
                super.setClassification(classification);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Packaging extends BackboneElement {
            private CodeableConcept type;

            private Quantity quantity;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class DrugCharacteristic extends BackboneElement {
            private CodeableConcept type;

            private CodeableConcept valueCodeableConcept;

            private String valueString;

            private Quantity valueQuantity;

            private String valueBase64Binary;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"regulatoryAuthority", "substitution", "schedule", "maxDispense"})
        public static class Regulatory extends MedicationKnowledge.Regulatory {
            private List<Schedule> schedule;

            @Override
            public Regulatory setRegulatoryAuthority(Reference regulatoryAuthority) {
                super.setRegulatoryAuthority(regulatoryAuthority);
                return this;
            }

            @Override
            public Regulatory setSubstitution(List<MedicationKnowledge.Regulatory.Substitution> substitution) {
                super.setSubstitution(substitution);
                return this;
            }

            @Override
            public Regulatory setMaxDispense(MedicationKnowledge.Regulatory.MaxDispense maxDispense) {
                super.setMaxDispense(maxDispense);
                return this;
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            public static class Schedule extends BackboneElement {
                private CodeableConcept schedule;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Kinetics extends BackboneElement {
            private List<Quantity> areaUnderCurve;

            private List<Quantity> lethalDose50;

            private Duration halfLifePeriod;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/MedicationKnowledge", fhirVersion = "5.0.0")
    @ElementOrder({
        "identifier",
        "code",
        "status",
        "author",
        "intendedJurisdiction",
        "name",
        "relatedMedicationKnowledge",
        "associatedMedication",
        "productType",
        "monograph",
        "preparationInstruction",
        "cost",
        "monitoringProgram",
        "indicationGuideline",
        "medicineClassification",
        "packaging",
        "clinicalUseIssue",
        "storageGuideline",
        "regulatory",
        "definitional"
    })
    public static class R5 extends MedicationKnowledge {
        private List<Identifier> identifier;

        private Reference author;

        private List<CodeableConcept> intendedJurisdiction;

        private List<String> name;

        private List<Cost> cost;

        private List<IndicationGuideline> indicationGuideline;

        private List<MedicineClassification> medicineClassification;

        private List<Packaging> packaging;

        private List<Reference> clinicalUseIssue;

        private List<StorageGuideline> storageGuideline;

        private List<Regulatory> regulatory;

        private Definitional definitional;

        @Override
        public R5 setCode(CodeableConcept code) {
            super.setCode(code);
            return this;
        }

        @Override
        public R5 setStatus(String status) {
            super.setStatus(status);
            return this;
        }

        @Override
        public R5 setRelatedMedicationKnowledge(List<RelatedMedicationKnowledge> relatedMedicationKnowledge) {
            super.setRelatedMedicationKnowledge(relatedMedicationKnowledge);
            return this;
        }

        @Override
        public R5 setAssociatedMedication(List<Reference> associatedMedication) {
            super.setAssociatedMedication(associatedMedication);
            return this;
        }

        @Override
        public R5 setProductType(List<CodeableConcept> productType) {
            super.setProductType(productType);
            return this;
        }

        @Override
        public R5 setMonograph(List<Monograph> monograph) {
            super.setMonograph(monograph);
            return this;
        }

        @Override
        public R5 setPreparationInstruction(String preparationInstruction) {
            super.setPreparationInstruction(preparationInstruction);
            return this;
        }

        @Override
        public R5 setMonitoringProgram(List<MonitoringProgram> monitoringProgram) {
            super.setMonitoringProgram(monitoringProgram);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"effectiveDate", "type", "source", "costMoney", "costCodeableConcept"})
        public static class Cost extends MedicationKnowledge.Cost {
            private List<Period> effectiveDate;

            private Money costMoney;

            private CodeableConcept costCodeableConcept;

            @Override
            public Cost setType(CodeableConcept type) {
                super.setType(type);
                return this;
            }

            @Override
            public Cost setSource(String source) {
                super.setSource(source);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class IndicationGuideline extends BackboneElement {
            private List<CodeableReference> indication;

            private List<DosingGuideline> dosingGuideline;

            @Getter
            @Setter
            @Accessors(chain = true)
            public static class DosingGuideline extends BackboneElement {
                private CodeableConcept treatmentIntent;

                private List<Dosage> dosage;

                private CodeableConcept administrationTreatment;

                private List<PatientCharacteristic> patientCharacteristic;

                @Getter
                @Setter
                @Accessors(chain = true)
                public static class Dosage extends BackboneElement {
                    private CodeableConcept type;

                    private List<org.helex.forge.datatype.Dosage> dosage;
                }

                @Getter
                @Setter
                @Accessors(chain = true)
                public static class PatientCharacteristic extends BackboneElement {
                    private CodeableConcept type;

                    private CodeableConcept valueCodeableConcept;

                    private Quantity valueQuantity;

                    private Range valueRange;
                }
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"type", "sourceString", "sourceUri", "classification"})
        public static class MedicineClassification extends MedicationKnowledge.MedicineClassification {
            private String sourceString;

            private String sourceUri;

            @Override
            public MedicineClassification setType(CodeableConcept type) {
                super.setType(type);
                return this;
            }

            @Override
            public MedicineClassification setClassification(List<CodeableConcept> classification) {
                super.setClassification(classification);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Packaging extends BackboneElement {
            private List<Cost> cost;

            private Reference packagedProduct;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class StorageGuideline extends BackboneElement {
            private String reference;

            private List<Annotation> note;

            private Duration stabilityDuration;

            private List<EnvironmentalSetting> environmentalSetting;

            @Getter
            @Setter
            @Accessors(chain = true)
            public static class EnvironmentalSetting extends BackboneElement {
                private CodeableConcept type;

                private Quantity valueQuantity;

                private Range valueRange;

                private CodeableConcept valueCodeableConcept;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"regulatoryAuthority", "substitution", "schedule", "maxDispense"})
        public static class Regulatory extends MedicationKnowledge.Regulatory {
            private List<CodeableConcept> schedule;

            @Override
            public Regulatory setRegulatoryAuthority(Reference regulatoryAuthority) {
                super.setRegulatoryAuthority(regulatoryAuthority);
                return this;
            }

            @Override
            public Regulatory setSubstitution(List<MedicationKnowledge.Regulatory.Substitution> substitution) {
                super.setSubstitution(substitution);
                return this;
            }

            @Override
            public Regulatory setMaxDispense(MedicationKnowledge.Regulatory.MaxDispense maxDispense) {
                super.setMaxDispense(maxDispense);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Definitional extends BackboneElement {
            private List<Reference> definition;

            private CodeableConcept doseForm;

            private List<CodeableConcept> intendedRoute;

            private List<Ingredient> ingredient;

            private List<DrugCharacteristic> drugCharacteristic;

            @Getter
            @Setter
            @Accessors(chain = true)
            public static class Ingredient extends BackboneElement {
                private CodeableReference item;

                private CodeableConcept type;

                private Ratio strengthRatio;

                private CodeableConcept strengthCodeableConcept;

                private Quantity strengthQuantity;
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            public static class DrugCharacteristic extends BackboneElement {
                private CodeableConcept type;

                private CodeableConcept valueCodeableConcept;

                private String valueString;

                private Quantity valueQuantity;

                private String valueBase64Binary;

                private Attachment valueAttachment;
            }
        }
    }
}
