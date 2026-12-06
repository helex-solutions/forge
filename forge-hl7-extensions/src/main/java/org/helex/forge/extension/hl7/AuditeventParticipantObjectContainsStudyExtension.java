package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Identifier;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * A Study Instance ID, which may be used when the Entity type is not (110180, DCM, "Study Instance UID").
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/auditevent-ParticipantObjectContainsStudy}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/auditevent-ParticipantObjectContainsStudy")
public class AuditeventParticipantObjectContainsStudyExtension extends ExtensionModel {

    /** FHIR {@code valueIdentifier}. */
    private Identifier value;
}
