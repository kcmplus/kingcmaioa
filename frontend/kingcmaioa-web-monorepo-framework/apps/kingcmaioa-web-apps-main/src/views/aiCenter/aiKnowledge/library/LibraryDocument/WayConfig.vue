<script lang="ts" setup>
import { nextTick } from 'vue';

import { CheckOutlined } from '@ant-design/icons-vue';

const props = defineProps(['dataForm', 'modelOptions', 'dialogueModelOptions', 'isStudy']);

const wayOptions: any[] = [
  { id: 0, fullName: '普通分段', icon: 'icon-ym icon-ym-split-general', desc: '基于文章分隔符进行分段，不会消耗模型token' },
  { id: 1, fullName: '语义分段', icon: 'icon-ym icon-ym-split-semantics', desc: '将文章拆分成句子，通过语句向量相似度进行分段，会消耗模型token' },
  { id: 2, fullName: 'AI分段', icon: 'icon-ym icon-ym-split-ai', desc: '将文章提交给大模型分段，会消耗大量模型token' },
];
const symbolOptions: any[] = [
  { id: '#', fullName: '#' },
  { id: '##', fullName: '##' },
  { id: '###', fullName: '###' },
  { id: '####', fullName: '####' },
  { id: '#####', fullName: '#####' },
  { id: '-', fullName: '-' },
  { id: ' ', fullName: '空格' },
  { id: ';', fullName: '分号' },
  { id: ',', fullName: '逗号' },
  { id: '.', fullName: '句号' },
  { id: '\n', fullName: '回车' },
  { id: '\r', fullName: '空行' },
  { id: 'tab', fullName: 'tab' },
];
const defaultCallWord =
  '你是一位文章分段助手，根据文章内容的语义进行合理分段，确保每个分段表述一个完整的语义，每个分段字数控制在500字左右，最大不超过1000字。请严格按照文章内容进行分段，不要对文章内容进行加工，分段完成后输出分段后的内容。';

function toggleWay(id) {
  props.dataForm.way = id;
  if (!props.dataForm?.wayJson.callWord) props.dataForm.wayJson.callWord = defaultCallWord;
}
function onNumberChange(val) {
  if (val) return;
  nextTick(() => {
    props.dataForm.wayJson.maxChars = 200;
  });
}
</script>

<template>
  <div>
    <a-form-item :label="isStudy ? '' : '默认分段方式'" name="way">
      <div class="config-tip mb-[10px]" v-if="!isStudy">语义分段更适合没有排版过的文章，即没有明显换行符号的文本，否则更推荐使用普通分段</div>
      <div class="select-card-list">
        <div class="select-card-item" v-for="(item, i) in wayOptions" :key="i" :class="{ active: item.id === dataForm.way }" @click="toggleWay(item.id)">
          <p class="select-card-item-title"><i class="select-card-item-icon" :class="item.icon"></i>{{ item.fullName }}</p>
          <p class="select-card-item-desc">{{ item.desc }}</p>
          <div class="icon-checked">
            <CheckOutlined />
          </div>
        </div>
      </div>
    </a-form-item>
    <div v-if="dataForm.way !== 2">
      <a-form-item
        label="分段标识符"
        :name="['wayJson', 'symbol']"
        :rules="[{ required: true, message: '必填', trigger: 'change', type: 'array' }]"
        v-if="!dataForm.way">
        <kingcmaioa-select v-model:value="dataForm.wayJson.symbol" placeholder="请选择" :options="symbolOptions" allow-clear multiple />
      </a-form-item>
      <template v-if="dataForm.way === 1">
        <a-form-item label="嵌入模型" :name="['wayJson', 'embedModelId']" :rules="[{ required: true, message: '必填', trigger: 'change' }]">
          <kingcmaioa-select
            v-model:value="dataForm.wayJson.embedModelId"
            placeholder="请选择"
            :options="modelOptions"
            :field-names="{ options: 'children' }"
            allow-clear
            show-search />
        </a-form-item>
        <a-form-item :name="['wayJson', 'threshold']" :rules="[{ required: true, message: '必填', trigger: 'change', type: 'number' }]">
          <template #label>分段阈值<BasicHelp :text="['用于控制分段拆分的标准，数值0~100，', '数值越大，分段越少，数值越小，分段越多。']" /> </template>
          <kingcmaioa-input-number v-model:value="dataForm.wayJson.threshold" placeholder="请输入" :min="0" :max="100" :precision="0" />
        </a-form-item>
      </template>
      <a-form-item label="分段最大长度" :name="['wayJson', 'maxSizeChars']" :rules="[{ required: true, message: '必填', trigger: 'change', type: 'number' }]">
        <kingcmaioa-input-number v-model:value="dataForm.wayJson.maxSizeChars" placeholder="请输入" :min="200" :max="10000" :precision="0" addon-after="字符" />
      </a-form-item>
      <a-form-item label="分段重叠长度" :name="['wayJson', 'maxOverChars']">
        <kingcmaioa-input-number v-model:value="dataForm.wayJson.maxOverChars" placeholder="请输入" :min="0" :max="100" :precision="0" addon-after="字符" />
      </a-form-item>
      <a-form-item :name="['wayJson', 'merge']" v-if="!dataForm.way">
        <template #label>
          自动合并较小分段<BasicHelp :text="['开启后，如果分段长度不足设置的最大分段长度，会尝试与下一分段合并，', '直至合并后的分段字符数大于分段最大长度']" />
        </template>
        <kingcmaioa-switch v-model:value="dataForm.wayJson.merge" />
      </a-form-item>
    </div>
    <div v-if="dataForm.way === 2">
      <a-form-item label="AI大模型" :name="['wayJson', 'modelId']" :rules="[{ required: true, message: '必填', trigger: 'change' }]">
        <kingcmaioa-select
          v-model:value="dataForm.wayJson.modelId"
          placeholder="请选择"
          :options="dialogueModelOptions"
          :field-names="{ options: 'children' }"
          allow-clear
          show-search />
      </a-form-item>
      <a-form-item label="提示词设置" :name="['wayJson', 'callWord']" :rules="[{ required: true, message: '必填', trigger: 'change' }]">
        <a-textarea v-model:value="dataForm.wayJson.callWord" placeholder="请输入" :rows="4" :maxlength="1000" allow-clear />
      </a-form-item>
      <a-form-item :name="['wayJson', 'maxChars']">
        <template #label>
          单次最大字符数
          <BasicHelp :text="['由于大模型支持的上下文数量有限制，如果上传的文档较大，', '会按照最大字符数先拆分成多个分段，再提交给大模型进行分段']" />
        </template>
        <kingcmaioa-input-number
          v-model:value="dataForm.wayJson.maxChars"
          placeholder="请输入"
          :min="200"
          :max="100000"
          :precision="0"
          addon-after="字符"
          @change="onNumberChange" />
      </a-form-item>
    </div>
  </div>
</template>
