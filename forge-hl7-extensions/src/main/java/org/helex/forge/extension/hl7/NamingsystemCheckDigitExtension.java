package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * allow for a check digit and a check digit scheme to be conveyed as part of Naming System. The rules of the ID Type determine if the check digit is part of the ID value or sent separately.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/namingsystem-checkDigit}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/namingsystem-checkDigit")
public class NamingsystemCheckDigitExtension extends ExtensionModel {

    /** FHIR {@code valueString}. */
    private String value;
}
