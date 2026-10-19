<script lang="ts" setup>
import { computed, ref, watch } from 'vue';

import { Avatar } from 'ant-design-vue';

import { getAuthMediaUrl } from '#/utils/kingcmaioa';
import { getUserDisplayName, parseUserIdTokens, resolveUsersByIds } from '#/utils/userDisplay';

/**
 * 列表/详情中展示用户：圆形头像 + 姓名（不显示账号）
 * - ids / rawValue：用户 id（优先）
 * - value：后端已换算的展示文案（姓名 或 姓名/账号）
 */
const props = defineProps({
  value: { type: [String, Number, Array] as any, default: '' },
  rawValue: { type: [String, Number, Array] as any, default: undefined },
  ids: { type: [String, Number, Array] as any, default: undefined },
  size: { type: Number, default: 22 },
});

const users = ref<any[]>([]);

const idList = computed(() => {
  const fromIds = parseUserIdTokens(props.ids);
  if (fromIds.length) return fromIds;
  return parseUserIdTokens(props.rawValue);
});

const fallbackLabels = computed(() => {
  const val = props.value;
  if (val == null || val === '') return [];
  if (Array.isArray(val)) return val.map((v) => getUserDisplayName(String(v))).filter(Boolean);
  const s = String(val).trim();
  if (!s) return [];
  // 多选常见分隔：; ,
  if (/[;,，]/.test(s)) return s.split(/[;,，]/).map((t) => getUserDisplayName(t.trim())).filter(Boolean);
  // 单用户「姓名/账号」不要按 / 拆成多人
  if (s.includes('/') && !s.includes(';') && !s.includes(',')) return [getUserDisplayName(s)];
  return [getUserDisplayName(s)];
});

const displayList = computed(() => {
  if (users.value.length) {
    return users.value.map((u) => ({
      key: u.id,
      name: getUserDisplayName(u),
      headIcon: u.headIcon,
    }));
  }
  return fallbackLabels.value.map((name, i) => ({
    key: `${name}-${i}`,
    name,
    headIcon: '',
  }));
});

watch(
  idList,
  async (ids) => {
    if (!ids.length) {
      users.value = [];
      return;
    }
    users.value = await resolveUsersByIds(ids);
  },
  { immediate: true },
);
</script>

<template>
  <span class="user-select-tags" v-if="displayList.length">
    <span v-for="item in displayList" :key="item.key" class="user-select-tag" :title="item.name">
      <Avatar :size="size" :src="item.headIcon ? getAuthMediaUrl(item.headIcon) : undefined" class="user-select-tag__avatar">
        {{ item.name ? item.name.slice(0, 1) : '' }}
      </Avatar>
      <span class="user-select-tag__name">{{ item.name }}</span>
    </span>
  </span>
</template>

<style scoped lang="scss">
.user-select-tags {
  display: inline-flex;
  flex-wrap: wrap;
  gap: 6px 10px;
  align-items: center;
  max-width: 100%;
}

.user-select-tag {
  display: inline-flex;
  gap: 6px;
  align-items: center;
  max-width: 100%;
  min-width: 0;
  line-height: 1.2;

  &__avatar {
    flex-shrink: 0;
    background: #d6e4ff;
    color: #1d39c4;
    font-size: 12px;
  }

  &__name {
    overflow: hidden;
    text-overflow: ellipsis;
    white-space: nowrap;
  }
}
</style>
