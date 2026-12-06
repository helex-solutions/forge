package org.helex.forge.extension.helex;

import java.time.OffsetDateTime;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Patient note — HelexEMR repeating complex extension projecting one {@code mpi.patient_note} row
 * onto a Patient resource. Each repetition (one instance of this class) carries up to five
 * sub-extensions:
 *
 * <ul>
 *   <li>{@code noteType} (1..1 code) — note classification, one of {@code general | alert}.
 *       {@code consent}-type notes are filtered server-side and never reach the FHIR output.
 *   <li>{@code text} (1..1 string) — note body, free-form.
 *   <li>{@code authorId} (1..1 string) — Keycloak {@code sub} of the author.
 *   <li>{@code severity} (0..1 code) — alert severity ({@code info | warning | critical}),
 *       populated only on {@code alert} notes.
 *   <li>{@code expiresAt} (0..1 dateTime) — optional auto-expiry timestamp.
 * </ul>
 *
 * <p>Per MPI.00 § "Field mapping — Patient" line 616: only {@code note_type IN ('general',
 * 'alert')} rows surface here; {@code consent}-type notes are restricted to
 * {@code mpi.patient.note.read-consent}.
 *
 * <p>Canonical URL: {@code https://helex.org/fhir/StructureDefinition/patient-note}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "https://helex.org/fhir/StructureDefinition/patient-note")
public class PatientNoteExtension extends ExtensionModel {

    private NoteType noteType;
    private Text text;
    private AuthorId authorId;
    private Severity severity;
    private ExpiresAt expiresAt;

    /** {@code extension[noteType].valueCode} — note classification (general | alert). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class NoteType extends ExtensionModel {
        /** FHIR {@code valueCode}. */
        private String value;
    }

    /** {@code extension[text].valueString} — note body, free-form. */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Text extends ExtensionModel {
        /** FHIR {@code valueString}. */
        private String value;
    }

    /** {@code extension[authorId].valueString} — Keycloak {@code sub} of the author. */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class AuthorId extends ExtensionModel {
        /** FHIR {@code valueString}. */
        private String value;
    }

    /**
     * {@code extension[severity].valueCode} — alert severity ({@code info | warning | critical}),
     * populated only on {@code alert} notes.
     */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Severity extends ExtensionModel {
        /** FHIR {@code valueCode}. */
        private String value;
    }

    /** {@code extension[expiresAt].valueDateTime} — optional auto-expiry timestamp. */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class ExpiresAt extends ExtensionModel {
        /** FHIR {@code valueDateTime}. */
        private OffsetDateTime value;
    }
}
