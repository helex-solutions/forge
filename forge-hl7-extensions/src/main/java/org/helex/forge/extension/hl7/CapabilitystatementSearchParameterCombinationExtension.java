package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * This extension defines a possible search parameter combination by listing a set of search parameters and indicating whether they are required or optional. - If a search combination is specified, clients should expect that they must submit a search that meets one of the required combinations or the search will be unsuccessful. - If multiple search parameter combinations are specified, a client may pick between them, and supply the minimal required parameters for any of the combinations. - If no p
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/capabilitystatement-search-parameter-combination}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/capabilitystatement-search-parameter-combination")
public class CapabilitystatementSearchParameterCombinationExtension extends ExtensionModel {

    /** {@code extension[required]} (0..*) — value[x] = {@code string}. */
    private Required required;
    /** {@code extension[optional]} (0..*) — value[x] = {@code string}. */
    private Optional optional;

    /** {@code extension[required].value[x]} ({@code string}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Required extends ExtensionModel {
        private String value;
    }

    /** {@code extension[optional].value[x]} ({@code string}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Optional extends ExtensionModel {
        private String value;
    }
}
