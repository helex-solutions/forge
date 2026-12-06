package org.helex.forge.resource;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.time.OffsetDateTime;
import java.util.List;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.BackboneElement;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.datatype.Coding;
import org.helex.forge.datatype.ContactDetail;
import org.helex.forge.datatype.Identifier;
import org.helex.forge.datatype.UsageContext;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

/**
 * FHIR GraphDefinition — defines a set of resource types and their relationships forming a
 * walkable graph. Used for graph-walk queries.
 *
 * <p>See https://hl7.org/fhir/graphdefinition.html.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/GraphDefinition")
public abstract class GraphDefinition extends DomainResource {

    private String url;
    private String version;
    private String name;
    private String status;
    private Boolean experimental;

    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private OffsetDateTime date;

    private String publisher;
    private List<ContactDetail> contact;
    private String description;
    private List<UsageContext> useContext;
    private List<CodeableConcept> jurisdiction;
    private String purpose;

    private String start;

    public abstract List<? extends Link> getLink();

    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class Link extends BackboneElement {
        private String description;
        private Integer min;
        private String max;
        private String path;
        private String sliceName;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class CompartmentRef extends BackboneElement {
        private String use; // condition | requirement
        private String rule;
        private String code;
        private String expression;
        private String description;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/GraphDefinition", fhirVersion = "4.0.1")
    @ElementOrder({
        "url",
        "version",
        "name",
        "status",
        "experimental",
        "date",
        "publisher",
        "contact",
        "description",
        "useContext",
        "jurisdiction",
        "purpose",
        "start",
        "profile",
        "link"
    })
    public static class R4 extends GraphDefinition {
        private String profile;

        private List<Link> link;

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"path", "sliceName", "min", "max", "description", "target"})
        public static class Link extends GraphDefinition.Link {
            private List<Target> target;

            @Getter
            @Setter
            @Accessors(chain = true)
            public static class Target extends BackboneElement {
                private String type;

                private String params;

                private String profile;

                private List<Compartment> compartment;

                private List<Link> link;

                @Getter
                @Setter
                @Accessors(chain = true)
                public static class Compartment extends BackboneElement {
                    private String use;

                    private String code;

                    private String rule;

                    private String expression;

                    private String description;
                }
            }

            @Override
            public Link setDescription(String description) {
                super.setDescription(description);
                return this;
            }

            @Override
            public Link setMin(Integer min) {
                super.setMin(min);
                return this;
            }

            @Override
            public Link setMax(String max) {
                super.setMax(max);
                return this;
            }

            @Override
            public Link setPath(String path) {
                super.setPath(path);
                return this;
            }

            @Override
            public Link setSliceName(String sliceName) {
                super.setSliceName(sliceName);
                return this;
            }
        }

        @Override
        public R4 setUrl(String url) {
            super.setUrl(url);
            return this;
        }

        @Override
        public R4 setVersion(String version) {
            super.setVersion(version);
            return this;
        }

        @Override
        public R4 setName(String name) {
            super.setName(name);
            return this;
        }

        @Override
        public R4 setStatus(String status) {
            super.setStatus(status);
            return this;
        }

        @Override
        public R4 setExperimental(Boolean experimental) {
            super.setExperimental(experimental);
            return this;
        }

        @Override
        public R4 setDate(OffsetDateTime date) {
            super.setDate(date);
            return this;
        }

        @Override
        public R4 setPublisher(String publisher) {
            super.setPublisher(publisher);
            return this;
        }

        @Override
        public R4 setContact(List<ContactDetail> contact) {
            super.setContact(contact);
            return this;
        }

        @Override
        public R4 setDescription(String description) {
            super.setDescription(description);
            return this;
        }

        @Override
        public R4 setUseContext(List<UsageContext> useContext) {
            super.setUseContext(useContext);
            return this;
        }

        @Override
        public R4 setJurisdiction(List<CodeableConcept> jurisdiction) {
            super.setJurisdiction(jurisdiction);
            return this;
        }

        @Override
        public R4 setPurpose(String purpose) {
            super.setPurpose(purpose);
            return this;
        }

        @Override
        public R4 setStart(String start) {
            super.setStart(start);
            return this;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/GraphDefinition", fhirVersion = "5.0.0")
    @ElementOrder({
        "url",
        "identifier",
        "version",
        "versionAlgorithmString",
        "versionAlgorithmCoding",
        "name",
        "title",
        "status",
        "experimental",
        "date",
        "publisher",
        "contact",
        "description",
        "useContext",
        "jurisdiction",
        "purpose",
        "copyright",
        "copyrightLabel",
        "start",
        "node",
        "link"
    })
    public static class R5 extends GraphDefinition {
        private List<Identifier> identifier;
        private String versionAlgorithmString;
        private Coding versionAlgorithmCoding;
        private String title;
        private String copyright;
        private String copyrightLabel;

        private List<Node> node;
        private List<Link> link;

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Node extends BackboneElement {
            private String nodeId;
            private String description;
            private String type;
            private String profile;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"description", "min", "max", "sourceId", "path", "sliceName", "targetId", "params", "compartment"
        })
        public static class Link extends GraphDefinition.Link {
            private String sourceId;
            private String targetId;
            private String params;
            private List<CompartmentRef> compartment;

            @Getter
            @Setter
            @Accessors(chain = true)
            public static class Compartment extends BackboneElement {
                private String use;

                private String rule;

                private String code;

                private String expression;

                private String description;
            }

            @Override
            public Link setDescription(String description) {
                super.setDescription(description);
                return this;
            }

            @Override
            public Link setMin(Integer min) {
                super.setMin(min);
                return this;
            }

            @Override
            public Link setMax(String max) {
                super.setMax(max);
                return this;
            }

            @Override
            public Link setPath(String path) {
                super.setPath(path);
                return this;
            }

            @Override
            public Link setSliceName(String sliceName) {
                super.setSliceName(sliceName);
                return this;
            }
        }

        @Override
        public R5 setUrl(String url) {
            super.setUrl(url);
            return this;
        }

        @Override
        public R5 setVersion(String version) {
            super.setVersion(version);
            return this;
        }

        @Override
        public R5 setName(String name) {
            super.setName(name);
            return this;
        }

        @Override
        public R5 setStatus(String status) {
            super.setStatus(status);
            return this;
        }

        @Override
        public R5 setExperimental(Boolean experimental) {
            super.setExperimental(experimental);
            return this;
        }

        @Override
        public R5 setDate(OffsetDateTime date) {
            super.setDate(date);
            return this;
        }

        @Override
        public R5 setPublisher(String publisher) {
            super.setPublisher(publisher);
            return this;
        }

        @Override
        public R5 setContact(List<ContactDetail> contact) {
            super.setContact(contact);
            return this;
        }

        @Override
        public R5 setDescription(String description) {
            super.setDescription(description);
            return this;
        }

        @Override
        public R5 setUseContext(List<UsageContext> useContext) {
            super.setUseContext(useContext);
            return this;
        }

        @Override
        public R5 setJurisdiction(List<CodeableConcept> jurisdiction) {
            super.setJurisdiction(jurisdiction);
            return this;
        }

        @Override
        public R5 setPurpose(String purpose) {
            super.setPurpose(purpose);
            return this;
        }

        @Override
        public R5 setStart(String start) {
            super.setStart(start);
            return this;
        }
    }
}
