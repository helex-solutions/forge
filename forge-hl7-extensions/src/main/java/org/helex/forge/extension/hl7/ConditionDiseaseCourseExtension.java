package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * The clinical course of the disease (how the disease behaves over time), such as acute versus chronic.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/condition-diseaseCourse}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/condition-diseaseCourse")
public class ConditionDiseaseCourseExtension extends ExtensionModel {

    /** FHIR {@code valueCodeableConcept}. */
    private CodeableConcept value;
}
