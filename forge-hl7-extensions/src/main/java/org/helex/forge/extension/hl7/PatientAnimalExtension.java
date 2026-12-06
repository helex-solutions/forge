package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * This patient is known to be an animal.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/patient-animal}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/patient-animal")
public class PatientAnimalExtension extends ExtensionModel {

    /** {@code extension[species]} (1..1) — value[x] = {@code CodeableConcept}. */
    private Species species;
    /** {@code extension[breed]} (0..1) — value[x] = {@code CodeableConcept}. */
    private Breed breed;
    /** {@code extension[genderStatus]} (0..1) — value[x] = {@code CodeableConcept}. */
    private GenderStatus genderStatus;

    /** {@code extension[species].value[x]} ({@code CodeableConcept}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Species extends ExtensionModel {
        private CodeableConcept value;
    }

    /** {@code extension[breed].value[x]} ({@code CodeableConcept}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Breed extends ExtensionModel {
        private CodeableConcept value;
    }

    /** {@code extension[genderStatus].value[x]} ({@code CodeableConcept}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class GenderStatus extends ExtensionModel {
        private CodeableConcept value;
    }
}
