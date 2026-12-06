package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Variant information.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/observation-geneticsVariant}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/observation-geneticsVariant")
public class ObservationGeneticsVariantExtension extends ExtensionModel {

    /** {@code extension[Name]} (0..1) — value[x] = {@code CodeableConcept}. */
    private Name name;
    /** {@code extension[Id]} (0..1) — value[x] = {@code CodeableConcept}. */
    private Id id;
    /** {@code extension[Type]} (0..1) — value[x] = {@code CodeableConcept}. */
    private Type type;

    /** {@code extension[Name].value[x]} ({@code CodeableConcept}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Name extends ExtensionModel {
        private CodeableConcept value;
    }

    /** {@code extension[Id].value[x]} ({@code CodeableConcept}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Id extends ExtensionModel {
        private CodeableConcept value;
    }

    /** {@code extension[Type].value[x]} ({@code CodeableConcept}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Type extends ExtensionModel {
        private CodeableConcept value;
    }
}
