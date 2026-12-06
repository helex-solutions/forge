package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Reference;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * A link to one to more patient records for the relation.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/familymemberhistory-patient-record}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/familymemberhistory-patient-record")
public class FamilymemberhistoryPatientRecordExtension extends ExtensionModel {

    /** FHIR {@code valueReference}. */
    private Reference value;
}
