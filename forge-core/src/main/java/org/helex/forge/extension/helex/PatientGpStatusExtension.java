package org.helex.forge.extension.helex;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.BindingStrength;
import org.helex.forge.validation.ForgeBinding;
import org.helex.forge.validation.TypeForged;

/**
 * GP-assignment status cache on a Patient — one of {@code enrolled-to-practice |
 * pending-gp-approval | informal-gp | unconfirmed}, or absent when the {@code gp} module is not
 * installed or the patient has no active enrolment.
 *
 * <p>This is a <em>cache</em>. GP.02 owns the enrolment itself and publishes it as
 * {@code gp-enrolment-assignment-status}; mpi's copy is maintained solely from
 * {@code gp.patient-enrolment.*} events and is server-owned on every write path. The name says
 * "status" rather than "assignment" so it does not read as a second claim on the same fact.
 *
 * <p>Canonical URL: {@code https://helex.org/fhir/StructureDefinition/patient-gp-status}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "https://helex.org/fhir/StructureDefinition/patient-gp-status")
public class PatientGpStatusExtension extends ExtensionModel {

    @ForgeBinding(
            valueSet = "https://tx.helex.org/fhir/ValueSet/mpi/gp-assignment-status",
            strength = BindingStrength.REQUIRED)
    private String value;
}
