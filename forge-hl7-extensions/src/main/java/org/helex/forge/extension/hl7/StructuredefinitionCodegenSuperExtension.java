package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * A specific instruction to use an intermediate parent class when generating code for the classes.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/structuredefinition-codegen-super}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/structuredefinition-codegen-super")
public class StructuredefinitionCodegenSuperExtension extends ExtensionModel {

    /** FHIR {@code valueString}. */
    private String value;
}
