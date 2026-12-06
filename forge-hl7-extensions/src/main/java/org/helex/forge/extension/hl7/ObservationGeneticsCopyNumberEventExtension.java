package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * A variation that increases or decreases the copy number of a given region ([SO:0001019](http://www.sequenceontology.org/browser/current_svn/term/SO:0001019)). Values: amplification/deletion/LOH.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/observation-geneticsCopyNumberEvent}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/observation-geneticsCopyNumberEvent")
public class ObservationGeneticsCopyNumberEventExtension extends ExtensionModel {

    /** FHIR {@code valueCodeableConcept}. */
    private CodeableConcept value;
}
