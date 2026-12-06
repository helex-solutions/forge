# Forge

**Forge** (`org.helex.forge`) is HelexEMR's unified FHIR model library — data
types, resources, extensions, registry, lightweight validation, and a code
generator. It is the foundation used by every HelexEMR module that stores
FHIR types in PostgreSQL JSONB columns.

This repository is independent of the HelexEMR monorepo and is versioned on
its own. Artifacts are published to:

- **Local Maven** (`~/.m2/repository`) during development, via
  `./gradlew publishToMavenLocal`
- **GitHub Packages** for releases, via `./gradlew publish`, run by the
  `publish.yml` workflow when a push to `main` raises the `version=` line in
  `gradle.properties` above the latest published version (or on a manual
  `workflow_dispatch`)

## Modules

| Artifact | Purpose |
|---|---|
| `org.helex.forge:forge-model` | The FHIR data types (`org.helex.forge.datatype`), `org.helex.forge.util` and the phase-1 validation annotations and types (`org.helex.forge.validation`: `@TypeForged`, `@ForgeRequired`, `Validatable`, `ValidationError`, `TerminologyClient`, …). One runtime dependency, `jackson-annotations`; about 120 KB. For a consumer that stores or passes datatypes and never reads or writes a resource. |
| `org.helex.forge:forge-core` | Resources, the extension base classes and the HelexEMR extensions, registry, the phase-1 validator (`org.helex.forge.validator.ForgeValidator`), Jackson integration, release conversion. Depends on `forge-model` via `api`, so its consumers get the datatypes with unchanged imports. Country-neutral, and registers no HL7 standard extension: a jar adds its registrations through the `ForgeBootstrapContribution` service, as `forge-hl7-extensions` does. No database dependencies. |
| `org.helex.forge:forge-hl7-extensions` | The HL7 standard extensions (`hl7.fhir.uv.extensions.r5` 5.2.0), 631 classes in `org.helex.forge.extension.hl7`, registered by `HL7ExtensionsBootstrap` through `ForgeCoreBootstrap.init()` once the jar is on the classpath. Without it an HL7 extension URL resolves to no class, like any unregistered extension. |
| `org.helex.forge:forge-gen` | Code generator CLI that produces Forge model sources from FHIR StructureDefinition bundles. |
| `org.helex.forge:forge-model-gen` | Reusable emitter that turns logical-model StructureDefinitions into Java (Lombok POJOs or Jackson XML wire records). Generator-only; nothing depends on it at run time. See [forge-model-gen/README.md](forge-model-gen/README.md). |
| `org.helex.forge:forge-wearable` | Java POJOs generated from the wearable IG's logical models, one package per vendor (Apple, Google, Samsung, Fitbit, Polar). |
| `org.helex.forge:forge-wearable-import` | Streaming parsers that turn vendor wearable exports into `forge-wearable` models. |
| `org.helex.forge:forge-definitions-r5` | Resources only: the FHIR R5 core StructureDefinitions, ValueSets and CodeSystems a HAPI validator needs for the types in [`roots.txt`](forge-definitions-r5/roots.txt). Plus every HL7 extension Forge models (differential-only). See [docs/r5-base-definitions.md](docs/r5-base-definitions.md). |
| `org.helex.forge:forge-definitions-r6` | The same for FHIR R6 (`hl7.fhir.r6.core#6.0.0-snapshot1`): the types of [`roots.txt`](forge-definitions-r6/roots.txt) that R6 has, without HL7 extensions (HL7 publishes none for R6 yet). See [docs/r6-base-definitions.md](docs/r6-base-definitions.md). |
| `@helex-solutions/comm-client` (npm) | TypeScript STOMP-over-WebSocket client for the HelexEMR realtime gateway (COMM module). Lives at [`comm-client/`](comm-client/), publishes to GitHub Packages npm. Not wired into Gradle. |

The Estonian layer — `forge-ee` (the national CDA, the TIS exchange models and the registry
X-Road wire records), `forge-ee-xsl` (the national CDA display stylesheets), `forge-xroad` (the
X-Road transport) and `forge-ig-gen` with the `forge-ig/` logical models — is developed in its own
repository, `helex-solutions/forge-ee`, from 1.2.0 on. Its coordinates and Java packages are
unchanged, and it builds on the artifacts published from here.

Split out of `forge-core` after 1.0.4: the datatypes, `util` and the validation annotations →
`forge-model`; the HL7 standard extensions (`org.helex.forge.extension.hl7`) →
`forge-hl7-extensions`; `ForgeValidator` → package `org.helex.forge.validator` in `forge-core`.
Every other package and class name is unchanged.

The JSONB persistence bridge (formerly `forge-anvil`) now lives in commons as
`org.helex.commons:commons-anvil` (`org.helex.commons.anvil`).

## What Forge ships

- **44 hand-written datatypes** — every general-purpose, metadata,
  and special-purpose datatype HelexEMR uses (including the HelexEMR
  `ReferenceRange`), plus the `Any` / `Element` base classes, `Any`
  supporting FHIR primitive extensions.
- **40 hand-written resources** — 6 clinical base resources (Patient,
  Practitioner, PractitionerRole, Organization, Location, RelatedPerson),
  18 terminology, security and structural-conformance resources,
  11 knowledge-artifact / document resources hand-written in FHIR R5 shape
  (PlanDefinition, ActivityDefinition, Library, Questionnaire, Evidence,
  EvidenceVariable, Citation, ArtifactAssessment, Composition,
  DocumentReference, Group) with typed backbones, factories and the spec
  invariants as `Validatable` rules, the wire-format containers (Bundle,
  OperationOutcome, Parameters), and the HelexEMR resources `Space` and
  `SlotType` ([docs/helex-types/](docs/helex-types/README.md)).
- **178 generated resources** — the rest of FHIR R5, emitted by
  `forge-gen` from the official StructureDefinitions, choice elements
  (`value[x]`) as one field per type. Every generated file carries
  `@Generated("forge-gen")` and is safe to regenerate.
- **Dates that keep their precision** — `FhirDate` and `FhirDateTime` for
  the few FHIR fields where a year or a month is all that is known
  (`Patient.birthDate`, `deceasedDateTime`, `Condition.onsetDateTime`), and
  `DateTimeWithPrecision` for entities. See
  [`docs/architecture.md`](docs/architecture.md) § 4.7.
- **`Validatable` interface** — hand-written classes with rules implement
  it; `ForgeValidator` discovers implementations reflectively and
  aggregates their errors.
- **Primitive extension support** — `_birthDate`, `_gender`, etc.
  round-trip via `Any.notSoPrimitives`; `ForgeMapper` reads them back.

See [`docs/changelog.md`](docs/changelog.md) for breaking changes per
version, [`docs/architecture.md`](docs/architecture.md) for the
detailed architecture, and [`docs/validation.md`](docs/validation.md) for
how phase-1 validation works end-to-end.

## Quick start

```bash
# Full pipeline: spotlessCheck → build → publishToMavenLocal → forge-gen smoke run
./scripts/verify.sh
```

Java 25 is required. The Gradle wrapper handles the Gradle distribution; the
build compiles with a Java 25 toolchain, which Gradle finds among the JDKs
installed on your machine (no toolchain download repository is configured, so
install a JDK 25 first).

Building needs nothing else: every dependency resolves from Maven Central,
so no package token or extra checkout is required, and every module builds
from a fresh clone.

## Scripts

Project-supporting scripts live in [`scripts/`](scripts/) and are documented
in [`scripts/README.md`](scripts/README.md).

| Script | Purpose |
|---|---|
| [`scripts/fetch-fhir-spec.sh`](scripts/fetch-fhir-spec.sh) | Download the FHIR R4/R5/R6 `definitions.json.zip` into `.scratch/`. |
| [`scripts/generate-models.sh`](scripts/generate-models.sh) | Run `forge-gen` against a FHIR bundle or IG package. |
| [`scripts/check-naming.sh`](scripts/check-naming.sh) | Naming gate over the tracked files (`--stdin` for a PR title, body and commit messages); run by the `naming` CI job. |
| [`scripts/verify.sh`](scripts/verify.sh) | Full pre-PR pipeline. Pass `--apply-formatting` to run `spotlessApply` first. |
| [`scripts/generators/`](scripts/generators/) | Python generators for committed conformance: `forge-definitions-r5` and `-r6`, the HL7 UV extensions, the X-Road wire FSH. |

All scripts accept `-h` / `--help` and work on both macOS (bash 3.2) and
Ubuntu.

## Manual equivalents

If you prefer to invoke Gradle directly:

```bash
./gradlew spotlessCheck build publishToMavenLocal
```

Consumers add `mavenLocal()` (or the `https://maven.pkg.github.com/helex-solutions/forge`
GitHub Packages repository, with credentials that can read its packages) to
their repositories block and depend on the modules they need, at the version
in [`gradle.properties`](gradle.properties):

```kotlin
dependencies {
    api("org.helex.forge:forge-core:1.0.0")
    // Only if you read or write HL7 standard extensions as typed classes:
    implementation("org.helex.forge:forge-hl7-extensions:1.0.0")
}
```

A library that only stores or passes datatypes depends on `org.helex.forge:forge-model` instead.

The generators (`forge-gen`, `forge-model-gen`) are build-time
tools; nothing needs them on a runtime classpath.

## Running the generator

```bash
./scripts/fetch-fhir-spec.sh --version R5
./scripts/generate-models.sh --input .scratch/fhir-r5-definitions.json.zip --version R5
```

See [`docs/how-to.md`](docs/how-to.md) for complete
walkthroughs of adding data types, resources, and IG extensions.

## Documentation

- [`docs/architecture.md`](docs/architecture.md) — detailed architecture
  reference for engineers and architects.
- [`docs/how-to.md`](docs/how-to.md) — step-by-step manual
  for adding new FHIR models, resources, and extensions.
- [`docs/validation.md`](docs/validation.md) — how phase-1 validation
  works end-to-end, including rule sources, terminology integration, and
  wiring into a Spring service.
- [`docs/changelog.md`](docs/changelog.md) — breaking changes and
  migration notes per version.
- [`docs/ide-setup.md`](docs/ide-setup.md) — IDE onboarding for IntelliJ
  and VS Code.
- [`docs/executive-summary.md`](docs/executive-summary.md) — C-level
  framing: goals, values, investment, and success metrics.
- [`docs/r5-base-definitions.md`](docs/r5-base-definitions.md) — what
  `forge-definitions-r5` ships and how to regenerate it;
  [`docs/r6-base-definitions.md`](docs/r6-base-definitions.md) the same for R6.
- [`docs/helex-types/`](docs/helex-types/README.md) — the Helex-specific
  types: `ReferenceRange`, `SlotType`, `Space`.
- Module READMEs: [`forge-model-gen`](forge-model-gen/README.md),
  [`comm-client`](comm-client/README.md).

## Conventions

This repo follows the same conventions as the HelexEMR monorepo:

- Feature branches + PR. Never commit to `main` directly.
- Branch naming: `feature/{topic}`, `fix/{topic}`, `docs/{topic}`.
- No AI attribution in commits (no `Co-Authored-By` lines). Commit messages
  describe the *why*, not the *what*.
- Java 25, plain POJOs + Jackson. No HAPI FHIR anywhere, and no Spring Boot,
  JPA or Hibernate in the model modules (see [`docs/architecture.md`](docs/architecture.md)).
- SonarQube: [`sonar-project.properties`](sonar-project.properties) holds the scanner settings and the false-positive register, [`sonar-hotspot-reviews.tsv`](sonar-hotspot-reviews.tsv) the hotspot reviews.

## License and third-party material

Forge is licensed under the [Apache License 2.0](LICENSE). It redistributes and
builds on material from the HL7® FHIR® standard (CC0), HL7 V3 / CDA® R2 XML
schemas (HL7's BSD-style terms, kept in each file) and Estonian national
e-health schemas and samples. [`NOTICE`](NOTICE) lists each source, its terms
and the third-party terminologies (SNOMED CT®, LOINC®, UCUM) that need their
own licences. `LICENSE` and `NOTICE` ship in every jar under `META-INF/`.

This product includes software developed by Health Level Seven.

HL7, FHIR, CDA and the FHIR [FLAME DESIGN] are the registered trademarks of
Health Level Seven International and their use does not constitute endorsement
by HL7.
