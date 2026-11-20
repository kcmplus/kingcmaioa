# 项目说明

> 特别说明：源码、JDK、Redis等存放路径禁止包含中文、空格、特殊字符等

## 一 环境要求

### 1.1 开发环境

| 类目 | 版本说明或建议           |
| --- |------------------|
| 硬件 | 开发电脑建议使用I3及以上CPU，16G及以上内存  |
| 操作系统 | Windows 10/11，MacOS |
| JDK | 默认使用JDK 17/21，如需要切换JDK 8/11 版本请参考文档调整代码，推荐使用 `OpenJDK`，如 `Liberica JDK`、`Eclipse Temurin`、`Alibaba Dragonwell`、`BiSheng`等发行版； |
| Maven | 依赖管理工具，推荐使用 `3.6.3` 及以上版本  |
| Redis | 数据缓存，推荐使用 `5.0` 及以上版本 |
| 数据库 | 兼容 `MySQL 5.7.x/8.x`、`SQLServer 2012+`、`Oracle 11g`、`PostgreSQL 12+`、`达梦数据库(DM8)`、`人大金仓数据库(KingbaseES_V8R6)` |
| IDE   | 代码集成开发环境，推荐使用 `IDEA2024` 及以上版本，兼容 `Eclipse`、 `Spring Tool Suite` 等IDE工具 |

### 1.2 运行环境

> 适用于测试或生产环境

| 类目 | 版本说明或建议           |
| --- |-----------------------|
| 服务器配置 | 建议至少在 `4C/16G/50G` 的机器配置下运行；     |
| 操作系统 | 建议使用 `Windows Server 2019` 及以上版本或主流 `Linux` 发行版本，推荐使用 `Linux` 环境；兼容 `统信UOS`，`OpenEuler`，`麒麟服务器版` 等信创环境；    |
| JRE | 默认使用JRE 17/21，如需要切换JRE 8/11 版本请参考文档调整代码；推荐使用 `OpenJDK`，如 `Liberica JDK`、`Eclipse Temurin`、`Alibaba Dragonwell`、`BiSheng`等发行版； |
| Redis | 数据缓存，推荐使用 `5.0` 及以上版本          |
| 数据库 | 兼容 `MySQL 5.7.x/8.x`、`SQLServer 2012+`、`Oracle 11g`、`PostgreSQL 12+`、`达梦数据库(DM8)`、`人大金仓数据库(KingbaseES_V8R6)`   |

## 二 关联项目

| 项目 | 分支 | 说明 |
| --- | --- | --- |
| kingcmaioa-web-tenant-vue3 | v7.0.x-stable  | 多租户前端项目源码(Vue3) |

## 三 Maven私服配置

> 建议使用 Apache Maven 3.6.3 及以上版本<br>以解决依赖无法从公共Maven仓库下载的问题<br>通过官方私服下载依赖完成后，由于IDEA的缓存可能会出现部分报红，重启IDEA即可

打开Maven安装目录中的 `conf/settings.xml` 文件，<br>
在 `<servers></servers>` 中添加如下内容

```xml
<server>
  <id>maven-releases</id>
  <username>您的账号</username>
  <password>您的密码</password>
</server>
```

在 `<mirrors></mirrors>` 中添加

```xml
<mirror>
  <id>maven-snapshots</id>
  <mirrorOf>*</mirrorOf>
  <name>maven-snapshots</name>
  <url>http://maven.maomao.icu/repository/maven-public/</url>
</mirror>
```

## 四 开发环境

### 4.1 导入数据库脚本

> 以 MySQL数据库 为例<br>字符集：`utf8mb4` <br/>排序规则：`utf8mb4_general_ci`

在MySQL创建 `kingcmaioa_tenant` 数据库，并将 `data/kingcmaioa-database/MySQL/kingcmaioa_tenant_init.sql` 导入；


### 4.2 项目配置

#### 4.3.1 运行端口
> 根据实际需求调整

打开编辑 `src/main/resources/application.yml` 第 5 行

```yaml
  port: 30006
```

#### 4.3.2 指定环境配置

打开编辑 `src/main/resources/application.yml` 第 10 行

环境说明：

- `application-dev.yml` 开发环境(默认)
- `application-preview.yml` 预生产环境
- `application-test.yml` 测试环境
- `application-prod.yml` 生产环境

> 以开发环境为例，根据实际需求修改

```yaml
# 指定环境配置：dev(开发环境-默认)、test(测试环境)、preview(预生产环境)、prod(生产环境)
active: dev
```

#### 4.3.2 多租户创库脚本目录

打开编辑 `src/main/resources/application-dev.yml` 第 17 行，配置示例如下，

```yaml
 file: /data/wwwroot/tenantApi/
```

将相应创建脚本上传至配置目录，如 MySQL,将 `data/kingcmaioa-database/MySQL/KINGCMAIOA-MySQL.sql` 上传至配置目录下。

#### 4.3.3 域名配置

打开编辑 `src/main/resources/application-dev.yml` 第 19 行，配置示例如下

此处配置为平台域名，如平台域名为：`https://java.kcm123.com`，则配置如下

> 注意：配置中 `%s` 为固定写法，请勿删除

```yaml
  domain: https://%sjava.kcm123.com
```

#### 4.3.4 主项目地址

打开编辑 `src/main/resources/application-dev.yml` 第 21 行，配置示例如下
> 配置为主项目后端接口

```yaml
  mainDomain: http://127.0.0.1:30000/api/
```

#### 4.3.5 数据源配置

配置参数说明：

- `db-type`：数据库类型（可选值：`MySQL`、`SQLServer`、`Oracle`、`PostgreSQL`、`KingbaseES`）
- `dbinit`：平台数据库名
- `dbname`：租户数据库
- `columnDbName`：字段多租户库
- `host`：数据库主机地址
- `port`：数据库端口
- `username`：数据库用户名
- `password`：数据库密码
- `db-schema`：数据库模式
- `prepare-url`：自定义JDBC连接配置

打开编辑 `src/main/resources/application-dev.yml` 第 26-33 行，配置如下：

##### 4.3.5.1 MySQL数据库

```yaml
    db-type: MySQL
    dbinit: kingcmaioa_init
    dbname: kingcmaioa_tenant
    columnDbName: kingcmaioa_test_column
    host: 127.0.0.1
    port: 3306
    username: root
    password: 123456
```

##### 4.3.5.2 SQLServer数据库

```yaml
    db-type: SQLServer
    dbinit: kingcmaioa_init
    dbname: kingcmaioa_tenant
    columnDbName: kingcmaioa_test_column
    host: 127.0.0.1
    port: 1433
    username: sa
    password: 123456
```

##### 4.3.5.3 Oracle数据库

```yaml
    dbtype: Oracle
    dbinit: KINGCMAIOA_INIT
    dbname: KINGCMAIOA_TENANT
    columnDbName: KINGCMAIOA_TENANT_COLUMN
    host: 127.0.0.1
    port: 1521
    username: KINGCMAIOA_TENANT
    password: dbpasswd
    prepare-url: jdbc:oracle:thin:@127.0.0.1:1521:ORCL
```

##### 4.3.5.4 PostgreSQL数据库配置

```yaml
    db-type: PostgreSQL
    dbinit: kingcmaioa_init
    dbname: kingcmaioa_tenant
    columnDbName: kingcmaioa_tenant_column
    host: 127.0.0.1
    port: 5432
    username: postgres
    password: dbpasswd
    db-schema: public
```

##### 4.3.5.5 人大金仓（KingbaseES_V8R6）数据库

```yaml
    db-type: KingbaseES
    dbinit: kingcmaioa_init
    dbname: kingcmaioa_tenant
    columnDbName: kingcmaioa_tenant_column
    host: 127.0.0.1
    port: 54321
    username: system
    password: dbpasswd
    db-schema: public
```

#### 4.3.6 Redis配置

打开编辑 `src/main/resources/application-dev.yml` 第 71-82 行，配置示例如下

```yaml
  redis:
    database: 1 #缓存库编号
    host: 127.0.0.1
    port: 6379
    password: 123456  # 密码为空时，请将本行注释
    timeout: 3000 #超时时间(单位：秒)
    lettuce: #Lettuce为Redis的Java驱动包
      pool:
        max-active: 8 # 连接池最大连接数
        max-wait: -1ms  # 连接池最大阻塞等待时间（使用负值表示没有限制）
        min-idle: 0 # 连接池中的最小空闲连接
        max-idle: 8 # 连接池中的最大空闲连接
```

#### 4.3.7 单点登录配置
> 可选配置，若无单点登录项目请勿打开此配置

打开编辑 `src/main/resources/application-dev.yml` 第 85-89 行，配置示例如下

```yaml
  sso:
    enabled: false
    url: http://localhost:8526/sso-mgt-api
    appId: 747887288041603072
    secret: MYgMMjIwNzIwMjIxNTU4MTAxNzQlKQ
```

## 五 启动项目

找到 `src/main/java/kingcmaioa/KingcmaioaTenantApplication.java` ，右击运行即可。

## 六 项目发布

- 在IDEA中，双击右侧Maven中 `kingcmaioa-tenant` > `Lifecycle` > `clean` 清理项目
- 在IDEA中，双击右侧Maven中 `kingcmaioa-tenant` > `Lifecycle` > `package` 打包项目
- 打开 `target/` 目录，将 `kingcmaioa-tenant-7.0.0-RELEASE.jar` 上传至服务器
