CREATE TABLE base_app_protocols (
  f_id nvarchar(50) NOT NULL, 
  f_app_id nvarchar(50), 
  f_protocol nvarchar(50), 
  f_config_data nvarchar(MAX), 
  f_creator_time datetime, 
  f_creator_user_id nvarchar(50), 
  f_last_modify_time datetime, 
  f_last_modify_user_id nvarchar(50), 
  f_delete_time datetime, 
  f_delete_user_id nvarchar(50), 
  f_delete_mark int, 
  f_tenant_id nvarchar(50),
   PRIMARY KEY (f_id)
);
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'协议配置' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_app_protocols';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'主键' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_app_protocols' , @level2type = N'COLUMN' , @level2name = N'f_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'应用id' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_app_protocols' , @level2type = N'COLUMN' , @level2name = N'f_app_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'协议类型(OIDC,OAuth2.0)' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_app_protocols' , @level2type = N'COLUMN' , @level2name = N'f_protocol';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'协议内容' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_app_protocols' , @level2type = N'COLUMN' , @level2name = N'f_config_data';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'创建时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_app_protocols' , @level2type = N'COLUMN' , @level2name = N'f_creator_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'创建用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_app_protocols' , @level2type = N'COLUMN' , @level2name = N'f_creator_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'修改时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_app_protocols' , @level2type = N'COLUMN' , @level2name = N'f_last_modify_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'修改用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_app_protocols' , @level2type = N'COLUMN' , @level2name = N'f_last_modify_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_app_protocols' , @level2type = N'COLUMN' , @level2name = N'f_delete_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_app_protocols' , @level2type = N'COLUMN' , @level2name = N'f_delete_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除标志' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_app_protocols' , @level2type = N'COLUMN' , @level2name = N'f_delete_mark';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'租户主键' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_app_protocols' , @level2type = N'COLUMN' , @level2name = N'f_tenant_id';

CREATE TABLE base_app_resources (
  f_id nvarchar(50) NOT NULL, 
  f_app_id nvarchar(50), 
  f_resource_id nvarchar(50), 
  f_status int, 
  f_creator_time datetime, 
  f_creator_user_id nvarchar(50), 
  f_last_modify_time datetime, 
  f_last_modify_user_id nvarchar(50), 
  f_delete_time datetime, 
  f_delete_user_id nvarchar(50), 
  f_delete_mark int, 
  f_tenant_id nvarchar(50),
   PRIMARY KEY (f_id)
);
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'应用资源关联表' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_app_resources';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'主键' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_app_resources' , @level2type = N'COLUMN' , @level2name = N'f_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'应用id' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_app_resources' , @level2type = N'COLUMN' , @level2name = N'f_app_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'资源id' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_app_resources' , @level2type = N'COLUMN' , @level2name = N'f_resource_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'审核状态(0-待审核，1-已通过，2-已拒绝)' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_app_resources' , @level2type = N'COLUMN' , @level2name = N'f_status';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'创建时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_app_resources' , @level2type = N'COLUMN' , @level2name = N'f_creator_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'创建用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_app_resources' , @level2type = N'COLUMN' , @level2name = N'f_creator_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'修改时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_app_resources' , @level2type = N'COLUMN' , @level2name = N'f_last_modify_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'修改用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_app_resources' , @level2type = N'COLUMN' , @level2name = N'f_last_modify_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_app_resources' , @level2type = N'COLUMN' , @level2name = N'f_delete_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_app_resources' , @level2type = N'COLUMN' , @level2name = N'f_delete_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除标志' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_app_resources' , @level2type = N'COLUMN' , @level2name = N'f_delete_mark';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'租户主键' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_app_resources' , @level2type = N'COLUMN' , @level2name = N'f_tenant_id';

CREATE TABLE base_app_rule (
  f_id nvarchar(50) NOT NULL, 
  f_app_id nvarchar(50), 
  f_rule_json nvarchar(1000), 
  f_creator_time datetime, 
  f_creator_user_id nvarchar(50), 
  f_last_modify_time datetime, 
  f_last_modify_user_id nvarchar(50), 
  f_delete_time datetime, 
  f_delete_user_id nvarchar(50), 
  f_delete_mark int, 
  f_tenant_id nvarchar(50),
   PRIMARY KEY (f_id)
);
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'应用同步规则' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_app_rule';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'主键' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_app_rule' , @level2type = N'COLUMN' , @level2name = N'f_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'应用id' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_app_rule' , @level2type = N'COLUMN' , @level2name = N'f_app_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'规则json' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_app_rule' , @level2type = N'COLUMN' , @level2name = N'f_rule_json';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'创建时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_app_rule' , @level2type = N'COLUMN' , @level2name = N'f_creator_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'创建用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_app_rule' , @level2type = N'COLUMN' , @level2name = N'f_creator_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'修改时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_app_rule' , @level2type = N'COLUMN' , @level2name = N'f_last_modify_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'修改用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_app_rule' , @level2type = N'COLUMN' , @level2name = N'f_last_modify_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_app_rule' , @level2type = N'COLUMN' , @level2name = N'f_delete_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_app_rule' , @level2type = N'COLUMN' , @level2name = N'f_delete_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除标志' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_app_rule' , @level2type = N'COLUMN' , @level2name = N'f_delete_mark';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'租户主键' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_app_rule' , @level2type = N'COLUMN' , @level2name = N'f_tenant_id';

CREATE TABLE base_app_user_relation (
  f_id nvarchar(50) NOT NULL, 
  f_user_id nvarchar(50), 
  f_app_id nvarchar(50), 
  f_app_user_id nvarchar(50), 
  f_creator_time datetime, 
  f_creator_user_id nvarchar(50), 
  f_last_modify_time datetime, 
  f_last_modify_user_id nvarchar(50), 
  f_delete_time datetime, 
  f_delete_user_id nvarchar(50), 
  f_delete_mark int, 
  f_tenant_id nvarchar(50),
   PRIMARY KEY (f_id)
);
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'身份关联' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_app_user_relation';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'主键' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_app_user_relation' , @level2type = N'COLUMN' , @level2name = N'f_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'系统用户id' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_app_user_relation' , @level2type = N'COLUMN' , @level2name = N'f_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'应用id' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_app_user_relation' , @level2type = N'COLUMN' , @level2name = N'f_app_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'应用用户id' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_app_user_relation' , @level2type = N'COLUMN' , @level2name = N'f_app_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'创建时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_app_user_relation' , @level2type = N'COLUMN' , @level2name = N'f_creator_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'创建用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_app_user_relation' , @level2type = N'COLUMN' , @level2name = N'f_creator_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'修改时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_app_user_relation' , @level2type = N'COLUMN' , @level2name = N'f_last_modify_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'修改用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_app_user_relation' , @level2type = N'COLUMN' , @level2name = N'f_last_modify_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_app_user_relation' , @level2type = N'COLUMN' , @level2name = N'f_delete_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_app_user_relation' , @level2type = N'COLUMN' , @level2name = N'f_delete_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除标志' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_app_user_relation' , @level2type = N'COLUMN' , @level2name = N'f_delete_mark';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'租户主键' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_app_user_relation' , @level2type = N'COLUMN' , @level2name = N'f_tenant_id';

CREATE TABLE base_app_users (
  f_id nvarchar(50) NOT NULL, 
  f_app_id nvarchar(50), 
  f_account nvarchar(50), 
  f_full_name nvarchar(50), 
  f_phone nvarchar(50), 
  f_email nvarchar(50), 
  f_open_id nvarchar(50), 
  f_approval int CONSTRAINT DF_base_app_users_f_approval DEFAULT 0, 
  f_approval_time datetime, 
  f_creator_time datetime, 
  f_creator_user_id nvarchar(50), 
  f_last_modify_time datetime, 
  f_last_modify_user_id nvarchar(50), 
  f_delete_time datetime, 
  f_delete_user_id nvarchar(50), 
  f_delete_mark int, 
  f_tenant_id nvarchar(50),
   PRIMARY KEY (f_id)
);
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'应用成员' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_app_users';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'主键' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_app_users' , @level2type = N'COLUMN' , @level2name = N'f_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'应用id' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_app_users' , @level2type = N'COLUMN' , @level2name = N'f_app_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'账号' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_app_users' , @level2type = N'COLUMN' , @level2name = N'f_account';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'姓名' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_app_users' , @level2type = N'COLUMN' , @level2name = N'f_full_name';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'手机号' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_app_users' , @level2type = N'COLUMN' , @level2name = N'f_phone';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'邮箱' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_app_users' , @level2type = N'COLUMN' , @level2name = N'f_email';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'openId' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_app_users' , @level2type = N'COLUMN' , @level2name = N'f_open_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'是否授权(0-未授权，1-已授权)' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_app_users' , @level2type = N'COLUMN' , @level2name = N'f_approval';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'授权时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_app_users' , @level2type = N'COLUMN' , @level2name = N'f_approval_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'创建时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_app_users' , @level2type = N'COLUMN' , @level2name = N'f_creator_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'创建用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_app_users' , @level2type = N'COLUMN' , @level2name = N'f_creator_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'修改时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_app_users' , @level2type = N'COLUMN' , @level2name = N'f_last_modify_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'修改用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_app_users' , @level2type = N'COLUMN' , @level2name = N'f_last_modify_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_app_users' , @level2type = N'COLUMN' , @level2name = N'f_delete_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_app_users' , @level2type = N'COLUMN' , @level2name = N'f_delete_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除标志' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_app_users' , @level2type = N'COLUMN' , @level2name = N'f_delete_mark';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'租户主键' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_app_users' , @level2type = N'COLUMN' , @level2name = N'f_tenant_id';

CREATE TABLE base_app_visit (
  f_id nvarchar(50) CONSTRAINT DF_base_app_visit_f_id DEFAULT '0' NOT NULL, 
  f_app_id nvarchar(50), 
  f_creator_time datetime, 
  f_creator_user_id nvarchar(50), 
  f_last_modify_time datetime, 
  f_last_modify_user_id nvarchar(50), 
  f_delete_time datetime, 
  f_delete_user_id nvarchar(50), 
  f_delete_mark int, 
  f_tenant_id nvarchar(50), 
  f_sort_code bigint,
   PRIMARY KEY (f_id)
);
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'应用访问次数' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_app_visit';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'自然主键' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_app_visit' , @level2type = N'COLUMN' , @level2name = N'f_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'应用id' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_app_visit' , @level2type = N'COLUMN' , @level2name = N'f_app_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'创建时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_app_visit' , @level2type = N'COLUMN' , @level2name = N'f_creator_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'创建用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_app_visit' , @level2type = N'COLUMN' , @level2name = N'f_creator_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'修改时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_app_visit' , @level2type = N'COLUMN' , @level2name = N'f_last_modify_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'修改用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_app_visit' , @level2type = N'COLUMN' , @level2name = N'f_last_modify_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_app_visit' , @level2type = N'COLUMN' , @level2name = N'f_delete_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_app_visit' , @level2type = N'COLUMN' , @level2name = N'f_delete_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除标志' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_app_visit' , @level2type = N'COLUMN' , @level2name = N'f_delete_mark';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'租户主键' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_app_visit' , @level2type = N'COLUMN' , @level2name = N'f_tenant_id';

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
  f_tenant_id nvarchar(50),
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
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'租户主键' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_authorize' , @level2type = N'COLUMN' , @level2name = N'f_tenant_id';

CREATE TABLE base_home_data (
  f_id nvarchar(50) CONSTRAINT DF_base_home_data_f_id DEFAULT '0' NOT NULL, 
  f_key nvarchar(50), 
  f_value nvarchar(MAX), 
  f_creator_time datetime, 
  f_creator_user_id nvarchar(50), 
  f_last_modify_time datetime, 
  f_last_modify_user_id nvarchar(50), 
  f_delete_time datetime, 
  f_delete_user_id nvarchar(50), 
  f_delete_mark int, 
  f_tenant_id nvarchar(50), 
  f_sort_code bigint,
   PRIMARY KEY (f_id)
);
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'首页数据' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_home_data';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'自然主键' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_home_data' , @level2type = N'COLUMN' , @level2name = N'f_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'键' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_home_data' , @level2type = N'COLUMN' , @level2name = N'f_key';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'值' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_home_data' , @level2type = N'COLUMN' , @level2name = N'f_value';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'创建时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_home_data' , @level2type = N'COLUMN' , @level2name = N'f_creator_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'创建用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_home_data' , @level2type = N'COLUMN' , @level2name = N'f_creator_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'修改时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_home_data' , @level2type = N'COLUMN' , @level2name = N'f_last_modify_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'修改用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_home_data' , @level2type = N'COLUMN' , @level2name = N'f_last_modify_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_home_data' , @level2type = N'COLUMN' , @level2name = N'f_delete_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_home_data' , @level2type = N'COLUMN' , @level2name = N'f_delete_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除标志' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_home_data' , @level2type = N'COLUMN' , @level2name = N'f_delete_mark';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'租户主键' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_home_data' , @level2type = N'COLUMN' , @level2name = N'f_tenant_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'排序' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_home_data' , @level2type = N'COLUMN' , @level2name = N'f_sort_code';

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
  f_tenant_id nvarchar(50), 
  f_system_type nvarchar(255),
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
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'租户主键' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_message' , @level2type = N'COLUMN' , @level2name = N'f_tenant_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'系统分类(0-通用,1-管理系统,2-开放平台,3-服务系统)' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_message' , @level2type = N'COLUMN' , @level2name = N'f_system_type';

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
  f_tenant_id nvarchar(50),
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
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'租户主键' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_module' , @level2type = N'COLUMN' , @level2name = N'f_tenant_id';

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
  f_tenant_id nvarchar(50) CONSTRAINT DF_base_msg_account_f_tenant_id DEFAULT '0' NOT NULL, 
  f_smtp_server nvarchar(50), 
  f_smtp_port int, 
  f_smtp_user nvarchar(50), 
  f_smtp_password nvarchar(50), 
  f_ssl_link int, 
  f_addressor_name nvarchar(50), 
  f_enterprise_id nvarchar(255), 
  f_agent_id nvarchar(255), 
  f_webhook_type nvarchar(255), 
  f_webhook_address nvarchar(255), 
  f_approve_type nvarchar(255), 
  f_bearer nvarchar(255), 
  f_user_name nvarchar(255), 
  f_password nvarchar(255),
   PRIMARY KEY (f_id, f_tenant_id)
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
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'租户id' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_account' , @level2type = N'COLUMN' , @level2name = N'f_tenant_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'SMTP服务器' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_account' , @level2type = N'COLUMN' , @level2name = N'f_smtp_server';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'SMTP端口' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_account' , @level2type = N'COLUMN' , @level2name = N'f_smtp_port';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'SMTP用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_account' , @level2type = N'COLUMN' , @level2name = N'f_smtp_user';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'SMTP密码' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_account' , @level2type = N'COLUMN' , @level2name = N'f_smtp_password';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'SSL安全链接' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_account' , @level2type = N'COLUMN' , @level2name = N'f_ssl_link';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'发件人昵称' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_account' , @level2type = N'COLUMN' , @level2name = N'f_addressor_name';

CREATE TABLE base_msg_monitor (
  f_id nvarchar(50) NOT NULL, 
  f_account_id nvarchar(50), 
  f_account_name nvarchar(50), 
  f_account_code nvarchar(50), 
  f_message_type nvarchar(50), 
  f_message_source nvarchar(50), 
  f_send_time datetime, 
  f_message_template_id nvarchar(50), 
  f_title nvarchar(200), 
  f_receive_user nvarchar(MAX), 
  f_content nvarchar(MAX), 
  f_sort_code bigint, 
  f_creator_time datetime, 
  f_creator_user_id nvarchar(50), 
  f_last_modify_time datetime, 
  f_last_modify_user_id nvarchar(50), 
  f_delete_time datetime, 
  f_delete_user_id nvarchar(50), 
  f_delete_mark int, 
  f_tenant_id nvarchar(50) CONSTRAINT DF_base_msg_monitor_f_tenant_id DEFAULT '0' NOT NULL,
   PRIMARY KEY (f_id, f_tenant_id)
);
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'消息监控表' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_monitor';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'主键id' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_monitor' , @level2type = N'COLUMN' , @level2name = N'f_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'账号id' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_monitor' , @level2type = N'COLUMN' , @level2name = N'f_account_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'账号名称' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_monitor' , @level2type = N'COLUMN' , @level2name = N'f_account_name';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'账号编码' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_monitor' , @level2type = N'COLUMN' , @level2name = N'f_account_code';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'消息类型' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_monitor' , @level2type = N'COLUMN' , @level2name = N'f_message_type';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'消息来源' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_monitor' , @level2type = N'COLUMN' , @level2name = N'f_message_source';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'发送时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_monitor' , @level2type = N'COLUMN' , @level2name = N'f_send_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'消息模板id' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_monitor' , @level2type = N'COLUMN' , @level2name = N'f_message_template_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'标题' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_monitor' , @level2type = N'COLUMN' , @level2name = N'f_title';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'接收人' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_monitor' , @level2type = N'COLUMN' , @level2name = N'f_receive_user';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'内容' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_monitor' , @level2type = N'COLUMN' , @level2name = N'f_content';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'排序' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_monitor' , @level2type = N'COLUMN' , @level2name = N'f_sort_code';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'创建时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_monitor' , @level2type = N'COLUMN' , @level2name = N'f_creator_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'创建用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_monitor' , @level2type = N'COLUMN' , @level2name = N'f_creator_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'修改时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_monitor' , @level2type = N'COLUMN' , @level2name = N'f_last_modify_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'修改用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_monitor' , @level2type = N'COLUMN' , @level2name = N'f_last_modify_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_monitor' , @level2type = N'COLUMN' , @level2name = N'f_delete_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_monitor' , @level2type = N'COLUMN' , @level2name = N'f_delete_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除标志' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_monitor' , @level2type = N'COLUMN' , @level2name = N'f_delete_mark';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'租户id' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_monitor' , @level2type = N'COLUMN' , @level2name = N'f_tenant_id';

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
  f_tenant_id nvarchar(255),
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
  f_tenant_id nvarchar(50),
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
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'租户主键' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_send_template' , @level2type = N'COLUMN' , @level2name = N'f_tenant_id';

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
  f_tenant_id nvarchar(50),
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
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'租户主键' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_sms_field' , @level2type = N'COLUMN' , @level2name = N'f_tenant_id';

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
  f_tenant_id nvarchar(50),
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
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'租户主键' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_template' , @level2type = N'COLUMN' , @level2name = N'f_tenant_id';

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
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'租户主键' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_msg_template_param' , @level2type = N'COLUMN' , @level2name = N'f_tenant_id';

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
  f_tenant_id nvarchar(50),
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
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'租户主键' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_role' , @level2type = N'COLUMN' , @level2name = N'f_tenant_id';

CREATE TABLE base_socials_config (
  f_id nvarchar(50) NOT NULL, 
  f_provider nvarchar(50), 
  f_name nvarchar(50), 
  f_since nvarchar(50), 
  f_icon nvarchar(50), 
  f_logo nvarchar(50), 
  f_client_id nvarchar(50), 
  f_client_secret nvarchar(100), 
  f_agent_id nvarchar(50), 
  f_create_fields nvarchar(255), 
  f_sort_code bigint, 
  f_creator_time datetime, 
  f_creator_user_id nvarchar(50), 
  f_last_modify_time datetime, 
  f_last_modify_user_id nvarchar(50), 
  f_delete_time datetime, 
  f_delete_user_id nvarchar(50), 
  f_delete_mark int, 
  f_tenant_id nvarchar(50), 
  f_description nvarchar(500), 
  f_enabled_mark int,
   PRIMARY KEY (f_id)
);
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'社交服务' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_socials_config';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'主键' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_socials_config' , @level2type = N'COLUMN' , @level2name = N'f_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'平台编码' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_socials_config' , @level2type = N'COLUMN' , @level2name = N'f_provider';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'平台名称' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_socials_config' , @level2type = N'COLUMN' , @level2name = N'f_name';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'版本' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_socials_config' , @level2type = N'COLUMN' , @level2name = N'f_since';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'icon' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_socials_config' , @level2type = N'COLUMN' , @level2name = N'f_icon';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'logo' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_socials_config' , @level2type = N'COLUMN' , @level2name = N'f_logo';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'应用id' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_socials_config' , @level2type = N'COLUMN' , @level2name = N'f_client_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'应用秘钥' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_socials_config' , @level2type = N'COLUMN' , @level2name = N'f_client_secret';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'企业ID' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_socials_config' , @level2type = N'COLUMN' , @level2name = N'f_agent_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'创建字段' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_socials_config' , @level2type = N'COLUMN' , @level2name = N'f_create_fields';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'排序码' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_socials_config' , @level2type = N'COLUMN' , @level2name = N'f_sort_code';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'创建时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_socials_config' , @level2type = N'COLUMN' , @level2name = N'f_creator_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'创建用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_socials_config' , @level2type = N'COLUMN' , @level2name = N'f_creator_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'修改时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_socials_config' , @level2type = N'COLUMN' , @level2name = N'f_last_modify_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'修改用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_socials_config' , @level2type = N'COLUMN' , @level2name = N'f_last_modify_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_socials_config' , @level2type = N'COLUMN' , @level2name = N'f_delete_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_socials_config' , @level2type = N'COLUMN' , @level2name = N'f_delete_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除标志' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_socials_config' , @level2type = N'COLUMN' , @level2name = N'f_delete_mark';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'租户主键' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_socials_config' , @level2type = N'COLUMN' , @level2name = N'f_tenant_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'应用描述' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_socials_config' , @level2type = N'COLUMN' , @level2name = N'f_description';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'有效标志(0-禁用，1-启用)' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_socials_config' , @level2type = N'COLUMN' , @level2name = N'f_enabled_mark';

CREATE TABLE base_socials_users (
  f_id nvarchar(50) NOT NULL, 
  f_user_id nvarchar(50), 
  f_social_type nvarchar(50), 
  f_social_id nvarchar(100), 
  f_social_name nvarchar(100), 
  f_sort_code bigint, 
  f_creator_time datetime, 
  f_creator_user_id nvarchar(50), 
  f_last_modify_time datetime, 
  f_last_modify_user_id nvarchar(50), 
  f_delete_time datetime, 
  f_delete_user_id nvarchar(50), 
  f_delete_mark int, 
  f_tenant_id nvarchar(50) CONSTRAINT DF_base_socials_users_f_tenant_id DEFAULT '0' NOT NULL,
   PRIMARY KEY (f_id, f_tenant_id)
);
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'第三方绑定用户表' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_socials_users';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'自然主键' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_socials_users' , @level2type = N'COLUMN' , @level2name = N'f_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'用户id' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_socials_users' , @level2type = N'COLUMN' , @level2name = N'f_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'第三方类型' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_socials_users' , @level2type = N'COLUMN' , @level2name = N'f_social_type';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'第三方账号id' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_socials_users' , @level2type = N'COLUMN' , @level2name = N'f_social_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'第三方账号' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_socials_users' , @level2type = N'COLUMN' , @level2name = N'f_social_name';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'排序' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_socials_users' , @level2type = N'COLUMN' , @level2name = N'f_sort_code';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'创建时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_socials_users' , @level2type = N'COLUMN' , @level2name = N'f_creator_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'创建用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_socials_users' , @level2type = N'COLUMN' , @level2name = N'f_creator_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'修改时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_socials_users' , @level2type = N'COLUMN' , @level2name = N'f_last_modify_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'修改用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_socials_users' , @level2type = N'COLUMN' , @level2name = N'f_last_modify_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_socials_users' , @level2type = N'COLUMN' , @level2name = N'f_delete_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_socials_users' , @level2type = N'COLUMN' , @level2name = N'f_delete_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除标志' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_socials_users' , @level2type = N'COLUMN' , @level2name = N'f_delete_mark';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'租户id' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_socials_users' , @level2type = N'COLUMN' , @level2name = N'f_tenant_id';

CREATE TABLE base_sso_app (
  f_id nvarchar(50) NOT NULL, 
  f_full_name nvarchar(50), 
  f_icon nvarchar(255), 
  f_app_id nvarchar(50), 
  f_app_secret nvarchar(50), 
  f_identifier nvarchar(255), 
  f_redirect_uris nvarchar(MAX), 
  f_logout_redirect_uris nvarchar(MAX), 
  f_init_login_url nvarchar(255), 
  f_status int, 
  f_source_type int, 
  f_default_protocol nvarchar(50), 
  f_user_syn_url nvarchar(255), 
  f_user_auth_url nvarchar(255), 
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
  f_tenant_id nvarchar(50),
   PRIMARY KEY (f_id)
);
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'应用' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_sso_app';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'主键' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_sso_app' , @level2type = N'COLUMN' , @level2name = N'f_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'应用名称' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_sso_app' , @level2type = N'COLUMN' , @level2name = N'f_full_name';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'应用LOGO' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_sso_app' , @level2type = N'COLUMN' , @level2name = N'f_icon';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'APP ID' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_sso_app' , @level2type = N'COLUMN' , @level2name = N'f_app_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'APP SECRET' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_sso_app' , @level2type = N'COLUMN' , @level2name = N'f_app_secret';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'认证地址' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_sso_app' , @level2type = N'COLUMN' , @level2name = N'f_identifier';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'登录回调URL' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_sso_app' , @level2type = N'COLUMN' , @level2name = N'f_redirect_uris';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'登出回调URL' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_sso_app' , @level2type = N'COLUMN' , @level2name = N'f_logout_redirect_uris';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'发起登录URL' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_sso_app' , @level2type = N'COLUMN' , @level2name = N'f_init_login_url';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'审批状态(0-待审核，1-已通过，2-已拒绝，3-已取消)' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_sso_app' , @level2type = N'COLUMN' , @level2name = N'f_status';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'申请来源(0-内部，1-开放平台)' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_sso_app' , @level2type = N'COLUMN' , @level2name = N'f_source_type';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'默认协议' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_sso_app' , @level2type = N'COLUMN' , @level2name = N'f_default_protocol';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'用户同步URL' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_sso_app' , @level2type = N'COLUMN' , @level2name = N'f_user_syn_url';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'用户验证URL' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_sso_app' , @level2type = N'COLUMN' , @level2name = N'f_user_auth_url';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'排序码' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_sso_app' , @level2type = N'COLUMN' , @level2name = N'f_sort_code';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'应用描述' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_sso_app' , @level2type = N'COLUMN' , @level2name = N'f_description';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'有效标志(0-禁用，1-启用)' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_sso_app' , @level2type = N'COLUMN' , @level2name = N'f_enabled_mark';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'创建时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_sso_app' , @level2type = N'COLUMN' , @level2name = N'f_creator_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'创建用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_sso_app' , @level2type = N'COLUMN' , @level2name = N'f_creator_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'修改时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_sso_app' , @level2type = N'COLUMN' , @level2name = N'f_last_modify_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'修改用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_sso_app' , @level2type = N'COLUMN' , @level2name = N'f_last_modify_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_sso_app' , @level2type = N'COLUMN' , @level2name = N'f_delete_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_sso_app' , @level2type = N'COLUMN' , @level2name = N'f_delete_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除标志' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_sso_app' , @level2type = N'COLUMN' , @level2name = N'f_delete_mark';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'租户主键' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_sso_app' , @level2type = N'COLUMN' , @level2name = N'f_tenant_id';

CREATE TABLE base_sso_record (
  f_id nvarchar(50) NOT NULL, 
  f_type int, 
  f_object_id nvarchar(50), 
  f_status_type int, 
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
  f_handle_user nvarchar(50), 
  f_handle_time datetime, 
  f_handle_opinion nvarchar(500), 
  f_files nvarchar(MAX), 
  f_form_data nvarchar(MAX), 
  f_tenant_id nvarchar(50),
   PRIMARY KEY (f_id)
);
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'审批记录表' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_sso_record';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'主键' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_sso_record' , @level2type = N'COLUMN' , @level2name = N'f_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'审核类型(0-应用，1-资源)' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_sso_record' , @level2type = N'COLUMN' , @level2name = N'f_type';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'数据id' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_sso_record' , @level2type = N'COLUMN' , @level2name = N'f_object_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'意见类型(0-待审核，1-已通过，2-已拒绝，3-已取消)' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_sso_record' , @level2type = N'COLUMN' , @level2name = N'f_status_type';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'排序码' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_sso_record' , @level2type = N'COLUMN' , @level2name = N'f_sort_code';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'描述或说明' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_sso_record' , @level2type = N'COLUMN' , @level2name = N'f_description';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'有效标志(0-禁用，1-启用)' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_sso_record' , @level2type = N'COLUMN' , @level2name = N'f_enabled_mark';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'创建时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_sso_record' , @level2type = N'COLUMN' , @level2name = N'f_creator_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'创建用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_sso_record' , @level2type = N'COLUMN' , @level2name = N'f_creator_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'修改时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_sso_record' , @level2type = N'COLUMN' , @level2name = N'f_last_modify_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'修改用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_sso_record' , @level2type = N'COLUMN' , @level2name = N'f_last_modify_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_sso_record' , @level2type = N'COLUMN' , @level2name = N'f_delete_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_sso_record' , @level2type = N'COLUMN' , @level2name = N'f_delete_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除标志' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_sso_record' , @level2type = N'COLUMN' , @level2name = N'f_delete_mark';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'处理人员(申请人员)' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_sso_record' , @level2type = N'COLUMN' , @level2name = N'f_handle_user';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'处理时间(申请时间)' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_sso_record' , @level2type = N'COLUMN' , @level2name = N'f_handle_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'处理意见(申请原因)' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_sso_record' , @level2type = N'COLUMN' , @level2name = N'f_handle_opinion';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'文件列表' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_sso_record' , @level2type = N'COLUMN' , @level2name = N'f_files';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'表单记录' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_sso_record' , @level2type = N'COLUMN' , @level2name = N'f_form_data';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'租户主键' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_sso_record' , @level2type = N'COLUMN' , @level2name = N'f_tenant_id';

CREATE TABLE base_sso_resource (
  f_id nvarchar(50) NOT NULL, 
  f_en_code nvarchar(50), 
  f_description nvarchar(500), 
  f_res_level int, 
  f_auth_tip nvarchar(500), 
  f_creator_time datetime, 
  f_creator_user_id nvarchar(50), 
  f_last_modify_time datetime, 
  f_last_modify_user_id nvarchar(50), 
  f_delete_time datetime, 
  f_delete_user_id nvarchar(50), 
  f_delete_mark int, 
  f_tenant_id nvarchar(50),
   PRIMARY KEY (f_id)
);
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'资源管理' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_sso_resource';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'主键' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_sso_resource' , @level2type = N'COLUMN' , @level2name = N'f_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'资源编码' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_sso_resource' , @level2type = N'COLUMN' , @level2name = N'f_en_code';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'资源描述' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_sso_resource' , @level2type = N'COLUMN' , @level2name = N'f_description';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'资源等级(0-公开，1-一般，2-敏感)' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_sso_resource' , @level2type = N'COLUMN' , @level2name = N'f_res_level';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'授权提示语' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_sso_resource' , @level2type = N'COLUMN' , @level2name = N'f_auth_tip';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'创建时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_sso_resource' , @level2type = N'COLUMN' , @level2name = N'f_creator_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'创建用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_sso_resource' , @level2type = N'COLUMN' , @level2name = N'f_creator_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'修改时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_sso_resource' , @level2type = N'COLUMN' , @level2name = N'f_last_modify_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'修改用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_sso_resource' , @level2type = N'COLUMN' , @level2name = N'f_last_modify_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_sso_resource' , @level2type = N'COLUMN' , @level2name = N'f_delete_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_sso_resource' , @level2type = N'COLUMN' , @level2name = N'f_delete_user_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除标志' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_sso_resource' , @level2type = N'COLUMN' , @level2name = N'f_delete_mark';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'租户主键' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_sso_resource' , @level2type = N'COLUMN' , @level2name = N'f_tenant_id';

CREATE TABLE base_sys_config (
  f_id nvarchar(50) CONSTRAINT DF_base_sys_config_f_id DEFAULT '0' NOT NULL, 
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
  f_tenant_id nvarchar(50),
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
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'租户主键' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_sys_config' , @level2type = N'COLUMN' , @level2name = N'f_tenant_id';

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
  f_tenant_id nvarchar(50), 
  f_app_id nvarchar(50),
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
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'租户主键' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_sys_log' , @level2type = N'COLUMN' , @level2name = N'f_tenant_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'应用id' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_sys_log' , @level2type = N'COLUMN' , @level2name = N'f_app_id';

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
  f_description nvarchar(255),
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
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'描述' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_user' , @level2type = N'COLUMN' , @level2name = N'f_description';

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
  f_tenant_id nvarchar(50),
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
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'租户主键' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_user_old_password' , @level2type = N'COLUMN' , @level2name = N'f_tenant_id';

CREATE NONCLUSTERED INDEX i_ba_foi ON base_authorize(f_object_id);

CREATE NONCLUSTERED INDEX i_bsl_ft_frm_fru_fct ON base_sys_log(f_type, f_request_method, f_request_url, f_creator_time);

INSERT INTO base_app_protocols (f_id, f_app_id, f_protocol, f_config_data, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('768086197066011141', '768085549729714693', 'oidc', '{"grantTypes":["authorization_code"],"responseTypes":["code","code-id_token","id_token"],"idTokenSigned":"RS256","tokenObtain":"client_secret_post","tokenIntrospection":"client_secret_post","tokenRevocation":"client_secret_post","authorizationCodeExpire":5,"idTokenExpire":5,"accessTokenExpire":1440,"refreshTokenExpire":5,"rotateRefreshToken":1,"rotateRefreshTokenExpire":1,"skipImplicitRules":1,"rsaKey":"{\"privateKey\":\"MIIEvgIBADANBgkqhkiG9w0BAQEFAASCBKgwggSkAgEAAoIBAQC/jw9XImUcWte4vU9nJtu6NT0LiCgAzXPEzTXBKPC7Y8IgPSSWuM+GHI54X7hJqbpq6/KVXzVRdYtCUIFouPNUKt+IAPAV9FXZRKas9Q0rYyYjNm0XCS7WBhIeakj0hOYLnvxCKnYUCCffEOdjKq9C6ZK6MWVLO/0amKEJTjdQux3oy9JOSUy+PytXTQaHsqT0Tq2rR9pJRgFOnaCgcHQmyuvMiuchtl+DxMp8EcgNBLDN2fnrAB+x39/5CXpqfCbOdHE5fd8T/wgtbJghqusjhcf9MMU0RQJpCwB/62vF+sj2W2xGL3INLJxmIVJR3xp9oH3Pnr/tvkxld9DBP445AgMBAAECggEAHYhI+WpGU9eGhAb9n53MSNot2eIJJsyF8Vyg0bGF4aH42v8KLcl6xwaOiWzabNLjuFm9eb1mqzMXv+bI+LPw4bRFZ4KbgQr9FETC/I3AFMURq2KX8XH7PEhN0U4aBsaZb8e4RNwmfaKfQQLqZW2+fO6lLhrw7qcmN4w54YUjPokB9+mksSkIRiRjEUPb6OGp2kkYxlw2iukf5VKilOBhRG2/ndKa5X/Zngbt1Ee26vTYRVya5L5mekg6xSmWNYnGCwCsHHOp3kCAJ+xw/CbvlT0iLjw62Z2fbD2LCt4oQKtfH312dDFvOW8JAOKJlWBuFhNOlSMFs9qIF9xD6bBPnQKBgQDzL6jwDSwwjeFk2clWQReH6efNqpzNsaMQayRQiJVr+F9bbAjX2iYrcZZuWqmMIuEHIHbgnAVI7dCwCn8yrGJFF1pZ23wVFWeFfvtnf0Y/jRiRS9TQZ9MCL6j63gsSeySv1N5YtWjaGPlWT8BG31IvAJlakBQJar40s7lT2Ds6NQKBgQDJpv+WJyZvk0jiy1oX34uYSB44Ie+lRU47L0giy+O4DRn4j7sYJra7XJn1J7VrKF3x8jsxWDhvKGBdtl8SLt1K0B+Kzm1cxK5Kd3II5aPWCrfykiinGZJ9Cc6VnOFAZYt6sEe2JmG0BkJTXBl314TBhG3U1mpa69Bqb3jaxdSkdQKBgQDvGrw7EmiRcN7dXvkD8solG0mMQSUdZXwT55R0DmcEGtf/NpDXUqlW677h0AiGPcENVdEsdJsJorIedKOt+ipBDn4KfbBZtorrife8Qjqav6sZKPsc0gh5TM0TpAA08pkWvPDFPdDTJ9z4DT/bLzZJ+ofNsH3S6H4NqWwd0SwixQKBgCBWpbpgwOs3xYKJdgNKGErtldsOpi3s9WTMalcaN4S2pSmVcz2mR7u4WABWw+NRb+9zF0cMjNBWu02MB6cU2Ow8gDJ0dFliOUk76o++tA2JXoKKKfbSRQnEXtrjc8QuBLZCOt3dPeHu9wgDRxpO971JDYwKbrfyBVRsWAdNnpJZAoGBAKVmauFz1cwFmoQ+/fqozmUr0TWfg/QQ8MNnhyblW9uq56qxCGhorw3khhD2Fzh276uGd1RSNfttPYXf6PAHQcfwGqbJRQGi/qsxAaxYxuGHE/8nXHc+44mPUe7MzajCeOxckmFhcDkSG1s9gxlym3jGWek+DTsao1X0cozYpp1F\",\"publicKey\":\"MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAv48PVyJlHFrXuL1PZybbujU9C4goAM1zxM01wSjwu2PCID0klrjPhhyOeF+4Sam6auvylV81UXWLQlCBaLjzVCrfiADwFfRV2USmrPUNK2MmIzZtFwku1gYSHmpI9ITmC578Qip2FAgn3xDnYyqvQumSujFlSzv9GpihCU43ULsd6MvSTklMvj8rV00Gh7Kk9E6tq0faSUYBTp2goHB0JsrrzIrnIbZfg8TKfBHIDQSwzdn56wAfsd/f+Ql6anwmznRxOX3fE/8ILWyYIarrI4XH/TDFNEUCaQsAf+trxfrI9ltsRi9yDSycZiFSUd8afaB9z56/7b5MZXfQwT+OOQIDAQAB\"}"}', '2025-12-09T14:40:22', '349057407209541', '2025-12-09T16:57:27', '349057407209541', NULL, NULL, NULL, '0');
INSERT INTO base_app_protocols (f_id, f_app_id, f_protocol, f_config_data, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('768086197066011142', '768085549729714693', 'oauth2', '{"grantTypes":["authorization_code"],"tokenIntrospection":"client_secret_post","tokenRevocation":"client_secret_post"}', '2025-12-09T14:40:22', '349057407209541', '2025-12-09T16:57:27', '349057407209541', NULL, NULL, NULL, '0');
INSERT INTO base_app_protocols (f_id, f_app_id, f_protocol, f_config_data, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('784332032875432517', '784331251619203653', 'oidc', '{"grantTypes":["authorization_code"],"responseTypes":["code"],"idTokenSigned":"HS256","tokenObtain":"client_secret_post","tokenIntrospection":"client_secret_post","tokenRevocation":"client_secret_post","rotateRefreshToken":0,"rotateRefreshTokenExpire":0,"skipImplicitRules":0,"authorizationCodeExpire":5,"idTokenExpire":5,"accessTokenExpire":5,"refreshTokenExpire":5,"rsaKey":"{\"privateKey\":\"MIIEvQIBADANBgkqhkiG9w0BAQEFAASCBKcwggSjAgEAAoIBAQCvrMQ+vjwdJmi9dqmNYnHrESNeHlccu1xBYMK9et7HTEFwFcuPFGd5vzTSzTiC7qiqpyavuKBfgDad481uCe9pFwFqsH2fCaqm4bzgDUTzJYEyQQ1LkjnuSze/wxy2vIQ3QaCrgILexUgiobdXZN5QTCt3TT3X37pezZ9pjG07hFnvLZUdzgXr2tNEcJRm/kRtCv7VW6Tg5m4ebWHO9UkZG4bhjWn6CXGwKZnMMk0neXobyIMsU/qwl1sPIWjB7q+L6vW4ZWzBywYr7z6OmFSolTC98CROGFC6acOn9F9pwFMtvVr6xXBXmIy4HxpphFVX2MXSmuGuPaNU2gxXaojVAgMBAAECggEAU5Zh3fTIR5px9cxTSpmP2KhT6sGG833WnKj8oAmpnKyU6k8EhzTPM2eeK7tH60zBZkmYJ74yWJ553lB4+6Wwi5FNtET70MNZtoPsSbMmnoa23YGEYPPXqqGRiiW9MNmsE1qfp1rDaln2Q7wsr2GoQg6sE9zl0yR52gf+lMsjYlCB2/PEK6RoTHn44hdj9QsW5y07X7oxZ4iN8SXK+2cNRFfvkAH/s6lMTnnqRZZVqZcreiAXI8LGjW0MxKvg6NUw39CCKGMtO8HMNRfsbg0CxrIjQSj+hUPs/eSBZ8FYaWcAVvFR843uH1FdlbSwkWED7we6nHL0/qUQXyoUm5L01QKBgQDFEyNv7pVILYFawgBnJZANg20cXC5NiCvcMNla9NSz3KS6G9DOoUG9tIkokbZpE8FrZryAJiSLKKFqyNum8+76/pn1HPvGzpa86uDpqadIv6B5Ea9dsSt4hrTuCaXiwe37EGXlVR82ag0Km0fS8AY3ksA7PUuBZIaY4rTBqR0vzwKBgQDkM5kdTMV+yxSSo+HBl2BfoUfkjPtzS1j0N0DcyNI3gQEds//YiSasB5gxl3oynFYZlR+St9Ev1t/pHjZolclxNWelCb0gZ6xxMdnJLvr5LZbCTUYsEsU022ZbPnHzd4u6MfeKGSSZbZxY0Vn1FzXxcAwS6ytsMfS4KtmLKXMiGwKBgQCwmLjNqabd+eELWgMQawmOAnJ40mWvllFvS9rJ9dDQp+x41Uokjz4g57FsyD4EJO7S9kn+L6/Zf3w9+2VRUw+YnSOLEQDRIvjSq0sGN7+uogED3IQf2g5RP6zMDZs3+n3t18DnY4LHuPqcwY74B5wamodlzkRl25X9VFGTpJ6B4wKBgGGQGc8oCmuqAVKsVBGDWYWpG2aAS+S/+vj2QnniNdXbBpIfaau2/1yfJpdVLr5CjqEDW2tLwViVokc1ToeqOmR3M6egoUYgbN48NONJfa1Yq1LI3M5s+/kcMAeki+1OV+O0ByP4megqr6RdZPtfAAYIJHFWL8tjFEBEuZtAjmOvAoGAenl7XWTax92Ey4nhEp2T7CbNvoh3NBnTpIDtT61DznS7aQZrYVkO8DLvIXtuNL6QTiMkF/OjrOpLdVUTnqsqeZeNk9wLdi44PmJYgogjD9qChPUJCdysU1gsAKWqsMeBTqd8uBKcC2cuNCcozyPBMOeBE88N5WfX+Q4g6AMdr08=\",\"publicKey\":\"MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAr6zEPr48HSZovXapjWJx6xEjXh5XHLtcQWDCvXrex0xBcBXLjxRneb800s04gu6oqqcmr7igX4A2nePNbgnvaRcBarB9nwmqpuG84A1E8yWBMkENS5I57ks3v8MctryEN0Ggq4CC3sVIIqG3V2TeUEwrd00919+6Xs2faYxtO4RZ7y2VHc4F69rTRHCUZv5EbQr+1Vuk4OZuHm1hzvVJGRuG4Y1p+glxsCmZzDJNJ3l6G8iDLFP6sJdbDyFowe6vi+r1uGVswcsGK+8+jphUqJUwvfAkThhQumnDp/RfacBTLb1a+sVwV5iMuB8aaYRVV9jF0prhrj2jVNoMV2qI1QIDAQAB\"}"}', '2026-01-23T10:35:31', '349057407209541', '2026-01-23T10:35:36', '349057407209541', NULL, NULL, NULL, '0');
INSERT INTO base_app_protocols (f_id, f_app_id, f_protocol, f_config_data, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('784332032875432518', '784331251619203653', 'oauth2', '{"grantTypes":["authorization_code"],"tokenIntrospection":"client_secret_post","tokenRevocation":"client_secret_post"}', '2026-01-23T10:35:31', '349057407209541', '2026-01-23T10:35:37', '349057407209541', NULL, NULL, NULL, '0');
INSERT INTO base_app_protocols (f_id, f_app_id, f_protocol, f_config_data, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('784332198059706949', '784331189832911429', 'oidc', '{"grantTypes":["authorization_code"],"responseTypes":["code"],"idTokenSigned":"HS256","tokenObtain":"client_secret_post","tokenIntrospection":"client_secret_post","tokenRevocation":"client_secret_post","rotateRefreshToken":0,"rotateRefreshTokenExpire":0,"skipImplicitRules":0,"authorizationCodeExpire":5,"idTokenExpire":5,"accessTokenExpire":5,"refreshTokenExpire":5,"rsaKey":"{\"privateKey\":\"MIIEvQIBADANBgkqhkiG9w0BAQEFAASCBKcwggSjAgEAAoIBAQDAdeAyPjs/Q4eJ8NqZq7IRIDTRLl91FoK+6kj20jKZLVQhFprp83hmUWYPlKdZ0L7drSFynqGwXTuHIvMA28mG8vnTZ7Rm6XaXNIZTXWDWGW28if8M0vhAzSEYtCv96cb7e3D7I0Q0XBR0oqruwmmiOsAD/55l0e/nOO4tlxfm5rI+OgywflRSMgRjtZmd6uZVJrQS5CIfTG6cZcwC1a6YHgbI+XAPR4L4u1mcoeTRFQWe/0VKXWrGukPk3JuzgKgG6BNPjMYOGGa03dEJh/qDW7mZ6Jla0iauClTwZbCqtAxU6NAKPDnwvSYeytrF6d+sZzhqGLsMHamOpJ0RLjinAgMBAAECggEAEYMoUVS5o2S2UpDoneRc9uiipbNohYj01gEPfpYF0KD/72V/1xs2W2kQtl46aWvF0k9MpIIBXcDosmqLCLWhvXZ30Qq2BEnou+glnjRNpBhQP0BMmugfesCvlZs0suKwyR/5rysNq7itNn0OvLGoAautiS+bRCc5gyVPrDT8Ecsc+IEnQ3a29XXe2xsj05NCW663wWreZSWYqZjG9wo4jrdAIW7WTcjSehwjDNL2PfUMkNw/ji9UtLWcF1DTzagb7pRwekYE4eY40RzTy+ry5KC/rcqj7q4Nut4kHQIlPuHNqwn9NMblZczROwaLQ7xc07Am+SAK/SjmTZ3yeDQe4QKBgQDr7nx3c95cVb1q7hAj4QNh9ZetzoezwJv8lGewtWV2Gxhyexn7m5jG/dJL6qR85GP3z2gie+KPQw3rZHy/xmJN4Rk9mORc0Ui3lbTBGO/9i9k9lV7jyx7ZMi0Q0UQFnER8Nl9OA6/IZc5LZkPCuuTBZzjaaRoCyo1IUEFfZ8Ea/wKBgQDQ1Mla/6NT4BYzBIOmKOVQ9gzb9jtplvvdlrZyxWNqnivV7XhSdDw3k14r2PC133FTKNGzsAxR6SwnaH6/oSqlwk+pjUgWBBj54BlBBMRXiV6Gf3G88hgjvvQelLefZJBHpcc6s7D0TZ8E+D55ZN9CYrtCrMDW/7c18vcHBWIqWQKBgBFFznr4Uqkz5cA0WZ4m1RaQ4l/pJOo2CbV+L/Ex9pGk/i8zb/2JsK+w2XqRXSV/mwoDdz4/D6EpaZV4L+HiZkQJXM2zqdRZxhcasLcKWleXq3nku6O1tTZ1g/MdPvuiKylk2alef7oOKgI/JGrXP/Qg2Hq1AyB9L8bBiWewsuSFAoGAN9LZ7KBvmalKZeLsCkveWREdCOO+qBA7TdXO+ck4NTUJBMvRIUF/I2AaiWAZoJSVZ6R+wijqci8BpZsyXqmHi/3wa6OfxHrd7lXwikfq8HeBNDT3Q4n31/5gpZgdqdcpFm4DXvbP886YFq0BjlPftpBL/JvPhOmgoSRM0qymvCkCgYEAsjTmrEJI/wCUEGe8rAMCFCy2xWCqdBOtzxbIKjwJXXa1uzMs0PXtTES5/TqbjPrzXNYCWotwrs16mFEgSPhn8J1HF6zcbW3sVPJYrtvknbn/3EqCAw4qr2N84D11WdAzwH6pLFHakyrUMKTN/wxdpt0YChmK58ZEWPvFIsfv9G0=\",\"publicKey\":\"MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAwHXgMj47P0OHifDamauyESA00S5fdRaCvupI9tIymS1UIRaa6fN4ZlFmD5SnWdC+3a0hcp6hsF07hyLzANvJhvL502e0Zul2lzSGU11g1hltvIn/DNL4QM0hGLQr/enG+3tw+yNENFwUdKKq7sJpojrAA/+eZdHv5zjuLZcX5uayPjoMsH5UUjIEY7WZnermVSa0EuQiH0xunGXMAtWumB4GyPlwD0eC+LtZnKHk0RUFnv9FSl1qxrpD5Nybs4CoBugTT4zGDhhmtN3RCYf6g1u5meiZWtImrgpU8GWwqrQMVOjQCjw58L0mHsraxenfrGc4ahi7DB2pjqSdES44pwIDAQAB\"}"}', '2026-01-23T10:36:10', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_app_protocols (f_id, f_app_id, f_protocol, f_config_data, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('784332198059706950', '784331189832911429', 'oauth2', '{"grantTypes":["authorization_code"],"tokenIntrospection":"client_secret_post","tokenRevocation":"client_secret_post"}', '2026-01-23T10:36:10', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');



INSERT INTO base_app_user_relation (f_id, f_user_id, f_app_id, f_app_user_id, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('786204244289002885', '349057407209541', '784331251619203653', '786204226333187461', '2026-01-28T14:35:01', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_app_user_relation (f_id, f_user_id, f_app_id, f_app_user_id, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('786204244326751621', '349057407209541', '784331189832911429', '786204226333187462', '2026-01-28T14:35:01', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');

INSERT INTO base_app_users (f_id, f_app_id, f_account, f_full_name, f_phone, f_email, f_open_id, f_approval, f_approval_time, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('786204226333187461', '784331251619203653', 'admin', N'管理员', '15650002365', '5555556@163.com', 'sj1SamHA0Hzll0pJe1wamXFxg8PfqU5x', 0, NULL, '2026-01-28T14:34:57', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_app_users (f_id, f_app_id, f_account, f_full_name, f_phone, f_email, f_open_id, f_approval, f_approval_time, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('786204226333187462', '784331189832911429', 'admin', N'管理员', '15650002365', '5555556@163.com', 'P0K4qhavbbaTgeRdUcz9ANXI2QMnABRv', 0, NULL, '2026-01-28T14:34:57', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');


INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('2004366742406696960', 'user', '349057407209541', 'role', '666911261245571846', NULL, '2025-12-26T09:40:45', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('2004366773184499712', 'user', '349057407209541', 'role', '666911261245571845', NULL, '2025-12-26T09:40:53', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('786204850605006277', 'module', '643238393594001', 'role', '666911261245571844', NULL, '2026-01-28T14:37:25', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('786204850630172101', 'module', '643238393594002', 'role', '666911261245571844', NULL, '2026-01-28T14:37:25', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('786204850655337925', 'module', '643238393594003', 'role', '666911261245571844', NULL, '2026-01-28T14:37:25', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('786204850680503749', 'module', '643238393594004', 'role', '666911261245571844', NULL, '2026-01-28T14:37:25', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('786204850693086661', 'module', '643238393594005', 'role', '666911261245571844', NULL, '2026-01-28T14:37:25', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('786204850718252485', 'module', '643238393594006', 'role', '666911261245571844', NULL, '2026-01-28T14:37:25', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('786204850739224005', 'module', '643238393594007', 'role', '666911261245571844', NULL, '2026-01-28T14:37:25', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('786204850764389829', 'module', '643238393594008', 'role', '666911261245571844', NULL, '2026-01-28T14:37:25', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('786204850806332869', 'module', '643238393594009', 'role', '666911261245571844', NULL, '2026-01-28T14:37:25', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('786204850823110085', 'module', '643238393594010', 'role', '666911261245571844', NULL, '2026-01-28T14:37:25', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('786204850848275909', 'module', '643238393594011', 'role', '666911261245571844', NULL, '2026-01-28T14:37:25', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('786204850865053125', 'module', '643238393594012', 'role', '666911261245571844', NULL, '2026-01-28T14:37:25', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('786204850894413253', 'module', '643238393594013', 'role', '666911261245571844', NULL, '2026-01-28T14:37:25', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('786204850915384773', 'module', '643238393594014', 'role', '666911261245571844', NULL, '2026-01-28T14:37:25', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('786204850936356293', 'module', '643238393593938', 'role', '666911261245571844', NULL, '2026-01-28T14:37:25', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('786204850957327813', 'module', '643238393593939', 'role', '666911261245571844', NULL, '2026-01-28T14:37:25', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('786204850982493637', 'module', '643238393593941', 'role', '666911261245571844', NULL, '2026-01-28T14:37:25', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('786204851007659461', 'module', '643238393593942', 'role', '666911261245571844', NULL, '2026-01-28T14:37:25', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('786204851024436677', 'module', '643238393593946', 'role', '666911261245571844', NULL, '2026-01-28T14:37:25', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('786204851045408197', 'module', '643238393593944', 'role', '666911261245571844', NULL, '2026-01-28T14:37:25', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('786204851062185413', 'module', '643238393593948', 'role', '666911261245571844', NULL, '2026-01-28T14:37:25', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('786204851083156933', 'module', '643238393593950', 'role', '666911261245571844', NULL, '2026-01-28T14:37:25', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('786204851116711365', 'module', '643238393593951', 'role', '666911261245571844', NULL, '2026-01-28T14:37:25', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('786204851137682885', 'module', '643238393593952', 'role', '666911261245571844', NULL, '2026-01-28T14:37:25', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('786204851154460101', 'module', '643238393593957', 'role', '666911261245571844', NULL, '2026-01-28T14:37:25', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('786204851171237317', 'module', '643238393593959', 'role', '666911261245571844', NULL, '2026-01-28T14:37:26', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('786204851183820229', 'module', '643238393593967', 'role', '666911261245571844', NULL, '2026-01-28T14:37:26', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('786204851204791749', 'module', '643238393593968', 'role', '666911261245571844', NULL, '2026-01-28T14:37:26', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('786204851229957573', 'module', '643238393593969', 'role', '666911261245571844', NULL, '2026-01-28T14:37:26', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('786204851242540485', 'module', '643238393593970', 'role', '666911261245571844', NULL, '2026-01-28T14:37:26', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('786204851259317701', 'module', '643238393593971', 'role', '666911261245571844', NULL, '2026-01-28T14:37:26', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');



INSERT INTO base_module (f_id, f_parent_id, f_type, f_full_name, f_en_code, f_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_category, f_url_address, f_page_address, f_icon, f_link_target, f_property_json, f_module_id, f_tenant_id) VALUES ('643238393593938', '-1', 1, N'系统管理', 'systemCenter', '309228585019769285', NULL, 1, 4, '2025-02-08T12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', '', '', 'icon-ym icon-ym-system', '_self', '{"moduleId":"","iconBackgroundColor":"","isTree":0}', NULL, '0');
INSERT INTO base_module (f_id, f_parent_id, f_type, f_full_name, f_en_code, f_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_category, f_url_address, f_page_address, f_icon, f_link_target, f_property_json, f_module_id, f_tenant_id) VALUES ('643238393593939', '643238393593938', 1, N'用户权限', 'permission', '309228585019769285', NULL, 1, 0, '2025-02-08T12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', '', '', 'icon-ym icon-ym-permission', '_self', '{"moduleId":"","iconBackgroundColor":"","isTree":0}', NULL, '0');
INSERT INTO base_module (f_id, f_parent_id, f_type, f_full_name, f_en_code, f_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_category, f_url_address, f_page_address, f_icon, f_link_target, f_property_json, f_module_id, f_tenant_id) VALUES ('643238393593941', '643238393593939', 2, N'用户管理', 'permission.user', '309228585019769285', NULL, 1, 1, '2025-02-08T12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'permission/user', 'permission/user', 'icon-ym icon-ym-user', '_self', '{"moduleId":"","iconBackgroundColor":"","isTree":0}', NULL, '0');
INSERT INTO base_module (f_id, f_parent_id, f_type, f_full_name, f_en_code, f_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_category, f_url_address, f_page_address, f_icon, f_link_target, f_property_json, f_module_id, f_tenant_id) VALUES ('643238393593942', '643238393593939', 2, N'角色管理', 'permission.role', '309228585019769285', NULL, 1, 2, '2025-02-08T12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'permission/role', 'permission/role', 'icon-ym icon-ym-role', '_self', '{"moduleId":"","iconBackgroundColor":"","isTree":0}', NULL, '0');
INSERT INTO base_module (f_id, f_parent_id, f_type, f_full_name, f_en_code, f_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_category, f_url_address, f_page_address, f_icon, f_link_target, f_property_json, f_module_id, f_tenant_id) VALUES ('643238393593944', '643238393593939', 2, N'权限管理', 'permission.auth', '309228585019769285', NULL, 1, 4, '2025-02-08T12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'permission/auth', 'permission/auth', 'icon-ym icon-ym-authorize', '_self', '{"moduleId":"","iconBackgroundColor":"","isTree":0}', NULL, '0');
INSERT INTO base_module (f_id, f_parent_id, f_type, f_full_name, f_en_code, f_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_category, f_url_address, f_page_address, f_icon, f_link_target, f_property_json, f_module_id, f_tenant_id) VALUES ('643238393593946', '643238393593939', 2, N'菜单管理', 'permission.menu', '309228585019769285', NULL, 1, 3, '2025-02-08T12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'permission/menu', 'permission/menu', 'icon-ym icon-ym-route-menu', '_self', '{"moduleId":"","iconBackgroundColor":"","isTree":0}', NULL, '0');
INSERT INTO base_module (f_id, f_parent_id, f_type, f_full_name, f_en_code, f_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_category, f_url_address, f_page_address, f_icon, f_link_target, f_property_json, f_module_id, f_tenant_id) VALUES ('643238393593948', '643238393593938', 1, N'消息中心', 'msgCenter', '309228585019769285', NULL, 1, 2, '2025-02-08T12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', '', '', 'icon-ym icon-ym-msgCenter', '_self', '{"moduleId":"","iconBackgroundColor":"","isTree":0}', NULL, '0');
INSERT INTO base_module (f_id, f_parent_id, f_type, f_full_name, f_en_code, f_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_category, f_url_address, f_page_address, f_icon, f_link_target, f_property_json, f_module_id, f_tenant_id) VALUES ('643238393593950', '643238393593948', 2, N'消息模板', 'msgCenter.msgTemplate', '309228585019769285', NULL, 1, 1, '2025-02-08T12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'msgCenter/msgTemplate', 'msgCenter/msgTemplate', 'icon-ym icon-ym-msgTemplate', '_self', '{"moduleId":"","iconBackgroundColor":"","isTree":0}', NULL, '0');
INSERT INTO base_module (f_id, f_parent_id, f_type, f_full_name, f_en_code, f_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_category, f_url_address, f_page_address, f_icon, f_link_target, f_property_json, f_module_id, f_tenant_id) VALUES ('643238393593951', '643238393593948', 2, N'发送配置', 'msgCenter.sendConfig', '309228585019769285', NULL, 1, 2, '2025-02-08T12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'msgCenter/sendConfig', 'msgCenter/sendConfig', 'icon-ym icon-ym-route-sendConfig', '_self', '{"moduleId":"","iconBackgroundColor":"","isTree":0}', NULL, '0');
INSERT INTO base_module (f_id, f_parent_id, f_type, f_full_name, f_en_code, f_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_category, f_url_address, f_page_address, f_icon, f_link_target, f_property_json, f_module_id, f_tenant_id) VALUES ('643238393593952', '643238393593948', 2, N'消息监控', 'msgCenter.monitor', '309228585019769285', NULL, 1, 2, '2025-02-08T12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'msgCenter/msgMonitor', 'msgCenter/msgMonitor', 'icon-ym icon-ym-route-msgMonitor', '_self', '{"moduleId":"","iconBackgroundColor":"","isTree":0}', NULL, '0');
INSERT INTO base_module (f_id, f_parent_id, f_type, f_full_name, f_en_code, f_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_category, f_url_address, f_page_address, f_icon, f_link_target, f_property_json, f_module_id, f_tenant_id) VALUES ('643238393593957', '643238393593938', 1, N'系统设置', 'sysConfig', '309228585019769285', NULL, 1, 3, '2025-02-08T12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', '', '', 'icon-ym icon-ym-sysConfig', '_self', '{"moduleId":"","iconBackgroundColor":"","isTree":0}', NULL, '0');
INSERT INTO base_module (f_id, f_parent_id, f_type, f_full_name, f_en_code, f_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_category, f_url_address, f_page_address, f_icon, f_link_target, f_property_json, f_module_id, f_tenant_id) VALUES ('643238393593959', '643238393593957', 2, N'系统策略', 'sysConfig.strategy', '309228585019769285', NULL, 1, 1, '2025-02-08T12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'sysConfig/strategy', 'sysConfig/strategy', 'icon-ym icon-ym-route-strategy', '_self', '{"moduleId":"","iconBackgroundColor":"","isTree":0}', NULL, '0');
INSERT INTO base_module (f_id, f_parent_id, f_type, f_full_name, f_en_code, f_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_category, f_url_address, f_page_address, f_icon, f_link_target, f_property_json, f_module_id, f_tenant_id) VALUES ('643238393593967', '643238393593938', 1, N'系统日志', 'sysLog', '309228585019769285', NULL, 1, 4, '2025-02-08T12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', '', '', 'icon-ym icon-ym-route-sysLog', '_self', '{"moduleId":"","iconBackgroundColor":"","isTree":0}', NULL, '0');
INSERT INTO base_module (f_id, f_parent_id, f_type, f_full_name, f_en_code, f_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_category, f_url_address, f_page_address, f_icon, f_link_target, f_property_json, f_module_id, f_tenant_id) VALUES ('643238393593968', '643238393593967', 2, N'登录日志', 'sysLog.loginLog', '309228585019769285', NULL, 1, 0, '2025-02-08T12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'sysLog/loginLog', 'sysLog/loginLog', 'icon-ym icon-ym-route-loginLog', '_self', '{"moduleId":"","iconBackgroundColor":"","isTree":0}', NULL, '0');
INSERT INTO base_module (f_id, f_parent_id, f_type, f_full_name, f_en_code, f_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_category, f_url_address, f_page_address, f_icon, f_link_target, f_property_json, f_module_id, f_tenant_id) VALUES ('643238393593969', '643238393593967', 2, N'请求日志', 'sysLog.requestLog', '309228585019769285', NULL, 1, 1, '2025-02-08T12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'sysLog/requestLog', 'sysLog/requestLog', 'icon-ym icon-ym-route-requestLog', '_self', '{"moduleId":"","iconBackgroundColor":"","isTree":0}', NULL, '0');
INSERT INTO base_module (f_id, f_parent_id, f_type, f_full_name, f_en_code, f_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_category, f_url_address, f_page_address, f_icon, f_link_target, f_property_json, f_module_id, f_tenant_id) VALUES ('643238393593970', '643238393593967', 2, N'操作日志', 'sysLog.operateLog', '309228585019769285', NULL, 1, 2, '2025-02-08T12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'sysLog/operateLog', 'sysLog/operateLog', 'icon-ym icon-ym-route-operateLog', '_self', '{"moduleId":"","iconBackgroundColor":"","isTree":0}', NULL, '0');
INSERT INTO base_module (f_id, f_parent_id, f_type, f_full_name, f_en_code, f_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_category, f_url_address, f_page_address, f_icon, f_link_target, f_property_json, f_module_id, f_tenant_id) VALUES ('643238393593971', '643238393593967', 2, N'异常日志', 'sysLog.errorLog', '309228585019769285', NULL, 1, 3, '2025-02-08T12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'sysLog/errorLog', 'sysLog/errorLog', 'icon-ym icon-ym-route-errorLog', '_self', '{"moduleId":"","iconBackgroundColor":"","isTree":0}', NULL, '0');
INSERT INTO base_module (f_id, f_parent_id, f_type, f_full_name, f_en_code, f_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_category, f_url_address, f_page_address, f_icon, f_link_target, f_property_json, f_module_id, f_tenant_id) VALUES ('643238393594001', '-1', 1, N'应用管理', 'appCenter', '309228585019769285', '', 1, 1, '2025-02-08T12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', NULL, NULL, 'icon-ym icon-ym-route-appCenter', '_self', '{"moduleId":"","iconBackgroundColor":"","isTree":0}', NULL, '0');
INSERT INTO base_module (f_id, f_parent_id, f_type, f_full_name, f_en_code, f_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_category, f_url_address, f_page_address, f_icon, f_link_target, f_property_json, f_module_id, f_tenant_id) VALUES ('643238393594002', '643238393594001', 2, N'应用申请', 'appCenter.appApply', '309228585019769285', '', 1, 1, '2025-02-08T12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'appCenter/appApply', 'appCenter/appApply', 'icon-ym icon-ym-webForm', '_self', '{"moduleId":"","iconBackgroundColor":"","isTree":0}', NULL, '0');
INSERT INTO base_module (f_id, f_parent_id, f_type, f_full_name, f_en_code, f_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_category, f_url_address, f_page_address, f_icon, f_link_target, f_property_json, f_module_id, f_tenant_id) VALUES ('643238393594003', '643238393594001', 2, N'应用审核', 'appCenter.appExamine', '309228585019769285', '', 1, 2, '2025-02-08T12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'appCenter/appExamine', 'appCenter/appExamine', 'icon-ym icon-ym-route-appExamine', '_self', '{"moduleId":"","iconBackgroundColor":"","isTree":0}', NULL, '0');
INSERT INTO base_module (f_id, f_parent_id, f_type, f_full_name, f_en_code, f_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_category, f_url_address, f_page_address, f_icon, f_link_target, f_property_json, f_module_id, f_tenant_id) VALUES ('643238393594004', '643238393594001', 2, N'应用管理', 'appCenter.appManage', '309228585019769285', '', 1, 3, '2025-02-08T12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'appCenter/appManage', 'appCenter/appManage', 'icon-ym icon-ym-route-appManage', '_self', '{"moduleId":"","iconBackgroundColor":"","isTree":0}', NULL, '0');
INSERT INTO base_module (f_id, f_parent_id, f_type, f_full_name, f_en_code, f_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_category, f_url_address, f_page_address, f_icon, f_link_target, f_property_json, f_module_id, f_tenant_id) VALUES ('643238393594005', '643238393594001', 2, N'应用资源', 'appCenter.appResource', '309228585019769285', '', 1, 4, '2025-02-08T12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'appCenter/appResource', 'appCenter/appResource', 'icon-ym icon-ym-route-appResource', '_self', '{"moduleId":"","iconBackgroundColor":"","isTree":0}', NULL, '0');
INSERT INTO base_module (f_id, f_parent_id, f_type, f_full_name, f_en_code, f_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_category, f_url_address, f_page_address, f_icon, f_link_target, f_property_json, f_module_id, f_tenant_id) VALUES ('643238393594006', '643238393594001', 2, N'资源审核', 'appCenter.resExamine', '309228585019769285', '', 1, 5, '2025-02-08T12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'appCenter/resExamine', 'appCenter/resExamine', 'icon-ym icon-ym-route-resource', '_self', '{"moduleId":"","iconBackgroundColor":"","isTree":0}', NULL, '0');
INSERT INTO base_module (f_id, f_parent_id, f_type, f_full_name, f_en_code, f_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_category, f_url_address, f_page_address, f_icon, f_link_target, f_property_json, f_module_id, f_tenant_id) VALUES ('643238393594007', '643238393594001', 2, N'授权数据', 'appCenter.authData', '309228585019769285', '', 1, 6, '2025-02-08T12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'appCenter/authData', 'appCenter/authData', 'icon-ym icon-ym-route-appAuth', '_self', '{"moduleId":"","iconBackgroundColor":"","isTree":0}', NULL, '0');
INSERT INTO base_module (f_id, f_parent_id, f_type, f_full_name, f_en_code, f_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_category, f_url_address, f_page_address, f_icon, f_link_target, f_property_json, f_module_id, f_tenant_id) VALUES ('643238393594008', '-1', 1, N'身份管理', 'identity', '309228585019769285', '', 1, 2, '2025-02-08T12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', NULL, NULL, 'icon-ym icon-ym-id-manager', '_self', '{"moduleId":"","iconBackgroundColor":"","isTree":0}', NULL, '0');
INSERT INTO base_module (f_id, f_parent_id, f_type, f_full_name, f_en_code, f_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_category, f_url_address, f_page_address, f_icon, f_link_target, f_property_json, f_module_id, f_tenant_id) VALUES ('643238393594009', '643238393594008', 2, N'用户同步', 'identity.userSync', '309228585019769285', '', 1, 1, '2025-02-08T12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'identity/userSync', 'identity/userSync', 'icon-ym icon-ym-userSync', '_self', '{"moduleId":"","iconBackgroundColor":"","isTree":0}', NULL, '0');
INSERT INTO base_module (f_id, f_parent_id, f_type, f_full_name, f_en_code, f_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_category, f_url_address, f_page_address, f_icon, f_link_target, f_property_json, f_module_id, f_tenant_id) VALUES ('643238393594010', '643238393594008', 2, N'身份关联', 'identity.idRelation', '309228585019769285', '', 1, 2, '2025-02-08T12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'identity/idRelation', 'identity/idRelation', 'icon-ym icon-ym-generator-link', '_self', '{"moduleId":"","iconBackgroundColor":"","isTree":0}', NULL, '0');
INSERT INTO base_module (f_id, f_parent_id, f_type, f_full_name, f_en_code, f_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_category, f_url_address, f_page_address, f_icon, f_link_target, f_property_json, f_module_id, f_tenant_id) VALUES ('643238393594011', '-1', 1, N'配置管理', 'integrationCenter', '309228585019769285', '', 1, 3, '2025-02-08T12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', NULL, NULL, 'icon-ym icon-ym-route-integrationCenter', '_self', '{"moduleId":"","iconBackgroundColor":"","isTree":0}', NULL, '0');
INSERT INTO base_module (f_id, f_parent_id, f_type, f_full_name, f_en_code, f_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_category, f_url_address, f_page_address, f_icon, f_link_target, f_property_json, f_module_id, f_tenant_id) VALUES ('643238393594012', '643238393594011', 2, N'短信服务', 'integrationCenter.sms', '309228585019769285', '', 1, 1, '2025-02-08T12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'integrationCenter/sms', 'integrationCenter/sms', 'icon-ym icon-ym-route-sms', '_self', '{"moduleId":"","iconBackgroundColor":"","isTree":0}', NULL, '0');
INSERT INTO base_module (f_id, f_parent_id, f_type, f_full_name, f_en_code, f_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_category, f_url_address, f_page_address, f_icon, f_link_target, f_property_json, f_module_id, f_tenant_id) VALUES ('643238393594013', '643238393594011', 2, N'邮件服务', 'integrationCenter.email', '309228585019769285', '', 1, 2, '2025-02-08T12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'integrationCenter/email', 'integrationCenter/email', 'icon-ym icon-ym-route-email', '_self', '{"moduleId":"","iconBackgroundColor":"","isTree":0}', NULL, '0');
INSERT INTO base_module (f_id, f_parent_id, f_type, f_full_name, f_en_code, f_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_category, f_url_address, f_page_address, f_icon, f_link_target, f_property_json, f_module_id, f_tenant_id) VALUES ('643238393594014', '643238393594011', 2, N'社交服务', 'integrationCenter.social', '309228585019769285', '', 1, 3, '2025-02-08T12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'integrationCenter/social', 'integrationCenter/social', 'icon-ym icon-ym-thumb-mode', '_self', '{"moduleId":"","iconBackgroundColor":"","isTree":0}', NULL, '0');

INSERT INTO base_msg_account (f_id, f_category, f_full_name, f_en_code, f_channel, f_sms_signature, f_app_id, f_app_secret, f_end_point, f_sdk_app_id, f_app_key, f_zone_name, f_zone_param, f_sort_code, f_description, f_enabled_mark, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id, f_smtp_server, f_smtp_port, f_smtp_user, f_smtp_password, f_ssl_link, f_addressor_name, f_enterprise_id, f_agent_id, f_webhook_type, f_webhook_address, f_approve_type, f_bearer, f_user_name, f_password) VALUES ('742738850631203526', '3', N'默认短信配置', 'sadsa', 1, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 0, NULL, 1, '2025-09-30T15:59:03', '349057407209541', '2025-12-25T18:29:05', '349057407209541', NULL, NULL, NULL, '0', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_msg_account (f_id, f_category, f_full_name, f_en_code, f_channel, f_sms_signature, f_app_id, f_app_secret, f_end_point, f_sdk_app_id, f_app_key, f_zone_name, f_zone_param, f_sort_code, f_description, f_enabled_mark, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id, f_smtp_server, f_smtp_port, f_smtp_user, f_smtp_password, f_ssl_link, f_addressor_name, f_enterprise_id, f_agent_id, f_webhook_type, f_webhook_address, f_approve_type, f_bearer, f_user_name, f_password) VALUES ('773928009202664389', '2', N'默认邮箱配置', 'emailConfigCode', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 0, NULL, 1, '2025-12-25T17:33:38', '349057407209541', '2026-01-07T10:44:29', '349057407209541', NULL, NULL, NULL, '0', 'smtp.qq.com', 587, NULL, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);





INSERT INTO base_msg_template (f_id, f_full_name, f_en_code, f_message_type, f_title, f_content, f_template_code, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_template_type, f_tenant_id) VALUES ('392696570841159173', N'密码过期提醒', 'XTXXTX001', '1', N'当前密码即将过期，请尽快修改', N'当前密码即将过期，请尽快修改', '', '', 1, 0, '2023-02-07T17:36:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, '1', '0');
INSERT INTO base_msg_template (f_id, f_full_name, f_en_code, f_message_type, f_title, f_content, f_template_code, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_template_type, f_tenant_id) VALUES ('742741634634037957', N'手机获取验证码', 'dsasd', '3', N'KINGCMAIOA信息技术', N'您正在短信登录，验证码${code}，切勿将验证码泄露于他人，本条验证码有效期10分钟。', 'SMS_487240239', '', 1, 0, '2025-09-30T16:10:07', '349057407209541', '2025-12-25T10:38:20', '349057407209541', NULL, NULL, NULL, '0', '0');
INSERT INTO base_msg_template (f_id, f_full_name, f_en_code, f_message_type, f_title, f_content, f_template_code, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_template_type, f_tenant_id) VALUES ('773899623986103109', N'邮箱获取验证码', 'emailTemplateCode', '2', N'统一认证服务系统获取验证码', N'<p>【KINGCMAIOA信息技术】您正在通过邮箱获取验证码，验证码<span style="color: #3598db;">{@code}</span>，切勿将验证码泄露于他人，本条验证码有效期1分钟。</p>', '', N'通过邮箱获取验证码，用来登录系统、者重置密码，或执行其他需要邮箱验证码的操作。', 1, 0, '2025-12-25T15:40:51', '349057407209541', '2026-01-07T11:14:44', '349057407209541', NULL, NULL, NULL, '0', '0');

INSERT INTO base_msg_template_param (f_id, f_template_id, f_field, f_field_name, f_enabled_mark, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_sort_code, f_tenant_id) VALUES ('773823493153226757', '742741634634037957', '@appName', N'应用名称', 1, '2025-12-25T10:38:20', '349057407209541', NULL, NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_msg_template_param (f_id, f_template_id, f_field, f_field_name, f_enabled_mark, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_sort_code, f_tenant_id) VALUES ('773823493153226758', '742741634634037957', '@appAccount', N'账号', 1, '2025-12-25T10:38:20', '349057407209541', NULL, NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_msg_template_param (f_id, f_template_id, f_field, f_field_name, f_enabled_mark, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_sort_code, f_tenant_id) VALUES ('773823493153226759', '742741634634037957', '@appPwd', N'密码', 1, '2025-12-25T10:38:20', '349057407209541', NULL, NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_msg_template_param (f_id, f_template_id, f_field, f_field_name, f_enabled_mark, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_sort_code, f_tenant_id) VALUES ('773823493153226760', '742741634634037957', '@appReason', N'审批意见', 1, '2025-12-25T10:38:20', '349057407209541', NULL, NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_msg_template_param (f_id, f_template_id, f_field, f_field_name, f_enabled_mark, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_sort_code, f_tenant_id) VALUES ('773823493153226761', '742741634634037957', '@appLocation', N'登录地址', 1, '2025-12-25T10:38:20', '349057407209541', NULL, NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_msg_template_param (f_id, f_template_id, f_field, f_field_name, f_enabled_mark, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_sort_code, f_tenant_id) VALUES ('778543696374142085', '773899623986103109', '@appName', N'应用名称', 1, '2026-01-07T11:14:44', '349057407209541', NULL, NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_msg_template_param (f_id, f_template_id, f_field, f_field_name, f_enabled_mark, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_sort_code, f_tenant_id) VALUES ('778543696374142086', '773899623986103109', '@appAccount', N'账号', 1, '2026-01-07T11:14:44', '349057407209541', NULL, NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_msg_template_param (f_id, f_template_id, f_field, f_field_name, f_enabled_mark, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_sort_code, f_tenant_id) VALUES ('778543696374142087', '773899623986103109', '@appPwd', N'密码', 1, '2026-01-07T11:14:44', '349057407209541', NULL, NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_msg_template_param (f_id, f_template_id, f_field, f_field_name, f_enabled_mark, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_sort_code, f_tenant_id) VALUES ('778543696374142088', '773899623986103109', '@appReason', N'审批意见', 1, '2026-01-07T11:14:44', '349057407209541', NULL, NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_msg_template_param (f_id, f_template_id, f_field, f_field_name, f_enabled_mark, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_sort_code, f_tenant_id) VALUES ('778543696374142089', '773899623986103109', '@appLocation', N'登录地址', 1, '2026-01-07T11:14:44', '349057407209541', NULL, NULL, NULL, NULL, NULL, NULL, '0');

INSERT INTO base_role (f_id, f_full_name, f_en_code, f_type, f_property_json, f_global_mark, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('666911261245571844', N'管理员', 'manager', 'user', NULL, 1, N'认证管理系统的管理员', 1, 0, '2025-03-05T10:07:07', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_role (f_id, f_full_name, f_en_code, f_type, f_property_json, f_global_mark, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('666911261245571845', N'开发者', 'developer', 'user', NULL, 1, N'开放平台的用户', 1, 0, '2025-03-05T10:07:05', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_role (f_id, f_full_name, f_en_code, f_type, f_property_json, f_global_mark, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('666911261245571846', N'关联用户', 'user', 'user', NULL, 1, N'认证服务系统的用户', 1, 0, '2025-03-05T10:07:06', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');

INSERT INTO base_socials_config (f_id, f_provider, f_name, f_since, f_icon, f_logo, f_client_id, f_client_secret, f_agent_id, f_create_fields, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id, f_description, f_enabled_mark) VALUES ('765226291040355901', 'wechat_open', N'微信', 'v1.1.0', 'icon-ym icon-ym-logo-wechat', '/cdn/socials/wechat_open.png', '', '', '', '["account","username"]', 1, '2025-12-01T17:16:07', '349057407209541', '2026-01-19T17:21:00', '349057407209541', NULL, NULL, NULL, '0', N'绑定微信后，用户可通过微信扫码登录统一认证系统。', 0);
INSERT INTO base_socials_config (f_id, f_provider, f_name, f_since, f_icon, f_logo, f_client_id, f_client_secret, f_agent_id, f_create_fields, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id, f_description, f_enabled_mark) VALUES ('765226291040355902', 'qq', 'QQ', 'v1.1.0', 'icon-ym icon-ym-logo-qq', '/cdn/socials/qq.png', '', '', '', '["phone","email","account","username"]', 2, '2025-12-01T17:16:07', '349057407209541', '2025-12-16T14:44:50', '349057407209541', NULL, NULL, NULL, '0', N'绑定QQ后，用户可通过QQ扫码登录统一认证系统。', 0);
INSERT INTO base_socials_config (f_id, f_provider, f_name, f_since, f_icon, f_logo, f_client_id, f_client_secret, f_agent_id, f_create_fields, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id, f_description, f_enabled_mark) VALUES ('765226291040355903', 'wechat_enterprise', N'企业微信', 'v1.10.0', 'icon-ym icon-ym-logo-wxWork', '/cdn/socials/wxWork.png', '', '', '', '["account","email","phone","username"]', 3, '2025-12-01T17:16:07', '349057407209541', '2026-01-14T15:48:28', '349057407209541', NULL, NULL, NULL, '0', N'绑定企业微信后，您可在网页端扫码登录， 在企业微信应用内和小程序免登录， 并能实时接收小程序通知，沟通和协作将更加便捷。', 0);
INSERT INTO base_socials_config (f_id, f_provider, f_name, f_since, f_icon, f_logo, f_client_id, f_client_secret, f_agent_id, f_create_fields, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id, f_description, f_enabled_mark) VALUES ('765226291040355904', 'dingtalk', N'钉钉', 'v1.1.0', 'icon-ym icon-ym-logo-dingding', '/cdn/socials/dingtalk.png', '', '', '', '["account","username","phone","email"]', 4, '2025-12-01T17:16:07', '349057407209541', '2026-01-16T16:50:35', '349057407209541', NULL, NULL, NULL, '0', N'绑定阿里钉钉后，您可在网页端扫码登录并能接收相关通知。', 0);
INSERT INTO base_socials_config (f_id, f_provider, f_name, f_since, f_icon, f_logo, f_client_id, f_client_secret, f_agent_id, f_create_fields, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id, f_description, f_enabled_mark) VALUES ('765226291040355905', 'feishu', N'飞书', '1.15.9', 'icon-ym icon-ym-logo-feishu', '/cdn/socials/feishu.png', '', '', '', '["username","account","phone","email"]', 5, '2025-12-01T17:16:07', '349057407209541', '2026-01-16T16:50:32', '349057407209541', NULL, NULL, NULL, '0', N'绑定飞书后，用户可扫码登录统一认证系统。', 0);
INSERT INTO base_socials_config (f_id, f_provider, f_name, f_since, f_icon, f_logo, f_client_id, f_client_secret, f_agent_id, f_create_fields, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id, f_description, f_enabled_mark) VALUES ('765226291040355906', 'github', 'Github', 'v1.1.0', 'icon-ym icon-ym-logo-github', '/cdn/socials/gitHub.png', '', '', '', '["account","username","email","phone"]', 6, '2025-12-01T17:16:07', '349057407209541', '2026-01-16T16:50:29', '349057407209541', NULL, NULL, NULL, '0', N'绑定GitHub后，用户可扫码登录统一认证系统。', 0);


INSERT INTO base_sso_app (f_id, f_full_name, f_icon, f_app_id, f_app_secret, f_identifier, f_redirect_uris, f_logout_redirect_uris, f_init_login_url, f_status, f_source_type, f_default_protocol, f_user_syn_url, f_user_auth_url, f_sort_code, f_description, f_enabled_mark, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('768085549729714693', N'智能oa工作台', '/api/file/Image/annexpic/6979a9f6224526b39a4ac67a.png', '768085549729714693', '8999753b453f430c8851b658c4ca507f', '', 'http://127.0.0.1:30000/api/oauth/Login/auth2,http://127.0.0.1:30000/api/oauth/Login/socials', 'http://127.0.0.1:30000/api/oauth/Logout/auth2', NULL, 1, 0, 'oidc', 'http://127.0.0.1:30000/api/permission/sso/userList', 'http://127.0.0.1:30000/api/permission/sso/authUser', NULL, N'低代码开发平台', 1, '2025-12-09T14:37:47', '349057407209541', '2026-01-16T15:33:40', '349057407209541', NULL, NULL, NULL, '0');
INSERT INTO base_sso_app (f_id, f_full_name, f_icon, f_app_id, f_app_secret, f_identifier, f_redirect_uris, f_logout_redirect_uris, f_init_login_url, f_status, f_source_type, f_default_protocol, f_user_syn_url, f_user_auth_url, f_sort_code, f_description, f_enabled_mark, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('784331189832911429', N'统一管理平台', '/api/file/Image/annexpic/6979a9ee224526b39a4ac679.png', '784331189832911429', '8b10d46a906d407dac663f4b1f8a1883', NULL, 'http://127.0.0.1:33000/api/oauth/Login/auth2?appKey=manage', 'http://127.0.0.1:33000/api/oauth/Logout/auth2?appKey=manage', NULL, 1, 0, 'oauth2', 'http://127.0.0.1:33000/api/permission/sso/userList', 'http://127.0.0.1:33000/api/permission/sso/authUser', NULL, N'统一管理平台', 1, '2026-01-23T10:32:10', '349057407209541', '2026-01-23T14:46:15', '349057407209541', NULL, NULL, NULL, '0');
INSERT INTO base_sso_app (f_id, f_full_name, f_icon, f_app_id, f_app_secret, f_identifier, f_redirect_uris, f_logout_redirect_uris, f_init_login_url, f_status, f_source_type, f_default_protocol, f_user_syn_url, f_user_auth_url, f_sort_code, f_description, f_enabled_mark, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('784331251619203653', N'统一开放平台', '/api/file/Image/annexpic/6979a9e3224526b39a4ac678.png', '784331251619203653', '9aa56bb5a8244f91967d6f655d226ff2', NULL, 'http://127.0.0.1:33000/api/oauth/Login/auth2?appKey=open', 'http://127.0.0.1:33000/api/oauth/Logout/auth2?appKey=open', 'http://127.0.0.1:33000/api/authz/784331251619203653', 1, 0, 'oauth2', 'http://127.0.0.1:33000/api/permission/sso/userList', 'http://127.0.0.1:33000/api/permission/sso/authUser', NULL, N'统一开放平台', 1, '2026-01-23T10:32:25', '349057407209541', '2026-01-23T14:45:57', '349057407209541', NULL, NULL, NULL, '0');


INSERT INTO base_sso_resource (f_id, f_en_code, f_description, f_res_level, f_auth_tip, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('785891809464163141', 'profile', N'获取账号昵称、头像等基础信息', 0, N'获取账号昵称、头像等基础信息', NULL, NULL, '2026-01-12T17:17:22', '349057407209541', NULL, NULL, NULL, '0');
INSERT INTO base_sso_resource (f_id, f_en_code, f_description, f_res_level, f_auth_tip, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('785891809464163142', 'userid', N'获取平台账号编码', 0, N'获取账号 id 数据', NULL, NULL, '2026-01-12T17:37:42', '349057407209541', NULL, NULL, NULL, '0');
INSERT INTO base_sso_resource (f_id, f_en_code, f_description, f_res_level, f_auth_tip, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('785891809464163143', 'phone', N'获取用户手机号码', 0, N'获取用户手机号码', NULL, NULL, '2026-01-12T17:18:05', '349057407209541', NULL, NULL, NULL, '0');
INSERT INTO base_sso_resource (f_id, f_en_code, f_description, f_res_level, f_auth_tip, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('785891809464163144', 'email', N'获取用户邮箱', 0, N'获取用户邮箱', NULL, NULL, '2026-01-27T15:47:21', '349057407209541', NULL, NULL, NULL, '0');
INSERT INTO base_sso_resource (f_id, f_en_code, f_description, f_res_level, f_auth_tip, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('785891809464163145', 'openid', N'用户openid', 0, '', '2025-12-15T14:04:56', '349057407209541', '2026-01-27T15:47:39', '349057407209541', NULL, NULL, NULL, '0');
INSERT INTO base_sso_resource (f_id, f_en_code, f_description, f_res_level, f_auth_tip, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('785891809464163146', 'unionid', N'获取平台用户唯一id', 0, '', '2026-01-09T17:58:15', '349057407209541', '2026-01-12T17:37:58', '349057407209541', NULL, NULL, NULL, '0');
INSERT INTO base_sso_resource (f_id, f_en_code, f_description, f_res_level, f_auth_tip, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('785891809464163147', 'read', N'读取用户信息权限', 0, N'读取用户信息权限', '2025-12-17T11:22:06', '349057407209541', '2026-01-12T17:39:05', '349057407209541', NULL, NULL, NULL, '0');

INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('785468452847485381', NULL, 'mandatoryModificationOfInitialPassword', '0', 'SysConfig', NULL, '2026-01-26T13:51:14', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('785468452847485382', NULL, 'lastLoginTimeSwitch', '1', 'SysConfig', NULL, '2026-01-26T13:51:14', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('785468452847485383', NULL, 'passwordLengthMinNumber', '6', 'SysConfig', NULL, '2026-01-26T13:51:14', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('785468452847485384', NULL, 'isLog', '1', 'SysConfig', NULL, '2026-01-26T13:51:14', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('785468452847485385', NULL, 'pageSize', '30', 'SysConfig', NULL, '2026-01-26T13:51:14', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('785468452847485386', NULL, 'containsNumbers', '1', 'SysConfig', NULL, '2026-01-26T13:51:14', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('785468452847485387', NULL, 'orgLevel', '9', 'SysConfig', NULL, '2026-01-26T13:51:14', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('785468452847485388', NULL, 'lockType', '1', 'SysConfig', NULL, '2026-01-26T13:51:14', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('785468452847485389', NULL, 'passwordStrengthLimit', '1', 'SysConfig', NULL, '2026-01-26T13:51:14', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('785468452847485390', NULL, 'delegateScope', '1', 'SysConfig', NULL, '2026-01-26T13:51:14', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('785468452847485391', NULL, 'duration', '60', 'SysConfig', NULL, '2026-01-26T13:51:15', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('785468452847485392', NULL, 'orgNotCheck', '1', 'SysConfig', NULL, '2026-01-26T13:51:15', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('785468452847485393', NULL, 'sysPositionName', N'默认岗位', 'SysConfig', NULL, '2026-01-26T13:51:15', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('785468452847485394', NULL, 'passwordLogin', '1', 'SysConfig', NULL, '2026-01-26T13:51:15', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('785468452847485395', NULL, 'updateCycle', '1', 'SysConfig', NULL, '2026-01-26T13:51:15', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('785468452847485396', NULL, 'lockTime', '1', 'SysConfig', NULL, '2026-01-26T13:51:15', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('785468452847485397', NULL, 'passwordIsUpdatedRegularly', '0', 'SysConfig', NULL, '2026-01-26T13:51:15', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('785468452847485398', NULL, 'passwordLengthMin', '1', 'SysConfig', NULL, '2026-01-26T13:51:15', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('785468452847485399', NULL, 'disableOldPassword', '1', 'SysConfig', NULL, '2026-01-26T13:51:15', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('785468452847485400', NULL, 'smsLogin', '1', 'SysConfig', NULL, '2026-01-26T13:51:15', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('785468452847485401', NULL, 'isForgotPassword', '1', 'SysConfig', NULL, '2026-01-26T13:51:15', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('785468452847485402', NULL, 'includeUppercaseLetters', '1', 'SysConfig', NULL, '2026-01-26T13:51:15', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('785468452847485403', NULL, 'positionLevel', '9', 'SysConfig', NULL, '2026-01-26T13:51:15', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('785468452847485404', NULL, 'flowTodo', '0', 'SysConfig', NULL, '2026-01-26T13:51:15', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('785468452847485405', NULL, 'newUserDefaultPassword', '0000', 'SysConfig', NULL, '2026-01-26T13:51:15', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('785468452847485406', NULL, 'proxyScope', '1', 'SysConfig', NULL, '2026-01-26T13:51:15', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('785468452847485407', NULL, 'emailLogin', '1', 'SysConfig', NULL, '2026-01-26T13:51:15', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('785468452847485408', NULL, 'updateInAdvance', '1', 'SysConfig', NULL, '2026-01-26T13:51:15', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('785468452847485409', NULL, 'enableVerificationCode', '0', 'SysConfig', NULL, '2026-01-26T13:51:15', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('785468452847485410', NULL, 'tokenTimeout', '900', 'SysConfig', NULL, '2026-01-26T13:51:15', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('785468452847485411', NULL, 'whiteListIp', '192.168.0.1,192.168.0.2,192.168.0.3,192.168.0.4,192.168.0.5,192.168.0.6,192.168.20.116,192.168.20.128,192.168.20.119', 'SysConfig', NULL, '2026-01-26T13:51:15', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('785468452847485412', NULL, 'whitelistSwitch', '0', 'SysConfig', NULL, '2026-01-26T13:51:15', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('785468452847485413', NULL, 'passwordErrorsNumber', '5', 'SysConfig', NULL, '2026-01-26T13:51:15', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('785468452847485414', NULL, 'verificationCodeNumber', '3', 'SysConfig', NULL, '2026-01-26T13:51:15', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('785468452847485415', NULL, 'addSignLevel', '1', 'SysConfig', NULL, '2026-01-26T13:51:15', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('785468452847485416', NULL, 'lastLoginTime', '1', 'SysConfig', NULL, '2026-01-26T13:51:15', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('785468452847485417', NULL, 'defaultView', 'dayGridMonth', 'SysConfig', NULL, '2026-01-26T13:51:15', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('785468452847485418', NULL, 'includeLowercaseLetters', '1', 'SysConfig', NULL, '2026-01-26T13:51:15', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('785468452847485419', NULL, 'firstDay', '0', 'SysConfig', NULL, '2026-01-26T13:51:15', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('785468452847485420', NULL, 'disableTheNumberOfOldPasswords', '3', 'SysConfig', NULL, '2026-01-26T13:51:15', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('785468452847485421', NULL, 'containsCharacters', '1', 'SysConfig', NULL, '2026-01-26T13:51:15', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('785468452847485422', NULL, 'singleLogin', '2', 'SysConfig', NULL, '2026-01-26T13:51:15', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('785468452847485423', NULL, 'showLunarCalendar', 'false', 'SysConfig', NULL, '2026-01-26T13:51:15', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('785468452847485424', NULL, 'delegateAck', '0', 'SysConfig', NULL, '2026-01-26T13:51:15', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('785468452847485425', NULL, 'standingSwitch', '0', 'SysConfig', NULL, '2026-01-26T13:51:15', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('785468452847485426', NULL, 'sysTheme', '1', 'SysConfig', NULL, '2026-01-26T13:51:15', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('785468452847485427', NULL, 'flowSign', '0', 'SysConfig', NULL, '2026-01-26T13:51:15', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('785468452847485428', NULL, 'proxyAck', '0', 'SysConfig', NULL, '2026-01-26T13:51:15', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');


INSERT INTO base_user (f_id, f_full_name, f_account, f_mobile, f_email, f_head_icon, f_enabled_mark, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id, f_is_administrator, f_sort_code, f_password, f_secretkey, f_first_log_time, f_first_log_ip, f_prev_log_time, f_prev_log_ip, f_last_log_time, f_last_log_ip, f_log_success_count, f_log_error_count, f_change_password_date, f_lock_mark, f_unlock_time, f_preference_json, f_description) VALUES ('349057407209541', N'管理员', 'admin', '15650002365', '5555556@163.com', '207.jpg', 1, NULL, NULL, '2026-01-27T15:30:28', '349057407209541', NULL, NULL, NULL, '0', 1, NULL, '045cbd671a8d67d2110a0b6098025551', '26916bdf390242c9b0ac7ec1442a329e', '2025-08-20T14:59:16', '127.0.0.1', '2026-01-27T17:44:19', '127.0.0.1', '2026-01-27T17:44:19', '127.0.0.1', 1512, 0, '2025-09-30T14:21:51', NULL, NULL, '{"app":{"colorGrayMode":false,"colorWeakMode":false},"theme":{"bgType":"","builtinType":"default","colorPrimary":"hsl(209 100% 55%)","mode":"light","semiDarkHeader":false,"semiDarkSidebar":false},"transition":{"enable":true,"loading":true,"name":"fade-slide","progress":true},"tabbar":{"draggable":true,"enable":true,"keepAlive":false,"maxCount":0,"middleClickToClose":false,"showIcon":true,"styleType":"chrome","wheelable":true},"widget":{"fullscreen":true,"globalSearch":true,"languageToggle":true,"lockScreen":true,"notification":true,"refresh":true,"sidebarToggle":true}}', NULL);


