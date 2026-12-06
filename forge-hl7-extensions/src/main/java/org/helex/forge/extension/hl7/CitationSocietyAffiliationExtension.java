package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * A society affiliation for the venue (publication form) that the cited artifact is cited in.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/citation-societyAffiliation}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/citation-societyAffiliation")
public class CitationSocietyAffiliationExtension extends ExtensionModel {

    /** FHIR {@code valueString}. */
    private String value;
}
