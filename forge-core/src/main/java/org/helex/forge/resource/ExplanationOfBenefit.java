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
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/ExplanationOfBenefit")
public abstract class ExplanationOfBenefit extends DomainResource {
    private List<Identifier> identifier;

    private String status;

    private CodeableConcept type;

    private CodeableConcept subType;

    private String use;

    private Period billablePeriod;

    private OffsetDateTime created;

    private Reference enterer;

    private Reference insurer;

    private Reference provider;

    private CodeableConcept priority;

    private CodeableConcept fundsReserveRequested;

    private CodeableConcept fundsReserve;

    private List<Related> related;

    private Payee payee;

    private Reference referral;

    private Reference facility;

    private Reference claim;

    private Reference claimResponse;

    private String outcome;

    private String disposition;

    private List<String> preAuthRef;

    private List<Period> preAuthRefPeriod;

    private Integer precedence;

    private List<Insurance> insurance;

    private Accident accident;

    private List<Total> total;

    private Payment payment;

    private CodeableConcept formCode;

    private Attachment form;

    private Period benefitPeriod;

    private List<BenefitBalance> benefitBalance;

    public abstract List<? extends CareTeam> getCareTeam();

    public abstract List<? extends SupportingInfo> getSupportingInfo();

    public abstract List<? extends Diagnosis> getDiagnosis();

    public abstract List<? extends Procedure> getProcedure();

    public abstract List<? extends Item> getItem();

    public abstract List<? extends AddItem> getAddItem();

    public abstract List<? extends Item.Adjudication> getAdjudication();

    public abstract List<? extends ProcessNote> getProcessNote();

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Related extends BackboneElement {
        private Reference claim;

        private CodeableConcept relationship;

        private Identifier reference;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Payee extends BackboneElement {
        private CodeableConcept type;

        private Reference party;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Insurance extends BackboneElement {
        private Boolean focal;

        private Reference coverage;

        private List<String> preAuthRef;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Accident extends BackboneElement {
        private LocalDate date;

        private CodeableConcept type;

        private Address locationAddress;

        private Reference locationReference;
    }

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
    public static class BenefitBalance extends BackboneElement {
        private CodeableConcept category;

        private Boolean excluded;

        private String name;

        private String description;

        private CodeableConcept network;

        private CodeableConcept unit;

        private CodeableConcept term;

        private List<Financial> financial;

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Financial extends BackboneElement {
            private CodeableConcept type;

            private Integer allowedUnsignedInt;

            private String allowedString;

            private Money allowedMoney;

            private Integer usedUnsignedInt;

            private Money usedMoney;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class CareTeam extends BackboneElement {
        private Integer sequence;

        private Reference provider;

        private CodeableConcept role;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class SupportingInfo extends BackboneElement {
        private Integer sequence;

        private CodeableConcept category;

        private CodeableConcept code;

        private Period timingPeriod;

        private Boolean valueBoolean;

        private String valueString;

        private Quantity valueQuantity;

        private Attachment valueAttachment;

        private Reference valueReference;

        private Coding reason;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class Diagnosis extends BackboneElement {
        private Integer sequence;

        private List<CodeableConcept> type;

        private CodeableConcept onAdmission;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class Procedure extends BackboneElement {
        private Integer sequence;

        private List<CodeableConcept> type;

        private OffsetDateTime date;

        private List<Reference> udi;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class Item extends BackboneElement {
        private Integer sequence;

        private List<Integer> careTeamSequence;

        private List<Integer> diagnosisSequence;

        private List<Integer> procedureSequence;

        private List<Integer> informationSequence;

        private CodeableConcept revenue;

        private CodeableConcept category;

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

        private List<Reference> udi;

        private List<Reference> encounter;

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
            private Integer sequence;

            private CodeableConcept revenue;

            private CodeableConcept category;

            private CodeableConcept productOrService;

            private List<CodeableConcept> modifier;

            private List<CodeableConcept> programCode;

            private Quantity quantity;

            private Money unitPrice;

            private BigDecimal factor;

            private Money net;

            private List<Reference> udi;

            private List<Integer> noteNumber;

            public abstract List<? extends Adjudication> getAdjudication();

            public abstract List<? extends SubDetail> getSubDetail();

            @Getter
            @Setter
            @Accessors(chain = true)
            public abstract static class SubDetail extends BackboneElement {
                private Integer sequence;

                private CodeableConcept revenue;

                private CodeableConcept category;

                private CodeableConcept productOrService;

                private List<CodeableConcept> modifier;

                private List<CodeableConcept> programCode;

                private Quantity quantity;

                private Money unitPrice;

                private BigDecimal factor;

                private Money net;

                private List<Reference> udi;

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

        private List<Integer> subDetailSequence;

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
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/ExplanationOfBenefit", fhirVersion = "4.0.1")
    @ElementOrder({
        "identifier",
        "status",
        "type",
        "subType",
        "use",
        "patient",
        "billablePeriod",
        "created",
        "enterer",
        "insurer",
        "provider",
        "priority",
        "fundsReserveRequested",
        "fundsReserve",
        "related",
        "prescription",
        "originalPrescription",
        "payee",
        "referral",
        "facility",
        "claim",
        "claimResponse",
        "outcome",
        "disposition",
        "preAuthRef",
        "preAuthRefPeriod",
        "careTeam",
        "supportingInfo",
        "diagnosis",
        "procedure",
        "precedence",
        "insurance",
        "accident",
        "item",
        "addItem",
        "adjudication",
        "total",
        "payment",
        "formCode",
        "form",
        "processNote",
        "benefitPeriod",
        "benefitBalance"
    })
    public static class R4 extends ExplanationOfBenefit {
        private Reference patient;

        private Reference prescription;

        private Reference originalPrescription;

        private List<CareTeam> careTeam;

        private List<SupportingInfo> supportingInfo;

        private List<Diagnosis> diagnosis;

        private List<Procedure> procedure;

        private List<Item> item;

        private List<AddItem> addItem;

        private List<Item.Adjudication> adjudication;

        private List<ProcessNote> processNote;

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
        public R4 setBillablePeriod(Period billablePeriod) {
            super.setBillablePeriod(billablePeriod);
            return this;
        }

        @Override
        public R4 setCreated(OffsetDateTime created) {
            super.setCreated(created);
            return this;
        }

        @Override
        public R4 setEnterer(Reference enterer) {
            super.setEnterer(enterer);
            return this;
        }

        @Override
        public R4 setInsurer(Reference insurer) {
            super.setInsurer(insurer);
            return this;
        }

        @Override
        public R4 setProvider(Reference provider) {
            super.setProvider(provider);
            return this;
        }

        @Override
        public R4 setPriority(CodeableConcept priority) {
            super.setPriority(priority);
            return this;
        }

        @Override
        public R4 setFundsReserveRequested(CodeableConcept fundsReserveRequested) {
            super.setFundsReserveRequested(fundsReserveRequested);
            return this;
        }

        @Override
        public R4 setFundsReserve(CodeableConcept fundsReserve) {
            super.setFundsReserve(fundsReserve);
            return this;
        }

        @Override
        public R4 setRelated(List<Related> related) {
            super.setRelated(related);
            return this;
        }

        @Override
        public R4 setPayee(Payee payee) {
            super.setPayee(payee);
            return this;
        }

        @Override
        public R4 setReferral(Reference referral) {
            super.setReferral(referral);
            return this;
        }

        @Override
        public R4 setFacility(Reference facility) {
            super.setFacility(facility);
            return this;
        }

        @Override
        public R4 setClaim(Reference claim) {
            super.setClaim(claim);
            return this;
        }

        @Override
        public R4 setClaimResponse(Reference claimResponse) {
            super.setClaimResponse(claimResponse);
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
        public R4 setPreAuthRef(List<String> preAuthRef) {
            super.setPreAuthRef(preAuthRef);
            return this;
        }

        @Override
        public R4 setPreAuthRefPeriod(List<Period> preAuthRefPeriod) {
            super.setPreAuthRefPeriod(preAuthRefPeriod);
            return this;
        }

        @Override
        public R4 setPrecedence(Integer precedence) {
            super.setPrecedence(precedence);
            return this;
        }

        @Override
        public R4 setInsurance(List<Insurance> insurance) {
            super.setInsurance(insurance);
            return this;
        }

        @Override
        public R4 setAccident(Accident accident) {
            super.setAccident(accident);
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
        public R4 setBenefitPeriod(Period benefitPeriod) {
            super.setBenefitPeriod(benefitPeriod);
            return this;
        }

        @Override
        public R4 setBenefitBalance(List<BenefitBalance> benefitBalance) {
            super.setBenefitBalance(benefitBalance);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"sequence", "provider", "responsible", "role", "qualification"})
        public static class CareTeam extends ExplanationOfBenefit.CareTeam {
            private Boolean responsible;

            private CodeableConcept qualification;

            @Override
            public CareTeam setSequence(Integer sequence) {
                super.setSequence(sequence);
                return this;
            }

            @Override
            public CareTeam setProvider(Reference provider) {
                super.setProvider(provider);
                return this;
            }

            @Override
            public CareTeam setRole(CodeableConcept role) {
                super.setRole(role);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({
            "sequence",
            "category",
            "code",
            "timingDate",
            "timingPeriod",
            "valueBoolean",
            "valueString",
            "valueQuantity",
            "valueAttachment",
            "valueReference",
            "reason"
        })
        public static class SupportingInfo extends ExplanationOfBenefit.SupportingInfo {
            private LocalDate timingDate;

            @Override
            public SupportingInfo setSequence(Integer sequence) {
                super.setSequence(sequence);
                return this;
            }

            @Override
            public SupportingInfo setCategory(CodeableConcept category) {
                super.setCategory(category);
                return this;
            }

            @Override
            public SupportingInfo setCode(CodeableConcept code) {
                super.setCode(code);
                return this;
            }

            @Override
            public SupportingInfo setTimingPeriod(Period timingPeriod) {
                super.setTimingPeriod(timingPeriod);
                return this;
            }

            @Override
            public SupportingInfo setValueBoolean(Boolean valueBoolean) {
                super.setValueBoolean(valueBoolean);
                return this;
            }

            @Override
            public SupportingInfo setValueString(String valueString) {
                super.setValueString(valueString);
                return this;
            }

            @Override
            public SupportingInfo setValueQuantity(Quantity valueQuantity) {
                super.setValueQuantity(valueQuantity);
                return this;
            }

            @Override
            public SupportingInfo setValueAttachment(Attachment valueAttachment) {
                super.setValueAttachment(valueAttachment);
                return this;
            }

            @Override
            public SupportingInfo setValueReference(Reference valueReference) {
                super.setValueReference(valueReference);
                return this;
            }

            @Override
            public SupportingInfo setReason(Coding reason) {
                super.setReason(reason);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({
            "sequence",
            "diagnosisCodeableConcept",
            "diagnosisReference",
            "type",
            "onAdmission",
            "packageCode"
        })
        public static class Diagnosis extends ExplanationOfBenefit.Diagnosis {
            private CodeableConcept diagnosisCodeableConcept;

            private Reference diagnosisReference;

            private CodeableConcept packageCode;

            @Override
            public Diagnosis setSequence(Integer sequence) {
                super.setSequence(sequence);
                return this;
            }

            @Override
            public Diagnosis setType(List<CodeableConcept> type) {
                super.setType(type);
                return this;
            }

            @Override
            public Diagnosis setOnAdmission(CodeableConcept onAdmission) {
                super.setOnAdmission(onAdmission);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"sequence", "type", "date", "procedureCodeableConcept", "procedureReference", "udi"})
        public static class Procedure extends ExplanationOfBenefit.Procedure {
            private CodeableConcept procedureCodeableConcept;

            private Reference procedureReference;

            @Override
            public Procedure setSequence(Integer sequence) {
                super.setSequence(sequence);
                return this;
            }

            @Override
            public Procedure setType(List<CodeableConcept> type) {
                super.setType(type);
                return this;
            }

            @Override
            public Procedure setDate(OffsetDateTime date) {
                super.setDate(date);
                return this;
            }

            @Override
            public Procedure setUdi(List<Reference> udi) {
                super.setUdi(udi);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({
            "sequence",
            "careTeamSequence",
            "diagnosisSequence",
            "procedureSequence",
            "informationSequence",
            "revenue",
            "category",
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
            "udi",
            "bodySite",
            "subSite",
            "encounter",
            "noteNumber",
            "adjudication",
            "detail"
        })
        public static class Item extends ExplanationOfBenefit.Item {
            private CodeableConcept bodySite;

            private List<CodeableConcept> subSite;

            private List<Adjudication> adjudication;

            private List<Detail> detail;

            @Override
            public Item setSequence(Integer sequence) {
                super.setSequence(sequence);
                return this;
            }

            @Override
            public Item setCareTeamSequence(List<Integer> careTeamSequence) {
                super.setCareTeamSequence(careTeamSequence);
                return this;
            }

            @Override
            public Item setDiagnosisSequence(List<Integer> diagnosisSequence) {
                super.setDiagnosisSequence(diagnosisSequence);
                return this;
            }

            @Override
            public Item setProcedureSequence(List<Integer> procedureSequence) {
                super.setProcedureSequence(procedureSequence);
                return this;
            }

            @Override
            public Item setInformationSequence(List<Integer> informationSequence) {
                super.setInformationSequence(informationSequence);
                return this;
            }

            @Override
            public Item setRevenue(CodeableConcept revenue) {
                super.setRevenue(revenue);
                return this;
            }

            @Override
            public Item setCategory(CodeableConcept category) {
                super.setCategory(category);
                return this;
            }

            @Override
            public Item setProductOrService(CodeableConcept productOrService) {
                super.setProductOrService(productOrService);
                return this;
            }

            @Override
            public Item setModifier(List<CodeableConcept> modifier) {
                super.setModifier(modifier);
                return this;
            }

            @Override
            public Item setProgramCode(List<CodeableConcept> programCode) {
                super.setProgramCode(programCode);
                return this;
            }

            @Override
            public Item setServicedDate(LocalDate servicedDate) {
                super.setServicedDate(servicedDate);
                return this;
            }

            @Override
            public Item setServicedPeriod(Period servicedPeriod) {
                super.setServicedPeriod(servicedPeriod);
                return this;
            }

            @Override
            public Item setLocationCodeableConcept(CodeableConcept locationCodeableConcept) {
                super.setLocationCodeableConcept(locationCodeableConcept);
                return this;
            }

            @Override
            public Item setLocationAddress(Address locationAddress) {
                super.setLocationAddress(locationAddress);
                return this;
            }

            @Override
            public Item setLocationReference(Reference locationReference) {
                super.setLocationReference(locationReference);
                return this;
            }

            @Override
            public Item setQuantity(Quantity quantity) {
                super.setQuantity(quantity);
                return this;
            }

            @Override
            public Item setUnitPrice(Money unitPrice) {
                super.setUnitPrice(unitPrice);
                return this;
            }

            @Override
            public Item setFactor(BigDecimal factor) {
                super.setFactor(factor);
                return this;
            }

            @Override
            public Item setNet(Money net) {
                super.setNet(net);
                return this;
            }

            @Override
            public Item setUdi(List<Reference> udi) {
                super.setUdi(udi);
                return this;
            }

            @Override
            public Item setEncounter(List<Reference> encounter) {
                super.setEncounter(encounter);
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
            public static class Adjudication extends ExplanationOfBenefit.Item.Adjudication {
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
            @ElementOrder({
                "sequence",
                "revenue",
                "category",
                "productOrService",
                "modifier",
                "programCode",
                "quantity",
                "unitPrice",
                "factor",
                "net",
                "udi",
                "noteNumber",
                "adjudication",
                "subDetail"
            })
            public static class Detail extends ExplanationOfBenefit.Item.Detail {
                private List<Adjudication> adjudication;

                private List<SubDetail> subDetail;

                @Override
                public Detail setSequence(Integer sequence) {
                    super.setSequence(sequence);
                    return this;
                }

                @Override
                public Detail setRevenue(CodeableConcept revenue) {
                    super.setRevenue(revenue);
                    return this;
                }

                @Override
                public Detail setCategory(CodeableConcept category) {
                    super.setCategory(category);
                    return this;
                }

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
                public Detail setProgramCode(List<CodeableConcept> programCode) {
                    super.setProgramCode(programCode);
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
                public Detail setUdi(List<Reference> udi) {
                    super.setUdi(udi);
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
                    "sequence",
                    "revenue",
                    "category",
                    "productOrService",
                    "modifier",
                    "programCode",
                    "quantity",
                    "unitPrice",
                    "factor",
                    "net",
                    "udi",
                    "noteNumber",
                    "adjudication"
                })
                public static class SubDetail extends ExplanationOfBenefit.Item.Detail.SubDetail {
                    private List<Adjudication> adjudication;

                    @Override
                    public SubDetail setSequence(Integer sequence) {
                        super.setSequence(sequence);
                        return this;
                    }

                    @Override
                    public SubDetail setRevenue(CodeableConcept revenue) {
                        super.setRevenue(revenue);
                        return this;
                    }

                    @Override
                    public SubDetail setCategory(CodeableConcept category) {
                        super.setCategory(category);
                        return this;
                    }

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
                    public SubDetail setProgramCode(List<CodeableConcept> programCode) {
                        super.setProgramCode(programCode);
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
                    public SubDetail setUdi(List<Reference> udi) {
                        super.setUdi(udi);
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
            "subDetailSequence",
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
        public static class AddItem extends ExplanationOfBenefit.AddItem {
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
            public AddItem setSubDetailSequence(List<Integer> subDetailSequence) {
                super.setSubDetailSequence(subDetailSequence);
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
            public static class Detail extends ExplanationOfBenefit.AddItem.Detail {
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
                public static class SubDetail extends ExplanationOfBenefit.AddItem.Detail.SubDetail {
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
        public static class ProcessNote extends ExplanationOfBenefit.ProcessNote {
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
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/ExplanationOfBenefit", fhirVersion = "5.0.0")
    @ElementOrder({
        "identifier",
        "traceNumber",
        "status",
        "type",
        "subType",
        "use",
        "patient",
        "billablePeriod",
        "created",
        "enterer",
        "insurer",
        "provider",
        "priority",
        "fundsReserveRequested",
        "fundsReserve",
        "related",
        "prescription",
        "originalPrescription",
        "event",
        "payee",
        "referral",
        "encounter",
        "facility",
        "claim",
        "claimResponse",
        "outcome",
        "decision",
        "disposition",
        "preAuthRef",
        "preAuthRefPeriod",
        "diagnosisRelatedGroup",
        "careTeam",
        "supportingInfo",
        "diagnosis",
        "procedure",
        "precedence",
        "insurance",
        "accident",
        "patientPaid",
        "item",
        "addItem",
        "adjudication",
        "total",
        "payment",
        "formCode",
        "form",
        "processNote",
        "benefitPeriod",
        "benefitBalance"
    })
    public static class R5 extends ExplanationOfBenefit {
        private List<Identifier> traceNumber;

        private Reference patient;

        private Reference prescription;

        private Reference originalPrescription;

        private List<Event> event;

        private List<Reference> encounter;

        private CodeableConcept decision;

        private CodeableConcept diagnosisRelatedGroup;

        private List<CareTeam> careTeam;

        private List<SupportingInfo> supportingInfo;

        private List<Diagnosis> diagnosis;

        private List<Procedure> procedure;

        private Money patientPaid;

        private List<Item> item;

        private List<AddItem> addItem;

        private List<Item.Adjudication> adjudication;

        private List<ProcessNote> processNote;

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
        public R5 setBillablePeriod(Period billablePeriod) {
            super.setBillablePeriod(billablePeriod);
            return this;
        }

        @Override
        public R5 setCreated(OffsetDateTime created) {
            super.setCreated(created);
            return this;
        }

        @Override
        public R5 setEnterer(Reference enterer) {
            super.setEnterer(enterer);
            return this;
        }

        @Override
        public R5 setInsurer(Reference insurer) {
            super.setInsurer(insurer);
            return this;
        }

        @Override
        public R5 setProvider(Reference provider) {
            super.setProvider(provider);
            return this;
        }

        @Override
        public R5 setPriority(CodeableConcept priority) {
            super.setPriority(priority);
            return this;
        }

        @Override
        public R5 setFundsReserveRequested(CodeableConcept fundsReserveRequested) {
            super.setFundsReserveRequested(fundsReserveRequested);
            return this;
        }

        @Override
        public R5 setFundsReserve(CodeableConcept fundsReserve) {
            super.setFundsReserve(fundsReserve);
            return this;
        }

        @Override
        public R5 setRelated(List<Related> related) {
            super.setRelated(related);
            return this;
        }

        @Override
        public R5 setPayee(Payee payee) {
            super.setPayee(payee);
            return this;
        }

        @Override
        public R5 setReferral(Reference referral) {
            super.setReferral(referral);
            return this;
        }

        @Override
        public R5 setFacility(Reference facility) {
            super.setFacility(facility);
            return this;
        }

        @Override
        public R5 setClaim(Reference claim) {
            super.setClaim(claim);
            return this;
        }

        @Override
        public R5 setClaimResponse(Reference claimResponse) {
            super.setClaimResponse(claimResponse);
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
        public R5 setPreAuthRef(List<String> preAuthRef) {
            super.setPreAuthRef(preAuthRef);
            return this;
        }

        @Override
        public R5 setPreAuthRefPeriod(List<Period> preAuthRefPeriod) {
            super.setPreAuthRefPeriod(preAuthRefPeriod);
            return this;
        }

        @Override
        public R5 setPrecedence(Integer precedence) {
            super.setPrecedence(precedence);
            return this;
        }

        @Override
        public R5 setInsurance(List<Insurance> insurance) {
            super.setInsurance(insurance);
            return this;
        }

        @Override
        public R5 setAccident(Accident accident) {
            super.setAccident(accident);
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
        public R5 setBenefitPeriod(Period benefitPeriod) {
            super.setBenefitPeriod(benefitPeriod);
            return this;
        }

        @Override
        public R5 setBenefitBalance(List<BenefitBalance> benefitBalance) {
            super.setBenefitBalance(benefitBalance);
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
        @ElementOrder({"sequence", "provider", "responsible", "role", "specialty"})
        public static class CareTeam extends ExplanationOfBenefit.CareTeam {
            private Boolean responsible;

            private CodeableConcept specialty;

            @Override
            public CareTeam setSequence(Integer sequence) {
                super.setSequence(sequence);
                return this;
            }

            @Override
            public CareTeam setProvider(Reference provider) {
                super.setProvider(provider);
                return this;
            }

            @Override
            public CareTeam setRole(CodeableConcept role) {
                super.setRole(role);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({
            "sequence",
            "category",
            "code",
            "timingDate",
            "timingPeriod",
            "valueBoolean",
            "valueString",
            "valueQuantity",
            "valueAttachment",
            "valueReference",
            "valueIdentifier",
            "reason"
        })
        public static class SupportingInfo extends ExplanationOfBenefit.SupportingInfo {
            private LocalDate timingDate;

            private Identifier valueIdentifier;

            @Override
            public SupportingInfo setSequence(Integer sequence) {
                super.setSequence(sequence);
                return this;
            }

            @Override
            public SupportingInfo setCategory(CodeableConcept category) {
                super.setCategory(category);
                return this;
            }

            @Override
            public SupportingInfo setCode(CodeableConcept code) {
                super.setCode(code);
                return this;
            }

            @Override
            public SupportingInfo setTimingPeriod(Period timingPeriod) {
                super.setTimingPeriod(timingPeriod);
                return this;
            }

            @Override
            public SupportingInfo setValueBoolean(Boolean valueBoolean) {
                super.setValueBoolean(valueBoolean);
                return this;
            }

            @Override
            public SupportingInfo setValueString(String valueString) {
                super.setValueString(valueString);
                return this;
            }

            @Override
            public SupportingInfo setValueQuantity(Quantity valueQuantity) {
                super.setValueQuantity(valueQuantity);
                return this;
            }

            @Override
            public SupportingInfo setValueAttachment(Attachment valueAttachment) {
                super.setValueAttachment(valueAttachment);
                return this;
            }

            @Override
            public SupportingInfo setValueReference(Reference valueReference) {
                super.setValueReference(valueReference);
                return this;
            }

            @Override
            public SupportingInfo setReason(Coding reason) {
                super.setReason(reason);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"sequence", "diagnosisCodeableConcept", "diagnosisReference", "type", "onAdmission"})
        public static class Diagnosis extends ExplanationOfBenefit.Diagnosis {
            private CodeableConcept diagnosisCodeableConcept;

            private Reference diagnosisReference;

            @Override
            public Diagnosis setSequence(Integer sequence) {
                super.setSequence(sequence);
                return this;
            }

            @Override
            public Diagnosis setType(List<CodeableConcept> type) {
                super.setType(type);
                return this;
            }

            @Override
            public Diagnosis setOnAdmission(CodeableConcept onAdmission) {
                super.setOnAdmission(onAdmission);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"sequence", "type", "date", "procedureCodeableConcept", "procedureReference", "udi"})
        public static class Procedure extends ExplanationOfBenefit.Procedure {
            private CodeableConcept procedureCodeableConcept;

            private Reference procedureReference;

            @Override
            public Procedure setSequence(Integer sequence) {
                super.setSequence(sequence);
                return this;
            }

            @Override
            public Procedure setType(List<CodeableConcept> type) {
                super.setType(type);
                return this;
            }

            @Override
            public Procedure setDate(OffsetDateTime date) {
                super.setDate(date);
                return this;
            }

            @Override
            public Procedure setUdi(List<Reference> udi) {
                super.setUdi(udi);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({
            "sequence",
            "careTeamSequence",
            "diagnosisSequence",
            "procedureSequence",
            "informationSequence",
            "traceNumber",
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
            "patientPaid",
            "quantity",
            "unitPrice",
            "factor",
            "tax",
            "net",
            "udi",
            "bodySite",
            "encounter",
            "noteNumber",
            "reviewOutcome",
            "adjudication",
            "detail"
        })
        public static class Item extends ExplanationOfBenefit.Item {
            private List<Identifier> traceNumber;

            private CodeableConcept productOrServiceEnd;

            private List<Reference> request;

            private Money patientPaid;

            private Money tax;

            private List<BodySite> bodySite;

            private ReviewOutcome reviewOutcome;

            private List<Adjudication> adjudication;

            private List<Detail> detail;

            @Override
            public Item setSequence(Integer sequence) {
                super.setSequence(sequence);
                return this;
            }

            @Override
            public Item setCareTeamSequence(List<Integer> careTeamSequence) {
                super.setCareTeamSequence(careTeamSequence);
                return this;
            }

            @Override
            public Item setDiagnosisSequence(List<Integer> diagnosisSequence) {
                super.setDiagnosisSequence(diagnosisSequence);
                return this;
            }

            @Override
            public Item setProcedureSequence(List<Integer> procedureSequence) {
                super.setProcedureSequence(procedureSequence);
                return this;
            }

            @Override
            public Item setInformationSequence(List<Integer> informationSequence) {
                super.setInformationSequence(informationSequence);
                return this;
            }

            @Override
            public Item setRevenue(CodeableConcept revenue) {
                super.setRevenue(revenue);
                return this;
            }

            @Override
            public Item setCategory(CodeableConcept category) {
                super.setCategory(category);
                return this;
            }

            @Override
            public Item setProductOrService(CodeableConcept productOrService) {
                super.setProductOrService(productOrService);
                return this;
            }

            @Override
            public Item setModifier(List<CodeableConcept> modifier) {
                super.setModifier(modifier);
                return this;
            }

            @Override
            public Item setProgramCode(List<CodeableConcept> programCode) {
                super.setProgramCode(programCode);
                return this;
            }

            @Override
            public Item setServicedDate(LocalDate servicedDate) {
                super.setServicedDate(servicedDate);
                return this;
            }

            @Override
            public Item setServicedPeriod(Period servicedPeriod) {
                super.setServicedPeriod(servicedPeriod);
                return this;
            }

            @Override
            public Item setLocationCodeableConcept(CodeableConcept locationCodeableConcept) {
                super.setLocationCodeableConcept(locationCodeableConcept);
                return this;
            }

            @Override
            public Item setLocationAddress(Address locationAddress) {
                super.setLocationAddress(locationAddress);
                return this;
            }

            @Override
            public Item setLocationReference(Reference locationReference) {
                super.setLocationReference(locationReference);
                return this;
            }

            @Override
            public Item setQuantity(Quantity quantity) {
                super.setQuantity(quantity);
                return this;
            }

            @Override
            public Item setUnitPrice(Money unitPrice) {
                super.setUnitPrice(unitPrice);
                return this;
            }

            @Override
            public Item setFactor(BigDecimal factor) {
                super.setFactor(factor);
                return this;
            }

            @Override
            public Item setNet(Money net) {
                super.setNet(net);
                return this;
            }

            @Override
            public Item setUdi(List<Reference> udi) {
                super.setUdi(udi);
                return this;
            }

            @Override
            public Item setEncounter(List<Reference> encounter) {
                super.setEncounter(encounter);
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
            public static class BodySite extends BackboneElement {
                private List<CodeableReference> site;

                private List<CodeableConcept> subSite;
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
            public static class Adjudication extends ExplanationOfBenefit.Item.Adjudication {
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
            @ElementOrder({
                "sequence",
                "traceNumber",
                "revenue",
                "category",
                "productOrService",
                "productOrServiceEnd",
                "modifier",
                "programCode",
                "patientPaid",
                "quantity",
                "unitPrice",
                "factor",
                "tax",
                "net",
                "udi",
                "noteNumber",
                "reviewOutcome",
                "adjudication",
                "subDetail"
            })
            public static class Detail extends ExplanationOfBenefit.Item.Detail {
                private List<Identifier> traceNumber;

                private CodeableConcept productOrServiceEnd;

                private Money patientPaid;

                private Money tax;

                private ReviewOutcome reviewOutcome;

                private List<Adjudication> adjudication;

                private List<SubDetail> subDetail;

                @Override
                public Detail setSequence(Integer sequence) {
                    super.setSequence(sequence);
                    return this;
                }

                @Override
                public Detail setRevenue(CodeableConcept revenue) {
                    super.setRevenue(revenue);
                    return this;
                }

                @Override
                public Detail setCategory(CodeableConcept category) {
                    super.setCategory(category);
                    return this;
                }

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
                public Detail setProgramCode(List<CodeableConcept> programCode) {
                    super.setProgramCode(programCode);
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
                public Detail setUdi(List<Reference> udi) {
                    super.setUdi(udi);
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
                    "sequence",
                    "traceNumber",
                    "revenue",
                    "category",
                    "productOrService",
                    "productOrServiceEnd",
                    "modifier",
                    "programCode",
                    "patientPaid",
                    "quantity",
                    "unitPrice",
                    "factor",
                    "tax",
                    "net",
                    "udi",
                    "noteNumber",
                    "reviewOutcome",
                    "adjudication"
                })
                public static class SubDetail extends ExplanationOfBenefit.Item.Detail.SubDetail {
                    private List<Identifier> traceNumber;

                    private CodeableConcept productOrServiceEnd;

                    private Money patientPaid;

                    private Money tax;

                    private ReviewOutcome reviewOutcome;

                    private List<Adjudication> adjudication;

                    @Override
                    public SubDetail setSequence(Integer sequence) {
                        super.setSequence(sequence);
                        return this;
                    }

                    @Override
                    public SubDetail setRevenue(CodeableConcept revenue) {
                        super.setRevenue(revenue);
                        return this;
                    }

                    @Override
                    public SubDetail setCategory(CodeableConcept category) {
                        super.setCategory(category);
                        return this;
                    }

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
                    public SubDetail setProgramCode(List<CodeableConcept> programCode) {
                        super.setProgramCode(programCode);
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
                    public SubDetail setUdi(List<Reference> udi) {
                        super.setUdi(udi);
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
            "subDetailSequence",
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
            "patientPaid",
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
        public static class AddItem extends ExplanationOfBenefit.AddItem {
            private List<Identifier> traceNumber;

            private CodeableConcept revenue;

            private CodeableConcept productOrServiceEnd;

            private List<Reference> request;

            private Money patientPaid;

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
            public AddItem setSubDetailSequence(List<Integer> subDetailSequence) {
                super.setSubDetailSequence(subDetailSequence);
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
                "patientPaid",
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
            public static class Detail extends ExplanationOfBenefit.AddItem.Detail {
                private List<Identifier> traceNumber;

                private CodeableConcept revenue;

                private CodeableConcept productOrServiceEnd;

                private Money patientPaid;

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
                    "patientPaid",
                    "quantity",
                    "unitPrice",
                    "factor",
                    "tax",
                    "net",
                    "noteNumber",
                    "reviewOutcome",
                    "adjudication"
                })
                public static class SubDetail extends ExplanationOfBenefit.AddItem.Detail.SubDetail {
                    private List<Identifier> traceNumber;

                    private CodeableConcept revenue;

                    private CodeableConcept productOrServiceEnd;

                    private Money patientPaid;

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
        public static class ProcessNote extends ExplanationOfBenefit.ProcessNote {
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
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/ExplanationOfBenefit", fhirVersion = "6.0.0-snapshot1")
    @ElementOrder({
        "identifier",
        "traceNumber",
        "status",
        "statusReason",
        "type",
        "subType",
        "use",
        "subject",
        "billablePeriod",
        "created",
        "enterer",
        "insurer",
        "provider",
        "priority",
        "fundsReserveRequested",
        "fundsReserve",
        "related",
        "request",
        "event",
        "payee",
        "referral",
        "encounter",
        "facility",
        "claim",
        "claimResponse",
        "outcome",
        "decision",
        "disposition",
        "preAuthRef",
        "preAuthRefPeriod",
        "diagnosisRelatedGroup",
        "careTeam",
        "supportingInfo",
        "diagnosis",
        "procedure",
        "precedence",
        "insurance",
        "accident",
        "patientPaid",
        "item",
        "addItem",
        "adjudication",
        "total",
        "payment",
        "formCode",
        "form",
        "processNote",
        "benefitPeriod",
        "benefitBalance"
    })
    public static class R6 extends ExplanationOfBenefit {
        private List<Identifier> traceNumber;

        private String statusReason;

        private Reference subject;

        private Reference request;

        private List<Event> event;

        private List<Reference> encounter;

        private CodeableConcept decision;

        private CodeableConcept diagnosisRelatedGroup;

        private List<CareTeam> careTeam;

        private List<SupportingInfo> supportingInfo;

        private List<Diagnosis> diagnosis;

        private List<Procedure> procedure;

        private Money patientPaid;

        private List<Item> item;

        private List<AddItem> addItem;

        private List<Item.Adjudication> adjudication;

        private List<ProcessNote> processNote;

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
        public R6 setBillablePeriod(Period billablePeriod) {
            super.setBillablePeriod(billablePeriod);
            return this;
        }

        @Override
        public R6 setCreated(OffsetDateTime created) {
            super.setCreated(created);
            return this;
        }

        @Override
        public R6 setEnterer(Reference enterer) {
            super.setEnterer(enterer);
            return this;
        }

        @Override
        public R6 setInsurer(Reference insurer) {
            super.setInsurer(insurer);
            return this;
        }

        @Override
        public R6 setProvider(Reference provider) {
            super.setProvider(provider);
            return this;
        }

        @Override
        public R6 setPriority(CodeableConcept priority) {
            super.setPriority(priority);
            return this;
        }

        @Override
        public R6 setFundsReserveRequested(CodeableConcept fundsReserveRequested) {
            super.setFundsReserveRequested(fundsReserveRequested);
            return this;
        }

        @Override
        public R6 setFundsReserve(CodeableConcept fundsReserve) {
            super.setFundsReserve(fundsReserve);
            return this;
        }

        @Override
        public R6 setRelated(List<Related> related) {
            super.setRelated(related);
            return this;
        }

        @Override
        public R6 setPayee(Payee payee) {
            super.setPayee(payee);
            return this;
        }

        @Override
        public R6 setReferral(Reference referral) {
            super.setReferral(referral);
            return this;
        }

        @Override
        public R6 setFacility(Reference facility) {
            super.setFacility(facility);
            return this;
        }

        @Override
        public R6 setClaim(Reference claim) {
            super.setClaim(claim);
            return this;
        }

        @Override
        public R6 setClaimResponse(Reference claimResponse) {
            super.setClaimResponse(claimResponse);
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
        public R6 setPreAuthRef(List<String> preAuthRef) {
            super.setPreAuthRef(preAuthRef);
            return this;
        }

        @Override
        public R6 setPreAuthRefPeriod(List<Period> preAuthRefPeriod) {
            super.setPreAuthRefPeriod(preAuthRefPeriod);
            return this;
        }

        @Override
        public R6 setPrecedence(Integer precedence) {
            super.setPrecedence(precedence);
            return this;
        }

        @Override
        public R6 setInsurance(List<Insurance> insurance) {
            super.setInsurance(insurance);
            return this;
        }

        @Override
        public R6 setAccident(Accident accident) {
            super.setAccident(accident);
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
        public R6 setBenefitPeriod(Period benefitPeriod) {
            super.setBenefitPeriod(benefitPeriod);
            return this;
        }

        @Override
        public R6 setBenefitBalance(List<BenefitBalance> benefitBalance) {
            super.setBenefitBalance(benefitBalance);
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
        @ElementOrder({"sequence", "provider", "role", "specialty"})
        public static class CareTeam extends ExplanationOfBenefit.CareTeam {
            private CodeableConcept specialty;

            @Override
            public CareTeam setSequence(Integer sequence) {
                super.setSequence(sequence);
                return this;
            }

            @Override
            public CareTeam setProvider(Reference provider) {
                super.setProvider(provider);
                return this;
            }

            @Override
            public CareTeam setRole(CodeableConcept role) {
                super.setRole(role);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({
            "sequence",
            "category",
            "subCategory",
            "code",
            "timingDateTime",
            "timingPeriod",
            "timingTiming",
            "valueBase64Binary",
            "valueBoolean",
            "valueCanonical",
            "valueCode",
            "valueDate",
            "valueDateTime",
            "valueDecimal",
            "valueId",
            "valueInstant",
            "valueInteger",
            "valueInteger64",
            "valueMarkdown",
            "valueOid",
            "valuePositiveInt",
            "valueString",
            "valueTime",
            "valueUnsignedInt",
            "valueUri",
            "valueUrl",
            "valueUuid",
            "valueAddress",
            "valueAge",
            "valueAnnotation",
            "valueAttachment",
            "valueCodeableConcept",
            "valueCodeableReference",
            "valueCoding",
            "valueContactPoint",
            "valueCount",
            "valueDistance",
            "valueDuration",
            "valueHumanName",
            "valueIdentifier",
            "valueMoney",
            "valuePeriod",
            "valueQuantity",
            "valueRange",
            "valueRatio",
            "valueRatioRange",
            "valueReference",
            "valueSampledData",
            "valueSignature",
            "valueTiming",
            "valueContactDetail",
            "valueDataRequirement",
            "valueExpression",
            "valueParameterDefinition",
            "valueRelatedArtifact",
            "valueTriggerDefinition",
            "valueUsageContext",
            "valueAvailability",
            "valueExtendedContactDetail",
            "valueVirtualServiceDetail",
            "valueDosage",
            "valueMeta",
            "reason"
        })
        public static class SupportingInfo extends ExplanationOfBenefit.SupportingInfo {
            private CodeableConcept subCategory;

            private OffsetDateTime timingDateTime;

            private Timing timingTiming;

            private String valueBase64Binary;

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

            private LocalTime valueTime;

            private Integer valueUnsignedInt;

            private String valueUri;

            private String valueUrl;

            private String valueUuid;

            private Address valueAddress;

            private Age valueAge;

            private Annotation valueAnnotation;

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

            private Range valueRange;

            private Ratio valueRatio;

            private RatioRange valueRatioRange;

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

            @Override
            public SupportingInfo setSequence(Integer sequence) {
                super.setSequence(sequence);
                return this;
            }

            @Override
            public SupportingInfo setCategory(CodeableConcept category) {
                super.setCategory(category);
                return this;
            }

            @Override
            public SupportingInfo setCode(CodeableConcept code) {
                super.setCode(code);
                return this;
            }

            @Override
            public SupportingInfo setTimingPeriod(Period timingPeriod) {
                super.setTimingPeriod(timingPeriod);
                return this;
            }

            @Override
            public SupportingInfo setValueBoolean(Boolean valueBoolean) {
                super.setValueBoolean(valueBoolean);
                return this;
            }

            @Override
            public SupportingInfo setValueString(String valueString) {
                super.setValueString(valueString);
                return this;
            }

            @Override
            public SupportingInfo setValueQuantity(Quantity valueQuantity) {
                super.setValueQuantity(valueQuantity);
                return this;
            }

            @Override
            public SupportingInfo setValueAttachment(Attachment valueAttachment) {
                super.setValueAttachment(valueAttachment);
                return this;
            }

            @Override
            public SupportingInfo setValueReference(Reference valueReference) {
                super.setValueReference(valueReference);
                return this;
            }

            @Override
            public SupportingInfo setReason(Coding reason) {
                super.setReason(reason);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"sequence", "diagnosis", "type", "onAdmission"})
        public static class Diagnosis extends ExplanationOfBenefit.Diagnosis {
            private CodeableReference diagnosis;

            @Override
            public Diagnosis setSequence(Integer sequence) {
                super.setSequence(sequence);
                return this;
            }

            @Override
            public Diagnosis setType(List<CodeableConcept> type) {
                super.setType(type);
                return this;
            }

            @Override
            public Diagnosis setOnAdmission(CodeableConcept onAdmission) {
                super.setOnAdmission(onAdmission);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"sequence", "type", "date", "procedure", "udi"})
        public static class Procedure extends ExplanationOfBenefit.Procedure {
            private CodeableReference procedure;

            @Override
            public Procedure setSequence(Integer sequence) {
                super.setSequence(sequence);
                return this;
            }

            @Override
            public Procedure setType(List<CodeableConcept> type) {
                super.setType(type);
                return this;
            }

            @Override
            public Procedure setDate(OffsetDateTime date) {
                super.setDate(date);
                return this;
            }

            @Override
            public Procedure setUdi(List<Reference> udi) {
                super.setUdi(udi);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({
            "sequence",
            "careTeamSequence",
            "diagnosisSequence",
            "procedureSequence",
            "informationSequence",
            "traceNumber",
            "subject",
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
            "patientPaid",
            "quantity",
            "unitPrice",
            "factor",
            "tax",
            "net",
            "udi",
            "bodySite",
            "encounter",
            "noteNumber",
            "reviewOutcome",
            "adjudication",
            "detail"
        })
        public static class Item extends ExplanationOfBenefit.Item {
            private List<Identifier> traceNumber;

            private Reference subject;

            private CodeableConcept productOrServiceEnd;

            private List<Reference> request;

            private Money patientPaid;

            private Money tax;

            private List<BodySite> bodySite;

            private ReviewOutcome reviewOutcome;

            private List<Adjudication> adjudication;

            private List<Detail> detail;

            @Override
            public Item setSequence(Integer sequence) {
                super.setSequence(sequence);
                return this;
            }

            @Override
            public Item setCareTeamSequence(List<Integer> careTeamSequence) {
                super.setCareTeamSequence(careTeamSequence);
                return this;
            }

            @Override
            public Item setDiagnosisSequence(List<Integer> diagnosisSequence) {
                super.setDiagnosisSequence(diagnosisSequence);
                return this;
            }

            @Override
            public Item setProcedureSequence(List<Integer> procedureSequence) {
                super.setProcedureSequence(procedureSequence);
                return this;
            }

            @Override
            public Item setInformationSequence(List<Integer> informationSequence) {
                super.setInformationSequence(informationSequence);
                return this;
            }

            @Override
            public Item setRevenue(CodeableConcept revenue) {
                super.setRevenue(revenue);
                return this;
            }

            @Override
            public Item setCategory(CodeableConcept category) {
                super.setCategory(category);
                return this;
            }

            @Override
            public Item setProductOrService(CodeableConcept productOrService) {
                super.setProductOrService(productOrService);
                return this;
            }

            @Override
            public Item setModifier(List<CodeableConcept> modifier) {
                super.setModifier(modifier);
                return this;
            }

            @Override
            public Item setProgramCode(List<CodeableConcept> programCode) {
                super.setProgramCode(programCode);
                return this;
            }

            @Override
            public Item setServicedDate(LocalDate servicedDate) {
                super.setServicedDate(servicedDate);
                return this;
            }

            @Override
            public Item setServicedPeriod(Period servicedPeriod) {
                super.setServicedPeriod(servicedPeriod);
                return this;
            }

            @Override
            public Item setLocationCodeableConcept(CodeableConcept locationCodeableConcept) {
                super.setLocationCodeableConcept(locationCodeableConcept);
                return this;
            }

            @Override
            public Item setLocationAddress(Address locationAddress) {
                super.setLocationAddress(locationAddress);
                return this;
            }

            @Override
            public Item setLocationReference(Reference locationReference) {
                super.setLocationReference(locationReference);
                return this;
            }

            @Override
            public Item setQuantity(Quantity quantity) {
                super.setQuantity(quantity);
                return this;
            }

            @Override
            public Item setUnitPrice(Money unitPrice) {
                super.setUnitPrice(unitPrice);
                return this;
            }

            @Override
            public Item setFactor(BigDecimal factor) {
                super.setFactor(factor);
                return this;
            }

            @Override
            public Item setNet(Money net) {
                super.setNet(net);
                return this;
            }

            @Override
            public Item setUdi(List<Reference> udi) {
                super.setUdi(udi);
                return this;
            }

            @Override
            public Item setEncounter(List<Reference> encounter) {
                super.setEncounter(encounter);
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
            public static class BodySite extends BackboneElement {
                private List<CodeableReference> site;

                private List<CodeableConcept> subSite;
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
            public static class Adjudication extends ExplanationOfBenefit.Item.Adjudication {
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
            @ElementOrder({
                "sequence",
                "traceNumber",
                "revenue",
                "category",
                "productOrService",
                "productOrServiceEnd",
                "modifier",
                "programCode",
                "patientPaid",
                "quantity",
                "unitPrice",
                "factor",
                "tax",
                "net",
                "udi",
                "noteNumber",
                "reviewOutcome",
                "adjudication",
                "subDetail"
            })
            public static class Detail extends ExplanationOfBenefit.Item.Detail {
                private List<Identifier> traceNumber;

                private CodeableConcept productOrServiceEnd;

                private Money patientPaid;

                private Money tax;

                private ReviewOutcome reviewOutcome;

                private List<Adjudication> adjudication;

                private List<SubDetail> subDetail;

                @Override
                public Detail setSequence(Integer sequence) {
                    super.setSequence(sequence);
                    return this;
                }

                @Override
                public Detail setRevenue(CodeableConcept revenue) {
                    super.setRevenue(revenue);
                    return this;
                }

                @Override
                public Detail setCategory(CodeableConcept category) {
                    super.setCategory(category);
                    return this;
                }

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
                public Detail setProgramCode(List<CodeableConcept> programCode) {
                    super.setProgramCode(programCode);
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
                public Detail setUdi(List<Reference> udi) {
                    super.setUdi(udi);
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
                    "sequence",
                    "traceNumber",
                    "revenue",
                    "category",
                    "productOrService",
                    "productOrServiceEnd",
                    "modifier",
                    "programCode",
                    "patientPaid",
                    "quantity",
                    "unitPrice",
                    "factor",
                    "tax",
                    "net",
                    "udi",
                    "noteNumber",
                    "reviewOutcome",
                    "adjudication"
                })
                public static class SubDetail extends ExplanationOfBenefit.Item.Detail.SubDetail {
                    private List<Identifier> traceNumber;

                    private CodeableConcept productOrServiceEnd;

                    private Money patientPaid;

                    private Money tax;

                    private ReviewOutcome reviewOutcome;

                    private List<Adjudication> adjudication;

                    @Override
                    public SubDetail setSequence(Integer sequence) {
                        super.setSequence(sequence);
                        return this;
                    }

                    @Override
                    public SubDetail setRevenue(CodeableConcept revenue) {
                        super.setRevenue(revenue);
                        return this;
                    }

                    @Override
                    public SubDetail setCategory(CodeableConcept category) {
                        super.setCategory(category);
                        return this;
                    }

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
                    public SubDetail setProgramCode(List<CodeableConcept> programCode) {
                        super.setProgramCode(programCode);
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
                    public SubDetail setUdi(List<Reference> udi) {
                        super.setUdi(udi);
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
            "subDetailSequence",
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
            "patientPaid",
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
        public static class AddItem extends ExplanationOfBenefit.AddItem {
            private List<Identifier> traceNumber;

            private Reference subject;

            private List<Integer> informationSequence;

            private CodeableConcept revenue;

            private CodeableConcept category;

            private CodeableConcept productOrServiceEnd;

            private List<Reference> request;

            private Money patientPaid;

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
            public AddItem setSubDetailSequence(List<Integer> subDetailSequence) {
                super.setSubDetailSequence(subDetailSequence);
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
                "patientPaid",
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
            public static class Detail extends ExplanationOfBenefit.AddItem.Detail {
                private List<Identifier> traceNumber;

                private CodeableConcept revenue;

                private CodeableConcept productOrServiceEnd;

                private Money patientPaid;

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
                    "patientPaid",
                    "quantity",
                    "unitPrice",
                    "factor",
                    "tax",
                    "net",
                    "noteNumber",
                    "reviewOutcome",
                    "adjudication"
                })
                public static class SubDetail extends ExplanationOfBenefit.AddItem.Detail.SubDetail {
                    private List<Identifier> traceNumber;

                    private CodeableConcept revenue;

                    private CodeableConcept productOrServiceEnd;

                    private Money patientPaid;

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
        public static class ProcessNote extends ExplanationOfBenefit.ProcessNote {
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
    }
}
