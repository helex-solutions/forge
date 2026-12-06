package org.helex.forge.resource;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.LocalDate;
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
import org.helex.forge.datatype.Identifier;
import org.helex.forge.datatype.Quantity;
import org.helex.forge.datatype.Range;
import org.helex.forge.datatype.Ratio;
import org.helex.forge.datatype.RatioRange;
import org.helex.forge.datatype.Reference;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

@Getter
@Setter
@Accessors(chain = true)
@Generated("forge-gen")
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/SubstanceDefinition")
public abstract class SubstanceDefinition extends DomainResource {
    private List<Identifier> identifier;

    private String version;

    private CodeableConcept status;

    private List<CodeableConcept> classification;

    private CodeableConcept domain;

    private List<CodeableConcept> grade;

    private String description;

    private List<Annotation> note;

    private List<Reference> manufacturer;

    private List<Reference> supplier;

    private List<Characterization> characterization;

    private List<MolecularWeight> molecularWeight;

    private Structure structure;

    private List<Code> code;

    private List<Name> name;

    private SourceMaterial sourceMaterial;

    public abstract List<? extends Moiety> getMoiety();

    public abstract List<? extends Property> getProperty();

    public abstract List<? extends Relationship> getRelationship();

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Characterization extends BackboneElement {
        private CodeableConcept technique;

        private CodeableConcept form;

        private String description;

        private List<Attachment> file;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class MolecularWeight extends BackboneElement {
        private CodeableConcept method;

        private CodeableConcept type;

        private Quantity amount;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Structure extends BackboneElement {
        private CodeableConcept stereochemistry;

        private CodeableConcept opticalActivity;

        private String molecularFormula;

        private String molecularFormulaByMoiety;

        private MolecularWeight molecularWeight;

        private List<CodeableConcept> technique;

        private List<Reference> sourceDocument;

        private List<Representation> representation;

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Representation extends BackboneElement {
            private CodeableConcept type;

            private String representation;

            private CodeableConcept format;

            private Reference document;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Code extends BackboneElement {
        private CodeableConcept code;

        private CodeableConcept status;

        private OffsetDateTime statusDate;

        private List<Annotation> note;

        private List<Reference> source;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Name extends BackboneElement {
        private String name;

        private CodeableConcept type;

        private CodeableConcept status;

        private Boolean preferred;

        private List<CodeableConcept> language;

        private List<CodeableConcept> domain;

        private List<CodeableConcept> jurisdiction;

        private List<Name> synonym;

        private List<Name> translation;

        private List<Official> official;

        private List<Reference> source;

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Official extends BackboneElement {
            private CodeableConcept authority;

            private CodeableConcept status;

            private OffsetDateTime date;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class SourceMaterial extends BackboneElement {
        private CodeableConcept type;

        private CodeableConcept genus;

        private CodeableConcept species;

        private CodeableConcept part;

        private List<CodeableConcept> countryOfOrigin;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class Moiety extends BackboneElement {
        private CodeableConcept role;

        private String name;

        private CodeableConcept stereochemistry;

        private CodeableConcept opticalActivity;

        private String molecularFormula;

        private Quantity amountQuantity;

        private String amountString;

        private CodeableConcept measurementType;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class Property extends BackboneElement {
        private CodeableConcept type;

        private CodeableConcept valueCodeableConcept;

        private Quantity valueQuantity;

        private LocalDate valueDate;

        private Boolean valueBoolean;

        private Attachment valueAttachment;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class Relationship extends BackboneElement {
        private Reference substanceDefinitionReference;

        private CodeableConcept substanceDefinitionCodeableConcept;

        private CodeableConcept type;

        private Boolean isDefining;

        private Quantity amountQuantity;

        private Ratio amountRatio;

        private String amountString;

        private CodeableConcept comparator;

        private List<Reference> source;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/SubstanceDefinition", fhirVersion = "5.0.0")
    @ElementOrder({
        "identifier",
        "version",
        "status",
        "classification",
        "domain",
        "grade",
        "description",
        "informationSource",
        "note",
        "manufacturer",
        "supplier",
        "moiety",
        "characterization",
        "property",
        "referenceInformation",
        "molecularWeight",
        "structure",
        "code",
        "name",
        "relationship",
        "nucleicAcid",
        "polymer",
        "protein",
        "sourceMaterial"
    })
    public static class R5 extends SubstanceDefinition {
        private List<Reference> informationSource;

        private List<Moiety> moiety;

        private List<Property> property;

        private Reference referenceInformation;

        private List<Relationship> relationship;

        private Reference nucleicAcid;

        private Reference polymer;

        private Reference protein;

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
        public R5 setStatus(CodeableConcept status) {
            super.setStatus(status);
            return this;
        }

        @Override
        public R5 setClassification(List<CodeableConcept> classification) {
            super.setClassification(classification);
            return this;
        }

        @Override
        public R5 setDomain(CodeableConcept domain) {
            super.setDomain(domain);
            return this;
        }

        @Override
        public R5 setGrade(List<CodeableConcept> grade) {
            super.setGrade(grade);
            return this;
        }

        @Override
        public R5 setDescription(String description) {
            super.setDescription(description);
            return this;
        }

        @Override
        public R5 setNote(List<Annotation> note) {
            super.setNote(note);
            return this;
        }

        @Override
        public R5 setManufacturer(List<Reference> manufacturer) {
            super.setManufacturer(manufacturer);
            return this;
        }

        @Override
        public R5 setSupplier(List<Reference> supplier) {
            super.setSupplier(supplier);
            return this;
        }

        @Override
        public R5 setCharacterization(List<Characterization> characterization) {
            super.setCharacterization(characterization);
            return this;
        }

        @Override
        public R5 setMolecularWeight(List<MolecularWeight> molecularWeight) {
            super.setMolecularWeight(molecularWeight);
            return this;
        }

        @Override
        public R5 setStructure(Structure structure) {
            super.setStructure(structure);
            return this;
        }

        @Override
        public R5 setCode(List<Code> code) {
            super.setCode(code);
            return this;
        }

        @Override
        public R5 setName(List<Name> name) {
            super.setName(name);
            return this;
        }

        @Override
        public R5 setSourceMaterial(SourceMaterial sourceMaterial) {
            super.setSourceMaterial(sourceMaterial);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({
            "role",
            "identifier",
            "name",
            "stereochemistry",
            "opticalActivity",
            "molecularFormula",
            "amountQuantity",
            "amountString",
            "measurementType"
        })
        public static class Moiety extends SubstanceDefinition.Moiety {
            private Identifier identifier;

            @Override
            public Moiety setRole(CodeableConcept role) {
                super.setRole(role);
                return this;
            }

            @Override
            public Moiety setName(String name) {
                super.setName(name);
                return this;
            }

            @Override
            public Moiety setStereochemistry(CodeableConcept stereochemistry) {
                super.setStereochemistry(stereochemistry);
                return this;
            }

            @Override
            public Moiety setOpticalActivity(CodeableConcept opticalActivity) {
                super.setOpticalActivity(opticalActivity);
                return this;
            }

            @Override
            public Moiety setMolecularFormula(String molecularFormula) {
                super.setMolecularFormula(molecularFormula);
                return this;
            }

            @Override
            public Moiety setAmountQuantity(Quantity amountQuantity) {
                super.setAmountQuantity(amountQuantity);
                return this;
            }

            @Override
            public Moiety setAmountString(String amountString) {
                super.setAmountString(amountString);
                return this;
            }

            @Override
            public Moiety setMeasurementType(CodeableConcept measurementType) {
                super.setMeasurementType(measurementType);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"type", "valueCodeableConcept", "valueQuantity", "valueDate", "valueBoolean", "valueAttachment"})
        public static class Property extends SubstanceDefinition.Property {
            @Override
            public Property setType(CodeableConcept type) {
                super.setType(type);
                return this;
            }

            @Override
            public Property setValueCodeableConcept(CodeableConcept valueCodeableConcept) {
                super.setValueCodeableConcept(valueCodeableConcept);
                return this;
            }

            @Override
            public Property setValueQuantity(Quantity valueQuantity) {
                super.setValueQuantity(valueQuantity);
                return this;
            }

            @Override
            public Property setValueDate(LocalDate valueDate) {
                super.setValueDate(valueDate);
                return this;
            }

            @Override
            public Property setValueBoolean(Boolean valueBoolean) {
                super.setValueBoolean(valueBoolean);
                return this;
            }

            @Override
            public Property setValueAttachment(Attachment valueAttachment) {
                super.setValueAttachment(valueAttachment);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({
            "substanceDefinitionReference",
            "substanceDefinitionCodeableConcept",
            "type",
            "isDefining",
            "amountQuantity",
            "amountRatio",
            "amountString",
            "ratioHighLimitAmount",
            "comparator",
            "source"
        })
        public static class Relationship extends SubstanceDefinition.Relationship {
            private Ratio ratioHighLimitAmount;

            @Override
            public Relationship setSubstanceDefinitionReference(Reference substanceDefinitionReference) {
                super.setSubstanceDefinitionReference(substanceDefinitionReference);
                return this;
            }

            @Override
            public Relationship setSubstanceDefinitionCodeableConcept(
                    CodeableConcept substanceDefinitionCodeableConcept) {
                super.setSubstanceDefinitionCodeableConcept(substanceDefinitionCodeableConcept);
                return this;
            }

            @Override
            public Relationship setType(CodeableConcept type) {
                super.setType(type);
                return this;
            }

            @Override
            public Relationship setIsDefining(Boolean isDefining) {
                super.setIsDefining(isDefining);
                return this;
            }

            @Override
            public Relationship setAmountQuantity(Quantity amountQuantity) {
                super.setAmountQuantity(amountQuantity);
                return this;
            }

            @Override
            public Relationship setAmountRatio(Ratio amountRatio) {
                super.setAmountRatio(amountRatio);
                return this;
            }

            @Override
            public Relationship setAmountString(String amountString) {
                super.setAmountString(amountString);
                return this;
            }

            @Override
            public Relationship setComparator(CodeableConcept comparator) {
                super.setComparator(comparator);
                return this;
            }

            @Override
            public Relationship setSource(List<Reference> source) {
                super.setSource(source);
                return this;
            }
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/SubstanceDefinition", fhirVersion = "6.0.0-snapshot1")
    @ElementOrder({
        "identifier",
        "version",
        "status",
        "classification",
        "domain",
        "grade",
        "glycosylationType",
        "description",
        "note",
        "manufacturer",
        "supplier",
        "moiety",
        "characterization",
        "property",
        "molecularWeight",
        "structure",
        "code",
        "name",
        "relationship",
        "sourceMaterial",
        "nucleicAcid",
        "polymer",
        "protein"
    })
    public static class R6 extends SubstanceDefinition {
        private CodeableConcept glycosylationType;

        private List<Moiety> moiety;

        private List<Property> property;

        private List<Relationship> relationship;

        private NucleicAcid nucleicAcid;

        private Polymer polymer;

        private Protein protein;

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
        public R6 setStatus(CodeableConcept status) {
            super.setStatus(status);
            return this;
        }

        @Override
        public R6 setClassification(List<CodeableConcept> classification) {
            super.setClassification(classification);
            return this;
        }

        @Override
        public R6 setDomain(CodeableConcept domain) {
            super.setDomain(domain);
            return this;
        }

        @Override
        public R6 setGrade(List<CodeableConcept> grade) {
            super.setGrade(grade);
            return this;
        }

        @Override
        public R6 setDescription(String description) {
            super.setDescription(description);
            return this;
        }

        @Override
        public R6 setNote(List<Annotation> note) {
            super.setNote(note);
            return this;
        }

        @Override
        public R6 setManufacturer(List<Reference> manufacturer) {
            super.setManufacturer(manufacturer);
            return this;
        }

        @Override
        public R6 setSupplier(List<Reference> supplier) {
            super.setSupplier(supplier);
            return this;
        }

        @Override
        public R6 setCharacterization(List<Characterization> characterization) {
            super.setCharacterization(characterization);
            return this;
        }

        @Override
        public R6 setMolecularWeight(List<MolecularWeight> molecularWeight) {
            super.setMolecularWeight(molecularWeight);
            return this;
        }

        @Override
        public R6 setStructure(Structure structure) {
            super.setStructure(structure);
            return this;
        }

        @Override
        public R6 setCode(List<Code> code) {
            super.setCode(code);
            return this;
        }

        @Override
        public R6 setName(List<Name> name) {
            super.setName(name);
            return this;
        }

        @Override
        public R6 setSourceMaterial(SourceMaterial sourceMaterial) {
            super.setSourceMaterial(sourceMaterial);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({
            "role",
            "identifier",
            "name",
            "stereochemistry",
            "opticalActivity",
            "molecularFormula",
            "amountQuantity",
            "amountString",
            "measurementType"
        })
        public static class Moiety extends SubstanceDefinition.Moiety {
            private List<Identifier> identifier;

            @Override
            public Moiety setRole(CodeableConcept role) {
                super.setRole(role);
                return this;
            }

            @Override
            public Moiety setName(String name) {
                super.setName(name);
                return this;
            }

            @Override
            public Moiety setStereochemistry(CodeableConcept stereochemistry) {
                super.setStereochemistry(stereochemistry);
                return this;
            }

            @Override
            public Moiety setOpticalActivity(CodeableConcept opticalActivity) {
                super.setOpticalActivity(opticalActivity);
                return this;
            }

            @Override
            public Moiety setMolecularFormula(String molecularFormula) {
                super.setMolecularFormula(molecularFormula);
                return this;
            }

            @Override
            public Moiety setAmountQuantity(Quantity amountQuantity) {
                super.setAmountQuantity(amountQuantity);
                return this;
            }

            @Override
            public Moiety setAmountString(String amountString) {
                super.setAmountString(amountString);
                return this;
            }

            @Override
            public Moiety setMeasurementType(CodeableConcept measurementType) {
                super.setMeasurementType(measurementType);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({
            "type",
            "valueCodeableConcept",
            "valueQuantity",
            "valueRange",
            "valueDate",
            "valueBoolean",
            "valueAttachment"
        })
        public static class Property extends SubstanceDefinition.Property {
            private Range valueRange;

            @Override
            public Property setType(CodeableConcept type) {
                super.setType(type);
                return this;
            }

            @Override
            public Property setValueCodeableConcept(CodeableConcept valueCodeableConcept) {
                super.setValueCodeableConcept(valueCodeableConcept);
                return this;
            }

            @Override
            public Property setValueQuantity(Quantity valueQuantity) {
                super.setValueQuantity(valueQuantity);
                return this;
            }

            @Override
            public Property setValueDate(LocalDate valueDate) {
                super.setValueDate(valueDate);
                return this;
            }

            @Override
            public Property setValueBoolean(Boolean valueBoolean) {
                super.setValueBoolean(valueBoolean);
                return this;
            }

            @Override
            public Property setValueAttachment(Attachment valueAttachment) {
                super.setValueAttachment(valueAttachment);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({
            "substanceDefinitionReference",
            "substanceDefinitionCodeableConcept",
            "type",
            "isDefining",
            "amountQuantity",
            "amountRatio",
            "amountRatioRange",
            "amountString",
            "amountRange",
            "comparator",
            "measurementType",
            "interaction",
            "organism",
            "organismType",
            "source"
        })
        public static class Relationship extends SubstanceDefinition.Relationship {
            private RatioRange amountRatioRange;

            private Range amountRange;

            private CodeableConcept measurementType;

            private CodeableConcept interaction;

            private CodeableConcept organism;

            private CodeableConcept organismType;

            @Override
            public Relationship setSubstanceDefinitionReference(Reference substanceDefinitionReference) {
                super.setSubstanceDefinitionReference(substanceDefinitionReference);
                return this;
            }

            @Override
            public Relationship setSubstanceDefinitionCodeableConcept(
                    CodeableConcept substanceDefinitionCodeableConcept) {
                super.setSubstanceDefinitionCodeableConcept(substanceDefinitionCodeableConcept);
                return this;
            }

            @Override
            public Relationship setType(CodeableConcept type) {
                super.setType(type);
                return this;
            }

            @Override
            public Relationship setIsDefining(Boolean isDefining) {
                super.setIsDefining(isDefining);
                return this;
            }

            @Override
            public Relationship setAmountQuantity(Quantity amountQuantity) {
                super.setAmountQuantity(amountQuantity);
                return this;
            }

            @Override
            public Relationship setAmountRatio(Ratio amountRatio) {
                super.setAmountRatio(amountRatio);
                return this;
            }

            @Override
            public Relationship setAmountString(String amountString) {
                super.setAmountString(amountString);
                return this;
            }

            @Override
            public Relationship setComparator(CodeableConcept comparator) {
                super.setComparator(comparator);
                return this;
            }

            @Override
            public Relationship setSource(List<Reference> source) {
                super.setSource(source);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class NucleicAcid extends BackboneElement {
            private CodeableConcept sequenceType;

            private Integer numberOfSubunits;

            private String areaOfHybridisation;

            private CodeableConcept oligoNucleotideType;

            private List<Subunit> subunit;

            private List<Gene> gene;

            private List<GeneElement> geneElement;

            @Getter
            @Setter
            @Accessors(chain = true)
            public static class Subunit extends BackboneElement {
                private Integer subunit;

                private String sequence;

                private Integer length;

                private Attachment sequenceAttachment;

                private CodeableConcept fivePrime;

                private CodeableConcept threePrime;

                private List<Linkage> linkage;

                private List<Sugar> sugar;

                @Getter
                @Setter
                @Accessors(chain = true)
                public static class Linkage extends BackboneElement {
                    private String connectivity;

                    private CodeableReference substance;

                    private String residueSite;
                }

                @Getter
                @Setter
                @Accessors(chain = true)
                public static class Sugar extends BackboneElement {
                    private CodeableReference substance;

                    private String residueSite;
                }
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            public static class Gene extends BackboneElement {
                private CodeableConcept sequenceOrigin;

                private CodeableReference gene;

                private List<Reference> source;
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            public static class GeneElement extends BackboneElement {
                private CodeableConcept type;

                private CodeableReference element;

                private List<Reference> source;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Polymer extends BackboneElement {
            @JsonProperty("class")
            private CodeableConcept class_;

            private CodeableConcept geometry;

            private List<CodeableConcept> copolymerConnectivity;

            private String modification;

            private List<MonomerSet> monomerSet;

            private List<Repeat> repeat;

            @Getter
            @Setter
            @Accessors(chain = true)
            public static class MonomerSet extends BackboneElement {
                private CodeableConcept ratioType;

                private List<StartingMaterial> startingMaterial;

                @Getter
                @Setter
                @Accessors(chain = true)
                public static class StartingMaterial extends BackboneElement {
                    private CodeableReference code;

                    private CodeableConcept category;

                    private Boolean isDefining;

                    private Quantity amount;
                }
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            public static class Repeat extends BackboneElement {
                private String averageMolecularFormula;

                private CodeableConcept repeatUnitAmountType;

                private List<RepeatUnit> repeatUnit;

                @Getter
                @Setter
                @Accessors(chain = true)
                public static class RepeatUnit extends BackboneElement {
                    private String unit;

                    private CodeableConcept orientation;

                    private Integer amount;

                    private List<DegreeOfPolymerisation> degreeOfPolymerisation;

                    private List<Structure.Representation> structuralRepresentation;

                    @Getter
                    @Setter
                    @Accessors(chain = true)
                    public static class DegreeOfPolymerisation extends BackboneElement {
                        private CodeableConcept type;

                        private Integer average;

                        private Integer low;

                        private Integer high;
                    }
                }
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Protein extends BackboneElement {
            private CodeableConcept sequenceType;

            private Integer numberOfSubunits;

            private List<String> disulfideLinkage;

            private List<Subunit> subunit;

            private List<NucleicAcid.Gene> gene;

            private CodeableConcept modificationType;

            @Getter
            @Setter
            @Accessors(chain = true)
            public static class Subunit extends BackboneElement {
                private Integer subunit;

                private String sequence;

                private Integer length;

                private Attachment sequenceAttachment;

                @JsonProperty("nTerminalModification")
                @Getter(onMethod_ = @JsonProperty("nTerminalModification"))
                @Setter(onMethod_ = @JsonProperty("nTerminalModification"))
                private CodeableReference nTerminalModification;

                @JsonProperty("cTerminalModification")
                @Getter(onMethod_ = @JsonProperty("cTerminalModification"))
                @Setter(onMethod_ = @JsonProperty("cTerminalModification"))
                private CodeableReference cTerminalModification;
            }
        }
    }
}
