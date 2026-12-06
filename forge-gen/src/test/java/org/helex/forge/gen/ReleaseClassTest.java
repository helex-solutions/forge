package org.helex.forge.gen;

import static org.assertj.core.api.Assertions.assertThat;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import picocli.CommandLine;
import tools.jackson.databind.ObjectMapper;

/**
 * A type's shape in a further FHIR release, nested in the class of the release Forge is generated
 * from ({@code --release R4=…}), and the two things conversion between releases cannot work around:
 * an element named like a Java keyword, and knowing what a generated class does not hold.
 */
class ReleaseClassTest {

    private static final String OUT = "org/helex/forge/resource/Visit.java";

    /** A StructureDefinition of the resource {@code Visit} with the given release and element rows. */
    private static String visit(String fhirVersion, String... rows) {
        StringBuilder json = new StringBuilder("{\"resourceType\":\"StructureDefinition\","
                + "\"url\":\"http://example.org/fhir/StructureDefinition/Visit\",\"name\":\"Visit\","
                + "\"kind\":\"resource\",\"abstract\":false,\"type\":\"Visit\",");
        if (fhirVersion != null) {
            json.append("\"fhirVersion\":\"").append(fhirVersion).append("\",");
        }
        json.append("\"snapshot\":{\"element\":[{\"path\":\"Visit\",\"min\":0,\"max\":\"*\"}");
        for (String row : rows) {
            json.append(',').append(row);
        }
        return json.append("]}}").toString();
    }

    private static String row(String path, String max, String... types) {
        StringBuilder json = new StringBuilder("{\"path\":\"" + path + "\",\"min\":0,\"max\":\"" + max + "\"");
        if (types.length > 0) {
            json.append(",\"type\":[");
            for (int i = 0; i < types.length; i++) {
                json.append(i == 0 ? "" : ",")
                        .append("{\"code\":\"")
                        .append(types[i])
                        .append("\"}");
            }
            json.append(']');
        }
        return json.append('}').toString();
    }

    private static Path write(Path file, String json) throws Exception {
        Files.createDirectories(file.getParent());
        Files.writeString(file, json, StandardCharsets.UTF_8);
        return file;
    }

    private static String generate(Path tmp, String r5, String r4) throws Exception {
        Path base = write(tmp.resolve("r5/Visit.json"), r5);
        Path other = write(tmp.resolve("r4/Visit.json"), r4);
        Path output = tmp.resolve("out");
        int exit = new CommandLine(new ForgeGenerator())
                .execute(
                        "--input",
                        base.toString(),
                        "--version",
                        "R5",
                        "--release",
                        "R4=" + other,
                        "--output",
                        output.toString());
        assertThat(exit).isZero();
        return Files.readString(output.resolve(OUT));
    }

    @Test
    void theSameShapeIsAnAbstractClassHoldingItAndAnEmptyClassPerRelease(@TempDir Path tmp) throws Exception {
        String rows = row("Visit.status", "1", "code");
        String source = generate(tmp, visit("5.0.0", rows), visit("4.0.1", rows));

        assertThat(source).contains("public abstract class Visit extends DomainResource {");
        assertThat(source)
                .contains("public static class R4 extends Visit {")
                .contains("public static class R5 extends Visit {");
        assertThat(source)
                .as("each release is on its class, and the file is still marked once")
                .containsSubsequence("@TypeForged(", "fhirVersion = \"4.0.1\"", "public static class R4")
                .containsSubsequence("@TypeForged(", "fhirVersion = \"5.0.0\"", "public static class R5")
                .containsOnlyOnce("@Generated(\"forge-gen\")")
                .containsOnlyOnce("private String status;");
    }

    @Test
    void whatOnlyOneReleaseHasIsDeclaredByThatReleasesClass(@TempDir Path tmp) throws Exception {
        String status = row("Visit.status", "1", "code");
        String source =
                generate(tmp, visit("5.0.0", status), visit("4.0.1", status, row("Visit.reasonCode", "*", "string")));

        String r4Class =
                source.substring(source.indexOf("public static class R4"), source.indexOf("fhirVersion = \"5.0.0\""));
        assertThat(r4Class).contains("private List<String> reasonCode;");
        assertThat(source).containsOnlyOnce("private String status;").containsOnlyOnce("reasonCode;");
    }

    @Test
    void anElementOfAnotherTypeIsDeclaredByEachReleaseAndABackboneSharedInPartIsSplit(@TempDir Path tmp)
            throws Exception {
        // serviceType is one string in R4 and many in R5; the backbone has another child in each.
        String r5 = visit(
                "5.0.0",
                row("Visit.status", "1", "code"),
                row("Visit.serviceType", "*", "string"),
                row("Visit.participant", "*", "BackboneElement"),
                row("Visit.participant.type", "1", "CodeableConcept"),
                row("Visit.participant.actor", "1", "Reference"),
                row("Visit.actualPeriod", "1", "Period"));
        String r4 = visit(
                "4.0.1",
                row("Visit.status", "1", "code"),
                row("Visit.serviceType", "1", "string"),
                row("Visit.participant", "*", "BackboneElement"),
                row("Visit.participant.type", "1", "CodeableConcept"),
                row("Visit.participant.individual", "1", "Reference"),
                row("Visit.period", "1", "Period"));
        String source = generate(tmp, r5, r4);

        String base = source.substring(0, source.indexOf("fhirVersion = \"4.0.1\""));
        assertThat(base)
                .as("the base holds what both share, a backbone shared in part as an abstract class and getter")
                .contains("public abstract class Visit extends DomainResource")
                .contains("private String status;")
                .contains("public abstract List<? extends Participant> getParticipant();")
                .containsSubsequence(
                        "public abstract static class Participant extends BackboneElement",
                        "private CodeableConcept type;")
                .doesNotContain("serviceType")
                .doesNotContain("private Period");
        String r4Class =
                source.substring(source.indexOf("public static class R4"), source.indexOf("fhirVersion = \"5.0.0\""));
        assertThat(r4Class)
                .startsWith("public static class R4 extends Visit")
                .contains("private String serviceType;")
                .contains("private Period period;")
                .contains("private List<Participant> participant;")
                .containsSubsequence(
                        "public static class Participant extends Visit.Participant", "private Reference individual;")
                .doesNotContain("actualPeriod")
                .doesNotContain("private Reference actor;");
        String r5Class = source.substring(source.indexOf("public static class R5"));
        assertThat(r5Class)
                .contains("private List<String> serviceType;")
                .contains("private Period actualPeriod;")
                .containsSubsequence(
                        "public static class Participant extends Visit.Participant", "private Reference actor;");
        assertThat(r5Class)
                .as("an inherited setter returns the release's class, so a chain goes on to the release's own")
                .containsSubsequence("public R5 setStatus(String status)", "super.setStatus(status);", "return this;")
                .containsSubsequence("public Participant setType(CodeableConcept type)", "super.setType(type);");
        assertThat(source)
                .as("the release's order, which the declarations split between two classes cannot give")
                .contains("@ElementOrder({\"status\", \"serviceType\", \"participant\", \"actualPeriod\"})");
    }

    @Test
    void aTypeTheOtherReleaseHasNotGetsNoReleaseClass(@TempDir Path tmp) throws Exception {
        Path base = write(tmp.resolve("r5/Visit.json"), visit("5.0.0", row("Visit.status", "1", "code")));
        Path other = write(
                tmp.resolve("r4/Other.json"),
                visit("4.0.1", row("Visit.status", "1", "code")).replace("Visit", "Other"));
        Path output = tmp.resolve("out");
        int exit = new CommandLine(new ForgeGenerator())
                .execute("--input", base.toString(), "--release", "R4=" + other, "--output", output.toString());

        assertThat(exit).isZero();
        assertThat(Files.readString(output.resolve(OUT))).doesNotContain("class R4");
    }

    @Test
    void anElementNamedLikeAKeywordIsAFieldWithItsJsonName(@TempDir Path tmp) throws Exception {
        Path base = write(
                tmp.resolve("r5/Visit.json"),
                visit(
                        "5.0.0",
                        row("Visit.class", "*", "CodeableConcept"),
                        row("Visit.for", "1", "Reference"),
                        row("Visit.assert", "1", "BackboneElement"),
                        row("Visit.assert.label", "1", "string")));
        Path output = tmp.resolve("out");
        int exit = new CommandLine(new ForgeGenerator())
                .execute("--input", base.toString(), "--output", output.toString());
        assertThat(exit).isZero();

        String source = Files.readString(output.resolve(OUT));
        assertThat(source)
                .containsSubsequence("@JsonProperty(\"class\")", "private List<CodeableConcept> class_;")
                .containsSubsequence("@JsonProperty(\"for\")", "private Reference for_;")
                .containsSubsequence("@JsonProperty(\"assert\")", "private Assert assert_;")
                .contains("public static class Assert extends BackboneElement");
    }

    @Test
    void aBackboneNamedClassIsNotANestedClassCalledClass(@TempDir Path tmp) throws Exception {
        Path base = write(
                tmp.resolve("r5/Visit.json"),
                visit("5.0.0", row("Visit.class", "*", "BackboneElement"), row("Visit.class.value", "1", "string")));
        Path output = tmp.resolve("out");
        assertThat(new CommandLine(new ForgeGenerator())
                        .execute("--input", base.toString(), "--output", output.toString()))
                .isZero();

        assertThat(Files.readString(output.resolve(OUT)))
                .contains("public static class VisitClass extends BackboneElement")
                .containsSubsequence("@JsonProperty(\"class\")", "private List<VisitClass> class_;");
    }

    @Test
    void versionIsCheckedAgainstWhatTheDefinitionSays(@TempDir Path tmp) throws Exception {
        Path r4 = write(tmp.resolve("r4/Visit.json"), visit("4.0.1", row("Visit.status", "1", "code")));
        Path r5 = write(tmp.resolve("r5/Visit.json"), visit("5.0.0", row("Visit.status", "1", "code")));
        Path output = tmp.resolve("out");

        assertThat(new CommandLine(new ForgeGenerator())
                        .execute("--input", r4.toString(), "--version", "R5", "--output", output.toString()))
                .as("an R4 definition is not R5")
                .isEqualTo(2);
        assertThat(new CommandLine(new ForgeGenerator())
                        .execute("--input", r5.toString(), "--release", "R4=" + r5, "--output", output.toString()))
                .as("nor is an R5 definition a further release R4")
                .isEqualTo(2);
        assertThat(Files.exists(output.resolve(OUT))).isFalse();
        assertThat(new CommandLine(new ForgeGenerator())
                        .execute("--input", r5.toString(), "--version", "R5", "--output", output.toString()))
                .isZero();
    }

    @Test
    void aDefinitionThatNamesNoReleaseIsNotRefused(@TempDir Path tmp) throws Exception {
        Path sd = write(tmp.resolve("Visit.json"), visit(null, row("Visit.status", "1", "code")));
        assertThat(new CommandLine(new ForgeGenerator())
                        .execute(
                                "--input",
                                sd.toString(),
                                "--version",
                                "R5",
                                "--output",
                                tmp.resolve("out").toString()))
                .isZero();
    }

    @Test
    void aReleaseForgeHasNoNameForIsRefused(@TempDir Path tmp) throws Exception {
        Path r4b = write(tmp.resolve("r4b/Visit.json"), visit("4.3.0", row("Visit.status", "1", "code")));
        Path r5 = write(tmp.resolve("r5/Visit.json"), visit("5.0.0", row("Visit.status", "1", "code")));
        Path output = tmp.resolve("out");

        assertThat(new CommandLine(new ForgeGenerator())
                        .execute("--input", r4b.toString(), "--version", "R5", "--output", output.toString()))
                .as("R4B is not R5")
                .isEqualTo(2);
        assertThat(new CommandLine(new ForgeGenerator())
                        .execute("--input", r5.toString(), "--release", "R4=" + r4b, "--output", output.toString()))
                .as("nor R4")
                .isEqualTo(2);
        assertThat(new CommandLine(new ForgeGenerator())
                        .execute(
                                "--input",
                                r5.toString(),
                                "--version",
                                "R5",
                                "--release",
                                "R5=" + r5,
                                "--output",
                                output.toString()))
                .as("the release of the input is not a further release")
                .isEqualTo(2);
        assertThat(Files.exists(output.resolve(OUT))).isFalse();
    }

    @Test
    void releaseTypesNamesWhichTypesGetAReleaseClass(@TempDir Path tmp) throws Exception {
        String rows = row("Visit.status", "1", "code");
        write(tmp.resolve("r5/Visit.json"), visit("5.0.0", rows));
        write(tmp.resolve("r5/Stay.json"), visit("5.0.0", rows).replace("Visit", "Stay"));
        write(tmp.resolve("r4/Visit.json"), visit("4.0.1", rows));
        write(tmp.resolve("r4/Stay.json"), visit("4.0.1", rows).replace("Visit", "Stay"));
        Path output = tmp.resolve("out");

        int exit = new CommandLine(new ForgeGenerator())
                .execute(
                        "--input",
                        tmp.resolve("r5").toString(),
                        "--release",
                        "R4=" + tmp.resolve("r4"),
                        "--release-types",
                        "Visit",
                        "--output",
                        output.toString());

        assertThat(exit).isZero();
        assertThat(Files.readString(output.resolve(OUT))).contains("public static class R4 extends Visit");
        assertThat(Files.readString(output.resolve("org/helex/forge/resource/Stay.java")))
                .doesNotContain("class R4");
    }

    @Test
    void aBackboneNamedLikeAReleaseDoesNotTakeTheReleaseClassesName(@TempDir Path tmp) throws Exception {
        String r5 = visit("5.0.0", row("Visit.r4", "*", "BackboneElement"), row("Visit.r4.note", "1", "string"));
        String source = generate(tmp, r5, r5.replace("5.0.0", "4.0.1"));

        assertThat(source)
                .contains("public static class VisitR4 extends BackboneElement")
                .contains("private List<VisitR4> r4;")
                .contains("public static class R4 extends Visit {");
    }

    @Test
    void whatAClassWillNotHoldIsKnownBeforeARoundTripFindsIt() throws Exception {
        String json = visit(
                "5.0.0",
                row("Visit.status", "1", "code"),
                row("Visit.item", "*", "BackboneElement"),
                row("Visit.item.text", "1", "string"),
                "{\"path\":\"Visit.item.item\",\"min\":0,\"max\":\"*\",\"contentReference\":\"#Visit.item\"}",
                row("Visit.shelfLife", "1", "ShelfLifeDetail"));
        SdDocument sd = SdDocument.from(new ObjectMapper().readTree(json));

        assertThat(JavaEmitter.leftOut(sd, ForgeGenerator.HAND_WRITTEN_TYPES))
                .containsExactly("Visit.shelfLife: Forge has no class for ShelfLifeDetail");
        assertThat(sd.fhirVersion()).isEqualTo("5.0.0");
    }

    @Test
    void anElementDefinedByAnotherIsAFieldOfThatElementsClass(@TempDir Path tmp) throws Exception {
        // Visit.item.item is defined by Visit.item, in R4's form of the reference and in R5's; and
        // Visit.other.item by the same element from elsewhere in the tree.
        String r5 = visit(
                "5.0.0",
                row("Visit.item", "*", "BackboneElement"),
                row("Visit.item.text", "1", "string"),
                "{\"path\":\"Visit.item.item\",\"min\":0,\"max\":\"*\",\"contentReference\":"
                        + "\"http://hl7.org/fhir/StructureDefinition/Visit#Visit.item\"}",
                row("Visit.other", "1", "BackboneElement"),
                row("Visit.other.name", "1", "string"),
                "{\"path\":\"Visit.other.item\",\"min\":0,\"max\":\"1\",\"contentReference\":\"#Visit.item\"}");
        String r4 = visit(
                "4.0.1",
                row("Visit.item", "*", "BackboneElement"),
                row("Visit.item.text", "1", "string"),
                row("Visit.item.old", "1", "string"),
                "{\"path\":\"Visit.item.item\",\"min\":0,\"max\":\"*\",\"contentReference\":\"#Visit.item\"}");

        String source = generate(tmp, r5, r4);

        String base = source.substring(0, source.indexOf("fhirVersion = \"4.0.1\""));
        assertThat(base)
                .as("Visit.item is shared in part (R4 has `old`), and so is Visit.item.item, which it defines")
                .containsSubsequence(
                        "public abstract List<? extends Item> getItem();",
                        "public abstract static class Item extends BackboneElement",
                        "private String text;",
                        "public abstract List<? extends Item> getItem();")
                .doesNotContain("class Other");
        String r4Class =
                source.substring(source.indexOf("public static class R4"), source.indexOf("fhirVersion = \"5.0.0\""));
        // In the R4 class the element is of the R4 class's own Item, which has `old`.
        assertThat(r4Class.substring(r4Class.indexOf("class Item")))
                .contains("private List<Item> item;")
                .contains("private String old;");
        String r5Class = source.substring(source.indexOf("public static class R5"));
        assertThat(r5Class.substring(r5Class.indexOf("class Item"), r5Class.indexOf("class Other")))
                .as("Visit.item.item")
                .contains("private List<Item> item;");
        assertThat(r5Class.substring(r5Class.indexOf("class Other")))
                .as("Visit.other.item, of R5's Item")
                .contains("private Item item;");
    }

    @Test
    void anElementAlikeInEveryReleaseThatNamesOneSharedInPartIsNotCommon(@TempDir Path tmp) throws Exception {
        // As ExampleScenario.process.step.alternative: alike in both releases, but its `step` is
        // #Visit.step, which R4 has with another child. A common class with that field could only hold
        // the abstract Step, read as R5's in an R4 resource.
        String alternative = row("Visit.step.alternative", "*", "BackboneElement");
        String title = row("Visit.step.alternative.title", "1", "string");
        String ref =
                "{\"path\":\"Visit.step.alternative.step\",\"min\":0,\"max\":\"*\",\"contentReference\":\"#Visit.step\"}";
        String r5 = visit(
                "5.0.0",
                row("Visit.step", "*", "BackboneElement"),
                row("Visit.step.number", "1", "string"),
                alternative,
                title,
                ref);
        String r4 = visit(
                "4.0.1",
                row("Visit.step", "*", "BackboneElement"),
                row("Visit.step.number", "1", "string"),
                row("Visit.step.pause", "1", "boolean"),
                alternative,
                title,
                ref);

        String source = generate(tmp, r5, r4);

        String base = source.substring(0, source.indexOf("fhirVersion = \"4.0.1\""));
        assertThat(base)
                .containsSubsequence(
                        "public abstract static class Alternative extends BackboneElement",
                        "private String title;",
                        "public abstract List<? extends Step> getStep();")
                .doesNotContain("private List<Step> step;");
        String r4Class =
                source.substring(source.indexOf("public static class R4"), source.indexOf("fhirVersion = \"5.0.0\""));
        assertThat(r4Class)
                .as("R4's alternative holds R4's steps")
                .containsSubsequence(
                        "public static class Alternative extends Visit.Step.Alternative", "private List<Step> step;");
    }

    @Test
    void whatIsSharedIsToldApartByCardinalityAndJavaType() throws Exception {
        ObjectMapper json = new ObjectMapper();
        java.util.function.Function<String[], List<SdElement>> doc = rows -> {
            try {
                return SdDocument.from(json.readTree(visit("5.0.0", rows))).elements();
            } catch (Exception e) {
                throw new IllegalStateException(e);
            }
        };
        String status = row("Visit.status", "1", "code");
        java.util.function.BiFunction<String[], String[], ReleaseSplit.Level> split = (r5, r4) -> {
            Map<String, List<SdElement>> releases = new LinkedHashMap<>();
            releases.put("R5", doc.apply(r5));
            releases.put("R4", doc.apply(r4));
            return new ReleaseSplit("Visit", releases, JavaEmitter.RELEASE_DATATYPES).top();
        };

        assertThat(split.apply(new String[] {status}, new String[] {status}).common())
                .hasSize(1);
        assertThat(split.apply(new String[] {status}, new String[] {row("Visit.status", "*", "code")})
                        .common())
                .as("the same name with another cardinality is not shared")
                .isEmpty();
        assertThat(split.apply(
                                new String[] {row("Visit.note", "1", "markdown")},
                                new String[] {row("Visit.note", "1", "string")})
                        .common())
                .as("markdown and string are one Java type")
                .hasSize(1);
        assertThat(split.apply(
                                new String[] {row("Visit.data", "1", "SampledData")},
                                new String[] {row("Visit.data", "1", "SampledData")})
                        .common())
                .as("a datatype with a class of its own in R4 is another type there")
                .isEmpty();
    }
}
