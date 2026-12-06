package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Target and actual numbers of sites for a study.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/researchStudy-siteRecruitment}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/researchStudy-siteRecruitment")
public class ResearchStudySiteRecruitmentExtension extends ExtensionModel {

    /** {@code extension[targetNumber]} (0..1) — value[x] = {@code unsignedInt}. */
    private TargetNumber targetNumber;
    /** {@code extension[actualNumber]} (0..1) — value[x] = {@code unsignedInt}. */
    private ActualNumber actualNumber;
    /** {@code extension[eligibility]} (0..1) — value[x] = {@code markdown}. */
    private Eligibility eligibility;

    /** {@code extension[targetNumber].value[x]} ({@code unsignedInt}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class TargetNumber extends ExtensionModel {
        private Integer value;
    }

    /** {@code extension[actualNumber].value[x]} ({@code unsignedInt}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class ActualNumber extends ExtensionModel {
        private Integer value;
    }

    /** {@code extension[eligibility].value[x]} ({@code markdown}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Eligibility extends ExtensionModel {
        private String value;
    }
}
