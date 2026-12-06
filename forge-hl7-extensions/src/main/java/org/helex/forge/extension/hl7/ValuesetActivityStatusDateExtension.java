package org.helex.forge.extension.hl7;

import java.time.LocalDate;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * The date when the associated Value Set Definition Version activity status is in effect.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/valueset-activityStatusDate}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/valueset-activityStatusDate")
public class ValuesetActivityStatusDateExtension extends ExtensionModel {

    /** FHIR {@code valueDate}. */
    private LocalDate value;
}
