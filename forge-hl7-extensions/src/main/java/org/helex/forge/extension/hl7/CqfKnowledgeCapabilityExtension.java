package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Defines a knowledge capability afforded by this knowledge artifact: Shareable, Publishable, Computable, and Executable, a scheme for organizing categories of functionality based on the content management lifecycle. See the Canonical Resource Management Infrastructure implementation guide for more information on these capability categories.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/cqf-knowledgeCapability}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/cqf-knowledgeCapability")
public class CqfKnowledgeCapabilityExtension extends ExtensionModel {

    /** FHIR {@code valueCode}. */
    private String value;
}
