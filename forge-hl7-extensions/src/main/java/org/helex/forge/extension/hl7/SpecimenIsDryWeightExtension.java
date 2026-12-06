package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * If the recorded quantity of the specimen is reported as a weight, if it is a dry weight.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/specimen-isDryWeight}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/specimen-isDryWeight")
public class SpecimenIsDryWeightExtension extends ExtensionModel {

    /** FHIR {@code valueBoolean}. */
    private Boolean value;
}
