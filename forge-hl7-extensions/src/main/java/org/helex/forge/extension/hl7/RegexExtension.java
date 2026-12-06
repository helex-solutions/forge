package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * A regular expression that defines the syntax for the data element to be considered valid.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/regex}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/regex")
public class RegexExtension extends ExtensionModel {

    /** FHIR {@code valueString}. */
    private String value;
}
