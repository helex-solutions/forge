// === Client ===
export { CommClient, Destinations } from './lib/api/CommClient';

// === Types ===
export type {
  CommClientOptions,
  ConnectionState,
  ConnectionStateListener,
  AnyFrameListener,
  FrameListener,
  ReconciliationListener,
  ReconciliationFallbackInfo,
  StompLikeClient,
  StompClientConfig,
  StompSubscription,
  PresenceUpdate,
  FrameByType,
} from './lib/api/types';

// === Frame schemas ===
export type {
  CommFrame,
  CommFrameType,
  CommReference,
  CommAttachmentRef,
  CommPriority,
  CommChannel,
  CommFrameEnvelope,
  MessageCreatedFrame,
  MessageCreatedData,
  MessageUpdatedFrame,
  MessageUpdatedData,
  MessageDeliveredFrame,
  MessageDeliveredData,
  MessageReadFrame,
  MessageReadData,
  TypingStartedFrame,
  TypingStoppedFrame,
  TypingData,
  PresenceState,
  PresenceData,
  PresenceOnlineFrame,
  PresenceAwayFrame,
  PresenceDndFrame,
  PresenceOfflineFrame,
  InboxSummaryFrame,
  InboxSummaryData,
} from './lib/api/frames';
export { isEphemeralFrame, EPHEMERAL_FRAME_TYPES } from './lib/api/frames';

// === State helpers (exported for advanced use / testing) ===
export {
  SequenceTracker,
  InMemoryStorage,
  LocalStorageSequenceStorage,
} from './lib/state/SequenceTracker';
export type { SequenceStorage } from './lib/state/SequenceTracker';
export { SubscriptionRegistry } from './lib/state/SubscriptionRegistry';
export {
  ReconnectController,
  DEFAULT_BACKOFF,
} from './lib/connection/ReconnectController';
export type { BackoffConfig } from './lib/connection/ReconnectController';

// === REST recovery ===
export { recoverThreadViaRest } from './lib/rest/ReconciliationFallback';
export type {
  CommRestRequester,
  CommRestRecoveryOptions,
} from './lib/rest/ReconciliationFallback';
