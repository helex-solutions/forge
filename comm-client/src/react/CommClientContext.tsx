import { createContext, useContext } from 'react';
import type { CommClient } from '../lib/api/CommClient';

/**
 * Context-provided singleton CommClient — every MFE wraps its tree
 * with `<CommClientProvider client={…}>` so the hooks below resolve a
 * single shared client (one WebSocket per browsing context).
 */
export const CommClientContext = createContext<CommClient | null>(null);

export function useCommClient(): CommClient {
  const client = useContext(CommClientContext);
  if (!client) {
    throw new Error(
      'useCommClient(): no <CommClientProvider> ancestor. Wrap your MFE in CommClientProvider.',
    );
  }
  return client;
}
