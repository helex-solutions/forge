package org.helex.forge.resource;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.time.LocalDate;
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
import org.helex.forge.datatype.Period;
import org.helex.forge.datatype.RelatedArtifact;
import org.helex.forge.datatype.UsageContext;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

/**
 * FHIR NamingSystem — a curated namespace for identifiers and codes, with unique identifiers
 * as OID, UUID, and canonical URL.
 *
 * <p>See https://hl7.org/fhir/namingsystem.html.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/NamingSystem")
public abstract class NamingSystem extends DomainResource {
    private String name;
    private String status;
    private String kind;

    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private OffsetDateTime date;

    private String publisher;
    private List<ContactDetail> contact;
    private String responsible;
    private CodeableConcept type;
    private String description;
    private List<UsageContext> useContext;
    private List<CodeableConcept> jurisdiction;
    private String usage;

    public abstract List<? extends UniqueId> getUniqueId();

    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class UniqueId extends BackboneElement {
        private String type; // oid | uuid | uri | iri-stem | v2csmnemonic | other
        private String value;
        private Boolean preferred;
        private String comment;
        private Period period;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/NamingSystem", fhirVersion = "4.0.1")
    @ElementOrder({
        "name",
        "status",
        "kind",
        "date",
        "publisher",
        "contact",
        "responsible",
        "type",
        "description",
        "useContext",
        "jurisdiction",
        "usage",
        "uniqueId"
    })
    public static class R4 extends NamingSystem {
        private List<UniqueId> uniqueId;

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"type", "value", "preferred", "comment", "period"})
        public static class UniqueId extends NamingSystem.UniqueId {

            @Override
            public UniqueId setType(String type) {
                super.setType(type);
                return this;
            }

            @Override
            public UniqueId setValue(String value) {
                super.setValue(value);
                return this;
            }

            @Override
            public UniqueId setPreferred(Boolean preferred) {
                super.setPreferred(preferred);
                return this;
            }

            @Override
            public UniqueId setComment(String comment) {
                super.setComment(comment);
                return this;
            }

            @Override
            public UniqueId setPeriod(Period period) {
                super.setPeriod(period);
                return this;
            }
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
        public R4 setKind(String kind) {
            super.setKind(kind);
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
        public R4 setResponsible(String responsible) {
            super.setResponsible(responsible);
            return this;
        }

        @Override
        public R4 setType(CodeableConcept type) {
            super.setType(type);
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
        public R4 setUsage(String usage) {
            super.setUsage(usage);
            return this;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/NamingSystem", fhirVersion = "5.0.0")
    @ElementOrder({
        "url",
        "identifier",
        "version",
        "versionAlgorithmString",
        "versionAlgorithmCoding",
        "name",
        "title",
        "status",
        "kind",
        "experimental",
        "date",
        "publisher",
        "contact",
        "responsible",
        "type",
        "description",
        "useContext",
        "jurisdiction",
        "purpose",
        "copyright",
        "copyrightLabel",
        "approvalDate",
        "lastReviewDate",
        "effectivePeriod",
        "topic",
        "author",
        "editor",
        "reviewer",
        "endorser",
        "relatedArtifact",
        "usage",
        "uniqueId"
    })
    public static class R5 extends NamingSystem {

        private String url;
        private List<Identifier> identifier;
        private String version;
        private String versionAlgorithmString;
        private Coding versionAlgorithmCoding;
        private String title; // codesystem | identifier | root
        private Boolean experimental;
        private String purpose;
        private String copyright;
        private String copyrightLabel;
        private LocalDate approvalDate;
        private LocalDate lastReviewDate;
        private Period effectivePeriod;
        private List<CodeableConcept> topic;
        private List<ContactDetail> author;
        private List<ContactDetail> editor;
        private List<ContactDetail> reviewer;
        private List<ContactDetail> endorser;
        private List<RelatedArtifact> relatedArtifact;

        private List<UniqueId> uniqueId;

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"type", "value", "preferred", "comment", "period", "authoritative"})
        public static class UniqueId extends NamingSystem.UniqueId {
            private Boolean authoritative;

            @Override
            public UniqueId setType(String type) {
                super.setType(type);
                return this;
            }

            @Override
            public UniqueId setValue(String value) {
                super.setValue(value);
                return this;
            }

            @Override
            public UniqueId setPreferred(Boolean preferred) {
                super.setPreferred(preferred);
                return this;
            }

            @Override
            public UniqueId setComment(String comment) {
                super.setComment(comment);
                return this;
            }

            @Override
            public UniqueId setPeriod(Period period) {
                super.setPeriod(period);
                return this;
            }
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
        public R5 setKind(String kind) {
            super.setKind(kind);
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
        public R5 setResponsible(String responsible) {
            super.setResponsible(responsible);
            return this;
        }

        @Override
        public R5 setType(CodeableConcept type) {
            super.setType(type);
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
        public R5 setUsage(String usage) {
            super.setUsage(usage);
            return this;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/NamingSystem", fhirVersion = "6.0.0-snapshot1")
    @ElementOrder({
        "url",
        "identifier",
        "version",
        "versionAlgorithmString",
        "versionAlgorithmCoding",
        "name",
        "title",
        "status",
        "kind",
        "experimental",
        "date",
        "publisher",
        "contact",
        "responsible",
        "type",
        "description",
        "useContext",
        "jurisdiction",
        "purpose",
        "copyright",
        "copyrightLabel",
        "approvalDate",
        "lastReviewDate",
        "effectivePeriod",
        "topic",
        "author",
        "editor",
        "reviewer",
        "endorser",
        "relatedArtifact",
        "usage",
        "uniqueId"
    })
    public static class R6 extends NamingSystem {
        private String url;

        private List<Identifier> identifier;

        private String version;

        private String versionAlgorithmString;

        private Coding versionAlgorithmCoding;

        private String title;

        private Boolean experimental;

        private String purpose;

        private String copyright;

        private String copyrightLabel;

        private LocalDate approvalDate;

        private LocalDate lastReviewDate;

        private Period effectivePeriod;

        private List<CodeableConcept> topic;

        private List<ContactDetail> author;

        private List<ContactDetail> editor;

        private List<ContactDetail> reviewer;

        private List<ContactDetail> endorser;

        private List<RelatedArtifact> relatedArtifact;

        private List<UniqueId> uniqueId;

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"type", "value", "preferred", "comment", "period", "authoritative"})
        public static class UniqueId extends NamingSystem.UniqueId {
            private Boolean authoritative;

            @Override
            public UniqueId setType(String type) {
                super.setType(type);
                return this;
            }

            @Override
            public UniqueId setValue(String value) {
                super.setValue(value);
                return this;
            }

            @Override
            public UniqueId setPreferred(Boolean preferred) {
                super.setPreferred(preferred);
                return this;
            }

            @Override
            public UniqueId setComment(String comment) {
                super.setComment(comment);
                return this;
            }

            @Override
            public UniqueId setPeriod(Period period) {
                super.setPeriod(period);
                return this;
            }
        }

        @Override
        public R6 setName(String name) {
            super.setName(name);
            return this;
        }

        @Override
        public R6 setStatus(String status) {
            super.setStatus(status);
            return this;
        }

        @Override
        public R6 setKind(String kind) {
            super.setKind(kind);
            return this;
        }

        @Override
        public R6 setDate(OffsetDateTime date) {
            super.setDate(date);
            return this;
        }

        @Override
        public R6 setPublisher(String publisher) {
            super.setPublisher(publisher);
            return this;
        }

        @Override
        public R6 setContact(List<ContactDetail> contact) {
            super.setContact(contact);
            return this;
        }

        @Override
        public R6 setResponsible(String responsible) {
            super.setResponsible(responsible);
            return this;
        }

        @Override
        public R6 setType(CodeableConcept type) {
            super.setType(type);
            return this;
        }

        @Override
        public R6 setDescription(String description) {
            super.setDescription(description);
            return this;
        }

        @Override
        public R6 setUseContext(List<UsageContext> useContext) {
            super.setUseContext(useContext);
            return this;
        }

        @Override
        public R6 setJurisdiction(List<CodeableConcept> jurisdiction) {
            super.setJurisdiction(jurisdiction);
            return this;
        }

        @Override
        public R6 setUsage(String usage) {
            super.setUsage(usage);
            return this;
        }
    }
}
