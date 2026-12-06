package org.helex.forge.extension.hl7;

import java.time.LocalDate;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * The inclusive lower bound on the range of allowed values for the data element.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/minValue}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/minValue")
public class MinValueExtension extends ExtensionModel {

    /** FHIR {@code valueDate}. */
    private LocalDate value;
}
