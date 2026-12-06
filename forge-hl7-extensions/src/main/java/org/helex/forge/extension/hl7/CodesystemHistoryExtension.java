package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Information on changes made to the Value Set Definition over time, and also has a contained audit trail of all such changes. This extension is retired. Recording history of a value set definition should be done using provenance bundles instead.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/codesystem-history}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/codesystem-history")
public class CodesystemHistoryExtension extends ExtensionModel {

    /** {@code extension[name]} (0..1) — value[x] = {@code string}. */
    private Name name;

    /** {@code extension[name].value[x]} ({@code string}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Name extends ExtensionModel {
        private String value;
    }
}
