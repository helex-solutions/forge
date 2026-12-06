package org.helex.forge.datatype;

import static org.assertj.core.api.Assertions.assertThat;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import org.junit.jupiter.api.Test;

/**
 * Covers every classification branch of {@link ReferenceRangeParser}; the qualitative branch with a
 * vocabulary of its own (a real laboratory's, Ester's, is tested in forge-ee). Each test pins the discriminating {@code kind}, the {@code category}, and the
 * key value fields so a regression in the classification order or field wiring is caught.
 */
class ReferenceRangeParserTest {

    @Test
    void numericRange() {
        List<ReferenceRange> out = ReferenceRangeParser.parse("25 - 37", "U/L");
        assertThat(out).hasSize(1);
        ReferenceRange rr = out.get(0);
        assertThat(rr.getKind()).isEqualTo(ReferenceRange.KIND_QUANTITY_RANGE);
        assertThat(rr.getCategory()).isEqualTo(ReferenceRange.CAT_REFERENCE);
        assertThat(rr.getLow().getValue()).isEqualByComparingTo("25");
        assertThat(rr.getHigh().getValue()).isEqualByComparingTo("37");
        assertThat(rr.getLow().getUnit()).isEqualTo("U/L");
        assertThat(rr.getLow().getSystem()).isEqualTo("http://unitsofmeasure.org");
        assertThat(rr.getLow().getComparator()).isNull();
        assertThat(rr.getSource()).isEqualTo("25 - 37");
    }

    @Test
    void inclusiveUpperBoundDropsComparatorAndParsesComma() {
        List<ReferenceRange> out = ReferenceRangeParser.parse("<=0,5", "mmol/L");
        assertThat(out).hasSize(1);
        ReferenceRange rr = out.get(0);
        assertThat(rr.getKind()).isEqualTo(ReferenceRange.KIND_QUANTITY);
        assertThat(rr.getCategory()).isEqualTo(ReferenceRange.CAT_REFERENCE);
        assertThat(rr.getHigh().getValue()).isEqualByComparingTo(new BigDecimal("0.5"));
        assertThat(rr.getHigh().getComparator()).isNull(); // <= is inclusive
        assertThat(rr.getLow()).isNull();
    }

    @Test
    void strictLowerBoundKeepsComparator() {
        List<ReferenceRange> out = ReferenceRangeParser.parse(">5", "mg/L");
        assertThat(out).hasSize(1);
        ReferenceRange rr = out.get(0);
        assertThat(rr.getKind()).isEqualTo(ReferenceRange.KIND_QUANTITY);
        assertThat(rr.getLow().getValue()).isEqualByComparingTo("5");
        assertThat(rr.getLow().getComparator()).isEqualTo(">");
        assertThat(rr.getHigh()).isNull();
    }

    @Test
    void exactNumber() {
        List<ReferenceRange> out = ReferenceRangeParser.parse("7", "mmol/L");
        assertThat(out).hasSize(1);
        ReferenceRange rr = out.get(0);
        assertThat(rr.getKind()).isEqualTo(ReferenceRange.KIND_QUANTITY);
        assertThat(rr.getValue().getValue()).isEqualByComparingTo("7");
        assertThat(rr.getValue().getComparator()).isNull();
        assertThat(rr.getLow()).isNull();
        assertThat(rr.getHigh()).isNull();
    }

    @Test
    void ratioTiter() {
        List<ReferenceRange> out = ReferenceRangeParser.parse("1:100", null);
        assertThat(out).hasSize(1);
        ReferenceRange rr = out.get(0);
        assertThat(rr.getKind()).isEqualTo(ReferenceRange.KIND_RATIO);
        assertThat(rr.getCategory()).isEqualTo(ReferenceRange.CAT_REFERENCE);
        assertThat(rr.getRatio().getNumerator().getValue()).isEqualByComparingTo("1");
        assertThat(rr.getRatio().getNumerator().getComparator()).isNull();
        assertThat(rr.getRatio().getDenominator().getValue()).isEqualByComparingTo("100");
    }

    @Test
    void ratioTiterWithComparator() {
        List<ReferenceRange> out = ReferenceRangeParser.parse("<1:100", null);
        assertThat(out).hasSize(1);
        ReferenceRange rr = out.get(0);
        assertThat(rr.getKind()).isEqualTo(ReferenceRange.KIND_RATIO);
        assertThat(rr.getRatio().getNumerator().getComparator()).isEqualTo("<");
        assertThat(rr.getRatio().getNumerator().getValue()).isEqualByComparingTo("1");
        assertThat(rr.getRatio().getDenominator().getValue()).isEqualByComparingTo("100");
    }

    @Test
    void qualitativeWithoutAVocabularyStaysText() {
        // Forge registers no qualitative vocabulary: the words are a laboratory's own.
        assertThat(ReferenceRangeParser.qualitativeVocabularies()).isEmpty();
        List<ReferenceRange> out = ReferenceRangeParser.parse("neg", null);
        assertThat(out).hasSize(1);
        assertThat(out.get(0).getKind()).isEqualTo(ReferenceRange.KIND_TEXT);
        assertThat(out.get(0).getSource()).isEqualTo("neg");
    }

    @Test
    void registeredVocabularyMapsToSnomedOrItsLocalSystem() {
        QualitativeResultVocabulary lab = new QualitativeResultVocabulary(
                "test-lab",
                Pattern.compile("(negative|positive)", Pattern.CASE_INSENSITIVE),
                Map.of("negative", "260385009"),
                "http://example.org/CodeSystem/qualitative-result");
        try {
            ReferenceRangeParser.registerQualitativeVocabulary(lab);

            Coding known = ReferenceRangeParser.parse("Negative", null)
                    .get(0)
                    .getConcepts()
                    .get(0);
            assertThat(known.getSystem()).isEqualTo("http://snomed.info/sct");
            assertThat(known.getCode()).isEqualTo("260385009");
            assertThat(known.getDisplay()).isEqualTo("Negative");

            ReferenceRange weak =
                    ReferenceRangeParser.parse("Positive (weak)", null).get(0);
            assertThat(weak.getKind()).isEqualTo(ReferenceRange.KIND_CODED);
            assertThat(weak.getSource()).isEqualTo("Positive (weak)");
            // letters-only, lowercased; not a known key -> the vocabulary's local code system
            assertThat(weak.getConcepts().get(0).getSystem())
                    .isEqualTo("http://example.org/CodeSystem/qualitative-result");
            assertThat(weak.getConcepts().get(0).getCode()).isEqualTo("positiveweak");

            // Registering under the same name replaces rather than adds.
            ReferenceRangeParser.registerQualitativeVocabulary(lab);
            assertThat(ReferenceRangeParser.qualitativeVocabularies()).containsExactly(lab);
        } finally {
            ReferenceRangeParser.clearQualitativeVocabularies();
        }
    }

    @Test
    void phaseCompositeYieldsOnePerSegmentWithConditionLabel() {
        List<ReferenceRange> out = ReferenceRangeParser.parse("Foll 72-529; Ovul 234-1309", "pmol/L");
        assertThat(out).hasSize(2);

        ReferenceRange foll = out.get(0);
        assertThat(foll.getKind()).isEqualTo(ReferenceRange.KIND_QUANTITY_RANGE);
        assertThat(foll.getCategory()).isEqualTo(ReferenceRange.CAT_REFERENCE);
        assertThat(foll.getLow().getValue()).isEqualByComparingTo("72");
        assertThat(foll.getHigh().getValue()).isEqualByComparingTo("529");
        assertThat(foll.getCondition().getText()).isEqualTo("Foll");
        assertThat(foll.getSource()).isEqualTo("Foll 72-529");

        ReferenceRange ovul = out.get(1);
        assertThat(ovul.getKind()).isEqualTo(ReferenceRange.KIND_QUANTITY_RANGE);
        assertThat(ovul.getLow().getValue()).isEqualByComparingTo("234");
        assertThat(ovul.getHigh().getValue()).isEqualByComparingTo("1309");
        assertThat(ovul.getCondition().getText()).isEqualTo("Ovul");
    }

    @Test
    void freeTextFallbackIsNeverSkipped() {
        String weird = "vt kliinilist tõlgendust";
        List<ReferenceRange> out = ReferenceRangeParser.parse(weird, "U/L");
        assertThat(out).hasSize(1);
        ReferenceRange rr = out.get(0);
        assertThat(rr.getKind()).isEqualTo(ReferenceRange.KIND_TEXT);
        assertThat(rr.getCategory()).isEqualTo(ReferenceRange.CAT_REFERENCE);
        assertThat(rr.getText().get("et", "et")).isEqualTo(weird);
        assertThat(rr.getSource()).isEqualTo(weird);
    }

    @Test
    void degenerateNumberFallsToTextInsteadOfInvalidQuantity() {
        // "1..2" matches the numeric-looking patterns but isn't a parseable decimal — it must
        // survive as kind=text, never as a quantity with a null value (which would violate rr-4).
        List<ReferenceRange> out = ReferenceRangeParser.parse("1..2", "U/L");
        assertThat(out).hasSize(1);
        assertThat(out.get(0).getKind()).isEqualTo(ReferenceRange.KIND_TEXT);
        assertThat(out.get(0).getSource()).isEqualTo("1..2");
        assertThat(out.get(0).validate(null)).isEmpty();
    }

    @Test
    void blankInputNeverReturnsEmpty() {
        assertThat(ReferenceRangeParser.parse(null, null)).hasSize(1);
        assertThat(ReferenceRangeParser.parse("", null)).hasSize(1);
        assertThat(ReferenceRangeParser.parse("   ", null).get(0).getKind()).isEqualTo(ReferenceRange.KIND_TEXT);
    }
}
