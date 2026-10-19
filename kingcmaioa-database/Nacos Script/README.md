# JAVA微服务
> 适用于 Nacos v2.4.3

## 目录说明

- kingcmaioa_nacos_dm.sql 达梦(DM8)数据库脚本
- kingcmaioa_nacos_kingbase.sql 人大金仓数据库脚本
- kingcmaioa_nacos_mysql.sql MySQL(5.7.x/8.x)数据库脚本
- kingcmaioa_nacos_oracle.sql Oracle(Oracle 11g)数据库脚本
- kingcmaioa_nacos_postgre.sql PostgreSQL(PostgreSQL 12+)数据库脚本
- kingcmaioa_nacos_sqlserver.sql SQLServer(SQLServer 2012+)数据库脚本

## 使用说明

### Java版本

- 先创建Nacos数据库，如 `kingcmaioa_nacos`
- 导入相应脚本，如用MySQL数据库，则导入 `kingcmaioa_nacos_mysql.sql`
- 导入配置：创建命名空间(如 `develop`)，并导入 `配置/Java/nacos_config_export_develop_20260312175702.zip` 配置，若有使用 `Seata` 需求，则切换至 `public` 命名空间再导入 `配置/Java/nacos_config_export_public_20241114113205.zip`

### .NET版本

- 先创建Nacos数据库，如 `kingcmaioa_nacos`
- 导入相应脚本，如用MySQL数据库，则导入 `kingcmaioa_nacos_mysql.sql`
- 导入配置：创建命名空间(如 `develop`)，并导入 `配置/dotNet/nacos_config_export_20250704142920.zip` 配置
