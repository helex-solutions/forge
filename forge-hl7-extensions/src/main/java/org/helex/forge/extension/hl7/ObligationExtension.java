package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.UsageContext;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * When appearing on an element, documents obligations that apply to applications implementing that element. When appearing at the root of a StructureDefinition, indicates obligations that apply to all listed elements within the extension. When appearing on a type, indicates obligations that apply to the use of that specific type. The obligations relate to application behaviour, not the content of the element itself in the resource instances that contain this element. See the [Obligation](obligat
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/obligation}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/obligation")
public class ObligationExtension extends ExtensionModel {

    /** {@code extension[name]} (0..1) — value[x] = {@code string}. */
    private Name name;
    /** {@code extension[code]} (1..*) — value[x] = {@code code}. */
    private Code code;
    /** {@code extension[elementId]} (0..*) — value[x] = {@code string}. */
    private ElementId elementId;
    /** {@code extension[actor]} (0..*) — value[x] = {@code canonical}. */
    private Actor actor;
    /** {@code extension[documentation]} (0..1) — value[x] = {@code markdown}. */
    private Documentation documentation;
    /** {@code extension[usage]} (0..*) — value[x] = {@code UsageContext}. */
    private Usage usage;
    /** {@code extension[filter]} (0..1) — value[x] = {@code string}. */
    private Filter filter;
    /** {@code extension[filterDocumentation]} (0..1) — value[x] = {@code string}. */
    private FilterDocumentation filterDocumentation;
    /** {@code extension[process]} (0..*) — value[x] = {@code canonical}. */
    private Process process;

    /** {@code extension[name].value[x]} ({@code string}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Name extends ExtensionModel {
        private String value;
    }

    /** {@code extension[code].value[x]} ({@code code}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Code extends ExtensionModel {
        private String value;
    }

    /** {@code extension[elementId].value[x]} ({@code string}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class ElementId extends ExtensionModel {
        private String value;
    }

    /** {@code extension[actor].value[x]} ({@code canonical}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Actor extends ExtensionModel {
        private String value;
    }

    /** {@code extension[documentation].value[x]} ({@code markdown}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Documentation extends ExtensionModel {
        private String value;
    }

    /** {@code extension[usage].value[x]} ({@code UsageContext}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Usage extends ExtensionModel {
        private UsageContext value;
    }

    /** {@code extension[filter].value[x]} ({@code string}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Filter extends ExtensionModel {
        private String value;
    }

    /** {@code extension[filterDocumentation].value[x]} ({@code string}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class FilterDocumentation extends ExtensionModel {
        private String value;
    }

    /** {@code extension[process].value[x]} ({@code canonical}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Process extends ExtensionModel {
        private String value;
    }
}
