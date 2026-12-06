package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * A human readable name for the region of interest. Typically Exon #, Intron # or other. NOTE: This is not standardized and is mainly for convenience and display purposes. LOINC Code: ([47999-8](http://loinc.org/47999-8)).
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/observation-geneticsDNARegionName}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/observation-geneticsDNARegionName")
public class ObservationGeneticsDNARegionNameExtension extends ExtensionModel {

    /** FHIR {@code valueString}. */
    private String value;
}
