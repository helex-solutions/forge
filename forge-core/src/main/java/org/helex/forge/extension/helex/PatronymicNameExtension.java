package org.helex.forge.extension.helex;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Patronymic name — the given-name-style middle component used in UZ / RU / BY / UA / KZ
 * naming cultures (e.g. "Ivanovna" in "Jane Ivanovna Smith"). Part of the
 * {@code family-given-patronymic} tenant name-order in MPI.10 country profiles.
 *
 * <p>Applied to FHIR {@code HumanName} as
 * {@code HumanName.extension[human-name-patronymic].valueString}. Distinct from:
 *
 * <ul>
 *   <li>{@link MotherGivenNameExtension} — mother's given name, used for IL / Orthodox Jewish
 *       "X ben/bat Y" identification.
 *   <li>{@code hl7.PatientMothersMaidenNameExtension} — mother's maiden (family) name.
 *   <li>{@code HumanName.given[*]} — ordinary given names, which a patronymic is NOT.
 * </ul>
 *
 * <p>The HelexEMR tenant property {@code mpi.patient-name.patronymic-mode} (hidden | optional |
 * required) governs whether this extension is collected / displayed per MPI.00 §invariant #6.
 *
 * <p>Canonical URL: {@code https://helex.org/fhir/StructureDefinition/human-name-patronymic}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "https://helex.org/fhir/StructureDefinition/human-name-patronymic")
public class PatronymicNameExtension extends ExtensionModel {

    /** FHIR {@code valueString} — the patronymic form (non-blank when set). */
    private String value;
}
