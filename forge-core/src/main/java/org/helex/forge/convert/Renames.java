package org.helex.forge.convert;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import org.helex.forge.registry.FhirVersion;

/**
 * The elements R5 holds under another name than R4, by path: HL7's cross-version element maps
 * where the map from R4 and the map from R5 agree, as the table {@code forge-gen --renames} writes
 * from them ({@code renames-r4-r5.tsv} beside this class) — and the few below that the maps leave
 * out though R5's own list of changes names them.
 */
final class Renames {

    /**
     * Renamed by R5's list of changes, and not in HL7's element maps: R4 path, R5 path. Keep it
     * short; an element here is one the maps give an extension for, and this says otherwise.
     */
    private static final Map<String, String> ALSO =
            Map.of("MedicationAdministration.effective", "MedicationAdministration.occurence");

    private static Map<String, String> r4ToR5;
    private static Map<String, String> r5ToR4;
    private static Set<String> joinedR4;
    private static Set<String> joinedR5;

    private Renames() {}

    /** The path each renamed element of {@code from} has in {@code to}; empty for any pair but R4 and R5. */
    static synchronized Map<String, String> of(FhirVersion from, FhirVersion to) {
        if (r4ToR5 == null) {
            Map<String, String> forth = new HashMap<>(ALSO);
            Set<String> joinedFour = new HashSet<>();
            Set<String> joinedFive = new HashSet<>();
            try (InputStream in = Renames.class.getResourceAsStream("renames-r4-r5.tsv")) {
                if (in != null) {
                    BufferedReader table = new BufferedReader(new InputStreamReader(in, StandardCharsets.UTF_8));
                    for (String line = table.readLine(); line != null; line = table.readLine()) {
                        String[] cell = line.split("\t");
                        if (line.startsWith("#")) {
                            continue;
                        }
                        if (cell.length == 2) {
                            forth.put(cell[0], cell[1]);
                        } else if (cell.length == 3 && cell[2].equals("joined")) {
                            joinedFour.add(cell[0]);
                            joinedFive.add(cell[1]);
                        }
                    }
                }
            } catch (IOException e) {
                throw new UncheckedIOException(e);
            }
            Map<String, String> back = new HashMap<>();
            forth.forEach((r4, r5) -> back.put(r5, r4));
            r4ToR5 = Map.copyOf(forth);
            r5ToR4 = Map.copyOf(back);
            joinedR4 = Set.copyOf(joinedFour);
            joinedR5 = Set.copyOf(joinedFive);
        }
        if (from == FhirVersion.R4 && to == FhirVersion.R5) {
            return r4ToR5;
        }
        return from == FhirVersion.R5 && to == FhirVersion.R4 ? r5ToR4 : Map.of();
    }

    /**
     * The elements of {@code release} that HL7's maps join or part: in R4 an {@code xCode} or
     * {@code xReference} that is R5's {@code CodeableReference} {@code x}, in R5 that {@code x}.
     */
    static synchronized Set<String> joined(FhirVersion release) {
        of(FhirVersion.R4, FhirVersion.R5);
        return release == FhirVersion.R4 ? joinedR4 : release == FhirVersion.R5 ? joinedR5 : Set.of();
    }
}
