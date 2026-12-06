package org.helex.forge.datatype;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Top-of-hierarchy base class for every Forge FHIR object that can carry primitive extensions.
 *
 * <p>FHIR allows {@code id} + {@code extension[]} to be attached to the primitive value of a
 * field via a companion {@code _fieldName} JSON property. Forge keeps primitive fields as
 * Java scalars ({@code String}, {@code Integer}, {@code LocalDate}, {@code OffsetDateTime},
 * …) to avoid wrapper boilerplate. The primitive-extension metadata is stored here in a
 * side-map and serialised via {@link JsonAnyGetter} so downstream consumers can round-trip
 * {@code _birthDate}, {@code _gender}, and friends without losing data.
 *
 * <p>A primitive that repeats ({@code HumanName.given}) has a companion that repeats with it:
 * {@code "_given": [null, {"extension": […]}]}, one entry per value and {@code null} where a value
 * has nothing attached. Those are kept in a second side-map ({@link #setPrimitiveElements}).
 *
 * <p>Writing is the {@code @JsonAnyGetter} below, which any mapper honours. <em>Reading</em> the
 * companions back is done by {@code ForgeModule}, so only a mapper that registers it — {@code
 * ForgeMapper} — fills these maps from JSON.
 *
 * <p>Both {@code Element} and {@code Resource} extend this class, so every Forge object —
 * datatype or resource — gets primitive-extension support.
 */
public abstract class Any {

    @JsonIgnore
    protected Map<String, Element> notSoPrimitives = new HashMap<>();

    /**
     * The text a primitive value was read from, for the fields where that text says more than the
     * Java value can — a {@code dateTime} in an {@code OffsetDateTime} field. {@code "2021-11-23"}
     * is read as midnight UTC and {@code "2026-09-30T10:44:40+03:00"} as {@code 07:44:40Z}; both
     * are written back as they came for as long as the field still holds that value. Filled and
     * read by {@code ForgeModule}; {@code null} until a field needs it, so an object without such a
     * field pays nothing.
     */
    @JsonIgnore
    protected Map<String, PrimitiveText> primitiveTexts;

    /**
     * The same for a repeating primitive ({@code Timing.event}): the texts its values were read
     * from, aligned with them by index. {@code null} until a field needs it.
     */
    @JsonIgnore
    protected Map<String, PrimitiveTexts> primitiveTextLists;

    /**
     * The companions of repeating primitives, one list per field, aligned with the values by index
     * ({@code null} where a value has none). {@code null} until a field needs it.
     */
    @JsonIgnore
    protected Map<String, List<Element>> notSoPrimitiveLists;

    @JsonAnyGetter
    protected Map<String, Object> getPrimitiveElementsJackson() {
        Map<String, Object> companions = new LinkedHashMap<>();
        notSoPrimitives.forEach((field, element) -> companions.put("_" + field, element));
        if (notSoPrimitiveLists != null) {
            notSoPrimitiveLists.forEach((field, elements) -> companions.put("_" + field, elements));
        }
        return companions;
    }

    @SuppressWarnings("unchecked")
    public <T> T setPrimitiveElement(String field, Element element) {
        notSoPrimitives.put(field, element);
        return (T) this;
    }

    public Element getPrimitiveElement(String field) {
        return notSoPrimitives.get(field);
    }

    @SuppressWarnings("unchecked")
    public <T> T addPrimitiveExtension(String field, Extension extension) {
        if (extension != null) {
            notSoPrimitives
                    .computeIfAbsent(field, f -> new PrimitiveElementCarrier())
                    .addExtension(extension);
        }
        return (T) this;
    }

    @SuppressWarnings("unchecked")
    public <T> T setPrimitiveExtensions(String field, List<Extension> extensions) {
        notSoPrimitives
                .computeIfAbsent(field, f -> new PrimitiveElementCarrier())
                .setExtension(extensions);
        return (T) this;
    }

    /**
     * Set the companions of a repeating primitive: one entry per value of {@code field}, {@code
     * null} where a value has nothing attached. {@code null} or an empty list forgets them.
     */
    @SuppressWarnings("unchecked")
    public <T> T setPrimitiveElements(String field, List<Element> elements) {
        if (elements == null || elements.isEmpty()) {
            if (notSoPrimitiveLists != null) {
                notSoPrimitiveLists.remove(field);
            }
        } else {
            if (notSoPrimitiveLists == null) {
                notSoPrimitiveLists = new LinkedHashMap<>();
            }
            notSoPrimitiveLists.put(field, elements);
        }
        return (T) this;
    }

    /** The companions of a repeating primitive, aligned with its values; {@code null} when it has none. */
    public List<Element> getPrimitiveElements(String field) {
        return notSoPrimitiveLists == null ? null : notSoPrimitiveLists.get(field);
    }

    /**
     * Remember that {@code field} was read from {@code text} and holds {@code value}. A {@code null}
     * text forgets the field.
     */
    @SuppressWarnings("unchecked")
    public <T> T setPrimitiveText(String field, String text, Object value) {
        if (text == null) {
            if (primitiveTexts != null) {
                primitiveTexts.remove(field);
            }
        } else {
            if (primitiveTexts == null) {
                primitiveTexts = new HashMap<>();
            }
            primitiveTexts.put(field, new PrimitiveText(text, value));
        }
        return (T) this;
    }

    /**
     * The text {@code field} was read from, if it still holds the value that text was read into —
     * {@code null} when nothing was remembered, or when the field has been set to something else
     * since.
     */
    public String getPrimitiveText(String field, Object value) {
        PrimitiveText kept = primitiveTexts == null ? null : primitiveTexts.get(field);
        return kept != null && value != null && value.equals(kept.value()) ? kept.text() : null;
    }

    /**
     * Remember that the repeating {@code field} was read from {@code texts} and holds {@code
     * values}, aligned by index ({@code null} where a value needs no text). A {@code null} list
     * forgets the field.
     */
    @SuppressWarnings("unchecked")
    public <T> T setPrimitiveTexts(String field, List<String> texts, List<?> values) {
        if (texts == null) {
            if (primitiveTextLists != null) {
                primitiveTextLists.remove(field);
            }
        } else {
            if (primitiveTextLists == null) {
                primitiveTextLists = new HashMap<>();
            }
            primitiveTextLists.put(
                    field,
                    new PrimitiveTexts(
                            List.copyOf(texts.stream()
                                    .map(text -> text == null ? "" : text)
                                    .toList()),
                            new ArrayList<>(values)));
        }
        return (T) this;
    }

    /**
     * The texts the repeating {@code field} was read from, if it still holds the values they were
     * read into ({@code ""} where a value needs no text); else {@code null}.
     */
    public List<String> getPrimitiveTexts(String field, List<?> values) {
        PrimitiveTexts kept = primitiveTextLists == null ? null : primitiveTextLists.get(field);
        return kept != null && values != null && values.equals(kept.values()) ? kept.texts() : null;
    }

    /** The text a value came as, with the value it was read into. */
    protected record PrimitiveText(String text, Object value) {}

    /** The texts the values of a repeating primitive came as, with the values. */
    protected record PrimitiveTexts(List<String> texts, List<?> values) {}

    /**
     * Concrete {@link Element} subclass used to carry primitive-extension metadata when no
     * field-level type is available. {@code Element} itself is abstract so we need a private
     * non-abstract shim.
     */
    private static final class PrimitiveElementCarrier extends Element {}
}
