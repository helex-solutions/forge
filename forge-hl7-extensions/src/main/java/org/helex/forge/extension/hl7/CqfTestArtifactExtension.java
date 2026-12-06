package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * The artifact under test for this test content
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/cqf-testArtifact}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/cqf-testArtifact")
public class CqfTestArtifactExtension extends ExtensionModel {

    /** FHIR {@code valueCanonical}. */
    private String value;
}
