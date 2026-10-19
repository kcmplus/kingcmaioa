CREATE TABLE base_authorize (
  f_id nvarchar(50) NOT NULL, 
  f_item_type nvarchar(50), 
  f_item_id nvarchar(50), 
  f_object_type nvarchar(50), 
  f_object_id nvarchar(50), 
  f_sort_code bigint, 
  f_creator_time datetime, 
  f_creator_user_id nvarchar(50), 
  f_last_modify_time datetime, 
  f_last_modify_user_id nvarchar(50), 
  f_delete_time datetime, 
  f_delete_user_id nvarchar(50), 
  f_delete_mark int,
   PRIMARY KEY (f_id)
);
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'操作权限' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_authorize';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'自然主键' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_authorize' , @level2type = N'COLUMN' , @level2name = N'f_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'项目类型' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_authorize' , @level2type = N'COLUMN' , @level2name = N'f_item_type';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'项目主键' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_authorize' , @level2type = N'COLUMN' , @level2name = N'f_item_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'对象类型' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_authorize' , @level2type = N'COLUMN' , @level2name = N'f_object_type';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'对象主键' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_authorize' , @level2type = N'COLUMN' , @level2name = N'f_object_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'排序' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_authorize' , @level2type = N'COLUMN' , @level2name = N'f_sort_code';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'创建时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_authorize' , @level2type = N'COLUMN' , @level2name = N'f_creator_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'创建用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_authorize' , @level2type = N'COLUMN' , @level2name = N'f_creator_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'修改时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_authorize' , @level2type = N'COLUMN' , @level2name = N'f_last_modify_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'修改用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_authorize' , @level2type = N'COLUMN' , @level2name = N'f_last_modify_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_authorize' , @level2type = N'COLUMN' , @level2name = N'f_delete_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_authorize' , @level2type = N'COLUMN' , @level2name = N'f_delete_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除标志' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_authorize' , @level2type = N'COLUMN' , @level2name = N'f_delete_mark';

CREATE TABLE base_db_link (
  f_id nvarchar(50) NOT NULL, 
  f_full_name nvarchar(200), 
  f_db_type nvarchar(50), 
  f_host nvarchar(50), 
  f_port int, 
  f_user_name nvarchar(50), 
  f_password nvarchar(100), 
  f_service_name nvarchar(50), 
  f_description nvarchar(500), 
  f_db_schema nvarchar(50), 
  f_table_space nvarchar(50), 
  f_oracle_param nvarchar(500), 
  f_oracle_extend int, 
  f_sort_code bigint, 
  f_creator_time datetime, 
  f_creator_user_id nvarchar(50), 
  f_last_modify_time datetime, 
  f_last_modify_user_id nvarchar(50), 
  f_delete_time datetime, 
  f_delete_user_id nvarchar(50), 
  f_delete_mark int, 
  f_tenant_id nvarchar(255),
   PRIMARY KEY (f_id)
);
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'数据连接' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_db_link';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'自然主键' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_db_link' , @level2type = N'COLUMN' , @level2name = N'f_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'连接名称' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_db_link' , @level2type = N'COLUMN' , @level2name = N'f_full_name';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'连接驱动' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_db_link' , @level2type = N'COLUMN' , @level2name = N'f_db_type';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'主机地址' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_db_link' , @level2type = N'COLUMN' , @level2name = N'f_host';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'端口' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_db_link' , @level2type = N'COLUMN' , @level2name = N'f_port';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_db_link' , @level2type = N'COLUMN' , @level2name = N'f_user_name';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'密码' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_db_link' , @level2type = N'COLUMN' , @level2name = N'f_password';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'服务名称' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_db_link' , @level2type = N'COLUMN' , @level2name = N'f_service_name';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'描述或说明' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_db_link' , @level2type = N'COLUMN' , @level2name = N'f_description';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'模式' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_db_link' , @level2type = N'COLUMN' , @level2name = N'f_db_schema';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'表空间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_db_link' , @level2type = N'COLUMN' , @level2name = N'f_table_space';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'oracle连接参数' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_db_link' , @level2type = N'COLUMN' , @level2name = N'f_oracle_param';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'Oracle扩展开关 1:开启 0:关闭' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_db_link' , @level2type = N'COLUMN' , @level2name = N'f_oracle_extend';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'排序' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_db_link' , @level2type = N'COLUMN' , @level2name = N'f_sort_code';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'创建时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_db_link' , @level2type = N'COLUMN' , @level2name = N'f_creator_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'创建用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_db_link' , @level2type = N'COLUMN' , @level2name = N'f_creator_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'修改时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_db_link' , @level2type = N'COLUMN' , @level2name = N'f_last_modify_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'修改用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_db_link' , @level2type = N'COLUMN' , @level2name = N'f_last_modify_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_db_link' , @level2type = N'COLUMN' , @level2name = N'f_delete_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_db_link' , @level2type = N'COLUMN' , @level2name = N'f_delete_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除标志' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_db_link' , @level2type = N'COLUMN' , @level2name = N'f_delete_mark';

CREATE TABLE base_message (
  f_id nvarchar(50) NOT NULL, 
  f_type int, 
  f_title nvarchar(200), 
  f_flow_type int, 
  f_user_id nvarchar(50), 
  f_is_read int, 
  f_read_time datetime, 
  f_read_count int, 
  f_sort_code bigint, 
  f_creator_time datetime, 
  f_creator_user_id nvarchar(50), 
  f_last_modify_time datetime, 
  f_last_modify_user_id nvarchar(50), 
  f_delete_time datetime, 
  f_delete_user_id nvarchar(50), 
  f_delete_mark int, 
  f_body_text nvarchar(MAX),
   PRIMARY KEY (f_id)
);
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'消息实例' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_message';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'自然主键' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_message' , @level2type = N'COLUMN' , @level2name = N'f_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'类型(1-公告 2-流程 3-系统 4-日程)' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_message' , @level2type = N'COLUMN' , @level2name = N'f_type';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'标题' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_message' , @level2type = N'COLUMN' , @level2name = N'f_title';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'流程类型(1:审批 2:委托)' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_message' , @level2type = N'COLUMN' , @level2name = N'f_flow_type';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'用户id' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_message' , @level2type = N'COLUMN' , @level2name = N'f_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'是否阅读' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_message' , @level2type = N'COLUMN' , @level2name = N'f_is_read';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'阅读时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_message' , @level2type = N'COLUMN' , @level2name = N'f_read_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'阅读次数' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_message' , @level2type = N'COLUMN' , @level2name = N'f_read_count';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'排序' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_message' , @level2type = N'COLUMN' , @level2name = N'f_sort_code';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'创建时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_message' , @level2type = N'COLUMN' , @level2name = N'f_creator_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'创建用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_message' , @level2type = N'COLUMN' , @level2name = N'f_creator_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'修改时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_message' , @level2type = N'COLUMN' , @level2name = N'f_last_modify_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'修改用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_message' , @level2type = N'COLUMN' , @level2name = N'f_last_modify_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_message' , @level2type = N'COLUMN' , @level2name = N'f_delete_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_message' , @level2type = N'COLUMN' , @level2name = N'f_delete_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除标志' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_message' , @level2type = N'COLUMN' , @level2name = N'f_delete_mark';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'内容' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_message' , @level2type = N'COLUMN' , @level2name = N'f_body_text';

CREATE TABLE base_module (
  f_id nvarchar(50) NOT NULL, 
  f_parent_id nvarchar(50), 
  f_type int, 
  f_full_name nvarchar(200), 
  f_en_code nvarchar(200), 
  f_system_id nvarchar(50), 
  f_description nvarchar(500), 
  f_enabled_mark int, 
  f_sort_code bigint, 
  f_creator_time datetime, 
  f_creator_user_id nvarchar(50), 
  f_last_modify_time datetime, 
  f_last_modify_user_id nvarchar(50), 
  f_delete_time datetime, 
  f_delete_user_id nvarchar(50), 
  f_delete_mark int, 
  f_category nvarchar(50), 
  f_url_address nvarchar(500), 
  f_page_address nvarchar(500), 
  f_icon nvarchar(500), 
  f_link_target nvarchar(50), 
  f_property_json nvarchar(MAX), 
  f_module_id nvarchar(50),
   PRIMARY KEY (f_id)
);
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'应用菜单' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_module';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'自然主键' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_module' , @level2type = N'COLUMN' , @level2name = N'f_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'上级id' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_module' , @level2type = N'COLUMN' , @level2name = N'f_parent_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'类型(1-目录 2-正文)' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_module' , @level2type = N'COLUMN' , @level2name = N'f_type';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'名称' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_module' , @level2type = N'COLUMN' , @level2name = N'f_full_name';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'编码（Key）' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_module' , @level2type = N'COLUMN' , @level2name = N'f_en_code';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'应用id' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_module' , @level2type = N'COLUMN' , @level2name = N'f_system_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'描述或说明' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_module' , @level2type = N'COLUMN' , @level2name = N'f_description';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'有效标志(0-禁用，1-启用)' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_module' , @level2type = N'COLUMN' , @level2name = N'f_enabled_mark';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'排序' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_module' , @level2type = N'COLUMN' , @level2name = N'f_sort_code';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'创建时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_module' , @level2type = N'COLUMN' , @level2name = N'f_creator_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'创建用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_module' , @level2type = N'COLUMN' , @level2name = N'f_creator_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'修改时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_module' , @level2type = N'COLUMN' , @level2name = N'f_last_modify_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'修改用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_module' , @level2type = N'COLUMN' , @level2name = N'f_last_modify_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_module' , @level2type = N'COLUMN' , @level2name = N'f_delete_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_module' , @level2type = N'COLUMN' , @level2name = N'f_delete_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除标志' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_module' , @level2type = N'COLUMN' , @level2name = N'f_delete_mark';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'平台分类（WEB，APP）' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_module' , @level2type = N'COLUMN' , @level2name = N'f_category';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'功能地址' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_module' , @level2type = N'COLUMN' , @level2name = N'f_url_address';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'页面地址' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_module' , @level2type = N'COLUMN' , @level2name = N'f_page_address';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'菜单图标' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_module' , @level2type = N'COLUMN' , @level2name = N'f_icon';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'链接目标' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_module' , @level2type = N'COLUMN' , @level2name = N'f_link_target';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'扩展属性' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_module' , @level2type = N'COLUMN' , @level2name = N'f_property_json';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'关联功能id' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_module' , @level2type = N'COLUMN' , @level2name = N'f_module_id';

CREATE TABLE base_msg_account (
  f_id nvarchar(50) NOT NULL, 
  f_category nvarchar(50), 
  f_full_name nvarchar(200), 
  f_en_code nvarchar(200), 
  f_channel int, 
  f_sms_signature nvarchar(50), 
  f_app_id nvarchar(50), 
  f_app_secret nvarchar(500), 
  f_end_point nvarchar(50), 
  f_sdk_app_id nvarchar(50), 
  f_app_key nvarchar(50), 
  f_zone_name nvarchar(50), 
  f_zone_param nvarchar(50), 
  f_sort_code bigint, 
  f_description nvarchar(500), 
  f_enabled_mark int, 
  f_creator_time datetime, 
  f_creator_user_id nvarchar(50), 
  f_last_modify_time datetime, 
  f_last_modify_user_id nvarchar(50), 
  f_delete_time datetime, 
  f_delete_user_id nvarchar(50), 
  f_delete_mark int,
   PRIMARY KEY (f_id)
);
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'账号配置表' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_account';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'主键id' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_account' , @level2type = N'COLUMN' , @level2name = N'f_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'分类' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_account' , @level2type = N'COLUMN' , @level2name = N'f_category';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'名称' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_account' , @level2type = N'COLUMN' , @level2name = N'f_full_name';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'编码' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_account' , @level2type = N'COLUMN' , @level2name = N'f_en_code';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'渠道' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_account' , @level2type = N'COLUMN' , @level2name = N'f_channel';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'短信签名' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_account' , @level2type = N'COLUMN' , @level2name = N'f_sms_signature';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'应用ID' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_account' , @level2type = N'COLUMN' , @level2name = N'f_app_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'应用Secret' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_account' , @level2type = N'COLUMN' , @level2name = N'f_app_secret';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'EndPoint（阿里云）' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_account' , @level2type = N'COLUMN' , @level2name = N'f_end_point';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'SDK AppID（腾讯云）' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_account' , @level2type = N'COLUMN' , @level2name = N'f_sdk_app_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'AppKey（腾讯云）' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_account' , @level2type = N'COLUMN' , @level2name = N'f_app_key';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'地域域名（腾讯云）' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_account' , @level2type = N'COLUMN' , @level2name = N'f_zone_name';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'地域参数（腾讯云）' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_account' , @level2type = N'COLUMN' , @level2name = N'f_zone_param';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'排序' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_account' , @level2type = N'COLUMN' , @level2name = N'f_sort_code';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'描述或说明' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_account' , @level2type = N'COLUMN' , @level2name = N'f_description';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'有效标志(0-禁用，1-启用)' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_account' , @level2type = N'COLUMN' , @level2name = N'f_enabled_mark';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'创建时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_account' , @level2type = N'COLUMN' , @level2name = N'f_creator_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'创建用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_account' , @level2type = N'COLUMN' , @level2name = N'f_creator_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'修改时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_account' , @level2type = N'COLUMN' , @level2name = N'f_last_modify_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'修改用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_account' , @level2type = N'COLUMN' , @level2name = N'f_last_modify_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_account' , @level2type = N'COLUMN' , @level2name = N'f_delete_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_account' , @level2type = N'COLUMN' , @level2name = N'f_delete_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除标志' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_account' , @level2type = N'COLUMN' , @level2name = N'f_delete_mark';

CREATE TABLE base_msg_send (
  f_id nvarchar(50) NOT NULL, 
  f_full_name nvarchar(200), 
  f_en_code nvarchar(200), 
  f_description nvarchar(500), 
  f_enabled_mark int, 
  f_sort_code bigint, 
  f_creator_time datetime, 
  f_creator_user_id nvarchar(50), 
  f_last_modify_time datetime, 
  f_last_modify_user_id nvarchar(50), 
  f_delete_time datetime, 
  f_delete_user_id nvarchar(50), 
  f_delete_mark int, 
  f_template_type nvarchar(50),
   PRIMARY KEY (f_id)
);
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'消息发送配置表' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_send';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'主键id' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_send' , @level2type = N'COLUMN' , @level2name = N'f_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'名称' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_send' , @level2type = N'COLUMN' , @level2name = N'f_full_name';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'编码' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_send' , @level2type = N'COLUMN' , @level2name = N'f_en_code';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'描述或说明' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_send' , @level2type = N'COLUMN' , @level2name = N'f_description';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'有效标志(0-禁用，1-启用)' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_send' , @level2type = N'COLUMN' , @level2name = N'f_enabled_mark';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'排序' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_send' , @level2type = N'COLUMN' , @level2name = N'f_sort_code';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'创建时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_send' , @level2type = N'COLUMN' , @level2name = N'f_creator_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'创建用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_send' , @level2type = N'COLUMN' , @level2name = N'f_creator_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'修改时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_send' , @level2type = N'COLUMN' , @level2name = N'f_last_modify_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'修改用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_send' , @level2type = N'COLUMN' , @level2name = N'f_last_modify_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_send' , @level2type = N'COLUMN' , @level2name = N'f_delete_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_send' , @level2type = N'COLUMN' , @level2name = N'f_delete_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除标志' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_send' , @level2type = N'COLUMN' , @level2name = N'f_delete_mark';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'模板类型' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_send' , @level2type = N'COLUMN' , @level2name = N'f_template_type';

CREATE TABLE base_msg_send_template (
  f_id nvarchar(50) NOT NULL, 
  f_send_config_id nvarchar(50), 
  f_message_type nvarchar(50), 
  f_template_id nvarchar(50), 
  f_account_config_id nvarchar(50), 
  f_description nvarchar(500), 
  f_enabled_mark int, 
  f_sort_code bigint, 
  f_creator_time datetime, 
  f_creator_user_id nvarchar(50), 
  f_last_modify_time datetime, 
  f_last_modify_user_id nvarchar(50), 
  f_delete_time datetime, 
  f_delete_user_id nvarchar(50), 
  f_delete_mark int,
   PRIMARY KEY (f_id)
);
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'发送配置模板表' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_send_template';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'主键id' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_send_template' , @level2type = N'COLUMN' , @level2name = N'f_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'消息发送配置id' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_send_template' , @level2type = N'COLUMN' , @level2name = N'f_send_config_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'消息类型' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_send_template' , @level2type = N'COLUMN' , @level2name = N'f_message_type';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'消息模板id' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_send_template' , @level2type = N'COLUMN' , @level2name = N'f_template_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'账号配置id' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_send_template' , @level2type = N'COLUMN' , @level2name = N'f_account_config_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'描述或说明' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_send_template' , @level2type = N'COLUMN' , @level2name = N'f_description';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'有效标志(0-禁用，1-启用)' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_send_template' , @level2type = N'COLUMN' , @level2name = N'f_enabled_mark';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'排序' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_send_template' , @level2type = N'COLUMN' , @level2name = N'f_sort_code';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'创建时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_send_template' , @level2type = N'COLUMN' , @level2name = N'f_creator_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'创建用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_send_template' , @level2type = N'COLUMN' , @level2name = N'f_creator_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'修改时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_send_template' , @level2type = N'COLUMN' , @level2name = N'f_last_modify_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'修改用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_send_template' , @level2type = N'COLUMN' , @level2name = N'f_last_modify_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_send_template' , @level2type = N'COLUMN' , @level2name = N'f_delete_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_send_template' , @level2type = N'COLUMN' , @level2name = N'f_delete_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除标志' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_send_template' , @level2type = N'COLUMN' , @level2name = N'f_delete_mark';

CREATE TABLE base_msg_sms_field (
  f_id nvarchar(50) NOT NULL, 
  f_template_id nvarchar(50), 
  f_field_id nvarchar(50), 
  f_sms_field nvarchar(50), 
  f_field nvarchar(50), 
  f_is_title int, 
  f_enabled_mark int, 
  f_creator_time datetime, 
  f_creator_user_id nvarchar(50), 
  f_last_modify_time datetime, 
  f_last_modify_user_id nvarchar(50), 
  f_delete_time datetime, 
  f_delete_user_id nvarchar(50), 
  f_delete_mark int, 
  f_sort_code bigint, 
  f_tenant_id nvarchar(255),
   PRIMARY KEY (f_id)
);
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'短信变量表' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_sms_field';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'主键id' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_sms_field' , @level2type = N'COLUMN' , @level2name = N'f_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'消息模板id' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_sms_field' , @level2type = N'COLUMN' , @level2name = N'f_template_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'参数id' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_sms_field' , @level2type = N'COLUMN' , @level2name = N'f_field_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'短信变量' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_sms_field' , @level2type = N'COLUMN' , @level2name = N'f_sms_field';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'参数' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_sms_field' , @level2type = N'COLUMN' , @level2name = N'f_field';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'是否标题' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_sms_field' , @level2type = N'COLUMN' , @level2name = N'f_is_title';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'有效标志(0-禁用，1-启用)' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_sms_field' , @level2type = N'COLUMN' , @level2name = N'f_enabled_mark';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'创建时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_sms_field' , @level2type = N'COLUMN' , @level2name = N'f_creator_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'创建用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_sms_field' , @level2type = N'COLUMN' , @level2name = N'f_creator_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'修改时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_sms_field' , @level2type = N'COLUMN' , @level2name = N'f_last_modify_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'修改用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_sms_field' , @level2type = N'COLUMN' , @level2name = N'f_last_modify_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_sms_field' , @level2type = N'COLUMN' , @level2name = N'f_delete_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_sms_field' , @level2type = N'COLUMN' , @level2name = N'f_delete_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除标志' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_sms_field' , @level2type = N'COLUMN' , @level2name = N'f_delete_mark';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'排序' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_sms_field' , @level2type = N'COLUMN' , @level2name = N'f_sort_code';

CREATE TABLE base_msg_template (
  f_id nvarchar(50) NOT NULL, 
  f_full_name nvarchar(200), 
  f_en_code nvarchar(200), 
  f_message_type nvarchar(50), 
  f_title nvarchar(200), 
  f_content nvarchar(MAX), 
  f_template_code nvarchar(50), 
  f_description nvarchar(500), 
  f_enabled_mark int, 
  f_sort_code bigint, 
  f_creator_time datetime, 
  f_creator_user_id nvarchar(50), 
  f_last_modify_time datetime, 
  f_last_modify_user_id nvarchar(50), 
  f_delete_time datetime, 
  f_delete_user_id nvarchar(50), 
  f_delete_mark int, 
  f_template_type nvarchar(50),
   PRIMARY KEY (f_id)
);
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'消息模板表' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_template';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'主键id' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_template' , @level2type = N'COLUMN' , @level2name = N'f_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'名称' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_template' , @level2type = N'COLUMN' , @level2name = N'f_full_name';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'编码' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_template' , @level2type = N'COLUMN' , @level2name = N'f_en_code';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'消息类型' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_template' , @level2type = N'COLUMN' , @level2name = N'f_message_type';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'消息标题' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_template' , @level2type = N'COLUMN' , @level2name = N'f_title';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'消息内容' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_template' , @level2type = N'COLUMN' , @level2name = N'f_content';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'模板编号' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_template' , @level2type = N'COLUMN' , @level2name = N'f_template_code';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'描述或说明' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_template' , @level2type = N'COLUMN' , @level2name = N'f_description';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'有效标志(0-禁用，1-启用)' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_template' , @level2type = N'COLUMN' , @level2name = N'f_enabled_mark';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'排序' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_template' , @level2type = N'COLUMN' , @level2name = N'f_sort_code';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'创建时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_template' , @level2type = N'COLUMN' , @level2name = N'f_creator_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'创建用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_template' , @level2type = N'COLUMN' , @level2name = N'f_creator_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'修改时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_template' , @level2type = N'COLUMN' , @level2name = N'f_last_modify_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'修改用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_template' , @level2type = N'COLUMN' , @level2name = N'f_last_modify_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_template' , @level2type = N'COLUMN' , @level2name = N'f_delete_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_template' , @level2type = N'COLUMN' , @level2name = N'f_delete_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除标志' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_template' , @level2type = N'COLUMN' , @level2name = N'f_delete_mark';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'模板类型' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_template' , @level2type = N'COLUMN' , @level2name = N'f_template_type';

CREATE TABLE base_msg_template_param (
  f_id nvarchar(50) NOT NULL, 
  f_template_id nvarchar(50), 
  f_field nvarchar(50), 
  f_field_name nvarchar(50), 
  f_enabled_mark int, 
  f_creator_time datetime, 
  f_creator_user_id nvarchar(50), 
  f_last_modify_time datetime, 
  f_last_modify_user_id nvarchar(50), 
  f_delete_time datetime, 
  f_delete_user_id nvarchar(50), 
  f_delete_mark int, 
  f_sort_code bigint, 
  f_tenant_id nvarchar(50),
   PRIMARY KEY (f_id)
);
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'消息模板参数表' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_template_param';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'主键id' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_template_param' , @level2type = N'COLUMN' , @level2name = N'f_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'消息模板id' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_template_param' , @level2type = N'COLUMN' , @level2name = N'f_template_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'参数名称' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_template_param' , @level2type = N'COLUMN' , @level2name = N'f_field';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'参数说明' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_template_param' , @level2type = N'COLUMN' , @level2name = N'f_field_name';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'有效标志(0-禁用，1-启用)' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_template_param' , @level2type = N'COLUMN' , @level2name = N'f_enabled_mark';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'创建时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_template_param' , @level2type = N'COLUMN' , @level2name = N'f_creator_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'创建用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_template_param' , @level2type = N'COLUMN' , @level2name = N'f_creator_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'修改时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_template_param' , @level2type = N'COLUMN' , @level2name = N'f_last_modify_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'修改用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_template_param' , @level2type = N'COLUMN' , @level2name = N'f_last_modify_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_template_param' , @level2type = N'COLUMN' , @level2name = N'f_delete_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_template_param' , @level2type = N'COLUMN' , @level2name = N'f_delete_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除标志' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_template_param' , @level2type = N'COLUMN' , @level2name = N'f_delete_mark';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'排序' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_template_param' , @level2type = N'COLUMN' , @level2name = N'f_sort_code';

CREATE TABLE base_role (
  f_id nvarchar(50) NOT NULL, 
  f_full_name nvarchar(200), 
  f_en_code nvarchar(200), 
  f_type nvarchar(50), 
  f_property_json nvarchar(MAX), 
  f_global_mark int, 
  f_description nvarchar(500), 
  f_enabled_mark int, 
  f_sort_code bigint, 
  f_creator_time datetime, 
  f_creator_user_id nvarchar(50), 
  f_last_modify_time datetime, 
  f_last_modify_user_id nvarchar(50), 
  f_delete_time datetime, 
  f_delete_user_id nvarchar(50), 
  f_delete_mark int,
   PRIMARY KEY (f_id)
);
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'系统角色' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_role';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'自然主键' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_role' , @level2type = N'COLUMN' , @level2name = N'f_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'角色名称' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_role' , @level2type = N'COLUMN' , @level2name = N'f_full_name';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'角色编号' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_role' , @level2type = N'COLUMN' , @level2name = N'f_en_code';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'角色类型：user,Organize,Position' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_role' , @level2type = N'COLUMN' , @level2name = N'f_type';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'扩展属性' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_role' , @level2type = N'COLUMN' , @level2name = N'f_property_json';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'是否系统：1是，其他不是' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_role' , @level2type = N'COLUMN' , @level2name = N'f_global_mark';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'描述或说明' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_role' , @level2type = N'COLUMN' , @level2name = N'f_description';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'有效标志(0-禁用，1-启用)' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_role' , @level2type = N'COLUMN' , @level2name = N'f_enabled_mark';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'排序' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_role' , @level2type = N'COLUMN' , @level2name = N'f_sort_code';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'创建时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_role' , @level2type = N'COLUMN' , @level2name = N'f_creator_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'创建用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_role' , @level2type = N'COLUMN' , @level2name = N'f_creator_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'修改时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_role' , @level2type = N'COLUMN' , @level2name = N'f_last_modify_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'修改用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_role' , @level2type = N'COLUMN' , @level2name = N'f_last_modify_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_role' , @level2type = N'COLUMN' , @level2name = N'f_delete_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_role' , @level2type = N'COLUMN' , @level2name = N'f_delete_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除标志' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_role' , @level2type = N'COLUMN' , @level2name = N'f_delete_mark';

CREATE TABLE base_sys_config (
  f_id nvarchar(50) NOT NULL, 
  f_full_name nvarchar(50), 
  f_key nvarchar(50), 
  f_value nvarchar(MAX), 
  f_category nvarchar(50), 
  f_sort_code bigint, 
  f_creator_time datetime, 
  f_creator_user_id nvarchar(50), 
  f_last_modify_time datetime, 
  f_last_modify_user_id nvarchar(50), 
  f_delete_time datetime, 
  f_delete_user_id nvarchar(50), 
  f_delete_mark int,
   PRIMARY KEY (f_id)
);
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'系统配置' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_sys_config';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'自然主键' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_sys_config' , @level2type = N'COLUMN' , @level2name = N'f_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'名称' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_sys_config' , @level2type = N'COLUMN' , @level2name = N'f_full_name';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'键' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_sys_config' , @level2type = N'COLUMN' , @level2name = N'f_key';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'值' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_sys_config' , @level2type = N'COLUMN' , @level2name = N'f_value';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'分类' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_sys_config' , @level2type = N'COLUMN' , @level2name = N'f_category';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'排序' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_sys_config' , @level2type = N'COLUMN' , @level2name = N'f_sort_code';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'创建时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_sys_config' , @level2type = N'COLUMN' , @level2name = N'f_creator_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'创建用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_sys_config' , @level2type = N'COLUMN' , @level2name = N'f_creator_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'修改时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_sys_config' , @level2type = N'COLUMN' , @level2name = N'f_last_modify_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'修改用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_sys_config' , @level2type = N'COLUMN' , @level2name = N'f_last_modify_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_sys_config' , @level2type = N'COLUMN' , @level2name = N'f_delete_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_sys_config' , @level2type = N'COLUMN' , @level2name = N'f_delete_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除标志' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_sys_config' , @level2type = N'COLUMN' , @level2name = N'f_delete_mark';

CREATE TABLE base_sys_log (
  f_id nvarchar(50) NOT NULL, 
  f_user_id nvarchar(50), 
  f_user_name nvarchar(100), 
  f_type int, 
  f_level int, 
  f_ip_address nvarchar(50), 
  f_ip_address_name nvarchar(50), 
  f_request_url nvarchar(500), 
  f_request_method nvarchar(50), 
  f_request_duration int, 
  f_json nvarchar(MAX), 
  f_plat_form nvarchar(500), 
  f_creator_user_id nvarchar(50), 
  f_last_modify_time datetime, 
  f_last_modify_user_id nvarchar(50), 
  f_delete_time datetime, 
  f_delete_user_id nvarchar(50), 
  f_delete_mark int, 
  f_module_id nvarchar(50), 
  f_module_name nvarchar(50), 
  f_object_id nvarchar(50), 
  f_description nvarchar(500), 
  f_sort_code bigint, 
  f_creator_time datetime, 
  f_browser nvarchar(50), 
  f_request_param nvarchar(MAX), 
  f_request_target nvarchar(MAX), 
  f_login_mark int, 
  f_login_type int,
   PRIMARY KEY (f_id)
);
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'系统日志' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_sys_log';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'自然主键' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_sys_log' , @level2type = N'COLUMN' , @level2name = N'f_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'用户主键' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_sys_log' , @level2type = N'COLUMN' , @level2name = N'f_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'用户主键' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_sys_log' , @level2type = N'COLUMN' , @level2name = N'f_user_name';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'日志类型' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_sys_log' , @level2type = N'COLUMN' , @level2name = N'f_type';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'日志级别' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_sys_log' , @level2type = N'COLUMN' , @level2name = N'f_level';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'IP地址' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_sys_log' , @level2type = N'COLUMN' , @level2name = N'f_ip_address';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'IP所在城市' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_sys_log' , @level2type = N'COLUMN' , @level2name = N'f_ip_address_name';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'请求地址' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_sys_log' , @level2type = N'COLUMN' , @level2name = N'f_request_url';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'请求方法' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_sys_log' , @level2type = N'COLUMN' , @level2name = N'f_request_method';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'请求耗时' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_sys_log' , @level2type = N'COLUMN' , @level2name = N'f_request_duration';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'日志内容' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_sys_log' , @level2type = N'COLUMN' , @level2name = N'f_json';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'平台设备' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_sys_log' , @level2type = N'COLUMN' , @level2name = N'f_plat_form';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'创建用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_sys_log' , @level2type = N'COLUMN' , @level2name = N'f_creator_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'修改时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_sys_log' , @level2type = N'COLUMN' , @level2name = N'f_last_modify_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'修改用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_sys_log' , @level2type = N'COLUMN' , @level2name = N'f_last_modify_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_sys_log' , @level2type = N'COLUMN' , @level2name = N'f_delete_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_sys_log' , @level2type = N'COLUMN' , @level2name = N'f_delete_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除标志' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_sys_log' , @level2type = N'COLUMN' , @level2name = N'f_delete_mark';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'功能主键' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_sys_log' , @level2type = N'COLUMN' , @level2name = N'f_module_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'功能名称' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_sys_log' , @level2type = N'COLUMN' , @level2name = N'f_module_name';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'对象Id' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_sys_log' , @level2type = N'COLUMN' , @level2name = N'f_object_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'描述或说明' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_sys_log' , @level2type = N'COLUMN' , @level2name = N'f_description';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'排序' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_sys_log' , @level2type = N'COLUMN' , @level2name = N'f_sort_code';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'创建时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_sys_log' , @level2type = N'COLUMN' , @level2name = N'f_creator_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'浏览器' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_sys_log' , @level2type = N'COLUMN' , @level2name = N'f_browser';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'请求参数' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_sys_log' , @level2type = N'COLUMN' , @level2name = N'f_request_param';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'请求方法' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_sys_log' , @level2type = N'COLUMN' , @level2name = N'f_request_target';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'是否登录成功标志' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_sys_log' , @level2type = N'COLUMN' , @level2name = N'f_login_mark';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'登录类型' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_sys_log' , @level2type = N'COLUMN' , @level2name = N'f_login_type';

CREATE TABLE base_tenant (
  f_id nvarchar(50) NOT NULL, 
  f_en_code nvarchar(50), 
  f_company_name nvarchar(50), 
  f_description nvarchar(500), 
  f_sort_code bigint CONSTRAINT DF_base_tenant_f_sort_code DEFAULT 0, 
  f_enabled_mark int, 
  f_creator_time datetime, 
  f_creator_user_id nvarchar(50), 
  f_last_modify_time datetime, 
  f_last_modify_user_id nvarchar(50), 
  f_delete_mark int, 
  f_delete_time datetime, 
  f_delete_user_id nvarchar(50), 
  f_is_main int, 
  f_user_id nvarchar(50), 
  f_mobile nvarchar(255), 
  f_user_name nvarchar(50), 
  f_start_time datetime, 
  f_end_time datetime,
   PRIMARY KEY (f_id)
);
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'租户表' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'自然主键' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant' , @level2type = N'COLUMN' , @level2name = N'f_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'租户号' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant' , @level2type = N'COLUMN' , @level2name = N'f_en_code';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'企业名称' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant' , @level2type = N'COLUMN' , @level2name = N'f_company_name';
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
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'是否主租户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant' , @level2type = N'COLUMN' , @level2name = N'f_is_main';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'租户账号' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant' , @level2type = N'COLUMN' , @level2name = N'f_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'手机号' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant' , @level2type = N'COLUMN' , @level2name = N'f_mobile';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'联系人' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant' , @level2type = N'COLUMN' , @level2name = N'f_user_name';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'起始时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant' , @level2type = N'COLUMN' , @level2name = N'f_start_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'过期时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant' , @level2type = N'COLUMN' , @level2name = N'f_end_time';

CREATE TABLE base_tenant_account_relation (
  f_id nvarchar(50) NOT NULL, 
  f_app_id nvarchar(255), 
  f_source_tenant_id nvarchar(50), 
  f_target_tenant_id nvarchar(50), 
  f_source_account nvarchar(50), 
  f_target_account nvarchar(50), 
  f_creator_time datetime, 
  f_creator_user_id nvarchar(50), 
  f_last_modify_time datetime, 
  f_last_modify_user_id nvarchar(50), 
  f_delete_time datetime, 
  f_delete_user_id nvarchar(50), 
  f_delete_mark int, 
  f_sort_code bigint,
   PRIMARY KEY (f_id)
);
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'租户企业账号关系表' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_account_relation';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'主键' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_account_relation' , @level2type = N'COLUMN' , @level2name = N'f_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'目标应用' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_account_relation' , @level2type = N'COLUMN' , @level2name = N'f_app_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'来源租户号' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_account_relation' , @level2type = N'COLUMN' , @level2name = N'f_source_tenant_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'目标租户号' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_account_relation' , @level2type = N'COLUMN' , @level2name = N'f_target_tenant_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'来源第三方系统账号' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_account_relation' , @level2type = N'COLUMN' , @level2name = N'f_source_account';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'目标第三方系统账号' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_account_relation' , @level2type = N'COLUMN' , @level2name = N'f_target_account';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'创建时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_account_relation' , @level2type = N'COLUMN' , @level2name = N'f_creator_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'创建用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_account_relation' , @level2type = N'COLUMN' , @level2name = N'f_creator_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'修改时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_account_relation' , @level2type = N'COLUMN' , @level2name = N'f_last_modify_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'修改用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_account_relation' , @level2type = N'COLUMN' , @level2name = N'f_last_modify_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_account_relation' , @level2type = N'COLUMN' , @level2name = N'f_delete_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_account_relation' , @level2type = N'COLUMN' , @level2name = N'f_delete_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除标志' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_account_relation' , @level2type = N'COLUMN' , @level2name = N'f_delete_mark';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'排序' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_account_relation' , @level2type = N'COLUMN' , @level2name = N'f_sort_code';

CREATE TABLE base_tenant_app (
  f_id nvarchar(50) NOT NULL, 
  f_full_name nvarchar(50), 
  f_en_code nvarchar(200), 
  f_icon nvarchar(200), 
  f_description nvarchar(500), 
  f_enabled_mark int, 
  f_creator_time datetime, 
  f_creator_user_id nvarchar(50), 
  f_last_modify_time datetime, 
  f_last_modify_user_id nvarchar(50), 
  f_delete_time datetime, 
  f_delete_user_id nvarchar(50), 
  f_delete_mark int, 
  f_mode int, 
  f_quarantine_mode int, 
  f_link_id nvarchar(255), 
  f_sort_code bigint, 
  f_menu_type int, 
  f_db_link_id nvarchar(255), 
  f_domain nvarchar(255), 
  f_app_domain nvarchar(255), 
  f_account nvarchar(50), 
  f_password nvarchar(50),
   PRIMARY KEY (f_id)
);
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'租户应用' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_app';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'主键' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_app' , @level2type = N'COLUMN' , @level2name = N'f_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'应用名称' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_app' , @level2type = N'COLUMN' , @level2name = N'f_full_name';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'应用编号' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_app' , @level2type = N'COLUMN' , @level2name = N'f_en_code';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'系统图标' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_app' , @level2type = N'COLUMN' , @level2name = N'f_icon';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'描述或说明' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_app' , @level2type = N'COLUMN' , @level2name = N'f_description';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'有效标志(0-禁用，1-启用)' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_app' , @level2type = N'COLUMN' , @level2name = N'f_enabled_mark';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'创建时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_app' , @level2type = N'COLUMN' , @level2name = N'f_creator_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'创建用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_app' , @level2type = N'COLUMN' , @level2name = N'f_creator_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'修改时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_app' , @level2type = N'COLUMN' , @level2name = N'f_last_modify_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'修改用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_app' , @level2type = N'COLUMN' , @level2name = N'f_last_modify_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_app' , @level2type = N'COLUMN' , @level2name = N'f_delete_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_app' , @level2type = N'COLUMN' , @level2name = N'f_delete_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除标志' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_app' , @level2type = N'COLUMN' , @level2name = N'f_delete_mark';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'租户模式（0-无租户，1-多租户）' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_app' , @level2type = N'COLUMN' , @level2name = N'f_mode';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'隔离模式（0-库隔离，1-字段隔离，2-实例隔离）' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_app' , @level2type = N'COLUMN' , @level2name = N'f_quarantine_mode';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'初始库配置' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_app' , @level2type = N'COLUMN' , @level2name = N'f_link_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'排序码' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_app' , @level2type = N'COLUMN' , @level2name = N'f_sort_code';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'菜单权限类型（0-白名单 1-黑名单）' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_app' , @level2type = N'COLUMN' , @level2name = N'f_menu_type';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'实例连接库配置' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_app' , @level2type = N'COLUMN' , @level2name = N'f_db_link_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'域名' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_app' , @level2type = N'COLUMN' , @level2name = N'f_domain';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'app域名' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_app' , @level2type = N'COLUMN' , @level2name = N'f_app_domain';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'应用初始账号' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_app' , @level2type = N'COLUMN' , @level2name = N'f_account';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'应用初始密码' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_app' , @level2type = N'COLUMN' , @level2name = N'f_password';

CREATE TABLE base_tenant_app_menu (
  f_id nvarchar(50) NOT NULL, 
  f_parent_id nvarchar(50), 
  f_type int, 
  f_full_name nvarchar(200), 
  f_en_code nvarchar(200), 
  f_category nvarchar(50), 
  f_enabled_mark int, 
  f_sort_code bigint, 
  f_creator_time datetime, 
  f_creator_user_id nvarchar(50), 
  f_last_modify_time datetime, 
  f_last_modify_user_id nvarchar(50), 
  f_delete_time datetime, 
  f_delete_user_id nvarchar(50), 
  f_delete_mark int, 
  f_app_id nvarchar(50),
   PRIMARY KEY (f_id)
);
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'应用资源菜单' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_app_menu';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'自然主键' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_app_menu' , @level2type = N'COLUMN' , @level2name = N'f_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'上级id' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_app_menu' , @level2type = N'COLUMN' , @level2name = N'f_parent_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'类型(0-目录 1-正文 )' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_app_menu' , @level2type = N'COLUMN' , @level2name = N'f_type';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'名称' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_app_menu' , @level2type = N'COLUMN' , @level2name = N'f_full_name';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'编码key' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_app_menu' , @level2type = N'COLUMN' , @level2name = N'f_en_code';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'分类' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_app_menu' , @level2type = N'COLUMN' , @level2name = N'f_category';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'有效标志(0-禁用，1-启用)' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_app_menu' , @level2type = N'COLUMN' , @level2name = N'f_enabled_mark';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'排序' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_app_menu' , @level2type = N'COLUMN' , @level2name = N'f_sort_code';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'创建时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_app_menu' , @level2type = N'COLUMN' , @level2name = N'f_creator_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'创建用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_app_menu' , @level2type = N'COLUMN' , @level2name = N'f_creator_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'修改时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_app_menu' , @level2type = N'COLUMN' , @level2name = N'f_last_modify_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'修改用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_app_menu' , @level2type = N'COLUMN' , @level2name = N'f_last_modify_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_app_menu' , @level2type = N'COLUMN' , @level2name = N'f_delete_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_app_menu' , @level2type = N'COLUMN' , @level2name = N'f_delete_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除标志' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_app_menu' , @level2type = N'COLUMN' , @level2name = N'f_delete_mark';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'应用id' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_app_menu' , @level2type = N'COLUMN' , @level2name = N'f_app_id';

CREATE TABLE base_tenant_app_menu_authorize (
  f_id nvarchar(50) NOT NULL, 
  f_tenant_id nvarchar(50), 
  f_app_id nvarchar(50), 
  f_menu_id nvarchar(500), 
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
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'租户应用菜单关系表' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_app_menu_authorize';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'主键' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_app_menu_authorize' , @level2type = N'COLUMN' , @level2name = N'f_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'租户id' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_app_menu_authorize' , @level2type = N'COLUMN' , @level2name = N'f_tenant_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'应用id' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_app_menu_authorize' , @level2type = N'COLUMN' , @level2name = N'f_app_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'菜单id' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_app_menu_authorize' , @level2type = N'COLUMN' , @level2name = N'f_menu_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'排序' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_app_menu_authorize' , @level2type = N'COLUMN' , @level2name = N'f_sort_code';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'创建时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_app_menu_authorize' , @level2type = N'COLUMN' , @level2name = N'f_creator_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'创建用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_app_menu_authorize' , @level2type = N'COLUMN' , @level2name = N'f_creator_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'修改时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_app_menu_authorize' , @level2type = N'COLUMN' , @level2name = N'f_last_modify_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'修改用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_app_menu_authorize' , @level2type = N'COLUMN' , @level2name = N'f_last_modify_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除标志' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_app_menu_authorize' , @level2type = N'COLUMN' , @level2name = N'f_delete_mark';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_app_menu_authorize' , @level2type = N'COLUMN' , @level2name = N'f_delete_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_app_menu_authorize' , @level2type = N'COLUMN' , @level2name = N'f_delete_user_id';

CREATE TABLE base_tenant_app_relation (
  f_id nvarchar(50) NOT NULL, 
  f_tenant_id nvarchar(50), 
  f_app_id nvarchar(50), 
  f_enabled_mark int, 
  f_description nvarchar(500), 
  f_creator_time datetime, 
  f_creator_user_id nvarchar(50), 
  f_last_modify_time datetime, 
  f_last_modify_user_id nvarchar(50), 
  f_delete_mark int, 
  f_delete_time datetime, 
  f_delete_user_id nvarchar(50), 
  f_review_opinion nvarchar(255), 
  f_quarantine_mode int CONSTRAINT DF_base_tenant_app_relation_f_quarantine_mode DEFAULT 0, 
  f_member_num int, 
  f_invitation_code_time int, 
  f_application_type int, 
  f_database_name nvarchar(255), 
  f_sort_code bigint, 
  f_endpoint_info nvarchar(MAX), 
  f_db_link_id nvarchar(255),
   PRIMARY KEY (f_id)
);
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'租户应用关系表' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_app_relation';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'主键' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_app_relation' , @level2type = N'COLUMN' , @level2name = N'f_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'租户账号' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_app_relation' , @level2type = N'COLUMN' , @level2name = N'f_tenant_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'应用id' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_app_relation' , @level2type = N'COLUMN' , @level2name = N'f_app_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'申请状态（0-待审核，1-已通过，2-已拒绝）' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_app_relation' , @level2type = N'COLUMN' , @level2name = N'f_enabled_mark';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'申请理由' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_app_relation' , @level2type = N'COLUMN' , @level2name = N'f_description';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'创建时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_app_relation' , @level2type = N'COLUMN' , @level2name = N'f_creator_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'创建用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_app_relation' , @level2type = N'COLUMN' , @level2name = N'f_creator_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'修改时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_app_relation' , @level2type = N'COLUMN' , @level2name = N'f_last_modify_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'修改用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_app_relation' , @level2type = N'COLUMN' , @level2name = N'f_last_modify_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除标志' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_app_relation' , @level2type = N'COLUMN' , @level2name = N'f_delete_mark';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_app_relation' , @level2type = N'COLUMN' , @level2name = N'f_delete_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_app_relation' , @level2type = N'COLUMN' , @level2name = N'f_delete_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'审核意见' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_app_relation' , @level2type = N'COLUMN' , @level2name = N'f_review_opinion';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'隔离模式（0-库隔离，1-字段隔离 2-实例隔离）' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_app_relation' , @level2type = N'COLUMN' , @level2name = N'f_quarantine_mode';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'成员数量' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_app_relation' , @level2type = N'COLUMN' , @level2name = N'f_member_num';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'邀请码有效期（0-永久，1-7天，2-15天，3-30天，4-90天）' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_app_relation' , @level2type = N'COLUMN' , @level2name = N'f_invitation_code_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'申请类型（0-内部，1-外部）' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_app_relation' , @level2type = N'COLUMN' , @level2name = N'f_application_type';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'租户数据库名' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_app_relation' , @level2type = N'COLUMN' , @level2name = N'f_database_name';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'排序' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_app_relation' , @level2type = N'COLUMN' , @level2name = N'f_sort_code';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'端点信息' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_app_relation' , @level2type = N'COLUMN' , @level2name = N'f_endpoint_info';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'实例连接库配置' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_tenant_app_relation' , @level2type = N'COLUMN' , @level2name = N'f_db_link_id';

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

CREATE TABLE base_user (
  f_id nvarchar(50) NOT NULL, 
  f_full_name nvarchar(50), 
  f_account nvarchar(255), 
  f_mobile nvarchar(255), 
  f_email nvarchar(255), 
  f_head_icon nvarchar(MAX), 
  f_enabled_mark int, 
  f_creator_time datetime, 
  f_creator_user_id nvarchar(50), 
  f_last_modify_time datetime, 
  f_last_modify_user_id nvarchar(50), 
  f_delete_time datetime, 
  f_delete_user_id nvarchar(50), 
  f_delete_mark int, 
  f_tenant_id nvarchar(50), 
  f_is_administrator int, 
  f_sort_code bigint, 
  f_password nvarchar(50), 
  f_secretkey nvarchar(50), 
  f_first_log_time datetime, 
  f_first_log_ip nvarchar(50), 
  f_prev_log_time datetime, 
  f_prev_log_ip nvarchar(50), 
  f_last_log_time datetime, 
  f_last_log_ip nvarchar(50), 
  f_log_success_count int, 
  f_log_error_count int, 
  f_change_password_date datetime, 
  f_lock_mark int, 
  f_unlock_time datetime, 
  f_preference_json nvarchar(MAX),
   PRIMARY KEY (f_id)
);
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'用户表' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_user';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'主键' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_user' , @level2type = N'COLUMN' , @level2name = N'f_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'姓名' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_user' , @level2type = N'COLUMN' , @level2name = N'f_full_name';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'账户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_user' , @level2type = N'COLUMN' , @level2name = N'f_account';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'手机号码' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_user' , @level2type = N'COLUMN' , @level2name = N'f_mobile';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'电子邮箱' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_user' , @level2type = N'COLUMN' , @level2name = N'f_email';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'头像' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_user' , @level2type = N'COLUMN' , @level2name = N'f_head_icon';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'有效标志(0-禁用，1-启用)' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_user' , @level2type = N'COLUMN' , @level2name = N'f_enabled_mark';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'创建时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_user' , @level2type = N'COLUMN' , @level2name = N'f_creator_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'创建用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_user' , @level2type = N'COLUMN' , @level2name = N'f_creator_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'修改时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_user' , @level2type = N'COLUMN' , @level2name = N'f_last_modify_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'修改用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_user' , @level2type = N'COLUMN' , @level2name = N'f_last_modify_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_user' , @level2type = N'COLUMN' , @level2name = N'f_delete_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_user' , @level2type = N'COLUMN' , @level2name = N'f_delete_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除标志' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_user' , @level2type = N'COLUMN' , @level2name = N'f_delete_mark';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'租户主键' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_user' , @level2type = N'COLUMN' , @level2name = N'f_tenant_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'是否管理员' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_user' , @level2type = N'COLUMN' , @level2name = N'f_is_administrator';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'排序' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_user' , @level2type = N'COLUMN' , @level2name = N'f_sort_code';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'密码' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_user' , @level2type = N'COLUMN' , @level2name = N'f_password';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'秘钥' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_user' , @level2type = N'COLUMN' , @level2name = N'f_secretkey';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'首次登录时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_user' , @level2type = N'COLUMN' , @level2name = N'f_first_log_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'首次登录IP' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_user' , @level2type = N'COLUMN' , @level2name = N'f_first_log_ip';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'前次登录时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_user' , @level2type = N'COLUMN' , @level2name = N'f_prev_log_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'前次登录IP' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_user' , @level2type = N'COLUMN' , @level2name = N'f_prev_log_ip';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'最后登录时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_user' , @level2type = N'COLUMN' , @level2name = N'f_last_log_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'最后登录IP' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_user' , @level2type = N'COLUMN' , @level2name = N'f_last_log_ip';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'登录成功次数' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_user' , @level2type = N'COLUMN' , @level2name = N'f_log_success_count';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'登录错误次数' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_user' , @level2type = N'COLUMN' , @level2name = N'f_log_error_count';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'最后修改密码时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_user' , @level2type = N'COLUMN' , @level2name = N'f_change_password_date';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'是否锁定' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_user' , @level2type = N'COLUMN' , @level2name = N'f_lock_mark';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'解锁时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_user' , @level2type = N'COLUMN' , @level2name = N'f_unlock_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'主题外观' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_user' , @level2type = N'COLUMN' , @level2name = N'f_preference_json';

CREATE TABLE base_user_old_password (
  f_id nvarchar(50) NOT NULL, 
  f_user_id nvarchar(50), 
  f_account nvarchar(50), 
  f_old_password nvarchar(50), 
  f_secretkey nvarchar(50), 
  f_sort_code bigint, 
  f_creator_time datetime, 
  f_creator_user_id nvarchar(50), 
  f_last_modify_time datetime, 
  f_last_modify_user_id nvarchar(50), 
  f_delete_time datetime, 
  f_delete_user_id nvarchar(50), 
  f_delete_mark int, 
  f_tenant_id nvarchar(255),
   PRIMARY KEY (f_id)
);
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'用户旧密码记录表' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_user_old_password';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'自然主键' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_user_old_password' , @level2type = N'COLUMN' , @level2name = N'f_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'userid' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_user_old_password' , @level2type = N'COLUMN' , @level2name = N'f_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'账户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_user_old_password' , @level2type = N'COLUMN' , @level2name = N'f_account';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'旧密码' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_user_old_password' , @level2type = N'COLUMN' , @level2name = N'f_old_password';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'秘钥' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_user_old_password' , @level2type = N'COLUMN' , @level2name = N'f_secretkey';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'排序' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_user_old_password' , @level2type = N'COLUMN' , @level2name = N'f_sort_code';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'创建时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_user_old_password' , @level2type = N'COLUMN' , @level2name = N'f_creator_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'创建用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_user_old_password' , @level2type = N'COLUMN' , @level2name = N'f_creator_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'修改时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_user_old_password' , @level2type = N'COLUMN' , @level2name = N'f_last_modify_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'修改用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_user_old_password' , @level2type = N'COLUMN' , @level2name = N'f_last_modify_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_user_old_password' , @level2type = N'COLUMN' , @level2name = N'f_delete_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_user_old_password' , @level2type = N'COLUMN' , @level2name = N'f_delete_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除标志' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_user_old_password' , @level2type = N'COLUMN' , @level2name = N'f_delete_mark';

CREATE NONCLUSTERED INDEX i_ba_foi ON base_authorize(f_object_id);

CREATE NONCLUSTERED INDEX i_bsl_ft_frm_fru_fct ON base_sys_log(f_type, f_request_method, f_request_url, f_creator_time);

INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751088959970345413', 'module', 'XTCD', 'role', '666911261245571844', NULL, '2025-10-23T16:59:25', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751088960020677061', 'module', '643238393593952', 'role', '666911261245571844', NULL, '2025-10-23T16:59:25', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751088960062620101', 'module', '643238393593925', 'role', '666911261245571844', NULL, '2025-10-23T16:59:25', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751088960112951749', 'module', '643238393593938', 'role', '666911261245571844', NULL, '2025-10-23T16:59:25', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751088960163283397', 'module', '643238393593953', 'role', '666911261245571844', NULL, '2025-10-23T16:59:25', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751088960209420741', 'module', '643238393593954', 'role', '666911261245571844', NULL, '2025-10-23T16:59:25', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751088960255558085', 'module', '643238393593955', 'role', '666911261245571844', NULL, '2025-10-23T16:59:25', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751088960339444165', 'module', '643238393593927', 'role', '666911261245571844', NULL, '2025-10-23T16:59:25', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751088960381387205', 'module', '643238393593926', 'role', '666911261245571844', NULL, '2025-10-23T16:59:25', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751088960423330245', 'module', '643238393593928', 'role', '666911261245571844', NULL, '2025-10-23T16:59:25', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751088960465273285', 'module', '643238393593939', 'role', '666911261245571844', NULL, '2025-10-23T16:59:25', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751088960503022021', 'module', '643238393593948', 'role', '666911261245571844', NULL, '2025-10-23T16:59:25', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751088960549159365', 'module', '643238393593957', 'role', '666911261245571844', NULL, '2025-10-23T16:59:25', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751088960582713797', 'module', '643238393593967', 'role', '666911261245571844', NULL, '2025-10-23T16:59:25', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751088960637239749', 'module', '643238393593941', 'role', '666911261245571844', NULL, '2025-10-23T16:59:25', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751088960679182789', 'module', '643238393593942', 'role', '666911261245571844', NULL, '2025-10-23T16:59:25', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751088960712737221', 'module', '643238393593946', 'role', '666911261245571844', NULL, '2025-10-23T16:59:25', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751088960767263173', 'module', '643238393593944', 'role', '666911261245571844', NULL, '2025-10-23T16:59:25', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751088960813400517', 'module', '643238393593932', 'role', '666911261245571844', NULL, '2025-10-23T16:59:25', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751088960859537861', 'module', '643238393593950', 'role', '666911261245571844', NULL, '2025-10-23T16:59:25', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751088960914063813', 'module', '643238393593951', 'role', '666911261245571844', NULL, '2025-10-23T16:59:25', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751088960960201157', 'module', '643238393593960', 'role', '666911261245571844', NULL, '2025-10-23T16:59:25', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751088960993755589', 'module', '643238393593959', 'role', '666911261245571844', NULL, '2025-10-23T16:59:25', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751088961023115717', 'module', '643238393593968', 'role', '666911261245571844', NULL, '2025-10-23T16:59:25', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751088961073447365', 'module', '643238393593969', 'role', '666911261245571844', NULL, '2025-10-23T16:59:25', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751088961123779013', 'module', '643238393593970', 'role', '666911261245571844', NULL, '2025-10-23T16:59:25', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751088961161527749', 'module', '643238393593971', 'role', '666911261245571844', NULL, '2025-10-23T16:59:25', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751089035249713605', 'module', '643238393593952', 'role', '666911261245571845', NULL, '2025-10-23T16:59:43', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751089035291656645', 'module', '643238393593953', 'role', '666911261245571845', NULL, '2025-10-23T16:59:43', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751089035333599685', 'module', '643238393593954', 'role', '666911261245571845', NULL, '2025-10-23T16:59:43', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751089035375542725', 'module', '643238393593955', 'role', '666911261245571845', NULL, '2025-10-23T16:59:43', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751089035413291461', 'module', '643238393593925', 'role', '666911261245571845', NULL, '2025-10-23T16:59:43', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751089035451040197', 'module', '643238393593927', 'role', '666911261245571845', NULL, '2025-10-23T16:59:43', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751089035492983237', 'module', '643238393593926', 'role', '666911261245571845', NULL, '2025-10-23T16:59:43', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751089035526537669', 'module', '643238393593928', 'role', '666911261245571845', NULL, '2025-10-23T16:59:43', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751089035564286405', 'module', 'XTCD', 'role', '666911261245571845', NULL, '2025-10-23T16:59:43', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751089052337308101', 'module', '643238393593955', 'role', '666911261245571846', NULL, '2025-10-23T16:59:47', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751089052375056837', 'module', '643238393593952', 'role', '666911261245571846', NULL, '2025-10-23T16:59:47', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751089052412805573', 'module', 'XTCD', 'role', '666911261245571846', NULL, '2025-10-23T16:59:47', '349057407209541', NULL, NULL, NULL, NULL, NULL);

INSERT INTO base_module (f_id, f_parent_id, f_type, f_full_name, f_en_code, f_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_category, f_url_address, f_page_address, f_icon, f_link_target, f_property_json, f_module_id) VALUES ('643238393593925', '-1', 1, N'应用中心', 'appCenter', '309228585019769285', NULL, 1, 1, '2025-02-08T12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', '', '', 'icon-ym icon-ym-route-appCenter', '_self', '{"moduleId":"","iconBackgroundColor":"","isTree":0}', NULL);
INSERT INTO base_module (f_id, f_parent_id, f_type, f_full_name, f_en_code, f_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_category, f_url_address, f_page_address, f_icon, f_link_target, f_property_json, f_module_id) VALUES ('643238393593926', '643238393593925', 2, N'应用管理', 'appCenter.appManage', '309228585019769285', NULL, 1, 1, '2025-02-08T12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'appCenter/appManage', 'appCenter/appManage', 'icon-ym icon-ym-route-appManage', '_self', '{"moduleId":"","iconBackgroundColor":"","isTree":0}', NULL);
INSERT INTO base_module (f_id, f_parent_id, f_type, f_full_name, f_en_code, f_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_category, f_url_address, f_page_address, f_icon, f_link_target, f_property_json, f_module_id) VALUES ('643238393593927', '643238393593925', 2, N'数据源链接', 'appCenter.dataSource', '309228585019769285', NULL, 1, 0, '2025-02-08T12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'appCenter/dataSource', 'appCenter/dataSource', 'icon-ym icon-ym-route-dataSource', '_self', '{"moduleId":"","iconBackgroundColor":"","isTree":0}', NULL);
INSERT INTO base_module (f_id, f_parent_id, f_type, f_full_name, f_en_code, f_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_category, f_url_address, f_page_address, f_icon, f_link_target, f_property_json, f_module_id) VALUES ('643238393593928', '643238393593925', 2, N'应用审核', 'appCenter.appExamine', '309228585019769285', NULL, 1, 2, '2025-02-08T12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'appCenter/appExamine', 'appCenter/appExamine', 'icon-ym icon-ym-route-appExamine', '_self', '{"moduleId":"","iconBackgroundColor":"","isTree":0}', NULL);
INSERT INTO base_module (f_id, f_parent_id, f_type, f_full_name, f_en_code, f_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_category, f_url_address, f_page_address, f_icon, f_link_target, f_property_json, f_module_id) VALUES ('643238393593932', '643238393593948', 2, N'短信服务', 'msgCenter.sms', '309228585019769285', NULL, 1, 0, '2025-02-08T12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'msgCenter/sms', 'msgCenter/sms', 'icon-ym icon-ym-route-sms', '_self', '{"moduleId":"","iconBackgroundColor":"","isTree":0}', NULL);
INSERT INTO base_module (f_id, f_parent_id, f_type, f_full_name, f_en_code, f_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_category, f_url_address, f_page_address, f_icon, f_link_target, f_property_json, f_module_id) VALUES ('643238393593938', '-1', 1, N'系统管理', 'systemCenter', '309228585019769285', NULL, 1, 2, '2025-02-08T12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', '', '', 'icon-ym icon-ym-system', '_self', '{"moduleId":"","iconBackgroundColor":"","isTree":0}', NULL);
INSERT INTO base_module (f_id, f_parent_id, f_type, f_full_name, f_en_code, f_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_category, f_url_address, f_page_address, f_icon, f_link_target, f_property_json, f_module_id) VALUES ('643238393593939', '643238393593938', 1, N'用户权限', 'permission', '309228585019769285', NULL, 1, 0, '2025-02-08T12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', '', '', 'icon-ym icon-ym-permission', '_self', '{"moduleId":"","iconBackgroundColor":"","isTree":0}', NULL);
INSERT INTO base_module (f_id, f_parent_id, f_type, f_full_name, f_en_code, f_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_category, f_url_address, f_page_address, f_icon, f_link_target, f_property_json, f_module_id) VALUES ('643238393593941', '643238393593939', 2, N'用户管理', 'permission.user', '309228585019769285', NULL, 1, 1, '2025-02-08T12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'permission/user', 'permission/user', 'icon-ym icon-ym-user', '_self', '{"moduleId":"","iconBackgroundColor":"","isTree":0}', NULL);
INSERT INTO base_module (f_id, f_parent_id, f_type, f_full_name, f_en_code, f_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_category, f_url_address, f_page_address, f_icon, f_link_target, f_property_json, f_module_id) VALUES ('643238393593942', '643238393593939', 2, N'角色管理', 'permission.role', '309228585019769285', NULL, 1, 2, '2025-02-08T12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'permission/role', 'permission/role', 'icon-ym icon-ym-role', '_self', '{"moduleId":"","iconBackgroundColor":"","isTree":0}', NULL);
INSERT INTO base_module (f_id, f_parent_id, f_type, f_full_name, f_en_code, f_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_category, f_url_address, f_page_address, f_icon, f_link_target, f_property_json, f_module_id) VALUES ('643238393593944', '643238393593939', 2, N'权限管理', 'permission.auth', '309228585019769285', NULL, 1, 4, '2025-02-08T12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'permission/auth', 'permission/auth', 'icon-ym icon-ym-authorize', '_self', '{"moduleId":"","iconBackgroundColor":"","isTree":0}', NULL);
INSERT INTO base_module (f_id, f_parent_id, f_type, f_full_name, f_en_code, f_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_category, f_url_address, f_page_address, f_icon, f_link_target, f_property_json, f_module_id) VALUES ('643238393593946', '643238393593939', 2, N'菜单管理', 'permission.menu', '309228585019769285', NULL, 1, 3, '2025-02-08T12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'permission/menu', 'permission/menu', 'icon-ym icon-ym-route-menu', '_self', '{"moduleId":"","iconBackgroundColor":"","isTree":0}', NULL);
INSERT INTO base_module (f_id, f_parent_id, f_type, f_full_name, f_en_code, f_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_category, f_url_address, f_page_address, f_icon, f_link_target, f_property_json, f_module_id) VALUES ('643238393593948', '643238393593938', 1, N'消息中心', 'msgCenter', '309228585019769285', NULL, 1, 2, '2025-02-08T12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', '', '', 'icon-ym icon-ym-msgCenter', '_self', '{"moduleId":"","iconBackgroundColor":"","isTree":0}', NULL);
INSERT INTO base_module (f_id, f_parent_id, f_type, f_full_name, f_en_code, f_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_category, f_url_address, f_page_address, f_icon, f_link_target, f_property_json, f_module_id) VALUES ('643238393593950', '643238393593948', 2, N'消息模板', 'msgCenter.msgTemplate', '309228585019769285', NULL, 1, 1, '2025-02-08T12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'msgCenter/msgTemplate', 'msgCenter/msgTemplate', 'icon-ym icon-ym-msgTemplate', '_self', '{"moduleId":"","iconBackgroundColor":"","isTree":0}', NULL);
INSERT INTO base_module (f_id, f_parent_id, f_type, f_full_name, f_en_code, f_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_category, f_url_address, f_page_address, f_icon, f_link_target, f_property_json, f_module_id) VALUES ('643238393593951', '643238393593948', 2, N'发送配置', 'msgCenter.sendConfig', '309228585019769285', NULL, 1, 2, '2025-02-08T12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'msgCenter/sendConfig', 'msgCenter/sendConfig', 'icon-ym icon-ym-route-sendConfig', '_self', '{"moduleId":"","iconBackgroundColor":"","isTree":0}', NULL);
INSERT INTO base_module (f_id, f_parent_id, f_type, f_full_name, f_en_code, f_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_category, f_url_address, f_page_address, f_icon, f_link_target, f_property_json, f_module_id) VALUES ('643238393593952', '-1', 1, N'租户中心', 'tenantCenter', '309228585019769285', NULL, 1, 0, '2025-02-08T12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', '', '', 'icon-ym icon-ym-route-tenantManage', '_self', '{"moduleId":"","iconBackgroundColor":"","isTree":0}', NULL);
INSERT INTO base_module (f_id, f_parent_id, f_type, f_full_name, f_en_code, f_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_category, f_url_address, f_page_address, f_icon, f_link_target, f_property_json, f_module_id) VALUES ('643238393593953', '643238393593952', 2, N'租户管理', 'tenantCenter.tenantManage', '309228585019769285', NULL, 1, 1, '2025-02-08T12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'tenantCenter/tenantManage', 'tenantCenter/tenantManage', 'icon-ym icon-ym-route-tenantManage', '_self', '{"moduleId":"","iconBackgroundColor":"","isTree":0}', NULL);
INSERT INTO base_module (f_id, f_parent_id, f_type, f_full_name, f_en_code, f_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_category, f_url_address, f_page_address, f_icon, f_link_target, f_property_json, f_module_id) VALUES ('643238393593954', '643238393593952', 2, N'租户审核', 'tenantCenter.tenantExamine', '309228585019769285', NULL, 1, 2, '2025-02-08T12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'tenantCenter/tenantExamine', 'tenantCenter/tenantExamine', 'icon-ym icon-ym-route-tenantExamine', '_self', '{"moduleId":"","iconBackgroundColor":"","isTree":0}', NULL);
INSERT INTO base_module (f_id, f_parent_id, f_type, f_full_name, f_en_code, f_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_category, f_url_address, f_page_address, f_icon, f_link_target, f_property_json, f_module_id) VALUES ('643238393593955', '643238393593952', 2, N'租户应用', 'tenantCenter.tenantApp', '309228585019769285', NULL, 1, 3, '2025-02-08T12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'tenantCenter/tenantApp', 'tenantCenter/tenantApp', 'icon-ym icon-ym-route-tenantApp', '_self', '{"moduleId":"","iconBackgroundColor":"","isTree":0}', NULL);
INSERT INTO base_module (f_id, f_parent_id, f_type, f_full_name, f_en_code, f_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_category, f_url_address, f_page_address, f_icon, f_link_target, f_property_json, f_module_id) VALUES ('643238393593957', '643238393593938', 1, N'系统设置', 'sysConfig', '309228585019769285', NULL, 1, 3, '2025-02-08T12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', '', '', 'icon-ym icon-ym-sysConfig', '_self', '{"moduleId":"","iconBackgroundColor":"","isTree":0}', NULL);
INSERT INTO base_module (f_id, f_parent_id, f_type, f_full_name, f_en_code, f_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_category, f_url_address, f_page_address, f_icon, f_link_target, f_property_json, f_module_id) VALUES ('643238393593959', '643238393593957', 2, N'系统策略', 'sysConfig.strategy', '309228585019769285', NULL, 1, 1, '2025-02-08T12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'sysConfig/strategy', 'sysConfig/strategy', 'icon-ym icon-ym-route-strategy', '_self', '{"moduleId":"","iconBackgroundColor":"","isTree":0}', NULL);
INSERT INTO base_module (f_id, f_parent_id, f_type, f_full_name, f_en_code, f_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_category, f_url_address, f_page_address, f_icon, f_link_target, f_property_json, f_module_id) VALUES ('643238393593960', '643238393593957', 2, N'推送提醒', 'sysConfig.pushConfig', '309228585019769285', NULL, 1, 1, '2025-02-08T12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'sysConfig/pushConfig', 'sysConfig/pushConfig', 'icon-ym icon-ym-route-parameter', '_self', '{"moduleId":"","iconBackgroundColor":"","isTree":0}', NULL);
INSERT INTO base_module (f_id, f_parent_id, f_type, f_full_name, f_en_code, f_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_category, f_url_address, f_page_address, f_icon, f_link_target, f_property_json, f_module_id) VALUES ('643238393593967', '643238393593938', 1, N'系统日志', 'sysLog', '309228585019769285', NULL, 1, 4, '2025-02-08T12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', '', '', 'icon-ym icon-ym-route-sysLog', '_self', '{"moduleId":"","iconBackgroundColor":"","isTree":0}', NULL);
INSERT INTO base_module (f_id, f_parent_id, f_type, f_full_name, f_en_code, f_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_category, f_url_address, f_page_address, f_icon, f_link_target, f_property_json, f_module_id) VALUES ('643238393593968', '643238393593967', 2, N'登录日志', 'sysLog.loginLog', '309228585019769285', NULL, 1, 0, '2025-02-08T12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'sysLog/loginLog', 'sysLog/loginLog', 'icon-ym icon-ym-route-loginLog', '_self', '{"moduleId":"","iconBackgroundColor":"","isTree":0}', NULL);
INSERT INTO base_module (f_id, f_parent_id, f_type, f_full_name, f_en_code, f_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_category, f_url_address, f_page_address, f_icon, f_link_target, f_property_json, f_module_id) VALUES ('643238393593969', '643238393593967', 2, N'请求日志', 'sysLog.requestLog', '309228585019769285', NULL, 1, 1, '2025-02-08T12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'sysLog/requestLog', 'sysLog/requestLog', 'icon-ym icon-ym-route-requestLog', '_self', '{"moduleId":"","iconBackgroundColor":"","isTree":0}', NULL);
INSERT INTO base_module (f_id, f_parent_id, f_type, f_full_name, f_en_code, f_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_category, f_url_address, f_page_address, f_icon, f_link_target, f_property_json, f_module_id) VALUES ('643238393593970', '643238393593967', 2, N'操作日志', 'sysLog.operateLog', '309228585019769285', NULL, 1, 2, '2025-02-08T12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'sysLog/operateLog', 'sysLog/operateLog', 'icon-ym icon-ym-route-operateLog', '_self', '{"moduleId":"","iconBackgroundColor":"","isTree":0}', NULL);
INSERT INTO base_module (f_id, f_parent_id, f_type, f_full_name, f_en_code, f_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_category, f_url_address, f_page_address, f_icon, f_link_target, f_property_json, f_module_id) VALUES ('643238393593971', '643238393593967', 2, N'异常日志', 'sysLog.errorLog', '309228585019769285', NULL, 1, 3, '2025-02-08T12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'sysLog/errorLog', 'sysLog/errorLog', 'icon-ym icon-ym-route-errorLog', '_self', '{"moduleId":"","iconBackgroundColor":"","isTree":0}', NULL);

INSERT INTO base_msg_account (f_id, f_category, f_full_name, f_en_code, f_channel, f_sms_signature, f_app_id, f_app_secret, f_end_point, f_sdk_app_id, f_app_key, f_zone_name, f_zone_param, f_sort_code, f_description, f_enabled_mark, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('742738850631203525', '3', N'阿里短信', 'ali', 1, '', '', '', 'dysmsapi.aliyuncs.com', NULL, NULL, NULL, NULL, 0, NULL, 1, '2025-09-30T15:59:03', '349057407209541', NULL, NULL, NULL, NULL, NULL);

INSERT INTO base_msg_send (f_id, f_full_name, f_en_code, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_template_type) VALUES ('1958820613007216640', N'短信验证码', 'PZXTYZM001', '', 1, 0, '2025-08-22T17:16:42', '349057407209541', '2025-09-08T18:00:46', '349057407209541', NULL, NULL, NULL, '1');
INSERT INTO base_msg_send (f_id, f_full_name, f_en_code, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_template_type) VALUES ('1965002519923003392', N'应用审核通过提醒', 'ZXTYZM0010a9ab', '', 1, 0, '2025-09-08T18:41:23', '349057407209541', '2025-10-23T16:32:19', '349057407209541', NULL, NULL, NULL, '0');
INSERT INTO base_msg_send (f_id, f_full_name, f_en_code, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_template_type) VALUES ('1965002819291451392', N'应用审核拒绝提醒', 'ZXTYZM002', '', 1, 0, '2025-09-08T18:42:35', '349057407209541', '2025-10-23T16:32:30', '349057407209541', NULL, NULL, NULL, '0');
INSERT INTO base_msg_send (f_id, f_full_name, f_en_code, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_template_type) VALUES ('392697159901795845', N'密码过期提醒', 'PZXTXX001', '', 1, 0, '2023-02-07T17:38:21', '349057407209541', NULL, NULL, NULL, NULL, NULL, '1');

INSERT INTO base_msg_send_template (f_id, f_send_config_id, f_message_type, f_template_id, f_account_config_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('1964992295895961600', '1958820613007216640', '3', '1964992126580297728', '742738850631203525', NULL, 1, 0, '2025-09-08T18:00:46', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_msg_send_template (f_id, f_send_config_id, f_message_type, f_template_id, f_account_config_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('1965002785640550400', '1965002519923003392', '1', '1965001881575100416', '', NULL, 1, 0, '2025-09-08T18:42:27', '349057407209541', '2025-10-23T16:32:19', '349057407209541', NULL, NULL, NULL);
INSERT INTO base_msg_send_template (f_id, f_send_config_id, f_message_type, f_template_id, f_account_config_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('1965002980591800320', '1965002819291451392', '1', '1965001881575100416', '', NULL, 1, 0, '2025-09-08T18:43:13', '349057407209541', '2025-10-23T16:32:30', '349057407209541', NULL, NULL, NULL);
INSERT INTO base_msg_send_template (f_id, f_send_config_id, f_message_type, f_template_id, f_account_config_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('392697159947933189', '392697159901795845', '1', '392696570841159173', '', '', 1, 0, '2023-02-07T17:38:21', '349057407209541', NULL, NULL, NULL, NULL, NULL);

INSERT INTO base_msg_template (f_id, f_full_name, f_en_code, f_message_type, f_title, f_content, f_template_code, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_template_type) VALUES ('1964992126580297728', N'短信验证码', 'PZXTYZM001', '3', '', '', 'SMS_215705014', '', 1, 0, '2025-09-08T18:00:05', '349057407209541', NULL, NULL, NULL, NULL, NULL, '1');
INSERT INTO base_msg_template (f_id, f_full_name, f_en_code, f_message_type, f_title, f_content, f_template_code, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_template_type) VALUES ('1965001881575100416', N'应用审核通过提醒', 'XTYY001', '1', N'恭喜您，申请的{@appName}已审核通过，请用账号：{@appAccount}，密码： {@appPwd}登录。', '{@appName}{@appAccount}{@TenantID}{@appPwd}', '', '', 1, 0, '2025-09-08T18:38:51', '349057407209541', '2025-10-23T16:32:07', '349057407209541', NULL, NULL, NULL, '0');
INSERT INTO base_msg_template (f_id, f_full_name, f_en_code, f_message_type, f_title, f_content, f_template_code, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_template_type) VALUES ('1965001927985074176', N'应用审核拒绝提醒', 'XTYY002', '1', N'很遗憾，您申请的{@appName}申请失败！失败原因：{@appReason}', '{@appName}{@appName}{@appName}{@appReason}', '', '', 1, 0, '2025-09-08T18:39:02', '349057407209541', '2025-10-23T16:32:00', '349057407209541', NULL, NULL, NULL, '0');
INSERT INTO base_msg_template (f_id, f_full_name, f_en_code, f_message_type, f_title, f_content, f_template_code, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_template_type) VALUES ('392696570841159173', N'密码过期提醒', 'XTXXTX001', '1', N'当前密码即将过期，请尽快修改', N'当前密码即将过期，请尽快修改', '', '', 1, 0, '2023-02-07T17:36:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, '1');

INSERT INTO base_msg_template_param (f_id, f_template_id, f_field, f_field_name, f_enabled_mark, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_sort_code, f_tenant_id) VALUES ('751082062600995013', '1965001927985074176', '@appName', N'应用名称', 1, '2025-10-23T16:32:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_msg_template_param (f_id, f_template_id, f_field, f_field_name, f_enabled_mark, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_sort_code, f_tenant_id) VALUES ('751082062600995014', '1965001927985074176', '@appAccount', N'账号', 1, '2025-10-23T16:32:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_msg_template_param (f_id, f_template_id, f_field, f_field_name, f_enabled_mark, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_sort_code, f_tenant_id) VALUES ('751082062600995015', '1965001927985074176', '@appPwd', N'密码', 1, '2025-10-23T16:32:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_msg_template_param (f_id, f_template_id, f_field, f_field_name, f_enabled_mark, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_sort_code, f_tenant_id) VALUES ('751082062600995016', '1965001927985074176', '@appReason', N'审批意见', 1, '2025-10-23T16:32:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_msg_template_param (f_id, f_template_id, f_field, f_field_name, f_enabled_mark, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_sort_code, f_tenant_id) VALUES ('751082062600995017', '1965001927985074176', '@appLocation', N'登录地址', 1, '2025-10-23T16:32:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_msg_template_param (f_id, f_template_id, f_field, f_field_name, f_enabled_mark, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_sort_code, f_tenant_id) VALUES ('751082062600995018', '1965001927985074176', '@TenantID', N'租户号', 1, '2025-10-23T16:32:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_msg_template_param (f_id, f_template_id, f_field, f_field_name, f_enabled_mark, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_sort_code, f_tenant_id) VALUES ('751082091994677445', '1965001881575100416', '@appName', N'应用名称', 1, '2025-10-23T16:32:07', '349057407209541', NULL, NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_msg_template_param (f_id, f_template_id, f_field, f_field_name, f_enabled_mark, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_sort_code, f_tenant_id) VALUES ('751082091994677446', '1965001881575100416', '@appAccount', N'账号', 1, '2025-10-23T16:32:07', '349057407209541', NULL, NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_msg_template_param (f_id, f_template_id, f_field, f_field_name, f_enabled_mark, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_sort_code, f_tenant_id) VALUES ('751082091994677447', '1965001881575100416', '@appPwd', N'密码', 1, '2025-10-23T16:32:07', '349057407209541', NULL, NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_msg_template_param (f_id, f_template_id, f_field, f_field_name, f_enabled_mark, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_sort_code, f_tenant_id) VALUES ('751082091994677448', '1965001881575100416', '@appReason', N'审批意见', 1, '2025-10-23T16:32:07', '349057407209541', NULL, NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_msg_template_param (f_id, f_template_id, f_field, f_field_name, f_enabled_mark, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_sort_code, f_tenant_id) VALUES ('751082091994677449', '1965001881575100416', '@appLocation', N'登录地址', 1, '2025-10-23T16:32:07', '349057407209541', NULL, NULL, NULL, NULL, NULL, NULL, '0');

INSERT INTO base_role (f_id, f_full_name, f_en_code, f_type, f_property_json, f_global_mark, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('666911261245571844', N'管理员', 'manager', 'user', NULL, 1, N'系统内置的管理员角色，不可删除修改', 1, 0, '2025-03-05T10:07:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_role (f_id, f_full_name, f_en_code, f_type, f_property_json, f_global_mark, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('666911261245571845', N'运营者', 'operater', 'user', NULL, 1, N'系统内置的开发者角色，不可删除修改', 1, 0, '2025-03-05T10:07:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_role (f_id, f_full_name, f_en_code, f_type, f_property_json, f_global_mark, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('666911261245571846', N'租户', 'tenant', 'user', NULL, 1, N'系统内置的使用者角色，不可删除修改', 1, 0, '2025-03-05T10:07:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);

INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751082841592299717', NULL, 'mandatoryModificationOfInitialPassword', '0', 'SysConfig', NULL, '2025-10-23T16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751082841592299718', NULL, 'lastLoginTimeSwitch', '0', 'SysConfig', NULL, '2025-10-23T16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751082841592299719', NULL, 'passwordLengthMinNumber', '6', 'SysConfig', NULL, '2025-10-23T16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751082841592299720', NULL, 'isLog', '1', 'SysConfig', NULL, '2025-10-23T16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751082841592299721', NULL, 'pageSize', '30', 'SysConfig', NULL, '2025-10-23T16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751082841592299722', NULL, 'containsNumbers', '1', 'SysConfig', NULL, '2025-10-23T16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751082841592299723', NULL, 'orgLevel', '9', 'SysConfig', NULL, '2025-10-23T16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751082841592299724', NULL, 'lockType', '2', 'SysConfig', NULL, '2025-10-23T16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751082841592299725', NULL, 'passwordStrengthLimit', '1', 'SysConfig', NULL, '2025-10-23T16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751082841592299726', NULL, 'delegateScope', '1', 'SysConfig', NULL, '2025-10-23T16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751082841592299727', NULL, 'approvedApplyMsgConfig', N'{"on":1,"msgId":"1965002519923003392","msgName":"应用审核通过提醒","templateJson":[{"id":"1965002785640550400","toUser":null,"paramJson":[{"field":"@appName","fieldName":"应用名称","relationField":null,"id":null,"isSubTable":false,"msgTemplateId":"1965002785640550400"},{"field":"@appAccount","fieldName":"账号","relationField":null,"id":null,"isSubTable":false,"msgTemplateId":"1965002785640550400"},{"field":"@appPwd","fieldName":"密码","relationField":null,"id":null,"isSubTable":false,"msgTemplateId":"1965002785640550400"},{"field":"@TenantID","fieldName":"租户号","relationField":null,"id":null,"isSubTable":false,"msgTemplateId":"1965002785640550400"}],"msgTemplateName":"应用审核通过提醒","value":null,"sendConfigId":"1965002519923003392","messageType":"1","templateId":"1965001881575100416","accountConfigId":""}]}', 'SysConfig', NULL, '2025-10-23T16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751082841592299728', NULL, 'rejectApplyMsgConfig', N'{"on":1,"msgId":"1965002819291451392","msgName":"应用审核拒绝提醒","templateJson":[{"id":"1965002980591800320","toUser":null,"paramJson":[{"field":"@appName","fieldName":"应用名称","relationField":null,"id":null,"isSubTable":false,"msgTemplateId":"1965002980591800320"},{"field":"@appAccount","fieldName":"账号","relationField":null,"id":null,"isSubTable":false,"msgTemplateId":"1965002980591800320"},{"field":"@appPwd","fieldName":"密码","relationField":null,"id":null,"isSubTable":false,"msgTemplateId":"1965002980591800320"},{"field":"@TenantID","fieldName":"租户号","relationField":null,"id":null,"isSubTable":false,"msgTemplateId":"1965002980591800320"}],"msgTemplateName":"应用审核通过提醒","value":null,"sendConfigId":"1965002819291451392","messageType":"1","templateId":"1965001881575100416","accountConfigId":""}]}', 'SysConfig', NULL, '2025-10-23T16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751082841592299729', NULL, 'duration', '60', 'SysConfig', NULL, '2025-10-23T16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751082841592299730', NULL, 'orgNotCheck', '1', 'SysConfig', NULL, '2025-10-23T16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751082841592299731', NULL, 'sysPositionName', N'默认岗位', 'SysConfig', NULL, '2025-10-23T16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751082841592299732', NULL, 'updateCycle', '1', 'SysConfig', NULL, '2025-10-23T16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751082841592299733', NULL, 'lockTime', '1', 'SysConfig', NULL, '2025-10-23T16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751082841592299734', NULL, 'passwordIsUpdatedRegularly', '0', 'SysConfig', NULL, '2025-10-23T16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751082841592299735', NULL, 'openAccountMsgConfig', N'{"on":0,"msgId":"742751625331948229","msgName":"申请租户验证码","templateJson":[{"id":"742751625487137477","toUser":null,"paramJson":[{"field":"@appName","fieldName":"应用名称","relationField":null,"id":null,"isSubTable":false,"msgTemplateId":"742751625487137477"}],"msgTemplateName":"申请租户验证码","sendConfigId":"742751625331948229","messageType":"短信","templateId":"742741634634037957","accountConfigId":"742738850631203525"}]}', 'SysConfig', NULL, '2025-10-23T16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751082841592299736', NULL, 'passwordLengthMin', '1', 'SysConfig', NULL, '2025-10-23T16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751082841592299737', NULL, 'disableOldPassword', '0', 'SysConfig', NULL, '2025-10-23T16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751082841592299738', NULL, 'includeUppercaseLetters', '1', 'SysConfig', NULL, '2025-10-23T16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751082841592299739', NULL, 'positionLevel', '9', 'SysConfig', NULL, '2025-10-23T16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751082841592299740', NULL, 'flowTodo', '0', 'SysConfig', NULL, '2025-10-23T16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751082841592299741', NULL, 'newUserDefaultPassword', '0000', 'SysConfig', NULL, '2025-10-23T16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751082841592299742', NULL, 'proxyScope', '1', 'SysConfig', NULL, '2025-10-23T16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751082841592299743', NULL, 'updateInAdvance', '1', 'SysConfig', NULL, '2025-10-23T16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751082841592299744', NULL, 'enableVerificationCode', '0', 'SysConfig', NULL, '2025-10-23T16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751082841592299745', NULL, 'tokenTimeout', '900', 'SysConfig', NULL, '2025-10-23T16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751082841592299746', NULL, 'whiteListIp', '192.168.0.1,192.168.0.2,192.168.0.3,192.168.0.4,192.168.0.5,192.168.0.6,192.168.20.116,192.168.20.128,192.168.20.119', 'SysConfig', NULL, '2025-10-23T16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751082841592299747', NULL, 'whitelistSwitch', '0', 'SysConfig', NULL, '2025-10-23T16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751082841592299748', NULL, 'passwordErrorsNumber', '3', 'SysConfig', NULL, '2025-10-23T16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751082841592299749', NULL, 'verificationCodeNumber', '3', 'SysConfig', NULL, '2025-10-23T16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751082841592299750', NULL, 'addSignLevel', '1', 'SysConfig', NULL, '2025-10-23T16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751082841592299751', NULL, 'approvedTenantMsgConfig', N'{"on":0,"msgId":"741937530668061445","msgName":"应用审核拒绝提醒","templateJson":[{"id":"741937530710004485","toUser":null,"paramJson":[],"msgTemplateName":"应用审核通过提醒","sendConfigId":"741937530668061445","messageType":"1","templateId":"1965001881575100416","accountConfigId":""}]}', 'SysConfig', NULL, '2025-10-23T16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751082841592299752', NULL, 'lastLoginTime', '1', 'SysConfig', NULL, '2025-10-23T16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751082841592299753', NULL, 'defaultView', 'dayGridMonth', 'SysConfig', NULL, '2025-10-23T16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751082841592299754', NULL, 'includeLowercaseLetters', '1', 'SysConfig', NULL, '2025-10-23T16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751082841592299755', NULL, 'firstDay', '0', 'SysConfig', NULL, '2025-10-23T16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751082841592299756', NULL, 'disableTheNumberOfOldPasswords', '3', 'SysConfig', NULL, '2025-10-23T16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751082841592299757', NULL, 'containsCharacters', '1', 'SysConfig', NULL, '2025-10-23T16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751082841592299758', NULL, 'singleLogin', '2', 'SysConfig', NULL, '2025-10-23T16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751082841592299759', NULL, 'showLunarCalendar', 'false', 'SysConfig', NULL, '2025-10-23T16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751082841592299760', NULL, 'delegateAck', '0', 'SysConfig', NULL, '2025-10-23T16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751082841592299761', NULL, 'sysTheme', '1', 'SysConfig', NULL, '2025-10-23T16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751082841592299762', NULL, 'flowSign', '0', 'SysConfig', NULL, '2025-10-23T16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751082841592299763', NULL, 'proxyAck', '0', 'SysConfig', NULL, '2025-10-23T16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751082841592299764', NULL, 'rejectTenantMsgConfig', N'{"on":0,"msgId":"741980230763156229","msgName":"应用审核通过提醒2432432","templateJson":[{"id":"1972231842178404352","toUser":null,"paramJson":[],"msgTemplateName":"应用审核通过提醒","sendConfigId":"741980230763156229","messageType":"1","templateId":"1965001881575100416","accountConfigId":""},{"id":"1972231842216153088","toUser":null,"paramJson":[],"msgTemplateName":"短信验证码自定义","sendConfigId":"741980230763156229","messageType":"3","templateId":"741937313159844613","accountConfigId":"739817161899378757"}]}', 'SysConfig', NULL, '2025-10-23T16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);

INSERT INTO base_tenant (f_id, f_en_code, f_company_name, f_description, f_sort_code, f_enabled_mark, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_mark, f_delete_time, f_delete_user_id, f_is_main, f_user_id, f_mobile, f_user_name, f_start_time, f_end_time) VALUES ('728637470207422468', 'defaulttenant', N'主租户', '', 0, 1, '2025-08-22T16:03:36', '349057407209541', '2025-08-22T16:03:41', '349057407209541', NULL, NULL, NULL, 1, '349057407209541', '15563956587', N'李白', '2025-08-09T11:34:38', '2025-12-09T11:34:38');

INSERT INTO base_user (f_id, f_full_name, f_account, f_mobile, f_email, f_head_icon, f_enabled_mark, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id, f_is_administrator, f_sort_code, f_password, f_secretkey, f_first_log_time, f_first_log_ip, f_prev_log_time, f_prev_log_ip, f_last_log_time, f_last_log_ip, f_log_success_count, f_log_error_count, f_change_password_date, f_lock_mark, f_unlock_time, f_preference_json) VALUES ('349057407209541', N'管理员', 'admin', '18588888888', '555555@163.com', '207.jpg', 1, NULL, NULL, '2025-10-21T17:11:54', '349057407209541', NULL, NULL, NULL, '0', 1, NULL, '045cbd671a8d67d2110a0b6098025551', '26916bdf390242c9b0ac7ec1442a329e', '2025-08-20T14:59:16', '127.0.0.1', '2025-10-23T16:57:48', '127.0.0.1', '2025-10-23T16:57:48', '127.0.0.1', 291, 0, '2025-09-30T14:21:51', NULL, NULL, '{"app":{"colorGrayMode":false,"colorWeakMode":false},"theme":{"bgType":"","builtinType":"default","colorPrimary":"hsl(209 100% 55%)","mode":"light","semiDarkHeader":false,"semiDarkSidebar":false},"transition":{"enable":true,"loading":true,"name":"fade-slide","progress":true},"tabbar":{"draggable":true,"enable":true,"keepAlive":false,"maxCount":0,"middleClickToClose":false,"showIcon":true,"styleType":"chrome","wheelable":true},"widget":{"fullscreen":true,"globalSearch":true,"languageToggle":true,"lockScreen":true,"notification":true,"refresh":true,"sidebarToggle":true}}');

