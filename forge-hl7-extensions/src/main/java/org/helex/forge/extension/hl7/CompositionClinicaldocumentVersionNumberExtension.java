package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Version specific identifier for the composition, assigned when each version is created/updated. Note: this extension is deprecated because since R5 Composition has a version element which should be used instead.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/composition-clinicaldocument-versionNumber}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/composition-clinicaldocument-versionNumber")
public class CompositionClinicaldocumentVersionNumberExtension extends ExtensionModel {

    /** FHIR {@code valueString}. */
    private String value;
}
