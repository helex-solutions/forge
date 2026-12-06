package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * User who created the ValueSet.compose for the ValueSet version.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/valueset-compose-createdBy}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/valueset-compose-createdBy")
public class ValuesetComposeCreatedByExtension extends ExtensionModel {

    /** FHIR {@code valueString}. */
    private String value;
}
