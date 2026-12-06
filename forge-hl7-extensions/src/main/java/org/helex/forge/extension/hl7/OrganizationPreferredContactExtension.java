package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * This Contact is the preferred contact at this organization for the purpose of the contact. There can be multiple contacts on an Organizations record with this value set to true, but these should all have different purpose values.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/organization-preferredContact}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/organization-preferredContact")
public class OrganizationPreferredContactExtension extends ExtensionModel {

    /** FHIR {@code valueBoolean}. */
    private Boolean value;
}
