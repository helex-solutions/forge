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
import org.helex.forge.datatype.Coding;
import org.helex.forge.datatype.ContactDetail;
import org.helex.forge.datatype.Identifier;
import org.helex.forge.datatype.Period;
import org.helex.forge.datatype.UsageContext;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

@Getter
@Setter
@Accessors(chain = true)
@Generated("forge-gen")
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/SubscriptionTopic")
public abstract class SubscriptionTopic extends DomainResource {
    private String url;

    private List<Identifier> identifier;

    private String version;

    private String versionAlgorithmString;

    private Coding versionAlgorithmCoding;

    private String name;

    private String title;

    private List<String> derivedFrom;

    private String status;

    private Boolean experimental;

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

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/SubscriptionTopic", fhirVersion = "5.0.0")
    @ElementOrder({
        "url",
        "identifier",
        "version",
        "versionAlgorithmString",
        "versionAlgorithmCoding",
        "name",
        "title",
        "derivedFrom",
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
        "approvalDate",
        "lastReviewDate",
        "effectivePeriod",
        "resourceTrigger",
        "eventTrigger",
        "canFilterBy",
        "notificationShape"
    })
    public static class R5 extends SubscriptionTopic {
        private List<ResourceTrigger> resourceTrigger;

        private List<EventTrigger> eventTrigger;

        private List<CanFilterBy> canFilterBy;

        private List<NotificationShape> notificationShape;

        @Override
        public R5 setUrl(String url) {
            super.setUrl(url);
            return this;
        }

        @Override
        public R5 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
            return this;
        }

        @Override
        public R5 setVersion(String version) {
            super.setVersion(version);
            return this;
        }

        @Override
        public R5 setVersionAlgorithmString(String versionAlgorithmString) {
            super.setVersionAlgorithmString(versionAlgorithmString);
            return this;
        }

        @Override
        public R5 setVersionAlgorithmCoding(Coding versionAlgorithmCoding) {
            super.setVersionAlgorithmCoding(versionAlgorithmCoding);
            return this;
        }

        @Override
        public R5 setName(String name) {
            super.setName(name);
            return this;
        }

        @Override
        public R5 setTitle(String title) {
            super.setTitle(title);
            return this;
        }

        @Override
        public R5 setDerivedFrom(List<String> derivedFrom) {
            super.setDerivedFrom(derivedFrom);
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
        public R5 setCopyright(String copyright) {
            super.setCopyright(copyright);
            return this;
        }

        @Override
        public R5 setCopyrightLabel(String copyrightLabel) {
            super.setCopyrightLabel(copyrightLabel);
            return this;
        }

        @Override
        public R5 setApprovalDate(LocalDate approvalDate) {
            super.setApprovalDate(approvalDate);
            return this;
        }

        @Override
        public R5 setLastReviewDate(LocalDate lastReviewDate) {
            super.setLastReviewDate(lastReviewDate);
            return this;
        }

        @Override
        public R5 setEffectivePeriod(Period effectivePeriod) {
            super.setEffectivePeriod(effectivePeriod);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class ResourceTrigger extends BackboneElement {
            private String description;

            private String resource;

            private List<String> supportedInteraction;

            private QueryCriteria queryCriteria;

            private String fhirPathCriteria;

            @Getter
            @Setter
            @Accessors(chain = true)
            public static class QueryCriteria extends BackboneElement {
                private String previous;

                private String resultForCreate;

                private String current;

                private String resultForDelete;

                private Boolean requireBoth;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class EventTrigger extends BackboneElement {
            private String description;

            private CodeableConcept event;

            private String resource;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class CanFilterBy extends BackboneElement {
            private String description;

            private String resource;

            private String filterParameter;

            private String filterDefinition;

            private List<String> comparator;

            private List<String> modifier;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class NotificationShape extends BackboneElement {
            private String resource;

            private List<String> include;

            private List<String> revInclude;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/SubscriptionTopic", fhirVersion = "6.0.0-snapshot1")
    @ElementOrder({
        "url",
        "identifier",
        "version",
        "versionAlgorithmString",
        "versionAlgorithmCoding",
        "name",
        "title",
        "derivedFrom",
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
        "approvalDate",
        "lastReviewDate",
        "effectivePeriod",
        "trigger"
    })
    public static class R6 extends SubscriptionTopic {
        private List<Trigger> trigger;

        @Override
        public R6 setUrl(String url) {
            super.setUrl(url);
            return this;
        }

        @Override
        public R6 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
            return this;
        }

        @Override
        public R6 setVersion(String version) {
            super.setVersion(version);
            return this;
        }

        @Override
        public R6 setVersionAlgorithmString(String versionAlgorithmString) {
            super.setVersionAlgorithmString(versionAlgorithmString);
            return this;
        }

        @Override
        public R6 setVersionAlgorithmCoding(Coding versionAlgorithmCoding) {
            super.setVersionAlgorithmCoding(versionAlgorithmCoding);
            return this;
        }

        @Override
        public R6 setName(String name) {
            super.setName(name);
            return this;
        }

        @Override
        public R6 setTitle(String title) {
            super.setTitle(title);
            return this;
        }

        @Override
        public R6 setDerivedFrom(List<String> derivedFrom) {
            super.setDerivedFrom(derivedFrom);
            return this;
        }

        @Override
        public R6 setStatus(String status) {
            super.setStatus(status);
            return this;
        }

        @Override
        public R6 setExperimental(Boolean experimental) {
            super.setExperimental(experimental);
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
        public R6 setPurpose(String purpose) {
            super.setPurpose(purpose);
            return this;
        }

        @Override
        public R6 setCopyright(String copyright) {
            super.setCopyright(copyright);
            return this;
        }

        @Override
        public R6 setCopyrightLabel(String copyrightLabel) {
            super.setCopyrightLabel(copyrightLabel);
            return this;
        }

        @Override
        public R6 setApprovalDate(LocalDate approvalDate) {
            super.setApprovalDate(approvalDate);
            return this;
        }

        @Override
        public R6 setLastReviewDate(LocalDate lastReviewDate) {
            super.setLastReviewDate(lastReviewDate);
            return this;
        }

        @Override
        public R6 setEffectivePeriod(Period effectivePeriod) {
            super.setEffectivePeriod(effectivePeriod);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Trigger extends BackboneElement {
            private String description;

            private String resource;

            private List<String> supportedInteraction;

            private QueryCriteria queryCriteria;

            private String fhirPathCriteria;

            private CodeableConcept event;

            private List<CanFilterBy> canFilterBy;

            private List<NotificationShape> notificationShape;

            @Getter
            @Setter
            @Accessors(chain = true)
            public static class QueryCriteria extends BackboneElement {
                private String previous;

                private String resultForCreate;

                private String current;

                private String resultForDelete;

                private Boolean requireBoth;
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            public static class CanFilterBy extends BackboneElement {
                private String description;

                private String resource;

                private String filterParameter;

                private String filterDefinition;

                private List<String> comparator;

                private List<String> modifier;
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            public static class NotificationShape extends BackboneElement {
                private String resource;

                private List<String> include;

                private List<String> revInclude;

                private List<RelatedQuery> relatedQuery;

                @Getter
                @Setter
                @Accessors(chain = true)
                public static class RelatedQuery extends BackboneElement {
                    private Coding queryType;

                    private String query;
                }
            }
        }
    }
}
