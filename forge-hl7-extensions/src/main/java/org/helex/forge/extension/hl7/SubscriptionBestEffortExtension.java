package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * If true, indicates the channel should be treated as though it is using a non-guaranteed delivery mechanism, effectively labeling the subscription as 'best effort'.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/subscription-best-effort}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/subscription-best-effort")
public class SubscriptionBestEffortExtension extends ExtensionModel {

    /** FHIR {@code valueBoolean}. */
    private Boolean value;
}
