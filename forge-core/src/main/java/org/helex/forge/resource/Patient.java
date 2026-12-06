package org.helex.forge.resource;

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
import org.helex.forge.datatype.FhirDateTime;
import org.helex.forge.datatype.HumanName;
import org.helex.forge.datatype.Identifier;
import org.helex.forge.datatype.Period;
import org.helex.forge.datatype.Reference;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

/**
 * FHIR Patient — demographics and other administrative information about an individual or
 * animal receiving care or other health-related services.
 *
 * <p>See https://hl7.org/fhir/patient.html.
 *
 * <p>This class holds what R4, R5 and R6 give a Patient alike, and is abstract: an object is of
 * one release, {@link R4}, {@link R5} or {@link R6}. {@link Contact} is shared in part (R6 adds
 * {@code role}, {@code additionalName} and {@code additionalAddress}): read it here through {@link
 * #getContact()}, set it on the release's class. {@link Communication} and {@link Link} are the
 * same in every release.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Patient")
public abstract class Patient extends DomainResource {

    private List<Identifier> identifier;

    /** Whether this patient's record is in active use. */
    private Boolean active;

    private List<HumanName> name;

    private List<ContactPoint> telecom;

    /** male | female | other | unknown. */
    private String gender;

    /** A year, a year and month, or a full date — see {@link FhirDate}. */
    private FhirDate birthDate;

    /** Indicates if the individual is deceased (boolean form of {@code deceased[x]}). */
    private Boolean deceasedBoolean;

    /** When the individual died, as precisely as it is known — see {@link FhirDateTime}. */
    private FhirDateTime deceasedDateTime;

    private List<Address> address;

    private CodeableConcept maritalStatus;

    /** {@code multipleBirth[x]} — whether the patient is one of a multiple birth. */
    private Boolean multipleBirthBoolean;

    private Integer multipleBirthInteger;

    private List<Attachment> photo;

    /** Languages the patient can be addressed in about their health. */
    private List<Communication> communication;

    /** General practitioner(s) for this patient. */
    private List<Reference> generalPractitioner;

    /** Organization managing this patient record. */
    private Reference managingOrganization;

    /** Other patient or related-person records that concern the same actual person. */
    private List<Link> link;

    /** A contact party — guardian, partner, friend — for the patient. */
    public abstract List<? extends Contact> getContact();

    /** {@code Patient.communication} — a language and whether it is the preferred one. */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Communication extends BackboneElement {

        private CodeableConcept language;

        private Boolean preferred;
    }

    /** {@code Patient.link} — another record of the same person, and how the two relate. */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Link extends BackboneElement {

        /** The other {@code Patient} or {@code RelatedPerson} record. */
        private Reference other;

        /** replaced-by | replaces | refer | seealso. */
        private String type;
    }

    /**
     * {@code Patient.contact} — a party to contact about the patient, and in what capacity.
     *
     * <p>R5 requires at least one of {@code name}, {@code telecom}, {@code address} or
     * {@code organization}: a contact nobody can be reached through says nothing.
     */
    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class Contact extends BackboneElement {

        /** The kind of relationship — guardian, emergency contact, next of kin. */
        private List<CodeableConcept> relationship;

        private HumanName name;

        private List<ContactPoint> telecom;

        private Address address;

        /** male | female | other | unknown. */
        private String gender;

        /** An organization standing in for a named person. */
        private Reference organization;

        /** The period during which this contact person or organization is valid. */
        private Period period;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Patient", fhirVersion = "4.0.1")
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
        "maritalStatus",
        "multipleBirthBoolean",
        "multipleBirthInteger",
        "photo",
        "contact",
        "communication",
        "generalPractitioner",
        "managingOrganization",
        "link"
    })
    public static class R4 extends Patient {
        private List<Contact> contact;

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"relationship", "name", "telecom", "address", "gender", "organization", "period"})
        public static class Contact extends Patient.Contact {

            @Override
            public Contact setRelationship(List<CodeableConcept> relationship) {
                super.setRelationship(relationship);
                return this;
            }

            @Override
            public Contact setName(HumanName name) {
                super.setName(name);
                return this;
            }

            @Override
            public Contact setTelecom(List<ContactPoint> telecom) {
                super.setTelecom(telecom);
                return this;
            }

            @Override
            public Contact setAddress(Address address) {
                super.setAddress(address);
                return this;
            }

            @Override
            public Contact setGender(String gender) {
                super.setGender(gender);
                return this;
            }

            @Override
            public Contact setOrganization(Reference organization) {
                super.setOrganization(organization);
                return this;
            }

            @Override
            public Contact setPeriod(Period period) {
                super.setPeriod(period);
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
        public R4 setDeceasedBoolean(Boolean deceasedBoolean) {
            super.setDeceasedBoolean(deceasedBoolean);
            return this;
        }

        @Override
        public R4 setDeceasedDateTime(FhirDateTime deceasedDateTime) {
            super.setDeceasedDateTime(deceasedDateTime);
            return this;
        }

        @Override
        public R4 setAddress(List<Address> address) {
            super.setAddress(address);
            return this;
        }

        @Override
        public R4 setMaritalStatus(CodeableConcept maritalStatus) {
            super.setMaritalStatus(maritalStatus);
            return this;
        }

        @Override
        public R4 setMultipleBirthBoolean(Boolean multipleBirthBoolean) {
            super.setMultipleBirthBoolean(multipleBirthBoolean);
            return this;
        }

        @Override
        public R4 setMultipleBirthInteger(Integer multipleBirthInteger) {
            super.setMultipleBirthInteger(multipleBirthInteger);
            return this;
        }

        @Override
        public R4 setPhoto(List<Attachment> photo) {
            super.setPhoto(photo);
            return this;
        }

        @Override
        public R4 setCommunication(List<Communication> communication) {
            super.setCommunication(communication);
            return this;
        }

        @Override
        public R4 setGeneralPractitioner(List<Reference> generalPractitioner) {
            super.setGeneralPractitioner(generalPractitioner);
            return this;
        }

        @Override
        public R4 setManagingOrganization(Reference managingOrganization) {
            super.setManagingOrganization(managingOrganization);
            return this;
        }

        @Override
        public R4 setLink(List<Link> link) {
            super.setLink(link);
            return this;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Patient", fhirVersion = "5.0.0")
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
        "maritalStatus",
        "multipleBirthBoolean",
        "multipleBirthInteger",
        "photo",
        "contact",
        "communication",
        "generalPractitioner",
        "managingOrganization",
        "link"
    })
    public static class R5 extends Patient {

        /** A contact party — guardian, partner, friend — for the patient. */
        private List<Contact> contact;

        /**
         * {@code Patient.contact} — a party to contact about the patient, and in what capacity.
         *
         * <p>R5 requires at least one of {@code name}, {@code telecom}, {@code address} or
         * {@code organization}: a contact nobody can be reached through says nothing.
         */
        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"relationship", "name", "telecom", "address", "gender", "organization", "period"})
        public static class Contact extends Patient.Contact {

            @Override
            public Contact setRelationship(List<CodeableConcept> relationship) {
                super.setRelationship(relationship);
                return this;
            }

            @Override
            public Contact setName(HumanName name) {
                super.setName(name);
                return this;
            }

            @Override
            public Contact setTelecom(List<ContactPoint> telecom) {
                super.setTelecom(telecom);
                return this;
            }

            @Override
            public Contact setAddress(Address address) {
                super.setAddress(address);
                return this;
            }

            @Override
            public Contact setGender(String gender) {
                super.setGender(gender);
                return this;
            }

            @Override
            public Contact setOrganization(Reference organization) {
                super.setOrganization(organization);
                return this;
            }

            @Override
            public Contact setPeriod(Period period) {
                super.setPeriod(period);
                return this;
            }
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
        public R5 setDeceasedBoolean(Boolean deceasedBoolean) {
            super.setDeceasedBoolean(deceasedBoolean);
            return this;
        }

        @Override
        public R5 setDeceasedDateTime(FhirDateTime deceasedDateTime) {
            super.setDeceasedDateTime(deceasedDateTime);
            return this;
        }

        @Override
        public R5 setAddress(List<Address> address) {
            super.setAddress(address);
            return this;
        }

        @Override
        public R5 setMaritalStatus(CodeableConcept maritalStatus) {
            super.setMaritalStatus(maritalStatus);
            return this;
        }

        @Override
        public R5 setMultipleBirthBoolean(Boolean multipleBirthBoolean) {
            super.setMultipleBirthBoolean(multipleBirthBoolean);
            return this;
        }

        @Override
        public R5 setMultipleBirthInteger(Integer multipleBirthInteger) {
            super.setMultipleBirthInteger(multipleBirthInteger);
            return this;
        }

        @Override
        public R5 setPhoto(List<Attachment> photo) {
            super.setPhoto(photo);
            return this;
        }

        @Override
        public R5 setCommunication(List<Communication> communication) {
            super.setCommunication(communication);
            return this;
        }

        @Override
        public R5 setGeneralPractitioner(List<Reference> generalPractitioner) {
            super.setGeneralPractitioner(generalPractitioner);
            return this;
        }

        @Override
        public R5 setManagingOrganization(Reference managingOrganization) {
            super.setManagingOrganization(managingOrganization);
            return this;
        }

        @Override
        public R5 setLink(List<Link> link) {
            super.setLink(link);
            return this;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Patient", fhirVersion = "6.0.0-snapshot1")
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
        "maritalStatus",
        "multipleBirthBoolean",
        "multipleBirthInteger",
        "photo",
        "contact",
        "communication",
        "generalPractitioner",
        "managingOrganization",
        "link"
    })
    public static class R6 extends Patient {
        private List<Contact> contact;

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({
            "relationship",
            "role",
            "name",
            "additionalName",
            "telecom",
            "address",
            "additionalAddress",
            "gender",
            "organization",
            "period"
        })
        public static class Contact extends Patient.Contact {
            private List<CodeableConcept> role;

            private List<HumanName> additionalName;

            private List<Address> additionalAddress;

            @Override
            public Contact setRelationship(List<CodeableConcept> relationship) {
                super.setRelationship(relationship);
                return this;
            }

            @Override
            public Contact setName(HumanName name) {
                super.setName(name);
                return this;
            }

            @Override
            public Contact setTelecom(List<ContactPoint> telecom) {
                super.setTelecom(telecom);
                return this;
            }

            @Override
            public Contact setAddress(Address address) {
                super.setAddress(address);
                return this;
            }

            @Override
            public Contact setGender(String gender) {
                super.setGender(gender);
                return this;
            }

            @Override
            public Contact setOrganization(Reference organization) {
                super.setOrganization(organization);
                return this;
            }

            @Override
            public Contact setPeriod(Period period) {
                super.setPeriod(period);
                return this;
            }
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
        public R6 setDeceasedBoolean(Boolean deceasedBoolean) {
            super.setDeceasedBoolean(deceasedBoolean);
            return this;
        }

        @Override
        public R6 setDeceasedDateTime(FhirDateTime deceasedDateTime) {
            super.setDeceasedDateTime(deceasedDateTime);
            return this;
        }

        @Override
        public R6 setAddress(List<Address> address) {
            super.setAddress(address);
            return this;
        }

        @Override
        public R6 setMaritalStatus(CodeableConcept maritalStatus) {
            super.setMaritalStatus(maritalStatus);
            return this;
        }

        @Override
        public R6 setMultipleBirthBoolean(Boolean multipleBirthBoolean) {
            super.setMultipleBirthBoolean(multipleBirthBoolean);
            return this;
        }

        @Override
        public R6 setMultipleBirthInteger(Integer multipleBirthInteger) {
            super.setMultipleBirthInteger(multipleBirthInteger);
            return this;
        }

        @Override
        public R6 setPhoto(List<Attachment> photo) {
            super.setPhoto(photo);
            return this;
        }

        @Override
        public R6 setCommunication(List<Communication> communication) {
            super.setCommunication(communication);
            return this;
        }

        @Override
        public R6 setGeneralPractitioner(List<Reference> generalPractitioner) {
            super.setGeneralPractitioner(generalPractitioner);
            return this;
        }

        @Override
        public R6 setManagingOrganization(Reference managingOrganization) {
            super.setManagingOrganization(managingOrganization);
            return this;
        }

        @Override
        public R6 setLink(List<Link> link) {
            super.setLink(link);
            return this;
        }
    }
}
