package org.helex.forge.resource;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import javax.annotation.processing.Generated;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.BackboneElement;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.datatype.Identifier;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

@Getter
@Setter
@Accessors(chain = true)
@Generated("forge-gen")
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/SubstanceSourceMaterial")
public abstract class SubstanceSourceMaterial extends DomainResource {
    private CodeableConcept sourceMaterialClass;

    private CodeableConcept sourceMaterialType;

    private CodeableConcept sourceMaterialState;

    private Identifier organismId;

    private String organismName;

    private List<Identifier> parentSubstanceId;

    private List<String> parentSubstanceName;

    private List<CodeableConcept> countryOfOrigin;

    private List<String> geographicalLocation;

    private CodeableConcept developmentStage;

    private List<FractionDescription> fractionDescription;

    private Organism organism;

    private List<PartDescription> partDescription;

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class FractionDescription extends BackboneElement {
        private String fraction;

        private CodeableConcept materialType;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Organism extends BackboneElement {
        private CodeableConcept family;

        private CodeableConcept genus;

        private CodeableConcept species;

        private CodeableConcept intraspecificType;

        private String intraspecificDescription;

        private List<Author> author;

        private Hybrid hybrid;

        private OrganismGeneral organismGeneral;

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Author extends BackboneElement {
            private CodeableConcept authorType;

            private String authorDescription;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Hybrid extends BackboneElement {
            private String maternalOrganismId;

            private String maternalOrganismName;

            private String paternalOrganismId;

            private String paternalOrganismName;

            private CodeableConcept hybridType;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class OrganismGeneral extends BackboneElement {
            private CodeableConcept kingdom;

            private CodeableConcept phylum;

            @JsonProperty("class")
            private CodeableConcept class_;

            private CodeableConcept order;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class PartDescription extends BackboneElement {
        private CodeableConcept part;

        private CodeableConcept partLocation;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/SubstanceSourceMaterial", fhirVersion = "4.0.1")
    @ElementOrder({
        "sourceMaterialClass",
        "sourceMaterialType",
        "sourceMaterialState",
        "organismId",
        "organismName",
        "parentSubstanceId",
        "parentSubstanceName",
        "countryOfOrigin",
        "geographicalLocation",
        "developmentStage",
        "fractionDescription",
        "organism",
        "partDescription"
    })
    public static class R4 extends SubstanceSourceMaterial {
        @Override
        public R4 setSourceMaterialClass(CodeableConcept sourceMaterialClass) {
            super.setSourceMaterialClass(sourceMaterialClass);
            return this;
        }

        @Override
        public R4 setSourceMaterialType(CodeableConcept sourceMaterialType) {
            super.setSourceMaterialType(sourceMaterialType);
            return this;
        }

        @Override
        public R4 setSourceMaterialState(CodeableConcept sourceMaterialState) {
            super.setSourceMaterialState(sourceMaterialState);
            return this;
        }

        @Override
        public R4 setOrganismId(Identifier organismId) {
            super.setOrganismId(organismId);
            return this;
        }

        @Override
        public R4 setOrganismName(String organismName) {
            super.setOrganismName(organismName);
            return this;
        }

        @Override
        public R4 setParentSubstanceId(List<Identifier> parentSubstanceId) {
            super.setParentSubstanceId(parentSubstanceId);
            return this;
        }

        @Override
        public R4 setParentSubstanceName(List<String> parentSubstanceName) {
            super.setParentSubstanceName(parentSubstanceName);
            return this;
        }

        @Override
        public R4 setCountryOfOrigin(List<CodeableConcept> countryOfOrigin) {
            super.setCountryOfOrigin(countryOfOrigin);
            return this;
        }

        @Override
        public R4 setGeographicalLocation(List<String> geographicalLocation) {
            super.setGeographicalLocation(geographicalLocation);
            return this;
        }

        @Override
        public R4 setDevelopmentStage(CodeableConcept developmentStage) {
            super.setDevelopmentStage(developmentStage);
            return this;
        }

        @Override
        public R4 setFractionDescription(List<FractionDescription> fractionDescription) {
            super.setFractionDescription(fractionDescription);
            return this;
        }

        @Override
        public R4 setOrganism(Organism organism) {
            super.setOrganism(organism);
            return this;
        }

        @Override
        public R4 setPartDescription(List<PartDescription> partDescription) {
            super.setPartDescription(partDescription);
            return this;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/SubstanceSourceMaterial", fhirVersion = "5.0.0")
    @ElementOrder({
        "sourceMaterialClass",
        "sourceMaterialType",
        "sourceMaterialState",
        "organismId",
        "organismName",
        "parentSubstanceId",
        "parentSubstanceName",
        "countryOfOrigin",
        "geographicalLocation",
        "developmentStage",
        "fractionDescription",
        "organism",
        "partDescription"
    })
    public static class R5 extends SubstanceSourceMaterial {
        @Override
        public R5 setSourceMaterialClass(CodeableConcept sourceMaterialClass) {
            super.setSourceMaterialClass(sourceMaterialClass);
            return this;
        }

        @Override
        public R5 setSourceMaterialType(CodeableConcept sourceMaterialType) {
            super.setSourceMaterialType(sourceMaterialType);
            return this;
        }

        @Override
        public R5 setSourceMaterialState(CodeableConcept sourceMaterialState) {
            super.setSourceMaterialState(sourceMaterialState);
            return this;
        }

        @Override
        public R5 setOrganismId(Identifier organismId) {
            super.setOrganismId(organismId);
            return this;
        }

        @Override
        public R5 setOrganismName(String organismName) {
            super.setOrganismName(organismName);
            return this;
        }

        @Override
        public R5 setParentSubstanceId(List<Identifier> parentSubstanceId) {
            super.setParentSubstanceId(parentSubstanceId);
            return this;
        }

        @Override
        public R5 setParentSubstanceName(List<String> parentSubstanceName) {
            super.setParentSubstanceName(parentSubstanceName);
            return this;
        }

        @Override
        public R5 setCountryOfOrigin(List<CodeableConcept> countryOfOrigin) {
            super.setCountryOfOrigin(countryOfOrigin);
            return this;
        }

        @Override
        public R5 setGeographicalLocation(List<String> geographicalLocation) {
            super.setGeographicalLocation(geographicalLocation);
            return this;
        }

        @Override
        public R5 setDevelopmentStage(CodeableConcept developmentStage) {
            super.setDevelopmentStage(developmentStage);
            return this;
        }

        @Override
        public R5 setFractionDescription(List<FractionDescription> fractionDescription) {
            super.setFractionDescription(fractionDescription);
            return this;
        }

        @Override
        public R5 setOrganism(Organism organism) {
            super.setOrganism(organism);
            return this;
        }

        @Override
        public R5 setPartDescription(List<PartDescription> partDescription) {
            super.setPartDescription(partDescription);
            return this;
        }
    }
}
