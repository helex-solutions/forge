package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * The human readable description of population criteria.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/measurereport-populationDescription}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/measurereport-populationDescription")
public class MeasurereportPopulationDescriptionExtension extends ExtensionModel {

    /** FHIR {@code valueMarkdown}. */
    private String value;
}
