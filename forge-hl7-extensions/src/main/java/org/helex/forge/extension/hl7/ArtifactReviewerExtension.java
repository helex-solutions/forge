package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.ContactDetail;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * An individual or organization primarily responsible for review of some aspect of the artifact.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/artifact-reviewer}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/artifact-reviewer")
public class ArtifactReviewerExtension extends ExtensionModel {

    /** FHIR {@code valueContactDetail}. */
    private ContactDetail value;
}
