#!/usr/bin/env bash
set -euo pipefail
umask 077
[[ ${CNB_EVENT:-} == tag_deploy.production && ${CNB_REPO_SLUG_LOWERCASE:-} == kcm2026/kingcmaioa ]]
[[ ${CNB_BRANCH:-} =~ ^v[A-Za-z0-9_.-]{0,127}$ ]]
[[ ${DEPLOY_USER:?} == kcm-deploy && ${DEPLOY_HOST:?} == 1.117.204.44 && ${DEPLOY_PORT:-22} == 22 ]]
revision=$(git rev-parse 'HEAD^{commit}')
key=$(mktemp)
trap 'rm -f "$key"' EXIT
printf '%s\n' "${DEPLOY_SSH_PRIVATE_KEY:?}" | tr -d '\r' > "$key"
unset DEPLOY_SSH_PRIVATE_KEY
ssh-keygen -y -P '' -f "$key" >/dev/null
ssh_args=(-T -p 22 -i "$key" -o IdentitiesOnly=yes -o BatchMode=yes -o ConnectTimeout=15
    -o ServerAliveInterval=20 -o ServerAliveCountMax=5 -o StrictHostKeyChecking=yes
    -o UserKnownHostsFile=deploy/supply/production/known_hosts kcm-deploy@1.117.204.44)
ssh "${ssh_args[@]}" check </dev/null
python3 deploy/supply/production/cnb-pull-tickets.py "$CNB_BRANCH" "$revision" |
    ssh "${ssh_args[@]}" "deploy $CNB_BRANCH $revision"
