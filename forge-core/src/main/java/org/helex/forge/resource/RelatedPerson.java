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
import org.helex.forge.datatype.HumanName;
import org.helex.forge.datatype.Identifier;
import org.helex.forge.datatype.Period;
import org.helex.forge.datatype.Reference;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

/**
 * FHIR RelatedPerson — a person involved in a patient's care who is not the patient: a parent, a
 * spouse, a guardian.
 *
 * <p>See https://hl7.org/fhir/relatedperson.html.
 *
 * <p>Hand-written so that {@code birthDate} keeps the precision it came with and {@code
 * communication} is typed rather than the generator's untyped {@code List<BackboneElement>}, which
 * drops its content.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/RelatedPerson")
public abstract class RelatedPerson extends DomainResource {

    private List<Identifier> identifier;

    private Boolean active;

    /** The patient this person is related to. */
    private Reference patient;

    private List<CodeableConcept> relationship;

    private List<HumanName> name;

    private List<ContactPoint> telecom;

    /** male | female | other | unknown. */
    private String gender;

    /** A year, a year and month, or a full date — see {@link FhirDate}. */
    private FhirDate birthDate;

    private List<Address> address;

    private List<Attachment> photo;

    /** The period during which the relationship is or was valid. */
    private Period period;

    private List<Communication> communication;

    /** A language the related person can be addressed in about the patient's health. */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Communication extends BackboneElement {

        private CodeableConcept language;

        private Boolean preferred;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/RelatedPerson", fhirVersion = "4.0.1")
    @ElementOrder({
        "identifier",
        "active",
        "patient",
        "relationship",
        "name",
        "telecom",
        "gender",
        "birthDate",
        "address",
        "photo",
        "period",
        "communication"
    })
    public static class R4 extends RelatedPerson {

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
        public R4 setPatient(Reference patient) {
            super.setPatient(patient);
            return this;
        }

        @Override
        public R4 setRelationship(List<CodeableConcept> relationship) {
            super.setRelationship(relationship);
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

        @Override
        public R4 setPeriod(Period period) {
            super.setPeriod(period);
            return this;
        }

        @Override
        public R4 setCommunication(List<Communication> communication) {
            super.setCommunication(communication);
            return this;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/RelatedPerson", fhirVersion = "5.0.0")
    @ElementOrder({
        "identifier",
        "active",
        "patient",
        "relationship",
        "name",
        "telecom",
        "gender",
        "birthDate",
        "address",
        "photo",
        "period",
        "communication"
    })
    public static class R5 extends RelatedPerson {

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
        public R5 setPatient(Reference patient) {
            super.setPatient(patient);
            return this;
        }

        @Override
        public R5 setRelationship(List<CodeableConcept> relationship) {
            super.setRelationship(relationship);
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

        @Override
        public R5 setPeriod(Period period) {
            super.setPeriod(period);
            return this;
        }

        @Override
        public R5 setCommunication(List<Communication> communication) {
            super.setCommunication(communication);
            return this;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/RelatedPerson", fhirVersion = "6.0.0-snapshot1")
    @ElementOrder({
        "identifier",
        "active",
        "patient",
        "relationship",
        "role",
        "name",
        "telecom",
        "gender",
        "birthDate",
        "address",
        "photo",
        "period",
        "communication"
    })
    public static class R6 extends RelatedPerson {
        private List<CodeableConcept> role;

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
        public R6 setPatient(Reference patient) {
            super.setPatient(patient);
            return this;
        }

        @Override
        public R6 setRelationship(List<CodeableConcept> relationship) {
            super.setRelationship(relationship);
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

        @Override
        public R6 setPeriod(Period period) {
            super.setPeriod(period);
            return this;
        }

        @Override
        public R6 setCommunication(List<Communication> communication) {
            super.setCommunication(communication);
            return this;
        }
    }
}
