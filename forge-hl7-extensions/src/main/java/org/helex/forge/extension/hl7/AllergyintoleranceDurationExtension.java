package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Duration;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * The amount of time that the Adverse Reaction persisted.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/allergyintolerance-duration}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/allergyintolerance-duration")
public class AllergyintoleranceDurationExtension extends ExtensionModel {

    /** FHIR {@code valueDuration}. */
    private Duration value;
}
