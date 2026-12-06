package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.datatype.Period;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * The patient's legal status as citizen of a country.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/patient-citizenship}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/patient-citizenship")
public class PatientCitizenshipExtension extends ExtensionModel {

    /** {@code extension[code]} (0..1) — value[x] = {@code CodeableConcept}. */
    private Code code;
    /** {@code extension[period]} (0..1) — value[x] = {@code Period}. */
    private Period period;

    /** {@code extension[code].value[x]} ({@code CodeableConcept}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Code extends ExtensionModel {
        private CodeableConcept value;
    }

    /** {@code extension[period].value[x]} ({@code Period}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Period extends ExtensionModel {
        private Period value;
    }
}
