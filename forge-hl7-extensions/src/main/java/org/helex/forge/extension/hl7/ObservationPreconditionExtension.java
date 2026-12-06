package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Reference;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Other preceding or concurrent observations that must be known to understand the context and significance of the observation. For example, an fiO2 measure taken alongside of a SpO2 measurement. See the FHIR specification [Observation notes](http://hl7.org/fhir/observation.html#notes) section for additional guidance.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/observation-precondition}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/observation-precondition")
public class ObservationPreconditionExtension extends ExtensionModel {

    /** FHIR {@code valueReference}. */
    private Reference value;
}
