package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.CodeableReference;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * A record of the procedure associated with the immunization event.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/immunization-procedure}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/immunization-procedure")
public class ImmunizationProcedureExtension extends ExtensionModel {

    /** FHIR {@code valueCodeableReference}. */
    private CodeableReference value;
}
