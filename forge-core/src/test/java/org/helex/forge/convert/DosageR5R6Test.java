package org.helex.forge.convert;

import static org.assertj.core.api.Assertions.assertThat;

import org.helex.forge.datatype.CodeableReference;
import org.helex.forge.datatype.Dosage;
import org.helex.forge.datatype.DosageDetails;
import org.helex.forge.jackson.ForgeMapper;
import org.helex.forge.registry.FhirVersion;
import org.helex.forge.resource.MedicationRequest;
import org.helex.forge.resource.Resource;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

/**
 * R5's list of {@code Dosage} and R6's {@code DosageDetails} ({@code release-conversion.md} § 12):
 * each case converted one way, looked at there, and converted back to exactly what it was.
 */
class DosageR5R6Test {

    private static final ObjectMapper JSON = new ObjectMapper();
    private static final String R5 = "http://hl7.org/fhir/5.0/StructureDefinition/extension-";
    private static final String R6 = "http://hl7.org/fhir/6.0/StructureDefinition/extension-";
    private static final String DAY = "{'value':1,'system':'http://unitsofmeasure.org','code':'d'}";

    private static String request(String dosages) {
        return json("{'resourceType':'MedicationRequest','id':'m1','status':'active','intent':'order',"
                + "'medication':{'concept':{'text':'paracetamol'}},'subject':{'reference':'Patient/p1'},"
                + dosages + "}");
    }

    private static String json(String text) {
        return text.replace('\'', '"');
    }

    /** The resource in the other release, checked to come back as it was. */
    private static JsonNode there(String json, FhirVersion from, FhirVersion to, ConversionReport report)
            throws Exception {
        String there = ReleaseConverter.convert(json, from, to, report);
        String back = ReleaseConverter.convert(there, to, from, new ConversionReport());
        assertThat(JSON.readTree(back)).as("back in " + from).isEqualTo(JSON.readTree(json));
        return JSON.readTree(there);
    }

    private static JsonNode there(String json, FhirVersion from, FhirVersion to) throws Exception {
        return there(json, from, to, new ConversionReport());
    }

    @Test
    void dosagesOfOneSequenceAreOneStepAndTheStepsFollowTheSequence() throws Exception {
        JsonNode r6 = there(
                request("'dosageInstruction':[{'sequence':1,'text':'a'},{'sequence':1,'text':'b'},"
                        + "{'sequence':2,'text':'c'}]"),
                FhirVersion.R5,
                FhirVersion.R6);

        JsonNode steps = r6.path("dosageInstruction").path("step");
        assertThat(steps).hasSize(2);
        assertThat(steps.get(0).path("component"))
                .extracting(d -> d.path("text").asString())
                .containsExactly("a", "b");
        assertThat(steps.get(1).path("component"))
                .extracting(d -> d.path("text").asString())
                .containsExactly("c");
        // The steps say the order; nothing is carried.
        assertThat(r6.toString()).doesNotContain("extension");
    }

    @Test
    void noSequenceAtAllIsOneStep() throws Exception {
        JsonNode r6 = there(
                request("'dosageInstruction':[{'text':'morning'},{'text':'evening'}]"), FhirVersion.R5, FhirVersion.R6);

        assertThat(r6.path("dosageInstruction").path("step")).hasSize(1);
        assertThat(r6.path("dosageInstruction").path("step").get(0).path("component"))
                .hasSize(2);
        assertThat(r6.toString()).doesNotContain("extension");
    }

    @Test
    void aSequenceTheStepsDoNotGiveBackIsCarried() throws Exception {
        // One step gives no sequence on the way back, and steps 1 and 2 not 1 and 3: each original is kept.
        for (String dosages : new String[] {
            "'dosageInstruction':[{'sequence':1,'text':'once'}]",
            "'dosageInstruction':[{'sequence':1,'text':'a'},{'sequence':3,'text':'b'}]"
        }) {
            JsonNode r6 = there(request(dosages), FhirVersion.R5, FhirVersion.R6);

            for (JsonNode step : r6.path("dosageInstruction").path("step")) {
                assertThat(step.path("component")
                                .get(0)
                                .path("extension")
                                .get(0)
                                .path("url")
                                .asString())
                        .isEqualTo(R5 + "Dosage.sequence");
            }
        }
    }

    @Test
    void someWithASequenceAndSomeWithoutAreNotRestructuredButCarried() throws Exception {
        ConversionReport report = new ConversionReport();

        JsonNode r6 = there(
                request("'dosageInstruction':[{'sequence':1,'text':'a'},{'text':'b'}]"),
                FhirVersion.R5,
                FhirVersion.R6,
                report);

        assertThat(r6.path("dosageInstruction").has("step")).isFalse();
        assertThat(report.notes())
                .extracting(ConversionReport.Note::element)
                .contains("MedicationRequest.dosageInstruction");
    }

    @Test
    void theThreeLimitsAreR6sDoseLimitsByScope() throws Exception {
        JsonNode r6 = there(
                request("'dosageInstruction':[{'text':'a','maxDosePerPeriod':[{'numerator':{'value':4},"
                        + "'denominator':" + DAY + "}],'maxDosePerAdministration':{'value':1},"
                        + "'maxDosePerLifetime':{'value':100}}]"),
                FhirVersion.R5,
                FhirVersion.R6);

        JsonNode limits = r6.path("dosageInstruction")
                .path("step")
                .get(0)
                .path("component")
                .get(0)
                .path("safety")
                .path("doseLimit");
        assertThat(limits)
                .extracting(l -> l.path("scope").asString())
                .containsExactly("period", "administration", "lifetime");
        assertThat(limits.get(0).path("valueQuantity").path("value").asInt()).isEqualTo(4);
        assertThat(limits.get(0).path("period").path("code").asString()).isEqualTo("d");
        assertThat(r6.toString()).doesNotContain("extension");
    }

    @Test
    void aPeriodThatIsNotATimeIsCarried() throws Exception {
        JsonNode r6 = there(
                request("'dosageInstruction':[{'text':'a','maxDosePerPeriod':[{'numerator':{'value':4},"
                        + "'denominator':{'value':1,'unit':'course'}}]}]"),
                FhirVersion.R5,
                FhirVersion.R6);

        JsonNode dosage = r6.path("dosageInstruction")
                .path("step")
                .get(0)
                .path("component")
                .get(0);
        assertThat(dosage.has("safety")).isFalse();
        assertThat(dosage.path("extension").get(0).path("url").asString()).isEqualTo(R5 + "Dosage.maxDosePerPeriod");
    }

    @Test
    void theSiteIsTheConceptOfR6sSite() throws Exception {
        JsonNode r6 = there(
                request("'dosageInstruction':[{'text':'a','site':{'text':'left arm'}}]"),
                FhirVersion.R5,
                FhirVersion.R6);

        assertThat(r6.path("dosageInstruction")
                        .path("step")
                        .get(0)
                        .path("component")
                        .get(0)
                        .path("site")
                        .path("concept")
                        .path("text")
                        .asString())
                .isEqualTo("left arm");
    }

    @Test
    void theRenderedInstructionMovesIntoDosageDetails() throws Exception {
        JsonNode r6 = there(
                request("'renderedDosageInstruction':'One tablet a day','dosageInstruction':[{'text':'a'}]"),
                FhirVersion.R5,
                FhirVersion.R6);

        assertThat(r6.has("renderedDosageInstruction")).isFalse();
        assertThat(r6.path("dosageInstruction").path("renderedInstruction").asString())
                .isEqualTo("One tablet a day");
    }

    @Test
    void anActivityDefinitionsDosageIsR6sDosageInstruction() throws Exception {
        JsonNode r6 = there(
                json("{'resourceType':'ActivityDefinition','id':'a1','status':'draft'," + "'dosage':[{'text':'a'}]}"),
                FhirVersion.R5,
                FhirVersion.R6);

        assertThat(r6.has("dosage")).isFalse();
        assertThat(r6.path("dosageInstruction").path("step").get(0).path("component"))
                .hasSize(1);
    }

    @Test
    void r6StepsAreR5SequencesAndOneStepIsNoSequence() throws Exception {
        JsonNode two = there(
                request("'dosageInstruction':{'step':[{'component':[{'text':'a'},{'text':'b'}]},"
                        + "{'component':[{'text':'c'}]}]}"),
                FhirVersion.R6,
                FhirVersion.R5);
        JsonNode one = there(
                request("'dosageInstruction':{'step':[{'component':[{'text':'a'}]}]}"), FhirVersion.R6, FhirVersion.R5);

        assertThat(two.path("dosageInstruction"))
                .extracting(d -> d.path("sequence").asInt())
                .containsExactly(1, 1, 2);
        assertThat(one.path("dosageInstruction").get(0).has("sequence")).isFalse();
    }

    @Test
    void whatR5CannotSayOfADosageIsCarriedAndComesBack() throws Exception {
        // Two limits per administration, a condition, a site that is a reference, a dose that is an Expression.
        JsonNode r5 = there(
                request("'dosageInstruction':{'step':[{'component':[{'text':'a',"
                        + "'condition':[{'code':{'text':'weight'},'operation':'gt','valueQuantity':{'value':50}}],"
                        + "'site':{'reference':{'reference':'BodyStructure/b1'}},"
                        + "'doseAndRate':[{'doseExpression':{'language':'text/cql','expression':'Dose'}}],"
                        + "'safety':{'doseLimit':[{'valueQuantity':{'value':1},'scope':'administration'},"
                        + "{'valueQuantity':{'value':2},'scope':'administration'}]}}]}]}"),
                FhirVersion.R6,
                FhirVersion.R5);

        JsonNode dosage = r5.path("dosageInstruction").get(0);
        assertThat(dosage.has("maxDosePerAdministration")).isFalse();
        assertThat(dosage.path("extension"))
                .extracting(e -> e.path("url").asString())
                .contains(R6 + "Dosage.condition", R6 + "Dosage.safety");
        // R5's site is a concept; the reference is carried inside it.
        assertThat(dosage.path("site").path("extension").get(0).path("url").asString())
                .isEqualTo(R6 + "Dosage.site");
    }

    @Test
    void aStepR5CannotSayLeavesTheWholeToTheShapes() throws Exception {
        ConversionReport report = new ConversionReport();

        JsonNode r5 = there(
                request("'dosageInstruction':{'step':[{'count':3,'component':[{'text':'a'}]}]}"),
                FhirVersion.R6,
                FhirVersion.R5,
                report);

        // The shapes carry the whole DosageDetails, in one R5 Dosage.
        assertThat(r5.path("dosageInstruction")
                        .get(0)
                        .path("extension")
                        .get(0)
                        .path("url")
                        .asString())
                .isEqualTo(R6 + "MedicationRequest.dosageInstruction");
        assertThat(report.notes())
                .extracting(ConversionReport.Note::element)
                .contains("MedicationRequest.dosageInstruction");
    }

    @Test
    void betweenClassesTheR6RequestHoldsItsDosageDetails() {
        Resource r5 =
                ForgeMapper.readResource(request("'dosageInstruction':[{'sequence':1,'text':'a','site':{'text':'arm'}},"
                        + "{'sequence':2,'text':'b'}]"));

        Resource r6 = ReleaseConverter.convert(r5, FhirVersion.R5, FhirVersion.R6);

        DosageDetails details = ((MedicationRequest.R6) r6).getDosageInstruction();
        assertThat(details.getStep()).hasSize(2);
        Dosage.R6 first = details.getStep().get(0).getComponent().get(0);
        assertThat(first.getSite()).isInstanceOf(CodeableReference.class);
        assertThat(first.getSite().getConcept().getText()).isEqualTo("arm");
        assertThat(ForgeMapper.writeResource(ReleaseConverter.convert(r6, FhirVersion.R6, FhirVersion.R5)))
                .isEqualTo(ForgeMapper.writeResource(r5));
    }
}
