package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * A V3 compliant, RFC 3966 conformant URI version of the telephone or fax number.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/iso21090-TEL-address}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/iso21090-TEL-address")
public class Iso21090TELAddressExtension extends ExtensionModel {

    /** FHIR {@code valueUrl}. */
    private String value;
}
