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
container=
redis_container=
cleanup() {
    if [ -n "$container" ]; then docker rm -f "$container" >/dev/null; fi
    if [ -n "$redis_container" ]; then docker rm -f "$redis_container" >/dev/null; fi
    rm -rf "$context"
}
trap cleanup EXIT
case "$service" in
    gateway)
        cd frontend/kingcmaioa-web-monorepo-framework
        pnpm install --frozen-lockfile
        pnpm run build:main
        dist=apps/kingcmaioa-web-apps-main/dist
        test -s "$dist/index.html"
        test -s "$dist/_app.config.js"
        cp -R "$dist" "$context/web"
        git -C "$root" rev-parse HEAD > "$context/web/kcm-release.txt"
        cp "$root/deploy/supply/default.conf" "$context/"
        ;;
    backend)
        cp deploy/supply/production/backend.properties "$context/deploy.properties"
        sh tools/build-kcg-backend.sh main
        cp backend/kingcmaioa-java-boot/kingcmaioa-admin/target/kingcmaioa-admin-*.jar "$context/app.jar"
        # Verify the packaged application too, including vendored libraries.
        python3 - "$context/app.jar" <<'PYTHON'
import io
import sys
import zipfile

with zipfile.ZipFile(sys.argv[1]) as jar:
    for path in jar.namelist():
        if path.startswith("BOOT-INF/lib/kingcmaioa-") and path.endswith(".jar"):
            with zipfile.ZipFile(io.BytesIO(jar.read(path))) as library:
                for entry in library.namelist():
                    if entry.endswith(".class"):
                        content = library.read(entry)
                        if any(name in content for name in (b"SuperPassTokenGranter", b"matchPrintSensitive")):
                            sys.exit(f"Authentication regression in {path}: {entry}")
PYTHON
        ;;
    workflow)
        cp deploy/supply/production/workflow.properties "$context/deploy.properties"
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
source_url=${GITHUB_SERVER_URL:-https://github.com}/${GITHUB_REPOSITORY:-kcmplus/kingcmaioa}
if [ -n "${CNB_REPO_SLUG:-}" ]; then source_url="https://cnb.cool/$CNB_REPO_SLUG"; fi
docker build --target "$service" -f "$root/deploy/supply/Dockerfile" \
    --label "org.opencontainers.image.revision=$(git -C "$root" rev-parse HEAD)" \
    --label "org.opencontainers.image.source=$source_url" \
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
        # 共用网络空间，Redis 仅供本次预览容器访问。
        redis_container=$(docker run -d redis:7-alpine redis-server --bind 127.0.0.1)
        container=$(docker run -d --network "container:$redis_container" -e KK_SPRING_REDISSON_PASSWORD= "$image")
        if ! docker exec "$redis_container" sh -ec '
            for attempt in $(seq 1 45); do
                if wget -q -T 3 -O /dev/null http://127.0.0.1:30090/FileServer/actuator/info; then exit 0; fi
                sleep 2
            done
            exit 1
        '; then
            docker logs --tail 60 "$container" >&2
            exit 1
        fi
        docker exec "$container" soffice --version
        ;;
    *)
        docker run --rm --entrypoint sh "$image" -ec 'test -s /app/app.jar && java -version'
        ;;
esac
