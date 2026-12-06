package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Annotation;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * An assessment of certainty, confidence, or quality of the item on which it appears.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/cqf-certainty}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/cqf-certainty")
public class CqfCertaintyExtension extends ExtensionModel {

    /** {@code extension[description]} (0..1) — value[x] = {@code string}. */
    private Description description;
    /** {@code extension[note]} (0..*) — value[x] = {@code Annotation}. */
    private Note note;
    /** {@code extension[type]} (0..1) — value[x] = {@code CodeableConcept}. */
    private Type type;
    /** {@code extension[rating]} (0..1) — value[x] = {@code CodeableConcept}. */
    private Rating rating;
    /** {@code extension[rater]} (0..1) — value[x] = {@code string}. */
    private Rater rater;

    /** {@code extension[description].value[x]} ({@code string}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Description extends ExtensionModel {
        private String value;
    }

    /** {@code extension[note].value[x]} ({@code Annotation}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Note extends ExtensionModel {
        private Annotation value;
    }

    /** {@code extension[type].value[x]} ({@code CodeableConcept}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Type extends ExtensionModel {
        private CodeableConcept value;
    }

    /** {@code extension[rating].value[x]} ({@code CodeableConcept}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Rating extends ExtensionModel {
        private CodeableConcept value;
    }

    /** {@code extension[rater].value[x]} ({@code string}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Rater extends ExtensionModel {
        private String value;
    }
}
