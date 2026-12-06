package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Reference;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Specifies a parameters (contained) resource that identifies the options for the CQL-to-ELM translator associated with the CQL content.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/cqf-cqlOptions}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/cqf-cqlOptions")
public class CqfCqlOptionsExtension extends ExtensionModel {

    /** FHIR {@code valueReference}. */
    private Reference value;
}
