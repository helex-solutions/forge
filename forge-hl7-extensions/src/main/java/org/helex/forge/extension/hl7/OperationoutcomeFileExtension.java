package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Identifies the source file where the issue is found (when there are multiple source files).
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/operationoutcome-file}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/operationoutcome-file")
public class OperationoutcomeFileExtension extends ExtensionModel {

    /** FHIR {@code valueString}. */
    private String value;
}
