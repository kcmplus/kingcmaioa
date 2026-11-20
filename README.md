# KingCMAI OA

## 构建 KCG 主后端

在项目根目录执行下面的命令。Docker 镜像提供 Maven 3.9 和 JDK 21，命名卷保存下载的 Maven 依赖，首次构建可以使用空缓存。

```sh
docker run --rm \
  -v "$PWD:/workspace" -w /workspace \
  -v kcg-build-m2:/root/.m2/repository \
  maven:3.9-eclipse-temurin-21 sh tools/build-kcg-backend.sh
```

本机已有 Maven 3.9 和 JDK 21 时，也可直接运行同一脚本。

```sh
sh tools/build-kcg-backend.sh
```

根目录的 Maven 工程会一起构建主服务依赖的仓内模块，公共依赖从 Maven Central 下载。KCG 业务源码位于 `kingcmaioa-java-boot/kingcmaioa-example/`，该目录中的 `.vendor-source` 标记启用源码构建。完成后，主服务 JAR 位于 `kingcmaioa-java-boot/kingcmaioa-admin/target/kingcmaioa-admin-7.0.0-RELEASE.jar`。

GitHub Actions 在涉及主后端的拉取请求中运行同一脚本，也支持在 Actions 页面手动运行“KCG 主后端构建”。

## 安装

- [数据库安装说明](kingcmaioa-database/安装说明.md)
- [Java 主服务运行与配置](kingcmaioa-java-boot/README.md)
