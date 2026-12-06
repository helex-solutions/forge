package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * A logical reference (e.g. a reference to ValueSet.url) to a value set/version that identifies a set of possible coded values representing activities that were not requested, ordered, or performed.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/cqf-notDoneValueSet}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/cqf-notDoneValueSet")
public class CqfNotDoneValueSetExtension extends ExtensionModel {

    /** FHIR {@code valueCanonical}. */
    private String value;
}
