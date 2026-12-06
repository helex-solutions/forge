import { useEffect, type ReactNode } from 'react';
import { CommClientContext } from './CommClientContext';
import type { CommClient } from '../lib/api/CommClient';

export interface CommClientProviderProps {
  client: CommClient;
  /**
   * If true, calls `client.connect()` on mount and `client.disconnect()`
   * on unmount. Set to false when the host bootstraps the connection
   * lifecycle externally (e.g. a Redux saga).
   */
  autoConnect?: boolean;
  children: ReactNode;
}

export function CommClientProvider({
  client,
  autoConnect = true,
  children,
}: CommClientProviderProps) {
  useEffect(() => {
    if (!autoConnect) return;
    void client.connect();
    return () => {
      void client.disconnect();
    };
  }, [client, autoConnect]);

  return (
    <CommClientContext.Provider value={client}>
      {children}
    </CommClientContext.Provider>
  );
}
