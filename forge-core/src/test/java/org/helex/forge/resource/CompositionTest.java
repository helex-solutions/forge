package org.helex.forge.resource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.groups.Tuple.tuple;

import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.List;
import org.helex.forge.Fixtures;
import org.helex.forge.datatype.Annotation;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.datatype.CodeableReference;
import org.helex.forge.datatype.Coding;
import org.helex.forge.datatype.Identifier;
import org.helex.forge.datatype.Narrative;
import org.helex.forge.datatype.Period;
import org.helex.forge.datatype.Reference;
import org.helex.forge.datatype.RelatedArtifact;
import org.helex.forge.datatype.UsageContext;
import org.helex.forge.jackson.ForgeMapper;
import org.helex.forge.registry.ForgeRegistry;
import org.helex.forge.validation.TerminologyClient;
import org.helex.forge.validation.ValidationError;
import org.helex.forge.validator.ForgeValidator;
import org.junit.jupiter.api.Test;

/**
 * Round-trip of the typed R5 {@link Composition} against spec examples, the {@link Compositions}
 * document / section factories, and the cmp-1 / cmp-2 / versionAlgorithm[x] invariants.
 */
class CompositionTest {

    private static final ForgeValidator VALIDATOR = new ForgeValidator(new ForgeRegistry(), TerminologyClient.NOOP);

    private static final OffsetDateTime DATE = OffsetDateTime.of(2026, 9, 13, 12, 0, 0, 0, ZoneOffset.UTC);

    @Test
    void consultNoteExampleRoundTripsHeaderRelatesToEventAndSections() {
        Composition.R5 c = Fixtures.assertRoundTrip("composition-example.json", Composition.R5.class);

        assertThat(c.getIdentifier().get(0).getValue()).isEqualTo("1");
        assertThat(c.getStatus()).isEqualTo("final");
        assertThat(c.getType().getCoding().get(0).getCode()).isEqualTo("11488-4");
        assertThat(c.getCategory().get(0).getCoding().get(0).getCode()).isEqualTo("LP173421-1");
        assertThat(c.getSubject()).extracting(Reference::getReference).containsExactly("Patient/xcda");
        assertThat(c.getEncounter().getReference()).isEqualTo("Encounter/xcda");
        assertThat(c.getDate()).isEqualTo(OffsetDateTime.parse("2012-01-04T09:10:14Z"));
        assertThat(c.getAuthor().get(0).getDisplay()).isEqualTo("Harold Hippocrates, MD");
        assertThat(c.getTitle()).isEqualTo("Consultation Note");

        Composition.R5.Attester attester = c.getAttester().get(0);
        assertThat(attester.getMode().getCoding().get(0).getCode()).isEqualTo("legal");
        assertThat(attester.getTime()).isEqualTo(OffsetDateTime.parse("2012-01-04T09:10:14Z"));
        assertThat(attester.getParty().getReference()).isEqualTo("Practitioner/xcda-author");
        assertThat(c.getCustodian().getDisplay()).isEqualTo("Good Health Clinic");

        assertThat(c.getRelatesTo()).extracting(RelatedArtifact::getType).containsExactly("replaces", "appends");
        assertThat(c.getRelatesTo().get(0).getResourceReference().getReference())
                .isEqualTo("Composition/old-example");
        assertThat(c.getRelatesTo()
                        .get(1)
                        .getResourceReference()
                        .getIdentifier()
                        .getValue())
                .isEqualTo("ABC123");

        Composition.R5.Event event = c.getEvent().get(0);
        assertThat(event.getPeriod().getStart()).isEqualTo(OffsetDateTime.parse("2010-07-18T00:00:00Z"));
        assertThat(event.getDetail().get(0).getConcept().getCoding().get(0).getCode())
                .isEqualTo("HEALTHREC");
        assertThat(event.getDetail().get(0).getReference().getReference()).isEqualTo("Observation/example");

        assertThat(c.getSection()).hasSize(2);
        Composition.R5.Section history = c.getSection().get(0);
        assertThat(history.getTitle()).isEqualTo("History of present illness");
        assertThat(history.getCode().getCoding().get(0).getCode()).isEqualTo("11348-0");
        assertThat(history.getText().getStatus()).isEqualTo("generated");
        assertThat(history.getText().getDiv()).contains("Burnt Ear");
        assertThat(history.getOrderedBy().getCoding().get(0).getCode()).isEqualTo("event-date");
        assertThat(history.getEntry())
                .extracting(Reference::getReference)
                .containsExactly("Condition/stroke", "Condition/example", "Condition/example2");
        Composition.R5.Section family = c.getSection().get(1);
        assertThat(family.getEntry()).isNull();
        assertThat(family.getEmptyReason().getCoding().get(0).getCode()).isEqualTo("withheld");
        assertThat(Compositions.findSection(c, "10157-6")).containsSame(family);
        assertThat(VALIDATOR.validate(c, "")).isEmpty();
    }

    @Test
    void neonatalDischargeExampleRoundTripsNarrativeOnlySections() {
        Composition.R5 c = Fixtures.assertRoundTrip("composition-example-mixed.json", Composition.R5.class);

        assertThat(c.getType().getCoding().get(0).getCode()).isEqualTo("78418-1");
        assertThat(c.getSubject().get(0).getDisplay()).isEqualTo("Tahlia Smith");
        assertThat(c.getDate()).isEqualTo(OffsetDateTime.parse("2018-10-30T05:56:04Z"));
        assertThat(c.getSection())
                .extracting(s -> s.getCode().getCoding().get(0).getCode())
                .containsExactly("newborn", "mother");
        assertThat(c.getSection()).allSatisfy(s -> {
            assertThat(s.getText().getDiv()).contains("(snip)");
            assertThat(s.getEntry()).isNull();
            assertThat(s.getSection()).isNull();
        });
        assertThat(VALIDATOR.validate(c, "")).isEmpty();
    }

    @Test
    void r5OnlySlotsAndNestedSectionsRoundTrip() {
        Composition.R5 c = new Composition.R5()
                .setUrl("http://example.org/Composition/guideline-1")
                .addIdentifier(new Identifier("http://example.org/ids", "g-1"))
                .setVersion("1.0.0")
                .setStatus("final")
                .setType(Compositions.loinc(Compositions.GUIDELINE_TYPE, "Guideline"))
                .addSubject(new Reference("Group", "adults"))
                .setDate(DATE)
                .addUseContext(new UsageContext())
                .addAuthor(new Reference("Organization", "panel"))
                .setName("Guideline1")
                .setTitle("Guideline 1")
                .addNote(new Annotation().setText("draft note"))
                .addAttester(
                        Compositions.attester(Compositions.MODE_OFFICIAL, new Reference("Organization", "panel"), DATE))
                .addRelatesTo(new RelatedArtifact()
                        .setType("derived-from")
                        .setResourceReference(new Reference("Composition", "guideline-0")))
                .addEvent(new Composition.R5.Event()
                        .setPeriod(new Period().setStart(DATE))
                        .addDetail(new CodeableReference(new CodeableConcept().setText("review"))))
                .addSection(Compositions.section(
                                "Recommendations",
                                Compositions.loinc(Compositions.RECOMMENDATIONS_SECTION, "Instructions"))
                        .addAuthor(new Reference("Practitioner", "chair"))
                        .setFocus(new Reference("Group", "adults"))
                        .addSection(Compositions.section(
                                "Screening",
                                new CodeableConcept().setText("screening"),
                                new Reference("PlanDefinition", "rec-1")))
                        .addSection(Compositions.emptySection(
                                "Treatment",
                                new CodeableConcept().setText("treatment"),
                                "notstarted",
                                "<div xmlns=\"http://www.w3.org/1999/xhtml\">Not started</div>")));

        String json = ForgeMapper.toJson(c);
        assertThat(json)
                .contains("\"url\":\"http://example.org/Composition/guideline-1\"")
                .contains("\"name\":\"Guideline1\"")
                .contains("\"useContext\"")
                .contains("\"note\"")
                .contains("\"focus\"")
                .doesNotContain("confidentiality");
        Composition.R5 back = ForgeMapper.fromJson(json, Composition.R5.class);
        assertThat(back.getSubject().get(0).getReference()).isEqualTo("Group/adults");
        assertThat(back.getAttester().get(0).getMode().getCoding().get(0).getSystem())
                .isEqualTo(Compositions.ATTESTATION_MODE_SYSTEM);
        Composition.R5.Section recommendations = back.getSection().get(0);
        assertThat(recommendations.getAuthor().get(0).getReference()).isEqualTo("Practitioner/chair");
        assertThat(recommendations.getSection()).hasSize(2);
        assertThat(recommendations.getSection().get(0).getEntry().get(0).getReference())
                .isEqualTo("PlanDefinition/rec-1");
        Composition.R5.Section treatment = recommendations.getSection().get(1);
        assertThat(treatment.getEmptyReason().getCoding().get(0))
                .extracting(Coding::getSystem, Coding::getCode)
                .containsExactly(Compositions.LIST_EMPTY_REASON_SYSTEM, "notstarted");
        assertThat(treatment.getText().getDiv()).contains("Not started");
        assertThat(Compositions.findSection(back, "screening")).isEmpty();
        assertThat(Compositions.findSection(back, Compositions.RECOMMENDATIONS_SECTION))
                .containsSame(recommendations);
        assertThat(ForgeMapper.toJson(back)).isEqualTo(json);
        assertThat(VALIDATOR.validate(back, "")).isEmpty();
    }

    @Test
    void guidelineFactoryBuildsRecommendationsAndEvidenceSections() {
        Composition.R5 g = Compositions.guideline(
                "final",
                DATE,
                "Hypertension in adults",
                new Reference("Organization", "panel"),
                List.of(new Reference("PlanDefinition", "rec-1"), new Reference("PlanDefinition", "rec-2")),
                List.of(new Reference("Evidence", "ev-1"), new Reference("Citation", "cit-1")));

        assertThat(g.getStatus()).isEqualTo("final");
        assertThat(g.getType().getCoding().get(0))
                .extracting(Coding::getSystem, Coding::getCode)
                .containsExactly(Compositions.LOINC_SYSTEM, Compositions.GUIDELINE_TYPE);
        assertThat(g.getDate()).isEqualTo(DATE);
        assertThat(g.getTitle()).isEqualTo("Hypertension in adults");
        assertThat(g.getAuthor().get(0).getReference()).isEqualTo("Organization/panel");
        assertThat(g.getSection()).hasSize(2);

        Composition.Section recommendations = Compositions.findSection(g, Compositions.RECOMMENDATIONS_SECTION)
                .orElseThrow();
        assertThat(recommendations.getTitle()).isEqualTo("Recommendations");
        assertThat(recommendations.getEntry())
                .extracting(Reference::getReference)
                .containsExactly("PlanDefinition/rec-1", "PlanDefinition/rec-2");
        assertThat(recommendations.getEmptyReason()).isNull();
        assertThat(recommendations.getText()).isNull();
        Composition.Section evidence =
                Compositions.findSection(g, Compositions.EVIDENCE_SECTION).orElseThrow();
        assertThat(evidence.getEntry())
                .extracting(Reference::getReference)
                .containsExactly("Evidence/ev-1", "Citation/cit-1");
        assertThat(VALIDATOR.validate(g, "")).isEmpty();

        Composition.R5 empty = Compositions.guideline("draft", DATE, "Empty", null, List.of(), null);
        assertThat(empty.getAuthor()).isNull();
        assertThat(empty.getSection()).allSatisfy(s -> {
            assertThat(s.getEntry()).isNull();
            assertThat(s.getEmptyReason().getCoding().get(0).getCode()).isEqualTo("unavailable");
            assertThat(s.getText().getStatus()).isEqualTo("generated");
        });
        assertThat(VALIDATOR.validate(empty, "")).isEmpty();
        assertThat(Compositions.findSection(null, "x")).isEmpty();
        assertThat(Compositions.findSection(new Composition.R5(), "x")).isEmpty();
    }

    @Test
    void sectionsNeedContentAndEmptyReasonOnlyWithoutEntries() {
        Composition.R5.Section bare = new Composition.R5.Section().setTitle("Nothing here");
        assertThat(bare.validate(null)).extracting(ValidationError::code).containsExactly("cmp-1");
        assertThat(new Composition.R5.Section()
                        .setText(new Narrative().setStatus("generated").setDiv("<div/>"))
                        .validate(null))
                .isEmpty();
        assertThat(new Composition.R5.Section().addSection(bare).validate(null)).isEmpty();

        Composition.R5.Section contradictory = new Composition.R5.Section()
                .addEntry(new Reference("Condition", "c1"))
                .setEmptyReason(new CodeableConcept(new Coding(Compositions.LIST_EMPTY_REASON_SYSTEM, "nilknown")));
        assertThat(contradictory.validate(null))
                .extracting(ValidationError::code)
                .containsExactly("cmp-2");

        Composition.R5 c = new Composition.R5()
                .setStatus("final")
                .addSection(Compositions.section("Outer", null).addSection(bare))
                .addSection(contradictory);
        List<ValidationError> errors = VALIDATOR.validate(c, "");
        assertThat(errors)
                .extracting(ValidationError::path, ValidationError::code)
                .containsExactly(tuple("section[0].section[0]", "cmp-1"), tuple("section[1].emptyReason", "cmp-2"));
    }
}
