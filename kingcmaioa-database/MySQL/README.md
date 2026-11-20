
> 兼容 MySQL 5.7.x / 8.x， 适用于 `7.0.x` 版本

完整导入演示版或纯净版前，请先将选用的基础脚本与同目录的地图数据合并。[完整导入说明](../README.md#完整导入平台数据库)

## 目录说明

- kingcmaioa_db_init.sql 初始库，含DEMO数据
- kingcmaioa_dbnull_init.sql 初始库，不含DEMO数据
- kingcmaioa_visual_map.sql.gz 两个版本共用的大屏地图预置数据
- kingcmaioa_flow_init.sql 工作流引擎初始库
- kingcmaioa_ssomgt_init.sql YmUIAM统一认证管理系统初始库脚本
- kingcmaioa_sundial_init.sql .NET版本任务调度初始库
- kingcmaioa_tenant_init.sql 租户管理初始库脚本
- kingcmaioa_tenantmgt_init.sql YmTenant企业租户管理系统初始库脚本
- kingcmaioa_xxjob_init.sql Java版本任务调度初始脚本
- KINGCMAIOA-MySQL.sql 多租户创库脚本（请勿重命名，无需导入数据库）
- Update 更新脚本 (按时间顺序执行)
