package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Reference;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Record details about the anatomical location of a specimen or body part. This resource may be used when a coded concept does not provide the necessary detail needed for the use case.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/bodySite}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/bodySite")
public class BodySiteExtension extends ExtensionModel {

    /** FHIR {@code valueReference}. */
    private Reference value;
}
