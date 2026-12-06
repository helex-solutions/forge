package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Coding;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * A quality common to all members of an object class. A property may be any feature that humans naturally use to distinguish one individual object from another. It is the human perception of a single quality of an object class in the real world. It is conceptual and thus has no particular associated means of representation by which the property can be communicated.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/11179-objectClassProperty}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/11179-objectClassProperty")
public class X11179ObjectClassPropertyExtension extends ExtensionModel {

    /** FHIR {@code valueCoding}. */
    private Coding value;
}
