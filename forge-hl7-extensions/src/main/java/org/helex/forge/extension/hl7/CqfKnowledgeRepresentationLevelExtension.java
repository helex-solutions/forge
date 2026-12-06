package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Defines a knowledge representation level provided by this knowledge artifact.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/cqf-knowledgeRepresentationLevel}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/cqf-knowledgeRepresentationLevel")
public class CqfKnowledgeRepresentationLevelExtension extends ExtensionModel {

    /** FHIR {@code valueCode}. */
    private String value;
}
