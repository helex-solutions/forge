package org.helex.forge.convert;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.helex.forge.registry.FhirVersion;

/**
 * The codes that are not the same code in another FHIR release, by the value sets of required
 * bindings: HL7's cross-version ConceptMaps, as the table {@code forge-gen --codes} writes from
 * them ({@code codes-r4-r5.tsv}, {@code codes-r5-r4.tsv} beside this class).
 */
final class CodeMaps {

    /** What a code is in the other release. */
    enum Standing {
        /** The same code, or one that means the same. */
        SAME,
        /** The nearest code the other release has; it does not mean quite the same. */
        NEAREST,
        /** The other release has no code for it. */
        NONE
    }

    /**
     * @param code the code in the other release; the code itself when it has none there
     */
    record Mapped(String code, Standing standing) {}

    private static final Map<String, CodeMaps> LOADED = new HashMap<>();

    /** Two value sets → a code of the first → its lines: the code it maps to, how they stand. */
    private final Map<String, Map<String, List<String[]>>> maps = new HashMap<>();

    private CodeMaps() {}

    /** The codes that differ going from {@code from} to {@code to}; none when Forge ships no table for the pair. */
    static synchronized CodeMaps of(FhirVersion from, FhirVersion to) {
        String key = from.name().toLowerCase(Locale.ROOT) + "-" + to.name().toLowerCase(Locale.ROOT);
        CodeMaps maps = LOADED.get(key);
        if (maps == null) {
            try (InputStream in = CodeMaps.class.getResourceAsStream("codes-" + key + ".tsv")) {
                maps = in == null
                        ? new CodeMaps()
                        : read(new BufferedReader(new InputStreamReader(in, StandardCharsets.UTF_8)));
            } catch (IOException e) {
                throw new UncheckedIOException(e);
            }
            LOADED.put(key, maps);
        }
        return maps;
    }

    /** Reads a table of codes; for {@link #of} and for a test with a table of its own. */
    static CodeMaps read(BufferedReader table) throws IOException {
        CodeMaps maps = new CodeMaps();
        Map<String, List<String[]>> codes = null;
        for (String line = table.readLine(); line != null; line = table.readLine()) {
            if (line.isEmpty() || line.startsWith("#")) {
                continue;
            }
            String[] cell = line.split("\t", -1);
            if (!line.startsWith("\t")) {
                codes = maps.maps.computeIfAbsent(cell[0] + "\t" + cell[1], key -> new HashMap<>());
            } else if (codes != null && cell.length >= 4) {
                codes.computeIfAbsent(cell[1], key -> new ArrayList<>()).add(new String[] {cell[2], cell[3]});
            }
        }
        return maps;
    }

    /**
     * What {@code code} of {@code sourceValueSet} is in {@code targetValueSet}. A code the table
     * says nothing about is itself there, and so is one the table maps to itself among others. Of
     * several other codes an equivalent one is taken before any other, and the first of those
     * listed.
     */
    Mapped mapped(String sourceValueSet, String targetValueSet, String code) {
        List<String[]> lines = maps.getOrDefault(sourceValueSet + "\t" + targetValueSet, Map.of())
                .get(code);
        if (lines == null) {
            return new Mapped(code, Standing.SAME);
        }
        String[] nearest = null;
        String[] equivalent = null;
        for (String[] line : lines) {
            if (line[0].equals(code)) {
                return new Mapped(code, Standing.SAME); // the other release has the code itself
            }
            if (line[0].isEmpty()) {
                continue;
            }
            if (equivalent == null && line[1].equals("equivalent")) {
                equivalent = line;
            }
            if (nearest == null) {
                nearest = line;
            }
        }
        if (equivalent != null) {
            return new Mapped(equivalent[0], Standing.SAME);
        }
        return nearest == null ? new Mapped(code, Standing.NONE) : new Mapped(nearest[0], Standing.NEAREST);
    }
}
