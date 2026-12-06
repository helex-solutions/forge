package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Where CodeSystem properties are of type code or Coding, this ValueSet defines the permitted set of concepts to be used in CodeSystem.concept.property.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/codesystem-property-valueset}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/codesystem-property-valueset")
public class CodesystemPropertyValuesetExtension extends ExtensionModel {

    /** FHIR {@code valueCanonical}. */
    private String value;
}
