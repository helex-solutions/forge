package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Address;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * The address of the contributor.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/cqf-contactAddress}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/cqf-contactAddress")
public class CqfContactAddressExtension extends ExtensionModel {

    /** FHIR {@code valueAddress}. */
    private Address value;
}
