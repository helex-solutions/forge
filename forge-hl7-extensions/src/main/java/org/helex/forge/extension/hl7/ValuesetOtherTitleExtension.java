package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Human readable titles for the valueset.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/valueset-otherTitle}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/valueset-otherTitle")
public class ValuesetOtherTitleExtension extends ExtensionModel {

    /** {@code extension[title]} (1..1) — value[x] = {@code string}. */
    private Title title;
    /** {@code extension[preferred]} (0..1) — value[x] = {@code boolean}. */
    private Preferred preferred;
    /** {@code extension[language]} (0..1) — value[x] = {@code code}. */
    private Language language;

    /** {@code extension[title].value[x]} ({@code string}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Title extends ExtensionModel {
        private String value;
    }

    /** {@code extension[preferred].value[x]} ({@code boolean}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Preferred extends ExtensionModel {
        private Boolean value;
    }

    /** {@code extension[language].value[x]} ({@code code}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Language extends ExtensionModel {
        private String value;
    }
}
