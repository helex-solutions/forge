/**
 * Frame envelope and event-typed payloads emitted by the COMM realtime
 * gateway. Mirrors the wire contract specified in
 * docs/specifications/comm/COMM.03-realtime-gateway.md § Frame schema.
 *
 * Rule: every server-pushed frame carries a `sequenceId`. For ephemeral
 * frame types (typing, presence) `sequenceId === 0` — clients MUST NOT
 * include those in reconciliation cursors.
 */

export type CommFrameType =
  | 'message.created'
  | 'message.updated'
  | 'message.delivered'
  | 'message.read'
  | 'typing.started'
  | 'typing.stopped'
  | 'presence.online'
  | 'presence.away'
  | 'presence.dnd'
  | 'presence.offline'
  | 'inbox.summary.updated';

/**
 * Common envelope. Every server → client frame on `/topic/comm.*` and
 * `/user/queue/comm.*` follows this shape.
 */
export interface CommFrameEnvelope<T extends CommFrameType, D> {
  type: T;
  /**
   * Monotonic per-destination cursor. `0` for ephemeral frames
   * (typing.*, presence.*) which are never outboxed.
   */
  sequenceId: number;
  /** ISO-8601 UTC, ms precision. */
  occurredAt: string;
  /** Tenant key, mirrored from the session — defence-in-depth. */
  tenant: string;
  data: D;
}

export interface CommReference {
  type: string;
  id: string;
  display?: string;
}

export interface CommAttachmentRef {
  documentReferenceRef: CommReference;
  inlinePreview?: string;
}

export type CommPriority = 'routine' | 'urgent' | 'asap' | 'stat';
export type CommChannel =
  | 'in-app-chat'
  | 'email'
  | 'sms'
  | 'push'
  | 'video'
  | 'voice';

export interface MessageCreatedData {
  threadId: number;
  messageId: number;
  senderRef: CommReference;
  bodyText: string;
  priority: CommPriority;
  channel: CommChannel;
  inResponseToId: number | null;
  attachments: CommAttachmentRef[];
}
export type MessageCreatedFrame = CommFrameEnvelope<
  'message.created',
  MessageCreatedData
>;

export interface MessageUpdatedData extends MessageCreatedData {
  /** Discriminator — what changed. v1: `'starred'`. */
  change: 'starred' | 'edited';
}
export type MessageUpdatedFrame = CommFrameEnvelope<
  'message.updated',
  MessageUpdatedData
>;

export interface MessageDeliveredData {
  threadId: number;
  messageIds: number[];
  userId: number;
  deliveredAt: string;
}
export type MessageDeliveredFrame = CommFrameEnvelope<
  'message.delivered',
  MessageDeliveredData
>;

export interface MessageReadData {
  threadId: number;
  messageIds: number[];
  userId: number;
  readAt: string;
}
export type MessageReadFrame = CommFrameEnvelope<
  'message.read',
  MessageReadData
>;

export interface TypingData {
  threadId: number;
  userId: number;
  ttlSeconds?: number;
}
export type TypingStartedFrame = CommFrameEnvelope<
  'typing.started',
  TypingData
>;
export type TypingStoppedFrame = CommFrameEnvelope<
  'typing.stopped',
  TypingData
>;

export type PresenceState = 'online' | 'away' | 'dnd' | 'offline';

export interface PresenceData {
  userId: number;
  since: string;
  /** Free-form reason — only populated for `dnd`. */
  reason?: string;
}
export type PresenceOnlineFrame = CommFrameEnvelope<
  'presence.online',
  PresenceData
>;
export type PresenceAwayFrame = CommFrameEnvelope<
  'presence.away',
  PresenceData
>;
export type PresenceDndFrame = CommFrameEnvelope<'presence.dnd', PresenceData>;
export type PresenceOfflineFrame = CommFrameEnvelope<
  'presence.offline',
  PresenceData
>;

export interface InboxSummaryData {
  userId: number;
  unreadCount: number;
  byCategory: Record<string, number>;
}
export type InboxSummaryFrame = CommFrameEnvelope<
  'inbox.summary.updated',
  InboxSummaryData
>;

export type CommFrame =
  | MessageCreatedFrame
  | MessageUpdatedFrame
  | MessageDeliveredFrame
  | MessageReadFrame
  | TypingStartedFrame
  | TypingStoppedFrame
  | PresenceOnlineFrame
  | PresenceAwayFrame
  | PresenceDndFrame
  | PresenceOfflineFrame
  | InboxSummaryFrame;

/** Ephemeral frame types — sequenceId is always 0 and they are never replayed. */
export const EPHEMERAL_FRAME_TYPES: ReadonlySet<CommFrameType> = new Set([
  'typing.started',
  'typing.stopped',
  'presence.online',
  'presence.away',
  'presence.dnd',
  'presence.offline',
]);

export function isEphemeralFrame(type: CommFrameType): boolean {
  return EPHEMERAL_FRAME_TYPES.has(type);
}
