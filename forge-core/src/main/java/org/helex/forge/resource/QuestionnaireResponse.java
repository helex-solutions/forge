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
import org.helex.forge.datatype.Attachment;
import org.helex.forge.datatype.BackboneElement;
import org.helex.forge.datatype.Coding;
import org.helex.forge.datatype.Identifier;
import org.helex.forge.datatype.Quantity;
import org.helex.forge.datatype.Reference;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

@Getter
@Setter
@Accessors(chain = true)
@Generated("forge-gen")
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/QuestionnaireResponse")
public abstract class QuestionnaireResponse extends DomainResource {
    private List<Reference> basedOn;

    private List<Reference> partOf;

    private String questionnaire;

    private String status;

    private Reference subject;

    private Reference encounter;

    private OffsetDateTime authored;

    private Reference author;

    private Reference source;

    public abstract List<? extends Item> getItem();

    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class Item extends BackboneElement {
        private String linkId;

        private String text;

        public abstract List<? extends Answer> getAnswer();

        public abstract List<? extends Item> getItem();

        @Getter
        @Setter
        @Accessors(chain = true)
        public abstract static class Answer extends BackboneElement {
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

            public abstract List<? extends Item> getItem();
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/QuestionnaireResponse", fhirVersion = "4.0.1")
    @ElementOrder({
        "identifier",
        "basedOn",
        "partOf",
        "questionnaire",
        "status",
        "subject",
        "encounter",
        "authored",
        "author",
        "source",
        "item"
    })
    public static class R4 extends QuestionnaireResponse {
        private Identifier identifier;

        private List<Item> item;

        @Override
        public R4 setBasedOn(List<Reference> basedOn) {
            super.setBasedOn(basedOn);
            return this;
        }

        @Override
        public R4 setPartOf(List<Reference> partOf) {
            super.setPartOf(partOf);
            return this;
        }

        @Override
        public R4 setQuestionnaire(String questionnaire) {
            super.setQuestionnaire(questionnaire);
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
        public R4 setAuthored(OffsetDateTime authored) {
            super.setAuthored(authored);
            return this;
        }

        @Override
        public R4 setAuthor(Reference author) {
            super.setAuthor(author);
            return this;
        }

        @Override
        public R4 setSource(Reference source) {
            super.setSource(source);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"linkId", "definition", "text", "answer", "item"})
        public static class Item extends QuestionnaireResponse.Item {
            private String definition;

            private List<Answer> answer;

            private List<Item> item;

            @Override
            public Item setLinkId(String linkId) {
                super.setLinkId(linkId);
                return this;
            }

            @Override
            public Item setText(String text) {
                super.setText(text);
                return this;
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            @ElementOrder({
                "valueBoolean",
                "valueDecimal",
                "valueInteger",
                "valueDate",
                "valueDateTime",
                "valueTime",
                "valueString",
                "valueUri",
                "valueAttachment",
                "valueCoding",
                "valueQuantity",
                "valueReference",
                "item"
            })
            public static class Answer extends QuestionnaireResponse.Item.Answer {
                private List<Item> item;

                @Override
                public Answer setValueBoolean(Boolean valueBoolean) {
                    super.setValueBoolean(valueBoolean);
                    return this;
                }

                @Override
                public Answer setValueDecimal(BigDecimal valueDecimal) {
                    super.setValueDecimal(valueDecimal);
                    return this;
                }

                @Override
                public Answer setValueInteger(Integer valueInteger) {
                    super.setValueInteger(valueInteger);
                    return this;
                }

                @Override
                public Answer setValueDate(LocalDate valueDate) {
                    super.setValueDate(valueDate);
                    return this;
                }

                @Override
                public Answer setValueDateTime(OffsetDateTime valueDateTime) {
                    super.setValueDateTime(valueDateTime);
                    return this;
                }

                @Override
                public Answer setValueTime(LocalTime valueTime) {
                    super.setValueTime(valueTime);
                    return this;
                }

                @Override
                public Answer setValueString(String valueString) {
                    super.setValueString(valueString);
                    return this;
                }

                @Override
                public Answer setValueUri(String valueUri) {
                    super.setValueUri(valueUri);
                    return this;
                }

                @Override
                public Answer setValueAttachment(Attachment valueAttachment) {
                    super.setValueAttachment(valueAttachment);
                    return this;
                }

                @Override
                public Answer setValueCoding(Coding valueCoding) {
                    super.setValueCoding(valueCoding);
                    return this;
                }

                @Override
                public Answer setValueQuantity(Quantity valueQuantity) {
                    super.setValueQuantity(valueQuantity);
                    return this;
                }

                @Override
                public Answer setValueReference(Reference valueReference) {
                    super.setValueReference(valueReference);
                    return this;
                }
            }
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/QuestionnaireResponse", fhirVersion = "5.0.0")
    @ElementOrder({
        "identifier",
        "basedOn",
        "partOf",
        "questionnaire",
        "status",
        "subject",
        "encounter",
        "authored",
        "author",
        "source",
        "item"
    })
    public static class R5 extends QuestionnaireResponse {
        private List<Identifier> identifier;

        private List<Item> item;

        @Override
        public R5 setBasedOn(List<Reference> basedOn) {
            super.setBasedOn(basedOn);
            return this;
        }

        @Override
        public R5 setPartOf(List<Reference> partOf) {
            super.setPartOf(partOf);
            return this;
        }

        @Override
        public R5 setQuestionnaire(String questionnaire) {
            super.setQuestionnaire(questionnaire);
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
        public R5 setAuthored(OffsetDateTime authored) {
            super.setAuthored(authored);
            return this;
        }

        @Override
        public R5 setAuthor(Reference author) {
            super.setAuthor(author);
            return this;
        }

        @Override
        public R5 setSource(Reference source) {
            super.setSource(source);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"linkId", "definition", "text", "answer", "item"})
        public static class Item extends QuestionnaireResponse.Item {
            private String definition;

            private List<Answer> answer;

            private List<Item> item;

            @Override
            public Item setLinkId(String linkId) {
                super.setLinkId(linkId);
                return this;
            }

            @Override
            public Item setText(String text) {
                super.setText(text);
                return this;
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            @ElementOrder({
                "valueBoolean",
                "valueDecimal",
                "valueInteger",
                "valueDate",
                "valueDateTime",
                "valueTime",
                "valueString",
                "valueUri",
                "valueAttachment",
                "valueCoding",
                "valueQuantity",
                "valueReference",
                "item"
            })
            public static class Answer extends QuestionnaireResponse.Item.Answer {
                private List<Item> item;

                @Override
                public Answer setValueBoolean(Boolean valueBoolean) {
                    super.setValueBoolean(valueBoolean);
                    return this;
                }

                @Override
                public Answer setValueDecimal(BigDecimal valueDecimal) {
                    super.setValueDecimal(valueDecimal);
                    return this;
                }

                @Override
                public Answer setValueInteger(Integer valueInteger) {
                    super.setValueInteger(valueInteger);
                    return this;
                }

                @Override
                public Answer setValueDate(LocalDate valueDate) {
                    super.setValueDate(valueDate);
                    return this;
                }

                @Override
                public Answer setValueDateTime(OffsetDateTime valueDateTime) {
                    super.setValueDateTime(valueDateTime);
                    return this;
                }

                @Override
                public Answer setValueTime(LocalTime valueTime) {
                    super.setValueTime(valueTime);
                    return this;
                }

                @Override
                public Answer setValueString(String valueString) {
                    super.setValueString(valueString);
                    return this;
                }

                @Override
                public Answer setValueUri(String valueUri) {
                    super.setValueUri(valueUri);
                    return this;
                }

                @Override
                public Answer setValueAttachment(Attachment valueAttachment) {
                    super.setValueAttachment(valueAttachment);
                    return this;
                }

                @Override
                public Answer setValueCoding(Coding valueCoding) {
                    super.setValueCoding(valueCoding);
                    return this;
                }

                @Override
                public Answer setValueQuantity(Quantity valueQuantity) {
                    super.setValueQuantity(valueQuantity);
                    return this;
                }

                @Override
                public Answer setValueReference(Reference valueReference) {
                    super.setValueReference(valueReference);
                    return this;
                }
            }
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/QuestionnaireResponse", fhirVersion = "6.0.0-snapshot1")
    @ElementOrder({
        "identifier",
        "basedOn",
        "partOf",
        "questionnaire",
        "status",
        "subject",
        "encounter",
        "authored",
        "author",
        "source",
        "item"
    })
    public static class R6 extends QuestionnaireResponse {
        private List<Identifier> identifier;

        private List<Item> item;

        @Override
        public R6 setBasedOn(List<Reference> basedOn) {
            super.setBasedOn(basedOn);
            return this;
        }

        @Override
        public R6 setPartOf(List<Reference> partOf) {
            super.setPartOf(partOf);
            return this;
        }

        @Override
        public R6 setQuestionnaire(String questionnaire) {
            super.setQuestionnaire(questionnaire);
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
        public R6 setAuthored(OffsetDateTime authored) {
            super.setAuthored(authored);
            return this;
        }

        @Override
        public R6 setAuthor(Reference author) {
            super.setAuthor(author);
            return this;
        }

        @Override
        public R6 setSource(Reference source) {
            super.setSource(source);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"linkId", "definition", "text", "answer", "item"})
        public static class Item extends QuestionnaireResponse.Item {
            private List<String> definition;

            private List<Answer> answer;

            private List<Item> item;

            @Override
            public Item setLinkId(String linkId) {
                super.setLinkId(linkId);
                return this;
            }

            @Override
            public Item setText(String text) {
                super.setText(text);
                return this;
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            @ElementOrder({
                "valueBoolean",
                "valueDecimal",
                "valueInteger",
                "valueDate",
                "valueDateTime",
                "valueTime",
                "valueString",
                "valueUri",
                "valueAttachment",
                "valueCoding",
                "valueQuantity",
                "valueReference",
                "item"
            })
            public static class Answer extends QuestionnaireResponse.Item.Answer {
                private List<Item> item;

                @Override
                public Answer setValueBoolean(Boolean valueBoolean) {
                    super.setValueBoolean(valueBoolean);
                    return this;
                }

                @Override
                public Answer setValueDecimal(BigDecimal valueDecimal) {
                    super.setValueDecimal(valueDecimal);
                    return this;
                }

                @Override
                public Answer setValueInteger(Integer valueInteger) {
                    super.setValueInteger(valueInteger);
                    return this;
                }

                @Override
                public Answer setValueDate(LocalDate valueDate) {
                    super.setValueDate(valueDate);
                    return this;
                }

                @Override
                public Answer setValueDateTime(OffsetDateTime valueDateTime) {
                    super.setValueDateTime(valueDateTime);
                    return this;
                }

                @Override
                public Answer setValueTime(LocalTime valueTime) {
                    super.setValueTime(valueTime);
                    return this;
                }

                @Override
                public Answer setValueString(String valueString) {
                    super.setValueString(valueString);
                    return this;
                }

                @Override
                public Answer setValueUri(String valueUri) {
                    super.setValueUri(valueUri);
                    return this;
                }

                @Override
                public Answer setValueAttachment(Attachment valueAttachment) {
                    super.setValueAttachment(valueAttachment);
                    return this;
                }

                @Override
                public Answer setValueCoding(Coding valueCoding) {
                    super.setValueCoding(valueCoding);
                    return this;
                }

                @Override
                public Answer setValueQuantity(Quantity valueQuantity) {
                    super.setValueQuantity(valueQuantity);
                    return this;
                }

                @Override
                public Answer setValueReference(Reference valueReference) {
                    super.setValueReference(valueReference);
                    return this;
                }
            }
        }
    }
}
