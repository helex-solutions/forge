package org.helex.forge.resource;

import java.time.OffsetDateTime;
import java.util.List;
import javax.annotation.processing.Generated;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.BackboneElement;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.datatype.Identifier;
import org.helex.forge.datatype.Reference;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

@Getter
@Setter
@Accessors(chain = true)
@Generated("forge-gen")
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/ImmunizationRecommendation")
public abstract class ImmunizationRecommendation extends DomainResource {
    private List<Identifier> identifier;

    private Reference patient;

    private OffsetDateTime date;

    private Reference authority;

    public abstract List<? extends Recommendation> getRecommendation();

    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class Recommendation extends BackboneElement {
        private List<CodeableConcept> vaccineCode;

        private List<CodeableConcept> contraindicatedVaccineCode;

        private CodeableConcept forecastStatus;

        private List<CodeableConcept> forecastReason;

        private List<DateCriterion> dateCriterion;

        private String description;

        private String series;

        private List<Reference> supportingImmunization;

        private List<Reference> supportingPatientInformation;

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class DateCriterion extends BackboneElement {
            private CodeableConcept code;

            private OffsetDateTime value;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/ImmunizationRecommendation", fhirVersion = "4.0.1")
    @ElementOrder({"identifier", "patient", "date", "authority", "recommendation"})
    public static class R4 extends ImmunizationRecommendation {
        private List<Recommendation> recommendation;

        @Override
        public R4 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
            return this;
        }

        @Override
        public R4 setPatient(Reference patient) {
            super.setPatient(patient);
            return this;
        }

        @Override
        public R4 setDate(OffsetDateTime date) {
            super.setDate(date);
            return this;
        }

        @Override
        public R4 setAuthority(Reference authority) {
            super.setAuthority(authority);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({
            "vaccineCode",
            "targetDisease",
            "contraindicatedVaccineCode",
            "forecastStatus",
            "forecastReason",
            "dateCriterion",
            "description",
            "series",
            "doseNumberPositiveInt",
            "doseNumberString",
            "seriesDosesPositiveInt",
            "seriesDosesString",
            "supportingImmunization",
            "supportingPatientInformation"
        })
        public static class Recommendation extends ImmunizationRecommendation.Recommendation {
            private CodeableConcept targetDisease;

            private Integer doseNumberPositiveInt;

            private String doseNumberString;

            private Integer seriesDosesPositiveInt;

            private String seriesDosesString;

            @Override
            public Recommendation setVaccineCode(List<CodeableConcept> vaccineCode) {
                super.setVaccineCode(vaccineCode);
                return this;
            }

            @Override
            public Recommendation setContraindicatedVaccineCode(List<CodeableConcept> contraindicatedVaccineCode) {
                super.setContraindicatedVaccineCode(contraindicatedVaccineCode);
                return this;
            }

            @Override
            public Recommendation setForecastStatus(CodeableConcept forecastStatus) {
                super.setForecastStatus(forecastStatus);
                return this;
            }

            @Override
            public Recommendation setForecastReason(List<CodeableConcept> forecastReason) {
                super.setForecastReason(forecastReason);
                return this;
            }

            @Override
            public Recommendation setDateCriterion(
                    List<ImmunizationRecommendation.Recommendation.DateCriterion> dateCriterion) {
                super.setDateCriterion(dateCriterion);
                return this;
            }

            @Override
            public Recommendation setDescription(String description) {
                super.setDescription(description);
                return this;
            }

            @Override
            public Recommendation setSeries(String series) {
                super.setSeries(series);
                return this;
            }

            @Override
            public Recommendation setSupportingImmunization(List<Reference> supportingImmunization) {
                super.setSupportingImmunization(supportingImmunization);
                return this;
            }

            @Override
            public Recommendation setSupportingPatientInformation(List<Reference> supportingPatientInformation) {
                super.setSupportingPatientInformation(supportingPatientInformation);
                return this;
            }
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/ImmunizationRecommendation", fhirVersion = "5.0.0")
    @ElementOrder({"identifier", "patient", "date", "authority", "recommendation"})
    public static class R5 extends ImmunizationRecommendation {
        private List<Recommendation> recommendation;

        @Override
        public R5 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
            return this;
        }

        @Override
        public R5 setPatient(Reference patient) {
            super.setPatient(patient);
            return this;
        }

        @Override
        public R5 setDate(OffsetDateTime date) {
            super.setDate(date);
            return this;
        }

        @Override
        public R5 setAuthority(Reference authority) {
            super.setAuthority(authority);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({
            "vaccineCode",
            "targetDisease",
            "contraindicatedVaccineCode",
            "forecastStatus",
            "forecastReason",
            "dateCriterion",
            "description",
            "series",
            "doseNumber",
            "seriesDoses",
            "supportingImmunization",
            "supportingPatientInformation"
        })
        public static class Recommendation extends ImmunizationRecommendation.Recommendation {
            private List<CodeableConcept> targetDisease;

            private String doseNumber;

            private String seriesDoses;

            @Override
            public Recommendation setVaccineCode(List<CodeableConcept> vaccineCode) {
                super.setVaccineCode(vaccineCode);
                return this;
            }

            @Override
            public Recommendation setContraindicatedVaccineCode(List<CodeableConcept> contraindicatedVaccineCode) {
                super.setContraindicatedVaccineCode(contraindicatedVaccineCode);
                return this;
            }

            @Override
            public Recommendation setForecastStatus(CodeableConcept forecastStatus) {
                super.setForecastStatus(forecastStatus);
                return this;
            }

            @Override
            public Recommendation setForecastReason(List<CodeableConcept> forecastReason) {
                super.setForecastReason(forecastReason);
                return this;
            }

            @Override
            public Recommendation setDateCriterion(
                    List<ImmunizationRecommendation.Recommendation.DateCriterion> dateCriterion) {
                super.setDateCriterion(dateCriterion);
                return this;
            }

            @Override
            public Recommendation setDescription(String description) {
                super.setDescription(description);
                return this;
            }

            @Override
            public Recommendation setSeries(String series) {
                super.setSeries(series);
                return this;
            }

            @Override
            public Recommendation setSupportingImmunization(List<Reference> supportingImmunization) {
                super.setSupportingImmunization(supportingImmunization);
                return this;
            }

            @Override
            public Recommendation setSupportingPatientInformation(List<Reference> supportingPatientInformation) {
                super.setSupportingPatientInformation(supportingPatientInformation);
                return this;
            }
        }
    }
}
