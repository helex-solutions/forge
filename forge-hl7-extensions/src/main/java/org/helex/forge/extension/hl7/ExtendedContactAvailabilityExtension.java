package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Availability;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * The details provided in this contact may be used according to the attached availability guidelines.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/extended-contact-availability}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/extended-contact-availability")
public class ExtendedContactAvailabilityExtension extends ExtensionModel {

    /** FHIR {@code valueAvailability}. */
    private Availability value;
}
