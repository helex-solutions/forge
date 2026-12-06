package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * A reference to where the rule is defined (based on the authoritative URLs in the applicable conformance resources).
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/operationoutcome-authority}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/operationoutcome-authority")
public class OperationoutcomeAuthorityExtension extends ExtensionModel {

    /** FHIR {@code valueUri}. */
    private String value;
}
