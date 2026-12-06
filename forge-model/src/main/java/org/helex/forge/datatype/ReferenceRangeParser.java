package org.helex.forge.datatype;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * ReferenceRangeParser — classifies a free-text reference-range expression into structured
 * {@link ReferenceRange} objects.
 *
 * <p>Legacy laboratory databases store an observation's expected value(s) as a free-text string.
 * A prototype run over one such database proved that every string in it can be classified into
 * one or more {@link ReferenceRange} objects with <b>zero skips</b>; this class is the faithful,
 * dependency-free Java port of that logic, so the same classification can run wherever a raw
 * reference-range expression must become a structured {@link ReferenceRange}.
 *
 * <p>Classification order (first match wins), each producing {@code category=reference} objects that
 * always carry the raw string in {@code source}:
 *
 * <ol>
 *   <li><b>phase composite</b> — a {@code ';'}-separated string with numeric ranges, e.g.
 *       {@code "Foll 72-529; Ovul 234-1309"} → one {@code quantityRange} per segment, the segment
 *       label captured into {@code condition}.
 *   <li><b>ratio / titer</b> — {@code "1:100"} or {@code "<1:100"} → {@code kind=ratio}
 *       (numerator / denominator, comparator on the numerator when present).
 *   <li><b>numeric range</b> — {@code "X-Y"} → {@code quantityRange} (low/high {@link Quantity}).
 *   <li><b>single bound</b> — {@code "<X" / ">X" / "<=X" / ">=X"} → {@code quantity} with the bound
 *       as {@code high} (for {@code <}, {@code <=}) or {@code low} (for {@code >}, {@code >=}); a
 *       comparator is set only for the strict forms {@code <} and {@code >} ({@code <=} / {@code >=}
 *       are inclusive, so no comparator).
 *   <li><b>exact number</b> — {@code "X"} → {@code quantity} with {@code value}.
 *   <li><b>qualitative</b> — a word a registered {@link QualitativeResultVocabulary} recognises →
 *       {@code kind=coded} with the SNOMED CT concept it maps the word to, or, for a word it
 *       recognises but does not map, a code in its own local code system (never dropped). The
 *       vocabularies are language- and laboratory-specific, so Forge registers none:
 *       a jar contributes one through {@link #registerQualitativeVocabulary} (from its
 *       {@code ForgeBootstrapContribution}, as {@code forge-ee} does).
 *       With none registered this step is skipped.
 *   <li><b>fallback</b> — anything else → {@code kind=text} preserving the raw string verbatim.
 *       Degenerate numbers that match a numeric pattern but fail decimal parsing (e.g.
 *       {@code "1..2"}) also land here rather than emitting a structurally invalid payload.
 * </ol>
 *
 * <p>Numbers may use the European comma decimal separator; it is normalized to {@code '.'} before
 * parsing. The parser is stateless apart from the vocabulary registry and never returns an empty
 * list.
 */
public final class ReferenceRangeParser {

    private static final String UCUM = "http://unitsofmeasure.org";
    private static final String SCT = "http://snomed.info/sct";

    /** Registered vocabularies by name, in registration order. Guarded by the class lock. */
    private static final Map<String, QualitativeResultVocabulary> VOCABULARIES = new LinkedHashMap<>();

    /** What {@link #parse} reads: a snapshot of {@link #VOCABULARIES}, replaced on every change. */
    private static volatile List<QualitativeResultVocabulary> vocabularies = List.of();

    // Segment of a phase composite: optional label + "low - high".
    private static final Pattern PHASE_SEGMENT = Pattern.compile("(.*?)([\\d.,]+)\\s*-\\s*([\\d.,]+)");
    // A ';'-segment that carries a numeric range at all.
    private static final Pattern HAS_RANGE = Pattern.compile("\\d+\\s*-\\s*\\d+");
    // Ratio / titer: optional comparator + "num : den".
    private static final Pattern RATIO = Pattern.compile("^\\s*([<>]=?)?\\s*(\\d+)\\s*:\\s*(\\d+)\\s*$");
    // Numeric range "X - Y".
    private static final Pattern RANGE = Pattern.compile("^\\s*([\\d.,]+)\\s*-\\s*([\\d.,]+)\\s*$");
    // Single bound "<X" / ">X" / "<=X" / ">=X".
    private static final Pattern BOUND = Pattern.compile("^\\s*(<=?|>=?)\\s*([\\d.,]+)\\s*$");
    // Exact number.
    private static final Pattern EXACT = Pattern.compile("^\\s*([\\d.,]+)\\s*$");

    private ReferenceRangeParser() {}

    /**
     * Register a qualitative-result vocabulary, or replace the one registered under the same
     * {@link QualitativeResultVocabulary#name() name}. Vocabularies are tried in the order they were
     * first registered; the first whose trigger finds a match in the expression codes it.
     */
    public static synchronized void registerQualitativeVocabulary(QualitativeResultVocabulary vocabulary) {
        VOCABULARIES.put(vocabulary.name(), vocabulary);
        vocabularies = List.copyOf(VOCABULARIES.values());
    }

    /** The registered vocabularies, in the order {@link #parse} tries them. */
    public static List<QualitativeResultVocabulary> qualitativeVocabularies() {
        return vocabularies;
    }

    /** Forget every registered vocabulary. For tests that register their own. */
    static synchronized void clearQualitativeVocabularies() {
        VOCABULARIES.clear();
        vocabularies = List.of();
    }

    /**
     * Classify a raw reference-range string into one or more {@link ReferenceRange} objects. Never
     * returns an empty list — an unrecognized string is preserved verbatim as {@code kind=text}.
     *
     * @param raw the raw reference-range expression (may be blank)
     * @param unit the UCUM unit to attach to numeric quantities (may be {@code null})
     * @return one or more reference-band {@link ReferenceRange} objects
     */
    public static List<ReferenceRange> parse(String raw, String unit) {
        List<ReferenceRange> out = new ArrayList<>();
        String s = raw == null ? "" : raw.trim();

        // (1) phase composite: "Foll 72-529; Ovul 234-1309"
        if (s.contains(";") && anySegmentHasRange(s)) {
            for (String segRaw : s.split(";")) {
                String seg = segRaw.trim();
                Matcher m = PHASE_SEGMENT.matcher(seg);
                if (m.find()) {
                    BigDecimal lowValue = decimal(m.group(2));
                    BigDecimal highValue = decimal(m.group(3));
                    if (lowValue == null || highValue == null) {
                        continue; // degenerate number — the segment survives via the outer fallback
                    }
                    String label = m.group(1).trim();
                    ReferenceRange rr = ReferenceRange.quantityRange(
                                    quantity(lowValue, unit, null), quantity(highValue, unit, null))
                            .setSource(seg);
                    if (!label.isEmpty()) {
                        rr.setCondition(new CodeableConcept().setText(label));
                    }
                    out.add(rr);
                }
            }
            if (!out.isEmpty()) {
                return out;
            }
        }

        // (2) ratio / titer: "1:100" or "<1:100"
        Matcher ratio = RATIO.matcher(s);
        if (ratio.matches()) {
            String cmp = ratio.group(1);
            Quantity numerator = new Quantity().setValue(decimal(ratio.group(2)));
            if (cmp != null && !cmp.isEmpty()) {
                numerator.setComparator(cmp);
            }
            Quantity denominator = new Quantity().setValue(decimal(ratio.group(3)));
            ReferenceRange rr = new ReferenceRange()
                    .setKind(ReferenceRange.KIND_RATIO)
                    .setCategory(ReferenceRange.CAT_REFERENCE)
                    .setRatio(new Ratio(numerator, denominator))
                    .setSource(s);
            out.add(rr);
            return out;
        }

        // (3) numeric range "X-Y"
        Matcher range = RANGE.matcher(s);
        if (range.matches()) {
            BigDecimal lowValue = decimal(range.group(1));
            BigDecimal highValue = decimal(range.group(2));
            if (lowValue != null && highValue != null) {
                ReferenceRange rr = ReferenceRange.quantityRange(
                                quantity(lowValue, unit, null), quantity(highValue, unit, null))
                        .setSource(s);
                out.add(rr);
                return out;
            }
        }

        // (4) single bound "<X" / ">X" / "<=X" / ">=X"
        Matcher bound = BOUND.matcher(s);
        if (bound.matches()) {
            BigDecimal boundValue = decimal(bound.group(2));
            if (boundValue != null) {
                String op = bound.group(1);
                ReferenceRange rr = new ReferenceRange()
                        .setKind(ReferenceRange.KIND_QUANTITY)
                        .setCategory(ReferenceRange.CAT_REFERENCE)
                        .setSource(s);
                if (op.startsWith("<")) {
                    // upper bound; strict '<' carries a comparator, inclusive '<=' does not.
                    rr.setHigh(quantity(boundValue, unit, "<".equals(op) ? "<" : null));
                } else {
                    // lower bound; strict '>' carries a comparator, inclusive '>=' does not.
                    rr.setLow(quantity(boundValue, unit, ">".equals(op) ? ">" : null));
                }
                out.add(rr);
                return out;
            }
        }

        // (5) exact number "X"
        Matcher exact = EXACT.matcher(s);
        if (exact.matches()) {
            BigDecimal exactValue = decimal(exact.group(1));
            if (exactValue != null) {
                ReferenceRange rr = new ReferenceRange()
                        .setKind(ReferenceRange.KIND_QUANTITY)
                        .setCategory(ReferenceRange.CAT_REFERENCE)
                        .setValue(quantity(exactValue, unit, null))
                        .setSource(s);
                out.add(rr);
                return out;
            }
        }

        // (6) qualitative (neg / pos / norm / …) -> coded SNOMED CT concept, by a registered vocabulary
        for (QualitativeResultVocabulary vocabulary : vocabularies) {
            if (vocabulary.trigger().matcher(s).find()) {
                String key = s.replaceAll("[^A-Za-z]", "").toLowerCase();
                String snomed = vocabulary.snomed().get(key);
                Coding concept =
                        snomed != null ? new Coding(SCT, snomed, s) : new Coding(vocabulary.localSystem(), key, s);
                out.add(ReferenceRange.coded(concept).setSource(s));
                return out;
            }
        }

        // (7) fallback — NEVER skip: keep the raw string verbatim.
        out.add(ReferenceRange.text(s));
        return out;
    }

    private static boolean anySegmentHasRange(String s) {
        for (String seg : s.split(";")) {
            if (HAS_RANGE.matcher(seg).find()) {
                return true;
            }
        }
        return false;
    }

    /** Build a UCUM-coded {@link Quantity}, optionally with a comparator. */
    private static Quantity quantity(BigDecimal value, String unit, String comparator) {
        Quantity q = new Quantity().setValue(value);
        if (comparator != null && !comparator.isEmpty()) {
            q.setComparator(comparator);
        }
        if (unit != null && !unit.isEmpty()) {
            q.setUnit(unit).setSystem(UCUM).setCode(unit);
        }
        return q;
    }

    /** Parse a European-or-invariant decimal string (comma → dot), or {@code null} if unparseable. */
    private static BigDecimal decimal(String s) {
        if (s == null || s.isEmpty()) {
            return null;
        }
        String t = s.replace(',', '.').trim();
        try {
            return new BigDecimal(t);
        } catch (NumberFormatException e) {
            return null;
        }
    }
}
