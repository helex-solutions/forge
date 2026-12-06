package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.ContactDetail;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * The entity that is responsible for the content of the Value Set Definition. This is a textual description of the organizational entity responsible for the content and maintenance.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/valueset-steward}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/valueset-steward")
public class ValuesetStewardExtension extends ExtensionModel {

    /** FHIR {@code valueContactDetail}. */
    private ContactDetail value;
}
