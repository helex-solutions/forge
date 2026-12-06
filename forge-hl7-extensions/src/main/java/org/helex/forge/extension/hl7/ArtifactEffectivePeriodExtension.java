package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Period;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * When the artifact is expected to be used.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/artifact-effectivePeriod}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/artifact-effectivePeriod")
public class ArtifactEffectivePeriodExtension extends ExtensionModel {

    /** FHIR {@code valuePeriod}. */
    private Period value;
}
