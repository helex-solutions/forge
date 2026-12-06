package org.helex.forge.resource;

import java.util.List;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Address;
import org.helex.forge.datatype.BackboneElement;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.datatype.ContactPoint;
import org.helex.forge.datatype.ExtendedContactDetail;
import org.helex.forge.datatype.HumanName;
import org.helex.forge.datatype.Identifier;
import org.helex.forge.datatype.Period;
import org.helex.forge.datatype.Reference;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

/**
 * FHIR Organization — a formally or informally recognized grouping of people or organizations
 * formed for the purpose of achieving some form of collective action.
 *
 * <p>See https://hl7.org/fhir/organization.html.
 *
 * <p>{@code contact} is R5-shaped, like the rest of this class: an {@link ExtendedContactDetail},
 * not the {@code BackboneElement} R4 declared. A tenant reading R4 organizations maps its
 * {@code contact.purpose} / {@code .name} / {@code .telecom} / {@code .address} onto the same
 * fields, which is where R5 put them; the R4 shape has no field here and never did.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Organization")
public abstract class Organization extends DomainResource {

    private List<Identifier> identifier;

    /** Whether the organization's record is still in active use. */
    private Boolean active;

    /** Kind of organization. */
    private List<CodeableConcept> type;

    /** Name used for the organization. */
    private String name;

    /** A list of alternate names the organization is known as, or was known as in the past. */
    private List<String> alias;

    /** The organization of which this organization forms a part. */
    private Reference partOf;

    /** Technical endpoints providing access to services operated for the organization. */
    private List<Reference> endpoint;

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Organization", fhirVersion = "4.0.1")
    @ElementOrder({
        "identifier",
        "active",
        "type",
        "name",
        "alias",
        "telecom",
        "address",
        "partOf",
        "contact",
        "endpoint"
    })
    public static class R4 extends Organization {
        private List<ContactPoint> telecom;

        private List<Address> address;

        private List<Contact> contact;

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Contact extends BackboneElement {
            private CodeableConcept purpose;

            private HumanName name;

            private List<ContactPoint> telecom;

            private Address address;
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
        public R4 setType(List<CodeableConcept> type) {
            super.setType(type);
            return this;
        }

        @Override
        public R4 setName(String name) {
            super.setName(name);
            return this;
        }

        @Override
        public R4 setAlias(List<String> alias) {
            super.setAlias(alias);
            return this;
        }

        @Override
        public R4 setPartOf(Reference partOf) {
            super.setPartOf(partOf);
            return this;
        }

        @Override
        public R4 setEndpoint(List<Reference> endpoint) {
            super.setEndpoint(endpoint);
            return this;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Organization", fhirVersion = "5.0.0")
    @ElementOrder({
        "identifier",
        "active",
        "type",
        "name",
        "alias",
        "description",
        "contact",
        "partOf",
        "endpoint",
        "qualification"
    })
    public static class R5 extends Organization {

        /** Short description of the organization. */
        private String description;

        /** Official contact details for the organization — one entry per purpose. */
        private List<ExtendedContactDetail> contact;

        /** Qualifications, certifications, accreditations and licenses held by the organization. */
        private List<Qualification> qualification;

        /**
         * {@code Organization.qualification} — a certification, accreditation or license the
         * organization holds, who issued it and for how long.
         */
        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Qualification extends BackboneElement {

            /** An identifier for this qualification for the organization. */
            private List<Identifier> identifier;

            /** Coded representation of the qualification. Required by R5. */
            private CodeableConcept code;

            /** Period during which the qualification is valid. */
            private Period period;

            /** Organization that regulates and issues the qualification. */
            private Reference issuer;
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
        public R5 setType(List<CodeableConcept> type) {
            super.setType(type);
            return this;
        }

        @Override
        public R5 setName(String name) {
            super.setName(name);
            return this;
        }

        @Override
        public R5 setAlias(List<String> alias) {
            super.setAlias(alias);
            return this;
        }

        @Override
        public R5 setPartOf(Reference partOf) {
            super.setPartOf(partOf);
            return this;
        }

        @Override
        public R5 setEndpoint(List<Reference> endpoint) {
            super.setEndpoint(endpoint);
            return this;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Organization", fhirVersion = "6.0.0-snapshot1")
    @ElementOrder({
        "identifier",
        "active",
        "type",
        "name",
        "alias",
        "description",
        "contact",
        "partOf",
        "endpoint",
        "qualification"
    })
    public static class R6 extends Organization {
        private String description;

        private List<ExtendedContactDetail> contact;

        private List<Qualification> qualification;

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Qualification extends BackboneElement {
            private List<Identifier> identifier;

            private CodeableConcept code;

            private CodeableConcept status;

            private Period period;

            private Reference issuer;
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
        public R6 setType(List<CodeableConcept> type) {
            super.setType(type);
            return this;
        }

        @Override
        public R6 setName(String name) {
            super.setName(name);
            return this;
        }

        @Override
        public R6 setAlias(List<String> alias) {
            super.setAlias(alias);
            return this;
        }

        @Override
        public R6 setPartOf(Reference partOf) {
            super.setPartOf(partOf);
            return this;
        }

        @Override
        public R6 setEndpoint(List<Reference> endpoint) {
            super.setEndpoint(endpoint);
            return this;
        }
    }
}
