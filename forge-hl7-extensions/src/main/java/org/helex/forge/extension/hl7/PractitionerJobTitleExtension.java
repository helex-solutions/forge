package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * The job title may be independent of the role. For example, a surgeon (role) may have a title of Head of Surgery. Some titles may overlap with roles and could be represented as discrete PractitionerRoles, but some titles may be independent of role.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/practitioner-job-title}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/practitioner-job-title")
public class PractitionerJobTitleExtension extends ExtensionModel {

    /** FHIR {@code valueCodeableConcept}. */
    private CodeableConcept value;
}
