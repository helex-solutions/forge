package org.helex.forge.resource;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.BackboneElement;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.datatype.Coding;
import org.helex.forge.datatype.ContactDetail;
import org.helex.forge.datatype.Duration;
import org.helex.forge.datatype.Expression;
import org.helex.forge.datatype.Identifier;
import org.helex.forge.datatype.Period;
import org.helex.forge.datatype.Quantity;
import org.helex.forge.datatype.Range;
import org.helex.forge.datatype.Reference;
import org.helex.forge.datatype.RelativeTime;
import org.helex.forge.datatype.UsageContext;
import org.helex.forge.util.Lists;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TerminologyClient;
import org.helex.forge.validation.TypeForged;
import org.helex.forge.validation.Validatable;
import org.helex.forge.validation.ValidationError;

/**
 * FHIR Group — a set of entities (people, animals, devices, …) that is either {@code enumerated}
 * through {@link Member}s or {@code definitional} through {@link Characteristic}s. Evidence-based
 * guidance uses definitional groups as the intended population of an {@code Evidence} variable.
 *
 * <p>Hand-written in FHIR <b>R5</b> shape, one class, no R4 variant: {@code membership} replaces
 * the R4 {@code actual} boolean, {@code description} is new, {@code characteristic.value[x]} is
 * one field per slot. R4 wire output is an edge conversion in the consumer, not a second model.
 *
 * <p>R5 dropped the R4 {@code grp-1} invariant (members only on an actual group) together with
 * {@code actual}; the resource has no invariants of its own. Validation ({@link Validatable}) is
 * the {@code characteristic.value[x]} choice.
 *
 * <p>See https://hl7.org/fhir/R5/group.html.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Group")
public abstract class Group extends DomainResource {

    private List<Identifier> identifier;

    /** person | animal | practitioner | device | careteam | healthcareservice | location | organization | relatedperson | specimen (1..1). */
    private String type;

    private CodeableConcept code;

    private String name;

    /** Number of members ({@code unsignedInt}). */
    private Integer quantity;

    /** An {@code Organization}, {@code RelatedPerson}, {@code Practitioner} or {@code PractitionerRole}. */
    private Reference managingEntity;

    public abstract List<? extends Characteristic> getCharacteristic();

    public abstract List<? extends Member> getMember();

    /**
     * {@code Group.characteristic} — one trait that (with {@code exclude = false}) all members
     * share or (with {@code exclude = true}) no member has; {@code value[x]} one field per slot.
     */
    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class Characteristic extends BackboneElement implements Validatable {
        /** 1..1. */
        private CodeableConcept code;

        private CodeableConcept valueCodeableConcept;

        private Boolean valueBoolean;

        private Quantity valueQuantity;

        private Range valueRange;

        private Reference valueReference;

        /** 1..1. */
        private Boolean exclude;

        private Period period;

        @Override
        public List<ValidationError> validate(TerminologyClient tc) {
            List<ValidationError> errors = new ArrayList<>();
            int values = 0;
            if (valueCodeableConcept != null) {
                values++;
            }
            if (valueBoolean != null) {
                values++;
            }
            if (valueQuantity != null) {
                values++;
            }
            if (valueRange != null) {
                values++;
            }
            if (valueReference != null) {
                values++;
            }
            if (values != 1) {
                errors.add(new ValidationError(
                        "value",
                        "value-choice",
                        "Group.characteristic must carry exactly one of valueCodeableConcept, valueBoolean,"
                                + " valueQuantity, valueRange or valueReference"));
            }
            return errors;
        }
    }

    /** {@code Group.member} — one enumerated member and the period of its membership. */
    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class Member extends BackboneElement {
        /** 1..1. */
        private Reference entity;

        private Period period;

        private Boolean inactive;
    }

    public Group addIdentifier(Identifier i) {
        this.identifier = Lists.add(this.identifier, i);
        return this;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Group", fhirVersion = "4.0.1")
    @ElementOrder({
        "identifier",
        "active",
        "type",
        "actual",
        "code",
        "name",
        "quantity",
        "managingEntity",
        "characteristic",
        "member"
    })
    public static class R4 extends Group {
        private Boolean active;

        private Boolean actual;

        private List<Characteristic> characteristic;

        private List<Member> member;

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({
            "code",
            "valueCodeableConcept",
            "valueBoolean",
            "valueQuantity",
            "valueRange",
            "valueReference",
            "exclude",
            "period"
        })
        public static class Characteristic extends Group.Characteristic {

            @Override
            public Characteristic setCode(CodeableConcept code) {
                super.setCode(code);
                return this;
            }

            @Override
            public Characteristic setValueCodeableConcept(CodeableConcept valueCodeableConcept) {
                super.setValueCodeableConcept(valueCodeableConcept);
                return this;
            }

            @Override
            public Characteristic setValueBoolean(Boolean valueBoolean) {
                super.setValueBoolean(valueBoolean);
                return this;
            }

            @Override
            public Characteristic setValueQuantity(Quantity valueQuantity) {
                super.setValueQuantity(valueQuantity);
                return this;
            }

            @Override
            public Characteristic setValueRange(Range valueRange) {
                super.setValueRange(valueRange);
                return this;
            }

            @Override
            public Characteristic setValueReference(Reference valueReference) {
                super.setValueReference(valueReference);
                return this;
            }

            @Override
            public Characteristic setExclude(Boolean exclude) {
                super.setExclude(exclude);
                return this;
            }

            @Override
            public Characteristic setPeriod(Period period) {
                super.setPeriod(period);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"entity", "period", "inactive"})
        public static class Member extends Group.Member {

            @Override
            public Member setEntity(Reference entity) {
                super.setEntity(entity);
                return this;
            }

            @Override
            public Member setPeriod(Period period) {
                super.setPeriod(period);
                return this;
            }

            @Override
            public Member setInactive(Boolean inactive) {
                super.setInactive(inactive);
                return this;
            }
        }

        @Override
        public R4 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
            return this;
        }

        @Override
        public R4 setType(String type) {
            super.setType(type);
            return this;
        }

        @Override
        public R4 setCode(CodeableConcept code) {
            super.setCode(code);
            return this;
        }

        @Override
        public R4 setName(String name) {
            super.setName(name);
            return this;
        }

        @Override
        public R4 setQuantity(Integer quantity) {
            super.setQuantity(quantity);
            return this;
        }

        @Override
        public R4 setManagingEntity(Reference managingEntity) {
            super.setManagingEntity(managingEntity);
            return this;
        }

        @Override // re-declared from the abstract class, returning this release's class
        public R4 addIdentifier(Identifier i) {
            super.addIdentifier(i);
            return this;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Group", fhirVersion = "5.0.0")
    @ElementOrder({
        "identifier",
        "active",
        "type",
        "membership",
        "code",
        "name",
        "description",
        "quantity",
        "managingEntity",
        "characteristic",
        "member"
    })
    public static class R5 extends Group {

        private Boolean active;

        /** definitional | enumerated (1..1). */
        private String membership;

        /** Markdown. */
        private String description;

        private List<Characteristic> characteristic;

        private List<Member> member;

        /**
         * {@code Group.characteristic} — one trait that (with {@code exclude = false}) all members
         * share or (with {@code exclude = true}) no member has; {@code value[x]} one field per slot.
         */
        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({
            "code",
            "valueCodeableConcept",
            "valueBoolean",
            "valueQuantity",
            "valueRange",
            "valueReference",
            "exclude",
            "period"
        })
        public static class Characteristic extends Group.Characteristic implements Validatable {

            @Override
            public Characteristic setCode(CodeableConcept code) {
                super.setCode(code);
                return this;
            }

            @Override
            public Characteristic setValueCodeableConcept(CodeableConcept valueCodeableConcept) {
                super.setValueCodeableConcept(valueCodeableConcept);
                return this;
            }

            @Override
            public Characteristic setValueBoolean(Boolean valueBoolean) {
                super.setValueBoolean(valueBoolean);
                return this;
            }

            @Override
            public Characteristic setValueQuantity(Quantity valueQuantity) {
                super.setValueQuantity(valueQuantity);
                return this;
            }

            @Override
            public Characteristic setValueRange(Range valueRange) {
                super.setValueRange(valueRange);
                return this;
            }

            @Override
            public Characteristic setValueReference(Reference valueReference) {
                super.setValueReference(valueReference);
                return this;
            }

            @Override
            public Characteristic setExclude(Boolean exclude) {
                super.setExclude(exclude);
                return this;
            }

            @Override
            public Characteristic setPeriod(Period period) {
                super.setPeriod(period);
                return this;
            }
        }

        /** {@code Group.member} — one enumerated member and the period of its membership. */
        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"entity", "period", "inactive"})
        public static class Member extends Group.Member {

            @Override
            public Member setEntity(Reference entity) {
                super.setEntity(entity);
                return this;
            }

            @Override
            public Member setPeriod(Period period) {
                super.setPeriod(period);
                return this;
            }

            @Override
            public Member setInactive(Boolean inactive) {
                super.setInactive(inactive);
                return this;
            }
        }

        @Override
        public R5 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
            return this;
        }

        @Override
        public R5 setType(String type) {
            super.setType(type);
            return this;
        }

        @Override
        public R5 setCode(CodeableConcept code) {
            super.setCode(code);
            return this;
        }

        @Override
        public R5 setName(String name) {
            super.setName(name);
            return this;
        }

        @Override
        public R5 setQuantity(Integer quantity) {
            super.setQuantity(quantity);
            return this;
        }

        @Override
        public R5 setManagingEntity(Reference managingEntity) {
            super.setManagingEntity(managingEntity);
            return this;
        }

        public R5 addCharacteristic(Characteristic c) {
            this.characteristic = Lists.add(this.characteristic, c);
            return this;
        }

        public R5 addMember(Member m) {
            this.member = Lists.add(this.member, m);
            return this;
        }

        @Override // re-declared from the abstract class, returning this release's class
        public R5 addIdentifier(Identifier i) {
            super.addIdentifier(i);
            return this;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Group", fhirVersion = "6.0.0-snapshot1")
    @ElementOrder({
        "url",
        "identifier",
        "version",
        "versionAlgorithmString",
        "versionAlgorithmCoding",
        "name",
        "title",
        "status",
        "experimental",
        "date",
        "publisher",
        "contact",
        "description",
        "useContext",
        "purpose",
        "copyright",
        "copyrightLabel",
        "type",
        "membership",
        "code",
        "quantity",
        "managingEntity",
        "combinationMethod",
        "combinationThreshold",
        "characteristic",
        "member"
    })
    public static class R6 extends Group {
        private String url;

        private String version;

        private String versionAlgorithmString;

        private Coding versionAlgorithmCoding;

        private String title;

        private String status;

        private Boolean experimental;

        private OffsetDateTime date;

        private String publisher;

        private List<ContactDetail> contact;

        private String description;

        private List<UsageContext> useContext;

        private String purpose;

        private String copyright;

        private String copyrightLabel;

        private String membership;

        private String combinationMethod;

        private Integer combinationThreshold;

        private List<Characteristic> characteristic;

        private List<Member> member;

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({
            "code",
            "valueCodeableConcept",
            "valueBoolean",
            "valueQuantity",
            "valueRange",
            "valueReference",
            "valueUri",
            "valueExpression",
            "exclude",
            "description",
            "method",
            "formula",
            "determiner",
            "offset",
            "instancesUnsignedInt",
            "instancesRange",
            "durationDuration",
            "durationRange",
            "period",
            "relativeTime"
        })
        public static class Characteristic extends Group.Characteristic {
            private String valueUri;

            private Expression valueExpression;

            private String description;

            private List<CodeableConcept> method;

            private Expression formula;

            private Reference determiner;

            private CodeableConcept offset;

            private Integer instancesUnsignedInt;

            private Range instancesRange;

            private Duration durationDuration;

            private Range durationRange;

            private List<RelativeTime> relativeTime;

            @Override
            public Characteristic setCode(CodeableConcept code) {
                super.setCode(code);
                return this;
            }

            @Override
            public Characteristic setValueCodeableConcept(CodeableConcept valueCodeableConcept) {
                super.setValueCodeableConcept(valueCodeableConcept);
                return this;
            }

            @Override
            public Characteristic setValueBoolean(Boolean valueBoolean) {
                super.setValueBoolean(valueBoolean);
                return this;
            }

            @Override
            public Characteristic setValueQuantity(Quantity valueQuantity) {
                super.setValueQuantity(valueQuantity);
                return this;
            }

            @Override
            public Characteristic setValueRange(Range valueRange) {
                super.setValueRange(valueRange);
                return this;
            }

            @Override
            public Characteristic setValueReference(Reference valueReference) {
                super.setValueReference(valueReference);
                return this;
            }

            @Override
            public Characteristic setExclude(Boolean exclude) {
                super.setExclude(exclude);
                return this;
            }

            @Override
            public Characteristic setPeriod(Period period) {
                super.setPeriod(period);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"entity", "involvement", "period", "inactive"})
        public static class Member extends Group.Member {
            private List<CodeableConcept> involvement;

            @Override
            public Member setEntity(Reference entity) {
                super.setEntity(entity);
                return this;
            }

            @Override
            public Member setPeriod(Period period) {
                super.setPeriod(period);
                return this;
            }

            @Override
            public Member setInactive(Boolean inactive) {
                super.setInactive(inactive);
                return this;
            }
        }

        @Override
        public R6 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
            return this;
        }

        @Override
        public R6 setType(String type) {
            super.setType(type);
            return this;
        }

        @Override
        public R6 setCode(CodeableConcept code) {
            super.setCode(code);
            return this;
        }

        @Override
        public R6 setName(String name) {
            super.setName(name);
            return this;
        }

        @Override
        public R6 setQuantity(Integer quantity) {
            super.setQuantity(quantity);
            return this;
        }

        @Override
        public R6 setManagingEntity(Reference managingEntity) {
            super.setManagingEntity(managingEntity);
            return this;
        }

        @Override // re-declared from the abstract class, returning this release's class
        public R6 addIdentifier(Identifier i) {
            super.addIdentifier(i);
            return this;
        }
    }
}
