package org.helex.forge.extension.helex;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Questionnaire item date-precision — HelexEMR extension carrying the author-chosen rendering
 * precision for a {@code date} / {@code dateTime} Questionnaire item (DOCQ.06 § Presentation).
 *
 * <p>Applied as {@code Questionnaire.item.extension[helex-questionnaire-date-precision].valueCode}
 * with one of {@code year | year-month | full | with-seconds}. Carries the non-standard date
 * precisions that have no FHIR {@code questionnaire-itemControl} equivalent; standard item-control
 * codes use the HL7 extension instead (DOCQ.06 § FHIR encoding).
 *
 * <p>Canonical URL:
 * {@code https://helex.org/fhir/StructureDefinition/helex-questionnaire-date-precision}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "https://helex.org/fhir/StructureDefinition/helex-questionnaire-date-precision")
public class QuestionnaireDatePrecisionExtension extends ExtensionModel {

    /** FHIR {@code valueCode} — {@code year | year-month | full | with-seconds}. */
    private String value;
}
