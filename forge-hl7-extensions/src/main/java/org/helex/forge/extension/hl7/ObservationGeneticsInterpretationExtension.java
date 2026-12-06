package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Reference;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Clinical Interpretations for variant. It's a reference to an Observation resource.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/observation-geneticsInterpretation}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/observation-geneticsInterpretation")
public class ObservationGeneticsInterpretationExtension extends ExtensionModel {

    /** FHIR {@code valueReference}. */
    private Reference value;
}
