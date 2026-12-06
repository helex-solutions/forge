package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Reference;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Additional details about the clinical management provided for this Reaction Event.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/openEHR-careplan}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/openEHR-careplan")
public class OpenEHRCareplanExtension extends ExtensionModel {

    /** FHIR {@code valueReference}. */
    private Reference value;
}
