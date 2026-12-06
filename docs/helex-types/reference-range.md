# ReferenceRange (HelexEMR datatype)

`org.helex.forge.datatype.ReferenceRange` — a HelexEMR-original Forge datatype for the interpretive
band of an observation result. A **superset** of FHIR `Observation.referenceRange` +
`ObservationDefinition.qualifiedInterval` that unifies every way a laboratory expresses "what is
normal / warning / critical" under one discriminated shape — so **no source form ever has to be
dropped or forced into numeric bounds.**

`@TypeForged(url = "https://helex.org/fhir/StructureDefinition/ReferenceRange")`, extends `Element`,
implements `Validatable`. Registered in `ForgeCoreBootstrap` and `ForgeGenerator.HAND_WRITTEN_TYPES`.

## Why it exists

FHIR's `referenceRange` is a backbone element with `low`/`high`/`normalValue`/`type`/`text`. Real
lab catalogues carry more: exclusive comparators (`<0.06`), titers (`1:100`), qualitative expected
values (`Negative`), warning bands (beyond reference/critical), and context beyond age+sex (menstrual
phase, menopause, specimen). Rather than lose these, `ReferenceRange` models them all and projects
*back* to the narrower FHIR shapes at the edge.

## Shape

| Field | Type | Notes |
|---|---|---|
| `kind` | `String` | discriminator: `quantityRange` \| `quantity` \| `ratioRange` \| `ratio` \| `coded` \| `text` |
| `category` | `String` | band: `reference` (default) \| `warning` \| `critical` \| `absolute` |
| `low` / `high` / `value` | `Quantity` | numeric. `Quantity.comparator` (`<`,`<=`,`>=`,`>`) makes `<0.06` / `>5` first-class |
| `ratio` / `ratioRange` | `Ratio` / `RatioRange` | titers (e.g. `1:100`, `1:100 – 1:1000`) |
| `concepts` | `List<Coding>` | qualitative expected value(s): system + code + display |
| `valueSet` | `String` | canonical of a bound ValueSet (permitted/normal values) |
| `text` | `LocalizedName` | free textual expression with explanation (the never-skip fallback) |
| `appliesTo` | `List<CodeableConcept>` | population / method / specimen |
| `sex` | `String` | administrative-gender |
| `age` / `gestationalAge` | `Range` | context intervals (UCUM `a`/`mo`/`d`) |
| `condition` | `CodeableConcept` | menstrual phase / menopause / borderline / specimen (Ester `muu_tunnus`) |
| `source` / `sourceSystem` | `String` | **provenance — the raw source expression, always retained** |

One `ReferenceRange` per **(band × context)**; a definition owns a `List<ReferenceRange>`
(mirrors `qualifiedInterval`). Factory helpers: `quantityRange(low, high)`, `coded(Coding…)`,
`text(raw)`, plus `addConcept` / `addAppliesTo`.

## Validation (`validate(TerminologyClient)`)

- **rr-1** `kind` required, ∈ the kind set.
- **rr-2** `category`, if present, ∈ the category set.
- **rr-3** never empty — at least one of numeric / ratio / coded / text present.
- **rr-4** the declared `kind` is backed by the matching payload.
- **rr-5** `low.value ≤ high.value` when both present.

## FHIR projection

| ReferenceRange | FHIR |
|---|---|
| `quantity*` | `Observation.referenceRange.low/high` / `qualifiedInterval.range` |
| `ratio*` | `RatioRange` |
| `coded` | `referenceRange.normalValue` (CodeableConcept) / bound ValueSet |
| `text` | `referenceRange.text` |
| `category` | `qualifiedInterval.category` (reference/critical/absolute; **warning via extension**) |
| `appliesTo`/`sex`/`age`/`condition` | `qualifiedInterval.appliesTo`/`gender`/`age`/`condition` |

Inspiration: [Range](https://build.fhir.org/datatypes.html#Range),
[RatioRange](https://build.fhir.org/datatypes.html#RatioRange),
[Dosage](https://build.fhir.org/dosage.html#Dosage) / [Timing](https://build.fhir.org/datatypes.html#Timing)
(phase-qualified context), and
[ObservationDefinition.qualifiedInterval](https://build.fhir.org/observation-definitions.html#Observation.referenceRange).

## Proof — Ester3 `referents_4`, zero skipped

Validated by the prototype parser (`helex-demo-est/scripts/parse-reference-ranges.ps1`) over **all
3,624** legacy reference rows → **3,897 `ReferenceRange` objects, 0 rows skipped**:

| kind | count | | category | count |
|---|--:|---|---|--:|
| quantityRange | 3,207 | | reference | 3,625 |
| quantity (single bound/exact) | 575 | | critical | 260 |
| coded (qualitative) | 67 | | warning | 12 |
| ratio (titer) | 19 | | | |
| **text (verbatim fallback)** | **29 (0.8%)** | | | |

- **99.2%** of rows reach a structured `kind`; the **0.8%** that don't are kept **verbatim** as
  `kind=text` with `source` set — nothing is lost.
- Context captured: `sex` on 1,117, `age` on 1,798, `condition` on 68 reference intervals.
- Comparators are preserved (`<5,5` → `high{value:5.5, comparator:"<"}`); titers → `Ratio`;
  `Negatiivne` → coded `Coding`; critical/warning split into their own `category` intervals;
  FSH menopause → `sex:female` + `condition:{menopaus}`.

## Persistence (lab)

Option **B**: `lab.reference_range` stores the `ReferenceRange` as a strict Forge object (jsonb via
the JSONB persistence bridge, formerly `forge-anvil`, now `org.helex.commons:commons-anvil` in
commons), with a `List<ReferenceRange>` per test definition. The bridge's bean processor
guarantees shape quality on write; the `reference_range_bounds_present_chk` is superseded by the
`validate()` invariants (rr-3 replaces "at least one numeric bound"). The prior flat numeric columns
can remain as a resolver fast-path or be dropped once the resolver reads the object.

## Status

- Datatype written + registered; it builds with the rest of the datatypes in `forge-model`. There is no dedicated
  round-trip or `validate()` test for it yet.
- Prototype parser proven on Ester (above). Its Java port ships in `forge-model` as
  `org.helex.forge.datatype.ReferenceRangeParser` (`parse(raw, unit)` → `List<ReferenceRange>`),
  covered by `ReferenceRangeParserTest`. The qualitative step is pluggable: Forge holds the
  mechanism and no vocabulary (a qualitative expression stays `kind=text` without one); a jar
  registers a `QualitativeResultVocabulary` with `ReferenceRangeParser.registerQualitativeVocabulary`.
  `forge-ee` registers Ester's (the Estonian words, their SNOMED CT qualifier codes and the
  `https://ester.rh.ee/CodeSystem/qualitative-result` fallback) from `EeBootstrap`, covered by
  `EsterReferenceRangeTest`.
