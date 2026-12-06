package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * References a requirement that this element satisfies.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/satisfies-requirement}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/satisfies-requirement")
public class SatisfiesRequirementExtension extends ExtensionModel {

    /** {@code extension[reference]} (1..1) — value[x] = {@code canonical}. */
    private Reference reference;
    /** {@code extension[key]} (1..*) — value[x] = {@code id}. */
    private Key key;

    /** {@code extension[reference].value[x]} ({@code canonical}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Reference extends ExtensionModel {
        private String value;
    }

    /** {@code extension[key].value[x]} ({@code id}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Key extends ExtensionModel {
        private String value;
    }
}
