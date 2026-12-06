import { describe, it, expect } from 'vitest';
import { SequenceTracker, InMemoryStorage } from './SequenceTracker';

describe('SequenceTracker', () => {
  it('only advances forward — incoming lower id is ignored', () => {
    const t = new SequenceTracker(new InMemoryStorage());
    t.observe('/topic/comm.thread.42', 100);
    t.observe('/topic/comm.thread.42', 50);
    expect(t.get('/topic/comm.thread.42')).toBe(100);
  });

  it('tracks per-destination cursors independently', () => {
    const t = new SequenceTracker(new InMemoryStorage());
    t.observe('/topic/comm.thread.42', 100);
    t.observe('/topic/comm.thread.99', 7);
    expect(t.get('/topic/comm.thread.42')).toBe(100);
    expect(t.get('/topic/comm.thread.99')).toBe(7);
  });

  it('serialises the cursor map to the STOMP CONNECT header form', () => {
    const t = new SequenceTracker(new InMemoryStorage());
    t.observe('/topic/comm.thread.4711', 91284);
    t.observe('/topic/comm.thread.4712', 91022);
    const header = t.toConnectHeader();
    expect(header).toContain('thread.4711=91284');
    expect(header).toContain('thread.4712=91022');
  });

  it('ignores ephemeral sequenceId 0', () => {
    const t = new SequenceTracker(new InMemoryStorage());
    t.observe('/topic/comm.thread.42', 0);
    expect(t.get('/topic/comm.thread.42')).toBe(0);
    expect(t.toConnectHeader()).toBe('');
  });

  it('persists across instances when the storage backend is shared', () => {
    const storage = new InMemoryStorage();
    const t1 = new SequenceTracker(storage);
    t1.observe('/topic/comm.thread.42', 100);
    const t2 = new SequenceTracker(storage);
    expect(t2.get('/topic/comm.thread.42')).toBe(100);
  });

  it('forgets a destination on demand', () => {
    const t = new SequenceTracker(new InMemoryStorage());
    t.observe('/topic/comm.thread.42', 100);
    t.forget('/topic/comm.thread.42');
    expect(t.get('/topic/comm.thread.42')).toBe(0);
  });
});
