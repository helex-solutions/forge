import { describe, it, expect, vi } from 'vitest';
import { SubscriptionRegistry } from './SubscriptionRegistry';
import type { StompSubscription } from '../api/types';

function makeFakeSubscription(): StompSubscription & {
  _unsubscribed: boolean;
} {
  const sub = {
    id: Math.random().toString(),
    _unsubscribed: false,
    unsubscribe() {
      sub._unsubscribed = true;
    },
  };
  return sub;
}

describe('SubscriptionRegistry', () => {
  it('opens exactly one underlying subscription for repeated acquires', () => {
    const reg = new SubscriptionRegistry();
    const factory = vi.fn(() => makeFakeSubscription());
    const r1 = reg.acquire('/topic/comm.thread.1', factory);
    const r2 = reg.acquire('/topic/comm.thread.1', factory);
    expect(factory).toHaveBeenCalledTimes(1);
    expect(reg.refCount('/topic/comm.thread.1')).toBe(2);
    r1();
    expect(reg.refCount('/topic/comm.thread.1')).toBe(1);
    r2();
    expect(reg.refCount('/topic/comm.thread.1')).toBe(0);
  });

  it('keeps the destination bound while at least one ref is live', () => {
    const reg = new SubscriptionRegistry();
    const sub = makeFakeSubscription();
    const factory = () => sub;
    const r1 = reg.acquire('/topic/comm.thread.1', factory);
    const r2 = reg.acquire('/topic/comm.thread.1', factory);
    r1();
    expect(sub._unsubscribed).toBe(false);
    r2();
    expect(sub._unsubscribed).toBe(true);
  });

  it('is idempotent — releasing the same handle twice is a no-op', () => {
    const reg = new SubscriptionRegistry();
    const sub = makeFakeSubscription();
    const release = reg.acquire('/topic/comm.thread.1', () => sub);
    release();
    release(); // second call shouldn't blow up or double-decrement
    expect(reg.has('/topic/comm.thread.1')).toBe(false);
  });

  it('clear() unsubscribes everything', () => {
    const reg = new SubscriptionRegistry();
    const a = makeFakeSubscription();
    const b = makeFakeSubscription();
    reg.acquire('/topic/comm.thread.1', () => a);
    reg.acquire('/topic/comm.thread.2', () => b);
    reg.clear();
    expect(a._unsubscribed).toBe(true);
    expect(b._unsubscribed).toBe(true);
    expect(reg.destinations()).toEqual([]);
  });
});
