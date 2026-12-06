package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * A larger/more generic set of requirements that this set of requirements helps to refine and enable.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/requirements-parent}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/requirements-parent")
public class RequirementsParentExtension extends ExtensionModel {

    /** FHIR {@code valueCanonical}. */
    private String value;
}
