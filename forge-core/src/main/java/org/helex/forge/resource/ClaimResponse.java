package org.helex.forge.resource;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.OffsetDateTime;
import java.util.List;
import javax.annotation.processing.Generated;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Address;
import org.helex.forge.datatype.Age;
import org.helex.forge.datatype.Annotation;
import org.helex.forge.datatype.Attachment;
import org.helex.forge.datatype.Availability;
import org.helex.forge.datatype.BackboneElement;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.datatype.CodeableReference;
import org.helex.forge.datatype.Coding;
import org.helex.forge.datatype.ContactDetail;
import org.helex.forge.datatype.ContactPoint;
import org.helex.forge.datatype.Count;
import org.helex.forge.datatype.DataRequirement;
import org.helex.forge.datatype.Distance;
import org.helex.forge.datatype.Dosage;
import org.helex.forge.datatype.Duration;
import org.helex.forge.datatype.Expression;
import org.helex.forge.datatype.ExtendedContactDetail;
import org.helex.forge.datatype.HumanName;
import org.helex.forge.datatype.Identifier;
import org.helex.forge.datatype.Meta;
import org.helex.forge.datatype.Money;
import org.helex.forge.datatype.ParameterDefinition;
import org.helex.forge.datatype.Period;
import org.helex.forge.datatype.Quantity;
import org.helex.forge.datatype.Range;
import org.helex.forge.datatype.Ratio;
import org.helex.forge.datatype.RatioRange;
import org.helex.forge.datatype.Reference;
import org.helex.forge.datatype.RelatedArtifact;
import org.helex.forge.datatype.SampledData;
import org.helex.forge.datatype.Signature;
import org.helex.forge.datatype.Timing;
import org.helex.forge.datatype.TriggerDefinition;
import org.helex.forge.datatype.UsageContext;
import org.helex.forge.datatype.VirtualServiceDetail;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

@Getter
@Setter
@Accessors(chain = true)
@Generated("forge-gen")
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/ClaimResponse")
public abstract class ClaimResponse extends DomainResource {
    private List<Identifier> identifier;

    private String status;

    private CodeableConcept type;

    private CodeableConcept subType;

    private String use;

    private OffsetDateTime created;

    private Reference insurer;

    private Reference requestor;

    private Reference request;

    private String outcome;

    private String disposition;

    private String preAuthRef;

    private Period preAuthPeriod;

    private CodeableConcept payeeType;

    private List<Total> total;

    private Payment payment;

    private CodeableConcept fundsReserve;

    private CodeableConcept formCode;

    private Attachment form;

    private List<Reference> communicationRequest;

    private List<Insurance> insurance;

    public abstract List<? extends Item> getItem();

    public abstract List<? extends AddItem> getAddItem();

    public abstract List<? extends Item.Adjudication> getAdjudication();

    public abstract List<? extends ProcessNote> getProcessNote();

    public abstract List<? extends Error> getError();

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Total extends BackboneElement {
        private CodeableConcept category;

        private Money amount;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Payment extends BackboneElement {
        private CodeableConcept type;

        private Money adjustment;

        private CodeableConcept adjustmentReason;

        private LocalDate date;

        private Money amount;

        private Identifier identifier;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Insurance extends BackboneElement {
        private Integer sequence;

        private Boolean focal;

        private Reference coverage;

        private String businessArrangement;

        private Reference claimResponse;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class Item extends BackboneElement {
        private Integer itemSequence;

        private List<Integer> noteNumber;

        public abstract List<? extends Adjudication> getAdjudication();

        public abstract List<? extends Detail> getDetail();

        @Getter
        @Setter
        @Accessors(chain = true)
        public abstract static class Adjudication extends BackboneElement {
            private CodeableConcept category;

            private CodeableConcept reason;

            private Money amount;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public abstract static class Detail extends BackboneElement {
            private Integer detailSequence;

            private List<Integer> noteNumber;

            public abstract List<? extends Adjudication> getAdjudication();

            public abstract List<? extends SubDetail> getSubDetail();

            @Getter
            @Setter
            @Accessors(chain = true)
            public abstract static class SubDetail extends BackboneElement {
                private Integer subDetailSequence;

                private List<Integer> noteNumber;

                public abstract List<? extends Adjudication> getAdjudication();
            }
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class AddItem extends BackboneElement {
        private List<Integer> itemSequence;

        private List<Integer> detailSequence;

        private List<Integer> subdetailSequence;

        private List<Reference> provider;

        private CodeableConcept productOrService;

        private List<CodeableConcept> modifier;

        private List<CodeableConcept> programCode;

        private LocalDate servicedDate;

        private Period servicedPeriod;

        private CodeableConcept locationCodeableConcept;

        private Address locationAddress;

        private Reference locationReference;

        private Quantity quantity;

        private Money unitPrice;

        private BigDecimal factor;

        private Money net;

        private List<Integer> noteNumber;

        public abstract List<? extends Item.Adjudication> getAdjudication();

        public abstract List<? extends Detail> getDetail();

        @Getter
        @Setter
        @Accessors(chain = true)
        public abstract static class Detail extends BackboneElement {
            private CodeableConcept productOrService;

            private List<CodeableConcept> modifier;

            private Quantity quantity;

            private Money unitPrice;

            private BigDecimal factor;

            private Money net;

            private List<Integer> noteNumber;

            public abstract List<? extends Item.Adjudication> getAdjudication();

            public abstract List<? extends SubDetail> getSubDetail();

            @Getter
            @Setter
            @Accessors(chain = true)
            public abstract static class SubDetail extends BackboneElement {
                private CodeableConcept productOrService;

                private List<CodeableConcept> modifier;

                private Quantity quantity;

                private Money unitPrice;

                private BigDecimal factor;

                private Money net;

                private List<Integer> noteNumber;

                public abstract List<? extends Item.Adjudication> getAdjudication();
            }
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class ProcessNote extends BackboneElement {
        private Integer number;

        private String text;

        private CodeableConcept language;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class Error extends BackboneElement {
        private Integer itemSequence;

        private Integer detailSequence;

        private Integer subDetailSequence;

        private CodeableConcept code;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/ClaimResponse", fhirVersion = "4.0.1")
    @ElementOrder({
        "identifier",
        "status",
        "type",
        "subType",
        "use",
        "patient",
        "created",
        "insurer",
        "requestor",
        "request",
        "outcome",
        "disposition",
        "preAuthRef",
        "preAuthPeriod",
        "payeeType",
        "item",
        "addItem",
        "adjudication",
        "total",
        "payment",
        "fundsReserve",
        "formCode",
        "form",
        "processNote",
        "communicationRequest",
        "insurance",
        "error"
    })
    public static class R4 extends ClaimResponse {
        private Reference patient;

        private List<Item> item;

        private List<AddItem> addItem;

        private List<Item.Adjudication> adjudication;

        private List<ProcessNote> processNote;

        private List<Error> error;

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
        public R4 setSubType(CodeableConcept subType) {
            super.setSubType(subType);
            return this;
        }

        @Override
        public R4 setUse(String use) {
            super.setUse(use);
            return this;
        }

        @Override
        public R4 setCreated(OffsetDateTime created) {
            super.setCreated(created);
            return this;
        }

        @Override
        public R4 setInsurer(Reference insurer) {
            super.setInsurer(insurer);
            return this;
        }

        @Override
        public R4 setRequestor(Reference requestor) {
            super.setRequestor(requestor);
            return this;
        }

        @Override
        public R4 setRequest(Reference request) {
            super.setRequest(request);
            return this;
        }

        @Override
        public R4 setOutcome(String outcome) {
            super.setOutcome(outcome);
            return this;
        }

        @Override
        public R4 setDisposition(String disposition) {
            super.setDisposition(disposition);
            return this;
        }

        @Override
        public R4 setPreAuthRef(String preAuthRef) {
            super.setPreAuthRef(preAuthRef);
            return this;
        }

        @Override
        public R4 setPreAuthPeriod(Period preAuthPeriod) {
            super.setPreAuthPeriod(preAuthPeriod);
            return this;
        }

        @Override
        public R4 setPayeeType(CodeableConcept payeeType) {
            super.setPayeeType(payeeType);
            return this;
        }

        @Override
        public R4 setTotal(List<Total> total) {
            super.setTotal(total);
            return this;
        }

        @Override
        public R4 setPayment(Payment payment) {
            super.setPayment(payment);
            return this;
        }

        @Override
        public R4 setFundsReserve(CodeableConcept fundsReserve) {
            super.setFundsReserve(fundsReserve);
            return this;
        }

        @Override
        public R4 setFormCode(CodeableConcept formCode) {
            super.setFormCode(formCode);
            return this;
        }

        @Override
        public R4 setForm(Attachment form) {
            super.setForm(form);
            return this;
        }

        @Override
        public R4 setCommunicationRequest(List<Reference> communicationRequest) {
            super.setCommunicationRequest(communicationRequest);
            return this;
        }

        @Override
        public R4 setInsurance(List<Insurance> insurance) {
            super.setInsurance(insurance);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"itemSequence", "noteNumber", "adjudication", "detail"})
        public static class Item extends ClaimResponse.Item {
            private List<Adjudication> adjudication;

            private List<Detail> detail;

            @Override
            public Item setItemSequence(Integer itemSequence) {
                super.setItemSequence(itemSequence);
                return this;
            }

            @Override
            public Item setNoteNumber(List<Integer> noteNumber) {
                super.setNoteNumber(noteNumber);
                return this;
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            @ElementOrder({"category", "reason", "amount", "value"})
            public static class Adjudication extends ClaimResponse.Item.Adjudication {
                private BigDecimal value;

                @Override
                public Adjudication setCategory(CodeableConcept category) {
                    super.setCategory(category);
                    return this;
                }

                @Override
                public Adjudication setReason(CodeableConcept reason) {
                    super.setReason(reason);
                    return this;
                }

                @Override
                public Adjudication setAmount(Money amount) {
                    super.setAmount(amount);
                    return this;
                }
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            @ElementOrder({"detailSequence", "noteNumber", "adjudication", "subDetail"})
            public static class Detail extends ClaimResponse.Item.Detail {
                private List<Adjudication> adjudication;

                private List<SubDetail> subDetail;

                @Override
                public Detail setDetailSequence(Integer detailSequence) {
                    super.setDetailSequence(detailSequence);
                    return this;
                }

                @Override
                public Detail setNoteNumber(List<Integer> noteNumber) {
                    super.setNoteNumber(noteNumber);
                    return this;
                }

                @Getter
                @Setter
                @Accessors(chain = true)
                @ElementOrder({"subDetailSequence", "noteNumber", "adjudication"})
                public static class SubDetail extends ClaimResponse.Item.Detail.SubDetail {
                    private List<Adjudication> adjudication;

                    @Override
                    public SubDetail setSubDetailSequence(Integer subDetailSequence) {
                        super.setSubDetailSequence(subDetailSequence);
                        return this;
                    }

                    @Override
                    public SubDetail setNoteNumber(List<Integer> noteNumber) {
                        super.setNoteNumber(noteNumber);
                        return this;
                    }
                }
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({
            "itemSequence",
            "detailSequence",
            "subdetailSequence",
            "provider",
            "productOrService",
            "modifier",
            "programCode",
            "servicedDate",
            "servicedPeriod",
            "locationCodeableConcept",
            "locationAddress",
            "locationReference",
            "quantity",
            "unitPrice",
            "factor",
            "net",
            "bodySite",
            "subSite",
            "noteNumber",
            "adjudication",
            "detail"
        })
        public static class AddItem extends ClaimResponse.AddItem {
            private CodeableConcept bodySite;

            private List<CodeableConcept> subSite;

            private List<Item.Adjudication> adjudication;

            private List<Detail> detail;

            @Override
            public AddItem setItemSequence(List<Integer> itemSequence) {
                super.setItemSequence(itemSequence);
                return this;
            }

            @Override
            public AddItem setDetailSequence(List<Integer> detailSequence) {
                super.setDetailSequence(detailSequence);
                return this;
            }

            @Override
            public AddItem setSubdetailSequence(List<Integer> subdetailSequence) {
                super.setSubdetailSequence(subdetailSequence);
                return this;
            }

            @Override
            public AddItem setProvider(List<Reference> provider) {
                super.setProvider(provider);
                return this;
            }

            @Override
            public AddItem setProductOrService(CodeableConcept productOrService) {
                super.setProductOrService(productOrService);
                return this;
            }

            @Override
            public AddItem setModifier(List<CodeableConcept> modifier) {
                super.setModifier(modifier);
                return this;
            }

            @Override
            public AddItem setProgramCode(List<CodeableConcept> programCode) {
                super.setProgramCode(programCode);
                return this;
            }

            @Override
            public AddItem setServicedDate(LocalDate servicedDate) {
                super.setServicedDate(servicedDate);
                return this;
            }

            @Override
            public AddItem setServicedPeriod(Period servicedPeriod) {
                super.setServicedPeriod(servicedPeriod);
                return this;
            }

            @Override
            public AddItem setLocationCodeableConcept(CodeableConcept locationCodeableConcept) {
                super.setLocationCodeableConcept(locationCodeableConcept);
                return this;
            }

            @Override
            public AddItem setLocationAddress(Address locationAddress) {
                super.setLocationAddress(locationAddress);
                return this;
            }

            @Override
            public AddItem setLocationReference(Reference locationReference) {
                super.setLocationReference(locationReference);
                return this;
            }

            @Override
            public AddItem setQuantity(Quantity quantity) {
                super.setQuantity(quantity);
                return this;
            }

            @Override
            public AddItem setUnitPrice(Money unitPrice) {
                super.setUnitPrice(unitPrice);
                return this;
            }

            @Override
            public AddItem setFactor(BigDecimal factor) {
                super.setFactor(factor);
                return this;
            }

            @Override
            public AddItem setNet(Money net) {
                super.setNet(net);
                return this;
            }

            @Override
            public AddItem setNoteNumber(List<Integer> noteNumber) {
                super.setNoteNumber(noteNumber);
                return this;
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            @ElementOrder({
                "productOrService",
                "modifier",
                "quantity",
                "unitPrice",
                "factor",
                "net",
                "noteNumber",
                "adjudication",
                "subDetail"
            })
            public static class Detail extends ClaimResponse.AddItem.Detail {
                private List<Item.Adjudication> adjudication;

                private List<SubDetail> subDetail;

                @Override
                public Detail setProductOrService(CodeableConcept productOrService) {
                    super.setProductOrService(productOrService);
                    return this;
                }

                @Override
                public Detail setModifier(List<CodeableConcept> modifier) {
                    super.setModifier(modifier);
                    return this;
                }

                @Override
                public Detail setQuantity(Quantity quantity) {
                    super.setQuantity(quantity);
                    return this;
                }

                @Override
                public Detail setUnitPrice(Money unitPrice) {
                    super.setUnitPrice(unitPrice);
                    return this;
                }

                @Override
                public Detail setFactor(BigDecimal factor) {
                    super.setFactor(factor);
                    return this;
                }

                @Override
                public Detail setNet(Money net) {
                    super.setNet(net);
                    return this;
                }

                @Override
                public Detail setNoteNumber(List<Integer> noteNumber) {
                    super.setNoteNumber(noteNumber);
                    return this;
                }

                @Getter
                @Setter
                @Accessors(chain = true)
                @ElementOrder({
                    "productOrService",
                    "modifier",
                    "quantity",
                    "unitPrice",
                    "factor",
                    "net",
                    "noteNumber",
                    "adjudication"
                })
                public static class SubDetail extends ClaimResponse.AddItem.Detail.SubDetail {
                    private List<Item.Adjudication> adjudication;

                    @Override
                    public SubDetail setProductOrService(CodeableConcept productOrService) {
                        super.setProductOrService(productOrService);
                        return this;
                    }

                    @Override
                    public SubDetail setModifier(List<CodeableConcept> modifier) {
                        super.setModifier(modifier);
                        return this;
                    }

                    @Override
                    public SubDetail setQuantity(Quantity quantity) {
                        super.setQuantity(quantity);
                        return this;
                    }

                    @Override
                    public SubDetail setUnitPrice(Money unitPrice) {
                        super.setUnitPrice(unitPrice);
                        return this;
                    }

                    @Override
                    public SubDetail setFactor(BigDecimal factor) {
                        super.setFactor(factor);
                        return this;
                    }

                    @Override
                    public SubDetail setNet(Money net) {
                        super.setNet(net);
                        return this;
                    }

                    @Override
                    public SubDetail setNoteNumber(List<Integer> noteNumber) {
                        super.setNoteNumber(noteNumber);
                        return this;
                    }
                }
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"number", "type", "text", "language"})
        public static class ProcessNote extends ClaimResponse.ProcessNote {
            private String type;

            @Override
            public ProcessNote setNumber(Integer number) {
                super.setNumber(number);
                return this;
            }

            @Override
            public ProcessNote setText(String text) {
                super.setText(text);
                return this;
            }

            @Override
            public ProcessNote setLanguage(CodeableConcept language) {
                super.setLanguage(language);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"itemSequence", "detailSequence", "subDetailSequence", "code"})
        public static class Error extends ClaimResponse.Error {
            @Override
            public Error setItemSequence(Integer itemSequence) {
                super.setItemSequence(itemSequence);
                return this;
            }

            @Override
            public Error setDetailSequence(Integer detailSequence) {
                super.setDetailSequence(detailSequence);
                return this;
            }

            @Override
            public Error setSubDetailSequence(Integer subDetailSequence) {
                super.setSubDetailSequence(subDetailSequence);
                return this;
            }

            @Override
            public Error setCode(CodeableConcept code) {
                super.setCode(code);
                return this;
            }
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/ClaimResponse", fhirVersion = "5.0.0")
    @ElementOrder({
        "identifier",
        "traceNumber",
        "status",
        "type",
        "subType",
        "use",
        "patient",
        "created",
        "insurer",
        "requestor",
        "request",
        "outcome",
        "decision",
        "disposition",
        "preAuthRef",
        "preAuthPeriod",
        "event",
        "payeeType",
        "encounter",
        "diagnosisRelatedGroup",
        "item",
        "addItem",
        "adjudication",
        "total",
        "payment",
        "fundsReserve",
        "formCode",
        "form",
        "processNote",
        "communicationRequest",
        "insurance",
        "error"
    })
    public static class R5 extends ClaimResponse {
        private List<Identifier> traceNumber;

        private Reference patient;

        private CodeableConcept decision;

        private List<Event> event;

        private List<Reference> encounter;

        private CodeableConcept diagnosisRelatedGroup;

        private List<Item> item;

        private List<AddItem> addItem;

        private List<Item.Adjudication> adjudication;

        private List<ProcessNote> processNote;

        private List<Error> error;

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
        public R5 setSubType(CodeableConcept subType) {
            super.setSubType(subType);
            return this;
        }

        @Override
        public R5 setUse(String use) {
            super.setUse(use);
            return this;
        }

        @Override
        public R5 setCreated(OffsetDateTime created) {
            super.setCreated(created);
            return this;
        }

        @Override
        public R5 setInsurer(Reference insurer) {
            super.setInsurer(insurer);
            return this;
        }

        @Override
        public R5 setRequestor(Reference requestor) {
            super.setRequestor(requestor);
            return this;
        }

        @Override
        public R5 setRequest(Reference request) {
            super.setRequest(request);
            return this;
        }

        @Override
        public R5 setOutcome(String outcome) {
            super.setOutcome(outcome);
            return this;
        }

        @Override
        public R5 setDisposition(String disposition) {
            super.setDisposition(disposition);
            return this;
        }

        @Override
        public R5 setPreAuthRef(String preAuthRef) {
            super.setPreAuthRef(preAuthRef);
            return this;
        }

        @Override
        public R5 setPreAuthPeriod(Period preAuthPeriod) {
            super.setPreAuthPeriod(preAuthPeriod);
            return this;
        }

        @Override
        public R5 setPayeeType(CodeableConcept payeeType) {
            super.setPayeeType(payeeType);
            return this;
        }

        @Override
        public R5 setTotal(List<Total> total) {
            super.setTotal(total);
            return this;
        }

        @Override
        public R5 setPayment(Payment payment) {
            super.setPayment(payment);
            return this;
        }

        @Override
        public R5 setFundsReserve(CodeableConcept fundsReserve) {
            super.setFundsReserve(fundsReserve);
            return this;
        }

        @Override
        public R5 setFormCode(CodeableConcept formCode) {
            super.setFormCode(formCode);
            return this;
        }

        @Override
        public R5 setForm(Attachment form) {
            super.setForm(form);
            return this;
        }

        @Override
        public R5 setCommunicationRequest(List<Reference> communicationRequest) {
            super.setCommunicationRequest(communicationRequest);
            return this;
        }

        @Override
        public R5 setInsurance(List<Insurance> insurance) {
            super.setInsurance(insurance);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Event extends BackboneElement {
            private CodeableConcept type;

            private OffsetDateTime whenDateTime;

            private Period whenPeriod;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"itemSequence", "traceNumber", "noteNumber", "reviewOutcome", "adjudication", "detail"})
        public static class Item extends ClaimResponse.Item {
            private List<Identifier> traceNumber;

            private ReviewOutcome reviewOutcome;

            private List<Adjudication> adjudication;

            private List<Detail> detail;

            @Override
            public Item setItemSequence(Integer itemSequence) {
                super.setItemSequence(itemSequence);
                return this;
            }

            @Override
            public Item setNoteNumber(List<Integer> noteNumber) {
                super.setNoteNumber(noteNumber);
                return this;
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            public static class ReviewOutcome extends BackboneElement {
                private CodeableConcept decision;

                private List<CodeableConcept> reason;

                private String preAuthRef;

                private Period preAuthPeriod;
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            @ElementOrder({"category", "reason", "amount", "quantity"})
            public static class Adjudication extends ClaimResponse.Item.Adjudication {
                private Quantity quantity;

                @Override
                public Adjudication setCategory(CodeableConcept category) {
                    super.setCategory(category);
                    return this;
                }

                @Override
                public Adjudication setReason(CodeableConcept reason) {
                    super.setReason(reason);
                    return this;
                }

                @Override
                public Adjudication setAmount(Money amount) {
                    super.setAmount(amount);
                    return this;
                }
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            @ElementOrder({"detailSequence", "traceNumber", "noteNumber", "reviewOutcome", "adjudication", "subDetail"})
            public static class Detail extends ClaimResponse.Item.Detail {
                private List<Identifier> traceNumber;

                private ReviewOutcome reviewOutcome;

                private List<Adjudication> adjudication;

                private List<SubDetail> subDetail;

                @Override
                public Detail setDetailSequence(Integer detailSequence) {
                    super.setDetailSequence(detailSequence);
                    return this;
                }

                @Override
                public Detail setNoteNumber(List<Integer> noteNumber) {
                    super.setNoteNumber(noteNumber);
                    return this;
                }

                @Getter
                @Setter
                @Accessors(chain = true)
                @ElementOrder({"subDetailSequence", "traceNumber", "noteNumber", "reviewOutcome", "adjudication"})
                public static class SubDetail extends ClaimResponse.Item.Detail.SubDetail {
                    private List<Identifier> traceNumber;

                    private ReviewOutcome reviewOutcome;

                    private List<Adjudication> adjudication;

                    @Override
                    public SubDetail setSubDetailSequence(Integer subDetailSequence) {
                        super.setSubDetailSequence(subDetailSequence);
                        return this;
                    }

                    @Override
                    public SubDetail setNoteNumber(List<Integer> noteNumber) {
                        super.setNoteNumber(noteNumber);
                        return this;
                    }
                }
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({
            "itemSequence",
            "detailSequence",
            "subdetailSequence",
            "traceNumber",
            "provider",
            "revenue",
            "productOrService",
            "productOrServiceEnd",
            "request",
            "modifier",
            "programCode",
            "servicedDate",
            "servicedPeriod",
            "locationCodeableConcept",
            "locationAddress",
            "locationReference",
            "quantity",
            "unitPrice",
            "factor",
            "tax",
            "net",
            "bodySite",
            "noteNumber",
            "reviewOutcome",
            "adjudication",
            "detail"
        })
        public static class AddItem extends ClaimResponse.AddItem {
            private List<Identifier> traceNumber;

            private CodeableConcept revenue;

            private CodeableConcept productOrServiceEnd;

            private List<Reference> request;

            private Money tax;

            private List<BodySite> bodySite;

            private Item.ReviewOutcome reviewOutcome;

            private List<Item.Adjudication> adjudication;

            private List<Detail> detail;

            @Override
            public AddItem setItemSequence(List<Integer> itemSequence) {
                super.setItemSequence(itemSequence);
                return this;
            }

            @Override
            public AddItem setDetailSequence(List<Integer> detailSequence) {
                super.setDetailSequence(detailSequence);
                return this;
            }

            @Override
            public AddItem setSubdetailSequence(List<Integer> subdetailSequence) {
                super.setSubdetailSequence(subdetailSequence);
                return this;
            }

            @Override
            public AddItem setProvider(List<Reference> provider) {
                super.setProvider(provider);
                return this;
            }

            @Override
            public AddItem setProductOrService(CodeableConcept productOrService) {
                super.setProductOrService(productOrService);
                return this;
            }

            @Override
            public AddItem setModifier(List<CodeableConcept> modifier) {
                super.setModifier(modifier);
                return this;
            }

            @Override
            public AddItem setProgramCode(List<CodeableConcept> programCode) {
                super.setProgramCode(programCode);
                return this;
            }

            @Override
            public AddItem setServicedDate(LocalDate servicedDate) {
                super.setServicedDate(servicedDate);
                return this;
            }

            @Override
            public AddItem setServicedPeriod(Period servicedPeriod) {
                super.setServicedPeriod(servicedPeriod);
                return this;
            }

            @Override
            public AddItem setLocationCodeableConcept(CodeableConcept locationCodeableConcept) {
                super.setLocationCodeableConcept(locationCodeableConcept);
                return this;
            }

            @Override
            public AddItem setLocationAddress(Address locationAddress) {
                super.setLocationAddress(locationAddress);
                return this;
            }

            @Override
            public AddItem setLocationReference(Reference locationReference) {
                super.setLocationReference(locationReference);
                return this;
            }

            @Override
            public AddItem setQuantity(Quantity quantity) {
                super.setQuantity(quantity);
                return this;
            }

            @Override
            public AddItem setUnitPrice(Money unitPrice) {
                super.setUnitPrice(unitPrice);
                return this;
            }

            @Override
            public AddItem setFactor(BigDecimal factor) {
                super.setFactor(factor);
                return this;
            }

            @Override
            public AddItem setNet(Money net) {
                super.setNet(net);
                return this;
            }

            @Override
            public AddItem setNoteNumber(List<Integer> noteNumber) {
                super.setNoteNumber(noteNumber);
                return this;
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            public static class BodySite extends BackboneElement {
                private List<CodeableReference> site;

                private List<CodeableConcept> subSite;
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            @ElementOrder({
                "traceNumber",
                "revenue",
                "productOrService",
                "productOrServiceEnd",
                "modifier",
                "quantity",
                "unitPrice",
                "factor",
                "tax",
                "net",
                "noteNumber",
                "reviewOutcome",
                "adjudication",
                "subDetail"
            })
            public static class Detail extends ClaimResponse.AddItem.Detail {
                private List<Identifier> traceNumber;

                private CodeableConcept revenue;

                private CodeableConcept productOrServiceEnd;

                private Money tax;

                private Item.ReviewOutcome reviewOutcome;

                private List<Item.Adjudication> adjudication;

                private List<SubDetail> subDetail;

                @Override
                public Detail setProductOrService(CodeableConcept productOrService) {
                    super.setProductOrService(productOrService);
                    return this;
                }

                @Override
                public Detail setModifier(List<CodeableConcept> modifier) {
                    super.setModifier(modifier);
                    return this;
                }

                @Override
                public Detail setQuantity(Quantity quantity) {
                    super.setQuantity(quantity);
                    return this;
                }

                @Override
                public Detail setUnitPrice(Money unitPrice) {
                    super.setUnitPrice(unitPrice);
                    return this;
                }

                @Override
                public Detail setFactor(BigDecimal factor) {
                    super.setFactor(factor);
                    return this;
                }

                @Override
                public Detail setNet(Money net) {
                    super.setNet(net);
                    return this;
                }

                @Override
                public Detail setNoteNumber(List<Integer> noteNumber) {
                    super.setNoteNumber(noteNumber);
                    return this;
                }

                @Getter
                @Setter
                @Accessors(chain = true)
                @ElementOrder({
                    "traceNumber",
                    "revenue",
                    "productOrService",
                    "productOrServiceEnd",
                    "modifier",
                    "quantity",
                    "unitPrice",
                    "factor",
                    "tax",
                    "net",
                    "noteNumber",
                    "reviewOutcome",
                    "adjudication"
                })
                public static class SubDetail extends ClaimResponse.AddItem.Detail.SubDetail {
                    private List<Identifier> traceNumber;

                    private CodeableConcept revenue;

                    private CodeableConcept productOrServiceEnd;

                    private Money tax;

                    private Item.ReviewOutcome reviewOutcome;

                    private List<Item.Adjudication> adjudication;

                    @Override
                    public SubDetail setProductOrService(CodeableConcept productOrService) {
                        super.setProductOrService(productOrService);
                        return this;
                    }

                    @Override
                    public SubDetail setModifier(List<CodeableConcept> modifier) {
                        super.setModifier(modifier);
                        return this;
                    }

                    @Override
                    public SubDetail setQuantity(Quantity quantity) {
                        super.setQuantity(quantity);
                        return this;
                    }

                    @Override
                    public SubDetail setUnitPrice(Money unitPrice) {
                        super.setUnitPrice(unitPrice);
                        return this;
                    }

                    @Override
                    public SubDetail setFactor(BigDecimal factor) {
                        super.setFactor(factor);
                        return this;
                    }

                    @Override
                    public SubDetail setNet(Money net) {
                        super.setNet(net);
                        return this;
                    }

                    @Override
                    public SubDetail setNoteNumber(List<Integer> noteNumber) {
                        super.setNoteNumber(noteNumber);
                        return this;
                    }
                }
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"number", "type", "text", "language"})
        public static class ProcessNote extends ClaimResponse.ProcessNote {
            private CodeableConcept type;

            @Override
            public ProcessNote setNumber(Integer number) {
                super.setNumber(number);
                return this;
            }

            @Override
            public ProcessNote setText(String text) {
                super.setText(text);
                return this;
            }

            @Override
            public ProcessNote setLanguage(CodeableConcept language) {
                super.setLanguage(language);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"itemSequence", "detailSequence", "subDetailSequence", "code", "expression"})
        public static class Error extends ClaimResponse.Error {
            private List<String> expression;

            @Override
            public Error setItemSequence(Integer itemSequence) {
                super.setItemSequence(itemSequence);
                return this;
            }

            @Override
            public Error setDetailSequence(Integer detailSequence) {
                super.setDetailSequence(detailSequence);
                return this;
            }

            @Override
            public Error setSubDetailSequence(Integer subDetailSequence) {
                super.setSubDetailSequence(subDetailSequence);
                return this;
            }

            @Override
            public Error setCode(CodeableConcept code) {
                super.setCode(code);
                return this;
            }
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/ClaimResponse", fhirVersion = "6.0.0-snapshot1")
    @ElementOrder({
        "identifier",
        "traceNumber",
        "status",
        "statusReason",
        "type",
        "subType",
        "use",
        "subject",
        "created",
        "insurer",
        "requestor",
        "request",
        "outcome",
        "decision",
        "disposition",
        "preAuthRef",
        "preAuthPeriod",
        "event",
        "payeeType",
        "encounter",
        "diagnosisRelatedGroup",
        "supportingInfo",
        "item",
        "addItem",
        "adjudication",
        "total",
        "payment",
        "fundsReserve",
        "formCode",
        "form",
        "processNote",
        "communicationRequest",
        "insurance",
        "error"
    })
    public static class R6 extends ClaimResponse {
        private List<Identifier> traceNumber;

        private String statusReason;

        private Reference subject;

        private CodeableConcept decision;

        private List<Event> event;

        private List<Reference> encounter;

        private CodeableConcept diagnosisRelatedGroup;

        private List<SupportingInfo> supportingInfo;

        private List<Item> item;

        private List<AddItem> addItem;

        private List<Item.Adjudication> adjudication;

        private List<ProcessNote> processNote;

        private List<Error> error;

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
        public R6 setSubType(CodeableConcept subType) {
            super.setSubType(subType);
            return this;
        }

        @Override
        public R6 setUse(String use) {
            super.setUse(use);
            return this;
        }

        @Override
        public R6 setCreated(OffsetDateTime created) {
            super.setCreated(created);
            return this;
        }

        @Override
        public R6 setInsurer(Reference insurer) {
            super.setInsurer(insurer);
            return this;
        }

        @Override
        public R6 setRequestor(Reference requestor) {
            super.setRequestor(requestor);
            return this;
        }

        @Override
        public R6 setRequest(Reference request) {
            super.setRequest(request);
            return this;
        }

        @Override
        public R6 setOutcome(String outcome) {
            super.setOutcome(outcome);
            return this;
        }

        @Override
        public R6 setDisposition(String disposition) {
            super.setDisposition(disposition);
            return this;
        }

        @Override
        public R6 setPreAuthRef(String preAuthRef) {
            super.setPreAuthRef(preAuthRef);
            return this;
        }

        @Override
        public R6 setPreAuthPeriod(Period preAuthPeriod) {
            super.setPreAuthPeriod(preAuthPeriod);
            return this;
        }

        @Override
        public R6 setPayeeType(CodeableConcept payeeType) {
            super.setPayeeType(payeeType);
            return this;
        }

        @Override
        public R6 setTotal(List<Total> total) {
            super.setTotal(total);
            return this;
        }

        @Override
        public R6 setPayment(Payment payment) {
            super.setPayment(payment);
            return this;
        }

        @Override
        public R6 setFundsReserve(CodeableConcept fundsReserve) {
            super.setFundsReserve(fundsReserve);
            return this;
        }

        @Override
        public R6 setFormCode(CodeableConcept formCode) {
            super.setFormCode(formCode);
            return this;
        }

        @Override
        public R6 setForm(Attachment form) {
            super.setForm(form);
            return this;
        }

        @Override
        public R6 setCommunicationRequest(List<Reference> communicationRequest) {
            super.setCommunicationRequest(communicationRequest);
            return this;
        }

        @Override
        public R6 setInsurance(List<Insurance> insurance) {
            super.setInsurance(insurance);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Event extends BackboneElement {
            private CodeableConcept type;

            private OffsetDateTime whenDateTime;

            private Period whenPeriod;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class SupportingInfo extends BackboneElement {
            private Integer sequence;

            private CodeableConcept category;

            private CodeableConcept subCategory;

            private CodeableConcept code;

            private OffsetDateTime timingDateTime;

            private Period timingPeriod;

            private Timing timingTiming;

            private String valueBase64Binary;

            private Boolean valueBoolean;

            private String valueCanonical;

            private String valueCode;

            private LocalDate valueDate;

            private OffsetDateTime valueDateTime;

            private BigDecimal valueDecimal;

            private String valueId;

            private OffsetDateTime valueInstant;

            private Integer valueInteger;

            private Long valueInteger64;

            private String valueMarkdown;

            private String valueOid;

            private Integer valuePositiveInt;

            private String valueString;

            private LocalTime valueTime;

            private Integer valueUnsignedInt;

            private String valueUri;

            private String valueUrl;

            private String valueUuid;

            private Address valueAddress;

            private Age valueAge;

            private Annotation valueAnnotation;

            private Attachment valueAttachment;

            private CodeableConcept valueCodeableConcept;

            private CodeableReference valueCodeableReference;

            private Coding valueCoding;

            private ContactPoint valueContactPoint;

            private Count valueCount;

            private Distance valueDistance;

            private Duration valueDuration;

            private HumanName valueHumanName;

            private Identifier valueIdentifier;

            private Money valueMoney;

            private Period valuePeriod;

            private Quantity valueQuantity;

            private Range valueRange;

            private Ratio valueRatio;

            private RatioRange valueRatioRange;

            private Reference valueReference;

            private SampledData valueSampledData;

            private Signature valueSignature;

            private Timing valueTiming;

            private ContactDetail valueContactDetail;

            private DataRequirement valueDataRequirement;

            private Expression valueExpression;

            private ParameterDefinition valueParameterDefinition;

            private RelatedArtifact valueRelatedArtifact;

            private TriggerDefinition valueTriggerDefinition;

            private UsageContext valueUsageContext;

            private Availability valueAvailability;

            private ExtendedContactDetail valueExtendedContactDetail;

            private VirtualServiceDetail valueVirtualServiceDetail;

            private Dosage.R6 valueDosage;

            private Meta valueMeta;

            private CodeableConcept reason;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({
            "itemSequence",
            "traceNumber",
            "informationSequence",
            "noteNumber",
            "reviewOutcome",
            "adjudication",
            "detail"
        })
        public static class Item extends ClaimResponse.Item {
            private List<Identifier> traceNumber;

            private List<Integer> informationSequence;

            private ReviewOutcome reviewOutcome;

            private List<Adjudication> adjudication;

            private List<Detail> detail;

            @Override
            public Item setItemSequence(Integer itemSequence) {
                super.setItemSequence(itemSequence);
                return this;
            }

            @Override
            public Item setNoteNumber(List<Integer> noteNumber) {
                super.setNoteNumber(noteNumber);
                return this;
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            public static class ReviewOutcome extends BackboneElement {
                private CodeableConcept decision;

                private List<CodeableConcept> reason;

                private String preAuthRef;

                private Period preAuthPeriod;
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            @ElementOrder({"category", "reason", "amount", "quantity", "decisionDate"})
            public static class Adjudication extends ClaimResponse.Item.Adjudication {
                private Quantity quantity;

                private OffsetDateTime decisionDate;

                @Override
                public Adjudication setCategory(CodeableConcept category) {
                    super.setCategory(category);
                    return this;
                }

                @Override
                public Adjudication setReason(CodeableConcept reason) {
                    super.setReason(reason);
                    return this;
                }

                @Override
                public Adjudication setAmount(Money amount) {
                    super.setAmount(amount);
                    return this;
                }
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            @ElementOrder({"detailSequence", "traceNumber", "noteNumber", "reviewOutcome", "adjudication", "subDetail"})
            public static class Detail extends ClaimResponse.Item.Detail {
                private List<Identifier> traceNumber;

                private ReviewOutcome reviewOutcome;

                private List<Adjudication> adjudication;

                private List<SubDetail> subDetail;

                @Override
                public Detail setDetailSequence(Integer detailSequence) {
                    super.setDetailSequence(detailSequence);
                    return this;
                }

                @Override
                public Detail setNoteNumber(List<Integer> noteNumber) {
                    super.setNoteNumber(noteNumber);
                    return this;
                }

                @Getter
                @Setter
                @Accessors(chain = true)
                @ElementOrder({"subDetailSequence", "traceNumber", "noteNumber", "reviewOutcome", "adjudication"})
                public static class SubDetail extends ClaimResponse.Item.Detail.SubDetail {
                    private List<Identifier> traceNumber;

                    private ReviewOutcome reviewOutcome;

                    private List<Adjudication> adjudication;

                    @Override
                    public SubDetail setSubDetailSequence(Integer subDetailSequence) {
                        super.setSubDetailSequence(subDetailSequence);
                        return this;
                    }

                    @Override
                    public SubDetail setNoteNumber(List<Integer> noteNumber) {
                        super.setNoteNumber(noteNumber);
                        return this;
                    }
                }
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({
            "itemSequence",
            "detailSequence",
            "subdetailSequence",
            "traceNumber",
            "subject",
            "informationSequence",
            "provider",
            "revenue",
            "category",
            "productOrService",
            "productOrServiceEnd",
            "request",
            "modifier",
            "programCode",
            "servicedDate",
            "servicedPeriod",
            "locationCodeableConcept",
            "locationAddress",
            "locationReference",
            "quantity",
            "unitPrice",
            "factor",
            "tax",
            "net",
            "bodySite",
            "noteNumber",
            "reviewOutcome",
            "adjudication",
            "detail"
        })
        public static class AddItem extends ClaimResponse.AddItem {
            private List<Identifier> traceNumber;

            private Reference subject;

            private List<Integer> informationSequence;

            private CodeableConcept revenue;

            private CodeableConcept category;

            private CodeableConcept productOrServiceEnd;

            private List<Reference> request;

            private Money tax;

            private List<BodySite> bodySite;

            private Item.ReviewOutcome reviewOutcome;

            private List<Item.Adjudication> adjudication;

            private List<Detail> detail;

            @Override
            public AddItem setItemSequence(List<Integer> itemSequence) {
                super.setItemSequence(itemSequence);
                return this;
            }

            @Override
            public AddItem setDetailSequence(List<Integer> detailSequence) {
                super.setDetailSequence(detailSequence);
                return this;
            }

            @Override
            public AddItem setSubdetailSequence(List<Integer> subdetailSequence) {
                super.setSubdetailSequence(subdetailSequence);
                return this;
            }

            @Override
            public AddItem setProvider(List<Reference> provider) {
                super.setProvider(provider);
                return this;
            }

            @Override
            public AddItem setProductOrService(CodeableConcept productOrService) {
                super.setProductOrService(productOrService);
                return this;
            }

            @Override
            public AddItem setModifier(List<CodeableConcept> modifier) {
                super.setModifier(modifier);
                return this;
            }

            @Override
            public AddItem setProgramCode(List<CodeableConcept> programCode) {
                super.setProgramCode(programCode);
                return this;
            }

            @Override
            public AddItem setServicedDate(LocalDate servicedDate) {
                super.setServicedDate(servicedDate);
                return this;
            }

            @Override
            public AddItem setServicedPeriod(Period servicedPeriod) {
                super.setServicedPeriod(servicedPeriod);
                return this;
            }

            @Override
            public AddItem setLocationCodeableConcept(CodeableConcept locationCodeableConcept) {
                super.setLocationCodeableConcept(locationCodeableConcept);
                return this;
            }

            @Override
            public AddItem setLocationAddress(Address locationAddress) {
                super.setLocationAddress(locationAddress);
                return this;
            }

            @Override
            public AddItem setLocationReference(Reference locationReference) {
                super.setLocationReference(locationReference);
                return this;
            }

            @Override
            public AddItem setQuantity(Quantity quantity) {
                super.setQuantity(quantity);
                return this;
            }

            @Override
            public AddItem setUnitPrice(Money unitPrice) {
                super.setUnitPrice(unitPrice);
                return this;
            }

            @Override
            public AddItem setFactor(BigDecimal factor) {
                super.setFactor(factor);
                return this;
            }

            @Override
            public AddItem setNet(Money net) {
                super.setNet(net);
                return this;
            }

            @Override
            public AddItem setNoteNumber(List<Integer> noteNumber) {
                super.setNoteNumber(noteNumber);
                return this;
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            public static class BodySite extends BackboneElement {
                private List<CodeableReference> site;

                private List<CodeableConcept> subSite;
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            @ElementOrder({
                "traceNumber",
                "revenue",
                "productOrService",
                "productOrServiceEnd",
                "modifier",
                "quantity",
                "unitPrice",
                "factor",
                "tax",
                "net",
                "noteNumber",
                "reviewOutcome",
                "adjudication",
                "subDetail"
            })
            public static class Detail extends ClaimResponse.AddItem.Detail {
                private List<Identifier> traceNumber;

                private CodeableConcept revenue;

                private CodeableConcept productOrServiceEnd;

                private Money tax;

                private Item.ReviewOutcome reviewOutcome;

                private List<Item.Adjudication> adjudication;

                private List<SubDetail> subDetail;

                @Override
                public Detail setProductOrService(CodeableConcept productOrService) {
                    super.setProductOrService(productOrService);
                    return this;
                }

                @Override
                public Detail setModifier(List<CodeableConcept> modifier) {
                    super.setModifier(modifier);
                    return this;
                }

                @Override
                public Detail setQuantity(Quantity quantity) {
                    super.setQuantity(quantity);
                    return this;
                }

                @Override
                public Detail setUnitPrice(Money unitPrice) {
                    super.setUnitPrice(unitPrice);
                    return this;
                }

                @Override
                public Detail setFactor(BigDecimal factor) {
                    super.setFactor(factor);
                    return this;
                }

                @Override
                public Detail setNet(Money net) {
                    super.setNet(net);
                    return this;
                }

                @Override
                public Detail setNoteNumber(List<Integer> noteNumber) {
                    super.setNoteNumber(noteNumber);
                    return this;
                }

                @Getter
                @Setter
                @Accessors(chain = true)
                @ElementOrder({
                    "traceNumber",
                    "revenue",
                    "productOrService",
                    "productOrServiceEnd",
                    "modifier",
                    "quantity",
                    "unitPrice",
                    "factor",
                    "tax",
                    "net",
                    "noteNumber",
                    "reviewOutcome",
                    "adjudication"
                })
                public static class SubDetail extends ClaimResponse.AddItem.Detail.SubDetail {
                    private List<Identifier> traceNumber;

                    private CodeableConcept revenue;

                    private CodeableConcept productOrServiceEnd;

                    private Money tax;

                    private Item.ReviewOutcome reviewOutcome;

                    private List<Item.Adjudication> adjudication;

                    @Override
                    public SubDetail setProductOrService(CodeableConcept productOrService) {
                        super.setProductOrService(productOrService);
                        return this;
                    }

                    @Override
                    public SubDetail setModifier(List<CodeableConcept> modifier) {
                        super.setModifier(modifier);
                        return this;
                    }

                    @Override
                    public SubDetail setQuantity(Quantity quantity) {
                        super.setQuantity(quantity);
                        return this;
                    }

                    @Override
                    public SubDetail setUnitPrice(Money unitPrice) {
                        super.setUnitPrice(unitPrice);
                        return this;
                    }

                    @Override
                    public SubDetail setFactor(BigDecimal factor) {
                        super.setFactor(factor);
                        return this;
                    }

                    @Override
                    public SubDetail setNet(Money net) {
                        super.setNet(net);
                        return this;
                    }

                    @Override
                    public SubDetail setNoteNumber(List<Integer> noteNumber) {
                        super.setNoteNumber(noteNumber);
                        return this;
                    }
                }
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"class", "number", "type", "text", "language"})
        public static class ProcessNote extends ClaimResponse.ProcessNote {
            @JsonProperty("class")
            private CodeableConcept class_;

            private CodeableConcept type;

            @Override
            public ProcessNote setNumber(Integer number) {
                super.setNumber(number);
                return this;
            }

            @Override
            public ProcessNote setText(String text) {
                super.setText(text);
                return this;
            }

            @Override
            public ProcessNote setLanguage(CodeableConcept language) {
                super.setLanguage(language);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"itemSequence", "detailSequence", "subDetailSequence", "code", "expression"})
        public static class Error extends ClaimResponse.Error {
            private List<String> expression;

            @Override
            public Error setItemSequence(Integer itemSequence) {
                super.setItemSequence(itemSequence);
                return this;
            }

            @Override
            public Error setDetailSequence(Integer detailSequence) {
                super.setDetailSequence(detailSequence);
                return this;
            }

            @Override
            public Error setSubDetailSequence(Integer subDetailSequence) {
                super.setSubDetailSequence(subDetailSequence);
                return this;
            }

            @Override
            public Error setCode(CodeableConcept code) {
                super.setCode(code);
                return this;
            }
        }
    }
}
