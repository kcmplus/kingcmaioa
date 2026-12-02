#!/usr/bin/env bash
# Root-owned server entry. Sudo only allows this script; SSH supplies one command string.
set -euo pipefail
umask 077
export PATH=/usr/sbin:/usr/bin:/sbin:/bin
cd /opt/kcm-supply
services=(gateway backend workflow preview)
prefix=docker.cnb.cool/kcm2026/kingcmaioa
[[ $# == 1 ]] || exit 64
if [[ $1 == check ]]; then
    test -s host-database.ready && test -r site-check.py || exit 1
    RELEASE=preflight docker compose -f compose.yaml config --quiet
    echo "kcm-deploy ready"
    exit 0
fi
if [[ ! $1 =~ ^deploy\ (v[A-Za-z0-9_.-]{0,127})\ ([a-f0-9]{40})$ ]]; then
    exit 64
fi
tag=${BASH_REMATCH[1]}
revision=${BASH_REMATCH[2]}
test -s host-database.ready
exec 9>release.lock
flock -w 600 9
mkdir -p cnb-releases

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
    local directory=$1
    read -r _ RELEASE < "$directory/version" || return 1
    export RELEASE COMPOSE_FILE="$PWD/compose.yaml:$directory/images.yaml"
    docker compose up -d --no-deps --pull never "${services[@]}" && healthy || return 1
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
# Import the actual running images before the first CNB rollout, including GHCR images.
if [[ ! -L cnb-current ]]; then
    read -r _ previous < active
    [[ $previous =~ ^[a-f0-9]{40}$ ]]
    baseline=$(mktemp -d "$PWD/cnb-releases/baseline.XXXXXXXX")
    printf 'github %s\n' "$previous" > "$baseline/version"
    echo services: > "$baseline/images.yaml"
    for service in "${services[@]}"; do
        container="kcm-supply-$service-1"
        id=$(docker inspect -f '{{.Image}}' "$container")
        ref=$(docker inspect -f '{{.Config.Image}}' "$container")
        [[ $(docker image inspect -f '{{.Id}}' "$ref") == "$id" ]]
        [[ $(docker image inspect -f '{{index .Config.Labels "org.opencontainers.image.revision"}}' "$id") == "$previous" ]]
        printf '  %s:\n    image: "%s"\n' "$service" "$ref" >> "$baseline/images.yaml"
    done
    ln -s "$baseline" cnb-current
fi
previous_dir=$(readlink -f cnb-current)
if [[ -e cnb-pending ]]; then
    activate "$previous_dir" || { echo '上次中断，恢复已记录版本失败' >&2; exit 1; }
    rm -f cnb-pending
fi

next=$(mktemp -d "$PWD/cnb-releases/release.XXXXXXXX")
printf '%s %s\n' "$tag" "$revision" > "$next/version"
echo services: > "$next/images.yaml"
export DOCKER_CONFIG
DOCKER_CONFIG=$(mktemp -d)
rollback=false
finish() {
    local status=$?
    trap - EXIT HUP INT TERM
    rm -rf "$DOCKER_CONFIG"
    if $rollback; then
        local recovery_dir
        recovery_dir=$(readlink -f cnb-current)
        if activate "$recovery_dir"; then
            rm -f cnb-pending
            echo "已恢复到 $(cat "$recovery_dir/version")" >&2
        else
            echo '回滚健康检查失败，保留恢复标记' >&2
        fi
        status=1
    fi
    exit "$status"
}
trap finish EXIT
trap 'exit 1' HUP INT TERM
for service in "${services[@]}"; do
    IFS=' ' read -r name digest ticket extra
    [[ $name == "$service" && -z $extra && $digest =~ ^sha256:[a-f0-9]{64}$ && $ticket =~ ^[A-Za-z0-9._~+/=-]+$ ]]
    printf '{"auths":{"docker.cnb.cool":{"registrytoken":"%s"}}}\n' "$ticket" > "$DOCKER_CONFIG/config.json"
    unset ticket
    ref="$prefix/$service@$digest"
    timeout 25m docker pull --platform linux/amd64 "$ref"
    [[ $(docker image inspect -f '{{index .Config.Labels "org.opencontainers.image.revision"}}' "$ref") == "$revision" ]]
    [[ $(docker image inspect -f '{{index .Config.Labels "org.opencontainers.image.source"}}' "$ref") == 'https://cnb.cool/kcm2026/kingcmaioa' ]]
    printf '  %s:\n    image: "%s"\n' "$service" "$ref" >> "$next/images.yaml"
done
RELEASE=$revision docker compose -f compose.yaml -f "$next/images.yaml" config --quiet
touch cnb-pending
rollback=true
activate "$next"
ln -s "$next" "$next/current.link"
mv -Tf "$next/current.link" cnb-current
rollback=false
rm -f cnb-pending
echo "已部署 $tag ($revision)"
