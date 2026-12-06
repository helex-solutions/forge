package org.helex.forge.datatype;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.util.Lists;
import org.helex.forge.validation.TerminologyClient;
import org.helex.forge.validation.TypeForged;
import org.helex.forge.validation.Validatable;
import org.helex.forge.validation.ValidationError;

/**
 * ReferenceRange — a HelexEMR datatype for the interpretive band of an observation result.
 *
 * <p>A superset of FHIR {@code Observation.referenceRange} + {@code ObservationDefinition
 * .qualifiedInterval}: it unifies every way a lab expresses "what is normal / warning / critical"
 * under one discriminated shape, so nothing has to be dropped or forced into numeric bounds.
 *
 * <p><b>Value forms</b> (the {@code kind} discriminator):
 *
 * <ul>
 *   <li>{@code quantityRange} — numeric interval ({@link #low}/{@link #high} {@link Quantity},
 *       each carrying a {@code comparator} so {@code <0.06} / {@code >5} are first-class).
 *   <li>{@code quantity} — a single numeric bound / exact value ({@link #value}).
 *   <li>{@code ratioRange} — titer interval ({@link RatioRange}, e.g. 1:100 – 1:1000).
 *   <li>{@code ratio} — a single titer ({@link Ratio}, e.g. {@code <1:100}).
 *   <li>{@code coded} — qualitative expected value(s): a list of {@link #concepts} (system + code +
 *       display) and/or a bound {@link #valueSet} canonical.
 *   <li>{@code text} — free textual expression with explanation ({@link #text}).
 * </ul>
 *
 * <p><b>Band</b> ({@link #category}): {@code reference} | {@code warning} | {@code critical} |
 * {@code absolute}. One ReferenceRange per (band × context); a definition owns a list of them.
 *
 * <p><b>Context</b>: {@link #appliesTo} / {@link #sex} / {@link #age} / {@link #gestationalAge} /
 * {@link #condition} (e.g. menstrual phase, menopause, specimen) — mirrors qualifiedInterval.
 *
 * <p><b>Provenance</b>: {@link #source} always carries the raw source expression, so a value that
 * cannot be parsed into a structured form survives verbatim as {@code kind=text} — never lost.
 *
 * <p>FHIR projection: {@code quantity*}→{@code referenceRange.low/high}; {@code ratio*}→
 * {@code RatioRange}; {@code coded}→{@code referenceRange.normalValue} / bound ValueSet;
 * {@code text}→{@code referenceRange.text}; {@code category}→{@code qualifiedInterval.category}
 * (warning via extension); context→{@code qualifiedInterval.appliesTo/gender/age/condition}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "https://helex.org/fhir/StructureDefinition/ReferenceRange")
public class ReferenceRange extends Element implements Validatable {

    /** Value-form discriminator — one of {@link #KINDS}. */
    private String kind;

    /** Band — one of {@link #CATEGORIES}; defaults to {@code reference} when null. */
    private String category;

    // --- numeric forms (Quantity.comparator carries <, <=, >=, >) ---
    private Quantity low;
    private Quantity high;
    private Quantity value;

    // --- ratio / titer forms ---
    private Ratio ratio;
    private RatioRange ratioRange;

    // --- coded form (list of concepts and/or a bound value set) ---
    private List<Coding> concepts;
    private String valueSet;

    // --- free textual form ---
    private LocalizedName text;

    // --- context: when this band applies ---
    private List<CodeableConcept> appliesTo;
    private String sex; // administrative-gender: male | female | other | unknown
    private Range age;
    private Range gestationalAge;
    private CodeableConcept condition;

    // --- provenance: the raw source expression (never dropped) ---
    private String source;
    private String sourceSystem;

    public static final String KIND_QUANTITY_RANGE = "quantityRange";
    public static final String KIND_QUANTITY = "quantity";
    public static final String KIND_RATIO_RANGE = "ratioRange";
    public static final String KIND_RATIO = "ratio";
    public static final String KIND_CODED = "coded";
    public static final String KIND_TEXT = "text";

    public static final Set<String> KINDS =
            Set.of(KIND_QUANTITY_RANGE, KIND_QUANTITY, KIND_RATIO_RANGE, KIND_RATIO, KIND_CODED, KIND_TEXT);

    public static final String CAT_REFERENCE = "reference";
    public static final String CAT_WARNING = "warning";
    public static final String CAT_CRITICAL = "critical";
    public static final String CAT_ABSOLUTE = "absolute";

    public static final Set<String> CATEGORIES = Set.of(CAT_REFERENCE, CAT_WARNING, CAT_CRITICAL, CAT_ABSOLUTE);

    public ReferenceRange() {}

    /** Numeric interval in the reference band. */
    public static ReferenceRange quantityRange(Quantity low, Quantity high) {
        return new ReferenceRange()
                .setKind(KIND_QUANTITY_RANGE)
                .setCategory(CAT_REFERENCE)
                .setLow(low)
                .setHigh(high);
    }

    /** Qualitative expected value(s) in the reference band. */
    public static ReferenceRange coded(Coding... concepts) {
        ReferenceRange r = new ReferenceRange().setKind(KIND_CODED).setCategory(CAT_REFERENCE);
        for (Coding c : concepts) {
            r.addConcept(c);
        }
        return r;
    }

    /** Verbatim textual expression (the never-skip fallback). */
    public static ReferenceRange text(String raw) {
        return new ReferenceRange()
                .setKind(KIND_TEXT)
                .setCategory(CAT_REFERENCE)
                .setText(new LocalizedName().add("et", raw))
                .setSource(raw);
    }

    public ReferenceRange addConcept(Coding c) {
        this.concepts = Lists.add(this.concepts, c);
        return this;
    }

    public ReferenceRange addAppliesTo(CodeableConcept c) {
        this.appliesTo = Lists.add(this.appliesTo, c);
        return this;
    }

    private boolean hasNumeric() {
        return low != null || high != null || value != null;
    }

    private boolean hasRatio() {
        return ratio != null || ratioRange != null;
    }

    private boolean hasCoded() {
        return (concepts != null && !concepts.isEmpty()) || (valueSet != null && !valueSet.isEmpty());
    }

    private boolean hasText() {
        return text != null && !text.isEmpty();
    }

    @Override
    public List<ValidationError> validate(TerminologyClient tc) {
        List<ValidationError> errors = new ArrayList<>();

        // rr-1: kind is required and constrained.
        if (kind == null || kind.isEmpty()) {
            errors.add(new ValidationError("kind", "rr-1", "ReferenceRange.kind is required"));
        } else if (!KINDS.contains(kind)) {
            errors.add(new ValidationError("kind", "rr-1", "ReferenceRange.kind must be one of " + KINDS));
        }

        // rr-2: category, when present, is constrained.
        if (category != null && !category.isEmpty() && !CATEGORIES.contains(category)) {
            errors.add(new ValidationError("category", "rr-2", "ReferenceRange.category must be one of " + CATEGORIES));
        }

        // rr-3: never empty — at least one value form must be present (text is the fallback, so this
        // is only violated by a genuinely blank object).
        if (!hasNumeric() && !hasRatio() && !hasCoded() && !hasText()) {
            errors.add(new ValidationError(
                    "kind", "rr-3", "ReferenceRange must carry a numeric, ratio, coded, or text value"));
        }

        // rr-4: the declared kind must be backed by the matching payload.
        if (kind != null) {
            boolean ok = switch (kind) {
                case KIND_QUANTITY_RANGE, KIND_QUANTITY -> hasNumeric();
                case KIND_RATIO_RANGE, KIND_RATIO -> hasRatio();
                case KIND_CODED -> hasCoded();
                case KIND_TEXT -> hasText();
                default -> true;
            };
            if (!ok) {
                errors.add(new ValidationError(
                        "kind", "rr-4", "ReferenceRange.kind '" + kind + "' has no matching value"));
            }
        }

        // rr-5: numeric ordering — low ≤ high when both carry a value.
        if (low != null && low.getValue() != null && high != null && high.getValue() != null) {
            if (low.getValue().compareTo(high.getValue()) > 0) {
                errors.add(new ValidationError("high", "rr-5", "ReferenceRange.low.value must be ≤ high.value"));
            }
        }
        return errors;
    }
}
