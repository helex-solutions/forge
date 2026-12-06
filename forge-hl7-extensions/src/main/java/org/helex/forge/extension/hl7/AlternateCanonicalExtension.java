package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Used with inter-version extensions where the element being referenced by inter-version extension is of type 'canonical' and includes a reference to a resource whose canonical URL is different in the referencing version than it is in the FHIR version where the element was defined. E.g. if an R5 implementation were using inter-version extensions to support an element that referenced Bar, when in R7, the url would have been .../Foo. In this situation, the canonical element would have no value and
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/alternate-canonical}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/alternate-canonical")
public class AlternateCanonicalExtension extends ExtensionModel {

    /** FHIR {@code valueUrl}. */
    private String value;
}
