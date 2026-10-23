const mysql = require(process.env.TEMP + '/cjstest/node_modules/mysql2/promise');

(async () => {
  const c = await mysql.createConnection({
    host: '1.117.204.44',
    port: 3309,
    user: 'kingcmaioa_v7',
    password: 'DeDekW8ccw3kCbNm',
    database: 'kingcmaioa_v7',
    connectTimeout: 10000,
  });
  const [rows] = await c.query(
    "SELECT f_account, f_password, f_secretkey, LENGTH(f_password) len FROM base_user WHERE f_account = ?",
    ['admin'],
  );
  console.log(JSON.stringify(rows, null, 2));
  const [cnt] = await c.query('SELECT COUNT(*) AS c FROM mt_kcg_product');
  console.log('productCount', cnt);
  await c.end();
})().catch((e) => {
  console.error(e.message);
  process.exit(1);
});
