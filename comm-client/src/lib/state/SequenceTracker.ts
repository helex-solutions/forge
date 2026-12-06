/**
 * Per-destination `lastSequenceId` cursor.
 *
 * The client emits the cursor as a STOMP CONNECT header
 * `last-sequence-ids: thread.4711=91284,thread.4712=91022`
 * on reconnect, so the gateway can replay missed frames from the
 * 24 h `core.outbox_replay` shadow window (per COMM.03 § Reconciliation).
 *
 * Storage backend is pluggable (localStorage in the browser,
 * AsyncStorage in React Native, in-memory for tests).
 */

export interface SequenceStorage {
  read(): Record<string, number> | null;
  write(map: Record<string, number>): void;
}

export class InMemoryStorage implements SequenceStorage {
  private map: Record<string, number> | null = null;
  read(): Record<string, number> | null {
    return this.map ? { ...this.map } : null;
  }
  write(map: Record<string, number>): void {
    this.map = { ...map };
  }
}

/**
 * localStorage-backed cursor. Uses a stable key so the cursor survives
 * full page reloads.
 */
export class LocalStorageSequenceStorage implements SequenceStorage {
  constructor(private readonly key: string = 'helex.comm.lastSequenceIds') {}
  read(): Record<string, number> | null {
    if (typeof localStorage === 'undefined') return null;
    try {
      const raw = localStorage.getItem(this.key);
      if (!raw) return null;
      return JSON.parse(raw) as Record<string, number>;
    } catch {
      return null;
    }
  }
  write(map: Record<string, number>): void {
    if (typeof localStorage === 'undefined') return;
    try {
      localStorage.setItem(this.key, JSON.stringify(map));
    } catch {
      // localStorage may be quota-exceeded or disabled; we silently
      // tolerate that — the cursor is a best-effort optimisation,
      // outbox replay still functions without it.
    }
  }
}

export class SequenceTracker {
  private cursors: Record<string, number>;

  constructor(
    private readonly storage: SequenceStorage = new InMemoryStorage(),
  ) {
    this.cursors = storage.read() ?? {};
  }

  /** Update the cursor for `destination` if `sequenceId` is higher. */
  observe(destination: string, sequenceId: number): void {
    if (sequenceId <= 0) return;
    const current = this.cursors[destination] ?? 0;
    if (sequenceId > current) {
      this.cursors[destination] = sequenceId;
      this.storage.write(this.cursors);
    }
  }

  get(destination: string): number {
    return this.cursors[destination] ?? 0;
  }

  /** Read-only snapshot of the cursor map. */
  snapshot(): Record<string, number> {
    return { ...this.cursors };
  }

  /**
   * Encode the cursor map as the STOMP `last-sequence-ids` header value.
   * Example: `thread.4711=91284,thread.4712=91022`.
   */
  toConnectHeader(): string {
    const entries = Object.entries(this.cursors).filter(([, v]) => v > 0);
    if (!entries.length) return '';
    return entries
      .map(([dest, seq]) => `${normaliseDestKey(dest)}=${seq}`)
      .join(',');
  }

  /** Drop a destination from the cursor map (e.g. on permanent unsubscribe). */
  forget(destination: string): void {
    if (destination in this.cursors) {
      delete this.cursors[destination];
      this.storage.write(this.cursors);
    }
  }

  /** Clear every cursor. */
  clear(): void {
    this.cursors = {};
    this.storage.write(this.cursors);
  }
}

/**
 * Map a STOMP destination like `/topic/comm.thread.4711` to the
 * cursor-key shape `thread.4711` used in the CONNECT header.
 *
 * `/user/queue/comm.inbox` becomes `user.inbox` — the gateway
 * understands both forms.
 */
function normaliseDestKey(destination: string): string {
  const m = destination.match(/^\/topic\/comm\.thread\.(\d+)$/);
  if (m) return `thread.${m[1]}`;
  if (destination === '/user/queue/comm.inbox') return 'user.inbox';
  // Fallback — strip the prefix; the server tolerates the raw
  // destination string.
  return destination
    .replace(/^\/(topic|user\/queue)\//, '')
    .replace(/^comm\./, '');
}
