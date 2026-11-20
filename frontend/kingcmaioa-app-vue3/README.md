## 一 环境要求

### 1.1 开发环境

- 操作系统：`Windows 10/11`，`MacOS`；
- `Node.js` v20.19.x(某些情况下可能需要安装 Python3)及以上版本；
- `HBuilder X` (最新版)

### 1.2 运行环境(H5)

`Nginx` 建议使用 `1.18.0` 及以上版本、兼容 `OpenResty` 或 `TongHttpServer` 6.0(国产信创)

## 二 关联项目

> 需要使用下表中对应分支

| 项目						| 分支			| 说明										|
| -------------------------	| -------------	| ------------------------------------------|
| **后端**(任一后端服务)		|				|											|
| kingcmaioa-java-boot			| v7.0.x-stable	| Java 单体项目源码							|
| kingcmaioa-java-cloud			| v7.0.x-stable	| Java 微服务项目源码							|
| kingcmaioa-dotnet				| v7.0.x-stable	| .NET 单体项目源码							|
| kingcmaioa-dotnet-cloud			| v7.0.x-stable	| .NET 微服务项目源码							|

## 三 使用说明

### 3.1 配置项说明

打开 `utils/define.js` 配置文件

在配置文件中，分为 `微信小程序接口相关配置` 和 `非微信小程序接口相关配置` （如 H5、安卓应用、iOS应用、鸿蒙应用）

- `微信小程序接口相关配置`：位置配置文件第 13-16 行，
- `非微信小程序接口相关配置`：位置配置文件第 4-8 行，

参数说明：

- `baseURL`：后端接口地址
- `webSocketUrl`：后端Websocket接口地址
- `report`：报表地址
- `pcURL`：PC端地址

### 3.2 高德地图配置

打开 `utils/define.js` 配置文件，修改 `aMapWebKey` 值

打开 `manifest.json` 文件，点击app模块配置，修改高德地图相关配置信息；点击web配置，修改高德地图相关配置信息。
