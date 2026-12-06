package org.helex.forge.extension.hl7;

import java.math.BigDecimal;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * For attachment answers, indicates the maximum size in bytes an attachment can be.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/maxSize}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/maxSize")
public class MaxSizeExtension extends ExtensionModel {

    /** FHIR {@code valueDecimal}. */
    private BigDecimal value;
}
