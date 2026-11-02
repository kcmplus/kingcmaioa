<script lang="ts" setup>
import type { TodoItem } from '../helper/types';
defineProps<{ todos: TodoItem[]; total: number; loading?: boolean }>();
const emit = defineEmits<{ (e: 'click', item: TodoItem): void }>();
</script>
<template>
  <div class="attention-panel"><div class="attention-head"><div><span class="attention-kicker">ATTENTION QUEUE</span><h3>现在需要处理</h3></div><div class="attention-total"><strong>{{ total }}</strong><span>项待处理</span></div></div><a-spin :spinning="!!loading"><div v-if="!todos.length" class="attention-empty">当前没有需要处理的事项</div><button v-for="item in todos" :key="item.id" type="button" class="attention-row" @click="emit('click', item)"><span class="attention-tag">{{ item.tag }}</span><span>{{ item.title }}</span><strong>{{ item.count || 0 }}</strong><i>›</i></button></a-spin></div>
</template>
<style scoped lang="scss">
.attention-panel { min-height:100%; padding:20px; border:1px solid #eadfd5; border-radius:15px; background:#fffaf6; box-shadow:0 10px 30px #6b4b2a0b; }.attention-head { display:flex; justify-content:space-between; align-items:flex-start; padding-bottom:15px; border-bottom:1px solid #f0e5dc; }.attention-kicker { color:#c36f42; font-size:10px; font-weight:800; letter-spacing:.14em; }.attention-head h3 { margin:6px 0 0; color:#4a372e; font-size:17px; }.attention-total { display:flex; flex-direction:column; align-items:flex-end; }.attention-total strong { color:#b75c37; font-size:30px; line-height:1; }.attention-total span { margin-top:4px; color:#ad9488; font-size:10px; }.attention-row { display:flex; align-items:center; gap:9px; width:100%; padding:12px 2px; border:0; border-bottom:1px solid #f2e9e1; background:transparent; color:#604b40; font-size:12px; text-align:left; cursor:pointer; }.attention-row:hover { color:#ae5b38; }.attention-row > span:nth-child(2) { flex:1; }.attention-row strong { color:#9e5a3e; }.attention-row i { color:#c6a99a; font-size:18px; font-style:normal; }.attention-tag { min-width:48px; padding:4px 6px; border-radius:5px; color:#b26545; background:#f7dfd2; font-size:10px; text-align:center; }.attention-empty { padding:32px 0; color:#aa958a; font-size:12px; text-align:center; }
</style>
