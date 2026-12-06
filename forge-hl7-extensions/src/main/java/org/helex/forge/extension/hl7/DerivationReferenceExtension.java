package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Reference;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * References a location within a set of source text from which the discrete information described by this Resource/Element was extracted.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/derivation-reference}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/derivation-reference")
public class DerivationReferenceExtension extends ExtensionModel {

    /** {@code extension[reference]} (0..1) — value[x] = {@code Reference}. */
    private Reference reference;
    /** {@code extension[path]} (0..1) — value[x] = {@code string}. */
    private Path path;
    /** {@code extension[offset]} (0..1) — value[x] = {@code integer}. */
    private Offset offset;
    /** {@code extension[length]} (0..1) — value[x] = {@code integer}. */
    private Length length;

    /** {@code extension[reference].value[x]} ({@code Reference}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Reference extends ExtensionModel {
        private Reference value;
    }

    /** {@code extension[path].value[x]} ({@code string}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Path extends ExtensionModel {
        private String value;
    }

    /** {@code extension[offset].value[x]} ({@code integer}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Offset extends ExtensionModel {
        private Integer value;
    }

    /** {@code extension[length].value[x]} ({@code integer}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Length extends ExtensionModel {
        private Integer value;
    }
}
