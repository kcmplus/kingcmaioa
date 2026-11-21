#!/bin/sh
# 在已检出的源码上构建，只将该服务的运行产物传给 Docker。
set -eu
if [ "$#" -ne 2 ]; then
    echo "用法: sh tools/build-supply-image.sh gateway|backend|workflow|preview 镜像名" >&2
    exit 2
fi
service=$1
image=$2
cd "$(dirname "$0")/.."
root=$PWD
context=$(mktemp -d)
trap 'rm -rf "$context"' EXIT
case "$service" in
    gateway)
        cd frontend/kingcmaioa-web-monorepo-framework
        pnpm install --frozen-lockfile
        pnpm run build:main
        dist=apps/kingcmaioa-web-apps-main/dist
        test -s "$dist/index.html"
        test -s "$dist/_app.config.js"
        cp -R "$dist" "$context/web"
        cp "$root/deploy/supply/default.conf" "$context/"
        ;;
    backend)
        sh tools/build-kcg-backend.sh main
        cp backend/kingcmaioa-java-boot/kingcmaioa-admin/target/kingcmaioa-admin-*.jar "$context/app.jar"
        ;;
    workflow)
        sh tools/build-kcg-backend.sh workflow
        cp backend/kingcmaioa-workflow/kingcmaioa-workflow-admin/target/kingcmaioa-workflow-admin-*.jar "$context/app.jar"
        ;;
    preview)
        cd backend/kingcmaioa-file-preview
        mvn -B -ntp -pl server -am clean verify
        cp server/target/kkFileView-*.jar "$context/app.jar"
        cp -R server/src/main/config "$context/config"
        ;;
    *)
        echo "未知服务: $service" >&2
        exit 2
        ;;
esac
docker build --target "$service" -f "$root/deploy/supply/Dockerfile" \
    --label "org.opencontainers.image.revision=$(git -C "$root" rev-parse HEAD)" \
    --label "org.opencontainers.image.source=${GITHUB_SERVER_URL:-https://github.com}/${GITHUB_REPOSITORY:-kcmplus/kingcmaioa}" \
    -t "$image" "$context"
case "$service" in
    gateway)
        docker run --rm --entrypoint sh "$image" -ec '
            nginx -t
            nginx
            wget -qO /tmp/home http://127.0.0.1/kingcmaioa_app_kcgSupply/home
            cmp /tmp/home /usr/share/nginx/html/index.html
            wget -S -O /dev/null http://127.0.0.1/ 2>&1 | grep -F "/kingcmaioa_app_kcgSupply/home"
        '
        ;;
    preview)
        docker run --rm --entrypoint sh "$image" -ec 'test -s bin/kkFileView.jar && test -s config/application.properties && soffice --version && java -version'
        ;;
    *)
        docker run --rm --entrypoint sh "$image" -ec 'test -s /app/app.jar && java -version'
        ;;
esac
