import type { RangePreset } from './types';

export function resolveRange(preset: RangePreset, custom?: [number, number] | null): { start: number; end: number } {
  const end = new Date();
  end.setHours(23, 59, 59, 999);
  const start = new Date(end);

  if (preset === 'custom' && custom && custom[0] && custom[1]) {
    return { start: custom[0], end: custom[1] };
  }
  if (preset === '7d') {
    start.setDate(start.getDate() - 6);
  } else if (preset === 'month') {
    start.setDate(1);
  } else if (preset === 'quarter') {
    const q = Math.floor(start.getMonth() / 3);
    start.setMonth(q * 3, 1);
  } else {
    // 30d default
    start.setDate(start.getDate() - 29);
  }
  start.setHours(0, 0, 0, 0);
  return { start: start.getTime(), end: end.getTime() };
}
