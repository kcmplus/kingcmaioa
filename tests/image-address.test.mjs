import assert from 'node:assert/strict';
import test from 'node:test';
import { createImageAddresses } from '../frontend/kingcmaioa-app-vue3/utils/image-address.js';

const prefix = '/api/file/Image/annexpic/';
const base = 'https://app.example.com';
const signed = 'https://cdn.example.com/photo.jpg?sign=example';

test('mixed lists use signed copies and keep application tickets on the application origin', async () => {
  const batches = [];
  const { address, prepare } = createImageAddresses(async paths => {
    batches.push(paths);
    return { [prefix + '0']: signed };
  });
  const paths = Array.from({ length: 101 }, (_, i) => prefix + i);
  await prepare([...paths, ...paths, signed], 'alice');
  assert.deepEqual(batches.map(batch => batch.length), [100, 1]);
  assert.equal(address(paths[0], base, 't+/', false, 'alice'), signed);
  assert.equal(address(paths[1], base, 't+/', false, 'alice'), base + paths[1] + '?s=t%2B%2F&t=t');
  assert.equal(address(signed, base, 'ticket', true, 'alice'), signed);
  assert.equal(address(paths[0], base, '', true, 'bob'), base + paths[0]);
});

test('failed or stale resolutions preserve authenticated access', async () => {
  let finish;
  const { address, prepare } = createImageAddresses(() => new Promise(resolve => { finish = resolve; }));
  const path = prefix + 'test.png';
  const pending = prepare([path], 'alice');
  address(path, base, '', false, 'bob');
  finish({ [path]: signed });
  await pending;
  assert.equal(address(path, base, 'bob-ticket', true, 'bob'), base + path + '?s=bob-ticket');
  const failed = createImageAddresses(async () => { throw Error('offline'); });
  await failed.prepare([path], 'alice');
  assert.equal(failed.address(path, base, 'key', true, 'alice'), base + path + '?s=key');
  assert.equal(failed.address('javascript:void(0)', base, 'key', true, 'alice'), '');
});
