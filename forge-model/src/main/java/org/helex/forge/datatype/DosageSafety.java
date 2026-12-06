package org.helex.forge.datatype;

import java.util.List;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.validation.TypeForged;

/**
 * Safety limits for a dosage (FHIR R6, {@code DosageSafety}): dose limits over a scope, and what to do if they are exceeded.
 *
 * <p>New in R6, where it takes the place of R5's {@code Dosage.maxDosePer…}. See https://build.fhir.org/dosagesafety.html.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/DosageSafety")
public class DosageSafety extends BackboneElement {
    private List<DoseLimit> doseLimit;
    /** What to do if the instructions lead to exceeding the dose limits */
    private String ifExceeded;

    /** A dose limit for safe use of the medication */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class DoseLimit extends Element {
        /** value[x] — Quantity that is safe to use */
        private Integer valueInteger;

        private Quantity valueQuantity;
        private Expression valueExpression;
        /** dosage | period | administration | lifetime - The scope of the dose limitation */
        private String scope;
        /** The period over which the quantity is safe to use (if scope = period) */
        private Duration period;
        /** Additional notes about the dose limit */
        private String text;
    }
}
