package org.helex.forge.resource;

import java.time.LocalDate;
import java.util.List;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.datatype.Coding;
import org.helex.forge.datatype.LocalizedName;
import org.helex.forge.datatype.Reference;
import org.helex.forge.validation.TypeForged;

/**
 * SlotType — a HelexEMR-original FHIR resource describing a bookable slot-type catalogue entry
 * (CAL.10). It has no HL7 FHIR equivalent: base FHIR carries slot-type semantics only as loose
 * {@code CodeableConcept}s on {@code Slot}/{@code Appointment}, whereas HelexEMR needs a
 * first-class, referenceable catalogue resource so that {@code Appointment.slotType}
 * ({@code {"reference":"SlotType/123","type":"SlotType"}}) resolves.
 *
 * <p>This is a HelexEMR-internal resource (canonical namespace {@code helex.org}); it is not a
 * standard FHIR resource type and is not intended for external interop. The authoritative model
 * is the CAL {@code cal.slot_type} entity — this resource is its FHIR projection.
 *
 * <p>Registered URL-only in {@link org.helex.forge.registry.ForgeCoreBootstrap} (like
 * {@code LocalizedName}): it belongs to no HL7 FHIR version bucket.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "https://helex.org/fhir/StructureDefinition/SlotType")
public class SlotType extends DomainResource {

    /** Tenant-unique catalogue code; immutable after first save (CAL.10 business rule). */
    private String code;

    /**
     * What this slot type is <em>for</em> (CAL.10 § Purpose). Closed {@code code} enum — one of
     * {@code patient-booking} (default), {@code consilium}, {@code paperwork}, {@code training},
     * {@code meeting}, {@code lunch}, {@code block-out}.
     */
    private String purpose;

    /** Multi-lingual display name. At least one locale entry is mandatory. */
    private LocalizedName name;

    /** Activity start (inclusive). */
    private LocalDate validFrom;

    /** Activity end (inclusive). {@code null} = open-ended. */
    private LocalDate validTo;

    /**
     * Visit category ("Vastuvõtu kategooria") — HSD {@code service-category} grouping axis. Single
     * value.
     */
    private CodeableConcept serviceCategory;

    /**
     * Encounter class(es) this slot type produces — HL7 {@code v3-ActCode} encounter-class subset,
     * projected to {@code Appointment.class}. Multi-valued.
     */
    private List<Coding> encounterClass;

    /** HSD {@code service-category} clinical contexts this slot type applies to. Multi-valued. */
    private List<Coding> applicableServiceCategories;

    /**
     * Appointment type(s) — HL7 {@code v2-0276} appointment-type codes. Multi-valued, optional.
     * Constrains the FLOW.42 booking form's appointment-type picker and drives NTF template
     * selection per CAL.10.
     */
    private List<Coding> appointmentType;

    /** Multi-valued payer-group eligibility — e.g. {@code [public-insurance, self-pay]}. */
    private List<Coding> payerGroups;

    /** {@code by-schedule} / {@code required} / {@code not-required}. */
    private String referralUsage;

    /** Multi-valued booking-channel restriction — empty = no restriction. */
    private List<Coding> bookableVia;

    /** Default slot length in minutes; 5..480 per CAL.10 § Constraints. */
    private Integer defaultDurationMin;

    /** Default patients per slot, ≥ 1. */
    private Integer defaultCapacity;

    /** Front-desk-facing notes shown on the booking form. */
    private LocalizedName registrarNotes;

    /** Patient-facing notes (portal / confirmation). */
    private LocalizedName patientNotes;

    /** ABAC: {@code null} = visible everywhere; non-null = limited to listed subunits. */
    private List<Reference> visibleForSubunits;

    /** ABAC: {@code null} = all practitioners; non-null = limited. */
    private List<Reference> visibleForPractitioners;

    /** ABAC: {@code null} = all locations; non-null = limited. */
    private List<Reference> visibleForLocations;

    /** When true, the slot type appears in the patient self-booking picker. */
    private Boolean visibleOnPatientPortal;

    /** When true, multi-actor bookings create {@code cal.participant_response} rows. */
    private Boolean requiresParticipantResponse;

    /** Hours before auto-cancel if participants don't respond. {@code null} = no deadline. */
    private Integer decisionLivenessHours;

    /** Override the tenant default reminder-email template. */
    private Reference reminderEmailTemplate;

    /** Override the tenant default cancellation-email template. */
    private Reference cancellationEmailTemplate;

    /** Override the tenant default reminder-SMS template. */
    private Reference reminderSmsTemplate;

    /** Sort hint for picker UIs; {@code null} = bottom. */
    private Integer ordering;
}
