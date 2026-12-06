package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.datatype.Period;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * A Sex Parameter for Clinical Use is a parameter that provides guidance on how a recipient should apply settings or reference ranges that are derived from observable information such as an organ inventory, recent hormone lab tests, genetic testing, menstrual status, obstetric history, etc.. This property is intended for use in clinical decision making, and indicates that treatment or diagnostic tests should consider best practices associated with the relevant reference population. When exchangi
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/patient-sexParameterForClinicalUse}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/patient-sexParameterForClinicalUse")
public class PatientSexParameterForClinicalUseExtension extends ExtensionModel {

    /** {@code extension[value]} (1..1) — value[x] = {@code CodeableConcept}. */
    private Value value;
    /** {@code extension[period]} (0..1) — value[x] = {@code Period}. */
    private Period period;
    /** {@code extension[comment]} (0..1) — value[x] = {@code string}. */
    private Comment comment;
    /** {@code extension[supportingInfo]} (0..1) — value[x] = {@code CodeableConcept}. */
    private SupportingInfo supportingInfo;

    /** {@code extension[value].value[x]} ({@code CodeableConcept}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Value extends ExtensionModel {
        private CodeableConcept value;
    }

    /** {@code extension[period].value[x]} ({@code Period}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Period extends ExtensionModel {
        private Period value;
    }

    /** {@code extension[comment].value[x]} ({@code string}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Comment extends ExtensionModel {
        private String value;
    }

    /** {@code extension[supportingInfo].value[x]} ({@code CodeableConcept}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class SupportingInfo extends ExtensionModel {
        private CodeableConcept value;
    }
}
