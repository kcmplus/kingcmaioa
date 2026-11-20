import type { App } from 'vue';
import { Button } from './Button';
import { BasicHelp, BasicCaption } from '@/components/Basic';
import { KingcmaioaSelect } from '@/components/Kingcmaioa/Select';
import { KingcmaioaEmpty } from '@/components/Kingcmaioa/Empty';
import { Input, Layout, InputNumber, Select, Table, Dropdown, Menu, Form, Tag } from 'ant-design-vue';

export function registerGlobComp(app: App) {
  app
    .use(Input)
    .use(Button)
    .use(Layout)
    .use(BasicHelp)
    .use(BasicCaption)
    .use(KingcmaioaSelect)
    .use(KingcmaioaEmpty)
    .use(InputNumber)
    .use(Select)
    .use(Table)
    .use(Dropdown)
    .use(Menu)
    .use(Form)
    .use(Tag);
}
