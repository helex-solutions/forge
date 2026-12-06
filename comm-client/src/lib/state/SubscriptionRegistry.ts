/**
 * Reference-counted local subscription tracking.
 *
 * Multiple consumers in the same SPA will frequently subscribe to the
 * same destination — e.g. the open thread view + the typing indicator
 * panel both bind `/topic/comm.thread.4711`. We give each consumer the
 * illusion of an independent subscription while opening exactly one
 * STOMP frame on the wire and tearing it down only when the last
 * consumer releases.
 */
import type { StompSubscription } from '../api/types';

interface RegistryEntry {
  subscription: StompSubscription;
  refCount: number;
}

export class SubscriptionRegistry {
  private entries = new Map<string, RegistryEntry>();

  /**
   * Register a consumer for `destination`. If this is the first
   * consumer, `factory` is called to open the underlying STOMP
   * subscription. Returns a release fn that decrements the ref count.
   */
  acquire(destination: string, factory: () => StompSubscription): () => void {
    let entry = this.entries.get(destination);
    if (!entry) {
      entry = { subscription: factory(), refCount: 0 };
      this.entries.set(destination, entry);
    }
    entry.refCount += 1;

    let released = false;
    return () => {
      if (released) return;
      released = true;
      const live = this.entries.get(destination);
      if (!live) return;
      live.refCount -= 1;
      if (live.refCount <= 0) {
        try {
          live.subscription.unsubscribe();
        } catch {
          // Defensive — STOMP throws on double-unsubscribe in some envs.
        }
        this.entries.delete(destination);
      }
    };
  }

  /** Test/diag helper — read-only view of the current ref counts. */
  refCount(destination: string): number {
    return this.entries.get(destination)?.refCount ?? 0;
  }

  has(destination: string): boolean {
    return this.entries.has(destination);
  }

  /** Forcibly drop every binding (used on disconnect). */
  clear(): void {
    for (const entry of this.entries.values()) {
      try {
        entry.subscription.unsubscribe();
      } catch {
        // ignore
      }
    }
    this.entries.clear();
  }

  /** Test/diag helper — list every bound destination. */
  destinations(): string[] {
    return [...this.entries.keys()];
  }
}
