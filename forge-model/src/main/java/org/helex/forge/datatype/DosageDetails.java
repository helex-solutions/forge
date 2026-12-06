package org.helex.forge.datatype;

import java.util.List;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.validation.TypeForged;

/**
 * A sequence of dosage steps with their safety (FHIR R6, {@code DosageDetails}).
 *
 * <p>New in R6; a resource's {@code dosageInstruction} is one of these there. See https://build.fhir.org/dosagedetails.html.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/DosageDetails")
public class DosageDetails extends BackboneElement {
    /** Full representation of the dosage instructions */
    private String renderedInstruction;

    private List<Step> step;
    /** Safety Information about the combined dose course */
    private DosageSafety safety;

    /** One step in a sequence of steps that comprise the dosage course */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Step extends Element {
        /** When the step starts */
        private RelativeTime start;
        /** When the step ends */
        private RelativeTime end;
        /** How many times to do this step (if not 1) */
        private Integer count;
        /** A dosage details that is part of this step */
        /** R6's dosages: only R6 has this type. */
        private List<Dosage.R6> component;
        /** Safety Information about this step of the dose course */
        private DosageSafety safety;
    }
}
