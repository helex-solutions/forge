package org.helex.forge.datatype;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.math.BigDecimal;
import java.time.LocalTime;
import java.time.OffsetDateTime;
import java.util.List;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.validation.TypeForged;

/**
 * FHIR Timing — a timing schedule expressing when an event should occur, with a rich {@link
 * Repeat} backbone for complex recurrence patterns.
 *
 * <p>See https://hl7.org/fhir/datatypes.html#Timing.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Timing")
public class Timing extends BackboneElement {

    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private List<OffsetDateTime> event;

    private Repeat repeat;

    private CodeableConcept code;

    /**
     * FHIR Timing.repeat — a rich recurrence descriptor. All fields are optional; implementers
     * should honour whatever combination makes sense for their scheduling backend.
     */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Repeat extends Element {

        // Bounds — one of the three
        private Duration boundsDuration;
        private Range boundsRange;
        private Period boundsPeriod;

        // Count of the number of repetitions
        private Integer count;
        private Integer countMax;

        // Duration of each occurrence
        private BigDecimal duration;
        private BigDecimal durationMax;
        private String durationUnit; // s | min | h | d | wk | mo | a

        // Frequency of occurrences
        private Integer frequency;
        private Integer frequencyMax;
        private BigDecimal period;
        private BigDecimal periodMax;
        private String periodUnit;

        /** R6: when the repetition starts and ends, relative to the timing's start. */
        private Quantity startOffset;

        private Quantity endOffset;

        // Which days of the week / time of day
        private List<String> dayOfWeek;
        private List<LocalTime> timeOfDay;

        // "when" codes (MORN, NOON, etc.)
        private List<String> when;

        private Integer offset;
    }
}
