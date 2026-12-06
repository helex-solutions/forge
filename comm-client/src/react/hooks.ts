import { useEffect, useRef, useState } from 'react';
import { useCommClient } from './CommClientContext';
import type { CommFrameType, FrameByType } from '../lib/api/types';
import type {
  InboxSummaryData,
  PresenceState,
  PresenceData,
} from '../lib/api/frames';

/**
 * Subscribe to a thread's live frames for the duration the component
 * is mounted. Optionally registers a `message.created` callback.
 */
export function useCommThread(
  threadId: number | string | null,
  onMessage?: (frame: FrameByType['message.created']) => void,
): void {
  const client = useCommClient();
  // Stable ref so the effect doesn't re-bind on every render.
  const cbRef = useRef(onMessage);
  cbRef.current = onMessage;

  useEffect(() => {
    if (threadId == null) return;
    const release = client.subscribeThread(threadId);
    const off = client.on('message.created', (frame) => {
      if (frame.data.threadId === Number(threadId)) cbRef.current?.(frame);
    });
    return () => {
      off();
      release();
    };
  }, [client, threadId]);
}

/**
 * Subscribe to the user inbox queue and return the latest summary
 * frame's data. Initial value is `null` until the first frame arrives.
 */
export function useInboxSummary(): InboxSummaryData | null {
  const client = useCommClient();
  const [summary, setSummary] = useState<InboxSummaryData | null>(null);

  useEffect(() => {
    const release = client.subscribeUserInbox();
    const off = client.on('inbox.summary.updated', (frame) => {
      setSummary(frame.data);
    });
    return () => {
      off();
      release();
    };
  }, [client]);

  return summary;
}

/**
 * Subscribe to a user's presence destination. Returns the latest
 * presence state for that user as observed via the gateway. Defaults
 * to `'offline'` until a frame arrives.
 */
export function usePresence(userId: number | string | null): {
  state: PresenceState;
  reason?: string;
  since?: string;
} {
  const client = useCommClient();
  const [info, setInfo] = useState<{
    state: PresenceState;
    reason?: string;
    since?: string;
  }>({ state: 'offline' });

  useEffect(() => {
    if (userId == null) return;
    const release = client.subscribePresence(userId);
    const offs: Array<() => void> = [];
    const handle = (s: PresenceState) => (frame: { data: PresenceData }) => {
      if (frame.data.userId !== Number(userId)) return;
      setInfo({ state: s, reason: frame.data.reason, since: frame.data.since });
    };
    offs.push(client.on('presence.online', handle('online')));
    offs.push(client.on('presence.away', handle('away')));
    offs.push(client.on('presence.dnd', handle('dnd')));
    offs.push(client.on('presence.offline', handle('offline')));
    return () => {
      for (const o of offs) o();
      release();
    };
  }, [client, userId]);

  return info;
}

/**
 * React-friendly observable of the connection state.
 */
export function useConnectionState() {
  const client = useCommClient();
  const [state, setState] = useState(client.connectionState());
  useEffect(() => client.onConnectionState(setState), [client]);
  return state;
}

/**
 * Re-export of the lower-level `on()` API in hook form. Useful when a
 * component wants to listen to a frame type the higher-level hooks
 * don't surface.
 */
export function useCommFrame<T extends CommFrameType>(
  type: T,
  listener: (frame: FrameByType[T]) => void,
): void {
  const client = useCommClient();
  const cbRef = useRef(listener);
  cbRef.current = listener;
  useEffect(() => {
    return client.on(type, (frame) => cbRef.current(frame));
  }, [client, type]);
}
