package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * A human language representation of the concept (resource/element), as a url that is a reference to a portion of the narrative of a resource ([DomainResource.text](narrative.html) or [Composition.section.text](composition-definitions.html#Composition.section.text)). To provide human language maintained separately from the narrative, use [originalText](StructureDefinition-originalText.html).
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/narrativeLink}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/narrativeLink")
public class NarrativeLinkExtension extends ExtensionModel {

    /** FHIR {@code valueUrl}. */
    private String value;
}
