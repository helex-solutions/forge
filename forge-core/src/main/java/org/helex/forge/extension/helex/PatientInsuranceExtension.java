package org.helex.forge.extension.helex;

import java.time.OffsetDateTime;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.BindingStrength;
import org.helex.forge.validation.ForgeBinding;
import org.helex.forge.validation.TypeForged;

/**
 * Cached health-insurance coverage state for a patient ("Kindlustatus") — HelexEMR complex extension
 * on {@code Patient}.
 *
 * <p>Applied as {@code Patient.extension[patient-insurance]} with two sub-extensions:
 *
 * <ul>
 *   <li>{@code status} (1..1 code) — {@code covered | uncovered | unknown}, backed by
 *       {@code mpi.patient.insurance_status}.
 *   <li>{@code checkedAt} (0..1 dateTime) — when the status was last refreshed, backed by
 *       {@code mpi.patient.insurance_checked_at} and owned by the insurance refresh, never by a
 *       client write.
 * </ul>
 *
 * <p>A cache, not a substitute for {@code Coverage}: the authoritative record of what a patient is
 * insured under is a {@code Coverage} resource in {@code ins}. This is the patient card's summary of
 * it, and the timestamp is what makes the status readable — hence one extension rather than two.
 *
 * <p>Canonical URL: {@code https://helex.org/fhir/StructureDefinition/patient-insurance}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "https://helex.org/fhir/StructureDefinition/patient-insurance")
public class PatientInsuranceExtension extends ExtensionModel {

    private Status status;
    private CheckedAt checkedAt;

    /** {@code extension[status].valueCode} — coverage state. */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Status extends ExtensionModel {
        @ForgeBinding(
                valueSet = "https://tx.helex.org/fhir/ValueSet/mpi/patient-insurance-status",
                strength = BindingStrength.REQUIRED)
        private String value;
    }

    /** {@code extension[checkedAt].valueDateTime} — when the status was last refreshed. */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class CheckedAt extends ExtensionModel {
        private OffsetDateTime value;
    }
}
