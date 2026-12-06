package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Reference;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Indicates the entity for whose benefit the List is created and maintained. This is used when the intended beneficiary of the List is distinct from whoever authored it. For example, if a capitation List is maintained by a central organization of the patients for a particular provider, the List.source would be the central organization, while the 'List for' extension would point to the provider.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/list-for}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/list-for")
public class ListForExtension extends ExtensionModel {

    /** FHIR {@code valueReference}. */
    private Reference value;
}
