# forge-definitions-r6 — R6 base definitions for validation

> **Audience:** engineers validating R6 resources against FHIR's base
> definitions without loading the whole R6 core package.

The R6 counterpart of [`forge-definitions-r5`](r5-base-definitions.md): the
subset of `hl7.fhir.r6.core#6.0.0-snapshot1` that an instance validator needs to
parse and validate the resource types in
[`roots.txt`](../forge-definitions-r6/roots.txt). Same generator, same closure
(base chain, every element type, the ValueSets of `required` bindings and their
CodeSystems), same layout: the files at `org/helex/forge/definitions/r6/` on the
classpath, listed in `index.txt`. Narrative is stripped.

Today: 297 resources (121 StructureDefinitions, 92 ValueSets, 84 CodeSystems),
5.9 MB, against R5's 1 045 and 10 MB. The difference is the HL7 extensions R5
ships and R6 does not (below).

## What differs from forge-definitions-r5

- **Roots.** The roots of `forge-definitions-r5/roots.txt` that R6 has: 50 of
  58. The 8 others (`InsurancePlan`, `ChargeItem`, `ChargeItemDefinition`,
  `Invoice`, `ClinicalImpression`, `ImmunizationRecommendation`,
  `EncounterHistory`, `BiologicallyDerivedProductDispense`) moved out of R6's
  core specification; they stay in the file commented out, so the two lists can
  be compared line by line. Keep them in step.
- **No HL7 extensions.** HL7 publishes no `hl7.fhir.uv.extensions` package for
  R6 yet, and the classes of `forge-hl7-extensions` are generated from
  `hl7.fhir.uv.extensions.r5`. A validator that needs an extension's definition
  on an R6 resource takes it from that package.
- **No cross-version extensions.** `forge-definitions-r5` carries R6's
  `Account.covers` as `…/6.0/StructureDefinition/extension-Account.covers`; in
  R6 it is an element of `Account`. HL7 publishes no `hl7.fhir.uv.xver-r5.r6`
  package for the other way, and Forge ships no hand-written ones.
- **Terminology** comes from `hl7.terminology.r5#7.4.0`, the package R5 uses:
  there is no `hl7.terminology.r6`. The ValueSets and CodeSystems are not
  release-specific. `extra-terminology.txt` lists the same two example-bound
  ValueSets as R5's (R6 binds both as example too).

## Regenerating

```bash
python3 scripts/generators/gen-base-definitions.py \
  <hl7.fhir.r6.core#6.0.0-snapshot1>/package \
  forge-definitions-r6/roots.txt \
  forge-definitions-r6/src/main/resources/org/helex/forge/definitions/r6 \
  --terminology <hl7.terminology.r5#7.4.0>/package \
  --extra-terminology forge-definitions-r6/extra-terminology.txt
```

Then bump `version` in `gradle.properties`. `R6BaseDefinitionsTest` fails if a
root is missing, a shipped StructureDefinition references a type that is not
shipped, a listed terminology canonical is missing, or a StructureDefinition is
not of `6.0.0-snapshot1`.
