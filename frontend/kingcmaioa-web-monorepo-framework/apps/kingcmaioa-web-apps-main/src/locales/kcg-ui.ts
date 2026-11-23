import { i18n } from '@vben/locales';
import { useRoute } from 'vue-router';
import english from './kcg-ui.en.json';
import existingChinese from './langs/zh-CN.json';
import existingEnglish from './langs/en-US.json';

const messages: Record<string, string> = {};
function collect(chinese: Record<string, any>, translated: Record<string, any>) {
  for (const [key, value] of Object.entries(chinese)) {
    if (typeof value === 'string' && typeof translated?.[key] === 'string') {
      messages[value] = translated[key];
    } else if (value && typeof value === 'object') {
      collect(value, translated?.[key] || {});
    }
  }
}
collect(existingChinese.kcg, existingEnglish.kcg);
collect(existingChinese.routes, existingEnglish.routes);
Object.assign(messages, english);

/**
 * Only source-owned UI literals call this function (see build/kcg-ui-i18n.cjs).
 * Parameters are opaque business data: interpolate them without translating.
 */
export function kcgUi(source: string, values: unknown[] = []): string {
  const locale = i18n.global.locale.value;
  const message = locale.toLowerCase().startsWith('en')
    ? messages[source] ?? source
    : source;
  return message.replace(/\{(\d+)\}/g, (token, index) =>
    Number(index) < values.length ? String(values[Number(index)] ?? '') : token,
  );
}

/** Translate backend-provided KCG menu titles without touching business text. */
export function kcgMenuUi(source: string): string {
  if (source.startsWith('routes.')) {
    return String(i18n.global.t(source));
  }
  if (source === '需求池') {
    return kcgUi('补货商品库');
  }
  return kcgUi(source);
}

/** Shared widgets keep their existing behavior outside the KCG application. */
export function useKcgUi() {
  const route = useRoute();
  return (source: string, values: unknown[] = []) =>
    route.path.startsWith('/kcg/')
      ? kcgUi(source, values)
      : source.replace(/\{(\d+)\}/g, (token, index) =>
          Number(index) < values.length ? String(values[Number(index)] ?? '') : token,
        );
}
