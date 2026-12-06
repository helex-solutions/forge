package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Attachment;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * It contains enriched media representation of the alert message, such as a voice recording. This may be used, for example for compliance with jurisdictional accessibility requirements, literacy issues, or translations of the unstructured text content in other languages.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/communication-media}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/communication-media")
public class CommunicationMediaExtension extends ExtensionModel {

    /** FHIR {@code valueAttachment}. */
    private Attachment value;
}
