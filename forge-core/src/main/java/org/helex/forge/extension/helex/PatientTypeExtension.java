package org.helex.forge.extension.helex;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.BindingStrength;
import org.helex.forge.validation.ForgeBinding;
import org.helex.forge.validation.TypeForged;

/**
 * Patient type — HelexEMR classification of a patient record: one of
 * {@code resident | foreigner | unknown | anonymous | animal}. Maps 1:1 to {@code mpi.patient.type},
 * the load-bearing source of truth at the database layer (MPI.00 invariant #1), and drives the
 * MPI-side conditionals: mandatory identifiers, applicable freshness rules, allowed identifiers per
 * MPI.02.x.
 *
 * <p>Applied as {@code Patient.extension[patient-type].valueCode}.
 *
 * <p>This was modelled as a complex extension carrying a {@code residenceCountry} sub-extension. It
 * is not one on the wire: mpi's {@code patient-type-sd.fsh} declares {@code value[x] only code},
 * MPI.00's field-mapping table lists {@code type} and {@code residenceCountry} as separate rows, and
 * residence country ships as its own {@link PatientResidencyExtension}. The model now matches what is
 * deployed.
 *
 * <p>Canonical URL: {@code https://helex.org/fhir/StructureDefinition/patient-type}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "https://helex.org/fhir/StructureDefinition/patient-type")
public class PatientTypeExtension extends ExtensionModel {

    @ForgeBinding(valueSet = "https://tx.helex.org/fhir/ValueSet/mpi/patient-type", strength = BindingStrength.REQUIRED)
    private String value;
}
