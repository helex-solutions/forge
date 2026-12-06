package org.helex.forge.extension.helex;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Composite default value for a profile-driven Questionnaire item (DOCQ.06 § Default value).
 *
 * <p>A repeating complex extension — one instance per addressable sub-element of a profile-bound
 * item that the author gave an authoring-time default. Applied as
 * {@code Questionnaire.item.extension[helex-questionnaire-item-initial-component]} with two nested
 * sub-extensions (DOCQ.06 OQ-5 — nested, not a JSON blob, so external validators see each value):
 *
 * <ul>
 *   <li>{@code path} (1..1 string) — the FHIRPath element inside the profile, e.g.
 *       {@code Observation.component:systolic.value[x]}.
 *   <li>{@code value} (1..1 value[x]) — the typed default ({@code valueInteger} / {@code valueString}
 *       / {@code valueBoolean} / {@code valueCoding} / {@code valueQuantity} / …).
 * </ul>
 *
 * <p>Renderers without Helex support ignore the extension and show no default — the safe
 * degradation (DOCQ.06 BT-16). Canonical URL:
 * {@code https://helex.org/fhir/StructureDefinition/helex-questionnaire-item-initial-component}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "https://helex.org/fhir/StructureDefinition/helex-questionnaire-item-initial-component")
public class QuestionnaireItemInitialComponentExtension extends ExtensionModel {

    private Path path;
    private Value value;

    /** {@code extension[path].valueString} — FHIRPath element the default applies to. */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Path extends ExtensionModel {
        /** FHIR {@code valueString}. */
        private String value;
    }

    /** {@code extension[value].value[x]} — the typed default; polymorphic per the element datatype. */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Value extends ExtensionModel {
        /** FHIR {@code value[x]} — primitive or complex (Coding / Quantity) per the bound element. */
        private Object value;
    }
}
