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
 * FHIR HumanName — a name of a human, with text, parts, and usage information.
 *
 * <p>See https://hl7.org/fhir/datatypes.html#HumanName.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/HumanName")
public class HumanName extends Element implements Validatable {

    /** usual | official | temp | nickname | anonymous | old | maiden. */
    private String use;

    /** Text representation of the full name. */
    private String text;

    /** Family name (often called "last name"). */
    private String family;

    /** Given names. Not always "first". */
    private List<String> given;

    /** Parts placed before the name (e.g. "Dr."). */
    private List<String> prefix;

    /** Parts placed after the name (e.g. "PhD"). */
    private List<String> suffix;

    /** Time period during which the name was / is in use. */
    private Period period;

    public HumanName addGiven(String given) {
        this.given = Lists.add(this.given, given);
        return this;
    }

    public HumanName addPrefix(String prefix) {
        this.prefix = Lists.add(this.prefix, prefix);
        return this;
    }

    public HumanName addSuffix(String suffix) {
        this.suffix = Lists.add(this.suffix, suffix);
        return this;
    }

    /** Build a "Family, Given1 Given2" display string. */
    public String formattedName() {
        StringBuilder sb = new StringBuilder();
        if (family != null) {
            sb.append(family);
        }
        if (given != null && !given.isEmpty()) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(String.join(" ", given));
        }
        return sb.toString();
    }

    @Override
    public List<ValidationError> validate(TerminologyClient tc) {
        List<ValidationError> errors = new ArrayList<>();
        if (use != null && !use.isEmpty()) {
            if (!tc.validateCode("http://hl7.org/fhir/ValueSet/name-use", null, use)) {
                errors.add(new ValidationError("use", "name-use", "HumanName.use must be from the name-use valueset"));
            }
        }
        return errors;
    }
}
