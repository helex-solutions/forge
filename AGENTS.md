# Forge — AI Assistant Rules

Forge is an independent FHIR model library used by HelexEMR.

Forge docs live in `docs/`:
- `docs/architecture.md` — detailed architecture reference
- `docs/how-to.md` — how to add a new FHIR model
- `docs/validation.md` — how phase-1 validation works end-to-end
- `docs/ide-setup.md` — IDE onboarding
- `docs/executive-summary.md` — C-level framing
- `docs/changelog.md` — breaking changes per version
- `docs/release-conversion.md` — design of classes per FHIR release and of
  conversion between releases. Where a release's shape lives (its § 9,
  questions 1 and 2) was decided on 2026-11-28: an abstract class per type and
  a class per release (below)

Read those documents before making architectural decisions. Do not invent
new method names, packages, or types that contradict the docs — discuss
first.

## Git workflow

- Feature branches + PR. Never commit directly to `main`.
- Branch naming: `feature/{topic}`, `fix/{topic}`, `docs/{topic}`.
- Commit messages describe the *why*. No `Co-Authored-By` lines — no AI
  attribution on commits.
- Open PRs with `gh pr create`. Title under 70 chars.

## Architecture invariants

- **Group / packages:** `org.helex.forge` (artifact group), Java package
  root `org.helex.forge`.
- **No HAPI FHIR dependency** anywhere in this repo.
- **No Spring Boot, no Spring JDBC, no JPA, no Hibernate** in `forge-core`.
  Plain POJOs + Jackson only.
- **`forge-model` depends on `jackson-annotations` only.** It holds
  `org.helex.forge.datatype`, `org.helex.forge.util` and the annotations and
  types of `org.helex.forge.validation`; `forge-core` depends on it via `api`.
  A class there that would need jackson-databind, the registry or a resource
  belongs in `forge-core` instead — which is why `ForgeValidator`, the one
  validation class that reads the registry, is `org.helex.forge.validator`
  in `forge-core`.
- **The HL7 standard extensions are `forge-hl7-extensions`**
  (`org.helex.forge.extension.hl7`, generated, registered by its
  `HL7ExtensionsBootstrap` contribution). `forge-core` registers none of
  them; the extension base classes (`ExtensionModel`, `UnknownExtension`) and
  the HelexEMR extensions stay in `forge-core`.
- **No `org.helex.commons:*` dependency** anywhere in this repo. The JSONB
  persistence bridge (formerly `forge-anvil`) now lives in commons as
  `org.helex.commons:commons-anvil` (`org.helex.commons.anvil`).
- **`forge-core` is country-neutral.** Nothing of a national IG goes in it:
  no `https://fhir.ee/...` registration, no national extension class, no
  national code system. Everything Estonian lives in **`forge-ee`**, in the
  separate repository `helex-solutions/forge-ee`, and is registered through `ForgeBootstrapContribution`
  (`META-INF/services`), which `ForgeCoreBootstrap.init()` loads with
  `ServiceLoader` after its own registrations. A package is never split
  across two jars: forge-ee's own classes are under `org.helex.forge.ee`,
  and each of forge-model, forge-core and forge-hl7-extensions owns its
  packages whole.
  `forge-ee-xsl`, `forge-xroad` and `forge-ig-gen` moved there with it in 1.2.0.
- **`forge-gen`** is a standalone CLI. It must not be required at runtime
  by other modules.
- **Multi-version FHIR:** an abstract class per type + an `.R4` / `.R5` / `.R6`
  inner subclass per release that has it. The abstract class holds only the
  elements every release has under the same name, cardinality and Java type;
  each release class holds the rest of its release. Decided 2026-11-28
  (`docs/release-conversion.md` § 9, questions 1 and 2), for generated and
  hand-written resources alike.
- **All datatypes are hand-written.** The generator emits **only**
  resources — never complex types.
- **Hand-written resources** are clinical core (`Patient`, `Practitioner`,
  `PractitionerRole`, `Organization`, `Location`, `RelatedPerson`) plus
  terminology, security and conformance resources (18 classes).
- **Wire-format containers** (`Bundle`, `OperationOutcome`, `Parameters`)
  are hand-written too, so `entry` / `issue` / `parameter` are typed.
- **Nested resources, kept `dateTime` text and primitive extensions on read
  live in `ForgeModule`** (Jackson 3), never in annotations on the models:
  a value declared as the abstract `Resource` is read and written by
  `resourceType`; a `dateTime` in an `OffsetDateTime` field keeps the text
  it came as (a partial value, an offset, a fraction) while the field is
  unchanged; `_field` companions are read into `Any`'s side maps.
  `ForgeMapper.toJson` still writes a top-level resource *without*
  `resourceType`; `readResource` / `writeResource` are the wire form. A consumer's mapper without `ForgeModule` must see no change — do not add
  `@JsonTypeInfo` / `@JsonSubTypes` to `Resource` or to shared fields.
- **Dates that keep their precision** are three additional types, used
  only where the precision is part of the fact — never a blanket
  replacement for `LocalDate` / `OffsetDateTime`: `FhirDate`
  (`Patient` / `RelatedPerson` / `Practitioner` / `Person` `.birthDate`)
  and `FhirDateTime` (`Patient.deceasedDateTime`,
  `Condition.onsetDateTime`) on FHIR resources, and the HelexEMR composite
  `DateTimeWithPrecision` (parts + a `date-precision-vs` code + `age`) for
  entities, stored as one JSONB column. `FhirDate` / `FhirDateTime` carry
  `@JsonValue` / `@JsonCreator` so they are a plain string under every
  mapper — the one approved exception to the rule above. Ask before
  retyping any further field.
- **Generated resources** carry `@Generated("forge-gen")` and must never
  be hand-edited. Customizations go into descriptors / hand-written
  helper classes. They are generated from **FHIR R5** (5.0.0), with R4 (4.0.1)
  and R6 (6.0.0-snapshot1) as `--release`; a choice element
  (`value[x]`) is one field per type, and an element defined by reference to
  another (`contentReference`) a field of that element's nested class. A generated field that needs another
  Java type goes into `JavaEmitter.FIELD_TYPE_OVERRIDES`. An element FHIR
  names like a Java keyword is the field `class_` with
  `@JsonProperty("class")` — the one Jackson annotation the generator emits.
- **Release classes:** `Observation` is abstract and declares what R4, R5 and
  R6 share; `Observation.R4`, `.R5`, `.R6` extend it (`forge-gen`,
  `ReleaseSplit`). A backbone every release has with other children
  (`Observation.referenceRange`) is shared in part: an abstract nested class
  with what is shared and an abstract getter (`List<? extends ReferenceRange>
  getReferenceRange()`), and a class per release extending it. A release class
  re-declares the setters and fluent `add…` helpers it inherits, returning
  itself, and names its element order in `@ElementOrder`. `readResource(json)`
  and a read into the abstract class through `ForgeMapper` are R5
  (`ReleaseDefaults`); a mapper without `ForgeModule` names `X.R5` itself. A
  type's name is `ForgeMapper.resourceTypeOf`, never the class's simple name
  (`"R5"`). A descriptor registered for `X` applies to every release's `X`.
  In a hand-written resource the abstract class and the release classes are
  hand-written: keep them to what `forge-gen` prints for the type into a
  scratch directory (`docs/architecture.md` § 6.3), and put a rule that reads an
  element of one release on that release's class (`Composition.R5.Section`'s
  cmp-1, cmp-2). A datatype has one class for all releases, except where one
  class cannot hold a release's shape: `Dosage.R4`, `RelatedArtifact.R4`,
  `SampledData.R4` and `Dosage.R6`, hand-written, which a release class's fields
  of that type are (`JavaEmitter.RELEASE_DATATYPES`). A datatype only R6 has
  (`DosageDetails`, `DosageCondition`, `DosageSafety`, `RelativeTime`) holds R6's
  shape of another (`Dosage.R6`). A resource type only a newer release than
  `--input` has (R6's `DeviceAlert`) is generated with that release alone. `./gradlew :forge-core:modelCoverage
  -Prelease=R5|R4|R6` says what a release's class does not hold; keep it at none
  for R5.
- **Conversion between releases** is `org.helex.forge.convert`:
  `ReleaseConverter`, a class `XR4R5` for a type whose converter is written
  by hand (`Patient`, `Encounter`), and `StructuralConverter` for every
  other type, which converts by tables `forge-gen` writes — the shapes of
  the two releases (`--shapes`), HL7's element maps (`--renames`, with the
  `CodeableReference` pairs they join) and
  concept maps (`--codes`), under
  `forge-core/src/main/resources/org/helex/forge/convert/`. Never edit a
  table; regenerate it (`docs/architecture.md` § 6.3). A converter never
  hands a resource through unconverted, never drops an element without a
  line in the `ConversionReport`, never makes up a value the other release
  requires, and is measured by `./gradlew :forge-core:roundTripCorpus`
  (`docs/corpus/`). The caller names the source release; it cannot be read
  off the class. An
  object's class is its release; `ForgeMapper.readResource(json,
  FhirVersion.R4)` reads into them. Where a release's shape lives is decided
  (`docs/release-conversion.md` § 9, questions 1 and 2); ask before changing it.
- **Primitive extensions** are supported via `Any.notSoPrimitives` — every
  Forge object inherits from `Any`, which carries a `@JsonAnyGetter` map
  that serialises to `_birthDate`, `_gender`, etc., and `ForgeModule` reads
  them back (the array form of a repeating primitive too). Primitives
  remain Java scalars.
- **Validation:** hand-written classes that carry rules implement
  `Validatable.validate(TerminologyClient)`. The method body covers
  mandatory fields, terminology bindings, and cross-field invariants all
  in one place. **Never** write a `validate()` method that returns a
  generic result type other than `List<ValidationError>`, and never throw
  from it.

## Adding / modifying a datatype

1. Hand-write the class in `forge-model/src/main/java/org/helex/forge/datatype/`
   (imports from Jackson: `com.fasterxml.jackson.annotation` only).
2. Extend `Element` (or `BackboneElement`, or `Quantity` for profiles).
3. Use Lombok: `@Getter @Setter @Accessors(chain = true)` and optionally
   `@ToString` for value-object-like types.
4. Annotate with `@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/X")`.
5. Register it in `ForgeCoreBootstrap.registerDatatypes()` and in
   `ForgeGenerator.HAND_WRITTEN_TYPES`.
6. If it has rules, implement `Validatable` and put mandatory / binding /
   invariant checks in `validate(TerminologyClient)`.
7. Add `addGiven` / `addCoding` style helpers for list fields where they
   improve ergonomics — delegate to `org.helex.forge.util.Lists.add()`.
8. Write a round-trip test in `DatatypeRoundTripTest` (forge-core: it needs
   `ForgeMapper`) and, if applicable, a validation test in
   `DatatypeValidateTest` (forge-model).

## Publishing

- **Local dev:** `./gradlew publishToMavenLocal`. Building needs only
  JDK 25 and Maven Central: no package token, no extra checkout.
- **CI auto-publish:** `.github/workflows/publish.yml` triggers on push
  to `main` whenever the `version=` line in `gradle.properties` is
  strictly greater than the latest version already on GitHub Packages.
  Manual `workflow_dispatch` also still works. There is no tag-push
  trigger.
- **CI credentials:** builds need none. Publishing writes with the job's
  own `GITHUB_TOKEN`, so no step ever holds a write-capable PAT.

## Validation before commit

1. `./scripts/verify.sh --apply-formatting` — must pass end-to-end.
2. No Spring Boot, HAPI FHIR, or JPA imports in `forge-model`,
   `forge-core`, `forge-hl7-extensions` or `forge-gen`.
3. No `Co-Authored-By` lines in commit messages.
4. Architecture invariants above are preserved.
5. If you touched a datatype or resource that others depend on, regenerate
   R5 — see `docs/architecture.md` § 6.3: `forge-gen` into a scratch
   directory from the R5 resource StructureDefinitions, then replace the
   `@Generated` classes — and re-run the build.
