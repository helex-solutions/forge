# Contributing to Forge

Thank you for your interest. Issues and pull requests are welcome.

## Before you start

- **Security issues** go through private reporting, never a public issue: see [SECURITY.md](SECURITY.md).
- **Never commit real personal or health data**, in code, fixtures, issues or pull request text.
  Test data is synthetic: fictional names, `@example.org` addresses, and personal identification
  codes from the published test ranges. The exception is national sample material vendored as
  published (CDA samples, MPI implementation guide examples; see [NOTICE](NOTICE)), whose own
  example identifiers are kept.
- For anything larger than a bug fix, open an issue first so the design can be agreed before you
  spend time on it.

## Building

Requirements: JDK 25 installed locally (no toolchain download is configured) and network access to
Maven Central.

```bash
./gradlew build
```

Every module builds from Maven Central alone: no package token or other checkout is needed. See
[docs/ide-setup.md](docs/ide-setup.md) for IDE setup.

`forge-core` is country-neutral; Estonian code and data go in `forge-ee`, which lives in the
separate repository `helex-solutions/forge-ee` (see [docs/architecture.md](docs/architecture.md)). Split out of `forge-core`: the datatypes, `util` and
the validation annotations → `forge-model` (its only dependency is `jackson-annotations`; keep it
so), the HL7 standard extensions → `forge-hl7-extensions`, and `ForgeValidator` → package
`org.helex.forge.validator`.

## Pull requests

- Keep a pull request to one change; include tests for behaviour you add or fix.
- Format before pushing: `./gradlew spotlessApply` (CI runs `spotlessCheck`).
- Generated sources are committed and checked for byte-identity; regenerate them with the
  generator rather than editing them by hand (see [docs/how-to.md](docs/how-to.md)).
- New dependencies need a reason in the pull request description; they are scanned for known
  vulnerabilities in CI, and a HIGH or CRITICAL finding blocks the merge.
- Pull requests from forks run CI on GitHub-hosted runners after a maintainer approves the run.

## Licence

Forge is licensed under the [Apache License 2.0](LICENSE). By submitting a contribution you agree
that it is licensed under the same terms (Apache-2.0, section 5), and you confirm that you have the
right to submit it. Third-party material keeps its own terms; list anything you vendor in
[NOTICE](NOTICE).
