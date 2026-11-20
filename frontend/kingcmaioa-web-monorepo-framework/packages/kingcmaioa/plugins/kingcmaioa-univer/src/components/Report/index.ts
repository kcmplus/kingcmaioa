import { App, createApp, h } from 'vue';

import { createPinia } from 'pinia';

import { setupGlobDirectives } from '../../directives';
import KingcmaioaUniver from './Design/index.vue';
import KingcmaioaUniverCellEchart from './Design/univer/components/Echart/cell.vue';
import KingcmaioaUniverFloatEchartVM from './Design/univer/components/Echart/floatVM.vue';
import KingcmaioaUniverPrint from './Print/Render/index.vue';

const pinia = createPinia();

const app = createApp(h('div'));

app.use(pinia);
setupGlobDirectives(app);

KingcmaioaUniver.install = (app: App) => app.component(KingcmaioaUniver.name as string, KingcmaioaUniver);
KingcmaioaUniverPrint.install = (app: App) => app.component(KingcmaioaUniverPrint.name as string, KingcmaioaUniverPrint);
KingcmaioaUniverFloatEchartVM.install = (app: App) => app.component(KingcmaioaUniverFloatEchartVM.name as string, KingcmaioaUniverFloatEchartVM);
KingcmaioaUniverCellEchart.install = (app: App) => app.component(KingcmaioaUniverCellEchart.name as string, KingcmaioaUniverCellEchart);

export { KingcmaioaUniver, KingcmaioaUniverCellEchart, KingcmaioaUniverFloatEchartVM, KingcmaioaUniverPrint };

export default {
  install(app: App) {
    app.component(KingcmaioaUniver.name as string, KingcmaioaUniver);
    app.component(KingcmaioaUniverPrint.name as string, KingcmaioaUniverPrint);
    app.component(KingcmaioaUniverFloatEchartVM.name as string, KingcmaioaUniverFloatEchartVM);
    app.component(KingcmaioaUniverCellEchart.name as string, KingcmaioaUniverCellEchart);
  },
};
