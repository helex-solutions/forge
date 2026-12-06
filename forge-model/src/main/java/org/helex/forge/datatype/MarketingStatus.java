package org.helex.forge.datatype;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.time.OffsetDateTime;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.validation.TypeForged;

/**
 * FHIR MarketingStatus — the marketing status of a medicinal product: where, under which
 * jurisdiction, in which status and for which period it is (or was) on the market.
 *
 * <p>R5 shape; R4 has the same elements, with {@code country} and {@code dateRange} required
 * there and optional in R5.
 *
 * <p>See https://hl7.org/fhir/marketingstatus.html.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/MarketingStatus")
public class MarketingStatus extends BackboneElement {

    /** The country in which the marketing authorization has been granted (ISO 3166-1). */
    private CodeableConcept country;

    /** Where a Medicines Regulatory Agency has jurisdiction below the country level. */
    private CodeableConcept jurisdiction;

    /** The marketing status of the product (1..1). */
    private CodeableConcept status;

    /** The date when the product is first made available, and when it stops being. */
    private Period dateRange;

    /** The date when the product is placed on the market again after a temporary withdrawal. */
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private OffsetDateTime restoreDate;
}
