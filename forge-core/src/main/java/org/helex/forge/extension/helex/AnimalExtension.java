package org.helex.forge.extension.helex;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.BindingStrength;
import org.helex.forge.validation.ForgeBinding;
import org.helex.forge.validation.TypeForged;

/**
 * Patient.animal — HelexEMR profile of the FHIR R5 core
 * {@code patient-animal} extension. Veterinary composition (species + breed +
 * genderStatus + color) on a {@code Patient} resource. R5 deprecated the
 * inline {@code Patient.animal} BackboneElement; HL7 publishes
 * {@code http://hl7.org/fhir/StructureDefinition/patient-animal} as the
 * official replacement, and the Helex profile inherits its species / breed /
 * genderStatus slices verbatim while adding a free-text {@code color} slice.
 *
 * <p>Sub-extensions:
 *
 * <ul>
 *   <li>{@code species} (1..1 CodeableConcept) — bound {@code required} to
 *       {@code https://tx.helex.org/fhir/ValueSet/mpi/animal-species}.
 *   <li>{@code breed} (0..1 CodeableConcept) — bound {@code extensible} to
 *       {@code https://tx.helex.org/fhir/ValueSet/mpi/animal-breed}.
 *   <li>{@code genderStatus} (0..1 CodeableConcept) — neutered / intact /
 *       altered / unknown per HL7's
 *       {@code http://hl7.org/fhir/animal-genderstatus} CodeSystem. Bound
 *       {@code extensible} so jurisdictions can add codes without re-profiling.
 *       Replaces the earlier Helex-side {@code neutered} Boolean slice.
 *   <li>{@code color} (0..1 string) — Helex-only free-text coat / markings.
 * </ul>
 *
 * <p>commons-anvil's {@code AnvilBeanProcessor} serialises this shape to / from the
 * FHIR-wire {@code Extension} array on {@code Patient.extension} with
 * {@code url = https://helex.org/fhir/StructureDefinition/patient-animal};
 * there is no separate mapper class. JSONB storage on
 * {@code mpi.patient.animal} mirrors the shape:
 *
 * <pre>{@code
 * {
 *   "species":      { "system": "...", "code": "dog" },
 *   "breed":        { "system": "...", "code": "labrador" },
 *   "genderStatus": { "system": "http://hl7.org/fhir/animal-genderstatus", "code": "neutered" },
 *   "color":        "black and tan"
 * }
 * }</pre>
 *
 * <p>Canonical URL: {@code https://helex.org/fhir/StructureDefinition/patient-animal}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "https://helex.org/fhir/StructureDefinition/patient-animal")
public class AnimalExtension extends ExtensionModel {

    private Species species;
    private Breed breed;
    private GenderStatus genderStatus;
    private Color color;

    /** {@code extension[species].valueCodeableConcept} — required. */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Species extends ExtensionModel {
        @ForgeBinding(
                valueSet = "https://tx.helex.org/fhir/ValueSet/mpi/animal-species",
                strength = BindingStrength.REQUIRED)
        private CodeableConcept value;
    }

    /** {@code extension[breed].valueCodeableConcept} — extensible. */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Breed extends ExtensionModel {
        @ForgeBinding(
                valueSet = "https://tx.helex.org/fhir/ValueSet/mpi/animal-breed",
                strength = BindingStrength.EXTENSIBLE)
        private CodeableConcept value;
    }

    /**
     * {@code extension[genderStatus].valueCodeableConcept} — neutered / intact
     * / altered / unknown per HL7's animal-genderstatus. Extensible binding so
     * jurisdictional codes can layer in.
     */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class GenderStatus extends ExtensionModel {
        @ForgeBinding(
                valueSet = "http://hl7.org/fhir/ValueSet/animal-genderstatus",
                strength = BindingStrength.EXTENSIBLE)
        private CodeableConcept value;
    }

    /** {@code extension[color].valueString} — free-text coat / markings description. */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Color extends ExtensionModel {
        private String value;
    }
}
