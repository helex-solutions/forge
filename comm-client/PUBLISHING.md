# Publishing `@helex-solutions/comm-client`

This package is published to GitHub Packages under the `helex-solutions`
organisation, mirroring the publish path forge uses for its Java
artifacts (`org.helex.forge:*`).

## CI auto-publish

The workflow `.github/workflows/publish-comm-client.yml` triggers on:

- `push` to `main` that touches files under `comm-client/` (or the
  workflow file itself), **and** the `version` in
  `comm-client/package.json` is strictly greater than the latest version
  on GitHub Packages
- `push` of a tag matching `comm-client-v*` (e.g. `comm-client-v0.2.0`)
  — always publishes, at the version taken from the tag
- manual `workflow_dispatch` — always publishes, at the optional
  `version` input or else the `package.json` version

Three jobs run in order. `check-version` makes the decision above.
`test` runs `npm install`, `npm test` and `npm run build` in
`comm-client/` — the gate. `publish` installs and builds again, pins the
version with `npm version --no-git-tag-version` when the tag or dispatch
input differs from `package.json`, and runs `npm publish` using
`secrets.GITHUB_TOKEN`. The registry comes from `publishConfig.registry`
in `package.json`. If any job fails, `notify-failure` opens a tracking
issue (one at a time, de-duplicated by title).

## Manual publish

The usual path is through CI: bump the version and let the push to
`main` publish it.

```sh
cd comm-client
npm install
npm test
npm run build
# Bump the version in package.json / package-lock.json only:
npm version patch --no-git-tag-version   # or minor / major
```

Commit the bump on a branch and merge it through a pull request; the
push to `main` publishes. A tag push publishes too, but the tag must be
named `comm-client-v<x.y.z>` — the plain `v<x.y.z>` tag `npm version`
creates by default does not trigger the workflow.

To publish straight from a checkout instead, authenticate to the
registry with a PAT that has `write:packages` scope — for example a
`//npm.pkg.github.com/:_authToken=${NODE_AUTH_TOKEN}` line in your
`.npmrc` — and run `npm publish`:

```sh
NODE_AUTH_TOKEN=<PAT> npm publish
```

The `prepublishOnly` script in `package.json` cleans, re-runs the tests
and rebuilds before the tarball is created — this is the safety net.

## Consumer setup

Add the GitHub Packages registry to your project's `.npmrc`:

```ini
@helex-solutions:registry=https://npm.pkg.github.com
//npm.pkg.github.com/:_authToken=${NPM_TOKEN}
```

`NPM_TOKEN` is a PAT with `read:packages` scope. In CI it is typically
exported from a repository secret holding such a token. Local devs can
instead authenticate via
`npm login --scope=@helex-solutions --registry=https://npm.pkg.github.com`.

## Version policy

- **0.x** — breaking changes allowed in minor bumps. The lib is still
  bedding in across the three consumers (`comm-frontend`, `pp-frontend`,
  `mobileapp`). Document break-points in CHANGELOG-equivalent commits.
- **≥1.0** — strict semver. Adding new frame types is a minor bump
  (consumer code is forward-compatible by ignoring unknown frames);
  changing the public API surface (rename, remove, parameter swap) is
  a major bump.

## Tarball verification (no publish)

Useful before the first publish, or to hand a `.tgz` to a consumer for
local install while a published version isn't available yet.

```sh
cd comm-client
npm install
npm run build
npm pack
# → ./helex-solutions-comm-client-0.1.0.tgz

# Consumer install:
npm install ../forge/comm-client/helex-solutions-comm-client-0.1.0.tgz
```

The pack content is governed by the `files` field in `package.json`:
`dist/`, `README.md`, `PUBLISHING.md`, `LICENSE`. `src/`, tests, and
tsconfigs stay out of the tarball.
