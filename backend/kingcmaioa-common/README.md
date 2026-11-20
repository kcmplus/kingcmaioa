> 特别说明：源码、JDK、数据库、Redis等安装或存放路径禁止包含中文、空格、特殊字符等

## 一 项目结构

```text
├── kingcmaioa-boot-common - 单体版本涉及依赖 
│   ├── kingcmaioa-common-auth - 认证模块
│   ├── kingcmaioa-common-compatible - 兼容模块文件夹
│           ├── kingcmaioa-common-office-v3- Boot3 Office
│   ├── kingcmaioa-common-connector - 单点数据推送模块
│   ├── kingcmaioa-common-core - 基础类及常用工具
│   ├── kingcmaioa-common-database - 数据库配置及多数据库兼容
│   ├── kingcmaioa-common-event - 事件发布
│   ├── kingcmaioa-common-file - 文件工具类模块
│   ├── kingcmaioa-common-i18n - 文件工具类模块
│   ├── kingcmaioa-common-office - office操作模块
│   ├── kingcmaioa-common-redis -  缓存工具Redis组件配置
│   ├── kingcmaioa-common-scheduletask - 调度工具
│   ├── kingcmaioa-common-security - 接口鉴权配置
│   ├── kingcmaioa-common-selenium - 浏览器模拟
│   ├── kingcmaioa-common-shardingsphere - shardingsphere配置
│   ├── kingcmaioa-common-sms - 短信模块
│   ├── kingcmaioa-common-swagger - API组件Swagger配置
│   └── pom.xml
├── kingcmaioa-cloud-common - 微服务版本涉及依赖 
│   ├── kingcmaioa-common-cloudshardingsphere - 微服务shardingsphere配置
│   ├── kingcmaioa-common-dubbo - Dubbo拦截器, 自动封装认证信息
│   ├── kingcmaioa-common-mq - 消息队列
│   ├── kingcmaioa-common-feign - 远程调用Feign组件配置
│   ├── kingcmaioa-common-seata - seata依赖
│   └── pom.xml
├── kingcmaioa-dependencies - 所有依赖版本
│   └── pom.xml
├── pom.xml
└── README.md - 项目说明文档
```

## 二 环境要求

| 类目    | 版本或建议  |
|-------|---------|
| 硬件    | 开发电脑建议使用I3及以上CPU，16G及以上内存  |
| 操作系统  | Windows 10/11，MacOS   |
| JDK   | 默认使用JDK 21，如需要切换JDK 8/11/17版本请参考文档调整代码，推荐使用 `OpenJDK`，如 `Liberica JDK`、`Eclipse Temurin`、`Alibaba Dragonwell`、`BiSheng`等发行版； |
| Maven | 依赖管理工具，推荐使用 `3.6.3` 及以上版本  |
| IDE   | 代码集成开发环境，推荐使用 `IDEA2024` 及以上版本，兼容 `Eclipse`、 `Spring Tool Suite` 等IDE工具 |

## 三 关联项目

> 为以下项目提供基础依赖

| 项目 | 分支            | 说明 |
| --- |---------------| --- |
| kingcmaioa-file-core-starter | v7.0.x-stable | 文件基础依赖项目源码 |
| kingcmaioa-java-ai-core | v7.0.x-stable | Java AI核心依赖源码，实际交付范围、内容及相关约束以双方签订的合同约定为准 |
| kingcmaioa-java-datareport-univer-core | v7.0.x-stable | Univer报表核心依赖源码，实际交付范围、内容及相关约束以双方签订的合同约定为准 |
| kingcmaioa-java-datareport-univer | v7.0.x-stable | Univer报表源码 |
| kingcmaioa-java-datareport-univer | v7.0.x-stable | Univer报表源码 |
| kingcmaioa-scheduletask | v7.0.x-stable | 任务调度客户端依赖及服务端项目源码 |
| kingcmaioa-java-boot  | v7.0.x-stable | Java单体后端项目源码 |
| kingcmaioa-java-cloud | v7.0.x-stable | Java微服务后端项目源码 |
| kingcmaioa-java-tenant  | v7.0.x-stable | Java多租户后端项目源码，实际交付范围、内容及相关约束以双方签订的合同约定为准 |
| kingcmaioa-java-tenant-mgt  | v7.0.x-stable | Java多租户后端项目源码，实际交付范围、内容及相关约束以双方签订的合同约定为准 |

## 四 本地依赖安装

> 按顺序执行

### 4.1 安装 kingcmaioa-common-core

1. 打开 IDEA，导入 `kingcmaioa-common` 项目
2. 右侧 Maven 面板展开：`kingcmaioa-common > kingcmaioa-boot-common > kingcmaioa-common-core > Lifecycle`
3. 双击 `install`，等待控制台提示 `BUILD SUCCESS` 即完成

### 4.2 安装 kingcmaioa-dependencies

1. 保持 `kingcmaioa-common` 项目在 IDEA 中打开
2. 右侧 Maven 面板展开：`kingcmaioa-common > kingcmaioa-dependencies > Lifecycle`
3. 双击 `install`，等待控制台提示 `BUILD SUCCESS` 即完成

### 4.3 安装 file-core-starter

1. IDEA 导入 `kingcmaioa-file-core-starter` 项目
2. 右侧 Maven 面板展开：`kingcmaioa-file-core-starter > Lifecycle`
3. 双击 `install`，等待控制台提示 `BUILD SUCCESS` 即完成

### 4.4 安装scheduletask-starter

1. IDEA 导入 `kingcmaioa-scheduletask` 项目
2. 右侧 Maven 面板展开：`kingcmaioa-scheduletask > kingcmaioa-scheduletask-starter > Lifecycle`
3. 双击 `install`，等待控制台提示 `BUILD SUCCESS` 即完成

### 4.5 安装 kingcmaioa-common 主包

1. 保持 `kingcmaioa-common` 项目打开
2. 右侧 Maven 面板展开：`kingcmaioa-common > Lifecycle`
3. 双击 `install`，等待控制台提示 `BUILD SUCCESS` 即完成

## 五 私服发布

> 无 Maven 私服可忽略

### 5.1 前置配置

1. 打开本地 Maven 安装目录 → conf 文件夹 → 编辑 `settings.xml` 文件
2. 在 `<servers></servers>` 节点内添加私服账号配置（复制以下代码，替换占位符）：

```xml
<!-- 私服发布账号配置 -->
<server>
  <id>maomao-releases</id> <!-- 与项目 pom.xml 中发布仓库 id 必须一致 -->
  <username>user</username>
  <password>与 E:\D盘\settings.xml 中 maomao-releases 的密码相同</password>
</server>
```
3. 保存 `settings.xml`，关闭文件

### 5.2 项目私服配置

> 注意：项目 `pom.xml` 中 `<id>` 必须与 `settings.xml` 中配置的 `maomao-releases` 一致，否则发布失败

1. 打开 `kingcmaioa-common` 项目 → 编辑 `kingcmaioa-dependencies/pom.xml` 文件
2. 添加 / 修改 `<distributionManagement>` 节点（替换私服地址占位符）：

```xml
<!-- 私服发布配置 -->
<distributionManagement>
  <repository>
    <id>maomao-releases</id>
    <name>maomao-releases</name>
    <url>http://maven.maomao.icu/repository/maven-releases/</url>
  </repository>
</distributionManagement>
```
3. 保存 `pom.xml`，刷新 Maven 依赖


### 5.3 发布到私服

> 按顺序执行

1. IDEA 打开 `kingcmaioa-common` 项目
2. 右侧 Maven 面板展开：`kingcmaioa-common > Lifecycle`
3. 双击 `deploy`，等待控制台提示 `BUILD SUCCESS` 即发布成功

### 5.4 发布验证方法

1. 登录 Maven 私服管理后台（如 Nexus）
2. 进入 `maven-releases` 仓库 → 搜索对应项目名称（如 `kingcmaioa-common-core` ）
3. 确认存在对应版本的依赖包，即发布成功

## 六 常见问题排查
### 6.1 Maven 命令执行失败

检查 Maven 环境变量配置，确保 `settings.xml` 路径正确（本地仓库路径无中文 / 特殊字符）

### 6.2 依赖安装后无法引用

删除本地 Maven 仓库中对应依赖的文件夹，重新执行 `install` 命令

### 6.3 私服发布失败

- 检查私服地址、账号密码是否正确
- 确认私服 `maven-releases` 仓库是否允许发布权限
- 检查项目 `pom.xml` 中 `<id>` 与 `settings.xml` 一致
