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
 * FHIR ContactPoint — phone, email, or similar telecommunication contact details.
 *
 * <p>See https://hl7.org/fhir/datatypes.html#ContactPoint.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/ContactPoint")
public class ContactPoint extends Element implements Validatable {

    /** phone | fax | email | pager | url | sms | other. */
    private String system;

    /** The actual contact point details. */
    private String value;

    /** home | work | temp | old | mobile. */
    private String use;

    /** Specify preferred order of use (1 = highest). */
    private Integer rank;

    /** Time period when the contact point was / is in use. */
    private Period period;

    public ContactPoint() {}

    public ContactPoint(String system, String value) {
        this.system = system;
        this.value = value;
    }

    public static ContactPoint phone(String value) {
        return new ContactPoint("phone", value);
    }

    public static ContactPoint email(String value) {
        return new ContactPoint("email", value);
    }

    public static ContactPoint url(String value) {
        return new ContactPoint("url", value);
    }

    @Override
    public List<ValidationError> validate(TerminologyClient tc) {
        List<ValidationError> errors = new ArrayList<>();
        if (system != null
                && !system.isEmpty()
                && !tc.validateCode("http://hl7.org/fhir/ValueSet/contact-point-system", null, system)) {
            errors.add(new ValidationError(
                    "system",
                    "contact-point-system",
                    "ContactPoint.system must be from the contact-point-system valueset"));
        }
        if (use != null
                && !use.isEmpty()
                && !tc.validateCode("http://hl7.org/fhir/ValueSet/contact-point-use", null, use)) {
            errors.add(new ValidationError(
                    "use", "contact-point-use", "ContactPoint.use must be from the contact-point-use valueset"));
        }
        if (rank != null && rank < 1) {
            errors.add(new ValidationError("rank", "cpt-2", "ContactPoint.rank must be >= 1 when present"));
        }
        // cpt-2: value SHALL be present if a system is present (except when only use is set).
        if (system != null && !system.isEmpty() && (value == null || value.isEmpty())) {
            errors.add(new ValidationError(
                    "value", "cpt-2", "ContactPoint.value is required when ContactPoint.system is present"));
        }
        return errors;
    }
}
