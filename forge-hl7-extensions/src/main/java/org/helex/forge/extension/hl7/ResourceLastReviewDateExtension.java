package org.helex.forge.extension.hl7;

import java.time.LocalDate;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * The date on which the asset content was last reviewed. Review happens periodically after that, but doesn't change the original approval date.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/resource-lastReviewDate}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/resource-lastReviewDate")
public class ResourceLastReviewDateExtension extends ExtensionModel {

    /** FHIR {@code valueDate}. */
    private LocalDate value;
}
