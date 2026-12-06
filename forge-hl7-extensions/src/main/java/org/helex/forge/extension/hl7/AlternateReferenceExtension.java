package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Reference;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Used when the target of the reference has a type that is not allowed by the definition of the element. In general, this should only arise when wrangling between versions using cross-version extensions.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/alternate-reference}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/alternate-reference")
public class AlternateReferenceExtension extends ExtensionModel {

    /** FHIR {@code valueReference}. */
    private Reference value;
}
