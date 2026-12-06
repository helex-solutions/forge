package org.helex.forge.convert;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import org.helex.forge.convert.ConversionReport.Kind;
import org.helex.forge.datatype.VirtualServiceDetail;
import org.helex.forge.jackson.ForgeMapper;
import org.helex.forge.registry.FhirVersion;
import org.helex.forge.resource.Encounter;
import org.helex.forge.resource.Resource;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

/**
 * Encounter between R4 and R5, rule by rule: what is renamed, what changes its type, what the other
 * release has not — and that there and back gives the resource that was sent.
 */
class EncounterR4R5Test {

    private static final ObjectMapper JSON = new ObjectMapper();
    private static final String R4_IN_R5 = "http://hl7.org/fhir/4.0/StructureDefinition/extension-";
    private static final String R5_IN_R4 = "http://hl7.org/fhir/5.0/StructureDefinition/extension-";

    /** Every element R4 has that R5 has not, or has otherwise. */
    private static final String R4 = ("{'resourceType':'Encounter','id':'e1',"
                    + "'extension':[{'url':'http://example.org/own','valueString':'kept'}],"
                    + "'status':'arrived',"
                    + "'statusHistory':[{'status':'planned','period':{'start':'2021-11-22'}}],"
                    + "'class':{'system':'http://terminology.hl7.org/CodeSystem/v3-ActCode','code':'IMP'},"
                    + "'classHistory':[{'class':{'code':'EMER'},'period':{'start':'2021-11-22'}}],"
                    + "'type':[{'text':'visit'}],'serviceType':{'text':'cardiology'},'priority':{'text':'urgent'},"
                    + "'subject':{'reference':'Patient/p1'},"
                    + "'participant':[{'type':[{'text':'attender'}],'individual':{'reference':'Practitioner/pr1'}}],"
                    + "'period':{'start':'2021-11-23','end':'2021-11-25'},"
                    + "'reasonCode':[{'text':'chest pain'}],'reasonReference':[{'reference':'Condition/c0'}],"
                    + "'diagnosis':[{'condition':{'reference':'Condition/c1'},'use':{'text':'admission'},'rank':1}],"
                    + "'hospitalization':{'admitSource':{'text':'gp'},'dietPreference':[{'text':'vegetarian'}],"
                    + "'dischargeDisposition':{'text':'home'}},"
                    + "'location':[{'location':{'reference':'Location/l1'},'status':'active',"
                    + "'physicalType':{'text':'ward'}}],"
                    + "'serviceProvider':{'reference':'Organization/o1'}}")
            .replace('\'', '"');

    /** Every element R5 has that R4 has not, and values that are more than R4's elements hold. */
    private static final String R5 = ("{'resourceType':'Encounter','id':'e2','status':'discharged',"
                    + "'class':[{'coding':[{'code':'IMP'}],'text':'inpatient'},{'coding':[{'code':'ACUTE'}]}],"
                    + "'serviceType':[{'concept':{'text':'cardiology'},'reference':{'reference':'HealthcareService/h1'}}],"
                    + "'subjectStatus':{'text':'receiving care'},"
                    + "'careTeam':[{'reference':'CareTeam/t1'},{'reference':'CareTeam/t2'}],"
                    + "'participant':[{'actor':{'reference':'Practitioner/pr1'}}],"
                    + "'actualPeriod':{'start':'2021-11-23'},"
                    + "'plannedStartDate':'2021-11-22','plannedEndDate':'2021-11-26T10:00:00+02:00',"
                    + "'reason':[{'use':[{'text':'chief complaint'}],'value':[{'concept':{'text':'chest pain'}},"
                    + "{'reference':{'reference':'Condition/c0'}}]}],"
                    + "'diagnosis':[{'condition':[{'concept':{'text':'angina'}}],"
                    + "'use':[{'text':'admission'},{'text':'billing'}]},"
                    + "{'condition':[{'reference':{'reference':'Condition/c1'}},{'concept':{'text':'second'}}]}],"
                    + "'dietPreference':[{'text':'vegetarian'}],'admission':{'origin':{'reference':'Location/l0'}},"
                    + "'location':[{'location':{'reference':'Location/l1'},'form':{'text':'ward'}}]}")
            .replace('\'', '"');

    private static JsonNode toR5(String r4, ConversionReport report) throws Exception {
        Resource read = ForgeMapper.readResource(r4, FhirVersion.R4);
        Resource converted = ReleaseConverter.convert(read, FhirVersion.R4, FhirVersion.R5, report);
        assertThat(converted).isExactlyInstanceOf(Encounter.R5.class);
        return JSON.readTree(ForgeMapper.writeResource(converted));
    }

    private static JsonNode toR4(String r5, ConversionReport report) throws Exception {
        Resource read = ForgeMapper.readResource(r5, FhirVersion.R5);
        Resource converted = ReleaseConverter.convert(read, FhirVersion.R5, FhirVersion.R4, report);
        assertThat(converted).isExactlyInstanceOf(Encounter.R4.class);
        return JSON.readTree(ForgeMapper.writeResource(converted));
    }

    private static JsonNode extension(JsonNode holder, String url) {
        for (JsonNode extension : holder.path("extension")) {
            if (url.equals(extension.path("url").asString())) {
                return extension;
            }
        }
        return JSON.missingNode();
    }

    private static JsonNode json(String text) throws Exception {
        return JSON.readTree(text.replace('\'', '"'));
    }

    // ---- R4 → R5 ----

    @Test
    void renamedElementsAreMapped() throws Exception {
        JsonNode r5 = toR5(R4, new ConversionReport());

        assertThat(r5.path("actualPeriod")).isEqualTo(json("{'start':'2021-11-23','end':'2021-11-25'}"));
        assertThat(r5.has("period")).isFalse();
        assertThat(r5.path("participant")
                        .path(0)
                        .path("actor")
                        .path("reference")
                        .asString())
                .isEqualTo("Practitioner/pr1");
        assertThat(r5.path("participant").path(0).has("individual")).isFalse();
        assertThat(r5.path("location").path(0).path("form").path("text").asString())
                .isEqualTo("ward");
        assertThat(r5.path("location").path(0).path("status").asString()).isEqualTo("active");
        assertThat(r5.path("admission"))
                .isEqualTo(json("{'admitSource':{'text':'gp'},'dischargeDisposition':{'text':'home'}}"));
        assertThat(r5.path("dietPreference")).isEqualTo(json("[{'text':'vegetarian'}]"));
        assertThat(r5.has("hospitalization")).isFalse();
    }

    @Test
    void elementsOfAnotherTypeTakeTheirR5Form() throws Exception {
        JsonNode r5 = toR5(R4, new ConversionReport());

        assertThat(r5.path("class"))
                .isEqualTo(json(
                        "[{'coding':[{'system':'http://terminology.hl7.org/CodeSystem/v3-ActCode','code':'IMP'}]}]"));
        assertThat(r5.path("serviceType")).isEqualTo(json("[{'concept':{'text':'cardiology'}}]"));
        assertThat(r5.path("reason"))
                .isEqualTo(json("[{'value':[{'concept':{'text':'chest pain'}}]},"
                        + "{'value':[{'reference':{'reference':'Condition/c0'}}]}]"));
        JsonNode diagnosis = r5.path("diagnosis").path(0);
        assertThat(diagnosis.path("condition")).isEqualTo(json("[{'reference':{'reference':'Condition/c1'}}]"));
        assertThat(diagnosis.path("use")).isEqualTo(json("[{'text':'admission'}]"));
    }

    @Test
    void whatOnlyR4HasIsCarriedAsAnExtensionAndReported() throws Exception {
        ConversionReport report = new ConversionReport();
        JsonNode r5 = toR5(R4, report);

        assertThat(r5.path("extension").path(0).path("url").asString())
                .as("the resource's own extension stays first")
                .isEqualTo("http://example.org/own");
        assertThat(extension(r5, R4_IN_R5 + "Encounter.statusHistory").path("extension"))
                .isEqualTo(json("[{'url':'status','valueCode':'planned'},"
                        + "{'url':'period','valuePeriod':{'start':'2021-11-22'}}]"));
        assertThat(extension(r5, R4_IN_R5 + "Encounter.classHistory").path("extension"))
                .isEqualTo(json("[{'url':'class','valueCoding':{'code':'EMER'}},"
                        + "{'url':'period','valuePeriod':{'start':'2021-11-22'}}]"));
        assertThat(extension(r5.path("diagnosis").path(0), R4_IN_R5 + "Encounter.diagnosis.rank")
                        .path("valuePositiveInt")
                        .asInt())
                .isEqualTo(1);
        assertThat(r5.has("statusHistory") || r5.has("classHistory")).isFalse();
        assertThat(report.notes())
                .extracting(ConversionReport.Note::element)
                .contains("Encounter.statusHistory", "Encounter.classHistory", "Encounter.diagnosis.rank");
        assertThat(report.lossless()).isTrue();
    }

    @Test
    void aStatusR5HasNotIsTheNearestOneAndSaysWhatItWas() throws Exception {
        ConversionReport report = new ConversionReport();
        JsonNode r5 = toR5(R4, report);

        assertThat(r5.path("status").asString()).isEqualTo("planned");
        assertThat(extension(r5.path("_status"), R4_IN_R5 + "Encounter.status")
                        .path("valueCode")
                        .asString())
                .isEqualTo("arrived");
        assertThat(report.notes())
                .filteredOn(note -> note.kind() == Kind.APPROXIMATED)
                .extracting(ConversionReport.Note::element)
                .containsExactly("Encounter.status");

        assertThat(toR5("{\"resourceType\":\"Encounter\",\"status\":\"finished\"}", new ConversionReport()))
                .isEqualTo(json("{'resourceType':'Encounter','status':'completed'}"));
        assertThat(toR5("{\"resourceType\":\"Encounter\",\"status\":\"onleave\"}", new ConversionReport()))
                .isEqualTo(json("{'resourceType':'Encounter','status':'on-hold'}"));
    }

    @Test
    void thereAndBackFromR4IsTheResourceThatWasSent() throws Exception {
        Resource read = ForgeMapper.readResource(R4, FhirVersion.R4);
        Resource there = ReleaseConverter.convert(read, FhirVersion.R4, FhirVersion.R5);
        Resource travelled = ForgeMapper.readResource(ForgeMapper.writeResource(there), FhirVersion.R5);
        Resource back = ReleaseConverter.convert(travelled, FhirVersion.R5, FhirVersion.R4);

        assertThat(JSON.readTree(ForgeMapper.writeResource(back))).isEqualTo(JSON.readTree(R4));
    }

    // ---- R5 → R4 ----

    @Test
    void whatOnlyR5HasIsCarriedAsHl7sExtension() throws Exception {
        ConversionReport report = new ConversionReport();
        JsonNode r4 = toR4(R5, report);

        assertThat(extension(r4, R5_IN_R4 + "Encounter.subjectStatus").path("valueCodeableConcept"))
                .isEqualTo(json("{'text':'receiving care'}"));
        List<String> teams = new java.util.ArrayList<>();
        r4.path("extension").forEach(extension -> {
            if (extension.path("url").asString().equals(R5_IN_R4 + "Encounter.careTeam")) {
                teams.add(extension.path("valueReference").path("reference").asString());
            }
        });
        assertThat(teams).containsExactly("CareTeam/t1", "CareTeam/t2");
        assertThat(extension(r4, R5_IN_R4 + "Encounter.plannedStartDate")
                        .path("valueDateTime")
                        .asString())
                .as("a day stays a day")
                .isEqualTo("2021-11-22");
        assertThat(extension(r4, R5_IN_R4 + "Encounter.plannedEndDate")
                        .path("valueDateTime")
                        .asString())
                .as("and an offset the offset it came with")
                .isEqualTo("2021-11-26T10:00:00+02:00");
        for (String gone : List.of("subjectStatus", "careTeam", "plannedStartDate", "plannedEndDate", "actualPeriod")) {
            assertThat(r4.has(gone)).as(gone).isFalse();
        }
        assertThat(r4.path("period")).isEqualTo(json("{'start':'2021-11-23'}"));
        assertThat(r4.path("hospitalization"))
                .isEqualTo(json("{'origin':{'reference':'Location/l0'},'dietPreference':[{'text':'vegetarian'}]}"));
        assertThat(r4.path("location").path(0).path("physicalType").path("text").asString())
                .isEqualTo("ward");
        assertThat(report.lossless()).isTrue();
    }

    @Test
    void aValueThatIsMoreThanTheR4ElementHoldsIsKeptOnTheElement() throws Exception {
        JsonNode r4 = toR4(R5, new ConversionReport());

        // class: R4 shows the first coding; every concept is kept beside it.
        assertThat(r4.path("class").path("code").asString()).isEqualTo("IMP");
        assertThat(r4.path("class").path("extension"))
                .isEqualTo(json("[{'url':'" + R5_IN_R4 + "Encounter.class',"
                        + "'valueCodeableConcept':{'coding':[{'code':'IMP'}],'text':'inpatient'}},"
                        + "{'url':'" + R5_IN_R4 + "Encounter.class',"
                        + "'valueCodeableConcept':{'coding':[{'code':'ACUTE'}]}}]"));
        // serviceType: the concept in the element, the reference beside it — HL7's form.
        assertThat(r4.path("serviceType"))
                .isEqualTo(json("{'extension':[{'url':'" + R5_IN_R4 + "Encounter.serviceType',"
                        + "'valueReference':{'reference':'HealthcareService/h1'}}],'text':'cardiology'}"));
        // diagnosis.condition given as a concept: on the Reference — HL7's form.
        assertThat(r4.path("diagnosis").path(0).path("condition"))
                .isEqualTo(json("{'extension':[{'url':'" + R5_IN_R4 + "Encounter.diagnosis.condition',"
                        + "'valueCodeableConcept':{'text':'angina'}}]}"));
        assertThat(r4.path("diagnosis").path(0).path("use")).isEqualTo(json("{'text':'admission'}"));
        assertThat(extension(r4.path("diagnosis").path(0), R5_IN_R4 + "Encounter.diagnosis.use")
                        .path("valueCodeableConcept"))
                .isEqualTo(json("{'text':'billing'}"));
        // Two conditions: R4 shows the first reference, and both are kept as complex extensions.
        JsonNode second = r4.path("diagnosis").path(1).path("condition");
        assertThat(second.path("reference").asString()).isEqualTo("Condition/c1");
        assertThat(second.path("extension")).hasSize(2);
        assertThat(second.path("extension").path(1).path("extension"))
                .isEqualTo(json("[{'url':'http://hl7.org/fhir/StructureDefinition/_datatype',"
                        + "'valueString':'CodeableReference'},"
                        + "{'url':'concept','valueCodeableConcept':{'text':'second'}}]"));
        // A reason with a use and two values is more than reasonCode and reasonReference hold.
        assertThat(r4.has("reasonCode") || r4.has("reasonReference")).isFalse();
        assertThat(extension(r4, R5_IN_R4 + "Encounter.reason").path("extension"))
                .hasSize(3);
    }

    @Test
    void aValueTheR4ElementHoldsNeedsNoExtension() throws Exception {
        ConversionReport report = new ConversionReport();
        JsonNode r4 = toR4(
                ("{'resourceType':'Encounter','status':'completed','class':[{'coding':[{'code':'AMB'}]}],"
                                + "'serviceType':[{'concept':{'text':'cardiology'}}],"
                                + "'reason':[{'value':[{'concept':{'text':'fever'}}]},"
                                + "{'value':[{'reference':{'reference':'Condition/c0'}}]}],"
                                + "'diagnosis':[{'condition':[{'reference':{'reference':'Condition/c1'}}],"
                                + "'use':[{'text':'admission'}]}]}")
                        .replace('\'', '"'),
                report);

        assertThat(r4)
                .isEqualTo(json("{'resourceType':'Encounter','status':'finished','class':{'code':'AMB'},"
                        + "'serviceType':{'text':'cardiology'},'reasonCode':[{'text':'fever'}],"
                        + "'reasonReference':[{'reference':'Condition/c0'}],"
                        + "'diagnosis':[{'condition':{'reference':'Condition/c1'},'use':{'text':'admission'}}]}"));
        assertThat(report.notes()).isEmpty();
    }

    @Test
    void reasonsInAnOrderR4CannotKeepAreCarriedWhole() throws Exception {
        // A reference before a concept: reasonCode and reasonReference would bring them back swapped.
        String r5 = ("{'resourceType':'Encounter','status':'completed',"
                        + "'reason':[{'value':[{'reference':{'reference':'Condition/c0'}}]},"
                        + "{'value':[{'concept':{'text':'fever'}}]}]}")
                .replace('\'', '"');
        JsonNode r4 = toR4(r5, new ConversionReport());

        assertThat(r4.has("reasonCode") || r4.has("reasonReference")).isFalse();
        assertThat(thereAndBackFromR5(r5)).isEqualTo(JSON.readTree(r5));
    }

    @Test
    void aStatusR4HasNotIsTheNearestOneAndSaysWhatItWas() throws Exception {
        JsonNode r4 = toR4(R5, new ConversionReport());

        assertThat(r4.path("status").asString()).isEqualTo("finished");
        assertThat(extension(r4.path("_status"), R5_IN_R4 + "Encounter.status")
                        .path("valueCode")
                        .asString())
                .isEqualTo("discharged");
        assertThat(toR4("{\"resourceType\":\"Encounter\",\"status\":\"discontinued\"}", new ConversionReport())
                        .path("status")
                        .asString())
                .as("HL7's map has no R4 code for it")
                .isEqualTo("unknown");
    }

    @Test
    void thereAndBackFromR5IsTheResourceThatWasSent() throws Exception {
        assertThat(thereAndBackFromR5(R5)).isEqualTo(JSON.readTree(R5));
    }

    private static JsonNode thereAndBackFromR5(String r5) throws Exception {
        Resource there =
                ReleaseConverter.convert(ForgeMapper.readResource(r5, FhirVersion.R5), FhirVersion.R5, FhirVersion.R4);
        Resource travelled = ForgeMapper.readResource(ForgeMapper.writeResource(there), FhirVersion.R4);
        return JSON.readTree(
                ForgeMapper.writeResource(ReleaseConverter.convert(travelled, FhirVersion.R4, FhirVersion.R5)));
    }

    // ---- what a second read found: nothing is taken that the converter would not have written ----

    private static JsonNode thereAndBackFromR4(String r4) throws Exception {
        Resource there =
                ReleaseConverter.convert(ForgeMapper.readResource(r4, FhirVersion.R4), FhirVersion.R4, FhirVersion.R5);
        Resource travelled = ForgeMapper.readResource(ForgeMapper.writeResource(there), FhirVersion.R5);
        return JSON.readTree(
                ForgeMapper.writeResource(ReleaseConverter.convert(travelled, FhirVersion.R5, FhirVersion.R4)));
    }

    @Test
    void aRankOrAHistoryStatusThatIsOnlyACompanionIsCarriedToo() throws Exception {
        String absent = "{'extension':[{'url':'http://hl7.org/fhir/StructureDefinition/data-absent-reason',"
                + "'valueCode':'unknown'}]}";
        String r4 = ("{'resourceType':'Encounter','status':'finished','class':{'code':'AMB'},"
                        + "'statusHistory':[{'_status':" + absent + ",'period':{'start':'2021-11-22'}}],"
                        + "'diagnosis':[{'condition':{'reference':'Condition/1'},'_rank':" + absent + "}]}")
                .replace('\'', '"');

        JsonNode r5 = toR5(r4, new ConversionReport());
        assertThat(extension(r5.path("diagnosis").path(0), R4_IN_R5 + "Encounter.diagnosis.rank")
                        .path("_valuePositiveInt"))
                .isEqualTo(json(absent));
        assertThat(thereAndBackFromR4(r4)).isEqualTo(JSON.readTree(r4));
    }

    @Test
    void severalExtensionsInHl7sFormAreSeveralValuesAndNotEmptyOnes() throws Exception {
        String url = R5_IN_R4 + "Encounter.serviceType";
        JsonNode r5 = toR5(
                ("{'resourceType':'Encounter','status':'finished','class':{'code':'AMB'},"
                                + "'serviceType':{'coding':[{'code':'1'}],'extension':["
                                + "{'url':'" + url + "','valueReference':{'reference':'HealthcareService/1'}},"
                                + "{'url':'" + url + "','valueReference':{'reference':'HealthcareService/2'}}]},"
                                + "'diagnosis':[{'condition':{'reference':'Condition/1','extension':["
                                + "{'url':'" + R5_IN_R4 + "Encounter.diagnosis.condition',"
                                + "'valueCodeableConcept':{'text':'a'}},"
                                + "{'url':'" + R5_IN_R4 + "Encounter.diagnosis.condition',"
                                + "'valueCodeableConcept':{'text':'b'}}]}}]}")
                        .replace('\'', '"'),
                new ConversionReport());

        assertThat(r5.path("serviceType"))
                .isEqualTo(
                        json("[{'concept':{'coding':[{'code':'1'}]},'reference':{'reference':'HealthcareService/1'}},"
                                + "{'reference':{'reference':'HealthcareService/2'}}]"));
        assertThat(r5.path("diagnosis").path(0).path("condition"))
                .isEqualTo(json("[{'concept':{'text':'a'},'reference':{'reference':'Condition/1'}},"
                        + "{'concept':{'text':'b'}}]"));
    }

    @Test
    void aCodingThatSaysSomethingElseThanTheCarriedClassIsKept() throws Exception {
        JsonNode r5 = toR5(
                ("{'resourceType':'Encounter','status':'finished','class':{'system':'http://example.org','code':'X',"
                                + "'extension':[{'url':'" + R5_IN_R4 + "Encounter.class',"
                                + "'valueCodeableConcept':{'text':'inpatient'}}]}}")
                        .replace('\'', '"'),
                new ConversionReport());

        assertThat(r5.path("class"))
                .isEqualTo(json("[{'coding':[{'system':'http://example.org','code':'X'}]},{'text':'inpatient'}]"));
    }

    @Test
    void anExtensionInAnotherFormStaysAnExtension() throws Exception {
        String url = R5_IN_R4 + "Encounter.subjectStatus";
        JsonNode r5 = toR5(
                ("{'resourceType':'Encounter','status':'finished','class':{'code':'AMB'},'extension':["
                                + "{'url':'" + url + "','valueCodeableConcept':{'text':'first'}},"
                                + "{'url':'" + url + "','valueCodeableConcept':{'text':'second'}},"
                                + "{'url':'" + url + "','valueString':'not a concept'},"
                                + "{'id':'x','url':'" + R5_IN_R4 + "Encounter.careTeam',"
                                + "'valueReference':{'reference':'CareTeam/1'}}]}")
                        .replace('\'', '"'),
                new ConversionReport());

        assertThat(r5.path("subjectStatus")).isEqualTo(json("{'text':'first'}"));
        assertThat(r5.has("careTeam"))
                .as("an extension with an id is not one this converter wrote")
                .isFalse();
        assertThat(r5.path("extension"))
                .isEqualTo(json("[{'url':'" + url + "','valueCodeableConcept':{'text':'second'}},"
                        + "{'url':'" + url + "','valueString':'not a concept'},"
                        + "{'id':'x','url':'" + R5_IN_R4 + "Encounter.careTeam',"
                        + "'valueReference':{'reference':'CareTeam/1'}}]"));
    }

    @Test
    void aStatusChangedSinceItWasConvertedSaysMoreThanTheExtension() throws Exception {
        String kept = "'_status':{'extension':[{'url':'" + R5_IN_R4 + "Encounter.status','valueCode':'discharged'}]}";
        assertThat(toR5(
                                ("{'resourceType':'Encounter','status':'finished'," + kept + "}").replace('\'', '"'),
                                new ConversionReport())
                        .path("status")
                        .asString())
                .as("finished is what discharged was written as: the extension is believed")
                .isEqualTo("discharged");

        JsonNode changed = toR5(
                ("{'resourceType':'Encounter','status':'cancelled'," + kept + "}").replace('\'', '"'),
                new ConversionReport());
        assertThat(changed.path("status").asString()).isEqualTo("cancelled");
        assertThat(changed.path("_status").path("extension")).hasSize(1);
    }

    @Test
    void whatTheConverterHasNoPlaceForIsReportedAndCanBeRefused() {
        Encounter.R5 encounter = new Encounter.R5()
                .setStatus("completed")
                .setVirtualService(List.of(new VirtualServiceDetail().setSessionKey("k")));

        ConversionReport report = new ConversionReport();
        EncounterR4R5.toR4(encounter, report);

        assertThat(report.lossless()).isFalse();
        assertThat(report.notes())
                .filteredOn(note -> note.kind() == Kind.DROPPED)
                .extracting(ConversionReport.Note::element)
                .containsExactly("Encounter.virtualService");
        assertThatThrownBy(() -> EncounterR4R5.toR4(encounter, new ConversionReport().refuseLoss()))
                .isInstanceOf(ConversionException.class)
                .hasMessageContaining("Encounter.virtualService");
    }

    @Test
    void theResultSharesNothingWithTheSource() throws Exception {
        Encounter.R4 source = (Encounter.R4) ForgeMapper.readResource(R4, FhirVersion.R4);
        String before = ForgeMapper.writeResource(source);

        Encounter.R5 converted = EncounterR4R5.toR5(source, new ConversionReport());
        converted.getSubject().setReference("Patient/other");
        converted.getType().get(0).setText("changed");
        converted.getExtension().clear();

        assertThat(ForgeMapper.writeResource(source)).isEqualTo(before);
        assertThat(source.getSubject().getReference()).isEqualTo("Patient/p1");
    }
}
