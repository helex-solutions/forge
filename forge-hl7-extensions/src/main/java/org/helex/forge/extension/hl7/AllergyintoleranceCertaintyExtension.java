package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Statement about the degree of clinical certainty that the specific substance was the cause of the manifestation in this reaction event.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/allergyintolerance-certainty}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/allergyintolerance-certainty")
public class AllergyintoleranceCertaintyExtension extends ExtensionModel {

    /** FHIR {@code valueCodeableConcept}. */
    private CodeableConcept value;
}
