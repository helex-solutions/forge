package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * glstring.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/hla-genotyping-results-glstring}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/hla-genotyping-results-glstring")
public class HlaGenotypingResultsGlstringExtension extends ExtensionModel {

    /** {@code extension[url]} (0..1) — value[x] = {@code uri}. */
    private UrlSub urlSub;
    /** {@code extension[text]} (0..1) — value[x] = {@code string}. */
    private Text text;

    /** {@code extension[url].value[x]} ({@code uri}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class UrlSub extends ExtensionModel {
        private String value;
    }

    /** {@code extension[text].value[x]} ({@code string}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Text extends ExtensionModel {
        private String value;
    }
}
