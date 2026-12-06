package org.helex.forge.jackson;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.math.BigDecimal;
import java.util.List;
import lombok.Getter;
import lombok.Setter;
import org.helex.forge.datatype.HumanName;
import org.helex.forge.resource.Bundle;
import org.helex.forge.resource.Observation;
import org.helex.forge.resource.OperationOutcome;
import org.helex.forge.resource.Organization;
import org.helex.forge.resource.Parameters;
import org.helex.forge.resource.Patient;
import org.helex.forge.resource.RelatedPerson;
import org.helex.forge.resource.Resource;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

/**
 * Resources inside resources — every place declared as the abstract {@link Resource} — are read
 * into the class their {@code resourceType} names and written with {@code resourceType} first; a
 * resource declared as what it is, and a top-level one, are untouched.
 */
class NestedResourceTest {

    private static final String SEARCH = "{\"resourceType\":\"Bundle\",\"type\":\"searchset\",\"total\":1,"
            + "\"entry\":["
            + "{\"fullUrl\":\"https://mpi.example/Patient/pat1\","
            + "\"resource\":{\"resourceType\":\"Patient\",\"id\":\"pat1\",\"name\":[{\"family\":\"Bambus\"}]},"
            + "\"search\":{\"mode\":\"match\",\"score\":0.50}},"
            + "{\"resource\":{\"resourceType\":\"OperationOutcome\",\"issue\":[{\"severity\":\"warning\","
            + "\"code\":\"informational\",\"details\":{\"text\":\"Patsient on surnud\"}}]},"
            + "\"search\":{\"mode\":\"outcome\"}}]}";

    // ---- read ----

    @Test
    void readsABundleEntryIntoTheClassItsResourceTypeNames() {
        Bundle.R5 bundle = ForgeMapper.fromJson(SEARCH, Bundle.R5.class);

        assertThat(bundle.getEntry()).hasSize(2);
        Bundle.Entry match = bundle.getEntry().get(0);
        assertThat(match.getFullUrl()).isEqualTo("https://mpi.example/Patient/pat1");
        assertThat(match.getSearch().getMode()).isEqualTo("match");
        assertThat(match.getSearch().getScore()).isEqualTo(new BigDecimal("0.50"));
        assertThat(match.getResource()).isExactlyInstanceOf(Patient.R5.class);
        assertThat(((Patient.R5) match.getResource()).getName())
                .extracting(HumanName::getFamily)
                .containsExactly("Bambus");

        assertThat(bundle.getEntry().get(1).getResource()).isExactlyInstanceOf(OperationOutcome.R5.class);
        OperationOutcome.R5 outcome =
                (OperationOutcome.R5) bundle.getEntry().get(1).getResource();
        assertThat(outcome.getIssue().get(0).getSeverity()).isEqualTo("warning");
        assertThat(outcome.getIssue().get(0).getDetails().getText()).isEqualTo("Patsient on surnud");
    }

    @Test
    void readsContainedResourcesAndParameterResources() {
        Observation.R5 observation = ForgeMapper.fromJson(
                "{\"contained\":[{\"resourceType\":\"RelatedPerson\",\"id\":\"eeskostja\"},"
                        + "{\"resourceType\":\"Organization\",\"id\":\"kov\",\"name\":\"Anija Vallavalitsus\"}],"
                        + "\"status\":\"final\"}",
                Observation.R5.class);
        Parameters.R5 parameters = ForgeMapper.fromJson(
                "{\"parameter\":[{\"name\":\"match\",\"part\":[{\"name\":\"issue\","
                        + "\"resource\":{\"resourceType\":\"OperationOutcome\",\"id\":\"oo\"}}]}]}",
                Parameters.R5.class);

        assertThat(observation.getContained()).hasSize(2);
        assertThat(observation.getContained().get(0)).isExactlyInstanceOf(RelatedPerson.R5.class);
        assertThat(observation.getContained().get(1)).isExactlyInstanceOf(Organization.R5.class);
        assertThat(((Organization.R5) observation.getContained().get(1)).getName())
                .isEqualTo("Anija Vallavalitsus");
        Parameters.R5.Parameter issue =
                parameters.getParameter().get(0).getPart().get(0);
        assertThat(issue.getName()).isEqualTo("issue");
        assertThat(issue.getResource()).isExactlyInstanceOf(OperationOutcome.R5.class);
        assertThat(issue.getResource().getId()).isEqualTo("oo");
    }

    @Test
    void readsAResourceWhoseResourceTypeIsNotItsFirstElement() {
        Bundle.R5 bundle = ForgeMapper.fromJson(
                "{\"entry\":[{\"resource\":{\"id\":\"pat1\",\"gender\":\"male\",\"resourceType\":\"Patient\"}}]}",
                Bundle.R5.class);

        Patient.R5 patient = (Patient.R5) bundle.getEntry().get(0).getResource();
        assertThat(patient.getId()).isEqualTo("pat1");
        assertThat(patient.getGender()).isEqualTo("male");
    }

    @Test
    void keepsADecimalOfANestedResourceExact() {
        // 1.50 and 1.5 are different FHIR decimals; a nested resource is buffered while its type is
        // looked up, and the buffer must not round-trip the number through a double.
        String json = "{\"entry\":[{\"resource\":{\"resourceType\":\"Parameters\",\"parameter\":["
                + "{\"name\":\"n\",\"valueDecimal\":1.50},"
                + "{\"name\":\"long\",\"valueDecimal\":0.12345678901234567890123}]}}]}";

        Bundle.R5 bundle = ForgeMapper.fromJson(json, Bundle.R5.class);

        Parameters.R5 nested = (Parameters.R5) bundle.getEntry().get(0).getResource();
        assertThat(nested.getParameter().get(0).getValueDecimal()).isEqualTo(new BigDecimal("1.50"));
        assertThat(ForgeMapper.toJson(bundle)).isEqualTo(json);
    }

    @Test
    void aMissingResourceTypeIsAMappingErrorThatSaysSo() {
        assertThatThrownBy(() -> ForgeMapper.instance()
                        .readValue("{\"entry\":[{\"resource\":{\"id\":\"pat1\"}}]}", Bundle.class))
                .isInstanceOf(tools.jackson.databind.DatabindException.class)
                .hasMessageContaining("Missing resourceType")
                .hasMessageContaining("Bundle$Entry[\"resource\"]");
    }

    @ParameterizedTest
    @ValueSource(
            strings = {
                "Pacient", // no such class
                "Resource", // abstract
                "DomainResource", // abstract
                "Compositions", // a class in the package that is not a resource
                "Composition$Section", // an inner class
                "../datatype/Period", // another package
                "org.helex.forge.resource.Patient", // a qualified name
                "patient", // differs in case only
                ""
            })
    void anUnknownResourceTypeIsAMappingErrorThatNamesIt(String resourceType) {
        String json = "{\"entry\":[{\"resource\":{\"resourceType\":\"" + resourceType + "\",\"id\":\"x\"}}]}";

        assertThatThrownBy(() -> ForgeMapper.instance().readValue(json, Bundle.class))
                .isInstanceOf(tools.jackson.databind.exc.InvalidTypeIdException.class)
                .hasMessageContaining("Unknown resourceType '" + resourceType + "'")
                .hasMessageContaining("Bundle$Entry[\"resource\"]");
    }

    // ---- write ----

    @Test
    void writesANestedResourceWithResourceTypeFirst() {
        Bundle.R5 bundle = new Bundle.R5()
                .setType("searchset")
                .addEntry(new Bundle.Entry()
                        .setResource(patient("pat1").setGender("male"))
                        .setSearch(new Bundle.Entry.Search().setMode("match")))
                .setIssues(new OperationOutcome.R5()
                        .addIssue(new OperationOutcome.R5.Issue()
                                .setSeverity("warning")
                                .setCode("informational")));

        assertThat(ForgeMapper.toJson(bundle))
                .isEqualTo("{\"type\":\"searchset\",\"entry\":[{\"resource\":"
                        + "{\"resourceType\":\"Patient\",\"id\":\"pat1\",\"gender\":\"male\"},"
                        + "\"search\":{\"mode\":\"match\"}}],"
                        + "\"issues\":{\"resourceType\":\"OperationOutcome\","
                        + "\"issue\":[{\"severity\":\"warning\",\"code\":\"informational\"}]}}");
    }

    @Test
    void writesContainedResourcesAndParameterResourcesWithResourceType() {
        Observation.R5 observation = new Observation.R5().setStatus("final");
        observation.setContained(
                List.of(new RelatedPerson.R5().setId("eeskostja"), new Organization.R5().setId("kov")));
        Parameters.R5 parameters = new Parameters.R5()
                .addParameter(new Parameters.R5.Parameter("match")
                        .addPart(new Parameters.R5.Parameter("issue")
                                .setResource(new OperationOutcome.R5().setId("oo"))));

        assertThat(ForgeMapper.toJson(observation))
                .isEqualTo("{\"contained\":[{\"resourceType\":\"RelatedPerson\",\"id\":\"eeskostja\"},"
                        + "{\"resourceType\":\"Organization\",\"id\":\"kov\"}],\"status\":\"final\"}");
        assertThat(ForgeMapper.toJson(parameters))
                .isEqualTo("{\"parameter\":[{\"name\":\"match\",\"part\":[{\"name\":\"issue\","
                        + "\"resource\":{\"resourceType\":\"OperationOutcome\",\"id\":\"oo\"}}]}]}");
    }

    @Test
    void leavesOutAnEmptyContainedList() {
        Observation.R5 observation = new Observation.R5().setStatus("final");
        observation.setContained(List.of());

        assertThat(ForgeMapper.toJson(observation)).isEqualTo("{\"status\":\"final\"}");
    }

    @Test
    void namesASubclassAfterTheForgeResourceItExtends() {
        Bundle.R5 bundle = new Bundle.R5().addEntry(new Bundle.Entry().setResource(new LocalPatient().setId("pat1")));

        assertThat(ForgeMapper.toJson(bundle))
                .isEqualTo("{\"entry\":[{\"resource\":{\"resourceType\":\"Patient\",\"id\":\"pat1\"}}]}");
    }

    static class LocalPatient extends Patient.R5 {}

    /** {@code setId} is declared on {@code Resource} and returns one, so it cannot open a chain. */
    private static Patient.R5 patient(String id) {
        Patient.R5 patient = new Patient.R5();
        patient.setId(id);
        return patient;
    }

    // ---- what must not change ----

    @Test
    void aTopLevelResourceIsStillWrittenWithoutResourceType() {
        assertThat(ForgeMapper.toJson(patient("pat1"))).isEqualTo("{\"id\":\"pat1\"}");
        assertThat(ForgeMapper.toJson(new Bundle.R5().setType("searchset"))).isEqualTo("{\"type\":\"searchset\"}");
    }

    @Test
    void aResourceDeclaredAsWhatItIsIsStillWrittenWithoutResourceType() {
        // The rule is keyed on the declared type, not on depth: a consumer's own wrapper or a list of
        // patients is the stored form and stays as it was.
        Holder holder = new Holder();
        holder.setPatient(patient("pat1"));
        holder.setPatients(List.of(patient("pat2")));

        assertThat(ForgeMapper.toJson(holder))
                .isEqualTo("{\"patient\":{\"id\":\"pat1\"},\"patients\":[{\"id\":\"pat2\"}]}");
        assertThat(ForgeMapper.toJson(List.of(patient("pat3")))).isEqualTo("[{\"id\":\"pat3\"}]");
        assertThat(ForgeMapper.fromJson("{\"patient\":{\"id\":\"pat1\"}}", Holder.class)
                        .getPatient()
                        .getId())
                .isEqualTo("pat1");
    }

    @Getter
    @Setter
    static class Holder {
        private Patient.R5 patient;
        private List<Patient.R5> patients;
    }

    @Test
    void aMapperWithoutForgeModuleBehavesAsBefore() throws Exception {
        // A mapper without the module, on Jackson 2's defaults and on Jackson 3's (what a Spring Boot 4
        // consumer binds with): a nested resource is written without resourceType and cannot be read,
        // exactly as in 0.30.0.
        tools.jackson.databind.json.JsonMapper jackson2 =
                tools.jackson.databind.json.JsonMapper.builderWithJackson2Defaults()
                        .changeDefaultPropertyInclusion(incl ->
                                incl.withValueInclusion(com.fasterxml.jackson.annotation.JsonInclude.Include.NON_EMPTY))
                        .disable(tools.jackson.databind.DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES)
                        .build();
        tools.jackson.databind.json.JsonMapper jackson3 = tools.jackson.databind.json.JsonMapper.builder()
                .disable(tools.jackson.databind.DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES)
                .build();
        Observation.R5 observation = new Observation.R5().setStatus("final");
        observation.setContained(List.of(new Organization.R5().setId("kov")));
        String contained = "{\"contained\":[{\"resourceType\":\"Organization\",\"id\":\"kov\"}]}";

        assertThat(jackson2.writeValueAsString(observation)).contains("\"contained\":[{\"id\":\"kov\"}]");
        assertThat(jackson3.writeValueAsString(observation))
                .contains("\"contained\":[{")
                .doesNotContain("resourceType");
        assertThatThrownBy(() -> jackson2.readValue(contained, Observation.class))
                .hasMessageContaining("abstract");
        assertThatThrownBy(() -> jackson3.readValue(contained, Observation.class))
                .hasMessageContaining("abstract");
        // ...and the typed containers themselves bind under both.
        assertThat(jackson3.readValue(
                                "{\"issue\":[{\"severity\":\"error\",\"code\":\"invalid\"}]}",
                                OperationOutcome.R5.class)
                        .getIssue()
                        .get(0)
                        .getCode())
                .isEqualTo("invalid");
    }

    // ---- the wire form ----

    @Test
    void writeResourcePutsResourceTypeFirstAndReadResourceTakesItBack() {
        String json = ForgeMapper.writeResource(patient("pat1").setGender("male"));
        Resource back = ForgeMapper.readResource(json);

        assertThat(json).isEqualTo("{\"resourceType\":\"Patient\",\"id\":\"pat1\",\"gender\":\"male\"}");
        assertThat(back).isExactlyInstanceOf(Patient.R5.class);
        assertThat(((Patient.R5) back).getGender()).isEqualTo("male");
    }

    @Test
    void readResourceReturnsWhicheverResourceTheServerSent() {
        Resource bundle = ForgeMapper.readResource(SEARCH);
        Resource outcome = ForgeMapper.readResource(
                "{\"resourceType\":\"OperationOutcome\",\"issue\":[{\"severity\":\"error\",\"code\":\"not-found\","
                        + "\"diagnostics\":\"d\",\"location\":[\"l\"],\"expression\":[\"Patient.identifier\"]}]}");

        assertThat(bundle).isExactlyInstanceOf(Bundle.R5.class);
        assertThat(((Bundle.R5) bundle).getTotal()).isEqualTo(1);
        assertThat(ForgeMapper.writeResource(bundle)).isEqualTo(SEARCH);
        assertThat(outcome).isExactlyInstanceOf(OperationOutcome.R5.class);
        OperationOutcome.R5.Issue issue =
                ((OperationOutcome.R5) outcome).getIssue().get(0);
        assertThat(issue.getCode()).isEqualTo("not-found");
        assertThat(issue.getDiagnostics()).isEqualTo("d");
        assertThat(issue.getLocation()).containsExactly("l");
        assertThat(issue.getExpression()).containsExactly("Patient.identifier");
    }

    @Test
    void readResourceNamesAMissingOrUnknownResourceType() {
        assertThatThrownBy(() -> ForgeMapper.readResource("{\"id\":\"pat1\"}"))
                .isInstanceOf(RuntimeException.class)
                .hasMessageContaining("Missing resourceType");
        assertThatThrownBy(() -> ForgeMapper.readResource("{\"resourceType\":\"Pacient\"}"))
                .isInstanceOf(RuntimeException.class)
                .hasMessageContaining("Unknown resourceType 'Pacient'");
        assertThatThrownBy(() -> ForgeMapper.readResource("[]")).isInstanceOf(RuntimeException.class);
    }
}
