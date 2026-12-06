package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * This extension should be used to specifiy that a practitioner or RelatedPerson resource is a service animal.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/practitioner-animalSpecies}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/practitioner-animalSpecies")
public class PractitionerAnimalSpeciesExtension extends ExtensionModel {

    /** FHIR {@code valueCodeableConcept}. */
    private CodeableConcept value;
}
