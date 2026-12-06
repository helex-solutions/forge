package org.helex.forge.resource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.groups.Tuple.tuple;

import java.time.OffsetDateTime;
import java.util.List;
import org.helex.forge.Fixtures;
import org.helex.forge.datatype.Attachment;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.datatype.CodeableReference;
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
 * Round-trip of the typed R5 {@link DocumentReference} against spec examples, the R5-only slots,
 * and the docRef-1 / docRef-2 / content.profile.value[x] invariants.
 */
class DocumentReferenceTest {

    private static final ForgeValidator VALIDATOR = new ForgeValidator(new ForgeRegistry(), TerminologyClient.NOOP);

    @Test
    void xdsExampleRoundTripsContextAttesterRelatesToAndContent() {
        DocumentReference.R5 d = Fixtures.assertRoundTrip("documentreference-example.json", DocumentReference.R5.class);

        assertThat(d.getExtension()).hasSize(2);
        assertThat(d.getExtension().get(1).getValueReference().getReference()).isEqualTo("Patient/xcda");
        assertThat(d.getIdentifier()).extracting(i -> i.getType().getText()).containsExactly("entryUUID", "uniqueId");
        assertThat(d.getStatus()).isEqualTo("current");
        assertThat(d.getDocStatus()).isEqualTo("preliminary");
        assertThat(d.getType().getCoding().get(0).getCode()).isEqualTo("34108-1");
        assertThat(d.getCategory().get(0).getCoding().get(0).getCode()).isEqualTo("History and Physical");
        assertThat(d.getSubject().getReference()).isEqualTo("Patient/xcda");
        assertThat(d.getContext()).extracting(Reference::getReference).containsExactly("Encounter/xcda");
        assertThat(d.getEvent().get(0).getConcept().getCoding().get(0).getCode())
                .isEqualTo("T-D8200");
        assertThat(d.getFacilityType().getCoding().get(0).getCode()).isEqualTo("Outpatient");
        assertThat(d.getPracticeSetting().getCoding().get(0).getCode()).isEqualTo("General Medicine");
        assertThat(d.getPeriod().getEnd()).isEqualTo(OffsetDateTime.parse("2004-12-22T21:01:00Z"));
        assertThat(d.getDate()).isEqualTo(OffsetDateTime.parse("2005-12-23T22:43:41Z"));
        assertThat(d.getAuthor()).extracting(Reference::getReference).containsExactly("Practitioner/xcda1", "#a2");

        DocumentReference.R5.Attester attester = d.getAttester().get(0);
        assertThat(attester.getMode().getCoding().get(0).getCode()).isEqualTo("official");
        assertThat(attester.getParty().getReference()).isEqualTo("Organization/f001");
        assertThat(d.getCustodian().getReference()).isEqualTo("Organization/f001");
        DocumentReference.R5.RelatesTo relatesTo = d.getRelatesTo().get(0);
        assertThat(relatesTo.getCode().getCoding().get(0).getCode()).isEqualTo("appends");
        assertThat(relatesTo.getTarget().getReference()).isEqualTo("DocumentReference/example");
        assertThat(d.getDescription()).isEqualTo("Physical");
        assertThat(d.getSecurityLabel().get(0).getCoding().get(0).getCode()).isEqualTo("V");

        DocumentReference.R5.Content content = d.getContent().get(0);
        assertThat(content.getAttachment().getContentType()).isEqualTo("application/hl7-v3+xml");
        assertThat(content.getAttachment().getUrl())
                .isEqualTo("http://example.org/xds/mhd/Binary/07a6483f-732b-461e-86b6-edb665c45510");
        assertThat(content.getAttachment().getHash()).isEqualTo("2jmj7l5rSw0yVb/vlWAYkK/YBwk=");
        assertThat(content.getAttachment().getCreation()).isEqualTo(OffsetDateTime.parse("2005-12-23T22:35:00Z"));
        assertThat(content.getProfile().get(0).getValueCoding())
                .extracting(Coding::getSystem, Coding::getCode)
                .containsExactly("urn:oid:1.3.6.1.4.1.19376.1.2.3", "urn:ihe:pcc:handp:2008");

        // The spec example carries facilityType and practiceSetting next to an Encounter context;
        // the FHIR validator accepts it only because resolve() finds nothing. Forge reads the
        // reference's target type instead, so docRef-1 and docRef-2 fire.
        assertThat(VALIDATOR.validate(d, ""))
                .extracting(ValidationError::path, ValidationError::code)
                .containsExactly(tuple("facilityType", "docRef-1"), tuple("practiceSetting", "docRef-2"));
    }

    @Test
    void compositionPointerExampleRoundTripsMetaAndEventReference() {
        DocumentReference.R5 d =
                Fixtures.assertRoundTrip("documentreference-example-composition.json", DocumentReference.R5.class);

        assertThat(d.getMeta().getSecurity().get(0).getCode()).isEqualTo("HTEST");
        assertThat(d.getIdentifier().get(0).getSystem()).isEqualTo("http://healthintersections.com.au/test");
        assertThat(d.getType().getCoding().get(0).getDisplay()).isEqualTo("Consult note");
        assertThat(d.getSubject().getDisplay()).isEqualTo("Henry Levin the 7th");
        assertThat(d.getEvent()).hasSize(2);
        assertThat(d.getEvent().get(0).getConcept().getCoding().get(0).getCode())
                .isEqualTo("HEALTHREC");
        assertThat(d.getEvent().get(1).getReference().getReference()).isEqualTo("Observation/example");
        assertThat(d.getPeriod().getStart()).isEqualTo(OffsetDateTime.parse("2010-07-18T00:00:00Z"));
        assertThat(d.getDate()).isEqualTo(OffsetDateTime.parse("2012-01-04T09:10:14Z"));
        assertThat(d.getAttester().get(0).getMode().getCoding().get(0).getCode())
                .isEqualTo("professional");
        assertThat(d.getRelatesTo().get(0).getCode().getCoding().get(0).getCode())
                .isEqualTo("replaces");
        assertThat(d.getDescription()).startsWith("Example of a Comprehensive DocumentReference");
        assertThat(d.getContent().get(0).getAttachment().getUrl()).isEqualTo("Composition/example");
        assertThat(d.getContent().get(0).getProfile()).isNull();
        assertThat(d.getFacilityType()).isNull();
        assertThat(VALIDATOR.validate(d, "")).isEmpty();
    }

    @Test
    void r5OnlySlotsRoundTrip() {
        DocumentReference.R5 d = new DocumentReference.R5()
                .addIdentifier(new Identifier("http://example.org/docs", "d-1"))
                .setVersion("2")
                .addBasedOn(new Reference("ServiceRequest", "sr-1"))
                .setStatus("current")
                .setDocStatus("final")
                .addModality(new CodeableConcept().setText("CT"))
                .setType(new CodeableConcept().setText("guideline"))
                .addCategory(new CodeableConcept().setText("report"))
                .setSubject(new Reference("Patient", "p1"))
                .addContext(new Reference("EpisodeOfCare", "e1"))
                .addEvent(new CodeableReference(new Reference("Procedure", "pr-1")))
                .addBodySite(new CodeableReference(new CodeableConcept().setText("left knee")))
                .setFacilityType(new CodeableConcept().setText("hospital"))
                .setPracticeSetting(new CodeableConcept().setText("orthopaedics"))
                .setPeriod(new Period().setStart(OffsetDateTime.parse("2026-01-01T00:00:00Z")))
                .setDate(OffsetDateTime.parse("2026-01-02T10:00:00Z"))
                .addAuthor(new Reference("Practitioner", "dr"))
                .addAttester(new DocumentReference.R5.Attester()
                        .setMode(new CodeableConcept(new Coding(Compositions.ATTESTATION_MODE_SYSTEM, "legal")))
                        .setTime(OffsetDateTime.parse("2026-01-02T11:00:00Z"))
                        .setParty(new Reference("Practitioner", "dr")))
                .setCustodian(new Reference("Organization", "org"))
                .addRelatesTo(new DocumentReference.R5.RelatesTo()
                        .setCode(new CodeableConcept().setText("replaces"))
                        .setTarget(new Reference("DocumentReference", "d-0")))
                .setDescription("**bold**")
                .addSecurityLabel(new CodeableConcept().setText("N"))
                .addContent(new DocumentReference.R5.Content()
                        .setAttachment(new Attachment()
                                .setContentType("application/pdf")
                                .setUrl("Binary/b1"))
                        .addProfile(new DocumentReference.R5.Content.Profile()
                                .setValueUri("urn:ihe:iti:xds:2017:mimeTypeSufficient"))
                        .addProfile(new DocumentReference.R5.Content.Profile()
                                .setValueCanonical(
                                        "http://hl7.org/fhir/uv/ips/StructureDefinition/Composition-uv-ips")));

        String json = ForgeMapper.toJson(d);
        assertThat(json)
                .contains("\"version\":\"2\"")
                .contains("\"basedOn\"")
                .contains("\"modality\"")
                .contains("\"bodySite\"")
                .contains("\"attester\"")
                .contains("\"valueUri\"")
                .contains("\"valueCanonical\"")
                .doesNotContain("masterIdentifier")
                .doesNotContain("authenticator");
        DocumentReference.R5 back = ForgeMapper.fromJson(json, DocumentReference.R5.class);
        assertThat(back.getBasedOn().get(0).getReference()).isEqualTo("ServiceRequest/sr-1");
        assertThat(back.getContext().get(0).getReference()).isEqualTo("EpisodeOfCare/e1");
        assertThat(back.getEvent().get(0).getReference().getReference()).isEqualTo("Procedure/pr-1");
        assertThat(back.getBodySite().get(0).getConcept().getText()).isEqualTo("left knee");
        assertThat(back.getAttester().get(0).getTime()).isEqualTo(OffsetDateTime.parse("2026-01-02T11:00:00Z"));
        assertThat(back.getContent().get(0).getProfile())
                .extracting(
                        DocumentReference.R5.Content.Profile::getValueUri,
                        DocumentReference.R5.Content.Profile::getValueCanonical)
                .containsExactly(
                        tuple("urn:ihe:iti:xds:2017:mimeTypeSufficient", null),
                        tuple(null, "http://hl7.org/fhir/uv/ips/StructureDefinition/Composition-uv-ips"));
        assertThat(ForgeMapper.toJson(back)).isEqualTo(json);
        assertThat(VALIDATOR.validate(back, "")).isEmpty();
    }

    @Test
    void facilityTypeAndPracticeSettingNeedANonEncounterContext() {
        DocumentReference.R5 typed = new DocumentReference.R5()
                .setStatus("current")
                .addContext(new Reference().setType("Encounter").setIdentifier(new Identifier("urn:x", "1")))
                .setFacilityType(new CodeableConcept().setText("hospital"));
        assertThat(typed.validate(null)).extracting(ValidationError::code).containsExactly("docRef-1");

        DocumentReference.R5 absolute = new DocumentReference.R5()
                .setStatus("current")
                .addContext(new Reference("http://server/fhir/Encounter/1/_history/2"))
                .setPracticeSetting(new CodeableConcept().setText("cardiology"));
        assertThat(absolute.validate(null)).extracting(ValidationError::code).containsExactly("docRef-2");

        DocumentReference.R5 fine = new DocumentReference.R5()
                .setStatus("current")
                .addContext(new Reference("Appointment", "a1"))
                .addContext(new Reference("EpisodeOfCare", "Encounter"))
                .setFacilityType(new CodeableConcept().setText("hospital"))
                .setPracticeSetting(new CodeableConcept().setText("cardiology"));
        assertThat(fine.validate(null)).isEmpty();
        assertThat(new DocumentReference.R5()
                        .addContext(new Reference("Encounter", "e1"))
                        .validate(null))
                .isEmpty();
    }

    @Test
    void contentProfileCarriesExactlyOneValue() {
        DocumentReference.R5 d = new DocumentReference.R5()
                .setStatus("current")
                .addContent(new DocumentReference.R5.Content()
                        .setAttachment(new Attachment().setUrl("Binary/b1"))
                        .addProfile(new DocumentReference.R5.Content.Profile())
                        .addProfile(new DocumentReference.R5.Content.Profile()
                                .setValueCoding(new Coding("urn:x", "c"))
                                .setValueUri("urn:y"))
                        .addProfile(
                                new DocumentReference.R5.Content.Profile().setValueCoding(new Coding("urn:x", "c"))));
        List<ValidationError> errors = VALIDATOR.validate(d, "");
        assertThat(errors)
                .extracting(ValidationError::path, ValidationError::code)
                .containsExactly(
                        tuple("content[0].profile[0].value", "value-choice"),
                        tuple("content[0].profile[1].value", "value-choice"));
    }
}
