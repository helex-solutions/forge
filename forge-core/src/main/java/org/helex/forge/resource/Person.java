package org.helex.forge.resource;

import java.time.OffsetDateTime;
import java.util.List;
import javax.annotation.processing.Generated;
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
import org.helex.forge.datatype.Reference;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

@Getter
@Setter
@Accessors(chain = true)
@Generated("forge-gen")
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Person")
public abstract class Person extends DomainResource {
    private List<Identifier> identifier;

    private Boolean active;

    private List<HumanName> name;

    private List<ContactPoint> telecom;

    private String gender;

    private FhirDate birthDate;

    private List<Address> address;

    private Reference managingOrganization;

    private List<Link> link;

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Link extends BackboneElement {
        private Reference target;

        private String assurance;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Person", fhirVersion = "4.0.1")
    @ElementOrder({
        "identifier",
        "name",
        "telecom",
        "gender",
        "birthDate",
        "address",
        "photo",
        "managingOrganization",
        "active",
        "link"
    })
    public static class R4 extends Person {
        private Attachment photo;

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
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Person", fhirVersion = "5.0.0")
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
        "photo",
        "communication",
        "managingOrganization",
        "link"
    })
    public static class R5 extends Person {
        private Boolean deceasedBoolean;

        private OffsetDateTime deceasedDateTime;

        private CodeableConcept maritalStatus;

        private List<Attachment> photo;

        private List<Communication> communication;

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
        public R5 setManagingOrganization(Reference managingOrganization) {
            super.setManagingOrganization(managingOrganization);
            return this;
        }

        @Override
        public R5 setLink(List<Link> link) {
            super.setLink(link);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Communication extends BackboneElement {
            private CodeableConcept language;

            private Boolean preferred;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Person", fhirVersion = "6.0.0-snapshot1")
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
        "photo",
        "communication",
        "managingOrganization",
        "link"
    })
    public static class R6 extends Person {
        private Boolean deceasedBoolean;

        private OffsetDateTime deceasedDateTime;

        private CodeableConcept maritalStatus;

        private List<Attachment> photo;

        private List<Communication> communication;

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
        public R6 setManagingOrganization(Reference managingOrganization) {
            super.setManagingOrganization(managingOrganization);
            return this;
        }

        @Override
        public R6 setLink(List<Link> link) {
            super.setLink(link);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Communication extends BackboneElement {
            private CodeableConcept language;

            private Boolean preferred;
        }
    }
}
