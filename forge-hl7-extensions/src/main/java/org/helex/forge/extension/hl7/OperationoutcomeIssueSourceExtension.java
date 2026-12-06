package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Identifies the logical module/software section responsible for identifying the issue.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/operationoutcome-issue-source}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/operationoutcome-issue-source")
public class OperationoutcomeIssueSourceExtension extends ExtensionModel {

    /** FHIR {@code valueString}. */
    private String value;
}
