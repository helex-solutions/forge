# Forge — Conversion between FHIR releases

> **Audience:** whoever decides how Forge holds more than one FHIR release, and
> whoever then builds it.
> **Status:** design, proposed, and built: the four steps of § 8 for Patient
> and Encounter, then every resource type both releases have (§ 10). It
> answers issue `helex-solutions/forge#6` and was written before the code so
> that the choices can be changed cheaply. Section 9 lists what is left for
> the owner to decide; each of those has a proposed answer the code follows,
> and § 10 says what is not built and where it departs from HL7's own choices.
>
> Sections 1–9 are the design as it was proposed; where the building changed
> it, the section says so in a line and § 10 has the whole.

[`architecture.md`](architecture.md) § 4.3 prescribes model classes per FHIR
release. Today there is one shape per type, the R5 one. This note says how a
second release gets its classes, where a converter between two releases
lives, what it does with an element the other release has not, and how the
result is measured.

Every number below names the command that printed it. The commands read the
FHIR package cache (`~/.fhir/packages`) and download nothing.

---

## 1. What the two releases share

```bash
scripts/release-shape-diff.py
```

```bash
scripts/release-shape-diff.py --kind complex-type
```

The script compares the *shape* of each type in `hl7.fhir.r4.core#4.0.1` and
`hl7.fhir.r5.core#5.0.0`: its elements as JSON carries them — the path, the
type codes allowed, and whether the element repeats.

| | In R4 | In R5 | In both | Same shape | R4 is a subset | R5 is a subset | Differ |
|---|---|---|---|---|---|---|---|
| Resources | 146 | 158 | 126 | 13 | 9 | 1 | 103 |
| Complex types | 39 | 42 | 36 | 26 | 2 | 0 | 8 |

"Differ" means an element only R4 has beside one only R5 has, or one element
whose types or repetition changed. 20 resource types are in R4 only and 32
in R5 only; two of those pairs are one type under two names
(`DeviceUseStatement` → `DeviceUsage`, `RequestGroup` →
`RequestOrchestration`).

For the two types this work starts with (`scripts/release-shape-diff.py
Patient Encounter`):

- **Patient: the same shape.** Every difference between an R4 and an R5
  Patient is inside a datatype.
- **Encounter: differs.** 22 element paths are in R4 only (`statusHistory`,
  `classHistory`, `hospitalization`, `period`, `reasonCode`,
  `reasonReference`, …), 21 in R5 only (`actualPeriod`, `admission`,
  `reason`, `subjectStatus`, `careTeam`, `virtualService`, …), and four
  keep their name and change their type: `class` (`Coding` → a list of
  `CodeableConcept`), `serviceType` (`CodeableConcept` → a list of
  `CodeableReference`), `diagnosis.condition` (`Reference` → a list of
  `CodeableReference`) and `diagnosis.use` (one → many).

  17 of R4's 28 top-level elements are in R5 unchanged with everything
  below them: 12 of the 23 that are Encounter's own, and the five every
  resource inherits.

Of the datatypes a Patient or an Encounter holds, two differ: `Attachment`
(R5 adds `height`, `width`, `frames`, `duration`, `pages`, and `size` is an
`unsignedInt` in R4 and an `integer64` in R5, which JSON writes as a string)
and `Extension` (`value[x]` allows `Contributor` in R4 only, and
`Availability`, `CodeableReference`, `ExtendedContactDetail`, `RatioRange`
and `integer64` in R5 only). `Identifier`, `HumanName`, `Address`,
`ContactPoint`, `CodeableConcept`, `Coding`, `Reference`, `Period`,
`Duration`, `Meta` and `Narrative` are the same.

Two things follow, and the rest of the design leans on both:

1. **A common base holds little.** § 4.3 puts in the base class "the
   superset of fields common to every FHIR version in which the type
   exists". For 13 of 126 resource types that is the whole type. For the
   other 113 it is a part, and the elements that keep their name and change
   their type cannot be in it at all.
2. **Datatypes are mostly not the problem.** 26 of 36 are one shape, and
   one Java class serves both releases.

## 2. What Forge had when this was written

- One class per type, meant as its R5 shape; `ForgeCoreBootstrap` registers
  each class as its own class for R4, R5 and R6 (§ 4.3, last paragraph).
  The classes are not all complete R5: the hand-written `Attachment` has
  none of the five elements R5 added. Where else is what § 7.1 measures.
- `forge-gen` emits resources only, into two fixed packages; `--version` is
  accepted and changes nothing (§ 6.3).
- `ForgeMapper` passes over an element the class has no field for
  (`FAIL_ON_UNKNOWN_PROPERTIES = false`, § 4.7), and the generator leaves
  out a field whose type Forge does not model, or whose name is a Java
  keyword — `Encounter.class` is not in the generated `Encounter` for that
  reason. A resource read into Forge classes can therefore lose elements
  without an error. Hand-written classes name such an element with an
  annotation (`@JsonProperty("short") … short_` in `ElementDefinition`,
  `@JsonProperty("abstract")` in `Citation`).
- `ResourceTypes` resolves a `resourceType` to the one class of that name
  in `org.helex.forge.resource`. A class that extends it, nested or not, is
  already written under that name; a nested class that does not extend it
  has no name there, and writing one fails ("it extends no Forge
  resource").
- Everything FHIR-specific about the JSON is in `ForgeModule` (Jackson 3),
  not in annotations on the models (§ 4.7).

## 3. Classes per release

### 3.1 What § 4.3 asks, and what stands in the way

§ 4.3 asks for `X.R4 extends X`, with `X` holding what the releases share.
`X` holds the R5 shape today, and every consumer compiles against it. A
subclass cannot redeclare `serviceType` with another type, so `Encounter.R4
extends Encounter` does not compile while `Encounter` keeps R5's
`serviceType`; and an `R4` that inherited `actualPeriod` and `admission`
would be an R4 class with R5 fields. To follow § 4.3 to the letter the base
has to be narrowed to what agrees — for `Encounter`, 12 of its own 23
elements — and the rest moved into `Encounter.R5`. That changes the class
of 112 resource types under every consumer's feet (the 103 that differ and
the 9 where R5 only adds), and it changes what `ForgeMapper.readResource`
returns.

That may still be the right end state. It is not a step to take in order to
measure a converter.

### 3.2 Proposed: the name § 4.3 gives, beside an unchanged base

- **`X` stays what it is: the R5 shape,** the class internal code uses. No
  `X.R5` is emitted while that holds, and `ForgeVersionRegistry` goes on
  answering `X` for R5.
- **`X.R4` is declared inside `X`,** as § 4.3 names it and as the EMR's
  design documents write it (`Patient.R4`). Three cases:
  - *R4 has the same shape* (Patient, and 12 more): `public static class R4
    extends X {}`. This is § 4.3 as written — "empty when the version
    matches the base".
  - *R4 has every element of `X` unchanged, and more* (one type,
    `SubstanceReferenceInformation`): `R4 extends X` and adds them. Also
    § 4.3 as written.
  - *Otherwise* (Encounter, and 111 more): `R4` is a complete class of its
    own, `public static class R4 extends DomainResource`, holding every R4
    element in R4's order, with its own nested backbone classes
    (`Encounter.R4.Participant`). It is not a subclass of `X`, because it
    cannot be one yet (§ 3.1).

  The third case keeps § 4.3's name and gives up its inheritance, for 112
  of 126 types: `Patient.R4 instanceof Patient` holds and `Encounter.R4
  instanceof Encounter` does not. AGENTS.md lists the "inner subclass
  pattern" as an invariant, so this is a departure from it, proposed here
  and not decided (§ 9, question 1).
- **An object's class is its release — where the type has a release
  class.** An `Encounter` is R5; an `Encounter.R4` is R4. A resource read
  without naming a release is read as R5, as today. An R4 resource of a
  type with no R4 class yet is read into `X`, and then only the caller
  knows it is R4 (§ 5).
- **`ForgeVersionRegistry.releaseClass(X.class, FhirVersion.R4)`** is the
  one definition of the convention: the static, concrete resource nested in
  `X` and named after the release. The bootstrap registers by it, so
  `getVersionClass(X.class, R4)` answers `X.R4`, and the mapper reads by it,
  so a release class needs no list and no startup call. `getVersionClass`
  then returns a class that is not always a subclass of its argument.
- **The release is recorded on the class** as well: `@TypeForged` gets an
  optional `fhirVersion` (`"4.0.1"`), set on a release class. A class
  without it is in the release of the base.

If the base is narrowed later (§ 9, question 1), each `R4` keeps its name
and gains `extends X`; code written against `X.R4` does not change.

### 3.3 The generator

`forge-gen` keeps `--input` and `--version` for the release the base is
generated from, and `--version` is now checked: a StructureDefinition whose
`fhirVersion` is of another release is refused. One new option adds a
release:

```bash
./scripts/generate-models.sh \
    --input ~/.fhir/packages/hl7.fhir.r5.core#5.0.0/package --version R5 \
    --release R4=~/.fhir/packages/hl7.fhir.r4.core#4.0.1/package \
    --only Encounter --output .scratch/gen
```

For each resource it emits, the generator looks the type up in the added
release and nests `R4` in the file by the two cases of § 3.2. A release
class is written by the same emitter as the base, so it has the same
properties: one field per type of a choice element, nested classes for
backbone elements, and a field left out when Forge has no class for its
type.

Two changes to what the emitter leaves out, because conversion cannot work
around them:

- **A Java keyword is no longer a reason to drop an element.** `class`
  becomes the field `class_` annotated `@JsonProperty("class")`, the way
  the hand-written classes already do it (§ 2). Every mapper, Jackson 3
  included, then reads and writes `class`. It adds a field to the R5
  `Encounter` and to every other generated class with such an element: an
  addition, and JSON that was passed over on read is kept from then on.
- **What is left out is reported.** A run ends with the list of elements it
  did not emit and why, so the gap between a class and its
  StructureDefinition is on record rather than found by a round trip.

A **hand-written** resource is not the generator's to write. Its `R4` is
the class the generator prints when it generates into an empty folder,
pasted at the end of the hand-written file between two marker lines by
`scripts/generators/paste-release-classes.py`, so that the hand-written
part is never touched and the pasted part is never edited (§ 9,
question 3). `Patient.R4`, one line, is written by hand.

### 3.4 Datatypes

Datatypes stay hand-written (§ 6.1, § 8). Of the 36 complex types the two
releases share, Forge has a class for 33 (not `Contributor`,
`MarketingStatus`, `ProductShelfLife`). By § 1:

- **The same shape in both releases** (26, of which Forge models 24): one
  class, used by both. Nothing to do.
- **R4 is a subset** (`DataRequirement`, `TriggerDefinition`): the class can
  hold every R4 value. A converter into R4 must leave the R5-only elements
  empty, and the measurement checks that it did (§ 7.3).
- **The Java type is the same though the FHIR type is not** (`Expression`:
  `name` is an `id` in R4 and a `code` in R5, a `String` either way): one
  class.
- **R4 has an element R5 has not, or one of another type** (`Dosage`:
  `asNeeded[x]`, and `maxDosePerPeriod` one in R4 and many in R5;
  `RelatedArtifact.url`; `SampledData.period`; `ElementDefinition`): a
  hand-written `X.R4` by the rule of § 3.2 — a class of its own where a type
  changed (`Dosage`), read in place of `X` when the release being read is
  R4. None of these is held by a Patient or an Encounter except as the value
  of an extension, so the first pull requests add none; the tables of § 7
  say when one is missed.
- **`Attachment`** is a subset in R4 but for `size`, a JSON number in R4
  and a JSON string in R5. The Forge class has a `Long size`, written as a
  number, and none of R5's five added elements: it is R4's shape today. It
  is completed for R5; which form `size` is written in is question 11 of
  § 9, because R5 resources Forge writes today carry the number.
- **`Extension.value[x]`** has a field for 23 of the types FHIR allows.
  That is a gap in reading whole (§ 4), in either release, more than a
  difference between releases.

## 4. Reading a resource whole

A converter carries across what the model holds, so the first measurement
is of the model alone: every example read into Forge classes and written
back, compared with what it was (§ 7.1). That table is the ceiling any
Forge converter can reach, and the work list for the model.

Where the table shows a silent loss, three remedies, not exclusive:

1. **A check after reading** — write the object out and compare — is what
   the measurement does, and what a server can do per resource. It needs
   no change to Forge.
2. **A strict mode**: `ForgeMapper.strict()`, a second mapper that fails on
   an element no field takes, and `readResourceStrict(json, release)`,
   which names the element. `ForgeModule`'s handler for `_field` companions
   runs before that failure, so primitive extensions are not refused. It is
   built and opt-in: the default mapper stays tolerant, as § 4.7 wants for
   an application that stores what it understands.
3. **An "unmapped" side map on `Any`**, beside the one that keeps
   primitive extensions, so that what no field takes is kept and written
   back. It makes every resource round-trip and hides exactly what
   conversion needs to know, so it is not proposed for now.

**Reading in a release.** `ForgeMapper.readResource(json, FhirVersion.R4)`
reads a wire-form resource into the release's class: the `resourceType` is
resolved to `X`, then to `releaseClass(X, R4)`. The release travels as an
attribute of the Jackson reader, so `contained` resources and `Bundle`
entries are read in the same release. A type with no class for that release
is read into `X`, and what that loses shows in the table.
`readResource(json)` reads into `X` as it always did — which, once `X`
keeps an element it used to drop, can fail for an R4 resource where it used
to lose: R4's `Encounter.class` is one `Coding` and does not fit R5's list.
An R4 resource is to be read as R4. `writeResource` needs no release: the
object's class says which it is. `ResourceTypes` learns to name a release
class that is not a subclass of its type (§ 3.2) by the class it is nested
in; today it has no name for one (§ 2).

## 5. Where a converter lives

- **In `forge-core`, package `org.helex.forge.convert`.** A converter is
  plain Java between Forge classes and needs nothing `forge-core` does not
  have. A module of its own is worth it when converters exist for many
  types (§ 9, question 4).
- **One class per type and pair of releases:** `EncounterR4R5` with
  `toR5(Encounter.R4, ConversionReport)` and `toR4(Encounter,
  ConversionReport)`; `PatientR4R5` likewise. The pair is in the name, so
  one package holds them.
- **One entry point:** `ReleaseConverter.convert(resource, source, target,
  report)` finds the converter and refuses a type it has no converter for —
  by name, never by passing the resource through. **The caller says the
  source release, always.** It cannot be read off the class: Forge has no
  R4 class for Location, so an R4 Location is read into the R5-shaped
  `Location`, and a converter that trusted the class would hand it on as
  R5. (The corpus found exactly that in the first run.) Where the class
  does say — an `Encounter` given as R4 — a contradiction is refused.
- **Hand-written first, generated after.** Patient and Encounter are
  written by hand, to learn what a converter is made of. Most of one is
  mechanical — an element with the same name and type on both sides is
  copied, an element one side lacks is carried as § 6 says — and that part
  is derived from the two StructureDefinitions. As built (§ 10) it is not a
  class emitted per type but one converter, `StructuralConverter`, that
  reads what `forge-gen` emits as tables: the shapes of the two releases,
  HL7's element maps for renames and HL7's concept maps for codes. A type
  with a converter written for it keeps that converter; every other type
  both releases have goes through the one.
- **Primitive extensions and kept texts go with their values.** A converter
  that copied fields and forgot `Any`'s side maps would lose `_birthDate`
  and turn `2021-11-23` into a timestamp. Carrying them is part of copying
  a primitive.
- **The result shares nothing with the source.** A converter first copies
  what it was given — written and read again by `ForgeMapper`, which keeps
  exactly what the classes hold — and builds the result from the copy. That
  is the simple way to be safe, not the cheap one (§ 9, question 5).

HL7 has written the mapping knowledge down twice, as Java and as mapping
language. Both are read while writing a Forge converter; neither is a
dependency.

## 6. An element the other release has not

**It is carried as an extension — the one HL7 defines for it where HL7
defines one — and put back on the way home.** Refusing would make most
clinical types unconvertible (§ 1), and dropping is what the measurement
exists to catch.

- **The form.** An R5 element in an R4 resource is the extension
  `http://hl7.org/fhir/5.0/StructureDefinition/extension-{path}` — the
  cross-version extensions of `hl7.fhir.uv.xver-r5.r4` (0.1.0 is in the
  package cache). A primitive or a datatype R4 has is the extension's
  value. A backbone element, or a datatype R4 has not (`CodeableReference`),
  is a complex extension: one sub-extension per child, named as the child,
  and for a datatype a sub-extension
  `http://hl7.org/fhir/StructureDefinition/_datatype` naming it. An R4
  element in an R5 resource is the same with `4.0` in the URL.
- **Where.** On the element that would have held it: the resource, the
  backbone element, or — for a code the target release does not allow in a
  required binding — the primitive itself (`_status`). An element that
  modifies the meaning of its resource goes into `modifierExtension`.
- **An element both releases have, with another type.** The target's
  element takes what fits, and an extension on that element carries the
  rest. HL7 defines these on the R4 element itself:
  `extension-Encounter.class` on `Encounter.class` (a `CodeableConcept`: R5
  allows several, and more than a `Coding`), `extension-Encounter.serviceType`
  on `Encounter.serviceType` (a `Reference`: the half of R5's
  `CodeableReference` an R4 `CodeableConcept` cannot hold),
  `extension-Encounter.diagnosis.condition` on `Encounter.diagnosis.condition`.
- **A renamed or moved element is not an extension.** HL7 defines none for
  `actualPeriod`, `admission` or `location.form`: they are R4's `period`,
  `hospitalization` and `location.physicalType`, and the converter maps
  them. HL7 publishes these as element maps in its cross-version packages,
  one per type and direction; the elements on which the map from R4 and the
  map from R5 agree, and which stayed under the same parent, are converted
  by name, for every type (80 of them; § 10.2).
- **An element both releases have that cannot hold the value** — R5's
  `CodeableReference` with both a concept and a reference, where R4 has a
  `CodeableConcept` — holds nothing but the cross-version extension that
  carries the value. That is where HL7 puts such an extension, it keeps a
  value's place in a list, and it leaves a required element present.
- **A value the target requires and the source has not** is not made up.
  The element stays absent and the report says `ABSENT`: R5 requires
  `Group.membership`, and an R4 Group has nothing to give it.
- **Where HL7's definitions stop, the converter goes on by their pattern,
  and says so.** HL7's package gives `Encounter.serviceType` an extension
  holding one `Reference` and `diagnosis.condition` one holding one
  `CodeableConcept`: enough for one value. Several values, a whole `reason`
  with its `use`, a second `diagnosis.use` have no definition there; the
  converter writes them under the same URL pattern with the `_datatype`
  form, and the `ConversionReport` line says which form was used.
  `discontinued` has no R4 code in HL7's map; `unknown` is the converter's
  choice. These are the places to take to HL7's cross-version work rather
  than to keep as Forge's own.
- **The way back takes only what the way out writes.** An extension under a
  cross-version URL in another form — with an id, with a value of another
  type, a second one where the element holds one — is left an extension,
  not read as the element and not dropped.
- **The way home.** The converter in the other direction recognises the
  extensions of its own release, puts each value back where it came from
  and removes the extension. Conversion there and back gives the resource
  that was sent; § 7.2 measures exactly that.
- **A value the target must have.** `Encounter.status` is required in both
  releases, and R4's `arrived` is not a code of R5. The converter writes the
  nearest code R5 has and keeps the original in the extension on the
  primitive; the report says "approximated". Which code is nearest is
  mapping knowledge, taken from HL7's concept maps where one exists.
- **Never silently.** `convert` returns the resource and fills a
  `ConversionReport`: one line per element that was carried as an
  extension, approximated, or — where a converter has no place for it yet —
  dropped. `ConversionReport.refuseLoss()` turns the last kind into an
  exception. A converter that drops nothing is the aim; the report is how a
  caller knows it was reached for this resource.

A cross-version extension says where a value came from, not that the
receiving system understands it. That is the limit of any conversion
between releases, and of this one.

## 7. How the result is measured

By the rule of the round-trip corpus of flint (a separate Helex FHIR server
project, whose conversion specification sets the rule), so that the three
ways of converting — HL7's Java converters, HL7's maps, Forge — stand in one
table.

**The examples:** `hl7.fhir.r4.examples#4.0.1` (5 306 resources of 140
types) and `hl7.fhir.r5.examples#5.0.0` (2 822 of 157), from the FHIR
package cache. A task fails, naming the package, when it is not there; it
fetches nothing.

**The comparison** is a port of flint's `ResourceJson.difference` into
Forge's test scope: two JSON trees are the same when they hold the same
elements with the same values, whatever the order of an object's members.
Not differences: a narrative (`div`) whose XHTML is laid out otherwise,
base64 with other line breaks, and `null`s at the end of a list of
primitives. A decimal keeps its digits: `1.0` and `1.00` differ.

**The verdict** per resource type: `pass` when the type has examples and
every one came back the same, `fail` when every one failed outright, `loss`
otherwise — with what was lost (`-`), added (`+`), changed (`~`) or a list
of another length (`#`), by path, most frequent first.

**One difference from flint.** There an example is first written out by its
release's HL7 model, and that is "what it was". Forge has no HL7 model and
may not depend on one, so "what it was" is the example file as published.
Where the two disagree it is to Forge's disadvantage, and the tables say
so.

### 7.1 Read and write, one release

Every example read by `ForgeMapper.readResource` and written by
`writeResource`, compared with the file. One table per release:
`examples`, `exact`, `changed`, `failed`, `verdict`, what changed.

```bash
./gradlew :forge-core:readWriteCorpus -Prelease=R5
```

It rewrites `docs/corpus/read-write-r5.tsv`, and beside it the list of
every element that did not come back, over all types.

### 7.2 There and back

Every example of a type both releases have, converted to the other release
and back, compared with the file; both directions, and both ways of
calling the converter.

```bash
./gradlew :forge-core:roundTripCorpus
```

It rewrites `docs/corpus/round-trip-json.tsv` (JSON in, JSON out) and
`round-trip.tsv` (between Forge classes), in the columns of flint's
`round-trip-corpus.tsv` and three more, which say how much of a row is
conversion: how many examples are not of the other release as published,
how many needed an extension, and how many lack in between an element the
other release requires.

### 7.3 The resource in between is of its release

HL7's converters pass through HL7's model of the other release, which
cannot hold an element that release has not. Forge's classes can: one
`Attachment` class serves both releases. A "converter" that passed an R5
Patient through unchanged would come back unchanged and pass.

So the resource in between is checked against the StructureDefinitions of
its release (`hl7.fhir.r4.core`, `hl7.fhir.r5.core`): every element in it
must be one that release defines for the type it is in, a list where the
release has a list and one value where it has one, an object where it has
an object. An example whose intermediate fails that counts as `failed`,
with the element. An element the release requires that is not there is
counted apart, as `incomplete`, and not as a failure: the example had
nothing for it, and nothing is lost. It is a check
of shape, not validation — no bindings, no invariants, no slicing.

### 7.4 What the tables are not

They are not tests. They are run by hand when the model, the generator or a
converter changes, their output is checked in, and a change in them is read
in a pull request like any other. Unit tests cover the converters' rules
one by one.

A pass says nothing is lost. It does not say every element means in the
other release what it meant in this one, and a pass can rest on one
example.

## 8. Order of work

Each step is one pull request, with its table.

1. This note.
2. `readWriteCorpus` for R5: what Forge keeps of every R5 example. The
   strict mode is proposed there, with the evidence, and not switched on.
3. `forge-gen --release`, `Patient.R4` and `Encounter.R4`,
   `readResource(json, FhirVersion)`, and the same table for the R4
   examples of the two types.
4. `PatientR4R5` and `EncounterR4R5`, `roundTripCorpus`, and the two rows
   beside those of HL7's Java converters (`docs/corpus/README.md`).

After that, as one more step (§ 10): every type both releases have — its
R4 class, its conversion by the shapes of the two releases, the strict
reader, and the same tables over all types. `ForgeModule` is a Jackson 3 module, so a
Spring Boot 4 consumer that binds the classes directly registers it on its
own mapper with `ForgeMapper.configure(JsonMapper.Builder)`.

## 9. Open questions

Each has a proposed answer, which the pull requests of § 8 follow until it
is decided otherwise.

| # | Question | Proposed | What turns on it |
|---|---|---|---|
| 1 | Where does a release's shape live? (a) `X.R4` nested in an unchanged, R5-shaped `X`, a subclass only where R4 has all of `X` unchanged (§ 3.2). (b) § 4.3 to the letter: `X` narrowed to what agrees, `X.R4` and `X.R5` subclasses. (c) A package per release, `org.helex.forge.resource.r4.Encounter`, every class complete. | **Decided 2026-11-28: (b), and R6 with it.** `X` is abstract and holds what every release that has the type agrees on; `X.R4`, `X.R5`, `X.R6` extend it and hold the rest. A backbone shared in part is split the same way, with an abstract getter. Built for the generated resources (`forge-gen`, `ReleaseSplit`) and the hand-written ones (2.0) | (b) is a breaking change for 112 of 126 resource types and for what `readResource` returns. (c) treats every type alike and lets the generator write the R4 shape of a hand-written resource, but departs from § 4.3 and AGENTS.md in name as well, and two classes then share a simple name. (a) changes no existing class, but it too departs from the "inner subclass pattern" of AGENTS.md: for 112 types `X.R4` is not an `X`, and for 14 it is. It leaves (b) and (c) open. |
| 2 | Is R5 the base for good, or does the base become "what agrees" once R6 arrives? | **Decided 2026-11-28: the base is what agrees.** R5 stays the release a read without one is in (`ReleaseDefaults`), and every release, R5 too, has a class | Whether `X.R5` classes are ever emitted, and the answer to 1. |
| 3 | The 40 hand-written resources: is the R4 shape of one that differs (`Practitioner`, `Organization`, `Location`) hand-written too, or may the generator own a nested class in a hand-written file? | Neither quite: the class the generator prints, pasted by a script between two marker lines (built so, § 10) | How much of a second release is hand work. Under 1(c) the question goes away. |
| 4 | Converters in `forge-core` (`org.helex.forge.convert`) or in a module `forge-convert`? | `forge-core`, until converters are generated for many types | The size of the `forge-core` jar; a new published artifact. |
| 5 | A converter copies its source through `ForgeMapper` before converting, so the result shares nothing with it. Is that cost acceptable, or should same-shape values (an `Identifier`) be shared, or copied field by field? | Copy through the mapper until a measurement says it matters | Sharing breaks as soon as a converter rewrites a value in place (an extension's `CodeableReference`); a field-by-field copy is a method on every datatype. |
| 6 | The strict mode (§ 4): is it only for conversion and servers, or should the EMR's writes use it too? | Opt-in only (built so) | Whether an unknown element becomes an error anywhere it is not one today. |
| 7 | A type one release has not (`Media`, `EncounterHistory`), and a type under two names (`DeviceUseStatement` / `DeviceUsage`): the registry is by type name. | Built (§ 10.6): the R5 name's class nests the R4 class, which `ResourceTypes` reads and writes under the R4 name; a type one release has not is converted to and from `Basic` as HL7 places it, and has no class of the other release | The registry's key. |
| 8 | Is a shape check of the intermediate resource (§ 7.3) enough, or should the corpus validate it? | Shape check | Validation is phase 2 and outside Forge (§ 4.6); a validator in test scope would be a dependency Forge excludes. |
| 9 | The R4-in-R5 extension URLs (`http://hl7.org/fhir/4.0/StructureDefinition/extension-…`) follow HL7's published pattern; the package that defines them (`hl7.fhir.uv.xver-r4.r5`) was not in the cache. May it be fetched, to check the converters against it as the R5-in-R4 ones are? | Answered: it is in the cache now (0.1.0), and both packages are what the rename and code tables are generated from and what `scripts/release-carried-vs-hl7.py` checks against | Nothing is downloaded without asking. |
| 10 | Which types come after Patient and Encounter? | By what the tables of § 7.1 show and what the EMR exchanges first | The order of the hand-written remainder. |
| 11 | `Attachment.size`, and every other `integer64`: R5 writes it as a JSON string, Forge writes a number. Should `writeResource` write the string for an R5 resource? | Yes for the wire form of R5; the stored form (`toJson`) stays a number, and both are read. Built so (§ 10.6) | R5 resources Forge writes changed from the number to the string: what a consumer's peer receives. |

## 10. What was built after the first four steps

The step that takes conversion from two types to every type both releases
have. `docs/corpus/README.md` has its tables and what they show.

### 10.1 A class of R4 for every type

All 126 resource types R4 and R5 share have an `X.R4`, by § 3.2: a subclass
for 14, a class of its own for 112. `forge-gen --release R4=…` writes it
for the generated resources; for the 34 hand-written ones that have it, it
is pasted (§ 3.3). The generator also emits a field for an element defined
by reference to another, which it used to leave out, in both releases.

Datatypes are done as § 3.4 proposes (§ 10.6): one class for both releases
where it can hold either, and a hand-written `X.R4` for the three that
cannot — `Dosage`, `RelatedArtifact`, `SampledData`.

### 10.2 One converter for every type without its own

`StructuralConverter` converts a resource as a JSON tree by what
`forge-gen` writes from published definitions, and nothing else:

| Table | Written by | From |
|---|---|---|
| `shapes-r4.tsv`, `shapes-r5.tsv` — every type's elements, types, cardinality, modifiers, required bindings | `forge-gen --shapes` | the release's StructureDefinitions |
| `renames-r4-r5.tsv` — the elements whose path differs in R5, 267 lines: 88 that R5 holds under another name, and 179 that only follow a type or a parent that was renamed | `forge-gen --renames` | the element maps of `hl7.fhir.uv.xver-r4.r5` and `-r5.r4`, where both agree |
| `codes-r4-r5.tsv`, `codes-r5-r4.tsv` — the codes of required bindings that are another code in the other release | `forge-gen --codes` | the concept maps of the same two packages |

Its rules are § 6, applied to every element of the resource and of
everything in it: copy what both releases have alike; rewrap what the
other release holds in a type that holds no less (one value in a list, a
`Coding` in a `CodeableConcept`, a concept or a reference in a
`CodeableReference`, a choice of the two against the `CodeableReference` of
the same name, text in an `Annotation`, a number as the text R5 writes an
`integer64` as); rename by HL7's element maps, where the element stayed
under the same parent (80 of the 88; one moved into another backbone
element or type is carried); translate a required code by
HL7's concept maps, keeping the original in the extension HL7 defines on
the element; carry everything else as a cross-version extension; and on the
way home take back exactly what the way out writes.

It is one converter and not a class per type because the per-type part
turned out to be data. A class per type would have been that data printed
as Java, 126 times, with the rules repeated in each.

**What it does not know** is what an element means beyond its name and
type. One merge it does know, from HL7's maps: R4's `xCode` and
`xReference` that are R5's `CodeableReference` `x` (`reasonCode` and
`reasonReference` into `reason`, `usedCode` and `usedReference` into
`used`; § 10.6). Where HL7's maps split or merge elements otherwise —
`Condition.recorder` and `asserter` into `participant`, whose `function`
HL7's maps name no code for, `AuditEvent.outcome` into `outcome.code`,
`availableTime` into `Availability` — it carries the elements as
extensions, exactly and without understanding. A receiver that does not
read the extensions does not see them. That is the hand-written remainder
of § 5, and `EncounterR4R5` is what one looks like.

### 10.3 Two ways in

- `ReleaseConverter.convert(Resource, source, target, report)` — between
  Forge classes. The resource is written, converted, and read into the
  class of the target release; an element that class has no field for is a
  `DROPPED` line of the report, so a class gap is not passed over.
- `ReleaseConverter.convert(String json, source, target, report)` — JSON
  in, JSON out, for a caller that holds no Forge object. No class limits
  it, except for the types with a converter of their own.

### 10.4 Where it departs from HL7's own choices

HL7's cross-version packages say more than this converter reads. They are
differences to close or to decide, not defects of exactness; flint's
conversion specification (a separate Helex FHIR server project) has decided
several of them the other way.

- **A standard extension where HL7's profile names one.** For an element
  the package defines no cross-version extension for, its
  `StructureDefinition-profile-<Resource>` often names an extension of the
  standard packs instead: `alternate-reference` where a reference may point
  at a type the other release does not allow there, `artifact-approvalDate`
  and its family for the publication elements. 288 slices of the R5-in-R4
  profiles and 25 of the R4-in-R5 ones do. This converter writes
  `…/5.0/StructureDefinition/extension-{path}` for those too, by the naming
  rule; `scripts/release-carried-vs-hl7.py` counts them among the elements
  with no extension HL7 defines.
- **The naming rule where HL7 says nothing.** flint writes nothing on the
  naming rule alone; this converter does, and reports the element as
  carried.
- **A code with no counterpart.** Here the element holds only the extension
  with the original code. flint keeps the code in that extension and writes
  the first candidate HL7 names beside it.
- **`ElementDefinition.binding.additional`** is carried under the
  cross-version URL here. HL7's Java converters, and flint, write the tools
  extension `additional-binding` for it.
- **An extension under a cross-version URL of the release being written**
  that is not in the form this converter writes is left an extension.
  HL7's rule is that such an extension is an error in its own release.

### 10.5 What is not built

1. **Converters by meaning** for the elements HL7's maps split or merge
   other than a concept and a reference into one `CodeableReference`:
   `Condition` and `AllergyIntolerance` `recorder` and `asserter` into
   `participant` (HL7's maps give no `function` code to write),
   `AuditEvent.outcome` into `outcome.code`, `availableTime` and
   `notAvailable` into `Availability` (`HealthcareService`,
   `PractitionerRole`), and the eight renames into another parent
   (`Account.partOf` → `Account.relatedAccount.account`). They are
   carried.
2. **A type HL7 places as another type by meaning** — R4's `Media` as
   `DocumentReference`, `MedicinalProduct`, `SubstanceSpecification`; R5's
   `SubstanceDefinition`, `MedicinalProductDefinition`, `DeviceAssociation`,
   `EncounterHistory` — is refused by name. Every other type one release
   has not goes as `Basic` (§ 10.6).
3. **An R4 `Dosage`, `RelatedArtifact` or `SampledData` held by a class
   both releases share** — the value of an `Extension`, the `fixed[x]`,
   `pattern[x]`, `defaultValue[x]` and `example.value[x]` of an
   `ElementDefinition` — is read into the R5 class: a field cannot be of two
   classes. `docs/corpus/model-coverage-r4.tsv` lists the 15 such elements;
   the strict reader refuses what they would lose, and the converter
   reports it.
4. **The departures of § 10.4** remain choices, not gaps: each keeps the
   round trip exact, and flint decided several the other way.
5. **Question 1** is as open as it was. Every type now has its R4 class in
   the form of proposal (a); (b) and (c) remain a change of where the
   classes live, not of what the converter does — it works on trees, and
   reads into whatever class the registry gives for the release.

### 10.6 What closed the rest of the issue

- **Every element of R5 in the classes.** `ModelCoverage`
  (`./gradlew :forge-core:modelCoverage -Prelease=R5|R4`, test scope)
  compares every Forge class with the shape table of its type, element by
  element: a field missing, of another cardinality, a primitive where an
  object belongs or the other way, a nested class that cannot hold
  `modifierExtension`, a datatype of another class. It found 517 elements of
  R5 in 30 types; all are held now — the publication elements of the
  conformance and terminology resources, `AuditEvent`, `CapabilityStatement`,
  `TerminologyCapabilities`, `ElementDefinition`'s choice elements over
  every type, `Attachment`, `Parameters`, `MarketingStatus` and
  `ProductShelfLife` (new), and others. R4: 15 elements, § 10.5 item 3.
- **R4 datatypes.** `Dosage.R4`, `RelatedArtifact.R4`, `SampledData.R4` are
  hand-written, nested and not subclasses (§ 3.2); a field of a release class
  of that type is of that class (`JavaEmitter.RELEASE_DATATYPES`), and a
  resource holding one has a class of its own. The R4-only datatypes
  `Contributor`, `ProdCharacteristic`, `SubstanceAmount`, `Population` are
  hand-written as well. Where R4 and R5 differ but do not clash
  (`ElementDefinition`, `ProductShelfLife`), one class holds both.
- **A type under two names** has its R4 class: `DeviceUsage.R4`,
  `RequestOrchestration.R4`, read from and written as `DeviceUseStatement`
  and `RequestGroup` (question 7).
- **A list of `dateTime`** (`Timing.event`) is read as a single one is: a
  partial value too, written back as it came.
- **`integer64`** is written as a string in R5's wire form and as a number in
  an R4 resource and in `toJson` (question 11, as proposed).
- **A concept and a reference into one `CodeableReference`**, and back,
  where HL7's maps join them so: 34 R4 elements into 18 R5 ones, the lines
  marked `joined` in `renames-r4-r5.tsv` (`forge-gen --renames`). Where the
  maps carry such a pair as extensions (`CareTeam.reasonCode`,
  `MedicationStatement.reasonCode`, …), so does the converter. The way back splits only what comes back
  the same — every value a concept alone or a reference alone, the concepts
  first; else the element is carried whole.
- **A type one release has not** goes as `Basic` under the profile HL7's
  cross-version package gives it (`http://hl7.org/fhir/5.0/StructureDefinition/profile-ActorDefinition`):
  what `Basic` has of every type (`identifier`, `meta`, `text`, …) in
  `Basic`, every other element in its cross-version extension; and back by
  that profile. `Basic.code`, which both releases require, is left absent
  and reported: nothing in the resource says what it is.

## 11. R5 and R6

R6 (`hl7.fhir.r6.core#6.0.0-snapshot1`) is converted to and from R5 by the
same `StructuralConverter`, from the two releases' shape tables
(`shapes-r5.tsv`, `shapes-r6.tsv`). Between R4 and R6 a resource goes
through R5, in two steps whose notes go into one report. What differs from
R4 and R5:

- **No maps.** HL7 publishes no element maps, concept maps or cross-version
  packages between R5 and R6. No element is renamed, no concept and
  reference joined, no code mapped: an element of one release the other has
  not is carried in an extension, and comes back from it. The corpus shows
  several that look like renames — R5's `Claim.patient` and R6's
  `Claim.subject`, `AuditEvent.type` and `AuditEvent.code`,
  `MedicationAdministration.occurrence[x]` and R6's
  `occurence[x]` (sic) — and each is carried, so the required element of
  the other release is reported `ABSENT`. A converter may not guess a
  rename HL7 has not published.
- **R6's extension URL** follows HL7's pattern:
  `http://hl7.org/fhir/6.0/StructureDefinition/extension-{path}`
  (`Conversions.R6_IN_R5`). No package defines these extensions yet. An R5
  element in R6 is carried under the `5.0` URL, as in R4.
- **No `Basic`.** R6 moved 38 of R5's resource types out of its core
  specification (`ChargeItem`, `Contract`, `TestScript`, …), and R5 has not
  R6's `DeviceAlert`. With no cross-version package to name a profile, a
  type the other release has not is refused by name
  (`R6 has no resource type ChargeItem`).
- **Written converters are R4 and R5's.** `PatientR4R5` and `EncounterR4R5`
  are not used between R5 and R6; `Patient` and `Encounter` go by their
  shapes there.

**Measured** with § 12 (`docs/corpus/round-trip-r6*.tsv`, `./gradlew
:forge-core:roundTripCorpus`), over `hl7.fhir.r5.examples#5.0.0` and
`hl7.fhir.r6.examples#6.0.0-snapshot1`:

| | R5 → R6 → R5 | R6 → R5 → R6 |
|---|---|---|
| JSON in and out (`round-trip-r6-json.tsv`) | 2 748 of 2 749 examples, 117 of 118 types | 2 320 of 2 320, 118 of 118 |
| between Forge classes (`round-trip-r6.tsv`) | 2 748 of 2 749, 117 of 118 | 2 320 of 2 320, 118 of 118 |
| not of the other release in shape as published | 348 | 402 |
| needed an extension, an approximation or a drop | 314 | 281 (287 between classes) |
| left out: a type the other release has not | 73 examples | 1 (`DeviceAlert`) |

What does not come back:

- **`Bundle.signature`** (one example, both ways of calling): **dropped, an
  open question.** R6's `Bundle` has no `signature`. `Bundle`, `Binary` and
  `Parameters` specialize `Resource`, not `DomainResource`, in every release,
  so they have no `extension` of their own. They are not without a place for
  one, though: `Resource.meta` is a `Meta`, a datatype, and a datatype has
  `extension`. HL7's R4 ↔ R6 converter keeps the signature there, as the
  `meta.extension`
  `http://hl7.org/fhir/4.0/StructureDefinition/extension-Bundle.signature`
  (`Bundle40_N`). An earlier version of this section said such an element had
  no place at all; that was wrong.

  Forge still drops it and reports it `DROPPED`. Whether R5 ↔ R6 should carry
  it in `meta.extension` too, or whether a signature is meant to be lost when
  its Bundle changes release (it no longer signs the same bytes), was put to
  HL7 with hapifhir/org.hl7.fhir.core#2925, whose own R5 ↔ R6 converter drops
  it the same way until then. Forge follows the answer. Meanwhile a consumer
  that must keep the signature refuses the loss through the
  `ConversionReport`.
- **No longer: an R5 `Dosage` carried into an R6 extension.** Before § 12,
  each R5 `Dosage` of a `MedicationRequest`, `MedicationDispense`, … was
  carried as an extension's `valueDosage`. The shared `Extension` class holds
  the shared `Dosage`, which cannot hold R6's `site`, and 4 examples lost it
  between classes. § 12 restructures the list into R6's `DosageDetails`, of
  `Dosage.R6`, and all 4 come back. A `Dosage` that is an extension's value
  for another reason keeps § 10.5 item 3's limit (the 5 elements of
  `model-coverage-r6.tsv`); no example has one.

## 12. R5's `Dosage[]` and R6's `DosageDetails`

*Built: `DosageR5R6`, called by `StructuralConverter` for the four elements
below. Where it differs from the first design, "As built" says so.*

R6 replaces a resource's list of `Dosage` with one `DosageDetails`, in four
places: `MedicationRequest.dosageInstruction`, `MedicationDispense.dosageInstruction`,
`MedicationStatement.dosage`, and `ActivityDefinition.dosage`, which R6 also
renames `dosageInstruction`. By shapes alone (§ 11) each R5 `Dosage` is
carried in an extension on R6's `DosageDetails`. Nothing is lost in JSON, but
the R6 resource holds no dosage of its own. Through the classes, a carried
`site` cannot be held (§ 11).

**HL7's own maps do not help.** HL7's FML maps stop at R5
(`HL7/fhir-cross-version`, `input/R4toR5` and `R5toR4`; nothing for R6). From
R4 to R5 they copy each `Dosage` by type (`src.dosageInstruction ->
tgt.dosageInstruction`, with group `Dosage4to5` splitting `asNeeded[x]`). The
structure is the same in both releases there, so there is nothing to
restructure.

### What the two shapes mean

- **R5:** a list of `Dosage`. `Dosage.sequence` orders them: "the order in which
  the dosage instructions should be applied", and the same `sequence` means the
  dosages are concurrent. The limits `maxDosePerPeriod` (a list of `Ratio`),
  `maxDosePerAdministration` and `maxDosePerLifetime` are on each `Dosage`. The
  resource holds `renderedDosageInstruction`.
- **R6:** one `DosageDetails`, made of `step`s that follow each other. Each
  step holds one or more `component` `Dosage`s that apply together, may say
  when it starts and ends and how often it repeats (`start`, `end`, `count`),
  and may carry `safety`. The limits are `safety.doseLimit`, each with a
  `scope` (`period`, `administration`, `lifetime`, `dosage`), a value and a
  `period`. `renderedInstruction` is on `DosageDetails`. R6's `Dosage` has no
  `sequence`, takes a `condition`, and its `site` is a `CodeableReference`.

So R5's `sequence` is R6's step: dosages of one `sequence` are one step's
components.

### R5 → R6

1. **Steps from `sequence`.** Group the dosages by `sequence`, in ascending
   order. Each group is one `step`, its dosages the step's `component`s, in
   list order.
   - When no dosage has a `sequence`, all of them are one step: R5 gives no
     order, and dosages listed side by side apply together.
   - When some have one and some not, the list cannot be read as steps. The
     element is carried as it is today, and the report says why.
2. **Each `Dosage` to R6's `Dosage`:**
   - `sequence` goes: it is the step now. Where the way back would not give
     it again, the original is carried
     (`…/5.0/StructureDefinition/extension-Dosage.sequence`). That is a gap (1
     and 3), or a single step: the way back gives one step no `sequence`.
   - `site`: the `CodeableConcept` becomes `site.concept`.
   - `maxDosePerPeriod` (each `Ratio`) becomes a `safety.doseLimit` with `scope`
     `period`: `valueQuantity` is the numerator, `period` the denominator as a
     `Duration`. A denominator that is not a unit of time cannot be a
     `Duration` and is carried.
   - `maxDosePerAdministration` becomes `scope` `administration`, and
     `maxDosePerLifetime` becomes `scope` `lifetime`, each with `valueQuantity`.
   - Everything else has the same name and type.
3. **The resource:** `renderedDosageInstruction` becomes
   `dosageInstruction.renderedInstruction`, and `ActivityDefinition.dosage`
   becomes `dosageInstruction`.
4. **Not touched:** a step's `start`, `end` and `count`, `step.safety` and
   `DosageDetails.safety`. R5 says none of them, so R6's are left absent.
   (Rule dosdet-2 forbids `step.safety` when there is one step anyway.)

### R6 → R5

1. **`sequence` from the steps.** The components of step *n* (counting from 1)
   become `Dosage`s with `sequence` *n*, in step order, unless a carried
   `sequence` gives the original. A `DosageDetails` with one step and no
   carried `sequence` gives dosages without one, which is the way back of
   rule 1's first case.
2. **Each R6 `Dosage` to R5's:**
   - `site.concept` becomes `site`. A `site.reference` is carried.
   - `safety.doseLimit` goes back by `scope`. `period` with a `valueQuantity`
     and a `period` becomes a `maxDosePerPeriod` `Ratio`. `administration`
     becomes `maxDosePerAdministration`, and `lifetime` becomes
     `maxDosePerLifetime`, the first of each kind; a second has nowhere to go
     and is carried.
   - Carried, each in its own extension: a limit of `scope` `dosage`, one
     whose value is an `integer` or an `Expression`, `doseLimit.text`,
     `safety.ifExceeded`, `condition`, and a `doseExpression` or
     `rateExpression`.
3. **The step and the whole:** a `DosageDetails` with anything R5 cannot
   say of a step or of the whole (`start`, `end`, `count`, `step.safety`,
   `DosageDetails.safety`, an `id` or extension of its own) is not
   restructured at all. The shapes carry it whole, as before. `renderedInstruction` becomes `renderedDosageInstruction` (the
   three medication resources), and `ActivityDefinition.dosageInstruction`
   becomes `dosage`.

### As built

- **All or nothing, per part.** A part that cannot be said in the other
  release exactly is left to the shapes, which carry it and bring it back:
  - the whole list or `DosageDetails` (mixed `sequence`, a list not in the
    order of its `sequence`s, a step R5 cannot say);
  - a dosage's limits (a period that is not a UCUM unit of time, a second
    limit per administration, limits out of the order the way back writes);
  - a `site` that is a reference.

  A step's `start`, `end` and `count` are therefore not carried on its first
  component, as first designed: the `DosageDetails` is carried whole.
- **A value already carrying the other release is left alone.** On the way
  back of something the shapes carried (a `DosageDetails` inside an R5
  `Dosage`, an R6 `site` reference inside R5's `site`), the extensions are
  read back by the shapes, not restructured again.
- **One step gives no `sequence`,** so an R5 list whose dosages all have
  `sequence` 1 keeps it in an extension. The alternative, writing `sequence`
  1 for one step, would change the 12 R5 examples that have none.

### Where it lives

A rule for these four elements, `DosageR5R6`, called by `StructuralConverter`
and working on JSON trees like the rest. Both ways of calling get it, and through the
classes the R6 resource then holds a `DosageDetails` of `Dosage.R6`, so § 11's
`site` loss is gone for these four elements. R4 ↔ R6 gets it through R5. A
`Dosage` elsewhere (an extension's value, `ElementDefinition`) keeps the shared
class and the limit of § 10.5 item 3.

### How it is measured

- `round-trip-r6*.tsv` should show every `MedicationRequest`,
  `MedicationDispense`, `MedicationStatement` and `ActivityDefinition` example
  coming back exact both ways, with far fewer of them carried.
- What the examples hold:
  - R5: 92 resources with dosages. 80 give every `dosage` a `sequence`, 12 give
    none, none mix the two, and 3 share a `sequence` between dosages. 4 dosages
    have a `site`, and 10 a `maxDosePer…` (5 per period, 4 per
    administration, 1 per lifetime).
  - R6: 93 `DosageDetails`. 86 have one step and 7 have two or three; 3 steps
    have more than one component. 10 dosages have `safety` and 12 resources
    `renderedInstruction`. None uses `start`, `end`, `count`, `condition` or an
    `Expression`.
- Unit tests for the cases no example has (`DosageR5R6Test`, 13): mixed
  `sequence`, a gap in `sequence`, a non-time `maxDosePerPeriod`
  denominator, two `administration` limits, `step.count`, a `condition`, a
  `site` that is a reference, an `Expression` dose, and the typed classes.

### Decided, and open

1. **No `sequence` at all is one step** (decided 2026-11-29).
2. **Open: `MedicationRequest.effectiveDosePeriod`** (R5, a `Period`) and R6's
   `effectiveTiming[x]` (`Duration`, `Range` or `Period`) look like one
   element. It is carried, since HL7 publishes no map.
