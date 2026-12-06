package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.datatype.Reference;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Establishes a relationship between this goal and other goals.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/goal-relationship}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/goal-relationship")
public class GoalRelationshipExtension extends ExtensionModel {

    /** {@code extension[type]} (1..1) — value[x] = {@code CodeableConcept}. */
    private Type type;
    /** {@code extension[target]} (1..1) — value[x] = {@code Reference}. */
    private Target target;

    /** {@code extension[type].value[x]} ({@code CodeableConcept}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Type extends ExtensionModel {
        private CodeableConcept value;
    }

    /** {@code extension[target].value[x]} ({@code Reference}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Target extends ExtensionModel {
        private Reference value;
    }
}
