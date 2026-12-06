package org.helex.forge.resource;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.List;
import javax.annotation.processing.Generated;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Attachment;
import org.helex.forge.datatype.BackboneElement;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.datatype.CodeableReference;
import org.helex.forge.datatype.Coding;
import org.helex.forge.datatype.Identifier;
import org.helex.forge.datatype.MarketingStatus;
import org.helex.forge.datatype.Period;
import org.helex.forge.datatype.Quantity;
import org.helex.forge.datatype.Range;
import org.helex.forge.datatype.Reference;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

@Getter
@Setter
@Accessors(chain = true)
@Generated("forge-gen")
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/MedicinalProductDefinition")
public abstract class MedicinalProductDefinition extends DomainResource {
    private List<Identifier> identifier;

    private CodeableConcept type;

    private CodeableConcept domain;

    private String version;

    private CodeableConcept status;

    private OffsetDateTime statusDate;

    private String description;

    private CodeableConcept combinedPharmaceuticalDoseForm;

    private List<CodeableConcept> route;

    private String indication;

    private CodeableConcept legalStatusOfSupply;

    private CodeableConcept additionalMonitoringIndicator;

    private List<CodeableConcept> specialMeasures;

    private CodeableConcept pediatricUseIndicator;

    private List<CodeableConcept> classification;

    private List<MarketingStatus> marketingStatus;

    private List<CodeableConcept> packagedMedicinalProduct;

    private List<Reference> comprisedOf;

    private List<CodeableConcept> ingredient;

    private List<CodeableReference> impurity;

    private List<Reference> attachedDocument;

    private List<Reference> masterFile;

    private List<Contact> contact;

    private List<Reference> clinicalTrial;

    private List<Coding> code;

    private List<Name> name;

    private List<CrossReference> crossReference;

    private List<Operation> operation;

    public abstract List<? extends Characteristic> getCharacteristic();

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Contact extends BackboneElement {
        private CodeableConcept type;

        private Reference contact;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Name extends BackboneElement {
        private String productName;

        private CodeableConcept type;

        private List<Part> part;

        private List<Usage> usage;

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Part extends BackboneElement {
            private String part;

            private CodeableConcept type;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Usage extends BackboneElement {
            private CodeableConcept country;

            private CodeableConcept jurisdiction;

            private CodeableConcept language;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class CrossReference extends BackboneElement {
        private CodeableReference product;

        private CodeableConcept type;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Operation extends BackboneElement {
        private CodeableReference type;

        private Period effectiveDate;

        private List<Reference> organization;

        private CodeableConcept confidentialityIndicator;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class Characteristic extends BackboneElement {
        private CodeableConcept type;

        private CodeableConcept valueCodeableConcept;

        private String valueMarkdown;

        private Quantity valueQuantity;

        private Integer valueInteger;

        private LocalDate valueDate;

        private Boolean valueBoolean;

        private Attachment valueAttachment;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/MedicinalProductDefinition", fhirVersion = "5.0.0")
    @ElementOrder({
        "identifier",
        "type",
        "domain",
        "version",
        "status",
        "statusDate",
        "description",
        "combinedPharmaceuticalDoseForm",
        "route",
        "indication",
        "legalStatusOfSupply",
        "additionalMonitoringIndicator",
        "specialMeasures",
        "pediatricUseIndicator",
        "classification",
        "marketingStatus",
        "packagedMedicinalProduct",
        "comprisedOf",
        "ingredient",
        "impurity",
        "attachedDocument",
        "masterFile",
        "contact",
        "clinicalTrial",
        "code",
        "name",
        "crossReference",
        "operation",
        "characteristic"
    })
    public static class R5 extends MedicinalProductDefinition {
        private List<Characteristic> characteristic;

        @Override
        public R5 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
            return this;
        }

        @Override
        public R5 setType(CodeableConcept type) {
            super.setType(type);
            return this;
        }

        @Override
        public R5 setDomain(CodeableConcept domain) {
            super.setDomain(domain);
            return this;
        }

        @Override
        public R5 setVersion(String version) {
            super.setVersion(version);
            return this;
        }

        @Override
        public R5 setStatus(CodeableConcept status) {
            super.setStatus(status);
            return this;
        }

        @Override
        public R5 setStatusDate(OffsetDateTime statusDate) {
            super.setStatusDate(statusDate);
            return this;
        }

        @Override
        public R5 setDescription(String description) {
            super.setDescription(description);
            return this;
        }

        @Override
        public R5 setCombinedPharmaceuticalDoseForm(CodeableConcept combinedPharmaceuticalDoseForm) {
            super.setCombinedPharmaceuticalDoseForm(combinedPharmaceuticalDoseForm);
            return this;
        }

        @Override
        public R5 setRoute(List<CodeableConcept> route) {
            super.setRoute(route);
            return this;
        }

        @Override
        public R5 setIndication(String indication) {
            super.setIndication(indication);
            return this;
        }

        @Override
        public R5 setLegalStatusOfSupply(CodeableConcept legalStatusOfSupply) {
            super.setLegalStatusOfSupply(legalStatusOfSupply);
            return this;
        }

        @Override
        public R5 setAdditionalMonitoringIndicator(CodeableConcept additionalMonitoringIndicator) {
            super.setAdditionalMonitoringIndicator(additionalMonitoringIndicator);
            return this;
        }

        @Override
        public R5 setSpecialMeasures(List<CodeableConcept> specialMeasures) {
            super.setSpecialMeasures(specialMeasures);
            return this;
        }

        @Override
        public R5 setPediatricUseIndicator(CodeableConcept pediatricUseIndicator) {
            super.setPediatricUseIndicator(pediatricUseIndicator);
            return this;
        }

        @Override
        public R5 setClassification(List<CodeableConcept> classification) {
            super.setClassification(classification);
            return this;
        }

        @Override
        public R5 setMarketingStatus(List<MarketingStatus> marketingStatus) {
            super.setMarketingStatus(marketingStatus);
            return this;
        }

        @Override
        public R5 setPackagedMedicinalProduct(List<CodeableConcept> packagedMedicinalProduct) {
            super.setPackagedMedicinalProduct(packagedMedicinalProduct);
            return this;
        }

        @Override
        public R5 setComprisedOf(List<Reference> comprisedOf) {
            super.setComprisedOf(comprisedOf);
            return this;
        }

        @Override
        public R5 setIngredient(List<CodeableConcept> ingredient) {
            super.setIngredient(ingredient);
            return this;
        }

        @Override
        public R5 setImpurity(List<CodeableReference> impurity) {
            super.setImpurity(impurity);
            return this;
        }

        @Override
        public R5 setAttachedDocument(List<Reference> attachedDocument) {
            super.setAttachedDocument(attachedDocument);
            return this;
        }

        @Override
        public R5 setMasterFile(List<Reference> masterFile) {
            super.setMasterFile(masterFile);
            return this;
        }

        @Override
        public R5 setContact(List<Contact> contact) {
            super.setContact(contact);
            return this;
        }

        @Override
        public R5 setClinicalTrial(List<Reference> clinicalTrial) {
            super.setClinicalTrial(clinicalTrial);
            return this;
        }

        @Override
        public R5 setCode(List<Coding> code) {
            super.setCode(code);
            return this;
        }

        @Override
        public R5 setName(List<Name> name) {
            super.setName(name);
            return this;
        }

        @Override
        public R5 setCrossReference(List<CrossReference> crossReference) {
            super.setCrossReference(crossReference);
            return this;
        }

        @Override
        public R5 setOperation(List<Operation> operation) {
            super.setOperation(operation);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({
            "type",
            "valueCodeableConcept",
            "valueMarkdown",
            "valueQuantity",
            "valueInteger",
            "valueDate",
            "valueBoolean",
            "valueAttachment"
        })
        public static class Characteristic extends MedicinalProductDefinition.Characteristic {
            @Override
            public Characteristic setType(CodeableConcept type) {
                super.setType(type);
                return this;
            }

            @Override
            public Characteristic setValueCodeableConcept(CodeableConcept valueCodeableConcept) {
                super.setValueCodeableConcept(valueCodeableConcept);
                return this;
            }

            @Override
            public Characteristic setValueMarkdown(String valueMarkdown) {
                super.setValueMarkdown(valueMarkdown);
                return this;
            }

            @Override
            public Characteristic setValueQuantity(Quantity valueQuantity) {
                super.setValueQuantity(valueQuantity);
                return this;
            }

            @Override
            public Characteristic setValueInteger(Integer valueInteger) {
                super.setValueInteger(valueInteger);
                return this;
            }

            @Override
            public Characteristic setValueDate(LocalDate valueDate) {
                super.setValueDate(valueDate);
                return this;
            }

            @Override
            public Characteristic setValueBoolean(Boolean valueBoolean) {
                super.setValueBoolean(valueBoolean);
                return this;
            }

            @Override
            public Characteristic setValueAttachment(Attachment valueAttachment) {
                super.setValueAttachment(valueAttachment);
                return this;
            }
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(
            url = "http://hl7.org/fhir/StructureDefinition/MedicinalProductDefinition",
            fhirVersion = "6.0.0-snapshot1")
    @ElementOrder({
        "identifier",
        "type",
        "domain",
        "version",
        "status",
        "statusDate",
        "description",
        "combinedPharmaceuticalDoseForm",
        "route",
        "indication",
        "legalStatusOfSupply",
        "additionalMonitoringIndicator",
        "specialMeasures",
        "pediatricUseIndicator",
        "classification",
        "marketingStatus",
        "packagedMedicinalProduct",
        "comprisedOf",
        "ingredient",
        "impurity",
        "attachedDocument",
        "masterFile",
        "contact",
        "clinicalTrial",
        "code",
        "name",
        "crossReference",
        "operation",
        "characteristic"
    })
    public static class R6 extends MedicinalProductDefinition {
        private List<Characteristic> characteristic;

        @Override
        public R6 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
            return this;
        }

        @Override
        public R6 setType(CodeableConcept type) {
            super.setType(type);
            return this;
        }

        @Override
        public R6 setDomain(CodeableConcept domain) {
            super.setDomain(domain);
            return this;
        }

        @Override
        public R6 setVersion(String version) {
            super.setVersion(version);
            return this;
        }

        @Override
        public R6 setStatus(CodeableConcept status) {
            super.setStatus(status);
            return this;
        }

        @Override
        public R6 setStatusDate(OffsetDateTime statusDate) {
            super.setStatusDate(statusDate);
            return this;
        }

        @Override
        public R6 setDescription(String description) {
            super.setDescription(description);
            return this;
        }

        @Override
        public R6 setCombinedPharmaceuticalDoseForm(CodeableConcept combinedPharmaceuticalDoseForm) {
            super.setCombinedPharmaceuticalDoseForm(combinedPharmaceuticalDoseForm);
            return this;
        }

        @Override
        public R6 setRoute(List<CodeableConcept> route) {
            super.setRoute(route);
            return this;
        }

        @Override
        public R6 setIndication(String indication) {
            super.setIndication(indication);
            return this;
        }

        @Override
        public R6 setLegalStatusOfSupply(CodeableConcept legalStatusOfSupply) {
            super.setLegalStatusOfSupply(legalStatusOfSupply);
            return this;
        }

        @Override
        public R6 setAdditionalMonitoringIndicator(CodeableConcept additionalMonitoringIndicator) {
            super.setAdditionalMonitoringIndicator(additionalMonitoringIndicator);
            return this;
        }

        @Override
        public R6 setSpecialMeasures(List<CodeableConcept> specialMeasures) {
            super.setSpecialMeasures(specialMeasures);
            return this;
        }

        @Override
        public R6 setPediatricUseIndicator(CodeableConcept pediatricUseIndicator) {
            super.setPediatricUseIndicator(pediatricUseIndicator);
            return this;
        }

        @Override
        public R6 setClassification(List<CodeableConcept> classification) {
            super.setClassification(classification);
            return this;
        }

        @Override
        public R6 setMarketingStatus(List<MarketingStatus> marketingStatus) {
            super.setMarketingStatus(marketingStatus);
            return this;
        }

        @Override
        public R6 setPackagedMedicinalProduct(List<CodeableConcept> packagedMedicinalProduct) {
            super.setPackagedMedicinalProduct(packagedMedicinalProduct);
            return this;
        }

        @Override
        public R6 setComprisedOf(List<Reference> comprisedOf) {
            super.setComprisedOf(comprisedOf);
            return this;
        }

        @Override
        public R6 setIngredient(List<CodeableConcept> ingredient) {
            super.setIngredient(ingredient);
            return this;
        }

        @Override
        public R6 setImpurity(List<CodeableReference> impurity) {
            super.setImpurity(impurity);
            return this;
        }

        @Override
        public R6 setAttachedDocument(List<Reference> attachedDocument) {
            super.setAttachedDocument(attachedDocument);
            return this;
        }

        @Override
        public R6 setMasterFile(List<Reference> masterFile) {
            super.setMasterFile(masterFile);
            return this;
        }

        @Override
        public R6 setContact(List<Contact> contact) {
            super.setContact(contact);
            return this;
        }

        @Override
        public R6 setClinicalTrial(List<Reference> clinicalTrial) {
            super.setClinicalTrial(clinicalTrial);
            return this;
        }

        @Override
        public R6 setCode(List<Coding> code) {
            super.setCode(code);
            return this;
        }

        @Override
        public R6 setName(List<Name> name) {
            super.setName(name);
            return this;
        }

        @Override
        public R6 setCrossReference(List<CrossReference> crossReference) {
            super.setCrossReference(crossReference);
            return this;
        }

        @Override
        public R6 setOperation(List<Operation> operation) {
            super.setOperation(operation);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({
            "type",
            "valueCodeableConcept",
            "valueMarkdown",
            "valueQuantity",
            "valueRange",
            "valueInteger",
            "valueDate",
            "valueBoolean",
            "valueAttachment"
        })
        public static class Characteristic extends MedicinalProductDefinition.Characteristic {
            private Range valueRange;

            @Override
            public Characteristic setType(CodeableConcept type) {
                super.setType(type);
                return this;
            }

            @Override
            public Characteristic setValueCodeableConcept(CodeableConcept valueCodeableConcept) {
                super.setValueCodeableConcept(valueCodeableConcept);
                return this;
            }

            @Override
            public Characteristic setValueMarkdown(String valueMarkdown) {
                super.setValueMarkdown(valueMarkdown);
                return this;
            }

            @Override
            public Characteristic setValueQuantity(Quantity valueQuantity) {
                super.setValueQuantity(valueQuantity);
                return this;
            }

            @Override
            public Characteristic setValueInteger(Integer valueInteger) {
                super.setValueInteger(valueInteger);
                return this;
            }

            @Override
            public Characteristic setValueDate(LocalDate valueDate) {
                super.setValueDate(valueDate);
                return this;
            }

            @Override
            public Characteristic setValueBoolean(Boolean valueBoolean) {
                super.setValueBoolean(valueBoolean);
                return this;
            }

            @Override
            public Characteristic setValueAttachment(Attachment valueAttachment) {
                super.setValueAttachment(valueAttachment);
                return this;
            }
        }
    }
}
