package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.datatype.Period;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * The pronouns to use when referring to an individual in verbal or written communication.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/individual-pronouns}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/individual-pronouns")
public class IndividualPronounsExtension extends ExtensionModel {

    /** {@code extension[value]} (1..1) — value[x] = {@code CodeableConcept}. */
    private Value value;
    /** {@code extension[period]} (0..1) — value[x] = {@code Period}. */
    private Period period;
    /** {@code extension[comment]} (0..1) — value[x] = {@code string}. */
    private Comment comment;

    /** {@code extension[value].value[x]} ({@code CodeableConcept}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Value extends ExtensionModel {
        private CodeableConcept value;
    }

    /** {@code extension[period].value[x]} ({@code Period}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Period extends ExtensionModel {
        private Period value;
    }

    /** {@code extension[comment].value[x]} ({@code string}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Comment extends ExtensionModel {
        private String value;
    }
}
