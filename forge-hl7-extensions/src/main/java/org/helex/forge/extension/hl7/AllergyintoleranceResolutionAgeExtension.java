package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Age;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * The estimated patient age at which the allergy or intolerance resolved. Should be specified only if the status is resolved. This extension is deprecated and replaced by allergyintolerance-abatement.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/allergyintolerance-resolutionAge}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/allergyintolerance-resolutionAge")
public class AllergyintoleranceResolutionAgeExtension extends ExtensionModel {

    /** FHIR {@code valueAge}. */
    private Age value;
}
