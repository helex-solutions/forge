# @helex-solutions/comm-client

STOMP-over-WebSocket client for the HelexEMR realtime gateway (the COMM
module). Framework-agnostic core + an optional thin React adapter.

The wire contract is locked in the gateway's realtime specification (COMM.03);
this lib is the canonical client implementation of that contract. It is
shared by:

- the back-office micro-frontend
- the patient-portal micro-frontend
- the React-Native mobile app

## Features

- Connect / heartbeat / auto-reconnect with exponential backoff
- JWT injection on CONNECT (no in-band refresh — close + reconnect)
- Per-destination `sequenceId` tracking + outbox replay header
- Reconciliation callback when the gateway reports
  `comm.replay.window-exceeded`
- Idempotent ref-counted SUBSCRIBE — multiple consumers, one wire
- Typed listeners per frame type (`message.created`, `presence.online`, …)
- Slow-consumer disconnect → reconnect with reconciliation
- Pluggable storage for the per-destination cursor (localStorage in the
  browser, in-memory in tests / RN)
- REST recovery helper (`recoverThreadViaRest`) for when the replay
  window is exceeded

The core entry has **zero React dependencies**. React stays in
`@helex-solutions/comm-client/react`.

## Install

```sh
# npm
npm install @helex-solutions/comm-client
# yarn
yarn add @helex-solutions/comm-client
# pnpm
pnpm add @helex-solutions/comm-client
```

The package is published to GitHub Packages under the `helex-solutions`
organisation. Add the registry to your project's `.npmrc`:

```ini
@helex-solutions:registry=https://npm.pkg.github.com
//npm.pkg.github.com/:_authToken=${NPM_TOKEN}
```

`NPM_TOKEN` must be a Personal Access Token with `read:packages` scope —
GitHub Packages asks for a token even to read. It is the same kind of
token that resolves forge's Java packages (`org.helex.forge:*`) from
GitHub Packages.

## Usage — framework-agnostic core

```ts
import { CommClient } from '@helex-solutions/comm-client';

const client = new CommClient({
  url: 'wss://api.example.com/ws/comm',
  tokenProvider: async () => getFreshJwt(),
  tenant: 'vertimed',
});

await client.connect();

const release = client.subscribeThread(4711);
const off = client.on('message.created', (frame) => {
  console.log('new message', frame.data.bodyText);
});

// later
off();
release();
await client.disconnect();
```

## Usage — React adapter

```tsx
import { CommClient } from '@helex-solutions/comm-client';
import { CommClientProvider, useCommThread } from '@helex-solutions/comm-client/react';

const client = new CommClient({ /* … */ });

function App() {
  return (
    <CommClientProvider client={client} autoConnect>
      <MessagePane threadId={4711} />
    </CommClientProvider>
  );
}

function MessagePane({ threadId }: { threadId: number }) {
  useCommThread(threadId, (frame) => {
    console.log('new', frame.data.bodyText);
  });
  return <div>…</div>;
}
```

The React adapter exports:

- `CommClientProvider` / `CommClientContext`
- `useCommClient`
- `useCommThread`
- `useInboxSummary`
- `usePresence`
- `useConnectionState`
- `useCommFrame` — generic typed-frame hook

## Versioning

`0.x` — breaking changes are allowed in minor bumps until `1.0`. After
`1.0` the package follows semver strictly. The wire contract
(COMM.03 § Frame schema) does not change in lock-step with the lib —
the lib is forward-compatible with new frame fields by treating
unknown fields as opaque.

## Publishing

See [PUBLISHING.md](./PUBLISHING.md). The short version:

- CI publishes automatically on a `comm-client-v*` tag push, on a
  push to `main` that bumps `version` in `package.json` above the
  latest published version, or on a manual `workflow_dispatch`.
- Maintainers can publish manually from a clean checkout via
  `npm version <patch|minor|major> --no-git-tag-version` followed by
  `npm publish`, authenticated with a `write:packages` token.

## Repository layout

This package lives in the [forge](https://github.com/helex-solutions/forge)
repository at `comm-client/`. Forge is otherwise a Java multi-project
(Gradle); the `comm-client/` directory is purely additive — it has its
own `package.json`, builds with Vite, and is **not** wired into Gradle.
