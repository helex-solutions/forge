package org.helex.forge.extension.hl7;

import java.time.LocalDate;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * When the artifact was last reviewed by the publisher.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/artifact-lastReviewDate}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/artifact-lastReviewDate")
public class ArtifactLastReviewDateExtension extends ExtensionModel {

    /** FHIR {@code valueDate}. */
    private LocalDate value;
}
