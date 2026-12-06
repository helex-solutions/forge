package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Specifies the label for the class constructed in the model info for the profile (i.e. an alternative, user-friendly name that can be used as the identifier for the class in CQL expressions).
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/cqf-modelInfo-label}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/cqf-modelInfo-label")
public class CqfModelInfoLabelExtension extends ExtensionModel {

    /** FHIR {@code valueString}. */
    private String value;
}
