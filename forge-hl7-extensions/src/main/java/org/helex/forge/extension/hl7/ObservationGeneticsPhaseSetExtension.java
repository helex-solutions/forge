package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Reference;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Phase set information.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/observation-geneticsPhaseSet}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/observation-geneticsPhaseSet")
public class ObservationGeneticsPhaseSetExtension extends ExtensionModel {

    /** {@code extension[Id]} (0..1) — value[x] = {@code uri}. */
    private Id id;
    /** {@code extension[MolecularSequence]} (1..*) — value[x] = {@code Reference}. */
    private MolecularSequence molecularSequence;

    /** {@code extension[Id].value[x]} ({@code uri}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Id extends ExtensionModel {
        private String value;
    }

    /** {@code extension[MolecularSequence].value[x]} ({@code Reference}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class MolecularSequence extends ExtensionModel {
        private Reference value;
    }
}
