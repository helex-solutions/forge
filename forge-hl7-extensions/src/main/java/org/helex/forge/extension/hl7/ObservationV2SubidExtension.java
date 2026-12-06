package org.helex.forge.extension.hl7;

import java.math.BigDecimal;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * A complex extension matching the structure of the V2 OG data type. This is used in the v2-to-fhir mapping IG to capture and preserve the OBX-4 Sub-Id details.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/observation-v2-subid}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/observation-v2-subid")
public class ObservationV2SubidExtension extends ExtensionModel {

    /** {@code extension[original-sub-identifier]} (0..1) — value[x] = {@code string}. */
    private OriginalSubIdentifier originalSubIdentifier;
    /** {@code extension[group]} (0..1) — value[x] = {@code decimal}. */
    private Group group;
    /** {@code extension[sequence]} (0..1) — value[x] = {@code decimal}. */
    private Sequence sequence;
    /** {@code extension[identifier]} (0..1) — value[x] = {@code string}. */
    private Identifier identifier;

    /** {@code extension[original-sub-identifier].value[x]} ({@code string}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class OriginalSubIdentifier extends ExtensionModel {
        private String value;
    }

    /** {@code extension[group].value[x]} ({@code decimal}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Group extends ExtensionModel {
        private BigDecimal value;
    }

    /** {@code extension[sequence].value[x]} ({@code decimal}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Sequence extends ExtensionModel {
        private BigDecimal value;
    }

    /** {@code extension[identifier].value[x]} ({@code string}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Identifier extends ExtensionModel {
        private String value;
    }
}
