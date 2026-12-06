package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Reference;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * This observation follows the target observation (e.g. timed tests such as Glucose Tolerance Test).
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/observation-sequelTo}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/observation-sequelTo")
public class ObservationSequelToExtension extends ExtensionModel {

    /** FHIR {@code valueReference}. */
    private Reference value;
}
