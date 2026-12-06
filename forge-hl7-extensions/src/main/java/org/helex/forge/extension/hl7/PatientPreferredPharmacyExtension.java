package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.datatype.Reference;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * The pharmacies that are preferred for dispensing prescribed medications. A patient might prefer their local pharmacy. A provider in a given practice may prefer a pharmacy near their clinic. Or facilities may have a preference to use an in-house pharmacy. These preferences may be represented using this extension on several resource types, and are expected to be inputs into a process that determines which pharmacy is ultimately used to dispense a medication. That process may include consideri
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/patient-preferredPharmacy}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/patient-preferredPharmacy")
public class PatientPreferredPharmacyExtension extends ExtensionModel {

    /** {@code extension[pharmacy]} (1..1) — value[x] = {@code Reference}. */
    private Pharmacy pharmacy;
    /** {@code extension[type]} (1..1) — value[x] = {@code CodeableConcept}. */
    private Type type;

    /** {@code extension[pharmacy].value[x]} ({@code Reference}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Pharmacy extends ExtensionModel {
        private Reference value;
    }

    /** {@code extension[type].value[x]} ({@code CodeableConcept}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Type extends ExtensionModel {
        private CodeableConcept value;
    }
}
