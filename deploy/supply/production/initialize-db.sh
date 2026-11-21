#!/usr/bin/env bash
# First installation only. Supply two trusted, single-database SQL streams.
set -euo pipefail
umask 077
cd /opt/kcm-supply
exec 9>release.lock
flock -w 30 9
if [[ -s database.ready ]]; then echo '独立数据库已经初始化。'; exit 0; fi
[[ $# == 2 && -s $1 && -s $2 ]]
gzip -t "$1" "$2"
set -a
source .env
set +a
export RELEASE=bootstrap
docker compose up -d --wait --wait-timeout 180 mysql redis
sql() {
    docker compose exec -T mysql sh -c 'MYSQL_PWD="$MYSQL_ROOT_PASSWORD" exec mysql -uroot --default-character-set=utf8mb4 --batch --skip-column-names "$@"' sh "$@"
}
count=$(sql -e "SELECT COUNT(*) FROM information_schema.schemata WHERE schema_name IN ('supply','supply_flow')")
[[ $count == 0 ]] || { echo '检测到已有数据库。请核对首次导入记录，已停止以保护数据。' >&2; exit 1; }
[[ $APP_DB_PASSWORD =~ ^[a-f0-9]{64}$ ]]
sql <<SQL
CREATE DATABASE supply CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
CREATE DATABASE supply_flow CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
CREATE USER 'supply'@'%' IDENTIFIED BY '$APP_DB_PASSWORD';
GRANT ALL ON supply.* TO 'supply'@'%';
GRANT ALL ON supply_flow.* TO 'supply'@'%';
SQL
gzip -dc "$1" | sql supply
gzip -dc "$2" | sql supply_flow
# Fresh installation credentials are generated on the server, never in Actions.
admin=$(openssl rand -hex 20)
printf '%s\n' "$admin" > initial-admin
sql supply <<SQL
UPDATE base_user SET f_enabled_mark=0 WHERE f_account <> 'admin';
UPDATE base_user SET f_secretkey=LOWER(HEX(RANDOM_BYTES(16))) WHERE f_account='admin';
UPDATE base_user SET f_enabled_mark=1, f_password=LOWER(MD5(CONCAT(LOWER(MD5('$admin')),LOWER(f_secretkey)))) WHERE f_account='admin';
SQL
[[ $(sql supply -e "SELECT COUNT(*) FROM base_user WHERE f_account='admin' AND f_enabled_mark=1") == 1 ]]
[[ $(sql supply -e "SELECT COUNT(*) FROM base_system WHERE f_en_code='kcgSupply'") == 1 ]]
sql supply_flow -e 'SELECT COUNT(*) FROM act_re_procdef' >/dev/null
date -u +'%FT%TZ' > database.ready
