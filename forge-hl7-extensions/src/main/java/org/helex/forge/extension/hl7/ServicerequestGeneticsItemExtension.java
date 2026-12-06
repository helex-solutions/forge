package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.datatype.Reference;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * The specific diagnostic investigations that are requested as part of this request. Sometimes, there can only be one item per request, but in most contexts, more than one investigation can be requested.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/servicerequest-geneticsItem}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/servicerequest-geneticsItem")
public class ServicerequestGeneticsItemExtension extends ExtensionModel {

    /** {@code extension[code]} (1..1) — value[x] = {@code CodeableConcept}. */
    private Code code;
    /** {@code extension[geneticsObservation]} (0..1) — value[x] = {@code Reference}. */
    private GeneticsObservation geneticsObservation;
    /** {@code extension[specimen]} (0..1) — value[x] = {@code Reference}. */
    private Specimen specimen;
    /** {@code extension[status]} (0..1) — value[x] = {@code code}. */
    private Status status;

    /** {@code extension[code].value[x]} ({@code CodeableConcept}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Code extends ExtensionModel {
        private CodeableConcept value;
    }

    /** {@code extension[geneticsObservation].value[x]} ({@code Reference}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class GeneticsObservation extends ExtensionModel {
        private Reference value;
    }

    /** {@code extension[specimen].value[x]} ({@code Reference}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Specimen extends ExtensionModel {
        private Reference value;
    }

    /** {@code extension[status].value[x]} ({@code code}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Status extends ExtensionModel {
        private String value;
    }
}
