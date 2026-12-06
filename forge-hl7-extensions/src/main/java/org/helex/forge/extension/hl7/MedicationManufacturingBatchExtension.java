package org.helex.forge.extension.hl7;

import java.time.OffsetDateTime;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.datatype.Quantity;
import org.helex.forge.datatype.Reference;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * The date at which the drug substance or drug product was manufactured. The specific operation/step in the process used to determine the date is specified by the manufacturingDateClassification element.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/medication-manufacturingBatch}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/medication-manufacturingBatch")
public class MedicationManufacturingBatchExtension extends ExtensionModel {

    /** {@code extension[manufacturingDate]} (0..1) — value[x] = {@code dateTime}. */
    private ManufacturingDate manufacturingDate;
    /** {@code extension[manufacturingDateClassification]} (0..1) — value[x] = {@code CodeableConcept}. */
    private ManufacturingDateClassification manufacturingDateClassification;
    /** {@code extension[assignedManufacturer]} (0..1) — value[x] = {@code Reference}. */
    private AssignedManufacturer assignedManufacturer;
    /** {@code extension[expirationDateClassification]} (0..1) — value[x] = {@code CodeableConcept}. */
    private ExpirationDateClassification expirationDateClassification;
    /** {@code extension[batchUtilization]} (0..1) — value[x] = {@code CodeableConcept}. */
    private BatchUtilization batchUtilization;
    /** {@code extension[batchQuantity]} (0..1) — value[x] = {@code Quantity}. */
    private BatchQuantity batchQuantity;
    /** {@code extension[additionalInformation]} (0..1) — value[x] = {@code string}. */
    private AdditionalInformation additionalInformation;

    /** {@code extension[manufacturingDate].value[x]} ({@code dateTime}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class ManufacturingDate extends ExtensionModel {
        private OffsetDateTime value;
    }

    /** {@code extension[manufacturingDateClassification].value[x]} ({@code CodeableConcept}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class ManufacturingDateClassification extends ExtensionModel {
        private CodeableConcept value;
    }

    /** {@code extension[assignedManufacturer].value[x]} ({@code Reference}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class AssignedManufacturer extends ExtensionModel {
        private Reference value;
    }

    /** {@code extension[expirationDateClassification].value[x]} ({@code CodeableConcept}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class ExpirationDateClassification extends ExtensionModel {
        private CodeableConcept value;
    }

    /** {@code extension[batchUtilization].value[x]} ({@code CodeableConcept}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class BatchUtilization extends ExtensionModel {
        private CodeableConcept value;
    }

    /** {@code extension[batchQuantity].value[x]} ({@code Quantity}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class BatchQuantity extends ExtensionModel {
        private Quantity value;
    }

    /** {@code extension[additionalInformation].value[x]} ({@code string}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class AdditionalInformation extends ExtensionModel {
        private String value;
    }
}
