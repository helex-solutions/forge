package org.helex.forge.extension.hl7;

import java.math.BigDecimal;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Ancestry information.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/observation-geneticsAncestry}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/observation-geneticsAncestry")
public class ObservationGeneticsAncestryExtension extends ExtensionModel {

    /** {@code extension[Name]} (1..1) — value[x] = {@code CodeableConcept}. */
    private Name name;
    /** {@code extension[Percentage]} (0..1) — value[x] = {@code decimal}. */
    private Percentage percentage;
    /** {@code extension[Source]} (0..1) — value[x] = {@code CodeableConcept}. */
    private Source source;

    /** {@code extension[Name].value[x]} ({@code CodeableConcept}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Name extends ExtensionModel {
        private CodeableConcept value;
    }

    /** {@code extension[Percentage].value[x]} ({@code decimal}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Percentage extends ExtensionModel {
        private BigDecimal value;
    }

    /** {@code extension[Source].value[x]} ({@code CodeableConcept}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Source extends ExtensionModel {
        private CodeableConcept value;
    }
}
