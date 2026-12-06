package org.helex.forge.resource;

import static org.assertj.core.api.Assertions.assertThat;

import java.math.BigDecimal;
import java.util.List;
import org.helex.forge.Fixtures;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.datatype.DataRequirement;
import org.helex.forge.datatype.Duration;
import org.helex.forge.datatype.Expression;
import org.helex.forge.datatype.TriggerDefinition;
import org.helex.forge.jackson.ForgeMapper;
import org.helex.forge.registry.ForgeRegistry;
import org.helex.forge.validation.TerminologyClient;
import org.helex.forge.validation.ValidationError;
import org.helex.forge.validator.ForgeValidator;
import org.junit.jupiter.api.Test;

/**
 * Round-trip of the typed R5 {@link PlanDefinition} against spec examples, the {@link
 * PlanDefinitionActions} factories, and the pld-* / cnl-0 invariants.
 */
class PlanDefinitionTest {

    private static final ForgeValidator VALIDATOR = new ForgeValidator(new ForgeRegistry(), TerminologyClient.NOOP);

    @Test
    void breastfeedingExampleRoundTripsTriggerConditionAndNestedActions() {
        PlanDefinition.R5 pd = Fixtures.assertRoundTrip(
                "plandefinition-exclusive-breastfeeding-intervention-01.json", PlanDefinition.R5.class);

        assertThat(pd.getName()).isEqualTo("ExclusiveBreastfeedingIntervention01");
        assertThat(pd.getLibrary())
                .containsExactly("http://example.org/fhir/Library/library-exclusive-breastfeeding-cds-logic");
        assertThat(pd.getRelatedArtifact().get(0).getResource())
                .isEqualTo("http://example.org/fhir/Measure/measure-exclusive-breastfeeding");

        PlanDefinition.R5.Action root = pd.getAction().get(0);
        assertThat(root.getTrigger())
                .extracting(TriggerDefinition::getType, TriggerDefinition::getName)
                .contains(org.assertj.core.groups.Tuple.tuple("named-event", "Admission"));
        assertThat(root.getTrigger()).hasSize(4);
        PlanDefinition.Action.Condition cond = root.getCondition().get(0);
        assertThat(cond.getKind()).isEqualTo("applicability");
        assertThat(cond.getExpression().getLanguage()).isEqualTo("text/cql");
        assertThat(cond.getExpression().getExpression()).isEqualTo("Should Create Assessment Order");

        assertThat(root.getAction()).hasSize(2);
        PlanDefinition.R5.Action create = root.getAction().get(0);
        assertThat(create.getTextEquivalent()).isEqualTo("Administer a breastfeeding readiness assessment.");
        assertThat(create.getType().getCoding().get(0).getCode()).isEqualTo("create");
        assertThat(create.getDynamicValue().get(0).getPath()).isEqualTo("/");
        assertThat(create.getDynamicValue().get(0).getExpression().getExpression())
                .isEqualTo("Create Breastfeeding Risk Assessment");
        assertThat(pd.allActions()).hasSize(3);
        assertThat(VALIDATOR.validate(pd, "")).isEmpty();
    }

    @Test
    void protocolExampleRoundTripsGoalTargetAndBehaviours() {
        PlanDefinition.R5 pd =
                Fixtures.assertRoundTrip("plandefinition-protocol-example.json", PlanDefinition.R5.class);

        PlanDefinition.R5.Goal goal = pd.getGoal().get(0);
        assertThat(goal.getId()).isEqualTo("reduce-bmi-ratio");
        assertThat(goal.getDescription().getText()).isEqualTo("Reduce BMI to below 25");
        assertThat(goal.getAddresses().get(0).getCoding().get(0).getCode()).isEqualTo("414916001");
        assertThat(goal.getDocumentation().get(0).getType()).isEqualTo("justification");
        PlanDefinition.R5.Goal.Target target = goal.getTarget().get(0);
        assertThat(target.getMeasure().getCoding().get(0).getCode()).isEqualTo("39156-5");
        assertThat(target.getDetailRange().getHigh().getValue()).isEqualByComparingTo("24.9");
        assertThat(target.getDue().getValue()).isEqualByComparingTo("1");
        assertThat(target.getDue().getUnit()).isEqualTo("a");

        PlanDefinition.R5.Action a = pd.getAction().get(0);
        assertThat(a.getGoalId()).containsExactly("reduce-bmi-ratio");
        assertThat(a.getRequiredBehavior()).isEqualTo("must-unless-documented");
        assertThat(a.getCardinalityBehavior()).isEqualTo("single");
        assertThat(a.getDefinitionCanonical()).isEqualTo("#procedure");
        assertThat(a.getCondition().get(0).getExpression().getDescription()).startsWith("The practitioner");
        assertThat(VALIDATOR.validate(pd, "")).isEmpty();
    }

    @Test
    void optionsExampleRoundTripsRelatedActionOffsetAndGrouping() {
        PlanDefinition.R5 pd = Fixtures.assertRoundTrip("plandefinition-options-example.json", PlanDefinition.R5.class);

        PlanDefinition.R5.Action group = pd.getAction().get(0);
        assertThat(group.getGroupingBehavior()).isEqualTo("logical-group");
        assertThat(group.getSelectionBehavior()).isEqualTo("all");
        PlanDefinition.R5.Action second = group.getAction().get(1);
        assertThat(second.getId()).isEqualTo("medication-action-2");
        PlanDefinition.R5.Action.RelatedAction rel = second.getRelatedAction().get(0);
        assertThat(rel.getTargetId()).isEqualTo("medication-action-1");
        assertThat(rel.getRelationship()).isEqualTo("after-end");
        assertThat(rel.getOffsetDuration().getValue()).isEqualByComparingTo("1");
        assertThat(rel.getOffsetDuration().getUnit()).isEqualTo("h");
        assertThat(VALIDATOR.validate(pd, "")).isEmpty();
    }

    @Test
    void r5OnlyTopLevelSlotsRoundTrip() {
        PlanDefinition.R5 pd = new PlanDefinition.R5()
                .setUrl("http://example.org/PlanDefinition/g1")
                .setStatus("active")
                .setVersionAlgorithmString("semver")
                .setSubjectCanonical("http://example.org/EvidenceVariable/adults")
                .setCopyrightLabel("CC-BY-4.0")
                .setAsNeededBoolean(true)
                .addActor(new PlanDefinition.R5.Actor()
                        .setTitle("Attending physician")
                        .addOption(new PlanDefinition.R5.Actor.Option()
                                .setType("practitioner")
                                .setRole(new CodeableConcept().setText("doctor"))));
        pd.getActor().get(0).setId("physician");
        pd.addAction(new PlanDefinition.R5.Action()
                .setTitle("Order")
                .setTimingDuration(new Duration(new BigDecimal("2"), "d"))
                .addParticipant(new PlanDefinition.R5.Action.Participant()
                        .setActorId("physician")
                        .setType("practitioner"))
                .addInput(new PlanDefinition.R5.Action.Input()
                        .setTitle("Population")
                        .setRequirement(new DataRequirement().setType("Patient")))
                .addOutput(
                        new PlanDefinition.R5.Action.Output().setTitle("Order").setRelatedData("population")));

        String json = ForgeMapper.toJson(pd);
        assertThat(json)
                .contains("\"versionAlgorithmString\":\"semver\"")
                .contains("\"subjectCanonical\"")
                .contains("\"copyrightLabel\":\"CC-BY-4.0\"")
                .contains("\"asNeededBoolean\":true")
                .contains("\"timingDuration\"")
                .contains("\"actorId\":\"physician\"");
        PlanDefinition.R5 back = ForgeMapper.fromJson(json, PlanDefinition.R5.class);
        assertThat(back.getActor().get(0).getId()).isEqualTo("physician");
        assertThat(back.getActor().get(0).getOption().get(0).getRole().getText())
                .isEqualTo("doctor");
        assertThat(back.getAction().get(0).getTimingDuration().getUnit()).isEqualTo("d");
        assertThat(back.getAction().get(0).getInput().get(0).getRequirement().getType())
                .isEqualTo("Patient");
        assertThat(back.getAction().get(0).getOutput().get(0).getRelatedData()).isEqualTo("population");
        assertThat(ForgeMapper.toJson(back)).isEqualTo(json);
        assertThat(VALIDATOR.validate(back, "")).isEmpty();
    }

    @Test
    void factoriesBuildTheGuidelineShape() {
        PlanDefinition.R5.Action rec = PlanDefinitionActions.recommendation(
                        "rec-r1", "Screen adults for hypertension", "http://example.org/PlanDefinition/r1|1.0.0")
                .addCondition(PlanDefinitionActions.applicabilityCql("Is Adult"))
                .addRelatedAction(PlanDefinitionActions.relatedAction("rec-r0", "after"));

        assertThat(rec.getId()).isEqualTo("rec-r1");
        assertThat(rec.getTitle()).isEqualTo("Screen adults for hypertension");
        assertThat(rec.getDefinitionCanonical()).isEqualTo("http://example.org/PlanDefinition/r1|1.0.0");
        assertThat(rec.getCondition().get(0).getKind()).isEqualTo("applicability");
        assertThat(rec.getCondition().get(0).getExpression().getLanguage()).isEqualTo("text/cql");
        assertThat(rec.getCondition().get(0).getExpression().getExpression()).isEqualTo("Is Adult");
        assertThat(rec.getRelatedAction().get(0).getTargetId()).isEqualTo("rec-r0");
        assertThat(rec.getRelatedAction().get(0).getRelationship()).isEqualTo("after");

        PlanDefinition.Action.Condition fp = PlanDefinitionActions.applicabilityFhirPath("Patient.birthDate < today()");
        assertThat(fp.getExpression().getLanguage()).isEqualTo("text/fhirpath");
        PlanDefinition.R5.Action.RelatedAction offset =
                PlanDefinitionActions.relatedAction("rec-r0", "after-end", new Duration(new BigDecimal("1"), "h"));
        assertThat(offset.getOffsetDuration().getUnit()).isEqualTo("h");
    }

    @Test
    void nameRegexIsCnl0() {
        PlanDefinition.R5 pd = new PlanDefinition.R5().setStatus("draft").setName("not a machine name");
        assertThat(pd.validate(null)).extracting(ValidationError::code).containsExactly("cnl-0");
        assertThat(new PlanDefinition.R5().setName("MachineName_1").validate(null))
                .isEmpty();
    }

    @Test
    void goalIdAndTargetIdMustResolve() {
        PlanDefinition.R5.Goal goal = new PlanDefinition.R5.Goal().setDescription(new CodeableConcept().setText("g"));
        goal.setId("g1");
        PlanDefinition.R5.Action a1 =
                PlanDefinitionActions.recommendation("a1", "first").addGoalId("g1");
        PlanDefinition.R5.Action a2 = PlanDefinitionActions.recommendation("a2", "second")
                .addGoalId("missing-goal")
                .addRelatedAction(PlanDefinitionActions.relatedAction("a1", "after"))
                .addRelatedAction(PlanDefinitionActions.relatedAction("missing-action", "before"));
        PlanDefinition.R5 pd = new PlanDefinition.R5()
                .setStatus("draft")
                .addGoal(goal)
                .addAction(new PlanDefinition.R5.Action()
                        .setTitle("group")
                        .addAction(a1)
                        .addAction(a2));

        List<ValidationError> errors = pd.validate(null);
        assertThat(errors).extracting(ValidationError::code).containsExactlyInAnyOrder("pld-3", "pld-4");
        assertThat(errors).extracting(ValidationError::message).anyMatch(m -> m.contains("missing-goal"));
        assertThat(errors).extracting(ValidationError::message).anyMatch(m -> m.contains("missing-action"));
    }

    @Test
    void walkerReachesActionInputAndOutputInvariants() {
        PlanDefinition.R5.Action a = new PlanDefinition.R5.Action()
                .setDefinitionCanonical("http://example.org/ActivityDefinition/x")
                .setDefinitionUri("http://example.org/x")
                .addInput(new PlanDefinition.R5.Action.Input().setTitle("neither"))
                .addOutput(new PlanDefinition.R5.Action.Output()
                        .setRequirement(new DataRequirement().setType("Observation"))
                        .setRelatedData("both"))
                .addAction(new PlanDefinition.R5.Action()
                        .setDefinitionCanonical("http://example.org/a")
                        .setDefinitionUri("http://example.org/b"));
        PlanDefinition.R5 pd = new PlanDefinition.R5().setStatus("draft").addAction(a);

        List<ValidationError> errors = VALIDATOR.validate(pd, "");
        assertThat(errors).extracting(ValidationError::code).contains("definition-choice", "pld-0", "pld-1");
        assertThat(errors.stream()
                        .filter(e -> "definition-choice".equals(e.code()))
                        .count())
                .isEqualTo(2);
        assertThat(errors).extracting(ValidationError::path).contains("action[0].input[0].requirement");
        assertThat(errors).extracting(ValidationError::path).contains("action[0].action[0].definition");
    }

    @Test
    void triggerInvariantsSurfaceThroughTheWalk() {
        PlanDefinition.R5 pd = new PlanDefinition.R5()
                .setStatus("draft")
                .addAction(new PlanDefinition.R5.Action()
                        .addTrigger(new TriggerDefinition("data-changed")
                                .setCondition(new Expression().setExpression("true"))));
        assertThat(VALIDATOR.validate(pd, "")).extracting(ValidationError::code).contains("trd-2", "trd-3");
    }
}
