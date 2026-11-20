CREATE TABLE base_tenant (
  f_id VARCHAR(50) NOT NULL, 
  f_en_code VARCHAR(50), 
  f_full_name VARCHAR(50), 
  f_db_name VARCHAR(50), 
  f_description VARCHAR(500), 
  f_sort_code BIGINT, 
  f_enabled_mark INTEGER, 
  f_creator_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_creator_user_id VARCHAR(50), 
  f_last_modify_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_last_modify_user_id VARCHAR(50), 
  f_delete_mark INTEGER, 
  f_delete_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_delete_user_id VARCHAR(50), 
  f_tenant_id VARCHAR(50), 
  f_start_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_end_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_account_num BIGINT, 
  f_type INTEGER, 
  f_db_type VARCHAR(50), 
  f_unit_info_json TEXT, 
  f_user_info_json TEXT,
   PRIMARY KEY (f_id)
);
COMMENT ON TABLE base_tenant IS '租户表';
COMMENT ON COLUMN base_tenant.f_id IS '自然主键';
COMMENT ON COLUMN base_tenant.f_en_code IS '编号';
COMMENT ON COLUMN base_tenant.f_full_name IS '名称';
COMMENT ON COLUMN base_tenant.f_db_name IS '服务名称';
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
COMMENT ON COLUMN base_tenant.f_tenant_id IS '租户主键';
COMMENT ON COLUMN base_tenant.f_start_time IS '起始时间';
COMMENT ON COLUMN base_tenant.f_end_time IS '过期时间';
COMMENT ON COLUMN base_tenant.f_account_num IS '账号额度';
COMMENT ON COLUMN base_tenant.f_type IS '类型(0-库隔离 1-id隔离 2-连接隔离)';
COMMENT ON COLUMN base_tenant.f_db_type IS '数据库类型';
COMMENT ON COLUMN base_tenant.f_unit_info_json IS '单位信息';
COMMENT ON COLUMN base_tenant.f_user_info_json IS '联系人信息';

CREATE TABLE base_tenant_account (
  f_id VARCHAR(50) NOT NULL, 
  f_account VARCHAR(50), 
  f_password VARCHAR(50), 
  f_real_name VARCHAR(50), 
  f_gender INTEGER, 
  f_is_administrator INTEGER, 
  f_description VARCHAR(500), 
  f_sort_code BIGINT, 
  f_enabled_mark INTEGER, 
  f_creator_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_creator_user_id VARCHAR(50), 
  f_last_modify_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_last_modify_user_id VARCHAR(50), 
  f_delete_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_delete_user_id VARCHAR(50), 
  f_delete_mark INTEGER, 
  f_tenant_id VARCHAR(50), 
  f_mobile_phone VARCHAR(50),
   PRIMARY KEY (f_id)
);
COMMENT ON TABLE base_tenant_account IS '用户信息';
COMMENT ON COLUMN base_tenant_account.f_id IS '自然主键';
COMMENT ON COLUMN base_tenant_account.f_account IS '账户';
COMMENT ON COLUMN base_tenant_account.f_password IS '密码';
COMMENT ON COLUMN base_tenant_account.f_real_name IS '姓名';
COMMENT ON COLUMN base_tenant_account.f_gender IS '性别';
COMMENT ON COLUMN base_tenant_account.f_is_administrator IS '是否管理员';
COMMENT ON COLUMN base_tenant_account.f_description IS '描述';
COMMENT ON COLUMN base_tenant_account.f_sort_code IS '排序';
COMMENT ON COLUMN base_tenant_account.f_enabled_mark IS '有效标志';
COMMENT ON COLUMN base_tenant_account.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_tenant_account.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_tenant_account.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_tenant_account.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_tenant_account.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_tenant_account.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_tenant_account.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_tenant_account.f_tenant_id IS '租户主键';
COMMENT ON COLUMN base_tenant_account.f_mobile_phone IS '手机号码';

CREATE TABLE base_tenant_authorize (
  f_id VARCHAR(50) NOT NULL, 
  f_module_id VARCHAR(50), 
  f_url_address VARCHAR(500), 
  f_tenant_id VARCHAR(50), 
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
COMMENT ON TABLE base_tenant_authorize IS '租户权限';
COMMENT ON COLUMN base_tenant_authorize.f_id IS '自然主键';
COMMENT ON COLUMN base_tenant_authorize.f_module_id IS '未授权菜单id';
COMMENT ON COLUMN base_tenant_authorize.f_url_address IS '功能地址';
COMMENT ON COLUMN base_tenant_authorize.f_tenant_id IS '租户主键';
COMMENT ON COLUMN base_tenant_authorize.f_sort_code IS '排序';
COMMENT ON COLUMN base_tenant_authorize.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_tenant_authorize.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_tenant_authorize.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_tenant_authorize.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_tenant_authorize.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_tenant_authorize.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_tenant_authorize.f_delete_user_id IS '删除用户';

CREATE TABLE base_tenant_link (
  f_id VARCHAR(50) NOT NULL, 
  f_full_name VARCHAR(50), 
  f_config_type INTEGER, 
  f_host VARCHAR(50), 
  f_port INTEGER, 
  f_user_name VARCHAR(50), 
  f_password VARCHAR(50), 
  f_service_name VARCHAR(50), 
  f_description TEXT, 
  f_sort_code BIGINT, 
  f_enabled_mark INTEGER, 
  f_creator_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_creator_user_id VARCHAR(50), 
  f_last_modify_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_last_modify_user_id VARCHAR(50), 
  f_delete_mark INTEGER, 
  f_delete_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_delete_user_id VARCHAR(50), 
  f_db_schema VARCHAR(50), 
  f_table_space VARCHAR(50), 
  f_oracle_param TEXT, 
  f_connection_str TEXT, 
  f_tenant_id VARCHAR(50), 
  f_db_type VARCHAR(50),
   PRIMARY KEY (f_id)
);
COMMENT ON TABLE base_tenant_link IS '租户数据连接';
COMMENT ON COLUMN base_tenant_link.f_id IS '自然主键';
COMMENT ON COLUMN base_tenant_link.f_full_name IS '连接名称';
COMMENT ON COLUMN base_tenant_link.f_config_type IS '配置类型（0：主，1：从）';
COMMENT ON COLUMN base_tenant_link.f_host IS '主机地址';
COMMENT ON COLUMN base_tenant_link.f_port IS '端口';
COMMENT ON COLUMN base_tenant_link.f_user_name IS '用户';
COMMENT ON COLUMN base_tenant_link.f_password IS '密码';
COMMENT ON COLUMN base_tenant_link.f_service_name IS '服务名称';
COMMENT ON COLUMN base_tenant_link.f_description IS '描述';
COMMENT ON COLUMN base_tenant_link.f_sort_code IS '排序';
COMMENT ON COLUMN base_tenant_link.f_enabled_mark IS '有效标志';
COMMENT ON COLUMN base_tenant_link.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_tenant_link.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_tenant_link.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_tenant_link.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_tenant_link.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_tenant_link.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_tenant_link.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_tenant_link.f_db_schema IS '表模式';
COMMENT ON COLUMN base_tenant_link.f_table_space IS '表空间';
COMMENT ON COLUMN base_tenant_link.f_oracle_param IS 'oracle参数';
COMMENT ON COLUMN base_tenant_link.f_connection_str IS '自定义连接语句';
COMMENT ON COLUMN base_tenant_link.f_tenant_id IS '租户id';
COMMENT ON COLUMN base_tenant_link.f_db_type IS '数据库类型';

CREATE TABLE base_tenant_log (
  f_id VARCHAR(255) NOT NULL, 
  f_tenant_id VARCHAR(50), 
  f_login_account VARCHAR(50), 
  f_login_ip_address VARCHAR(50), 
  f_login_ip_address_name VARCHAR(50), 
  f_login_source_website VARCHAR(255), 
  f_login_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_description VARCHAR(500), 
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
COMMENT ON TABLE base_tenant_log IS '租户日志表';
COMMENT ON COLUMN base_tenant_log.f_id IS '自然主键';
COMMENT ON COLUMN base_tenant_log.f_tenant_id IS '租户主键';
COMMENT ON COLUMN base_tenant_log.f_login_account IS '登录账户';
COMMENT ON COLUMN base_tenant_log.f_login_ip_address IS 'IP地址';
COMMENT ON COLUMN base_tenant_log.f_login_ip_address_name IS 'IP所在城市';
COMMENT ON COLUMN base_tenant_log.f_login_source_website IS '来源网站';
COMMENT ON COLUMN base_tenant_log.f_login_time IS '登录时间';
COMMENT ON COLUMN base_tenant_log.f_description IS '描述';
COMMENT ON COLUMN base_tenant_log.f_sort_code IS '排序';
COMMENT ON COLUMN base_tenant_log.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_tenant_log.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_tenant_log.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_tenant_log.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_tenant_log.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_tenant_log.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_tenant_log.f_delete_user_id IS '删除用户';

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

INSERT INTO base_tenant_account (f_id, f_account, f_password, f_real_name, f_gender, f_is_administrator, f_description, f_sort_code, f_enabled_mark, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id, f_mobile_phone) VALUES ('47ff0279-aa26a4fbeb59f630c8776f759', 'admin', '14e1b600b1fd579f47433b88e8d85291', '管理员', 1, 1, 'admin', 1, 1, '2021-09-18 18:01:08', '1', NULL, NULL, NULL, NULL, NULL, NULL, NULL);

