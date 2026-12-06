package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * A comment that explains how this code is used in this context (where the value set is expected to be used). This extension is retired. The comment codesystem property should be used instead.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/codesystem-concept-comments}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/codesystem-concept-comments")
public class CodesystemConceptCommentsExtension extends ExtensionModel {

    /** FHIR {@code valueString}. */
    private String value;
}
