package org.helex.forge.convert;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.Assertions.tuple;

import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.datatype.Dosage;
import org.helex.forge.datatype.Extension;
import org.helex.forge.jackson.ForgeMapper;
import org.helex.forge.registry.FhirVersion;
import org.helex.forge.resource.Encounter;
import org.helex.forge.resource.Location;
import org.helex.forge.resource.Patient;
import org.helex.forge.resource.Resource;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

/**
 * The entry point: which converter a resource goes to, that a type without one is refused by name
 * and never handed through, and Patient — the same elements in both releases, a value type apart.
 */
class ReleaseConverterTest {

    private static final ObjectMapper JSON = new ObjectMapper();
    private static final String DATATYPE = "http://hl7.org/fhir/StructureDefinition/_datatype";

    private static final String R5_PATIENT = ("{'resourceType':'Patient','id':'p1',"
                    + "'extension':[{'url':'http://example.org/recorded','extension':["
                    + "{'url':'value','valueCodeableConcept':{'text':'female'}},"
                    + "{'url':'source','valueCodeableReference':{'concept':{'text':'passport'},"
                    + "'reference':{'reference':'DocumentReference/d1'}}}]}],"
                    + "'name':[{'family':'Tamm','given':['Mari'],'_given':[{'id':'g1'}]}],"
                    + "'birthDate':'1973','_birthDate':{'extension':[{'url':'http://example.org/x','valueString':'about'}]},"
                    + "'deceasedDateTime':'2021-11-23','contact':[{'name':{'family':'Kask'}}]}")
            .replace('\'', '"');

    @Test
    void anR5PatientGoesToR4WithWhatR4CannotHoldAsSubExtensions() throws Exception {
        ConversionReport report = new ConversionReport();
        Resource r4 =
                ReleaseConverter.convert(ForgeMapper.readResource(R5_PATIENT), FhirVersion.R5, FhirVersion.R4, report);

        assertThat(r4).isExactlyInstanceOf(Patient.R4.class);
        JsonNode json = JSON.readTree(ForgeMapper.writeResource(r4));
        JsonNode source = json.path("extension").path(0).path("extension").path(1);
        assertThat(source.has("valueCodeableReference")).isFalse();
        assertThat(source.path("extension"))
                .isEqualTo(JSON.readTree(("[{'url':'" + DATATYPE + "','valueString':'CodeableReference'},"
                                + "{'url':'concept','valueCodeableConcept':{'text':'passport'}},"
                                + "{'url':'reference','valueReference':{'reference':'DocumentReference/d1'}}]")
                        .replace('\'', '"')));
        assertThat(json.path("birthDate").asString()).isEqualTo("1973");
        assertThat(json.path("_birthDate").path("extension")).hasSize(1);
        assertThat(report.notes())
                .extracting(ConversionReport.Note::element)
                .containsExactly("Extension.valueCodeableReference");
    }

    @Test
    void aPatientComesBackAsItWent() throws Exception {
        Resource r4 = ReleaseConverter.convert(ForgeMapper.readResource(R5_PATIENT), FhirVersion.R5, FhirVersion.R4);
        Resource travelled = ForgeMapper.readResource(ForgeMapper.writeResource(r4), FhirVersion.R4);
        Resource back = ReleaseConverter.convert(travelled, FhirVersion.R4, FhirVersion.R5);

        assertThat(back).isExactlyInstanceOf(Patient.R5.class);
        assertThat(JSON.readTree(ForgeMapper.writeResource(back))).isEqualTo(JSON.readTree(R5_PATIENT));
    }

    @Test
    void theSourceIsLeftAsItWas() {
        Patient.R5 source = (Patient.R5) ForgeMapper.readResource(R5_PATIENT);
        String before = ForgeMapper.writeResource(source);

        Patient.R4 converted = PatientR4R5.toR4(source, new ConversionReport());
        converted.getName().get(0).setFamily("changed");

        assertThat(ForgeMapper.writeResource(source)).isEqualTo(before);
        assertThat(source.getExtension()
                        .get(0)
                        .getExtension()
                        .get(1)
                        .getValueCodeableReference()
                        .getConcept()
                        .getText())
                .as("the value the R4 copy turned into sub-extensions is still a value here")
                .isEqualTo("passport");
    }

    @Test
    void aTypeWithNoConverterWrittenForItIsConvertedByTheShapesOfTheTwoReleases() throws Exception {
        // R4 has no Observation.triggeredBy; the element is carried, and the way back restores it.
        String r5 = ("{'resourceType':'Observation','id':'o1','status':'final','code':{'text':'pulse'},"
                        + "'triggeredBy':[{'observation':{'reference':'Observation/o0'},'type':'reflex'}]}")
                .replace('\'', '"');
        ConversionReport report = new ConversionReport();

        Resource r4 = ReleaseConverter.convert(ForgeMapper.readResource(r5), FhirVersion.R5, FhirVersion.R4, report);

        JsonNode json = JSON.readTree(ForgeMapper.writeResource(r4));
        assertThat(json.has("triggeredBy")).isFalse();
        assertThat(json.path("extension").path(0).path("url").asString())
                .isEqualTo("http://hl7.org/fhir/5.0/StructureDefinition/extension-Observation.triggeredBy");
        assertThat(report.notes())
                .extracting(ConversionReport.Note::kind, ConversionReport.Note::element)
                .containsExactly(tuple(ConversionReport.Kind.CARRIED, "Observation.triggeredBy"));
        assertThat(JSON.readTree(
                        ForgeMapper.writeResource(ReleaseConverter.convert(r4, FhirVersion.R4, FhirVersion.R5))))
                .isEqualTo(JSON.readTree(r5));
        assertThat(ReleaseConverter.converts("Observation")).isTrue();
        assertThat(ReleaseConverter.converts("Encounter")).isTrue();
    }

    @Test
    void aTypeTheOtherReleaseHasNotGoesAsBasicAndComesBack() {
        // HL7 places ActorDefinition in R4 as Basic under a profile of its own; the way back reads
        // the profile and gives the type back.
        Resource actor = ForgeMapper.readResource(
                "{\"resourceType\":\"ActorDefinition\",\"id\":\"a1\",\"status\":\"draft\",\"type\":\"person\"}");
        ConversionReport report = new ConversionReport();

        Resource basic = ReleaseConverter.convert(actor, FhirVersion.R5, FhirVersion.R4, report);

        assertThat(basic).isInstanceOf(org.helex.forge.resource.Basic.R4.class);
        assertThat(((org.helex.forge.resource.Basic.R4) basic).getMeta().getProfile())
                .containsExactly("http://hl7.org/fhir/5.0/StructureDefinition/profile-ActorDefinition");
        assertThat(report.notes())
                .extracting(ConversionReport.Note::kind, ConversionReport.Note::element)
                .contains(
                        tuple(ConversionReport.Kind.CARRIED, "ActorDefinition"),
                        tuple(ConversionReport.Kind.ABSENT, "Basic.code"));
        Resource back = ReleaseConverter.convert(basic, FhirVersion.R4, FhirVersion.R5, new ConversionReport());
        assertThat(ForgeMapper.writeResource(back)).isEqualTo(ForgeMapper.writeResource(actor));
        assertThat(ReleaseConverter.converts("ActorDefinition", FhirVersion.R5, FhirVersion.R4))
                .isTrue();
    }

    @Test
    void aTypeHl7PlacesAsAnotherTypeIsRefusedByName() {
        String media = "{\"resourceType\":\"Media\",\"id\":\"m1\",\"status\":\"completed\","
                + "\"content\":{\"url\":\"http://example.org/a.png\"}}";

        assertThatThrownBy(
                        () -> ReleaseConverter.convert(media, FhirVersion.R4, FhirVersion.R5, new ConversionReport()))
                .isInstanceOf(ConversionException.class)
                .hasMessage(
                        "R5 has no resource type Media; HL7 places it as another type, which this converter does not");
        assertThat(ReleaseConverter.converts("Media", FhirVersion.R4, FhirVersion.R5))
                .isFalse();
    }

    @Test
    void aResourceInTheClassOfAnotherReleaseThanItIsGivenAsIsRefused() {
        // A Location is the R5 shape and a Location.R4 the R4 one. The caller names the release, and
        // a class that is not of it is not converted as if it were.
        Location.R5 r5 = new Location.R5();
        r5.setForm(new CodeableConcept().setText("ward"));

        assertThatThrownBy(() -> ReleaseConverter.convert(r5, FhirVersion.R4, FhirVersion.R5))
                .isInstanceOf(ConversionException.class)
                .hasMessage("A Location.R5 of Location is the R5 shape, and was given as R4");

        Resource r4 = ForgeMapper.readResource(
                "{\"resourceType\":\"Location\",\"id\":\"l1\",\"physicalType\":{\"text\":\"ward\"}}", FhirVersion.R4);
        assertThat(r4).isExactlyInstanceOf(Location.R4.class);
        Resource converted = ReleaseConverter.convert(r4, FhirVersion.R4, FhirVersion.R5);
        assertThat(converted).isExactlyInstanceOf(Location.R5.class);
        assertThat(((Location.R5) converted).getForm().getText()).isEqualTo("ward");
    }

    @Test
    void whatAClassDoesNotHoldIsReportedAndCanBeRefused() {
        // An extension's value has one class for both releases, R5's shape: a Dosage there cannot
        // hold R4's asNeededBoolean, which R5's asNeeded becomes. As JSON nothing is lost; into the
        // R4 class it would be, and the report says so instead of the converter passing it over.
        Location.R5 location = new Location.R5();
        location.setId("l1");
        location.addExtension(
                new Extension().setUrl("http://example.org/dose").setValueDosage(new Dosage().setAsNeeded(true)));
        ConversionReport report = new ConversionReport();

        ReleaseConverter.convert(location, FhirVersion.R5, FhirVersion.R4, report);

        assertThat(report.notes())
                .extracting(ConversionReport.Note::kind, ConversionReport.Note::element)
                .contains(tuple(ConversionReport.Kind.DROPPED, "Location.extension.valueDosage.asNeededBoolean"));
        assertThatThrownBy(() -> ReleaseConverter.convert(
                        location, FhirVersion.R5, FhirVersion.R4, new ConversionReport().refuseLoss()))
                .isInstanceOf(ConversionException.class)
                .hasMessageStartingWith("Location.extension.valueDosage.asNeededBoolean would be lost");
    }

    @Test
    void jsonIsConvertedWithoutAForgeClassInBetween() throws Exception {
        // R4's hoursOfOperation has no element in R5 and is carried; physicalType is the element R5
        // calls form.
        String r4 = ("{'resourceType':'Location','id':'l1','physicalType':{'text':'ward'},"
                        + "'hoursOfOperation':[{'daysOfWeek':['mon'],'allDay':true}],"
                        + "'position':{'longitude':24.7500,'latitude':59.4370}}")
                .replace('\'', '"');
        ConversionReport report = new ConversionReport();

        String r5 = ReleaseConverter.convert(r4, FhirVersion.R4, FhirVersion.R5, report);

        assertThat(r5).contains("extension-Location.hoursOfOperation").contains("24.7500");
        assertThat(JSON.readTree(r5).path("form").path("text").asString()).isEqualTo("ward");
        assertThat(report.lossless()).isTrue();
        assertThat(JSON.readTree(ReleaseConverter.convert(r5, FhirVersion.R5, FhirVersion.R4, new ConversionReport())))
                .isEqualTo(JSON.readTree(r4));
        assertThatThrownBy(() -> ReleaseConverter.convert("[]", FhirVersion.R4, FhirVersion.R5, report))
                .isInstanceOf(ConversionException.class)
                .hasMessage("Not a resource: it has no resourceType");
    }

    @Test
    void jsonOfATypeWithItsOwnConverterSaysWhatItsClassDoesNotHold() {
        // Patient goes through its class, whose extensions hold a Dosage in R5's shape only: R4's
        // asNeededBoolean has no field there. As JSON that would be a loss nobody is told of.
        String r4 = ("{'resourceType':'Patient','id':'p1','extension':[{'url':'http://example.org/dose',"
                        + "'valueDosage':{'asNeededBoolean':true}}]}")
                .replace('\'', '"');
        ConversionReport report = new ConversionReport();

        ReleaseConverter.convert(r4, FhirVersion.R4, FhirVersion.R5, report);

        assertThat(report.notes())
                .extracting(ConversionReport.Note::kind, ConversionReport.Note::element)
                .containsExactly(tuple(ConversionReport.Kind.DROPPED, "Patient.extension.valueDosage.asNeededBoolean"));
        assertThatThrownBy(() -> ReleaseConverter.convert(
                        r4, FhirVersion.R4, FhirVersion.R5, new ConversionReport().refuseLoss()))
                .isInstanceOf(ConversionException.class)
                .hasMessageStartingWith("Patient.extension.valueDosage.asNeededBoolean would be lost");
    }

    @Test
    void aCodeThatNamesAResourceTypeFollowsTheTypesNewName() throws Exception {
        String r4 = ("{'resourceType':'CapabilityStatement','status':'draft','date':'2021','kind':'instance',"
                        + "'fhirVersion':'4.0.1','format':['json'],"
                        + "'rest':[{'mode':'server','resource':[{'type':'DeviceUseStatement'},{'type':'Patient'}]}]}")
                .replace('\'', '"');

        JsonNode r5 =
                JSON.readTree(ReleaseConverter.convert(r4, FhirVersion.R4, FhirVersion.R5, new ConversionReport()));

        JsonNode resources = r5.path("rest").path(0).path("resource");
        assertThat(resources.path(0).path("type").asString()).isEqualTo("DeviceUsage");
        assertThat(resources.path(1).path("type").asString()).isEqualTo("Patient");
        assertThat(JSON.readTree(ReleaseConverter.convert(
                        r5.toString(), FhirVersion.R5, FhirVersion.R4, new ConversionReport())))
                .isEqualTo(JSON.readTree(r4));
    }

    @Test
    void r4AndR5AndR5AndR6AreConvertedBetweenAndR4AndR6ThroughR5() {
        assertThat(ReleaseConverter.converts("Patient", FhirVersion.R4, FhirVersion.R5))
                .isTrue();
        assertThat(ReleaseConverter.converts("Patient", FhirVersion.R5, FhirVersion.R6))
                .isTrue();
        assertThat(ReleaseConverter.converts("Patient", FhirVersion.R4, FhirVersion.R6))
                .isTrue();
        // R4's DeviceUseStatement is R5's DeviceUsage, which R6 moved out of its core.
        assertThat(ReleaseConverter.converts("DeviceUseStatement", FhirVersion.R4, FhirVersion.R6))
                .isFalse();
        assertThat(ReleaseConverter.converts("DomainResource", FhirVersion.R4, FhirVersion.R5))
                .isFalse();
    }

    @Test
    void anR6ElementR5HasNotIsCarriedInAnExtensionOfR6AndComesBack() throws Exception {
        String r6 = ("{'resourceType':'Observation','id':'o1','status':'final','statusReason':{'text':'late'},"
                        + "'code':{'text':'pulse'}}")
                .replace('\'', '"');
        ConversionReport report = new ConversionReport();

        Resource r5 = ReleaseConverter.convert(
                ForgeMapper.readResource(r6, FhirVersion.R6), FhirVersion.R6, FhirVersion.R5, report);

        assertThat(r5).isInstanceOf(org.helex.forge.resource.Observation.R5.class);
        JsonNode json = JSON.readTree(ForgeMapper.writeResource(r5));
        assertThat(json.has("statusReason")).isFalse();
        assertThat(json.path("extension").path(0).path("url").asString())
                .isEqualTo("http://hl7.org/fhir/6.0/StructureDefinition/extension-Observation.statusReason");
        assertThat(report.notes())
                .extracting(ConversionReport.Note::kind, ConversionReport.Note::element)
                .containsExactly(tuple(ConversionReport.Kind.CARRIED, "Observation.statusReason"));
        Resource back = ReleaseConverter.convert(r5, FhirVersion.R5, FhirVersion.R6);
        assertThat(back).isInstanceOf(org.helex.forge.resource.Observation.R6.class);
        assertThat(JSON.readTree(ForgeMapper.writeResource(back))).isEqualTo(JSON.readTree(r6));
    }

    @Test
    void aTypeR6MovedOutOfItsCoreIsRefusedByNameAndNotPlacedAsBasic() {
        // HL7 publishes no cross-version packages for R6, so nothing says where R5's ChargeItem goes.
        String chargeItem = "{\"resourceType\":\"ChargeItem\",\"id\":\"c1\",\"status\":\"billable\","
                + "\"code\":{\"text\":\"visit\"},\"subject\":{\"reference\":\"Patient/p1\"}}";

        assertThatThrownBy(() ->
                        ReleaseConverter.convert(chargeItem, FhirVersion.R5, FhirVersion.R6, new ConversionReport()))
                .isInstanceOf(ConversionException.class)
                .hasMessage("R6 has no resource type ChargeItem");
        assertThat(ReleaseConverter.converts("ChargeItem", FhirVersion.R5, FhirVersion.R6))
                .isFalse();
        assertThat(ReleaseConverter.converts("DeviceAlert", FhirVersion.R6, FhirVersion.R5))
                .isFalse();
    }

    @Test
    void anR4PatientGoesToR6ThroughR5AndComesBack() throws Exception {
        String r4 = "{\"resourceType\":\"Patient\",\"id\":\"p1\",\"name\":[{\"family\":\"Tamm\"}],"
                + "\"contact\":[{\"name\":{\"family\":\"Kask\"}}]}";

        Resource r6 =
                ReleaseConverter.convert(ForgeMapper.readResource(r4, FhirVersion.R4), FhirVersion.R4, FhirVersion.R6);

        assertThat(r6).isInstanceOf(Patient.R6.class);
        assertThat(((Patient.R6) r6).getContact()).hasSize(1);
        Resource back = ReleaseConverter.convert(r6, FhirVersion.R6, FhirVersion.R4);
        assertThat(back).isInstanceOf(Patient.R4.class);
        assertThat(JSON.readTree(ForgeMapper.writeResource(back))).isEqualTo(JSON.readTree(r4));
        assertThat(JSON.readTree(ReleaseConverter.convert(r4, FhirVersion.R4, FhirVersion.R6, new ConversionReport())))
                .isEqualTo(JSON.readTree(ForgeMapper.writeResource(r6)));
    }

    @Test
    void everyRenamedElementIsOneBothReleasesDefine() {
        Renames.of(FhirVersion.R4, FhirVersion.R5).forEach((r4, r5) -> {
            assertThat(element(FhirVersion.R4, r4)).as(r4).isNotNull();
            assertThat(element(FhirVersion.R5, r5)).as(r5).isNotNull();
        });
    }

    private static ReleaseShapes.Element element(FhirVersion release, String path) {
        String[] segments = path.split("\\.");
        ReleaseShapes.Type type = ReleaseShapes.of(release).type(segments[0]);
        ReleaseShapes.Element element = null;
        for (int i = 1; i < segments.length && type != null; i++) {
            element = type.element(segments[i]);
            type = element == null ? null : element.group();
        }
        return element;
    }

    @Test
    void containedResourcesAreConvertedWithTheirContainer() throws Exception {
        String r4 = ("{'resourceType':'Patient','id':'p1','contained':[{'resourceType':'Encounter','id':'e1',"
                        + "'status':'finished','class':{'code':'AMB'},'period':{'start':'2021-11-23'}}]}")
                .replace('\'', '"');

        Patient.R5 r5 = (Patient.R5)
                ReleaseConverter.convert(ForgeMapper.readResource(r4, FhirVersion.R4), FhirVersion.R4, FhirVersion.R5);

        assertThat(r5.getContained().get(0)).isExactlyInstanceOf(Encounter.R5.class);
        assertThat(((Encounter.R5) r5.getContained().get(0)).getActualPeriod()).isNotNull();
        Resource back = ReleaseConverter.convert(r5, FhirVersion.R5, FhirVersion.R4);
        assertThat(JSON.readTree(ForgeMapper.writeResource(back))).isEqualTo(JSON.readTree(r4));
    }

    @Test
    void theSameReleaseIsACopy() {
        Patient.R5 patient = (Patient.R5) ForgeMapper.readResource(R5_PATIENT);

        Resource same = ReleaseConverter.convert(patient, FhirVersion.R5, FhirVersion.R5);

        assertThat(same).isNotSameAs(patient).isExactlyInstanceOf(Patient.R5.class);
        assertThat(ForgeMapper.writeResource(same)).isEqualTo(ForgeMapper.writeResource(patient));
    }

    @Test
    void aResourceInTheClassOfAnotherReleaseIsRefusedAndNeverCopiedAsIfConverted() {
        Encounter.R5 r5 = new Encounter.R5().setStatus("completed");
        Encounter.R4 r4 = new Encounter.R4();
        r4.setStatus("finished");

        assertThatThrownBy(() -> ReleaseConverter.convert(r5, FhirVersion.R4, FhirVersion.R4))
                .as("an Encounter is not an R4 Encounter, whatever the caller says")
                .isInstanceOf(ConversionException.class)
                .hasMessageContaining("R5 shape");
        assertThatThrownBy(() -> ReleaseConverter.convert(r5, FhirVersion.R4, FhirVersion.R5))
                .isInstanceOf(ConversionException.class);
        assertThatThrownBy(() -> ReleaseConverter.convert(r4, FhirVersion.R5, FhirVersion.R4))
                .isInstanceOf(ConversionException.class)
                .hasMessageContaining("R4 shape");
        assertThatThrownBy(() -> ReleaseConverter.convert(new Patient.R4(), FhirVersion.R5, FhirVersion.R5))
                .as("a Patient.R4 is a Patient in Java and still not an R5 one")
                .isInstanceOf(ConversionException.class);

        Patient.R4 holder = new Patient.R4();
        holder.setContained(new java.util.ArrayList<>(java.util.List.of(new Encounter.R5()
                .setStatus("completed")
                .setSubjectStatus(new org.helex.forge.datatype.CodeableConcept().setText("receiving care")))));
        assertThatThrownBy(() -> ReleaseConverter.convert(holder, FhirVersion.R4, FhirVersion.R5))
                .as("nor one contained: copying it as R4 would lose subjectStatus without a word")
                .isInstanceOf(ConversionException.class)
                .hasMessageContaining("R5 shape");
    }

    @Test
    void theReleaseAClassSays() {
        assertThat(ReleaseConverter.releaseOf(new Patient.R5())).isEqualTo(FhirVersion.R5);
        assertThat(ReleaseConverter.releaseOf(new Patient.R4())).isEqualTo(FhirVersion.R4);
        assertThat(ReleaseConverter.releaseOf(new Encounter.R4())).isEqualTo(FhirVersion.R4);
    }

    @Test
    void aCodeableReferencesOwnExtensionsComeBackOnItAndItsIdIsReported() throws Exception {
        String r5 = ("{'resourceType':'Patient','extension':[{'id':'e','url':'http://example.org/cr',"
                        + "'valueCodeableReference':{'extension':[{'url':'http://example.org/own','valueString':'x'}],"
                        + "'concept':{'text':'c'}}}]}")
                .replace('\'', '"');
        Resource r4 = ReleaseConverter.convert(ForgeMapper.readResource(r5), FhirVersion.R5, FhirVersion.R4);
        Resource back = ReleaseConverter.convert(
                ForgeMapper.readResource(ForgeMapper.writeResource(r4), FhirVersion.R4),
                FhirVersion.R4,
                FhirVersion.R5);
        assertThat(JSON.readTree(ForgeMapper.writeResource(back))).isEqualTo(JSON.readTree(r5));

        ConversionReport report = new ConversionReport();
        String withId = r5.replace("\"valueCodeableReference\":{", "\"valueCodeableReference\":{\"id\":\"v\",");
        ReleaseConverter.convert(ForgeMapper.readResource(withId), FhirVersion.R5, FhirVersion.R4, report);
        assertThat(report.lossless()).isFalse();
        assertThatThrownBy(() -> ReleaseConverter.convert(
                        ForgeMapper.readResource(withId),
                        FhirVersion.R5,
                        FhirVersion.R4,
                        new ConversionReport().refuseLoss()))
                .isInstanceOf(ConversionException.class)
                .hasMessageContaining("valueCodeableReference.id");
    }
}
