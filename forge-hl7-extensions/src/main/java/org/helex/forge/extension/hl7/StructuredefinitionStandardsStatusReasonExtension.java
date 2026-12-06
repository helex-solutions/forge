package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * The Current HL7 ballot/Standards status of this artifact.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/structuredefinition-standards-status-reason}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/structuredefinition-standards-status-reason")
public class StructuredefinitionStandardsStatusReasonExtension extends ExtensionModel {

    /** FHIR {@code valueMarkdown}. */
    private String value;
}
