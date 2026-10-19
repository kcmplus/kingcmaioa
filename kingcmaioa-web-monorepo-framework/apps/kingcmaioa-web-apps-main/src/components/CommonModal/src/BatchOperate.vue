<script lang="ts" setup>
import { reactive, toRefs } from 'vue';

import { BasicModal, useModalInner } from '@kingcmaioa/ui/modal';

interface State {
  innerValue: string;
  separator: string;
}

const emit = defineEmits(['register', 'confirm']);
const state = reactive<State>({
  innerValue: '',
  separator: '|',
});
const { innerValue } = toRefs(state);
const [registerModal, { closeModal }] = useModalInner(init);

function init(data) {
  state.innerValue = '';
  if (!data.options.length) return;
  for (let i = 0; i < data.options.length; i++) {
    const e = data.options[i];
    // 名|值|背景色|字体色（后两列可选）
    let line = `${e.fullName}${state.separator}${e.id}`;
    if (e.bgColor || e.color) {
      line += `${state.separator}${e.bgColor || ''}${state.separator}${e.color || ''}`;
    }
    state.innerValue += `${line}\n`;
  }
}
async function handleSubmit() {
  const options: any[] = [];
  if (!state.innerValue) return emit('confirm', options);
  const list = state.innerValue.split('\n');
  for (const element of list) {
    const e = element.trim();
    if (!e) continue;
    if (e.includes(state.separator)) {
      const parts = e.split(state.separator);
      options.push({
        fullName: parts[0],
        id: parts[1] ?? parts[0],
        bgColor: parts[2] || '',
        color: parts[3] || '',
      });
    } else {
      options.push({ id: e, fullName: e, bgColor: '', color: '' });
    }
  }
  emit('confirm', options);
  closeModal();
}
</script>
<template>
  <BasicModal v-bind="$attrs" @register="registerModal" title="批量编辑" show-ok-btn @ok="handleSubmit" :width="660">
    <a-alert message="注意：每行对应一个选项；字段之间用英文 | 隔开。参考格式如下：" type="warning" show-icon />
    <div class="demo-box">
      <div class="demo-box-cell">
        <p class="w-[220px]">格式一：选项名和选项值一致时</p>
        <span class="w-[100px]">选项名</span>
        <p>输入示例：<span>选项一</span></p>
      </div>
      <div class="demo-box-cell">
        <p class="w-[220px]">格式二：选项名和选项值不一致时</p>
        <span class="w-[100px]">选项名|选项值</span>
        <p>输入示例：<span>选项一|选项一的值</span></p>
      </div>
      <div class="demo-box-cell">
        <p class="w-[220px]">格式三：带标签颜色（下拉）</p>
        <span class="w-[160px]">名|值|背景色|字体色</span>
        <p>输入示例：<span>重要紧急|1|#ff4d4f|#ffffff</span></p>
      </div>
    </div>
    <kingcmaioa-textarea v-model:value="innerValue" :rows="12" class="!mb-[20px] !leading-[30px]" />
  </BasicModal>
</template>
<style lang="scss" scoped>
.demo-box {
  margin: 10px 0;
  border: 1px solid var(--border-color-base);

  .demo-box-cell {
    padding: 0 11px;
    line-height: 36px;
    border-bottom: 1px solid var(--border-color-base);

    &:last-child {
      border-bottom: 0;
    }

    p,
    span {
      display: inline-block;
    }

    span {
      color: var(--primary-color);
    }
  }
}
</style>
