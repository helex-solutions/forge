package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Reference;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Insurance plans, coverage extensions, pre-authorizations and/or pre-determinations that may be relevant in delivering the requested service.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/request-insurance}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/request-insurance")
public class RequestInsuranceExtension extends ExtensionModel {

    /** FHIR {@code valueReference}. */
    private Reference value;
}
