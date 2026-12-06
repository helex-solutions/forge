package org.helex.forge.datatype;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.time.OffsetDateTime;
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
 * FHIR Signature — a cryptographic signature applied to an AuditEvent, Bundle, or Contract.
 *
 * <p>See https://hl7.org/fhir/datatypes.html#Signature.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Signature")
public class Signature extends Element implements Validatable {

    private List<Coding> type;

    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private OffsetDateTime when;

    private Reference who;
    private Reference onBehalfOf;
    private String targetFormat;
    private String sigFormat;
    private String data;

    public Signature addType(Coding c) {
        this.type = Lists.add(this.type, c);
        return this;
    }

    @Override
    public List<ValidationError> validate(TerminologyClient tc) {
        List<ValidationError> errors = new ArrayList<>();
        if (type == null || type.isEmpty()) {
            errors.add(new ValidationError("type", "sig-required", "Signature.type is required"));
        }
        if (when == null) {
            errors.add(new ValidationError("when", "sig-required", "Signature.when is required"));
        }
        if (who == null) {
            errors.add(new ValidationError("who", "sig-required", "Signature.who is required"));
        }
        return errors;
    }
}
