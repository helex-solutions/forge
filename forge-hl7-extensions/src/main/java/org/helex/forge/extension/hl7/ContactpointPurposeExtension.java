package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Indicates the reasons that are considered appropriate to reach out to the contactable entity via this particular mechanism. Only for use when the ContactPoint is NOT nested inside ExtendedContactDetail.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/contactpoint-purpose}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/contactpoint-purpose")
public class ContactpointPurposeExtension extends ExtensionModel {

    /** FHIR {@code valueCodeableConcept}. */
    private CodeableConcept value;
}
