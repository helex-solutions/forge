package org.helex.forge.datatype;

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
 * FHIR Ratio — a relationship between two Quantity values (numerator and denominator).
 *
 * <p>See https://hl7.org/fhir/datatypes.html#Ratio.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Ratio")
public class Ratio extends Element implements Validatable {

    private Quantity numerator;
    private Quantity denominator;

    public Ratio() {}

    public Ratio(Quantity numerator, Quantity denominator) {
        this.numerator = numerator;
        this.denominator = denominator;
    }

    @Override
    public List<ValidationError> validate(TerminologyClient tc) {
        List<ValidationError> errors = new ArrayList<>();
        // rat-1: numerator and denominator are either both present or both absent.
        if ((numerator != null) != (denominator != null)) {
            errors.add(new ValidationError(
                    "denominator",
                    "rat-1",
                    "Ratio.numerator and Ratio.denominator must both be present or both absent"));
        }
        return errors;
    }
}
