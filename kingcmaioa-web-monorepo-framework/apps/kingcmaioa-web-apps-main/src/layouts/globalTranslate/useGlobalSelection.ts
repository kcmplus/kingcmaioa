import { onMounted, onUnmounted } from 'vue';

import { debounce } from 'lodash-es';

export function useGlobalSelection(className, callback) {
  let text = '';
  const handleSelect = (event) => {
    const selection = window.getSelection();
    const _text = selection?.toString().trim();
    if (selection && _text && text !== _text) {
      text = _text;
      event.preventDefault();
      event.stopPropagation();
      const position = {
        clientX: event.clientX,
        clientY: event.clientY,
      };
      // 获取被点击的元素
      const target = event.target;
      if (!target.classList.contains(className) && !!callback) callback(text, position, true);
    }
  };

  // 点击页面其他区域时关闭弹窗
  const handleClickOutside = (event) => {
    if (!className) return;
    // 获取被点击的元素
    const target = event.target;
    // 判断是否包含指定的 class
    if (!target.classList.contains(className) && callback) callback(null, null, false);
  };
  onMounted(() => {
    // 第三个参数 true 表示在“捕获阶段”监听
    document.addEventListener('mouseup', debounce(handleSelect, 300), true);
    document.addEventListener('keyup', debounce(handleSelect, 300), true);
    document.addEventListener('mousedown', handleClickOutside);
  });

  onUnmounted(() => {
    document.removeEventListener('mouseup', debounce(handleSelect, 300), true);
    document.removeEventListener('keyup', debounce(handleSelect, 300), true);
    document.removeEventListener('mousedown', handleClickOutside);
  });
}
