# Forge — Phase-1 Validation

> **Audience:** Engineers wiring `ForgeValidator` into a HelexEMR service, or
> adding new validation rules to a hand-written Forge datatype / resource.
> **Depth:** End-to-end: rule sources, execution model, terminology integration,
> error reporting, testing.
>
> Module moves: `forge-cda`, `forge-exchange` and the five registry X-Road modules (`forge-xroad-kirst`, `-rets`, `-tam`, `-rr`, `-ravimiregister`) → `forge-ee`; `forge-cda-xsl` → `forge-ee-xsl`. `forge-core` is country-neutral. Split out of `forge-core`: the datatypes, `util` and the validation annotations → `forge-model`; the HL7 standard extensions → `forge-hl7-extensions`; `ForgeValidator` → `org.helex.forge.validator`.

Forge's phase-1 validation catches the common-case errors before a resource
hits the database: missing mandatory fields, codes outside their bound
valueset, cross-field invariants like `Period.start > Period.end`. Phase 2
(full StructureDefinition validation via HAPI) runs at the FHIR API
boundary and is out of scope for this document.

Where the pieces live: the annotations (`@ForgeRequired`, `@ForgeBinding`,
`@ForgePattern`, `@TypeForged`), `Validatable`, `ValidationError`,
`ForgeDescriptor`, `BindingStrength` and `TerminologyClient` are
`org.helex.forge.validation` in `forge-model`, next to the datatypes that
use them. The validator that applies them reads the `ForgeRegistry`, so it
is `org.helex.forge.validator.ForgeValidator` in `forge-core`.

## Rule sources

Forge has **three** rule sources, applied in order by `ForgeValidator` during
a reflective walk of the object graph:

### 1. `Validatable.validate(TerminologyClient)` on hand-written classes

The primary source. Hand-written datatypes and resources that carry rules
implement the `Validatable` interface and put **mandatory checks, terminology
bindings, and cross-field invariants** directly in the `validate()` method
body.

```java
@Getter @Setter @Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Period")
public class Period extends Element implements Validatable {

    private OffsetDateTime start;
    private OffsetDateTime end;

    @Override
    public List<ValidationError> validate(TerminologyClient tc) {
        List<ValidationError> errors = new ArrayList<>();
        if (start != null && end != null && start.isAfter(end)) {
            errors.add(new ValidationError(
                "end", "per-1",
                "Period.start must be before or equal to Period.end"));
        }
        return errors;
    }
}
```

Rules of the road for `validate()`:

- **Return a non-null `List<ValidationError>`**; empty means "no errors".
- **Never throw.** Collect errors and return them.
- **Do not recurse into child elements.** The walker handles that.
- **Field paths are relative** to the implementing class; the walker
  prepends the outer path.
- **Honour `TerminologyClient.NOOP`** semantics — NOOP always returns
  `true`, so any binding check against NOOP passes. This lets unit tests
  run without a real terminology server.

### 2. Field annotations

Three declarative annotations in `org.helex.forge.validation` are read
reflectively by the validator, field by field:

- `@ForgeRequired` — mandatory field (FHIR cardinality 1..1); optional
  `message`
- `@ForgeBinding(valueSet = "...", strength = BindingStrength.REQUIRED)` —
  terminology binding on a `String` code, `Coding` or `CodeableConcept`
  field (`EXAMPLE` strength is never checked)
- `@ForgePattern("...")` — regex pattern for a `String` primitive; optional
  `message`

They suit a class whose rules are a plain field-level binding — today the
HelexEMR extensions in `org.helex.forge.extension.helex` use `@ForgeBinding`.
The generated resources (`forge-gen`) carry **no** validation annotations
and do not implement `Validatable`; rules for them come from descriptors
(below). Hand-written classes generally prefer `validate()` because it is
more expressive, but mixing both approaches is supported.

### 3. Descriptor-based type and entity rules

`ForgeRegistry` stores `ForgeDescriptor` rule sets (`required`, `binding`,
`pattern`) either against a **class** (`register(Class, ...)` — applied to
every instance the walker visits) or against an **entity path** string like
`"mpi.patient"` (`registerEntity(...)` — applied once to the root object).
Services register rules programmatically at startup:

```java
ForgeRegistry registry = new ForgeRegistry();
registry.registerEntity("mpi.patient", desc -> desc
    .required("gender")
    .binding("gender",
             "http://hl7.org/fhir/ValueSet/administrative-gender",
             BindingStrength.REQUIRED));
```

Entity rules compose with type-level and class-level rules: when you call
`validator.validate(patient, "mpi.patient")`, **all three** sources fire and
their errors are aggregated. Annotation and descriptor rules report the codes
`required`, `pattern` and `binding`.

## Execution model

`ForgeValidator.validate(value, entityPath)` does the following:

1. **Walks the object graph** reflectively using a visited-set to prevent
   cycles. Only types in `org.helex.forge.datatype`, `org.helex.forge.resource`,
   `org.helex.forge.extension`, or annotated with `@TypeForged` are
   descended into — JDK internals like `HashMap` are never reflected upon.
2. For each visited object:
   - Applies any registered type descriptor from `ForgeRegistry`.
   - If the object is `Validatable`, calls `validate(tc)` and merges the
     returned errors with the outer path prefixed to each error's `path`.
   - Walks each declared field, recursing into lists / maps / nested
     elements.
   - Reads field-level annotations (`@ForgeRequired`, `@ForgeBinding`,
     `@ForgePattern`) for generated-code support.
3. After the walk, applies any entity descriptor registered for the
   supplied `entityPath`.
4. Returns the accumulated `List<ValidationError>`.

Each error carries three fields:

- `path` — e.g. `mpi.patient.identifier[0].system` — the full field path.
- `code` — the rule identifier (e.g. `per-1`, `ext-1`, `qty-3`,
  `identifier-use`). Use FHIR invariant keys where they exist.
- `message` — a human-readable description.

## Terminology integration

`TerminologyClient` is a single-method interface:

```java
public interface TerminologyClient {
    boolean validateCode(String valueSetUrl, String system, String code);

    TerminologyClient NOOP = (vs, sys, code) -> true;
}
```

Forge does **not** ship an HTTP implementation. Consumers provide one. In
HelexEMR the implementation delegates to the terminology server's FHIR
`$validate-code` operation with a per-process Caffeine cache (4h TTL,
event-invalidated on ValueSet changes — see the HelexEMR
`docs/architecture/fhir/09-fhir-conformance.md` document).

Example stub for tests:

```java
TerminologyClient accepting = (vs, sys, code) -> true;
TerminologyClient rejecting = (vs, sys, code) -> false;
TerminologyClient strict = (vs, sys, code) ->
    "male".equals(code) || "female".equals(code);

ForgeValidator v = new ForgeValidator(new ForgeRegistry(), strict);
List<ValidationError> errors = v.validate(
    new Patient().setGender("banana"), "mpi.patient");
```

## Wiring the validator into a HelexEMR service

Typical Spring Boot bootstrap:

```java
@Configuration
public class ForgeValidationConfig {

    @Bean
    public ForgeRegistry forgeRegistry() {
        ForgeCoreBootstrap.init();        // register all built-in types
        ForgeRegistry registry = new ForgeRegistry();
        registry.registerEntity("mpi.patient", desc -> desc
            .required("gender")
            .binding("gender",
                     "http://hl7.org/fhir/ValueSet/administrative-gender",
                     BindingStrength.REQUIRED));
        // ... more entity rules per module
        return registry;
    }

    @Bean
    public TerminologyClient terminologyClient(WebClient terminologyServer) {
        return new CachingTerminologyClient(terminologyServer);  // your implementation
    }

    @Bean
    public ForgeValidator forgeValidator(
            ForgeRegistry registry, TerminologyClient tc) {
        return new ForgeValidator(registry, tc);
    }
}
```

Service-layer usage:

```java
@Service
@RequiredArgsConstructor
public class PatientService {

    private final ForgeValidator validator;
    private final PatientRepository repository;

    @Transactional
    public void create(PatientEntity entity) {
        List<ValidationError> errors = validator.validate(entity, "mpi.patient");
        if (!errors.isEmpty()) {
            throw ApiError.VALIDATION_FAILED.toApiException(errors);
        }
        repository.save(entity);
    }
}
```

The errors map naturally onto the HelexEMR `{ errors: [...] }` API
response envelope.

## Testing

Every rule should have a test in `DatatypeValidateTest` (for datatypes) or a
new `ResourceValidateTest` (for resources — no such class exists yet). The
pattern:

```java
@Test
void periodStartAfterEndFailsPer1() {
    Period p = new Period(
        OffsetDateTime.parse("2025-01-02T00:00:00Z"),
        OffsetDateTime.parse("2025-01-01T00:00:00Z"));

    ForgeValidator v = new ForgeValidator(new ForgeRegistry(), TerminologyClient.NOOP);
    List<ValidationError> errors = v.validate(p, null);

    assertThat(errors).extracting(ValidationError::code).contains("per-1");
}
```

The `ValidatorWalkTest` and `ForgeValidatorTest` suites in forge-core
(`org.helex.forge.validator`) validate the aggregation logic and the
annotation / descriptor rules — if you change the walker, those tests should
catch any regression in how errors bubble up through nested lists and inner
classes.

## Deliberate non-goals

Forge phase-1 validation deliberately does **not** cover:

- **FHIRPath invariants.** Any rule that requires an expression engine
  (`constraint.expression`) is phase-2 work. Simple cross-field checks
  expressed in Java are fine, but anything approaching FHIRPath should be
  deferred to a real FHIR validator.
- **Slicing.** The ability to require that `Patient.identifier` contains one
  slice with `system = "est-ni"` is a phase-2 feature.
- **StructureDefinition conformance.** Full profile validation against a
  tenant-supplied StructureDefinition is phase-2, handled by HAPI or an
  equivalent engine at the FHIR API boundary.
- **Cross-resource validation.** Rules that span multiple resources (e.g.
  "Observation.subject must reference an active Patient") belong in
  application-level code, not in Forge.

Phase-1 is the fast, cheap 80% — catch the dumb errors before they hit the
database. Phase-2 is the slow, expensive 20% — only run it where you really
need full conformance.

## Related documents

- [`docs/architecture.md`](architecture.md) § 4.6 — validation architecture
- [`docs/how-to.md`](how-to.md) — how to add a new datatype with a
  `validate()` method
- HelexEMR `docs/architecture/fhir/09-fhir-conformance.md` — terminology
  caching and phase-2 validation policy
