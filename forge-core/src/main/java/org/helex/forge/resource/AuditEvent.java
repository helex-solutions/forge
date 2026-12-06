package org.helex.forge.resource;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.time.LocalTime;
import java.time.OffsetDateTime;
import java.util.List;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.BackboneElement;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.datatype.Coding;
import org.helex.forge.datatype.Period;
import org.helex.forge.datatype.Quantity;
import org.helex.forge.datatype.Range;
import org.helex.forge.datatype.Ratio;
import org.helex.forge.datatype.Reference;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

/**
 * FHIR AuditEvent — a record of an event in the audit trail, used for nationally compliant
 * HelexEMR audit logging.
 *
 * <p>See https://hl7.org/fhir/auditevent.html.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/AuditEvent")
public abstract class AuditEvent extends DomainResource {
    private String action;

    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private OffsetDateTime recorded;

    public abstract List<? extends Agent> getAgent();

    public abstract Source getSource();

    public abstract List<? extends Entity> getEntity();

    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class Agent extends BackboneElement {
        private CodeableConcept type;
        private List<CodeableConcept> role;
        private Reference who;
        private Boolean requestor;
        private Reference location;
        private List<String> policy;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class Source extends BackboneElement {
        private Reference observer;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class Entity extends BackboneElement {
        private Reference what;
        private String query;

        public abstract List<? extends Detail> getDetail();

        @Getter
        @Setter
        @Accessors(chain = true)
        public abstract static class Detail extends BackboneElement {
            private String valueString;

            private String valueBase64Binary;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Detail extends BackboneElement {
        private CodeableConcept type;
        private Quantity valueQuantity;
        private CodeableConcept valueCodeableConcept;
        private String valueString;
        private Boolean valueBoolean;
        private Integer valueInteger;
        private Range valueRange;
        private Ratio valueRatio;
        private LocalTime valueTime;

        @JsonFormat(shape = JsonFormat.Shape.STRING)
        private OffsetDateTime valueDateTime;

        private Period valuePeriod;
        private String valueBase64Binary;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/AuditEvent", fhirVersion = "4.0.1")
    @ElementOrder({
        "type",
        "subtype",
        "action",
        "period",
        "recorded",
        "outcome",
        "outcomeDesc",
        "purposeOfEvent",
        "agent",
        "source",
        "entity"
    })
    public static class R4 extends AuditEvent {
        private Coding type;

        private List<Coding> subtype;

        private Period period;

        private String outcome;

        private String outcomeDesc;

        private List<CodeableConcept> purposeOfEvent;

        private List<Agent> agent;

        private Source source;

        private List<Entity> entity;

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({
            "type",
            "role",
            "who",
            "altId",
            "name",
            "requestor",
            "location",
            "policy",
            "media",
            "network",
            "purposeOfUse"
        })
        public static class Agent extends AuditEvent.Agent {
            private String altId;

            private String name;

            private Coding media;

            private Network network;

            private List<CodeableConcept> purposeOfUse;

            @Getter
            @Setter
            @Accessors(chain = true)
            public static class Network extends BackboneElement {
                private String address;

                private String type;
            }

            @Override
            public Agent setType(CodeableConcept type) {
                super.setType(type);
                return this;
            }

            @Override
            public Agent setRole(List<CodeableConcept> role) {
                super.setRole(role);
                return this;
            }

            @Override
            public Agent setWho(Reference who) {
                super.setWho(who);
                return this;
            }

            @Override
            public Agent setRequestor(Boolean requestor) {
                super.setRequestor(requestor);
                return this;
            }

            @Override
            public Agent setLocation(Reference location) {
                super.setLocation(location);
                return this;
            }

            @Override
            public Agent setPolicy(List<String> policy) {
                super.setPolicy(policy);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"site", "observer", "type"})
        public static class Source extends AuditEvent.Source {
            private String site;

            private List<Coding> type;

            @Override
            public Source setObserver(Reference observer) {
                super.setObserver(observer);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"what", "type", "role", "lifecycle", "securityLabel", "name", "description", "query", "detail"})
        public static class Entity extends AuditEvent.Entity {
            private Coding type;

            private Coding role;

            private Coding lifecycle;

            private List<Coding> securityLabel;

            private String name;

            private String description;

            private List<Detail> detail;

            @Getter
            @Setter
            @Accessors(chain = true)
            @ElementOrder({"type", "valueString", "valueBase64Binary"})
            public static class Detail extends AuditEvent.Entity.Detail {
                private String type;

                @Override
                public Detail setValueString(String valueString) {
                    super.setValueString(valueString);
                    return this;
                }

                @Override
                public Detail setValueBase64Binary(String valueBase64Binary) {
                    super.setValueBase64Binary(valueBase64Binary);
                    return this;
                }
            }

            @Override
            public Entity setWhat(Reference what) {
                super.setWhat(what);
                return this;
            }

            @Override
            public Entity setQuery(String query) {
                super.setQuery(query);
                return this;
            }
        }

        @Override
        public R4 setAction(String action) {
            super.setAction(action);
            return this;
        }

        @Override
        public R4 setRecorded(OffsetDateTime recorded) {
            super.setRecorded(recorded);
            return this;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/AuditEvent", fhirVersion = "5.0.0")
    @ElementOrder({
        "category",
        "code",
        "action",
        "severity",
        "occurredPeriod",
        "occurredDateTime",
        "recorded",
        "outcome",
        "authorization",
        "basedOn",
        "patient",
        "encounter",
        "agent",
        "source",
        "entity"
    })
    public static class R5 extends AuditEvent {

        private List<CodeableConcept> category;
        private CodeableConcept code; // C | R | U | D | E
        private String severity;
        private Period occurredPeriod;

        @JsonFormat(shape = JsonFormat.Shape.STRING)
        private OffsetDateTime occurredDateTime;

        private Outcome outcome;
        private List<CodeableConcept> authorization;
        private List<Reference> basedOn;
        private Reference patient;
        private Reference encounter;
        private List<Agent> agent;
        private Source source;
        private List<Entity> entity;

        /** Whether the event succeeded or failed: a coded result and, optionally, why. */
        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Outcome extends BackboneElement {
            private Coding code;
            private List<CodeableConcept> detail;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({
            "type",
            "role",
            "who",
            "requestor",
            "location",
            "policy",
            "networkReference",
            "networkUri",
            "networkString",
            "authorization"
        })
        public static class Agent extends AuditEvent.Agent {
            private Reference networkReference;
            private String networkUri;
            private String networkString;
            private List<CodeableConcept> authorization;

            @Override
            public Agent setType(CodeableConcept type) {
                super.setType(type);
                return this;
            }

            @Override
            public Agent setRole(List<CodeableConcept> role) {
                super.setRole(role);
                return this;
            }

            @Override
            public Agent setWho(Reference who) {
                super.setWho(who);
                return this;
            }

            @Override
            public Agent setRequestor(Boolean requestor) {
                super.setRequestor(requestor);
                return this;
            }

            @Override
            public Agent setLocation(Reference location) {
                super.setLocation(location);
                return this;
            }

            @Override
            public Agent setPolicy(List<String> policy) {
                super.setPolicy(policy);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"site", "observer", "type"})
        public static class Source extends AuditEvent.Source {
            private Reference site;
            private List<CodeableConcept> type;

            @Override
            public Source setObserver(Reference observer) {
                super.setObserver(observer);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"what", "role", "securityLabel", "query", "detail", "agent"})
        public static class Entity extends AuditEvent.Entity {
            private CodeableConcept role;
            private List<CodeableConcept> securityLabel; // base64Binary
            private List<Detail> detail;
            private List<Agent> agent;

            @Getter
            @Setter
            @Accessors(chain = true)
            @ElementOrder({
                "type",
                "valueQuantity",
                "valueCodeableConcept",
                "valueString",
                "valueBoolean",
                "valueInteger",
                "valueRange",
                "valueRatio",
                "valueTime",
                "valueDateTime",
                "valuePeriod",
                "valueBase64Binary"
            })
            public static class Detail extends AuditEvent.Entity.Detail {
                private CodeableConcept type;

                private Quantity valueQuantity;

                private CodeableConcept valueCodeableConcept;

                private Boolean valueBoolean;

                private Integer valueInteger;

                private Range valueRange;

                private Ratio valueRatio;

                private LocalTime valueTime;

                private OffsetDateTime valueDateTime;

                private Period valuePeriod;

                @Override
                public Detail setValueString(String valueString) {
                    super.setValueString(valueString);
                    return this;
                }

                @Override
                public Detail setValueBase64Binary(String valueBase64Binary) {
                    super.setValueBase64Binary(valueBase64Binary);
                    return this;
                }
            }

            @Override
            public Entity setWhat(Reference what) {
                super.setWhat(what);
                return this;
            }

            @Override
            public Entity setQuery(String query) {
                super.setQuery(query);
                return this;
            }
        }

        @Override
        public R5 setAction(String action) {
            super.setAction(action);
            return this;
        }

        @Override
        public R5 setRecorded(OffsetDateTime recorded) {
            super.setRecorded(recorded);
            return this;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/AuditEvent", fhirVersion = "6.0.0-snapshot1")
    @ElementOrder({
        "type",
        "subtype",
        "action",
        "severity",
        "occurredPeriod",
        "occurredDateTime",
        "recorded",
        "outcome",
        "authorization",
        "basedOn",
        "patient",
        "encounter",
        "agent",
        "source",
        "entity"
    })
    public static class R6 extends AuditEvent {
        private CodeableConcept type;

        private List<CodeableConcept> subtype;

        private String severity;

        private Period occurredPeriod;

        private OffsetDateTime occurredDateTime;

        private Outcome outcome;

        private List<CodeableConcept> authorization;

        private List<Reference> basedOn;

        private Reference patient;

        private Reference encounter;

        private List<Agent> agent;

        private Source source;

        private List<Entity> entity;

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Outcome extends BackboneElement {
            private Coding code;

            private List<CodeableConcept> detail;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({
            "type",
            "role",
            "who",
            "requestor",
            "location",
            "policy",
            "networkReference",
            "networkUri",
            "networkString",
            "authorization"
        })
        public static class Agent extends AuditEvent.Agent {
            private Reference networkReference;

            private String networkUri;

            private String networkString;

            private List<CodeableConcept> authorization;

            @Override
            public Agent setType(CodeableConcept type) {
                super.setType(type);
                return this;
            }

            @Override
            public Agent setRole(List<CodeableConcept> role) {
                super.setRole(role);
                return this;
            }

            @Override
            public Agent setWho(Reference who) {
                super.setWho(who);
                return this;
            }

            @Override
            public Agent setRequestor(Boolean requestor) {
                super.setRequestor(requestor);
                return this;
            }

            @Override
            public Agent setLocation(Reference location) {
                super.setLocation(location);
                return this;
            }

            @Override
            public Agent setPolicy(List<String> policy) {
                super.setPolicy(policy);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"site", "observer", "type"})
        public static class Source extends AuditEvent.Source {
            private Reference site;

            private List<CodeableConcept> type;

            @Override
            public Source setObserver(Reference observer) {
                super.setObserver(observer);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"what", "role", "securityLabel", "description", "query", "detail", "agent"})
        public static class Entity extends AuditEvent.Entity {
            private CodeableConcept role;

            private List<CodeableConcept> securityLabel;

            private String description;

            private List<Detail> detail;

            private List<Agent> agent;

            @Getter
            @Setter
            @Accessors(chain = true)
            @ElementOrder({
                "type",
                "valueQuantity",
                "valueCodeableConcept",
                "valueString",
                "valueBoolean",
                "valueInteger",
                "valueRange",
                "valueRatio",
                "valueTime",
                "valueDateTime",
                "valuePeriod",
                "valueBase64Binary"
            })
            public static class Detail extends AuditEvent.Entity.Detail {
                private CodeableConcept type;

                private Quantity valueQuantity;

                private CodeableConcept valueCodeableConcept;

                private Boolean valueBoolean;

                private Integer valueInteger;

                private Range valueRange;

                private Ratio valueRatio;

                private LocalTime valueTime;

                private OffsetDateTime valueDateTime;

                private Period valuePeriod;

                @Override
                public Detail setValueString(String valueString) {
                    super.setValueString(valueString);
                    return this;
                }

                @Override
                public Detail setValueBase64Binary(String valueBase64Binary) {
                    super.setValueBase64Binary(valueBase64Binary);
                    return this;
                }
            }

            @Override
            public Entity setWhat(Reference what) {
                super.setWhat(what);
                return this;
            }

            @Override
            public Entity setQuery(String query) {
                super.setQuery(query);
                return this;
            }
        }

        @Override
        public R6 setAction(String action) {
            super.setAction(action);
            return this;
        }

        @Override
        public R6 setRecorded(OffsetDateTime recorded) {
            super.setRecorded(recorded);
            return this;
        }
    }
}
