package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Period;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * The date range that this organization should be considered available.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/organization-period}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/organization-period")
public class OrganizationPeriodExtension extends ExtensionModel {

    /** FHIR {@code valuePeriod}. */
    private Period value;
}
