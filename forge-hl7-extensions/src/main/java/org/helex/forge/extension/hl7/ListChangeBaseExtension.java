package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Reference;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Reference to the List that a "change" list is asserting changes with respect to.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/list-changeBase}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/list-changeBase")
public class ListChangeBaseExtension extends ExtensionModel {

    /** FHIR {@code valueReference}. */
    private Reference value;
}
