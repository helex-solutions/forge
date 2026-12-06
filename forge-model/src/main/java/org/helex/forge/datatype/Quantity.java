package org.helex.forge.datatype;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import lombok.experimental.Accessors;
import org.helex.forge.validation.TerminologyClient;
import org.helex.forge.validation.TypeForged;
import org.helex.forge.validation.Validatable;
import org.helex.forge.validation.ValidationError;

/**
 * FHIR Quantity — a measured amount expressed as a numerical value together with a unit.
 *
 * <p>Base class for the quantity profile family: {@link Age}, {@link Count}, {@link Distance},
 * {@link Duration}, {@link SimpleQuantity}, {@link MoneyQuantity}. Those subclasses add no new
 * fields — they exist only so callers can express intent in the type system.
 *
 * <p>See https://hl7.org/fhir/datatypes.html#Quantity.
 */
@Getter
@Setter
@Accessors(chain = true)
@ToString
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Quantity")
public class Quantity extends Element implements Validatable {

    /** Numerical value (with implicit precision). */
    private BigDecimal value;

    /** Comparator: {@code <} | {@code <=} | {@code >=} | {@code >} | {@code ad}. */
    private String comparator;

    /** Unit representation. */
    private String unit;

    /** System that defines the coded unit form. */
    private String system;

    /** Coded form of the unit. */
    private String code;

    public Quantity() {}

    public Quantity(BigDecimal value, String unit) {
        this.value = value;
        this.unit = unit;
    }

    public Quantity(BigDecimal value, String system, String code) {
        this.value = value;
        this.system = system;
        this.code = code;
    }

    public static Quantity of(BigDecimal value, String unit) {
        return new Quantity(value, unit);
    }

    public static Quantity of(double value, String unit) {
        return new Quantity(BigDecimal.valueOf(value), unit);
    }

    public static Quantity ofUcum(BigDecimal value, String code) {
        return new Quantity(value, "http://unitsofmeasure.org", code).setUnit(code);
    }

    @Override
    public List<ValidationError> validate(TerminologyClient tc) {
        List<ValidationError> errors = new ArrayList<>();
        // qty-3: if a code for the unit is present, the system SHALL also be present.
        if (code != null && !code.isEmpty() && (system == null || system.isEmpty())) {
            errors.add(new ValidationError(
                    "system", "qty-3", "If a code for the unit is present, the system must also be present"));
        }
        // comparator binding (strict set, not a terminology call — the value set is so small that
        // an inline enum check is faster and doesn't need the server).
        if (comparator != null
                && !comparator.isEmpty()
                && !("<".equals(comparator)
                        || "<=".equals(comparator)
                        || ">=".equals(comparator)
                        || ">".equals(comparator)
                        || "ad".equals(comparator))) {
            errors.add(new ValidationError(
                    "comparator", "quantity-comparator", "Quantity.comparator must be one of: <, <=, >=, >, ad"));
        }
        return errors;
    }
}
