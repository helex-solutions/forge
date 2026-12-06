package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * In a transaction, every single interaction can have multiple HTTP response headers returned as a result of the interaction.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/http-response-header}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/http-response-header")
public class HttpResponseHeaderExtension extends ExtensionModel {

    /** FHIR {@code valueString}. */
    private String value;
}
