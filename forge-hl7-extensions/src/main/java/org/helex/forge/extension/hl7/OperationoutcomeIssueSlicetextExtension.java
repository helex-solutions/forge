package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Provides additional information about why an element doesn't match a slice
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/operationoutcome-issue-slicetext}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/operationoutcome-issue-slicetext")
public class OperationoutcomeIssueSlicetextExtension extends ExtensionModel {

    /** FHIR {@code valueString}. */
    private String value;
}
