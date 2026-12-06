# SlotType (HelexEMR resource)

`org.helex.forge.resource.SlotType` — a HelexEMR-original FHIR **resource** describing a bookable
slot-type catalogue entry (CAL.10). It is the **first custom (non-HL7) resource** in Forge; the
second is [`Space`](space.md), and every other registered resource is a standard R4/R5/R6 type.

`@TypeForged(url = "https://helex.org/fhir/StructureDefinition/SlotType")`, extends `DomainResource`.
Registered **URL-only** in `ForgeCoreBootstrap.registerResources()` (like `LocalizedName`), and listed
in `ForgeGenerator.HAND_WRITTEN_TYPES`.

## Why it exists

Base FHIR has no slot-type resource — slot-type semantics live only as loose `CodeableConcept`s on
`Slot`/`Appointment`. HelexEMR needs a first-class, **referenceable** catalogue: `Appointment.slotType`
is stored as a `Reference` (`{"reference":"SlotType/123","type":"SlotType"}`), so `SlotType/{id}` must
resolve as a real resource. A `Basic` carrier was rejected — it cannot cleanly serve `GET /Basic/{id}`
and `Basic` is already owned by another module. Modelling `SlotType` as its own resource keeps those
references honest.

## Scope & boundaries

- **HelexEMR-internal.** The `helex.org` namespace and non-standard `resourceType` mean this is **not**
  consumable by external FHIR systems / validators / TX. It exists for internal resolution only.
- **The CAL `cal.slot_type` entity is authoritative.** This resource is that entity's FHIR projection
  (see `cal-backend` `SlotTypeFhirMapper` / `SlotTypeFhirController`, served at `/fhir/SlotType`). The
  Forge class is the typed model shared by both sides; it carries no persistence or validation logic.
- **No FHIR version bucket.** Registered via `ForgeUrls.register(...)` only — it belongs to no
  R4/R5/R6 shape, exactly like `LocalizedName`.

## Registration checklist (why each step)

1. `resource/SlotType.java` — `extends DomainResource`, `@TypeForged(helex.org url)`, Lombok POJO.
2. `ForgeCoreBootstrap.registerResources()` — `ForgeUrls.register(url, SlotType.class)` so URL ↔ class
   lookup resolves.
3. `ForgeGenerator.HAND_WRITTEN_TYPES += "SlotType"` — the generator must never emit/overwrite it, and
   `HandWrittenTypeDriftTest` asserts every `ForgeUrls` registration is in this set.
4. Round-trip test in `DatatypeRoundTripTest`.

## Wire format

Forge POJOs carry no `resourceType` field. `ForgeMapper.toJson` writes a top-level `SlotType`
without one (the JSONB form); `ForgeMapper.writeResource` / `readResource` write and read it as
`"resourceType": "SlotType"` (the wire form), like any concrete class in `org.helex.forge.resource`.
A serving layer that writes with `toJson` adds it itself (the HelexEMR one does it with
`commons-fhir` `ResourceProjector.asResource("SlotType", pojo)`, which also stringifies `id`). Fields mirror the `cal.slot_type` catalogue (code, purpose, name, validFrom/To,
serviceCategory, encounterClass, appointmentType, payerGroups, durations, ABAC visibility lists,
notification-template references, ordering); `sys_*` columns become the FHIR `meta` envelope.
