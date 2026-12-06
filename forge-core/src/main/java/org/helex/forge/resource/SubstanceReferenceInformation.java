package org.helex.forge.resource;

import java.util.List;
import javax.annotation.processing.Generated;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.BackboneElement;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.datatype.Identifier;
import org.helex.forge.datatype.Quantity;
import org.helex.forge.datatype.Range;
import org.helex.forge.datatype.Reference;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

@Getter
@Setter
@Accessors(chain = true)
@Generated("forge-gen")
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/SubstanceReferenceInformation")
public abstract class SubstanceReferenceInformation extends DomainResource {
    private String comment;

    private List<Gene> gene;

    private List<GeneElement> geneElement;

    private List<Target> target;

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Gene extends BackboneElement {
        private CodeableConcept geneSequenceOrigin;

        private CodeableConcept gene;

        private List<Reference> source;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class GeneElement extends BackboneElement {
        private CodeableConcept type;

        private Identifier element;

        private List<Reference> source;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Target extends BackboneElement {
        private Identifier target;

        private CodeableConcept type;

        private CodeableConcept interaction;

        private CodeableConcept organism;

        private CodeableConcept organismType;

        private Quantity amountQuantity;

        private Range amountRange;

        private String amountString;

        private CodeableConcept amountType;

        private List<Reference> source;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/SubstanceReferenceInformation", fhirVersion = "4.0.1")
    @ElementOrder({"comment", "gene", "geneElement", "classification", "target"})
    public static class R4 extends SubstanceReferenceInformation {
        private List<Classification> classification;

        @Override
        public R4 setComment(String comment) {
            super.setComment(comment);
            return this;
        }

        @Override
        public R4 setGene(List<Gene> gene) {
            super.setGene(gene);
            return this;
        }

        @Override
        public R4 setGeneElement(List<GeneElement> geneElement) {
            super.setGeneElement(geneElement);
            return this;
        }

        @Override
        public R4 setTarget(List<Target> target) {
            super.setTarget(target);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Classification extends BackboneElement {
            private CodeableConcept domain;

            private CodeableConcept classification;

            private List<CodeableConcept> subtype;

            private List<Reference> source;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/SubstanceReferenceInformation", fhirVersion = "5.0.0")
    @ElementOrder({"comment", "gene", "geneElement", "target"})
    public static class R5 extends SubstanceReferenceInformation {
        @Override
        public R5 setComment(String comment) {
            super.setComment(comment);
            return this;
        }

        @Override
        public R5 setGene(List<Gene> gene) {
            super.setGene(gene);
            return this;
        }

        @Override
        public R5 setGeneElement(List<GeneElement> geneElement) {
            super.setGeneElement(geneElement);
            return this;
        }

        @Override
        public R5 setTarget(List<Target> target) {
            super.setTarget(target);
            return this;
        }
    }
}
