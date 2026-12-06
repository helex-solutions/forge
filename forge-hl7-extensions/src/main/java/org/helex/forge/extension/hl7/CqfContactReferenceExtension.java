package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Reference;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * A reference to a Person, Group, Device, or Organization that is the contact.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/cqf-contactReference}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/cqf-contactReference")
public class CqfContactReferenceExtension extends ExtensionModel {

    /** FHIR {@code valueReference}. */
    private Reference value;
}
