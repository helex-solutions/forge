package org.helex.forge.resource;

import static org.assertj.core.api.Assertions.assertThat;

import java.math.BigDecimal;
import java.util.List;
import org.helex.forge.Fixtures;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.datatype.Quantity;
import org.helex.forge.datatype.Reference;
import org.helex.forge.datatype.RelatedArtifact;
import org.helex.forge.jackson.ForgeMapper;
import org.helex.forge.registry.ForgeRegistry;
import org.helex.forge.validation.TerminologyClient;
import org.helex.forge.validation.ValidationError;
import org.helex.forge.validator.ForgeValidator;
import org.junit.jupiter.api.Test;

/**
 * Round-trip of the typed R5 {@link ArtifactAssessment} content tree against spec examples, and
 * the citeAs[x] / artifact[x] choice invariants.
 */
class ArtifactAssessmentTest {

    private static final ForgeValidator VALIDATOR = new ForgeValidator(new ForgeRegistry(), TerminologyClient.NOOP);

    @Test
    void certaintyRatingExampleRoundTripsArtifactReferenceAndComponents() {
        ArtifactAssessment.R5 aa = Fixtures.assertRoundTrip(
                "artifactassessment-example-certainty-rating.json", ArtifactAssessment.R5.class);

        assertThat(aa.getIdentifier().get(0).getValue()).isEqualTo("27756");
        assertThat(aa.getDate().getYear()).isEqualTo(2021);
        assertThat(aa.getCopyright()).startsWith("https://creativecommons.org");
        assertThat(aa.getArtifactReference().getReference()).isEqualTo("Evidence/18812");
        assertThat(aa.getArtifactReference().getType()).isEqualTo("Evidence");
        assertThat(aa.getArtifactCanonical()).isNull();

        ArtifactAssessment.R5.Content overall = aa.getContent().get(0);
        assertThat(overall.getInformationType()).isEqualTo("rating");
        assertThat(overall.getSummary()).startsWith("serious concerns with risk of bias");
        assertThat(overall.getType().getCoding().get(0).getCode()).isEqualTo("Overall");
        assertThat(overall.getClassifier().get(0).getCoding().get(0).getCode()).isEqualTo("very-low");
        assertThat(overall.getAuthor().getDisplay()).isEqualTo("Brian S. Alper");
        assertThat(overall.getFreeToShare()).isTrue();
        assertThat(overall.getComponent())
                .extracting(c -> c.getType().getCoding().get(0).getCode())
                .contains("RiskOfBias");
        assertThat(overall.getComponent()
                        .get(0)
                        .getClassifier()
                        .get(0)
                        .getCoding()
                        .get(0)
                        .getCode())
                .isEqualTo("serious-concern");
        assertThat(VALIDATOR.validate(aa, "")).isEmpty();
    }

    @Test
    void riskOfBiasExampleRoundTripsArtifactCanonicalAndDeepNesting() {
        ArtifactAssessment.R5 aa =
                Fixtures.assertRoundTrip("artifactassessment-risk-of-bias-example.json", ArtifactAssessment.R5.class);

        assertThat(aa.getArtifactCanonical()).isEqualTo("http://fevir.net/resources/Evidence/7637");
        assertThat(aa.getArtifactReference()).isNull();
        assertThat(aa.getLastReviewDate().getMonthValue()).isEqualTo(8);
        assertThat(aa.getContent()).hasSize(2);
        ArtifactAssessment.R5.Content riskOfBias = aa.getContent().get(0);
        assertThat(riskOfBias.getType().getCoding().get(0).getCode()).isEqualTo("RiskOfBias");
        assertThat(riskOfBias.getType().getCoding().get(0).getUserSelected()).isTrue();
        assertThat(riskOfBias.getComponent()).hasSize(6);
        ArtifactAssessment.R5.Content selection = riskOfBias.getComponent().get(0);
        assertThat(selection.getType().getText()).isEqualTo("Selection Bias");
        assertThat(selection.getSummary()).startsWith("Inclusion of suspected COVID-19");
        assertThat(selection.getComponent()).hasSize(1);
        ArtifactAssessment.R5.Content confounding = riskOfBias.getComponent().get(1);
        assertThat(confounding.getType().getText()).isEqualTo("Confounding Covariate Bias");
        assertThat(confounding.getComponent()).hasSize(5);
        assertThat(confounding.getComponent().get(3).getComponent()).hasSize(2);
        assertThat(VALIDATOR.validate(aa, "")).isEmpty();
    }

    @Test
    void r5FinalSlotsRoundTrip() {
        ArtifactAssessment.R5 aa = new ArtifactAssessment.R5()
                .setTitle("Review of recommendation 1")
                .setCiteAsMarkdown("Panel review, 2026")
                .setArtifactUri("http://example.org/PlanDefinition/g1/recommendation/r1")
                .setWorkflowStatus("triaged")
                .setDisposition("persuasive-with-modification")
                .addContent(new ArtifactAssessment.R5.Content()
                        .setInformationType("change-request")
                        .setSummary("Lower the threshold")
                        .setQuantity(new Quantity().setValue(new BigDecimal("4")))
                        .setAuthor(new Reference("Practitioner", "p1"))
                        .addPath("PlanDefinition.action[0].condition[0]")
                        .addRelatedArtifact(
                                new RelatedArtifact().setType("citation").setCitation("Doe 2020"))
                        .setFreeToShare(false)
                        .addComponent(new ArtifactAssessment.R5.Content()
                                .setInformationType("comment")
                                .setSummary("agreed")
                                .addClassifier(new CodeableConcept().setText("editorial"))));

        String json = ForgeMapper.toJson(aa);
        assertThat(json)
                .contains("\"citeAsMarkdown\":\"Panel review, 2026\"")
                .contains("\"artifactUri\"")
                .contains("\"workflowStatus\":\"triaged\"")
                .contains("\"disposition\":\"persuasive-with-modification\"")
                .contains("\"path\":[\"PlanDefinition.action[0].condition[0]\"]")
                .contains("\"freeToShare\":false")
                .doesNotContain("relatesTo")
                .doesNotContain("\"citeAs\"");
        ArtifactAssessment.R5 back = ForgeMapper.fromJson(json, ArtifactAssessment.R5.class);
        ArtifactAssessment.R5.Content content = back.getContent().get(0);
        assertThat(content.getQuantity().getValue()).isEqualByComparingTo("4");
        assertThat(content.getAuthor().getReference()).isEqualTo("Practitioner/p1");
        assertThat(content.getRelatedArtifact().get(0).getCitation()).isEqualTo("Doe 2020");
        assertThat(content.getComponent().get(0).getClassifier().get(0).getText())
                .isEqualTo("editorial");
        assertThat(ForgeMapper.toJson(back)).isEqualTo(json);
        assertThat(VALIDATOR.validate(back, "")).isEmpty();
    }

    @Test
    void citeAsAndArtifactAreOneSlotEach() {
        ArtifactAssessment.R5 aa = new ArtifactAssessment.R5()
                .setCiteAsReference(new Reference("Citation", "c1"))
                .setCiteAsMarkdown("Doe 2020")
                .setArtifactReference(new Reference("Evidence", "e1"))
                .setArtifactCanonical("http://example.org/Evidence/e1");
        List<ValidationError> errors = VALIDATOR.validate(aa, "");
        assertThat(errors)
                .extracting(ValidationError::code)
                .containsExactlyInAnyOrder("citeAs-choice", "artifact-choice");
        assertThat(errors).extracting(ValidationError::path).containsExactlyInAnyOrder("citeAs", "artifact");
        assertThat(new ArtifactAssessment.R5()
                        .setArtifactReference(new Reference("Evidence", "e1"))
                        .validate(null))
                .isEmpty();
    }
}
