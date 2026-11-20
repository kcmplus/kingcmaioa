CREATE TABLE base_app_protocols (
  f_id VARCHAR(50) NOT NULL, 
  f_app_id VARCHAR(50), 
  f_protocol VARCHAR(50), 
  f_config_data TEXT, 
  f_creator_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_creator_user_id VARCHAR(50), 
  f_last_modify_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_last_modify_user_id VARCHAR(50), 
  f_delete_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_delete_user_id VARCHAR(50), 
  f_delete_mark INTEGER, 
  f_tenant_id VARCHAR(50),
   PRIMARY KEY (f_id)
);
COMMENT ON TABLE base_app_protocols IS '协议配置';
COMMENT ON COLUMN base_app_protocols.f_id IS '主键';
COMMENT ON COLUMN base_app_protocols.f_app_id IS '应用id';
COMMENT ON COLUMN base_app_protocols.f_protocol IS '协议类型(OIDC,OAuth2.0)';
COMMENT ON COLUMN base_app_protocols.f_config_data IS '协议内容';
COMMENT ON COLUMN base_app_protocols.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_app_protocols.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_app_protocols.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_app_protocols.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_app_protocols.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_app_protocols.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_app_protocols.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_app_protocols.f_tenant_id IS '租户主键';

CREATE TABLE base_app_resources (
  f_id VARCHAR(50) NOT NULL, 
  f_app_id VARCHAR(50), 
  f_resource_id VARCHAR(50), 
  f_status INTEGER, 
  f_creator_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_creator_user_id VARCHAR(50), 
  f_last_modify_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_last_modify_user_id VARCHAR(50), 
  f_delete_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_delete_user_id VARCHAR(50), 
  f_delete_mark INTEGER, 
  f_tenant_id VARCHAR(50),
   PRIMARY KEY (f_id)
);
COMMENT ON TABLE base_app_resources IS '应用资源关联表';
COMMENT ON COLUMN base_app_resources.f_id IS '主键';
COMMENT ON COLUMN base_app_resources.f_app_id IS '应用id';
COMMENT ON COLUMN base_app_resources.f_resource_id IS '资源id';
COMMENT ON COLUMN base_app_resources.f_status IS '审核状态(0-待审核，1-已通过，2-已拒绝)';
COMMENT ON COLUMN base_app_resources.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_app_resources.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_app_resources.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_app_resources.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_app_resources.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_app_resources.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_app_resources.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_app_resources.f_tenant_id IS '租户主键';

CREATE TABLE base_app_rule (
  f_id VARCHAR(50) NOT NULL, 
  f_app_id VARCHAR(50), 
  f_rule_json VARCHAR(1000), 
  f_creator_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_creator_user_id VARCHAR(50), 
  f_last_modify_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_last_modify_user_id VARCHAR(50), 
  f_delete_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_delete_user_id VARCHAR(50), 
  f_delete_mark INTEGER, 
  f_tenant_id VARCHAR(50),
   PRIMARY KEY (f_id)
);
COMMENT ON TABLE base_app_rule IS '应用同步规则';
COMMENT ON COLUMN base_app_rule.f_id IS '主键';
COMMENT ON COLUMN base_app_rule.f_app_id IS '应用id';
COMMENT ON COLUMN base_app_rule.f_rule_json IS '规则json';
COMMENT ON COLUMN base_app_rule.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_app_rule.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_app_rule.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_app_rule.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_app_rule.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_app_rule.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_app_rule.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_app_rule.f_tenant_id IS '租户主键';

CREATE TABLE base_app_user_relation (
  f_id VARCHAR(50) NOT NULL, 
  f_user_id VARCHAR(50), 
  f_app_id VARCHAR(50), 
  f_app_user_id VARCHAR(50), 
  f_creator_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_creator_user_id VARCHAR(50), 
  f_last_modify_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_last_modify_user_id VARCHAR(50), 
  f_delete_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_delete_user_id VARCHAR(50), 
  f_delete_mark INTEGER, 
  f_tenant_id VARCHAR(50),
   PRIMARY KEY (f_id)
);
COMMENT ON TABLE base_app_user_relation IS '身份关联';
COMMENT ON COLUMN base_app_user_relation.f_id IS '主键';
COMMENT ON COLUMN base_app_user_relation.f_user_id IS '系统用户id';
COMMENT ON COLUMN base_app_user_relation.f_app_id IS '应用id';
COMMENT ON COLUMN base_app_user_relation.f_app_user_id IS '应用用户id';
COMMENT ON COLUMN base_app_user_relation.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_app_user_relation.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_app_user_relation.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_app_user_relation.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_app_user_relation.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_app_user_relation.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_app_user_relation.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_app_user_relation.f_tenant_id IS '租户主键';

CREATE TABLE base_app_users (
  f_id VARCHAR(50) NOT NULL, 
  f_app_id VARCHAR(50), 
  f_account VARCHAR(50), 
  f_full_name VARCHAR(50), 
  f_phone VARCHAR(50), 
  f_email VARCHAR(50), 
  f_open_id VARCHAR(50), 
  f_approval INTEGER DEFAULT 0, 
  f_approval_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_creator_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_creator_user_id VARCHAR(50), 
  f_last_modify_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_last_modify_user_id VARCHAR(50), 
  f_delete_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_delete_user_id VARCHAR(50), 
  f_delete_mark INTEGER, 
  f_tenant_id VARCHAR(50),
   PRIMARY KEY (f_id)
);
COMMENT ON TABLE base_app_users IS '应用成员';
COMMENT ON COLUMN base_app_users.f_id IS '主键';
COMMENT ON COLUMN base_app_users.f_app_id IS '应用id';
COMMENT ON COLUMN base_app_users.f_account IS '账号';
COMMENT ON COLUMN base_app_users.f_full_name IS '姓名';
COMMENT ON COLUMN base_app_users.f_phone IS '手机号';
COMMENT ON COLUMN base_app_users.f_email IS '邮箱';
COMMENT ON COLUMN base_app_users.f_open_id IS 'openId';
COMMENT ON COLUMN base_app_users.f_approval IS '是否授权(0-未授权，1-已授权)';
COMMENT ON COLUMN base_app_users.f_approval_time IS '授权时间';
COMMENT ON COLUMN base_app_users.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_app_users.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_app_users.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_app_users.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_app_users.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_app_users.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_app_users.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_app_users.f_tenant_id IS '租户主键';

CREATE TABLE base_app_visit (
  f_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_app_id VARCHAR(50), 
  f_creator_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_creator_user_id VARCHAR(50), 
  f_last_modify_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_last_modify_user_id VARCHAR(50), 
  f_delete_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_delete_user_id VARCHAR(50), 
  f_delete_mark INTEGER, 
  f_tenant_id VARCHAR(50), 
  f_sort_code BIGINT,
   PRIMARY KEY (f_id)
);
COMMENT ON TABLE base_app_visit IS '应用访问次数';
COMMENT ON COLUMN base_app_visit.f_id IS '自然主键';
COMMENT ON COLUMN base_app_visit.f_app_id IS '应用id';
COMMENT ON COLUMN base_app_visit.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_app_visit.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_app_visit.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_app_visit.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_app_visit.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_app_visit.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_app_visit.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_app_visit.f_tenant_id IS '租户主键';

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
  f_tenant_id VARCHAR(50),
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
COMMENT ON COLUMN base_authorize.f_tenant_id IS '租户主键';

CREATE TABLE base_home_data (
  f_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_key VARCHAR(50), 
  f_value TEXT, 
  f_creator_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_creator_user_id VARCHAR(50), 
  f_last_modify_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_last_modify_user_id VARCHAR(50), 
  f_delete_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_delete_user_id VARCHAR(50), 
  f_delete_mark INTEGER, 
  f_tenant_id VARCHAR(50), 
  f_sort_code BIGINT,
   PRIMARY KEY (f_id)
);
COMMENT ON TABLE base_home_data IS '首页数据';
COMMENT ON COLUMN base_home_data.f_id IS '自然主键';
COMMENT ON COLUMN base_home_data.f_key IS '键';
COMMENT ON COLUMN base_home_data.f_value IS '值';
COMMENT ON COLUMN base_home_data.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_home_data.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_home_data.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_home_data.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_home_data.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_home_data.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_home_data.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_home_data.f_tenant_id IS '租户主键';
COMMENT ON COLUMN base_home_data.f_sort_code IS '排序';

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
  f_tenant_id VARCHAR(50), 
  f_system_type VARCHAR(255),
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
COMMENT ON COLUMN base_message.f_tenant_id IS '租户主键';
COMMENT ON COLUMN base_message.f_system_type IS '系统分类(0-通用,1-管理系统,2-开放平台,3-服务系统)';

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
  f_tenant_id VARCHAR(50),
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
COMMENT ON COLUMN base_module.f_tenant_id IS '租户主键';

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
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_smtp_server VARCHAR(50), 
  f_smtp_port INTEGER, 
  f_smtp_user VARCHAR(50), 
  f_smtp_password VARCHAR(50), 
  f_ssl_link INTEGER, 
  f_addressor_name VARCHAR(50), 
  f_enterprise_id VARCHAR(255), 
  f_agent_id VARCHAR(255), 
  f_webhook_type VARCHAR(255), 
  f_webhook_address VARCHAR(255), 
  f_approve_type VARCHAR(255), 
  f_bearer VARCHAR(255), 
  f_user_name VARCHAR(255), 
  f_password VARCHAR(255),
   PRIMARY KEY (f_id, f_tenant_id)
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
COMMENT ON COLUMN base_msg_account.f_tenant_id IS '租户id';
COMMENT ON COLUMN base_msg_account.f_smtp_server IS 'SMTP服务器';
COMMENT ON COLUMN base_msg_account.f_smtp_port IS 'SMTP端口';
COMMENT ON COLUMN base_msg_account.f_smtp_user IS 'SMTP用户';
COMMENT ON COLUMN base_msg_account.f_smtp_password IS 'SMTP密码';
COMMENT ON COLUMN base_msg_account.f_ssl_link IS 'SSL安全链接';
COMMENT ON COLUMN base_msg_account.f_addressor_name IS '发件人昵称';

CREATE TABLE base_msg_monitor (
  f_id VARCHAR(50) NOT NULL, 
  f_account_id VARCHAR(50), 
  f_account_name VARCHAR(50), 
  f_account_code VARCHAR(50), 
  f_message_type VARCHAR(50), 
  f_message_source VARCHAR(50), 
  f_send_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_message_template_id VARCHAR(50), 
  f_title VARCHAR(200), 
  f_receive_user TEXT, 
  f_content TEXT, 
  f_sort_code BIGINT, 
  f_creator_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_creator_user_id VARCHAR(50), 
  f_last_modify_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_last_modify_user_id VARCHAR(50), 
  f_delete_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_delete_user_id VARCHAR(50), 
  f_delete_mark INTEGER, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE base_msg_monitor IS '消息监控表';
COMMENT ON COLUMN base_msg_monitor.f_id IS '主键id';
COMMENT ON COLUMN base_msg_monitor.f_account_id IS '账号id';
COMMENT ON COLUMN base_msg_monitor.f_account_name IS '账号名称';
COMMENT ON COLUMN base_msg_monitor.f_account_code IS '账号编码';
COMMENT ON COLUMN base_msg_monitor.f_message_type IS '消息类型';
COMMENT ON COLUMN base_msg_monitor.f_message_source IS '消息来源';
COMMENT ON COLUMN base_msg_monitor.f_send_time IS '发送时间';
COMMENT ON COLUMN base_msg_monitor.f_message_template_id IS '消息模板id';
COMMENT ON COLUMN base_msg_monitor.f_title IS '标题';
COMMENT ON COLUMN base_msg_monitor.f_receive_user IS '接收人';
COMMENT ON COLUMN base_msg_monitor.f_content IS '内容';
COMMENT ON COLUMN base_msg_monitor.f_sort_code IS '排序';
COMMENT ON COLUMN base_msg_monitor.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_msg_monitor.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_msg_monitor.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_msg_monitor.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_msg_monitor.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_msg_monitor.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_msg_monitor.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_msg_monitor.f_tenant_id IS '租户id';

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
  f_tenant_id VARCHAR(255),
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
  f_tenant_id VARCHAR(50),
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
COMMENT ON COLUMN base_msg_send_template.f_tenant_id IS '租户主键';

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
  f_tenant_id VARCHAR(50),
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
COMMENT ON COLUMN base_msg_sms_field.f_tenant_id IS '租户主键';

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
  f_tenant_id VARCHAR(50),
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
COMMENT ON COLUMN base_msg_template.f_tenant_id IS '租户主键';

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
COMMENT ON COLUMN base_msg_template_param.f_tenant_id IS '租户主键';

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
  f_tenant_id VARCHAR(50),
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
COMMENT ON COLUMN base_role.f_tenant_id IS '租户主键';

CREATE TABLE base_socials_config (
  f_id VARCHAR(50) NOT NULL, 
  f_provider VARCHAR(50), 
  f_name VARCHAR(50), 
  f_since VARCHAR(50), 
  f_icon VARCHAR(50), 
  f_logo VARCHAR(50), 
  f_client_id VARCHAR(50), 
  f_client_secret VARCHAR(100), 
  f_agent_id VARCHAR(50), 
  f_create_fields VARCHAR(255), 
  f_sort_code BIGINT, 
  f_creator_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_creator_user_id VARCHAR(50), 
  f_last_modify_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_last_modify_user_id VARCHAR(50), 
  f_delete_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_delete_user_id VARCHAR(50), 
  f_delete_mark INTEGER, 
  f_tenant_id VARCHAR(50), 
  f_description VARCHAR(500), 
  f_enabled_mark INTEGER,
   PRIMARY KEY (f_id)
);
COMMENT ON TABLE base_socials_config IS '社交服务';
COMMENT ON COLUMN base_socials_config.f_id IS '主键';
COMMENT ON COLUMN base_socials_config.f_provider IS '平台编码';
COMMENT ON COLUMN base_socials_config.f_name IS '平台名称';
COMMENT ON COLUMN base_socials_config.f_since IS '版本';
COMMENT ON COLUMN base_socials_config.f_icon IS 'icon';
COMMENT ON COLUMN base_socials_config.f_logo IS 'logo';
COMMENT ON COLUMN base_socials_config.f_client_id IS '应用id';
COMMENT ON COLUMN base_socials_config.f_client_secret IS '应用秘钥';
COMMENT ON COLUMN base_socials_config.f_agent_id IS '企业ID';
COMMENT ON COLUMN base_socials_config.f_create_fields IS '创建字段';
COMMENT ON COLUMN base_socials_config.f_sort_code IS '排序码';
COMMENT ON COLUMN base_socials_config.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_socials_config.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_socials_config.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_socials_config.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_socials_config.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_socials_config.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_socials_config.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_socials_config.f_tenant_id IS '租户主键';
COMMENT ON COLUMN base_socials_config.f_description IS '应用描述';
COMMENT ON COLUMN base_socials_config.f_enabled_mark IS '有效标志(0-禁用，1-启用)';

CREATE TABLE base_socials_users (
  f_id VARCHAR(50) NOT NULL, 
  f_user_id VARCHAR(50), 
  f_social_type VARCHAR(50), 
  f_social_id VARCHAR(100), 
  f_social_name VARCHAR(100), 
  f_sort_code BIGINT, 
  f_creator_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_creator_user_id VARCHAR(50), 
  f_last_modify_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_last_modify_user_id VARCHAR(50), 
  f_delete_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_delete_user_id VARCHAR(50), 
  f_delete_mark INTEGER, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE base_socials_users IS '第三方绑定用户表';
COMMENT ON COLUMN base_socials_users.f_id IS '自然主键';
COMMENT ON COLUMN base_socials_users.f_user_id IS '用户id';
COMMENT ON COLUMN base_socials_users.f_social_type IS '第三方类型';
COMMENT ON COLUMN base_socials_users.f_social_id IS '第三方账号id';
COMMENT ON COLUMN base_socials_users.f_social_name IS '第三方账号';
COMMENT ON COLUMN base_socials_users.f_sort_code IS '排序';
COMMENT ON COLUMN base_socials_users.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_socials_users.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_socials_users.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_socials_users.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_socials_users.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_socials_users.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_socials_users.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_socials_users.f_tenant_id IS '租户id';

CREATE TABLE base_sso_app (
  f_id VARCHAR(50) NOT NULL, 
  f_full_name VARCHAR(50), 
  f_icon VARCHAR(255), 
  f_app_id VARCHAR(50), 
  f_app_secret VARCHAR(50), 
  f_identifier VARCHAR(255), 
  f_redirect_uris TEXT, 
  f_logout_redirect_uris TEXT, 
  f_init_login_url VARCHAR(255), 
  f_status INTEGER, 
  f_source_type INTEGER, 
  f_default_protocol VARCHAR(50), 
  f_user_syn_url VARCHAR(255), 
  f_user_auth_url VARCHAR(255), 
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
  f_tenant_id VARCHAR(50),
   PRIMARY KEY (f_id)
);
COMMENT ON TABLE base_sso_app IS '应用';
COMMENT ON COLUMN base_sso_app.f_id IS '主键';
COMMENT ON COLUMN base_sso_app.f_full_name IS '应用名称';
COMMENT ON COLUMN base_sso_app.f_icon IS '应用LOGO';
COMMENT ON COLUMN base_sso_app.f_app_id IS 'APP ID';
COMMENT ON COLUMN base_sso_app.f_app_secret IS 'APP SECRET';
COMMENT ON COLUMN base_sso_app.f_identifier IS '认证地址';
COMMENT ON COLUMN base_sso_app.f_redirect_uris IS '登录回调URL';
COMMENT ON COLUMN base_sso_app.f_logout_redirect_uris IS '登出回调URL';
COMMENT ON COLUMN base_sso_app.f_init_login_url IS '发起登录URL';
COMMENT ON COLUMN base_sso_app.f_status IS '审批状态(0-待审核，1-已通过，2-已拒绝，3-已取消)';
COMMENT ON COLUMN base_sso_app.f_source_type IS '申请来源(0-内部，1-开放平台)';
COMMENT ON COLUMN base_sso_app.f_default_protocol IS '默认协议';
COMMENT ON COLUMN base_sso_app.f_user_syn_url IS '用户同步URL';
COMMENT ON COLUMN base_sso_app.f_user_auth_url IS '用户验证URL';
COMMENT ON COLUMN base_sso_app.f_sort_code IS '排序码';
COMMENT ON COLUMN base_sso_app.f_description IS '应用描述';
COMMENT ON COLUMN base_sso_app.f_enabled_mark IS '有效标志(0-禁用，1-启用)';
COMMENT ON COLUMN base_sso_app.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_sso_app.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_sso_app.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_sso_app.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_sso_app.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_sso_app.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_sso_app.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_sso_app.f_tenant_id IS '租户主键';

CREATE TABLE base_sso_record (
  f_id VARCHAR(50) NOT NULL, 
  f_type INTEGER, 
  f_object_id VARCHAR(50), 
  f_status_type INTEGER, 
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
  f_handle_user VARCHAR(50), 
  f_handle_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_handle_opinion VARCHAR(500), 
  f_files TEXT, 
  f_form_data TEXT, 
  f_tenant_id VARCHAR(50),
   PRIMARY KEY (f_id)
);
COMMENT ON TABLE base_sso_record IS '审批记录表';
COMMENT ON COLUMN base_sso_record.f_id IS '主键';
COMMENT ON COLUMN base_sso_record.f_type IS '审核类型(0-应用，1-资源)';
COMMENT ON COLUMN base_sso_record.f_object_id IS '数据id';
COMMENT ON COLUMN base_sso_record.f_status_type IS '意见类型(0-待审核，1-已通过，2-已拒绝，3-已取消)';
COMMENT ON COLUMN base_sso_record.f_sort_code IS '排序码';
COMMENT ON COLUMN base_sso_record.f_description IS '描述或说明';
COMMENT ON COLUMN base_sso_record.f_enabled_mark IS '有效标志(0-禁用，1-启用)';
COMMENT ON COLUMN base_sso_record.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_sso_record.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_sso_record.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_sso_record.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_sso_record.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_sso_record.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_sso_record.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_sso_record.f_handle_user IS '处理人员(申请人员)';
COMMENT ON COLUMN base_sso_record.f_handle_time IS '处理时间(申请时间)';
COMMENT ON COLUMN base_sso_record.f_handle_opinion IS '处理意见(申请原因)';
COMMENT ON COLUMN base_sso_record.f_files IS '文件列表';
COMMENT ON COLUMN base_sso_record.f_form_data IS '表单记录';
COMMENT ON COLUMN base_sso_record.f_tenant_id IS '租户主键';

CREATE TABLE base_sso_resource (
  f_id VARCHAR(50) NOT NULL, 
  f_en_code VARCHAR(50), 
  f_description VARCHAR(500), 
  f_res_level INTEGER, 
  f_auth_tip VARCHAR(500), 
  f_creator_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_creator_user_id VARCHAR(50), 
  f_last_modify_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_last_modify_user_id VARCHAR(50), 
  f_delete_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_delete_user_id VARCHAR(50), 
  f_delete_mark INTEGER, 
  f_tenant_id VARCHAR(50),
   PRIMARY KEY (f_id)
);
COMMENT ON TABLE base_sso_resource IS '资源管理';
COMMENT ON COLUMN base_sso_resource.f_id IS '主键';
COMMENT ON COLUMN base_sso_resource.f_en_code IS '资源编码';
COMMENT ON COLUMN base_sso_resource.f_description IS '资源描述';
COMMENT ON COLUMN base_sso_resource.f_res_level IS '资源等级(0-公开，1-一般，2-敏感)';
COMMENT ON COLUMN base_sso_resource.f_auth_tip IS '授权提示语';
COMMENT ON COLUMN base_sso_resource.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_sso_resource.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_sso_resource.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_sso_resource.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_sso_resource.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_sso_resource.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_sso_resource.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_sso_resource.f_tenant_id IS '租户主键';

CREATE TABLE base_sys_config (
  f_id VARCHAR(50) DEFAULT '0' NOT NULL, 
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
  f_tenant_id VARCHAR(50),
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
COMMENT ON COLUMN base_sys_config.f_tenant_id IS '租户主键';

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
  f_tenant_id VARCHAR(50), 
  f_app_id VARCHAR(50),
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
COMMENT ON COLUMN base_sys_log.f_tenant_id IS '租户主键';
COMMENT ON COLUMN base_sys_log.f_app_id IS '应用id';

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
  f_description VARCHAR(255),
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
COMMENT ON COLUMN base_user.f_description IS '描述';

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
  f_tenant_id VARCHAR(50),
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
COMMENT ON COLUMN base_user_old_password.f_tenant_id IS '租户主键';

CREATE INDEX i_ba_foi ON base_authorize(f_object_id);

CREATE INDEX i_bsl_ft_frm_fru_fct ON base_sys_log(f_type, f_request_method, f_request_url, f_creator_time);

INSERT INTO base_app_protocols (f_id, f_app_id, f_protocol, f_config_data, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('768086197066011141', '768085549729714693', 'oidc', '{"grantTypes":["authorization_code"],"responseTypes":["code","code-id_token","id_token"],"idTokenSigned":"RS256","tokenObtain":"client_secret_post","tokenIntrospection":"client_secret_post","tokenRevocation":"client_secret_post","authorizationCodeExpire":5,"idTokenExpire":5,"accessTokenExpire":1440,"refreshTokenExpire":5,"rotateRefreshToken":1,"rotateRefreshTokenExpire":1,"skipImplicitRules":1,"rsaKey":"{\"privateKey\":\"MIIEvgIBADANBgkqhkiG9w0BAQEFAASCBKgwggSkAgEAAoIBAQC/jw9XImUcWte4vU9nJtu6NT0LiCgAzXPEzTXBKPC7Y8IgPSSWuM+GHI54X7hJqbpq6/KVXzVRdYtCUIFouPNUKt+IAPAV9FXZRKas9Q0rYyYjNm0XCS7WBhIeakj0hOYLnvxCKnYUCCffEOdjKq9C6ZK6MWVLO/0amKEJTjdQux3oy9JOSUy+PytXTQaHsqT0Tq2rR9pJRgFOnaCgcHQmyuvMiuchtl+DxMp8EcgNBLDN2fnrAB+x39/5CXpqfCbOdHE5fd8T/wgtbJghqusjhcf9MMU0RQJpCwB/62vF+sj2W2xGL3INLJxmIVJR3xp9oH3Pnr/tvkxld9DBP445AgMBAAECggEAHYhI+WpGU9eGhAb9n53MSNot2eIJJsyF8Vyg0bGF4aH42v8KLcl6xwaOiWzabNLjuFm9eb1mqzMXv+bI+LPw4bRFZ4KbgQr9FETC/I3AFMURq2KX8XH7PEhN0U4aBsaZb8e4RNwmfaKfQQLqZW2+fO6lLhrw7qcmN4w54YUjPokB9+mksSkIRiRjEUPb6OGp2kkYxlw2iukf5VKilOBhRG2/ndKa5X/Zngbt1Ee26vTYRVya5L5mekg6xSmWNYnGCwCsHHOp3kCAJ+xw/CbvlT0iLjw62Z2fbD2LCt4oQKtfH312dDFvOW8JAOKJlWBuFhNOlSMFs9qIF9xD6bBPnQKBgQDzL6jwDSwwjeFk2clWQReH6efNqpzNsaMQayRQiJVr+F9bbAjX2iYrcZZuWqmMIuEHIHbgnAVI7dCwCn8yrGJFF1pZ23wVFWeFfvtnf0Y/jRiRS9TQZ9MCL6j63gsSeySv1N5YtWjaGPlWT8BG31IvAJlakBQJar40s7lT2Ds6NQKBgQDJpv+WJyZvk0jiy1oX34uYSB44Ie+lRU47L0giy+O4DRn4j7sYJra7XJn1J7VrKF3x8jsxWDhvKGBdtl8SLt1K0B+Kzm1cxK5Kd3II5aPWCrfykiinGZJ9Cc6VnOFAZYt6sEe2JmG0BkJTXBl314TBhG3U1mpa69Bqb3jaxdSkdQKBgQDvGrw7EmiRcN7dXvkD8solG0mMQSUdZXwT55R0DmcEGtf/NpDXUqlW677h0AiGPcENVdEsdJsJorIedKOt+ipBDn4KfbBZtorrife8Qjqav6sZKPsc0gh5TM0TpAA08pkWvPDFPdDTJ9z4DT/bLzZJ+ofNsH3S6H4NqWwd0SwixQKBgCBWpbpgwOs3xYKJdgNKGErtldsOpi3s9WTMalcaN4S2pSmVcz2mR7u4WABWw+NRb+9zF0cMjNBWu02MB6cU2Ow8gDJ0dFliOUk76o++tA2JXoKKKfbSRQnEXtrjc8QuBLZCOt3dPeHu9wgDRxpO971JDYwKbrfyBVRsWAdNnpJZAoGBAKVmauFz1cwFmoQ+/fqozmUr0TWfg/QQ8MNnhyblW9uq56qxCGhorw3khhD2Fzh276uGd1RSNfttPYXf6PAHQcfwGqbJRQGi/qsxAaxYxuGHE/8nXHc+44mPUe7MzajCeOxckmFhcDkSG1s9gxlym3jGWek+DTsao1X0cozYpp1F\",\"publicKey\":\"MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAv48PVyJlHFrXuL1PZybbujU9C4goAM1zxM01wSjwu2PCID0klrjPhhyOeF+4Sam6auvylV81UXWLQlCBaLjzVCrfiADwFfRV2USmrPUNK2MmIzZtFwku1gYSHmpI9ITmC578Qip2FAgn3xDnYyqvQumSujFlSzv9GpihCU43ULsd6MvSTklMvj8rV00Gh7Kk9E6tq0faSUYBTp2goHB0JsrrzIrnIbZfg8TKfBHIDQSwzdn56wAfsd/f+Ql6anwmznRxOX3fE/8ILWyYIarrI4XH/TDFNEUCaQsAf+trxfrI9ltsRi9yDSycZiFSUd8afaB9z56/7b5MZXfQwT+OOQIDAQAB\"}"}', '2025-12-09 14:40:22', '349057407209541', '2025-12-09 16:57:27', '349057407209541', NULL, NULL, NULL, '0');
INSERT INTO base_app_protocols (f_id, f_app_id, f_protocol, f_config_data, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('768086197066011142', '768085549729714693', 'oauth2', '{"grantTypes":["authorization_code"],"tokenIntrospection":"client_secret_post","tokenRevocation":"client_secret_post"}', '2025-12-09 14:40:22', '349057407209541', '2025-12-09 16:57:27', '349057407209541', NULL, NULL, NULL, '0');
INSERT INTO base_app_protocols (f_id, f_app_id, f_protocol, f_config_data, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('784332032875432517', '784331251619203653', 'oidc', '{"grantTypes":["authorization_code"],"responseTypes":["code"],"idTokenSigned":"HS256","tokenObtain":"client_secret_post","tokenIntrospection":"client_secret_post","tokenRevocation":"client_secret_post","rotateRefreshToken":0,"rotateRefreshTokenExpire":0,"skipImplicitRules":0,"authorizationCodeExpire":5,"idTokenExpire":5,"accessTokenExpire":5,"refreshTokenExpire":5,"rsaKey":"{\"privateKey\":\"MIIEvQIBADANBgkqhkiG9w0BAQEFAASCBKcwggSjAgEAAoIBAQCvrMQ+vjwdJmi9dqmNYnHrESNeHlccu1xBYMK9et7HTEFwFcuPFGd5vzTSzTiC7qiqpyavuKBfgDad481uCe9pFwFqsH2fCaqm4bzgDUTzJYEyQQ1LkjnuSze/wxy2vIQ3QaCrgILexUgiobdXZN5QTCt3TT3X37pezZ9pjG07hFnvLZUdzgXr2tNEcJRm/kRtCv7VW6Tg5m4ebWHO9UkZG4bhjWn6CXGwKZnMMk0neXobyIMsU/qwl1sPIWjB7q+L6vW4ZWzBywYr7z6OmFSolTC98CROGFC6acOn9F9pwFMtvVr6xXBXmIy4HxpphFVX2MXSmuGuPaNU2gxXaojVAgMBAAECggEAU5Zh3fTIR5px9cxTSpmP2KhT6sGG833WnKj8oAmpnKyU6k8EhzTPM2eeK7tH60zBZkmYJ74yWJ553lB4+6Wwi5FNtET70MNZtoPsSbMmnoa23YGEYPPXqqGRiiW9MNmsE1qfp1rDaln2Q7wsr2GoQg6sE9zl0yR52gf+lMsjYlCB2/PEK6RoTHn44hdj9QsW5y07X7oxZ4iN8SXK+2cNRFfvkAH/s6lMTnnqRZZVqZcreiAXI8LGjW0MxKvg6NUw39CCKGMtO8HMNRfsbg0CxrIjQSj+hUPs/eSBZ8FYaWcAVvFR843uH1FdlbSwkWED7we6nHL0/qUQXyoUm5L01QKBgQDFEyNv7pVILYFawgBnJZANg20cXC5NiCvcMNla9NSz3KS6G9DOoUG9tIkokbZpE8FrZryAJiSLKKFqyNum8+76/pn1HPvGzpa86uDpqadIv6B5Ea9dsSt4hrTuCaXiwe37EGXlVR82ag0Km0fS8AY3ksA7PUuBZIaY4rTBqR0vzwKBgQDkM5kdTMV+yxSSo+HBl2BfoUfkjPtzS1j0N0DcyNI3gQEds//YiSasB5gxl3oynFYZlR+St9Ev1t/pHjZolclxNWelCb0gZ6xxMdnJLvr5LZbCTUYsEsU022ZbPnHzd4u6MfeKGSSZbZxY0Vn1FzXxcAwS6ytsMfS4KtmLKXMiGwKBgQCwmLjNqabd+eELWgMQawmOAnJ40mWvllFvS9rJ9dDQp+x41Uokjz4g57FsyD4EJO7S9kn+L6/Zf3w9+2VRUw+YnSOLEQDRIvjSq0sGN7+uogED3IQf2g5RP6zMDZs3+n3t18DnY4LHuPqcwY74B5wamodlzkRl25X9VFGTpJ6B4wKBgGGQGc8oCmuqAVKsVBGDWYWpG2aAS+S/+vj2QnniNdXbBpIfaau2/1yfJpdVLr5CjqEDW2tLwViVokc1ToeqOmR3M6egoUYgbN48NONJfa1Yq1LI3M5s+/kcMAeki+1OV+O0ByP4megqr6RdZPtfAAYIJHFWL8tjFEBEuZtAjmOvAoGAenl7XWTax92Ey4nhEp2T7CbNvoh3NBnTpIDtT61DznS7aQZrYVkO8DLvIXtuNL6QTiMkF/OjrOpLdVUTnqsqeZeNk9wLdi44PmJYgogjD9qChPUJCdysU1gsAKWqsMeBTqd8uBKcC2cuNCcozyPBMOeBE88N5WfX+Q4g6AMdr08=\",\"publicKey\":\"MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAr6zEPr48HSZovXapjWJx6xEjXh5XHLtcQWDCvXrex0xBcBXLjxRneb800s04gu6oqqcmr7igX4A2nePNbgnvaRcBarB9nwmqpuG84A1E8yWBMkENS5I57ks3v8MctryEN0Ggq4CC3sVIIqG3V2TeUEwrd00919+6Xs2faYxtO4RZ7y2VHc4F69rTRHCUZv5EbQr+1Vuk4OZuHm1hzvVJGRuG4Y1p+glxsCmZzDJNJ3l6G8iDLFP6sJdbDyFowe6vi+r1uGVswcsGK+8+jphUqJUwvfAkThhQumnDp/RfacBTLb1a+sVwV5iMuB8aaYRVV9jF0prhrj2jVNoMV2qI1QIDAQAB\"}"}', '2026-01-23 10:35:31', '349057407209541', '2026-01-23 10:35:36', '349057407209541', NULL, NULL, NULL, '0');
INSERT INTO base_app_protocols (f_id, f_app_id, f_protocol, f_config_data, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('784332032875432518', '784331251619203653', 'oauth2', '{"grantTypes":["authorization_code"],"tokenIntrospection":"client_secret_post","tokenRevocation":"client_secret_post"}', '2026-01-23 10:35:31', '349057407209541', '2026-01-23 10:35:37', '349057407209541', NULL, NULL, NULL, '0');
INSERT INTO base_app_protocols (f_id, f_app_id, f_protocol, f_config_data, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('784332198059706949', '784331189832911429', 'oidc', '{"grantTypes":["authorization_code"],"responseTypes":["code"],"idTokenSigned":"HS256","tokenObtain":"client_secret_post","tokenIntrospection":"client_secret_post","tokenRevocation":"client_secret_post","rotateRefreshToken":0,"rotateRefreshTokenExpire":0,"skipImplicitRules":0,"authorizationCodeExpire":5,"idTokenExpire":5,"accessTokenExpire":5,"refreshTokenExpire":5,"rsaKey":"{\"privateKey\":\"MIIEvQIBADANBgkqhkiG9w0BAQEFAASCBKcwggSjAgEAAoIBAQDAdeAyPjs/Q4eJ8NqZq7IRIDTRLl91FoK+6kj20jKZLVQhFprp83hmUWYPlKdZ0L7drSFynqGwXTuHIvMA28mG8vnTZ7Rm6XaXNIZTXWDWGW28if8M0vhAzSEYtCv96cb7e3D7I0Q0XBR0oqruwmmiOsAD/55l0e/nOO4tlxfm5rI+OgywflRSMgRjtZmd6uZVJrQS5CIfTG6cZcwC1a6YHgbI+XAPR4L4u1mcoeTRFQWe/0VKXWrGukPk3JuzgKgG6BNPjMYOGGa03dEJh/qDW7mZ6Jla0iauClTwZbCqtAxU6NAKPDnwvSYeytrF6d+sZzhqGLsMHamOpJ0RLjinAgMBAAECggEAEYMoUVS5o2S2UpDoneRc9uiipbNohYj01gEPfpYF0KD/72V/1xs2W2kQtl46aWvF0k9MpIIBXcDosmqLCLWhvXZ30Qq2BEnou+glnjRNpBhQP0BMmugfesCvlZs0suKwyR/5rysNq7itNn0OvLGoAautiS+bRCc5gyVPrDT8Ecsc+IEnQ3a29XXe2xsj05NCW663wWreZSWYqZjG9wo4jrdAIW7WTcjSehwjDNL2PfUMkNw/ji9UtLWcF1DTzagb7pRwekYE4eY40RzTy+ry5KC/rcqj7q4Nut4kHQIlPuHNqwn9NMblZczROwaLQ7xc07Am+SAK/SjmTZ3yeDQe4QKBgQDr7nx3c95cVb1q7hAj4QNh9ZetzoezwJv8lGewtWV2Gxhyexn7m5jG/dJL6qR85GP3z2gie+KPQw3rZHy/xmJN4Rk9mORc0Ui3lbTBGO/9i9k9lV7jyx7ZMi0Q0UQFnER8Nl9OA6/IZc5LZkPCuuTBZzjaaRoCyo1IUEFfZ8Ea/wKBgQDQ1Mla/6NT4BYzBIOmKOVQ9gzb9jtplvvdlrZyxWNqnivV7XhSdDw3k14r2PC133FTKNGzsAxR6SwnaH6/oSqlwk+pjUgWBBj54BlBBMRXiV6Gf3G88hgjvvQelLefZJBHpcc6s7D0TZ8E+D55ZN9CYrtCrMDW/7c18vcHBWIqWQKBgBFFznr4Uqkz5cA0WZ4m1RaQ4l/pJOo2CbV+L/Ex9pGk/i8zb/2JsK+w2XqRXSV/mwoDdz4/D6EpaZV4L+HiZkQJXM2zqdRZxhcasLcKWleXq3nku6O1tTZ1g/MdPvuiKylk2alef7oOKgI/JGrXP/Qg2Hq1AyB9L8bBiWewsuSFAoGAN9LZ7KBvmalKZeLsCkveWREdCOO+qBA7TdXO+ck4NTUJBMvRIUF/I2AaiWAZoJSVZ6R+wijqci8BpZsyXqmHi/3wa6OfxHrd7lXwikfq8HeBNDT3Q4n31/5gpZgdqdcpFm4DXvbP886YFq0BjlPftpBL/JvPhOmgoSRM0qymvCkCgYEAsjTmrEJI/wCUEGe8rAMCFCy2xWCqdBOtzxbIKjwJXXa1uzMs0PXtTES5/TqbjPrzXNYCWotwrs16mFEgSPhn8J1HF6zcbW3sVPJYrtvknbn/3EqCAw4qr2N84D11WdAzwH6pLFHakyrUMKTN/wxdpt0YChmK58ZEWPvFIsfv9G0=\",\"publicKey\":\"MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAwHXgMj47P0OHifDamauyESA00S5fdRaCvupI9tIymS1UIRaa6fN4ZlFmD5SnWdC+3a0hcp6hsF07hyLzANvJhvL502e0Zul2lzSGU11g1hltvIn/DNL4QM0hGLQr/enG+3tw+yNENFwUdKKq7sJpojrAA/+eZdHv5zjuLZcX5uayPjoMsH5UUjIEY7WZnermVSa0EuQiH0xunGXMAtWumB4GyPlwD0eC+LtZnKHk0RUFnv9FSl1qxrpD5Nybs4CoBugTT4zGDhhmtN3RCYf6g1u5meiZWtImrgpU8GWwqrQMVOjQCjw58L0mHsraxenfrGc4ahi7DB2pjqSdES44pwIDAQAB\"}"}', '2026-01-23 10:36:10', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_app_protocols (f_id, f_app_id, f_protocol, f_config_data, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('784332198059706950', '784331189832911429', 'oauth2', '{"grantTypes":["authorization_code"],"tokenIntrospection":"client_secret_post","tokenRevocation":"client_secret_post"}', '2026-01-23 10:36:10', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');



INSERT INTO base_app_user_relation (f_id, f_user_id, f_app_id, f_app_user_id, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('786204244289002885', '349057407209541', '784331251619203653', '786204226333187461', '2026-01-28 14:35:01', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_app_user_relation (f_id, f_user_id, f_app_id, f_app_user_id, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('786204244326751621', '349057407209541', '784331189832911429', '786204226333187462', '2026-01-28 14:35:01', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');

INSERT INTO base_app_users (f_id, f_app_id, f_account, f_full_name, f_phone, f_email, f_open_id, f_approval, f_approval_time, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('786204226333187461', '784331251619203653', 'admin', '管理员', '15650002365', '5555556@163.com', 'sj1SamHA0Hzll0pJe1wamXFxg8PfqU5x', 0, NULL, '2026-01-28 14:34:57', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_app_users (f_id, f_app_id, f_account, f_full_name, f_phone, f_email, f_open_id, f_approval, f_approval_time, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('786204226333187462', '784331189832911429', 'admin', '管理员', '15650002365', '5555556@163.com', 'P0K4qhavbbaTgeRdUcz9ANXI2QMnABRv', 0, NULL, '2026-01-28 14:34:57', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');


INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('2004366742406696960', 'user', '349057407209541', 'role', '666911261245571846', NULL, '2025-12-26 09:40:45', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('2004366773184499712', 'user', '349057407209541', 'role', '666911261245571845', NULL, '2025-12-26 09:40:53', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('786204850605006277', 'module', '643238393594001', 'role', '666911261245571844', NULL, '2026-01-28 14:37:25', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('786204850630172101', 'module', '643238393594002', 'role', '666911261245571844', NULL, '2026-01-28 14:37:25', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('786204850655337925', 'module', '643238393594003', 'role', '666911261245571844', NULL, '2026-01-28 14:37:25', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('786204850680503749', 'module', '643238393594004', 'role', '666911261245571844', NULL, '2026-01-28 14:37:25', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('786204850693086661', 'module', '643238393594005', 'role', '666911261245571844', NULL, '2026-01-28 14:37:25', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('786204850718252485', 'module', '643238393594006', 'role', '666911261245571844', NULL, '2026-01-28 14:37:25', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('786204850739224005', 'module', '643238393594007', 'role', '666911261245571844', NULL, '2026-01-28 14:37:25', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('786204850764389829', 'module', '643238393594008', 'role', '666911261245571844', NULL, '2026-01-28 14:37:25', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('786204850806332869', 'module', '643238393594009', 'role', '666911261245571844', NULL, '2026-01-28 14:37:25', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('786204850823110085', 'module', '643238393594010', 'role', '666911261245571844', NULL, '2026-01-28 14:37:25', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('786204850848275909', 'module', '643238393594011', 'role', '666911261245571844', NULL, '2026-01-28 14:37:25', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('786204850865053125', 'module', '643238393594012', 'role', '666911261245571844', NULL, '2026-01-28 14:37:25', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('786204850894413253', 'module', '643238393594013', 'role', '666911261245571844', NULL, '2026-01-28 14:37:25', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('786204850915384773', 'module', '643238393594014', 'role', '666911261245571844', NULL, '2026-01-28 14:37:25', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('786204850936356293', 'module', '643238393593938', 'role', '666911261245571844', NULL, '2026-01-28 14:37:25', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('786204850957327813', 'module', '643238393593939', 'role', '666911261245571844', NULL, '2026-01-28 14:37:25', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('786204850982493637', 'module', '643238393593941', 'role', '666911261245571844', NULL, '2026-01-28 14:37:25', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('786204851007659461', 'module', '643238393593942', 'role', '666911261245571844', NULL, '2026-01-28 14:37:25', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('786204851024436677', 'module', '643238393593946', 'role', '666911261245571844', NULL, '2026-01-28 14:37:25', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('786204851045408197', 'module', '643238393593944', 'role', '666911261245571844', NULL, '2026-01-28 14:37:25', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('786204851062185413', 'module', '643238393593948', 'role', '666911261245571844', NULL, '2026-01-28 14:37:25', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('786204851083156933', 'module', '643238393593950', 'role', '666911261245571844', NULL, '2026-01-28 14:37:25', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('786204851116711365', 'module', '643238393593951', 'role', '666911261245571844', NULL, '2026-01-28 14:37:25', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('786204851137682885', 'module', '643238393593952', 'role', '666911261245571844', NULL, '2026-01-28 14:37:25', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('786204851154460101', 'module', '643238393593957', 'role', '666911261245571844', NULL, '2026-01-28 14:37:25', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('786204851171237317', 'module', '643238393593959', 'role', '666911261245571844', NULL, '2026-01-28 14:37:26', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('786204851183820229', 'module', '643238393593967', 'role', '666911261245571844', NULL, '2026-01-28 14:37:26', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('786204851204791749', 'module', '643238393593968', 'role', '666911261245571844', NULL, '2026-01-28 14:37:26', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('786204851229957573', 'module', '643238393593969', 'role', '666911261245571844', NULL, '2026-01-28 14:37:26', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('786204851242540485', 'module', '643238393593970', 'role', '666911261245571844', NULL, '2026-01-28 14:37:26', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('786204851259317701', 'module', '643238393593971', 'role', '666911261245571844', NULL, '2026-01-28 14:37:26', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');



INSERT INTO base_module (f_id, f_parent_id, f_type, f_full_name, f_en_code, f_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_category, f_url_address, f_page_address, f_icon, f_link_target, f_property_json, f_module_id, f_tenant_id) VALUES ('643238393593938', '-1', 1, '系统管理', 'systemCenter', '309228585019769285', NULL, 1, 4, '2025-02-08 12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', '', '', 'icon-ym icon-ym-system', '_self', '{"moduleId":"","iconBackgroundColor":"","isTree":0}', NULL, '0');
INSERT INTO base_module (f_id, f_parent_id, f_type, f_full_name, f_en_code, f_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_category, f_url_address, f_page_address, f_icon, f_link_target, f_property_json, f_module_id, f_tenant_id) VALUES ('643238393593939', '643238393593938', 1, '用户权限', 'permission', '309228585019769285', NULL, 1, 0, '2025-02-08 12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', '', '', 'icon-ym icon-ym-permission', '_self', '{"moduleId":"","iconBackgroundColor":"","isTree":0}', NULL, '0');
INSERT INTO base_module (f_id, f_parent_id, f_type, f_full_name, f_en_code, f_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_category, f_url_address, f_page_address, f_icon, f_link_target, f_property_json, f_module_id, f_tenant_id) VALUES ('643238393593941', '643238393593939', 2, '用户管理', 'permission.user', '309228585019769285', NULL, 1, 1, '2025-02-08 12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'permission/user', 'permission/user', 'icon-ym icon-ym-user', '_self', '{"moduleId":"","iconBackgroundColor":"","isTree":0}', NULL, '0');
INSERT INTO base_module (f_id, f_parent_id, f_type, f_full_name, f_en_code, f_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_category, f_url_address, f_page_address, f_icon, f_link_target, f_property_json, f_module_id, f_tenant_id) VALUES ('643238393593942', '643238393593939', 2, '角色管理', 'permission.role', '309228585019769285', NULL, 1, 2, '2025-02-08 12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'permission/role', 'permission/role', 'icon-ym icon-ym-role', '_self', '{"moduleId":"","iconBackgroundColor":"","isTree":0}', NULL, '0');
INSERT INTO base_module (f_id, f_parent_id, f_type, f_full_name, f_en_code, f_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_category, f_url_address, f_page_address, f_icon, f_link_target, f_property_json, f_module_id, f_tenant_id) VALUES ('643238393593944', '643238393593939', 2, '权限管理', 'permission.auth', '309228585019769285', NULL, 1, 4, '2025-02-08 12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'permission/auth', 'permission/auth', 'icon-ym icon-ym-authorize', '_self', '{"moduleId":"","iconBackgroundColor":"","isTree":0}', NULL, '0');
INSERT INTO base_module (f_id, f_parent_id, f_type, f_full_name, f_en_code, f_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_category, f_url_address, f_page_address, f_icon, f_link_target, f_property_json, f_module_id, f_tenant_id) VALUES ('643238393593946', '643238393593939', 2, '菜单管理', 'permission.menu', '309228585019769285', NULL, 1, 3, '2025-02-08 12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'permission/menu', 'permission/menu', 'icon-ym icon-ym-route-menu', '_self', '{"moduleId":"","iconBackgroundColor":"","isTree":0}', NULL, '0');
INSERT INTO base_module (f_id, f_parent_id, f_type, f_full_name, f_en_code, f_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_category, f_url_address, f_page_address, f_icon, f_link_target, f_property_json, f_module_id, f_tenant_id) VALUES ('643238393593948', '643238393593938', 1, '消息中心', 'msgCenter', '309228585019769285', NULL, 1, 2, '2025-02-08 12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', '', '', 'icon-ym icon-ym-msgCenter', '_self', '{"moduleId":"","iconBackgroundColor":"","isTree":0}', NULL, '0');
INSERT INTO base_module (f_id, f_parent_id, f_type, f_full_name, f_en_code, f_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_category, f_url_address, f_page_address, f_icon, f_link_target, f_property_json, f_module_id, f_tenant_id) VALUES ('643238393593950', '643238393593948', 2, '消息模板', 'msgCenter.msgTemplate', '309228585019769285', NULL, 1, 1, '2025-02-08 12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'msgCenter/msgTemplate', 'msgCenter/msgTemplate', 'icon-ym icon-ym-msgTemplate', '_self', '{"moduleId":"","iconBackgroundColor":"","isTree":0}', NULL, '0');
INSERT INTO base_module (f_id, f_parent_id, f_type, f_full_name, f_en_code, f_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_category, f_url_address, f_page_address, f_icon, f_link_target, f_property_json, f_module_id, f_tenant_id) VALUES ('643238393593951', '643238393593948', 2, '发送配置', 'msgCenter.sendConfig', '309228585019769285', NULL, 1, 2, '2025-02-08 12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'msgCenter/sendConfig', 'msgCenter/sendConfig', 'icon-ym icon-ym-route-sendConfig', '_self', '{"moduleId":"","iconBackgroundColor":"","isTree":0}', NULL, '0');
INSERT INTO base_module (f_id, f_parent_id, f_type, f_full_name, f_en_code, f_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_category, f_url_address, f_page_address, f_icon, f_link_target, f_property_json, f_module_id, f_tenant_id) VALUES ('643238393593952', '643238393593948', 2, '消息监控', 'msgCenter.monitor', '309228585019769285', NULL, 1, 2, '2025-02-08 12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'msgCenter/msgMonitor', 'msgCenter/msgMonitor', 'icon-ym icon-ym-route-msgMonitor', '_self', '{"moduleId":"","iconBackgroundColor":"","isTree":0}', NULL, '0');
INSERT INTO base_module (f_id, f_parent_id, f_type, f_full_name, f_en_code, f_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_category, f_url_address, f_page_address, f_icon, f_link_target, f_property_json, f_module_id, f_tenant_id) VALUES ('643238393593957', '643238393593938', 1, '系统设置', 'sysConfig', '309228585019769285', NULL, 1, 3, '2025-02-08 12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', '', '', 'icon-ym icon-ym-sysConfig', '_self', '{"moduleId":"","iconBackgroundColor":"","isTree":0}', NULL, '0');
INSERT INTO base_module (f_id, f_parent_id, f_type, f_full_name, f_en_code, f_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_category, f_url_address, f_page_address, f_icon, f_link_target, f_property_json, f_module_id, f_tenant_id) VALUES ('643238393593959', '643238393593957', 2, '系统策略', 'sysConfig.strategy', '309228585019769285', NULL, 1, 1, '2025-02-08 12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'sysConfig/strategy', 'sysConfig/strategy', 'icon-ym icon-ym-route-strategy', '_self', '{"moduleId":"","iconBackgroundColor":"","isTree":0}', NULL, '0');
INSERT INTO base_module (f_id, f_parent_id, f_type, f_full_name, f_en_code, f_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_category, f_url_address, f_page_address, f_icon, f_link_target, f_property_json, f_module_id, f_tenant_id) VALUES ('643238393593967', '643238393593938', 1, '系统日志', 'sysLog', '309228585019769285', NULL, 1, 4, '2025-02-08 12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', '', '', 'icon-ym icon-ym-route-sysLog', '_self', '{"moduleId":"","iconBackgroundColor":"","isTree":0}', NULL, '0');
INSERT INTO base_module (f_id, f_parent_id, f_type, f_full_name, f_en_code, f_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_category, f_url_address, f_page_address, f_icon, f_link_target, f_property_json, f_module_id, f_tenant_id) VALUES ('643238393593968', '643238393593967', 2, '登录日志', 'sysLog.loginLog', '309228585019769285', NULL, 1, 0, '2025-02-08 12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'sysLog/loginLog', 'sysLog/loginLog', 'icon-ym icon-ym-route-loginLog', '_self', '{"moduleId":"","iconBackgroundColor":"","isTree":0}', NULL, '0');
INSERT INTO base_module (f_id, f_parent_id, f_type, f_full_name, f_en_code, f_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_category, f_url_address, f_page_address, f_icon, f_link_target, f_property_json, f_module_id, f_tenant_id) VALUES ('643238393593969', '643238393593967', 2, '请求日志', 'sysLog.requestLog', '309228585019769285', NULL, 1, 1, '2025-02-08 12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'sysLog/requestLog', 'sysLog/requestLog', 'icon-ym icon-ym-route-requestLog', '_self', '{"moduleId":"","iconBackgroundColor":"","isTree":0}', NULL, '0');
INSERT INTO base_module (f_id, f_parent_id, f_type, f_full_name, f_en_code, f_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_category, f_url_address, f_page_address, f_icon, f_link_target, f_property_json, f_module_id, f_tenant_id) VALUES ('643238393593970', '643238393593967', 2, '操作日志', 'sysLog.operateLog', '309228585019769285', NULL, 1, 2, '2025-02-08 12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'sysLog/operateLog', 'sysLog/operateLog', 'icon-ym icon-ym-route-operateLog', '_self', '{"moduleId":"","iconBackgroundColor":"","isTree":0}', NULL, '0');
INSERT INTO base_module (f_id, f_parent_id, f_type, f_full_name, f_en_code, f_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_category, f_url_address, f_page_address, f_icon, f_link_target, f_property_json, f_module_id, f_tenant_id) VALUES ('643238393593971', '643238393593967', 2, '异常日志', 'sysLog.errorLog', '309228585019769285', NULL, 1, 3, '2025-02-08 12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'sysLog/errorLog', 'sysLog/errorLog', 'icon-ym icon-ym-route-errorLog', '_self', '{"moduleId":"","iconBackgroundColor":"","isTree":0}', NULL, '0');
INSERT INTO base_module (f_id, f_parent_id, f_type, f_full_name, f_en_code, f_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_category, f_url_address, f_page_address, f_icon, f_link_target, f_property_json, f_module_id, f_tenant_id) VALUES ('643238393594001', '-1', 1, '应用管理', 'appCenter', '309228585019769285', '', 1, 1, '2025-02-08 12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', NULL, NULL, 'icon-ym icon-ym-route-appCenter', '_self', '{"moduleId":"","iconBackgroundColor":"","isTree":0}', NULL, '0');
INSERT INTO base_module (f_id, f_parent_id, f_type, f_full_name, f_en_code, f_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_category, f_url_address, f_page_address, f_icon, f_link_target, f_property_json, f_module_id, f_tenant_id) VALUES ('643238393594002', '643238393594001', 2, '应用申请', 'appCenter.appApply', '309228585019769285', '', 1, 1, '2025-02-08 12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'appCenter/appApply', 'appCenter/appApply', 'icon-ym icon-ym-webForm', '_self', '{"moduleId":"","iconBackgroundColor":"","isTree":0}', NULL, '0');
INSERT INTO base_module (f_id, f_parent_id, f_type, f_full_name, f_en_code, f_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_category, f_url_address, f_page_address, f_icon, f_link_target, f_property_json, f_module_id, f_tenant_id) VALUES ('643238393594003', '643238393594001', 2, '应用审核', 'appCenter.appExamine', '309228585019769285', '', 1, 2, '2025-02-08 12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'appCenter/appExamine', 'appCenter/appExamine', 'icon-ym icon-ym-route-appExamine', '_self', '{"moduleId":"","iconBackgroundColor":"","isTree":0}', NULL, '0');
INSERT INTO base_module (f_id, f_parent_id, f_type, f_full_name, f_en_code, f_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_category, f_url_address, f_page_address, f_icon, f_link_target, f_property_json, f_module_id, f_tenant_id) VALUES ('643238393594004', '643238393594001', 2, '应用管理', 'appCenter.appManage', '309228585019769285', '', 1, 3, '2025-02-08 12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'appCenter/appManage', 'appCenter/appManage', 'icon-ym icon-ym-route-appManage', '_self', '{"moduleId":"","iconBackgroundColor":"","isTree":0}', NULL, '0');
INSERT INTO base_module (f_id, f_parent_id, f_type, f_full_name, f_en_code, f_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_category, f_url_address, f_page_address, f_icon, f_link_target, f_property_json, f_module_id, f_tenant_id) VALUES ('643238393594005', '643238393594001', 2, '应用资源', 'appCenter.appResource', '309228585019769285', '', 1, 4, '2025-02-08 12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'appCenter/appResource', 'appCenter/appResource', 'icon-ym icon-ym-route-appResource', '_self', '{"moduleId":"","iconBackgroundColor":"","isTree":0}', NULL, '0');
INSERT INTO base_module (f_id, f_parent_id, f_type, f_full_name, f_en_code, f_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_category, f_url_address, f_page_address, f_icon, f_link_target, f_property_json, f_module_id, f_tenant_id) VALUES ('643238393594006', '643238393594001', 2, '资源审核', 'appCenter.resExamine', '309228585019769285', '', 1, 5, '2025-02-08 12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'appCenter/resExamine', 'appCenter/resExamine', 'icon-ym icon-ym-route-resource', '_self', '{"moduleId":"","iconBackgroundColor":"","isTree":0}', NULL, '0');
INSERT INTO base_module (f_id, f_parent_id, f_type, f_full_name, f_en_code, f_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_category, f_url_address, f_page_address, f_icon, f_link_target, f_property_json, f_module_id, f_tenant_id) VALUES ('643238393594007', '643238393594001', 2, '授权数据', 'appCenter.authData', '309228585019769285', '', 1, 6, '2025-02-08 12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'appCenter/authData', 'appCenter/authData', 'icon-ym icon-ym-route-appAuth', '_self', '{"moduleId":"","iconBackgroundColor":"","isTree":0}', NULL, '0');
INSERT INTO base_module (f_id, f_parent_id, f_type, f_full_name, f_en_code, f_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_category, f_url_address, f_page_address, f_icon, f_link_target, f_property_json, f_module_id, f_tenant_id) VALUES ('643238393594008', '-1', 1, '身份管理', 'identity', '309228585019769285', '', 1, 2, '2025-02-08 12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', NULL, NULL, 'icon-ym icon-ym-id-manager', '_self', '{"moduleId":"","iconBackgroundColor":"","isTree":0}', NULL, '0');
INSERT INTO base_module (f_id, f_parent_id, f_type, f_full_name, f_en_code, f_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_category, f_url_address, f_page_address, f_icon, f_link_target, f_property_json, f_module_id, f_tenant_id) VALUES ('643238393594009', '643238393594008', 2, '用户同步', 'identity.userSync', '309228585019769285', '', 1, 1, '2025-02-08 12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'identity/userSync', 'identity/userSync', 'icon-ym icon-ym-userSync', '_self', '{"moduleId":"","iconBackgroundColor":"","isTree":0}', NULL, '0');
INSERT INTO base_module (f_id, f_parent_id, f_type, f_full_name, f_en_code, f_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_category, f_url_address, f_page_address, f_icon, f_link_target, f_property_json, f_module_id, f_tenant_id) VALUES ('643238393594010', '643238393594008', 2, '身份关联', 'identity.idRelation', '309228585019769285', '', 1, 2, '2025-02-08 12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'identity/idRelation', 'identity/idRelation', 'icon-ym icon-ym-generator-link', '_self', '{"moduleId":"","iconBackgroundColor":"","isTree":0}', NULL, '0');
INSERT INTO base_module (f_id, f_parent_id, f_type, f_full_name, f_en_code, f_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_category, f_url_address, f_page_address, f_icon, f_link_target, f_property_json, f_module_id, f_tenant_id) VALUES ('643238393594011', '-1', 1, '配置管理', 'integrationCenter', '309228585019769285', '', 1, 3, '2025-02-08 12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', NULL, NULL, 'icon-ym icon-ym-route-integrationCenter', '_self', '{"moduleId":"","iconBackgroundColor":"","isTree":0}', NULL, '0');
INSERT INTO base_module (f_id, f_parent_id, f_type, f_full_name, f_en_code, f_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_category, f_url_address, f_page_address, f_icon, f_link_target, f_property_json, f_module_id, f_tenant_id) VALUES ('643238393594012', '643238393594011', 2, '短信服务', 'integrationCenter.sms', '309228585019769285', '', 1, 1, '2025-02-08 12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'integrationCenter/sms', 'integrationCenter/sms', 'icon-ym icon-ym-route-sms', '_self', '{"moduleId":"","iconBackgroundColor":"","isTree":0}', NULL, '0');
INSERT INTO base_module (f_id, f_parent_id, f_type, f_full_name, f_en_code, f_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_category, f_url_address, f_page_address, f_icon, f_link_target, f_property_json, f_module_id, f_tenant_id) VALUES ('643238393594013', '643238393594011', 2, '邮件服务', 'integrationCenter.email', '309228585019769285', '', 1, 2, '2025-02-08 12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'integrationCenter/email', 'integrationCenter/email', 'icon-ym icon-ym-route-email', '_self', '{"moduleId":"","iconBackgroundColor":"","isTree":0}', NULL, '0');
INSERT INTO base_module (f_id, f_parent_id, f_type, f_full_name, f_en_code, f_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_category, f_url_address, f_page_address, f_icon, f_link_target, f_property_json, f_module_id, f_tenant_id) VALUES ('643238393594014', '643238393594011', 2, '社交服务', 'integrationCenter.social', '309228585019769285', '', 1, 3, '2025-02-08 12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'integrationCenter/social', 'integrationCenter/social', 'icon-ym icon-ym-thumb-mode', '_self', '{"moduleId":"","iconBackgroundColor":"","isTree":0}', NULL, '0');

INSERT INTO base_msg_account (f_id, f_category, f_full_name, f_en_code, f_channel, f_sms_signature, f_app_id, f_app_secret, f_end_point, f_sdk_app_id, f_app_key, f_zone_name, f_zone_param, f_sort_code, f_description, f_enabled_mark, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id, f_smtp_server, f_smtp_port, f_smtp_user, f_smtp_password, f_ssl_link, f_addressor_name, f_enterprise_id, f_agent_id, f_webhook_type, f_webhook_address, f_approve_type, f_bearer, f_user_name, f_password) VALUES ('742738850631203526', '3', '默认短信配置', 'sadsa', 1, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 0, NULL, 1, '2025-09-30 15:59:03', '349057407209541', '2025-12-25 18:29:05', '349057407209541', NULL, NULL, NULL, '0', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO base_msg_account (f_id, f_category, f_full_name, f_en_code, f_channel, f_sms_signature, f_app_id, f_app_secret, f_end_point, f_sdk_app_id, f_app_key, f_zone_name, f_zone_param, f_sort_code, f_description, f_enabled_mark, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id, f_smtp_server, f_smtp_port, f_smtp_user, f_smtp_password, f_ssl_link, f_addressor_name, f_enterprise_id, f_agent_id, f_webhook_type, f_webhook_address, f_approve_type, f_bearer, f_user_name, f_password) VALUES ('773928009202664389', '2', '默认邮箱配置', 'emailConfigCode', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 0, NULL, 1, '2025-12-25 17:33:38', '349057407209541', '2026-01-07 10:44:29', '349057407209541', NULL, NULL, NULL, '0', 'smtp.qq.com', 587, NULL, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);





INSERT INTO base_msg_template (f_id, f_full_name, f_en_code, f_message_type, f_title, f_content, f_template_code, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_template_type, f_tenant_id) VALUES ('392696570841159173', '密码过期提醒', 'XTXXTX001', '1', '当前密码即将过期，请尽快修改', '当前密码即将过期，请尽快修改', '', '', 1, 0, '2023-02-07 17:36:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, '1', '0');
INSERT INTO base_msg_template (f_id, f_full_name, f_en_code, f_message_type, f_title, f_content, f_template_code, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_template_type, f_tenant_id) VALUES ('742741634634037957', '手机获取验证码', 'dsasd', '3', 'KINGCMAIOA信息技术', '您正在短信登录，验证码${code}，切勿将验证码泄露于他人，本条验证码有效期10分钟。', 'SMS_487240239', '', 1, 0, '2025-09-30 16:10:07', '349057407209541', '2025-12-25 10:38:20', '349057407209541', NULL, NULL, NULL, '0', '0');
INSERT INTO base_msg_template (f_id, f_full_name, f_en_code, f_message_type, f_title, f_content, f_template_code, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_template_type, f_tenant_id) VALUES ('773899623986103109', '邮箱获取验证码', 'emailTemplateCode', '2', '统一认证服务系统获取验证码', '<p>【KINGCMAIOA信息技术】您正在通过邮箱获取验证码，验证码<span style="color: #3598db;">{@code}</span>，切勿将验证码泄露于他人，本条验证码有效期1分钟。</p>', '', '通过邮箱获取验证码，用来登录系统、者重置密码，或执行其他需要邮箱验证码的操作。', 1, 0, '2025-12-25 15:40:51', '349057407209541', '2026-01-07 11:14:44', '349057407209541', NULL, NULL, NULL, '0', '0');

INSERT INTO base_msg_template_param (f_id, f_template_id, f_field, f_field_name, f_enabled_mark, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_sort_code, f_tenant_id) VALUES ('773823493153226757', '742741634634037957', '@appName', '应用名称', 1, '2025-12-25 10:38:20', '349057407209541', NULL, NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_msg_template_param (f_id, f_template_id, f_field, f_field_name, f_enabled_mark, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_sort_code, f_tenant_id) VALUES ('773823493153226758', '742741634634037957', '@appAccount', '账号', 1, '2025-12-25 10:38:20', '349057407209541', NULL, NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_msg_template_param (f_id, f_template_id, f_field, f_field_name, f_enabled_mark, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_sort_code, f_tenant_id) VALUES ('773823493153226759', '742741634634037957', '@appPwd', '密码', 1, '2025-12-25 10:38:20', '349057407209541', NULL, NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_msg_template_param (f_id, f_template_id, f_field, f_field_name, f_enabled_mark, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_sort_code, f_tenant_id) VALUES ('773823493153226760', '742741634634037957', '@appReason', '审批意见', 1, '2025-12-25 10:38:20', '349057407209541', NULL, NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_msg_template_param (f_id, f_template_id, f_field, f_field_name, f_enabled_mark, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_sort_code, f_tenant_id) VALUES ('773823493153226761', '742741634634037957', '@appLocation', '登录地址', 1, '2025-12-25 10:38:20', '349057407209541', NULL, NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_msg_template_param (f_id, f_template_id, f_field, f_field_name, f_enabled_mark, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_sort_code, f_tenant_id) VALUES ('778543696374142085', '773899623986103109', '@appName', '应用名称', 1, '2026-01-07 11:14:44', '349057407209541', NULL, NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_msg_template_param (f_id, f_template_id, f_field, f_field_name, f_enabled_mark, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_sort_code, f_tenant_id) VALUES ('778543696374142086', '773899623986103109', '@appAccount', '账号', 1, '2026-01-07 11:14:44', '349057407209541', NULL, NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_msg_template_param (f_id, f_template_id, f_field, f_field_name, f_enabled_mark, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_sort_code, f_tenant_id) VALUES ('778543696374142087', '773899623986103109', '@appPwd', '密码', 1, '2026-01-07 11:14:44', '349057407209541', NULL, NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_msg_template_param (f_id, f_template_id, f_field, f_field_name, f_enabled_mark, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_sort_code, f_tenant_id) VALUES ('778543696374142088', '773899623986103109', '@appReason', '审批意见', 1, '2026-01-07 11:14:44', '349057407209541', NULL, NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_msg_template_param (f_id, f_template_id, f_field, f_field_name, f_enabled_mark, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_sort_code, f_tenant_id) VALUES ('778543696374142089', '773899623986103109', '@appLocation', '登录地址', 1, '2026-01-07 11:14:44', '349057407209541', NULL, NULL, NULL, NULL, NULL, NULL, '0');

INSERT INTO base_role (f_id, f_full_name, f_en_code, f_type, f_property_json, f_global_mark, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('666911261245571844', '管理员', 'manager', 'user', NULL, 1, '认证管理系统的管理员', 1, 0, '2025-03-05 10:07:07', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_role (f_id, f_full_name, f_en_code, f_type, f_property_json, f_global_mark, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('666911261245571845', '开发者', 'developer', 'user', NULL, 1, '开放平台的用户', 1, 0, '2025-03-05 10:07:05', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_role (f_id, f_full_name, f_en_code, f_type, f_property_json, f_global_mark, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('666911261245571846', '关联用户', 'user', 'user', NULL, 1, '认证服务系统的用户', 1, 0, '2025-03-05 10:07:06', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');

INSERT INTO base_socials_config (f_id, f_provider, f_name, f_since, f_icon, f_logo, f_client_id, f_client_secret, f_agent_id, f_create_fields, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id, f_description, f_enabled_mark) VALUES ('765226291040355901', 'wechat_open', '微信', 'v1.1.0', 'icon-ym icon-ym-logo-wechat', '/cdn/socials/wechat_open.png', '', '', '', '["account","username"]', 1, '2025-12-01 17:16:07', '349057407209541', '2026-01-19 17:21:00', '349057407209541', NULL, NULL, NULL, '0', '绑定微信后，用户可通过微信扫码登录统一认证系统。', 0);
INSERT INTO base_socials_config (f_id, f_provider, f_name, f_since, f_icon, f_logo, f_client_id, f_client_secret, f_agent_id, f_create_fields, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id, f_description, f_enabled_mark) VALUES ('765226291040355902', 'qq', 'QQ', 'v1.1.0', 'icon-ym icon-ym-logo-qq', '/cdn/socials/qq.png', '', '', '', '["phone","email","account","username"]', 2, '2025-12-01 17:16:07', '349057407209541', '2025-12-16 14:44:50', '349057407209541', NULL, NULL, NULL, '0', '绑定QQ后，用户可通过QQ扫码登录统一认证系统。', 0);
INSERT INTO base_socials_config (f_id, f_provider, f_name, f_since, f_icon, f_logo, f_client_id, f_client_secret, f_agent_id, f_create_fields, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id, f_description, f_enabled_mark) VALUES ('765226291040355903', 'wechat_enterprise', '企业微信', 'v1.10.0', 'icon-ym icon-ym-logo-wxWork', '/cdn/socials/wxWork.png', '', '', '', '["account","email","phone","username"]', 3, '2025-12-01 17:16:07', '349057407209541', '2026-01-14 15:48:28', '349057407209541', NULL, NULL, NULL, '0', '绑定企业微信后，您可在网页端扫码登录， 在企业微信应用内和小程序免登录， 并能实时接收小程序通知，沟通和协作将更加便捷。', 0);
INSERT INTO base_socials_config (f_id, f_provider, f_name, f_since, f_icon, f_logo, f_client_id, f_client_secret, f_agent_id, f_create_fields, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id, f_description, f_enabled_mark) VALUES ('765226291040355904', 'dingtalk', '钉钉', 'v1.1.0', 'icon-ym icon-ym-logo-dingding', '/cdn/socials/dingtalk.png', '', '', '', '["account","username","phone","email"]', 4, '2025-12-01 17:16:07', '349057407209541', '2026-01-16 16:50:35', '349057407209541', NULL, NULL, NULL, '0', '绑定阿里钉钉后，您可在网页端扫码登录并能接收相关通知。', 0);
INSERT INTO base_socials_config (f_id, f_provider, f_name, f_since, f_icon, f_logo, f_client_id, f_client_secret, f_agent_id, f_create_fields, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id, f_description, f_enabled_mark) VALUES ('765226291040355905', 'feishu', '飞书', '1.15.9', 'icon-ym icon-ym-logo-feishu', '/cdn/socials/feishu.png', '', '', '', '["username","account","phone","email"]', 5, '2025-12-01 17:16:07', '349057407209541', '2026-01-16 16:50:32', '349057407209541', NULL, NULL, NULL, '0', '绑定飞书后，用户可扫码登录统一认证系统。', 0);
INSERT INTO base_socials_config (f_id, f_provider, f_name, f_since, f_icon, f_logo, f_client_id, f_client_secret, f_agent_id, f_create_fields, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id, f_description, f_enabled_mark) VALUES ('765226291040355906', 'github', 'Github', 'v1.1.0', 'icon-ym icon-ym-logo-github', '/cdn/socials/gitHub.png', '', '', '', '["account","username","email","phone"]', 6, '2025-12-01 17:16:07', '349057407209541', '2026-01-16 16:50:29', '349057407209541', NULL, NULL, NULL, '0', '绑定GitHub后，用户可扫码登录统一认证系统。', 0);


INSERT INTO base_sso_app (f_id, f_full_name, f_icon, f_app_id, f_app_secret, f_identifier, f_redirect_uris, f_logout_redirect_uris, f_init_login_url, f_status, f_source_type, f_default_protocol, f_user_syn_url, f_user_auth_url, f_sort_code, f_description, f_enabled_mark, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('768085549729714693', '智能oa工作台', '/api/file/Image/annexpic/6979a9f6224526b39a4ac67a.png', '768085549729714693', '8999753b453f430c8851b658c4ca507f', '', 'http://127.0.0.1:30000/api/oauth/Login/auth2,http://127.0.0.1:30000/api/oauth/Login/socials', 'http://127.0.0.1:30000/api/oauth/Logout/auth2', NULL, 1, 0, 'oidc', 'http://127.0.0.1:30000/api/permission/sso/userList', 'http://127.0.0.1:30000/api/permission/sso/authUser', NULL, '低代码开发平台', 1, '2025-12-09 14:37:47', '349057407209541', '2026-01-16 15:33:40', '349057407209541', NULL, NULL, NULL, '0');
INSERT INTO base_sso_app (f_id, f_full_name, f_icon, f_app_id, f_app_secret, f_identifier, f_redirect_uris, f_logout_redirect_uris, f_init_login_url, f_status, f_source_type, f_default_protocol, f_user_syn_url, f_user_auth_url, f_sort_code, f_description, f_enabled_mark, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('784331189832911429', '统一管理平台', '/api/file/Image/annexpic/6979a9ee224526b39a4ac679.png', '784331189832911429', '8b10d46a906d407dac663f4b1f8a1883', NULL, 'http://127.0.0.1:33000/api/oauth/Login/auth2?appKey=manage', 'http://127.0.0.1:33000/api/oauth/Logout/auth2?appKey=manage', NULL, 1, 0, 'oauth2', 'http://127.0.0.1:33000/api/permission/sso/userList', 'http://127.0.0.1:33000/api/permission/sso/authUser', NULL, '统一管理平台', 1, '2026-01-23 10:32:10', '349057407209541', '2026-01-23 14:46:15', '349057407209541', NULL, NULL, NULL, '0');
INSERT INTO base_sso_app (f_id, f_full_name, f_icon, f_app_id, f_app_secret, f_identifier, f_redirect_uris, f_logout_redirect_uris, f_init_login_url, f_status, f_source_type, f_default_protocol, f_user_syn_url, f_user_auth_url, f_sort_code, f_description, f_enabled_mark, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('784331251619203653', '统一开放平台', '/api/file/Image/annexpic/6979a9e3224526b39a4ac678.png', '784331251619203653', '9aa56bb5a8244f91967d6f655d226ff2', NULL, 'http://127.0.0.1:33000/api/oauth/Login/auth2?appKey=open', 'http://127.0.0.1:33000/api/oauth/Logout/auth2?appKey=open', 'http://127.0.0.1:33000/api/authz/784331251619203653', 1, 0, 'oauth2', 'http://127.0.0.1:33000/api/permission/sso/userList', 'http://127.0.0.1:33000/api/permission/sso/authUser', NULL, '统一开放平台', 1, '2026-01-23 10:32:25', '349057407209541', '2026-01-23 14:45:57', '349057407209541', NULL, NULL, NULL, '0');


INSERT INTO base_sso_resource (f_id, f_en_code, f_description, f_res_level, f_auth_tip, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('785891809464163141', 'profile', '获取账号昵称、头像等基础信息', 0, '获取账号昵称、头像等基础信息', NULL, NULL, '2026-01-12 17:17:22', '349057407209541', NULL, NULL, NULL, '0');
INSERT INTO base_sso_resource (f_id, f_en_code, f_description, f_res_level, f_auth_tip, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('785891809464163142', 'userid', '获取平台账号编码', 0, '获取账号 id 数据', NULL, NULL, '2026-01-12 17:37:42', '349057407209541', NULL, NULL, NULL, '0');
INSERT INTO base_sso_resource (f_id, f_en_code, f_description, f_res_level, f_auth_tip, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('785891809464163143', 'phone', '获取用户手机号码', 0, '获取用户手机号码', NULL, NULL, '2026-01-12 17:18:05', '349057407209541', NULL, NULL, NULL, '0');
INSERT INTO base_sso_resource (f_id, f_en_code, f_description, f_res_level, f_auth_tip, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('785891809464163144', 'email', '获取用户邮箱', 0, '获取用户邮箱', NULL, NULL, '2026-01-27 15:47:21', '349057407209541', NULL, NULL, NULL, '0');
INSERT INTO base_sso_resource (f_id, f_en_code, f_description, f_res_level, f_auth_tip, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('785891809464163145', 'openid', '用户openid', 0, '', '2025-12-15 14:04:56', '349057407209541', '2026-01-27 15:47:39', '349057407209541', NULL, NULL, NULL, '0');
INSERT INTO base_sso_resource (f_id, f_en_code, f_description, f_res_level, f_auth_tip, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('785891809464163146', 'unionid', '获取平台用户唯一id', 0, '', '2026-01-09 17:58:15', '349057407209541', '2026-01-12 17:37:58', '349057407209541', NULL, NULL, NULL, '0');
INSERT INTO base_sso_resource (f_id, f_en_code, f_description, f_res_level, f_auth_tip, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('785891809464163147', 'read', '读取用户信息权限', 0, '读取用户信息权限', '2025-12-17 11:22:06', '349057407209541', '2026-01-12 17:39:05', '349057407209541', NULL, NULL, NULL, '0');

INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('785468452847485381', NULL, 'mandatoryModificationOfInitialPassword', '0', 'SysConfig', NULL, '2026-01-26 13:51:14', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('785468452847485382', NULL, 'lastLoginTimeSwitch', '1', 'SysConfig', NULL, '2026-01-26 13:51:14', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('785468452847485383', NULL, 'passwordLengthMinNumber', '6', 'SysConfig', NULL, '2026-01-26 13:51:14', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('785468452847485384', NULL, 'isLog', '1', 'SysConfig', NULL, '2026-01-26 13:51:14', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('785468452847485385', NULL, 'pageSize', '30', 'SysConfig', NULL, '2026-01-26 13:51:14', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('785468452847485386', NULL, 'containsNumbers', '1', 'SysConfig', NULL, '2026-01-26 13:51:14', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('785468452847485387', NULL, 'orgLevel', '9', 'SysConfig', NULL, '2026-01-26 13:51:14', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('785468452847485388', NULL, 'lockType', '1', 'SysConfig', NULL, '2026-01-26 13:51:14', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('785468452847485389', NULL, 'passwordStrengthLimit', '1', 'SysConfig', NULL, '2026-01-26 13:51:14', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('785468452847485390', NULL, 'delegateScope', '1', 'SysConfig', NULL, '2026-01-26 13:51:14', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('785468452847485391', NULL, 'duration', '60', 'SysConfig', NULL, '2026-01-26 13:51:15', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('785468452847485392', NULL, 'orgNotCheck', '1', 'SysConfig', NULL, '2026-01-26 13:51:15', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('785468452847485393', NULL, 'sysPositionName', '默认岗位', 'SysConfig', NULL, '2026-01-26 13:51:15', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('785468452847485394', NULL, 'passwordLogin', '1', 'SysConfig', NULL, '2026-01-26 13:51:15', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('785468452847485395', NULL, 'updateCycle', '1', 'SysConfig', NULL, '2026-01-26 13:51:15', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('785468452847485396', NULL, 'lockTime', '1', 'SysConfig', NULL, '2026-01-26 13:51:15', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('785468452847485397', NULL, 'passwordIsUpdatedRegularly', '0', 'SysConfig', NULL, '2026-01-26 13:51:15', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('785468452847485398', NULL, 'passwordLengthMin', '1', 'SysConfig', NULL, '2026-01-26 13:51:15', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('785468452847485399', NULL, 'disableOldPassword', '1', 'SysConfig', NULL, '2026-01-26 13:51:15', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('785468452847485400', NULL, 'smsLogin', '1', 'SysConfig', NULL, '2026-01-26 13:51:15', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('785468452847485401', NULL, 'isForgotPassword', '1', 'SysConfig', NULL, '2026-01-26 13:51:15', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('785468452847485402', NULL, 'includeUppercaseLetters', '1', 'SysConfig', NULL, '2026-01-26 13:51:15', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('785468452847485403', NULL, 'positionLevel', '9', 'SysConfig', NULL, '2026-01-26 13:51:15', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('785468452847485404', NULL, 'flowTodo', '0', 'SysConfig', NULL, '2026-01-26 13:51:15', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('785468452847485405', NULL, 'newUserDefaultPassword', '0000', 'SysConfig', NULL, '2026-01-26 13:51:15', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('785468452847485406', NULL, 'proxyScope', '1', 'SysConfig', NULL, '2026-01-26 13:51:15', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('785468452847485407', NULL, 'emailLogin', '1', 'SysConfig', NULL, '2026-01-26 13:51:15', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('785468452847485408', NULL, 'updateInAdvance', '1', 'SysConfig', NULL, '2026-01-26 13:51:15', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('785468452847485409', NULL, 'enableVerificationCode', '0', 'SysConfig', NULL, '2026-01-26 13:51:15', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('785468452847485410', NULL, 'tokenTimeout', '900', 'SysConfig', NULL, '2026-01-26 13:51:15', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('785468452847485411', NULL, 'whiteListIp', '192.168.0.1,192.168.0.2,192.168.0.3,192.168.0.4,192.168.0.5,192.168.0.6,192.168.20.116,192.168.20.128,192.168.20.119', 'SysConfig', NULL, '2026-01-26 13:51:15', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('785468452847485412', NULL, 'whitelistSwitch', '0', 'SysConfig', NULL, '2026-01-26 13:51:15', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('785468452847485413', NULL, 'passwordErrorsNumber', '5', 'SysConfig', NULL, '2026-01-26 13:51:15', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('785468452847485414', NULL, 'verificationCodeNumber', '3', 'SysConfig', NULL, '2026-01-26 13:51:15', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('785468452847485415', NULL, 'addSignLevel', '1', 'SysConfig', NULL, '2026-01-26 13:51:15', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('785468452847485416', NULL, 'lastLoginTime', '1', 'SysConfig', NULL, '2026-01-26 13:51:15', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('785468452847485417', NULL, 'defaultView', 'dayGridMonth', 'SysConfig', NULL, '2026-01-26 13:51:15', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('785468452847485418', NULL, 'includeLowercaseLetters', '1', 'SysConfig', NULL, '2026-01-26 13:51:15', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('785468452847485419', NULL, 'firstDay', '0', 'SysConfig', NULL, '2026-01-26 13:51:15', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('785468452847485420', NULL, 'disableTheNumberOfOldPasswords', '3', 'SysConfig', NULL, '2026-01-26 13:51:15', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('785468452847485421', NULL, 'containsCharacters', '1', 'SysConfig', NULL, '2026-01-26 13:51:15', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('785468452847485422', NULL, 'singleLogin', '2', 'SysConfig', NULL, '2026-01-26 13:51:15', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('785468452847485423', NULL, 'showLunarCalendar', 'false', 'SysConfig', NULL, '2026-01-26 13:51:15', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('785468452847485424', NULL, 'delegateAck', '0', 'SysConfig', NULL, '2026-01-26 13:51:15', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('785468452847485425', NULL, 'standingSwitch', '0', 'SysConfig', NULL, '2026-01-26 13:51:15', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('785468452847485426', NULL, 'sysTheme', '1', 'SysConfig', NULL, '2026-01-26 13:51:15', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('785468452847485427', NULL, 'flowSign', '0', 'SysConfig', NULL, '2026-01-26 13:51:15', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) VALUES ('785468452847485428', NULL, 'proxyAck', '0', 'SysConfig', NULL, '2026-01-26 13:51:15', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');


INSERT INTO base_user (f_id, f_full_name, f_account, f_mobile, f_email, f_head_icon, f_enabled_mark, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id, f_is_administrator, f_sort_code, f_password, f_secretkey, f_first_log_time, f_first_log_ip, f_prev_log_time, f_prev_log_ip, f_last_log_time, f_last_log_ip, f_log_success_count, f_log_error_count, f_change_password_date, f_lock_mark, f_unlock_time, f_preference_json, f_description) VALUES ('349057407209541', '管理员', 'admin', '15650002365', '5555556@163.com', '207.jpg', 1, NULL, NULL, '2026-01-27 15:30:28', '349057407209541', NULL, NULL, NULL, '0', 1, NULL, '045cbd671a8d67d2110a0b6098025551', '26916bdf390242c9b0ac7ec1442a329e', '2025-08-20 14:59:16', '127.0.0.1', '2026-01-27 17:44:19', '127.0.0.1', '2026-01-27 17:44:19', '127.0.0.1', 1512, 0, '2025-09-30 14:21:51', NULL, NULL, '{"app":{"colorGrayMode":false,"colorWeakMode":false},"theme":{"bgType":"","builtinType":"default","colorPrimary":"hsl(209 100% 55%)","mode":"light","semiDarkHeader":false,"semiDarkSidebar":false},"transition":{"enable":true,"loading":true,"name":"fade-slide","progress":true},"tabbar":{"draggable":true,"enable":true,"keepAlive":false,"maxCount":0,"middleClickToClose":false,"showIcon":true,"styleType":"chrome","wheelable":true},"widget":{"fullscreen":true,"globalSearch":true,"languageToggle":true,"lockScreen":true,"notification":true,"refresh":true,"sidebarToggle":true}}', NULL);


