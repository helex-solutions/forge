package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Distinguishes the type of involvement of the performer in the event. For example, 'author', 'verifier' or 'responsible party'.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/event-performerFunction}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/event-performerFunction")
public class EventPerformerFunctionExtension extends ExtensionModel {

    /** FHIR {@code valueCodeableConcept}. */
    private CodeableConcept value;
}
