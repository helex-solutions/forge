package org.helex.forge.modelgen;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Renders a {@code StructureDefinition}'s prose as javadoc.
 *
 * <p>The input is FHIR markdown written for an implementation guide; the output goes inside a
 * {@code /** ... *}{@code /} comment in a file that has to compile. The two are not the same
 * language, and the gap is where a generator mangles a file or breaks the build:
 *
 * <ul>
 *   <li>{@code <} and {@code &} are markup in javadoc. A {@code short} reading
 *       "one {@code <WorkoutStatistics>} of a workout" silently swallows the element name when
 *       rendered, and an unbalanced tag fails the javadoc tool.
 *   <li>{@code *}{@code /} inside the text closes the comment, and whatever followed becomes code.
 *   <li>A line beginning with {@code @} is a javadoc block tag, so a sentence wrapped onto a line
 *       starting with an email address or an annotation name ends the description.
 *   <li>Markdown backticks are the IG's way of marking code, and {@code {@code ...}} is this
 *       repo's. A backtick span is converted where it is safe to, because that is what the
 *       hand-written models do.
 * </ul>
 *
 * <p>Nothing here interprets markdown beyond backtick spans and blank-line paragraphs. A heading,
 * a list or a table in an SD's {@code definition} comes through as its literal characters —
 * readable, escaped, and not pretending to be structure it is not.
 */
final class JavadocText {

    /** Width to wrap at, leaving room for palantir's {@code  * } prefix inside a nested type. */
    private static final int WRAP = 96;

    /** A single-backtick code span: the shortest run of non-backtick text between two backticks. */
    private static final Pattern CODE_SPAN = Pattern.compile("`([^`\\n]+)`");

    private JavadocText() {}

    /**
     * Render one or more SD prose fields as javadoc body text, or {@code null} when there is
     * nothing to say. Paragraphs after the first are introduced with {@code <p>}, the convention
     * every hand-written model in the repo follows.
     *
     * @param parts prose fields in order of precedence; blanks and duplicates are dropped, so
     *              passing {@code short} then {@code definition} yields one paragraph when they
     *              agree and two when they do not
     */
    static String render(String... parts) {
        return join(false, parts);
    }

    /**
     * The SD's prose fields as one unrendered markdown string, or {@code null} when there is none —
     * what a model carries between the emitter and a writer.
     *
     * <p>It is deliberately not rendered here. Rendering escapes the text and inserts javadoc tags,
     * and a rendered string put through a renderer again comes out as its own escaped source: a
     * {@code <p>} becomes {@code &lt;p&gt;}. Keeping the plan's prose raw means each writer renders
     * once, the way its carrier needs — a leading paragraph for the POJO, a continuation and
     * {@code @param} tags for the record.
     */
    static String prose(String... parts) {
        List<String> paragraphs = new ArrayList<>();
        for (String part : parts) {
            if (part == null || part.isBlank()) continue;
            paragraphs.add(part.strip());
        }
        return paragraphs.isEmpty() ? null : String.join("\n\n", paragraphs);
    }

    /**
     * Same as {@link #render}, but every paragraph is introduced with {@code <p>} — for prose that
     * follows a summary line the caller wrote itself.
     */
    static String continuation(String... parts) {
        return join(true, parts);
    }

    /**
     * Render prose as the body of a javadoc block tag, or {@code null} when there is none.
     * Continuation lines are indented four spaces, the convention for a wrapped {@code @param}.
     *
     * @param tag the tag and its target, e.g. {@code "@param isikukood"}
     */
    static String blockTag(String tag, String... parts) {
        List<String> paragraphs = paragraphs(parts);
        if (paragraphs.isEmpty()) return null;
        StringBuilder text = new StringBuilder(tag);
        for (int i = 0; i < paragraphs.size(); i++) {
            text.append(' ');
            if (i > 0) text.append("<p>");
            text.append(escape(paragraphs.get(i)));
        }
        return wrap(text.toString(), "    ");
    }

    private static String join(boolean everyParagraphLeads, String... parts) {
        List<String> paragraphs = paragraphs(parts);
        if (paragraphs.isEmpty()) return null;

        StringBuilder out = new StringBuilder();
        for (int i = 0; i < paragraphs.size(); i++) {
            if (i > 0) out.append('\n').append('\n');
            String body = escape(paragraphs.get(i));
            out.append(wrap(i == 0 && !everyParagraphLeads ? body : "<p>" + body, ""));
        }
        return out.toString();
    }

    /** The distinct, non-empty, whitespace-normalised paragraphs of {@code parts}, in order. */
    private static List<String> paragraphs(String... parts) {
        List<String> paragraphs = new ArrayList<>();
        for (String part : parts) {
            if (part == null) continue;
            for (String paragraph : part.strip().split("\n\\s*\n")) {
                String text = normalise(paragraph);
                if (!text.isEmpty() && !paragraphs.contains(text)) {
                    paragraphs.add(text);
                }
            }
        }
        return paragraphs;
    }

    /** Collapse the internal whitespace of one markdown paragraph onto a single logical line. */
    private static String normalise(String paragraph) {
        return paragraph.replaceAll("\\s+", " ").strip();
    }

    /**
     * Make one paragraph safe to sit inside a javadoc comment.
     *
     * <p>Backtick spans are lifted out first and re-inserted as {@code {@code …}} afterwards, so
     * their contents are NOT HTML-escaped — inside {@code {@code …}} javadoc does not interpret
     * markup, and escaping there would render the entities literally. A span is only lifted when
     * its content can survive that: a brace of its own would close the inline tag early.
     */
    private static String escape(String paragraph) {
        List<String> spans = new ArrayList<>();
        Matcher m = CODE_SPAN.matcher(paragraph);
        StringBuilder withPlaceholders = new StringBuilder();
        while (m.find()) {
            String content = m.group(1);
            if (content.indexOf('{') >= 0 || content.indexOf('}') >= 0 || content.contains("*/")) {
                continue; // leave it to plain escaping below
            }
            m.appendReplacement(withPlaceholders, Matcher.quoteReplacement("\u0000" + spans.size() + "\u0000"));
            spans.add(content);
        }
        m.appendTail(withPlaceholders);

        String text = withPlaceholders
                .toString()
                .replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                // Would close the comment. The entity renders as the slash it was.
                .replace("*/", "*&#47;");

        for (int i = 0; i < spans.size(); i++) {
            text = text.replace("\u0000" + i + "\u0000", "{@code " + spans.get(i) + "}");
        }
        // A leading @ is a block tag. Only the first character of a line can start one, and wrap()
        // below may move a word to the front of a line, so every @ that could lead a line is
        // neutralised rather than guessing which one will.
        return text.replaceAll("(?<=^|\\s)@", "{@literal @}");
    }

    /** Greedy wrap on spaces, never splitting a word or an inline tag. */
    private static String wrap(String text, String continuationIndent) {
        StringBuilder out = new StringBuilder();
        int lineLength = 0;
        for (String word : text.split(" ")) {
            if (word.isEmpty()) continue;
            if (lineLength > 0 && lineLength + 1 + word.length() > WRAP) {
                out.append('\n').append(continuationIndent);
                lineLength = continuationIndent.length();
            } else if (lineLength > 0) {
                out.append(' ');
                lineLength++;
            }
            out.append(word);
            lineLength += word.length();
        }
        return out.toString();
    }
}
