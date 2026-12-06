package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Annotation;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Additional notes that apply to this resource or element.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/note}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/note")
public class NoteExtension extends ExtensionModel {

    /** FHIR {@code valueAnnotation}. */
    private Annotation value;
}
