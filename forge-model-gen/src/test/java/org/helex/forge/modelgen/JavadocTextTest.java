package org.helex.forge.modelgen;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

/**
 * The markdown-to-javadoc conversion, character by character.
 *
 * <p>These are unit tests over the text, and they are not the whole story: text can look right and
 * still not compile. {@code WireRecordRoundTripTest} compiles a model whose prose carries every
 * hazard below under {@code -Xdoclint -Werror}, which is what makes these assertions mean
 * something.
 */
class JavadocTextTest {

    @Test
    void saysNothingWhenTheSdSaysNothing() {
        assertThat(JavadocText.render()).isNull();
        assertThat(JavadocText.render((String) null)).isNull();
        assertThat(JavadocText.render("", "   \n  \n ")).isNull();
        assertThat(JavadocText.blockTag("@param x", (String) null)).isNull();
    }

    @Test
    void escapesTheCharactersThatAreMarkupInJavadoc() {
        String out = JavadocText.render("one <WorkoutStatistics> of a workout, speed & distance > 0");

        assertThat(out).isEqualTo("one &lt;WorkoutStatistics&gt; of a workout, speed &amp; distance &gt; 0");
    }

    @Test
    void doesNotLetTheProseCloseTheComment() {
        String out = JavadocText.render("the pattern is /*x*/ in C");

        assertThat(out).doesNotContain("*/").contains("*&#47;");
    }

    @Test
    void convertsABacktickSpanToAnInlineCodeTag() {
        String out = JavadocText.render("bound to `Patient.identifier` by the IG");

        assertThat(out).isEqualTo("bound to {@code Patient.identifier} by the IG");
    }

    @Test
    void doesNotEscapeInsideAnInlineCodeTag() {
        // Inside {@code …} javadoc does not interpret markup, so an entity would render literally.
        String out = JavadocText.render("matches `a < b && c` exactly");

        assertThat(out).isEqualTo("matches {@code a < b && c} exactly");
    }

    @Test
    void leavesABacktickSpanThatWouldCloseTheInlineTag() {
        // A brace inside {@code …} ends the tag early, so this span stays prose and is escaped.
        String out = JavadocText.render("the literal `{\"a\": 1}` is sent");

        assertThat(out).doesNotContain("{@code").contains("`{\"a\": 1}`");
    }

    @Test
    void neutralisesAnAtThatCouldLeadALine() {
        String out = JavadocText.render("written by @author or sent to help@example.test");

        // Only a word-initial @ is a hazard: wrapping breaks on spaces, so the @ inside an address
        // can never arrive at the start of a line, and rewriting it would disfigure the address.
        assertThat(out).contains("{@literal @}author").contains("help@example.test");
    }

    @Test
    void keepsOneParagraphWhenShortAndDefinitionAgree() {
        // The common case in a hand-written IG: definition repeats short verbatim.
        String out = JavadocText.render("The patient's identity code.", "The patient's identity code.");

        assertThat(out).isEqualTo("The patient's identity code.");
    }

    @Test
    void introducesEveryParagraphAfterTheFirstWithAParagraphTag() {
        String out = JavadocText.render("Summary line.", "First body line.\n\nSecond body line.");

        assertThat(out).isEqualTo("Summary line.\n\n<p>First body line.\n\n<p>Second body line.");
    }

    @Test
    void continuationLeadsEveryParagraphSoItCanFollowACallerWrittenSummary() {
        assertThat(JavadocText.continuation("Body.")).isEqualTo("<p>Body.");
        assertThat(JavadocText.continuation("One.\n\nTwo.")).isEqualTo("<p>One.\n\n<p>Two.");
    }

    @Test
    void collapsesTheWhitespaceOfAMarkdownParagraph() {
        String out = JavadocText.render("a line\n  continued here\tand here");

        assertThat(out).isEqualTo("a line continued here and here");
    }

    @Test
    void wrapsWithoutSplittingAWord() {
        String word = "antidisestablishmentarianism";
        String out = JavadocText.render((word + " ").repeat(8).strip());

        assertThat(out.lines()).allSatisfy(line -> assertThat(line.length()).isLessThanOrEqualTo(96));
        assertThat(out.lines().count()).isGreaterThan(1);
        assertThat(out.replace("\n", " ")).isEqualTo((word + " ").repeat(8).strip());
    }

    @Test
    void indentsTheContinuationLinesOfABlockTag() {
        String prose = ("the subject's identity code " + "x".repeat(30) + " ")
                .repeat(4)
                .strip();

        String out = JavadocText.blockTag("@param isikukood", prose);

        assertThat(out).startsWith("@param isikukood the subject's identity code");
        assertThat(out.lines().skip(1))
                .isNotEmpty()
                .allSatisfy(line -> assertThat(line).startsWith("    ").doesNotStartWith("     "));
    }
}
