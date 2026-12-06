package org.helex.forge.resource;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.OffsetDateTime;
import java.util.List;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Attachment;
import org.helex.forge.datatype.BackboneElement;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.datatype.Coding;
import org.helex.forge.datatype.ContactDetail;
import org.helex.forge.datatype.Identifier;
import org.helex.forge.datatype.Period;
import org.helex.forge.datatype.Quantity;
import org.helex.forge.datatype.Reference;
import org.helex.forge.datatype.UsageContext;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Questionnaire")
public abstract class Questionnaire extends DomainResource {
    private String url;

    private List<Identifier> identifier;

    private String version;

    private String name;

    private String title;

    private List<String> derivedFrom;

    private String status;

    private Boolean experimental;

    private List<String> subjectType;

    private OffsetDateTime date;

    private String publisher;

    private List<ContactDetail> contact;

    private String description;

    private List<UsageContext> useContext;

    private List<CodeableConcept> jurisdiction;

    private String purpose;

    private String copyright;

    private LocalDate approvalDate;

    private LocalDate lastReviewDate;

    private Period effectivePeriod;

    private List<Coding> code;

    /**
     * Typed FHIR R5 Questionnaire.item tree.
     *
     * <p>The {@link Item} inner class replaces the historical {@code List<BackboneElement>} so
     * callers get compile-time access to the commonly-used fields ({@code linkId}, {@code type},
     * {@code answerValueSet}, {@code answerConstraint}, {@code repeats}, {@code required}, nested
     * {@code item}) without stringly-typed map lookups. Sub-elements that themselves have a rich
     * schema ({@code enableWhen}, {@code answerOption}, {@code initial}) remain
     * {@link BackboneElement} pending typed models in a follow-up.
     */
    public abstract List<? extends Item> getItem();

    /**
     * Typed FHIR Questionnaire.item element.
     *
     * <p>Companion factory {@link QuestionnaireItems} exposes idiomatic constructors for the common
     * {@code type} / {@code answerConstraint} / {@code repeats} combinations — application code
     * should prefer those over setting the fields by hand so the R4↔R5 defaults stay consistent
     * across callers.
     */
    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class Item extends BackboneElement {
        private String linkId;

        private List<Coding> code;

        private String prefix;

        private String text;

        /**
         * FHIR R5 item type: {@code group}, {@code display}, {@code boolean}, {@code decimal},
         * {@code integer}, {@code date}, {@code dateTime}, {@code time}, {@code string}, {@code
         * text}, {@code url}, {@code coding}, {@code attachment}, {@code reference}, {@code
         * quantity}. R4-only values ({@code choice}, {@code open-choice}) are emitted by R4
         * transformers — internal models stay R5-shaped.
         */
        private String type;

        /** {@code any} | {@code all}. */
        private String enableBehavior;

        private Boolean required;

        private Boolean repeats;

        private Boolean readOnly;

        private Integer maxLength;

        /** Canonical URL (optionally version-pinned, e.g. {@code …/freq|2.0.0}). */
        private String answerValueSet;

        private List<Initial> initial;

        public abstract List<? extends EnableWhen> getEnableWhen();

        public abstract List<? extends AnswerOption> getAnswerOption();

        public abstract List<? extends Item> getItem();

        /** {@code Questionnaire.item.initial} — a value pre-populated when the item is first rendered. */
        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Initial extends BackboneElement {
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

        /**
         * {@code Questionnaire.item.enableWhen} — one condition; the item is enabled when the
         * referenced {@code question}'s answer satisfies {@code operator} against the single
         * populated {@code answer[x]} slot.
         */
        @Getter
        @Setter
        @Accessors(chain = true)
        public abstract static class EnableWhen extends BackboneElement {
            /** {@code linkId} of the question this condition reads. */
            private String question;

            /** {@code exists} | {@code =} | {@code !=} | {@code >} | {@code <} | {@code >=} | {@code <=}. */
            private String operator;

            private Boolean answerBoolean;
            private BigDecimal answerDecimal;
            private Integer answerInteger;
            private LocalDate answerDate;
            private OffsetDateTime answerDateTime;
            private LocalTime answerTime;
            private String answerString;
            private Coding answerCoding;
            private Quantity answerQuantity;
            private Reference answerReference;
        }

        /** {@code Questionnaire.item.answerOption} — one permitted answer for a choice item. */
        @Getter
        @Setter
        @Accessors(chain = true)
        public abstract static class AnswerOption extends BackboneElement {
            private Integer valueInteger;
            private LocalDate valueDate;
            private LocalTime valueTime;
            private String valueString;
            private Coding valueCoding;
            private Reference valueReference;

            /** Whether the option is selected when the item is first rendered. */
            private Boolean initialSelected;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Questionnaire", fhirVersion = "4.0.1")
    @ElementOrder({
        "url",
        "identifier",
        "version",
        "name",
        "title",
        "derivedFrom",
        "status",
        "experimental",
        "subjectType",
        "date",
        "publisher",
        "contact",
        "description",
        "useContext",
        "jurisdiction",
        "purpose",
        "copyright",
        "approvalDate",
        "lastReviewDate",
        "effectivePeriod",
        "code",
        "item"
    })
    public static class R4 extends Questionnaire {
        private List<Item> item;

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({
            "linkId",
            "definition",
            "code",
            "prefix",
            "text",
            "type",
            "enableWhen",
            "enableBehavior",
            "required",
            "repeats",
            "readOnly",
            "maxLength",
            "answerValueSet",
            "answerOption",
            "initial",
            "item"
        })
        public static class Item extends Questionnaire.Item {
            private String definition;

            private List<EnableWhen> enableWhen;

            private List<AnswerOption> answerOption;

            private List<Item> item;

            @Getter
            @Setter
            @Accessors(chain = true)
            @ElementOrder({
                "question",
                "operator",
                "answerBoolean",
                "answerDecimal",
                "answerInteger",
                "answerDate",
                "answerDateTime",
                "answerTime",
                "answerString",
                "answerCoding",
                "answerQuantity",
                "answerReference"
            })
            public static class EnableWhen extends Questionnaire.Item.EnableWhen {

                @Override
                public EnableWhen setQuestion(String question) {
                    super.setQuestion(question);
                    return this;
                }

                @Override
                public EnableWhen setOperator(String operator) {
                    super.setOperator(operator);
                    return this;
                }

                @Override
                public EnableWhen setAnswerBoolean(Boolean answerBoolean) {
                    super.setAnswerBoolean(answerBoolean);
                    return this;
                }

                @Override
                public EnableWhen setAnswerDecimal(BigDecimal answerDecimal) {
                    super.setAnswerDecimal(answerDecimal);
                    return this;
                }

                @Override
                public EnableWhen setAnswerInteger(Integer answerInteger) {
                    super.setAnswerInteger(answerInteger);
                    return this;
                }

                @Override
                public EnableWhen setAnswerDate(LocalDate answerDate) {
                    super.setAnswerDate(answerDate);
                    return this;
                }

                @Override
                public EnableWhen setAnswerDateTime(OffsetDateTime answerDateTime) {
                    super.setAnswerDateTime(answerDateTime);
                    return this;
                }

                @Override
                public EnableWhen setAnswerTime(LocalTime answerTime) {
                    super.setAnswerTime(answerTime);
                    return this;
                }

                @Override
                public EnableWhen setAnswerString(String answerString) {
                    super.setAnswerString(answerString);
                    return this;
                }

                @Override
                public EnableWhen setAnswerCoding(Coding answerCoding) {
                    super.setAnswerCoding(answerCoding);
                    return this;
                }

                @Override
                public EnableWhen setAnswerQuantity(Quantity answerQuantity) {
                    super.setAnswerQuantity(answerQuantity);
                    return this;
                }

                @Override
                public EnableWhen setAnswerReference(Reference answerReference) {
                    super.setAnswerReference(answerReference);
                    return this;
                }
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            @ElementOrder({
                "valueInteger",
                "valueDate",
                "valueTime",
                "valueString",
                "valueCoding",
                "valueReference",
                "initialSelected"
            })
            public static class AnswerOption extends Questionnaire.Item.AnswerOption {

                @Override
                public AnswerOption setValueInteger(Integer valueInteger) {
                    super.setValueInteger(valueInteger);
                    return this;
                }

                @Override
                public AnswerOption setValueDate(LocalDate valueDate) {
                    super.setValueDate(valueDate);
                    return this;
                }

                @Override
                public AnswerOption setValueTime(LocalTime valueTime) {
                    super.setValueTime(valueTime);
                    return this;
                }

                @Override
                public AnswerOption setValueString(String valueString) {
                    super.setValueString(valueString);
                    return this;
                }

                @Override
                public AnswerOption setValueCoding(Coding valueCoding) {
                    super.setValueCoding(valueCoding);
                    return this;
                }

                @Override
                public AnswerOption setValueReference(Reference valueReference) {
                    super.setValueReference(valueReference);
                    return this;
                }

                @Override
                public AnswerOption setInitialSelected(Boolean initialSelected) {
                    super.setInitialSelected(initialSelected);
                    return this;
                }
            }

            @Override
            public Item setLinkId(String linkId) {
                super.setLinkId(linkId);
                return this;
            }

            @Override
            public Item setCode(List<Coding> code) {
                super.setCode(code);
                return this;
            }

            @Override
            public Item setPrefix(String prefix) {
                super.setPrefix(prefix);
                return this;
            }

            @Override
            public Item setText(String text) {
                super.setText(text);
                return this;
            }

            @Override
            public Item setType(String type) {
                super.setType(type);
                return this;
            }

            @Override
            public Item setEnableBehavior(String enableBehavior) {
                super.setEnableBehavior(enableBehavior);
                return this;
            }

            @Override
            public Item setRequired(Boolean required) {
                super.setRequired(required);
                return this;
            }

            @Override
            public Item setRepeats(Boolean repeats) {
                super.setRepeats(repeats);
                return this;
            }

            @Override
            public Item setReadOnly(Boolean readOnly) {
                super.setReadOnly(readOnly);
                return this;
            }

            @Override
            public Item setMaxLength(Integer maxLength) {
                super.setMaxLength(maxLength);
                return this;
            }

            @Override
            public Item setAnswerValueSet(String answerValueSet) {
                super.setAnswerValueSet(answerValueSet);
                return this;
            }

            @Override
            public Item setInitial(List<Initial> initial) {
                super.setInitial(initial);
                return this;
            }
        }

        @Override
        public R4 setUrl(String url) {
            super.setUrl(url);
            return this;
        }

        @Override
        public R4 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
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
        public R4 setTitle(String title) {
            super.setTitle(title);
            return this;
        }

        @Override
        public R4 setDerivedFrom(List<String> derivedFrom) {
            super.setDerivedFrom(derivedFrom);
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
        public R4 setSubjectType(List<String> subjectType) {
            super.setSubjectType(subjectType);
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
        public R4 setCopyright(String copyright) {
            super.setCopyright(copyright);
            return this;
        }

        @Override
        public R4 setApprovalDate(LocalDate approvalDate) {
            super.setApprovalDate(approvalDate);
            return this;
        }

        @Override
        public R4 setLastReviewDate(LocalDate lastReviewDate) {
            super.setLastReviewDate(lastReviewDate);
            return this;
        }

        @Override
        public R4 setEffectivePeriod(Period effectivePeriod) {
            super.setEffectivePeriod(effectivePeriod);
            return this;
        }

        @Override
        public R4 setCode(List<Coding> code) {
            super.setCode(code);
            return this;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Questionnaire", fhirVersion = "5.0.0")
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
        "subjectType",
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
        "code",
        "item"
    })
    public static class R5 extends Questionnaire {

        private String versionAlgorithmString;

        private Coding versionAlgorithmCoding;

        private String copyrightLabel;

        /**
         * Typed FHIR R5 Questionnaire.item tree.
         *
         * <p>The {@link Item} inner class replaces the historical {@code List<BackboneElement>} so
         * callers get compile-time access to the commonly-used fields ({@code linkId}, {@code type},
         * {@code answerValueSet}, {@code answerConstraint}, {@code repeats}, {@code required}, nested
         * {@code item}) without stringly-typed map lookups. Sub-elements that themselves have a rich
         * schema ({@code enableWhen}, {@code answerOption}, {@code initial}) remain
         * {@link BackboneElement} pending typed models in a follow-up.
         */
        private List<Item> item;

        /**
         * Typed FHIR Questionnaire.item element.
         *
         * <p>Companion factory {@link QuestionnaireItems} exposes idiomatic constructors for the common
         * {@code type} / {@code answerConstraint} / {@code repeats} combinations — application code
         * should prefer those over setting the fields by hand so the R4↔R5 defaults stay consistent
         * across callers.
         */
        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({
            "linkId",
            "definition",
            "code",
            "prefix",
            "text",
            "type",
            "enableWhen",
            "enableBehavior",
            "disabledDisplay",
            "required",
            "repeats",
            "readOnly",
            "maxLength",
            "answerConstraint",
            "answerValueSet",
            "answerOption",
            "initial",
            "item"
        })
        public static class Item extends Questionnaire.Item {

            private String definition;

            private List<EnableWhen> enableWhen;

            /** {@code hidden} | {@code protected}. R5 only. */
            private String disabledDisplay;

            /** R5 only: {@code optionsOnly} | {@code optionsOrType} | {@code optionsOrString}. */
            private String answerConstraint;

            private List<AnswerOption> answerOption;

            private List<Item> item;

            /**
             * {@code Questionnaire.item.enableWhen} — one condition; the item is enabled when the
             * referenced {@code question}'s answer satisfies {@code operator} against the single
             * populated {@code answer[x]} slot.
             */
            @Getter
            @Setter
            @Accessors(chain = true)
            @ElementOrder({
                "question",
                "operator",
                "answerBoolean",
                "answerDecimal",
                "answerInteger",
                "answerDate",
                "answerDateTime",
                "answerTime",
                "answerString",
                "answerCoding",
                "answerQuantity",
                "answerReference"
            })
            public static class EnableWhen extends Questionnaire.Item.EnableWhen {

                @Override
                public EnableWhen setQuestion(String question) {
                    super.setQuestion(question);
                    return this;
                }

                @Override
                public EnableWhen setOperator(String operator) {
                    super.setOperator(operator);
                    return this;
                }

                @Override
                public EnableWhen setAnswerBoolean(Boolean answerBoolean) {
                    super.setAnswerBoolean(answerBoolean);
                    return this;
                }

                @Override
                public EnableWhen setAnswerDecimal(BigDecimal answerDecimal) {
                    super.setAnswerDecimal(answerDecimal);
                    return this;
                }

                @Override
                public EnableWhen setAnswerInteger(Integer answerInteger) {
                    super.setAnswerInteger(answerInteger);
                    return this;
                }

                @Override
                public EnableWhen setAnswerDate(LocalDate answerDate) {
                    super.setAnswerDate(answerDate);
                    return this;
                }

                @Override
                public EnableWhen setAnswerDateTime(OffsetDateTime answerDateTime) {
                    super.setAnswerDateTime(answerDateTime);
                    return this;
                }

                @Override
                public EnableWhen setAnswerTime(LocalTime answerTime) {
                    super.setAnswerTime(answerTime);
                    return this;
                }

                @Override
                public EnableWhen setAnswerString(String answerString) {
                    super.setAnswerString(answerString);
                    return this;
                }

                @Override
                public EnableWhen setAnswerCoding(Coding answerCoding) {
                    super.setAnswerCoding(answerCoding);
                    return this;
                }

                @Override
                public EnableWhen setAnswerQuantity(Quantity answerQuantity) {
                    super.setAnswerQuantity(answerQuantity);
                    return this;
                }

                @Override
                public EnableWhen setAnswerReference(Reference answerReference) {
                    super.setAnswerReference(answerReference);
                    return this;
                }
            }

            /** {@code Questionnaire.item.answerOption} — one permitted answer for a choice item. */
            @Getter
            @Setter
            @Accessors(chain = true)
            @ElementOrder({
                "valueInteger",
                "valueDate",
                "valueTime",
                "valueString",
                "valueCoding",
                "valueReference",
                "initialSelected"
            })
            public static class AnswerOption extends Questionnaire.Item.AnswerOption {

                @Override
                public AnswerOption setValueInteger(Integer valueInteger) {
                    super.setValueInteger(valueInteger);
                    return this;
                }

                @Override
                public AnswerOption setValueDate(LocalDate valueDate) {
                    super.setValueDate(valueDate);
                    return this;
                }

                @Override
                public AnswerOption setValueTime(LocalTime valueTime) {
                    super.setValueTime(valueTime);
                    return this;
                }

                @Override
                public AnswerOption setValueString(String valueString) {
                    super.setValueString(valueString);
                    return this;
                }

                @Override
                public AnswerOption setValueCoding(Coding valueCoding) {
                    super.setValueCoding(valueCoding);
                    return this;
                }

                @Override
                public AnswerOption setValueReference(Reference valueReference) {
                    super.setValueReference(valueReference);
                    return this;
                }

                @Override
                public AnswerOption setInitialSelected(Boolean initialSelected) {
                    super.setInitialSelected(initialSelected);
                    return this;
                }
            }

            @Override
            public Item setLinkId(String linkId) {
                super.setLinkId(linkId);
                return this;
            }

            @Override
            public Item setCode(List<Coding> code) {
                super.setCode(code);
                return this;
            }

            @Override
            public Item setPrefix(String prefix) {
                super.setPrefix(prefix);
                return this;
            }

            @Override
            public Item setText(String text) {
                super.setText(text);
                return this;
            }

            @Override
            public Item setType(String type) {
                super.setType(type);
                return this;
            }

            @Override
            public Item setEnableBehavior(String enableBehavior) {
                super.setEnableBehavior(enableBehavior);
                return this;
            }

            @Override
            public Item setRequired(Boolean required) {
                super.setRequired(required);
                return this;
            }

            @Override
            public Item setRepeats(Boolean repeats) {
                super.setRepeats(repeats);
                return this;
            }

            @Override
            public Item setReadOnly(Boolean readOnly) {
                super.setReadOnly(readOnly);
                return this;
            }

            @Override
            public Item setMaxLength(Integer maxLength) {
                super.setMaxLength(maxLength);
                return this;
            }

            @Override
            public Item setAnswerValueSet(String answerValueSet) {
                super.setAnswerValueSet(answerValueSet);
                return this;
            }

            @Override
            public Item setInitial(List<Initial> initial) {
                super.setInitial(initial);
                return this;
            }
        }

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
        public R5 setSubjectType(List<String> subjectType) {
            super.setSubjectType(subjectType);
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

        @Override
        public R5 setCode(List<Coding> code) {
            super.setCode(code);
            return this;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Questionnaire", fhirVersion = "6.0.0-snapshot1")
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
        "subjectType",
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
        "code",
        "item"
    })
    public static class R6 extends Questionnaire {
        private String versionAlgorithmString;

        private Coding versionAlgorithmCoding;

        private String copyrightLabel;

        private List<Item> item;

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({
            "linkId",
            "definition",
            "code",
            "prefix",
            "text",
            "type",
            "enableWhen",
            "enableBehavior",
            "disabledDisplay",
            "required",
            "repeats",
            "readOnly",
            "maxLength",
            "answerConstraint",
            "answerValueSet",
            "answerOption",
            "initial",
            "item"
        })
        public static class Item extends Questionnaire.Item {
            private List<String> definition;

            private List<EnableWhen> enableWhen;

            private String disabledDisplay;

            private String answerConstraint;

            private List<AnswerOption> answerOption;

            private List<Item> item;

            @Getter
            @Setter
            @Accessors(chain = true)
            @ElementOrder({
                "question",
                "operator",
                "answerBoolean",
                "answerDecimal",
                "answerInteger",
                "answerDate",
                "answerDateTime",
                "answerTime",
                "answerString",
                "answerCoding",
                "answerQuantity",
                "answerReference",
                "answerUri",
                "answerAttachment"
            })
            public static class EnableWhen extends Questionnaire.Item.EnableWhen {
                private String answerUri;

                private Attachment answerAttachment;

                @Override
                public EnableWhen setQuestion(String question) {
                    super.setQuestion(question);
                    return this;
                }

                @Override
                public EnableWhen setOperator(String operator) {
                    super.setOperator(operator);
                    return this;
                }

                @Override
                public EnableWhen setAnswerBoolean(Boolean answerBoolean) {
                    super.setAnswerBoolean(answerBoolean);
                    return this;
                }

                @Override
                public EnableWhen setAnswerDecimal(BigDecimal answerDecimal) {
                    super.setAnswerDecimal(answerDecimal);
                    return this;
                }

                @Override
                public EnableWhen setAnswerInteger(Integer answerInteger) {
                    super.setAnswerInteger(answerInteger);
                    return this;
                }

                @Override
                public EnableWhen setAnswerDate(LocalDate answerDate) {
                    super.setAnswerDate(answerDate);
                    return this;
                }

                @Override
                public EnableWhen setAnswerDateTime(OffsetDateTime answerDateTime) {
                    super.setAnswerDateTime(answerDateTime);
                    return this;
                }

                @Override
                public EnableWhen setAnswerTime(LocalTime answerTime) {
                    super.setAnswerTime(answerTime);
                    return this;
                }

                @Override
                public EnableWhen setAnswerString(String answerString) {
                    super.setAnswerString(answerString);
                    return this;
                }

                @Override
                public EnableWhen setAnswerCoding(Coding answerCoding) {
                    super.setAnswerCoding(answerCoding);
                    return this;
                }

                @Override
                public EnableWhen setAnswerQuantity(Quantity answerQuantity) {
                    super.setAnswerQuantity(answerQuantity);
                    return this;
                }

                @Override
                public EnableWhen setAnswerReference(Reference answerReference) {
                    super.setAnswerReference(answerReference);
                    return this;
                }
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            @ElementOrder({
                "valueDecimal",
                "valueInteger",
                "valueDate",
                "valueDateTime",
                "valueTime",
                "valueString",
                "valueUri",
                "valueCoding",
                "valueQuantity",
                "valueReference",
                "initialSelected"
            })
            public static class AnswerOption extends Questionnaire.Item.AnswerOption {
                private BigDecimal valueDecimal;

                private OffsetDateTime valueDateTime;

                private String valueUri;

                private Quantity valueQuantity;

                @Override
                public AnswerOption setValueInteger(Integer valueInteger) {
                    super.setValueInteger(valueInteger);
                    return this;
                }

                @Override
                public AnswerOption setValueDate(LocalDate valueDate) {
                    super.setValueDate(valueDate);
                    return this;
                }

                @Override
                public AnswerOption setValueTime(LocalTime valueTime) {
                    super.setValueTime(valueTime);
                    return this;
                }

                @Override
                public AnswerOption setValueString(String valueString) {
                    super.setValueString(valueString);
                    return this;
                }

                @Override
                public AnswerOption setValueCoding(Coding valueCoding) {
                    super.setValueCoding(valueCoding);
                    return this;
                }

                @Override
                public AnswerOption setValueReference(Reference valueReference) {
                    super.setValueReference(valueReference);
                    return this;
                }

                @Override
                public AnswerOption setInitialSelected(Boolean initialSelected) {
                    super.setInitialSelected(initialSelected);
                    return this;
                }
            }

            @Override
            public Item setLinkId(String linkId) {
                super.setLinkId(linkId);
                return this;
            }

            @Override
            public Item setCode(List<Coding> code) {
                super.setCode(code);
                return this;
            }

            @Override
            public Item setPrefix(String prefix) {
                super.setPrefix(prefix);
                return this;
            }

            @Override
            public Item setText(String text) {
                super.setText(text);
                return this;
            }

            @Override
            public Item setType(String type) {
                super.setType(type);
                return this;
            }

            @Override
            public Item setEnableBehavior(String enableBehavior) {
                super.setEnableBehavior(enableBehavior);
                return this;
            }

            @Override
            public Item setRequired(Boolean required) {
                super.setRequired(required);
                return this;
            }

            @Override
            public Item setRepeats(Boolean repeats) {
                super.setRepeats(repeats);
                return this;
            }

            @Override
            public Item setReadOnly(Boolean readOnly) {
                super.setReadOnly(readOnly);
                return this;
            }

            @Override
            public Item setMaxLength(Integer maxLength) {
                super.setMaxLength(maxLength);
                return this;
            }

            @Override
            public Item setAnswerValueSet(String answerValueSet) {
                super.setAnswerValueSet(answerValueSet);
                return this;
            }

            @Override
            public Item setInitial(List<Initial> initial) {
                super.setInitial(initial);
                return this;
            }
        }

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
        public R6 setSubjectType(List<String> subjectType) {
            super.setSubjectType(subjectType);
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

        @Override
        public R6 setCode(List<Coding> code) {
            super.setCode(code);
            return this;
        }
    }
}
