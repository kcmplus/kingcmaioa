CREATE TABLE base_tenant (
  f_id nvarchar(50) NOT NULL, 
  f_en_code nvarchar(50), 
  f_full_name nvarchar(50), 
  f_db_name nvarchar(50), 
  f_description nvarchar(500), 
  f_sort_code bigint, 
  f_enabled_mark int, 
  f_creator_time datetime, 
  f_creator_user_id nvarchar(50), 
  f_last_modify_time datetime, 
  f_last_modify_user_id nvarchar(50), 
  f_delete_mark int, 
  f_delete_time datetime, 
  f_delete_user_id nvarchar(50), 
  f_tenant_id nvarchar(50), 
  f_start_time datetime, 
  f_end_time datetime, 
  f_account_num bigint, 
  f_type int, 
  f_db_type nvarchar(50), 
  f_unit_info_json nvarchar(MAX), 
  f_user_info_json nvarchar(MAX),
   PRIMARY KEY (f_id)
);
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'租户表' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'自然主键' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant' , @level2type = N'COLUMN' , @level2name = N'f_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'编号' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant' , @level2type = N'COLUMN' , @level2name = N'f_en_code';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'名称' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant' , @level2type = N'COLUMN' , @level2name = N'f_full_name';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'服务名称' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant' , @level2type = N'COLUMN' , @level2name = N'f_db_name';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'描述' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant' , @level2type = N'COLUMN' , @level2name = N'f_description';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'排序' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant' , @level2type = N'COLUMN' , @level2name = N'f_sort_code';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'有效标志' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant' , @level2type = N'COLUMN' , @level2name = N'f_enabled_mark';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'创建时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant' , @level2type = N'COLUMN' , @level2name = N'f_creator_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'创建用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant' , @level2type = N'COLUMN' , @level2name = N'f_creator_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'修改时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant' , @level2type = N'COLUMN' , @level2name = N'f_last_modify_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'修改用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant' , @level2type = N'COLUMN' , @level2name = N'f_last_modify_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除标志' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant' , @level2type = N'COLUMN' , @level2name = N'f_delete_mark';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant' , @level2type = N'COLUMN' , @level2name = N'f_delete_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant' , @level2type = N'COLUMN' , @level2name = N'f_delete_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'租户主键' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant' , @level2type = N'COLUMN' , @level2name = N'f_tenant_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'起始时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant' , @level2type = N'COLUMN' , @level2name = N'f_start_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'过期时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant' , @level2type = N'COLUMN' , @level2name = N'f_end_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'账号额度' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant' , @level2type = N'COLUMN' , @level2name = N'f_account_num';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'类型(0-库隔离 1-id隔离 2-连接隔离)' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant' , @level2type = N'COLUMN' , @level2name = N'f_type';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'数据库类型' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant' , @level2type = N'COLUMN' , @level2name = N'f_db_type';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'单位信息' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant' , @level2type = N'COLUMN' , @level2name = N'f_unit_info_json';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'联系人信息' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant' , @level2type = N'COLUMN' , @level2name = N'f_user_info_json';

CREATE TABLE base_tenant_account (
  f_id nvarchar(50) NOT NULL, 
  f_account nvarchar(50), 
  f_password nvarchar(50), 
  f_real_name nvarchar(50), 
  f_gender int, 
  f_is_administrator int, 
  f_description nvarchar(500), 
  f_sort_code bigint, 
  f_enabled_mark int, 
  f_creator_time datetime, 
  f_creator_user_id nvarchar(50), 
  f_last_modify_time datetime, 
  f_last_modify_user_id nvarchar(50), 
  f_delete_time datetime, 
  f_delete_user_id nvarchar(50), 
  f_delete_mark int, 
  f_tenant_id nvarchar(50), 
  f_mobile_phone nvarchar(50),
   PRIMARY KEY (f_id)
);
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'用户信息' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_account';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'自然主键' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_account' , @level2type = N'COLUMN' , @level2name = N'f_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'账户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_account' , @level2type = N'COLUMN' , @level2name = N'f_account';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'密码' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_account' , @level2type = N'COLUMN' , @level2name = N'f_password';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'姓名' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_account' , @level2type = N'COLUMN' , @level2name = N'f_real_name';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'性别' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_account' , @level2type = N'COLUMN' , @level2name = N'f_gender';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'是否管理员' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_account' , @level2type = N'COLUMN' , @level2name = N'f_is_administrator';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'描述' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_account' , @level2type = N'COLUMN' , @level2name = N'f_description';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'排序' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_account' , @level2type = N'COLUMN' , @level2name = N'f_sort_code';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'有效标志' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_account' , @level2type = N'COLUMN' , @level2name = N'f_enabled_mark';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'创建时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_account' , @level2type = N'COLUMN' , @level2name = N'f_creator_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'创建用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_account' , @level2type = N'COLUMN' , @level2name = N'f_creator_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'修改时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_account' , @level2type = N'COLUMN' , @level2name = N'f_last_modify_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'修改用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_account' , @level2type = N'COLUMN' , @level2name = N'f_last_modify_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_account' , @level2type = N'COLUMN' , @level2name = N'f_delete_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_account' , @level2type = N'COLUMN' , @level2name = N'f_delete_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除标志' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_account' , @level2type = N'COLUMN' , @level2name = N'f_delete_mark';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'租户主键' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_account' , @level2type = N'COLUMN' , @level2name = N'f_tenant_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'手机号码' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_account' , @level2type = N'COLUMN' , @level2name = N'f_mobile_phone';

CREATE TABLE base_tenant_authorize (
  f_id nvarchar(50) NOT NULL, 
  f_module_id nvarchar(50), 
  f_url_address nvarchar(500), 
  f_tenant_id nvarchar(50), 
  f_sort_code bigint, 
  f_creator_time datetime, 
  f_creator_user_id nvarchar(50), 
  f_last_modify_time datetime, 
  f_last_modify_user_id nvarchar(50), 
  f_delete_mark int, 
  f_delete_time datetime, 
  f_delete_user_id nvarchar(50),
   PRIMARY KEY (f_id)
);
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'租户权限' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_authorize';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'自然主键' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_authorize' , @level2type = N'COLUMN' , @level2name = N'f_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'未授权菜单id' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_authorize' , @level2type = N'COLUMN' , @level2name = N'f_module_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'功能地址' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_authorize' , @level2type = N'COLUMN' , @level2name = N'f_url_address';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'租户主键' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_authorize' , @level2type = N'COLUMN' , @level2name = N'f_tenant_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'排序' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_authorize' , @level2type = N'COLUMN' , @level2name = N'f_sort_code';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'创建时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_authorize' , @level2type = N'COLUMN' , @level2name = N'f_creator_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'创建用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_authorize' , @level2type = N'COLUMN' , @level2name = N'f_creator_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'修改时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_authorize' , @level2type = N'COLUMN' , @level2name = N'f_last_modify_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'修改用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_authorize' , @level2type = N'COLUMN' , @level2name = N'f_last_modify_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除标志' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_authorize' , @level2type = N'COLUMN' , @level2name = N'f_delete_mark';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_authorize' , @level2type = N'COLUMN' , @level2name = N'f_delete_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_authorize' , @level2type = N'COLUMN' , @level2name = N'f_delete_user_id';

CREATE TABLE base_tenant_link (
  f_id nvarchar(50) NOT NULL, 
  f_full_name nvarchar(50), 
  f_config_type int, 
  f_host nvarchar(50), 
  f_port int, 
  f_user_name nvarchar(50), 
  f_password nvarchar(50), 
  f_service_name nvarchar(50), 
  f_description nvarchar(MAX), 
  f_sort_code bigint, 
  f_enabled_mark int, 
  f_creator_time datetime, 
  f_creator_user_id nvarchar(50), 
  f_last_modify_time datetime, 
  f_last_modify_user_id nvarchar(50), 
  f_delete_mark int, 
  f_delete_time datetime, 
  f_delete_user_id nvarchar(50), 
  f_db_schema nvarchar(50), 
  f_table_space nvarchar(50), 
  f_oracle_param nvarchar(MAX), 
  f_connection_str nvarchar(MAX), 
  f_tenant_id nvarchar(50), 
  f_db_type nvarchar(50),
   PRIMARY KEY (f_id)
);
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'租户数据连接' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_link';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'自然主键' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_link' , @level2type = N'COLUMN' , @level2name = N'f_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'连接名称' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_link' , @level2type = N'COLUMN' , @level2name = N'f_full_name';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'配置类型（0：主，1：从）' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_link' , @level2type = N'COLUMN' , @level2name = N'f_config_type';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'主机地址' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_link' , @level2type = N'COLUMN' , @level2name = N'f_host';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'端口' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_link' , @level2type = N'COLUMN' , @level2name = N'f_port';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_link' , @level2type = N'COLUMN' , @level2name = N'f_user_name';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'密码' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_link' , @level2type = N'COLUMN' , @level2name = N'f_password';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'服务名称' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_link' , @level2type = N'COLUMN' , @level2name = N'f_service_name';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'描述' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_link' , @level2type = N'COLUMN' , @level2name = N'f_description';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'排序' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_link' , @level2type = N'COLUMN' , @level2name = N'f_sort_code';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'有效标志' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_link' , @level2type = N'COLUMN' , @level2name = N'f_enabled_mark';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'创建时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_link' , @level2type = N'COLUMN' , @level2name = N'f_creator_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'创建用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_link' , @level2type = N'COLUMN' , @level2name = N'f_creator_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'修改时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_link' , @level2type = N'COLUMN' , @level2name = N'f_last_modify_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'修改用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_link' , @level2type = N'COLUMN' , @level2name = N'f_last_modify_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除标志' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_link' , @level2type = N'COLUMN' , @level2name = N'f_delete_mark';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_link' , @level2type = N'COLUMN' , @level2name = N'f_delete_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_link' , @level2type = N'COLUMN' , @level2name = N'f_delete_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'表模式' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_link' , @level2type = N'COLUMN' , @level2name = N'f_db_schema';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'表空间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_link' , @level2type = N'COLUMN' , @level2name = N'f_table_space';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'oracle参数' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_link' , @level2type = N'COLUMN' , @level2name = N'f_oracle_param';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'自定义连接语句' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_link' , @level2type = N'COLUMN' , @level2name = N'f_connection_str';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'租户id' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_link' , @level2type = N'COLUMN' , @level2name = N'f_tenant_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'数据库类型' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_link' , @level2type = N'COLUMN' , @level2name = N'f_db_type';

CREATE TABLE base_tenant_log (
  f_id nvarchar(255) NOT NULL, 
  f_tenant_id nvarchar(50), 
  f_login_account nvarchar(50), 
  f_login_ip_address nvarchar(50), 
  f_login_ip_address_name nvarchar(50), 
  f_login_source_website nvarchar(255), 
  f_login_time datetime, 
  f_description nvarchar(500), 
  f_sort_code bigint, 
  f_creator_time datetime, 
  f_creator_user_id nvarchar(50), 
  f_last_modify_time datetime, 
  f_last_modify_user_id nvarchar(50), 
  f_delete_mark int, 
  f_delete_time datetime, 
  f_delete_user_id nvarchar(50),
   PRIMARY KEY (f_id)
);
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'租户日志表' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_log';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'自然主键' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_log' , @level2type = N'COLUMN' , @level2name = N'f_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'租户主键' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_log' , @level2type = N'COLUMN' , @level2name = N'f_tenant_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'登录账户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_log' , @level2type = N'COLUMN' , @level2name = N'f_login_account';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'IP地址' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_log' , @level2type = N'COLUMN' , @level2name = N'f_login_ip_address';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'IP所在城市' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_log' , @level2type = N'COLUMN' , @level2name = N'f_login_ip_address_name';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'来源网站' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_log' , @level2type = N'COLUMN' , @level2name = N'f_login_source_website';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'登录时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_log' , @level2type = N'COLUMN' , @level2name = N'f_login_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'描述' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_log' , @level2type = N'COLUMN' , @level2name = N'f_description';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'排序' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_log' , @level2type = N'COLUMN' , @level2name = N'f_sort_code';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'创建时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_log' , @level2type = N'COLUMN' , @level2name = N'f_creator_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'创建用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_log' , @level2type = N'COLUMN' , @level2name = N'f_creator_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'修改时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_log' , @level2type = N'COLUMN' , @level2name = N'f_last_modify_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'修改用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_log' , @level2type = N'COLUMN' , @level2name = N'f_last_modify_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除标志' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_log' , @level2type = N'COLUMN' , @level2name = N'f_delete_mark';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_log' , @level2type = N'COLUMN' , @level2name = N'f_delete_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_log' , @level2type = N'COLUMN' , @level2name = N'f_delete_user_id';

CREATE TABLE base_tenant_socials (
  f_id nvarchar(50) NOT NULL, 
  f_user_id nvarchar(50), 
  f_account nvarchar(50), 
  f_account_name nvarchar(255), 
  f_social_type nvarchar(50), 
  f_social_id nvarchar(100), 
  f_social_name nvarchar(100), 
  f_tenant_id nvarchar(100), 
  f_description nvarchar(100), 
  f_sort_code bigint, 
  f_creator_user_id nvarchar(50), 
  f_creator_time datetime, 
  f_last_modify_time datetime, 
  f_last_modify_user_id nvarchar(50), 
  f_delete_mark int, 
  f_delete_time datetime, 
  f_delete_user_id nvarchar(50),
   PRIMARY KEY (f_id)
);
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'多租户第三方绑定表' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_socials';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'自然主键' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_socials' , @level2type = N'COLUMN' , @level2name = N'f_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'用户id' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_socials' , @level2type = N'COLUMN' , @level2name = N'f_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'用户账号' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_socials' , @level2type = N'COLUMN' , @level2name = N'f_account';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'用户账号名称' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_socials' , @level2type = N'COLUMN' , @level2name = N'f_account_name';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'第三方类型' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_socials' , @level2type = N'COLUMN' , @level2name = N'f_social_type';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'第三方账号id' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_socials' , @level2type = N'COLUMN' , @level2name = N'f_social_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'第三方账号' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_socials' , @level2type = N'COLUMN' , @level2name = N'f_social_name';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'租户id' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_socials' , @level2type = N'COLUMN' , @level2name = N'f_tenant_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'备注' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_socials' , @level2type = N'COLUMN' , @level2name = N'f_description';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'排序' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_socials' , @level2type = N'COLUMN' , @level2name = N'f_sort_code';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'创建用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_socials' , @level2type = N'COLUMN' , @level2name = N'f_creator_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'创建时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_socials' , @level2type = N'COLUMN' , @level2name = N'f_creator_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'修改时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_socials' , @level2type = N'COLUMN' , @level2name = N'f_last_modify_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'修改用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_socials' , @level2type = N'COLUMN' , @level2name = N'f_last_modify_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除标记' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_socials' , @level2type = N'COLUMN' , @level2name = N'f_delete_mark';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_socials' , @level2type = N'COLUMN' , @level2name = N'f_delete_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_socials' , @level2type = N'COLUMN' , @level2name = N'f_delete_user_id';

INSERT INTO base_tenant_account (f_id, f_account, f_password, f_real_name, f_gender, f_is_administrator, f_description, f_sort_code, f_enabled_mark, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id, f_mobile_phone) VALUES ('47ff0279-aa26a4fbeb59f630c8776f759', 'admin', '14e1b600b1fd579f47433b88e8d85291', N'管理员', 1, 1, 'admin', 1, 1, '2021-09-18T18:01:08', '1', NULL, NULL, NULL, NULL, NULL, NULL, NULL);

