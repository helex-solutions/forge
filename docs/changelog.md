# Forge — Changelog

> **Audience:** anyone upgrading a service to a newer Forge version.
> Breaking changes and migration notes, oldest first. The current version is
> the `version=` line in `gradle.properties`, published as
> `org.helex.forge:<module>:<version>` to GitHub Packages
> (`https://maven.pkg.github.com/helex-solutions/forge`).

## 0.2.0 — hand-written datatypes

**Every FHIR datatype is hand-written; the generator only emits resources.**
Datatypes have factories, helper methods, cross-field invariants via a
`Validatable` interface, and FHIR primitive-extension support via the `Any`
base class.

### Base classes

- **`org.helex.forge.datatype.Any`** — top-of-hierarchy base class.
  Holds a `@JsonIgnore Map<String, Element> notSoPrimitives` side-map and
  a `@JsonAnyGetter` that serialises it as `_birthDate`, `_gender`, etc.
  Every Forge object (datatype, resource) extends this.
- **`org.helex.forge.validation.Validatable`** — single-method interface:
  `List<ValidationError> validate(TerminologyClient tc)`. Hand-written
  classes that carry rules implement it. `ForgeValidator.walk()` discovers
  implementations via `instanceof` and merges the returned errors into
  the overall result with correctly-prefixed paths.
- **`org.helex.forge.util.Lists`** — null-safe chainable list append
  helper. Every `addCoding` / `addLine` / `addGiven` style helper delegates
  to it.
- `Element` extends `Any`, is not abstract (it is the concrete carrier for
  primitive-extension metadata), and has `getExtension(url)` and
  `getExtensions(url)` helpers. `Resource` extends `Any` too.
- `Element.extension`, `DomainResource.extension` and
  `DomainResource.modifierExtension` are `List<Extension>`, with typed
  `addExtension` / `addModifierExtension` helpers.

### Datatypes

All datatypes are hand-written. Each has factories where useful, chainable
add-helpers where applicable, `@ToString` on value-object types, and a
`Validatable.validate()` method on types with real rules.

- **General-purpose and metadata:** Address, Age, Annotation, Attachment,
  Availability, CodeableConcept, CodeableReference, Coding, ContactDetail,
  ContactPoint, Count, DataRequirement, Distance, Dosage, Duration,
  ElementDefinition, Expression, ExtendedContactDetail, Extension,
  HumanName, Identifier, Meta, MonetaryComponent, Money, MoneyQuantity,
  Narrative, ParameterDefinition, Period, Quantity, Range, Ratio,
  RatioRange, Reference, RelatedArtifact, SampledData, Signature,
  SimpleQuantity, Timing, UsageContext, VirtualServiceDetail.
- `Count`, `Distance`, `SimpleQuantity` and `MoneyQuantity` are empty
  subclasses of `Quantity` — the Java subclass expresses the profile.
- `Dosage` has a typed `DoseAndRate` inner class; `Timing` a typed
  `Timing.Repeat`.
- `ElementDefinition` has typed backbone inner classes (`Slicing`,
  `Discriminator`, `Base`, `Type`, `Example`, `Constraint`, `Binding`,
  `Mapping`, `Snapshot`) — complete enough for StructureDefinition storage;
  some deep slicing features are simplified.
- `Contributor`, `TriggerDefinition`, `ProductShelfLife` and
  `MarketingStatus` are not modelled; the generator drops any field that
  references them. (`TriggerDefinition` was added in 0.24.0.)

### Hand-written resources

Resources whose nested structures need typed backbone inner classes:

- **Terminology:** `CodeSystem`, `ValueSet`, `ConceptMap`, `NamingSystem`,
  `TerminologyCapabilities`.
- **Security / audit:** `Provenance`, `Consent`, `AuditEvent`,
  `Permission`.
- **Structural / conformance:** `StructureDefinition`,
  `CapabilityStatement`, `ImplementationGuide`, `SearchParameter`,
  `MessageDefinition`, `OperationDefinition`, `CompartmentDefinition`,
  `StructureMap`, `GraphDefinition`.

### Generator

- `ForgeGenerator` emits resources only (`sd.isResource()`); complex types
  are never emitted.
- `ForgeGenerator.HAND_WRITTEN_TYPES` and `FhirTypeMap.RESOURCE_PACKAGE_TYPES`
  list every hand-written datatype and resource.
- `JavaEmitter` drops fields whose declared type is outside
  `HAND_WRITTEN_TYPES`.

### Breaking changes

- **`Element` is no longer abstract.** If any downstream code checks
  `Class.isAssignableFrom(Element.class) && Modifier.isAbstract(...)`, that
  check breaks.
- **`Element.extension`** type changed from `List<Object>` to
  `List<Extension>`. Any code that stored non-Extension objects in there
  will fail at runtime.
- **`Element.addExtension(Object)`** is now `addExtension(Extension)`
  with a generic self-type return. Callers that relied on the `Object`
  overload must pass real `Extension` instances.
- **`DomainResource.extension` / `modifierExtension`** — same change.
- **Several generated datatypes moved or changed shape.** `Timing.repeat`
  went from opaque `Element` to typed `Timing.Repeat`. `Dosage` moved to
  `org.helex.forge.datatype.Dosage` with a typed `DoseAndRate` inner class.
  `Extension` now has 16 curated `value[x]` slots instead of just `url`.
- **Unmodelled types removed.** `Contributor`, `TriggerDefinition`,
  `ProductShelfLife`, `MarketingStatus`. Any import of these will fail;
  fields that used them are silently dropped by the generator's allow-list.

### Migration checklist

1. **Upgrade the Forge dependency** to `0.2.0` or later in your
   `build.gradle.kts`.
2. **Rebuild.** The compiler will flag any use of the breaking changes
   above.
3. **Replace `List<Object>` extension handling** with typed `Extension`
   instances, or use the new `addExtension(ext)` helper.
4. **If you validated resources manually**, switch to
   `ForgeValidator.validate(value, "module.entity")` — the Validatable
   interface is the new primary rule source.
5. **If you constructed `Identifier(system, value)` etc.** — great, that
   constructor now exists natively (it used to require manual
   `.setSystem(...).setValue(...)` chains).
6. **If you used `Dosage` from somewhere unusual** — its package may have
   moved to `org.helex.forge.datatype`.
7. **Run `./scripts/verify.sh --apply-formatting`** in your own repo to
   catch any spotless differences pulled in by the upgrade.

## R5 knowledge artifacts (0.25.0)

The resources a guideline (CPG) projection is built from are hand-written
R5 classes, replacing the R4-shaped generator output. Each is one class in R5 shape with no R4 variant, typed backbone
inner classes, choice types one field per slot, `@Generated` dropped, a
registration in `ForgeCoreBootstrap` and an entry in
`ForgeGenerator.HAND_WRITTEN_TYPES`, and a round-trip test against trimmed
HL7 R5 spec examples (`src/test/resources/fixtures/`, see `Fixtures`). Spec
invariants are `Validatable` rules.

- **Plans:** `TriggerDefinition` (datatype),
  `PlanDefinition` (`Goal`, `Actor`, `Action` tree with `Condition`,
  `Input`/`Output`, `RelatedAction`, `Participant`, `DynamicValue`),
  `ActivityDefinition`, `Library`. Factories `PlanDefinitionActions`,
  `Libraries`. Invariants cnl-0, pld-0, pld-1, pld-3, pld-4, trd-*.
- **Evidence:** `Evidence` (`VariableDefinition`, `Statistic`
  with `SampleSize` / `AttributeEstimate` / `ModelCharacteristic`,
  `Certainty`), `EvidenceVariable` (recursive `Characteristic`),
  `Citation` (`CitedArtifact` tree), `ArtifactAssessment` (`Content`
  tree). Factories `Evidences` (PICO roles, GRADE certainty), `Citations`
  (DOI / PMID). Invariants cnl-0 and the citeAs[x] / artifact[x] choices.
- **Documents and populations:** `Composition` (`Attester`, `Event`,
  recursive `Section`; `confidentiality` gone), `DocumentReference`
  (context flattened onto the resource, `Attester`, `RelatesTo`,
  `Content.Profile`; `masterIdentifier` / `authenticator` gone), `Group`
  (`membership` replaces `actual`, `Characteristic`, `Member`). Factory
  `Compositions` (document header, sections, the guideline document with
  recommendations and evidence sections). Invariants cmp-1, cmp-2,
  docRef-1, docRef-2 (Forge approximates `resolve()` by the reference's
  declared target type) and the value[x] choices; R5 dropped grp-1.

Fixture trimming, for anyone adding more: narrative and `contained`
removed; date-precision `dateTime`s widened to full timestamps and non-UTC
offsets normalised to `Z` (Forge `dateTime` fields are `OffsetDateTime`
and are written back in UTC); `Attachment.size` dropped (R5 serialises
`integer64` as a JSON string, Forge writes a number). Since 0.32.0 the
`dateTime` widening is no longer needed: `ForgeModule` keeps the text a
`dateTime` came as (partial value, offset, fraction) — see below.

## Wire-model gaps, dates with a precision, R5 generated resources (0.32.0)

Elements a reader of Estonia's national patient index lost with 0.31.0,
and the date types that keep them.

**Read and written now**

- `_field` primitive extensions are read back (`_birthDate`, and the array
  form `_given: [null, {…}]`), by `ForgeModule`.
- A full timestamp leaves with the offset and the fraction it came with
  (`2026-09-30T10:44:40+03:00`, `.000`), while the field is unchanged.
  The value read is still the instant at UTC.
- A partial `birthDate` (`1973`, `1973-02`) no longer fails the read.
- `Observation.effective[x]` / `value[x]`, and every other top-level
  choice element of a generated resource.
- `Patient.communication`, `Patient.link`, `RelatedPerson.communication`
  (typed); `ConceptMap` `sourceScope[x]` / `targetScope[x]` and
  `Target.equivalence`.

**New types** — `FhirDate`, `FhirDateTime`, `DateTimeWithPrecision`,
`DatePrecision`. See `architecture.md` § 4.7.

**Breaking changes**

- `Patient.birthDate`, `RelatedPerson.birthDate`, `Practitioner.birthDate`,
  `Person.birthDate`: `LocalDate` → `FhirDate`
  (`FhirDate.of(localDate)`, `getBirthDate().toLocalDate()`). A time in a
  birth date (`1973-02-10T00:00:00`) is now refused.
- `Patient.deceasedDateTime`: `OffsetDateTime` → `FhirDateTime`
  (`FhirDateTime.of(instant)`, `toOffsetDateTime()`). The text travels
  with the value, so the hand-copied `setPrimitiveText` for it goes away.
- `RelatedPerson.communication`: `List<BackboneElement>` →
  `List<RelatedPerson.Communication>`.
- `Any.getPrimitiveElementsJackson()` returns `Map<String, Object>`.
- **The generated resources are R5.** They were R4 for every resource R4
  has. Fields renamed or removed in resources Forge registers or
  HelexEMR stores:
  - `Medication`: `form` → `doseForm`, `manufacturer` →
    `marketingAuthorizationHolder`, `amount` → `totalVolume`. JSON stored
    under the old names loses those elements on read.
  - `Encounter`: `statusHistory`, `classHistory`, `hospitalization`,
    `period`, `reasonCode`, `reasonReference` gone; `actualPeriod`,
    `admission`, `reason`, `plannedStartDate` … added.
  - `EpisodeOfCare`: `team` → `careTeam`. `HealthcareService`:
    `availableTime` / `notAvailable` / `availabilityExceptions` →
    `availability`, `telecom` → `contact`. `Condition`: `recorder` /
    `asserter` → `participant`.
  - Removed, because R5 has no such resource: `CatalogEntry`,
    `DeviceUseStatement`, `DocumentManifest`, `EffectEvidenceSynthesis`,
    `Media`, the `MedicinalProduct*` family, `RequestGroup`,
    `ResearchDefinition`, `ResearchElementDefinition`,
    `RiskEvidenceSynthesis`, `SubstanceSpecification`; and four that came
    from an R6 draft: `DeviceAlert`, `InsuranceProduct`,
    `MedicalProductOfHumanOrigin`, `Observationvitalsignsbase`.

**Fixtures.** The `ee-mpi` examples are the IG's own files, byte for byte,
and every one of them now comes back whole — no element has to be named
as "not modelled".


## 1.0.1 — licence notices in every jar

No API change. Every jar (main and sources) now carries `META-INF/LICENSE` and
`META-INF/NOTICE`. The new root [`NOTICE`](../NOTICE) lists the third-party
material Forge redistributes (HL7® FHIR® definitions, HL7 V3 / CDA® R2
schemas, Estonian national schemas and samples) with their terms, and the
terminologies that need their own licences. Pull requests from forks run CI on
GitHub-hosted runners instead of the self-hosted ones.

## Unreleased — a second FHIR release for two types

No version bump yet. Nothing that compiled stops compiling, but **one
thing that was read is now refused** (the first point). These are the first
steps of [`release-conversion.md`](release-conversion.md).

- **Breaking: an R4 resource read as R5 can now fail where it used to lose
  silently.** The generated classes keep elements named like a Java keyword
  (below), so `Encounter` has `class` — in its R5 type, a list of
  `CodeableConcept`. An R4 Encounter has one `Coding` there, and
  `readResource(json)` / `fromJson(json, Encounter.class)` of it now fails
  at `class`; before, `class` was passed over together with
  `statusHistory`, `period`, `hospitalization` and the other elements R5
  has not. The same holds for an R4 `Coverage` (`class.value` is a string
  in R4 and an `Identifier` in R5), also where it is contained in a Claim.
  `class` is mandatory in an R4 Encounter, so this is every valid one.
  **Migration:** read an R4
  Encounter with `readResource(json, FhirVersion.R4)` or into
  `Encounter.R4`. No other type has an R4 class yet; a consumer that reads
  R4 Coverage into Forge classes should say so before upgrading.

- **`Patient.R4` and `Encounter.R4`** — the R4 shapes of the two types, as
  classes nested in the R5-shaped ones. `Patient.R4` is an empty subclass of
  `Patient`. `Encounter.R4` is a class of its own (R4's `statusHistory`,
  `classHistory`, `hospitalization`, `period`, `reasonCode`, …) and **not**
  an `Encounter`.
- **`ForgeMapper.readResource(json, FhirVersion)`** reads a resource and
  what it contains into the class of that release where the type has one.
  `readResource(json)` reads the type's own class as before.
  `fromJson(json, Encounter.R4.class)` reads what it contains in R4 too. A
  consumer's own mapper gets the same with the reader attribute
  `ForgeModule.FHIR_VERSION`. `ForgeVersionRegistry.releaseClass` /
  `releaseOf` say which class is a release class; `getVersionClass` may now
  return a class that is not a subclass of its argument (`Encounter.R4`).
- **`@TypeForged.fhirVersion`**, set on a release class.
- **Elements named like a Java keyword are no longer dropped** by the
  generator. Twelve generated resources gain fields: `Encounter`,
  `EncounterHistory`, `Appointment`, `SubstancePolymer` and
  `SubstanceSourceMaterial` get `class_`, `Coverage` a `class_` backbone
  (`Coverage.CoverageClass`), `Task`, `Transport` and `Ingredient` `for_`,
  `RegulatedAuthorization` `case_`, `TestScript` and `TestReport`
  `assert_`. Each is written and read under its FHIR name (`class`). JSON
  that carried these elements was passed over on read before and is kept
  now; a JSONB row written by an older Forge simply has no such member.
- **Element order honours `@JsonProperty`**: `ElementDefinition.short` and
  `Citation…abstract` were written after every other element, because the
  order was looked up by the field's name (`short_`, `abstractText`). They
  are written in their FHIR position now.
- **Conversion between R4 and R5 for Patient and Encounter** —
  `org.helex.forge.convert.ReleaseConverter.convert(resource, source,
  target, report)`, with `PatientR4R5` and `EncounterR4R5` behind it. An
  element the other release has not is carried as a cross-version
  extension — HL7's own where HL7 defines one — and put back on the way
  home; a
  `ConversionReport` says what was carried, approximated or dropped, and
  `refuseLoss()` turns a drop into a `ConversionException`. A type without
  a converter is refused by name, also when it is contained. The result
  shares nothing with the source.
- **`Extension.valueCodeableReference` and `Extension.valuePositiveInt`** —
  two more of the types `value[x]` allows. An extension that carried either
  was read without it before.
- **`forge-gen`**: `--release R4=<definitions>` nests the R4 shape, for the
  types `--release-types` names; `--version` is checked against the
  definitions; a run lists the elements its classes will not hold.

## Unreleased — forge-core is country-neutral; Estonia moves to forge-ee

**Module moves:** `forge-cda`, `forge-exchange` and the five registry X-Road
modules (`forge-xroad-kirst`, `-rets`, `-tam`, `-rr`, `-ravimiregister`) →
`forge-ee`; `forge-cda-xsl` → `forge-ee-xsl`. `forge-xroad`, the wearable
modules, `forge-definitions-r5` and the generators are unchanged.

- **`org.helex.forge:forge-ee`** — one jar for everything Estonian, on
  `forge-core` and `forge-xroad` (both `api`). The merged modules keep their
  Java packages (`org.helex.forge.cda`, `org.helex.forge.exchange`,
  `org.helex.forge.xroad.kirst`, …) and their classpath resources (CDA
  schemas, wire and exchange conformance) at the same paths: only the Maven
  coordinates change. Replace each of the seven old coordinates with
  `org.helex.forge:forge-ee`.
- **`org.helex.forge:forge-ee-xsl`** — the former `forge-cda-xsl`, same
  package (`org.helex.forge.cda.xsl`), now on top of `forge-ee`.
- **The Estonian base and MPI IG registrations left `forge-core`.**
  `ForgeCoreBootstrap.init()` registers no `https://fhir.ee/...` URL of its
  own. It now loads every `org.helex.forge.registry.ForgeBootstrapContribution`
  declared in `META-INF/services` with `ServiceLoader`, after its own
  registrations, once per `init()` and under its lock; `forge-ee`
  declares `org.helex.forge.ee.EeBootstrap`, which registers the EE base
  extensions, the EE base and MPI profile URLs and the Ester qualitative
  vocabulary. With `forge-ee` on the classpath `init()` registers exactly
  what it did before; nothing else is to be called.
- **The six EE base extensions moved package**:
  `org.helex.forge.extension.ee.Ee*Extension` →
  `org.helex.forge.ee.extension.Ee*Extension` (in `forge-ee`; one package is
  never split across two jars). Change the imports.
- **`ReferenceRangeParser`** codes qualitative results through registered
  `QualitativeResultVocabulary` entries
  (`ReferenceRangeParser.registerQualitativeVocabulary`). `forge-core` ships
  none, so without `forge-ee` a qualitative expression such as `neg` is kept
  as `kind=text`; `forge-ee` registers the Ester vocabulary (same words, same
  SNOMED CT codes, same fallback system as before) from `EeBootstrap`, so
  call `ForgeCoreBootstrap.init()` before parsing.
- **`ForgeUrls.getUrl(Patient.class)`** and the other profiled base
  classes return the HL7 base URL with `forge-core` alone. `forge-ee`'s
  profile registrations still run last, so with it present the reverse
  lookup is what it was.
- **`forge-gen`**: `--emit-extensions --extension-package
  org.helex.forge.ee.extension` writes to `forge-ee/src/main/java` by
  default; the EE extensions are no longer in `HAND_WRITTEN_TYPES`.

## Unreleased — forge-model and forge-hl7-extensions split out of forge-core

**Module moves:** `org.helex.forge.datatype`, `org.helex.forge.util` and the
validation annotations and types → **`forge-model`**; the HL7 standard
extensions (`org.helex.forge.extension.hl7`) → **`forge-hl7-extensions`**.
Every package keeps its name; only `ForgeValidator` moves package.

- **`org.helex.forge:forge-model`** — the datatypes, `Lists`, and
  `@TypeForged`, `@ForgeBinding`, `@ForgePattern`, `@ForgeRequired`,
  `BindingStrength`, `Validatable`, `ValidationError`, `ForgeDescriptor`,
  `TerminologyClient`. Its only runtime dependency is `jackson-annotations`
  (~120 KB). `forge-core` depends on it via `api`, so a consumer of
  `forge-core` changes nothing; a library that only stores or passes
  datatypes can depend on `forge-model` alone.
- **`ForgeValidator`** moved from `org.helex.forge.validation` to
  **`org.helex.forge.validator`** (still in `forge-core`): it reads the
  `ForgeRegistry`, and one package is never split across two jars. Change
  the import; the class is unchanged.
- **`org.helex.forge:forge-hl7-extensions`** — the 631 generated HL7
  extension classes, same package. `HL7ExtensionsBootstrap` (now
  `org.helex.forge.extension.hl7`, public) registers them as a
  `ForgeBootstrapContribution` declared in `META-INF/services`, so with the
  jar on the classpath `ForgeCoreBootstrap.init()` registers what it did
  before. Without it `forge-core` registers no HL7 extension: a resource
  keeps such an extension as a generic `Extension`, and
  `ForgeUrls.getClass(url)` finds no class for it. A module that imports an
  `org.helex.forge.extension.hl7` class, or looks one up by URL, adds
  `org.helex.forge:forge-hl7-extensions`.
- **`ForgeUrls`** lookups are otherwise unchanged: no HL7 extension URL or
  class is also a core or `forge-ee` one, so the HL7 registrations running
  as a contribution instead of inside `init()` changes no result.
- **`forge-wearable`** depends on `forge-model` instead of `forge-core`.
- **`forge-gen`**: `--emit-extensions --extension-package
  org.helex.forge.extension.hl7` writes to `forge-hl7-extensions/src/main/java`
  by default. `forge-definitions-r5` reads the HL7 extension sources from
  `forge-hl7-extensions`.

## 1.0.6 — R4 classes for every type, and conversion for every type both releases have

The rest of [`release-conversion.md`](release-conversion.md)
(issue `helex-solutions/forge#6`), on top of 1.0.4.

- **Breaking: `readResource(json, FhirVersion.R4)` returns the R4 class for
  every type R4 and R5 both have**, not for Patient and Encounter only.
  All 126 such types have an `X.R4` now. For 112 of them it is a class of
  its own and **not** an `X`: an R4 `Bundle` read this way is a
  `Bundle.R4`, an R4 `Observation` an `Observation.R4`, and a cast to
  `Bundle` or `Observation` fails. For the 14 whose shape R4 and R5 share
  (or where R4 only adds) it is a subclass, as `Patient.R4` is.
  **Migration:** a caller that read R4 with the release named and used the
  result as the R5-shaped class reads without the release
  (`readResource(json)`, lossy for R4 as it always was) or uses `X.R4`.
  `readResource(json)` and `fromJson(json, X.class)` are unchanged.
- **Breaking: `TestScript.test.action`, `TestScript.teardown.action`,
  `TestReport.test.action` and `TestReport.teardown.action`** are lists of
  a typed `Action` now, not of `BackboneElement`. They are elements FHIR
  defines by reference to another element, which the generator used to
  leave untyped or leave out altogether. The other elements of that kind
  are additions: `Observation.component.referenceRange`,
  `Contract.term.group`, `QuestionnaireResponse.item.item` and
  `item.answer.item`, the nested `adjudication` of `Claim`, `ClaimResponse`
  and `ExplanationOfBenefit`, and more — a run of `forge-gen` no longer
  lists any as left out.
- **The R4 shape of a hand-written resource** (`Location.R4`,
  `Organization.R4`, `Bundle.R4`, `ValueSet.R4`, … 34 of them) is the class
  `forge-gen` prints for it, pasted at the end of the hand-written file
  between two marker lines by `scripts/generators/paste-release-classes.py`.
  The hand-written part of those files is untouched.
- **`Extension` has a field for every type `value[x]` allows** that Forge
  has a class for — 54 where it had 25: `valueHumanName`, `valueAddress`,
  `valueContactPoint`, `valueTiming`, `valueDosage`, `valueAnnotation`,
  `valueMarkdown`, `valueInstant`, `valueInteger64` and the rest. An
  extension with such a value was read without it before, and nothing said
  so.
- **`ReleaseConverter` converts every resource type both releases have.**
  Where no converter is written for the type (all but `Patient` and
  `Encounter`), it converts by the shapes of the two releases: an element
  both have is copied, one the other release holds under another name or
  in another type is renamed or rewrapped, a code of a required binding is
  translated, and everything else is carried as a cross-version extension
  and put back on the way home. `ReleaseConverter.converts(type)` is
  therefore `true` for every one of those types (under either name for the
  two R5 renamed, `DeviceUseStatement` and `RequestGroup`), and "No
  converter for X" is no longer thrown; a type the other release has not is refused as "R4 has no
  resource type X".
- **`ReleaseConverter.convert(String json, source, target, report)`** —
  JSON in, JSON out, with no Forge class in between except for the types
  with a converter of their own. Nothing is limited by what a class holds.
- **Breaking: `Dosage.asNeededFor` is a `List<CodeableConcept>`** (R5 has
  it 0..*; one `CodeableConcept` made 15 examples unreadable), and
  **`ElementDefinition.orderMeaning` a `String`** (it was a `BigDecimal`,
  which no R5 value of it is). `ElementDefinition.condition` is new, and
  `StructureDefinition.abstract` and `ValueSet…abstract` are read and
  written under that name; they were written as `abstract_` and never read.
- **`ForgeMapper.strict()` and `readResourceStrict(json, release)`** — the
  mapper with one difference: an element no field takes is an error that
  names it. Opt-in; `instance()` and `readResource` are as tolerant as
  they were.
- **`ConversionReport.Kind.ABSENT`** and `ConversionReport.complete()` — an
  element the target release requires and the resource had nothing for. A
  converter does not make a value up; it says the result is not complete.
  Code that switches over `Kind` gets a fourth case.
- **What a class does not hold is reported.** Converting between classes,
  an element of the converted resource that the target class has no field
  for is a `DROPPED` line (and an exception under `refuseLoss()`), not a
  silent loss.
- **`forge-gen --shapes`, `--renames`, `--codes`** write the tables the
  converter reads (`forge-core/src/main/resources/org/helex/forge/convert/`):
  the shape of every type of a release from its StructureDefinitions, the
  elements R5 holds under another name from the element maps of HL7's two
  cross-version packages, and the codes that differ from their concept
  maps. `docs/architecture.md` § 6.3 has the commands.

## 1.0.6 — every element of R5 in the classes, R4 datatypes, Basic

What was left of issue `helex-solutions/forge#6`
([`release-conversion.md`](release-conversion.md) § 10.6).

- **The classes hold every element of R5.** `./gradlew
  :forge-core:modelCoverage -Prelease=R5|R4` compares each Forge class with
  the shape of its type and writes `docs/corpus/model-coverage-r5.tsv` /
  `-r4.tsv`. It found 517 elements of R5 in 30 types the classes did not
  hold as R5 defines them; it finds none now. Added, among others: the
  publication elements (`versionAlgorithm[x]`, `copyrightLabel`,
  `approvalDate`, `author`, `effectivePeriod`, …) of the conformance and
  terminology resources; `CapabilityStatement.rest.security`, `messaging`,
  `document`; `TerminologyCapabilities.codeSystem`, `expansion` and the
  rest; `OperationDefinition.parameter.scope`; `ConceptMap.property`,
  `group.unmapped`; `StructureMap.group.rule.source` / `target`;
  `Location.contact`, `hoursOfOperation`, `virtualService`;
  `PractitionerRole.contact`, `availability`; `Practitioner.deceased[x]`;
  `Attachment.height`, `width`, `frames`, `duration`, `pages`;
  `ElementDefinition.maxLength`, `mustHaveValue`, `valueAlternatives`, and
  its `defaultValue[x]`, `fixed[x]`, `pattern[x]`, `example.value[x]`,
  `minValue[x]`, `maxValue[x]` for every type R4 or R5 allows; every
  `Parameters.parameter.value[x]`. Every nested class of those resources
  that stood for a backbone element extends `BackboneElement` now (it can
  hold `modifierExtension`).
- **New datatypes:** `MarketingStatus`, `ProductShelfLife` (both
  releases), and R4's `Contributor`, `ProdCharacteristic`,
  `SubstanceAmount`, `Population`. The generated resources that hold them
  have the fields now (`marketingStatus`, `shelfLifeStorage`, `amount`, …).
- **`Dosage.R4`, `RelatedArtifact.R4`, `SampledData.R4`** — the R4 shape of
  the three datatypes one class cannot hold for both releases, nested and
  not subclasses. The R4 class of a resource holds them in those fields
  (`MedicationRequest.R4.dosageInstruction` is a `List<Dosage.R4>`).
- **`DeviceUsage.R4` and `RequestOrchestration.R4`**, read from and written
  as R4's `DeviceUseStatement` and `RequestGroup`.
- **A type one release has not is converted** as HL7's cross-version
  packages place it: a `Basic` under the profile they give it, its other
  elements in cross-version extensions, and back. Seven types HL7 places as
  another type by meaning (`Media` as `DocumentReference`, …) are still
  refused, now with a message that says so.
- **R4's `xCode` and `xReference` and R5's `CodeableReference` `x`** are
  converted into each other where HL7's maps join them (34 R4 elements into
  18 R5 ones; `reasonCode` and `reasonReference` into `reason`), not
  carried. `forge-gen --renames` writes those as `joined` lines.
- **Breaking: `writeResource` writes an `integer64` as a JSON string for an
  R5 resource** (`"size": "12345"`), as R5 does; a number for an R4
  resource. `toJson` writes the number, and both are read.
- **A list of `dateTime`** (`Timing.event`, `Consent.verification.verificationDate`,
  `Permission.date`) is read leniently as a single one is, and written back
  as it came.
- **`MolecularSequence.quality.fScore`**, `roc.fMeasure` and
  `SubstanceProtein`'s `nTerminalModification` and its like are read and
  written under their own names; they were `fscore`, `fmeasure`, … The
  generator names a field of that form with `@JsonProperty`.
- **Breaking, retyped fields.** HelexEMR's code uses none of them (it uses
  `Practitioner` and `ConceptMap`, not these fields). JSON stored in the
  old shape — a `Practitioner.communication` of plain `CodeableConcept`s,
  R4's shape — no longer reads into the class:
  - `AuditEvent.category`: `List<Coding>` → `List<CodeableConcept>`;
    `AuditEvent.outcome`: `CodeableConcept` → `AuditEvent.Outcome` (`code`,
    `detail`); `AuditEvent.Agent.networkCodeableConcept` removed (R5 has
    `networkReference`, `networkUri`, `networkString`);
    `AuditEvent.Detail.type`: `String` → `CodeableConcept`.
  - `Consent.Provision.expression`: `String` → `Expression`.
  - `Permission.Justification.basis`: `List<Reference>` →
    `List<CodeableConcept>`; `evidence`: `List<CodeableConcept>` →
    `List<Reference>`; `Permission.Rule.limit`: `List<Coding>` →
    `List<CodeableConcept>`; `Permission.RuleData.period`: `Period` →
    `List<Period>`; `Permission.RuleData.expression`: the nested
    `Permission.Expression` (removed) → the datatype `Expression`.
  - `Provenance.authorization`: `List<CodeableConcept>` →
    `List<CodeableReference>`.
  - `Practitioner.communication`: `List<CodeableConcept>` →
    `List<Practitioner.Communication>` (`language`, `preferred`).
  - `ValueSet.Parameter.valueDateTime`: `Period` → `OffsetDateTime`.
  - `ConceptMap.DependsOn.valueCoding`: `String` → `Coding`;
    `valueQuantity`: `String` → `Quantity`; `valueBoolean`: `String` →
    `Boolean`.
  - `TerminologyCapabilities.software` and `implementation`: `String` →
    `TerminologyCapabilities.Software` / `Implementation`.
  - `ImplementationGuide.DefinitionParameter.code`: `String` → `Coding`.
  - `StructureMap.imports` → `import_` (JSON `import`; it was written as
    `imports`); `StructureMap.Group.extends_` is JSON `extends` (it was
    `extends_`).
  - `DataRequirement.subjectReference`: `String` → `Reference`.

## 1.1.0 — an abstract class per type, a class per release, R6

**Source-incompatible.** A minor version, but code that builds a resource or reads an element one
release lacks must name a release; see "What a consumer changes" below. The wire form is unchanged:
every R4 and R5 example reads and writes as it did in 1.0.6.

**The classes of a type are its releases'.** A generated resource's own class, `Observation`, is now
abstract and holds only the elements R4, R5 and R6 (`hl7.fhir.r6.core#6.0.0-snapshot1`) all have
under the same name, cardinality and Java type. `Observation.R4`, `.R5` and `.R6` extend it and hold
the rest of their release: an element one release lacks, or has as another type. An object's class
is its release, and every release's object is an `Observation`. This settles
`release-conversion.md` § 9, questions 1 and 2. Measured on HL7's examples, nothing changes: every
table of `docs/corpus/` is the same as in 1.0.6.

The 178 generated resources came first; the 40 hand-written ones (`Patient`, `Bundle`,
`Composition`, …) followed, with their factories and rules; then R6's datatypes and its one new
resource type. HL7's R6 examples (`hl7.fhir.r6.examples#6.0.0-snapshot1`, 2 321 of 119 types) all
read and write unchanged (`docs/corpus/read-write-r6.tsv`).

### R6's datatypes

- **New:** `DosageCondition`, `DosageDetails`, `DosageSafety`, `RelativeTime` (`forge-model`), which
  R6's resources hold (`MedicationRequest.R6.dosageInstruction` is a `DosageDetails`); and the resource
  `DeviceAlert`, which only R6 has (`DeviceAlert.R6`).
- **`Dosage.R6`**, a class of its own beside `Dosage.R4`: R6's `site` is a `CodeableReference`, a
  `doseAndRate` may be an `Expression`, and the dose limits are in `safety`.
- **The rest is one class for all releases**, which gains what R6 adds: `Availability.period`,
  `DataRequirement.valueFilter.value[x]`'s new types, `Timing.repeat.startOffset` / `endOffset`,
  `RelatedArtifact.url` (R4's too), `UsageContext.valueCanonical`, a `…VirtualServiceDetail` on
  `Extension` and `ElementDefinition`, `ElementDefinition.binding.additional.key`. What R6 drops
  (`TriggerDefinition.timingReference`, `Contributor`) stays for R4 and R5.

### Conversion to and from R6

- **`ReleaseConverter.convert` takes R5 ↔ R6**, by the two releases' shapes, and R4 ↔ R6 through R5.
  HL7 publishes no maps between R5 and R6, so nothing is renamed: an element the other release has
  not goes in an extension (`http://hl7.org/fhir/6.0/StructureDefinition/extension-…` for R6's) and
  comes back. A type only one of the two has is refused by name, not placed as `Basic`.
  `converts(type, R5, R6)` says which.
- **Measured** (`docs/corpus/round-trip-r6*.tsv`): R5 → R6 → R5 2 748 of 2 749 examples (JSON) and
  2 744 (between classes); R6 → R5 → R6 2 320 of 2 320 both ways. What does not come back is in
  `release-conversion.md` § 11.

### forge-definitions-r6

- **New module `org.helex.forge:forge-definitions-r6`:** the R6 counterpart of `forge-definitions-r5`,
  297 conformance resources (5.9 MB) of `hl7.fhir.r6.core#6.0.0-snapshot1` reachable from the 50 roots
  R6 has of R5's 58, at `org/helex/forge/definitions/r6/` with an `index.txt`. No HL7 extensions and no
  cross-version extensions: HL7 publishes neither for R6 yet. See `docs/r6-base-definitions.md`.
- The generator is now `scripts/generators/gen-base-definitions.py` (was `gen-r5-base-definitions.py`);
  it writes both modules.

### What a consumer changes

`scripts/migrate-to-release-classes.py <forge resource sources> <your code>` makes the mechanical
part of the change below; review what it rewrites, and keep a release-neutral type where code is meant
for any release.

- **`new Observation()` no longer compiles.** Name the release: `new Observation.R5()`. The same
  goes for a backbone shared in part: `new Observation.R5.Component()`.
- **An element that is not in every release, or not of one type in all, is on the release's
  class.** Examples: `Observation.bodyStructure` (one `Reference` in R5, a list of
  `CodeableReference` in R6), `Encounter.class`, `Observation.instantiatesCanonical`. Use
  `Observation.R5` where the code reads or writes such an element.
- **A backbone every release has with other children is shared in part.** The abstract class
  declares an abstract getter: `List<? extends ReferenceRange> getReferenceRange()` reads on any
  release. The setter is on the release's class.
- **Setters inherited from the abstract class return the release's class.** So a chain goes on:
  `new Encounter.R5.Participant().setType(…).setActor(…)`.
- **Reading with no release reads R5.** That covers `readResource(json)`, `fromJson(json,
  Observation.class)` and a field declared as `Observation`; each gives an `Observation.R5`.
  `readResource(json, FhirVersion.R6)` gives an `Observation.R6`.
- **A type's name is `ForgeMapper.resourceTypeOf(resource)`,** not `getClass().getSimpleName()`,
  which for `Observation.R5` is `"R5"`.
- **JSON element order** is the release's. Each release class names it in `@ElementOrder`
  (`forge-model`, `org.helex.forge.validation`), since its fields are split between two classes.
- **A mapper without `ForgeModule` cannot make an abstract class.** `new ObjectMapper().readValue(json,
  Patient.class)` fails; name `Patient.R5.class`. `ForgeMapper` reads `Patient.class` as R5.
- **Fluent helpers return the release's class** on a release's object, as the setters do
  (`new Library.R5().addContent(…)` is a `Library.R5`).
- **A descriptor registered for `Patient`** (`ForgeRegistry.register`) applies to `Patient.R4`, `.R5`
  and `.R6`; one registered for a release's class wins for that release.
- **Rules that read an element of one release are on that release's class:** `PlanDefinition`'s
  cnl-0, pld-0, pld-1, pld-3 and pld-4, `Composition.Section`'s cmp-1 and cmp-2, and the rules of
  `Evidence`, `ArtifactAssessment` and `DocumentReference` are R5's. `Composition`'s `versionAlgorithm[x]` rule is gone with the element (below).
- **Backbones by the names the definitions give them.** Where a hand-written type held them flat
  under its own names, they are now nested as `forge-gen` names them: `ConceptMap.SourceElement` →
  `ConceptMap.R5.Group.Element`; `CapabilityStatement.ResourceItem` → `….Rest.Resource`;
  `ImplementationGuide.DefinitionResource`, `DefinitionPage`, `DefinitionParameter`,
  `ManifestResource` → `….Definition.Resource`, `.Page`, `.Parameter`, `….Manifest.Resource`;
  `PlanDefinition.Condition`, `DynamicValue` → `PlanDefinition.Action.Condition`, `.DynamicValue`, and
  `PlanDefinition.RelatedAction`, `Participant`, `Input`, `Output` → `PlanDefinition.R5.Action.…`.
- **Elements no R5 shape has are gone from R5's class:** what hand-written classes kept of R4
  (`ConceptMap.sourceUri` / `sourceCanonical` / `targetUri` / `targetCanonical`,
  `ConceptMap.group.sourceVersion` / `targetVersion`, `CompartmentDefinition.jurisdiction`,
  `GraphDefinition.profile`, `PractitionerRole.telecom`, `Parameters.parameter.valueContributor`) is on
  the R4 class only, and `Composition.versionAlgorithm[x]`, which no release has, is gone.

## 1.1.1 — R5's `Dosage[]` and R6's `DosageDetails`

- **Restructured, not carried.** R6 replaces a resource's list of `Dosage` with one `DosageDetails`
  in `MedicationRequest`, `MedicationDispense`, `MedicationStatement` and `ActivityDefinition` (which
  R6 also renames `dosage` to `dosageInstruction`). `ReleaseConverter` now converts between the two:
  - R5's `Dosage.sequence` is R6's `step`: the dosages of one `sequence` are one step's components,
    and no `sequence` at all is one step;
  - `maxDosePerPeriod`, `maxDosePerAdministration` and `maxDosePerLifetime` are `safety.doseLimit`
    of scope `period`, `administration` and `lifetime`;
  - R5's `site` is the `concept` of R6's;
  - `renderedDosageInstruction` is `DosageDetails.renderedInstruction`.

  A part that cannot be said exactly in the other release (a step's `start`, `end` or `count`, a
  `condition`, a second limit per administration, a `site` that is a reference) is carried as before,
  and comes back. See `release-conversion.md` § 12.
- **Measured:** between classes, R5 → R6 → R5 is now 2 748 of 2 749 (was 2 744). The four examples
  whose dosage `site` was lost in a shared `Extension` come back, and only the accepted
  `Bundle.signature` loss remains (§ 11). R4 ↔ R5 is unchanged.

## 1.1.2 — Terviseamet (`tam`) records measured against ee-test

The `org.helex.forge.xroad.tam` records were checked against the live `ee-test/GOV/70008799/tam`
subsystem and its published WSDL (2026-12-03). Wire form unchanged elsewhere.

- **`Tvi02DetailRequest.byIsikukood` fills `autoriteet`.** It sent an empty `autoriteet`, which TAM
  answers with `veakood 12 "Puudub teenuse argument"`. It now sends `liik=isikukood`, `autoriteet=EE`
  (the WSDL's documented values; constants `LIIK_ISIKUKOOD`, `AUTORITEET_EE`).
- **`Tvi01KoodiloendRequest` has the WSDL's shape — source-incompatible.** The three `String` / empty
  fields become `IsikKuulubOskusgruppidesse` (`IsikKuulubGruppi[]` → `oskusGrupid/oskusGrupp[]`,
  optional `ajavahemikAlates` / `ajavahemikKuni`), `IsikOmabMuudatust` (`muudatusedAlates`,
  `muudatusedKuni`) and `Valjundisoov`; build it with `Tvi01KoodiloendRequest.inGroups(groups, from, to)`.
  Null parts are left out instead of being written as empty elements. **What the service is:** despite
  its name, `tvi01koodiloend` returns the personal codes of health-care persons who hold a skill code of
  the given groups (e.g. `K11`), not a reference code list.
- **New `tto18.Tto18TeenusepakkujadRequest` / `Response`.** A provider's licensed services and service
  places over a period (`alates`, `kuni`, optional `tto`) — an Organization-scope service, not the
  practitioner record.
- **New `tht.TervishoiutootajamuudatusRequest` / `Response`.** The health-care workers whose register
  entry changed in a period, each with personal code, name, registration number, profession,
  specialities and workplaces; change-type constants on the request.

## 1.2.0 — the Estonian layer in its own repository

**No API or behaviour change from 1.1.2.** `forge-ee`, `forge-ee-xsl`, `forge-xroad` and
`forge-ig-gen` (with the `forge-ig/` logical models) are now developed and published from
`helex-solutions/forge-ee`, under the same coordinates and Java packages; their 1.2.0 builds on the
modules of this repository at 1.2.0. A consumer changes nothing but the version. This repository
starts a new history: a checkout of the old one must be cloned again rather than pulled.
