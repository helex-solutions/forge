package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Additional bibliographic reference information about genetics, medications, clinical trials, etc. associated with knowledge-based information on genetics/genetic condition.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/DiagnosticReport-geneticsReferences}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/DiagnosticReport-geneticsReferences")
public class DiagnosticReportGeneticsReferencesExtension extends ExtensionModel {

    /** {@code extension[description]} (0..1) — value[x] = {@code string}. */
    private Description description;
    /** {@code extension[reference]} (0..*) — value[x] = {@code uri}. */
    private Reference reference;
    /** {@code extension[type]} (0..1) — value[x] = {@code CodeableConcept}. */
    private Type type;

    /** {@code extension[description].value[x]} ({@code string}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Description extends ExtensionModel {
        private String value;
    }

    /** {@code extension[reference].value[x]} ({@code uri}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Reference extends ExtensionModel {
        private String value;
    }

    /** {@code extension[type].value[x]} ({@code CodeableConcept}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Type extends ExtensionModel {
        private CodeableConcept value;
    }
}
