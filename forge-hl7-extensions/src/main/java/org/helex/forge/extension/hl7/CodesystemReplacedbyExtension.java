package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Coding;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * A code that replaces this - use this code instead. This extension has been retired as it is unusable with it's current context and because identification of replacement codes should be captured using concept properties.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/codesystem-replacedby}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/codesystem-replacedby")
public class CodesystemReplacedbyExtension extends ExtensionModel {

    /** FHIR {@code valueCoding}. */
    private Coding value;
}
