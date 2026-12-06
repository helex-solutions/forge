package org.helex.forge.resource;

import java.util.List;
import javax.annotation.processing.Generated;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Attachment;
import org.helex.forge.datatype.BackboneElement;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.datatype.Identifier;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

@Getter
@Setter
@Accessors(chain = true)
@Generated("forge-gen")
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/SubstanceNucleicAcid")
public abstract class SubstanceNucleicAcid extends DomainResource {
    private CodeableConcept sequenceType;

    private Integer numberOfSubunits;

    private String areaOfHybridisation;

    private CodeableConcept oligoNucleotideType;

    private List<Subunit> subunit;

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

            private Identifier identifier;

            private String name;

            private String residueSite;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Sugar extends BackboneElement {
            private Identifier identifier;

            private String name;

            private String residueSite;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/SubstanceNucleicAcid", fhirVersion = "4.0.1")
    @ElementOrder({"sequenceType", "numberOfSubunits", "areaOfHybridisation", "oligoNucleotideType", "subunit"})
    public static class R4 extends SubstanceNucleicAcid {
        @Override
        public R4 setSequenceType(CodeableConcept sequenceType) {
            super.setSequenceType(sequenceType);
            return this;
        }

        @Override
        public R4 setNumberOfSubunits(Integer numberOfSubunits) {
            super.setNumberOfSubunits(numberOfSubunits);
            return this;
        }

        @Override
        public R4 setAreaOfHybridisation(String areaOfHybridisation) {
            super.setAreaOfHybridisation(areaOfHybridisation);
            return this;
        }

        @Override
        public R4 setOligoNucleotideType(CodeableConcept oligoNucleotideType) {
            super.setOligoNucleotideType(oligoNucleotideType);
            return this;
        }

        @Override
        public R4 setSubunit(List<Subunit> subunit) {
            super.setSubunit(subunit);
            return this;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/SubstanceNucleicAcid", fhirVersion = "5.0.0")
    @ElementOrder({"sequenceType", "numberOfSubunits", "areaOfHybridisation", "oligoNucleotideType", "subunit"})
    public static class R5 extends SubstanceNucleicAcid {
        @Override
        public R5 setSequenceType(CodeableConcept sequenceType) {
            super.setSequenceType(sequenceType);
            return this;
        }

        @Override
        public R5 setNumberOfSubunits(Integer numberOfSubunits) {
            super.setNumberOfSubunits(numberOfSubunits);
            return this;
        }

        @Override
        public R5 setAreaOfHybridisation(String areaOfHybridisation) {
            super.setAreaOfHybridisation(areaOfHybridisation);
            return this;
        }

        @Override
        public R5 setOligoNucleotideType(CodeableConcept oligoNucleotideType) {
            super.setOligoNucleotideType(oligoNucleotideType);
            return this;
        }

        @Override
        public R5 setSubunit(List<Subunit> subunit) {
            super.setSubunit(subunit);
            return this;
        }
    }
}
