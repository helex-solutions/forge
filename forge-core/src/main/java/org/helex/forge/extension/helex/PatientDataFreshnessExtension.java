package org.helex.forge.extension.helex;

import java.time.OffsetDateTime;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Patient data freshness — HelexEMR complex extension carrying the audit of when this patient's
 * demographics were last verified by a clinician, plus who verified them.
 *
 * <p>Applied as {@code Patient.extension[patient-data-freshness]} with two sub-extensions:
 *
 * <ul>
 *   <li>{@code verifiedAt} (1..1 dateTime) — when the verification last happened, backed by
 *       {@code mpi.patient.data_verified_at}.
 *   <li>{@code verifiedBy} (1..1 string) — Keycloak {@code sub} of the verifying user, backed by
 *       {@code mpi.patient.data_verified_by}.
 * </ul>
 *
 * <p>Per MPI.00 § "Field mapping — Patient" line 614: NOT emitted on FHIR output for {@code
 * unknown} / {@code anonymous} patient types — those records are exempt from freshness
 * expectations. The mapper enforces the exemption; this model imposes no type-aware constraint.
 *
 * <p>Canonical URL: {@code https://helex.org/fhir/StructureDefinition/patient-data-freshness}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "https://helex.org/fhir/StructureDefinition/patient-data-freshness")
public class PatientDataFreshnessExtension extends ExtensionModel {

    private VerifiedAt verifiedAt;
    private VerifiedBy verifiedBy;

    /** {@code extension[verifiedAt].valueDateTime} — when the patient's demographics were last verified. */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class VerifiedAt extends ExtensionModel {
        /** FHIR {@code valueDateTime}. */
        private OffsetDateTime value;
    }

    /** {@code extension[verifiedBy].valueString} — Keycloak {@code sub} of the verifying user. */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class VerifiedBy extends ExtensionModel {
        /** FHIR {@code valueString} — non-blank when set. */
        private String value;
    }
}
