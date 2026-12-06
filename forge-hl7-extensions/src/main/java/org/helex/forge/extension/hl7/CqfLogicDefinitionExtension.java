package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Represents a specific logic definition used by the artifact. When logic is referenced from knowledge artifacts, this extension allows each referenced definition to be represented independently so that consumers know which specific expressions are being referenced (i.e. not all expressions in a given library are always used), as well as allows processing applications (such as narrative generation) to easily surface the definitions to provide capabilities such as navigation.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/cqf-logicDefinition}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/cqf-logicDefinition")
public class CqfLogicDefinitionExtension extends ExtensionModel {

    /** {@code extension[libraryName]} (1..1) — value[x] = {@code string}. */
    private LibraryName libraryName;
    /** {@code extension[name]} (1..1) — value[x] = {@code string}. */
    private Name name;
    /** {@code extension[statement]} (1..1) — value[x] = {@code string}. */
    private Statement statement;
    /** {@code extension[displayCategory]} (0..1) — value[x] = {@code string}. */
    private DisplayCategory displayCategory;
    /** {@code extension[displaySequence]} (0..1) — value[x] = {@code integer}. */
    private DisplaySequence displaySequence;

    /** {@code extension[libraryName].value[x]} ({@code string}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class LibraryName extends ExtensionModel {
        private String value;
    }

    /** {@code extension[name].value[x]} ({@code string}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Name extends ExtensionModel {
        private String value;
    }

    /** {@code extension[statement].value[x]} ({@code string}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Statement extends ExtensionModel {
        private String value;
    }

    /** {@code extension[displayCategory].value[x]} ({@code string}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class DisplayCategory extends ExtensionModel {
        private String value;
    }

    /** {@code extension[displaySequence].value[x]} ({@code integer}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class DisplaySequence extends ExtensionModel {
        private Integer value;
    }
}
