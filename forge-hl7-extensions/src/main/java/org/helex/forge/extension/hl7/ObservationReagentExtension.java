package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Reference;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Reference to reagents used to generate this observation. This is intended for this for in-lab transactions between instruments and Laboratory Information Systems (LIS).
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/observation-reagent}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/observation-reagent")
public class ObservationReagentExtension extends ExtensionModel {

    /** FHIR {@code valueReference}. */
    private Reference value;
}
