package org.helex.forge.datatype;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.validation.TypeForged;

/**
 * FHIR Population — a population of people with some set of grouping criteria: age, gender, race,
 * physiological condition.
 *
 * <p>An R4 datatype; R5 has no such type.
 *
 * <p>See https://hl7.org/fhir/R4/population.html.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Population")
public class Population extends BackboneElement {

    /** {@code age[x]}: the age of the population, as a range. */
    private Range ageRange;

    /** {@code age[x]}: the age of the population, as a code. */
    private CodeableConcept ageCodeableConcept;

    /** The gender of the population. */
    private CodeableConcept gender;

    /** Race of the population. */
    private CodeableConcept race;

    /** The existing physiological conditions of the population. */
    private CodeableConcept physiologicalCondition;
}
