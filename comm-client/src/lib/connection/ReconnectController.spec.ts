import { describe, it, expect } from 'vitest';
import { ReconnectController } from './ReconnectController';

describe('ReconnectController', () => {
  it('grows exponentially up to the cap', () => {
    // Random returns 0.5 → jitter offset cancels out (centered range).
    const ctl = new ReconnectController(
      { initialMs: 1000, maxMs: 30_000, jitter: 0 },
      () => 0.5,
    );
    const delays = [
      ctl.nextDelay(),
      ctl.nextDelay(),
      ctl.nextDelay(),
      ctl.nextDelay(),
      ctl.nextDelay(),
      ctl.nextDelay(),
      ctl.nextDelay(),
    ];
    expect(delays[0]).toBe(1000);
    expect(delays[1]).toBe(2000);
    expect(delays[2]).toBe(4000);
    expect(delays[3]).toBe(8000);
    expect(delays[4]).toBe(16_000);
    expect(delays[5]).toBe(30_000); // capped
    expect(delays[6]).toBe(30_000); // stays capped
  });

  it('reset() returns the controller to attempt 0', () => {
    const ctl = new ReconnectController(
      { initialMs: 1000, maxMs: 30_000, jitter: 0 },
      () => 0.5,
    );
    ctl.nextDelay();
    ctl.nextDelay();
    ctl.reset();
    expect(ctl.nextDelay()).toBe(1000);
  });

  it('applies jitter within the configured ratio', () => {
    const ctl = new ReconnectController(
      { initialMs: 1000, maxMs: 30_000, jitter: 0.2 },
      () => 0,
    );
    // random=0 → offset = -200 → 1000 + (-200) = 800
    expect(ctl.nextDelay()).toBe(800);
  });
});
