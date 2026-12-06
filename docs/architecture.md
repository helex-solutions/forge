# Forge — Architecture

> **Audience:** Engineers building or integrating with Forge, and architects
> reviewing or extending it.
> **Status:** Design reference, checked against 0.71.0.

> **In short:** all datatypes are hand-written; the generator emits only
> resources. The `Any` base class holds FHIR primitive-extension metadata
> (`_birthDate`, etc.), and the `Validatable` interface is the primary rule
> source on hand-written classes. See [`validation.md`](validation.md) for
> the validation design and [`changelog.md`](changelog.md) for breaking
> changes between versions.

---

## 1. Why Forge exists

HelexEMR stores FHIR data types (Identifier, HumanName, CodeableConcept,
Reference, Extension, …) and full FHIR resources inside PostgreSQL **JSONB
columns**, sitting next to plain SQL columns on domain tables. The stack is
deliberately pure-SQL: plain POJOs, Spring JDBC, `org.helex.commons:commons-db`. No JPA,
no Hibernate, no object-relational mapping.

That choice creates four problems that Forge solves:

1. **Model objects.** Every module needs Java representations of FHIR data
   types and resources so code can read and write them type-safely.
2. **JSONB serialization.** Those objects must round-trip through JSONB
   columns via the existing `PgBeanProcessor` / `SaveSqlBuilder` machinery
   (the bridge that does it lives in commons, see § 5).
3. **Lightweight validation.** Required fields, terminology bindings, and
   primitive patterns need to be checked on every write — fast enough for the
   hot path, without pulling in a multi-megabyte validator.
4. **Multi-version support.** HelexEMR must simultaneously speak FHIR R4
   (today's Estonian national exchange), R5 (the default for new work), and
   eventually R6, without forcing every internal call site to pick a version.

The obvious off-the-shelf alternative — HAPI FHIR — is rejected for this
role because it is heavy (15 MB+ of transitive dependencies), owns its own
JSON parser, uses lazy-init structures that fight Jackson, and couples
models to an ORM-style validator intended for standalone FHIR servers.
HAPI is excellent for *external* FHIR API validation (phase 2), but a poor
fit for the *internal* hot path (phase 1).

Forge is the lightweight alternative for phase 1: plain Lombok POJOs,
Jackson-native (the `forge-core` jar is ~1.1 MB after 1.0.4, and the
datatypes alone, `forge-model`, ~120 KB with `jackson-annotations` as their
only dependency), designed explicitly for JSONB columns on domain entities.

---

## 2. System context

```
 ┌──────────────────────────────────────────────────────────────────────┐
 │                         HelexEMR Platform                            │
 │                                                                      │
 │  ┌────────┐  ┌────────┐  ┌────────┐        ┌─────────────────────┐   │
 │  │  mpi   │  │  cdr   │  │  doc   │  ...   │ other modules       │   │
 │  └────┬───┘  └────┬───┘  └────┬───┘        └─────────┬───────────┘   │
 │       │           │           │                      │               │
 │       └───────────┴───────────┴──────────────────────┘               │
 │                           │                                          │
 │                           ▼                                          │
 │              ┌───────────────────────────┐                           │
 │              │  Forge (org.helex.forge)  │ ◄── this repo             │
 │              │                           │                           │
 │              │  ┌─────────────────────┐  │                           │
 │              │  │ forge-hl7-extensions│  │                           │
 │              │  │  extension.hl7      │  │                           │
 │              │  └─────────────────────┘  │                           │
 │              │             │ api         │                           │
 │              │  ┌─────────────────────┐  │                           │
 │              │  │     forge-core      │  │                           │
 │              │  │  resource           │  │                           │
 │              │  │  extension, .helex  │  │                           │
 │              │  │  registry, validator│  │                           │
 │              │  │  jackson, convert   │  │                           │
 │              │  └─────────────────────┘  │                           │
 │              │             │ api         │                           │
 │              │  ┌─────────────────────┐  │                           │
 │              │  │     forge-model     │  │                           │
 │              │  │  datatype           │  │                           │
 │              │  │  validation         │  │                           │
 │              │  │  util               │  │                           │
 │              │  └─────────────────────┘  │                           │
 │              └─────────────▲─────────────┘                           │
 │                            │ builds on                               │
 │              ┌─────────────┴─────────────┐                           │
 │              │  commons-anvil (commons)  │                           │
 │              │  JSONB persistence bridge │                           │
 │              └─────────────┬─────────────┘                           │
 │                            │                                         │
 │                            ▼                                         │
 │                  ┌──────────────────┐                                │
 │                  │    PostgreSQL    │                                │
 │                  │   JSONB columns  │                                │
 │                  └──────────────────┘                                │
 │                                                                      │
 └──────────────────────────────────────────────────────────────────────┘

           ┌─────────────────────┐           ┌──────────────────────────┐
           │     forge-gen       │──────────►│ Generated .java sources  │
           │  (CLI, build-time)  │           │ committed back to        │
           │                     │           │ forge-core (resources)   │
           └─────────────────────┘           └──────────────────────────┘

           Inputs: FHIR R5 definitions.json.zip or StructureDefinition JSON
                   (resources only — every datatype is hand-written)
```

**External dependencies** (of `forge-core`; the other modules are listed
in § 3), all on Maven Central. `forge-model` has only the first one's
annotations (`com.fasterxml.jackson.core:jackson-annotations`) and Lombok:

- `tools.jackson.*` (Jackson 3) — serialization; the annotations stay
  `com.fasterxml.jackson.annotation` (jackson-annotations 2.x, managed by
  the Jackson 3 BOM)
- `jakarta.validation-api` — `compileOnly`, so Forge does not force a
  validation provider on consumers
- Lombok — compile-time only

**Explicitly not depended on:** Spring, Spring Boot, HAPI FHIR, Hibernate,
JPA, Liquibase, Flyway, any FHIR client library, and the
`org.helex.commons:*` libraries.

---

## 3. Module structure

Forge is a Gradle multi-module project (Java 25 toolchain). Every module in
`settings.gradle.kts` is published as its own Maven artifact under the
group `org.helex.forge`, so consumers depend only on what they need.

| Module | Maven coordinates | Depends on | Purpose |
|---|---|---|---|
| `forge-model` | `org.helex.forge:forge-model` | jackson-annotations | The datatypes (`org.helex.forge.datatype`), `org.helex.forge.util`, and the validation annotations and types (`org.helex.forge.validation`). For a consumer that only stores or passes datatypes (§ 3.2). |
| `forge-core` | `org.helex.forge:forge-core` | `forge-model` (`api`) + Jackson | Resources, the extension base classes and HelexEMR extensions, registry, the validator (`org.helex.forge.validator`), Jackson integration, release conversion. No database code. |
| `forge-hl7-extensions` | `org.helex.forge:forge-hl7-extensions` | `forge-core` | The 631 generated HL7 standard extensions (`org.helex.forge.extension.hl7`), registered by `HL7ExtensionsBootstrap` through `ForgeBootstrapContribution` (§ 3.2). |
| `forge-gen` | `org.helex.forge:forge-gen` | `forge-core` + picocli + JavaPoet | Code generator CLI for FHIR **resources**. Standalone tool — not required at runtime. |
| `forge-model-gen` | `org.helex.forge:forge-model-gen` | Jackson + JavaPoet | The emitter for FHIR **logical models** (`kind = logical`), shared by `forge-wearable` and the Estonian layer's `forge-ig-gen`. Build-time only. See [`forge-model-gen/README.md`](../forge-model-gen/README.md). |
| `forge-wearable` | `org.helex.forge:forge-wearable` | `forge-model` + `forge-model-gen` | POJOs generated from the wearable IG's logical models, one subpackage per vendor; regenerated with `:forge-wearable:generateModels`. |
| `forge-wearable-import` | `org.helex.forge:forge-wearable-import` | `forge-wearable` + Jackson | Streaming parsers that turn vendor wearable exports into `forge-wearable` objects. |
| `forge-definitions-r5` | `org.helex.forge:forge-definitions-r5` | — | Resources only: the FHIR R5 conformance resources a HAPI validator needs, plus every HL7 extension Forge models. See [`r5-base-definitions.md`](r5-base-definitions.md). |
| `forge-definitions-r6` | `org.helex.forge:forge-definitions-r6` | — | The same for FHIR R6, without HL7 extensions. See [`r6-base-definitions.md`](r6-base-definitions.md). |

The Estonian layer (`forge-ee`, `forge-ee-xsl`, `forge-xroad`, `forge-ig-gen` and
the `forge-ig/` logical models) is developed in `helex-solutions/forge-ee` from
1.2.0 on, on top of the artifacts published here; its coordinates and packages
are unchanged. Split out of `forge-core`
after 1.0.4: `datatype`, `util` and the validation annotations →
`forge-model`; `extension.hl7` → `forge-hl7-extensions`; `ForgeValidator` →
`org.helex.forge.validator` (still `forge-core`). The JSONB persistence bridge
(formerly `forge-anvil`) now lives in commons as
`org.helex.commons:commons-anvil` (`org.helex.commons.anvil`).

How the published modules depend on each other (`api` throughout, so a
consumer of one sees the classes of everything below it):

```
                                     forge-wearable-import
                                              │
                                              ▼
                                       forge-wearable ──► forge-model-gen
                                              │
                                              │
  forge-core ◄── forge-hl7-extensions         │
       │                                      │
       ▼                                      │
  forge-model ◄───────────────────────────────┘
       │
       ▼
  jackson-annotations
```

`forge-gen` (on `forge-core`) is a
build-time tool; `forge-definitions-r5` and `forge-definitions-r6` depend on nothing.

A typical HelexEMR service depends on `forge-core` (for types),
`forge-hl7-extensions` where it reads or writes HL7 standard extensions as
typed classes, and `commons-anvil` (for the `AnvilBeanProcessor`). A
library that only carries datatypes depends on `forge-model`. `forge-gen` is
run by maintainers when the FHIR spec changes, and its output is committed
back into `forge-core`.

One directory is deliberately **not** a Gradle subproject:

- `comm-client/` — a TypeScript package, `@helex-solutions/comm-client`,
  built with npm and published by `.github/workflows/publish-comm-client.yml`.

The root build also has `aggregateJavadoc` (one cross-linked Javadoc tree
over every published module, in `build/docs/javadoc`) and `javadocIndex`
(a Markdown package index over it). No per-module javadoc jar is
published.

### 3.1 Country-neutral core, national jars

`forge-core` is country-neutral: the HL7 R5 model, the HelexEMR extensions,
the registry, Jackson, validation and release conversion. Nothing in it
names a national IG. A country's IG extensions, profile URLs, documents and
registry clients live in that country's jar — `forge-ee` for Estonia — and
reach the registry through a plug-in point in `forge-core`:

```java
package org.helex.forge.registry;

public interface ForgeBootstrapContribution {
    void register();
}
```

`ForgeCoreBootstrap.init()` registers its own types first, then loads every
implementation declared in
`META-INF/services/org.helex.forge.registry.ForgeBootstrapContribution` with
`ServiceLoader` (from `ForgeCoreBootstrap`'s own class loader) and calls
`register()` on each, in classpath order. It does this once: `init()` is
synchronized and idempotent, contributions included; after `reset()` the
next `init()` runs them again. A contribution that throws leaves the
bootstrap uninitialised, so the error reaches the caller. `forge-ee`
declares `org.helex.forge.ee.EeBootstrap`, which registers the EE base
extensions, maps the EE base and MPI profile URLs onto their core classes
and registers the Ester qualitative-result vocabulary with
`ReferenceRangeParser`. A consumer adds the jar and calls
`ForgeCoreBootstrap.init()` as before; nothing names `EeBootstrap`.

A national jar never adds classes to a `forge-core` package: one package is
never split across two jars. Its own classes go under
`org.helex.forge.<country>` (`org.helex.forge.ee`, `.ee.extension`); the
national modules merged into `forge-ee` kept the packages they already had
(`org.helex.forge.cda`, `.exchange`, `.xroad.kirst`, …), none of which
`forge-core` uses.

### 3.2 The model jar and the HL7 extensions jar

Two more jars were split out of `forge-core` so that a consumer takes only
what it uses:

- **`forge-model`** holds `org.helex.forge.datatype`, `org.helex.forge.util`
  and the annotations and types of `org.helex.forge.validation`
  (`@TypeForged`, `@ForgeBinding`, `@ForgePattern`, `@ForgeRequired`,
  `BindingStrength`, `Validatable`, `ValidationError`, `ForgeDescriptor`,
  `TerminologyClient`). The datatypes import `com.fasterxml.jackson.annotation`
  and nothing else of Jackson, so the jar's one runtime dependency is
  `jackson-annotations`. A class that needs more — jackson-databind, the
  registry, a resource — belongs in `forge-core`. `ForgeValidator` reads the
  `ForgeRegistry`, so it is in `forge-core`, in a package of its own,
  `org.helex.forge.validator`, rather than splitting
  `org.helex.forge.validation` across the two jars. `forge-core` depends on
  `forge-model` via `api`, so its consumers see the same classes under the
  same imports.
- **`forge-hl7-extensions`** holds the generated HL7 standard extensions,
  the whole package `org.helex.forge.extension.hl7`. The extension base
  classes (`ExtensionModel`, `UnknownExtension`) are the different package
  `org.helex.forge.extension` and stay in `forge-core`, with the HelexEMR
  extensions (`extension.helex`). The jar registers its extensions the way a
  national jar does (§ 3.1): it declares
  `org.helex.forge.extension.hl7.HL7ExtensionsBootstrap` in
  `META-INF/services/org.helex.forge.registry.ForgeBootstrapContribution`,
  and `ForgeCoreBootstrap.init()` runs it after the core registrations.
  No HL7 extension URL or class is also a core or `forge-ee` one, so the
  order in which it runs beside other contributions changes no lookup.

Without `forge-hl7-extensions`, `forge-core` registers no HL7 extension: an
HL7 extension in a resource stays the generic `Extension` it was read as,
and `ForgeUrls.getClass(url)` finds no class for its URL, as for any
unregistered extension. With it, all 631 are registered, each under its
`@TypeForged` URL.

---

## 4. `forge-model` and `forge-core` internals

### 4.1 Package layout

```
org.helex.forge
├── datatype/         Any, Element, BackboneElement, Extension and every    [forge-model]
│                     other datatype — all hand-written (LocalizedName,
│                     FhirDate, …)
├── validation/       @TypeForged, @ForgeRequired, @ForgeBinding,           [forge-model]
│                     @ForgePattern, BindingStrength, ForgeDescriptor,
│                     Validatable, ValidationError, TerminologyClient
├── util/             Lists                                                 [forge-model]
├── resource/         Resource, DomainResource, hand-written resources,     [forge-core]
│                     generated (@Generated("forge-gen")) R5 resources
├── extension/        ExtensionModel, UnknownExtension                      [forge-core]
│   ├── helex/        HelexEMR IG extensions                                [forge-core]
│   └── hl7/          HL7 standard extensions (hl7.fhir.uv.extensions.r5)   [forge-hl7-extensions]
│                     and HL7ExtensionsBootstrap, the jar's contribution
├── convert/          ReleaseConverter, ConversionReport; PatientR4R5 and   [forge-core]
│                     EncounterR4R5, written by hand; StructuralConverter
│                     for every other type, by ReleaseShapes, Renames and
│                     CodeMaps — conversion between FHIR releases
│                     (release-conversion.md)
├── registry/         FhirVersion, ForgeRegistry, ForgeUrls,                [forge-core]
│                     ForgeVersionRegistry, ForgeCoreBootstrap,
│                     ForgeBootstrapContribution
├── validator/        ForgeValidator                                        [forge-core]
└── jackson/          ForgeModule, ForgeMapper, ForgeElementOrder, …        [forge-core]
```

### 4.2 The type hierarchy

```
                    ┌──────────────┐
                    │   Element    │  ← all FHIR data types extend this
                    │  id          │    (id + extension list present on
                    │  extension[] │     every FHIR element)
                    └──────┬───────┘
                           │
         ┌─────────────────┼────────────────────┐
         │                 │                    │
   ┌─────▼──────┐   ┌──────▼─────┐       ┌──────▼─────┐
   │ Identifier │   │ HumanName  │  ...  │ Reference  │   ← hand-written
   └────────────┘   └────────────┘       └────────────┘


                    ┌──────────────┐
                    │   Resource   │  ← all FHIR resources extend this
                    │  id          │    (id, meta, implicitRules, language)
                    │  meta        │
                    └──────┬───────┘
                           │
                    ┌──────▼───────────┐
                    │ DomainResource   │  ← text, contained, extension,
                    │  text            │    modifierExtension
                    │  contained[]     │
                    │  extension[]     │
                    │  modifierEx.[]   │
                    └──────┬───────────┘
                           │
         ┌─────────────────┼────────────────────┐
         │                 │                    │
   ┌─────▼──────┐   ┌──────▼─────┐       ┌──────▼─────┐
   │  Patient   │   │Observation │  ...  │ Encounter  │   ← hand-written
   └────────────┘   └────────────┘       └────────────┘     or generated


                    ┌──────────────────┐
                    │ ExtensionModel   │  ← every FHIR extension in an IG
                    │  getUrl()        │    is its own typed subclass
                    └──────┬───────────┘
                           │
         ┌─────────────────┼─────────────────────┐
         │                 │                     │
  ┌──────▼──────┐   ┌──────▼──────┐      ┌───────▼─────────┐
  │ helex.      │   │ ee.         │      │ UnknownExtension│
  │ PatientType │   │ EeAdsAdrId  │      │ (raw JSON       │
  └─────────────┘   └─────────────┘      │  fallback)      │
                                          └─────────────────┘
```

### 4.3 Multi-version FHIR support

Forge uses a **base class + version subclass** pattern. The base class holds
the superset of fields common to every FHIR version in which the type
exists. Version-specific inner subclasses (`.R4`, `.R5`, `.R6`) are empty
when the version matches the base, and add version-specific fields when
they diverge.

```java
// Base — what every HelexEMR module uses by default
public class Patient extends DomainResource {
    private List<HumanName> name;
    private List<Identifier> identifier;
    private String gender;
    private FhirDate birthDate;
    // ... common fields

    public static class R4 extends Patient { /* R4-specific */ }
    public static class R5 extends Patient { /* R5-specific */ }
}
```

- **Internal code** uses base classes (`Patient`, not `Patient.R4`). This
  keeps the common path version-agnostic.
- **FHIR API serializers** use version-specific subclasses when the wire
  format must match a precise release.
- **Types that don't exist in a version** simply have no subclass for it.
  For example `CodeableReference` exists in R5 and R6 but not R4, so
  `CodeableReference.R4` is absent.

`ForgeVersionRegistry` records which base types exist in which FHIR version
and returns the class of that version when asked.

**The generated resources follow this section to the letter since 1.1.0** (decided 2026-11-28,
`release-conversion.md` § 9, questions 1 and 2). `Observation` is abstract and holds the elements
R4, R5 and R6 all have under the same name, cardinality and Java type. `Observation.R4`, `.R5` and `.R6`
extend it and hold the rest of their release:

```java
public abstract class Observation extends DomainResource {      // what the three releases share
    private String status;  private CodeableConcept code;  private Reference subject;  // …
    public abstract List<? extends ReferenceRange> getReferenceRange();
    public abstract static class ReferenceRange extends BackboneElement { /* low, high, type, … */ }

    @ElementOrder({…})
    public static class R5 extends Observation {
        private Reference bodyStructure;                         // 0..1 Reference in R5
        private List<ReferenceRange> referenceRange;             // R5.ReferenceRange
        public static class ReferenceRange extends Observation.ReferenceRange {
            private CodeableConcept normalValue;                 // not in R4
        }
    }
    public static class R6 extends Observation {
        private List<CodeableReference> bodyStructure;           // 0..* CodeableReference in R6
        private CodeableConcept statusReason;                    // only R6
        // …
    }
}
```

The rules, applied by `forge-gen` (`ReleaseSplit`) level by level:

- **An element alike in every release is the base's.** "Alike" means the same name, one or many
  alike, and the same Java type all the way down: `string` and `markdown` are one `String`, and a
  datatype with a class of its own in a release (`SampledData.R4`) is another type there.
- **A backbone every release has with other children is shared in part.** The base nests an abstract
  class with what is shared inside it, and an abstract getter. Each release nests a class extending
  it and declares the field.
- **An element defined by reference to another** follows the one it names. An element alike in every
  release that holds a reference to one shared in part is shared in part as well
  (`ExampleScenario.process.step.alternative`).
- **Everything else is on the release classes that have it.**
- **A release class re-declares the setters it inherits,** returning itself, so a chain does not stop
  at the base.
- **A release class names its JSON element order in `@ElementOrder`,** which `ForgeElementOrder`
  reads, since its fields are split between two classes.

The 40 hand-written resources have the same shape since 1.1.0: their abstract class and release
classes are hand-written to what `forge-gen` prints for the type (§ 6.3), their factories and helpers
stay on the abstract class where they use what is shared, and a rule that reads an element of one
release is on that release's class. A datatype is one class for all releases where one class can
hold them; `Dosage.R4`, `RelatedArtifact.R4` and `SampledData.R4` are hand-written release classes.
`./gradlew :forge-core:modelCoverage -Prelease=R5|R4` lists every element of a release its class does
not hold.

An object's class is its release: an `Encounter.R5` is R5, an `Encounter.R4` is
R4, and both are `Encounter`s. `ForgeMapper.readResource(json, FhirVersion.R4)` reads a resource, and
every resource contained in it, into the R4 class where its type has one;
`writeResource` writes either under the type's `resourceType`. A release
class carries `@TypeForged(fhirVersion = "4.0.1")`. Which class is a
release class has one definition, `ForgeVersionRegistry.releaseClass`: the
static, concrete resource nested in the type and named after the release.
The bootstrap registers by it and the mapper reads by it.

**An R4 resource is to be read as R4.** `readResource(json)` reads R5,
into `Encounter.R5`. For an R4 resource of a type whose shape
changed that loses the elements R5 has not, and where R5 has the element with
another type it fails: `Encounter.class` is one `Coding` in R4 and a list of
`CodeableConcept` in R5.

### 4.4 `LocalizedName` — a HelexEMR data type

`LocalizedName` extends `HashMap<String, String>` (language code → name) and
adds a fallback-chain getter:

```java
LocalizedName name = new LocalizedName()
    .add("en", "John Doe")
    .add("et", "Juhan Tamm");

name.get("en", "et");  // "John Doe"
name.get("ru", "et");  // "Juhan Tamm"  — fallback
name.get("fr", "ja");  // any value    — last-resort
```

It has no FHIR core equivalent (nor do `DateTimeWithPrecision`, `DateRange`
and `ReferenceRange`, the other HelexEMR additions). It carries the
`@TypeForged` annotation so the JSONB bridge (`commons-anvil`, § 5)
auto-registers it as JSONB-backed wherever it appears on an entity field.

### 4.5 Registry

`ForgeRegistry` holds two kinds of validation descriptors:

- **Type descriptors** — rules that apply whenever an instance of a given
  type is validated (e.g. *`Identifier.system` and `Identifier.value` are
  required*).
- **Entity descriptors** — rules that apply to an entity path (e.g.
  *`mpi.patient.gender` must be bound to the administrative-gender
  ValueSet*). Entity rules compose with type rules.

`ForgeUrls` is a bidirectional map between canonical StructureDefinition
URLs and their Forge classes. It is populated by `ForgeCoreBootstrap.init()`
— called once at startup — with the hand-written datatypes and resources,
the handful of generated resources that IG profiles map onto (`Encounter`,
`EpisodeOfCare`, `HealthcareService`, `Observation`, `RelatedPerson`), and
the HL7 and HelexEMR extensions — then by every `ForgeBootstrapContribution`
on the classpath (§ 3.1): with `forge-ee`, the Estonian extensions and the
Estonian profile URLs (each mapped to its base class). Other generated resources are not registered; reading one by
`resourceType` does not need it (§ 4.7). `ForgeUrls.register` can extend
the map at runtime.

`ForgeVersionRegistry` tracks per-version existence of types and maps base
classes to the class of each version (a subclass only where the shapes
allow, § 4.3).

### 4.6 Validation (phase 1)

Forge's validator is deliberately lightweight: cardinality, terminology
bindings, and primitive patterns — no FHIRPath, no slicing. Invariants are
checked only where a hand-written class's `Validatable.validate()` codes
them (see [`validation.md`](validation.md)).

```
            Entity instance
                  │
                  ▼
         ┌────────────────┐
         │ ForgeValidator │
         └───────┬────────┘
                 │
    ┌────────────┼─────────────┐
    │            │             │
    ▼            ▼             ▼
Type         Entity       Terminology
rules        rules        bindings  ────► TerminologyClient
                                          (terminology server $validate-code)
    │            │             │
    └────────────┼─────────────┘
                 ▼
        List<ValidationError>
```

The annotations on model fields (`@ForgeRequired`, `@ForgeBinding`,
`@ForgePattern`) are one way rules are declared — on hand-written classes
and extensions; the generator emits none. External descriptors
(`ForgeDescriptor`, registered in `ForgeRegistry`) are another — preferred
when the rules differ from the FHIR default or when the model class is
generated and must not be hand-edited.

`TerminologyClient` is an **interface** (port). Forge does not ship an HTTP
client. Consumers inject their own implementation — typically one that
delegates to a terminology server via HTTP and caches results in-process
(Caffeine, 4h TTL, event-invalidated — see
`docs/architecture/fhir/09-fhir-conformance.md`).

Phase 2 (full StructureDefinition validation via HAPI or another
FHIR validation engine) runs **after** phase 1, only on the FHIR API boundary.
Phase 2 lives outside Forge — Forge's contract stops at `ValidationError`.

### 4.7 Jackson integration

`ForgeMapper` is a convenience wrapper that produces a Jackson 3
`JsonMapper` pre-configured for FHIR: `ForgeModule` registered (java.time
is built into Jackson 3), `NON_EMPTY` serialization inclusion, dates
serialized as ISO strings (not timestamps), and
`FAIL_ON_UNKNOWN_PROPERTIES = false` so round-tripping through older FHIR
versions does not throw on new fields. `ForgeMapper.strict()` is the same
mapper with that one setting on, and `readResourceStrict(json, release)`
reads with it: an element no field takes is an error that names it, for a
caller that must know the resource was read whole (`docs/corpus/README.md`
has the evidence that it refuses exactly the resources that would lose an
element). It also pins every default Jackson
3 changed that would reach the JSON — `SORT_PROPERTIES_ALPHABETICALLY`
first among them — back to its Jackson 2 value, so the output is what it
was on Jackson 2, byte for byte. Jackson 3 mappers are immutable: a
consumer that builds its own applies the same settings to its builder with
`ForgeMapper.configure(JsonMapper.Builder)` (a Spring Boot 4
`JsonMapperBuilderCustomizer`), or starts from
`ForgeMapper.instance().rebuild()`.

`ForgeModule` is a **Jackson 3** `SimpleModule` and carries everything
FHIR-specific about the JSON. A mapper without it — a plain Jackson 3
mapper, the Jackson 2 mapper of HelexEMR's `JsonUtil`, or the mapper a
Spring Boot 4 consumer binds with at its web boundary unless it registers
the module — gets none of the behaviour below. That is deliberate: nothing
here is expressed as an annotation on the model classes, because every
mapper, Jackson 2 or 3, reads the same `com.fasterxml.jackson.annotation`
annotations and would change behaviour with them.

**Element order.** A resource is written in the order FHIR defines:
`Resource`'s elements, then `DomainResource`'s, then its own.
`ForgeElementOrder` reads that order off the model classes' declared
fields.

**Two forms of a resource.**

| | Written by | Read by | `resourceType` |
|---|---|---|---|
| Stored form | `ForgeMapper.toJson(patient)` | `ForgeMapper.fromJson(json, Patient.class)` | absent — the caller names the class (a JSONB column, a typed field) |
| Wire form | `ForgeMapper.writeResource(resource)` | `ForgeMapper.readResource(json)` | first element; on read it decides the class |

`readResource` returns whichever resource the JSON is — a `Bundle`, a
`Patient`, or the `OperationOutcome` a server sent instead — and the
caller checks which it got. A missing `resourceType`, or one that names no
Forge resource, is a mapping error that says which.

**Nested resources.** Wherever the *declared type* is the abstract
`Resource` — `Bundle.entry.resource`, `Bundle.entry.response.outcome`,
`Bundle.issues`, `Parameters.parameter.resource`,
`DomainResource.contained` — the value is read into the class its
`resourceType` names (`org.helex.forge.resource.<resourceType>`, a
concrete `Resource`) and written with `resourceType` first. This holds in
both forms: a `Bundle` written by `toJson` has no `resourceType` of its
own, but its entries do.

The rule is keyed on the declared type, not on nesting depth. A value
declared as what it is — a `Patient` field of a consumer's DTO, a
`List<Patient>`, a top-level resource — is read and written exactly as
before, without `resourceType`.

`Bundle`, `OperationOutcome` and `Parameters` are hand-written: they
predate the generator's nested backbones, and `Parameters.parameter` keeps
a curated `value[x]` slot list of its own, the same one `Extension`
carries. `entry`, `link`, `issue` and `parameter` are typed inner classes
there as a result; a generated resource now gets typed inner classes for
its own backbone elements too (§ 6).

**`dateTime` text.** A FHIR `dateTime` may stop at the year, the month or
the day, and real servers send such values
(`"period": {"start": "2021-11-23"}`). Forge holds a `dateTime` in an
`OffsetDateTime`, which cannot say that — nor which offset a full
timestamp was written with.

- *Read:* in an `OffsetDateTime` field of a Forge object, `YYYY`,
  `YYYY-MM` and `YYYY-MM-DD` become the first instant of that period at
  UTC, and a date-time without an offset is taken as UTC — the same rule
  as HelexEMR's `JsonUtil`. A full timestamp is read by the standard
  deserializer, which gives the same instant at UTC
  (`2026-09-30T10:44:40+03:00` → `07:44:40Z`). Field types and the values
  read do not change.
- *Write:* the text the value came as is kept on the owning object, in a
  `@JsonIgnore` side map on `Any` next to the primitive-extension map
  (`Any.setPrimitiveText` / `getPrimitiveText`), whenever the value alone
  would not be written back as that text: a partial value, an offset
  other than `Z`, a fraction such as `.000`. A field that still holds the
  value it was read into is written as that text, so a day stays a day
  and `+03:00` stays `+03:00`. A field set to another value afterwards is
  written as a full timestamp, like any other.
- *Copying:* the text belongs to the object that was read. A value copied
  to another object goes without it unless the text is copied too
  (`target.setPrimitiveText(field, source.getPrimitiveText(field, v), v)`).

- *Lists:* a list of `dateTime` (`Timing.event`,
  `Consent.verification.verificationDate`) is read the same way, one value
  at a time, and its texts are kept aligned with the values
  (`Any.setPrimitiveTexts` / `getPrimitiveTexts`); the list is written as
  it came while it holds the same values, and otherwise every value as a
  full timestamp.

**`integer64`.** R5 writes an `integer64` as a JSON string (`"size":
"12345"`); R4 has none, and its `Attachment.size` is a number. Forge holds
both in a `Long`. `writeResource` writes a `Long` that a Forge datatype or
resource declares as a string for an R5 resource and as a number for an R4
one (`Patient.R4`, a subclass of it too); `toJson`, the stored form, writes
the number. Both are read. A `Long` of a consumer's or a national module's
own class (forge-ee's ids) is a number everywhere.

Not covered, on purpose:

- `date` fields (`LocalDate`) — strict, as before; the few dates known only
  in part are a `FhirDate` (below);
- any mapper without `ForgeModule`.

**Dates that keep their precision.** For a handful of facts the precision
is part of the fact: a birth known only to the year, an illness that began
"in spring 2019", a death shortly after midnight local time. Three types
hold those, *in addition to* `LocalDate` / `OffsetDateTime`, which stay
the type of every other date field.

| Type | What it is | Where | JSON |
|---|---|---|---|
| `FhirDate` | FHIR `date`: `YYYY`, `YYYY-MM` or `YYYY-MM-DD`, as given | `Patient.birthDate`, `RelatedPerson.birthDate`, `Practitioner.birthDate`, `Person.birthDate` | the string |
| `FhirDateTime` | FHIR `dateTime`: year, month, day, or a time of day with the offset as sent | `Patient.deceasedDateTime`, `Condition.onsetDateTime` | the string |
| `DateTimeWithPrecision` | HelexEMR's own: the parts of a moment that are known, plus a precision code and, where it applies, the age it was worked out from | entities and internal APIs — never a FHIR resource | an object |

`FhirDate` and `FhirDateTime` are immutable values, not `Element`s. They
carry `@JsonValue` / `@JsonCreator`, so they are a plain string under
*every* mapper — `ForgeMapper`, a plain Jackson 3 mapper, the Jackson 2
mapper of `JsonUtil`. This is the one deliberate exception to "nothing
FHIR-specific is an annotation on the model": a new type has no behaviour
another mapper could lose, and without the annotations a mapper without
`ForgeModule` would write `birthDate` as an object. `FhirDateTime` reads what real servers
send beyond the specification (no seconds, no offset, `+0300`) and keeps
the text either way; `toOffsetDateTime()` gives the first instant, with
the offset as sent.

`DateTimeWithPrecision` holds each part as its own field — `year`,
`month`, `day`, `hour`, `minute`, `second`, `millisecond`, `timezone` — and
a part that is not known is absent, not filled in. `precision` is a code
of `date-precision-vs` naming the finest known part; the parts are present
from the year down to it, without gaps:

| `precision` | Parts present | `timezone` | As FHIR `dateTime` |
|---|---|---|---|
| `year` | year | — | `1973` |
| `month` | year, month | — | `1973-02` |
| `day` | year, month, day | — | `1973-02-10` |
| `hour` | … hour | — | `1973-02-10T07:00:00` |
| `minute` | … hour, minute | — | `1973-02-10T07:30:00` |
| `second` | … hour, minute, second | — | `1973-02-10T07:30:15` |
| `millisecond` | … second, millisecond | — | `1973-02-10T07:30:15.040` |
| `timestamp` | … hour, minute, second (millisecond if known) | the offset | `1973-02-10T07:30:15+02:00` |

The precision is a field, not something read off a text, because FHIR
text cannot say "to the hour" or "to the minute". `validate()` checks
that the parts and the precision agree (`dtp-1` … `dtp-7`). `age` (a
Forge `Age`) is set when the moment was worked out from an age someone
gave; `precision` is then `year`. Whether a person *is* deceased is not
part of this type — it stays a boolean beside the date, and a date
implies it. `toFhirDate()` / `toFhirDateTime()` and `of(FhirDate)` /
`of(FhirDateTime)` are the bridge to the FHIR types.

It is an `Element`, so the JSONB bridge (§ 5) maps a field of this type
to **one JSONB column**. A plain SQL date for an index, a range search or a sort
follows from the parts: `make_date(year, coalesce(month, 1),
coalesce(day, 1))`, which is immutable and so can be a stored generated
column.

**Primitive extensions.** `Any` keeps the companion of a primitive
(`_birthDate`) in a side map and writes it through a `@JsonAnyGetter`.
Reading it back is `ForgeModule`'s: an unknown property `_x` of a Forge
object goes into `setPrimitiveElement("x", …)`, and the companion of a
repeating primitive — `"_given": [null, {…}]`, one entry per value —
into `setPrimitiveElements("given", …)`. It is a handler for unknown
properties, not an annotation, so a mapper without `ForgeModule` skips
`_field` on read exactly as before (and still writes what is in the maps).

---

## 5. The JSONB bridge (moved to commons)

The JSONB persistence bridge (formerly `forge-anvil`) now lives in commons as
`org.helex.commons:commons-anvil` (`org.helex.commons.anvil`).
It reads Forge types from, and writes them to, PostgreSQL JSONB and range
columns; its documentation is in the commons repository. Forge keeps the
`@TypeForged` annotation and the `Element` hierarchy it keys on (both in
`forge-model`), and still has no database code.

---

## 6. `forge-gen` — code generation

### 6.1 Why generate

Forge hand-writes the 40 resources it relies on (clinical core,
terminology / security / conformance, knowledge artifacts, the wire-format
containers, `Space` and `SlotType`); hand-writing and maintaining the rest is not worth it.
Instead, `forge-gen` reads the official FHIR `definitions.json.zip` bundle
(or StructureDefinition JSON files) and emits the rest — 178 committed
classes at 0.71.0 — as Lombok POJOs. It emits **resources only**: every
datatype is hand-written (§ 8). IG `.tgz` packages are not read.

### 6.2 Workflow

```
 FHIR R5 spec (definitions.json.zip)
          │
          ├─► forge-gen --input .scratch/fhir-r5-definitions.json.zip \
          │             --output <scratch dir>
          │
          ▼
 Generated .java files under org.helex.forge.resource
          │
          ▼
 Code review on a dedicated branch
          │
          ▼
 Merge into main — committed to Git, not regenerated on every build
```

**Key property:** generated code is *committed*, not regenerated at build
time. This means:

- Builds are deterministic and fast — `forge-gen` never runs in CI beyond
  a `--help` smoke run in `scripts/verify.sh`. (`forge-ee`'s CDA xjc classes
  are the one exception: they are generated on every build and never
  committed.)
- Changes to the FHIR spec appear as reviewable diffs in PR.
- Consumers of Forge never need to install or configure `forge-gen`.
- The generator's reliability only affects releases, not every developer
  build.

### 6.3 What gets generated

For each non-abstract resource `StructureDefinition` in the input (any other
`kind` is skipped):

- A base Java class matching the element name
- Lombok annotations: `@Getter`, `@Setter`, `@Accessors(chain = true)`
- `@Generated("forge-gen")` marker so generated code is never hand-edited
- `@TypeForged(url = "...")` with the canonical StructureDefinition URL

It emits no registration code — a generated resource that must be in
`ForgeUrls` is added to `ForgeCoreBootstrap` by hand — and one Jackson
annotation only: an element FHIR names like a Java keyword is the field
`class_` (`for_`, `assert_`, `case_`) with `@JsonProperty("class")`, as the
hand-written `ElementDefinition.short_` is, so that every mapper writes
`class`. Primitive extensions are `Any`'s and `ForgeModule`'s (§ 4.7).

`--release R4=<definitions>` adds a release: each emitted resource that R4
also has gets its R4 shape as a nested class `X.R4` (§ 4.3) — an empty
subclass when the elements are the same, a subclass declaring the rest when
R4 only adds, and otherwise a complete class of its own. The generator
writes release classes only into the files it owns; for a hand-written
resource the run says which case applies and the class is hand-written.
`--release-types` names the types that get one; without it every emitted
resource the further release has does.

An element defined by reference to another (`contentReference`:
`Questionnaire.item.item` by `Questionnaire.item`,
`Observation.component.referenceRange` by `Observation.referenceRange`) is
a field of the nested class that element is.

A run ends with the elements its classes will not hold and why: one whose
type Forge has no class for. The generator refuses to overwrite a file that
does not carry `@Generated("forge-gen")`.

`--version` names the release of `--input` and is checked: a resource
definition that says it is of another release ends the run. `--ig-base` is
accepted and printed but does not change the output. `--only` restricts the run to named types, `--dry-run` writes
nothing, and `--emit-extensions` (with `--extension-package`,
`--extension-manifest`) emits one class per Extension StructureDefinition
instead of resources; for `--extension-package org.helex.forge.extension.hl7`
it writes to `forge-hl7-extensions` unless `--output` says otherwise. The
HL7 extensions in `forge-hl7-extensions` (`extension/hl7`) were generated
with `scripts/generators/gen-hl7-uv-extensions.py`, not with `forge-gen`,
and their `HL7ExtensionsBootstrap` with `gen-hl7-uv-bootstrap.py`.

A **choice element** (`value[x]`) is one field per type it allows, named
as FHIR JSON names it: `valueQuantity`, `valueCodeableConcept`,
`effectivePeriod`. A type Forge does not model is dropped, like any other
such field.

A **backbone element** is a nested `public static class` extending
`BackboneElement`, holding the element's own sub-elements and carrying the
Lombok trio but no `@Generated` or `@TypeForged` of its own:
`Observation.Component`, `Encounter.Participant`,
`ExplanationOfBenefit.Item.Detail.SubDetail`. Nesting is not
depth-limited, and `max = *` wraps the field in a `List` exactly as it
does for a leaf. Two cases keep the untyped `List<BackboneElement>` the
field used to have, because a nested class would say less than the element
it replaced: an element typed `BackboneElement` that declares no
sub-elements (a profile that constrained its contents away), and one whose
sub-elements are all typed against classes Forge does not model. A
nested name that would collide with a class enclosing it — JLS 8.1 forbids
that, and FHIR reaches the shape whenever a backbone repeats a segment of
its own ancestry — is prefixed with its parent's name.

Nothing registers a nested class and nothing needs to: `ForgeUrls` maps
canonical StructureDefinition URLs to whole resources and a backbone has
no URL, and the JSONB bridge (§ 5) routes a field to a JSONB column when
its declared type is assignable to `Element`, which every
`BackboneElement` subclass is.

A few fields are typed other than their FHIR type's default, through
`JavaEmitter.FIELD_TYPE_OVERRIDES`: `Person.birthDate` is a `FhirDate` and
`Condition.onsetDateTime` a `FhirDateTime` (§ 4.7).

**The committed generated resources are generated from FHIR R5** (5.0.0), since 0.32.0, with R4
(4.0.1) and, since 1.1.0, R6 (6.0.0-snapshot1) as `--release`. Before 0.32.0 they were a mix nobody had
chosen — R4 for every resource R4 has, an R6 draft build for the rest. Regenerating: run `forge-gen`
on the R5 resource StructureDefinitions into a scratch directory and replace the classes that carry
`@Generated("forge-gen")`; the generator cannot run in place after they are deleted, because it needs
`forge-core` compiled:

```bash
P=~/.fhir/packages
./scripts/generate-models.sh \
    --input "$P/hl7.fhir.r5.core#5.0.0/package" --version R5 \
    --release "R4=$P/hl7.fhir.r4.core#4.0.1/package" \
    --release "R6=$P/hl7.fhir.r6.core#6.0.0-snapshot1/package" \
    --output .scratch/gen
```

The input is the `package` folder of the core packages in the FHIR package cache (or the
`definitions.json.zip` that `./scripts/fetch-fhir-spec.sh --version R5` downloads; the resource
definitions are the same). Without `--release-types` every resource a further release also has gets
that release's class. Into the scratch folder the generator prints the hand-written resources too,
and that is how a hand-written one is kept up to date: its abstract class and its release classes
are hand-written code since 1.1.0, and the printed file says what the definitions make of them — which
elements are common, which backbones are shared in part, what each release adds and in what order
(`@ElementOrder`). Carry a change across by hand. Run `./gradlew spotlessApply` on what is copied in.

**The tables conversion reads** are written by the generator as well, into
`forge-core/src/main/resources/org/helex/forge/convert/`, each from
packages in the FHIR package cache:

```bash
OUT=forge-core/src/main/resources/org/helex/forge/convert
XVER=~/.fhir/packages/hl7.fhir.uv.xver
# The shape of every type of a release: its elements, their types and cardinality.
./gradlew :forge-gen:run --args="--input $HOME/.fhir/packages/hl7.fhir.r4.core#4.0.1/package --version R4 --shapes $OUT/shapes-r4.tsv"
./gradlew :forge-gen:run --args="--input $HOME/.fhir/packages/hl7.fhir.r5.core#5.0.0/package --version R5 --shapes $OUT/shapes-r5.tsv"
# The elements R5 holds under another name, where HL7's two element maps agree, and the R4
# xCode / xReference pairs they join into R5's CodeableReference x (lines marked joined).
./gradlew :forge-gen:run --args="--input $XVER-r4.r5#0.1.0/package --input $XVER-r5.r4#0.1.0/package --renames $OUT/renames-r4-r5.tsv"
# The codes of required bindings that are another code in the other release.
./gradlew :forge-gen:run --args="--input $XVER-r4.r5#0.1.0/package --codes $OUT/codes-r4-r5.tsv"
./gradlew :forge-gen:run --args="--input $XVER-r5.r4#0.1.0/package --codes $OUT/codes-r5-r4.tsv"
```

They are data, read at run time by `ReleaseShapes`, `Renames` and
`CodeMaps`; like a generated class they are not edited by hand.

---

## 7. How a module uses Forge — end-to-end

This is the typical shape of a HelexEMR module that stores FHIR types in
JSONB columns. Reading and writing the entity is the JSONB bridge's job
(`org.helex.commons:commons-anvil`, § 5), documented in the commons
repository; what Forge contributes is the typed fields and the validation.

```java
// 1. The entity — plain POJO, no JPA
@Getter @Setter
public class PatientEntity {
    private Long id;
    private String tenant;

    private LocalizedName name;          // ── JSONB
    private List<Identifier> identifiers; // ── JSONB
    private String gender;                // plain column
    private LocalDate birthDate;          // plain column
    private List<ContactPoint> telecom;   // ── JSONB
    private List<Address> address;        // ── JSONB
    private CodeableConcept maritalStatus;// ── JSONB

    // Audit columns — managed by database triggers
    private OffsetDateTime sysCreatedAt;
    private String sysCreatedBy;
    private String sysStatus;       // 'A' | 'C'
    private Integer sysVersion;
}

// 2. Validation — phase 1, before the repository saves it
public class PatientService {

    private final ForgeValidator validator;   // configured with HelexEMR rules
    private final PatientRepository repository;

    public void create(PatientEntity entity) {
        List<ValidationError> errors = validator.validate(entity, "mpi.patient");
        if (!errors.isEmpty()) {
            throw ApiError.VALIDATION_FAILED.toApiException(errors);
        }
        repository.save(entity);
    }
}
```

No `@Entity`, no `@Column`, no `@Version`, no `JpaRepository`, no JSONB
conversion boilerplate. The consumer writes *domain* code; Forge handles
the FHIR-shaped pieces.

---

## 8. Design decisions and trade-offs

| Decision | Rationale | Trade-off |
|---|---|---|
| **Plain POJOs, no HAPI FHIR** | Keep the internal hot path fast and the dependency tree shallow. | We re-implement the resources and data types that we need. Offset by generating the resources that need no hand-written shape. |
| **All datatypes hand-written** | A generator cannot express profile subclass identity (`Age extends Quantity`), typed backbone inner classes (`Timing.Repeat`), or constraint-only profiles (`SimpleQuantity`) without growing far beyond what resources need. | Every datatype is maintained by hand. `JavaEmitter` drops a generated field whose type is not in `HAND_WRITTEN_TYPES`, and `HandWrittenTypeDriftTest` fails when `ForgeCoreBootstrap` registers a type that set lacks. |
| **Base class + version subclass** | Most modules are version-agnostic and use the base. Only the FHIR API layer cares about the exact release. | Version-specific divergences must be handled explicitly; consumers can't rely on a single uniform shape. |
| **Generated code committed to Git** | Deterministic builds, reviewable diffs, no generator in CI. | Spec bumps require a manual generator run and code review. Acceptable — FHIR spec releases are infrequent. |
| **External descriptors for validation** | Generated classes stay untouched. Rules are declarative and testable in isolation. | Two places to look — the class definition and the registry — when reasoning about validation. |
| **Phase 1 (lightweight) vs phase 2 (HAPI)** | Internal API avoids HAPI overhead; FHIR API still gets full StructureDefinition validation. | Two validators to maintain. Phase 1 coverage must be explicit — anything not covered silently passes. |
| **Forge as an independent repo** | Lets Forge version independently and be consumed by non-monorepo services. Forces clean module boundaries. | One more repo to maintain and publish. Forge depends on no other HelexEMR library: everything it builds against is on Maven Central (§ 11). |
| **JSONB bridge in commons, not in Forge** | Non-server consumers (tests, report tools) can depend on models without pulling in JDBC, and Forge builds from Maven Central alone. | Server modules depend on two artifacts from two repositories. |
| **`jakarta.validation-api` as `compileOnly`** | Consumers choose their validation provider (Hibernate Validator, Jakarta EL, or none). | `@NotNull` etc. on Forge types are compile-time hints only. |

---

## 9. Boundaries and non-goals

Forge deliberately does **not** provide:

- A FHIR REST client (consumers use their own HTTP stack; `forge-xroad`
  carries the X-Road transport only — no FHIR semantics)
- A FHIR server framework (that's HAPI or another FHIR server)
- Full StructureDefinition validation (that's phase 2, outside Forge)
- Schema migration or DDL generation (that's Liquibase)
- A UI, form renderer, or template engine
- OAuth / SMART on FHIR (that's Keycloak)
- Multi-tenant row-level security (that's handled upstream by
  `SessionStore` + `SqlBuilder` in `commons-db`)

If a feature feels like it belongs in one of those layers, it does not
belong in Forge.

---

## 10. Versioning, releases, and compatibility

- **Version scheme:** semver — `MAJOR.MINOR.PATCH` (+ optional
  `-SNAPSHOT`).
- **0.x line:** the API is still stabilizing. Minor bumps may break
  callers; patch bumps do not.
- **1.0** will be cut once Forge is consumed by at least `mpi` and `cdr`
  in production and the registry API has been exercised by more than one
  module.
- **Version source:** the `version=` line in `gradle.properties`
  (overridable with `-Pversion=…`).
- **Artifacts published:**
  - Development: `publishToMavenLocal` → `~/.m2/repository/org/helex/forge/`
  - Release: GitHub Packages → `https://maven.pkg.github.com/helex-solutions/forge`
- **Release workflow:** `.github/workflows/publish.yml` runs on a push to
  `main` (touching `gradle.properties`, `build.gradle.kts`, `forge-*/**`
  or the workflow itself) and publishes only when the `gradle.properties`
  version is strictly greater than the latest `forge-core` version on
  GitHub Packages — or is a `-SNAPSHOT`, which is republished. A manual
  `workflow_dispatch` always publishes, optionally with a version typed into
  the form. Tests gate the publish, which runs the root `publish` task, so
  every module in `settings.gradle.kts` is published. A failed run opens a tracking issue. There is no tag-push
  trigger.
- **CI test reports** are uploaded by `ci.yml` and `publish.yml` on
  `if: failure()` only, with a 7-day retention — a green run has nothing in
  them anyone opens. Both steps carry **`continue-on-error: true`**, and that
  is deliberate: the GitHub Actions artifact quota is shared across the whole
  `helex-solutions` org, so a full quota from a *sibling* repo makes
  `upload-artifact` fail here through no fault of this one. Unguarded, that
  upload takes its job down with it and a run whose build and tests passed
  reports red. If you ever see a red job here whose every real step is
  green, read the step list before believing it. Forge itself was never a
  contributor: it runs no `docker/build-push-action`, so none of the
  `*.dockerbuild` build-record accretion that fills such a quota is
  generated here.

---

## 11. Supporting scripts

Operational tasks are wrapped in shell scripts under `scripts/` (see
[`scripts/README.md`](../scripts/README.md)):

| Script | Purpose |
|---|---|
| [`scripts/fetch-fhir-spec.sh`](../scripts/fetch-fhir-spec.sh) | Download the official FHIR R4/R5/R6 `definitions.json.zip` into `.scratch/`. |
| [`scripts/generate-models.sh`](../scripts/generate-models.sh) | Run `forge-gen` against a FHIR bundle or IG package with the standard arguments. |
| [`scripts/verify.sh`](../scripts/verify.sh) | Full pre-PR pipeline: `spotlessCheck` → `build` → `publishToMavenLocal` (and a check that the `forge-model`, `forge-core`, `forge-hl7-extensions` and `forge-gen` jars landed) → smoke-run `forge-gen --help`. `--apply-formatting` runs `spotlessApply` first; `--skip-publish` stops after `build`. |
| [`scripts/generators/`](../scripts/generators/) | Python generators for committed conformance and code: `forge-definitions-r5` and `-r6`, the HL7 UV extension classes and their `HL7ExtensionsBootstrap`, the X-Road wire FSH. |

All scripts are POSIX-compatible bash (macOS 3.2 and Ubuntu), accept `-h`,
and resolve their own paths so you can run them from any directory.

Building needs only JDK 25 and Maven Central: no package token, no
credentials and no other checkout, locally or in CI. No bootstrap step is
required. `mavenLocal()` is consulted only with `-PuseMavenLocal=true`, and
only for `org.helex.forge`. Publishing to GitHub Packages writes with the
job's own `GITHUB_TOKEN`, so no step holds a write-capable PAT.

## 12. Related documents

- [`docs/how-to.md`](how-to.md) — how to add a new FHIR model, data type,
  or extension to Forge. Covers the concrete `scripts/*` workflow for each
  scenario.
- `docs/validation.md` — phase-1 validation end-to-end: rule sources,
  `Validatable` interface, terminology integration, test patterns.
- [`docs/changelog.md`](changelog.md) — breaking changes and migration
  notes per version.
- `docs/executive-summary.md` — C-level framing: goals, value, and
  strategic rationale.
- [`docs/release-conversion.md`](release-conversion.md) — design, proposed:
  how a second FHIR release gets its classes (§ 4.3), where a converter
  between releases lives, and how the result is measured.
