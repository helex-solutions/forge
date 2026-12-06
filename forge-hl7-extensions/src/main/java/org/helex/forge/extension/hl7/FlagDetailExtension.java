package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Reference;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Points to the Observation, AllergyIntolerance or other record that provides additional supporting information about this flag. Note that This extension will be replaced by Flag.supportingInfo in the FHIR R6 release.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/flag-detail}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/flag-detail")
public class FlagDetailExtension extends ExtensionModel {

    /** FHIR {@code valueReference}. */
    private Reference value;
}
