package org.helex.forge.extension.hl7;

import java.time.LocalDate;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * The date on which the asset content was approved by the publisher. Approval happens once when the content is officially approved for usage.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/resource-approvalDate}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/resource-approvalDate")
public class ResourceApprovalDateExtension extends ExtensionModel {

    /** FHIR {@code valueDate}. */
    private LocalDate value;
}
