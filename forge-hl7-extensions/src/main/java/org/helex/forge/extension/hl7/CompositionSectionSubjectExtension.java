package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Specifies that the section has a different subject than the Composition, or its container section.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/composition-section-subject}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/composition-section-subject")
public class CompositionSectionSubjectExtension extends ExtensionModel {

    /** FHIR {@code valueString}. */
    private String value;
}
