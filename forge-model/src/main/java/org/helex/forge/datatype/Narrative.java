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
 * FHIR Narrative — a human-readable formatted text (XHTML) that represents the content of the
 * resource as a display.
 *
 * <p>See https://hl7.org/fhir/narrative.html#Narrative.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Narrative")
public class Narrative extends Element implements Validatable {

    /** generated | extensions | additional | empty. */
    private String status;

    /** Limited xhtml content. */
    private String div;

    @Override
    public List<ValidationError> validate(TerminologyClient tc) {
        List<ValidationError> errors = new ArrayList<>();
        if (status != null
                && !status.isEmpty()
                && !tc.validateCode("http://hl7.org/fhir/ValueSet/narrative-status", null, status)) {
            errors.add(new ValidationError(
                    "status", "narrative-status", "Narrative.status must be from the narrative-status valueset"));
        }
        if (status == null || status.isEmpty()) {
            errors.add(new ValidationError("status", "nar-required", "Narrative.status is required"));
        }
        if (div == null || div.isEmpty()) {
            errors.add(new ValidationError("div", "nar-required", "Narrative.div is required"));
        }
        return errors;
    }
}
