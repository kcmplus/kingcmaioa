import { getScriptFunc } from '@kingcmaioa/utils';

export function getBtnDisabled(parameter, o) {
  if (!o?.event?.enableFunc) return false;
  const func: any = getScriptFunc(o.event?.enableFunc);
  return (func && !func(parameter)) || false;
}
