/**
 * REST fallback used when the realtime gateway can't reconcile (offline
 * > 24 h, cold start without a sequenceId cursor, etc.). Maps the
 * `_since=…` FHIR Search param onto `GET /api/comm/threads/{id}/messages`.
 *
 * The lib does NOT bundle an HTTP client — consumers inject one. The
 * back-office MFE wires this via the platform `@helex/core` axios
 * instance; the patient mobile uses fetch.
 */

export interface CommRestRequester {
  (path: string, params?: Record<string, string | number>): Promise<unknown>;
}

export interface CommRestRecoveryOptions {
  threadId: number | string;
  sinceSequenceId?: number;
}

/**
 * Fire `GET /api/comm/threads/{id}/messages?_since=…`. Returns the raw
 * platform list envelope `{ data, meta }`; callers cast it to the
 * thread-specific message shape.
 */
export async function recoverThreadViaRest(
  requester: CommRestRequester,
  opts: CommRestRecoveryOptions,
): Promise<unknown> {
  const params: Record<string, string | number> = {};
  if (opts.sinceSequenceId && opts.sinceSequenceId > 0) {
    params['_since'] = opts.sinceSequenceId;
  }
  return requester(`/api/comm/threads/${opts.threadId}/messages`, params);
}
