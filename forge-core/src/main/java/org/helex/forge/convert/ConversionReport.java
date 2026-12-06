package org.helex.forge.convert;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * What a conversion did with the elements that have no place of their own in the other release,
 * and which elements the other release requires that the resource had nothing for. A converter adds
 * a line for each; an element that kept its name and type is not mentioned.
 *
 * <p>A conversion that drops nothing is the aim, and {@link #lossless()} says whether this one
 * reached it for this resource.
 */
public final class ConversionReport {

    /** What became of an element. */
    public enum Kind {
        /** Written as a cross-version extension, from which the way back restores it. */
        CARRIED,
        /** Written as the nearest value the other release allows, with the original kept in an extension. */
        APPROXIMATED,
        /** Left out: the converter has no place for it yet. */
        DROPPED,
        /**
         * Not there, though the target release requires it: the resource had nothing to give it.
         * Nothing is lost, and the result is not a complete resource of the target release.
         */
        ABSENT
    }

    /**
     * @param element the element's path in the release it came from ({@code Encounter.subjectStatus})
     * @param detail where it went, or why it did not
     */
    public record Note(Kind kind, String element, String detail) {}

    private final List<Note> notes = new ArrayList<>();
    private boolean refuseLoss;

    /** Makes a conversion that would drop an element fail with a {@link ConversionException} instead. */
    public ConversionReport refuseLoss() {
        this.refuseLoss = true;
        return this;
    }

    /** Every line, in the order the converter wrote them. */
    public List<Note> notes() {
        return Collections.unmodifiableList(notes);
    }

    /** Whether nothing was dropped: everything that could not be mapped was carried. */
    public boolean lossless() {
        return notes.stream().noneMatch(note -> note.kind() == Kind.DROPPED);
    }

    /**
     * Whether the result has every element the target release requires. A converter does not make
     * up a value: where the resource has none for an element only the other release requires, the
     * element stays absent and a line says so.
     */
    public boolean complete() {
        return notes.stream().noneMatch(note -> note.kind() == Kind.ABSENT);
    }

    void absent(String element, String detail) {
        notes.add(new Note(Kind.ABSENT, element, detail));
    }

    void carried(String element, String detail) {
        notes.add(new Note(Kind.CARRIED, element, detail));
    }

    void approximated(String element, String detail) {
        notes.add(new Note(Kind.APPROXIMATED, element, detail));
    }

    void dropped(String element, String detail) {
        if (refuseLoss) {
            throw new ConversionException(element + " would be lost: " + detail);
        }
        notes.add(new Note(Kind.DROPPED, element, detail));
    }
}
