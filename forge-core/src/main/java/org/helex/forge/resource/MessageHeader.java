package org.helex.forge.resource;

import java.util.List;
import javax.annotation.processing.Generated;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.BackboneElement;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.datatype.Coding;
import org.helex.forge.datatype.ContactPoint;
import org.helex.forge.datatype.Identifier;
import org.helex.forge.datatype.Reference;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

@Getter
@Setter
@Accessors(chain = true)
@Generated("forge-gen")
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/MessageHeader")
public abstract class MessageHeader extends DomainResource {
    private Coding eventCoding;

    private CodeableConcept reason;

    private List<Reference> focus;

    private String definition;

    public abstract List<? extends Destination> getDestination();

    public abstract Source getSource();

    public abstract Response getResponse();

    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class Destination extends BackboneElement {
        private String name;

        private Reference receiver;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class Source extends BackboneElement {
        private String name;

        private String software;

        private String version;

        private ContactPoint contact;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class Response extends BackboneElement {
        private String code;

        private Reference details;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/MessageHeader", fhirVersion = "4.0.1")
    @ElementOrder({
        "eventCoding",
        "eventUri",
        "destination",
        "sender",
        "enterer",
        "author",
        "source",
        "responsible",
        "reason",
        "response",
        "focus",
        "definition"
    })
    public static class R4 extends MessageHeader {
        private String eventUri;

        private List<Destination> destination;

        private Reference sender;

        private Reference enterer;

        private Reference author;

        private Source source;

        private Reference responsible;

        private Response response;

        @Override
        public R4 setEventCoding(Coding eventCoding) {
            super.setEventCoding(eventCoding);
            return this;
        }

        @Override
        public R4 setReason(CodeableConcept reason) {
            super.setReason(reason);
            return this;
        }

        @Override
        public R4 setFocus(List<Reference> focus) {
            super.setFocus(focus);
            return this;
        }

        @Override
        public R4 setDefinition(String definition) {
            super.setDefinition(definition);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"name", "target", "endpoint", "receiver"})
        public static class Destination extends MessageHeader.Destination {
            private Reference target;

            private String endpoint;

            @Override
            public Destination setName(String name) {
                super.setName(name);
                return this;
            }

            @Override
            public Destination setReceiver(Reference receiver) {
                super.setReceiver(receiver);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"name", "software", "version", "contact", "endpoint"})
        public static class Source extends MessageHeader.Source {
            private String endpoint;

            @Override
            public Source setName(String name) {
                super.setName(name);
                return this;
            }

            @Override
            public Source setSoftware(String software) {
                super.setSoftware(software);
                return this;
            }

            @Override
            public Source setVersion(String version) {
                super.setVersion(version);
                return this;
            }

            @Override
            public Source setContact(ContactPoint contact) {
                super.setContact(contact);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"identifier", "code", "details"})
        public static class Response extends MessageHeader.Response {
            private String identifier;

            @Override
            public Response setCode(String code) {
                super.setCode(code);
                return this;
            }

            @Override
            public Response setDetails(Reference details) {
                super.setDetails(details);
                return this;
            }
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/MessageHeader", fhirVersion = "5.0.0")
    @ElementOrder({
        "eventCoding",
        "eventCanonical",
        "destination",
        "sender",
        "author",
        "source",
        "responsible",
        "reason",
        "response",
        "focus",
        "definition"
    })
    public static class R5 extends MessageHeader {
        private String eventCanonical;

        private List<Destination> destination;

        private Reference sender;

        private Reference author;

        private Source source;

        private Reference responsible;

        private Response response;

        @Override
        public R5 setEventCoding(Coding eventCoding) {
            super.setEventCoding(eventCoding);
            return this;
        }

        @Override
        public R5 setReason(CodeableConcept reason) {
            super.setReason(reason);
            return this;
        }

        @Override
        public R5 setFocus(List<Reference> focus) {
            super.setFocus(focus);
            return this;
        }

        @Override
        public R5 setDefinition(String definition) {
            super.setDefinition(definition);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"endpointUrl", "endpointReference", "name", "target", "receiver"})
        public static class Destination extends MessageHeader.Destination {
            private String endpointUrl;

            private Reference endpointReference;

            private Reference target;

            @Override
            public Destination setName(String name) {
                super.setName(name);
                return this;
            }

            @Override
            public Destination setReceiver(Reference receiver) {
                super.setReceiver(receiver);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"endpointUrl", "endpointReference", "name", "software", "version", "contact"})
        public static class Source extends MessageHeader.Source {
            private String endpointUrl;

            private Reference endpointReference;

            @Override
            public Source setName(String name) {
                super.setName(name);
                return this;
            }

            @Override
            public Source setSoftware(String software) {
                super.setSoftware(software);
                return this;
            }

            @Override
            public Source setVersion(String version) {
                super.setVersion(version);
                return this;
            }

            @Override
            public Source setContact(ContactPoint contact) {
                super.setContact(contact);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"identifier", "code", "details"})
        public static class Response extends MessageHeader.Response {
            private Identifier identifier;

            @Override
            public Response setCode(String code) {
                super.setCode(code);
                return this;
            }

            @Override
            public Response setDetails(Reference details) {
                super.setDetails(details);
                return this;
            }
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/MessageHeader", fhirVersion = "6.0.0-snapshot1")
    @ElementOrder({
        "eventCoding",
        "eventUri",
        "eventCanonical",
        "destination",
        "source",
        "reason",
        "response",
        "focus",
        "definition"
    })
    public static class R6 extends MessageHeader {
        private String eventUri;

        private String eventCanonical;

        private List<Destination> destination;

        private Source source;

        private Response response;

        @Override
        public R6 setEventCoding(Coding eventCoding) {
            super.setEventCoding(eventCoding);
            return this;
        }

        @Override
        public R6 setReason(CodeableConcept reason) {
            super.setReason(reason);
            return this;
        }

        @Override
        public R6 setFocus(List<Reference> focus) {
            super.setFocus(focus);
            return this;
        }

        @Override
        public R6 setDefinition(String definition) {
            super.setDefinition(definition);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"endpointUrl", "endpointReference", "name", "receiver"})
        public static class Destination extends MessageHeader.Destination {
            private String endpointUrl;

            private Reference endpointReference;

            @Override
            public Destination setName(String name) {
                super.setName(name);
                return this;
            }

            @Override
            public Destination setReceiver(Reference receiver) {
                super.setReceiver(receiver);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"endpointUrl", "endpointReference", "name", "software", "version", "contact", "sender"})
        public static class Source extends MessageHeader.Source {
            private String endpointUrl;

            private Reference endpointReference;

            private Reference sender;

            @Override
            public Source setName(String name) {
                super.setName(name);
                return this;
            }

            @Override
            public Source setSoftware(String software) {
                super.setSoftware(software);
                return this;
            }

            @Override
            public Source setVersion(String version) {
                super.setVersion(version);
                return this;
            }

            @Override
            public Source setContact(ContactPoint contact) {
                super.setContact(contact);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"identifier", "code", "details"})
        public static class Response extends MessageHeader.Response {
            private Identifier identifier;

            @Override
            public Response setCode(String code) {
                super.setCode(code);
                return this;
            }

            @Override
            public Response setDetails(Reference details) {
                super.setDetails(details);
                return this;
            }
        }
    }
}
