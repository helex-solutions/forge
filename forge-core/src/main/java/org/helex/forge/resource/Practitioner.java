package org.helex.forge.resource;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.time.OffsetDateTime;
import java.util.List;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Address;
import org.helex.forge.datatype.Attachment;
import org.helex.forge.datatype.BackboneElement;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.datatype.ContactPoint;
import org.helex.forge.datatype.FhirDate;
import org.helex.forge.datatype.HumanName;
import org.helex.forge.datatype.Identifier;
import org.helex.forge.datatype.Period;
import org.helex.forge.datatype.Reference;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

/**
 * FHIR Practitioner — a person who is directly or indirectly involved in the provisioning of
 * healthcare.
 *
 * <p>See https://hl7.org/fhir/practitioner.html.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Practitioner")
public abstract class Practitioner extends DomainResource {

    private List<Identifier> identifier;

    /** Whether this practitioner's record is in active use. */
    private Boolean active;

    private List<HumanName> name;

    private List<ContactPoint> telecom;

    /** male | female | other | unknown. */
    private String gender;

    private FhirDate birthDate;

    private List<Address> address;

    private List<Attachment> photo;

    /** Certification, licenses, or training pertaining to the provision of care. */
    public abstract List<? extends Qualification> getQualification();

    /**
     * Backbone element — practitioner qualification.
     *
     * <p>Represents a certification, license, or training that the practitioner holds.
     */
    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class Qualification extends BackboneElement {
        private List<Identifier> identifier;
        private CodeableConcept code;
        private Period period;
        private Reference issuer;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Practitioner", fhirVersion = "4.0.1")
    @ElementOrder({
        "identifier",
        "active",
        "name",
        "telecom",
        "address",
        "gender",
        "birthDate",
        "photo",
        "qualification",
        "communication"
    })
    public static class R4 extends Practitioner {
        private List<Qualification> qualification;

        private List<CodeableConcept> communication;

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"identifier", "code", "period", "issuer"})
        public static class Qualification extends Practitioner.Qualification {

            @Override
            public Qualification setIdentifier(List<Identifier> identifier) {
                super.setIdentifier(identifier);
                return this;
            }

            @Override
            public Qualification setCode(CodeableConcept code) {
                super.setCode(code);
                return this;
            }

            @Override
            public Qualification setPeriod(Period period) {
                super.setPeriod(period);
                return this;
            }

            @Override
            public Qualification setIssuer(Reference issuer) {
                super.setIssuer(issuer);
                return this;
            }
        }

        @Override
        public R4 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
            return this;
        }

        @Override
        public R4 setActive(Boolean active) {
            super.setActive(active);
            return this;
        }

        @Override
        public R4 setName(List<HumanName> name) {
            super.setName(name);
            return this;
        }

        @Override
        public R4 setTelecom(List<ContactPoint> telecom) {
            super.setTelecom(telecom);
            return this;
        }

        @Override
        public R4 setGender(String gender) {
            super.setGender(gender);
            return this;
        }

        @Override
        public R4 setBirthDate(FhirDate birthDate) {
            super.setBirthDate(birthDate);
            return this;
        }

        @Override
        public R4 setAddress(List<Address> address) {
            super.setAddress(address);
            return this;
        }

        @Override
        public R4 setPhoto(List<Attachment> photo) {
            super.setPhoto(photo);
            return this;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Practitioner", fhirVersion = "5.0.0")
    @ElementOrder({
        "identifier",
        "active",
        "name",
        "telecom",
        "gender",
        "birthDate",
        "deceasedBoolean",
        "deceasedDateTime",
        "address",
        "photo",
        "qualification",
        "communication"
    })
    public static class R5 extends Practitioner {

        /** Indicates if the practitioner is deceased or not — {@code deceased[x]} as a boolean. */
        private Boolean deceasedBoolean;

        /** Indicates if the practitioner is deceased or not — {@code deceased[x]} as a dateTime. */
        @JsonFormat(shape = JsonFormat.Shape.STRING)
        private OffsetDateTime deceasedDateTime;

        /** Certification, licenses, or training pertaining to the provision of care. */
        private List<Qualification> qualification;

        /** A language which may be used to communicate with the practitioner, and if it is preferred. */
        private List<Communication> communication;

        /**
         * Backbone element — practitioner qualification.
         *
         * <p>Represents a certification, license, or training that the practitioner holds.
         */
        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"identifier", "code", "period", "issuer"})
        public static class Qualification extends Practitioner.Qualification {

            @Override
            public Qualification setIdentifier(List<Identifier> identifier) {
                super.setIdentifier(identifier);
                return this;
            }

            @Override
            public Qualification setCode(CodeableConcept code) {
                super.setCode(code);
                return this;
            }

            @Override
            public Qualification setPeriod(Period period) {
                super.setPeriod(period);
                return this;
            }

            @Override
            public Qualification setIssuer(Reference issuer) {
                super.setIssuer(issuer);
                return this;
            }
        }

        /**
         * Backbone element — a language the practitioner can use in patient communication.
         *
         * <p>R5 made {@code Practitioner.communication} this backbone element; R4 declared it a plain
         * {@code CodeableConcept}.
         */
        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Communication extends BackboneElement {
            /** The language code used to communicate with the practitioner. Required by R5. */
            private CodeableConcept language;

            /** Language preference indicator. */
            private Boolean preferred;
        }

        @Override
        public R5 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
            return this;
        }

        @Override
        public R5 setActive(Boolean active) {
            super.setActive(active);
            return this;
        }

        @Override
        public R5 setName(List<HumanName> name) {
            super.setName(name);
            return this;
        }

        @Override
        public R5 setTelecom(List<ContactPoint> telecom) {
            super.setTelecom(telecom);
            return this;
        }

        @Override
        public R5 setGender(String gender) {
            super.setGender(gender);
            return this;
        }

        @Override
        public R5 setBirthDate(FhirDate birthDate) {
            super.setBirthDate(birthDate);
            return this;
        }

        @Override
        public R5 setAddress(List<Address> address) {
            super.setAddress(address);
            return this;
        }

        @Override
        public R5 setPhoto(List<Attachment> photo) {
            super.setPhoto(photo);
            return this;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Practitioner", fhirVersion = "6.0.0-snapshot1")
    @ElementOrder({
        "identifier",
        "active",
        "name",
        "telecom",
        "gender",
        "birthDate",
        "deceasedBoolean",
        "deceasedDateTime",
        "address",
        "photo",
        "qualification",
        "communication"
    })
    public static class R6 extends Practitioner {
        private Boolean deceasedBoolean;

        private OffsetDateTime deceasedDateTime;

        private List<Qualification> qualification;

        private List<Communication> communication;

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"identifier", "code", "status", "period", "issuer"})
        public static class Qualification extends Practitioner.Qualification {
            private CodeableConcept status;

            @Override
            public Qualification setIdentifier(List<Identifier> identifier) {
                super.setIdentifier(identifier);
                return this;
            }

            @Override
            public Qualification setCode(CodeableConcept code) {
                super.setCode(code);
                return this;
            }

            @Override
            public Qualification setPeriod(Period period) {
                super.setPeriod(period);
                return this;
            }

            @Override
            public Qualification setIssuer(Reference issuer) {
                super.setIssuer(issuer);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Communication extends BackboneElement {
            private CodeableConcept language;

            private Boolean preferred;
        }

        @Override
        public R6 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
            return this;
        }

        @Override
        public R6 setActive(Boolean active) {
            super.setActive(active);
            return this;
        }

        @Override
        public R6 setName(List<HumanName> name) {
            super.setName(name);
            return this;
        }

        @Override
        public R6 setTelecom(List<ContactPoint> telecom) {
            super.setTelecom(telecom);
            return this;
        }

        @Override
        public R6 setGender(String gender) {
            super.setGender(gender);
            return this;
        }

        @Override
        public R6 setBirthDate(FhirDate birthDate) {
            super.setBirthDate(birthDate);
            return this;
        }

        @Override
        public R6 setAddress(List<Address> address) {
            super.setAddress(address);
            return this;
        }

        @Override
        public R6 setPhoto(List<Attachment> photo) {
            super.setPhoto(photo);
            return this;
        }
    }
}
