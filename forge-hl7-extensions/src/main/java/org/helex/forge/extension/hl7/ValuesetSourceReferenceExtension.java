package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * This text is intended to act as a citation to work done elsewhere that is not part of the current stewarding process where the referenced source is in some way a basis of the current value set definition.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/valueset-sourceReference}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/valueset-sourceReference")
public class ValuesetSourceReferenceExtension extends ExtensionModel {

    /** FHIR {@code valueUri}. */
    private String value;
}
