package org.helex.forge.datatype;

import java.math.BigDecimal;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.validation.TypeForged;

/**
 * FHIR SampledData — a series of measurements taken by a device, with upper and lower
 * limits. The data series itself is represented as a whitespace-separated string.
 *
 * <p>See https://hl7.org/fhir/datatypes.html#SampledData.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/SampledData")
public class SampledData extends Element {

    /** Zero value and units. */
    private Quantity origin;

    /** Number of milliseconds between samples (R5 uses interval + intervalUnit). */
    private BigDecimal interval;

    /** Unit for the interval (e.g. "ms"). */
    private String intervalUnit;

    /** Multiply data values by this before adding origin. */
    private BigDecimal factor;

    /** Lower limit of detection. */
    private BigDecimal lowerLimit;

    /** Upper limit of detection. */
    private BigDecimal upperLimit;

    /** Number of sample points at each time point. */
    private Integer dimensions;

    /** Defines the codes used in data (space-separated list). */
    private String codeMap;

    /** Decimal values with spaces, or "E" | "U" | "L", or another code. */
    private String offsets;

    /** Decimal values with spaces, or "E" | "U" | "L", or another code. */
    private String data;

    /**
     * The R4 shape of SampledData. Not a {@code SampledData}: R4 has {@code period}, the
     * milliseconds between samples, where R5 has {@code interval} and {@code intervalUnit}, and
     * none of R5's {@code codeMap} and {@code offsets}.
     */
    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/SampledData", fhirVersion = "4.0.1")
    public static class R4 extends Element {

        private Quantity origin;
        private BigDecimal period;
        private BigDecimal factor;
        private BigDecimal lowerLimit;
        private BigDecimal upperLimit;
        private Integer dimensions;
        private String data;
    }
}
