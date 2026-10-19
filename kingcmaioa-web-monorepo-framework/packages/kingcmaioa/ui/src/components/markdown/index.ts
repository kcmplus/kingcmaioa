import { withInstall } from '@kingcmaioa/utils';

import markdown from './src/Markdown.vue';
import markdownViewer from './src/MarkdownViewer.vue';

export const KingcmaioaMarkdown = withInstall(markdown);
export const KingcmaioaMarkdownViewer = withInstall(markdownViewer);
export * from './src/typing';
