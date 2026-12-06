package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.datatype.Reference;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Information about the acceptance and relative priority assigned to the goal by the patient, practitioners and other stake-holders. This acceptance extension was elevated to the base Goal resource.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/goal-acceptance}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/goal-acceptance")
public class GoalAcceptanceExtension extends ExtensionModel {

    /** {@code extension[individual]} (1..1) — value[x] = {@code Reference}. */
    private Individual individual;
    /** {@code extension[status]} (0..1) — value[x] = {@code code}. */
    private Status status;
    /** {@code extension[priority]} (0..1) — value[x] = {@code CodeableConcept}. */
    private Priority priority;

    /** {@code extension[individual].value[x]} ({@code Reference}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Individual extends ExtensionModel {
        private Reference value;
    }

    /** {@code extension[status].value[x]} ({@code code}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Status extends ExtensionModel {
        private String value;
    }

    /** {@code extension[priority].value[x]} ({@code CodeableConcept}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Priority extends ExtensionModel {
        private CodeableConcept value;
    }
}
