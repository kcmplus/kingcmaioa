import { App } from 'vue';

import KingcmaioaBpmn from './src/index.vue';

// 定义插件
const KingcmaioaPlugin = {
  install(app: App) {
    // 注册 KingcmaioaBpmn 组件
    app.component(KingcmaioaBpmn.name as string, KingcmaioaBpmn);
  },
};

// 按需导出
export { KingcmaioaBpmn };

// 默认导出插件
export default KingcmaioaPlugin;
