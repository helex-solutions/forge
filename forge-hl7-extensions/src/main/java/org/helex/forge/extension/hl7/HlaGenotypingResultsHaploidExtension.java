package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * haploid.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/hla-genotyping-results-haploid}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/hla-genotyping-results-haploid")
public class HlaGenotypingResultsHaploidExtension extends ExtensionModel {

    /** {@code extension[locus]} (0..1) — value[x] = {@code CodeableConcept}. */
    private Locus locus;
    /** {@code extension[type]} (0..1) — value[x] = {@code CodeableConcept}. */
    private Type type;
    /** {@code extension[method]} (0..1) — value[x] = {@code CodeableConcept}. */
    private Method method;

    /** {@code extension[locus].value[x]} ({@code CodeableConcept}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Locus extends ExtensionModel {
        private CodeableConcept value;
    }

    /** {@code extension[type].value[x]} ({@code CodeableConcept}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Type extends ExtensionModel {
        private CodeableConcept value;
    }

    /** {@code extension[method].value[x]} ({@code CodeableConcept}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Method extends ExtensionModel {
        private CodeableConcept value;
    }
}
