package org.helex.forge.datatype;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.validation.TerminologyClient;
import org.helex.forge.validation.TypeForged;
import org.helex.forge.validation.Validatable;
import org.helex.forge.validation.ValidationError;

/**
 * FHIR Money — an amount of economic utility in some currency.
 *
 * <p>See https://hl7.org/fhir/datatypes.html#Money.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Money")
public class Money extends Element implements Validatable {

    private BigDecimal value;
    private String currency;

    public Money() {}

    public Money(BigDecimal value, String currency) {
        this.value = value;
        this.currency = currency;
    }

    public static Money of(BigDecimal value, String currency) {
        return new Money(value, currency);
    }

    @Override
    public List<ValidationError> validate(TerminologyClient tc) {
        List<ValidationError> errors = new ArrayList<>();
        // mny-1: value and currency must be set together.
        if ((value != null) != (currency != null && !currency.isEmpty())) {
            errors.add(new ValidationError(
                    "currency", "mny-1", "Money.value and Money.currency must both be present or both absent"));
        }
        // mny-2: currency must be an ISO 4217 three-letter code (uppercase A-Z).
        if (currency != null && !currency.isEmpty()) {
            if (currency.length() != 3 || !currency.chars().allMatch(c -> c >= 'A' && c <= 'Z')) {
                errors.add(new ValidationError("currency", "mny-2", "Money.currency must be a 3-letter ISO 4217 code"));
            }
        }
        return errors;
    }
}
