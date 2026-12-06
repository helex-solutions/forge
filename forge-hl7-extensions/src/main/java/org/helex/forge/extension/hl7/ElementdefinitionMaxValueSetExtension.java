package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * This acts as an overall 'required' binding for an element that already has a less restrictive binding. It is used when there is a desire to have a 'small' enumerable binding that meets most needs and where the overall value set that the codes must be drawn from is 'infinite'. The the base less restrictive binding SHALL be a proper subset of the max binding valueset. In most cases, this extension is used where the base binding is 'extensible'. DEPRECATED: Use additionalBinding extension or el
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/elementdefinition-maxValueSet}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/elementdefinition-maxValueSet")
public class ElementdefinitionMaxValueSetExtension extends ExtensionModel {

    /** FHIR {@code valueUri}. */
    private String value;
}
