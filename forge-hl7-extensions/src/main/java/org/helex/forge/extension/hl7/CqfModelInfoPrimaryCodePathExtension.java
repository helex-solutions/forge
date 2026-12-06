package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Specifies the primary code path for the class constructed in the model info for the profile (i.e. the path to the code-valued element on the resource that should be used as the default terminology filter when no terminology target is specified in a CQL retrieve).
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/cqf-modelInfo-primaryCodePath}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/cqf-modelInfo-primaryCodePath")
public class CqfModelInfoPrimaryCodePathExtension extends ExtensionModel {

    /** FHIR {@code valueString}. */
    private String value;
}
