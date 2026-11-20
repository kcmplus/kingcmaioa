#!/bin/sh
set -eu

usage() {
    echo '用法: sh tools/build-kcg-backend.sh [main|workflow|report]（默认 main）'
}

[ "$#" -le 1 ] || { usage >&2; exit 2; }
cd "$(dirname "$0")/.."

build() {
    mvn -B -ntp -s "$PWD/.mvn/settings-central.xml" "$@"
}

case ${1-main} in
    main)
        service=backend/kingcmaioa-java-boot
        admin=kingcmaioa-admin
        start_class=KingcmaioaAdminApplication
        library=kingcmaioa-example-biz
        if [ ! -f "$service/kingcmaioa-example/.vendor-source" ]; then
            echo '缺少 .vendor-source，无法从当前工作区构建 KCG 业务模块。' >&2
            exit 1
        fi
        build -pl ":$admin" -am clean verify
        test -f "$service/kingcmaioa-example/$library/target/classes/com/kingcmaioa/service/impl/KcgPurchaseServiceImpl.class"
        ;;
    workflow|report)
        if [ "$1" = workflow ]; then
            service=backend/kingcmaioa-workflow
            admin=kingcmaioa-workflow-admin
            start_class=KingcmaioaFlowableApplication
            library=kingcmaioa-workflow-flowable
        else
            service=backend/kingcmaioa-java-datareport-univer
            admin=kingcmaioa-datareport-univer-admin
            start_class=ReportUniverApplication
            library=kingcmaioa-datareport-univer-controller
            build -pl :kingcmaioa-common-security,:kingcmaioa-common-swagger,:kingcmaioa-common-file -am clean install
        fi
        build -f "$service-core/pom.xml" clean install
        build -f "$service/pom.xml" clean verify
        ;;
    -h|--help) usage; exit 0 ;;
    *) usage >&2; exit 2 ;;
esac

set -- "$service/$admin/target/$admin"-*.jar
if [ "$#" -ne 1 ] || [ ! -f "$1" ]; then
    echo "无法确定 $service/$admin/target 中的服务 JAR。" >&2
    exit 1
fi
jar tf "$1" | grep -Fx "BOOT-INF/classes/com/kingcmaioa/$start_class.class"
jar tf "$1" | grep -E "^BOOT-INF/lib/${library}-[^/]+[.]jar$"
printf '已验证运行包 %s\n' "$1"
