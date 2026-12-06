package org.helex.forge.extension.hl7;

import java.time.OffsetDateTime;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * A business event related to a resource, with an associated value and optional date.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/businessEvent}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/businessEvent")
public class BusinessEventExtension extends ExtensionModel {

    /** {@code extension[value]} (1..1) — value[x] = {@code CodeableConcept}. */
    private Value value;
    /** {@code extension[date]} (0..1) — value[x] = {@code dateTime}. */
    private Date date;

    /** {@code extension[value].value[x]} ({@code CodeableConcept}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Value extends ExtensionModel {
        private CodeableConcept value;
    }

    /** {@code extension[date].value[x]} ({@code dateTime}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Date extends ExtensionModel {
        private OffsetDateTime value;
    }
}
