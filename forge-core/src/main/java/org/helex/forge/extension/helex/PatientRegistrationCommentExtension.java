package org.helex.forge.extension.helex;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Free-text comment captured on the registration card ("Kommentaar"), backed by
 * {@code mpi.patient.comment}.
 *
 * <p>Deliberately not named {@code patient-comment}: {@link PatientNoteExtension} already carries the
 * repeating, categorised {@code mpi.patient_note} rows, and this is a different thing — one scalar
 * string written when the record was registered.
 *
 * <p>Canonical URL: {@code https://helex.org/fhir/StructureDefinition/patient-registration-comment}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "https://helex.org/fhir/StructureDefinition/patient-registration-comment")
public class PatientRegistrationCommentExtension extends ExtensionModel {

    /** FHIR {@code valueString}. */
    private String value;
}
