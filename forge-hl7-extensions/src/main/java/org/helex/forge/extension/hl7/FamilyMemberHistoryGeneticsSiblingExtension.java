package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.datatype.Reference;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Identifies a sibling of the relative.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/family-member-history-genetics-sibling}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/family-member-history-genetics-sibling")
public class FamilyMemberHistoryGeneticsSiblingExtension extends ExtensionModel {

    /** {@code extension[type]} (1..1) — value[x] = {@code CodeableConcept}. */
    private Type type;
    /** {@code extension[reference]} (1..1) — value[x] = {@code Reference}. */
    private Reference reference;

    /** {@code extension[type].value[x]} ({@code CodeableConcept}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Type extends ExtensionModel {
        private CodeableConcept value;
    }

    /** {@code extension[reference].value[x]} ({@code Reference}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Reference extends ExtensionModel {
        private Reference value;
    }
}
