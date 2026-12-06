package org.helex.forge.resource;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.helex.forge.jackson.ForgeMapper;
import org.junit.jupiter.api.Test;

/**
 * Round-trip + factory invariants for the typed {@link Questionnaire.Item} and its companion
 * {@link QuestionnaireItems} helpers.
 */
class QuestionnaireItemTest {

    @Test
    void booleanItemRoundTrips() throws Exception {
        Questionnaire.R5 q = new Questionnaire.R5()
                .setUrl("http://example.org/q1")
                .setStatus("active")
                .setName("smoke")
                .setItem(List.of(QuestionnaireItems.booleanItem("q1")
                        .setText("Allergies?")
                        .setRequired(true)));
        String json = ForgeMapper.instance().writeValueAsString(q);
        Questionnaire.R5 back = ForgeMapper.instance().readValue(json, Questionnaire.R5.class);
        assertThat(back.getItem()).hasSize(1);
        Questionnaire.R5.Item item = back.getItem().get(0);
        assertThat(item.getLinkId()).isEqualTo("q1");
        assertThat(item.getType()).isEqualTo("boolean");
        assertThat(item.getText()).isEqualTo("Allergies?");
        assertThat(item.getRequired()).isTrue();
    }

    @Test
    void codingFactoryEmitsOptionsOnly() {
        Questionnaire.R5.Item it = QuestionnaireItems.coding("q1.2", "http://example.org/vs/eek-freq|2.0.0");
        assertThat(it.getType()).isEqualTo("coding");
        assertThat(it.getAnswerConstraint()).isEqualTo("optionsOnly");
        assertThat(it.getAnswerValueSet()).isEqualTo("http://example.org/vs/eek-freq|2.0.0");
        assertThat(it.getRepeats()).isNull();
    }

    @Test
    void codingListFactorySetsRepeats() {
        Questionnaire.R5.Item it = QuestionnaireItems.codingList("q2", "http://example.org/vs/symptoms");
        assertThat(it.getType()).isEqualTo("coding");
        assertThat(it.getAnswerConstraint()).isEqualTo("optionsOnly");
        assertThat(it.getRepeats()).isTrue();
    }

    @Test
    void openCodingFactoryEmitsOptionsOrType() {
        Questionnaire.R5.Item it = QuestionnaireItems.openCoding("q3", "http://example.org/vs/meds");
        assertThat(it.getType()).isEqualTo("coding");
        assertThat(it.getAnswerConstraint()).isEqualTo("optionsOrType");
        assertThat(it.getRepeats()).isNull();
    }

    @Test
    void groupNestedItemsRoundTrip() throws Exception {
        Questionnaire.R5.Item child = QuestionnaireItems.text("c1").setText("Street");
        Questionnaire.R5.Item grp =
                QuestionnaireItems.group("g1", List.of(child)).setText("Demographics");
        Questionnaire.R5 q = new Questionnaire.R5()
                .setUrl("http://example.org/q2")
                .setStatus("active")
                .setItem(List.of(grp));
        String json = ForgeMapper.instance().writeValueAsString(q);
        Questionnaire.R5 back = ForgeMapper.instance().readValue(json, Questionnaire.R5.class);
        assertThat(back.getItem().get(0).getType()).isEqualTo("group");
        assertThat(back.getItem().get(0).getItem()).hasSize(1);
        assertThat(back.getItem().get(0).getItem().get(0).getType()).isEqualTo("string");
    }

    @Test
    void referenceFactoryEmitsReference() {
        Questionnaire.R5.Item it = QuestionnaireItems.reference("q4");
        assertThat(it.getType()).isEqualTo("reference");
        assertThat(it.getAnswerValueSet()).isNull();
    }

    @Test
    void enableWhenAnswerOptionInitialRoundTrip() throws Exception {
        org.helex.forge.datatype.Coding never = new org.helex.forge.datatype.Coding()
                .setSystem("https://helex.org/fhir/CodeSystem/q-fas")
                .setCode("never")
                .setDisplay("Never");
        Questionnaire.R5.Item.AnswerOption option = QuestionnaireItems.answerOption(never)
                .setInitialSelected(true)
                .addExtension(
                        new org.helex.forge.datatype.Extension("http://hl7.org/fhir/StructureDefinition/ordinalValue")
                                .setValueDecimal(new java.math.BigDecimal("1")));
        Questionnaire.R5.Item q1 = new Questionnaire.R5.Item()
                .setLinkId("q1")
                .setType("coding")
                .setAnswerConstraint("optionsOnly")
                .setAnswerOption(List.of(option))
                .setInitial(List.of(QuestionnaireItems.initial(never)));
        Questionnaire.R5.Item q2 = QuestionnaireItems.longText("q2")
                .setEnableWhen(List.of(QuestionnaireItems.enableWhen("q1", "=", never)))
                .setEnableBehavior("all")
                .addExtension(new org.helex.forge.datatype.Extension(
                                "http://hl7.org/fhir/uv/sdc/StructureDefinition/sdc-questionnaire-calculatedExpression")
                        .setValueExpression(new org.helex.forge.datatype.Expression()
                                .setLanguage("text/fhirpath")
                                .setExpression("%resource.item.where(linkId='q1').answer.value.weight()")));
        Questionnaire.R5 q = new Questionnaire.R5()
                .setUrl("http://example.org/fas")
                .setStatus("active")
                .setName("fas")
                .setItem(List.of(q1, q2));

        String json = ForgeMapper.instance().writeValueAsString(q);
        assertThat(json).contains("\"enableWhen\"").contains("\"answerOption\"").contains("\"initial\"");
        assertThat(json).contains("\"valueExpression\"").contains("\"initialSelected\":true");
        assertThat(json).doesNotContain("modifierExtension");

        Questionnaire.R5 back = ForgeMapper.instance().readValue(json, Questionnaire.R5.class);
        Questionnaire.R5.Item b1 = back.getItem().get(0);
        assertThat(b1.getAnswerOption()).hasSize(1);
        assertThat(b1.getAnswerOption().get(0).getValueCoding().getCode()).isEqualTo("never");
        assertThat(b1.getAnswerOption().get(0).getInitialSelected()).isTrue();
        assertThat(b1.getAnswerOption().get(0).getExtension("http://hl7.org/fhir/StructureDefinition/ordinalValue"))
                .isPresent()
                .get()
                .extracting(org.helex.forge.datatype.Extension::getValueDecimal)
                .isEqualTo(new java.math.BigDecimal("1"));
        assertThat(b1.getInitial().get(0).getValueCoding().getCode()).isEqualTo("never");
        Questionnaire.R5.Item b2 = back.getItem().get(1);
        assertThat(b2.getEnableWhen()).hasSize(1);
        assertThat(b2.getEnableWhen().get(0).getQuestion()).isEqualTo("q1");
        assertThat(b2.getEnableWhen().get(0).getOperator()).isEqualTo("=");
        assertThat(b2.getEnableWhen().get(0).getAnswerCoding().getCode()).isEqualTo("never");
        org.helex.forge.datatype.Extension calc = b2.getExtension(
                        "http://hl7.org/fhir/uv/sdc/StructureDefinition/sdc-questionnaire-calculatedExpression")
                .orElseThrow();
        assertThat(calc.getValueExpression().getLanguage()).isEqualTo("text/fhirpath");
        assertThat(calc.validate(null)).isEmpty();
    }

    @Test
    void extensionWithTwoValueSlotsFailsExt1() {
        org.helex.forge.datatype.Extension ext = new org.helex.forge.datatype.Extension("http://x")
                .setValueString("a")
                .setValueExpression(new org.helex.forge.datatype.Expression().setExpression("1"));
        assertThat(ext.validate(null)).extracting("code").contains("ext-1");
    }
}
