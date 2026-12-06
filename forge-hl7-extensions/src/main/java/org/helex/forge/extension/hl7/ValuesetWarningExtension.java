package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * A warning about how to interpret and/or correctly use the value set. This is intended for anyone engaging with the value set definition or its expansion. For example, a warning advising of licensing requirements for code systems the value set relies upon.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/valueset-warning}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/valueset-warning")
public class ValuesetWarningExtension extends ExtensionModel {

    /** FHIR {@code valueMarkdown}. */
    private String value;
}
