package org.helex.forge.resource;

import static org.assertj.core.api.Assertions.assertThat;

import java.nio.charset.StandardCharsets;
import java.util.Base64;
import org.helex.forge.Fixtures;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.datatype.Coding;
import org.helex.forge.datatype.ParameterDefinition;
import org.helex.forge.datatype.Reference;
import org.helex.forge.jackson.ForgeMapper;
import org.junit.jupiter.api.Test;

/** Round-trip of the typed R5 {@link Library} against the spec example, and the {@link Libraries} factory. */
class LibraryTest {

    @Test
    void chlamydiaExampleRoundTrips() {
        Library.R5 lib = Fixtures.assertRoundTrip("library-example.json", Library.R5.class);

        assertThat(lib.getIdentifier().get(0).getValue()).isEqualTo("ChlamydiaScreening_Common");
        assertThat(lib.getVersion()).isEqualTo("2.0.0");
        assertThat(lib.getName()).isEqualTo("ChlamydiaScreeningCommonLibrary");
        assertThat(lib.getStatus()).isEqualTo("draft");
        assertThat(lib.getType().getCoding().get(0).getCode()).isEqualTo("logic-library");
        assertThat(lib.getDate().getYear()).isEqualTo(2015);
        assertThat(lib.getRelatedArtifact().get(0).getResource())
                .isEqualTo("http://hl7.org/fhir/Library/library-quick-model-definition");
        assertThat(lib.getDataRequirement().get(0).getType()).isEqualTo("Condition");
        assertThat(lib.getDataRequirement().get(0).getCodeFilter().get(0).getValueSet())
                .isEqualTo("urn:oid:2.16.840.1.113883.3.464.1003.111.12.1006");
        assertThat(lib.getContent().get(0).getContentType()).isEqualTo("text/cql");
        assertThat(Libraries.cqlText(lib)).isPresent().get().asString().startsWith("library ChlamydiaScreening_Common");
    }

    @Test
    void cqlFactoryProducesBase64TextCqlContent() {
        String cql = "library Hypertension version '1.0.0'\nusing FHIR version '4.0.1'\ndefine \"Is Adult\": true";
        Library.R5 lib =
                Libraries.cql("http://example.org/Library/hypertension", cql).setStatus("active");

        assertThat(lib.getUrl()).isEqualTo("http://example.org/Library/hypertension");
        assertThat(lib.getType().getCoding().get(0).getSystem()).isEqualTo(Libraries.LIBRARY_TYPE_SYSTEM);
        assertThat(lib.getType().getCoding().get(0).getCode()).isEqualTo("logic-library");
        assertThat(lib.getContent()).hasSize(1);
        assertThat(lib.getContent().get(0).getContentType()).isEqualTo("text/cql");
        assertThat(lib.getContent().get(0).getData())
                .isEqualTo(Base64.getEncoder().encodeToString(cql.getBytes(StandardCharsets.UTF_8)));
        assertThat(Libraries.cqlText(lib)).contains(cql);

        String json = ForgeMapper.toJson(lib);
        Library.R5 back = ForgeMapper.fromJson(json, Library.R5.class);
        assertThat(Libraries.cqlText(back)).contains(cql);
        assertThat(ForgeMapper.toJson(back)).isEqualTo(json);
    }

    @Test
    void r5OnlySlotsRoundTrip() {
        Library.R5 lib = Libraries.cql("http://example.org/Library/x", "define X: 1")
                .setStatus("draft")
                .setVersionAlgorithmCoding(new Coding().setCode("semver"))
                .setSubjectReference(new Reference("Group", "adults"))
                .setCopyrightLabel("CC-BY-4.0")
                .addParameter(new ParameterDefinition()
                        .setName("Patient")
                        .setUse("in")
                        .setType("Patient"));
        lib.setSubjectCodeableConcept(new CodeableConcept().setText("Adults"));

        String json = ForgeMapper.toJson(lib);
        assertThat(json)
                .contains("\"versionAlgorithmCoding\"")
                .contains("\"subjectReference\"")
                .contains("\"subjectCodeableConcept\"")
                .contains("\"copyrightLabel\":\"CC-BY-4.0\"")
                .contains("\"parameter\"");
        Library.R5 back = ForgeMapper.fromJson(json, Library.R5.class);
        assertThat(back.getSubjectReference().getReference()).isEqualTo("Group/adults");
        assertThat(back.getParameter().get(0).getUse()).isEqualTo("in");
        assertThat(ForgeMapper.toJson(back)).isEqualTo(json);
    }
}
