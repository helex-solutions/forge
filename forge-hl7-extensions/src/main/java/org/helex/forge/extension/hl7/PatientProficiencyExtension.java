package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Coding;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Proficiency level of the communication.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/patient-proficiency}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/patient-proficiency")
public class PatientProficiencyExtension extends ExtensionModel {

    /** {@code extension[level]} (0..1) — value[x] = {@code Coding}. */
    private Level level;
    /** {@code extension[type]} (0..*) — value[x] = {@code Coding}. */
    private Type type;

    /** {@code extension[level].value[x]} ({@code Coding}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Level extends ExtensionModel {
        private Coding value;
    }

    /** {@code extension[type].value[x]} ({@code Coding}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Type extends ExtensionModel {
        private Coding value;
    }
}
