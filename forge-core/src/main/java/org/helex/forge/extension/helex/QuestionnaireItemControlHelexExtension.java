package org.helex.forge.extension.helex;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.BindingStrength;
import org.helex.forge.validation.ForgeBinding;
import org.helex.forge.validation.TypeForged;

/**
 * Questionnaire item-control (HelexEMR-only codes) — the author-chosen rendering hint for codes
 * that have no FHIR {@code questionnaire-item-control} equivalent (DOCQ.06 § Presentation):
 * {@code toggle | stepper | text-box-with-unit | slider-with-unit | stepper-with-unit}.
 *
 * <p>Applied as
 * {@code Questionnaire.item.extension[helex-questionnaire-item-control].valueCode}. Standard
 * item-control codes ({@code drop-down}, {@code radio-button}, …) use the HL7
 * {@code questionnaire-itemControl} extension instead. Per DOCQ.06 OQ-2 the concept list is owned
 * by {@code tx} (extensible binding) — not hard-coded here — so tenants may extend / translate it.
 *
 * <p>Canonical URL:
 * {@code https://helex.org/fhir/StructureDefinition/helex-questionnaire-item-control}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "https://helex.org/fhir/StructureDefinition/helex-questionnaire-item-control")
public class QuestionnaireItemControlHelexExtension extends ExtensionModel {

    /**
     * FHIR {@code valueCode} — a code from the tx-owned {@code questionnaire-item-control} VS (the
     * stable canonical {@code questionnaire-item-control-vs} declares for this extension, DOCQ.06 OQ-2).
     */
    @ForgeBinding(
            valueSet = "https://tx.helex.org/fhir/ValueSet/tx/questionnaire-item-control",
            strength = BindingStrength.EXTENSIBLE)
    private String value;
}
