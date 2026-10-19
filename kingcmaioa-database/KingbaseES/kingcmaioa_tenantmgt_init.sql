CREATE TABLE base_authorize (
  f_id VARCHAR(50) NOT NULL, 
  f_item_type VARCHAR(50), 
  f_item_id VARCHAR(50), 
  f_object_type VARCHAR(50), 
  f_object_id VARCHAR(50), 
  f_sort_code BIGINT, 
  f_creator_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_creator_user_id VARCHAR(50), 
  f_last_modify_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_last_modify_user_id VARCHAR(50), 
  f_delete_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_delete_user_id VARCHAR(50), 
  f_delete_mark INTEGER,
   PRIMARY KEY (f_id)
);
COMMENT ON TABLE base_authorize IS '操作权限';
COMMENT ON COLUMN base_authorize.f_id IS '自然主键';
COMMENT ON COLUMN base_authorize.f_item_type IS '项目类型';
COMMENT ON COLUMN base_authorize.f_item_id IS '项目主键';
COMMENT ON COLUMN base_authorize.f_object_type IS '对象类型';
COMMENT ON COLUMN base_authorize.f_object_id IS '对象主键';
COMMENT ON COLUMN base_authorize.f_sort_code IS '排序';
COMMENT ON COLUMN base_authorize.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_authorize.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_authorize.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_authorize.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_authorize.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_authorize.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_authorize.f_delete_mark IS '删除标志';

CREATE TABLE base_db_link (
  f_id VARCHAR(50) NOT NULL, 
  f_full_name VARCHAR(200), 
  f_db_type VARCHAR(50), 
  f_host VARCHAR(50), 
  f_port INTEGER, 
  f_user_name VARCHAR(50), 
  f_password VARCHAR(100), 
  f_service_name VARCHAR(50), 
  f_description VARCHAR(500), 
  f_db_schema VARCHAR(50), 
  f_table_space VARCHAR(50), 
  f_oracle_param VARCHAR(500), 
  f_oracle_extend INTEGER, 
  f_sort_code BIGINT, 
  f_creator_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_creator_user_id VARCHAR(50), 
  f_last_modify_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_last_modify_user_id VARCHAR(50), 
  f_delete_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_delete_user_id VARCHAR(50), 
  f_delete_mark INTEGER, 
  f_tenant_id VARCHAR(255),
   PRIMARY KEY (f_id)
);
COMMENT ON TABLE base_db_link IS '数据连接';
COMMENT ON COLUMN base_db_link.f_id IS '自然主键';
COMMENT ON COLUMN base_db_link.f_full_name IS '连接名称';
COMMENT ON COLUMN base_db_link.f_db_type IS '连接驱动';
COMMENT ON COLUMN base_db_link.f_host IS '主机地址';
COMMENT ON COLUMN base_db_link.f_port IS '端口';
COMMENT ON COLUMN base_db_link.f_user_name IS '用户';
COMMENT ON COLUMN base_db_link.f_password IS '密码';
COMMENT ON COLUMN base_db_link.f_service_name IS '服务名称';
COMMENT ON COLUMN base_db_link.f_description IS '描述或说明';
COMMENT ON COLUMN base_db_link.f_db_schema IS '模式';
COMMENT ON COLUMN base_db_link.f_table_space IS '表空间';
COMMENT ON COLUMN base_db_link.f_oracle_param IS 'oracle连接参数';
COMMENT ON COLUMN base_db_link.f_oracle_extend IS 'Oracle扩展开关 1:开启 0:关闭';
COMMENT ON COLUMN base_db_link.f_sort_code IS '排序';
COMMENT ON COLUMN base_db_link.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_db_link.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_db_link.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_db_link.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_db_link.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_db_link.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_db_link.f_delete_mark IS '删除标志';

CREATE TABLE base_message (
  f_id VARCHAR(50) NOT NULL, 
  f_type INTEGER, 
  f_title VARCHAR(200), 
  f_flow_type INTEGER, 
  f_user_id VARCHAR(50), 
  f_is_read INTEGER, 
  f_read_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_read_count INTEGER, 
  f_sort_code BIGINT, 
  f_creator_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_creator_user_id VARCHAR(50), 
  f_last_modify_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_last_modify_user_id VARCHAR(50), 
  f_delete_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_delete_user_id VARCHAR(50), 
  f_delete_mark INTEGER, 
  f_body_text TEXT,
   PRIMARY KEY (f_id)
);
COMMENT ON TABLE base_message IS '消息实例';
COMMENT ON COLUMN base_message.f_id IS '自然主键';
COMMENT ON COLUMN base_message.f_type IS '类型(1-公告 2-流程 3-系统 4-日程)';
COMMENT ON COLUMN base_message.f_title IS '标题';
COMMENT ON COLUMN base_message.f_flow_type IS '流程类型(1:审批 2:委托)';
COMMENT ON COLUMN base_message.f_user_id IS '用户id';
COMMENT ON COLUMN base_message.f_is_read IS '是否阅读';
COMMENT ON COLUMN base_message.f_read_time IS '阅读时间';
COMMENT ON COLUMN base_message.f_read_count IS '阅读次数';
COMMENT ON COLUMN base_message.f_sort_code IS '排序';
COMMENT ON COLUMN base_message.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_message.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_message.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_message.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_message.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_message.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_message.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_message.f_body_text IS '内容';

CREATE TABLE base_module (
  f_id VARCHAR(50) NOT NULL, 
  f_parent_id VARCHAR(50), 
  f_type INTEGER, 
  f_full_name VARCHAR(200), 
  f_en_code VARCHAR(200), 
  f_system_id VARCHAR(50), 
  f_description VARCHAR(500), 
  f_enabled_mark INTEGER, 
  f_sort_code BIGINT, 
  f_creator_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_creator_user_id VARCHAR(50), 
  f_last_modify_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_last_modify_user_id VARCHAR(50), 
  f_delete_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_delete_user_id VARCHAR(50), 
  f_delete_mark INTEGER, 
  f_category VARCHAR(50), 
  f_url_address VARCHAR(500), 
  f_page_address VARCHAR(500), 
  f_icon VARCHAR(500), 
  f_link_target VARCHAR(50), 
  f_property_json TEXT, 
  f_module_id VARCHAR(50),
   PRIMARY KEY (f_id)
);
COMMENT ON TABLE base_module IS '应用菜单';
COMMENT ON COLUMN base_module.f_id IS '自然主键';
COMMENT ON COLUMN base_module.f_parent_id IS '上级id';
COMMENT ON COLUMN base_module.f_type IS '类型(1-目录 2-正文)';
COMMENT ON COLUMN base_module.f_full_name IS '名称';
COMMENT ON COLUMN base_module.f_en_code IS '编码（Key）';
COMMENT ON COLUMN base_module.f_system_id IS '应用id';
COMMENT ON COLUMN base_module.f_description IS '描述或说明';
COMMENT ON COLUMN base_module.f_enabled_mark IS '有效标志(0-禁用，1-启用)';
COMMENT ON COLUMN base_module.f_sort_code IS '排序';
COMMENT ON COLUMN base_module.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_module.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_module.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_module.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_module.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_module.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_module.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_module.f_category IS '平台分类（WEB，APP）';
COMMENT ON COLUMN base_module.f_url_address IS '功能地址';
COMMENT ON COLUMN base_module.f_page_address IS '页面地址';
COMMENT ON COLUMN base_module.f_icon IS '菜单图标';
COMMENT ON COLUMN base_module.f_link_target IS '链接目标';
COMMENT ON COLUMN base_module.f_property_json IS '扩展属性';
COMMENT ON COLUMN base_module.f_module_id IS '关联功能id';

CREATE TABLE base_msg_account (
  f_id VARCHAR(50) NOT NULL, 
  f_category VARCHAR(50), 
  f_full_name VARCHAR(200), 
  f_en_code VARCHAR(200), 
  f_channel INTEGER, 
  f_sms_signature VARCHAR(50), 
  f_app_id VARCHAR(50), 
  f_app_secret VARCHAR(500), 
  f_end_point VARCHAR(50), 
  f_sdk_app_id VARCHAR(50), 
  f_app_key VARCHAR(50), 
  f_zone_name VARCHAR(50), 
  f_zone_param VARCHAR(50), 
  f_sort_code BIGINT, 
  f_description VARCHAR(500), 
  f_enabled_mark INTEGER, 
  f_creator_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_creator_user_id VARCHAR(50), 
  f_last_modify_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_last_modify_user_id VARCHAR(50), 
  f_delete_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_delete_user_id VARCHAR(50), 
  f_delete_mark INTEGER,
   PRIMARY KEY (f_id)
);
COMMENT ON TABLE base_msg_account IS '账号配置表';
COMMENT ON COLUMN base_msg_account.f_id IS '主键id';
COMMENT ON COLUMN base_msg_account.f_category IS '分类';
COMMENT ON COLUMN base_msg_account.f_full_name IS '名称';
COMMENT ON COLUMN base_msg_account.f_en_code IS '编码';
COMMENT ON COLUMN base_msg_account.f_channel IS '渠道';
COMMENT ON COLUMN base_msg_account.f_sms_signature IS '短信签名';
COMMENT ON COLUMN base_msg_account.f_app_id IS '应用ID';
COMMENT ON COLUMN base_msg_account.f_app_secret IS '应用Secret';
COMMENT ON COLUMN base_msg_account.f_end_point IS 'EndPoint（阿里云）';
COMMENT ON COLUMN base_msg_account.f_sdk_app_id IS 'SDK AppID（腾讯云）';
COMMENT ON COLUMN base_msg_account.f_app_key IS 'AppKey（腾讯云）';
COMMENT ON COLUMN base_msg_account.f_zone_name IS '地域域名（腾讯云）';
COMMENT ON COLUMN base_msg_account.f_zone_param IS '地域参数（腾讯云）';
COMMENT ON COLUMN base_msg_account.f_sort_code IS '排序';
COMMENT ON COLUMN base_msg_account.f_description IS '描述或说明';
COMMENT ON COLUMN base_msg_account.f_enabled_mark IS '有效标志(0-禁用，1-启用)';
COMMENT ON COLUMN base_msg_account.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_msg_account.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_msg_account.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_msg_account.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_msg_account.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_msg_account.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_msg_account.f_delete_mark IS '删除标志';

CREATE TABLE base_msg_send (
  f_id VARCHAR(50) NOT NULL, 
  f_full_name VARCHAR(200), 
  f_en_code VARCHAR(200), 
  f_description VARCHAR(500), 
  f_enabled_mark INTEGER, 
  f_sort_code BIGINT, 
  f_creator_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_creator_user_id VARCHAR(50), 
  f_last_modify_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_last_modify_user_id VARCHAR(50), 
  f_delete_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_delete_user_id VARCHAR(50), 
  f_delete_mark INTEGER, 
  f_template_type VARCHAR(50),
   PRIMARY KEY (f_id)
);
COMMENT ON TABLE base_msg_send IS '消息发送配置表';
COMMENT ON COLUMN base_msg_send.f_id IS '主键id';
COMMENT ON COLUMN base_msg_send.f_full_name IS '名称';
COMMENT ON COLUMN base_msg_send.f_en_code IS '编码';
COMMENT ON COLUMN base_msg_send.f_description IS '描述或说明';
COMMENT ON COLUMN base_msg_send.f_enabled_mark IS '有效标志(0-禁用，1-启用)';
COMMENT ON COLUMN base_msg_send.f_sort_code IS '排序';
COMMENT ON COLUMN base_msg_send.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_msg_send.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_msg_send.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_msg_send.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_msg_send.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_msg_send.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_msg_send.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_msg_send.f_template_type IS '模板类型';

CREATE TABLE base_msg_send_template (
  f_id VARCHAR(50) NOT NULL, 
  f_send_config_id VARCHAR(50), 
  f_message_type VARCHAR(50), 
  f_template_id VARCHAR(50), 
  f_account_config_id VARCHAR(50), 
  f_description VARCHAR(500), 
  f_enabled_mark INTEGER, 
  f_sort_code BIGINT, 
  f_creator_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_creator_user_id VARCHAR(50), 
  f_last_modify_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_last_modify_user_id VARCHAR(50), 
  f_delete_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_delete_user_id VARCHAR(50), 
  f_delete_mark INTEGER,
   PRIMARY KEY (f_id)
);
COMMENT ON TABLE base_msg_send_template IS '发送配置模板表';
COMMENT ON COLUMN base_msg_send_template.f_id IS '主键id';
COMMENT ON COLUMN base_msg_send_template.f_send_config_id IS '消息发送配置id';
COMMENT ON COLUMN base_msg_send_template.f_message_type IS '消息类型';
COMMENT ON COLUMN base_msg_send_template.f_template_id IS '消息模板id';
COMMENT ON COLUMN base_msg_send_template.f_account_config_id IS '账号配置id';
COMMENT ON COLUMN base_msg_send_template.f_description IS '描述或说明';
COMMENT ON COLUMN base_msg_send_template.f_enabled_mark IS '有效标志(0-禁用，1-启用)';
COMMENT ON COLUMN base_msg_send_template.f_sort_code IS '排序';
COMMENT ON COLUMN base_msg_send_template.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_msg_send_template.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_msg_send_template.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_msg_send_template.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_msg_send_template.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_msg_send_template.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_msg_send_template.f_delete_mark IS '删除标志';

CREATE TABLE base_msg_sms_field (
  f_id VARCHAR(50) NOT NULL, 
  f_template_id VARCHAR(50), 
  f_field_id VARCHAR(50), 
  f_sms_field VARCHAR(50), 
  f_field VARCHAR(50), 
  f_is_title INTEGER, 
  f_enabled_mark INTEGER, 
  f_creator_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_creator_user_id VARCHAR(50), 
  f_last_modify_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_last_modify_user_id VARCHAR(50), 
  f_delete_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_delete_user_id VARCHAR(50), 
  f_delete_mark INTEGER, 
  f_sort_code BIGINT, 
  f_tenant_id VARCHAR(255),
   PRIMARY KEY (f_id)
);
COMMENT ON TABLE base_msg_sms_field IS '短信变量表';
COMMENT ON COLUMN base_msg_sms_field.f_id IS '主键id';
COMMENT ON COLUMN base_msg_sms_field.f_template_id IS '消息模板id';
COMMENT ON COLUMN base_msg_sms_field.f_field_id IS '参数id';
COMMENT ON COLUMN base_msg_sms_field.f_sms_field IS '短信变量';
COMMENT ON COLUMN base_msg_sms_field.f_field IS '参数';
COMMENT ON COLUMN base_msg_sms_field.f_is_title IS '是否标题';
COMMENT ON COLUMN base_msg_sms_field.f_enabled_mark IS '有效标志(0-禁用，1-启用)';
COMMENT ON COLUMN base_msg_sms_field.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_msg_sms_field.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_msg_sms_field.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_msg_sms_field.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_msg_sms_field.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_msg_sms_field.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_msg_sms_field.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_msg_sms_field.f_sort_code IS '排序';

CREATE TABLE base_msg_template (
  f_id VARCHAR(50) NOT NULL, 
  f_full_name VARCHAR(200), 
  f_en_code VARCHAR(200), 
  f_message_type VARCHAR(50), 
  f_title VARCHAR(200), 
  f_content TEXT, 
  f_template_code VARCHAR(50), 
  f_description VARCHAR(500), 
  f_enabled_mark INTEGER, 
  f_sort_code BIGINT, 
  f_creator_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_creator_user_id VARCHAR(50), 
  f_last_modify_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_last_modify_user_id VARCHAR(50), 
  f_delete_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_delete_user_id VARCHAR(50), 
  f_delete_mark INTEGER, 
  f_template_type VARCHAR(50),
   PRIMARY KEY (f_id)
);
COMMENT ON TABLE base_msg_template IS '消息模板表';
COMMENT ON COLUMN base_msg_template.f_id IS '主键id';
COMMENT ON COLUMN base_msg_template.f_full_name IS '名称';
COMMENT ON COLUMN base_msg_template.f_en_code IS '编码';
COMMENT ON COLUMN base_msg_template.f_message_type IS '消息类型';
COMMENT ON COLUMN base_msg_template.f_title IS '消息标题';
COMMENT ON COLUMN base_msg_template.f_content IS '消息内容';
COMMENT ON COLUMN base_msg_template.f_template_code IS '模板编号';
COMMENT ON COLUMN base_msg_template.f_description IS '描述或说明';
COMMENT ON COLUMN base_msg_template.f_enabled_mark IS '有效标志(0-禁用，1-启用)';
COMMENT ON COLUMN base_msg_template.f_sort_code IS '排序';
COMMENT ON COLUMN base_msg_template.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_msg_template.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_msg_template.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_msg_template.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_msg_template.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_msg_template.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_msg_template.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_msg_template.f_template_type IS '模板类型';

CREATE TABLE base_msg_template_param (
  f_id VARCHAR(50) NOT NULL, 
  f_template_id VARCHAR(50), 
  f_field VARCHAR(50), 
  f_field_name VARCHAR(50), 
  f_enabled_mark INTEGER, 
  f_creator_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_creator_user_id VARCHAR(50), 
  f_last_modify_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_last_modify_user_id VARCHAR(50), 
  f_delete_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_delete_user_id VARCHAR(50), 
  f_delete_mark INTEGER, 
  f_sort_code BIGINT, 
  f_tenant_id VARCHAR(50),
   PRIMARY KEY (f_id)
);
COMMENT ON TABLE base_msg_template_param IS '消息模板参数表';
COMMENT ON COLUMN base_msg_template_param.f_id IS '主键id';
COMMENT ON COLUMN base_msg_template_param.f_template_id IS '消息模板id';
COMMENT ON COLUMN base_msg_template_param.f_field IS '参数名称';
COMMENT ON COLUMN base_msg_template_param.f_field_name IS '参数说明';
COMMENT ON COLUMN base_msg_template_param.f_enabled_mark IS '有效标志(0-禁用，1-启用)';
COMMENT ON COLUMN base_msg_template_param.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_msg_template_param.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_msg_template_param.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_msg_template_param.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_msg_template_param.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_msg_template_param.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_msg_template_param.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_msg_template_param.f_sort_code IS '排序';

CREATE TABLE base_role (
  f_id VARCHAR(50) NOT NULL, 
  f_full_name VARCHAR(200), 
  f_en_code VARCHAR(200), 
  f_type VARCHAR(50), 
  f_property_json TEXT, 
  f_global_mark INTEGER, 
  f_description VARCHAR(500), 
  f_enabled_mark INTEGER, 
  f_sort_code BIGINT, 
  f_creator_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_creator_user_id VARCHAR(50), 
  f_last_modify_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_last_modify_user_id VARCHAR(50), 
  f_delete_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_delete_user_id VARCHAR(50), 
  f_delete_mark INTEGER,
   PRIMARY KEY (f_id)
);
COMMENT ON TABLE base_role IS '系统角色';
COMMENT ON COLUMN base_role.f_id IS '自然主键';
COMMENT ON COLUMN base_role.f_full_name IS '角色名称';
COMMENT ON COLUMN base_role.f_en_code IS '角色编号';
COMMENT ON COLUMN base_role.f_type IS '角色类型：user,Organize,Position';
COMMENT ON COLUMN base_role.f_property_json IS '扩展属性';
COMMENT ON COLUMN base_role.f_global_mark IS '是否系统：1是，其他不是';
COMMENT ON COLUMN base_role.f_description IS '描述或说明';
COMMENT ON COLUMN base_role.f_enabled_mark IS '有效标志(0-禁用，1-启用)';
COMMENT ON COLUMN base_role.f_sort_code IS '排序';
COMMENT ON COLUMN base_role.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_role.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_role.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_role.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_role.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_role.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_role.f_delete_mark IS '删除标志';

CREATE TABLE base_sys_config (
  f_id VARCHAR(50) NOT NULL, 
  f_full_name VARCHAR(50), 
  f_key VARCHAR(50), 
  f_value TEXT, 
  f_category VARCHAR(50), 
  f_sort_code BIGINT, 
  f_creator_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_creator_user_id VARCHAR(50), 
  f_last_modify_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_last_modify_user_id VARCHAR(50), 
  f_delete_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_delete_user_id VARCHAR(50), 
  f_delete_mark INTEGER,
   PRIMARY KEY (f_id)
);
COMMENT ON TABLE base_sys_config IS '系统配置';
COMMENT ON COLUMN base_sys_config.f_id IS '自然主键';
COMMENT ON COLUMN base_sys_config.f_full_name IS '名称';
COMMENT ON COLUMN base_sys_config.f_key IS '键';
COMMENT ON COLUMN base_sys_config.f_value IS '值';
COMMENT ON COLUMN base_sys_config.f_category IS '分类';
COMMENT ON COLUMN base_sys_config.f_sort_code IS '排序';
COMMENT ON COLUMN base_sys_config.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_sys_config.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_sys_config.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_sys_config.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_sys_config.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_sys_config.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_sys_config.f_delete_mark IS '删除标志';

CREATE TABLE base_sys_log (
  f_id VARCHAR(50) NOT NULL, 
  f_user_id VARCHAR(50), 
  f_user_name VARCHAR(100), 
  f_type INTEGER, 
  f_level INTEGER, 
  f_ip_address VARCHAR(50), 
  f_ip_address_name VARCHAR(50), 
  f_request_url VARCHAR(500), 
  f_request_method VARCHAR(50), 
  f_request_duration INTEGER, 
  f_json TEXT, 
  f_plat_form VARCHAR(500), 
  f_creator_user_id VARCHAR(50), 
  f_last_modify_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_last_modify_user_id VARCHAR(50), 
  f_delete_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_delete_user_id VARCHAR(50), 
  f_delete_mark INTEGER, 
  f_module_id VARCHAR(50), 
  f_module_name VARCHAR(50), 
  f_object_id VARCHAR(50), 
  f_description VARCHAR(500), 
  f_sort_code BIGINT, 
  f_creator_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_browser VARCHAR(50), 
  f_request_param TEXT, 
  f_request_target TEXT, 
  f_login_mark INTEGER, 
  f_login_type INTEGER,
   PRIMARY KEY (f_id)
);
COMMENT ON TABLE base_sys_log IS '系统日志';
COMMENT ON COLUMN base_sys_log.f_id IS '自然主键';
COMMENT ON COLUMN base_sys_log.f_user_id IS '用户主键';
COMMENT ON COLUMN base_sys_log.f_user_name IS '用户主键';
COMMENT ON COLUMN base_sys_log.f_type IS '日志类型';
COMMENT ON COLUMN base_sys_log.f_level IS '日志级别';
COMMENT ON COLUMN base_sys_log.f_ip_address IS 'IP地址';
COMMENT ON COLUMN base_sys_log.f_ip_address_name IS 'IP所在城市';
COMMENT ON COLUMN base_sys_log.f_request_url IS '请求地址';
COMMENT ON COLUMN base_sys_log.f_request_method IS '请求方法';
COMMENT ON COLUMN base_sys_log.f_request_duration IS '请求耗时';
COMMENT ON COLUMN base_sys_log.f_json IS '日志内容';
COMMENT ON COLUMN base_sys_log.f_plat_form IS '平台设备';
COMMENT ON COLUMN base_sys_log.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_sys_log.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_sys_log.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_sys_log.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_sys_log.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_sys_log.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_sys_log.f_module_id IS '功能主键';
COMMENT ON COLUMN base_sys_log.f_module_name IS '功能名称';
COMMENT ON COLUMN base_sys_log.f_object_id IS '对象Id';
COMMENT ON COLUMN base_sys_log.f_description IS '描述或说明';
COMMENT ON COLUMN base_sys_log.f_sort_code IS '排序';
COMMENT ON COLUMN base_sys_log.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_sys_log.f_browser IS '浏览器';
COMMENT ON COLUMN base_sys_log.f_request_param IS '请求参数';
COMMENT ON COLUMN base_sys_log.f_request_target IS '请求方法';
COMMENT ON COLUMN base_sys_log.f_login_mark IS '是否登录成功标志';
COMMENT ON COLUMN base_sys_log.f_login_type IS '登录类型';

CREATE TABLE base_tenant (
  f_id VARCHAR(50) NOT NULL, 
  f_en_code VARCHAR(50), 
  f_company_name VARCHAR(50), 
  f_description VARCHAR(500), 
  f_sort_code BIGINT DEFAULT 0, 
  f_enabled_mark INTEGER, 
  f_creator_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_creator_user_id VARCHAR(50), 
  f_last_modify_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_last_modify_user_id VARCHAR(50), 
  f_delete_mark INTEGER, 
  f_delete_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_delete_user_id VARCHAR(50), 
  f_is_main INTEGER, 
  f_user_id VARCHAR(50), 
  f_mobile VARCHAR(255), 
  f_user_name VARCHAR(50), 
  f_start_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_end_time TIMESTAMP(0) WITHOUT TIME ZONE,
   PRIMARY KEY (f_id)
);
COMMENT ON TABLE base_tenant IS '租户表';
COMMENT ON COLUMN base_tenant.f_id IS '自然主键';
COMMENT ON COLUMN base_tenant.f_en_code IS '租户号';
COMMENT ON COLUMN base_tenant.f_company_name IS '企业名称';
COMMENT ON COLUMN base_tenant.f_description IS '描述';
COMMENT ON COLUMN base_tenant.f_sort_code IS '排序';
COMMENT ON COLUMN base_tenant.f_enabled_mark IS '有效标志';
COMMENT ON COLUMN base_tenant.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_tenant.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_tenant.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_tenant.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_tenant.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_tenant.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_tenant.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_tenant.f_is_main IS '是否主租户';
COMMENT ON COLUMN base_tenant.f_user_id IS '租户账号';
COMMENT ON COLUMN base_tenant.f_mobile IS '手机号';
COMMENT ON COLUMN base_tenant.f_user_name IS '联系人';
COMMENT ON COLUMN base_tenant.f_start_time IS '起始时间';
COMMENT ON COLUMN base_tenant.f_end_time IS '过期时间';

CREATE TABLE base_tenant_account_relation (
  f_id VARCHAR(50) NOT NULL, 
  f_app_id VARCHAR(255), 
  f_source_tenant_id VARCHAR(50), 
  f_target_tenant_id VARCHAR(50), 
  f_source_account VARCHAR(50), 
  f_target_account VARCHAR(50), 
  f_creator_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_creator_user_id VARCHAR(50), 
  f_last_modify_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_last_modify_user_id VARCHAR(50), 
  f_delete_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_delete_user_id VARCHAR(50), 
  f_delete_mark INTEGER, 
  f_sort_code BIGINT,
   PRIMARY KEY (f_id)
);
COMMENT ON TABLE base_tenant_account_relation IS '租户企业账号关系表';
COMMENT ON COLUMN base_tenant_account_relation.f_id IS '主键';
COMMENT ON COLUMN base_tenant_account_relation.f_app_id IS '目标应用';
COMMENT ON COLUMN base_tenant_account_relation.f_source_tenant_id IS '来源租户号';
COMMENT ON COLUMN base_tenant_account_relation.f_target_tenant_id IS '目标租户号';
COMMENT ON COLUMN base_tenant_account_relation.f_source_account IS '来源第三方系统账号';
COMMENT ON COLUMN base_tenant_account_relation.f_target_account IS '目标第三方系统账号';
COMMENT ON COLUMN base_tenant_account_relation.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_tenant_account_relation.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_tenant_account_relation.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_tenant_account_relation.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_tenant_account_relation.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_tenant_account_relation.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_tenant_account_relation.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_tenant_account_relation.f_sort_code IS '排序';

CREATE TABLE base_tenant_app (
  f_id VARCHAR(50) NOT NULL, 
  f_full_name VARCHAR(50), 
  f_en_code VARCHAR(200), 
  f_icon VARCHAR(200), 
  f_description VARCHAR(500), 
  f_enabled_mark INTEGER, 
  f_creator_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_creator_user_id VARCHAR(50), 
  f_last_modify_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_last_modify_user_id VARCHAR(50), 
  f_delete_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_delete_user_id VARCHAR(50), 
  f_delete_mark INTEGER, 
  f_mode INTEGER, 
  f_quarantine_mode INTEGER, 
  f_link_id VARCHAR(255), 
  f_sort_code BIGINT, 
  f_menu_type INTEGER, 
  f_db_link_id VARCHAR(255), 
  f_domain VARCHAR(255), 
  f_app_domain VARCHAR(255), 
  f_account VARCHAR(50), 
  f_password VARCHAR(50),
   PRIMARY KEY (f_id)
);
COMMENT ON TABLE base_tenant_app IS '租户应用';
COMMENT ON COLUMN base_tenant_app.f_id IS '主键';
COMMENT ON COLUMN base_tenant_app.f_full_name IS '应用名称';
COMMENT ON COLUMN base_tenant_app.f_en_code IS '应用编号';
COMMENT ON COLUMN base_tenant_app.f_icon IS '系统图标';
COMMENT ON COLUMN base_tenant_app.f_description IS '描述或说明';
COMMENT ON COLUMN base_tenant_app.f_enabled_mark IS '有效标志(0-禁用，1-启用)';
COMMENT ON COLUMN base_tenant_app.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_tenant_app.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_tenant_app.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_tenant_app.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_tenant_app.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_tenant_app.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_tenant_app.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_tenant_app.f_mode IS '租户模式（0-无租户，1-多租户）';
COMMENT ON COLUMN base_tenant_app.f_quarantine_mode IS '隔离模式（0-库隔离，1-字段隔离，2-实例隔离）';
COMMENT ON COLUMN base_tenant_app.f_link_id IS '初始库配置';
COMMENT ON COLUMN base_tenant_app.f_sort_code IS '排序码';
COMMENT ON COLUMN base_tenant_app.f_menu_type IS '菜单权限类型（0-白名单 1-黑名单）';
COMMENT ON COLUMN base_tenant_app.f_db_link_id IS '实例连接库配置';
COMMENT ON COLUMN base_tenant_app.f_domain IS '域名';
COMMENT ON COLUMN base_tenant_app.f_app_domain IS 'app域名';
COMMENT ON COLUMN base_tenant_app.f_account IS '应用初始账号';
COMMENT ON COLUMN base_tenant_app.f_password IS '应用初始密码';

CREATE TABLE base_tenant_app_menu (
  f_id VARCHAR(50) NOT NULL, 
  f_parent_id VARCHAR(50), 
  f_type INTEGER, 
  f_full_name VARCHAR(200), 
  f_en_code VARCHAR(200), 
  f_category VARCHAR(50), 
  f_enabled_mark INTEGER, 
  f_sort_code BIGINT, 
  f_creator_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_creator_user_id VARCHAR(50), 
  f_last_modify_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_last_modify_user_id VARCHAR(50), 
  f_delete_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_delete_user_id VARCHAR(50), 
  f_delete_mark INTEGER, 
  f_app_id VARCHAR(50),
   PRIMARY KEY (f_id)
);
COMMENT ON TABLE base_tenant_app_menu IS '应用资源菜单';
COMMENT ON COLUMN base_tenant_app_menu.f_id IS '自然主键';
COMMENT ON COLUMN base_tenant_app_menu.f_parent_id IS '上级id';
COMMENT ON COLUMN base_tenant_app_menu.f_type IS '类型(0-目录 1-正文 )';
COMMENT ON COLUMN base_tenant_app_menu.f_full_name IS '名称';
COMMENT ON COLUMN base_tenant_app_menu.f_en_code IS '编码key';
COMMENT ON COLUMN base_tenant_app_menu.f_category IS '分类';
COMMENT ON COLUMN base_tenant_app_menu.f_enabled_mark IS '有效标志(0-禁用，1-启用)';
COMMENT ON COLUMN base_tenant_app_menu.f_sort_code IS '排序';
COMMENT ON COLUMN base_tenant_app_menu.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_tenant_app_menu.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_tenant_app_menu.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_tenant_app_menu.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_tenant_app_menu.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_tenant_app_menu.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_tenant_app_menu.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_tenant_app_menu.f_app_id IS '应用id';

CREATE TABLE base_tenant_app_menu_authorize (
  f_id VARCHAR(50) NOT NULL, 
  f_tenant_id VARCHAR(50), 
  f_app_id VARCHAR(50), 
  f_menu_id VARCHAR(500), 
  f_sort_code BIGINT, 
  f_creator_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_creator_user_id VARCHAR(50), 
  f_last_modify_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_last_modify_user_id VARCHAR(50), 
  f_delete_mark INTEGER, 
  f_delete_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_delete_user_id VARCHAR(50),
   PRIMARY KEY (f_id)
);
COMMENT ON TABLE base_tenant_app_menu_authorize IS '租户应用菜单关系表';
COMMENT ON COLUMN base_tenant_app_menu_authorize.f_id IS '主键';
COMMENT ON COLUMN base_tenant_app_menu_authorize.f_tenant_id IS '租户id';
COMMENT ON COLUMN base_tenant_app_menu_authorize.f_app_id IS '应用id';
COMMENT ON COLUMN base_tenant_app_menu_authorize.f_menu_id IS '菜单id';
COMMENT ON COLUMN base_tenant_app_menu_authorize.f_sort_code IS '排序';
COMMENT ON COLUMN base_tenant_app_menu_authorize.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_tenant_app_menu_authorize.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_tenant_app_menu_authorize.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_tenant_app_menu_authorize.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_tenant_app_menu_authorize.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_tenant_app_menu_authorize.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_tenant_app_menu_authorize.f_delete_user_id IS '删除用户';

CREATE TABLE base_tenant_app_relation (
  f_id VARCHAR(50) NOT NULL, 
  f_tenant_id VARCHAR(50), 
  f_app_id VARCHAR(50), 
  f_enabled_mark INTEGER, 
  f_description VARCHAR(500), 
  f_creator_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_creator_user_id VARCHAR(50), 
  f_last_modify_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_last_modify_user_id VARCHAR(50), 
  f_delete_mark INTEGER, 
  f_delete_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_delete_user_id VARCHAR(50), 
  f_review_opinion VARCHAR(255), 
  f_quarantine_mode INTEGER DEFAULT 0, 
  f_member_num INTEGER, 
  f_invitation_code_time INTEGER, 
  f_application_type INTEGER, 
  f_database_name VARCHAR(255), 
  f_sort_code BIGINT, 
  f_endpoint_info TEXT, 
  f_db_link_id VARCHAR(255),
   PRIMARY KEY (f_id)
);
COMMENT ON TABLE base_tenant_app_relation IS '租户应用关系表';
COMMENT ON COLUMN base_tenant_app_relation.f_id IS '主键';
COMMENT ON COLUMN base_tenant_app_relation.f_tenant_id IS '租户账号';
COMMENT ON COLUMN base_tenant_app_relation.f_app_id IS '应用id';
COMMENT ON COLUMN base_tenant_app_relation.f_enabled_mark IS '申请状态（0-待审核，1-已通过，2-已拒绝）';
COMMENT ON COLUMN base_tenant_app_relation.f_description IS '申请理由';
COMMENT ON COLUMN base_tenant_app_relation.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_tenant_app_relation.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_tenant_app_relation.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_tenant_app_relation.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_tenant_app_relation.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_tenant_app_relation.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_tenant_app_relation.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_tenant_app_relation.f_review_opinion IS '审核意见';
COMMENT ON COLUMN base_tenant_app_relation.f_quarantine_mode IS '隔离模式（0-库隔离，1-字段隔离 2-实例隔离）';
COMMENT ON COLUMN base_tenant_app_relation.f_member_num IS '成员数量';
COMMENT ON COLUMN base_tenant_app_relation.f_invitation_code_time IS '邀请码有效期（0-永久，1-7天，2-15天，3-30天，4-90天）';
COMMENT ON COLUMN base_tenant_app_relation.f_application_type IS '申请类型（0-内部，1-外部）';
COMMENT ON COLUMN base_tenant_app_relation.f_database_name IS '租户数据库名';
COMMENT ON COLUMN base_tenant_app_relation.f_sort_code IS '排序';
COMMENT ON COLUMN base_tenant_app_relation.f_endpoint_info IS '端点信息';
COMMENT ON COLUMN base_tenant_app_relation.f_db_link_id IS '实例连接库配置';

CREATE TABLE base_tenant_socials (
  f_id VARCHAR(50) NOT NULL, 
  f_user_id VARCHAR(50), 
  f_account VARCHAR(50), 
  f_account_name VARCHAR(255), 
  f_social_type VARCHAR(50), 
  f_social_id VARCHAR(100), 
  f_social_name VARCHAR(100), 
  f_tenant_id VARCHAR(100), 
  f_description VARCHAR(100), 
  f_sort_code BIGINT, 
  f_creator_user_id VARCHAR(50), 
  f_creator_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_last_modify_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_last_modify_user_id VARCHAR(50), 
  f_delete_mark INTEGER, 
  f_delete_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_delete_user_id VARCHAR(50),
   PRIMARY KEY (f_id)
);
COMMENT ON TABLE base_tenant_socials IS '多租户第三方绑定表';
COMMENT ON COLUMN base_tenant_socials.f_id IS '自然主键';
COMMENT ON COLUMN base_tenant_socials.f_user_id IS '用户id';
COMMENT ON COLUMN base_tenant_socials.f_account IS '用户账号';
COMMENT ON COLUMN base_tenant_socials.f_account_name IS '用户账号名称';
COMMENT ON COLUMN base_tenant_socials.f_social_type IS '第三方类型';
COMMENT ON COLUMN base_tenant_socials.f_social_id IS '第三方账号id';
COMMENT ON COLUMN base_tenant_socials.f_social_name IS '第三方账号';
COMMENT ON COLUMN base_tenant_socials.f_tenant_id IS '租户id';
COMMENT ON COLUMN base_tenant_socials.f_description IS '备注';
COMMENT ON COLUMN base_tenant_socials.f_sort_code IS '排序';
COMMENT ON COLUMN base_tenant_socials.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_tenant_socials.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_tenant_socials.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_tenant_socials.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_tenant_socials.f_delete_mark IS '删除标记';
COMMENT ON COLUMN base_tenant_socials.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_tenant_socials.f_delete_user_id IS '删除用户';

CREATE TABLE base_user (
  f_id VARCHAR(50) NOT NULL, 
  f_full_name VARCHAR(50), 
  f_account VARCHAR(255), 
  f_mobile VARCHAR(255), 
  f_email VARCHAR(255), 
  f_head_icon TEXT, 
  f_enabled_mark INTEGER, 
  f_creator_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_creator_user_id VARCHAR(50), 
  f_last_modify_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_last_modify_user_id VARCHAR(50), 
  f_delete_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_delete_user_id VARCHAR(50), 
  f_delete_mark INTEGER, 
  f_tenant_id VARCHAR(50), 
  f_is_administrator INTEGER, 
  f_sort_code BIGINT, 
  f_password VARCHAR(50), 
  f_secretkey VARCHAR(50), 
  f_first_log_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_first_log_ip VARCHAR(50), 
  f_prev_log_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_prev_log_ip VARCHAR(50), 
  f_last_log_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_last_log_ip VARCHAR(50), 
  f_log_success_count INTEGER, 
  f_log_error_count INTEGER, 
  f_change_password_date TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_lock_mark INTEGER, 
  f_unlock_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_preference_json TEXT,
   PRIMARY KEY (f_id)
);
COMMENT ON TABLE base_user IS '用户表';
COMMENT ON COLUMN base_user.f_id IS '主键';
COMMENT ON COLUMN base_user.f_full_name IS '姓名';
COMMENT ON COLUMN base_user.f_account IS '账户';
COMMENT ON COLUMN base_user.f_mobile IS '手机号码';
COMMENT ON COLUMN base_user.f_email IS '电子邮箱';
COMMENT ON COLUMN base_user.f_head_icon IS '头像';
COMMENT ON COLUMN base_user.f_enabled_mark IS '有效标志(0-禁用，1-启用)';
COMMENT ON COLUMN base_user.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_user.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_user.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_user.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_user.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_user.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_user.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_user.f_tenant_id IS '租户主键';
COMMENT ON COLUMN base_user.f_is_administrator IS '是否管理员';
COMMENT ON COLUMN base_user.f_sort_code IS '排序';
COMMENT ON COLUMN base_user.f_password IS '密码';
COMMENT ON COLUMN base_user.f_secretkey IS '秘钥';
COMMENT ON COLUMN base_user.f_first_log_time IS '首次登录时间';
COMMENT ON COLUMN base_user.f_first_log_ip IS '首次登录IP';
COMMENT ON COLUMN base_user.f_prev_log_time IS '前次登录时间';
COMMENT ON COLUMN base_user.f_prev_log_ip IS '前次登录IP';
COMMENT ON COLUMN base_user.f_last_log_time IS '最后登录时间';
COMMENT ON COLUMN base_user.f_last_log_ip IS '最后登录IP';
COMMENT ON COLUMN base_user.f_log_success_count IS '登录成功次数';
COMMENT ON COLUMN base_user.f_log_error_count IS '登录错误次数';
COMMENT ON COLUMN base_user.f_change_password_date IS '最后修改密码时间';
COMMENT ON COLUMN base_user.f_lock_mark IS '是否锁定';
COMMENT ON COLUMN base_user.f_unlock_time IS '解锁时间';
COMMENT ON COLUMN base_user.f_preference_json IS '主题外观';

CREATE TABLE base_user_old_password (
  f_id VARCHAR(50) NOT NULL, 
  f_user_id VARCHAR(50), 
  f_account VARCHAR(50), 
  f_old_password VARCHAR(50), 
  f_secretkey VARCHAR(50), 
  f_sort_code BIGINT, 
  f_creator_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_creator_user_id VARCHAR(50), 
  f_last_modify_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_last_modify_user_id VARCHAR(50), 
  f_delete_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_delete_user_id VARCHAR(50), 
  f_delete_mark INTEGER, 
  f_tenant_id VARCHAR(255),
   PRIMARY KEY (f_id)
);
COMMENT ON TABLE base_user_old_password IS '用户旧密码记录表';
COMMENT ON COLUMN base_user_old_password.f_id IS '自然主键';
COMMENT ON COLUMN base_user_old_password.f_user_id IS 'userid';
COMMENT ON COLUMN base_user_old_password.f_account IS '账户';
COMMENT ON COLUMN base_user_old_password.f_old_password IS '旧密码';
COMMENT ON COLUMN base_user_old_password.f_secretkey IS '秘钥';
COMMENT ON COLUMN base_user_old_password.f_sort_code IS '排序';
COMMENT ON COLUMN base_user_old_password.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_user_old_password.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_user_old_password.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_user_old_password.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_user_old_password.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_user_old_password.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_user_old_password.f_delete_mark IS '删除标志';

CREATE INDEX i_ba_foi ON base_authorize(f_object_id);

CREATE INDEX i_bsl_ft_frm_fru_fct ON base_sys_log(f_type, f_request_method, f_request_url, f_creator_time);

INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751088959970345413', 'module', 'XTCD', 'role', '666911261245571844', NULL, '2025-10-23 16:59:25', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751088960020677061', 'module', '643238393593952', 'role', '666911261245571844', NULL, '2025-10-23 16:59:25', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751088960062620101', 'module', '643238393593925', 'role', '666911261245571844', NULL, '2025-10-23 16:59:25', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751088960112951749', 'module', '643238393593938', 'role', '666911261245571844', NULL, '2025-10-23 16:59:25', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751088960163283397', 'module', '643238393593953', 'role', '666911261245571844', NULL, '2025-10-23 16:59:25', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751088960209420741', 'module', '643238393593954', 'role', '666911261245571844', NULL, '2025-10-23 16:59:25', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751088960255558085', 'module', '643238393593955', 'role', '666911261245571844', NULL, '2025-10-23 16:59:25', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751088960339444165', 'module', '643238393593927', 'role', '666911261245571844', NULL, '2025-10-23 16:59:25', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751088960381387205', 'module', '643238393593926', 'role', '666911261245571844', NULL, '2025-10-23 16:59:25', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751088960423330245', 'module', '643238393593928', 'role', '666911261245571844', NULL, '2025-10-23 16:59:25', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751088960465273285', 'module', '643238393593939', 'role', '666911261245571844', NULL, '2025-10-23 16:59:25', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751088960503022021', 'module', '643238393593948', 'role', '666911261245571844', NULL, '2025-10-23 16:59:25', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751088960549159365', 'module', '643238393593957', 'role', '666911261245571844', NULL, '2025-10-23 16:59:25', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751088960582713797', 'module', '643238393593967', 'role', '666911261245571844', NULL, '2025-10-23 16:59:25', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751088960637239749', 'module', '643238393593941', 'role', '666911261245571844', NULL, '2025-10-23 16:59:25', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751088960679182789', 'module', '643238393593942', 'role', '666911261245571844', NULL, '2025-10-23 16:59:25', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751088960712737221', 'module', '643238393593946', 'role', '666911261245571844', NULL, '2025-10-23 16:59:25', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751088960767263173', 'module', '643238393593944', 'role', '666911261245571844', NULL, '2025-10-23 16:59:25', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751088960813400517', 'module', '643238393593932', 'role', '666911261245571844', NULL, '2025-10-23 16:59:25', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751088960859537861', 'module', '643238393593950', 'role', '666911261245571844', NULL, '2025-10-23 16:59:25', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751088960914063813', 'module', '643238393593951', 'role', '666911261245571844', NULL, '2025-10-23 16:59:25', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751088960960201157', 'module', '643238393593960', 'role', '666911261245571844', NULL, '2025-10-23 16:59:25', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751088960993755589', 'module', '643238393593959', 'role', '666911261245571844', NULL, '2025-10-23 16:59:25', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751088961023115717', 'module', '643238393593968', 'role', '666911261245571844', NULL, '2025-10-23 16:59:25', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751088961073447365', 'module', '643238393593969', 'role', '666911261245571844', NULL, '2025-10-23 16:59:25', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751088961123779013', 'module', '643238393593970', 'role', '666911261245571844', NULL, '2025-10-23 16:59:25', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751088961161527749', 'module', '643238393593971', 'role', '666911261245571844', NULL, '2025-10-23 16:59:25', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751089035249713605', 'module', '643238393593952', 'role', '666911261245571845', NULL, '2025-10-23 16:59:43', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751089035291656645', 'module', '643238393593953', 'role', '666911261245571845', NULL, '2025-10-23 16:59:43', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751089035333599685', 'module', '643238393593954', 'role', '666911261245571845', NULL, '2025-10-23 16:59:43', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751089035375542725', 'module', '643238393593955', 'role', '666911261245571845', NULL, '2025-10-23 16:59:43', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751089035413291461', 'module', '643238393593925', 'role', '666911261245571845', NULL, '2025-10-23 16:59:43', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751089035451040197', 'module', '643238393593927', 'role', '666911261245571845', NULL, '2025-10-23 16:59:43', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751089035492983237', 'module', '643238393593926', 'role', '666911261245571845', NULL, '2025-10-23 16:59:43', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751089035526537669', 'module', '643238393593928', 'role', '666911261245571845', NULL, '2025-10-23 16:59:43', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751089035564286405', 'module', 'XTCD', 'role', '666911261245571845', NULL, '2025-10-23 16:59:43', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751089052337308101', 'module', '643238393593955', 'role', '666911261245571846', NULL, '2025-10-23 16:59:47', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751089052375056837', 'module', '643238393593952', 'role', '666911261245571846', NULL, '2025-10-23 16:59:47', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751089052412805573', 'module', 'XTCD', 'role', '666911261245571846', NULL, '2025-10-23 16:59:47', '349057407209541', NULL, NULL, NULL, NULL, NULL);

INSERT INTO base_module (f_id, f_parent_id, f_type, f_full_name, f_en_code, f_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_category, f_url_address, f_page_address, f_icon, f_link_target, f_property_json, f_module_id) VALUES ('643238393593925', '-1', 1, '应用中心', 'appCenter', '309228585019769285', NULL, 1, 1, '2025-02-08 12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', '', '', 'icon-ym icon-ym-route-appCenter', '_self', '{"moduleId":"","iconBackgroundColor":"","isTree":0}', NULL);
INSERT INTO base_module (f_id, f_parent_id, f_type, f_full_name, f_en_code, f_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_category, f_url_address, f_page_address, f_icon, f_link_target, f_property_json, f_module_id) VALUES ('643238393593926', '643238393593925', 2, '应用管理', 'appCenter.appManage', '309228585019769285', NULL, 1, 1, '2025-02-08 12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'appCenter/appManage', 'appCenter/appManage', 'icon-ym icon-ym-route-appManage', '_self', '{"moduleId":"","iconBackgroundColor":"","isTree":0}', NULL);
INSERT INTO base_module (f_id, f_parent_id, f_type, f_full_name, f_en_code, f_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_category, f_url_address, f_page_address, f_icon, f_link_target, f_property_json, f_module_id) VALUES ('643238393593927', '643238393593925', 2, '数据源链接', 'appCenter.dataSource', '309228585019769285', NULL, 1, 0, '2025-02-08 12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'appCenter/dataSource', 'appCenter/dataSource', 'icon-ym icon-ym-route-dataSource', '_self', '{"moduleId":"","iconBackgroundColor":"","isTree":0}', NULL);
INSERT INTO base_module (f_id, f_parent_id, f_type, f_full_name, f_en_code, f_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_category, f_url_address, f_page_address, f_icon, f_link_target, f_property_json, f_module_id) VALUES ('643238393593928', '643238393593925', 2, '应用审核', 'appCenter.appExamine', '309228585019769285', NULL, 1, 2, '2025-02-08 12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'appCenter/appExamine', 'appCenter/appExamine', 'icon-ym icon-ym-route-appExamine', '_self', '{"moduleId":"","iconBackgroundColor":"","isTree":0}', NULL);
INSERT INTO base_module (f_id, f_parent_id, f_type, f_full_name, f_en_code, f_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_category, f_url_address, f_page_address, f_icon, f_link_target, f_property_json, f_module_id) VALUES ('643238393593932', '643238393593948', 2, '短信服务', 'msgCenter.sms', '309228585019769285', NULL, 1, 0, '2025-02-08 12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'msgCenter/sms', 'msgCenter/sms', 'icon-ym icon-ym-route-sms', '_self', '{"moduleId":"","iconBackgroundColor":"","isTree":0}', NULL);
INSERT INTO base_module (f_id, f_parent_id, f_type, f_full_name, f_en_code, f_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_category, f_url_address, f_page_address, f_icon, f_link_target, f_property_json, f_module_id) VALUES ('643238393593938', '-1', 1, '系统管理', 'systemCenter', '309228585019769285', NULL, 1, 2, '2025-02-08 12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', '', '', 'icon-ym icon-ym-system', '_self', '{"moduleId":"","iconBackgroundColor":"","isTree":0}', NULL);
INSERT INTO base_module (f_id, f_parent_id, f_type, f_full_name, f_en_code, f_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_category, f_url_address, f_page_address, f_icon, f_link_target, f_property_json, f_module_id) VALUES ('643238393593939', '643238393593938', 1, '用户权限', 'permission', '309228585019769285', NULL, 1, 0, '2025-02-08 12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', '', '', 'icon-ym icon-ym-permission', '_self', '{"moduleId":"","iconBackgroundColor":"","isTree":0}', NULL);
INSERT INTO base_module (f_id, f_parent_id, f_type, f_full_name, f_en_code, f_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_category, f_url_address, f_page_address, f_icon, f_link_target, f_property_json, f_module_id) VALUES ('643238393593941', '643238393593939', 2, '用户管理', 'permission.user', '309228585019769285', NULL, 1, 1, '2025-02-08 12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'permission/user', 'permission/user', 'icon-ym icon-ym-user', '_self', '{"moduleId":"","iconBackgroundColor":"","isTree":0}', NULL);
INSERT INTO base_module (f_id, f_parent_id, f_type, f_full_name, f_en_code, f_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_category, f_url_address, f_page_address, f_icon, f_link_target, f_property_json, f_module_id) VALUES ('643238393593942', '643238393593939', 2, '角色管理', 'permission.role', '309228585019769285', NULL, 1, 2, '2025-02-08 12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'permission/role', 'permission/role', 'icon-ym icon-ym-role', '_self', '{"moduleId":"","iconBackgroundColor":"","isTree":0}', NULL);
INSERT INTO base_module (f_id, f_parent_id, f_type, f_full_name, f_en_code, f_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_category, f_url_address, f_page_address, f_icon, f_link_target, f_property_json, f_module_id) VALUES ('643238393593944', '643238393593939', 2, '权限管理', 'permission.auth', '309228585019769285', NULL, 1, 4, '2025-02-08 12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'permission/auth', 'permission/auth', 'icon-ym icon-ym-authorize', '_self', '{"moduleId":"","iconBackgroundColor":"","isTree":0}', NULL);
INSERT INTO base_module (f_id, f_parent_id, f_type, f_full_name, f_en_code, f_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_category, f_url_address, f_page_address, f_icon, f_link_target, f_property_json, f_module_id) VALUES ('643238393593946', '643238393593939', 2, '菜单管理', 'permission.menu', '309228585019769285', NULL, 1, 3, '2025-02-08 12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'permission/menu', 'permission/menu', 'icon-ym icon-ym-route-menu', '_self', '{"moduleId":"","iconBackgroundColor":"","isTree":0}', NULL);
INSERT INTO base_module (f_id, f_parent_id, f_type, f_full_name, f_en_code, f_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_category, f_url_address, f_page_address, f_icon, f_link_target, f_property_json, f_module_id) VALUES ('643238393593948', '643238393593938', 1, '消息中心', 'msgCenter', '309228585019769285', NULL, 1, 2, '2025-02-08 12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', '', '', 'icon-ym icon-ym-msgCenter', '_self', '{"moduleId":"","iconBackgroundColor":"","isTree":0}', NULL);
INSERT INTO base_module (f_id, f_parent_id, f_type, f_full_name, f_en_code, f_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_category, f_url_address, f_page_address, f_icon, f_link_target, f_property_json, f_module_id) VALUES ('643238393593950', '643238393593948', 2, '消息模板', 'msgCenter.msgTemplate', '309228585019769285', NULL, 1, 1, '2025-02-08 12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'msgCenter/msgTemplate', 'msgCenter/msgTemplate', 'icon-ym icon-ym-msgTemplate', '_self', '{"moduleId":"","iconBackgroundColor":"","isTree":0}', NULL);
INSERT INTO base_module (f_id, f_parent_id, f_type, f_full_name, f_en_code, f_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_category, f_url_address, f_page_address, f_icon, f_link_target, f_property_json, f_module_id) VALUES ('643238393593951', '643238393593948', 2, '发送配置', 'msgCenter.sendConfig', '309228585019769285', NULL, 1, 2, '2025-02-08 12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'msgCenter/sendConfig', 'msgCenter/sendConfig', 'icon-ym icon-ym-route-sendConfig', '_self', '{"moduleId":"","iconBackgroundColor":"","isTree":0}', NULL);
INSERT INTO base_module (f_id, f_parent_id, f_type, f_full_name, f_en_code, f_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_category, f_url_address, f_page_address, f_icon, f_link_target, f_property_json, f_module_id) VALUES ('643238393593952', '-1', 1, '租户中心', 'tenantCenter', '309228585019769285', NULL, 1, 0, '2025-02-08 12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', '', '', 'icon-ym icon-ym-route-tenantManage', '_self', '{"moduleId":"","iconBackgroundColor":"","isTree":0}', NULL);
INSERT INTO base_module (f_id, f_parent_id, f_type, f_full_name, f_en_code, f_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_category, f_url_address, f_page_address, f_icon, f_link_target, f_property_json, f_module_id) VALUES ('643238393593953', '643238393593952', 2, '租户管理', 'tenantCenter.tenantManage', '309228585019769285', NULL, 1, 1, '2025-02-08 12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'tenantCenter/tenantManage', 'tenantCenter/tenantManage', 'icon-ym icon-ym-route-tenantManage', '_self', '{"moduleId":"","iconBackgroundColor":"","isTree":0}', NULL);
INSERT INTO base_module (f_id, f_parent_id, f_type, f_full_name, f_en_code, f_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_category, f_url_address, f_page_address, f_icon, f_link_target, f_property_json, f_module_id) VALUES ('643238393593954', '643238393593952', 2, '租户审核', 'tenantCenter.tenantExamine', '309228585019769285', NULL, 1, 2, '2025-02-08 12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'tenantCenter/tenantExamine', 'tenantCenter/tenantExamine', 'icon-ym icon-ym-route-tenantExamine', '_self', '{"moduleId":"","iconBackgroundColor":"","isTree":0}', NULL);
INSERT INTO base_module (f_id, f_parent_id, f_type, f_full_name, f_en_code, f_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_category, f_url_address, f_page_address, f_icon, f_link_target, f_property_json, f_module_id) VALUES ('643238393593955', '643238393593952', 2, '租户应用', 'tenantCenter.tenantApp', '309228585019769285', NULL, 1, 3, '2025-02-08 12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'tenantCenter/tenantApp', 'tenantCenter/tenantApp', 'icon-ym icon-ym-route-tenantApp', '_self', '{"moduleId":"","iconBackgroundColor":"","isTree":0}', NULL);
INSERT INTO base_module (f_id, f_parent_id, f_type, f_full_name, f_en_code, f_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_category, f_url_address, f_page_address, f_icon, f_link_target, f_property_json, f_module_id) VALUES ('643238393593957', '643238393593938', 1, '系统设置', 'sysConfig', '309228585019769285', NULL, 1, 3, '2025-02-08 12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', '', '', 'icon-ym icon-ym-sysConfig', '_self', '{"moduleId":"","iconBackgroundColor":"","isTree":0}', NULL);
INSERT INTO base_module (f_id, f_parent_id, f_type, f_full_name, f_en_code, f_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_category, f_url_address, f_page_address, f_icon, f_link_target, f_property_json, f_module_id) VALUES ('643238393593959', '643238393593957', 2, '系统策略', 'sysConfig.strategy', '309228585019769285', NULL, 1, 1, '2025-02-08 12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'sysConfig/strategy', 'sysConfig/strategy', 'icon-ym icon-ym-route-strategy', '_self', '{"moduleId":"","iconBackgroundColor":"","isTree":0}', NULL);
INSERT INTO base_module (f_id, f_parent_id, f_type, f_full_name, f_en_code, f_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_category, f_url_address, f_page_address, f_icon, f_link_target, f_property_json, f_module_id) VALUES ('643238393593960', '643238393593957', 2, '推送提醒', 'sysConfig.pushConfig', '309228585019769285', NULL, 1, 1, '2025-02-08 12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'sysConfig/pushConfig', 'sysConfig/pushConfig', 'icon-ym icon-ym-route-parameter', '_self', '{"moduleId":"","iconBackgroundColor":"","isTree":0}', NULL);
INSERT INTO base_module (f_id, f_parent_id, f_type, f_full_name, f_en_code, f_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_category, f_url_address, f_page_address, f_icon, f_link_target, f_property_json, f_module_id) VALUES ('643238393593967', '643238393593938', 1, '系统日志', 'sysLog', '309228585019769285', NULL, 1, 4, '2025-02-08 12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', '', '', 'icon-ym icon-ym-route-sysLog', '_self', '{"moduleId":"","iconBackgroundColor":"","isTree":0}', NULL);
INSERT INTO base_module (f_id, f_parent_id, f_type, f_full_name, f_en_code, f_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_category, f_url_address, f_page_address, f_icon, f_link_target, f_property_json, f_module_id) VALUES ('643238393593968', '643238393593967', 2, '登录日志', 'sysLog.loginLog', '309228585019769285', NULL, 1, 0, '2025-02-08 12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'sysLog/loginLog', 'sysLog/loginLog', 'icon-ym icon-ym-route-loginLog', '_self', '{"moduleId":"","iconBackgroundColor":"","isTree":0}', NULL);
INSERT INTO base_module (f_id, f_parent_id, f_type, f_full_name, f_en_code, f_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_category, f_url_address, f_page_address, f_icon, f_link_target, f_property_json, f_module_id) VALUES ('643238393593969', '643238393593967', 2, '请求日志', 'sysLog.requestLog', '309228585019769285', NULL, 1, 1, '2025-02-08 12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'sysLog/requestLog', 'sysLog/requestLog', 'icon-ym icon-ym-route-requestLog', '_self', '{"moduleId":"","iconBackgroundColor":"","isTree":0}', NULL);
INSERT INTO base_module (f_id, f_parent_id, f_type, f_full_name, f_en_code, f_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_category, f_url_address, f_page_address, f_icon, f_link_target, f_property_json, f_module_id) VALUES ('643238393593970', '643238393593967', 2, '操作日志', 'sysLog.operateLog', '309228585019769285', NULL, 1, 2, '2025-02-08 12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'sysLog/operateLog', 'sysLog/operateLog', 'icon-ym icon-ym-route-operateLog', '_self', '{"moduleId":"","iconBackgroundColor":"","isTree":0}', NULL);
INSERT INTO base_module (f_id, f_parent_id, f_type, f_full_name, f_en_code, f_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_category, f_url_address, f_page_address, f_icon, f_link_target, f_property_json, f_module_id) VALUES ('643238393593971', '643238393593967', 2, '异常日志', 'sysLog.errorLog', '309228585019769285', NULL, 1, 3, '2025-02-08 12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'sysLog/errorLog', 'sysLog/errorLog', 'icon-ym icon-ym-route-errorLog', '_self', '{"moduleId":"","iconBackgroundColor":"","isTree":0}', NULL);

INSERT INTO base_msg_account (f_id, f_category, f_full_name, f_en_code, f_channel, f_sms_signature, f_app_id, f_app_secret, f_end_point, f_sdk_app_id, f_app_key, f_zone_name, f_zone_param, f_sort_code, f_description, f_enabled_mark, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('742738850631203525', '3', '阿里短信', 'ali', 1, '', '', '', 'dysmsapi.aliyuncs.com', NULL, NULL, NULL, NULL, 0, NULL, 1, '2025-09-30 15:59:03', '349057407209541', NULL, NULL, NULL, NULL, NULL);

INSERT INTO base_msg_send (f_id, f_full_name, f_en_code, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_template_type) VALUES ('1958820613007216640', '短信验证码', 'PZXTYZM001', '', 1, 0, '2025-08-22 17:16:42', '349057407209541', '2025-09-08 18:00:46', '349057407209541', NULL, NULL, NULL, '1');
INSERT INTO base_msg_send (f_id, f_full_name, f_en_code, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_template_type) VALUES ('1965002519923003392', '应用审核通过提醒', 'ZXTYZM0010a9ab', '', 1, 0, '2025-09-08 18:41:23', '349057407209541', '2025-10-23 16:32:19', '349057407209541', NULL, NULL, NULL, '0');
INSERT INTO base_msg_send (f_id, f_full_name, f_en_code, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_template_type) VALUES ('1965002819291451392', '应用审核拒绝提醒', 'ZXTYZM002', '', 1, 0, '2025-09-08 18:42:35', '349057407209541', '2025-10-23 16:32:30', '349057407209541', NULL, NULL, NULL, '0');
INSERT INTO base_msg_send (f_id, f_full_name, f_en_code, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_template_type) VALUES ('392697159901795845', '密码过期提醒', 'PZXTXX001', '', 1, 0, '2023-02-07 17:38:21', '349057407209541', NULL, NULL, NULL, NULL, NULL, '1');

INSERT INTO base_msg_send_template (f_id, f_send_config_id, f_message_type, f_template_id, f_account_config_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('1964992295895961600', '1958820613007216640', '3', '1964992126580297728', '742738850631203525', NULL, 1, 0, '2025-09-08 18:00:46', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_msg_send_template (f_id, f_send_config_id, f_message_type, f_template_id, f_account_config_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('1965002785640550400', '1965002519923003392', '1', '1965001881575100416', '', NULL, 1, 0, '2025-09-08 18:42:27', '349057407209541', '2025-10-23 16:32:19', '349057407209541', NULL, NULL, NULL);
INSERT INTO base_msg_send_template (f_id, f_send_config_id, f_message_type, f_template_id, f_account_config_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('1965002980591800320', '1965002819291451392', '1', '1965001881575100416', '', NULL, 1, 0, '2025-09-08 18:43:13', '349057407209541', '2025-10-23 16:32:30', '349057407209541', NULL, NULL, NULL);
INSERT INTO base_msg_send_template (f_id, f_send_config_id, f_message_type, f_template_id, f_account_config_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('392697159947933189', '392697159901795845', '1', '392696570841159173', '', '', 1, 0, '2023-02-07 17:38:21', '349057407209541', NULL, NULL, NULL, NULL, NULL);

INSERT INTO base_msg_template (f_id, f_full_name, f_en_code, f_message_type, f_title, f_content, f_template_code, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_template_type) VALUES ('1964992126580297728', '短信验证码', 'PZXTYZM001', '3', '', '', 'SMS_215705014', '', 1, 0, '2025-09-08 18:00:05', '349057407209541', NULL, NULL, NULL, NULL, NULL, '1');
INSERT INTO base_msg_template (f_id, f_full_name, f_en_code, f_message_type, f_title, f_content, f_template_code, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_template_type) VALUES ('1965001881575100416', '应用审核通过提醒', 'XTYY001', '1', '恭喜您，申请的{@appName}已审核通过，请用账号：{@appAccount}，密码： {@appPwd}登录。', '{@appName}{@appAccount}{@TenantID}{@appPwd}', '', '', 1, 0, '2025-09-08 18:38:51', '349057407209541', '2025-10-23 16:32:07', '349057407209541', NULL, NULL, NULL, '0');
INSERT INTO base_msg_template (f_id, f_full_name, f_en_code, f_message_type, f_title, f_content, f_template_code, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_template_type) VALUES ('1965001927985074176', '应用审核拒绝提醒', 'XTYY002', '1', '很遗憾，您申请的{@appName}申请失败！失败原因：{@appReason}', '{@appName}{@appName}{@appName}{@appReason}', '', '', 1, 0, '2025-09-08 18:39:02', '349057407209541', '2025-10-23 16:32:00', '349057407209541', NULL, NULL, NULL, '0');
INSERT INTO base_msg_template (f_id, f_full_name, f_en_code, f_message_type, f_title, f_content, f_template_code, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_template_type) VALUES ('392696570841159173', '密码过期提醒', 'XTXXTX001', '1', '当前密码即将过期，请尽快修改', '当前密码即将过期，请尽快修改', '', '', 1, 0, '2023-02-07 17:36:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, '1');

INSERT INTO base_msg_template_param (f_id, f_template_id, f_field, f_field_name, f_enabled_mark, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_sort_code, f_tenant_id) VALUES ('751082062600995013', '1965001927985074176', '@appName', '应用名称', 1, '2025-10-23 16:32:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_msg_template_param (f_id, f_template_id, f_field, f_field_name, f_enabled_mark, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_sort_code, f_tenant_id) VALUES ('751082062600995014', '1965001927985074176', '@appAccount', '账号', 1, '2025-10-23 16:32:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_msg_template_param (f_id, f_template_id, f_field, f_field_name, f_enabled_mark, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_sort_code, f_tenant_id) VALUES ('751082062600995015', '1965001927985074176', '@appPwd', '密码', 1, '2025-10-23 16:32:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_msg_template_param (f_id, f_template_id, f_field, f_field_name, f_enabled_mark, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_sort_code, f_tenant_id) VALUES ('751082062600995016', '1965001927985074176', '@appReason', '审批意见', 1, '2025-10-23 16:32:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_msg_template_param (f_id, f_template_id, f_field, f_field_name, f_enabled_mark, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_sort_code, f_tenant_id) VALUES ('751082062600995017', '1965001927985074176', '@appLocation', '登录地址', 1, '2025-10-23 16:32:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_msg_template_param (f_id, f_template_id, f_field, f_field_name, f_enabled_mark, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_sort_code, f_tenant_id) VALUES ('751082062600995018', '1965001927985074176', '@TenantID', '租户号', 1, '2025-10-23 16:32:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_msg_template_param (f_id, f_template_id, f_field, f_field_name, f_enabled_mark, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_sort_code, f_tenant_id) VALUES ('751082091994677445', '1965001881575100416', '@appName', '应用名称', 1, '2025-10-23 16:32:07', '349057407209541', NULL, NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_msg_template_param (f_id, f_template_id, f_field, f_field_name, f_enabled_mark, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_sort_code, f_tenant_id) VALUES ('751082091994677446', '1965001881575100416', '@appAccount', '账号', 1, '2025-10-23 16:32:07', '349057407209541', NULL, NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_msg_template_param (f_id, f_template_id, f_field, f_field_name, f_enabled_mark, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_sort_code, f_tenant_id) VALUES ('751082091994677447', '1965001881575100416', '@appPwd', '密码', 1, '2025-10-23 16:32:07', '349057407209541', NULL, NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_msg_template_param (f_id, f_template_id, f_field, f_field_name, f_enabled_mark, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_sort_code, f_tenant_id) VALUES ('751082091994677448', '1965001881575100416', '@appReason', '审批意见', 1, '2025-10-23 16:32:07', '349057407209541', NULL, NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_msg_template_param (f_id, f_template_id, f_field, f_field_name, f_enabled_mark, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_sort_code, f_tenant_id) VALUES ('751082091994677449', '1965001881575100416', '@appLocation', '登录地址', 1, '2025-10-23 16:32:07', '349057407209541', NULL, NULL, NULL, NULL, NULL, NULL, '0');

INSERT INTO base_role (f_id, f_full_name, f_en_code, f_type, f_property_json, f_global_mark, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('666911261245571844', '管理员', 'manager', 'user', NULL, 1, '系统内置的管理员角色，不可删除修改', 1, 0, '2025-03-05 10:07:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_role (f_id, f_full_name, f_en_code, f_type, f_property_json, f_global_mark, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('666911261245571845', '运营者', 'operater', 'user', NULL, 1, '系统内置的开发者角色，不可删除修改', 1, 0, '2025-03-05 10:07:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_role (f_id, f_full_name, f_en_code, f_type, f_property_json, f_global_mark, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('666911261245571846', '租户', 'tenant', 'user', NULL, 1, '系统内置的使用者角色，不可删除修改', 1, 0, '2025-03-05 10:07:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);

INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751082841592299717', NULL, 'mandatoryModificationOfInitialPassword', '0', 'SysConfig', NULL, '2025-10-23 16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751082841592299718', NULL, 'lastLoginTimeSwitch', '0', 'SysConfig', NULL, '2025-10-23 16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751082841592299719', NULL, 'passwordLengthMinNumber', '6', 'SysConfig', NULL, '2025-10-23 16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751082841592299720', NULL, 'isLog', '1', 'SysConfig', NULL, '2025-10-23 16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751082841592299721', NULL, 'pageSize', '30', 'SysConfig', NULL, '2025-10-23 16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751082841592299722', NULL, 'containsNumbers', '1', 'SysConfig', NULL, '2025-10-23 16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751082841592299723', NULL, 'orgLevel', '9', 'SysConfig', NULL, '2025-10-23 16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751082841592299724', NULL, 'lockType', '2', 'SysConfig', NULL, '2025-10-23 16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751082841592299725', NULL, 'passwordStrengthLimit', '1', 'SysConfig', NULL, '2025-10-23 16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751082841592299726', NULL, 'delegateScope', '1', 'SysConfig', NULL, '2025-10-23 16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751082841592299727', NULL, 'approvedApplyMsgConfig', '{"on":1,"msgId":"1965002519923003392","msgName":"应用审核通过提醒","templateJson":[{"id":"1965002785640550400","toUser":null,"paramJson":[{"field":"@appName","fieldName":"应用名称","relationField":null,"id":null,"isSubTable":false,"msgTemplateId":"1965002785640550400"},{"field":"@appAccount","fieldName":"账号","relationField":null,"id":null,"isSubTable":false,"msgTemplateId":"1965002785640550400"},{"field":"@appPwd","fieldName":"密码","relationField":null,"id":null,"isSubTable":false,"msgTemplateId":"1965002785640550400"},{"field":"@TenantID","fieldName":"租户号","relationField":null,"id":null,"isSubTable":false,"msgTemplateId":"1965002785640550400"}],"msgTemplateName":"应用审核通过提醒","value":null,"sendConfigId":"1965002519923003392","messageType":"1","templateId":"1965001881575100416","accountConfigId":""}]}', 'SysConfig', NULL, '2025-10-23 16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751082841592299728', NULL, 'rejectApplyMsgConfig', '{"on":1,"msgId":"1965002819291451392","msgName":"应用审核拒绝提醒","templateJson":[{"id":"1965002980591800320","toUser":null,"paramJson":[{"field":"@appName","fieldName":"应用名称","relationField":null,"id":null,"isSubTable":false,"msgTemplateId":"1965002980591800320"},{"field":"@appAccount","fieldName":"账号","relationField":null,"id":null,"isSubTable":false,"msgTemplateId":"1965002980591800320"},{"field":"@appPwd","fieldName":"密码","relationField":null,"id":null,"isSubTable":false,"msgTemplateId":"1965002980591800320"},{"field":"@TenantID","fieldName":"租户号","relationField":null,"id":null,"isSubTable":false,"msgTemplateId":"1965002980591800320"}],"msgTemplateName":"应用审核通过提醒","value":null,"sendConfigId":"1965002819291451392","messageType":"1","templateId":"1965001881575100416","accountConfigId":""}]}', 'SysConfig', NULL, '2025-10-23 16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751082841592299729', NULL, 'duration', '60', 'SysConfig', NULL, '2025-10-23 16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751082841592299730', NULL, 'orgNotCheck', '1', 'SysConfig', NULL, '2025-10-23 16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751082841592299731', NULL, 'sysPositionName', '默认岗位', 'SysConfig', NULL, '2025-10-23 16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751082841592299732', NULL, 'updateCycle', '1', 'SysConfig', NULL, '2025-10-23 16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751082841592299733', NULL, 'lockTime', '1', 'SysConfig', NULL, '2025-10-23 16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751082841592299734', NULL, 'passwordIsUpdatedRegularly', '0', 'SysConfig', NULL, '2025-10-23 16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751082841592299735', NULL, 'openAccountMsgConfig', '{"on":0,"msgId":"742751625331948229","msgName":"申请租户验证码","templateJson":[{"id":"742751625487137477","toUser":null,"paramJson":[{"field":"@appName","fieldName":"应用名称","relationField":null,"id":null,"isSubTable":false,"msgTemplateId":"742751625487137477"}],"msgTemplateName":"申请租户验证码","sendConfigId":"742751625331948229","messageType":"短信","templateId":"742741634634037957","accountConfigId":"742738850631203525"}]}', 'SysConfig', NULL, '2025-10-23 16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751082841592299736', NULL, 'passwordLengthMin', '1', 'SysConfig', NULL, '2025-10-23 16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751082841592299737', NULL, 'disableOldPassword', '0', 'SysConfig', NULL, '2025-10-23 16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751082841592299738', NULL, 'includeUppercaseLetters', '1', 'SysConfig', NULL, '2025-10-23 16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751082841592299739', NULL, 'positionLevel', '9', 'SysConfig', NULL, '2025-10-23 16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751082841592299740', NULL, 'flowTodo', '0', 'SysConfig', NULL, '2025-10-23 16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751082841592299741', NULL, 'newUserDefaultPassword', '0000', 'SysConfig', NULL, '2025-10-23 16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751082841592299742', NULL, 'proxyScope', '1', 'SysConfig', NULL, '2025-10-23 16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751082841592299743', NULL, 'updateInAdvance', '1', 'SysConfig', NULL, '2025-10-23 16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751082841592299744', NULL, 'enableVerificationCode', '0', 'SysConfig', NULL, '2025-10-23 16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751082841592299745', NULL, 'tokenTimeout', '900', 'SysConfig', NULL, '2025-10-23 16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751082841592299746', NULL, 'whiteListIp', '192.168.0.1,192.168.0.2,192.168.0.3,192.168.0.4,192.168.0.5,192.168.0.6,192.168.20.116,192.168.20.128,192.168.20.119', 'SysConfig', NULL, '2025-10-23 16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751082841592299747', NULL, 'whitelistSwitch', '0', 'SysConfig', NULL, '2025-10-23 16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751082841592299748', NULL, 'passwordErrorsNumber', '3', 'SysConfig', NULL, '2025-10-23 16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751082841592299749', NULL, 'verificationCodeNumber', '3', 'SysConfig', NULL, '2025-10-23 16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751082841592299750', NULL, 'addSignLevel', '1', 'SysConfig', NULL, '2025-10-23 16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751082841592299751', NULL, 'approvedTenantMsgConfig', '{"on":0,"msgId":"741937530668061445","msgName":"应用审核拒绝提醒","templateJson":[{"id":"741937530710004485","toUser":null,"paramJson":[],"msgTemplateName":"应用审核通过提醒","sendConfigId":"741937530668061445","messageType":"1","templateId":"1965001881575100416","accountConfigId":""}]}', 'SysConfig', NULL, '2025-10-23 16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751082841592299752', NULL, 'lastLoginTime', '1', 'SysConfig', NULL, '2025-10-23 16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751082841592299753', NULL, 'defaultView', 'dayGridMonth', 'SysConfig', NULL, '2025-10-23 16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751082841592299754', NULL, 'includeLowercaseLetters', '1', 'SysConfig', NULL, '2025-10-23 16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751082841592299755', NULL, 'firstDay', '0', 'SysConfig', NULL, '2025-10-23 16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751082841592299756', NULL, 'disableTheNumberOfOldPasswords', '3', 'SysConfig', NULL, '2025-10-23 16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751082841592299757', NULL, 'containsCharacters', '1', 'SysConfig', NULL, '2025-10-23 16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751082841592299758', NULL, 'singleLogin', '2', 'SysConfig', NULL, '2025-10-23 16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751082841592299759', NULL, 'showLunarCalendar', 'false', 'SysConfig', NULL, '2025-10-23 16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751082841592299760', NULL, 'delegateAck', '0', 'SysConfig', NULL, '2025-10-23 16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751082841592299761', NULL, 'sysTheme', '1', 'SysConfig', NULL, '2025-10-23 16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751082841592299762', NULL, 'flowSign', '0', 'SysConfig', NULL, '2025-10-23 16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751082841592299763', NULL, 'proxyAck', '0', 'SysConfig', NULL, '2025-10-23 16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark) VALUES ('751082841592299764', NULL, 'rejectTenantMsgConfig', '{"on":0,"msgId":"741980230763156229","msgName":"应用审核通过提醒2432432","templateJson":[{"id":"1972231842178404352","toUser":null,"paramJson":[],"msgTemplateName":"应用审核通过提醒","sendConfigId":"741980230763156229","messageType":"1","templateId":"1965001881575100416","accountConfigId":""},{"id":"1972231842216153088","toUser":null,"paramJson":[],"msgTemplateName":"短信验证码自定义","sendConfigId":"741980230763156229","messageType":"3","templateId":"741937313159844613","accountConfigId":"739817161899378757"}]}', 'SysConfig', NULL, '2025-10-23 16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);

INSERT INTO base_tenant (f_id, f_en_code, f_company_name, f_description, f_sort_code, f_enabled_mark, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_mark, f_delete_time, f_delete_user_id, f_is_main, f_user_id, f_mobile, f_user_name, f_start_time, f_end_time) VALUES ('728637470207422468', 'defaulttenant', '主租户', '', 0, 1, '2025-08-22 16:03:36', '349057407209541', '2025-08-22 16:03:41', '349057407209541', NULL, NULL, NULL, 1, '349057407209541', '15563956587', '李白', '2025-08-09 11:34:38', '2025-12-09 11:34:38');

INSERT INTO base_user (f_id, f_full_name, f_account, f_mobile, f_email, f_head_icon, f_enabled_mark, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id, f_is_administrator, f_sort_code, f_password, f_secretkey, f_first_log_time, f_first_log_ip, f_prev_log_time, f_prev_log_ip, f_last_log_time, f_last_log_ip, f_log_success_count, f_log_error_count, f_change_password_date, f_lock_mark, f_unlock_time, f_preference_json) VALUES ('349057407209541', '管理员', 'admin', '18588888888', '555555@163.com', '207.jpg', 1, NULL, NULL, '2025-10-21 17:11:54', '349057407209541', NULL, NULL, NULL, '0', 1, NULL, '045cbd671a8d67d2110a0b6098025551', '26916bdf390242c9b0ac7ec1442a329e', '2025-08-20 14:59:16', '127.0.0.1', '2025-10-23 16:57:48', '127.0.0.1', '2025-10-23 16:57:48', '127.0.0.1', 291, 0, '2025-09-30 14:21:51', NULL, NULL, '{"app":{"colorGrayMode":false,"colorWeakMode":false},"theme":{"bgType":"","builtinType":"default","colorPrimary":"hsl(209 100% 55%)","mode":"light","semiDarkHeader":false,"semiDarkSidebar":false},"transition":{"enable":true,"loading":true,"name":"fade-slide","progress":true},"tabbar":{"draggable":true,"enable":true,"keepAlive":false,"maxCount":0,"middleClickToClose":false,"showIcon":true,"styleType":"chrome","wheelable":true},"widget":{"fullscreen":true,"globalSearch":true,"languageToggle":true,"lockScreen":true,"notification":true,"refresh":true,"sidebarToggle":true}}');

