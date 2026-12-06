package org.helex.forge.extension.hl7;

import java.time.OffsetDateTime;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * The date on which the existence of the AllergyIntolerance was first asserted or acknowledged. This extension is deprecated and replaced by condition-assertedDate extension.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/allergyintolerance-assertedDate}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/allergyintolerance-assertedDate")
public class AllergyintoleranceAssertedDateExtension extends ExtensionModel {

    /** FHIR {@code valueDateTime}. */
    private OffsetDateTime value;
}
