import { withInstall } from '@kingcmaioa/utils';

import codemirrorEditor from './src/codemirror/CodemirrorEditor.vue';
import monacoEditor from './src/monacoEditor/MonacoEditor.vue';

export const CodemirrorEditor = withInstall(codemirrorEditor);
export const MonacoEditor = withInstall(monacoEditor);
