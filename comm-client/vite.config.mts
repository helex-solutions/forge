/// <reference types='vitest' />
import { defineConfig } from 'vite';
import react from '@vitejs/plugin-react';
import dts from 'vite-plugin-dts';
import * as path from 'node:path';

/**
 * @helex-solutions/comm-client — shared STOMP-over-WebSocket client for the COMM
 * module. Lives at `forge/comm-client/` and is published to GitHub
 * Packages as `@helex-solutions/comm-client`. Consumed by:
 *   - the back-office MFE (`modules/comm/frontend`)
 *   - the patient-portal MFE (`modules/pp/frontend`)
 *   - the React-Native mobile app (`mobileapp`)
 *
 * The library has two entry points:
 *   - `@helex-solutions/comm-client`        → framework-agnostic core
 *   - `@helex-solutions/comm-client/react`  → optional React adapter (hooks)
 *
 * The core entry has zero React dependencies — consumers that prefer
 * Vue / Svelte / vanilla can wrap the plain observable surface
 * themselves.
 */
export default defineConfig(() => ({
  root: import.meta.dirname,
  cacheDir: 'node_modules/.vite/comm-client',
  plugins: [
    react(),
    dts({
      entryRoot: 'src',
      tsconfigPath: path.join(import.meta.dirname, 'tsconfig.lib.json'),
    }),
  ],
  build: {
    outDir: './dist',
    emptyOutDir: true,
    reportCompressedSize: true,
    commonjsOptions: {
      transformMixedEsModules: true,
    },
    lib: {
      entry: {
        index: 'src/index.ts',
        'react/index': 'src/react/index.ts',
      },
      name: '@helex-solutions/comm-client',
      formats: ['es' as const],
    },
    rollupOptions: {
      // External — these are peer/runtime deps, not bundled.
      external: [
        'react',
        'react-dom',
        'react/jsx-runtime',
        '@stomp/stompjs',
      ],
    },
  },
  test: {
    name: '@helex-solutions/comm-client',
    watch: false,
    globals: true,
    environment: 'jsdom',
    include: ['src/**/*.{test,spec}.{ts,mts,tsx}'],
    reporters: ['default'],
    coverage: {
      reportsDirectory: './test-output/vitest/coverage',
      provider: 'v8' as const,
    },
  },
}));
