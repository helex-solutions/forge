package org.helex.forge.datatype;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.validation.TypeForged;

/**
 * A time relative to another event (FHIR R6, {@code RelativeTime}): an offset from a reference, a definition, a path or a code.
 *
 * <p>New in R6; R5 and R4 have no such type. See https://build.fhir.org/relativetime.html.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/RelativeTime")
public class RelativeTime extends BackboneElement {
    /** The specific event occurrence or resource context used as a base point (reference point) in time */
    private Reference contextReference;
    /** The type of event used as a base point */
    private String contextDefinition;
    /** Path to the element defining the basis for the relative time */
    private String contextPath;
    /** Coded representation of the event used as a base point (reference point) in time */
    private CodeableConcept contextCode;
    /** offset[x] — An offset or offset range before (negative values) or after (positive values) the event */
    private Duration offsetDuration;

    private Range offsetRange;
    /** Free-text description */
    private String text;
}
