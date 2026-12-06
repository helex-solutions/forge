package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Coding;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * A reason that this coding is present.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/coding-purpose}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/coding-purpose")
public class CodingPurposeExtension extends ExtensionModel {

    /** FHIR {@code valueCoding}. */
    private Coding value;
}
