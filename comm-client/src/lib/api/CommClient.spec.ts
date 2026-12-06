import { describe, it, expect, vi, beforeEach } from 'vitest';
import { CommClient, Destinations } from './CommClient';
import type { StompClientConfig, StompLikeClient } from './types';
import type { CommFrame } from './frames';

/**
 * Fake STOMP client that captures the last config and gives the test
 * control over CONNECTED / ERROR / MESSAGE / CLOSE callbacks.
 */
function makeFakeStomp() {
  let cfg: StompClientConfig | null = null;
  const subs = new Map<
    string,
    (msg: { body: string; headers?: Record<string, string> }) => void
  >();
  const publishCalls: Array<{ destination: string; body?: string }> = [];
  let active = false;
  let connected = false;

  const factory = (c: StompClientConfig): StompLikeClient => {
    cfg = c;
    const client: StompLikeClient = {
      get active() {
        return active;
      },
      get connected() {
        return connected;
      },
      activate() {
        active = true;
        // We DON'T fire onConnect synchronously — tests trigger it via __connect().
      },
      async deactivate() {
        active = false;
        connected = false;
      },
      subscribe(destination, callback) {
        subs.set(destination, callback);
        return {
          id: destination,
          unsubscribe() {
            subs.delete(destination);
          },
        };
      },
      publish(args) {
        publishCalls.push({ destination: args.destination, body: args.body });
      },
    };
    return client;
  };

  return {
    factory,
    cfg: () => cfg!,
    subs,
    publishCalls,
    __connect: () => {
      connected = true;
      cfg!.onConnect({ headers: {} });
    },
    __error: (frame: { headers: Record<string, string>; body: string }) => {
      cfg!.onStompError(frame);
    },
    __close: () => {
      connected = false;
      cfg!.onWebSocketClose();
    },
    __deliver: (destination: string, frame: CommFrame) => {
      const cb = subs.get(destination);
      if (!cb) throw new Error(`no subscription for ${destination}`);
      cb({ body: JSON.stringify(frame) });
    },
  };
}

describe('CommClient', () => {
  let stomp: ReturnType<typeof makeFakeStomp>;
  let client: CommClient;

  beforeEach(() => {
    // Wipe the per-destination cursor cache between tests — the lib
    // persists to localStorage by default and we don't want bleed.
    if (typeof localStorage !== 'undefined') localStorage.clear();
    stomp = makeFakeStomp();
    client = new CommClient({
      url: 'wss://example.test/ws/comm',
      tokenProvider: () => 'fake-jwt',
      tenant: 'vertimed',
      stompClientFactory: stomp.factory,
    });
  });

  describe('connection lifecycle', () => {
    it('passes the JWT as a Bearer header on CONNECT', async () => {
      await client.connect();
      expect(stomp.cfg().connectHeaders.Authorization).toBe('Bearer fake-jwt');
      expect(stomp.cfg().connectHeaders['x-tenant']).toBe('vertimed');
    });

    it('transitions through connecting → open on CONNECTED', async () => {
      const states: string[] = [];
      client.onConnectionState((s) => states.push(s));
      await client.connect();
      stomp.__connect();
      expect(states).toContain('connecting');
      expect(states).toContain('open');
      expect(client.connectionState()).toBe('open');
    });

    it('disconnect() drops every local subscription', async () => {
      await client.connect();
      stomp.__connect();
      client.subscribeThread(42);
      expect(stomp.subs.size).toBe(1);
      await client.disconnect();
      expect(stomp.subs.size).toBe(0);
      expect(client.connectionState()).toBe('closed');
    });
  });

  describe('subscription ref-counting', () => {
    it('opens one wire subscription regardless of how many consumers attach', async () => {
      await client.connect();
      stomp.__connect();
      const r1 = client.subscribeThread(42);
      const r2 = client.subscribeThread(42);
      expect(stomp.subs.size).toBe(1);
      expect(client.__refCount(Destinations.thread(42))).toBe(2);
      r1();
      expect(stomp.subs.size).toBe(1); // still bound
      r2();
      expect(stomp.subs.size).toBe(0); // last release tears down
    });
  });

  describe('sequenceId tracking', () => {
    it('updates the per-destination cursor on incoming frames', async () => {
      await client.connect();
      stomp.__connect();
      client.subscribeThread(42);
      stomp.__deliver(Destinations.thread(42), {
        type: 'message.created',
        sequenceId: 91284,
        occurredAt: '2026-04-29T13:24:55.318Z',
        tenant: 'vertimed',
        data: {
          threadId: 42,
          messageId: 1,
          senderRef: { type: 'Practitioner', id: '1' },
          bodyText: 'hi',
          priority: 'routine',
          channel: 'in-app-chat',
          inResponseToId: null,
          attachments: [],
        },
      });
      expect(client.__sequenceCursor(Destinations.thread(42))).toBe(91284);
    });

    it('does NOT track ephemeral frames (sequenceId 0)', async () => {
      await client.connect();
      stomp.__connect();
      client.subscribeThread(42);
      stomp.__deliver(Destinations.thread(42), {
        type: 'typing.started',
        sequenceId: 0,
        occurredAt: 'now',
        tenant: 'vertimed',
        data: { threadId: 42, userId: 7 },
      });
      expect(client.__sequenceCursor(Destinations.thread(42))).toBe(0);
    });
  });

  describe('reconnect with cursor header', () => {
    it('puts the last-sequence-ids header on the next CONNECT', async () => {
      await client.connect();
      stomp.__connect();
      client.subscribeThread(42);
      stomp.__deliver(Destinations.thread(42), {
        type: 'message.created',
        sequenceId: 99,
        occurredAt: 'now',
        tenant: 'vertimed',
        data: {
          threadId: 42,
          messageId: 1,
          senderRef: { type: 'Practitioner', id: '1' },
          bodyText: 'x',
          priority: 'routine',
          channel: 'in-app-chat',
          inResponseToId: null,
          attachments: [],
        },
      });

      // Force a reconnect via close + new connect.
      await client.disconnect();
      await client.connect();
      const header = stomp.cfg().connectHeaders['last-sequence-ids'];
      expect(header).toContain('thread.42=99');
    });
  });

  describe('reconciliation fallback', () => {
    it('fires the listener on comm.replay.window-exceeded ERROR frame', async () => {
      const onFallback = vi.fn();
      client.onReconciliationFallback(onFallback);
      await client.connect();
      stomp.__connect();
      client.subscribeThread(42);
      stomp.__error({
        headers: { message: 'replay window exceeded' },
        body: JSON.stringify({
          errors: [
            {
              severity: 'error',
              code: 'comm.replay.window-exceeded',
              message: 'too far back',
            },
          ],
        }),
      });
      expect(onFallback).toHaveBeenCalledOnce();
      expect(onFallback.mock.calls[0][0].reason).toBe('replay-window-exceeded');
    });

    it('clears the cursor map after replay-window-exceeded so the next CONNECT does not retry the same window', async () => {
      await client.connect();
      stomp.__connect();
      client.subscribeThread(42);
      stomp.__deliver(Destinations.thread(42), {
        type: 'message.created',
        sequenceId: 1234,
        occurredAt: 'now',
        tenant: 'vertimed',
        data: {
          threadId: 42,
          messageId: 1,
          senderRef: { type: 'Practitioner', id: '1' },
          bodyText: 'x',
          priority: 'routine',
          channel: 'in-app-chat',
          inResponseToId: null,
          attachments: [],
        },
      });
      stomp.__error({
        headers: {},
        body: JSON.stringify({
          errors: [{ severity: 'error', code: 'comm.replay.window-exceeded' }],
        }),
      });
      expect(client.__sequenceCursor(Destinations.thread(42))).toBe(0);
    });
  });

  describe('outbound API', () => {
    it('setPresence() publishes to /app/presence.set', async () => {
      await client.connect();
      stomp.__connect();
      client.setPresence({ state: 'dnd', reason: 'in surgery' });
      expect(stomp.publishCalls).toContainEqual({
        destination: '/app/presence.set',
        body: JSON.stringify({ state: 'dnd', reason: 'in surgery' }),
      });
    });
  });

  describe('typed listeners', () => {
    it('only fires the matching frame type', async () => {
      const onCreated = vi.fn();
      const onRead = vi.fn();
      client.on('message.created', onCreated);
      client.on('message.read', onRead);

      await client.connect();
      stomp.__connect();
      client.subscribeThread(42);
      stomp.__deliver(Destinations.thread(42), {
        type: 'message.created',
        sequenceId: 1,
        occurredAt: 'now',
        tenant: 'vertimed',
        data: {
          threadId: 42,
          messageId: 1,
          senderRef: { type: 'Practitioner', id: '1' },
          bodyText: 'x',
          priority: 'routine',
          channel: 'in-app-chat',
          inResponseToId: null,
          attachments: [],
        },
      });
      expect(onCreated).toHaveBeenCalledOnce();
      expect(onRead).not.toHaveBeenCalled();
    });
  });
});
