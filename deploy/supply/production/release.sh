#!/usr/bin/env bash
# Installed root-owned on the host. The deployment key can only invoke this command.
set -euo pipefail
umask 077
cd /opt/kcm-supply
read -r run_number revision extra <<< "${SSH_ORIGINAL_COMMAND:-}"
[[ $run_number =~ ^[1-9][0-9]{0,12}$ && $revision =~ ^[0-9a-f]{40}$ && -z $extra ]] || exit 64
IFS= read -r actor
[[ $actor =~ ^[a-zA-Z0-9_-]+(\[bot\])?$ ]] || exit 64
exec 9>release.lock
flock -w 600 9
previous=''
last_run=0
if [[ -f active ]]; then read -r last_run previous < active; fi
(( run_number >= last_run )) || { echo '该版本已被更新的部署取代。' >&2; exit 1; }
[[ -s database.ready ]] || { echo '独立数据库尚未完成初始化。' >&2; exit 1; }
export DOCKER_CONFIG
DOCKER_CONFIG=$(mktemp -d)
trap 'rm -rf "$DOCKER_CONFIG"' EXIT
docker login ghcr.io -u "$actor" --password-stdin >/dev/null
export RELEASE=$revision
services=(workflow backend preview gateway)
docker compose pull "${services[@]}"
for service in "${services[@]}"; do
    image="ghcr.io/kcmplus/kingcmaioa/$service:$RELEASE"
    [[ $(docker image inspect --format '{{index .Config.Labels "org.opencontainers.image.revision"}}' "$image") == "$RELEASE" ]]
done
probe() {
    local base=http://127.0.0.1:18081
    [[ $(curl -fsS --max-time 6 "$base/kcm-release.txt") == "$RELEASE" ]] &&
        curl -fsS --max-time 6 "$base/api/oauth/getLoginConfig" | python3 -c 'import json,sys; d=json.load(sys.stdin);sys.exit(not(d.get("code")==200 and "isTenant" in d.get("data",{})))' &&
        curl -fsS --max-time 6 "$base/FileServer/actuator/info" | python3 -c 'import json,sys;sys.exit(not isinstance(json.load(sys.stdin),dict))' &&
        docker compose exec -T gateway wget -q -T 8 -O - http://workflow:31000/api/Flow/definition/list |
            python3 -c 'import json,sys;d=json.load(sys.stdin);sys.exit(not(d.get("success") is True and isinstance(d.get("data"),list)))'
}
healthy() {
    for ((i=0; i<60; i++)); do
        if probe >/dev/null 2>&1; then return 0; fi
        sleep 5
    done
    return 1
}
activate() {
    docker compose up -d --pull never "${services[@]}" && healthy &&
        [[ $(curl --resolve kcm.dinglh.cn:443:127.0.0.1 -fsS --max-time 10 https://kcm.dinglh.cn/kcm-release.txt) == "$RELEASE" ]]
}
if activate; then
    printf '%s %s\n' "$run_number" "$RELEASE" > active.next
    mv active.next active
    echo "已上线 $RELEASE"
    exit 0
fi
docker compose ps >&2
if [[ -n $previous ]]; then
    export RELEASE=$previous
    activate || { echo '恢复上一版本失败。' >&2; exit 1; }
    echo "已恢复 $previous" >&2
else
    docker compose stop "${services[@]}"
fi
exit 1
