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
import org.helex.forge.datatype.Quantity;
import org.helex.forge.datatype.Reference;
import org.helex.forge.datatype.Timing;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

@Getter
@Setter
@Accessors(chain = true)
@Generated("forge-gen")
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/DeviceMetric")
public abstract class DeviceMetric extends DomainResource {
    private List<Identifier> identifier;

    private CodeableConcept type;

    private CodeableConcept unit;

    private String operationalStatus;

    public abstract List<? extends Calibration> getCalibration();

    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class Calibration extends BackboneElement {
        private OffsetDateTime time;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/DeviceMetric", fhirVersion = "4.0.1")
    @ElementOrder({
        "identifier",
        "type",
        "unit",
        "source",
        "parent",
        "operationalStatus",
        "color",
        "category",
        "measurementPeriod",
        "calibration"
    })
    public static class R4 extends DeviceMetric {
        private Reference source;

        private Reference parent;

        private String color;

        private String category;

        private Timing measurementPeriod;

        private List<Calibration> calibration;

        @Override
        public R4 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
            return this;
        }

        @Override
        public R4 setType(CodeableConcept type) {
            super.setType(type);
            return this;
        }

        @Override
        public R4 setUnit(CodeableConcept unit) {
            super.setUnit(unit);
            return this;
        }

        @Override
        public R4 setOperationalStatus(String operationalStatus) {
            super.setOperationalStatus(operationalStatus);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"type", "state", "time"})
        public static class Calibration extends DeviceMetric.Calibration {
            private String type;

            private String state;

            @Override
            public Calibration setTime(OffsetDateTime time) {
                super.setTime(time);
                return this;
            }
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/DeviceMetric", fhirVersion = "5.0.0")
    @ElementOrder({
        "identifier",
        "type",
        "unit",
        "device",
        "operationalStatus",
        "color",
        "category",
        "measurementFrequency",
        "calibration"
    })
    public static class R5 extends DeviceMetric {
        private Reference device;

        private String color;

        private String category;

        private Quantity measurementFrequency;

        private List<Calibration> calibration;

        @Override
        public R5 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
            return this;
        }

        @Override
        public R5 setType(CodeableConcept type) {
            super.setType(type);
            return this;
        }

        @Override
        public R5 setUnit(CodeableConcept unit) {
            super.setUnit(unit);
            return this;
        }

        @Override
        public R5 setOperationalStatus(String operationalStatus) {
            super.setOperationalStatus(operationalStatus);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"type", "state", "time"})
        public static class Calibration extends DeviceMetric.Calibration {
            private String type;

            private String state;

            @Override
            public Calibration setTime(OffsetDateTime time) {
                super.setTime(time);
                return this;
            }
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/DeviceMetric", fhirVersion = "6.0.0-snapshot1")
    @ElementOrder({
        "identifier",
        "status",
        "operationalStatus",
        "category",
        "type",
        "device",
        "unit",
        "color",
        "measurementFrequency",
        "availability",
        "calibration"
    })
    public static class R6 extends DeviceMetric {
        private String status;

        private CodeableConcept category;

        private Reference device;

        private CodeableConcept color;

        private Quantity measurementFrequency;

        private CodeableConcept availability;

        private List<Calibration> calibration;

        @Override
        public R6 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
            return this;
        }

        @Override
        public R6 setType(CodeableConcept type) {
            super.setType(type);
            return this;
        }

        @Override
        public R6 setUnit(CodeableConcept unit) {
            super.setUnit(unit);
            return this;
        }

        @Override
        public R6 setOperationalStatus(String operationalStatus) {
            super.setOperationalStatus(operationalStatus);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"type", "state", "time"})
        public static class Calibration extends DeviceMetric.Calibration {
            private CodeableConcept type;

            private CodeableConcept state;

            @Override
            public Calibration setTime(OffsetDateTime time) {
                super.setTime(time);
                return this;
            }
        }
    }
}
