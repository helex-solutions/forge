package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Identifier;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * An AlternativeUserID Number associated with this participant object.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/auditevent-AlternativeUserID}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/auditevent-AlternativeUserID")
public class AuditeventAlternativeUserIDExtension extends ExtensionModel {

    /** FHIR {@code valueIdentifier}. */
    private Identifier value;
}
