package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Additional metadata in identifier elements for terminology resources.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/terminology-resource-identifier-metadata}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/terminology-resource-identifier-metadata")
public class TerminologyResourceIdentifierMetadataExtension extends ExtensionModel {

    /** {@code extension[preferred]} (0..1) — value[x] = {@code boolean}. */
    private Preferred preferred;
    /** {@code extension[authoritative]} (0..1) — value[x] = {@code boolean}. */
    private Authoritative authoritative;
    /** {@code extension[comment]} (0..1) — value[x] = {@code string}. */
    private Comment comment;

    /** {@code extension[preferred].value[x]} ({@code boolean}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Preferred extends ExtensionModel {
        private Boolean value;
    }

    /** {@code extension[authoritative].value[x]} ({@code boolean}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Authoritative extends ExtensionModel {
        private Boolean value;
    }

    /** {@code extension[comment].value[x]} ({@code string}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Comment extends ExtensionModel {
        private String value;
    }
}
