package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Reference;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * This procedure is because of the related item.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/procedure-causedBy}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/procedure-causedBy")
public class ProcedureCausedByExtension extends ExtensionModel {

    /** FHIR {@code valueReference}. */
    private Reference value;
}
