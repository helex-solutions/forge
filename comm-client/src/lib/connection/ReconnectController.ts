/**
 * Exponential-backoff calculator for the STOMP client's reconnect path.
 * 1s → 2s → 4s → 8s → 16s → 30s ceiling, ±20% jitter — per COMM.03 NFR.
 */

export interface BackoffConfig {
  initialMs: number;
  maxMs: number;
  jitter: number;
}

export const DEFAULT_BACKOFF: BackoffConfig = {
  initialMs: 1000,
  maxMs: 30_000,
  jitter: 0.2,
};

export class ReconnectController {
  private attempt = 0;
  private cfg: BackoffConfig;

  constructor(
    cfg: Partial<BackoffConfig> = {},
    /** Injectable for deterministic tests. */
    private readonly random: () => number = Math.random,
  ) {
    this.cfg = { ...DEFAULT_BACKOFF, ...cfg };
  }

  reset(): void {
    this.attempt = 0;
  }

  /** Compute the next backoff in ms and increment the attempt counter. */
  nextDelay(): number {
    const base = Math.min(
      this.cfg.maxMs,
      this.cfg.initialMs * Math.pow(2, this.attempt),
    );
    this.attempt += 1;
    const jitterRange = base * this.cfg.jitter;
    const offset = (this.random() * 2 - 1) * jitterRange;
    return Math.max(0, Math.round(base + offset));
  }

  get attemptCount(): number {
    return this.attempt;
  }
}
