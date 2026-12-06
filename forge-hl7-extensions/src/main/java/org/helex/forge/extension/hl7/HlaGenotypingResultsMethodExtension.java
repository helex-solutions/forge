package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * The platform, methodology and software applied at the time of the genotyping.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/hla-genotyping-results-method}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/hla-genotyping-results-method")
public class HlaGenotypingResultsMethodExtension extends ExtensionModel {

    /** FHIR {@code valueCodeableConcept}. */
    private CodeableConcept value;
}
