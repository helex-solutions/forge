package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Specifies a term and its associated definition.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/cqf-definitionTerm}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/cqf-definitionTerm")
public class CqfDefinitionTermExtension extends ExtensionModel {

    /** {@code extension[term]} (1..1) — value[x] = {@code string}. */
    private Term term;
    /** {@code extension[definition]} (1..1) — value[x] = {@code markdown}. */
    private Definition definition;

    /** {@code extension[term].value[x]} ({@code string}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Term extends ExtensionModel {
        private String value;
    }

    /** {@code extension[definition].value[x]} ({@code markdown}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Definition extends ExtensionModel {
        private String value;
    }
}
