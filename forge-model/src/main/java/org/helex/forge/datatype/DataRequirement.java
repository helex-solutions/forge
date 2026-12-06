package org.helex.forge.datatype;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.time.OffsetDateTime;
import java.util.List;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.validation.TypeForged;

/**
 * FHIR DataRequirement — describes a required data item for evaluation, with fields for
 * type, filters, and sorting.
 *
 * <p>See https://hl7.org/fhir/metadatatypes.html#DataRequirement.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/DataRequirement")
public class DataRequirement extends Element {

    private String type;
    private List<String> profile;
    private CodeableConcept subjectCodeableConcept;
    private Reference subjectReference;
    private List<String> mustSupport;
    private List<CodeFilter> codeFilter;
    private List<DateFilter> dateFilter;
    private List<ValueFilter> valueFilter;
    private Integer limit;
    private List<Sort> sort;

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class CodeFilter extends Element {
        private String path;
        private String searchParam;
        private String valueSet;
        private List<Coding> code;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class DateFilter extends Element {
        private String path;
        private String searchParam;

        @JsonFormat(shape = JsonFormat.Shape.STRING)
        private OffsetDateTime valueDateTime;

        private Period valuePeriod;
        private Duration valueDuration;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class ValueFilter extends Element {
        private String path;
        private String searchParam;
        private String comparator;

        @JsonFormat(shape = JsonFormat.Shape.STRING)
        private OffsetDateTime valueDateTime;

        private Period valuePeriod;
        private Duration valueDuration;

        /** R6 lets a value filter be of these types too. */
        private Boolean valueBoolean;

        private Integer valueInteger;
        private String valueString;
        private Quantity valueQuantity;
        private Range valueRange;
        private Ratio valueRatio;
        private RatioRange valueRatioRange;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Sort extends Element {
        private String path;
        private String direction; // ascending | descending
    }
}
