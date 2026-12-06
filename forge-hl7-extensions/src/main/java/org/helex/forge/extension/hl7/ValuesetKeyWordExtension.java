package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Word or words used in an information retrieval system to indicate the content of the value set.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/valueset-keyWord}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/valueset-keyWord")
public class ValuesetKeyWordExtension extends ExtensionModel {

    /** FHIR {@code valueString}. */
    private String value;
}
