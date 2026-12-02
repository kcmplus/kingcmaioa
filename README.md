# KingCMAI OA

KCG 供应链业务运行在 Java 主后端和 Web 主应用中。工作流和 Univer 报表各自生成可单独启动的服务包。

## 根目录

| 目录 | 内容 |
| --- | --- |
| [backend/](backend/) | 11 个 Java 工程，包括主服务、工作流、报表和共享库 |
| [frontend/](frontend/) | 6 个前端工程，包括 PC、移动端、大屏、租户管理和设计器 |
| [business/](business/) | 20 个 KCG 业务包，包括各业务域的交付源码、SQL 和打印模板 |
| [data/](data/) | 平台数据库、安装工具和系统配置种子 SQL |
| [assets/](assets/) | 平台静态资源 |
| [reports/](reports/) | 测试台账、修复记录和评审报告 |
| [tools/](tools/) | 后端构建和交付工具 |

## 构建后端

在仓库根目录运行对应服务的命令。本机需要 JDK 21 和 Maven 3.9，首次构建需要能访问 Maven Central。脚本会先编译所需的仓内组件，再打包并检查启动类和业务模块，最后输出 JAR 路径。

| 服务 | 源码和运行配置 | 从根目录构建 |
| --- | --- | --- |
| KCG 主后端 | [Java 主服务](backend/kingcmaioa-java-boot/README.md) · [KCG 业务源码](backend/kingcmaioa-java-boot/kingcmaioa-example/) | `sh tools/build-kcg-backend.sh main` |
| 工作流 | [工作流服务](backend/kingcmaioa-workflow/README.md) · [Flowable 核心](backend/kingcmaioa-workflow-core/) | `sh tools/build-kcg-backend.sh workflow` |
| Univer 报表 | [报表服务](backend/kingcmaioa-java-datareport-univer/README.md) · [报表核心](backend/kingcmaioa-java-datareport-univer-core/) | `sh tools/build-kcg-backend.sh report` |

省略参数默认构建主后端。主后端通过仓内的 `kingcmaioa-example/.vendor-source` 启用业务源码；工作流和报表会先将各自依赖的仓内组件安装到当前 Maven 本地仓库。这三个默认构建都无需配置原 Maven 私服。

**只安装了 Docker 时**，也可以在仓库根目录执行下列命令。末尾的 `main` 可换成 `workflow` 或 `report`。命名卷复用已下载的依赖，生成的 JAR 会写回工作目录。

```sh
docker run --rm \
  -v "$PWD:/workspace" -w /workspace \
  -v kcg-build-m2:/root/.m2/repository \
  maven:3.9-eclipse-temurin-21 sh tools/build-kcg-backend.sh main
```

涉及后端源码或构建配置的拉取请求会触发三个独立的 CI 任务。也可在 GitHub Actions 手动运行 [KCG 后端构建](.github/workflows/kcg-backend.yml)。本地与 CI 使用同一脚本和产物检查。

## 安装和启动

1. 按[平台数据库安装说明](data/kingcmaioa-database/安装说明.md)选择数据库和数据版本，生成并导入完整 SQL。工作流还需要按[工作流服务说明](backend/kingcmaioa-workflow/README.md)初始化流程库。
2. 按上表的服务文档配置数据库连接、端口和所需的 Redis、静态资源等，再构建要启动的服务。
3. 在仓库根目录执行对应的启动命令。每条命令启动一个服务。

| 服务 | 启动命令 |
| --- | --- |
| KCG 主后端 | `java -jar backend/kingcmaioa-java-boot/kingcmaioa-admin/target/kingcmaioa-admin-*.jar` |
| 工作流 | `java -jar backend/kingcmaioa-workflow/kingcmaioa-workflow-admin/target/kingcmaioa-workflow-admin-*.jar` |
| Univer 报表 | `java -jar backend/kingcmaioa-java-datareport-univer/kingcmaioa-datareport-univer-admin/target/kingcmaioa-datareport-univer-admin-*.jar` |

**已有本地 Docker 环境**的机器可以在仓库根目录运行 `sh deploy-local/start.command`，然后打开 <http://127.0.0.1:18080/>。用 `sh deploy-local/stop.command` 停止。这个本机目录独立于 Git，新克隆的仓库需按上面的安装步骤启动服务。现有环境包含网关、主后端、工作流、MySQL 和 Redis，报表需单独启动。

本机主后端镜像在构建时通过 `COPY app.jar /app/app.jar` 放入运行包。更新 `deploy-local/app.jar` 后，重新执行 `sh deploy-local/start.command` 构建并启用镜像。旧环境若将该 JAR 从 macOS 目录直接挂载进容器，读取运行包阻塞时可能出现首页持续加载。

### 检查本地测试环境

启动后，在仓库根目录执行：

```sh
python3 tools/check-local.py
```

检查会逐项报告 5 个容器、首页引用的 JS/CSS、网关登录配置、MySQL 查询、Redis PING 以及工作流定义查询的结果。全部通过时退出码为 0，任一项失败为 1。命令只读，可在已有 Docker 环境的机器上重复执行。登录入口还会模拟浏览器的语言头，请求当前用户信息并核对未登录响应。实际账号登录和采购操作另做业务验证。

### 运行回归测试

| 运行命令（仓库根目录） | 覆盖内容 |
| --- | --- |
| `python3 -m unittest discover -s tests -v` | 可用性脚本对异常响应、缺失容器和工作流超时的判断及失败退出码 |
| `mvn -s .mvn/settings-central.xml -f backend/kingcmaioa-workflow-core/pom.xml -pl :kingcmaioa-workflow-flowable -am test` | 工作流定义查询、重复部署后的版本、失败部署后的数据，以及连接池清空后的再次查询 |
| `mvn -s .mvn/settings-central.xml -pl :kingcmaioa-example-biz -am test` | 采购金额逐行舍入、费用和折扣汇总，以及收货数量校验和破损、丢件异常登记 |

工作流用例使用 JDK 21、真实 Flowable 引擎和 Hikari 连接池。每条用例独享临时 H2 内存库，可在没有本地 Docker 环境的机器运行。`sh tools/build-kcg-backend.sh workflow` 和对应的后端 CI 构建也会执行这些用例。与实际 MySQL 和 Docker 部署的连通性通过上面的本地可用性检查验证。

采购用例使用 JDK 21，通过采购服务的建单和收货入口执行。测试用模拟数据库和库存服务核对写入内容，可独立运行，也随主后端构建执行。

### 用 CNB 构建和拉取供应链镜像

将 Git 标签推送到 CNB 后，流水线从该标签所指的提交构建 gateway、backend、workflow 和 preview。四个服务全部通过检查后，每个镜像同时发布 Git 标签和完整提交号两个 Docker 标签。在仓库的「云原生构建」可查看发布结果。

例如，发布 CNB 当前 `main` 为 `v1.2.3`（替换为本次实际版本号）：

```sh
git fetch cnb main
git tag -a v1.2.3 cnb/main -m '发布 v1.2.3'
git push cnb refs/tags/v1.2.3
```

标签名须符合 Docker 标签格式，例如 `1.2.3`、`v1.2.3` 或 `v1.2.3-rc.1`。国内服务器可在生产 Compose 使用的环境文件中设置 `SUPPLY_IMAGE_PREFIX=docker.cnb.cool/kcm2026/kingcmaioa` 和 `RELEASE=v1.2.3`。私有仓库先用具有制品读取权限的账号执行 `docker login docker.cnb.cool`。在已有生产环境变量的部署目录执行以下命令，即可预拉取该版本。

```sh
docker compose pull gateway backend workflow preview
```

### 从 CNB 标签页面上线

从包含 `.cnb/tag_deploy.yml` 的提交创建 `v*` 标签，等待四个镜像发布成功。在该标签的「部署 → production」点击「部署到生产」。部署步骤单独导入 `kcm2026/kingcmaioa-secrets/production/ssh.yml`，使用受限的 `kcm-deploy` SSH 账号和已固定的服务器主机公钥。服务器收到四份短期只读镜像票据；数据库、Redis 和签名配置继续使用主机的生产环境文件。

发布时在服务器上锁定发布操作，按摘要拉取四个镜像并核对源码仓库和提交号，再更新容器。网关、登录、文件预览、工作流及 HTTPS 检查通过后，`/opt/kcm-supply/cnb-current/version` 记录成功上线的标签和提交。失败时使用本地保存的上一组镜像恢复；在标签页面重新选择先前成功的版本也可手动回滚。

### 用 GitHub Actions 构建供应链镜像

在 GitHub 的 **Actions → 供应链 Docker 镜像** 查看构建。推送到 `main` 或 `codex/**` 的相关源码变更会从头构建并检查四个 Linux amd64 镜像。也可以用 **Run workflow** 指定分支验证。

推送涉及构建或部署的变更到 `main` 后，Actions 自动构建并验证镜像，按完整提交 SHA 发布到 GHCR。也可以在 `main` 手动勾选「发布」重试。开发分支只运行构建验证。

| 镜像 | 容器内端口 | 用途 |
| --- | --- | --- |
| `gateway` | 80 | 根地址进入供应链首页，提供前端文件，转发 API、WebSocket 和文件预览 |
| `backend` | 30000 | 主业务后端 |
| `workflow` | 31000 | 工作流服务 |
| `preview` | 30090 | kkFileView 文档预览，包含 LibreOffice 和中文字体 |

生产发布由 CNB 标签页面的「部署到生产」触发。GitHub Actions 负责构建和发布 GHCR 镜像。

自动发布会对比线上版本的 Java 源码、构建方式和基础镜像。如果这些输入相同，新版本沿用已上线的 Java 运行文件，只更新版本信息。需要刷新所有第三方依赖时，在 `main` 手动勾选发布即可使用当次完整构建的镜像。

生产使用宝塔宿主机 MySQL。主后端与旧站共用 `kingcmaioa_v7` 的账号、权限和业务数据，工作流连接 `kingcmaioa_v7_flow`。两库沿用宝塔的备份任务。部署前在服务器的 `.env` 配置容器可达的内网地址 `APP_DB_HOST`、端口 `APP_DB_PORT`（默认 3309）以及专用的 `APP_DB_USER` 和 `APP_DB_PASSWORD`。从容器网络验证该用户可读取两库后，在部署目录写入 `host-database.ready` 记录验证时间。发布流程不建库或重置账号。旧站工作流继续处理后台任务，新站工作流关闭自动升级数据库和异步任务执行。

生产网关转发接口和文件预览，Redis 和默认本地上传文件使用 Docker 数据卷。发布使用受限 SSH 命令，检查登录配置、流程定义、预览和版本标记；升级失败会尝试恢复上一个成功的应用版本。

### 将业务图片存入腾讯云 COS

供应链单租户部署的业务图片默认保存在本地数据卷。PC 和移动端保存的图片引用沿用 `/api/file/Image/annexpic/…`。管理员可在 **系统设置 → 系统参数 → 图片存储** 调整新图写入位置、历史图读取优先级，以及云端图片的访问方式。

1. 在供应链业务主库 `kingcmaioa_v7` 执行 [image-storage.sql](deploy/supply/production/sql/image-storage.sql)。脚本可重复执行。将使用同一业务库和文件卷的后端升级到本版本，确保都能访问同一存储桶。
2. 准备私有 COS 桶，记录含 APPID 的桶名和地域。给后端凭据授予 `kcg/images/` 下的对象读写权限，以及 `kcg/images/connection-test/` 下的删除权限。大文件上传还需相应的分块上传权限。[腾讯云存储桶说明](https://cloud.tencent.com/document/product/436/14106)
3. 将 [compose.cos.yaml](deploy/supply/production/compose.cos.yaml) 放到服务器的部署目录。在该目录的私有 `.env` 中配置以下变量。初次接入时设 `APP_COS_WRITE_IMAGES=false`，即可先验证读取和迁移，再在后台启用新图上云。后台保存的写入选项优先于此初始值。

   ```dotenv
   COMPOSE_FILE=compose.yaml:compose.cos.yaml
   APP_COS_BUCKET=example-1250000000
   APP_COS_REGION=ap-guangzhou
   APP_COS_SECRET_ID=<SecretId>
   APP_COS_SECRET_KEY=<SecretKey>
   APP_COS_WRITE_IMAGES=false
   APP_CDN_SIGNING_KEY=<使用CDN时填写Type-A主密钥>
   ```

4. 使用当前的 `RELEASE` 执行 `docker compose config -q` 和 `docker compose up -d --no-deps backend`。进入「图片存储」，用「测试读写」验证桶权限。选择新图保存到 COS，可从商品表单上传并打开一张新图进行确认。
5. 点击「扫描历史图片」，再点击「开始批量上传」。任务根据业务图片档案扫描原图和已有缩略图，逐个校验字节数和 SHA-256，保留本地文件。进度存入主库，后端重启后会接续，管理员也可以暂停、继续，或在补齐缺失文件后重试。只有校验通过的副本参与优先读取。仅存在于 COS 的新图始终从 COS 读取。迁移进度以文件计数，原图和缩略图分别计算。
6. 选择「优先 COS 已校验副本」后，可通过应用接口、COS 签名地址或 CDN 签名地址访问云端图片。COS 签名有效期为 5 分钟。使用 CDN 时，把 CDN 源站指向上述私有桶并开通私有回源，在腾讯云为文件路径启用 Type A、参数名 `sign`、十进制 Unix 时间戳，设置 5 分钟有效期。密钥与后端一致。先用已上云的原图或缩略图路径预览新域名，再保存。也可恢复上次域名，或切回应用接口。客户端只使用短期签名访问云端。[腾讯云 CDN Type A 鉴权](https://cloud.tencent.com/document/product/228/41623)

## 项目导航

前端命令在各自目录内执行，并按对应 README 准备依赖。

| 要找的内容 | 源码或说明 | 构建或使用入口 |
| --- | --- | --- |
| PC 主应用 | [Web 工作区](frontend/kingcmaioa-web-monorepo-framework/) · [主应用源码](frontend/kingcmaioa-web-monorepo-framework/apps/kingcmaioa-web-apps-main/) | `pnpm install` 后用 `pnpm dev:main` 启动，`pnpm build:main` 打包 |
| 大屏、租户管理前端 | [大屏](frontend/kingcmaioa-web-datascreen-vue3/README.md) · [租户管理](frontend/kingcmaioa-web-tenant-vue3/README.md) | 在对应目录用 `pnpm dev` 启动，`pnpm build` 打包 |
| 移动端、流程和报表设计器 | [移动端](frontend/kingcmaioa-app-vue3/README.md) · [BPMN](frontend/kingcmaioa-bpmn/) · [Univer](frontend/kingcmaioa-univer/) | 移动端用 HBuilder X 打开；两个设计器用 `npm run serve` 开发，`npm run build` 打包 |
| KCG 业务交付资料 | [门户](business/kcg-portal/) · [采购](business/kcg-purchase-center/) · [供应商](business/kcg-supplier-center/) · [打印模板](business/kcg-templates/) | `business/` 下的 `kcg-*` 按业务域保存资料；门户 README 标明源码镜像与运行时源码的位置 |
| 公共组件 | [平台基础库](backend/kingcmaioa-common/) · [文件存储](backend/kingcmaioa-file-core-starter/) · [AI 核心](backend/kingcmaioa-java-ai-core/) | 由后端构建脚本按服务依赖编译 |
| 其他配套服务 | [租户后端](backend/kingcmaioa-java-tenant/README.md) · [文件预览](backend/kingcmaioa-file-preview/README.md) · [任务调度](backend/kingcmaioa-scheduletask/README.md) | 各自的 README 提供安装、配置和启动入口 |
| 数据库和静态资源 | [数据库安装说明](data/kingcmaioa-database/安装说明.md) · [静态资源目录说明](assets/kingcmaioa-resources/README.md) | 数据库安装步骤集中在安装说明，静态资源按服务配置使用 |
