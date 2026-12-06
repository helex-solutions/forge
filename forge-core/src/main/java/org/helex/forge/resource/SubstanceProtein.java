package org.helex.forge.resource;

import com.fasterxml.jackson.annotation.JsonProperty;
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
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/SubstanceProtein")
public abstract class SubstanceProtein extends DomainResource {
    private CodeableConcept sequenceType;

    private Integer numberOfSubunits;

    private List<String> disulfideLinkage;

    private List<Subunit> subunit;

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Subunit extends BackboneElement {
        private Integer subunit;

        private String sequence;

        private Integer length;

        private Attachment sequenceAttachment;

        @JsonProperty("nTerminalModificationId")
        @Getter(onMethod_ = @JsonProperty("nTerminalModificationId"))
        @Setter(onMethod_ = @JsonProperty("nTerminalModificationId"))
        private Identifier nTerminalModificationId;

        @JsonProperty("nTerminalModification")
        @Getter(onMethod_ = @JsonProperty("nTerminalModification"))
        @Setter(onMethod_ = @JsonProperty("nTerminalModification"))
        private String nTerminalModification;

        @JsonProperty("cTerminalModificationId")
        @Getter(onMethod_ = @JsonProperty("cTerminalModificationId"))
        @Setter(onMethod_ = @JsonProperty("cTerminalModificationId"))
        private Identifier cTerminalModificationId;

        @JsonProperty("cTerminalModification")
        @Getter(onMethod_ = @JsonProperty("cTerminalModification"))
        @Setter(onMethod_ = @JsonProperty("cTerminalModification"))
        private String cTerminalModification;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/SubstanceProtein", fhirVersion = "4.0.1")
    @ElementOrder({"sequenceType", "numberOfSubunits", "disulfideLinkage", "subunit"})
    public static class R4 extends SubstanceProtein {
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
        public R4 setDisulfideLinkage(List<String> disulfideLinkage) {
            super.setDisulfideLinkage(disulfideLinkage);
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
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/SubstanceProtein", fhirVersion = "5.0.0")
    @ElementOrder({"sequenceType", "numberOfSubunits", "disulfideLinkage", "subunit"})
    public static class R5 extends SubstanceProtein {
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
        public R5 setDisulfideLinkage(List<String> disulfideLinkage) {
            super.setDisulfideLinkage(disulfideLinkage);
            return this;
        }

        @Override
        public R5 setSubunit(List<Subunit> subunit) {
            super.setSubunit(subunit);
            return this;
        }
    }
}
