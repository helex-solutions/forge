package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Reference;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * The Patient Information as known when the document was published. May be a reference to a version specific, or contained.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/documentreference-sourcepatient}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/documentreference-sourcepatient")
public class DocumentreferenceSourcepatientExtension extends ExtensionModel {

    /** FHIR {@code valueReference}. */
    private Reference value;
}
