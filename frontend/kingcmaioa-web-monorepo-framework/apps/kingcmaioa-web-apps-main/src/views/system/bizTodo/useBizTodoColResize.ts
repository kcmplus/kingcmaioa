import { reactive } from 'vue';

type WidthMap = Record<string, number>;

const DEFAULT_MIN = 60;

function loadWidths(storageKey: string): WidthMap {
  try {
    const raw = localStorage.getItem(storageKey);
    if (!raw) return {};
    const parsed = JSON.parse(raw);
    return parsed && typeof parsed === 'object' ? parsed : {};
  } catch {
    return {};
  }
}

/**
 * 表格列宽拖拽：colStyle(key) 绑定到 th/td 的 style；
 * startResize(e, key, thEl) 在 mousedown 时开始拖拽，宽度持久化到 localStorage。
 */
export function useBizTodoColResize(storageKey: string) {
  const widths = reactive<WidthMap>(loadWidths(storageKey));

  function persist() {
    try {
      localStorage.setItem(storageKey, JSON.stringify(widths));
    } catch {
      // 忽略存储异常
    }
  }

  function colStyle(key: string) {
    const w = widths[key];
    return w ? { width: `${w}px`, minWidth: `${w}px` } : {};
  }

  function startResize(e: MouseEvent, key: string, thEl?: HTMLElement | null) {
    const startX = e.clientX;
    const startW = thEl?.offsetWidth || widths[key] || 120;
    const onMove = (ev: MouseEvent) => {
      const next = Math.max(DEFAULT_MIN, startW + ev.clientX - startX);
      widths[key] = Math.round(next);
    };
    const onUp = () => {
      document.removeEventListener('mousemove', onMove);
      document.removeEventListener('mouseup', onUp);
      persist();
    };
    document.addEventListener('mousemove', onMove);
    document.addEventListener('mouseup', onUp);
  }

  return { colStyle, startResize };
}
