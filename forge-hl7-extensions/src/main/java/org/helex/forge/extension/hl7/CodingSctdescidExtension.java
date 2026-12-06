package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * The SNOMED CT Description ID for the display.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/coding-sctdescid}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/coding-sctdescid")
public class CodingSctdescidExtension extends ExtensionModel {

    /** FHIR {@code valueId}. */
    private String value;
}
