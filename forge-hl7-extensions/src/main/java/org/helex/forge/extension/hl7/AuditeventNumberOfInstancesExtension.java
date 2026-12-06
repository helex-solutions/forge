package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * The Number of SOP Instances referred to by this entity.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/auditevent-NumberOfInstances}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/auditevent-NumberOfInstances")
public class AuditeventNumberOfInstancesExtension extends ExtensionModel {

    /** FHIR {@code valueInteger}. */
    private Integer value;
}
