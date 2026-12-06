# Forge — Executive Summary

> **Audience:** CEO, CTO, CPO, CFO, board members, investors, and customer
> executives evaluating HelexEMR's interoperability posture.
> **Reading time:** 10 minutes.
> **Purpose:** Explain what Forge is, why it matters strategically, what it
> costs, and how its success is measured — in business terms.
>
> Module moves: `forge-cda`, `forge-exchange` and the five registry X-Road modules (`forge-xroad-kirst`, `-rets`, `-tam`, `-rr`, `-ravimiregister`) → `forge-ee`; `forge-cda-xsl` → `forge-ee-xsl`. `forge-core` is country-neutral. Split out of `forge-core`: the datatypes, `util` and the validation annotations → `forge-model`; the HL7 standard extensions → `forge-hl7-extensions`; `ForgeValidator` → `org.helex.forge.validator`.

---

## 1. The one-sentence summary

**Forge is the open-source library that lets HelexEMR speak the global
healthcare data standard (FHIR) faster, cheaper, and more reliably than
buying it off the shelf — and it is the technical moat that makes every
future country, customer, and integration cheaper to deliver than the last
one.**

---

## 2. Why this matters to the business

### 2.1 The regulatory reality

In every market HelexEMR targets, interoperability is no longer optional:

- **European Health Data Space (EHDS)** mandates FHIR-based exchange of
  patient summaries, prescriptions, lab results, and discharge letters
  across all EU member states. Compliance is a market-access
  precondition.
- **Estonia** requires FHIR APIs conforming to the national specifications for every health
  information system connecting to the national health exchange.
- **United States** ONC certification (21st Century Cures Act) requires
  FHIR APIs for every certified EHR, with financial penalties for
  non-conformance.
- **WHO SMART Guidelines** are published as FHIR Implementation Guides;
  any ministry-of-health deployment will require them.

FHIR is not a feature to add later. It is the floor of the market.

### 2.2 The strategic implication

HelexEMR has two realistic paths:

1. **Depend on HAPI FHIR**, the de-facto Java reference implementation.
   HAPI is excellent for building a dedicated FHIR server but brings a
   15 MB+ dependency tree, its own JSON parser, and a heavy validation
   engine into every service. Using it in every HelexEMR module means
   paying its memory and cold-start cost on every container, every
   deployment, every customer.
2. **Own a lightweight FHIR layer that fits HelexEMR's architecture** —
   plain SQL, JSONB storage, modular services. This is Forge.

Option 2 costs more engineering up front. Option 1 costs more money on
every customer deployment, forever, and locks architectural decisions in
ways that are hard to reverse.

Forge is option 2. The investment is one-time; the savings compound per
customer, per service, per year.

---

## 3. What Forge does, in business language

Healthcare data has a specific shape. A "patient" is not a row with six
columns — it is a nested structure with identifiers, names in multiple
languages, addresses, contact points, marital status, and dozens of
optional extensions that vary per country and per customer. FHIR is the
international standard that describes exactly that shape.

Every HelexEMR service that touches patient data, clinical notes, lab
results, medications, imaging studies, or care plans needs to:

1. **Read and write those structures** without losing information.
2. **Check them** against required fields, valid code lists, and per-
   country rules.
3. **Store them** in a database that is simple to operate, backup, and
   query.
4. **Speak multiple FHIR versions** because different countries are on
   different releases (R4, R5, eventually R6).

Forge is the library that makes all four things work together, with a
code footprint ~40× smaller than the alternative.

**Concretely, Forge provides:**

- A library of **Java classes for every FHIR data type and resource**
  that HelexEMR cares about. The bulk of the resources are generated from
  the official FHIR R5 specification, so updates to the spec become a code
  review, not a rewrite; the data types and the most-used resources
  (patients, practitioners, organizations, terminology, documents) are
  written by hand for a cleaner, safer API.
- Structures built for **JSONB storage in PostgreSQL**, alongside plain
  SQL columns. The bridge that stores them (formerly part of Forge) now
  ships with the shared HelexEMR commons libraries, so developers write
  domain code and the bridge handles the FHIR-shaped pieces.
- A **lightweight validator** that checks the common 80% of rules
  (required fields, valid code lists, format patterns) on every write,
  without the overhead of a full FHIR validation engine.
- A **registry** where country-specific and customer-specific rules
  attach dynamically, so the same Forge deployment can serve Estonia,
  Uzbekistan, and any future market without a recompile.

---

## 4. Goals

Forge exists to accomplish four concrete business goals. Each is tied to a
measurable outcome and a deadline.

### Goal 1 — Cut the cost of every new HelexEMR service

**Business outcome:** New HelexEMR modules (e.g. lab results, imaging,
scheduling) reach production **faster and with less boilerplate**, because
they don't re-implement FHIR parsing, validation, or JSONB marshalling.

**Measured by:**

- Lines of FHIR-handling code in each module (target: ≤ 10% of the code
  that exists today in modules without Forge).
- Time from "start building a new module" to "first green FHIR API test"
  (target: days, not weeks).
- Number of modules consuming Forge (target: all clinical modules by end
  of the current roadmap).

### Goal 2 — Make entering a new country cheap

**Business outcome:** Adding support for a new country's FHIR profile —
Estonia, Uzbekistan, Saudi Arabia, anywhere else — becomes a **content
change**, not a code change. The engineering cost of localization
collapses.

**Measured by:**

- Engineering days to add a new country's IG (target: ≤ 10 days for a
  first implementation, ≤ 2 days for subsequent profile updates).
- Number of simultaneous country profiles the same binary can serve
  (target: unlimited via the registry).
- Share of a country rollout's cost that is configuration vs. code
  (target: ≥ 80% configuration).

### Goal 3 — Keep HelexEMR off the critical dependency path

**Business outcome:** HelexEMR does not carry a multi-megabyte upstream
dependency whose release schedule, bug fixes, and licensing decisions it
does not control. Forge's dependency footprint is small, internal, and
deterministic.

**Measured by:**

- Size of the FHIR library dependency tree in each service container
  (target: ≤ 1 MB vs. ~15 MB with HAPI).
- Cold-start time of HelexEMR services (target: unchanged by adding
  Forge).
- Number of external CVEs HelexEMR inherits from the FHIR library per
  year (target: near zero).

### Goal 4 — Build a credible interoperability story for buyers

**Business outcome:** HelexEMR can walk into a procurement conversation,
point at a public open-source library, and say "this is how we do FHIR,
and you can audit every line." Technical buyers — hospital CIOs,
ministries of health, integration platforms — treat this as a
differentiator against closed alternatives.

**Measured by:**

- Procurement wins where FHIR conformance is a scored criterion.
- Number of external integrators (labs, imaging centres, national
  exchanges) successfully connected with ≤ 1 week of onboarding.
- Presence of Forge in customer reference architectures and IG
  publications.

---

## 5. Values

Forge is designed and maintained according to five values. When a design
question is unclear, these values break the tie.

### 5.1 Standards-native

Forge does not invent its own model of a "patient." It tracks the FHIR
specification byte-for-byte: most of its resource classes are generated
from the official FHIR publication, and the hand-written ones are checked
against the official examples. That means our data *is* the international standard —
not a dialect of it, not a superset, not a best-effort approximation.
Every time a customer, partner, or regulator asks "does your patient
model match FHIR?", the answer is yes, automatically, with the file hash
to prove it.

### 5.2 Lightweight

Every kilobyte matters when you operate on thin-margin healthcare
infrastructure, on the edge of national health networks, on modest cloud
footprints, or in regulated environments where every dependency must be
justified to a security officer. Forge aims to stay under 1 MB of runtime
footprint per service and to never drag in a framework that isn't already
in use. Small software is easier to audit, easier to backport, easier to
embed, and cheaper to run.

### 5.3 Code generated, not hand-typed

FHIR has ~150 resources, ~30 data types, and thousands of extensions
across published IGs. No human team can keep that surface area accurate
by hand. Forge embraces code generation for the long tail of resources,
reviews the generator output in Git like any other PR, and treats the spec
as the source of truth. The small, heavily used core — the data types and
a few dozen central resources — is hand-written on purpose, because that is
where developer ergonomics and built-in rules pay off.
Consequence: spec updates are a code review, not a rewrite. No team
burnout on boilerplate maintenance.

### 5.4 Two-phase validation, fast by default

Forge runs a **lightweight validator on the hot path** (every save, every
update, every internal API call) and reserves heavy validation for the
external FHIR API boundary. This is how we keep internal operations fast
while still offering full FHIR conformance to partners. The hot path
targets < 5 ms per resource; the full path targets full
StructureDefinition compliance.

### 5.5 Open by default, auditable by design

Forge will be published as open source under Apache 2.0. There is no
hidden technology, no binary blob, no black-box model. Customers,
regulators, and partners can inspect every line, run our test suite,
reproduce our builds, and contribute improvements back. Auditability is
not a bolt-on — it is the default state.

---

## 6. What Forge is not

To avoid inflating expectations, Forge is explicitly *not*:

- **A FHIR server.** Forge provides the models and the validation layer.
  The server (authentication, search, batch bundles, etc.) is a separate
  concern handled by HelexEMR's FHIR integration service.
- **A replacement for HAPI FHIR in all use cases.** HAPI is excellent for
  full StructureDefinition validation at the external API boundary, and
  HelexEMR will continue to use it there. Forge handles the internal
  hot path only.
- **A clinical decision-support engine.** Forge carries the data; the
  logic lives in HelexEMR's clinical modules.
- **A migration tool.** Moving existing data into HelexEMR is a separate
  workstream. Forge defines the target shape, not the ETL pipeline.

---

## 7. How Forge is delivered

Forge ships as small, frequent releases. Every version bump on `main` is
published to GitHub Packages automatically, and each HelexEMR module moves
to a new version on its own schedule. There is no year-long waterfall: the
investment is always bounded by what has been delivered, and a release that
shows the approach is wrong is a cheap place to change course.

---

## 8. Success metrics — the short list

If you want one dashboard that says whether Forge is working, it has four
numbers:

1. **Adoption:** How many HelexEMR modules consume Forge in production?
2. **Spec lag:** How many days behind the current FHIR R5 spec is Forge?
3. **Hot-path cost:** What is the p99 validation latency in milliseconds?
4. **Time-to-country:** How many engineering days did the last country
   rollout take?

If all four numbers move in the right direction, Forge is earning its
keep.

---

## 9. Key risks and mitigations

| Risk | Likelihood | Impact | Mitigation |
|---|---|---|---|
| FHIR spec changes faster than we can regenerate models. | Low | Medium | Code generation; pinning spec versions; dedicated "spec bump" PRs on a separate branch. |
| HAPI FHIR adds something we need and we have to rebuild it. | Low | Low | Forge covers the subset HelexEMR needs. HAPI is still used at the external boundary. We are not trying to replace HAPI entirely. |
| Open-sourcing exposes competitive IP. | Very low | Low | Forge is a standards implementation, not a differentiator on its own. The business value is in how HelexEMR uses it, not in keeping the library private. |
| We fail to attract external contributors. | Medium | Low | Success does not depend on external contributors. Forge is useful for HelexEMR whether or not outsiders use it. External adoption is upside. |
| A tenant needs a rule Forge can't express. | Medium | Medium | Phase 2 (full StructureDefinition validation via HAPI at the FHIR API boundary) is the escape hatch for cases phase-1 validation can't handle. |

---

## 10. The bottom line

Forge is a small investment that buys HelexEMR four things money cannot
otherwise buy:

1. **Regulatory cover.** Every market HelexEMR enters will require FHIR
   conformance. Forge makes that conformance automatic.
2. **Architectural sovereignty.** HelexEMR does not carry a 15 MB
   upstream library in every container. Every architectural decision
   downstream of Forge is ours to make.
3. **Cost control per customer.** Each new module, country, and customer
   reuses the same library. The marginal cost of interoperability
   trends to zero.
4. **A credible story.** When a buyer asks "how do you handle FHIR?", the
   answer is a link to a public, audited, production-used library — not
   a slide deck.

In the best case, Forge is invisible infrastructure that every HelexEMR
engineer builds on without thinking. That is the point. The more
invisible Forge becomes, the more valuable it is.
