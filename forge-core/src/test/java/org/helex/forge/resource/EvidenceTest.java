package org.helex.forge.resource;

import static org.assertj.core.api.Assertions.assertThat;

import java.math.BigDecimal;
import java.util.List;
import org.helex.forge.Fixtures;
import org.helex.forge.datatype.Annotation;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.datatype.Coding;
import org.helex.forge.datatype.Quantity;
import org.helex.forge.datatype.Range;
import org.helex.forge.datatype.Reference;
import org.helex.forge.jackson.ForgeMapper;
import org.helex.forge.registry.ForgeRegistry;
import org.helex.forge.validation.TerminologyClient;
import org.helex.forge.validation.ValidationError;
import org.helex.forge.validator.ForgeValidator;
import org.junit.jupiter.api.Test;

/**
 * Round-trip of the typed R5 {@link Evidence} against spec examples, the {@link Evidences} PICO /
 * GRADE factories, and the cnl-0 / citeAs[x] invariants.
 */
class EvidenceTest {

    private static final ForgeValidator VALIDATOR = new ForgeValidator(new ForgeRegistry(), TerminologyClient.NOOP);

    @Test
    void strokeMetaAnalysisExampleRoundTripsVariablesStatisticAndCertainty() {
        Evidence.R5 ev = Fixtures.assertRoundTrip(
                "evidence-example-stroke-0-3-alteplase-vs-no-alteplase-mRS3-6.json", Evidence.R5.class);

        assertThat(ev.getUrl())
                .isEqualTo("http://hl7.org/fhir/Evidence/example-stroke-0-3-alteplase-vs-no-alteplase-mRS3-6");
        assertThat(ev.getName()).isEqualTo("EffectOfAlteplaseVsNoAlteplaseOnMRS36At90DaysInStroke03HoursPrior");
        assertThat(ev.getStatus()).isEqualTo("draft");
        assertThat(ev.getRelatedArtifact().get(0).getType()).isEqualTo("citation");
        assertThat(ev.getRelatedArtifact().get(0).getDocument().getUrl())
                .isEqualTo("https://doi.org/10.1002/14651858.CD000213.pub3");

        assertThat(ev.getVariableDefinition())
                .extracting(v -> v.getVariableRole().getCoding().get(0).getCode())
                .containsExactly("population", "measuredVariable", "exposure", "referenceExposure");
        Evidence.R5.VariableDefinition population = ev.getVariableDefinition().get(0);
        assertThat(population.getObserved().getReference())
                .isEqualTo("EvidenceVariable/Wardlaw2014Analysis1.16.3EvidenceSet");
        assertThat(population.getIntended().getReference()).isEqualTo("Group/AcuteIschemicStroke0-3Hours");
        assertThat(population.getIntended().getType()).isEqualTo("Group");
        assertThat(ev.getSynthesisType().getCoding().get(0).getCode()).isEqualTo("std-MA");
        assertThat(ev.getStudyDesign().get(0).getCoding().get(0).getCode()).isEqualTo("SEVCO:01003");

        Evidence.R5.Statistic stat = ev.getStatistic().get(0);
        assertThat(stat.getStatisticType().getCoding().get(0).getDisplay()).isEqualTo("Odds Ratio");
        assertThat(stat.getQuantity().getValue()).isEqualByComparingTo("0.65");
        assertThat(stat.getNumberOfEvents()).isEqualTo(1137);
        assertThat(stat.getSampleSize().getNumberOfStudies()).isEqualTo(6);
        assertThat(stat.getSampleSize().getNumberOfParticipants()).isEqualTo(1779);
        assertThat(stat.getAttributeEstimate()).hasSize(3);
        Evidence.R5.Statistic.AttributeEstimate ci = stat.getAttributeEstimate().get(0);
        assertThat(ci.getType().getCoding().get(0).getDisplay()).isEqualTo("Confidence interval");
        assertThat(ci.getLevel()).isEqualByComparingTo("0.95");
        assertThat(ci.getRange().getLow().getValue()).isEqualByComparingTo("0.54");
        assertThat(ci.getRange().getHigh().getValue()).isEqualByComparingTo("0.8");
        assertThat(stat.getAttributeEstimate().get(1).getQuantity().getValue()).isEqualByComparingTo("0.000023");
        assertThat(stat.getAttributeEstimate().get(2).getQuantity().getUnit()).isEqualTo("%");

        Evidence.R5.Certainty overall = ev.getCertainty().get(0);
        assertThat(overall.getType().getCoding().get(0).getCode()).isEqualTo("Overall");
        assertThat(overall.getRating().getCoding().get(0).getCode()).isEqualTo("moderate");
        assertThat(overall.getSubcomponent())
                .extracting(c -> c.getType().getCoding().get(0).getCode())
                .containsExactly("PublicationBias", "Inconsistency", "Imprecision", "Indirectness", "RiskOfBias");
        Evidence.R5.Certainty riskOfBias = overall.getSubcomponent().get(4);
        assertThat(riskOfBias.getRating().getCoding().get(0).getCode()).isEqualTo("serious-concern");
        assertThat(riskOfBias.getNote().get(0).getText()).startsWith("results largely influenced by");
        assertThat(Evidences.overallRating(ev)).contains("moderate");
        assertThat(VALIDATOR.validate(ev, "")).isEmpty();
    }

    @Test
    void astralExampleRoundTripsDirectnessAndSampleSizeNote() {
        Evidence.R5 ev =
                Fixtures.assertRoundTrip("evidence-example-ASTRAL-12-alteplase-mRS3-6.json", Evidence.R5.class);

        assertThat(ev.getName()).isEqualTo("RiskOfMRS36At90DaysAfterAlteplaseForStrokeIfASTRALScore12");
        Evidence.R5.VariableDefinition outcome = ev.getVariableDefinition().get(1);
        assertThat(outcome.getVariableRole().getCoding().get(0).getCode()).isEqualTo("measuredVariable");
        assertThat(outcome.getDirectnessMatch().getCoding().get(0).getCode()).isEqualTo("high");
        assertThat(outcome.getDescription()).startsWith("functionally dependent or dead");
        assertThat(ev.getVariableDefinition()
                        .get(2)
                        .getDirectnessMatch()
                        .getCoding()
                        .get(0)
                        .getCode())
                .isEqualTo("exact");

        Evidence.R5.Statistic stat = ev.getStatistic().get(0);
        assertThat(stat.getDescription()).isEqualTo("5.3% risk");
        assertThat(stat.getStatisticType().getText()).isEqualTo("derived proportion");
        assertThat(stat.getQuantity().getValue()).isEqualByComparingTo("0.0525");
        assertThat(stat.getSampleSize().getNumberOfParticipants()).isEqualTo(36131);
        assertThat(stat.getSampleSize().getNote().get(0).getText()).startsWith("number of participants");
        assertThat(Evidences.overallRating(ev)).contains("high");
        assertThat(ev.getCertainty().get(0).getSubcomponent()).hasSize(5);
        assertThat(VALIDATOR.validate(ev, "")).isEmpty();
    }

    @Test
    void r5OnlySlotsAndModelCharacteristicRoundTrip() {
        Evidence.R5 ev = new Evidence.R5()
                .setUrl("http://example.org/Evidence/e1")
                .setStatus("active")
                .setVersionAlgorithmString("semver")
                .setCiteAsReference(new Reference("Citation", "c1"))
                .setCopyrightLabel("CC-BY-4.0")
                .setAssertion("Screening reduces mortality.")
                .addNote(new Annotation().setText("source quote"))
                .addStudyDesign(new CodeableConcept().setText("randomized"))
                .addVariableDefinition(Evidences.population(
                        new Reference("EvidenceVariable", "observed"), new Reference("EvidenceVariable", "intended")))
                .addStatistic(new Evidence.R5.Statistic()
                        .setStatisticType(new CodeableConcept().setText("relative risk"))
                        .setQuantity(new Quantity().setValue(new BigDecimal("0.80")))
                        .setNumberAffected(12)
                        .setSampleSize(new Evidence.R5.Statistic.SampleSize()
                                .setNumberOfStudies(3)
                                .setNumberOfParticipants(1200)
                                .setKnownDataCount(1100))
                        .addAttributeEstimate(new Evidence.R5.Statistic.AttributeEstimate()
                                .setLevel(new BigDecimal("0.95"))
                                .setRange(new Range()
                                        .setLow(new Quantity().setValue(new BigDecimal("0.70")))
                                        .setHigh(new Quantity().setValue(new BigDecimal("0.92"))))
                                .addAttributeEstimate(
                                        new Evidence.R5.Statistic.AttributeEstimate().setDescription("nested")))
                        .addModelCharacteristic(new Evidence.R5.Statistic.ModelCharacteristic()
                                .setCode(new CodeableConcept().setText("adjusted"))
                                .setValue(new Quantity().setValue(new BigDecimal("1")))
                                .addVariable(new Evidence.R5.Statistic.ModelCharacteristic.Variable()
                                        .setVariableDefinition(new Reference("EvidenceVariable", "age"))
                                        .setHandling("continuous")
                                        .addValueCategory(new CodeableConcept().setText("adults"))
                                        .addValueQuantity(new Quantity().setValue(new BigDecimal("18")))
                                        .addValueRange(
                                                new Range().setLow(new Quantity().setValue(new BigDecimal("18")))))))
                .addCertainty(Evidences.gradeCertainty("low")
                        .setRater("panel")
                        .addSubcomponent(Evidences.gradeSubcomponent("Imprecision", "serious-concern")));

        String json = ForgeMapper.toJson(ev);
        assertThat(json)
                .contains("\"versionAlgorithmString\":\"semver\"")
                .contains("\"citeAsReference\"")
                .contains("\"copyrightLabel\":\"CC-BY-4.0\"")
                .contains("\"assertion\"")
                .contains("\"modelCharacteristic\"")
                .contains("\"knownDataCount\":1100")
                .contains("\"rater\":\"panel\"")
                .doesNotContain("exposureBackground");
        Evidence.R5 back = ForgeMapper.fromJson(json, Evidence.R5.class);
        assertThat(back.getCiteAsReference().getReference()).isEqualTo("Citation/c1");
        Evidence.R5.Statistic stat = back.getStatistic().get(0);
        assertThat(stat.getNumberAffected()).isEqualTo(12);
        assertThat(stat.getAttributeEstimate()
                        .get(0)
                        .getAttributeEstimate()
                        .get(0)
                        .getDescription())
                .isEqualTo("nested");
        Evidence.R5.Statistic.ModelCharacteristic.Variable variable =
                stat.getModelCharacteristic().get(0).getVariable().get(0);
        assertThat(variable.getVariableDefinition().getReference()).isEqualTo("EvidenceVariable/age");
        assertThat(variable.getHandling()).isEqualTo("continuous");
        assertThat(variable.getValueRange().get(0).getLow().getValue()).isEqualByComparingTo("18");
        assertThat(back.getCertainty()
                        .get(0)
                        .getSubcomponent()
                        .get(0)
                        .getType()
                        .getCoding()
                        .get(0)
                        .getCode())
                .isEqualTo("Imprecision");
        assertThat(ForgeMapper.toJson(back)).isEqualTo(json);
        assertThat(VALIDATOR.validate(back, "")).isEmpty();
    }

    @Test
    void factoriesBuildThePicoRolesAndGradeCertainty() {
        Reference observed = new Reference("EvidenceVariable", "studied");
        Reference intended = new Reference("Group", "targeted");

        assertThat(Evidences.population(observed, intended)
                        .getVariableRole()
                        .getCoding()
                        .get(0))
                .extracting(Coding::getSystem, Coding::getCode)
                .containsExactly(Evidences.VARIABLE_ROLE_SYSTEM, "population");
        assertThat(Evidences.exposure(observed, intended)
                        .getVariableRole()
                        .getCoding()
                        .get(0)
                        .getCode())
                .isEqualTo("exposure");
        assertThat(Evidences.referenceExposure(observed, intended)
                        .getVariableRole()
                        .getCoding()
                        .get(0)
                        .getCode())
                .isEqualTo("referenceExposure");
        Evidence.R5.VariableDefinition outcome =
                Evidences.measuredVariable(observed, intended).setDirectnessMatch(Evidences.directness("moderate"));
        assertThat(outcome.getVariableRole().getCoding().get(0).getCode()).isEqualTo("measuredVariable");
        assertThat(outcome.getObserved()).isSameAs(observed);
        assertThat(outcome.getIntended()).isSameAs(intended);
        assertThat(outcome.getDirectnessMatch().getCoding().get(0))
                .extracting(Coding::getSystem, Coding::getCode)
                .containsExactly(Evidences.DIRECTNESS_SYSTEM, "moderate");

        Evidence.R5.Certainty overall = Evidences.gradeCertainty("very-low")
                .addSubcomponent(Evidences.gradeSubcomponent("RiskOfBias", "very-serious-concern"))
                .addSubcomponent(Evidences.gradeSubcomponent("Indirectness", "no-concern"));
        assertThat(overall.getType().getCoding().get(0))
                .extracting(Coding::getSystem, Coding::getCode)
                .containsExactly(Evidences.CERTAINTY_TYPE_SYSTEM, "Overall");
        assertThat(overall.getRating().getCoding().get(0))
                .extracting(Coding::getSystem, Coding::getCode)
                .containsExactly(Evidences.CERTAINTY_RATING_SYSTEM, "very-low");
        assertThat(overall.getSubcomponent())
                .extracting(c -> c.getRating().getCoding().get(0).getCode())
                .containsExactly("very-serious-concern", "no-concern");

        Evidence.R5 ev = new Evidence.R5().setStatus("draft").addCertainty(overall);
        assertThat(Evidences.overallRating(ev)).contains("very-low");
        assertThat(Evidences.overallRating(new Evidence.R5())).isEmpty();
        assertThat(Evidences.overallRating(
                        new Evidence.R5().addCertainty(Evidences.gradeSubcomponent("RiskOfBias", "no-concern"))))
                .isEmpty();
    }

    @Test
    void nameRegexIsCnl0AndCiteAsIsOneSlot() {
        Evidence.R5 ev = new Evidence.R5().setStatus("draft").setName("not a machine name");
        assertThat(ev.validate(null)).extracting(ValidationError::code).containsExactly("cnl-0");
        assertThat(new Evidence.R5().setName("MachineName_1").validate(null)).isEmpty();

        Evidence.R5 both = new Evidence.R5()
                .setStatus("draft")
                .setCiteAsReference(new Reference("Citation", "c1"))
                .setCiteAsMarkdown("Doe J. 2020.");
        List<ValidationError> errors = VALIDATOR.validate(both, "");
        assertThat(errors).extracting(ValidationError::code).containsExactly("citeAs-choice");
        assertThat(errors).extracting(ValidationError::path).containsExactly("citeAs");
    }
}
