package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.CodeableReference;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * References a resource or provides a code or text that specifies a substance that is added to a laboratory specimen (part of the container device or added to the specimen indenpendently).
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/specimen-additive}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/specimen-additive")
public class SpecimenAdditiveExtension extends ExtensionModel {

    /** FHIR {@code valueCodeableReference}. */
    private CodeableReference value;
}
