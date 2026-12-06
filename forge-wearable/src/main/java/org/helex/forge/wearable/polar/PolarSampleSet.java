package org.helex.forge.wearable.polar;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.List;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Element;
import org.helex.forge.validation.TypeForged;

/**
 * A single, regularly-sampled signal run captured during one Polar exercise —
 * the compact form of a Polar AccessLink
 * {@code GET /v3/exercises/{id}/samples/{type}} response.
 *
 * <p>Polar already delivers samples run-packed: a fixed {@code recording-rate}
 * plus a flat value array. We keep that shape rather than exploding it into one
 * row per sample, so a full session's heart-rate timeline is a single JSONB
 * document. This maps 1:1 to FHIR {@code Observation.valueSampledData}
 * (origin={@link #startTime}, period={@link #recordingRate}s, dimensions=1,
 * data={@link #values} joined by space) at the downstream promotion step.
 *
 * <p>Hand-maintained. This class deliberately carries no {@code @Generated("forge-wearable-gen")}
 * marker, so {@code :forge-wearable:generateModels} preserves it instead of overwriting the
 * documentation in this file, none of which is in the wearable IG. The trade-off is that the fields
 * no longer follow the IG by themselves — check them by hand when it moves. The proper fix is to
 * emit javadoc from the SD and restore the marker: forge#110.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "https://helex.org/fhir/StructureDefinition/polar/PolarSampleSet")
public class PolarSampleSet extends Element {

    /** {@link PolarExercise#getId() PolarExercise.id} this run belongs to. */
    private String exerciseId;

    /** Canonical signal name, e.g. {@code HEART_RATE}, {@code ALTITUDE}. */
    private String sampleType;

    /** Raw Polar numeric sample-type code ({@code "0"}, {@code "3"}, …). */
    private String sampleTypeCode;

    /** Seconds between consecutive samples (SampledData period basis). */
    private Integer recordingRate;

    /** Origin timestamp of the first sample (the exercise start). */
    private OffsetDateTime startTime;

    /** Unit of the values, e.g. {@code bpm}, {@code m}. */
    private String unit;

    /** The run-packed sample values, in recording order. */
    private List<BigDecimal> values;
}
