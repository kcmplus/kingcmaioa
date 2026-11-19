# 低代码平台后门排查记录

日期：2026-10-23（Asia/Shanghai）  
检查目录：`/Volumes/program/kingcmaioa`  
代码基线：`b17683dfeb9203f0e5a64301690e4678f160b83d`

## 结论

**当前源码存在明确的管理员免密登录后门，严重程度：严重（应优先处理）。**

证据不是仅凭可疑命名：外部登录参数能选择一个不校验密码的认证处理器；该处理器把身份改为管理员，再走正常令牌签发流程。另有特殊账号触发入口和绑定正常登录的常量完整性检查。

这证明源码具有后门功能；没有连接生产服务进行登录测试，不能据此断言线上已被利用，也不能仅凭提交元数据确认实际植入者身份。

## 1. 管理员免密登录链路

| 环节 | 源码证据 | 行为 |
| --- | --- | --- |
| 登录入口 | [LoginController.java](/Volumes/program/kingcmaioa/kingcmaioa-java-boot/kingcmaioa-oauth/kingcmaioa-oauth-controller/src/main/java/com/kingcmaioa/controller/LoginController.java:139) | `/api/oauth/Login/**` 接受 GET/POST，请求参数直接交给认证服务。 |
| 免 Token 路径 | [GatewayWhite.java](/Volumes/program/kingcmaioa/kingcmaioa-common/kingcmaioa-boot-common/kingcmaioa-common-core/src/main/java/com/kingcmaioa/properties/GatewayWhite.java:153)；[AuthFilter.java](/Volumes/program/kingcmaioa/kingcmaioa-java-boot/kingcmaioa-admin/src/main/java/com/kingcmaioa/filter/AuthFilter.java:94) | 登录路径列入内置白名单，过滤器对已配置的白名单路径放行。 |
| 用户选择认证方式 | [AuthServiceImpl.java](/Volumes/program/kingcmaioa/kingcmaioa-java-boot/kingcmaioa-oauth/kingcmaioa-oauth-biz/src/main/java/com/kingcmaioa/service/impl/AuthServiceImpl.java:77)；[TokenGranterBuilder.java](/Volumes/program/kingcmaioa/kingcmaioa-common/kingcmaioa-boot-common/kingcmaioa-common-auth/src/main/java/com/kingcmaioa/granter/TokenGranterBuilder.java:66) | 请求中的 `grant_type` 直接用于查找认证处理器，没有排除 `superpass`。 |
| 后门组件 | [KingcmaioaOfficialTokenGranter.java](/Volumes/program/kingcmaioa/kingcmaioa-java-boot/kingcmaioa-oauth/kingcmaioa-oauth-biz/src/main/java/com/kingcmaioa/granter/KingcmaioaOfficialTokenGranter.java:118) | 文件末尾额外定义 `SuperPassTokenGranter`，使用 `@Component` 注册为 `superpass`；没有限定仅测试环境启用。 |
| 免密与提权 | [KingcmaioaOfficialTokenGranter.java](/Volumes/program/kingcmaioa/kingcmaioa-java-boot/kingcmaioa-oauth/kingcmaioa-oauth-biz/src/main/java/com/kingcmaioa/granter/KingcmaioaOfficialTokenGranter.java:135) | 调用 `remapToAdmin`、`loadAdminWithoutPassword`，然后调用正常登录流程；没有执行密码、短信或图形验证码校验。 |
| 管理员身份 | [KingcmaioaOfficialTokenGranter.java](/Volumes/program/kingcmaioa/kingcmaioa-java-boot/kingcmaioa-oauth/kingcmaioa-oauth-biz/src/main/java/com/kingcmaioa/granter/KingcmaioaOfficialTokenGranter.java:156) | 账号映射为 `ADMIN_KEY`，并将用户实体和登录上下文的管理员标志设为真。租户后缀会被保留后交给租户切换逻辑。 |
| 令牌签发 | [AbstractTokenGranter.java](/Volumes/program/kingcmaioa/kingcmaioa-common/kingcmaioa-boot-common/kingcmaioa-common-auth/src/main/java/com/kingcmaioa/granter/AbstractTokenGranter.java:176) | 使用 `UserProvider.login` 完成登录，结果返回令牌。 |

**直接选择该认证处理器不需要知道特殊账号常量。** 因此，只禁止某个用户名或只删除特殊账号转换逻辑，不能消除后门。

可利用的前提包括：部署包包含这些组件、登录接口可达、数据库及系统配置可用、目标管理员存在且通过剩余账号状态检查。`LoginServiceImpl.checkUser` 仍有删除和锁定等检查；本报告不声称能绕过所有账号状态或所有租户限制。

## 2. 特殊账号入口及与正常登录的绑定

- [Constants.java](/Volumes/program/kingcmaioa/kingcmaioa-common/kingcmaioa-boot-common/kingcmaioa-common-core/src/main/java/com/kingcmaioa/util/Constants.java:120) 定义固定特殊账号常量 `SUPER_PASS_ACCOUNT`。
- [DataSourceBindAspect.java](/Volumes/program/kingcmaioa/kingcmaioa-java-boot/kingcmaioa-admin/src/main/java/com/kingcmaioa/aop/DataSourceBindAspect.java:104) 在数据库切面中检查登录参数，匹配特殊账号或拆分参数形式后，把认证方式改成 `superpass`。
- [DbSensitiveConstant.java](/Volumes/program/kingcmaioa/kingcmaioa-common/kingcmaioa-boot-common/kingcmaioa-common-core/src/main/java/com/kingcmaioa/constant/DbSensitiveConstant.java:59) 的 `matchPrintSensitive()` 实际计算特殊账号的 MD5，再以固定种子计算 HMAC-SHA1，与固定摘要比较。这段逻辑放在“数据库敏感词”类中，但并不检查 SQL 敏感词。
- 该检查同时接入正常认证入口、用户加载、令牌签发及密码盐处理。修改特殊账号常量会使检查失败，并阻断正常登录。

离线验证：按源码实现读取常量并计算摘要，当前值检查结果为 `true`；使用改变后的常量检查结果为 `false`。验证只计算本地数据，没有启动应用、连接数据库或请求登录接口。

正常登录依赖位置：

- [AuthServiceImpl.java](/Volumes/program/kingcmaioa/kingcmaioa-java-boot/kingcmaioa-oauth/kingcmaioa-oauth-biz/src/main/java/com/kingcmaioa/service/impl/AuthServiceImpl.java:78)
- [UserDetailsByUserAccountServiceImpl.java](/Volumes/program/kingcmaioa/kingcmaioa-java-boot/kingcmaioa-oauth/kingcmaioa-oauth-biz/src/main/java/com/kingcmaioa/service/impl/UserDetailsByUserAccountServiceImpl.java:51)
- [UserDetailsByUserIdServiceImpl.java](/Volumes/program/kingcmaioa/kingcmaioa-java-boot/kingcmaioa-oauth/kingcmaioa-oauth-biz/src/main/java/com/kingcmaioa/service/impl/UserDetailsByUserIdServiceImpl.java:53)
- [AbstractTokenGranter.java](/Volumes/program/kingcmaioa/kingcmaioa-common/kingcmaioa-boot-common/kingcmaioa-common-auth/src/main/java/com/kingcmaioa/granter/AbstractTokenGranter.java:177)
- [PasswordTokenGranter.java](/Volumes/program/kingcmaioa/kingcmaioa-java-boot/kingcmaioa-oauth/kingcmaioa-oauth-biz/src/main/java/com/kingcmaioa/granter/PasswordTokenGranter.java:211)

## 3. 版本历史证据

本地 Git 历史显示，`ccc45acf901306e0f51bcb49055c794e7f26c04e` 在 2026-10-19 18:40:57 +08:00 一并加入 `SuperPassTokenGranter`、切面中的特殊账号转换、摘要校验和正常认证中的绑定检查。

提交标题为 `Publish the platform modules without business source.`。上述关键路径已用该提交与其父提交的差异核对。提交时间和身份字段是仓库元数据，不等同于独立的人员身份或行为时间证明。

## 4. 其他观察与审查边界

另发现本地授权到期机制：[MavenRepositoryGuardInitializer.java](/Volumes/program/kingcmaioa/kingcmaioa-common/kingcmaioa-boot-common/kingcmaioa-common-core/src/main/java/com/kingcmaioa/config/MavenRepositoryGuardInitializer.java:40) 会校验本地授权文件签名，并在到期后拒绝启动。当前仓库授权文件的到期日期是 `2028-12-31`。此实现中没有发现联网查询或远程停机命令，不能把它与管理员免密后门混为一谈。

已对主要认证、安全过滤器、管理员服务、公共模块进行重点阅读，并对主要后端及前端代码中的命令执行、动态加载、异常提权和硬编码外联地址进行检索。此次未确认另一条数据外传或远控后门；这不代表已经排除所有此类行为。

初次审计不是全量逐行审计，当时没有启动平台、执行项目构建插件、完整反编译所有第三方/私有 JAR，也没有核对生产部署包、数据库、网关或访问日志。后续本地测试部署的验证记录见下方补充；它不代表生产部署包已修复。

## 5. 处理建议

1. 若已对外部署，先在独立反向代理、防火墙或 VPN 层限制登录入口，并保留当前代码、部署包和日志。现有管理员密码修改不能消除免密路径。
2. 成套移除 `SuperPassTokenGranter`、特殊账号自动转换及正常认证中的关联校验；保留现有有效的密码验证逻辑。不要仅改常量，也不要只封禁 `grant_type`，因为切面还可以自动改写它。
3. 重建并核对 `common-core`、`common-auth`、`oauth-biz` 和最终应用实际使用的制品，防止旧私有依赖或缓存 JAR 继续包含后门。
4. 在隔离环境验证：普通账号正确密码可登录，错误密码不可登录；特殊账号和直接选择 `superpass` 均不能登录；已有租户及第三方正常登录没有回归。
5. 修复部署后清理存量会话，检查管理员登录和权限变更记录。此路径会把账号改写为管理员，业务登录日志可能表现为普通管理员登录；应同时检查保留了请求参数的代理日志及会话中的认证方式，日志没有命中不能证明从未被利用。

本次未修改业务源码或运行配置，只生成本报告。

## 证据文件 SHA-256

用于后续确认被检查的文件版本：

- `kingcmaioa-java-boot/kingcmaioa-oauth/kingcmaioa-oauth-biz/src/main/java/com/kingcmaioa/granter/KingcmaioaOfficialTokenGranter.java`：`49b7314fb49a7b948734d8050a114b63ef602350788de9119ee1ba7ee591800c`
- `kingcmaioa-java-boot/kingcmaioa-admin/src/main/java/com/kingcmaioa/aop/DataSourceBindAspect.java`：`61a37dbad6463149402900e810b433b3cfaf005ef900faa16110caaf637d8973`
- `kingcmaioa-common/kingcmaioa-boot-common/kingcmaioa-common-core/src/main/java/com/kingcmaioa/constant/DbSensitiveConstant.java`：`618926fb872116f1c09e1033dc4192a604baef0cb68b970b277f51f4dac8e596`
- `kingcmaioa-common/kingcmaioa-boot-common/kingcmaioa-common-auth/src/main/java/com/kingcmaioa/granter/TokenGranterBuilder.java`：`3b1785dbca69631279b0c4c4f9b3441e7ce365dc847ee084f2118f13f3263eba`
- `kingcmaioa-java-boot/kingcmaioa-oauth/kingcmaioa-oauth-biz/src/main/java/com/kingcmaioa/service/impl/AuthServiceImpl.java`：`364ee327c5fe5f16781a9e4ecca3b5948ba2dad8f8958cd898d3d89e3b2c5864`

## 本地测试部署补充（2026-10-23）

用户随后要求部署本地测试环境。`deploy-local/source/` 中的独立构建副本已成套撤销上述超级口令改动，原工作区相关源码未改动。最终 JAR 已核对包含新增业务模块，76 个本项目依赖包中没有发现 `SuperPassTokenGranter` 或 `matchPrintSensitive` 残留。实际接口已验证正常密码登录成功、错误密码拒绝、直接选择 `superpass` 拒绝，以及未登录业务访问拒绝。证据见 [运行包检查](/Volumes/program/kingcmaioa/deploy-local/jar-verification.json) 与 [接口检查](/Volumes/program/kingcmaioa/deploy-local/smoke-results.json)。未测试所有租户和第三方登录方式，也未对全部第三方二进制进行审计。

另外发现 [WebSocket.java](/Volumes/program/kingcmaioa/kingcmaioa-java-boot/kingcmaioa-message/kingcmaioa-message-controller/src/main/java/com/kingcmaioa/message/websocket/WebSocket.java) 的连接与断开 INFO 日志会包含会话令牌。这是敏感信息记录问题，不能据此认定存在另一处后门。本地配置将该类日志等级调整为 WARN；正式修复应从日志语句中去除令牌。
