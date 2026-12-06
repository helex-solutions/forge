package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Coding;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * An additional code that may be used to represent the concept.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/codesystem-alternate}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/codesystem-alternate")
public class CodesystemAlternateExtension extends ExtensionModel {

    /** {@code extension[code]} (1..1) — value[x] = {@code code}. */
    private Code code;
    /** {@code extension[use]} (1..1) — value[x] = {@code Coding}. */
    private Use use;

    /** {@code extension[code].value[x]} ({@code code}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Code extends ExtensionModel {
        private String value;
    }

    /** {@code extension[use].value[x]} ({@code Coding}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Use extends ExtensionModel {
        private Coding value;
    }
}
