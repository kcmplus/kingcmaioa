import { resolve } from 'node:path';
import { createRequire } from 'node:module';

import { searchForWorkspaceRoot } from 'vite';

import { defineConfig, loadAndConvertEnv } from '@vben/vite-config';
// Keep the build-time CJS parser outside Vite's ESM config bundle.
const { kcgUiI18nPlugin } = createRequire(import.meta.url)('./build/kcg-ui-i18n.cjs');

const { createProxy } = await loadAndConvertEnv();

function pathResolve(dir: string) {
  // eslint-disable-next-line n/prefer-global/process
  return resolve(process.cwd(), '.', dir);
}

export default defineConfig(async () => {
  return {
    application: {},
    vite: {
      plugins: [kcgUiI18nPlugin()],
      server: {
        fs: { allow: [searchForWorkspaceRoot(process.cwd()), resolve(__dirname, '../../../kingcmaioa-app-vue3/utils/image-address.js')] },
        proxy: createProxy,
      },
      resolve: {
        alias: [
          // #/xxxx => src/xxxx
          {
            find: /@\//,
            replacement: `${pathResolve('src')}/`,
          },
        ],
      },
    },
  };
});
