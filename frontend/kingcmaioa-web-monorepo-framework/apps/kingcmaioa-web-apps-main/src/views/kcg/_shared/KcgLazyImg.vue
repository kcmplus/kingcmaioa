<script lang="ts" setup>
import { onBeforeUnmount, onMounted, ref, watch } from 'vue';

const props = withDefaults(
  defineProps<{
    src?: string;
    alt?: string;
    resolveSrc?: () => string;
    /** 首屏关键图可关闭懒加载，立即请求 */
    eager?: boolean;
  }>(),
  { alt: '', eager: false, src: '' },
);

const rootRef = ref<HTMLElement | null>(null);
const activeSrc = ref('');
const loaded = ref(false);
const failed = ref(false);
let observer: IntersectionObserver | null = null;

function activate() {
  // Resolve short-lived image links when the row enters the viewport.
  const url = props.resolveSrc ? props.resolveSrc() : props.src;
  if (!url || activeSrc.value === url) return;
  activeSrc.value = url;
  loaded.value = false;
  failed.value = false;
}

function setupObserver() {
  observer?.disconnect();
  observer = null;
  if (!props.src) {
    activeSrc.value = '';
    return;
  }
  if (props.eager || typeof IntersectionObserver === 'undefined') {
    activate();
    return;
  }
  const el = rootRef.value;
  if (!el) return;
  observer = new IntersectionObserver(
    (entries) => {
      if (entries.some((e) => e.isIntersecting)) {
        activate();
        observer?.disconnect();
        observer = null;
      }
    },
    { rootMargin: '200px 0px', threshold: 0.01 },
  );
  observer.observe(el);
}

watch(
  () => [props.src, props.eager] as const,
  () => {
    if (props.eager) activate();
    else {
      activeSrc.value = '';
      loaded.value = false;
      failed.value = false;
      setupObserver();
    }
  },
);

onMounted(setupObserver);
onBeforeUnmount(() => {
  observer?.disconnect();
  observer = null;
});
</script>

<template>
  <div ref="rootRef" class="kcg-lazy-img" :class="{ 'is-loaded': loaded, 'is-failed': failed }">
    <img
      v-if="activeSrc"
      :src="activeSrc"
      :alt="alt"
      decoding="async"
      @load="loaded = true"
      @error="failed = true"
    />
    <div v-else class="kcg-lazy-img__ph" />
  </div>
</template>

<style scoped lang="scss">
.kcg-lazy-img {
  width: 100%;
  height: 100%;
  position: relative;
  overflow: hidden;
  background: linear-gradient(90deg, #f0eef5 25%, #e8e5f0 37%, #f0eef5 63%);
  background-size: 400% 100%;
  animation: kcg-lazy-shimmer 1.2s ease infinite;

  &.is-loaded {
    background: transparent;
    animation: none;
  }

  &.is-failed {
    background: #eceaf5;
    animation: none;
  }

  img {
    width: 100%;
    height: 100%;
    object-fit: cover;
    display: block;
  }
}

.kcg-lazy-img__ph {
  width: 100%;
  height: 100%;
}

@keyframes kcg-lazy-shimmer {
  0% { background-position: 100% 0; }
  100% { background-position: 0 0; }
}
</style>
