package org.helex.forge.datatype;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.validation.TypeForged;

/**
 * FHIR CodeableReference — a choice between a concept (CodeableConcept) and a reference to a
 * resource. Introduced in FHIR R5.
 *
 * <p>See https://hl7.org/fhir/datatypes.html#CodeableReference.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/CodeableReference")
public class CodeableReference extends Element {

    private CodeableConcept concept;
    private Reference reference;

    public CodeableReference() {}

    public CodeableReference(CodeableConcept concept) {
        this.concept = concept;
    }

    public CodeableReference(Reference reference) {
        this.reference = reference;
    }

    public static CodeableReference of(CodeableConcept concept) {
        return new CodeableReference(concept);
    }

    public static CodeableReference of(Reference reference) {
        return new CodeableReference(reference);
    }
}
