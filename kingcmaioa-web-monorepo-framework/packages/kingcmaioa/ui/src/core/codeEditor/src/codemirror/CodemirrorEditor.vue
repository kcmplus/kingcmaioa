<script lang="ts">
import type { Extension } from '@codemirror/state';

import type { PropType } from 'vue';

import { computed, defineComponent, nextTick, onBeforeUnmount, onMounted, ref, watch } from 'vue';

import { isNumber } from '@kingcmaioa/utils';

import { usePreferences } from '@vben/preferences';

import { defaultKeymap } from '@codemirror/commands';
import { css } from '@codemirror/lang-css';
import { html } from '@codemirror/lang-html';
import { javascript } from '@codemirror/lang-javascript';
import { json } from '@codemirror/lang-json';
import { EditorState, StateEffect } from '@codemirror/state';
import { oneDark } from '@codemirror/theme-one-dark';
import { Decoration, EditorView, keymap, lineNumbers, ViewPlugin, ViewUpdate, WidgetType } from '@codemirror/view';

export default defineComponent({
  emits: ['update:modelValue', 'change', 'editorMounted'],
  name: 'CodemirrorEditor',
  props: {
    modelValue: { type: String, default: '' },
    language: { type: String, default: 'javascript' },
    options: {
      type: [Object, Array] as PropType<Extension | Extension[]>,
      default: () => [],
    },
    keywordMap: { type: Object as PropType<Record<string, { name: string; type: number }>>, default: () => ({}) },
    height: {
      default: '100%',
      type: [String, Number] as PropType<number | string>,
    },
    readonly: { type: Boolean, default: false },
    lineNumbers: { type: Boolean, default: true },
  },
  setup(props, { emit, expose }) {
    const { isDark } = usePreferences();
    const editorContainer = ref<HTMLDivElement>();
    let editorView: EditorView;
    const decorationPlugin = ViewPlugin.fromClass(
      class {
        decorations: ReturnType<typeof Decoration.set>;
        constructor(view: EditorView) {
          this.decorations = this.buildDecorations(view);
        }
        buildDecorations(view: EditorView) {
          const widgets: { decoration: Decoration; from: number; to: number }[] = [];
          const text = view.state.doc.toString();
          const regex = /\{(.*?)\}/g;
          let match;
          // eslint-disable-next-line no-cond-assign
          while ((match = regex.exec(text)) !== null) {
            const key = match[1];
            const data = props.keywordMap && props.keywordMap[key];
            if (!data?.name) continue;
            data &&
              widgets.push({
                from: match.index,
                to: match.index + match[0].length,
                decoration: Decoration.replace({
                  widget: new (class extends WidgetType {
                    toDOM() {
                      const span = document.createElement('span');
                      span.className = 'display-text';
                      span.style = `background: ${'rgba(2, 167, 240, 1)'}`;
                      span.textContent = data.name;
                      return span;
                    }
                  })(),
                  inclusive: false,
                }),
              });
          }
          return Decoration.set(widgets.map((w) => w.decoration.range(w.from, w.to)));
        }
        update(update: ViewUpdate) {
          if (update.docChanged) {
            this.decorations = this.buildDecorations(update.view);
          }
        }
      },
      { decorations: (v) => v.decorations },
    );

    const getLanguageExtension = (lang: string): Extension => {
      switch (lang) {
        case 'css': {
          return css();
        }
        case 'html': {
          return html();
        }
        case 'javascript':
        case 'typescript': {
          return javascript();
        }
        case 'json': {
          return json();
        }
        default: {
          return javascript();
        }
      }
    };

    const getLineNumberExtensions = computed<Extension[]>(() => {
      return props.lineNumbers ? [lineNumbers()] : [];
    });

    const initEditor = () => {
      const state = EditorState.create({
        doc: props.modelValue,
        extensions: [
          ...getLineNumberExtensions.value,
          EditorView.lineWrapping, // 自动换行
          getLanguageExtension(props.language),
          keymap.of(defaultKeymap),
          EditorView.updateListener.of((update: ViewUpdate) => {
            if (update.docChanged) {
              const value = update.state.doc.toString();
              emit('update:modelValue', value);
              emit('change', value);
            }
          }),
          decorationPlugin,
          ...(Array.isArray(props.options) ? props.options : [props.options]),
          isDark.value ? oneDark : [],
          EditorState.readOnly.of(props.readonly), // 设置为只读，禁止内容修改
          EditorView.editable.of(!props.readonly), // 设置为不可编辑，防止获取焦点（推荐移动端使用）
        ],
      });

      editorView = new EditorView({
        state,
        parent: editorContainer.value!,
      });
      emit('editorMounted', editorView);
    };

    watch(
      () => props.modelValue,
      (newVal) => {
        if (!editorView) return;
        const currentVal = editorView.state.doc.toString();
        if (newVal !== currentVal) {
          editorView.dispatch({
            changes: { from: 0, to: currentVal.length, insert: newVal },
          });
        }
      },
    );
    watch(
      () => props.language,
      (lang) => {
        if (!editorView) return;
        editorView.dispatch({
          effects: StateEffect.reconfigure.of([
            ...getLineNumberExtensions.value,
            getLanguageExtension(lang),
            keymap.of(defaultKeymap),
            decorationPlugin,
            isDark.value ? oneDark : [],
          ]),
        });
      },
    );
    watch(
      () => props.readonly,
      (val) => {
        if (!editorView) return;
        editorView.dispatch({
          effects: StateEffect.reconfigure.of([EditorState.readOnly.of(val), EditorView.editable.of(!val)]),
        });
      },
    );
    watch(
      () => isDark.value,
      (dark) => {
        if (!editorView) return;
        editorView.dispatch({
          effects: StateEffect.reconfigure.of([
            ...getLineNumberExtensions.value,
            getLanguageExtension(props.language),
            keymap.of(defaultKeymap),
            decorationPlugin,
            dark ? oneDark : [],
          ]),
        });
      },
      { immediate: true },
    );

    const getHeight = computed(() => {
      const height = props.height;
      if (isNumber(height)) {
        return `${height}px`;
      }
      return height;
    });

    function insert(text: string) {
      if (!editorView || !text) return;
      const { from } = editorView.state.selection.main;
      const newPos = from + text.length;
      editorView.dispatch({
        changes: { from, to: from, insert: text },
        selection: { anchor: newPos },
      });
      editorView.focus();
    }

    expose({ insert });

    onMounted(() => {
      nextTick(() => initEditor());
    });

    onBeforeUnmount(() => editorView?.destroy());

    return { editorContainer, getHeight };
  },
});
</script>

<template>
  <div ref="editorContainer" class="kingcmaioa-codemirror-editor" :style="{ '--codemirror-editor-height': getHeight }"></div>
</template>

<style lang="scss" scoped>
.kingcmaioa-codemirror-editor {
  height: var(--codemirror-editor-height);
  overflow: auto;
}

/* 中文占位样式 */
::v-deep(.display-text) {
  padding: 2px 4px;
  margin: 2px;
  color: #f0f0f0;
  border-radius: 4px;
}

/* 行号样式 */
::v-deep(.cm-lineNumbers) {
  width: 3em;
  padding-right: 0.5em;
  color: #999;
  text-align: right;
  user-select: none;
}

::v-deep(.ͼ1.cm-focused) {
  outline: none !important;
}
</style>
