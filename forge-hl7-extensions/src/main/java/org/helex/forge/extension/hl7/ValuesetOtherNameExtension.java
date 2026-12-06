package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Natural language names identifying the value set. These names should be usable as an identifier for the module by machine processing applications such as code generation. This extension is deprecated. The valueset-otherTitle extension should be used to provide other titles instead of this extension.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/valueset-otherName}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/valueset-otherName")
public class ValuesetOtherNameExtension extends ExtensionModel {

    /** {@code extension[name]} (1..1) — value[x] = {@code string}. */
    private Name name;
    /** {@code extension[preferred]} (0..1) — value[x] = {@code boolean}. */
    private Preferred preferred;

    /** {@code extension[name].value[x]} ({@code string}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Name extends ExtensionModel {
        private String value;
    }

    /** {@code extension[preferred].value[x]} ({@code boolean}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Preferred extends ExtensionModel {
        private Boolean value;
    }
}
