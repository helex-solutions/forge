package org.helex.forge.extension.hl7;

import java.time.OffsetDateTime;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Reference;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Allows capturing the individual(s) who attest to the accuracy of the information within the QuestionnaireResponse.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/questionnaireresponse-attester}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/questionnaireresponse-attester")
public class QuestionnaireresponseAttesterExtension extends ExtensionModel {

    /** {@code extension[mode]} (1..1) — value[x] = {@code code}. */
    private Mode mode;
    /** {@code extension[time]} (0..1) — value[x] = {@code dateTime}. */
    private Time time;
    /** {@code extension[party]} (0..1) — value[x] = {@code Reference}. */
    private Party party;

    /** {@code extension[mode].value[x]} ({@code code}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Mode extends ExtensionModel {
        private String value;
    }

    /** {@code extension[time].value[x]} ({@code dateTime}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Time extends ExtensionModel {
        private OffsetDateTime value;
    }

    /** {@code extension[party].value[x]} ({@code Reference}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Party extends ExtensionModel {
        private Reference value;
    }
}
