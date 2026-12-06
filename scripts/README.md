# Forge Scripts

Project-supporting scripts. The shell scripts in this directory:

- Are POSIX-compatible-ish bash that works on **macOS bash 3.2 and Ubuntu**
  (no associative arrays, no `mapfile`, no GNU-only `find` / `sed` flags).
- Use `set -euo pipefail` and fail loudly.
- Resolve their own location, so you can run them from any directory.
- Accept `-h` / `--help` and print usage.

## Script index

| Script | Purpose | Referenced from |
|---|---|---|
| [`fetch-fhir-spec.sh`](fetch-fhir-spec.sh) | Download the official FHIR R4/R5/R6 `definitions.json.zip` into a scratch directory. | `docs/how-to.md` |
| [`generate-models.sh`](generate-models.sh) | Run `forge-gen` against a downloaded FHIR spec with the standard arguments. | `docs/how-to.md` |
| [`check-naming.sh`](check-naming.sh) | Naming gate: fails on third-party product, vendor and organisation names in the tracked files (`--stdin`: in a PR title, body or commit messages). Published identifiers and vendored national data are exempt. | `.github/workflows/ci.yml` (`naming` job) |
| [`verify.sh`](verify.sh) | Full verification pipeline: `spotlessCheck`, `build`, `publishToMavenLocal`, smoke-run `forge-gen`. Use this before opening a PR. `--apply-formatting` runs `spotlessApply` first; `--skip-publish` skips `publishToMavenLocal`. | `docs/how-to.md`, `docs/architecture.md`, README |

One script here is Python 3 and only reports:
[`release-shape-diff.py`](release-shape-diff.py) compares the shape of every
type two FHIR releases share (same, subset, differs), from the core packages
in the FHIR package cache. It reads only and downloads nothing; `--help`
says more. Referenced from `docs/release-conversion.md`.
[`release-carried-vs-hl7.py`](release-carried-vs-hl7.py) is of the same
kind: it counts how many of the cross-version extensions the round-trip
corpus wrote are ones HL7's cross-version packages define. Referenced from
`docs/corpus/README.md`.

## Generators

[`generators/`](generators/) holds Python 3 generators for conformance and
sources that are committed. They are maintainer-only, run by hand, and take
positional arguments rather than `--help`-driven defaults (the first two do
not parse `--help` at all).

| Script | Purpose | Referenced from |
|---|---|---|
| [`generators/gen-base-definitions.py`](generators/gen-base-definitions.py) | Extract the FHIR R5 core conformance subset shipped by `forge-definitions-r5`. | `docs/r5-base-definitions.md`, `forge-definitions-r5/build.gradle.kts` |
| [`generators/gen-hl7-uv-extensions.py`](generators/gen-hl7-uv-extensions.py) | Generate the HL7 UV extension classes in `forge-hl7-extensions` (`org.helex.forge.extension.hl7`; formerly in `forge-core`). | `forge-hl7-extensions/build.gradle.kts` |
| [`generators/gen-hl7-uv-bootstrap.py`](generators/gen-hl7-uv-bootstrap.py) | Emit `HL7ExtensionsBootstrap`, the `ForgeBootstrapContribution` that registers those extensions. | `forge-hl7-extensions/build.gradle.kts` |
| [`migrate-to-release-classes.py`](migrate-to-release-classes.py) | Rewrite a consumer's code for Forge 1.1.0's classes: `new Observation()` → `new Observation.R5()`, and the types and backbones that name R5's class. Review the diff. | `docs/changelog.md`, 2.0 |

## Conventions

- Run `./scripts/<name>.sh --help` for usage (`python3 scripts/generators/<name>.py --help`
  for the two generators that use `argparse`).
- Scripts assume the repository root is the working directory, but they
  resolve their own path so that running them from elsewhere is safe.
- Any script that downloads files uses `curl -fsSL` and writes into
  `.scratch/` by default. `.scratch/` is gitignored.
- Scripts never modify files outside the repository.

## Dependencies

Building needs only JDK 25 and Maven Central: no package token, no
credentials and no other checkout. There is no bootstrap step here —
Gradle resolves everything on its own.
