package org.helex.forge.extension.hl7;

import java.time.LocalDate;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * The approximate date, age, or flag indicating that the condition of the family member resolved. The abatement should only be specified if the condition is stated in the positive sense, i.e., the didNotHave flag is false.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/familymemberhistory-abatement}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/familymemberhistory-abatement")
public class FamilymemberhistoryAbatementExtension extends ExtensionModel {

    /** FHIR {@code valueDate}. */
    private LocalDate value;
}
