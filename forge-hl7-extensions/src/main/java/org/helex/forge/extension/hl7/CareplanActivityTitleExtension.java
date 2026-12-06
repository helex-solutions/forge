package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Human-friendly name for the activity.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/careplan-activity-title}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/careplan-activity-title")
public class CareplanActivityTitleExtension extends ExtensionModel {

    /** FHIR {@code valueString}. */
    private String value;
}
