# Forge — Adding New Models

> **Audience:** Engineers who need to add a FHIR resource, a FHIR data type,
> or an Implementation Guide extension to Forge.
> **Pre-requisites:** You can build Forge locally (`./gradlew build` passes),
> you understand the architecture at a high level (read `docs/architecture.md`
> first), and you have the FHIR spec or IG package at hand.

Module layout: `forge-core` is country-neutral; the Estonian layer (`forge-ee`,
`forge-ee-xsl`, `forge-xroad`, `forge-ig-gen`) lives in the separate repository
`helex-solutions/forge-ee`. The datatypes, `util` and the validation annotations are in
`forge-model`, the HL7 standard extensions in `forge-hl7-extensions`, and
`ForgeValidator` is `org.helex.forge.validator.ForgeValidator`.

This manual walks through the concrete, step-by-step workflow for the four
scenarios that come up in practice:

1. [Adding a FHIR **data type**](#1-adding-a-fhir-data-type) (always hand-written)
2. [Adding a generated FHIR **resource**](#2-adding-a-generated-fhir-resource)
3. [Adding an IG **extension**](#3-adding-an-ig-extension)
4. [Adding a **hand-written** HelexEMR-specific type](#4-adding-a-hand-written-helexemr-specific-type)

Each section shows the files you create or change, the annotations and
registrations required, how to wire validation, how to test, and how to
publish the change.

Before you start, skim [§ When to generate vs hand-write](#when-to-generate-vs-hand-write),
[§ Tooling: the `scripts/` folder](#tooling-the-scripts-folder), and
[§ Checklist](#checklist).

---

## Tooling: the `scripts/` folder

Three shell scripts under [`scripts/`](../scripts/) cover the recurring tasks
in the workflows below. Each accepts `-h` / `--help`, runs on both macOS
(bash 3.2) and Ubuntu, and resolves its own path so you can invoke it from
anywhere. See [`scripts/README.md`](../scripts/README.md) for the full index.

| Script | When you use it |
|---|---|
| [`scripts/fetch-fhir-spec.sh`](../scripts/fetch-fhir-spec.sh) | Downloads the FHIR R4/R5/R6 `definitions.json.zip` into `.scratch/` (gitignored). Input for `generate-models.sh`. |
| [`scripts/generate-models.sh`](../scripts/generate-models.sh) | Runs `forge-gen` (`./gradlew :forge-gen:run`) against a downloaded FHIR bundle or StructureDefinition JSON. Writes sources into `forge-core/src/main/java/` unless `--output` says otherwise. |
| [`scripts/verify.sh`](../scripts/verify.sh) | Full verification pipeline before opening a PR: `spotlessCheck` → `build` → `publishToMavenLocal` → smoke-run `forge-gen`. Pass `--apply-formatting` to run `spotlessApply` first. |

**Quick bootstrap on a new checkout:**

```bash
./scripts/verify.sh              # full build + test + publish
```

Building needs only JDK 25 and Maven Central: no package token or other
checkout. See [`architecture.md` § 11](architecture.md#11-supporting-scripts).

---

## When to generate vs hand-write

| Situation | Approach |
|---|---|
| FHIR **data type** (complex type, profile such as `Age`) | **Hand-write** — the generator never emits datatypes |
| FHIR R5 **resource** that needs no curated shape | **Generate** with `forge-gen` |
| FHIR resource whose shape is load-bearing (typed backbones, kept precision, validation rules) | **Hand-write** |
| **Extension** defined by an IG (HelexEMR, Estonian base, HL7) | **Hand-write** an `ExtensionModel` subclass (`forge-gen --emit-extensions` can draft one from the StructureDefinition) |
| Type is a HelexEMR business concept with no FHIR equivalent (e.g. `LocalizedName`) | **Hand-write** |
| One-off constraint on a type that already exists | Use a `ForgeDescriptor` — do *not* hand-edit a generated class |
| Validation rule that varies per tenant | Register it at runtime via `ForgeRegistry`, not in the class |

**Rule of thumb:** generated classes carry `@Generated("forge-gen")` and are
**never** hand-edited. If you find yourself wanting to, the right answer is
a descriptor, a registry entry, or a new hand-written helper class in a
neighbouring package.

---

## 1. Adding a FHIR data type

Every datatype in Forge is hand-written: `forge-gen` emits resources only,
and a field of a generated resource whose type Forge does not model is
dropped. Adding a datatype is therefore what makes such fields appear the
next time the resources are regenerated. The example below adds R5
`MarketingStatus`, which Forge does not model today.

### 1.1 Prepare the spec input

Keep the R5 StructureDefinition of the type at hand (from
<https://hl7.org/fhir/R5/>, or from the bundle that
[`scripts/fetch-fhir-spec.sh`](../scripts/fetch-fhir-spec.sh) downloads
into the gitignored `.scratch/` directory):

```bash
./scripts/fetch-fhir-spec.sh --version R5
# writes .scratch/fhir-r5-definitions.json.zip
```

### 1.2 Write the class

Create a feature branch first, from the repository root:

```bash
git checkout -b feature/add-marketing-status
```

Write the class in `forge-model/src/main/java/org/helex/forge/datatype/`.
Of Jackson it may import `com.fasterxml.jackson.annotation` only, since that
is `forge-model`'s one dependency. It extends `Element` (or `BackboneElement`, or `Quantity` for a Quantity
profile), carries the Lombok trio and `@TypeForged` with the canonical URL:

```java
// forge-model/src/main/java/org/helex/forge/datatype/MarketingStatus.java
package org.helex.forge.datatype;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.validation.TypeForged;

@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/MarketingStatus")
public class MarketingStatus extends BackboneElement {
    private CodeableConcept country;
    private CodeableConcept jurisdiction;
    private CodeableConcept status;
    private Period dateRange;
    private java.time.OffsetDateTime restoreDate;
}
```

For list fields add `addX(...)` helpers that delegate to
`org.helex.forge.util.Lists.add()` where they improve ergonomics (see
`HumanName.addGiven`).

### 1.3 Register it

Two registrations, both by hand:

- `ForgeCoreBootstrap.registerDatatypes()` — puts the URL in `ForgeUrls`
  and the class in `ForgeVersionRegistry` (as itself, for R4, R5 and R6):

  ```java
  register("http://hl7.org/fhir/StructureDefinition/MarketingStatus", MarketingStatus.class);
  ```

- `ForgeGenerator.HAND_WRITTEN_TYPES` in `forge-gen` — the allow-list the
  generator checks before it emits a field of this type.
  `HandWrittenTypeDriftTest` fails if the bootstrap registers a type the
  list lacks.

### 1.4 Add validation rules (if any)

A hand-written class with rules implements `Validatable` and puts
mandatory fields, terminology bindings and cross-field invariants in one
`validate(TerminologyClient)` method. It returns `List<ValidationError>`
and never throws:

```java
public class MarketingStatus extends BackboneElement implements Validatable {
    // ... fields ...

    @Override
    public List<ValidationError> validate(TerminologyClient tc) {
        List<ValidationError> errors = new ArrayList<>();
        if (status == null) {
            errors.add(new ValidationError("status", "required", "MarketingStatus.status is required"));
        }
        return errors;
    }
}
```

`ForgeValidator` calls it during its graph walk and prefixes the paths.
See [`validation.md`](validation.md).

### 1.5 Write the tests

Add a round-trip case to `DatatypeRoundTripTest` (in
`forge-core/src/test/java/org/helex/forge/datatype/`, since it needs
`ForgeMapper`) and, if the type has rules, a case to `DatatypeValidateTest`
(in `forge-model/src/test/java/org/helex/forge/datatype/`):

```java
@Test
void marketingStatusRoundTrip() {
    MarketingStatus ms = new MarketingStatus()
            .setStatus(new CodeableConcept().setText("active"))
            .setDateRange(new Period().setStart(OffsetDateTime.parse("2026-01-01T00:00:00Z")));
    assertRoundTrip(ms, MarketingStatus.class);
}
```

### 1.6 Regenerate, build and publish locally

If generated resources have fields of the new type, regenerate the R5
resources so those fields appear — see
[`architecture.md` § 6.3](architecture.md#63-what-gets-generated). Then:

```bash
./scripts/verify.sh --apply-formatting
```

`verify.sh` runs `spotlessApply`, `spotlessCheck`, `build`,
`publishToMavenLocal`, checks that the `forge-model`, `forge-core`,
`forge-hl7-extensions` and `forge-gen` jars landed in `~/.m2`, and smoke-runs the `forge-gen` CLI.
Downstream consumers that resolve `org.helex.forge:forge-core` from
`mavenLocal` will pick up the new type on their next build.

### 1.7 Open a PR

```bash
git add forge-model/src/main/java/org/helex/forge/datatype/MarketingStatus.java \
        forge-core/src/main/java/org/helex/forge/registry/ForgeCoreBootstrap.java \
        forge-gen/src/main/java/org/helex/forge/gen/ForgeGenerator.java \
        forge-core/src/test/java/org/helex/forge/datatype/DatatypeRoundTripTest.java
git commit -m "Model MarketingStatus so generated resources keep it"
git push -u origin feature/add-marketing-status
gh pr create --title "Add the MarketingStatus datatype (R5)" --body "Hand-written from the R5 StructureDefinition."
```

---

## 2. Adding a generated FHIR resource

Resources are the one thing `forge-gen` generates. The committed
generated resources are FHIR **R5** and carry `@Generated("forge-gen")`;
they are regenerated as a set, never hand-edited. Some points:

1. **Output package** is `org.helex.forge.resource`; the base class is
   `DomainResource`.
2. **Hand-written instead** — when a resource's shape is load-bearing
   (typed backbones a caller relies on, a `FhirDate`, validation rules),
   hand-write it like a datatype (§ 1), register it in
   `ForgeCoreBootstrap.registerResources()` and add it to
   `HAND_WRITTEN_TYPES`; the generator will not overwrite a file without
   `@Generated("forge-gen")`. A single field that needs another Java type
   goes into `JavaEmitter.FIELD_TYPE_OVERRIDES` instead.
3. **Registration** — the generator emits no registration code. Reading a
   resource by `resourceType` (`ForgeMapper.readResource`) needs none; a
   generated resource that must resolve through `ForgeUrls` (an IG profile
   maps onto it) is added to `ForgeCoreBootstrap` by hand.
4. **Search parameters** are not modelled in Forge.
5. **Profiles** — most HelexEMR modules care about a specific *profile* on
   top of the base resource, not the raw resource. A profile does **not**
   produce a new Forge class: `ForgeCoreBootstrap` maps the profile URL to
   the base class (`ee-patient` → `Patient`), and profile rules are
   registered with `registry.registerEntity(...)`.

### 2.1 Example — regenerating the R5 resources

The generator needs `forge-core` compiled, so it cannot run in place once
the generated classes are deleted. Generate into a scratch directory and
copy the `@Generated("forge-gen")` classes over:

```bash
./scripts/fetch-fhir-spec.sh --version R5
./scripts/generate-models.sh \
    --input .scratch/fhir-r5-definitions.json.zip \
    --output .scratch/gen-r5
```

To emit a few resources only, run `forge-gen` directly with `--only`
(and `--dry-run` to see the plan without writing):

```bash
./gradlew :forge-gen:run --args="--input .scratch/fhir-r5-definitions.json.zip --only Encounter,Observation --output .scratch/gen-r5 --dry-run"
```

Review the diff, then run `./scripts/verify.sh`.

### 2.2 Profiles on a resource

Don't attempt to model a profile as a subclass. Instead, register
entity-level rules:

```java
registry.registerEntity("mpi.patient", desc -> desc
    .required("identifier")
    .required("name")
    .binding("gender",
             "http://hl7.org/fhir/ValueSet/administrative-gender",
             BindingStrength.REQUIRED));
```

The entity path (`"mpi.patient"`) is matched at validation time and its
rules compose with the type-level rules registered on `Patient`.

---

## 3. Adding an IG extension

Every IG extension becomes its own Forge class under an **IG-scoped
sub-package**. Pick the package based on the defining IG:

| Package | Defining IG | Base URL |
|---|---|---|
| `org.helex.forge.extension.helex` | HelexEMR IG | `https://helex.org/fhir/StructureDefinition/` |
| `org.helex.forge.ee.extension` (in `forge-ee`) | Estonian base IG | `https://fhir.ee/base/StructureDefinition/` |
| `org.helex.forge.extension.hl7` (in `forge-hl7-extensions`) | HL7 standard extensions (`hl7.fhir.uv.extensions.r5`) | `http://hl7.org/fhir/StructureDefinition/` |

Class names end in `Extension` (`PatientTypeExtension`,
`EeAdsAdrIdExtension`). The `hl7` package is generated as a set by
`scripts/generators/gen-hl7-uv-extensions.py` (with its
`HL7ExtensionsBootstrap`, the jar's `ForgeBootstrapContribution`, from
`gen-hl7-uv-bootstrap.py`); add an HL7 extension there by regenerating, not
by hand.

### 3.1 Simple extension (single-value)

Suppose the HelexEMR IG defines a new extension:

```fsh
Extension: HelexTenantId
Id: helex-tenant-id
* value[x] only Identifier
```

The corresponding Forge class is:

```java
// forge-core/src/main/java/org/helex/forge/extension/helex/TenantIdExtension.java
package org.helex.forge.extension.helex;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Identifier;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "https://helex.org/fhir/StructureDefinition/helex-tenant-id")
public class TenantIdExtension extends ExtensionModel {

    /** value[x] only Identifier — constrained by profile. */
    private Identifier value;
}
```

Then register the URL in `ForgeCoreBootstrap.registerHelexExtensions()`,
next to the other HelexEMR extensions (an extension class that is not
registered is read as `UnknownExtension`):

```java
registerExtension(
        "https://helex.org/fhir/StructureDefinition/helex-tenant-id", TenantIdExtension.class);
```

Extensions are not in `HAND_WRITTEN_TYPES`; the drift test skips them.

A national IG's extension never goes in `forge-core`, which is
country-neutral. An Estonian one goes in `forge-ee`, in the
`helex-solutions/forge-ee` repository (`forge-ee/src/main/java/org/helex/forge/ee/extension/`) and is registered in
`org.helex.forge.ee.EeBootstrap`, the `ForgeBootstrapContribution` that
`ForgeCoreBootstrap.init()` runs when `forge-ee` is on the classpath:

```java
ForgeUrls.register("https://fhir.ee/base/StructureDefinition/ee-ehak", EeEhakExtension.class);
```

To draft one from the IG package, `forge-gen --emit-extensions
--extension-package org.helex.forge.ee.extension` writes into
`forge-ee/src/main/java` by default. A new country gets a jar and a
contribution of its own the same way; see `docs/architecture.md` § 3.1.

### 3.2 Complex extension with sub-extensions

When an extension has nested `extension[]` entries, model them as **inner
classes** of the parent. Example:

```fsh
Extension: PatientContactPreferences
* extension contains
    preferredMethod 1..1 and
    preferredTime   0..1 and
    language        0..*
* extension[preferredMethod].value[x] only code
* extension[preferredTime].value[x] only Period
* extension[language].value[x] only CodeableConcept
```

```java
package org.helex.forge.extension.helex;

import java.util.List;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.datatype.Period;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.BindingStrength;
import org.helex.forge.validation.ForgeBinding;
import org.helex.forge.validation.TypeForged;

@TypeForged(url = "https://helex.org/fhir/StructureDefinition/helex-contact-preferences")
public class ContactPreferencesExtension extends ExtensionModel {

    private PreferredMethod preferredMethod;   // 1..1
    private PreferredTime preferredTime;       // 0..1
    private List<Language> language;           // 0..*

    // ... getters / setters ...

    public static class PreferredMethod extends ExtensionModel {
        private String value;                   // value[x] only code
        // ... getters / setters ...
    }

    public static class PreferredTime extends ExtensionModel {
        private Period value;                   // value[x] only Period
    }

    public static class Language extends ExtensionModel {
        @ForgeBinding(valueSet = "http://hl7.org/fhir/ValueSet/languages",
                      strength = BindingStrength.REQUIRED)
        private CodeableConcept value;
    }
}
```

If the extension's StructureDefinition JSON is at hand, `forge-gen` can
draft the class (simple and slice-based complex extensions) and a
`name<TAB>url` manifest for the registration. It reads `.json` files, a
directory of them, or a `definitions.json.zip` — not an IG `.tgz`:

```bash
./gradlew :forge-gen:run --args="--input /path/to/StructureDefinition-helex-tenant-id.json --emit-extensions --extension-package org.helex.forge.extension.helex --output .scratch/gen-ext --extension-manifest .scratch/gen-ext/manifest.tsv"
```

Review the draft, move it into the package, and register it as above.

### 3.3 Extension validation

Validation of extensions is layered:

1. **Type constraint** — the `value` field is typed, so Jackson rejects
   wrong types at deserialization.
2. **Terminology binding** — `@ForgeBinding` on the value field calls the
   `TerminologyClient` during phase-1 validation.
3. **Required check** — `@ForgeRequired` on the value field, or a
   descriptor registered for the extension class.
4. **Phase-2 StructureDefinition validation** — handled outside Forge, for
   the FHIR API boundary only.

### 3.4 Smoke test

```java
@Test
void tenantIdRoundTrip() {
    TenantIdExtension ext = new TenantIdExtension()
        .setValue(new Identifier().setSystem("helex-tenant").setValue("tenant-123"));

    String json = ForgeMapper.toJson(ext);
    TenantIdExtension back = ForgeMapper.fromJson(json, TenantIdExtension.class);

    assertThat(back.getValue().getSystem()).isEqualTo("helex-tenant");
    assertThat(back.getValue().getValue()).isEqualTo("tenant-123");
}
```

---

## 4. Adding a hand-written HelexEMR-specific type

A HelexEMR-specific type is one with no FHIR equivalent — today
`LocalizedName`, `DateTimeWithPrecision`, `DateRange` and `ReferenceRange`.
When you do need a new one:

1. **Pick the right package.** Most HelexEMR-specific types belong in
   `org.helex.forge.datatype` because they sit next to generated data
   types on entity fields.
2. **Annotate with `@TypeForged`.** This tells the JSONB persistence
   bridge to treat fields of this type as JSONB-backed (an `Element`
   subclass is JSONB-backed anyway). The bridge (formerly `forge-anvil`)
   now lives in commons as `org.helex.commons:commons-anvil`
   (`org.helex.commons.anvil`). Give the type a HelexEMR URL and register
   it in `ForgeCoreBootstrap` and `HAND_WRITTEN_TYPES` as in § 1.3:

    ```java
    @TypeForged(url = "https://helex.org/fhir/StructureDefinition/MyType")
    public class MyType extends Element { ... }
    ```

3. **Keep FHIR-specific serialization in `ForgeModule`** — not in custom
   `toString()` / `parse()` methods, and not as Jackson annotations on the
   model: Jackson 3 consumers read the same annotations. (`FhirDate` /
   `FhirDateTime`'s `@JsonValue` / `@JsonCreator` are the one approved
   exception; ask before adding another.)
4. **Add a smoke test** covering:
    - Jackson round-trip via `ForgeMapper.toJson` / `fromJson`
    - Equality and hashcode if the type is used as a map key
    - Any HelexEMR-specific semantics (e.g. `LocalizedName`'s fallback
      chain)

Consider whether the type should live in a different library entirely
(e.g. a HelexEMR commons module) before adding it to Forge. Forge is for
FHIR-shaped types; a HelexEMR-specific concept that *only* coincidentally
lands in a JSONB column probably belongs elsewhere.

---

## Checklist

Use this checklist before opening a PR for any model change. If any box
can't be ticked, fix it first.

**Design**

- [ ] Decided generate vs hand-write correctly (see the table above).
- [ ] For generated code: ran `forge-gen` locally, did not hand-edit the
      result.
- [ ] For extensions: placed in the correct IG-scoped sub-package.
- [ ] Validation rules live in `Validatable.validate()` on hand-written
      classes, or in `ForgeDescriptor`s — never inside generated classes.

**Registration**

- [ ] Registered in `ForgeCoreBootstrap` (which fills `ForgeUrls` and
      `ForgeVersionRegistry`).
- [ ] Datatypes and hand-written resources added to
      `ForgeGenerator.HAND_WRITTEN_TYPES`.
- [ ] `@TypeForged` annotation present, with `url` set where possible.

**Tests**

- [ ] Jackson round-trip test passes (`ForgeMapper.toJson` → `fromJson`;
      `DatatypeRoundTripTest` for a datatype).
- [ ] Validation rules have unit tests (`DatatypeValidateTest` for a
      datatype, or via `ForgeValidator`).

**Build & publish**

- [ ] `./scripts/verify.sh` passes end-to-end (or `./scripts/verify.sh
      --apply-formatting` if you touched formatting).
- [ ] If you touched a datatype or resource others depend on: regenerated
      the R5 resources (§ 2.1) and rebuilt.
- [ ] Downstream consumers that depend on `mavenLocal` can resolve the new
      artifact.

**Review**

- [ ] PR title under 70 chars.
- [ ] Commit message explains *why*, not *what*.
- [ ] No `Co-Authored-By` line.
- [ ] For IG extensions: PR description links to the FSH profile or
      IG page that defines the extension.
- [ ] For FHIR core types: PR description names the spec version and the
      downloaded bundle filename.

---

## Troubleshooting

**Jackson throws on a field I added to a generated class.**

- Don't edit generated classes. If the field's type is a datatype Forge
  does not model, the generator dropped it: add the datatype (§ 1) and
  regenerate. If the resource needs a curated shape, hand-write it (§ 2).

**Validation rule isn't firing.**

- `ForgeValidator` runs `Validatable.validate()` on every object it walks,
  but descriptor rules only for types and entity paths you registered.
  Check that your `registry.register(...)` / `registerEntity(...)` calls
  run at application startup.
- `@ForgeBinding` fields require a `TerminologyClient` implementation that
  actually calls a terminology server. The `TerminologyClient.NOOP`
  default trusts everything.

**`ForgeUrls.getClass(url)` returns empty.**

- `ForgeCoreBootstrap.init()` hasn't run. Call it once at startup (it is
  idempotent); tests call it explicitly.
- The class is not registered: most generated resources are not in
  `ForgeUrls` (§ 2, point 3).
