import { createRouter, createWebHistory } from 'vue-router';
import { getKingcmaioaAppEnCode } from '@/utils/utils'
let VITE_BASE = import.meta.env.VITE_APP_BASE || '/';
const appEnCode = getKingcmaioaAppEnCode()
if (appEnCode) {
  VITE_BASE = `${VITE_BASE}kingcmaioa_app_${appEnCode}`;
}

const vueRouter = createRouter({
  history: createWebHistory(VITE_BASE),
  routes: []
})

export default vueRouter;
