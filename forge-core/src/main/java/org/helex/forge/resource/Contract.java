package org.helex.forge.resource;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.OffsetDateTime;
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
import org.helex.forge.datatype.Coding;
import org.helex.forge.datatype.Identifier;
import org.helex.forge.datatype.Money;
import org.helex.forge.datatype.Period;
import org.helex.forge.datatype.Quantity;
import org.helex.forge.datatype.Reference;
import org.helex.forge.datatype.Signature;
import org.helex.forge.datatype.Timing;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

@Getter
@Setter
@Accessors(chain = true)
@Generated("forge-gen")
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Contract")
public abstract class Contract extends DomainResource {
    private List<Identifier> identifier;

    private String url;

    private String version;

    private String status;

    private CodeableConcept legalState;

    private Reference instantiatesCanonical;

    private String instantiatesUri;

    private CodeableConcept contentDerivative;

    private OffsetDateTime issued;

    private Period applies;

    private CodeableConcept expirationType;

    private List<Reference> subject;

    private List<Reference> authority;

    private List<Reference> domain;

    private List<Reference> site;

    private String name;

    private String title;

    private String subtitle;

    private List<String> alias;

    private Reference author;

    private CodeableConcept scope;

    private CodeableConcept topicCodeableConcept;

    private Reference topicReference;

    private CodeableConcept type;

    private List<CodeableConcept> subType;

    private ContentDefinition contentDefinition;

    private List<Reference> supportingInfo;

    private List<Reference> relevantHistory;

    private List<Signer> signer;

    private List<Friendly> friendly;

    private List<Legal> legal;

    private List<Rule> rule;

    private Attachment legallyBindingAttachment;

    private Reference legallyBindingReference;

    public abstract List<? extends Term> getTerm();

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class ContentDefinition extends BackboneElement {
        private CodeableConcept type;

        private CodeableConcept subType;

        private Reference publisher;

        private OffsetDateTime publicationDate;

        private String publicationStatus;

        private String copyright;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Signer extends BackboneElement {
        private Coding type;

        private Reference party;

        private List<Signature> signature;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Friendly extends BackboneElement {
        private Attachment contentAttachment;

        private Reference contentReference;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Legal extends BackboneElement {
        private Attachment contentAttachment;

        private Reference contentReference;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Rule extends BackboneElement {
        private Attachment contentAttachment;

        private Reference contentReference;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class Term extends BackboneElement {
        private Identifier identifier;

        private OffsetDateTime issued;

        private Period applies;

        private CodeableConcept topicCodeableConcept;

        private Reference topicReference;

        private CodeableConcept type;

        private CodeableConcept subType;

        private String text;

        private List<SecurityLabel> securityLabel;

        private Offer offer;

        private List<Asset> asset;

        public abstract List<? extends Action> getAction();

        public abstract List<? extends Term> getGroup();

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class SecurityLabel extends BackboneElement {
            private List<Integer> number;

            private Coding classification;

            private List<Coding> category;

            private List<Coding> control;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Offer extends BackboneElement {
            private List<Identifier> identifier;

            private List<Party> party;

            private Reference topic;

            private CodeableConcept type;

            private CodeableConcept decision;

            private List<CodeableConcept> decisionMode;

            private List<Answer> answer;

            private String text;

            private List<String> linkId;

            private List<Integer> securityLabelNumber;

            @Getter
            @Setter
            @Accessors(chain = true)
            public static class Party extends BackboneElement {
                private List<Reference> reference;

                private CodeableConcept role;
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            public static class Answer extends BackboneElement {
                private Boolean valueBoolean;

                private BigDecimal valueDecimal;

                private Integer valueInteger;

                private LocalDate valueDate;

                private OffsetDateTime valueDateTime;

                private LocalTime valueTime;

                private String valueString;

                private String valueUri;

                private Attachment valueAttachment;

                private Coding valueCoding;

                private Quantity valueQuantity;

                private Reference valueReference;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Asset extends BackboneElement {
            private CodeableConcept scope;

            private List<CodeableConcept> type;

            private List<Reference> typeReference;

            private List<CodeableConcept> subtype;

            private Coding relationship;

            private List<Context> context;

            private String condition;

            private List<CodeableConcept> periodType;

            private List<Period> period;

            private List<Period> usePeriod;

            private String text;

            private List<String> linkId;

            private List<Offer.Answer> answer;

            private List<Integer> securityLabelNumber;

            private List<ValuedItem> valuedItem;

            @Getter
            @Setter
            @Accessors(chain = true)
            public static class Context extends BackboneElement {
                private Reference reference;

                private List<CodeableConcept> code;

                private String text;
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            public static class ValuedItem extends BackboneElement {
                private CodeableConcept entityCodeableConcept;

                private Reference entityReference;

                private Identifier identifier;

                private OffsetDateTime effectiveTime;

                private Quantity quantity;

                private Money unitPrice;

                private BigDecimal factor;

                private BigDecimal points;

                private Money net;

                private String payment;

                private OffsetDateTime paymentDate;

                private Reference responsible;

                private Reference recipient;

                private List<String> linkId;

                private List<Integer> securityLabelNumber;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public abstract static class Action extends BackboneElement {
            private Boolean doNotPerform;

            private CodeableConcept type;

            private List<Subject> subject;

            private CodeableConcept intent;

            private List<String> linkId;

            private CodeableConcept status;

            private Reference context;

            private List<String> contextLinkId;

            private OffsetDateTime occurrenceDateTime;

            private Period occurrencePeriod;

            private Timing occurrenceTiming;

            private List<Reference> requester;

            private List<String> requesterLinkId;

            private List<CodeableConcept> performerType;

            private CodeableConcept performerRole;

            private Reference performer;

            private List<String> performerLinkId;

            private List<String> reasonLinkId;

            private List<Annotation> note;

            private List<Integer> securityLabelNumber;

            @Getter
            @Setter
            @Accessors(chain = true)
            public static class Subject extends BackboneElement {
                private List<Reference> reference;

                private CodeableConcept role;
            }
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Contract", fhirVersion = "4.0.1")
    @ElementOrder({
        "identifier",
        "url",
        "version",
        "status",
        "legalState",
        "instantiatesCanonical",
        "instantiatesUri",
        "contentDerivative",
        "issued",
        "applies",
        "expirationType",
        "subject",
        "authority",
        "domain",
        "site",
        "name",
        "title",
        "subtitle",
        "alias",
        "author",
        "scope",
        "topicCodeableConcept",
        "topicReference",
        "type",
        "subType",
        "contentDefinition",
        "term",
        "supportingInfo",
        "relevantHistory",
        "signer",
        "friendly",
        "legal",
        "rule",
        "legallyBindingAttachment",
        "legallyBindingReference"
    })
    public static class R4 extends Contract {
        private List<Term> term;

        @Override
        public R4 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
            return this;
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
        public R4 setStatus(String status) {
            super.setStatus(status);
            return this;
        }

        @Override
        public R4 setLegalState(CodeableConcept legalState) {
            super.setLegalState(legalState);
            return this;
        }

        @Override
        public R4 setInstantiatesCanonical(Reference instantiatesCanonical) {
            super.setInstantiatesCanonical(instantiatesCanonical);
            return this;
        }

        @Override
        public R4 setInstantiatesUri(String instantiatesUri) {
            super.setInstantiatesUri(instantiatesUri);
            return this;
        }

        @Override
        public R4 setContentDerivative(CodeableConcept contentDerivative) {
            super.setContentDerivative(contentDerivative);
            return this;
        }

        @Override
        public R4 setIssued(OffsetDateTime issued) {
            super.setIssued(issued);
            return this;
        }

        @Override
        public R4 setApplies(Period applies) {
            super.setApplies(applies);
            return this;
        }

        @Override
        public R4 setExpirationType(CodeableConcept expirationType) {
            super.setExpirationType(expirationType);
            return this;
        }

        @Override
        public R4 setSubject(List<Reference> subject) {
            super.setSubject(subject);
            return this;
        }

        @Override
        public R4 setAuthority(List<Reference> authority) {
            super.setAuthority(authority);
            return this;
        }

        @Override
        public R4 setDomain(List<Reference> domain) {
            super.setDomain(domain);
            return this;
        }

        @Override
        public R4 setSite(List<Reference> site) {
            super.setSite(site);
            return this;
        }

        @Override
        public R4 setName(String name) {
            super.setName(name);
            return this;
        }

        @Override
        public R4 setTitle(String title) {
            super.setTitle(title);
            return this;
        }

        @Override
        public R4 setSubtitle(String subtitle) {
            super.setSubtitle(subtitle);
            return this;
        }

        @Override
        public R4 setAlias(List<String> alias) {
            super.setAlias(alias);
            return this;
        }

        @Override
        public R4 setAuthor(Reference author) {
            super.setAuthor(author);
            return this;
        }

        @Override
        public R4 setScope(CodeableConcept scope) {
            super.setScope(scope);
            return this;
        }

        @Override
        public R4 setTopicCodeableConcept(CodeableConcept topicCodeableConcept) {
            super.setTopicCodeableConcept(topicCodeableConcept);
            return this;
        }

        @Override
        public R4 setTopicReference(Reference topicReference) {
            super.setTopicReference(topicReference);
            return this;
        }

        @Override
        public R4 setType(CodeableConcept type) {
            super.setType(type);
            return this;
        }

        @Override
        public R4 setSubType(List<CodeableConcept> subType) {
            super.setSubType(subType);
            return this;
        }

        @Override
        public R4 setContentDefinition(ContentDefinition contentDefinition) {
            super.setContentDefinition(contentDefinition);
            return this;
        }

        @Override
        public R4 setSupportingInfo(List<Reference> supportingInfo) {
            super.setSupportingInfo(supportingInfo);
            return this;
        }

        @Override
        public R4 setRelevantHistory(List<Reference> relevantHistory) {
            super.setRelevantHistory(relevantHistory);
            return this;
        }

        @Override
        public R4 setSigner(List<Signer> signer) {
            super.setSigner(signer);
            return this;
        }

        @Override
        public R4 setFriendly(List<Friendly> friendly) {
            super.setFriendly(friendly);
            return this;
        }

        @Override
        public R4 setLegal(List<Legal> legal) {
            super.setLegal(legal);
            return this;
        }

        @Override
        public R4 setRule(List<Rule> rule) {
            super.setRule(rule);
            return this;
        }

        @Override
        public R4 setLegallyBindingAttachment(Attachment legallyBindingAttachment) {
            super.setLegallyBindingAttachment(legallyBindingAttachment);
            return this;
        }

        @Override
        public R4 setLegallyBindingReference(Reference legallyBindingReference) {
            super.setLegallyBindingReference(legallyBindingReference);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({
            "identifier",
            "issued",
            "applies",
            "topicCodeableConcept",
            "topicReference",
            "type",
            "subType",
            "text",
            "securityLabel",
            "offer",
            "asset",
            "action",
            "group"
        })
        public static class Term extends Contract.Term {
            private List<Action> action;

            private List<Term> group;

            @Override
            public Term setIdentifier(Identifier identifier) {
                super.setIdentifier(identifier);
                return this;
            }

            @Override
            public Term setIssued(OffsetDateTime issued) {
                super.setIssued(issued);
                return this;
            }

            @Override
            public Term setApplies(Period applies) {
                super.setApplies(applies);
                return this;
            }

            @Override
            public Term setTopicCodeableConcept(CodeableConcept topicCodeableConcept) {
                super.setTopicCodeableConcept(topicCodeableConcept);
                return this;
            }

            @Override
            public Term setTopicReference(Reference topicReference) {
                super.setTopicReference(topicReference);
                return this;
            }

            @Override
            public Term setType(CodeableConcept type) {
                super.setType(type);
                return this;
            }

            @Override
            public Term setSubType(CodeableConcept subType) {
                super.setSubType(subType);
                return this;
            }

            @Override
            public Term setText(String text) {
                super.setText(text);
                return this;
            }

            @Override
            public Term setSecurityLabel(List<Contract.Term.SecurityLabel> securityLabel) {
                super.setSecurityLabel(securityLabel);
                return this;
            }

            @Override
            public Term setOffer(Contract.Term.Offer offer) {
                super.setOffer(offer);
                return this;
            }

            @Override
            public Term setAsset(List<Contract.Term.Asset> asset) {
                super.setAsset(asset);
                return this;
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            @ElementOrder({
                "doNotPerform",
                "type",
                "subject",
                "intent",
                "linkId",
                "status",
                "context",
                "contextLinkId",
                "occurrenceDateTime",
                "occurrencePeriod",
                "occurrenceTiming",
                "requester",
                "requesterLinkId",
                "performerType",
                "performerRole",
                "performer",
                "performerLinkId",
                "reasonCode",
                "reasonReference",
                "reason",
                "reasonLinkId",
                "note",
                "securityLabelNumber"
            })
            public static class Action extends Contract.Term.Action {
                private List<CodeableConcept> reasonCode;

                private List<Reference> reasonReference;

                private List<String> reason;

                @Override
                public Action setDoNotPerform(Boolean doNotPerform) {
                    super.setDoNotPerform(doNotPerform);
                    return this;
                }

                @Override
                public Action setType(CodeableConcept type) {
                    super.setType(type);
                    return this;
                }

                @Override
                public Action setSubject(List<Contract.Term.Action.Subject> subject) {
                    super.setSubject(subject);
                    return this;
                }

                @Override
                public Action setIntent(CodeableConcept intent) {
                    super.setIntent(intent);
                    return this;
                }

                @Override
                public Action setLinkId(List<String> linkId) {
                    super.setLinkId(linkId);
                    return this;
                }

                @Override
                public Action setStatus(CodeableConcept status) {
                    super.setStatus(status);
                    return this;
                }

                @Override
                public Action setContext(Reference context) {
                    super.setContext(context);
                    return this;
                }

                @Override
                public Action setContextLinkId(List<String> contextLinkId) {
                    super.setContextLinkId(contextLinkId);
                    return this;
                }

                @Override
                public Action setOccurrenceDateTime(OffsetDateTime occurrenceDateTime) {
                    super.setOccurrenceDateTime(occurrenceDateTime);
                    return this;
                }

                @Override
                public Action setOccurrencePeriod(Period occurrencePeriod) {
                    super.setOccurrencePeriod(occurrencePeriod);
                    return this;
                }

                @Override
                public Action setOccurrenceTiming(Timing occurrenceTiming) {
                    super.setOccurrenceTiming(occurrenceTiming);
                    return this;
                }

                @Override
                public Action setRequester(List<Reference> requester) {
                    super.setRequester(requester);
                    return this;
                }

                @Override
                public Action setRequesterLinkId(List<String> requesterLinkId) {
                    super.setRequesterLinkId(requesterLinkId);
                    return this;
                }

                @Override
                public Action setPerformerType(List<CodeableConcept> performerType) {
                    super.setPerformerType(performerType);
                    return this;
                }

                @Override
                public Action setPerformerRole(CodeableConcept performerRole) {
                    super.setPerformerRole(performerRole);
                    return this;
                }

                @Override
                public Action setPerformer(Reference performer) {
                    super.setPerformer(performer);
                    return this;
                }

                @Override
                public Action setPerformerLinkId(List<String> performerLinkId) {
                    super.setPerformerLinkId(performerLinkId);
                    return this;
                }

                @Override
                public Action setReasonLinkId(List<String> reasonLinkId) {
                    super.setReasonLinkId(reasonLinkId);
                    return this;
                }

                @Override
                public Action setNote(List<Annotation> note) {
                    super.setNote(note);
                    return this;
                }

                @Override
                public Action setSecurityLabelNumber(List<Integer> securityLabelNumber) {
                    super.setSecurityLabelNumber(securityLabelNumber);
                    return this;
                }
            }
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Contract", fhirVersion = "5.0.0")
    @ElementOrder({
        "identifier",
        "url",
        "version",
        "status",
        "legalState",
        "instantiatesCanonical",
        "instantiatesUri",
        "contentDerivative",
        "issued",
        "applies",
        "expirationType",
        "subject",
        "authority",
        "domain",
        "site",
        "name",
        "title",
        "subtitle",
        "alias",
        "author",
        "scope",
        "topicCodeableConcept",
        "topicReference",
        "type",
        "subType",
        "contentDefinition",
        "term",
        "supportingInfo",
        "relevantHistory",
        "signer",
        "friendly",
        "legal",
        "rule",
        "legallyBindingAttachment",
        "legallyBindingReference"
    })
    public static class R5 extends Contract {
        private List<Term> term;

        @Override
        public R5 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
            return this;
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
        public R5 setStatus(String status) {
            super.setStatus(status);
            return this;
        }

        @Override
        public R5 setLegalState(CodeableConcept legalState) {
            super.setLegalState(legalState);
            return this;
        }

        @Override
        public R5 setInstantiatesCanonical(Reference instantiatesCanonical) {
            super.setInstantiatesCanonical(instantiatesCanonical);
            return this;
        }

        @Override
        public R5 setInstantiatesUri(String instantiatesUri) {
            super.setInstantiatesUri(instantiatesUri);
            return this;
        }

        @Override
        public R5 setContentDerivative(CodeableConcept contentDerivative) {
            super.setContentDerivative(contentDerivative);
            return this;
        }

        @Override
        public R5 setIssued(OffsetDateTime issued) {
            super.setIssued(issued);
            return this;
        }

        @Override
        public R5 setApplies(Period applies) {
            super.setApplies(applies);
            return this;
        }

        @Override
        public R5 setExpirationType(CodeableConcept expirationType) {
            super.setExpirationType(expirationType);
            return this;
        }

        @Override
        public R5 setSubject(List<Reference> subject) {
            super.setSubject(subject);
            return this;
        }

        @Override
        public R5 setAuthority(List<Reference> authority) {
            super.setAuthority(authority);
            return this;
        }

        @Override
        public R5 setDomain(List<Reference> domain) {
            super.setDomain(domain);
            return this;
        }

        @Override
        public R5 setSite(List<Reference> site) {
            super.setSite(site);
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
        public R5 setSubtitle(String subtitle) {
            super.setSubtitle(subtitle);
            return this;
        }

        @Override
        public R5 setAlias(List<String> alias) {
            super.setAlias(alias);
            return this;
        }

        @Override
        public R5 setAuthor(Reference author) {
            super.setAuthor(author);
            return this;
        }

        @Override
        public R5 setScope(CodeableConcept scope) {
            super.setScope(scope);
            return this;
        }

        @Override
        public R5 setTopicCodeableConcept(CodeableConcept topicCodeableConcept) {
            super.setTopicCodeableConcept(topicCodeableConcept);
            return this;
        }

        @Override
        public R5 setTopicReference(Reference topicReference) {
            super.setTopicReference(topicReference);
            return this;
        }

        @Override
        public R5 setType(CodeableConcept type) {
            super.setType(type);
            return this;
        }

        @Override
        public R5 setSubType(List<CodeableConcept> subType) {
            super.setSubType(subType);
            return this;
        }

        @Override
        public R5 setContentDefinition(ContentDefinition contentDefinition) {
            super.setContentDefinition(contentDefinition);
            return this;
        }

        @Override
        public R5 setSupportingInfo(List<Reference> supportingInfo) {
            super.setSupportingInfo(supportingInfo);
            return this;
        }

        @Override
        public R5 setRelevantHistory(List<Reference> relevantHistory) {
            super.setRelevantHistory(relevantHistory);
            return this;
        }

        @Override
        public R5 setSigner(List<Signer> signer) {
            super.setSigner(signer);
            return this;
        }

        @Override
        public R5 setFriendly(List<Friendly> friendly) {
            super.setFriendly(friendly);
            return this;
        }

        @Override
        public R5 setLegal(List<Legal> legal) {
            super.setLegal(legal);
            return this;
        }

        @Override
        public R5 setRule(List<Rule> rule) {
            super.setRule(rule);
            return this;
        }

        @Override
        public R5 setLegallyBindingAttachment(Attachment legallyBindingAttachment) {
            super.setLegallyBindingAttachment(legallyBindingAttachment);
            return this;
        }

        @Override
        public R5 setLegallyBindingReference(Reference legallyBindingReference) {
            super.setLegallyBindingReference(legallyBindingReference);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({
            "identifier",
            "issued",
            "applies",
            "topicCodeableConcept",
            "topicReference",
            "type",
            "subType",
            "text",
            "securityLabel",
            "offer",
            "asset",
            "action",
            "group"
        })
        public static class Term extends Contract.Term {
            private List<Action> action;

            private List<Term> group;

            @Override
            public Term setIdentifier(Identifier identifier) {
                super.setIdentifier(identifier);
                return this;
            }

            @Override
            public Term setIssued(OffsetDateTime issued) {
                super.setIssued(issued);
                return this;
            }

            @Override
            public Term setApplies(Period applies) {
                super.setApplies(applies);
                return this;
            }

            @Override
            public Term setTopicCodeableConcept(CodeableConcept topicCodeableConcept) {
                super.setTopicCodeableConcept(topicCodeableConcept);
                return this;
            }

            @Override
            public Term setTopicReference(Reference topicReference) {
                super.setTopicReference(topicReference);
                return this;
            }

            @Override
            public Term setType(CodeableConcept type) {
                super.setType(type);
                return this;
            }

            @Override
            public Term setSubType(CodeableConcept subType) {
                super.setSubType(subType);
                return this;
            }

            @Override
            public Term setText(String text) {
                super.setText(text);
                return this;
            }

            @Override
            public Term setSecurityLabel(List<Contract.Term.SecurityLabel> securityLabel) {
                super.setSecurityLabel(securityLabel);
                return this;
            }

            @Override
            public Term setOffer(Contract.Term.Offer offer) {
                super.setOffer(offer);
                return this;
            }

            @Override
            public Term setAsset(List<Contract.Term.Asset> asset) {
                super.setAsset(asset);
                return this;
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            @ElementOrder({
                "doNotPerform",
                "type",
                "subject",
                "intent",
                "linkId",
                "status",
                "context",
                "contextLinkId",
                "occurrenceDateTime",
                "occurrencePeriod",
                "occurrenceTiming",
                "requester",
                "requesterLinkId",
                "performerType",
                "performerRole",
                "performer",
                "performerLinkId",
                "reason",
                "reasonLinkId",
                "note",
                "securityLabelNumber"
            })
            public static class Action extends Contract.Term.Action {
                private List<CodeableReference> reason;

                @Override
                public Action setDoNotPerform(Boolean doNotPerform) {
                    super.setDoNotPerform(doNotPerform);
                    return this;
                }

                @Override
                public Action setType(CodeableConcept type) {
                    super.setType(type);
                    return this;
                }

                @Override
                public Action setSubject(List<Contract.Term.Action.Subject> subject) {
                    super.setSubject(subject);
                    return this;
                }

                @Override
                public Action setIntent(CodeableConcept intent) {
                    super.setIntent(intent);
                    return this;
                }

                @Override
                public Action setLinkId(List<String> linkId) {
                    super.setLinkId(linkId);
                    return this;
                }

                @Override
                public Action setStatus(CodeableConcept status) {
                    super.setStatus(status);
                    return this;
                }

                @Override
                public Action setContext(Reference context) {
                    super.setContext(context);
                    return this;
                }

                @Override
                public Action setContextLinkId(List<String> contextLinkId) {
                    super.setContextLinkId(contextLinkId);
                    return this;
                }

                @Override
                public Action setOccurrenceDateTime(OffsetDateTime occurrenceDateTime) {
                    super.setOccurrenceDateTime(occurrenceDateTime);
                    return this;
                }

                @Override
                public Action setOccurrencePeriod(Period occurrencePeriod) {
                    super.setOccurrencePeriod(occurrencePeriod);
                    return this;
                }

                @Override
                public Action setOccurrenceTiming(Timing occurrenceTiming) {
                    super.setOccurrenceTiming(occurrenceTiming);
                    return this;
                }

                @Override
                public Action setRequester(List<Reference> requester) {
                    super.setRequester(requester);
                    return this;
                }

                @Override
                public Action setRequesterLinkId(List<String> requesterLinkId) {
                    super.setRequesterLinkId(requesterLinkId);
                    return this;
                }

                @Override
                public Action setPerformerType(List<CodeableConcept> performerType) {
                    super.setPerformerType(performerType);
                    return this;
                }

                @Override
                public Action setPerformerRole(CodeableConcept performerRole) {
                    super.setPerformerRole(performerRole);
                    return this;
                }

                @Override
                public Action setPerformer(Reference performer) {
                    super.setPerformer(performer);
                    return this;
                }

                @Override
                public Action setPerformerLinkId(List<String> performerLinkId) {
                    super.setPerformerLinkId(performerLinkId);
                    return this;
                }

                @Override
                public Action setReasonLinkId(List<String> reasonLinkId) {
                    super.setReasonLinkId(reasonLinkId);
                    return this;
                }

                @Override
                public Action setNote(List<Annotation> note) {
                    super.setNote(note);
                    return this;
                }

                @Override
                public Action setSecurityLabelNumber(List<Integer> securityLabelNumber) {
                    super.setSecurityLabelNumber(securityLabelNumber);
                    return this;
                }
            }
        }
    }
}
