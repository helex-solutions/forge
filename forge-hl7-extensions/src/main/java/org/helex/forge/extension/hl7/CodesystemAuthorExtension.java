package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * User or Org actually involved in creating the value set content.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/codesystem-author}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/codesystem-author")
public class CodesystemAuthorExtension extends ExtensionModel {

    /** FHIR {@code valueString}. */
    private String value;
}
