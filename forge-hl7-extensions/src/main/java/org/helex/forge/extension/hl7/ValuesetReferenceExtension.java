package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * A logical reference (e.g. a reference to ValueSet.url) that identifies the value set/version that identifies the set of possible coded values this coding was chosen from or constrained by.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/valueset-reference}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/valueset-reference")
public class ValuesetReferenceExtension extends ExtensionModel {

    /** FHIR {@code valueUri}. */
    private String value;
}
