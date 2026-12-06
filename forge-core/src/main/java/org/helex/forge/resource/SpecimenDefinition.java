package org.helex.forge.resource;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.List;
import javax.annotation.processing.Generated;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.BackboneElement;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.datatype.CodeableReference;
import org.helex.forge.datatype.Coding;
import org.helex.forge.datatype.ContactDetail;
import org.helex.forge.datatype.Duration;
import org.helex.forge.datatype.Identifier;
import org.helex.forge.datatype.Period;
import org.helex.forge.datatype.Quantity;
import org.helex.forge.datatype.Range;
import org.helex.forge.datatype.Reference;
import org.helex.forge.datatype.UsageContext;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

@Getter
@Setter
@Accessors(chain = true)
@Generated("forge-gen")
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/SpecimenDefinition")
public abstract class SpecimenDefinition extends DomainResource {
    private CodeableConcept typeCollected;

    private List<CodeableConcept> patientPreparation;

    private String timeAspect;

    private List<CodeableConcept> collection;

    public abstract List<? extends TypeTested> getTypeTested();

    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class TypeTested extends BackboneElement {
        private Boolean isDerived;

        private CodeableConcept type;

        private String preference;

        private String requirement;

        private Duration retentionTime;

        private List<CodeableConcept> rejectionCriterion;

        private List<Handling> handling;

        public abstract Container getContainer();

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Handling extends BackboneElement {
            private CodeableConcept temperatureQualifier;

            private Range temperatureRange;

            private Duration maxDuration;

            private String instruction;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public abstract static class Container extends BackboneElement {
            private Quantity minimumVolumeQuantity;

            private String minimumVolumeString;

            private String preparation;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/SpecimenDefinition", fhirVersion = "4.0.1")
    @ElementOrder({"identifier", "typeCollected", "patientPreparation", "timeAspect", "collection", "typeTested"})
    public static class R4 extends SpecimenDefinition {
        private Identifier identifier;

        private List<TypeTested> typeTested;

        @Override
        public R4 setTypeCollected(CodeableConcept typeCollected) {
            super.setTypeCollected(typeCollected);
            return this;
        }

        @Override
        public R4 setPatientPreparation(List<CodeableConcept> patientPreparation) {
            super.setPatientPreparation(patientPreparation);
            return this;
        }

        @Override
        public R4 setTimeAspect(String timeAspect) {
            super.setTimeAspect(timeAspect);
            return this;
        }

        @Override
        public R4 setCollection(List<CodeableConcept> collection) {
            super.setCollection(collection);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({
            "isDerived",
            "type",
            "preference",
            "container",
            "requirement",
            "retentionTime",
            "rejectionCriterion",
            "handling"
        })
        public static class TypeTested extends SpecimenDefinition.TypeTested {
            private Container container;

            @Override
            public TypeTested setIsDerived(Boolean isDerived) {
                super.setIsDerived(isDerived);
                return this;
            }

            @Override
            public TypeTested setType(CodeableConcept type) {
                super.setType(type);
                return this;
            }

            @Override
            public TypeTested setPreference(String preference) {
                super.setPreference(preference);
                return this;
            }

            @Override
            public TypeTested setRequirement(String requirement) {
                super.setRequirement(requirement);
                return this;
            }

            @Override
            public TypeTested setRetentionTime(Duration retentionTime) {
                super.setRetentionTime(retentionTime);
                return this;
            }

            @Override
            public TypeTested setRejectionCriterion(List<CodeableConcept> rejectionCriterion) {
                super.setRejectionCriterion(rejectionCriterion);
                return this;
            }

            @Override
            public TypeTested setHandling(List<SpecimenDefinition.TypeTested.Handling> handling) {
                super.setHandling(handling);
                return this;
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            @ElementOrder({
                "material",
                "type",
                "cap",
                "description",
                "capacity",
                "minimumVolumeQuantity",
                "minimumVolumeString",
                "additive",
                "preparation"
            })
            public static class Container extends SpecimenDefinition.TypeTested.Container {
                private CodeableConcept material;

                private CodeableConcept type;

                private CodeableConcept cap;

                private String description;

                private Quantity capacity;

                private List<Additive> additive;

                @Override
                public Container setMinimumVolumeQuantity(Quantity minimumVolumeQuantity) {
                    super.setMinimumVolumeQuantity(minimumVolumeQuantity);
                    return this;
                }

                @Override
                public Container setMinimumVolumeString(String minimumVolumeString) {
                    super.setMinimumVolumeString(minimumVolumeString);
                    return this;
                }

                @Override
                public Container setPreparation(String preparation) {
                    super.setPreparation(preparation);
                    return this;
                }

                @Getter
                @Setter
                @Accessors(chain = true)
                public static class Additive extends BackboneElement {
                    private CodeableConcept additiveCodeableConcept;

                    private Reference additiveReference;
                }
            }
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/SpecimenDefinition", fhirVersion = "5.0.0")
    @ElementOrder({
        "url",
        "identifier",
        "version",
        "versionAlgorithmString",
        "versionAlgorithmCoding",
        "name",
        "title",
        "derivedFromCanonical",
        "derivedFromUri",
        "status",
        "experimental",
        "subjectCodeableConcept",
        "subjectReference",
        "date",
        "publisher",
        "contact",
        "description",
        "useContext",
        "jurisdiction",
        "purpose",
        "copyright",
        "copyrightLabel",
        "approvalDate",
        "lastReviewDate",
        "effectivePeriod",
        "typeCollected",
        "patientPreparation",
        "timeAspect",
        "collection",
        "typeTested"
    })
    public static class R5 extends SpecimenDefinition {
        private String url;

        private Identifier identifier;

        private String version;

        private String versionAlgorithmString;

        private Coding versionAlgorithmCoding;

        private String name;

        private String title;

        private List<String> derivedFromCanonical;

        private List<String> derivedFromUri;

        private String status;

        private Boolean experimental;

        private CodeableConcept subjectCodeableConcept;

        private Reference subjectReference;

        private OffsetDateTime date;

        private String publisher;

        private List<ContactDetail> contact;

        private String description;

        private List<UsageContext> useContext;

        private List<CodeableConcept> jurisdiction;

        private String purpose;

        private String copyright;

        private String copyrightLabel;

        private LocalDate approvalDate;

        private LocalDate lastReviewDate;

        private Period effectivePeriod;

        private List<TypeTested> typeTested;

        @Override
        public R5 setTypeCollected(CodeableConcept typeCollected) {
            super.setTypeCollected(typeCollected);
            return this;
        }

        @Override
        public R5 setPatientPreparation(List<CodeableConcept> patientPreparation) {
            super.setPatientPreparation(patientPreparation);
            return this;
        }

        @Override
        public R5 setTimeAspect(String timeAspect) {
            super.setTimeAspect(timeAspect);
            return this;
        }

        @Override
        public R5 setCollection(List<CodeableConcept> collection) {
            super.setCollection(collection);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({
            "isDerived",
            "type",
            "preference",
            "container",
            "requirement",
            "retentionTime",
            "singleUse",
            "rejectionCriterion",
            "handling",
            "testingDestination"
        })
        public static class TypeTested extends SpecimenDefinition.TypeTested {
            private Container container;

            private Boolean singleUse;

            private List<CodeableConcept> testingDestination;

            @Override
            public TypeTested setIsDerived(Boolean isDerived) {
                super.setIsDerived(isDerived);
                return this;
            }

            @Override
            public TypeTested setType(CodeableConcept type) {
                super.setType(type);
                return this;
            }

            @Override
            public TypeTested setPreference(String preference) {
                super.setPreference(preference);
                return this;
            }

            @Override
            public TypeTested setRequirement(String requirement) {
                super.setRequirement(requirement);
                return this;
            }

            @Override
            public TypeTested setRetentionTime(Duration retentionTime) {
                super.setRetentionTime(retentionTime);
                return this;
            }

            @Override
            public TypeTested setRejectionCriterion(List<CodeableConcept> rejectionCriterion) {
                super.setRejectionCriterion(rejectionCriterion);
                return this;
            }

            @Override
            public TypeTested setHandling(List<SpecimenDefinition.TypeTested.Handling> handling) {
                super.setHandling(handling);
                return this;
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            @ElementOrder({
                "material",
                "type",
                "cap",
                "description",
                "capacity",
                "minimumVolumeQuantity",
                "minimumVolumeString",
                "additive",
                "preparation"
            })
            public static class Container extends SpecimenDefinition.TypeTested.Container {
                private CodeableConcept material;

                private CodeableConcept type;

                private CodeableConcept cap;

                private String description;

                private Quantity capacity;

                private List<Additive> additive;

                @Override
                public Container setMinimumVolumeQuantity(Quantity minimumVolumeQuantity) {
                    super.setMinimumVolumeQuantity(minimumVolumeQuantity);
                    return this;
                }

                @Override
                public Container setMinimumVolumeString(String minimumVolumeString) {
                    super.setMinimumVolumeString(minimumVolumeString);
                    return this;
                }

                @Override
                public Container setPreparation(String preparation) {
                    super.setPreparation(preparation);
                    return this;
                }

                @Getter
                @Setter
                @Accessors(chain = true)
                public static class Additive extends BackboneElement {
                    private CodeableConcept additiveCodeableConcept;

                    private Reference additiveReference;
                }
            }
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/SpecimenDefinition", fhirVersion = "6.0.0-snapshot1")
    @ElementOrder({
        "url",
        "identifier",
        "version",
        "versionAlgorithmString",
        "versionAlgorithmCoding",
        "name",
        "title",
        "derivedFromCanonical",
        "derivedFromUri",
        "status",
        "experimental",
        "subjectReference",
        "date",
        "publisher",
        "contact",
        "description",
        "useContext",
        "jurisdiction",
        "purpose",
        "copyright",
        "copyrightLabel",
        "approvalDate",
        "lastReviewDate",
        "effectivePeriod",
        "typeCollected",
        "patientPreparation",
        "timeAspect",
        "collection",
        "typeTested"
    })
    public static class R6 extends SpecimenDefinition {
        private String url;

        private List<Identifier> identifier;

        private String version;

        private String versionAlgorithmString;

        private Coding versionAlgorithmCoding;

        private String name;

        private String title;

        private List<String> derivedFromCanonical;

        private List<String> derivedFromUri;

        private String status;

        private Boolean experimental;

        private Reference subjectReference;

        private OffsetDateTime date;

        private String publisher;

        private List<ContactDetail> contact;

        private String description;

        private List<UsageContext> useContext;

        private List<CodeableConcept> jurisdiction;

        private String purpose;

        private String copyright;

        private String copyrightLabel;

        private LocalDate approvalDate;

        private LocalDate lastReviewDate;

        private Period effectivePeriod;

        private List<TypeTested> typeTested;

        @Override
        public R6 setTypeCollected(CodeableConcept typeCollected) {
            super.setTypeCollected(typeCollected);
            return this;
        }

        @Override
        public R6 setPatientPreparation(List<CodeableConcept> patientPreparation) {
            super.setPatientPreparation(patientPreparation);
            return this;
        }

        @Override
        public R6 setTimeAspect(String timeAspect) {
            super.setTimeAspect(timeAspect);
            return this;
        }

        @Override
        public R6 setCollection(List<CodeableConcept> collection) {
            super.setCollection(collection);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({
            "isDerived",
            "type",
            "preference",
            "container",
            "requirement",
            "retentionTime",
            "singleUse",
            "rejectionCriterion",
            "handling",
            "testingDestination"
        })
        public static class TypeTested extends SpecimenDefinition.TypeTested {
            private Container container;

            private Boolean singleUse;

            private List<CodeableConcept> testingDestination;

            @Override
            public TypeTested setIsDerived(Boolean isDerived) {
                super.setIsDerived(isDerived);
                return this;
            }

            @Override
            public TypeTested setType(CodeableConcept type) {
                super.setType(type);
                return this;
            }

            @Override
            public TypeTested setPreference(String preference) {
                super.setPreference(preference);
                return this;
            }

            @Override
            public TypeTested setRequirement(String requirement) {
                super.setRequirement(requirement);
                return this;
            }

            @Override
            public TypeTested setRetentionTime(Duration retentionTime) {
                super.setRetentionTime(retentionTime);
                return this;
            }

            @Override
            public TypeTested setRejectionCriterion(List<CodeableConcept> rejectionCriterion) {
                super.setRejectionCriterion(rejectionCriterion);
                return this;
            }

            @Override
            public TypeTested setHandling(List<SpecimenDefinition.TypeTested.Handling> handling) {
                super.setHandling(handling);
                return this;
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            @ElementOrder({
                "deviceCodeableConcept",
                "deviceCanonical",
                "minimumVolumeQuantity",
                "minimumVolumeString",
                "additive",
                "preparation"
            })
            public static class Container extends SpecimenDefinition.TypeTested.Container {
                private CodeableConcept deviceCodeableConcept;

                private String deviceCanonical;

                private List<Additive> additive;

                @Override
                public Container setMinimumVolumeQuantity(Quantity minimumVolumeQuantity) {
                    super.setMinimumVolumeQuantity(minimumVolumeQuantity);
                    return this;
                }

                @Override
                public Container setMinimumVolumeString(String minimumVolumeString) {
                    super.setMinimumVolumeString(minimumVolumeString);
                    return this;
                }

                @Override
                public Container setPreparation(String preparation) {
                    super.setPreparation(preparation);
                    return this;
                }

                @Getter
                @Setter
                @Accessors(chain = true)
                public static class Additive extends BackboneElement {
                    private CodeableReference type;

                    private Quantity quantity;
                }
            }
        }
    }
}
