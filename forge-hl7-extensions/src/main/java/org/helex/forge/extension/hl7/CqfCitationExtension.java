package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * A bibliographic citation for the resource. This text SHOULD be formatted according to an accepted citation format.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/cqf-citation}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/cqf-citation")
public class CqfCitationExtension extends ExtensionModel {

    /** FHIR {@code valueString}. */
    private String value;
}
