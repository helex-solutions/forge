package org.helex.forge.resource;

import java.time.OffsetDateTime;
import java.util.List;
import javax.annotation.processing.Generated;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Annotation;
import org.helex.forge.datatype.BackboneElement;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.datatype.CodeableReference;
import org.helex.forge.datatype.Identifier;
import org.helex.forge.datatype.Quantity;
import org.helex.forge.datatype.Ratio;
import org.helex.forge.datatype.Reference;
import org.helex.forge.datatype.Timing;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

@Getter
@Setter
@Accessors(chain = true)
@Generated("forge-gen")
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/NutritionOrder")
public abstract class NutritionOrder extends DomainResource {
    private List<Identifier> identifier;

    private String status;

    private String intent;

    private Reference encounter;

    private OffsetDateTime dateTime;

    private List<Reference> allergyIntolerance;

    private List<CodeableConcept> foodPreferenceModifier;

    private List<CodeableConcept> excludeFoodModifier;

    private List<Annotation> note;

    public abstract OralDiet getOralDiet();

    public abstract List<? extends Supplement> getSupplement();

    public abstract EnteralFormula getEnteralFormula();

    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class OralDiet extends BackboneElement {
        private List<CodeableConcept> type;

        private List<Nutrient> nutrient;

        private String instruction;

        public abstract List<? extends Texture> getTexture();

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Nutrient extends BackboneElement {
            private CodeableConcept modifier;

            private Quantity amount;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public abstract static class Texture extends BackboneElement {
            private CodeableConcept modifier;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class Supplement extends BackboneElement {
        private String productName;

        private Quantity quantity;

        private String instruction;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class EnteralFormula extends BackboneElement {
        private Quantity caloricDensity;

        private String administrationInstruction;

        public abstract List<? extends Administration> getAdministration();

        @Getter
        @Setter
        @Accessors(chain = true)
        public abstract static class Administration extends BackboneElement {
            private Quantity quantity;

            private Quantity rateQuantity;

            private Ratio rateRatio;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/NutritionOrder", fhirVersion = "4.0.1")
    @ElementOrder({
        "identifier",
        "instantiatesCanonical",
        "instantiatesUri",
        "instantiates",
        "status",
        "intent",
        "patient",
        "encounter",
        "dateTime",
        "orderer",
        "allergyIntolerance",
        "foodPreferenceModifier",
        "excludeFoodModifier",
        "oralDiet",
        "supplement",
        "enteralFormula",
        "note"
    })
    public static class R4 extends NutritionOrder {
        private List<String> instantiatesCanonical;

        private List<String> instantiatesUri;

        private List<String> instantiates;

        private Reference patient;

        private Reference orderer;

        private OralDiet oralDiet;

        private List<Supplement> supplement;

        private EnteralFormula enteralFormula;

        @Override
        public R4 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
            return this;
        }

        @Override
        public R4 setStatus(String status) {
            super.setStatus(status);
            return this;
        }

        @Override
        public R4 setIntent(String intent) {
            super.setIntent(intent);
            return this;
        }

        @Override
        public R4 setEncounter(Reference encounter) {
            super.setEncounter(encounter);
            return this;
        }

        @Override
        public R4 setDateTime(OffsetDateTime dateTime) {
            super.setDateTime(dateTime);
            return this;
        }

        @Override
        public R4 setAllergyIntolerance(List<Reference> allergyIntolerance) {
            super.setAllergyIntolerance(allergyIntolerance);
            return this;
        }

        @Override
        public R4 setFoodPreferenceModifier(List<CodeableConcept> foodPreferenceModifier) {
            super.setFoodPreferenceModifier(foodPreferenceModifier);
            return this;
        }

        @Override
        public R4 setExcludeFoodModifier(List<CodeableConcept> excludeFoodModifier) {
            super.setExcludeFoodModifier(excludeFoodModifier);
            return this;
        }

        @Override
        public R4 setNote(List<Annotation> note) {
            super.setNote(note);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"type", "schedule", "nutrient", "texture", "fluidConsistencyType", "instruction"})
        public static class OralDiet extends NutritionOrder.OralDiet {
            private List<Timing> schedule;

            private List<Texture> texture;

            private List<CodeableConcept> fluidConsistencyType;

            @Override
            public OralDiet setType(List<CodeableConcept> type) {
                super.setType(type);
                return this;
            }

            @Override
            public OralDiet setNutrient(List<NutritionOrder.OralDiet.Nutrient> nutrient) {
                super.setNutrient(nutrient);
                return this;
            }

            @Override
            public OralDiet setInstruction(String instruction) {
                super.setInstruction(instruction);
                return this;
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            @ElementOrder({"modifier", "foodType"})
            public static class Texture extends NutritionOrder.OralDiet.Texture {
                private CodeableConcept foodType;

                @Override
                public Texture setModifier(CodeableConcept modifier) {
                    super.setModifier(modifier);
                    return this;
                }
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"type", "productName", "schedule", "quantity", "instruction"})
        public static class Supplement extends NutritionOrder.Supplement {
            private CodeableConcept type;

            private List<Timing> schedule;

            @Override
            public Supplement setProductName(String productName) {
                super.setProductName(productName);
                return this;
            }

            @Override
            public Supplement setQuantity(Quantity quantity) {
                super.setQuantity(quantity);
                return this;
            }

            @Override
            public Supplement setInstruction(String instruction) {
                super.setInstruction(instruction);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({
            "baseFormulaType",
            "baseFormulaProductName",
            "additiveType",
            "additiveProductName",
            "caloricDensity",
            "routeofAdministration",
            "administration",
            "maxVolumeToDeliver",
            "administrationInstruction"
        })
        public static class EnteralFormula extends NutritionOrder.EnteralFormula {
            private CodeableConcept baseFormulaType;

            private String baseFormulaProductName;

            private CodeableConcept additiveType;

            private String additiveProductName;

            private CodeableConcept routeofAdministration;

            private List<Administration> administration;

            private Quantity maxVolumeToDeliver;

            @Override
            public EnteralFormula setCaloricDensity(Quantity caloricDensity) {
                super.setCaloricDensity(caloricDensity);
                return this;
            }

            @Override
            public EnteralFormula setAdministrationInstruction(String administrationInstruction) {
                super.setAdministrationInstruction(administrationInstruction);
                return this;
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            @ElementOrder({"schedule", "quantity", "rateQuantity", "rateRatio"})
            public static class Administration extends NutritionOrder.EnteralFormula.Administration {
                private Timing schedule;

                @Override
                public Administration setQuantity(Quantity quantity) {
                    super.setQuantity(quantity);
                    return this;
                }

                @Override
                public Administration setRateQuantity(Quantity rateQuantity) {
                    super.setRateQuantity(rateQuantity);
                    return this;
                }

                @Override
                public Administration setRateRatio(Ratio rateRatio) {
                    super.setRateRatio(rateRatio);
                    return this;
                }
            }
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/NutritionOrder", fhirVersion = "5.0.0")
    @ElementOrder({
        "identifier",
        "instantiatesCanonical",
        "instantiatesUri",
        "instantiates",
        "basedOn",
        "groupIdentifier",
        "status",
        "intent",
        "priority",
        "subject",
        "encounter",
        "supportingInformation",
        "dateTime",
        "orderer",
        "performer",
        "allergyIntolerance",
        "foodPreferenceModifier",
        "excludeFoodModifier",
        "outsideFoodAllowed",
        "oralDiet",
        "supplement",
        "enteralFormula",
        "note"
    })
    public static class R5 extends NutritionOrder {
        private List<String> instantiatesCanonical;

        private List<String> instantiatesUri;

        private List<String> instantiates;

        private List<Reference> basedOn;

        private Identifier groupIdentifier;

        private String priority;

        private Reference subject;

        private List<Reference> supportingInformation;

        private Reference orderer;

        private List<CodeableReference> performer;

        private Boolean outsideFoodAllowed;

        private OralDiet oralDiet;

        private List<Supplement> supplement;

        private EnteralFormula enteralFormula;

        @Override
        public R5 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
            return this;
        }

        @Override
        public R5 setStatus(String status) {
            super.setStatus(status);
            return this;
        }

        @Override
        public R5 setIntent(String intent) {
            super.setIntent(intent);
            return this;
        }

        @Override
        public R5 setEncounter(Reference encounter) {
            super.setEncounter(encounter);
            return this;
        }

        @Override
        public R5 setDateTime(OffsetDateTime dateTime) {
            super.setDateTime(dateTime);
            return this;
        }

        @Override
        public R5 setAllergyIntolerance(List<Reference> allergyIntolerance) {
            super.setAllergyIntolerance(allergyIntolerance);
            return this;
        }

        @Override
        public R5 setFoodPreferenceModifier(List<CodeableConcept> foodPreferenceModifier) {
            super.setFoodPreferenceModifier(foodPreferenceModifier);
            return this;
        }

        @Override
        public R5 setExcludeFoodModifier(List<CodeableConcept> excludeFoodModifier) {
            super.setExcludeFoodModifier(excludeFoodModifier);
            return this;
        }

        @Override
        public R5 setNote(List<Annotation> note) {
            super.setNote(note);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"type", "schedule", "nutrient", "texture", "fluidConsistencyType", "instruction"})
        public static class OralDiet extends NutritionOrder.OralDiet {
            private Schedule schedule;

            private List<Texture> texture;

            private List<CodeableConcept> fluidConsistencyType;

            @Override
            public OralDiet setType(List<CodeableConcept> type) {
                super.setType(type);
                return this;
            }

            @Override
            public OralDiet setNutrient(List<NutritionOrder.OralDiet.Nutrient> nutrient) {
                super.setNutrient(nutrient);
                return this;
            }

            @Override
            public OralDiet setInstruction(String instruction) {
                super.setInstruction(instruction);
                return this;
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            public static class Schedule extends BackboneElement {
                private List<Timing> timing;

                private Boolean asNeeded;

                private CodeableConcept asNeededFor;
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            @ElementOrder({"modifier", "foodType"})
            public static class Texture extends NutritionOrder.OralDiet.Texture {
                private CodeableConcept foodType;

                @Override
                public Texture setModifier(CodeableConcept modifier) {
                    super.setModifier(modifier);
                    return this;
                }
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"type", "productName", "schedule", "quantity", "instruction"})
        public static class Supplement extends NutritionOrder.Supplement {
            private CodeableReference type;

            private Schedule schedule;

            @Override
            public Supplement setProductName(String productName) {
                super.setProductName(productName);
                return this;
            }

            @Override
            public Supplement setQuantity(Quantity quantity) {
                super.setQuantity(quantity);
                return this;
            }

            @Override
            public Supplement setInstruction(String instruction) {
                super.setInstruction(instruction);
                return this;
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            public static class Schedule extends BackboneElement {
                private List<Timing> timing;

                private Boolean asNeeded;

                private CodeableConcept asNeededFor;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({
            "baseFormulaType",
            "baseFormulaProductName",
            "deliveryDevice",
            "additive",
            "caloricDensity",
            "routeOfAdministration",
            "administration",
            "maxVolumeToDeliver",
            "administrationInstruction"
        })
        public static class EnteralFormula extends NutritionOrder.EnteralFormula {
            private CodeableReference baseFormulaType;

            private String baseFormulaProductName;

            private List<CodeableReference> deliveryDevice;

            private List<Additive> additive;

            private CodeableConcept routeOfAdministration;

            private List<Administration> administration;

            private Quantity maxVolumeToDeliver;

            @Override
            public EnteralFormula setCaloricDensity(Quantity caloricDensity) {
                super.setCaloricDensity(caloricDensity);
                return this;
            }

            @Override
            public EnteralFormula setAdministrationInstruction(String administrationInstruction) {
                super.setAdministrationInstruction(administrationInstruction);
                return this;
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            public static class Additive extends BackboneElement {
                private CodeableReference type;

                private String productName;

                private Quantity quantity;
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            @ElementOrder({"schedule", "quantity", "rateQuantity", "rateRatio"})
            public static class Administration extends NutritionOrder.EnteralFormula.Administration {
                private Schedule schedule;

                @Override
                public Administration setQuantity(Quantity quantity) {
                    super.setQuantity(quantity);
                    return this;
                }

                @Override
                public Administration setRateQuantity(Quantity rateQuantity) {
                    super.setRateQuantity(rateQuantity);
                    return this;
                }

                @Override
                public Administration setRateRatio(Ratio rateRatio) {
                    super.setRateRatio(rateRatio);
                    return this;
                }

                @Getter
                @Setter
                @Accessors(chain = true)
                public static class Schedule extends BackboneElement {
                    private List<Timing> timing;

                    private Boolean asNeeded;

                    private CodeableConcept asNeededFor;
                }
            }
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/NutritionOrder", fhirVersion = "6.0.0-snapshot1")
    @ElementOrder({
        "identifier",
        "basedOn",
        "groupIdentifier",
        "status",
        "intent",
        "priority",
        "subject",
        "encounter",
        "supportingInformation",
        "dateTime",
        "requester",
        "performer",
        "allergyIntolerance",
        "foodPreferenceModifier",
        "excludeFoodModifier",
        "outsideFoodAllowed",
        "oralDiet",
        "supplement",
        "enteralFormula",
        "additive",
        "note"
    })
    public static class R6 extends NutritionOrder {
        private List<Reference> basedOn;

        private Identifier groupIdentifier;

        private String priority;

        private Reference subject;

        private List<Reference> supportingInformation;

        private Reference requester;

        private List<CodeableReference> performer;

        private Boolean outsideFoodAllowed;

        private OralDiet oralDiet;

        private List<Supplement> supplement;

        private EnteralFormula enteralFormula;

        private List<Additive> additive;

        @Override
        public R6 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
            return this;
        }

        @Override
        public R6 setStatus(String status) {
            super.setStatus(status);
            return this;
        }

        @Override
        public R6 setIntent(String intent) {
            super.setIntent(intent);
            return this;
        }

        @Override
        public R6 setEncounter(Reference encounter) {
            super.setEncounter(encounter);
            return this;
        }

        @Override
        public R6 setDateTime(OffsetDateTime dateTime) {
            super.setDateTime(dateTime);
            return this;
        }

        @Override
        public R6 setAllergyIntolerance(List<Reference> allergyIntolerance) {
            super.setAllergyIntolerance(allergyIntolerance);
            return this;
        }

        @Override
        public R6 setFoodPreferenceModifier(List<CodeableConcept> foodPreferenceModifier) {
            super.setFoodPreferenceModifier(foodPreferenceModifier);
            return this;
        }

        @Override
        public R6 setExcludeFoodModifier(List<CodeableConcept> excludeFoodModifier) {
            super.setExcludeFoodModifier(excludeFoodModifier);
            return this;
        }

        @Override
        public R6 setNote(List<Annotation> note) {
            super.setNote(note);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"type", "schedule", "nutrient", "texture", "instruction", "caloricDensity"})
        public static class OralDiet extends NutritionOrder.OralDiet {
            private Schedule schedule;

            private List<Texture> texture;

            private Quantity caloricDensity;

            @Override
            public OralDiet setType(List<CodeableConcept> type) {
                super.setType(type);
                return this;
            }

            @Override
            public OralDiet setNutrient(List<NutritionOrder.OralDiet.Nutrient> nutrient) {
                super.setNutrient(nutrient);
                return this;
            }

            @Override
            public OralDiet setInstruction(String instruction) {
                super.setInstruction(instruction);
                return this;
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            public static class Schedule extends BackboneElement {
                private List<Timing> timing;

                private Boolean asNeeded;

                private CodeableConcept asNeededFor;
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            @ElementOrder({"modifier", "type"})
            public static class Texture extends NutritionOrder.OralDiet.Texture {
                private CodeableConcept type;

                @Override
                public Texture setModifier(CodeableConcept modifier) {
                    super.setModifier(modifier);
                    return this;
                }
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"type", "productName", "schedule", "quantity", "instruction", "caloricDensity"})
        public static class Supplement extends NutritionOrder.Supplement {
            private CodeableReference type;

            private Schedule schedule;

            private Quantity caloricDensity;

            @Override
            public Supplement setProductName(String productName) {
                super.setProductName(productName);
                return this;
            }

            @Override
            public Supplement setQuantity(Quantity quantity) {
                super.setQuantity(quantity);
                return this;
            }

            @Override
            public Supplement setInstruction(String instruction) {
                super.setInstruction(instruction);
                return this;
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            public static class Schedule extends BackboneElement {
                private List<Timing> timing;

                private Boolean asNeeded;

                private CodeableConcept asNeededFor;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({
            "type",
            "productName",
            "deliveryDeviceCodeableConcept",
            "deliveryDeviceCanonical",
            "caloricDensity",
            "routeOfAdministration",
            "administration",
            "maxVolumeToAdminister",
            "administrationInstruction"
        })
        public static class EnteralFormula extends NutritionOrder.EnteralFormula {
            private List<CodeableReference> type;

            private String productName;

            private CodeableConcept deliveryDeviceCodeableConcept;

            private String deliveryDeviceCanonical;

            private List<CodeableConcept> routeOfAdministration;

            private List<Administration> administration;

            private Quantity maxVolumeToAdminister;

            @Override
            public EnteralFormula setCaloricDensity(Quantity caloricDensity) {
                super.setCaloricDensity(caloricDensity);
                return this;
            }

            @Override
            public EnteralFormula setAdministrationInstruction(String administrationInstruction) {
                super.setAdministrationInstruction(administrationInstruction);
                return this;
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            @ElementOrder({"schedule", "quantity", "rateQuantity", "rateRatio"})
            public static class Administration extends NutritionOrder.EnteralFormula.Administration {
                private Schedule schedule;

                @Override
                public Administration setQuantity(Quantity quantity) {
                    super.setQuantity(quantity);
                    return this;
                }

                @Override
                public Administration setRateQuantity(Quantity rateQuantity) {
                    super.setRateQuantity(rateQuantity);
                    return this;
                }

                @Override
                public Administration setRateRatio(Ratio rateRatio) {
                    super.setRateRatio(rateRatio);
                    return this;
                }

                @Getter
                @Setter
                @Accessors(chain = true)
                public static class Schedule extends BackboneElement {
                    private List<Timing> timing;

                    private Boolean asNeeded;

                    private CodeableConcept asNeededFor;
                }
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Additive extends BackboneElement {
            private CodeableReference modularType;

            private String productName;

            private Quantity quantity;

            private List<CodeableConcept> routeOfAdministration;
        }
    }
}
