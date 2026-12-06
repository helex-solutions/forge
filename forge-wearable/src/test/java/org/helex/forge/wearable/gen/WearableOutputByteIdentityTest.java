package org.helex.forge.wearable.gen;

import static org.assertj.core.api.Assertions.assertThat;

import com.palantir.javaformat.java.Formatter;
import com.palantir.javaformat.java.FormatterException;
import com.palantir.javaformat.java.JavaFormatterOptions;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.stream.Collectors;
import org.helex.forge.modelgen.GenerationReport;
import org.helex.forge.modelgen.LogicalModelEmitter;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

/**
 * The safety net for moving the emitter out of this module into {@code forge-model-gen}: the
 * committed model classes must keep coming out of the shared emitter byte for byte.
 *
 * <p>Input SDs are reconstructed from the committed output — see {@link SdReconstructor}, which also
 * states what that can and cannot prove — and the shared emitter is run against them into a
 * temporary directory. Nothing is normalised away: a moved import or a changed blank line fails the
 * test. If the output moves, the extraction is wrong, not the baseline.
 *
 * <p>The regenerated sources go through palantir-java-format first, because the committed files are
 * not raw JavaPoet output: {@code generateModels} writes them and {@code spotlessApply} formats
 * them. JavaPoet renders a single-member annotation whose member is not named {@code value} across
 * three lines — {@code @Accessors(} / {@code chain = true} / {@code )} — where the committed file
 * has one. The formatter is pinned to the version in the root build's spotless block, so this test
 * reproduces that pipeline rather than approximating it.
 *
 * <h2>The eleven hand-maintained files</h2>
 *
 * Eleven committed models carry hand-added content that no version of this generator emits — class
 * and field doc comments, and in {@code PolarExercise} an extra {@code private String id} field
 * (the emitter skips {@code id} as inherited from {@code Element}). They used to carry the
 * {@code @Generated("forge-wearable-gen")} marker anyway, so {@code generateModels} claimed them and
 * deleted that work on every run — 88 lines of it, measured. The marker has been removed from those
 * eleven, which is what the emitter's preservation path is for;
 * {@link #preservesTheHandMaintainedFilesWhenGeneratingOverThem} proves it fires.
 *
 * <p>They are still checked, one step weaker than byte-identity: every generated line must appear in
 * the committed file in the same order, once comments, blank lines and the generator marker itself
 * are dropped ({@link #assertGeneratedIsSubsequence}). A renamed field, a changed type, a reordered
 * element or a dropped annotation still fails. Only additions are tolerated — which is the whole
 * point of these eleven, and also the risk the marker removal takes on: nothing now tells us when
 * their SD moves. See forge#110.
 */
class WearableOutputByteIdentityTest {

    /** What makes the emitter claim a file as its own. */
    private static final String MARKER = "@Generated(\"forge-wearable-gen\")";

    private static final Path COMMITTED = Path.of("src/main/java");
    private static final Path MODELS = COMMITTED.resolve("org/helex/forge/wearable");

    /**
     * Models whose committed source carries hand-added documentation (and, for
     * {@code PolarExercise}, a hand-added field), and which therefore carry no generator marker.
     * See the class javadoc. Shrinking this set is an improvement; growing it needs a deliberate
     * edit here.
     */
    private static final Set<String> HAND_MAINTAINED = Set.of(
            "apple/HKWorkoutStatistics.java",
            "google/HCExerciseSessionRecord.java",
            "google/HCMenstruationFlowRecord.java",
            "google/HCOvulationTestRecord.java",
            "polar/PolarContinuousHeartRate.java",
            "polar/PolarDailyActivity.java",
            "polar/PolarDailySamples.java",
            "polar/PolarExercise.java",
            "polar/PolarHeartRatePoint.java",
            "polar/PolarSampleSet.java",
            "polar/PolarTimedValue.java");

    @Test
    void regeneratesEveryCommittedModelByteForByte(@TempDir Path tmp) throws IOException, FormatterException {
        assertThat(MODELS)
                .as(
                        "committed wearable sources (test working dir is %s)",
                        Path.of("").toAbsolutePath())
                .isDirectory();

        Path sdDir = tmp.resolve("sd");
        int reconstructed = new SdReconstructor().reconstructInto(COMMITTED, sdDir);
        assertThat(reconstructed)
                .as("every committed model reconstructed into an SD")
                .isGreaterThan(100);

        Path out = tmp.resolve("out");
        GenerationReport report = new LogicalModelEmitter(WearableGenerator.spec(sdDir, out)).run();
        assertThat(report.emitted()).hasSize(reconstructed);
        assertThat(report.preserved()).isEmpty();
        assertThat(report.urlMismatch()).isEmpty();

        Map<String, String> committed = read(MODELS);
        Map<String, String> generated = format(read(out.resolve("org/helex/forge/wearable")));

        assertThat(generated.keySet())
                .as("the generated file set matches the committed one exactly")
                .containsExactlyInAnyOrderElementsOf(committed.keySet());
        assertThat(committed.keySet())
                .as("every hand-maintained file named above still exists")
                .containsAll(HAND_MAINTAINED);

        // The marker is the whole protection: with it, generateModels overwrites the file. Matched as
        // a whole line, because the preserved files quote the marker in the javadoc that explains
        // why they do not carry it.
        for (Map.Entry<String, String> e : committed.entrySet()) {
            boolean marked = e.getValue().lines().anyMatch(l -> l.strip().equals(MARKER));
            assertThat(marked)
                    .as(
                            "%s %s carry %s",
                            e.getKey(), HAND_MAINTAINED.contains(e.getKey()) ? "must not" : "must", MARKER)
                    .isEqualTo(!HAND_MAINTAINED.contains(e.getKey()));
        }

        List<String> differing = new ArrayList<>();
        for (Map.Entry<String, String> e : committed.entrySet()) {
            if (HAND_MAINTAINED.contains(e.getKey())) continue;
            if (!e.getValue().equals(generated.get(e.getKey()))) {
                differing.add(e.getKey());
            }
        }
        assertThat(differing)
                .as(
                        "files whose regenerated bytes differ from the committed ones.%s",
                        firstDifference(differing, committed, generated))
                .isEmpty();

        for (String name : HAND_MAINTAINED) {
            assertGeneratedIsSubsequence(name, committed.get(name), generated.get(name));
        }
    }

    /**
     * The fix for the eleven, exercised against the real files: generating over a tree that already
     * holds them leaves them untouched and reports them as preserved, while every other model is
     * rewritten.
     *
     * <p>The first test generates into an empty directory, which is the only way to see what the
     * emitter would write for those eleven. This one generates into a copy of the committed tree,
     * which is what {@code generateModels} actually does, and is the test that would have caught the
     * 88 deleted lines.
     */
    @Test
    void preservesTheHandMaintainedFilesWhenGeneratingOverThem(@TempDir Path tmp) throws IOException {
        Path sdDir = tmp.resolve("sd");
        int reconstructed = new SdReconstructor().reconstructInto(COMMITTED, sdDir);

        // Generate into a copy of the committed sources, the way the Gradle task does.
        Path out = tmp.resolve("out");
        Map<String, String> committed = read(MODELS);
        for (Map.Entry<String, String> e : committed.entrySet()) {
            Path target = out.resolve("org/helex/forge/wearable").resolve(e.getKey());
            Files.createDirectories(target.getParent());
            Files.writeString(target, e.getValue(), StandardCharsets.UTF_8);
        }

        GenerationReport report = new LogicalModelEmitter(WearableGenerator.spec(sdDir, out)).run();

        Set<String> expectedPreserved = HAND_MAINTAINED.stream()
                .map(WearableOutputByteIdentityTest::label)
                .collect(Collectors.toSet());
        assertThat(report.preserved())
                .as("the hand-maintained models, and only those, are left alone")
                .containsExactlyInAnyOrderElementsOf(expectedPreserved);
        assertThat(report.emitted()).hasSize(reconstructed - HAND_MAINTAINED.size());

        Map<String, String> after = read(out.resolve("org/helex/forge/wearable"));
        for (String name : HAND_MAINTAINED) {
            assertThat(after.get(name))
                    .as("%s is byte-identical after a generation run over it", name)
                    .isEqualTo(committed.get(name));
        }
    }

    /** {@code vendor/Name.java} as the report labels it: {@code vendor/Name}. */
    private static String label(String relativePath) {
        return relativePath.substring(0, relativePath.length() - ".java".length());
    }

    /**
     * Every code line of the generated file appears in the committed file, in order. Comments and
     * blank lines are dropped from both sides first, so hand-added documentation passes while a
     * changed field, type or order does not.
     */
    private static void assertGeneratedIsSubsequence(String name, String committed, String generated) {
        // The marker and its import are expected to be absent from the committed file — that
        // absence is what stops generateModels overwriting it.
        List<String> want = code(generated).stream()
                .filter(l -> !l.equals(MARKER) && !l.equals("import javax.annotation.processing.Generated;"))
                .toList();
        List<String> have = code(committed);
        int i = 0;
        List<String> missing = new ArrayList<>();
        for (String line : want) {
            int at = have.subList(i, have.size()).indexOf(line);
            if (at < 0) {
                missing.add(line);
            } else {
                i += at + 1;
            }
        }
        assertThat(missing)
                .as("generated lines missing from (or out of order in) the committed %s", name)
                .isEmpty();
    }

    /** Source lines with comments and blanks removed, trimmed. */
    private static List<String> code(String source) {
        List<String> lines = new ArrayList<>();
        boolean inBlockComment = false;
        for (String raw : source.lines().toList()) {
            String line = raw.strip();
            if (inBlockComment) {
                if (line.endsWith("*/")) inBlockComment = false;
                continue;
            }
            if (line.startsWith("/*")) {
                if (!line.endsWith("*/")) inBlockComment = true;
                continue;
            }
            if (line.isEmpty() || line.startsWith("//")) continue;
            lines.add(line);
        }
        return lines;
    }

    /** Put every generated source through the formatter spotless applies to the committed ones. */
    private static Map<String, String> format(Map<String, String> sources) throws FormatterException {
        Formatter formatter = Formatter.createFormatter(JavaFormatterOptions.builder()
                .style(JavaFormatterOptions.Style.PALANTIR)
                .build());
        Map<String, String> formatted = new TreeMap<>();
        for (Map.Entry<String, String> e : sources.entrySet()) {
            formatted.put(e.getKey(), formatter.formatSource(e.getValue()));
        }
        return formatted;
    }

    /**
     * The first point of difference, rendered for the failure message. A list of file names says
     * only that something moved; the line that moved says what.
     */
    private static String firstDifference(
            List<String> differing, Map<String, String> committed, Map<String, String> generated) {
        if (differing.isEmpty()) return "";
        String name = differing.get(0);
        List<String> want = committed.get(name).lines().toList();
        List<String> got = generated.getOrDefault(name, "").lines().toList();
        StringBuilder sb = new StringBuilder("%nFirst difference, in %s:%n".formatted(name));
        for (int i = 0; i < Math.max(want.size(), got.size()); i++) {
            String w = i < want.size() ? want.get(i) : "<end of file>";
            String g = i < got.size() ? got.get(i) : "<end of file>";
            if (!w.equals(g)) {
                sb.append("  line %d committed: %s%n".formatted(i + 1, w));
                sb.append("  line %d generated: %s%n".formatted(i + 1, g));
                return sb.toString();
            }
        }
        return sb.append("  (line-for-line equal: the difference is in line endings or a trailing newline)%n")
                .toString();
    }

    /** Every model source under {@code root}, keyed by {@code vendor/Name.java}. */
    private static Map<String, String> read(Path root) throws IOException {
        Map<String, String> byPath = new TreeMap<>();
        Set<String> seen = new LinkedHashSet<>();
        try (var files = Files.walk(root)) {
            for (Path file : files.filter(p -> p.toString().endsWith(".java")).toList()) {
                String rel = root.relativize(file).toString().replace('\\', '/');
                // The generator itself lives under org.helex.forge.wearable.gen, not a model.
                if (rel.startsWith("gen/")) continue;
                seen.add(rel);
                byPath.put(rel, Files.readString(file, StandardCharsets.UTF_8));
            }
        }
        assertThat(seen).as("model sources found under %s", root).isNotEmpty();
        return byPath;
    }
}
