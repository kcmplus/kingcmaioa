import { createApp } from 'vue';

import { setupGlobDirectives } from '@/directives';
import { createPinia } from 'pinia';

import App from './App.vue';

import 'ant-design-vue/dist/reset.css';

const pinia = createPinia();

const app = createApp(App);

app.use(pinia);
setupGlobDirectives(app);

app.mount('#app');
