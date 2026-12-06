package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * This extension defines if a search parameter is only allowed in certain contexts
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/capabilitystatement-search-parameter-use}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/capabilitystatement-search-parameter-use")
public class CapabilitystatementSearchParameterUseExtension extends ExtensionModel {

    /** {@code extension[required]} (1..1) — value[x] = {@code boolean}. */
    private Required required;
    /** {@code extension[allow-include]} (1..1) — value[x] = {@code boolean}. */
    private AllowInclude allowInclude;
    /** {@code extension[allow-revinclude]} (1..1) — value[x] = {@code boolean}. */
    private AllowRevinclude allowRevinclude;

    /** {@code extension[required].value[x]} ({@code boolean}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Required extends ExtensionModel {
        private Boolean value;
    }

    /** {@code extension[allow-include].value[x]} ({@code boolean}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class AllowInclude extends ExtensionModel {
        private Boolean value;
    }

    /** {@code extension[allow-revinclude].value[x]} ({@code boolean}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class AllowRevinclude extends ExtensionModel {
        private Boolean value;
    }
}
