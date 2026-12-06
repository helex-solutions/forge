package org.helex.forge.extension.helex;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Mother's given name — used by IL / Orthodox Jewish identification ("X ben/bat Y") and by
 * jurisdictions that rely on mother's name as a tie-breaker on shared-name identifiers.
 * MPI.00 §invariant #15 makes the value immutable once populated except under the admin
 * {@code mpi.patient.update-identifiers} privilege.
 *
 * <p>Applied to {@code Patient} as
 * {@code Patient.extension[patient-mother-given-name].valueString}.
 *
 * <p>Canonical URL:
 * {@code https://helex.org/fhir/StructureDefinition/patient-mother-given-name}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "https://helex.org/fhir/StructureDefinition/patient-mother-given-name")
public class MotherGivenNameExtension extends ExtensionModel {

    /** FHIR {@code valueString} — non-blank when set. */
    private String value;
}
