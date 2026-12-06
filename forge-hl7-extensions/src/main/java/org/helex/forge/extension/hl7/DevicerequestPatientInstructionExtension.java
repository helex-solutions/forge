package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Simple concise instructions to be read by the patient. For example “twice a day” rather than “BID.”.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/devicerequest-patientInstruction}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/devicerequest-patientInstruction")
public class DevicerequestPatientInstructionExtension extends ExtensionModel {

    /** {@code extension[lang]} (1..1) — value[x] = {@code code}. */
    private Lang lang;
    /** {@code extension[content]} (1..1) — value[x] = {@code string}. */
    private Content content;

    /** {@code extension[lang].value[x]} ({@code code}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Lang extends ExtensionModel {
        private String value;
    }

    /** {@code extension[content].value[x]} ({@code string}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Content extends ExtensionModel {
        private String value;
    }
}
