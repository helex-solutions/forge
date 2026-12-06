package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Reference;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * The approach body site used for this procedure. Multiple locations are allowed.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/procedure-approachBodyStructure}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/procedure-approachBodyStructure")
public class ProcedureApproachBodyStructureExtension extends ExtensionModel {

    /** FHIR {@code valueReference}. */
    private Reference value;
}
