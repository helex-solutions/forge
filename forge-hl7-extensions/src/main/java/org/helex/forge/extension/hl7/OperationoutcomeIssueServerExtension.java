package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Identifies the server that is responsible for creating the issue
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/operationoutcome-issue-server}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/operationoutcome-issue-server")
public class OperationoutcomeIssueServerExtension extends ExtensionModel {

    /** FHIR {@code valueUrl}. */
    private String value;
}
