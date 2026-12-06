package org.helex.forge.jackson;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.datatype.Coding;
import org.helex.forge.registry.FhirVersion;
import org.helex.forge.registry.ForgeCoreBootstrap;
import org.helex.forge.registry.ForgeVersionRegistry;
import org.helex.forge.resource.Encounter;
import org.helex.forge.resource.Observation;
import org.helex.forge.resource.Patient;
import org.helex.forge.resource.Resource;
import org.helex.forge.validation.TypeForged;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.json.JsonMapper;

/**
 * A type's shape in another FHIR release — {@code Patient.R4}, {@code Encounter.R4} — is read when
 * that release is asked for and written under the type's own {@code resourceType}; a read that
 * names no release is what it always was.
 */
class ReleaseClassTest {

    /** A mapper without ForgeModule, on Jackson 2's defaults. */
    private static final JsonMapper PLAIN =
            JsonMapper.builderWithJackson2Defaults().build();

    private static final String R4_ENCOUNTER = "{\"resourceType\":\"Encounter\",\"id\":\"e1\",\"status\":\"finished\","
            + "\"statusHistory\":[{\"status\":\"arrived\",\"period\":{\"start\":\"2021-11-23\"}}],"
            + "\"class\":{\"system\":\"http://terminology.hl7.org/CodeSystem/v3-ActCode\",\"code\":\"IMP\"},"
            + "\"serviceType\":{\"text\":\"cardiology\"},"
            + "\"participant\":[{\"individual\":{\"reference\":\"Practitioner/p1\"}}],"
            + "\"period\":{\"start\":\"2021-11-23\",\"end\":\"2021-11-25\"},"
            + "\"reasonCode\":[{\"text\":\"chest pain\"}],"
            + "\"diagnosis\":[{\"condition\":{\"reference\":\"Condition/c1\"},\"rank\":1}],"
            + "\"hospitalization\":{\"dischargeDisposition\":{\"text\":\"home\"}}}";

    private static final String R5_ENCOUNTER = "{\"resourceType\":\"Encounter\",\"id\":\"e2\",\"status\":\"completed\","
            + "\"class\":[{\"coding\":[{\"code\":\"IMP\"}]}],\"priority\":{\"text\":\"urgent\"},"
            + "\"actualPeriod\":{\"start\":\"2021-11-23\"}}";

    @Test
    void anR4EncounterIsReadIntoItsOwnShapeAndWrittenBackWhole() throws Exception {
        Resource read = ForgeMapper.readResource(R4_ENCOUNTER, FhirVersion.R4);

        assertThat(read).isExactlyInstanceOf(Encounter.R4.class);
        Encounter.R4 encounter = (Encounter.R4) read;
        assertThat(encounter.getClass_()).extracting(Coding::getCode).isEqualTo("IMP");
        assertThat(encounter.getServiceType().getText()).isEqualTo("cardiology");
        assertThat(encounter.getStatusHistory()).hasSize(1);
        assertThat(encounter.getParticipant().get(0).getIndividual().getReference())
                .isEqualTo("Practitioner/p1");
        assertThat(encounter.getDiagnosis().get(0).getRank()).isEqualTo(1);
        assertThat(encounter.getHospitalization().getDischargeDisposition().getText())
                .isEqualTo("home");

        assertThat(PLAIN.readTree(ForgeMapper.writeResource(read))).isEqualTo(PLAIN.readTree(R4_ENCOUNTER));
    }

    @Test
    void aReadThatNamesNoReleaseIsOfTheR5Class() throws Exception {
        Resource read = ForgeMapper.readResource(R5_ENCOUNTER);

        assertThat(read).isExactlyInstanceOf(Encounter.R5.class).isInstanceOf(Encounter.class);
        assertThat(((Encounter.R5) read).getClass_())
                .extracting(c -> c.getCoding().get(0).getCode())
                .containsExactly("IMP");
        assertThat(PLAIN.readTree(ForgeMapper.writeResource(read))).isEqualTo(PLAIN.readTree(R5_ENCOUNTER));
        assertThat(ForgeMapper.readResource(R5_ENCOUNTER, FhirVersion.R5)).isExactlyInstanceOf(Encounter.R5.class);
    }

    @Test
    void classIsWrittenWhereFhirPutsItAndNotUnderTheFieldsName() {
        Encounter.R5 encounter = new Encounter.R5()
                .setStatus("completed")
                .setClass_(List.of(new CodeableConcept().setText("inpatient")))
                .setPriority(new CodeableConcept().setText("urgent"));
        encounter.setId("e3");

        String json = ForgeMapper.writeResource(encounter);

        assertThat(json).doesNotContain("class_");
        assertThat(json.indexOf("\"status\""))
                .isLessThan(json.indexOf("\"class\""))
                .isGreaterThan(json.indexOf("\"id\""));
        assertThat(json.indexOf("\"class\"")).isLessThan(json.indexOf("\"priority\""));
        assertThat(ForgeElementOrder.of(Encounter.R5.class)).contains("class").doesNotContain("class_");
        // Encounter.class is another type in R4 (one Coding) than in R5 (CodeableConcepts): not the base's.
        assertThat(ForgeElementOrder.of(Encounter.class)).doesNotContain("class");
        assertThat(ForgeElementOrder.of(Encounter.R4.class))
                .containsSubsequence("resourceType", "id", "text", "identifier", "status", "statusHistory", "class");
    }

    @Test
    void aMapperWithoutForgeModuleNamesClassTheSameWay() throws Exception {
        Encounter.R5 encounter = new Encounter.R5().setClass_(List.of(new CodeableConcept().setText("inpatient")));

        String jackson2 = PLAIN.writeValueAsString(encounter);
        String jackson3 = JsonMapper.builder().build().writeValueAsString(encounter);

        assertThat(jackson2).contains("\"class\":[").doesNotContain("class_");
        assertThat(jackson3).contains("\"class\":[").doesNotContain("class_");
    }

    @Test
    void anR4PatientIsAPatientThatSaysItsRelease() throws Exception {
        String json = "{\"resourceType\":\"Patient\",\"id\":\"p1\",\"birthDate\":\"1973\","
                + "\"_birthDate\":{\"extension\":[{\"url\":\"http://example.org/x\",\"valueString\":\"about\"}]},"
                + "\"contact\":[{\"name\":{\"family\":\"Tamm\"}}]}";

        Resource read = ForgeMapper.readResource(json, FhirVersion.R4);

        assertThat(read).isExactlyInstanceOf(Patient.R4.class).isInstanceOf(Patient.class);
        assertThat(((Patient) read).getContact().get(0).getName().getFamily()).isEqualTo("Tamm");
        assertThat(PLAIN.readTree(ForgeMapper.writeResource(read))).isEqualTo(PLAIN.readTree(json));
        assertThat(ForgeMapper.readResource(json)).isExactlyInstanceOf(Patient.R5.class);
    }

    @Test
    void containedResourcesAreReadInTheReleaseOfTheirContainer() throws Exception {
        String json = "{\"resourceType\":\"Patient\",\"id\":\"p1\",\"contained\":["
                + R4_ENCOUNTER.replace("\"id\":\"e1\"", "\"id\":\"inner\"")
                + ",{\"resourceType\":\"Observation\",\"id\":\"o1\",\"status\":\"final\"}"
                + ",{\"resourceType\":\"ActorDefinition\",\"id\":\"a1\"}]}";

        Patient.R4 patient = (Patient.R4) ForgeMapper.readResource(json, FhirVersion.R4);

        assertThat(patient.getContained().get(0)).isExactlyInstanceOf(Encounter.R4.class);
        assertThat(patient.getContained().get(1)).isExactlyInstanceOf(Observation.R4.class);
        assertThat(patient.getContained().get(2))
                .as(
                        "a type with no class for the release — R4 has no ActorDefinition — is read as R5, the release Forge is generated from")
                .isExactlyInstanceOf(org.helex.forge.resource.ActorDefinition.R5.class);
        JsonNode written = PLAIN.readTree(ForgeMapper.writeResource(patient));
        assertThat(written).isEqualTo(PLAIN.readTree(json));
        assertThat(written.path("contained").path(0).path("resourceType").asString())
                .isEqualTo("Encounter");
    }

    @Test
    void anR4EncounterReadAsR5IsRefusedAtClass() {
        // Why the release has to be named. R5 has `class` too, as a list of CodeableConcept, so R4's
        // one Coding does not fit. Before the class kept `class` this read succeeded and passed over
        // it, with statusHistory, period, hospitalization and the rest, without a word.
        org.assertj.core.api.Assertions.assertThatThrownBy(() -> ForgeMapper.readResource(R4_ENCOUNTER))
                .isInstanceOf(RuntimeException.class)
                .hasMessageContaining("Failed to deserialize JSON to a resource");
        org.assertj.core.api.Assertions.assertThatThrownBy(() -> ForgeMapper.fromJson(R4_ENCOUNTER, Encounter.class))
                .isInstanceOf(RuntimeException.class);
    }

    @Test
    void anR4EncounterWithoutClassReadAsR5StillLosesWhatR5HasNoElementFor() throws Exception {
        Resource read = ForgeMapper.readResource(
                "{\"resourceType\":\"Encounter\",\"status\":\"finished\",\"period\":{\"start\":\"2021-11-23\"}}");

        assertThat(read).isExactlyInstanceOf(Encounter.R5.class);
        assertThat(PLAIN.readTree(ForgeMapper.writeResource(read)).has("period"))
                .isFalse();
    }

    @Test
    void aTypedReadOfAReleaseClassReadsWhatItContainsInThatRelease() throws Exception {
        String stored =
                "{\"id\":\"p1\",\"contained\":[" + R4_ENCOUNTER.replace("\"id\":\"e1\"", "\"id\":\"inner\"") + "]}";

        Patient.R4 patient = ForgeMapper.fromJson(stored, Patient.R4.class);

        assertThat(patient.getContained().get(0)).isExactlyInstanceOf(Encounter.R4.class);
        Encounter.R4 encounter =
                ForgeMapper.fromJson(R4_ENCOUNTER.replace("\"resourceType\":\"Encounter\",", ""), Encounter.R4.class);
        assertThat(encounter.getClass_().getCode()).isEqualTo("IMP");
    }

    @Test
    void bundleEntriesAreReadInTheReleaseAskedFor() {
        String bundle = "{\"resourceType\":\"Bundle\",\"type\":\"collection\",\"entry\":[{\"resource\":" + R4_ENCOUNTER
                + "},{\"resource\":{\"resourceType\":\"Patient\",\"id\":\"p1\"}}]}";

        // The Bundle itself is of the release too: R4's Bundle is not R5's.
        org.helex.forge.resource.Bundle.R4 read =
                (org.helex.forge.resource.Bundle.R4) ForgeMapper.readResource(bundle, FhirVersion.R4);

        assertThat(read.getEntry().get(0).getResource()).isExactlyInstanceOf(Encounter.R4.class);
        assertThat(read.getEntry().get(1).getResource()).isExactlyInstanceOf(Patient.R4.class);
    }

    @Test
    void aReadAsR6IsOfTheR6ClassAndOneThatNamesNoReleaseOfTheR5Class() {
        assertThat(ForgeMapper.readResource(R5_ENCOUNTER, FhirVersion.R6)).isExactlyInstanceOf(Encounter.R6.class);
        assertThat(ForgeMapper.readResource(R5_ENCOUNTER, null)).isExactlyInstanceOf(Encounter.R5.class);
    }

    @Test
    void aReleaseThatIsNotAFhirVersionIsAnErrorAndNotIgnored() {
        org.assertj.core.api.Assertions.assertThatThrownBy(() -> ForgeMapper.instance()
                        .readerFor(Resource.class)
                        .withAttribute(ForgeModule.FHIR_VERSION, "R4")
                        .readValue(R4_ENCOUNTER))
                .hasMessageContaining("must be a FhirVersion");
    }

    @Test
    void theStrictReaderRefusesWhatTheTolerantOnePassesOver() {
        String patient = "{\"resourceType\":\"Patient\",\"id\":\"p1\",\"birthDate\":\"1973\","
                + "\"_birthDate\":{\"id\":\"b\"},\"name\":[{\"family\":\"Tamm\",\"nonsense\":1}]}";

        assertThat(ForgeMapper.readResource(patient)).isInstanceOf(Patient.class);
        org.assertj.core.api.Assertions.assertThatThrownBy(() -> ForgeMapper.readResourceStrict(patient, null))
                .isInstanceOf(RuntimeException.class)
                .hasMessage("The resource is not read whole: Forge's HumanName has no field for name.nonsense");
        // What stands beside a primitive is not an unknown element, and a release is read as itself.
        assertThat(ForgeMapper.readResourceStrict(patient.replace(",\"nonsense\":1", ""), FhirVersion.R4))
                .isExactlyInstanceOf(Patient.R4.class);
        assertThat(ForgeMapper.readResourceStrict(R4_ENCOUNTER, FhirVersion.R4))
                .isExactlyInstanceOf(Encounter.R4.class);
    }

    @Test
    void anExtensionKeepsAValueOfEveryTypeForgeHasAClassFor() throws Exception {
        String json = "{\"resourceType\":\"Patient\",\"extension\":["
                + "{\"url\":\"http://example.org/a\",\"valueHumanName\":{\"family\":\"Tamm\"}},"
                + "{\"url\":\"http://example.org/b\",\"valueAddress\":{\"city\":\"Tartu\"}},"
                + "{\"url\":\"http://example.org/c\",\"valueTiming\":{\"code\":{\"text\":\"daily\"}}},"
                + "{\"url\":\"http://example.org/d\",\"valueMarkdown\":\"**bold**\"},"
                + "{\"url\":\"http://example.org/e\",\"valueInstant\":\"2021-11-23T10:00:00.000+02:00\"},"
                + "{\"url\":\"http://example.org/f\",\"valueTime\":\"10:30:00\"},"
                + "{\"url\":\"http://example.org/g\",\"valueAnnotation\":{\"text\":\"note\"}}]}";

        Resource read = ForgeMapper.readResourceStrict(json, null);

        assertThat(PLAIN.readTree(ForgeMapper.writeResource(read))).isEqualTo(PLAIN.readTree(json));
    }

    @Test
    void theReleaseIsOnTheClassAndInTheRegistry() {
        ForgeCoreBootstrap.init();

        assertThat(Encounter.R4.class.getAnnotation(TypeForged.class).fhirVersion())
                .isEqualTo("4.0.1");
        assertThat(Patient.R4.class.getAnnotation(TypeForged.class).fhirVersion())
                .isEqualTo("4.0.1");
        assertThat(Encounter.class.getAnnotation(TypeForged.class).fhirVersion())
                .isEmpty();
        assertThat(ForgeVersionRegistry.getVersionClass(Encounter.class, FhirVersion.R4))
                .isEqualTo(Encounter.R4.class);
        assertThat(ForgeVersionRegistry.getVersionClass(Patient.class, FhirVersion.R4))
                .isEqualTo(Patient.R4.class);
        assertThat(ForgeVersionRegistry.getVersionClass(Encounter.class, FhirVersion.R5))
                .isEqualTo(Encounter.R5.class);
        assertThat(ForgeVersionRegistry.getVersionClass(Encounter.class, FhirVersion.R6))
                .isEqualTo(Encounter.R6.class);
        assertThat(ForgeVersionRegistry.getVersionClass(Observation.class, FhirVersion.R4))
                .isEqualTo(Observation.R4.class);
        assertThat(ForgeVersionRegistry.releaseClass(org.helex.forge.resource.ActorDefinition.class, FhirVersion.R4))
                .as("R4 has no ActorDefinition")
                .isNull();
        assertThat(ForgeVersionRegistry.releaseClass(Encounter.class, FhirVersion.R4))
                .isEqualTo(Encounter.R4.class);
        assertThat(ForgeVersionRegistry.releaseClass(Encounter.class, FhirVersion.R5))
                .isEqualTo(Encounter.R5.class);
        assertThat(ForgeVersionRegistry.releaseOf(Patient.R4.class)).isEqualTo(FhirVersion.R4);
        assertThat(ForgeVersionRegistry.releaseOf(Patient.class)).isNull();
        assertThat(ForgeVersionRegistry.releaseOf(Encounter.R5.Participant.class))
                .isNull();
        for (FhirVersion release : FhirVersion.values()) {
            assertThat(ForgeVersionRegistry.getVersionClass(Encounter.class, release))
                    .as("every release's class is a subclass of its type: an R4 Encounter is an Encounter")
                    .isNotNull()
                    .matches(Encounter.class::isAssignableFrom);
        }
        assertThat(java.lang.reflect.Modifier.isAbstract(Encounter.class.getModifiers()))
                .as("the type's own class holds what its releases share and is no release's")
                .isTrue();
    }

    @Test
    void aReadIntoTheAbstractClassIsOfTheR5ClassAndABackboneSharedInPartToo() {
        // var: the read is of the abstract class, which is the point here.
        var read = ForgeMapper.fromJson(
                "{\"status\":\"final\",\"referenceRange\":[{\"text\":\"normal\",\"normalValue\":{\"text\":\"n\"}}]}",
                Observation.class);

        assertThat(read).isExactlyInstanceOf(Observation.R5.class);
        assertThat(read.getReferenceRange().get(0))
                .as("read through the base, of R5's class, which holds normalValue")
                .isExactlyInstanceOf(Observation.R5.ReferenceRange.class)
                .extracting(Observation.ReferenceRange::getText)
                .isEqualTo("normal");
        assertThat(((Observation.R5) read)
                        .getReferenceRange()
                        .get(0)
                        .getNormalValue()
                        .getText())
                .isEqualTo("n");
    }

    @Test
    void aTypesNameIsItsResourceTypeAndNotTheClassesSimpleName() {
        assertThat(ForgeMapper.resourceTypeOf(new Encounter.R5())).isEqualTo("Encounter");
        assertThat(ForgeMapper.resourceTypeOf(new Encounter.R6())).isEqualTo("Encounter");
        assertThat(ForgeMapper.resourceTypeOf(new org.helex.forge.resource.DeviceUsage.R4()))
                .as("R4's name for the type")
                .isEqualTo("DeviceUseStatement");
        assertThat(ForgeMapper.resourceTypeOf(new Patient.R5())).isEqualTo("Patient");
        assertThat(new Encounter.R5().getClass().getSimpleName()).isEqualTo("R5");
    }

    @Test
    void aReleasesElementOrderIsItsOwnThoughItsFieldsAreInTwoClasses() {
        assertThat(ForgeElementOrder.of(Observation.R6.class))
                .containsSubsequence(
                        "resourceType",
                        "id",
                        "meta",
                        "text",
                        "contained",
                        "extension",
                        "modifierExtension",
                        "identifier",
                        "basedOn",
                        "triggeredBy",
                        "partOf",
                        "status",
                        "statusReason",
                        "category",
                        "code")
                .containsSubsequence("bodySite", "bodyStructure", "method");
        assertThat(ForgeMapper.writeResource(new Observation.R6()
                        .setStatus("final")
                        .setStatusReason(new org.helex.forge.datatype.CodeableConcept().setText("why"))
                        .setCode(new org.helex.forge.datatype.CodeableConcept().setText("what"))))
                .as("R6's order: status, statusReason, code; inherited and own fields interleaved")
                .matches("(?s).*\"status\".*\"statusReason\".*\"code\".*");
    }
}
