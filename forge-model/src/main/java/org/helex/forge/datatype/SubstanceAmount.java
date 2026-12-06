package org.helex.forge.datatype;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.validation.TypeForged;

/**
 * FHIR SubstanceAmount — a quantitative amount of a substance, as a quantity, a range or text,
 * with the type of amount and a reference range.
 *
 * <p>An R4 datatype; R5 has no such type.
 *
 * <p>See https://hl7.org/fhir/R4/substanceamount.html.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/SubstanceAmount")
public class SubstanceAmount extends BackboneElement {

    /** {@code amount[x]}: the amount as a quantity. */
    private Quantity amountQuantity;

    /** {@code amount[x]}: the amount as a range. */
    private Range amountRange;

    /** {@code amount[x]}: the amount as text. */
    private String amountString;

    /** Most elements needing an amount allow only a number; this gives its type. */
    private CodeableConcept amountType;

    /** A textual comment on a numeric value. */
    private String amountText;

    /** Reference range of possible or expected values. */
    private ReferenceRange referenceRange;

    /**
     * {@code SubstanceAmount.referenceRange} — the limits of the expected values. Inside this
     * class the name means this nested class, not the HelexEMR {@link
     * org.helex.forge.datatype.ReferenceRange}.
     */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class ReferenceRange extends Element {

        /** Lower limit possible or expected. */
        private Quantity lowLimit;

        /** Upper limit possible or expected. */
        private Quantity highLimit;
    }
}
