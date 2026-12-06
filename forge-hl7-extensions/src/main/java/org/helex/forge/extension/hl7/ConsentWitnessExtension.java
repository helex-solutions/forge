package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Reference;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Any witness to the consent.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/consent-Witness}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/consent-Witness")
public class ConsentWitnessExtension extends ExtensionModel {

    /** FHIR {@code valueReference}. */
    private Reference value;
}
