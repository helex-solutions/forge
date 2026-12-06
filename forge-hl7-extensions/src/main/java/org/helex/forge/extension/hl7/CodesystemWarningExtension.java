package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * An extra warning about the correct use of the value set.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/codesystem-warning}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/codesystem-warning")
public class CodesystemWarningExtension extends ExtensionModel {

    /** FHIR {@code valueMarkdown}. */
    private String value;
}
