package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Reference;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * This observation replaces a previous observation (i.e. a revised value).
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/observation-replaces}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/observation-replaces")
public class ObservationReplacesExtension extends ExtensionModel {

    /** FHIR {@code valueReference}. */
    private Reference value;
}
