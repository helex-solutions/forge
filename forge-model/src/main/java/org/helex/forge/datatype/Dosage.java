package org.helex.forge.datatype;

import java.util.ArrayList;
import java.util.List;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.util.Lists;
import org.helex.forge.validation.TerminologyClient;
import org.helex.forge.validation.TypeForged;
import org.helex.forge.validation.Validatable;
import org.helex.forge.validation.ValidationError;

/**
 * FHIR Dosage — how medication is/was taken or should be taken.
 *
 * <p>Placed under {@code org.helex.forge.datatype} to match FHIR's classification.
 *
 * <p>See https://hl7.org/fhir/dosage.html.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Dosage")
public class Dosage extends BackboneElement {

    private Integer sequence;
    private String text;
    private List<CodeableConcept> additionalInstruction;
    private String patientInstruction;
    private Timing timing;
    private Boolean asNeeded;
    /** R5 allows several; it was one {@code CodeableConcept} here until the read-and-write corpus showed it. */
    private List<CodeableConcept> asNeededFor;

    private CodeableConcept site;
    private CodeableConcept route;
    private CodeableConcept method;
    private List<DoseAndRate> doseAndRate;
    private List<Ratio> maxDosePerPeriod;
    private Quantity maxDosePerAdministration;
    private Quantity maxDosePerLifetime;

    public Dosage addDoseAndRate(DoseAndRate dar) {
        this.doseAndRate = Lists.add(this.doseAndRate, dar);
        return this;
    }

    /**
     * Dosage.doseAndRate — combines a {@code dose[x]} choice with a {@code rate[x]} choice.
     * Either can be present; callers should set at most one of {@code doseRange} /
     * {@code doseQuantity} and at most one of {@code rateRatio} / {@code rateRange} /
     * {@code rateQuantity}.
     */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class DoseAndRate extends Element implements Validatable {

        private CodeableConcept type;
        private Range doseRange;
        private Quantity doseQuantity;
        private Ratio rateRatio;
        private Range rateRange;
        private Quantity rateQuantity;

        @Override
        public List<ValidationError> validate(TerminologyClient tc) {
            List<ValidationError> errors = new ArrayList<>();
            int doseCount = (doseRange != null ? 1 : 0) + (doseQuantity != null ? 1 : 0);
            int rateCount = (rateRatio != null ? 1 : 0) + (rateRange != null ? 1 : 0) + (rateQuantity != null ? 1 : 0);
            if (doseCount > 1) {
                errors.add(new ValidationError(
                        "dose", "dose-1", "DoseAndRate may carry at most one of doseRange or doseQuantity"));
            }
            if (rateCount > 1) {
                errors.add(new ValidationError(
                        "rate", "dose-2", "DoseAndRate may carry at most one of rateRatio, rateRange, rateQuantity"));
            }
            return errors;
        }
    }

    /**
     * The R4 shape of Dosage. Not a {@code Dosage}: R4 has {@code asNeeded[x]} (a boolean or a
     * {@code CodeableConcept}) where R5 has {@code asNeeded} and {@code asNeededFor}, and one {@code
     * maxDosePerPeriod} where R5 has a list. The R4 release classes of the resources hold this;
     * {@code ForgeMapper.readResource(json, FhirVersion.R4)} reads into it.
     */
    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Dosage", fhirVersion = "4.0.1")
    public static class R4 extends BackboneElement {

        private Integer sequence;
        private String text;
        private List<CodeableConcept> additionalInstruction;
        private String patientInstruction;
        private Timing timing;
        private Boolean asNeededBoolean;
        private CodeableConcept asNeededCodeableConcept;
        private CodeableConcept site;
        private CodeableConcept route;
        private CodeableConcept method;
        /** The same shape in both releases. */
        private List<DoseAndRate> doseAndRate;

        private Ratio maxDosePerPeriod;
        private Quantity maxDosePerAdministration;
        private Quantity maxDosePerLifetime;
    }

    /**
     * The R6 shape of Dosage (6.0.0-snapshot1). Not a {@code Dosage}: R6's {@code site} is a {@code
     * CodeableReference} where R5's is a {@code CodeableConcept}. R6 also starts with {@code
     * condition}, has no {@code sequence}, takes a {@code dose[x]} and {@code rate[x]} as an {@code
     * Expression} too, and holds the dose limits in {@code safety} ({@link DosageSafety}) where R5
     * has {@code maxDosePer…}. The R6 release classes of the resources hold this; {@code
     * ForgeMapper.readResource(json, FhirVersion.R6)} reads into it.
     */
    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Dosage", fhirVersion = "6.0.0-snapshot1")
    public static class R6 extends BackboneElement {

        /** Whether the dosage applies: a condition on a value. */
        private List<DosageCondition> condition;

        private String text;
        private List<CodeableConcept> additionalInstruction;
        private String patientInstruction;
        private Timing timing;
        private Boolean asNeeded;
        private List<CodeableConcept> asNeededFor;
        private CodeableReference site;
        private CodeableConcept route;
        private CodeableConcept method;
        private List<DoseAndRate> doseAndRate;

        /** The dose limits, and what to do if they are exceeded. */
        private DosageSafety safety;

        public R6 addDoseAndRate(DoseAndRate dar) {
            this.doseAndRate = Lists.add(this.doseAndRate, dar);
            return this;
        }

        /** R6's {@code doseAndRate}: as R5's, and a dose or a rate may be an {@code Expression} too. */
        @Getter
        @Setter
        @Accessors(chain = true)
        public static class DoseAndRate extends Element {

            private CodeableConcept type;
            private Range doseRange;
            private Quantity doseQuantity;
            private Expression doseExpression;
            private Ratio rateRatio;
            private Range rateRange;
            private Quantity rateQuantity;
            private Expression rateExpression;
        }
    }
}
