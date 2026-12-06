package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.datatype.Period;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Dates for study registration activities.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/researchStudy-studyRegistration}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/researchStudy-studyRegistration")
public class ResearchStudyStudyRegistrationExtension extends ExtensionModel {

    /** {@code extension[activity]} (1..1) — value[x] = {@code CodeableConcept}. */
    private Activity activity;
    /** {@code extension[actual]} (0..1) — value[x] = {@code boolean}. */
    private Actual actual;
    /** {@code extension[period]} (0..1) — value[x] = {@code Period}. */
    private Period period;

    /** {@code extension[activity].value[x]} ({@code CodeableConcept}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Activity extends ExtensionModel {
        private CodeableConcept value;
    }

    /** {@code extension[actual].value[x]} ({@code boolean}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Actual extends ExtensionModel {
        private Boolean value;
    }

    /** {@code extension[period].value[x]} ({@code Period}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Period extends ExtensionModel {
        private Period value;
    }
}
