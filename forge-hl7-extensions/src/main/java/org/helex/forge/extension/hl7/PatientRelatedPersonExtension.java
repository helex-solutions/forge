package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Reference;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * In some cases a Patient.contact will also be populated as a RelatedPerson resource. This linkage permits the linkage between the 2 resources to be able to accurately indicate a representation of the same individual, and updating details between could be appropriate.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/patient-relatedPerson}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/patient-relatedPerson")
public class PatientRelatedPersonExtension extends ExtensionModel {

    /** FHIR {@code valueReference}. */
    private Reference value;
}
