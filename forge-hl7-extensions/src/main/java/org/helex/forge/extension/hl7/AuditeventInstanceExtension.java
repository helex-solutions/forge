package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Identifier;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Th SOP Instance UID values.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/auditevent-Instance}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/auditevent-Instance")
public class AuditeventInstanceExtension extends ExtensionModel {

    /** FHIR {@code valueIdentifier}. */
    private Identifier value;
}
