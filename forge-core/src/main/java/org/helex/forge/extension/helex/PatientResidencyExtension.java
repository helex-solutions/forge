package org.helex.forge.extension.helex;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.BindingStrength;
import org.helex.forge.validation.ForgeBinding;
import org.helex.forge.validation.TypeForged;

/**
 * Patient country of residence — ISO 3166-1 alpha-2 code, distinct from the postal
 * {@code Patient.address.country}. Maps 1:1 to {@code mpi.patient.residence_country} and drives the
 * resident / foreigner discrimination (MPI.00 invariants #7 and #8) plus registry routing.
 *
 * <p>Applied as {@code Patient.extension[patient-residency].valueCode}. It is a sibling of
 * {@link PatientTypeExtension}, not a sub-extension of it: MPI.00's field-mapping table lists
 * {@code type} and {@code residenceCountry} as separate rows, mpi's {@code patient-residency-sd.fsh}
 * declares its own StructureDefinition, and that is the shape already on the wire.
 *
 * <p>Canonical URL: {@code https://helex.org/fhir/StructureDefinition/patient-residency}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "https://helex.org/fhir/StructureDefinition/patient-residency")
public class PatientResidencyExtension extends ExtensionModel {

    @ForgeBinding(valueSet = "http://hl7.org/fhir/ValueSet/iso3166-1-2", strength = BindingStrength.REQUIRED)
    private String value;
}
