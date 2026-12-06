/**
 * Public surface of the @helex-solutions/comm-client library.
 *
 * Wraps a STOMP-over-WebSocket connection with the operational features
 * required by the back-office MFE (Phase 5) and reused by the patient
 * surfaces (Phase 6):
 *
 *   - Connect / heartbeat / auto-reconnect with exponential backoff
 *   - JWT injection on CONNECT (no in-band refresh — close + reconnect)
 *   - Per-destination sequenceId tracking + outbox replay header
 *   - Reconciliation callback when the gateway reports replay-window-exceeded
 *   - Idempotent ref-counted SUBSCRIBE
 *   - Typed listeners per frame type
 *   - Slow-consumer disconnect → reconnect with reconciliation
 *
 * The lib has zero React deps. A thin React adapter ships under
 * `@helex-solutions/comm-client/react`.
 */
import type {
  CommClientOptions,
  ConnectionState,
  ConnectionStateListener,
  AnyFrameListener,
  FrameListener,
  ReconciliationListener,
  ReconciliationFallbackInfo,
  StompLikeClient,
  StompClientConfig,
  PresenceUpdate,
} from './types';
import type { CommFrame, CommFrameType } from './frames';
import { isEphemeralFrame } from './frames';
import {
  SequenceTracker,
  LocalStorageSequenceStorage,
} from '../state/SequenceTracker';
import { SubscriptionRegistry } from '../state/SubscriptionRegistry';
import { ReconnectController } from '../connection/ReconnectController';

/** STOMP destinations the gateway exposes (per COMM.03). */
export const Destinations = Object.freeze({
  thread: (threadId: number | string) => `/topic/comm.thread.${threadId}`,
  threadTyping: (threadId: number | string) =>
    `/topic/comm.thread.${threadId}.typing`,
  userInbox: '/user/queue/comm.inbox',
  userPresence: (userId: number | string) =>
    `/topic/comm.user.${userId}.presence`,
  presenceSet: '/app/presence.set',
});

/**
 * Error codes recognised by the lib in incoming STOMP `ERROR` frames.
 * Mirrors what the gateway emits per COMM.03.
 */
const REPLAY_EXCEEDED_CODE = 'comm.replay.window-exceeded';
const SLOW_CONSUMER_CODE = 'comm.gateway.slow-consumer-disconnect';

export class CommClient {
  private opts: CommClientOptions;
  private stomp: StompLikeClient | null = null;
  private state: ConnectionState = 'idle';
  private readonly tracker: SequenceTracker;
  private readonly subs = new SubscriptionRegistry();
  private readonly backoff: ReconnectController;

  private stateListeners = new Set<ConnectionStateListener>();
  private anyFrameListeners = new Set<AnyFrameListener>();
  private typedListeners = new Map<CommFrameType, Set<AnyFrameListener>>();
  private reconcileListeners = new Set<ReconciliationListener>();

  // Diagnostics
  private framesReceived = 0;
  private framesDropped = 0;
  private replayedFrames = 0;
  private reconnectCount = 0;

  constructor(opts: CommClientOptions) {
    this.opts = opts;
    this.tracker = new SequenceTracker(
      typeof window !== 'undefined'
        ? new LocalStorageSequenceStorage()
        : undefined,
    );
    this.backoff = new ReconnectController(opts.backoff);
  }

  // ---- Connection lifecycle -------------------------------------------------

  /**
   * Open the WebSocket. Subsequent disconnect / reconnect cycles are
   * managed internally by the underlying STOMP client; consumers see a
   * stable `CommClient` instance with a `connectionState()` observable.
   */
  async connect(): Promise<void> {
    if (this.stomp?.active) return;
    this.setState('connecting');

    const token = await Promise.resolve(this.opts.tokenProvider());
    const cfg: StompClientConfig = {
      brokerURL: this.opts.url,
      connectHeaders: this.buildConnectHeaders(token),
      reconnectDelay: this.backoff.nextDelay(),
      heartbeatIncoming: this.opts.heartbeatMs ?? 15_000,
      heartbeatOutgoing: this.opts.heartbeatMs ?? 15_000,
      onConnect: () => this.handleConnected(),
      onStompError: (frame) => this.handleStompError(frame),
      onWebSocketClose: () => this.handleSocketClose(),
      onWebSocketError: (evt) => this.handleSocketError(evt),
    };

    const factory =
      this.opts.stompClientFactory ?? (await defaultStompFactory());
    this.stomp = factory(cfg);
    this.stomp.activate();
  }

  async disconnect(): Promise<void> {
    if (!this.stomp) {
      this.setState('closed');
      return;
    }
    try {
      this.subs.clear();
      await this.stomp.deactivate();
    } finally {
      this.stomp = null;
      this.setState('closed');
    }
  }

  /** Close + reconnect — used after a slow-consumer or auth-renewal close. */
  async reconnect(): Promise<void> {
    await this.disconnect();
    await this.connect();
  }

  connectionState(): ConnectionState {
    return this.state;
  }

  onConnectionState(listener: ConnectionStateListener): () => void {
    this.stateListeners.add(listener);
    return () => this.stateListeners.delete(listener);
  }

  // ---- Subscription API -----------------------------------------------------

  /**
   * Subscribe to a thread destination. Returns a release fn — the
   * underlying STOMP subscription is reference-counted, so multiple
   * consumers can call this for the same threadId and only the last
   * release tears down the wire.
   */
  subscribeThread(threadId: number | string): () => void {
    return this.subs.acquire(Destinations.thread(threadId), () =>
      this.openSubscription(Destinations.thread(threadId)),
    );
  }

  subscribeThreadTyping(threadId: number | string): () => void {
    return this.subs.acquire(Destinations.threadTyping(threadId), () =>
      this.openSubscription(Destinations.threadTyping(threadId)),
    );
  }

  subscribeUserInbox(): () => void {
    return this.subs.acquire(Destinations.userInbox, () =>
      this.openSubscription(Destinations.userInbox),
    );
  }

  subscribePresence(userId: number | string): () => void {
    return this.subs.acquire(Destinations.userPresence(userId), () =>
      this.openSubscription(Destinations.userPresence(userId)),
    );
  }

  // ---- Listener API ---------------------------------------------------------

  on<T extends CommFrameType>(type: T, listener: FrameListener<T>): () => void {
    let bucket = this.typedListeners.get(type);
    if (!bucket) {
      bucket = new Set();
      this.typedListeners.set(type, bucket);
    }
    bucket.add(listener as AnyFrameListener);
    return () => bucket?.delete(listener as AnyFrameListener);
  }

  onAny(listener: AnyFrameListener): () => void {
    this.anyFrameListeners.add(listener);
    return () => this.anyFrameListeners.delete(listener);
  }

  onReconciliationFallback(listener: ReconciliationListener): () => void {
    this.reconcileListeners.add(listener);
    return () => this.reconcileListeners.delete(listener);
  }

  // ---- Outbound API ---------------------------------------------------------

  /**
   * Set the user's local presence state. The gateway echoes the change
   * to other clients — this is fire-and-forget.
   */
  setPresence(update: PresenceUpdate): void {
    this.publish(Destinations.presenceSet, update);
  }

  /**
   * Send a typing indicator. The lib does NOT auto-throttle here; the
   * caller (or React adapter) is expected to debounce. Per COMM.03 the
   * server already throttles to 1 frame / 3s / connection.
   */
  notifyTyping(threadId: number | string): void {
    this.publish(`/app/thread.${threadId}.typing`, {
      threadId,
      type: 'typing.started',
    });
  }

  // ---- Diagnostics ----------------------------------------------------------

  metrics() {
    return {
      framesReceived: this.framesReceived,
      framesDropped: this.framesDropped,
      replayedFrames: this.replayedFrames,
      reconnectCount: this.reconnectCount,
      sequenceCursors: this.tracker.snapshot(),
      destinations: this.subs.destinations(),
    };
  }

  /** Test/diag — surface the ref-count for a destination. */
  __refCount(destination: string): number {
    return this.subs.refCount(destination);
  }

  /** Test/diag — read the current sequence cursor for a destination. */
  __sequenceCursor(destination: string): number {
    return this.tracker.get(destination);
  }

  // ---- Internal -------------------------------------------------------------

  private setState(state: ConnectionState): void {
    if (this.state === state) return;
    this.state = state;
    for (const l of this.stateListeners) l(state);
  }

  private buildConnectHeaders(token: string): Record<string, string> {
    const headers: Record<string, string> = {
      Authorization: `Bearer ${token}`,
      'accept-version': '1.2',
      'heart-beat': `${this.opts.heartbeatMs ?? 15_000},${this.opts.heartbeatMs ?? 15_000}`,
    };
    const lastSeq = this.tracker.toConnectHeader();
    if (lastSeq) headers['last-sequence-ids'] = lastSeq;
    if (this.opts.tenant) headers['x-tenant'] = this.opts.tenant;
    return headers;
  }

  private handleConnected(): void {
    this.backoff.reset();
    this.setState('open');
  }

  private handleStompError(frame: {
    headers: Record<string, string>;
    body: string;
  }): void {
    const message = frame.headers['message'] ?? '';
    const code = this.extractCode(frame.body) ?? message;
    this.opts.logger?.('warn', `STOMP ERROR: ${code}`, frame);

    if (code === REPLAY_EXCEEDED_CODE) {
      this.fireReconciliationFallback({
        reason: 'replay-window-exceeded',
        destinations: this.subs.destinations(),
      });
      // Per COMM.03, the lib drops cursors so the next CONNECT does
      // not retry the same window-exceeded request — the consumer
      // will REST-refetch.
      this.tracker.clear();
      return;
    }

    if (code === SLOW_CONSUMER_CODE) {
      this.opts.logger?.('warn', 'slow-consumer disconnect — reconnecting');
      this.fireReconciliationFallback({
        reason: 'slow-consumer-disconnect',
        destinations: this.subs.destinations(),
      });
      void this.reconnect();
      return;
    }

    this.setState('error');
  }

  private extractCode(body: string): string | undefined {
    if (!body) return undefined;
    try {
      const parsed = JSON.parse(body);
      return parsed?.errors?.[0]?.code as string | undefined;
    } catch {
      return undefined;
    }
  }

  private handleSocketClose(): void {
    if (this.state !== 'closed') {
      this.reconnectCount += 1;
      this.setState('reconciling');
    }
  }

  private handleSocketError(evt: unknown): void {
    this.opts.logger?.('error', 'WebSocket error', evt);
    this.setState('error');
  }

  private fireReconciliationFallback(info: ReconciliationFallbackInfo): void {
    for (const l of this.reconcileListeners) l(info);
  }

  private openSubscription(destination: string) {
    if (!this.stomp) {
      throw new Error(
        `CommClient.subscribe(${destination}) called before connect()`,
      );
    }
    return this.stomp.subscribe(destination, (msg) =>
      this.onMessage(destination, msg),
    );
  }

  private onMessage(
    destination: string,
    raw: { body: string; headers?: Record<string, string> },
  ): void {
    let frame: CommFrame | null = null;
    try {
      frame = JSON.parse(raw.body) as CommFrame;
    } catch (err) {
      this.framesDropped += 1;
      this.opts.logger?.(
        'warn',
        `Dropped non-JSON frame on ${destination}`,
        err,
      );
      return;
    }
    if (!frame || typeof frame.type !== 'string') {
      this.framesDropped += 1;
      return;
    }

    this.framesReceived += 1;
    if (!isEphemeralFrame(frame.type) && frame.sequenceId > 0) {
      this.tracker.observe(destination, frame.sequenceId);
    }

    const typed = this.typedListeners.get(frame.type);
    if (typed) {
      for (const l of typed) l(frame);
    }
    for (const l of this.anyFrameListeners) l(frame);
  }

  private publish(destination: string, body: unknown): void {
    if (!this.stomp || !this.stomp.connected) {
      this.opts.logger?.(
        'warn',
        `publish(${destination}) dropped — not connected`,
      );
      this.framesDropped += 1;
      return;
    }
    this.stomp.publish({
      destination,
      body: JSON.stringify(body),
      headers: { 'content-type': 'application/json' },
    });
  }
}

/**
 * Lazy-load `@stomp/stompjs`. Done at runtime so the framework-agnostic
 * core of the lib doesn't crash in environments that don't bundle stomp
 * (e.g. unit tests that supply their own factory).
 */
async function defaultStompFactory(): Promise<
  (cfg: StompClientConfig) => StompLikeClient
> {
  const { Client } = await import('@stomp/stompjs');
  return (cfg) => {
    const client = new Client({
      brokerURL: cfg.brokerURL,
      connectHeaders: cfg.connectHeaders,
      reconnectDelay: cfg.reconnectDelay,
      heartbeatIncoming: cfg.heartbeatIncoming,
      heartbeatOutgoing: cfg.heartbeatOutgoing,
      onConnect: cfg.onConnect,
      onStompError: cfg.onStompError,
      onWebSocketClose: cfg.onWebSocketClose,
      onWebSocketError: cfg.onWebSocketError,
    });
    return client as unknown as StompLikeClient;
  };
}
