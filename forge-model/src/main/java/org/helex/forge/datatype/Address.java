package org.helex.forge.datatype;

import java.util.ArrayList;
import java.util.List;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.util.Lists;
import org.helex.forge.validation.TerminologyClient;
import org.helex.forge.validation.TypeForged;
import org.helex.forge.validation.Validatable;
import org.helex.forge.validation.ValidationError;

/**
 * FHIR Address — a postal address expressed in both text form and structured parts.
 *
 * <p>See https://hl7.org/fhir/datatypes.html#Address.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Address")
public class Address extends Element implements Validatable {

    /** home | work | temp | old | billing. */
    private String use;

    /** postal | physical | both. */
    private String type;

    /** Text representation of the full address. */
    private String text;

    /** Street name, number, direction, PO box, etc. */
    private List<String> line;

    private String city;
    private String district;
    private String state;
    private String postalCode;
    private String country;

    /** Time period during which the address was / is in use. */
    private Period period;

    public Address addLine(String line) {
        this.line = Lists.add(this.line, line);
        return this;
    }

    @Override
    public List<ValidationError> validate(TerminologyClient tc) {
        List<ValidationError> errors = new ArrayList<>();
        if (use != null && !use.isEmpty() && !tc.validateCode("http://hl7.org/fhir/ValueSet/address-use", null, use)) {
            errors.add(new ValidationError("use", "address-use", "Address.use must be from the address-use valueset"));
        }
        if (type != null
                && !type.isEmpty()
                && !tc.validateCode("http://hl7.org/fhir/ValueSet/address-type", null, type)) {
            errors.add(
                    new ValidationError("type", "address-type", "Address.type must be from the address-type valueset"));
        }
        return errors;
    }
}
