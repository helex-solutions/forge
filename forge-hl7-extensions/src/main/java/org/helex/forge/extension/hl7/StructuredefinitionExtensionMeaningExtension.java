package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * This extension allows conveying the coded meaning of the extension in instances of the extension.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/structuredefinition-extension-meaning}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/structuredefinition-extension-meaning")
public class StructuredefinitionExtensionMeaningExtension extends ExtensionModel {

    /** FHIR {@code valueCodeableConcept}. */
    private CodeableConcept value;
}
