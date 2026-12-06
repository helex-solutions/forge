package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Assessment of resource match outcome - how likely this resource is to be a match.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/match-grade}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/match-grade")
public class MatchGradeExtension extends ExtensionModel {

    /** FHIR {@code valueCode}. */
    private String value;
}
