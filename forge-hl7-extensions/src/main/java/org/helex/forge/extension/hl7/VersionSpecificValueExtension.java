package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Provides an alternative value for the element carrying this extension that is the correct value for a particular range of FHIR versions other than the default value. This extension is found in contexts where a definition is applying to more than one version, usually defining extensions, and should only be used in context that clearly document how a cross-version definition is used. While there are no limitations to where this extension can be used, known uses are: StructureDefinition.context, El
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/version-specific-value}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/version-specific-value")
public class VersionSpecificValueExtension extends ExtensionModel {

    /** {@code extension[value]} (1..1) — value[x] = {@code string}. */
    private Value value;
    /** {@code extension[startFhirVersion]} (1..1) — value[x] = {@code code}. */
    private StartFhirVersion startFhirVersion;
    /** {@code extension[endFhirVersion]} (1..1) — value[x] = {@code code}. */
    private EndFhirVersion endFhirVersion;

    /** {@code extension[value].value[x]} ({@code string}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Value extends ExtensionModel {
        private String value;
    }

    /** {@code extension[startFhirVersion].value[x]} ({@code code}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class StartFhirVersion extends ExtensionModel {
        private String value;
    }

    /** {@code extension[endFhirVersion].value[x]} ({@code code}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class EndFhirVersion extends ExtensionModel {
        private String value;
    }
}
