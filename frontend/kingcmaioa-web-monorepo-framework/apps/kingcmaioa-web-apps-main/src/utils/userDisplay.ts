import { getUserInfoList } from '#/api/permission/user';

/** 从「姓名/账号」中取姓名；无斜杠则原样返回 */
export function getUserDisplayName(item?: { fullName?: string; realName?: string; userName?: string } | string | null) {
  if (item == null || item === '') return '';
  if (typeof item === 'string') {
    const i = item.indexOf('/');
    return i > 0 ? item.slice(0, i) : item;
  }
  if (item.realName) return String(item.realName);
  if (item.userName) return String(item.userName);
  const fullName = item.fullName || '';
  const i = fullName.indexOf('/');
  return i > 0 ? fullName.slice(0, i) : fullName;
}

export function normalizeUserOption(item: any) {
  if (!item) return item;
  return {
    ...item,
    displayName: getUserDisplayName(item),
  };
}

const userInfoCache = new Map<string, any>();
const pending = new Map<string, Promise<any>>();

/** 按用户 id 批量取用户信息（带内存缓存） */
export async function resolveUsersByIds(ids: string[]) {
  const uniq = [...new Set((ids || []).filter((id) => id && id !== '@userId'))];
  const missing = uniq.filter((id) => !userInfoCache.has(id));
  if (missing.length) {
    const key = missing.slice().sort().join(',');
    let task = pending.get(key);
    if (!task) {
      task = getUserInfoList(missing)
        .then((res) => {
          const list = res?.data?.list || res?.data || [];
          (Array.isArray(list) ? list : []).forEach((u: any) => {
            if (u?.id) userInfoCache.set(u.id, normalizeUserOption(u));
          });
        })
        .finally(() => pending.delete(key));
      pending.set(key, task);
    }
    await task;
  }
  return uniq.map((id) => userInfoCache.get(id)).filter(Boolean);
}

function looksLikeUserId(token: string) {
  // 雪花 id / uuid；排除「姓名/账号」展示文案
  if (!token || token.includes('/')) return false;
  if (token === '@userId') return true;
  return /^[0-9a-fA-F-]{16,}$/.test(token) || /^\d{15,}$/.test(token);
}

export function parseUserIdTokens(val: any): string[] {
  if (val == null || val === '') return [];
  if (Array.isArray(val)) {
    return val
      .flatMap((v) => (Array.isArray(v) ? v : [v]))
      .map((v) => String(v).trim())
      .filter((t) => looksLikeUserId(t));
  }
  const s = String(val).trim();
  if (!s) return [];
  if (s.startsWith('[')) {
    try {
      const arr = JSON.parse(s);
      if (Array.isArray(arr)) return arr.map((v) => String(v).trim()).filter((t) => looksLikeUserId(t));
    } catch {
      /* ignore */
    }
  }
  if (/[;,，]/.test(s)) return s.split(/[;,，]/).map((t) => t.trim()).filter((t) => looksLikeUserId(t));
  return looksLikeUserId(s) ? [s] : [];
}
