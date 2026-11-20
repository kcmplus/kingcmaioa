> 适用于 `7.0.x` 版本，无特别说明，脚本适用于Java(单体、微服务)、.NET(单体、微服务)版本

### 数据库支持

- MySQL 5.7.x/8.x
- SQLServer 2012+
- Oracle 11g
- PostgreSQL 12+
- 达梦数据库(DM8)
- 人大金仓数据库(KingbaseES_V8R6)

### 目录说明

- MySQL(MySQL`平台数据库`脚本，单体、微服务共用)
- SQLServer(SQLServer`平台数据库`脚本，单体、微服务共用)
- PostgreSQL(SQLServer`平台数据库`脚本，单体、微服务共用)
- Oracle(Oracle`平台数据库`脚本，单体、微服务共用)
- DM8(达梦DM8`平台数据库`文件，单体、微服务共用)
- KingbaseES(人大金仓`平台数据库`文件，单体、微服务共用)
- Nacos Script(Nacos相关脚本)

### 完整导入平台数据库

每种数据库的演示版和纯净版共用同目录的 `kingcmaioa_visual_map.sql.gz`，其中包含大屏地图的预置数据。导入前，在项目根目录用 Python 3 生成一个新的完整 SQL 文件。例如，合并 MySQL 演示版可以运行以下命令。

```sh
python3 kingcmaioa-database/assemble_init.py kingcmaioa-database/MySQL/kingcmaioa_db_init.sql platform-full.sql
```

选择纯净版或其他数据库时，将输入路径替换为相应目录中的初始化脚本。然后用原有数据库客户端导入生成的 `platform-full.sql`。合并工具会将地图数据放回原有语句位置。输出路径须指向新文件。自动部署时，将生成的完整脚本传给原有导入步骤。直接执行基础脚本会跳过地图种子数据，其他独立脚本（工作流、租户等）仍可按原方式导入。
