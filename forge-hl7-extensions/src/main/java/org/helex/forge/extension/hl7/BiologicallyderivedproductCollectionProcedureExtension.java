package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Reference;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Extension for the collection procedure of a biologically derived product.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/biologicallyderivedproduct-collection-procedure}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/biologicallyderivedproduct-collection-procedure")
public class BiologicallyderivedproductCollectionProcedureExtension extends ExtensionModel {

    /** FHIR {@code valueReference}. */
    private Reference value;
}
