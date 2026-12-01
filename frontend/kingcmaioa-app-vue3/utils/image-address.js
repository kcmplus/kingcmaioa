// Both clients keep the stable application path in forms and cache signed display URLs only in memory.
const imagePrefix = '/api/file/Image/annexpic/';

export function createImageAddresses(loadBatch) {
  let activeSession;
  const cache = new Map();
  function selectSession(session) {
    if (activeSession !== session) {
      activeSession = session;
      cache.clear();
    }
  }

  async function prepare(paths, session) {
    selectSession(session);
    if (!session) return;
    const missing = [...new Set(paths)].filter(path => typeof path === 'string' && path.startsWith(imagePrefix)
      && !path.includes('?') && !(cache.get(path)?.until > Date.now()));
    for (let i = 0; i < missing.length; i += 100) {
      const batch = missing.slice(i, i + 100);
      try {
        const urls = await loadBatch(batch);
        if (session !== activeSession) return;
        for (const path of batch) {
          if (cache.size >= 512) cache.delete(cache.keys().next().value);
          cache.set(path, { url: urls?.[path], until: Date.now() + 30000 });
        }
      } catch {
        // The authenticated image endpoint can also serve the same path directly.
        return;
      }
    }
  }

  function address(path, base, securityKey, redirect, session) {
    selectSession(session);
    if (!path || typeof path !== 'string') return '';
    const value = path.trim();
    if (/^(?:https?:|blob:|data:image\/|file:|wxfile:|\/\/)/i.test(value)) return value;
    if (/^[a-z][a-z\d+.\-]*:|\\|[\u0000-\u001f]/i.test(value)) return '';
    const cached = cache.get(value);
    if (cached?.until > Date.now() && /^https:\/\//i.test(cached.url || '')) return cached.url;
    const url = base.replace(/\/$/, '') + '/' + value.replace(/^\//, '');
    if (!securityKey) return url;
    return url + (url.includes('?') ? '&' : '?') + 's=' + encodeURIComponent(securityKey) + (redirect ? '' : '&t=t');
  }

  return { address, prepare };
}
