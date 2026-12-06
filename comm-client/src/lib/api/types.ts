/**
 * Public types for the comm-client lib's connection / subscription API.
 */

import type {
  CommFrameType,
  CommFrame,
  PresenceState,
  TypingData,
  PresenceData,
  MessageCreatedFrame,
  MessageUpdatedFrame,
  MessageDeliveredFrame,
  MessageReadFrame,
  TypingStartedFrame,
  TypingStoppedFrame,
  PresenceOnlineFrame,
  PresenceAwayFrame,
  PresenceDndFrame,
  PresenceOfflineFrame,
  InboxSummaryFrame,
} from './frames';

export type ConnectionState =
  | 'idle'
  | 'connecting'
  | 'open'
  | 'reconciling'
  | 'closed'
  | 'error';

export interface CommClientOptions {
  /** WebSocket URL — e.g. `wss://api.example.com/ws/comm`. */
  url: string;
  /**
   * Pluggable token provider. Called on every CONNECT (initial + reconnect).
   * Should resolve to a fresh JWT bearer token.
   */
  tokenProvider: () => Promise<string> | string;
  /** Tenant key — mirrored on every outbound frame for defence-in-depth. */
  tenant?: string;
  /** Reconnect backoff config; defaults match COMM.03 NFRs. */
  backoff?: {
    /** Initial delay in ms. Default 1000. */
    initialMs?: number;
    /** Cap in ms. Default 30 000. */
    maxMs?: number;
    /** Jitter ratio 0..1. Default 0.2. */
    jitter?: number;
  };
  /**
   * Heartbeat interval in ms (client → server, server → client).
   * Default 15 000 per COMM.03 NFR.
   */
  heartbeatMs?: number;
  /**
   * Override the underlying STOMP client factory — primarily used by
   * tests to inject a mock. Default uses `@stomp/stompjs` `Client`.
   */
  stompClientFactory?: (cfg: StompClientConfig) => StompLikeClient;
  /**
   * Optional logger. Defaults to silent.
   */
  logger?: (
    level: 'info' | 'warn' | 'error',
    msg: string,
    meta?: unknown,
  ) => void;
}

export interface StompClientConfig {
  brokerURL: string;
  connectHeaders: Record<string, string>;
  reconnectDelay: number;
  heartbeatIncoming: number;
  heartbeatOutgoing: number;
  onConnect: (frame: { headers: Record<string, string> }) => void;
  onStompError: (frame: {
    headers: Record<string, string>;
    body: string;
  }) => void;
  onWebSocketClose: () => void;
  onWebSocketError: (evt: unknown) => void;
}

export interface StompSubscription {
  id: string;
  unsubscribe(): void;
}

/**
 * Minimal subset of the `@stomp/stompjs` `Client` we depend on. We type it
 * explicitly so tests can substitute a fake without pulling stompjs in.
 */
export interface StompLikeClient {
  active: boolean;
  connected: boolean;
  activate(): void;
  deactivate(): Promise<void>;
  subscribe(
    destination: string,
    callback: (message: {
      body: string;
      headers?: Record<string, string>;
    }) => void,
    headers?: Record<string, string>,
  ): StompSubscription;
  publish(args: {
    destination: string;
    body?: string;
    headers?: Record<string, string>;
  }): void;
}

/**
 * Frame-type → frame instance mapping for the strongly-typed `on()` API.
 */
export interface FrameByType {
  'message.created': MessageCreatedFrame;
  'message.updated': MessageUpdatedFrame;
  'message.delivered': MessageDeliveredFrame;
  'message.read': MessageReadFrame;
  'typing.started': TypingStartedFrame;
  'typing.stopped': TypingStoppedFrame;
  'presence.online': PresenceOnlineFrame;
  'presence.away': PresenceAwayFrame;
  'presence.dnd': PresenceDndFrame;
  'presence.offline': PresenceOfflineFrame;
  'inbox.summary.updated': InboxSummaryFrame;
}

export type FrameListener<T extends CommFrameType> = (
  frame: FrameByType[T],
) => void;
export type AnyFrameListener = (frame: CommFrame) => void;
export type ConnectionStateListener = (state: ConnectionState) => void;

/**
 * Triggered when the gateway tells the client the outbox replay window
 * has been exceeded (offline > 24 h). The consumer is expected to fall
 * back to REST refetch via `GET /api/comm/threads/{id}/messages?_since=…`.
 */
export type ReconciliationListener = (info: ReconciliationFallbackInfo) => void;

export interface ReconciliationFallbackInfo {
  reason: 'replay-window-exceeded' | 'cold-start' | 'slow-consumer-disconnect';
  /** The destinations the client was tracking when the fallback was triggered. */
  destinations: string[];
}

export interface PresenceUpdate {
  state: 'online' | 'away' | 'dnd';
  reason?: string;
}

/** Internal-shape data carried in the typing.started SEND frame. */
export interface TypingSend {
  threadId: number;
}

export type {
  CommFrame,
  CommFrameType,
  PresenceState,
  TypingData,
  PresenceData,
};
