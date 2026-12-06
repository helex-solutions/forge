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
import org.helex.forge.datatype.Coding;
import org.helex.forge.datatype.Identifier;
import org.helex.forge.datatype.Reference;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

@Getter
@Setter
@Accessors(chain = true)
@Generated("forge-gen")
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/ImagingStudy")
public abstract class ImagingStudy extends DomainResource {
    private List<Identifier> identifier;

    private String status;

    private Reference subject;

    private Reference encounter;

    private OffsetDateTime started;

    private List<Reference> basedOn;

    private Reference referrer;

    private List<Reference> endpoint;

    private Integer numberOfSeries;

    private Integer numberOfInstances;

    private Reference location;

    private List<Annotation> note;

    private String description;

    public abstract List<? extends Series> getSeries();

    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class Series extends BackboneElement {
        private String uid;

        private Integer number;

        private String description;

        private Integer numberOfInstances;

        private List<Reference> endpoint;

        private List<Reference> specimen;

        private OffsetDateTime started;

        private List<Performer> performer;

        public abstract List<? extends Instance> getInstance();

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Performer extends BackboneElement {
            private CodeableConcept function;

            private Reference actor;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public abstract static class Instance extends BackboneElement {
            private String uid;

            private Integer number;

            private String title;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/ImagingStudy", fhirVersion = "4.0.1")
    @ElementOrder({
        "identifier",
        "status",
        "modality",
        "subject",
        "encounter",
        "started",
        "basedOn",
        "referrer",
        "interpreter",
        "endpoint",
        "numberOfSeries",
        "numberOfInstances",
        "procedureReference",
        "procedureCode",
        "location",
        "reasonCode",
        "reasonReference",
        "note",
        "description",
        "series"
    })
    public static class R4 extends ImagingStudy {
        private List<Coding> modality;

        private List<Reference> interpreter;

        private Reference procedureReference;

        private List<CodeableConcept> procedureCode;

        private List<CodeableConcept> reasonCode;

        private List<Reference> reasonReference;

        private List<Series> series;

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
        public R4 setSubject(Reference subject) {
            super.setSubject(subject);
            return this;
        }

        @Override
        public R4 setEncounter(Reference encounter) {
            super.setEncounter(encounter);
            return this;
        }

        @Override
        public R4 setStarted(OffsetDateTime started) {
            super.setStarted(started);
            return this;
        }

        @Override
        public R4 setBasedOn(List<Reference> basedOn) {
            super.setBasedOn(basedOn);
            return this;
        }

        @Override
        public R4 setReferrer(Reference referrer) {
            super.setReferrer(referrer);
            return this;
        }

        @Override
        public R4 setEndpoint(List<Reference> endpoint) {
            super.setEndpoint(endpoint);
            return this;
        }

        @Override
        public R4 setNumberOfSeries(Integer numberOfSeries) {
            super.setNumberOfSeries(numberOfSeries);
            return this;
        }

        @Override
        public R4 setNumberOfInstances(Integer numberOfInstances) {
            super.setNumberOfInstances(numberOfInstances);
            return this;
        }

        @Override
        public R4 setLocation(Reference location) {
            super.setLocation(location);
            return this;
        }

        @Override
        public R4 setNote(List<Annotation> note) {
            super.setNote(note);
            return this;
        }

        @Override
        public R4 setDescription(String description) {
            super.setDescription(description);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({
            "uid",
            "number",
            "modality",
            "description",
            "numberOfInstances",
            "endpoint",
            "bodySite",
            "laterality",
            "specimen",
            "started",
            "performer",
            "instance"
        })
        public static class Series extends ImagingStudy.Series {
            private Coding modality;

            private Coding bodySite;

            private Coding laterality;

            private List<Instance> instance;

            @Override
            public Series setUid(String uid) {
                super.setUid(uid);
                return this;
            }

            @Override
            public Series setNumber(Integer number) {
                super.setNumber(number);
                return this;
            }

            @Override
            public Series setDescription(String description) {
                super.setDescription(description);
                return this;
            }

            @Override
            public Series setNumberOfInstances(Integer numberOfInstances) {
                super.setNumberOfInstances(numberOfInstances);
                return this;
            }

            @Override
            public Series setEndpoint(List<Reference> endpoint) {
                super.setEndpoint(endpoint);
                return this;
            }

            @Override
            public Series setSpecimen(List<Reference> specimen) {
                super.setSpecimen(specimen);
                return this;
            }

            @Override
            public Series setStarted(OffsetDateTime started) {
                super.setStarted(started);
                return this;
            }

            @Override
            public Series setPerformer(List<ImagingStudy.Series.Performer> performer) {
                super.setPerformer(performer);
                return this;
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            @ElementOrder({"uid", "sopClass", "number", "title"})
            public static class Instance extends ImagingStudy.Series.Instance {
                private Coding sopClass;

                @Override
                public Instance setUid(String uid) {
                    super.setUid(uid);
                    return this;
                }

                @Override
                public Instance setNumber(Integer number) {
                    super.setNumber(number);
                    return this;
                }

                @Override
                public Instance setTitle(String title) {
                    super.setTitle(title);
                    return this;
                }
            }
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/ImagingStudy", fhirVersion = "5.0.0")
    @ElementOrder({
        "identifier",
        "status",
        "modality",
        "subject",
        "encounter",
        "started",
        "basedOn",
        "partOf",
        "referrer",
        "endpoint",
        "numberOfSeries",
        "numberOfInstances",
        "procedure",
        "location",
        "reason",
        "note",
        "description",
        "series"
    })
    public static class R5 extends ImagingStudy {
        private List<CodeableConcept> modality;

        private List<Reference> partOf;

        private List<CodeableReference> procedure;

        private List<CodeableReference> reason;

        private List<Series> series;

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
        public R5 setSubject(Reference subject) {
            super.setSubject(subject);
            return this;
        }

        @Override
        public R5 setEncounter(Reference encounter) {
            super.setEncounter(encounter);
            return this;
        }

        @Override
        public R5 setStarted(OffsetDateTime started) {
            super.setStarted(started);
            return this;
        }

        @Override
        public R5 setBasedOn(List<Reference> basedOn) {
            super.setBasedOn(basedOn);
            return this;
        }

        @Override
        public R5 setReferrer(Reference referrer) {
            super.setReferrer(referrer);
            return this;
        }

        @Override
        public R5 setEndpoint(List<Reference> endpoint) {
            super.setEndpoint(endpoint);
            return this;
        }

        @Override
        public R5 setNumberOfSeries(Integer numberOfSeries) {
            super.setNumberOfSeries(numberOfSeries);
            return this;
        }

        @Override
        public R5 setNumberOfInstances(Integer numberOfInstances) {
            super.setNumberOfInstances(numberOfInstances);
            return this;
        }

        @Override
        public R5 setLocation(Reference location) {
            super.setLocation(location);
            return this;
        }

        @Override
        public R5 setNote(List<Annotation> note) {
            super.setNote(note);
            return this;
        }

        @Override
        public R5 setDescription(String description) {
            super.setDescription(description);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({
            "uid",
            "number",
            "modality",
            "description",
            "numberOfInstances",
            "endpoint",
            "bodySite",
            "laterality",
            "specimen",
            "started",
            "performer",
            "instance"
        })
        public static class Series extends ImagingStudy.Series {
            private CodeableConcept modality;

            private CodeableReference bodySite;

            private CodeableConcept laterality;

            private List<Instance> instance;

            @Override
            public Series setUid(String uid) {
                super.setUid(uid);
                return this;
            }

            @Override
            public Series setNumber(Integer number) {
                super.setNumber(number);
                return this;
            }

            @Override
            public Series setDescription(String description) {
                super.setDescription(description);
                return this;
            }

            @Override
            public Series setNumberOfInstances(Integer numberOfInstances) {
                super.setNumberOfInstances(numberOfInstances);
                return this;
            }

            @Override
            public Series setEndpoint(List<Reference> endpoint) {
                super.setEndpoint(endpoint);
                return this;
            }

            @Override
            public Series setSpecimen(List<Reference> specimen) {
                super.setSpecimen(specimen);
                return this;
            }

            @Override
            public Series setStarted(OffsetDateTime started) {
                super.setStarted(started);
                return this;
            }

            @Override
            public Series setPerformer(List<ImagingStudy.Series.Performer> performer) {
                super.setPerformer(performer);
                return this;
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            @ElementOrder({"uid", "sopClass", "number", "title"})
            public static class Instance extends ImagingStudy.Series.Instance {
                private Coding sopClass;

                @Override
                public Instance setUid(String uid) {
                    super.setUid(uid);
                    return this;
                }

                @Override
                public Instance setNumber(Integer number) {
                    super.setNumber(number);
                    return this;
                }

                @Override
                public Instance setTitle(String title) {
                    super.setTitle(title);
                    return this;
                }
            }
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/ImagingStudy", fhirVersion = "6.0.0-snapshot1")
    @ElementOrder({
        "identifier",
        "status",
        "modality",
        "subject",
        "encounter",
        "started",
        "basedOn",
        "procedure",
        "referrer",
        "endpoint",
        "location",
        "reason",
        "note",
        "description",
        "numberOfSeries",
        "numberOfInstances",
        "series"
    })
    public static class R6 extends ImagingStudy {
        private List<CodeableConcept> modality;

        private List<Reference> procedure;

        private List<CodeableReference> reason;

        private List<Series> series;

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
        public R6 setSubject(Reference subject) {
            super.setSubject(subject);
            return this;
        }

        @Override
        public R6 setEncounter(Reference encounter) {
            super.setEncounter(encounter);
            return this;
        }

        @Override
        public R6 setStarted(OffsetDateTime started) {
            super.setStarted(started);
            return this;
        }

        @Override
        public R6 setBasedOn(List<Reference> basedOn) {
            super.setBasedOn(basedOn);
            return this;
        }

        @Override
        public R6 setReferrer(Reference referrer) {
            super.setReferrer(referrer);
            return this;
        }

        @Override
        public R6 setEndpoint(List<Reference> endpoint) {
            super.setEndpoint(endpoint);
            return this;
        }

        @Override
        public R6 setNumberOfSeries(Integer numberOfSeries) {
            super.setNumberOfSeries(numberOfSeries);
            return this;
        }

        @Override
        public R6 setNumberOfInstances(Integer numberOfInstances) {
            super.setNumberOfInstances(numberOfInstances);
            return this;
        }

        @Override
        public R6 setLocation(Reference location) {
            super.setLocation(location);
            return this;
        }

        @Override
        public R6 setNote(List<Annotation> note) {
            super.setNote(note);
            return this;
        }

        @Override
        public R6 setDescription(String description) {
            super.setDescription(description);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({
            "uid",
            "number",
            "modality",
            "description",
            "numberOfInstances",
            "endpoint",
            "bodySite",
            "specimen",
            "started",
            "performer",
            "instance"
        })
        public static class Series extends ImagingStudy.Series {
            private CodeableConcept modality;

            private List<CodeableReference> bodySite;

            private List<Instance> instance;

            @Override
            public Series setUid(String uid) {
                super.setUid(uid);
                return this;
            }

            @Override
            public Series setNumber(Integer number) {
                super.setNumber(number);
                return this;
            }

            @Override
            public Series setDescription(String description) {
                super.setDescription(description);
                return this;
            }

            @Override
            public Series setNumberOfInstances(Integer numberOfInstances) {
                super.setNumberOfInstances(numberOfInstances);
                return this;
            }

            @Override
            public Series setEndpoint(List<Reference> endpoint) {
                super.setEndpoint(endpoint);
                return this;
            }

            @Override
            public Series setSpecimen(List<Reference> specimen) {
                super.setSpecimen(specimen);
                return this;
            }

            @Override
            public Series setStarted(OffsetDateTime started) {
                super.setStarted(started);
                return this;
            }

            @Override
            public Series setPerformer(List<ImagingStudy.Series.Performer> performer) {
                super.setPerformer(performer);
                return this;
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            @ElementOrder({"uid", "sopClass", "number", "numberOfFrames", "title"})
            public static class Instance extends ImagingStudy.Series.Instance {
                private String sopClass;

                private Integer numberOfFrames;

                @Override
                public Instance setUid(String uid) {
                    super.setUid(uid);
                    return this;
                }

                @Override
                public Instance setNumber(Integer number) {
                    super.setNumber(number);
                    return this;
                }

                @Override
                public Instance setTitle(String title) {
                    super.setTitle(title);
                    return this;
                }
            }
        }
    }
}
