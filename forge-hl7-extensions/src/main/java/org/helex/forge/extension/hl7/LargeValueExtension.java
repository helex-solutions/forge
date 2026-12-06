package org.helex.forge.extension.hl7;

import java.math.BigDecimal;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * The value of an integer that exceeds the bounds of the base int type.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/largeValue}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/largeValue")
public class LargeValueExtension extends ExtensionModel {

    /** FHIR {@code valueDecimal}. */
    private BigDecimal value;
}
