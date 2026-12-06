package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Reference;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Link to an actual medication administration record with the full details of the administration, if a link is known.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/openEHR-administration}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/openEHR-administration")
public class OpenEHRAdministrationExtension extends ExtensionModel {

    /** FHIR {@code valueReference}. */
    private Reference value;
}
