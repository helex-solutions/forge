package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * The condition under which the variable (or modelCharacteristic) will be included. The extension can be applied to Evidence.statistic.modelCharacteristic to describe when that modelCharacteristic is included in the statistical model, or can be applied to Evidence.statistic.modelCharacteristic.variable to describe when that variable is included in the adjusted analysis. This extension requires two elements, an attribute and a value[x]. The interpretation of the extension instance is that when th
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/statistic-model-include-if}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/statistic-model-include-if")
public class StatisticModelIncludeIfExtension extends ExtensionModel {

    /** {@code extension[attribute]} (1..1) — value[x] = {@code CodeableConcept}. */
    private Attribute attribute;
    /** {@code extension[value]} (1..1) — value[x] = {@code boolean}. */
    private Value value;

    /** {@code extension[attribute].value[x]} ({@code CodeableConcept}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Attribute extends ExtensionModel {
        private CodeableConcept value;
    }

    /** {@code extension[value].value[x]} ({@code boolean}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Value extends ExtensionModel {
        private Boolean value;
    }
}
