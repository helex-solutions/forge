package org.helex.forge.datatype;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.time.LocalDate;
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
 * FHIR TriggerDefinition — a description of a triggering event: a named event, a periodic
 * schedule, or a change in data ({@code data-changed}, {@code data-added}, …), optionally
 * gated by a {@link Expression condition}.
 *
 * <p>R5-shaped: carries {@code subscriptionTopic} and the four {@code timing[x]} slots
 * ({@code timingTiming}, {@code timingReference}, {@code timingDate}, {@code timingDateTime}).
 * Used by {@code PlanDefinition.action.trigger}.
 *
 * <p>See https://hl7.org/fhir/R5/metadatatypes.html#TriggerDefinition.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/TriggerDefinition")
public class TriggerDefinition extends Element implements Validatable {

    /**
     * {@code named-event} | {@code periodic} | {@code data-changed} | {@code data-added} |
     * {@code data-modified} | {@code data-removed} | {@code data-accessed} |
     * {@code data-access-ended}.
     */
    private String type;

    private String name;

    private CodeableConcept code;

    /** Canonical URL of a {@code SubscriptionTopic}. */
    private String subscriptionTopic;

    private Timing timingTiming;

    /** Reference to a {@code Schedule}. */
    private Reference timingReference;

    private LocalDate timingDate;

    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private OffsetDateTime timingDateTime;

    private List<DataRequirement> data;

    private Expression condition;

    public TriggerDefinition() {}

    public TriggerDefinition(String type) {
        this.type = type;
    }

    /** A {@code named-event} trigger. */
    public static TriggerDefinition namedEvent(String name) {
        return new TriggerDefinition("named-event").setName(name);
    }

    public TriggerDefinition addData(DataRequirement requirement) {
        this.data = Lists.add(this.data, requirement);
        return this;
    }

    private int timingSlotCount() {
        int count = 0;
        if (timingTiming != null) count++;
        if (timingReference != null) count++;
        if (timingDate != null) count++;
        if (timingDateTime != null) count++;
        return count;
    }

    @Override
    public List<ValidationError> validate(TerminologyClient tc) {
        List<ValidationError> errors = new ArrayList<>();
        boolean hasTiming = timingSlotCount() > 0;
        boolean hasData = data != null && !data.isEmpty();
        if (type == null || type.isEmpty()) {
            errors.add(new ValidationError("type", "trd-required", "TriggerDefinition.type is required"));
        }
        if (timingSlotCount() > 1) {
            errors.add(new ValidationError(
                    "timing", "timing-choice", "TriggerDefinition may carry at most one timing[x]"));
        }
        // trd-1: either timing, or a data requirement, but not both
        if (hasTiming && hasData) {
            errors.add(new ValidationError(
                    "timing", "trd-1", "TriggerDefinition may carry timing[x] or data, but not both"));
        }
        // trd-2: a condition only if there is a data requirement
        if (condition != null && !hasData) {
            errors.add(new ValidationError(
                    "condition", "trd-2", "TriggerDefinition.condition requires a data requirement"));
        }
        // trd-3: a named event requires a name, a periodic event requires timing, a data event
        // requires data
        if ("named-event".equals(type) && (name == null || name.isEmpty())) {
            errors.add(new ValidationError("name", "trd-3", "A named-event trigger requires a name"));
        }
        if ("periodic".equals(type) && !hasTiming) {
            errors.add(new ValidationError("timing", "trd-3", "A periodic trigger requires timing[x]"));
        }
        if (type != null && type.startsWith("data-") && !hasData) {
            errors.add(new ValidationError("data", "trd-3", "A data trigger requires a data requirement"));
        }
        return errors;
    }
}
