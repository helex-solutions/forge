# The corpus tables

What Forge does to HL7's own example resources, measured by the rule of
[`release-conversion.md`](../release-conversion.md) § 7. Each table is
written by a Gradle task and checked in; none is edited by hand, and a
change in one is read in a pull request like any other.

The tasks read the example packages from the FHIR package cache
(`~/.fhir/packages`, or `-Dforge.fhirPackages=<dir>`) and download nothing.
A package that is not there is an error that names it. They are not part of
`build` and do not run in CI.

| File | What | Rewritten by |
|---|---|---|
| `read-write-r5.tsv` | Every R5 example read by `ForgeMapper.readResource` and written by `writeResource`, compared with the file: per resource type, how many came back the same. | `./gradlew :forge-core:readWriteCorpus -Prelease=R5` |
| `read-write-r5-elements.tsv` | The same run by element: every path that did not come back as it was, over all types. | the same |
| `read-write-r4.tsv`, `read-write-r4-elements.tsv` | The same for the R4 examples, read by `readResource(json, FhirVersion.R4)` — for the types Forge has an R4 class for: every type R5 has too. | `./gradlew :forge-core:readWriteCorpus -Prelease=R4` |
| `read-write-r6.tsv`, `read-write-r6-elements.tsv` | The same for the R6 examples (`hl7.fhir.r6.examples#6.0.0-snapshot1`), read by `readResource(json, FhirVersion.R6)`. | `./gradlew :forge-core:readWriteCorpus -Prelease=R6` |
| `model-coverage-r5.tsv`, `model-coverage-r4.tsv`, `model-coverage-r6.tsv` | Not of examples: every element of a release that the Forge class of its type does not hold as the release defines it, from the shape tables. | `./gradlew :forge-core:modelCoverage -Prelease=R5` / `R4` / `R6` |
| `round-trip-json.tsv` | Every example of a type the converter takes — both releases have it, or HL7 places it in the other as `Basic` — converted to the other release and back by `ReleaseConverter.convert(String, …)`, JSON in, JSON out, and compared with the file; both directions. The columns of flint's `round-trip-corpus.tsv`, and three more. | `./gradlew :forge-core:roundTripCorpus` |
| `round-trip.tsv` | The same between Forge classes: read into the class of the release, `ReleaseConverter.convert(Resource, …)`, written. | the same |
| `round-trip-carried.tsv` | What the first conversion of each example carried as an extension, approximated or dropped, and which required elements it had nothing for, by element (JSON in, JSON out). | the same |
| `round-trip-absent.tsv` | The elements a release requires that the converted examples of the other release have nothing for. | the same |
| `round-trip-r6-json.tsv`, `round-trip-r6.tsv`, `round-trip-r6-carried.tsv`, `round-trip-r6-absent.tsv` | The same four between R5 and R6: every example of `hl7.fhir.r5.examples` and `hl7.fhir.r6.examples` of a type both releases have, to the other release and back. | the same |

One example, to look into a line of a table:
`./gradlew :forge-core:convertExample -Pfile=Encounter-example.json -Pfrom=R4 -Pto=R5`
prints the converted resource, the report, what of it is not of the target
release in shape, and what differs after the way back.

**Comparison.** Two JSON trees are the same when they hold the same elements
with the same values, whatever the order of an object's members
(`JsonDifference`, a port of flint-server's `ResourceJson.difference`). A
narrative laid out otherwise, base64 with other line breaks and `null`s at
the end of a list are not differences; `1.0` against `1.00` is one.

**Columns.** `examples`, then how many came back `exact`, `changed`, or
`failed` to be read at all; `verdict` is `pass` when every example is exact,
`fail` when every one failed, `loss` otherwise; `strict` is how many a
reader that refuses unknown elements stops at one of (below); then what
changed, most frequent first: `-` an element lost, `+` added, `~` another
value, `#` a list of another length, each with the number of examples. The
round-trip tables end with `not-other`, `carried` and `incomplete`,
explained with those tables.

## What the R5 table shows

`hl7.fhir.r5.examples#5.0.0`, 2 822 examples of 157 resource types: **every
one comes back the same**, and every type passes (the first three lines of
`read-write-r5.tsv`). This is the ceiling for a converter between Forge
classes: it carries across what the classes hold.

**How it got here.** The first run of this table, before any fix, gave
2 330 exact and 110 types passing. Keeping elements named like a Java
keyword (`Encounter.class`) made it 2 360 and 118; the R4 classes, the
elements defined by reference to another, `Extension`'s value types,
`Dosage.asNeededFor` and `ElementDefinition.orderMeaning` 2 679 and 132.
The last 143 examples came with the classes made whole
(`release-conversion.md` § 10.6): `model-coverage-r5.tsv` listed 517
elements of R5 in 30 types that the classes did not hold as R5 defines them
— the conformance and terminology resources' publication elements,
`AuditEvent`, `CapabilityStatement`, `TerminologyCapabilities`,
`ElementDefinition`'s choice elements, `Attachment`, `Location`,
`Practitioner` and more — and lists none now. Two changes were of the
mapping, not the classes: an `integer64` is written as R5 writes it, a JSON
string, in the wire form; and a `dateTime` in a list (`Timing.event`) keeps
the text it came as.

## What the R4 table shows

`hl7.fhir.r4.examples#4.0.1` has 5 306 examples of 140 types. Forge has an
R4 class for the 128 types R5 has too (two under another name:
`DeviceUseStatement`, `RequestGroup`) — 120 of them have examples, 5 281 in
all — and the table is of those; the 20 types R5 has not have no class.
**Every one of the 5 281 comes back the same.**

The R4 class of a resource is generated from R4's StructureDefinition and
is complete. What was lost before was in the datatypes, one class for both
releases in its R5 shape: `ElementDefinition`'s choice elements
(`fixedUri` alone was 406 of the 472 changed), `RelatedArtifact.url`,
`Dosage.asNeeded[x]` and `maxDosePerPeriod`, `SampledData.period`. The
first is one class holding both releases now; the other three have an R4
class of their own (`Dosage.R4`, …), which the R4 classes of the resources
hold. `model-coverage-r4.tsv` lists the 15 elements still not held as R4
defines them: a `Dosage`, `RelatedArtifact` or `SampledData` as the value
of an `Extension` or of an `ElementDefinition`, classes both releases share
— no example has one.

## What the R6 table shows

`hl7.fhir.r6.examples#6.0.0-snapshot1` has 2 321 examples of 119 types, every one of a type Forge has an
R6 class for (`Observation.R6`; `DeviceAlert.R6` for the one type only R6 has). **Every one of the
2 321 comes back the same**, and none loses an element without an error.

`model-coverage-r6.tsv` lists the 5 elements not held as R6 defines them: a `Dosage` as the value of an
`Extension` or of an `ElementDefinition`, classes all releases share, which hold the shared `Dosage`
where R6's is `Dosage.R6` (its `site` is a `CodeableReference`). It is the R4 tables' limit again; no
example has one. The types with no class are abstract (`Resource`, `DomainResource`, `DataType`, …).

## What the round-trip tables show

Every example of a type the converter takes, converted to the other release
and back by `ReleaseConverter`, and compared with the file. Between the two
conversions the resource is checked to be of its release in shape
(`ReleaseShape`, against the StructureDefinitions of `hl7.fhir.r4.core` /
`hl7.fhir.r5.core`). In shape means: every element named is one that
release defines there, a list where it has a list and one value where it
has one, an object where it has an object, no empty object. An example
whose intermediate is not counts as **failed**: it was not converted.

The converter takes every type both releases have and every type one has
that HL7 places in the other as `Basic`: 137 types of R4's 140 and 153 of
R5's 157. The seven left are those HL7 places as another type by meaning
(R4's `Media` as `DocumentReference`, …), which it refuses by name.

| | R4 → R5 → R4 | | R5 → R4 → R5 | |
|---|---|---|---|---|
| | examples of 5 300 | types of 137 | examples of 2 811 | types of 153 |
| Forge, JSON in and out (`round-trip-json.tsv`) | 5 300 | 137 | 2 810 | 152 |
| Forge, between classes (`round-trip.tsv`) | 5 284 of 5 284 | 122 of 122 | 2 810 | 152 |
| HL7's Java converters, by flint | 3 780 | 64 | 2 171 | 42 |

The first two rows are the header lines of the two tables. Between classes
the 16 R4 examples of a type R5 has not are left out: Forge has no R4 class
for those types to read them into. The third row is flint's corpus over the
same two packages: its `round-trip-corpus.tsv` at flint commit `c27f3bc`,
written by its own `roundTripCorpus` task with HL7's
`VersionConvertorFactory_40_50` (core library 6.10.4), summed over the same
types (its full table is 64 of 140 types and 42 of 157; it passes none of
the types only one release has). flint is a separate Helex FHIR server
project; the figures are copied here so the comparison stands on its own.

**The one example that does not come back** is an R5 `Bundle` that holds a
`MedicinalProductDefinition`, a type HL7 places in R4 as
`MedicinalProduct` by meaning. It is refused by name, not handed through.

**What the JSON row rests on.** Converting by the shapes of the two
releases, an element that has no place of its own in the other release is
carried there as a cross-version extension and put back on the way home.
That is exact by construction, and the row says the construction holds over
the 8 110 examples that were converted: nothing is lost, added or
reordered. It does not say the resource in between means in R5 what it
meant in R4. How much of it is conversion and not carrying is in the other
columns and files:

- `not-other` — 2 590 of the R4 examples and 1 125 of the R5 ones are not
  of the other release in shape as published; the rest would pass any
  converter, the identity included.
- `carried` — 2 372 and 1 030 examples needed an extension, an
  approximation or a drop to get there. `round-trip-carried.tsv` names the
  elements: 268 distinct ones from R4 and 478 from R5, the elements of the
  types placed as `Basic` among them.
- Of those elements, **212 of 268 and 322 of 478 are carried under an
  extension HL7 defines** in its cross-version packages
  (`scripts/release-carried-vs-hl7.py`); the rest follow HL7's URL pattern
  for an element HL7 gives no extension of that name — because HL7 maps it
  to an element this converter does not reach, or names a standard
  extension for it (`release-conversion.md` § 10.4).
- **Renames, merges and codes are HL7's.** An element is converted to the
  element of another name that HL7's element maps give
  (`NutritionOrder.patient` → `subject`): the maps from R4 and from R5 agree
  on 88 such elements, and the converter applies the 80 that stayed under
  the same parent. R4's `xCode` and `xReference` go into R5's
  `CodeableReference` `x` where HL7's map from R4 joins them — 34 R4
  elements into 18 R5 ones (`Procedure.reasonCode` and `reasonReference`
  into `reason`) — and are parted again on the way back. The codes of
  required bindings go by HL7's concept maps (`Encounter.status` `arrived`
  → `planned`, a resource type's name where a code names one), with the
  original kept in the extension HL7 defines for it. Where HL7's maps split
  or merge elements otherwise (`Condition.recorder` and `asserter` →
  `participant`), the converter carries them.
- **A type one release has not** goes as `Basic`, under the profile HL7's
  package gives it (`…/4.0/StructureDefinition/profile-CatalogEntry`), and
  back by it.
- `incomplete` and `round-trip-absent.tsv` — 109 R4 and 133 R5 examples
  become a resource that lacks an element the other release requires,
  because the example has nothing for it (R5 requires `Group.membership`,
  R4 `Consent.scope`, both `Basic.code`). They are counted as converted:
  nothing is lost, and a converter may not make a value up. The
  `ConversionReport` says `ABSENT` for each.

**What the class row adds.** Between classes an element is also lost when
a class has no field for it. With the classes whole, none is: the class row
is the JSON row less the 16 R4 examples Forge has no class for. The
conversion would report such an element as `DROPPED` rather than pass it
over.

**Against HL7's Java converters.** Forge brings back 5 300 against 3 780
examples from R4 and 2 810 against 2 171 from R5, as JSON and between
classes alike, and is not worse for any type.

**What the comparison does not say.** The runs differ in what "as it was"
is — the file as published here, the file as HL7's model writes it there —
and in what holds the resource in between: HL7's model of the other
release there, the shape check here. The shape check is not validation: no
bindings (a code the release does not allow passes it unless it is one
HL7's maps translate), no invariants, no slicing. HL7's converters map
elements by meaning where this one carries them; a pass here is a
statement about loss, not about how much of the resource a reader of the
other release can use without knowing the extensions.

**What "there and back" holds for.** A resource that comes back unchanged
is the rule for a resource that does not already carry cross-version
extensions of its own. One that does may come back with its extensions in
another order, or in the form this converter writes where it came in
another. Nothing is lost either way: what the converter does not recognise
as its own it leaves an extension.

## Lost without an error, and the strict reader

`ForgeMapper` disables `FAIL_ON_UNKNOWN_PROPERTIES` (architecture § 4.7),
so an element no field takes is passed over. For an application that
stores what it understands that is the intended default. For conversion,
and for a server that must return what it was given, it is a loss nobody is
told of.

`ForgeMapper.strict()` is the same mapper with that one feature on, and
`ForgeMapper.readResourceStrict(json, release)` reads with it and names the
element in its error. The run reads every example a second time that way.
Before the classes were made whole it refused all 112 R5 and all 470 R4
examples that lost an element, and none of those that lost nothing: on this
corpus "an unknown element is an error" was the same statement as "an
element would be lost", with no false alarm. Now no example loses an
element, and the strict reader refuses none. `ForgeModule`'s handler for
`_field` companions runs before the failure, so primitive extensions are
not refused.

A strict reader does not see a value written otherwise, so it is not the
whole of "read whole"; the comparison is.

## What the R5 ↔ R6 tables show

The converter takes every type R5 and R6 both have: HL7 publishes no cross-version packages for R6,
so a type only one has is refused by name, not placed as `Basic` (73 R5 examples of the 38 types R6
moved out of its core, and R6's one `DeviceAlert` example, are left out). Nothing is renamed or
mapped: HL7 publishes no maps between the two.

| | R5 → R6 → R5 | | R6 → R5 → R6 | |
|---|---|---|---|---|
| | examples of 2 749 | types of 118 | examples of 2 320 | types of 118 |
| Forge, JSON in and out (`round-trip-r6-json.tsv`) | 2 748 | 117 | 2 320 | 118 |
| Forge, between classes (`round-trip-r6.tsv`) | 2 748 | 117 | 2 320 | 118 |

The one example JSON does not bring back is an R5 `Bundle` with a `signature`: R6's `Bundle` has none,
and Forge drops it and reports the drop. A `Bundle` has no `extension` of its own (it specializes
`Resource`), but its `meta` is a `Meta`, a datatype, and `Meta` has `extension`: HL7's R4 ↔ R6
converter keeps the signature there (`Bundle40_N`). Whether R5 ↔ R6 should do the same, or whether a
signature is meant to be lost when its Bundle changes release, is an open question put to HL7 with
hapifhir/org.hl7.fhir.core#2925; until it is answered the drop stays, as an open question rather than
an accepted loss (`release-conversion.md` § 11). R5's list of `Dosage` and R6's
`DosageDetails` are restructured, not carried (`release-conversion.md` § 12), so between classes
nothing else is lost. `not-other`: 348 R5 examples and 402 R6 ones are not of the other release in
shape as published; `carried`: 314 and 281 (287 between classes) needed an extension, an
approximation or a drop, of 114 distinct R5 elements and 148 R6 ones (`round-trip-r6-carried.tsv`).
The most frequent is `Dosage.sequence` (73 examples): an R5 list whose dosages all have `sequence` 1
is one R6 step, and one step gives no `sequence` back, so it is kept in an extension.
