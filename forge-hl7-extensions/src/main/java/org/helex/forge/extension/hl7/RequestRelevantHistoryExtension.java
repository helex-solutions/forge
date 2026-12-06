package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Reference;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Links to Provenance records for past versions of this resource or fulfilling request or event resources that identify key state transitions or updates that are likely to be relevant to a user looking at the current version of the resource.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/request-relevantHistory}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/request-relevantHistory")
public class RequestRelevantHistoryExtension extends ExtensionModel {

    /** FHIR {@code valueReference}. */
    private Reference value;
}
