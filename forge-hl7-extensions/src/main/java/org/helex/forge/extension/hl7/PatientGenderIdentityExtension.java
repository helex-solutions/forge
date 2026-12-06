package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * The gender the patient identifies with. The Patient's gender identity is used as guidance (e.g. for staff) about how to interact with the patient.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/patient-genderIdentity}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/patient-genderIdentity")
public class PatientGenderIdentityExtension extends ExtensionModel {

    /** FHIR {@code valueCodeableConcept}. */
    private CodeableConcept value;
}
