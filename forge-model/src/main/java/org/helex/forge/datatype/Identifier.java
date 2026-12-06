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
 * FHIR Identifier — an identifier intended for computation, usually scoped by a namespace
 * system URI.
 *
 * <p>See https://hl7.org/fhir/datatypes.html#Identifier.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Identifier")
public class Identifier extends Element implements Validatable {

    /** Purpose of the identifier: usual | official | temp | secondary | old. */
    private String use;

    /** Description of identifier type (e.g. MRN, SSN). */
    private CodeableConcept type;

    /** The namespace for the identifier value. */
    private String system;

    /** The value that is unique within the system. */
    private String value;

    /** Time period during which the identifier is/was valid. */
    private Period period;

    /** Organization that issued the identifier. */
    private Reference assigner;

    public Identifier() {}

    public Identifier(String system, String value) {
        this.system = system;
        this.value = value;
    }

    public static Identifier of(String system, String value) {
        return new Identifier(system, value);
    }

    @Override
    public List<ValidationError> validate(TerminologyClient tc) {
        List<ValidationError> errors = new ArrayList<>();
        if (use != null && !use.isEmpty()) {
            if (!tc.validateCode("http://hl7.org/fhir/ValueSet/identifier-use", null, use)) {
                errors.add(new ValidationError(
                        "use", "identifier-use", "Identifier.use must be from the identifier-use valueset"));
            }
        }
        return errors;
    }
}
