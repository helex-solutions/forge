package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * The task the system user is performing, e.g. laboratory results review, medication list review, etc. This information can be used to tailor decision support outputs, such as recommended information resources. DEPRECATED: This extension was initially used to model decision support context. This information is now handled as part of CDS Hooks and Clinical Reasoning.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/cqf-systemUserTaskContext}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/cqf-systemUserTaskContext")
public class CqfSystemUserTaskContextExtension extends ExtensionModel {

    /** FHIR {@code valueCodeableConcept}. */
    private CodeableConcept value;
}
