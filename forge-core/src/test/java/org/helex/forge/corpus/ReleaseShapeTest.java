package org.helex.forge.corpus;

import static org.assertj.core.api.Assertions.assertThat;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import org.helex.forge.registry.FhirVersion;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

/**
 * The check that tells a converted resource from one handed through: every element named must be
 * one the release defines, in the form it defines. The definitions here are a few rows written for
 * the test; the corpus reads the real ones from the FHIR package cache.
 */
class ReleaseShapeTest {

    @TempDir
    Path folder;

    private ReleaseShape shape;

    /** A row is {@code name type}: {@code name*} for a list, {@code name!} for a required element. */
    private void define(String type, String kind, String... rows) throws IOException {
        StringBuilder json = new StringBuilder("{\"resourceType\":\"StructureDefinition\",\"kind\":\"" + kind
                + "\",\"type\":\"" + type + "\",\"snapshot\":{\"element\":[{\"path\":\"" + type + "\"}");
        for (String row : rows) {
            String[] parts = row.split(" ");
            boolean many = parts[0].endsWith("*");
            boolean required = parts[0].endsWith("!");
            String name = many || required ? parts[0].substring(0, parts[0].length() - 1) : parts[0];
            json.append(",{\"path\":\"")
                    .append(type)
                    .append('.')
                    .append(name)
                    .append("\",\"min\":")
                    .append(required ? 1 : 0)
                    .append(",\"max\":\"")
                    .append(many ? "*" : "1")
                    .append('"');
            if (parts[1].startsWith("#")) {
                json.append(",\"contentReference\":\"").append(parts[1]).append('"');
            } else {
                json.append(",\"type\":[");
                String[] codes = parts[1].split("\\|");
                for (int i = 0; i < codes.length; i++) {
                    json.append(i == 0 ? "" : ",")
                            .append("{\"code\":\"")
                            .append(codes[i])
                            .append("\"}");
                }
                json.append(']');
            }
            json.append('}');
        }
        Files.writeString(
                folder.resolve("StructureDefinition-" + type + ".json"), json.append("]}}"), StandardCharsets.UTF_8);
    }

    @BeforeEach
    void anR4InSmall() throws IOException {
        define("Element", "complex-type", "id string", "extension* Extension");
        define("Extension", "complex-type", "id string", "extension* Extension", "url! uri", "value[x] string|Period");
        define("Period", "complex-type", "id string", "extension* Extension", "start dateTime", "end dateTime");
        define("Coding", "complex-type", "id string", "extension* Extension", "code code");
        define("Location", "resource", "id id", "name string");
        define(
                "Encounter",
                "resource",
                "id id",
                "contained* Resource",
                "extension* Extension",
                "status! code",
                "class Coding",
                "period Period",
                "participant* BackboneElement",
                "participant.id string",
                "participant.extension* Extension",
                "participant.period Period",
                "item* BackboneElement",
                "item.text! string",
                "item.item* #Encounter.item");
        shape = ReleaseShape.from(folder, FhirVersion.R4);
    }

    private List<String> violations(String json) throws IOException {
        return shape.violations(JsonDifference.tree(json.replace('\'', '"')));
    }

    @Test
    void aResourceOfTheReleaseHasNone() throws IOException {
        assertThat(violations("{'resourceType':'Encounter','id':'e1','status':'finished','_status':{'id':'s'},"
                        + "'class':{'code':'IMP'},'period':{'start':'2021'},"
                        + "'extension':[{'url':'x','valuePeriod':{'start':'2021'}},{'url':'y','valueString':'z'}],"
                        + "'participant':[{'id':'p','period':{'end':'2022'}}],"
                        + "'item':[{'text':'a','item':[{'text':'b','item':[{'text':'c'}]}]}],"
                        + "'contained':[{'resourceType':'Location','id':'l1','name':'ward'}]}"))
                .isEmpty();
    }

    @Test
    void anElementTheReleaseHasNotIsNamedWhereverItIs() throws IOException {
        assertThat(violations("{'resourceType':'Encounter','status':'finished','actualPeriod':{'start':'2021'},"
                        + "'class':{'code':'IMP','display':'x'},"
                        + "'participant':[{'actor':{'reference':'x'}},{'actor':{'reference':'y'}}],"
                        + "'item':[{'text':'a','item':[{'text':'b','nonsense':1}]}],"
                        + "'contained':[{'resourceType':'Location','form':{'text':'ward'}}]}"))
                .containsExactlyInAnyOrder(
                        "Encounter.actualPeriod",
                        "Encounter.class.display",
                        "Encounter.participant.actor",
                        "Encounter.item.item.nonsense",
                        "Encounter.contained.form");
    }

    @Test
    void aTypeOfAChoiceElementTheReleaseDoesNotAllowIsOne() throws IOException {
        assertThat(violations("{'resourceType':'Encounter','status':'finished','extension':[{'url':'x',"
                        + "'valueCodeableReference':{'concept':{'text':'y'}}}]}"))
                .containsExactly("Encounter.extension.valueCodeableReference");
    }

    @Test
    void anExtensionInsideAnExtensionAndACompanionAreChecked() throws IOException {
        assertThat(violations("{'resourceType':'Encounter','extension':[{'url':'x','extension':["
                        + "{'url':'y','valueCoding':{'code':'c'}}]}],'_status':{'nonsense':true}}"))
                .containsExactlyInAnyOrder("Encounter.extension.extension.valueCoding", "Encounter._status.nonsense");
    }

    @Test
    void aTypeTheReleaseHasNotIsOne() throws IOException {
        assertThat(violations("{'resourceType':'Encounter','status':'finished',"
                        + "'contained':[{'resourceType':'EncounterHistory','id':'h'}]}"))
                .containsExactly("Encounter.contained (R4 has no type EncounterHistory)");
    }

    @Test
    void aListWhereTheReleaseHasOneAndOneWhereItHasAListAreNotItsShape() throws IOException {
        // R5's class is a list; R4's is one Coding. The names alone would pass.
        assertThat(violations("{'resourceType':'Encounter','status':'finished','class':[{'code':'IMP'}],"
                        + "'participant':{'id':'p'}}"))
                .containsExactlyInAnyOrder(
                        "Encounter.class (a list, where R4 has one)",
                        "Encounter.participant (one, where R4 has a list)");
    }

    @Test
    void anObjectWhereThePrimitiveIsAndTheReverseAreNotItsShape() throws IOException {
        assertThat(violations("{'resourceType':'Encounter','status':{'code':'finished'},'period':'2021',"
                        + "'_period':{'id':'x'},'class':{}}"))
                .containsExactlyInAnyOrder(
                        "Encounter.status (an object, where R4 has a primitive)",
                        "Encounter.period (a primitive, where R4 has an object)",
                        "Encounter._period (beside an element that is not a primitive)",
                        "Encounter.class (empty)");
    }

    @Test
    void aRequiredElementMustBeThereOrHaveSomethingBesideIt() throws IOException {
        assertThat(violations("{'resourceType':'Encounter','id':'e1','item':[{'item':[{'text':'b'}]}]}"))
                .containsExactlyInAnyOrder("Encounter.status (required in R4)", "Encounter.item.text (required in R4)");
        assertThat(violations(
                        "{'resourceType':'Encounter','_status':{'extension':[{'url':'absent','valueString':'x'}]}}"))
                .as("a primitive that is absent for a stated reason is there")
                .isEmpty();
        assertThat(violations("{'resourceType':'Encounter','status':'finished','extension':[{'valueString':'x'}]}"))
                .containsExactly("Encounter.extension.url (required in R4)");
    }
}
