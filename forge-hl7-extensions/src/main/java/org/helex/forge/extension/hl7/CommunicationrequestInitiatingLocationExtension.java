package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Reference;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Location where the information being requested to be communicated happened.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/communicationrequest-initiatingLocation}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/communicationrequest-initiatingLocation")
public class CommunicationrequestInitiatingLocationExtension extends ExtensionModel {

    /** FHIR {@code valueReference}. */
    private Reference value;
}
