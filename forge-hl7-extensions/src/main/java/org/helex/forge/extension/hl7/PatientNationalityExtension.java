package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.datatype.Period;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * The nationality of the patient.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/patient-nationality}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/patient-nationality")
public class PatientNationalityExtension extends ExtensionModel {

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
