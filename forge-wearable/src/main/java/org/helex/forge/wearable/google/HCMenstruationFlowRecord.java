package org.helex.forge.wearable.google;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.validation.TypeForged;

/**
 * {@code HCMenstruationFlowRecord} — see the field documentation below.
 *
 * <p>Hand-maintained. This class deliberately carries no {@code @Generated("forge-wearable-gen")}
 * marker, so {@code :forge-wearable:generateModels} preserves it instead of overwriting the
 * documentation in this file, none of which is in the wearable IG. The trade-off is that the fields
 * no longer follow the IG by themselves — check them by hand when it moves. The proper fix is to
 * emit javadoc from the SD and restore the marker: forge#110.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "https://helex.org/fhir/StructureDefinition/google/HCMenstruationFlowRecord")
public class HCMenstruationFlowRecord extends HCInstantRecord {
    /** Flow that day: {@code light}, {@code medium}, {@code heavy} or {@code unknown} (HC FLOW_* names). */
    private String flow;
}
