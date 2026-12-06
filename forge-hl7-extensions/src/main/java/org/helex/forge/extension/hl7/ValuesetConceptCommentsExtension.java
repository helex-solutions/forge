package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * A comment that explains how this code is used in this context (where the value set is expected to be used).
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/valueset-concept-comments}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/valueset-concept-comments")
public class ValuesetConceptCommentsExtension extends ExtensionModel {

    /** FHIR {@code valueString}. */
    private String value;
}
