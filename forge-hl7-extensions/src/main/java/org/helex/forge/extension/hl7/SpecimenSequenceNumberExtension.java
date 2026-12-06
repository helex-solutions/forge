package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * An assigned number on the specimen denoting the order of collection.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/specimen-sequenceNumber}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/specimen-sequenceNumber")
public class SpecimenSequenceNumberExtension extends ExtensionModel {

    /** FHIR {@code valueInteger}. */
    private Integer value;
}
