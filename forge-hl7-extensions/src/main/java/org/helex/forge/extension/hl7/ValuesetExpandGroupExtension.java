package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * This extension declares a group of concepts that is generated into the ValueSet.expansion.contains hierarchy when the expansion is generated for a UI. THere is no inherent assigned meaning to the hierarchy; it is used to help the user navigate the concepts. Each group has a display and/or a code, and a list of members, which are either concepts in the value set, or other groups (by code).
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/valueset-expand-group}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/valueset-expand-group")
public class ValuesetExpandGroupExtension extends ExtensionModel {

    /** {@code extension[code]} (0..1) — value[x] = {@code code}. */
    private Code code;
    /** {@code extension[display]} (0..1) — value[x] = {@code string}. */
    private Display display;
    /** {@code extension[member]} (1..*) — value[x] = {@code code}. */
    private Member member;

    /** {@code extension[code].value[x]} ({@code code}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Code extends ExtensionModel {
        private String value;
    }

    /** {@code extension[display].value[x]} ({@code string}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Display extends ExtensionModel {
        private String value;
    }

    /** {@code extension[member].value[x]} ({@code code}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Member extends ExtensionModel {
        private String value;
    }
}
