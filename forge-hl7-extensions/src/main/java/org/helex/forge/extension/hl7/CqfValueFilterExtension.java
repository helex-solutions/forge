package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Allows additional value-based filters to be specified as part of a data requirement.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/cqf-valueFilter}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/cqf-valueFilter")
public class CqfValueFilterExtension extends ExtensionModel {

    /** {@code extension[path]} (0..1) — value[x] = {@code string}. */
    private Path path;
    /** {@code extension[searchParam]} (0..1) — value[x] = {@code string}. */
    private SearchParam searchParam;
    /** {@code extension[comparator]} (1..1) — value[x] = {@code code}. */
    private Comparator comparator;
    /** {@code extension[value]} (0..1) — value[x] = {@code boolean}. */
    private Value value;

    /** {@code extension[path].value[x]} ({@code string}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Path extends ExtensionModel {
        private String value;
    }

    /** {@code extension[searchParam].value[x]} ({@code string}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class SearchParam extends ExtensionModel {
        private String value;
    }

    /** {@code extension[comparator].value[x]} ({@code code}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Comparator extends ExtensionModel {
        private String value;
    }

    /** {@code extension[value].value[x]} ({@code boolean}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Value extends ExtensionModel {
        private Boolean value;
    }
}
