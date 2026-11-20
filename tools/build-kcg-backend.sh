#!/bin/sh
set -eu

cd "$(dirname "$0")/.."
if [ ! -f kingcmaioa-java-boot/kingcmaioa-example/.vendor-source ]; then
    echo '缺少 .vendor-source，无法从当前工作区构建 KCG 业务模块。' >&2
    exit 1
fi
exec mvn -B -ntp -s .mvn/settings-central.xml -pl :kingcmaioa-admin -am clean verify
