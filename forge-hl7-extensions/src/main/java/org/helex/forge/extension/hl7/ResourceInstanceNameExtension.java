package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * A natural language name for non-conformance and non-terminology resource instances that is represented in the resource for publication use.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/resource-instance-name}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/resource-instance-name")
public class ResourceInstanceNameExtension extends ExtensionModel {

    /** FHIR {@code valueString}. */
    private String value;
}
