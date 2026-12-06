package org.helex.forge.convert;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.Assertions.tuple;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.StringReader;
import java.util.List;
import org.helex.forge.registry.FhirVersion;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.DeserializationFeature;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.cfg.JsonNodeFeature;
import tools.jackson.databind.json.JsonMapper;
import tools.jackson.databind.node.ObjectNode;

/**
 * The rules of the converter that works by shapes alone, one at a time, on two releases written
 * for the test: a resource {@code Thing} that R4 and R5 hold differently in every way the real
 * releases differ.
 */
class StructuralConverterTest {

    /** As the converter reads trees: every whole number one kind of node, every decimal with its digits. */
    private static final JsonMapper JSON = JsonMapper.builder()
            .enable(DeserializationFeature.USE_BIG_DECIMAL_FOR_FLOATS)
            .enable(DeserializationFeature.USE_BIG_INTEGER_FOR_INTS)
            .disable(JsonNodeFeature.STRIP_TRAILING_BIGDECIMAL_ZEROES)
            .build();

    private static final String R4_URL = "http://hl7.org/fhir/4.0/StructureDefinition/extension-";
    private static final String R5_URL = "http://hl7.org/fhir/5.0/StructureDefinition/extension-";
    private static final String DATATYPE = "http://hl7.org/fhir/StructureDefinition/_datatype";

    /** The types both releases have alike. */
    private static final String COMMON = """
            Element	complex-type
            .id	string	0	1
            .extension	Extension	0	*
            Coding	complex-type
            .id	string	0	1
            .extension	Extension	0	*
            .system	uri	0	1
            .code	code	0	1
            CodeableConcept	complex-type
            .id	string	0	1
            .extension	Extension	0	*
            .coding	Coding	0	*
            .text	string	0	1
            Reference	complex-type
            .id	string	0	1
            .extension	Extension	0	*
            .reference	string	0	1
            Period	complex-type
            .id	string	0	1
            .extension	Extension	0	*
            .start	dateTime	0	1
            .end	dateTime	0	1
            Annotation	complex-type
            .id	string	0	1
            .extension	Extension	0	*
            .time	dateTime	0	1
            .text	markdown	1	1
            Bare	resource
            .id	id	0	1
            .name	string	0	1
            Other	resource
            .id	id	0	1
            .extension	Extension	0	*
            .name	string	0	1
            """;

    private static final String R4 = COMMON + """
            Contributor	complex-type
            .id	string	0	1
            .extension	Extension	0	*
            .name	string	1	1
            Extension	complex-type
            .id	string	0	1
            .extension	Extension	0	*
            .url	uri	1	1
            .value[x]	string|code|dateTime|boolean|integer|decimal|Annotation|Coding|CodeableConcept|Reference|Period|Contributor	0	1
            OnlyFour	resource
            .id	id	0	1
            Bare	resource
            .id	id	0	1
            .name	string	0	1
            .old	string	0	1
            Thing	resource
            .id	id	0	1
            .contained	Resource	0	*
            .extension	Extension	0	*
            .modifierExtension	Extension	0	*
            .status	code	1	1	M	http://hl7.org/fhir/ValueSet/encounter-status
            .class	Coding	0	1
            .kind	CodeableConcept	0	1
            .period	Period	0	1
            .size	unsignedInt	0	1
            .note	string	0	*
            .tag	Coding	0	*
            .medication[x]	CodeableConcept|Reference	0	1
            .when[x]	boolean|CodeableConcept	0	1
            .pick[x]	Coding|CodeableConcept	0	1
            .amount[x]	string	0	1
            .when2	date	0	1
            .key	id	0	1
            .comment	string	0	1
            .reasonCode	CodeableConcept	0	*
            .reasonReference	Reference	0	*
            .part	BackboneElement	0	*
            .part.id	string	0	1
            .part.extension	Extension	0	*
            .part.modifierExtension	Extension	0	*
            .part.name	string	1	1
            .part.old	string	0	1
            .part.part	#Thing.part	0	*
            .history	BackboneElement	0	*
            .history.id	string	0	1
            .history.extension	Extension	0	*
            .history.modifierExtension	Extension	0	*
            .history.status	code	1	1
            .history.period	Period	0	1
            .history.value[x]	string|Coding	0	1
            .history.word	string	0	*
            """;

    private static final String R5 = COMMON + """
            CodeableReference	complex-type
            .id	string	0	1
            .extension	Extension	0	*
            .concept	CodeableConcept	0	1
            .reference	Reference	0	1
            Extension	complex-type
            .id	string	0	1
            .extension	Extension	0	*
            .url	uri	1	1
            .value[x]	string|code|dateTime|boolean|integer|integer64|decimal|Annotation|Coding|CodeableConcept|CodeableReference|Reference|Period	0	1
            Other	resource
            .id	id	0	1
            .extension	Extension	0	*
            .name	string	0	1
            .title	string	1	1
            Thing	resource
            .id	id	0	1
            .contained	Resource	0	*
            .extension	Extension	0	*
            .modifierExtension	Extension	0	*
            .status	code	1	1	M	http://hl7.org/fhir/ValueSet/encounter-status
            .class	CodeableConcept	0	*
            .kind	CodeableReference	0	*
            .size	integer64	0	1
            .note	string	0	*
            .tag	CodeableConcept	0	*
            .medication	CodeableReference	0	1
            .when	boolean	0	1
            .pick	CodeableConcept	0	1
            .amount[x]	string|integer64	0	1
            .when2	dateTime	0	1
            .key	string	0	1
            .comment	Annotation	0	*
            .subject	CodeableReference	0	1
            .flag	boolean	0	1	M
            .reason	CodeableReference	0	*
            .part	BackboneElement	0	*
            .part.id	string	0	1
            .part.extension	Extension	0	*
            .part.modifierExtension	Extension	0	*
            .part.name	string	1	1
            .part.added	string	0	1
            .part.part	#Thing.part	0	*
            """;

    private static ReleaseShapes shapes(FhirVersion release, String table) {
        try {
            return ReleaseShapes.read(release, new BufferedReader(new StringReader(table)));
        } catch (IOException e) {
            throw new IllegalStateException(e);
        }
    }

    private static final ReleaseShapes FOUR = shapes(FhirVersion.R4, R4);
    private static final ReleaseShapes FIVE = shapes(FhirVersion.R5, R5);

    private static ObjectNode tree(String json) {
        return (ObjectNode) JSON.readTree(json.replace('\'', '"'));
    }

    private ConversionReport report = new ConversionReport();

    private ObjectNode toR5(ObjectNode r4) {
        report = new ConversionReport();
        return convert(r4, FOUR, FIVE);
    }

    private ObjectNode toR4(ObjectNode r5) {
        report = new ConversionReport();
        return convert(r5, FIVE, FOUR);
    }

    /** The test's pair that HL7's maps would join: Thing.reasonCode and reasonReference into reason. */
    private static final java.util.Set<String> JOINED =
            java.util.Set.of("Thing.reasonCode", "Thing.reasonReference", "Thing.reason");

    private ObjectNode convert(ObjectNode resource, ReleaseShapes from, ReleaseShapes to) {
        return StructuralConverter.convert(resource, from, to, report, inner -> convert(inner, from, to), JOINED);
    }

    private List<String> carried() {
        return report.notes().stream()
                .filter(note -> note.kind() == ConversionReport.Kind.CARRIED)
                .map(ConversionReport.Note::element)
                .toList();
    }

    private List<String> dropped() {
        return report.notes().stream()
                .filter(note -> note.kind() == ConversionReport.Kind.DROPPED)
                .map(ConversionReport.Note::element)
                .toList();
    }

    // ---------------------------------------------------------------------------------------
    // Elements both releases have
    // ---------------------------------------------------------------------------------------

    @Test
    void anElementBothReleasesHaveAlikeIsCopiedWithWhatStandsBesideIt() {
        ObjectNode r4 = tree("{'resourceType':'Thing','id':'t1','status':'active',"
                + "'_status':{'id':'s','extension':[{'url':'http://example.org/why','valueString':'said so'}]},"
                + "'note':['a',null,'c'],'_note':[null,{'id':'n2'},null],"
                + "'extension':[{'url':'http://example.org/x','valuePeriod':{'start':'2021'}}],"
                + "'part':[{'id':'p1','name':'outer','part':[{'name':'inner','part':[{'name':'innermost'}]}]}]}");

        ObjectNode r5 = toR5(r4);

        assertThat(r5).isEqualTo(r4);
        assertThat(r5).isNotSameAs(r4);
        assertThat(report.notes()).isEmpty();
        assertThat(toR4(r5)).isEqualTo(r4);
    }

    @Test
    void oneValueBecomesAListAndAListOfOneBecomesTheValue() {
        ObjectNode r4 = tree("{'resourceType':'Thing','status':'active','class':{'system':'s','code':'IMP'}}");

        ObjectNode r5 = toR5(r4);

        assertThat(r5.path("class"))
                .isEqualTo(
                        tree("{'x':[{'coding':[{'system':'s','code':'IMP'}]}]}").path("x"));
        assertThat(report.notes()).isEmpty();
        assertThat(toR4(r5)).isEqualTo(r4);
        assertThat(report.notes()).isEmpty();
    }

    @Test
    void aConceptOrAReferenceGoesIntoACodeableReferenceAndOutOfItAgain() {
        ObjectNode r4 = tree("{'resourceType':'Thing','status':'active','kind':{'text':'ward'}}");

        ObjectNode r5 = toR5(r4);

        assertThat(r5.path("kind"))
                .isEqualTo(tree("{'x':[{'concept':{'text':'ward'}}]}").path("x"));
        assertThat(toR4(r5)).isEqualTo(r4);
    }

    @Test
    void aNumberBecomesTheTextR5WritesAnInteger64AsAndBack() {
        ObjectNode r4 = tree("{'resourceType':'Thing','status':'active','size':12345678901}");

        ObjectNode r5 = toR5(r4);

        assertThat(r5.path("size").isString()).isTrue();
        assertThat(r5.path("size").asString()).isEqualTo("12345678901");
        assertThat(toR4(r5)).isEqualTo(r4);
    }

    // ---------------------------------------------------------------------------------------
    // Elements the other release has not
    // ---------------------------------------------------------------------------------------

    @Test
    void anElementTheOtherReleaseHasNotIsCarriedWhereItWouldHaveBeen() {
        ObjectNode r4 = tree("{'resourceType':'Thing','status':'active','period':{'start':'2021','end':'2022'},"
                + "'part':[{'name':'a','old':'was','_old':{'id':'o1'}}]}");

        ObjectNode r5 = toR5(r4);

        assertThat(r5.has("period")).isFalse();
        assertThat(r5.path("extension"))
                .isEqualTo(tree("{'x':[{'url':'" + R4_URL + "Thing.period',"
                                + "'valuePeriod':{'start':'2021','end':'2022'}}]}")
                        .path("x"));
        assertThat(r5.path("part").path(0))
                .isEqualTo(tree("{'name':'a','extension':[{'url':'" + R4_URL
                        + "Thing.part.old','valueString':'was','_valueString':{'id':'o1'}}]}"));
        assertThat(carried()).containsExactly("Thing.period", "Thing.part.old");
        assertThat(toR4(r5)).isEqualTo(r4);
    }

    @Test
    void aBackboneElementIsCarriedAsOneSubExtensionPerChild() {
        ObjectNode r4 = tree("{'resourceType':'Thing','status':'active','history':["
                + "{'id':'h1','status':'planned','period':{'start':'2020'},'valueCoding':{'code':'c'},"
                + "'word':['x','y'],'_word':[null,{'id':'w2'}],"
                + "'extension':[{'url':'http://example.org/own','valueBoolean':true}],"
                + "'modifierExtension':[{'url':'http://example.org/not','valueBoolean':true}]},"
                + "{'status':'done','valueString':'text'}]}");

        ObjectNode r5 = toR5(r4);

        assertThat(r5.path("extension"))
                .isEqualTo(tree("{'x':[{'url':'" + R4_URL + "Thing.history','id':'h1','extension':["
                                + "{'url':'status','valueCode':'planned'},"
                                + "{'url':'period','valuePeriod':{'start':'2020'}},"
                                + "{'url':'value','valueCoding':{'code':'c'}},"
                                + "{'url':'word','valueString':'x'},"
                                + "{'url':'word','valueString':'y','_valueString':{'id':'w2'}},"
                                + "{'url':'http://example.org/own','valueBoolean':true},"
                                + "{'url':'modifierExtension','extension':["
                                + "{'url':'http://example.org/not','valueBoolean':true}]}]},"
                                + "{'url':'" + R4_URL + "Thing.history','extension':["
                                + "{'url':'status','valueCode':'done'},{'url':'value','valueString':'text'}]}]}")
                        .path("x"));
        assertThat(toR4(r5)).isEqualTo(r4);
    }

    @Test
    void aDatatypeTheOtherReleaseHasNotIsCarriedWithItsName() {
        ObjectNode r5 = tree("{'resourceType':'Thing','status':'active',"
                + "'subject':{'concept':{'text':'bed'},'reference':{'reference':'Location/1'}}}");

        ObjectNode r4 = toR4(r5);

        assertThat(r4.path("extension"))
                .isEqualTo(tree("{'x':[{'url':'" + R5_URL + "Thing.subject','extension':["
                                + "{'url':'" + DATATYPE + "','valueString':'CodeableReference'},"
                                + "{'url':'concept','valueCodeableConcept':{'text':'bed'}},"
                                + "{'url':'reference','valueReference':{'reference':'Location/1'}}]}]}")
                        .path("x"));
        assertThat(toR5(r4)).isEqualTo(r5);
    }

    @Test
    void anElementThatModifiesGoesIntoModifierExtension() {
        ObjectNode r5 = tree("{'resourceType':'Thing','status':'active','flag':true}");

        ObjectNode r4 = toR4(r5);

        assertThat(r4.has("extension")).isFalse();
        assertThat(r4.path("modifierExtension"))
                .isEqualTo(tree("{'x':[{'url':'" + R5_URL + "Thing.flag','valueBoolean':true}]}")
                        .path("x"));
        assertThat(toR5(r4)).isEqualTo(r5);
    }

    // ---------------------------------------------------------------------------------------
    // A value that does not fit the type the other release gives the element
    // ---------------------------------------------------------------------------------------

    @Test
    void aValueTheOtherTypeCannotHoldIsCarriedInTheElementItself() {
        ObjectNode r5 = tree("{'resourceType':'Thing','status':'active',"
                + "'class':[{'coding':[{'code':'IMP'}],'text':'inpatient'}],"
                + "'kind':[{'concept':{'text':'ward'},'reference':{'reference':'Location/1'}}]}");

        ObjectNode r4 = toR4(r5);

        assertThat(r4.has("extension")).isFalse();
        assertThat(r4.path("class"))
                .isEqualTo(tree("{'extension':[{'url':'" + R5_URL + "Thing.class',"
                        + "'valueCodeableConcept':{'coding':[{'code':'IMP'}],'text':'inpatient'}}]}"));
        assertThat(r4.path("kind")
                        .path("extension")
                        .path(0)
                        .path("extension")
                        .path(0)
                        .path("valueString")
                        .asString())
                .isEqualTo("CodeableReference");
        assertThat(carried()).containsExactly("Thing.class", "Thing.kind");
        assertThat(toR5(r4)).isEqualTo(r5);
    }

    @Test
    void theFirstOfAListStaysAndTheRestIsCarriedInItsOrder() {
        ObjectNode r5 = tree("{'resourceType':'Thing','status':'active','class':["
                + "{'coding':[{'code':'a'}]},{'coding':[{'code':'b'}]},{'coding':[{'code':'c'}]}]}");

        ObjectNode r4 = toR4(r5);

        assertThat(r4.path("class")).isEqualTo(tree("{'code':'a'}"));
        assertThat(r4.path("extension")).hasSize(2);
        assertThat(r4.path("extension").path(1).path("valueCodeableConcept"))
                .isEqualTo(tree("{'coding':[{'code':'c'}]}"));
        assertThat(toR5(r4)).isEqualTo(r5);
    }

    @Test
    void aValueInAListThatDoesNotFitKeepsItsPlace() {
        ObjectNode r5 = tree("{'resourceType':'Thing','status':'active','tag':["
                + "{'coding':[{'code':'a'}]},{'text':'not a coding'},{'coding':[{'code':'c'}]}]}");

        ObjectNode r4 = toR4(r5);

        assertThat(r4.path("tag"))
                .isEqualTo(tree("{'x':[{'code':'a'},{'extension':[{'url':'" + R5_URL + "Thing.tag',"
                                + "'valueCodeableConcept':{'text':'not a coding'}}]},{'code':'c'}]}")
                        .path("x"));
        assertThat(r4.has("extension")).isFalse();
        assertThat(toR5(r4)).isEqualTo(r5);
    }

    @Test
    void aChoiceOfConceptOrReferenceMeetsTheCodeableReferenceOfTheSameName() {
        ObjectNode r4 = tree(
                "{'resourceType':'Thing','status':'active'," + "'medicationReference':{'reference':'Medication/1'}}");

        ObjectNode r5 = toR5(r4);

        assertThat(r5.path("medication")).isEqualTo(tree("{'reference':{'reference':'Medication/1'}}"));
        assertThat(report.notes()).isEmpty();
        assertThat(toR4(r5)).isEqualTo(r4);

        ObjectNode both = tree("{'resourceType':'Thing','status':'active',"
                + "'medication':{'concept':{'text':'aspirin'},'reference':{'reference':'Medication/1'}}}");
        ObjectNode held = toR4(both);
        assertThat(held.path("medicationCodeableConcept")
                        .path("extension")
                        .path(0)
                        .path("url")
                        .asString())
                .isEqualTo(R5_URL + "Thing.medication");
        assertThat(toR5(held)).isEqualTo(both);
    }

    @Test
    void aCodeAndAReferenceInTwoElementsMeetInOneCodeableReferenceAndPartAgain() {
        // The reference first in the source: R5 has the concepts first all the same, so that the
        // way back can tell where each goes.
        ObjectNode r4 = tree("{'resourceType':'Thing','status':'active',"
                + "'reasonReference':[{'reference':'Condition/c1'}],"
                + "'reasonCode':[{'text':'pain'},{'text':'fever'}]}");

        ObjectNode r5 = toR5(r4);

        assertThat(r5.path("reason"))
                .isEqualTo(tree("{'x':[{'concept':{'text':'pain'}},{'concept':{'text':'fever'}},"
                                + "{'reference':{'reference':'Condition/c1'}}]}")
                        .path("x"));
        assertThat(r5.has("extension")).isFalse();
        assertThat(report.notes()).isEmpty();
        ObjectNode back = toR4(r5);
        assertThat(back.path("reasonCode")).isEqualTo(r4.path("reasonCode"));
        assertThat(back.path("reasonReference")).isEqualTo(r4.path("reasonReference"));
        assertThat(report.notes()).isEmpty();
    }

    @Test
    void aCodeableReferenceThatCannotPartTheSameWayBackIsCarriedWhole() {
        // A value with both a concept and a reference, and a reference before a concept: R4's two
        // elements cannot say either, so the whole element goes as an extension and comes home.
        for (String reason : List.of(
                "[{'concept':{'text':'pain'},'reference':{'reference':'Condition/c1'}}]",
                "[{'reference':{'reference':'Condition/c1'}},{'concept':{'text':'pain'}}]")) {
            ObjectNode r5 = tree("{'resourceType':'Thing','status':'active','reason':" + reason + "}");

            ObjectNode r4 = toR4(r5);

            assertThat(r4.has("reasonCode")).isFalse();
            assertThat(r4.has("reasonReference")).isFalse();
            assertThat(carried()).containsOnly("Thing.reason");
            assertThat(toR5(r4)).isEqualTo(r5);
        }
    }

    @Test
    void aChoiceMeetsTheOneTypeTheOtherReleaseKept() {
        ObjectNode r4 = tree("{'resourceType':'Thing','status':'active','whenBoolean':true}");
        assertThat(toR5(r4).path("when").asBoolean(false)).isTrue();
        assertThat(toR4(toR5(r4))).isEqualTo(r4);

        // The type R5 dropped is carried on the primitive R5 has in its place.
        ObjectNode concept = tree("{'resourceType':'Thing','status':'active','whenCodeableConcept':{'text':'pain'}}");
        ObjectNode r5 = toR5(concept);
        assertThat(r5.has("when")).isFalse();
        assertThat(r5.path("_when"))
                .isEqualTo(tree(
                        "{'extension':[{'url':'" + R4_URL + "Thing.when','valueCodeableConcept':{'text':'pain'}}]}"));
        assertThat(toR4(r5)).isEqualTo(concept);
    }

    @Test
    void aValueIsNotWrappedIntoATypeItsOwnElementCouldHaveHeld() {
        // R4 allows a Coding or a CodeableConcept, R5 the CodeableConcept only. A Coding wrapped into
        // one could not be told, on the way back, from a CodeableConcept that was one all along.
        ObjectNode coding = tree("{'resourceType':'Thing','status':'active','pickCoding':{'code':'a'}}");
        ObjectNode r5 = toR5(coding);
        assertThat(r5.path("pick").path("extension").path(0).path("valueCoding"))
                .isEqualTo(tree("{'code':'a'}"));
        assertThat(toR4(r5)).isEqualTo(coding);

        ObjectNode concept =
                tree("{'resourceType':'Thing','status':'active'," + "'pickCodeableConcept':{'coding':[{'code':'a'}]}}");
        assertThat(toR5(concept).path("pick")).isEqualTo(tree("{'coding':[{'code':'a'}]}"));
        assertThat(toR4(toR5(concept))).isEqualTo(concept);
    }

    @Test
    void textMeetsTheAnnotationThatSaysNoMoreThanIt() {
        ObjectNode r4 = tree("{'resourceType':'Thing','status':'active','comment':'see chart','_comment':{'id':'c1'}}");

        ObjectNode r5 = toR5(r4);

        assertThat(r5.path("comment"))
                .isEqualTo(
                        tree("{'x':[{'text':'see chart','_text':{'id':'c1'}}]}").path("x"));
        assertThat(report.notes()).isEmpty();
        assertThat(toR4(r5)).isEqualTo(r4);

        // An annotation that says when is more than text: it is carried on the text R4 has.
        ObjectNode dated =
                tree("{'resourceType':'Thing','status':'active','comment':[{'text':'see chart','time':'2021-11-23'}]}");
        ObjectNode held = toR4(dated);
        assertThat(held.has("comment")).isFalse();
        assertThat(held.path("_comment").path("extension").path(0).path("valueAnnotation"))
                .isEqualTo(tree("{'text':'see chart','time':'2021-11-23'}"));
        assertThat(toR5(held)).isEqualTo(dated);
    }

    @Test
    void anElementTheOtherReleaseRequiresAndTheResourceHasNothingForIsSaidToBeAbsent() {
        // R5's Other requires a title; R4's has none. Nothing is lost, and nothing is made up.
        ObjectNode r4 = tree("{'resourceType':'Other','id':'o1','name':'n'}");

        ObjectNode r5 = toR5(r4);

        assertThat(r5).isEqualTo(r4);
        assertThat(report.notes())
                .extracting(ConversionReport.Note::kind, ConversionReport.Note::element)
                .containsExactly(tuple(ConversionReport.Kind.ABSENT, "Other.title"));
        assertThat(report.complete()).isFalse();
        assertThat(report.lossless()).isTrue();

        toR4(r5);
        assertThat(report.complete()).isTrue();
    }

    @Test
    void aPrimitiveTypeAnExtensionCannotHaveKeepsItsNameOnTheWay() {
        // R5 allows amountString and amountInteger64, R4 the string only, and R4's Extension has no
        // valueInteger64. Carried as plain text the number would come home as a string.
        ObjectNode r5 = tree("{'resourceType':'Thing','status':'active','amountInteger64':'5'}");

        ObjectNode r4 = toR4(r5);

        assertThat(r4.has("amountString")).isFalse();
        assertThat(r4.path("_amountString").path("extension").path(0).path("extension"))
                .isEqualTo(tree("{'x':[{'url':'" + DATATYPE + "','valueString':'integer64'},"
                                + "{'url':'value','valueString':'5'}]}")
                        .path("x"));
        assertThat(toR5(r4)).isEqualTo(r5);

        ObjectNode text = tree("{'resourceType':'Thing','status':'active','amountString':'5'}");
        assertThat(toR5(toR4(text))).isEqualTo(text);
    }

    @Test
    void aDateOrTimeGoesIntoAnotherTypeOnlyWhenItsValueIsOneThatTypeAllows() {
        // R4's date is a dateTime too; R5's dateTime is a date only without a time of day.
        ObjectNode r4 = tree("{'resourceType':'Thing','status':'active','when2':'2021-11','key':'a-1'}");
        ObjectNode r5 = toR5(r4);
        assertThat(r5.path("when2").asString()).isEqualTo("2021-11");
        assertThat(report.notes()).isEmpty();
        assertThat(toR4(r5)).isEqualTo(r4);

        ObjectNode timed = tree("{'resourceType':'Thing','status':'active','when2':'2021-11-23T10:00:00Z'}");
        ObjectNode held = toR4(timed);
        assertThat(held.has("when2")).isFalse();
        assertThat(held.path("_when2")
                        .path("extension")
                        .path(0)
                        .path("valueDateTime")
                        .asString())
                .isEqualTo("2021-11-23T10:00:00Z");
        assertThat(carried()).containsExactly("Thing.when2");
        assertThat(toR5(held)).isEqualTo(timed);
    }

    @Test
    void otherTextIsNotCheckedAgainstTheTypeItGoesInto() {
        // HL7's own element ids are not what the id type allows; a string that is no id still goes
        // into the id of the same name, or it could not come back from the string it went into.
        ObjectNode r5 = tree("{'resourceType':'Thing','status':'active','key':'Patient.name:official'}");
        ObjectNode r4 = toR4(r5);
        assertThat(r4.path("key").asString()).isEqualTo("Patient.name:official");
        assertThat(toR5(r4)).isEqualTo(r5);
    }

    @Test
    void twoTypesOfOneChoiceElementDoNotWriteOverEachOther() {
        // Not FHIR, and still not a reason to lose one of them without a word.
        ObjectNode r4 = tree("{'resourceType':'Thing','status':'active',"
                + "'medicationReference':{'reference':'Medication/1'},'medicationCodeableConcept':{'text':'aspirin'}}");

        ObjectNode r5 = toR5(r4);

        assertThat(r5.path("medication")).isEqualTo(tree("{'reference':{'reference':'Medication/1'}}"));
        assertThat(r5.path("extension").path(0).path("valueCodeableConcept")).isEqualTo(tree("{'text':'aspirin'}"));
        assertThat(report.lossless()).isTrue();
    }

    @Test
    void whatIsNotFhirIsRefusedWhereItWouldOtherwiseBeLost() {
        assertThatThrownBy(() -> toR5(tree("{'resourceType':'Thing','status':'active','_status':'x'}")))
                .isInstanceOf(ConversionException.class)
                .hasMessageStartingWith("What stands beside a primitive is not an object");
        assertThatThrownBy(() -> toR5(tree("{'resourceType':'Thing','status':'active','extension':{'url':'x'}}")))
                .isInstanceOf(ConversionException.class)
                .hasMessage("Thing.extension is not a list");
    }

    // ---------------------------------------------------------------------------------------
    // Codes
    // ---------------------------------------------------------------------------------------

    @Test
    void aCodeTheOtherReleaseHasAnotherCodeForIsTranslatedAndKeptBesideIt() {
        // Thing.status is bound to the value set of Encounter.status, for which HL7 publishes a map.
        ObjectNode r4 = tree("{'resourceType':'Thing','status':'arrived','_status':{'id':'s1'}}");

        ObjectNode r5 = toR5(r4);

        assertThat(r5.path("status").asString()).isEqualTo("planned");
        assertThat(r5.path("_status"))
                .isEqualTo(
                        tree("{'id':'s1','extension':[{'url':'" + R4_URL + "Thing.status','valueCode':'arrived'}]}"));
        assertThat(report.notes())
                .extracting(ConversionReport.Note::kind, ConversionReport.Note::element)
                .containsExactly(tuple(ConversionReport.Kind.APPROXIMATED, "Thing.status"));
        assertThat(toR4(r5)).isEqualTo(r4);

        ObjectNode same = tree("{'resourceType':'Thing','status':'in-progress'}");
        assertThat(toR5(same)).isEqualTo(same);
        assertThat(report.notes()).isEmpty();
    }

    @Test
    void theCodeKeptBesideIsNotPutBackOnceTheCodeWasChanged() {
        ObjectNode r5 = tree("{'resourceType':'Thing','status':'completed'," + "'_status':{'extension':[{'url':'"
                + R4_URL + "Thing.status','valueCode':'arrived'}]}}");

        ObjectNode r4 = toR4(r5);

        // "arrived" would have become "planned"; the resource says "completed" now, and that counts.
        assertThat(r4.path("status").asString()).isEqualTo("finished");
        assertThat(r4.path("_status").path("extension")).hasSize(2);
    }

    @Test
    void aCodeTheOtherReleaseHasNoneForIsCarriedOnTheElement() {
        ObjectNode r5 = tree("{'resourceType':'Thing','status':'discontinued'}");

        ObjectNode r4 = toR4(r5);

        assertThat(r4.has("status")).isFalse();
        assertThat(r4.path("_status"))
                .isEqualTo(tree("{'extension':[{'url':'" + R5_URL + "Thing.status','valueCode':'discontinued'}]}"));
        assertThat(toR5(r4)).isEqualTo(r5);
    }

    // ---------------------------------------------------------------------------------------
    // Extensions
    // ---------------------------------------------------------------------------------------

    @Test
    void anExtensionsValueOfATypeTheOtherReleaseHasNotBecomesSubExtensionsAndBack() {
        ObjectNode r5 = tree("{'resourceType':'Thing','status':'active','extension':["
                + "{'url':'http://example.org/where','id':'e1','valueCodeableReference':"
                + "{'concept':{'text':'bed'},'extension':[{'url':'http://example.org/inner','valueCode':'x'}]}},"
                + "{'url':'http://example.org/count','valueInteger64':'9000000000'}]}");

        ObjectNode r4 = toR4(r5);

        assertThat(r4.path("extension").path(0))
                .isEqualTo(tree("{'url':'http://example.org/where','id':'e1','extension':["
                        + "{'url':'" + DATATYPE + "','valueString':'CodeableReference'},"
                        + "{'url':'concept','valueCodeableConcept':{'text':'bed'}},"
                        + "{'url':'http://example.org/inner','valueCode':'x'}]}"));
        assertThat(r4.path("extension").path(1))
                .isEqualTo(tree("{'url':'http://example.org/count','extension':["
                        + "{'url':'" + DATATYPE + "','valueString':'integer64'},"
                        + "{'url':'value','valueString':'9000000000'}]}"));
        assertThat(carried()).containsExactly("Extension.valueCodeableReference", "Extension.valueInteger64");
        assertThat(toR5(r4)).isEqualTo(r5);
    }

    @Test
    void anR4OnlyTypeAsAnExtensionsValueGoesTheSameWayInTheOtherDirection() {
        ObjectNode r4 = tree("{'resourceType':'Thing','status':'active','extension':["
                + "{'url':'http://example.org/by','valueContributor':{'name':'Tamm'}}]}");

        ObjectNode r5 = toR5(r4);

        assertThat(r5.path("extension").path(0).has("valueContributor")).isFalse();
        assertThat(r5.path("extension").path(0).path("extension").path(1))
                .isEqualTo(tree("{'url':'name','valueString':'Tamm'}"));
        assertThat(toR4(r5)).isEqualTo(r4);
    }

    @Test
    void anExtensionUnderACrossVersionUrlInAnotherFormStaysAnExtension() {
        // With an id beside a value, with a value of a type the element does not have, with a child
        // the element does not have, a second one where the element holds one: none is ours.
        ObjectNode r5 = tree("{'resourceType':'Thing','status':'active','extension':["
                + "{'url':'" + R4_URL + "Thing.period','id':'x','valuePeriod':{'start':'2021'}},"
                + "{'url':'" + R4_URL + "Thing.period','valueString':'2021'},"
                + "{'url':'" + R4_URL + "Thing.history','extension':[{'url':'nonsense','valueString':'x'}]},"
                + "{'url':'" + R4_URL + "Thing.period','valuePeriod':{'start':'2021'}},"
                + "{'url':'" + R4_URL + "Thing.period','valuePeriod':{'start':'2022'}},"
                + "{'url':'" + R4_URL + "Thing.nonsense','valueString':'x'}]}");

        ObjectNode r4 = toR4(r5);

        assertThat(r4.path("period")).isEqualTo(tree("{'start':'2021'}"));
        assertThat(r4.path("extension")).hasSize(5);
        assertThat(r4.path("extension")
                        .path(3)
                        .path("valuePeriod")
                        .path("start")
                        .asString())
                .isEqualTo("2022");
    }

    @Test
    void anElementAlreadyThereIsNotOverwrittenByAnExtensionForIt() {
        ObjectNode r5 = tree("{'resourceType':'Thing','status':'active','class':[{'coding':[{'code':'a'}]}],"
                + "'extension':[{'url':'" + R4_URL + "Thing.class','valueCoding':{'code':'b'}}]}");

        ObjectNode r4 = toR4(r5);

        assertThat(r4.path("class")).isEqualTo(tree("{'code':'a'}"));
        assertThat(r4.path("extension")).hasSize(1);
    }

    // ---------------------------------------------------------------------------------------
    // Resources inside, and what cannot be converted
    // ---------------------------------------------------------------------------------------

    @Test
    void aContainedResourceIsConvertedToo() {
        ObjectNode r4 = tree("{'resourceType':'Thing','status':'active','contained':["
                + "{'resourceType':'Thing','id':'c1','status':'old','period':{'start':'2019'}}]}");

        ObjectNode r5 = toR5(r4);

        assertThat(r5.path("contained").path(0).has("period")).isFalse();
        assertThat(r5.path("contained")
                        .path(0)
                        .path("extension")
                        .path(0)
                        .path("url")
                        .asString())
                .isEqualTo(R4_URL + "Thing.period");
        assertThat(toR4(r5)).isEqualTo(r4);
    }

    @Test
    void aTypeTheOtherReleaseHasNotIsRefusedByNameAlsoWhenContained() {
        assertThatThrownBy(() -> toR5(tree("{'resourceType':'OnlyFour','id':'x'}")))
                .isInstanceOf(ConversionException.class)
                .hasMessage("R5 has no resource type OnlyFour");
        assertThatThrownBy(() -> toR5(tree("{'resourceType':'Thing','status':'active',"
                        + "'contained':[{'resourceType':'OnlyFour','id':'x'}]}")))
                .isInstanceOf(ConversionException.class)
                .hasMessage("R5 has no resource type OnlyFour");
        assertThatThrownBy(() -> toR5(tree("{'resourceType':'Nonsense'}")))
                .isInstanceOf(ConversionException.class)
                .hasMessage("R4 has no resource type Nonsense");
    }

    /** Two releases with Basic, one of them with a type the other has not. */
    private static final String WITH_BASIC = """
            Element	complex-type
            .id	string	0	1
            .extension	Extension	0	*
            Extension	complex-type
            .id	string	0	1
            .extension	Extension	0	*
            .url	uri	1	1
            .value[x]	string|code|boolean|Identifier	0	1
            Identifier	complex-type
            .id	string	0	1
            .extension	Extension	0	*
            .value	string	0	1
            Meta	complex-type
            .id	string	0	1
            .extension	Extension	0	*
            .profile	canonical	0	*
            CodeableConcept	complex-type
            .id	string	0	1
            .extension	Extension	0	*
            .text	string	0	1
            Basic	resource
            .id	id	0	1
            .meta	Meta	0	1
            .extension	Extension	0	*
            .modifierExtension	Extension	0	*	M
            .identifier	Identifier	0	*
            .code	CodeableConcept	1	1
            """;

    @Test
    void aTypeTheOtherReleaseHasNotGoesAsBasicUnderHl7sProfileAndComesHome() {
        ReleaseShapes four = shapes(FhirVersion.R4, WITH_BASIC + """
                OnlyFour	resource
                .id	id	0	1
                .meta	Meta	0	1
                .extension	Extension	0	*
                .modifierExtension	Extension	0	*	M
                .identifier	Identifier	0	1
                .status	code	1	1	M
                .label	string	0	1
                """);
        ReleaseShapes five = shapes(FhirVersion.R5, WITH_BASIC);
        ObjectNode r4 = tree("{'resourceType':'OnlyFour','id':'x','identifier':{'value':'42'},"
                + "'status':'active','label':'one'}");

        ObjectNode basic = StructuralConverter.convert(r4, four, five, report, inner -> inner);

        assertThat(basic)
                .isEqualTo(tree("{'resourceType':'Basic','id':'x','identifier':[{'value':'42'}],"
                        + "'meta':{'profile':['http://hl7.org/fhir/4.0/StructureDefinition/profile-OnlyFour']},"
                        + "'extension':[{'url':'" + R4_URL + "OnlyFour.label','valueString':'one'}],"
                        + "'modifierExtension':[{'url':'" + R4_URL + "OnlyFour.status','valueCode':'active'}]}"));
        assertThat(report.notes())
                .extracting(ConversionReport.Note::kind, ConversionReport.Note::element)
                .contains(
                        tuple(ConversionReport.Kind.CARRIED, "OnlyFour"),
                        tuple(ConversionReport.Kind.ABSENT, "Basic.code"));

        report = new ConversionReport();
        assertThat(StructuralConverter.convert(basic, five, four, report, inner -> inner))
                .isEqualTo(r4);
    }

    @Test
    void theProfilesAResourceHadComeHomeInTheirOrderWithWhatStandsBesideThem() {
        ReleaseShapes four = shapes(FhirVersion.R4, WITH_BASIC + """
                OnlyFour	resource
                .id	id	0	1
                .meta	Meta	0	1
                .extension	Extension	0	*
                """);
        ReleaseShapes five = shapes(FhirVersion.R5, WITH_BASIC);
        ObjectNode r4 =
                tree("{'resourceType':'OnlyFour','meta':{'profile':['http://example.org/a','http://example.org/b'],"
                        + "'_profile':[null,{'id':'b'}]}}");

        ObjectNode basic = StructuralConverter.convert(r4, four, five, report, inner -> inner);

        assertThat(basic.path("meta").path("profile").path(0).asString())
                .isEqualTo("http://hl7.org/fhir/4.0/StructureDefinition/profile-OnlyFour");
        assertThat(basic.path("meta").path("_profile").path(2).path("id").asString())
                .isEqualTo("b");
        assertThat(StructuralConverter.convert(basic, five, four, report, inner -> inner))
                .isEqualTo(r4);
        // A Basic whose first profile is another stays a Basic.
        ObjectNode other = tree("{'resourceType':'Basic','meta':{'profile':['http://example.org/a',"
                + "'http://hl7.org/fhir/4.0/StructureDefinition/profile-OnlyFour']}}");
        assertThat(StructuralConverter.convert(other, five, four, report, inner -> inner)
                        .path("resourceType")
                        .asString())
                .isEqualTo("Basic");
    }

    @Test
    void whatHasNoPlaceAtAllIsReportedAsDropped() {
        // A resource without extensions cannot carry an element; an element its own release does
        // not define is not one to carry.
        ObjectNode r5 = toR5(tree("{'resourceType':'Bare','id':'b','name':'n','old':'was'}"));
        assertThat(r5).isEqualTo(tree("{'resourceType':'Bare','id':'b','name':'n'}"));
        assertThat(dropped()).containsExactly("Bare.old");
        assertThat(report.lossless()).isFalse();

        toR5(tree("{'resourceType':'Other','name':'n','nonsense':1}"));
        assertThat(dropped()).containsExactly("Other.nonsense");
    }

    @Test
    void theResultSharesNothingWithWhatWasGiven() {
        ObjectNode r4 = tree("{'resourceType':'Thing','status':'active','note':['a'],"
                + "'part':[{'name':'a'}],'extension':[{'url':'http://example.org/x','valueString':'y'}]}");
        JsonNode before = r4.deepCopy();

        ObjectNode r5 = toR5(r4);
        ((ObjectNode) r5.path("part").path(0)).put("name", "changed");
        ((ObjectNode) r5.path("extension").path(0)).put("valueString", "changed");

        assertThat(r4).isEqualTo(before);
    }
}
