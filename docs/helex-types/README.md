# Helex types

Forge's own datatypes and resources: types that base FHIR does not define,
published under `https://helex.org/fhir/StructureDefinition/`. They are
hand-written, registered in `ForgeCoreBootstrap` and listed in
`ForgeGenerator.HAND_WRITTEN_TYPES` like any other hand-written type, and are
serialised and validated the same way as the HL7 types.

| Type | Kind | Purpose |
|---|---|---|
| [`ReferenceRange`](reference-range.md) | datatype | Interpretive band of an observation result — a superset of `Observation.referenceRange` and `ObservationDefinition.qualifiedInterval`. |
| [`SlotType`](slot-type.md) | resource | Bookable slot-type catalogue entry, referenced from `Appointment`. |
| [`Space`](space.md) | resource | Terminology authoring workspace that groups CodeSystems, ValueSets and MapSets. |

`LocalizedName` is the other Helex datatype; it is described in
[`architecture.md` § 4.4](../architecture.md).
