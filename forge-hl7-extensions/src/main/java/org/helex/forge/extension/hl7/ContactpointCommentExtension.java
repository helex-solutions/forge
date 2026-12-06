package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * A comment associated with the ContactPoint such as usage notes or pronunciation.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/contactpoint-comment}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/contactpoint-comment")
public class ContactpointCommentExtension extends ExtensionModel {

    /** FHIR {@code valueString}. */
    private String value;
}
