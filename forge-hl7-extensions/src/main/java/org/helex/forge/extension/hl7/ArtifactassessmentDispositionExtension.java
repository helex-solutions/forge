package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Possible values for the disposition of a comment or change request, typically used for comments and change requests, to indicate the disposition of the responsible party towards the changes suggested by the comment or change request.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/artifactassessment-disposition}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/artifactassessment-disposition")
public class ArtifactassessmentDispositionExtension extends ExtensionModel {

    /** FHIR {@code valueCode}. */
    private String value;
}
