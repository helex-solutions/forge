package org.helex.forge.datatype;

import java.time.LocalTime;
import java.util.List;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.validation.TypeForged;

/**
 * FHIR Availability — describes the times a service, location, or practitioner is available
 * (or unavailable). Introduced in FHIR R5.
 *
 * <p>See https://hl7.org/fhir/datatypes.html#Availability.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Availability")
public class Availability extends Element {

    /** R6: when the availability applies. */
    private Period period;

    private List<AvailableTime> availableTime;
    private List<NotAvailableTime> notAvailableTime;

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class AvailableTime extends Element {
        private List<String> daysOfWeek;
        private Boolean allDay;
        private LocalTime availableStartTime;
        private LocalTime availableEndTime;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class NotAvailableTime extends Element {
        private String description;
        private Period during;
    }
}
