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
import org.helex.forge.datatype.Duration;
import org.helex.forge.datatype.Identifier;
import org.helex.forge.datatype.Period;
import org.helex.forge.datatype.Quantity;
import org.helex.forge.datatype.Reference;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

@Getter
@Setter
@Accessors(chain = true)
@Generated("forge-gen")
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Specimen")
public abstract class Specimen extends DomainResource {
    private List<Identifier> identifier;

    private String status;

    private CodeableConcept type;

    private Reference subject;

    private OffsetDateTime receivedTime;

    private List<Reference> parent;

    private List<Reference> request;

    private List<CodeableConcept> condition;

    private List<Annotation> note;

    public abstract Collection getCollection();

    public abstract List<? extends Processing> getProcessing();

    public abstract List<? extends Container> getContainer();

    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class Collection extends BackboneElement {
        private Reference collector;

        private OffsetDateTime collectedDateTime;

        private Period collectedPeriod;

        private Duration duration;

        private Quantity quantity;

        private CodeableConcept method;

        private CodeableConcept fastingStatusCodeableConcept;

        private Duration fastingStatusDuration;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class Processing extends BackboneElement {
        private String description;

        private OffsetDateTime timeDateTime;

        private Period timePeriod;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class Container extends BackboneElement {
        private Quantity specimenQuantity;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Specimen", fhirVersion = "4.0.1")
    @ElementOrder({
        "identifier",
        "accessionIdentifier",
        "status",
        "type",
        "subject",
        "receivedTime",
        "parent",
        "request",
        "collection",
        "processing",
        "container",
        "condition",
        "note"
    })
    public static class R4 extends Specimen {
        private Identifier accessionIdentifier;

        private Collection collection;

        private List<Processing> processing;

        private List<Container> container;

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
        public R4 setType(CodeableConcept type) {
            super.setType(type);
            return this;
        }

        @Override
        public R4 setSubject(Reference subject) {
            super.setSubject(subject);
            return this;
        }

        @Override
        public R4 setReceivedTime(OffsetDateTime receivedTime) {
            super.setReceivedTime(receivedTime);
            return this;
        }

        @Override
        public R4 setParent(List<Reference> parent) {
            super.setParent(parent);
            return this;
        }

        @Override
        public R4 setRequest(List<Reference> request) {
            super.setRequest(request);
            return this;
        }

        @Override
        public R4 setCondition(List<CodeableConcept> condition) {
            super.setCondition(condition);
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
        @ElementOrder({
            "collector",
            "collectedDateTime",
            "collectedPeriod",
            "duration",
            "quantity",
            "method",
            "bodySite",
            "fastingStatusCodeableConcept",
            "fastingStatusDuration"
        })
        public static class Collection extends Specimen.Collection {
            private CodeableConcept bodySite;

            @Override
            public Collection setCollector(Reference collector) {
                super.setCollector(collector);
                return this;
            }

            @Override
            public Collection setCollectedDateTime(OffsetDateTime collectedDateTime) {
                super.setCollectedDateTime(collectedDateTime);
                return this;
            }

            @Override
            public Collection setCollectedPeriod(Period collectedPeriod) {
                super.setCollectedPeriod(collectedPeriod);
                return this;
            }

            @Override
            public Collection setDuration(Duration duration) {
                super.setDuration(duration);
                return this;
            }

            @Override
            public Collection setQuantity(Quantity quantity) {
                super.setQuantity(quantity);
                return this;
            }

            @Override
            public Collection setMethod(CodeableConcept method) {
                super.setMethod(method);
                return this;
            }

            @Override
            public Collection setFastingStatusCodeableConcept(CodeableConcept fastingStatusCodeableConcept) {
                super.setFastingStatusCodeableConcept(fastingStatusCodeableConcept);
                return this;
            }

            @Override
            public Collection setFastingStatusDuration(Duration fastingStatusDuration) {
                super.setFastingStatusDuration(fastingStatusDuration);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"description", "procedure", "additive", "timeDateTime", "timePeriod"})
        public static class Processing extends Specimen.Processing {
            private CodeableConcept procedure;

            private List<Reference> additive;

            @Override
            public Processing setDescription(String description) {
                super.setDescription(description);
                return this;
            }

            @Override
            public Processing setTimeDateTime(OffsetDateTime timeDateTime) {
                super.setTimeDateTime(timeDateTime);
                return this;
            }

            @Override
            public Processing setTimePeriod(Period timePeriod) {
                super.setTimePeriod(timePeriod);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({
            "identifier",
            "description",
            "type",
            "capacity",
            "specimenQuantity",
            "additiveCodeableConcept",
            "additiveReference"
        })
        public static class Container extends Specimen.Container {
            private List<Identifier> identifier;

            private String description;

            private CodeableConcept type;

            private Quantity capacity;

            private CodeableConcept additiveCodeableConcept;

            private Reference additiveReference;

            @Override
            public Container setSpecimenQuantity(Quantity specimenQuantity) {
                super.setSpecimenQuantity(specimenQuantity);
                return this;
            }
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Specimen", fhirVersion = "5.0.0")
    @ElementOrder({
        "identifier",
        "accessionIdentifier",
        "status",
        "type",
        "subject",
        "receivedTime",
        "parent",
        "request",
        "combined",
        "role",
        "feature",
        "collection",
        "processing",
        "container",
        "condition",
        "note"
    })
    public static class R5 extends Specimen {
        private Identifier accessionIdentifier;

        private String combined;

        private List<CodeableConcept> role;

        private List<Feature> feature;

        private Collection collection;

        private List<Processing> processing;

        private List<Container> container;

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
        public R5 setType(CodeableConcept type) {
            super.setType(type);
            return this;
        }

        @Override
        public R5 setSubject(Reference subject) {
            super.setSubject(subject);
            return this;
        }

        @Override
        public R5 setReceivedTime(OffsetDateTime receivedTime) {
            super.setReceivedTime(receivedTime);
            return this;
        }

        @Override
        public R5 setParent(List<Reference> parent) {
            super.setParent(parent);
            return this;
        }

        @Override
        public R5 setRequest(List<Reference> request) {
            super.setRequest(request);
            return this;
        }

        @Override
        public R5 setCondition(List<CodeableConcept> condition) {
            super.setCondition(condition);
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
        public static class Feature extends BackboneElement {
            private CodeableConcept type;

            private String description;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({
            "collector",
            "collectedDateTime",
            "collectedPeriod",
            "duration",
            "quantity",
            "method",
            "device",
            "procedure",
            "bodySite",
            "fastingStatusCodeableConcept",
            "fastingStatusDuration"
        })
        public static class Collection extends Specimen.Collection {
            private CodeableReference device;

            private Reference procedure;

            private CodeableReference bodySite;

            @Override
            public Collection setCollector(Reference collector) {
                super.setCollector(collector);
                return this;
            }

            @Override
            public Collection setCollectedDateTime(OffsetDateTime collectedDateTime) {
                super.setCollectedDateTime(collectedDateTime);
                return this;
            }

            @Override
            public Collection setCollectedPeriod(Period collectedPeriod) {
                super.setCollectedPeriod(collectedPeriod);
                return this;
            }

            @Override
            public Collection setDuration(Duration duration) {
                super.setDuration(duration);
                return this;
            }

            @Override
            public Collection setQuantity(Quantity quantity) {
                super.setQuantity(quantity);
                return this;
            }

            @Override
            public Collection setMethod(CodeableConcept method) {
                super.setMethod(method);
                return this;
            }

            @Override
            public Collection setFastingStatusCodeableConcept(CodeableConcept fastingStatusCodeableConcept) {
                super.setFastingStatusCodeableConcept(fastingStatusCodeableConcept);
                return this;
            }

            @Override
            public Collection setFastingStatusDuration(Duration fastingStatusDuration) {
                super.setFastingStatusDuration(fastingStatusDuration);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"description", "method", "additive", "timeDateTime", "timePeriod"})
        public static class Processing extends Specimen.Processing {
            private CodeableConcept method;

            private List<Reference> additive;

            @Override
            public Processing setDescription(String description) {
                super.setDescription(description);
                return this;
            }

            @Override
            public Processing setTimeDateTime(OffsetDateTime timeDateTime) {
                super.setTimeDateTime(timeDateTime);
                return this;
            }

            @Override
            public Processing setTimePeriod(Period timePeriod) {
                super.setTimePeriod(timePeriod);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"device", "location", "specimenQuantity"})
        public static class Container extends Specimen.Container {
            private Reference device;

            private Reference location;

            @Override
            public Container setSpecimenQuantity(Quantity specimenQuantity) {
                super.setSpecimenQuantity(specimenQuantity);
                return this;
            }
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Specimen", fhirVersion = "6.0.0-snapshot1")
    @ElementOrder({
        "identifier",
        "status",
        "type",
        "subject",
        "focus",
        "receivedTime",
        "parent",
        "request",
        "combined",
        "role",
        "feature",
        "collection",
        "processing",
        "container",
        "condition",
        "note"
    })
    public static class R6 extends Specimen {
        private Reference focus;

        private String combined;

        private List<CodeableConcept> role;

        private List<Feature> feature;

        private Collection collection;

        private List<Processing> processing;

        private List<Container> container;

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
        public R6 setType(CodeableConcept type) {
            super.setType(type);
            return this;
        }

        @Override
        public R6 setSubject(Reference subject) {
            super.setSubject(subject);
            return this;
        }

        @Override
        public R6 setReceivedTime(OffsetDateTime receivedTime) {
            super.setReceivedTime(receivedTime);
            return this;
        }

        @Override
        public R6 setParent(List<Reference> parent) {
            super.setParent(parent);
            return this;
        }

        @Override
        public R6 setRequest(List<Reference> request) {
            super.setRequest(request);
            return this;
        }

        @Override
        public R6 setCondition(List<CodeableConcept> condition) {
            super.setCondition(condition);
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
        public static class Feature extends BackboneElement {
            private CodeableConcept type;

            private String description;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({
            "collector",
            "collectedDateTime",
            "collectedPeriod",
            "duration",
            "quantity",
            "method",
            "device",
            "procedure",
            "bodyStructure",
            "fastingStatusCodeableConcept",
            "fastingStatusDuration"
        })
        public static class Collection extends Specimen.Collection {
            private CodeableReference device;

            private Reference procedure;

            private List<CodeableReference> bodyStructure;

            @Override
            public Collection setCollector(Reference collector) {
                super.setCollector(collector);
                return this;
            }

            @Override
            public Collection setCollectedDateTime(OffsetDateTime collectedDateTime) {
                super.setCollectedDateTime(collectedDateTime);
                return this;
            }

            @Override
            public Collection setCollectedPeriod(Period collectedPeriod) {
                super.setCollectedPeriod(collectedPeriod);
                return this;
            }

            @Override
            public Collection setDuration(Duration duration) {
                super.setDuration(duration);
                return this;
            }

            @Override
            public Collection setQuantity(Quantity quantity) {
                super.setQuantity(quantity);
                return this;
            }

            @Override
            public Collection setMethod(CodeableConcept method) {
                super.setMethod(method);
                return this;
            }

            @Override
            public Collection setFastingStatusCodeableConcept(CodeableConcept fastingStatusCodeableConcept) {
                super.setFastingStatusCodeableConcept(fastingStatusCodeableConcept);
                return this;
            }

            @Override
            public Collection setFastingStatusDuration(Duration fastingStatusDuration) {
                super.setFastingStatusDuration(fastingStatusDuration);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({
            "description",
            "method",
            "performer",
            "device",
            "additive",
            "timeDateTime",
            "timePeriod",
            "timeDuration"
        })
        public static class Processing extends Specimen.Processing {
            private CodeableConcept method;

            private Reference performer;

            private CodeableReference device;

            private List<Additive> additive;

            private Duration timeDuration;

            @Override
            public Processing setDescription(String description) {
                super.setDescription(description);
                return this;
            }

            @Override
            public Processing setTimeDateTime(OffsetDateTime timeDateTime) {
                super.setTimeDateTime(timeDateTime);
                return this;
            }

            @Override
            public Processing setTimePeriod(Period timePeriod) {
                super.setTimePeriod(timePeriod);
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

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"device", "specimenQuantity"})
        public static class Container extends Specimen.Container {
            private CodeableReference device;

            @Override
            public Container setSpecimenQuantity(Quantity specimenQuantity) {
                super.setSpecimenQuantity(specimenQuantity);
                return this;
            }
        }
    }
}
