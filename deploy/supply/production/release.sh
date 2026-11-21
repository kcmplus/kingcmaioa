#!/usr/bin/env bash
# Installed root-owned on the host. The deployment key can only invoke this command.
set -euo pipefail
umask 077
cd /opt/kcm-supply
read -r run_number revision operation service batch digest piece extra <<< "${SSH_ORIGINAL_COMMAND:-}"
[[ $run_number =~ ^[1-9][0-9]{0,12}$ && $revision =~ ^[0-9a-f]{40}$ && -z $extra ]] || exit 64
if [[ $operation == part ]]; then
    [[ $service =~ ^(gateway|backend|workflow|preview)$ && $batch =~ ^transfer-[a-z0-9_]{8}$ ]] || exit 64
    [[ $digest =~ ^sha256:[a-f0-9]{64}$ && $piece =~ ^[0-9]{1,5}$ ]] || exit 64
    exec timeout 5m python3 /opt/kcm-supply/cache-image.py part "$run_number" "$revision" "$service" "$batch" "$digest" "$piece"
fi
[[ -z $batch && -z $digest && -z $piece ]] || exit 64
case "$operation/$service" in
    /|cache/gateway|cache/backend|cache/workflow|cache/preview) ;;
    *) exit 64 ;;
esac
IFS= read -r actor
IFS= read -r token
[[ $token =~ ^[a-zA-Z0-9._-]+$ ]] || exit 64
[[ $actor =~ ^[a-zA-Z0-9_-]+(\[bot\])?$ ]] || exit 64
exec 9>release.lock
flock -w 600 9
previous=''
last_run=0
if [[ -f active ]]; then
    read -r last_run previous < active
    [[ $last_run =~ ^[1-9][0-9]{0,12}$ && $previous =~ ^[a-f0-9]{40}$ ]] || exit 1
fi
# Confirm the release against GitHub after acquiring the host lock.
head_sha=$(printf 'header = "Authorization: Bearer %s"\n' "$token" |
    curl --config - -fsS --max-time 20 https://api.github.com/repos/kcmplus/kingcmaioa/git/ref/heads/main |
    python3 -c 'import json,sys; print(json.load(sys.stdin)["object"]["sha"])')
[[ $revision == "$head_sha" ]] || { echo '该版本不是当前 main 提交。' >&2; exit 1; }
[[ -s host-database.ready ]] || { echo '宝塔主库和流程库尚未通过连接检查。' >&2; exit 1; }
export DOCKER_CONFIG
DOCKER_CONFIG=$(mktemp -d)
trap 'rm -rf "$DOCKER_CONFIG"' EXIT
printf '%s\n' "$token" | docker login ghcr.io -u "$actor" --password-stdin >/dev/null
unset token
if [[ $operation == cache ]]; then
    timeout 90m python3 /opt/kcm-supply/cache-image.py "$service" "$revision" "$run_number"
    exit
fi
export RELEASE=$revision
services=(workflow backend preview gateway)
for attempt in 1 2 3; do
    if docker compose pull --quiet "${services[@]}"; then break; fi
    (( attempt < 3 )) || exit 1
    sleep 10
done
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
proxy_dir=/www/server/panel/vhost/nginx/extension/kcm.chunpat.cc
proxy_file=$proxy_dir/kcm-supply.conf
nginx=/www/server/nginx/sbin/nginx
installed_proxy=false
connect_site() {
    if [[ -f $proxy_file ]]; then cmp -s proxy.conf "$proxy_file"; return; fi
    grep -Eq '^[[:space:]]*server_name[[:space:]]+kcm[.]dinglh[.]cn;' /www/server/panel/vhost/nginx/kcm.chunpat.cc.conf || return 1
    install -m 644 proxy.conf "$proxy_file" || return 1
    installed_proxy=true
    "$nginx" -t && "$nginx" -s reload
}
activate() {
    docker compose up -d --pull never "${services[@]}" && healthy && connect_site || return 1
    for _ in {1..6}; do
        if [[ $(curl --resolve kcm.dinglh.cn:443:127.0.0.1 -fsS --max-time 10 https://kcm.dinglh.cn/kcm-release.txt) == "$RELEASE" ]]; then
            python3 - <<'PYTHON'
import runpy
checks = runpy.run_path("/opt/kcm-supply/site-check.py")
for check in ("frontend", "login"):
    print(checks[check]("https://kcm.dinglh.cn/kingcmaioa_app_kcgSupply/home"))
PYTHON
            return $?
        fi
        sleep 2
    done
    return 1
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
    if "$installed_proxy"; then
        rm -f "$proxy_file"
        "$nginx" -t && "$nginx" -s reload
    fi
    docker compose stop "${services[@]}"
fi
exit 1
