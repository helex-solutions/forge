package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Identifies that the element carrying this extension is only a correct value for a particular range of FHIR versions. This extension is found in contexts where a definition is applying to more than one version, usually defining extensions, and should only be used in context that clearly document how a cross-version definition is used. While there are no limitations to where this extension can be used, known uses are: StructureDefinition.context, ElementDefinition.type, ElementDefinition.additiona
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/version-specific-use}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/version-specific-use")
public class VersionSpecificUseExtension extends ExtensionModel {

    /** {@code extension[startFhirVersion]} (0..1) — value[x] = {@code code}. */
    private StartFhirVersion startFhirVersion;
    /** {@code extension[endFhirVersion]} (0..1) — value[x] = {@code code}. */
    private EndFhirVersion endFhirVersion;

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
