package org.helex.forge.extension.hl7;

import java.math.BigDecimal;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * The primary measure of variance/uncertainty of the value (the square root of the sum of the squares of the differences between all data points and the mean).
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/iso21090-uncertainty}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/iso21090-uncertainty")
public class Iso21090UncertaintyExtension extends ExtensionModel {

    /** FHIR {@code valueDecimal}. */
    private BigDecimal value;
}
