package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * This extension indicates that in addition to the concepts directly selected (either included or excluded) in the include/exclude statement, any source codes that are mapped to target codes that are selected by the nominated ConceptMapare also selected. The filter property can be used to restrict which types of relationships are included.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/valueset-select-by-map}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/valueset-select-by-map")
public class ValuesetSelectByMapExtension extends ExtensionModel {

    /** {@code extension[map]} (1..1) — value[x] = {@code canonical}. */
    private Map map;
    /** {@code extension[filter]} (0..*) — value[x] = {@code code}. */
    private Filter filter;

    /** {@code extension[map].value[x]} ({@code canonical}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Map extends ExtensionModel {
        private String value;
    }

    /** {@code extension[filter].value[x]} ({@code code}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Filter extends ExtensionModel {
        private String value;
    }
}
