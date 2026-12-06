package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Reference;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * A larger event of which this particular event is a component or step.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/event-partOf}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/event-partOf")
public class EventPartOfExtension extends ExtensionModel {

    /** FHIR {@code valueReference}. */
    private Reference value;
}
