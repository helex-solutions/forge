# Space (Helex resource)

`org.helex.forge.resource.Space` — a Helex-original FHIR **resource** describing a terminology
authoring workspace: the unit that groups the CodeSystems, ValueSets and MapSets an editorial team
works on together, and that every wiki page in Owliki belongs to.

`@TypeForged(url = "https://helex.org/fhir/StructureDefinition/Space")`, extends `DomainResource`.
Registered **URL-only** in `ForgeCoreBootstrap.registerResources()` (like `LocalizedName` and
`SlotType`), and listed in `ForgeGenerator.HAND_WRITTEN_TYPES`.

It is the second custom (non-HL7) resource in Forge, after `SlotType`, and follows it exactly.

## Why it exists

Base FHIR has no notion of an authoring workspace, so there is nothing to project onto. The
terminology suite needs a first-class, **referenceable** one: Owliki stores a page's space as a
`Reference` (`{"reference":"Space/123","type":"Space"}`), so `Space/{id}` must resolve as a real
resource.

The immediate driver is the split of Owliki into a service of its own. While a wiki page carried a
`space_id` with a foreign key into `tedy.space`, Owliki's schema could not be created without
TEDY's — its own tests failed at `schema "tedy" does not exist` — and the two services could never
take separate databases. A `Reference` to a resource replaces that constraint with a soft link
TEDY resolves on request, which is what lets Owliki run standalone.

## Scope & boundaries

- **Helex-internal.** The `helex.org` namespace and non-standard `resourceType` mean this is **not**
  consumable by external FHIR systems or validators. It exists for internal resolution only.
- **The TEDY `tedy.space` entity is authoritative, and TEDY is its sole writer.** This resource is
  that entity's FHIR projection; the Forge class is the typed model both sides share and carries no
  persistence or validation logic. Consumers hold a `Reference`, never a foreign key.
- **A projection, not a mirror.** `tedy.space.integration` — git/DevOps sync credentials and
  directory overrides — is TEDY's own operational configuration and is deliberately absent: it has
  no place in a resource other services read.
- **No FHIR version bucket.** Registered via `ForgeUrls.register(...)` only — it belongs to no
  R4/R5/R6 shape, exactly like `LocalizedName` and `SlotType`.

## Registration checklist (why each step)

1. `resource/Space.java` — `extends DomainResource`, `@TypeForged(helex.org url)`, Lombok POJO.
2. `ForgeCoreBootstrap.registerResources()` — `ForgeUrls.register(url, Space.class)` so URL ↔ class
   lookup resolves.
3. `ForgeGenerator.HAND_WRITTEN_TYPES += "Space"` — the generator must never emit or overwrite it,
   and `HandWrittenTypeDriftTest` asserts every `ForgeUrls` registration is in this set.
4. Round-trip test in `DatatypeRoundTripTest`.

## Wire format

Forge POJOs carry no `resourceType` field. `ForgeMapper.toJson` writes a top-level `Space` without
one (the JSONB form, shown below); `ForgeMapper.writeResource` / `readResource` write and read it as
`"resourceType": "Space"` (the wire form). A serving layer that writes with `toJson` adds it itself. Fields mirror the `tedy.space` catalogue: `code`, `names`,
`description`, `active`, `shared`, `globalSearch` and `servers`. `sys_*` columns become the FHIR
`meta` envelope.

Note `servers` — the column was named `terminology_servers` before the schema recreation, so an
older TEDY checkout will not match this field name.

```json
{
  "id": "123",
  "code": "ee-cls",
  "names": { "et": "Eesti klassifikaatorid", "en": "Estonian classifications" },
  "active": true,
  "shared": false,
  "globalSearch": true,
  "servers": ["tx-primary"]
}
```
