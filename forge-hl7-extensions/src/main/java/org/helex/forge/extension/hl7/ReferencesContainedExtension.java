package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Reference;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * This indicates that the element containing this extension has content that makes reference to the specified contained resource. * Expression may contain CQL or FHIRPath that makes reference to ValueSets * string may contain FHIRPath referencing ValueSets or contain escaped XHTML referencing images (as Binaries) * Narrative contains 'text' which is xhtml (and can't have extensions itself) which can also refer to images * markdown can refer to images.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/referencesContained}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/referencesContained")
public class ReferencesContainedExtension extends ExtensionModel {

    /** FHIR {@code valueReference}. */
    private Reference value;
}
