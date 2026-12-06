package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * The 'substanceExposureRisk' extension is a structured and more flexible alternative to AllergyIntolerance.code for making positive or negative allergy or intolerance statements. This extension provides the capability to make "no known allergy" (or "no risk of adverse reaction") statements regarding any coded substance/product (including cases when a pre-coordinated "no allergy to x" concept for that substance/product does not exist). If the 'substanceExposureRisk' extension is present, the Aller
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/allergyintolerance-substanceExposureRisk}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/allergyintolerance-substanceExposureRisk")
public class AllergyintoleranceSubstanceExposureRiskExtension extends ExtensionModel {

    /** {@code extension[substance]} (1..1) — value[x] = {@code CodeableConcept}. */
    private Substance substance;
    /** {@code extension[exposureRisk]} (1..1) — value[x] = {@code CodeableConcept}. */
    private ExposureRisk exposureRisk;

    /** {@code extension[substance].value[x]} ({@code CodeableConcept}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Substance extends ExtensionModel {
        private CodeableConcept value;
    }

    /** {@code extension[exposureRisk].value[x]} ({@code CodeableConcept}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class ExposureRisk extends ExtensionModel {
        private CodeableConcept value;
    }
}
