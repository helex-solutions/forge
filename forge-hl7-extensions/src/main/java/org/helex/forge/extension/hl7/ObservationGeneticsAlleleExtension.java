package org.helex.forge.extension.hl7;

import java.math.BigDecimal;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Allele information.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/observation-geneticsAllele}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/observation-geneticsAllele")
public class ObservationGeneticsAlleleExtension extends ExtensionModel {

    /** {@code extension[Name]} (0..1) — value[x] = {@code CodeableConcept}. */
    private Name name;
    /** {@code extension[State]} (0..1) — value[x] = {@code CodeableConcept}. */
    private State state;
    /** {@code extension[Frequency]} (0..1) — value[x] = {@code decimal}. */
    private Frequency frequency;

    /** {@code extension[Name].value[x]} ({@code CodeableConcept}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Name extends ExtensionModel {
        private CodeableConcept value;
    }

    /** {@code extension[State].value[x]} ({@code CodeableConcept}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class State extends ExtensionModel {
        private CodeableConcept value;
    }

    /** {@code extension[Frequency].value[x]} ({@code decimal}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Frequency extends ExtensionModel {
        private BigDecimal value;
    }
}
