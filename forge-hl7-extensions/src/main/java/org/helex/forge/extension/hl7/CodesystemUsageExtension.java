package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Consumers of the code system and the implementations, projects or standards that the author has used the code system in. The use of this extension in no way restricts the use of the code system.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/codesystem-usage}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/codesystem-usage")
public class CodesystemUsageExtension extends ExtensionModel {

    /** {@code extension[user]} (1..1) — value[x] = {@code string}. */
    private User user;
    /** {@code extension[use]} (1..1) — value[x] = {@code string}. */
    private Use use;

    /** {@code extension[user].value[x]} ({@code string}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class User extends ExtensionModel {
        private String value;
    }

    /** {@code extension[use].value[x]} ({@code string}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Use extends ExtensionModel {
        private String value;
    }
}
