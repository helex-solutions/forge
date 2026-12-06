package org.helex.forge.resource;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import org.helex.forge.Fixtures;
import org.helex.forge.datatype.Annotation;
import org.helex.forge.datatype.Attachment;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.datatype.Coding;
import org.helex.forge.datatype.Identifier;
import org.helex.forge.datatype.Period;
import org.helex.forge.datatype.Reference;
import org.helex.forge.jackson.ForgeMapper;
import org.helex.forge.registry.ForgeRegistry;
import org.helex.forge.validation.TerminologyClient;
import org.helex.forge.validation.ValidationError;
import org.helex.forge.validator.ForgeValidator;
import org.junit.jupiter.api.Test;

/**
 * Round-trip of the typed R5 {@link Citation} against the spec example, the {@link Citations}
 * DOI / PMID factories, and the cnl-0 invariant.
 */
class CitationTest {

    private static final ForgeValidator VALIDATOR = new ForgeValidator(new ForgeRegistry(), TerminologyClient.NOOP);

    @Test
    void datasetExampleRoundTripsTheCitedArtifactTree() {
        Citation.R5 c = Fixtures.assertRoundTrip("citation-example-research-doi.json", Citation.R5.class);

        assertThat(c.getName()).isEqualTo("NInFEACitation");
        assertThat(c.getStatus()).isEqualTo("active");
        assertThat(c.getDate().getYear()).isEqualTo(2021);
        assertThat(c.getIdentifier().get(0).getType().getText()).isEqualTo("FEvIR Object Identifier");
        assertThat(c.getSummary()).hasSize(2);
        assertThat(c.getSummary().get(0).getStyle().getText()).isEqualTo("as reported on PhysioNet");
        assertThat(c.getSummary().get(1).getStyle().getCoding().get(0).getCode())
                .isEqualTo("comppub");
        assertThat(c.getSummary().get(1).getText()).startsWith("NInFEA: Non-Invasive");

        Citation.CitedArtifact artifact = c.getCitedArtifact();
        assertThat(Citations.doi(c)).contains("10.13026/c4n5-3b04");
        assertThat(Citations.pmid(c)).isEmpty();
        assertThat(artifact.getRelatedIdentifier().get(0).getValue()).isEqualTo("10.1038/s41597-021-00811-3");
        assertThat(artifact.getDateAccessed().getMonthValue()).isEqualTo(3);
        assertThat(artifact.getVersion().getValue()).isEqualTo("1.0.0");
        assertThat(artifact.getTitle().get(0).getType().get(0).getText()).isEqualTo("primary-human-use");
        assertThat(artifact.getTitle().get(0).getLanguage().getCoding().get(0).getCode())
                .isEqualTo("en");
        assertThat(artifact.getTitle().get(0).getText()).startsWith("NInFEA: Non-Invasive Multimodal");
        assertThat(artifact.getAbstractText()).hasSize(1);
        assertThat(artifact.getAbstractText()
                        .get(0)
                        .getType()
                        .getCoding()
                        .get(0)
                        .getCode())
                .isEqualTo("primary-human-use");
        assertThat(artifact.getAbstractText().get(0).getText()).startsWith("The development of algorithms");
        assertThat(artifact.getRelatesTo())
                .extracting(Citation.CitedArtifact.RelatesTo::getType)
                .containsExactly("derived-from", "depends-on");
        assertThat(artifact.getRelatesTo().get(0).getDocument().getUrl())
                .isEqualTo("https://doi.org/10.1038/s41597-021-00811-3");
        assertThat(artifact.getRelatesTo().get(1).getDisplay()).isEqualTo("Experimental Factor Ontology");

        Citation.CitedArtifact.PublicationForm form =
                artifact.getPublicationForm().get(0);
        assertThat(form.getPublishedIn().getType().getCoding().get(0).getCode()).isEqualTo("D019991");
        assertThat(form.getPublishedIn().getTitle()).isEqualTo("PhysioNet");
        assertThat(form.getPublishedIn().getPublisher().getDisplay())
                .isEqualTo("MIT Laboratory for Computational Physiology");
        assertThat(form.getArticleDate().getYear()).isEqualTo(2020);
        assertThat(form.getLanguage().get(0).getCoding().get(0).getCode()).isEqualTo("en");
        assertThat(form.getCopyright()).startsWith("https://physionet.org");

        assertThat(artifact.getWebLocation()).hasSize(5);
        assertThat(artifact.getWebLocation().get(4).getClassifier().get(0).getText())
                .isEqualTo("DOI-for-metadata");
        assertThat(artifact.getWebLocation()
                        .get(0)
                        .getClassifier()
                        .get(0)
                        .getCoding()
                        .get(0)
                        .getCode())
                .isEqualTo("webpage");
        assertThat(artifact.getWebLocation()
                        .get(1)
                        .getClassifier()
                        .get(0)
                        .getCoding()
                        .get(0)
                        .getCode())
                .isEqualTo("doi-based");
        assertThat(artifact.getWebLocation().get(0).getUrl()).isEqualTo("https://physionet.org/content/ninfea/1.0.0/");
        assertThat(artifact.getClassification()
                        .get(0)
                        .getClassifier()
                        .get(1)
                        .getCoding()
                        .get(0)
                        .getCode())
                .isEqualTo("D064886");
        assertThat(artifact.getClassification().get(1).getType().getText()).isEqualTo("topic");
        Citation.CitedArtifact.Contributorship.Summary authors =
                artifact.getContributorship().getSummary().get(0);
        assertThat(authors.getType().getCoding().get(0).getCode()).isEqualTo("author-string");
        assertThat(authors.getSource().getText()).isEqualTo("copied-from-article");
        assertThat(authors.getValue()).startsWith("Danilo Pani, Eleonora Sulas");
        assertThat(VALIDATOR.validate(c, "")).isEmpty();
    }

    @Test
    void abstractFieldIsBoundToTheWireNameAbstract() {
        Citation.R5 c = new Citation.R5()
                .setStatus("active")
                .setCitedArtifact(new Citation.CitedArtifact()
                        .addAbstract(new Citation.CitedArtifact.Abstract()
                                .setText("Background: …")
                                .setCopyright("CC-BY")));
        String json = ForgeMapper.toJson(c);
        assertThat(json).contains("\"abstract\":[{").doesNotContain("abstractText");
        Citation.R5 back = ForgeMapper.fromJson(json, Citation.R5.class);
        assertThat(back.getCitedArtifact().getAbstractText().get(0).getText()).isEqualTo("Background: …");
        assertThat(ForgeMapper.toJson(back)).isEqualTo(json);
    }

    @Test
    void doiAndPmidFactoriesProduceTheIdentifierAndSummaryShape() {
        String text = "Doe J, Roe R. Screening for hypertension. J Med. 2020;12(3):45-52.";
        Citation.R5 doi = Citations.fromDoi("10.1000/xyz123", text).setStatus("draft");

        assertThat(doi.getStatus()).isEqualTo("draft");
        assertThat(doi.getCitedArtifact().getIdentifier()).hasSize(1);
        assertThat(doi.getCitedArtifact().getIdentifier().get(0))
                .extracting(Identifier::getSystem, Identifier::getValue)
                .containsExactly(Citations.DOI_SYSTEM, "10.1000/xyz123");
        assertThat(doi.getCitedArtifact().getTitle().get(0).getText()).isEqualTo(text);
        assertThat(doi.getSummary().get(0).getText()).isEqualTo(text);
        assertThat(Citations.doi(doi)).contains("10.1000/xyz123");
        assertThat(Citations.pmid(doi)).isEmpty();

        Citation.R5 pmid = Citations.fromPmid("31234567", text).setStatus("active");
        assertThat(pmid.getCitedArtifact().getIdentifier().get(0))
                .extracting(Identifier::getSystem, Identifier::getValue)
                .containsExactly(Citations.PMID_SYSTEM, "31234567");
        assertThat(Citations.pmid(pmid)).contains("31234567");
        assertThat(Citations.doi(pmid)).isEmpty();

        pmid.getCitedArtifact().addIdentifier(new Identifier(Citations.DOI_SYSTEM, "10.1000/abc"));
        assertThat(Citations.doi(pmid)).contains("10.1000/abc");
        assertThat(Citations.doi(null)).isEmpty();
        assertThat(Citations.doi(new Citation.R5())).isEmpty();
        assertThat(Citations.fromDoi("10.1000/no-text", null).getSummary()).isNull();

        String json = ForgeMapper.toJson(doi);
        assertThat(json)
                .contains(
                        "\"citedArtifact\":{\"identifier\":[{\"system\":\"https://doi.org\",\"value\":\"10.1000/xyz123\"}]")
                .contains("\"summary\":[{\"text\":");
        Citation.R5 back = ForgeMapper.fromJson(json, Citation.R5.class);
        assertThat(Citations.doi(back)).contains("10.1000/xyz123");
        assertThat(ForgeMapper.toJson(back)).isEqualTo(json);
    }

    @Test
    void r5OnlySlotsAndContributorshipRoundTrip() {
        Citation.R5 c = Citations.fromPmid("1", "ref")
                .setStatus("active")
                .setVersionAlgorithmString("semver")
                .setCopyrightLabel("CC-BY-4.0")
                .addNote(new Annotation().setText("DOI not verified by this server"))
                .addCurrentState(new CodeableConcept().setText("published"))
                .addStatusDate(new Citation.StatusDate()
                        .setActivity(new CodeableConcept().setText("published"))
                        .setActual(true)
                        .setPeriod(new Period().setStart(OffsetDateTime.of(2020, 5, 1, 0, 0, 0, 0, ZoneOffset.UTC))))
                .addClassification(new Citation.Classification()
                        .setType(new CodeableConcept().setText("knowledge-artifact-type"))
                        .addClassifier(new CodeableConcept().setText("guideline")));
        c.getCitedArtifact()
                .setPart(new Citation.CitedArtifact.Part()
                        .setType(new CodeableConcept().setText("figure"))
                        .setValue("3")
                        .setBaseCitation(new Reference("Citation", "whole")))
                .addRelatesTo(new Citation.CitedArtifact.RelatesTo()
                        .setType("cite-as")
                        .setResource("http://example.org/Citation/canonical")
                        .setDocument(new Attachment().setUrl("https://doi.org/10.1000/xyz")))
                .addPublicationForm(new Citation.CitedArtifact.PublicationForm()
                        .setPublishedIn(new Citation.CitedArtifact.PublicationForm.PublishedIn()
                                .setTitle("J Med")
                                .addIdentifier(new Identifier("urn:issn", "1234-5678")))
                        .setVolume("12")
                        .setIssue("3")
                        .setPageString("45-52")
                        .setFirstPage("45")
                        .setLastPage("52")
                        .setPublicationDateText("Spring 2020")
                        .setPublicationDateSeason("Spring"))
                .addWebLocation(new Citation.CitedArtifact.WebLocation().setUrl("https://example.org/paper"))
                .addClassification(new Citation.CitedArtifact.CitedClassification()
                        .addArtifactAssessment(new Reference("ArtifactAssessment", "a1")))
                .setContributorship(new Citation.CitedArtifact.Contributorship()
                        .setComplete(true)
                        .addEntry(new Citation.CitedArtifact.Contributorship.Entry()
                                .setContributor(new Reference().setDisplay("Jane Doe"))
                                .setForenameInitials("J")
                                .addAffiliation(new Reference().setDisplay("Example University"))
                                .addContributionType(new CodeableConcept(new Coding("writing-original-draft")))
                                .setCorrespondingContact(true)
                                .setRankingOrder(1)
                                .addContributionInstance(
                                        new Citation.CitedArtifact.Contributorship.Entry.ContributionInstance()
                                                .setType(new CodeableConcept().setText("submitted"))
                                                .setTime(OffsetDateTime.of(2020, 1, 2, 3, 4, 5, 0, ZoneOffset.UTC))))
                        .addSummary(new Citation.CitedArtifact.Contributorship.Summary().setValue("Doe J")))
                .addNote(new Annotation().setText("artifact note"));

        String json = ForgeMapper.toJson(c);
        assertThat(json)
                .contains("\"versionAlgorithmString\":\"semver\"")
                .contains("\"copyrightLabel\":\"CC-BY-4.0\"")
                .contains("\"statusDate\"")
                .contains("\"part\":{")
                .contains("\"resource\":\"http://example.org/Citation/canonical\"")
                .contains("\"pageString\":\"45-52\"")
                .contains("\"rankingOrder\":1")
                .contains("\"time\":\"2020-01-02T03:04:05Z\"");
        Citation.R5 back = ForgeMapper.fromJson(json, Citation.R5.class);
        assertThat(back.getStatusDate().get(0).getPeriod().getStart().getYear()).isEqualTo(2020);
        assertThat(back.getClassification().get(0).getClassifier().get(0).getText())
                .isEqualTo("guideline");
        Citation.CitedArtifact artifact = back.getCitedArtifact();
        assertThat(artifact.getPart().getBaseCitation().getReference()).isEqualTo("Citation/whole");
        assertThat(artifact.getPublicationForm()
                        .get(0)
                        .getPublishedIn()
                        .getIdentifier()
                        .get(0)
                        .getValue())
                .isEqualTo("1234-5678");
        assertThat(artifact.getClassification()
                        .get(0)
                        .getArtifactAssessment()
                        .get(0)
                        .getReference())
                .isEqualTo("ArtifactAssessment/a1");
        Citation.CitedArtifact.Contributorship.Entry entry =
                artifact.getContributorship().getEntry().get(0);
        assertThat(entry.getContributor().getDisplay()).isEqualTo("Jane Doe");
        assertThat(entry.getContributionType().get(0).getCoding().get(0).getCode())
                .isEqualTo("writing-original-draft");
        assertThat(entry.getContributionInstance().get(0).getTime().getDayOfMonth())
                .isEqualTo(2);
        assertThat(artifact.getContributorship().getSummary().get(0).getValue()).isEqualTo("Doe J");
        assertThat(ForgeMapper.toJson(back)).isEqualTo(json);
        assertThat(VALIDATOR.validate(back, "")).isEmpty();
    }

    @Test
    void nameRegexIsCnl0() {
        Citation.R5 c = new Citation.R5().setStatus("draft").setName("not a machine name");
        assertThat(c.validate(null)).extracting(ValidationError::code).containsExactly("cnl-0");
        assertThat(new Citation.R5().setName("MachineName_1").validate(null)).isEmpty();
    }
}
