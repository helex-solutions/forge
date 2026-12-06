package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Coding;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * This extension asserts that the data in a resource was authored (collected/handled/created/transformed) by an application that claims conformance to the definition of a feature. Note that 'authoring' is often a client function, but that is not always the case. For further information about features, see the [Application Feature Framework Implementation Guide](https://build.fhir.org/ig/HL7/capstmt/specification.html). As an example of the kind of use this extension might support, an applica
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/feature-assertion}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/feature-assertion")
public class FeatureAssertionExtension extends ExtensionModel {

    /** FHIR {@code valueCoding}. */
    private Coding value;
}
