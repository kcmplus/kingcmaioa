CREATE TABLE base_action (
  f_en_code VARCHAR(255) NULL COMMENT '动作编码', 
  f_description VARCHAR(255) NULL COMMENT '说明', 
  f_full_name VARCHAR(50) NULL COMMENT '动作名称', 
  f_id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_type INT NULL COMMENT '是否系统（1-系统，2-自定义）', 
  f_enabled_mark VARCHAR(11) NULL COMMENT '启用0,禁用1',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='动作管理';

CREATE TABLE base_advanced_query_scheme (
  f_id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  f_full_name VARCHAR(200) NULL COMMENT '方案名称', 
  f_match_logic VARCHAR(20) NULL COMMENT '匹配逻辑', 
  f_condition_json LONGTEXT NULL COMMENT '条件规则Json', 
  f_module_id VARCHAR(50) NULL COMMENT '菜单主键', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='高级查询方案';

CREATE TABLE base_ai (
  f_id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  f_full_name VARCHAR(200) NULL COMMENT '名称', 
  f_model VARCHAR(200) NULL COMMENT '模型', 
  f_baseurl VARCHAR(255) NULL COMMENT '路径', 
  f_credential VARCHAR(255) NULL COMMENT '凭证', 
  f_enabled_mark INT NULL COMMENT '有效标志(0-禁用，1-启用)', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_description VARCHAR(500) NULL COMMENT '描述或说明', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='ai配置';

CREATE TABLE base_ai_agent (
  f_id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  f_version_id VARCHAR(50) NULL COMMENT '版本id', 
  f_full_name VARCHAR(200) NULL COMMENT '名称', 
  f_icon VARCHAR(200) NULL COMMENT '图标', 
  f_icon_background VARCHAR(50) NULL COMMENT '背景颜色', 
  f_type INT NULL COMMENT '类型 0 系统 1自定义', 
  f_state INT NULL COMMENT '状态 0 未发布, 1 已发布', 
  f_description VARCHAR(500) NULL COMMENT '描述或说明', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_enabled_mark INT NULL COMMENT '有效标志(0-禁用，1-启用)', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='智能体信息';

CREATE TABLE base_ai_agent_chat (
  f_id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  f_full_name VARCHAR(200) NULL COMMENT '会话标题', 
  f_description VARCHAR(500) NULL COMMENT '描述', 
  f_enabled_mark INT NULL COMMENT '有效标志', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='ai智能体会话列表';

CREATE TABLE base_ai_agent_history (
  f_id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  f_chat_id VARCHAR(50) NULL COMMENT '会话id', 
  f_question_text LONGTEXT NULL COMMENT '问题内容', 
  f_content LONGTEXT NULL COMMENT '会话内容', 
  f_type INT NULL COMMENT '类型（0-ai，1-用户）', 
  f_knowledge_json LONGTEXT NULL COMMENT '知识库', 
  f_mcp_json LONGTEXT NULL COMMENT 'mcp', 
  f_tool_json LONGTEXT NULL COMMENT '工具', 
  f_skills_json LONGTEXT NULL COMMENT 'skills', 
  f_description VARCHAR(500) NULL COMMENT '描述', 
  f_enabled_mark INT NULL COMMENT '有效标志', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='ai智能体会话记录';

CREATE TABLE base_ai_agent_prompt (
  f_id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  f_full_name VARCHAR(200) NULL COMMENT '名称', 
  f_call_word LONGTEXT NULL COMMENT '提示词', 
  f_type INT NULL COMMENT '类型', 
  f_description VARCHAR(500) NULL COMMENT '描述或说明', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_enabled_mark INT NULL COMMENT '有效标志(0-禁用，1-启用)', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='智能体提示词';

CREATE TABLE base_ai_agent_version (
  f_id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  f_model_id VARCHAR(50) NULL COMMENT '模型配置id', 
  f_agent_id VARCHAR(50) NULL COMMENT '智能体id', 
  f_version VARCHAR(50) NULL COMMENT '版本', 
  f_config_json VARCHAR(1000) NULL COMMENT '模型配置json', 
  f_chart_json LONGTEXT NULL COMMENT '对话', 
  f_knowledge_json LONGTEXT NULL COMMENT '知识', 
  f_skill_json LONGTEXT NULL COMMENT '技能', 
  f_call_word LONGTEXT NULL COMMENT '角色提示词', 
  f_status INT NULL COMMENT '版本状态', 
  f_description VARCHAR(500) NULL COMMENT '描述或说明', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_enabled_mark INT NULL COMMENT '有效标志', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='智能体版本';

CREATE TABLE base_ai_chat (
  f_id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  f_full_name VARCHAR(200) NULL COMMENT '会话标题', 
  f_enabled_mark INT NULL COMMENT '有效标志', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='ai会话列表';

CREATE TABLE base_ai_default_model (
  f_id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  f_model_id VARCHAR(50) NULL COMMENT '模型id', 
  f_supplier_id VARCHAR(50) NULL COMMENT '供应商id', 
  f_full_name VARCHAR(200) NULL COMMENT '名称', 
  f_tag_code VARCHAR(50) NULL COMMENT '标签编码', 
  f_code VARCHAR(200) NULL COMMENT '编码', 
  f_config_json VARCHAR(1000) NULL COMMENT '模型配置json', 
  f_type VARCHAR(255) NULL COMMENT '类型', 
  f_icon VARCHAR(200) NULL COMMENT '图标', 
  f_description VARCHAR(500) NULL COMMENT '描述或说明', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_enabled_mark INT NULL COMMENT '有效标志', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='ai模型';

CREATE TABLE base_ai_document (
  f_id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  f_knowledge_id VARCHAR(200) NULL COMMENT '知识库id', 
  f_full_name VARCHAR(200) NULL COMMENT '名称', 
  f_file_size VARCHAR(250) NULL COMMENT '大小', 
  f_file_path VARCHAR(2000) NULL COMMENT '文件路径', 
  f_url VARCHAR(2000) NULL COMMENT '网页路径', 
  f_num INT NULL COMMENT '分段数量', 
  f_way INT NULL COMMENT '分段方式 0 普通, 1 语义, 2 AI', 
  f_way_json LONGTEXT NULL COMMENT '分段配置json', 
  f_type INT NULL COMMENT '类型 0 本地, 1 在线, 2 自定义', 
  f_state INT NULL COMMENT '状态 0 待学习, 1 学习成功, 2 学习失败', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_enabled_mark INT NULL COMMENT '有效标志(0-禁用，1-启用)', 
  f_description VARCHAR(500) NULL COMMENT '描述或说明', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='知识库文档';

CREATE TABLE base_ai_history (
  f_id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  f_chat_id VARCHAR(50) NULL COMMENT '会话id', 
  f_question_text LONGTEXT NULL COMMENT '问题内容', 
  f_content LONGTEXT NULL COMMENT '会话内容', 
  f_type INT NULL COMMENT '类型（0-ai，1-用户）', 
  f_enabled_mark INT NULL COMMENT '有效标志', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='ai会话记录';

CREATE TABLE base_ai_knowledge (
  f_id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  f_model_id VARCHAR(200) NULL COMMENT '模型id', 
  f_supplier_id VARCHAR(50) NULL COMMENT '供应商id', 
  f_full_name VARCHAR(200) NULL COMMENT '名称', 
  f_icon VARCHAR(250) NULL COMMENT '图标', 
  f_icon_background VARCHAR(50) NULL COMMENT '背景颜色', 
  f_way INT NULL COMMENT '分段方式 0 普通, 1 语义, 2 AI', 
  f_way_json LONGTEXT NULL COMMENT '分段配置json', 
  f_enabled_mark INT NULL COMMENT '有效标志(0-禁用，1-启用)', 
  f_description VARCHAR(500) NULL COMMENT '描述或说明', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='知识库信息';

CREATE TABLE base_ai_mcp (
  f_id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  f_full_name VARCHAR(200) NULL COMMENT '名称', 
  f_icon VARCHAR(2000) NULL COMMENT '图标', 
  f_mcp_type INT NULL COMMENT 'mcp类型 0.sse 1.http 2.stdio', 
  f_mcp_json LONGTEXT NULL COMMENT 'mcpJson', 
  f_state INT NULL COMMENT '同步 0.未同步 1.已同步', 
  f_num INT NULL COMMENT '数量', 
  f_description VARCHAR(500) NULL COMMENT '描述或说明', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_enabled_mark INT NULL COMMENT '有效标志(0-禁用，1-启用)', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='MCP';

CREATE TABLE base_ai_mcp_tool (
  f_id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  f_mcp_id VARCHAR(50) NULL COMMENT 'mcp主键', 
  f_full_name VARCHAR(200) NULL COMMENT '名称', 
  f_en_code VARCHAR(200) NULL COMMENT '编码', 
  f_tool_json LONGTEXT NULL COMMENT '参数', 
  f_description LONGTEXT NULL COMMENT '描述或说明', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_enabled_mark INT NULL COMMENT '有效标志(0-禁用，1-启用)', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='MCP工具';

CREATE TABLE base_ai_model (
  f_id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  f_supplier_id VARCHAR(50) NULL COMMENT '供应商id', 
  f_full_name VARCHAR(200) NULL COMMENT '名称', 
  f_model VARCHAR(200) NULL COMMENT '模型', 
  f_type VARCHAR(1000) NULL COMMENT '类型', 
  f_vector_table_name VARCHAR(200) NULL COMMENT '向量表', 
  f_enabled_mark INT NULL COMMENT '有效标志(0-禁用，1-启用)', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_description VARCHAR(500) NULL COMMENT '描述或说明', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='ai模型';

CREATE TABLE base_ai_serve (
  f_id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  f_agent_id VARCHAR(50) NULL COMMENT '智能体主键', 
  f_en_code VARCHAR(50) NULL COMMENT '编码', 
  f_full_name VARCHAR(200) NULL COMMENT '名称', 
  f_type INT NULL COMMENT '类型 0 系统 1自定义', 
  f_description VARCHAR(500) NULL COMMENT '描述或说明', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_enabled_mark INT NULL COMMENT '有效标志(0-禁用，1-启用)', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='智能服务';

CREATE TABLE base_ai_skills (
  f_id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  f_full_name VARCHAR(200) NULL COMMENT '名称', 
  f_icon VARCHAR(2000) NULL COMMENT '图标', 
  f_en_code VARCHAR(255) NULL COMMENT '编码', 
  f_skills_json LONGTEXT NULL COMMENT '扩展属性', 
  f_description VARCHAR(500) NULL COMMENT '描述或说明', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_enabled_mark INT NULL COMMENT '有效标志(0-禁用，1-启用)', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='skills';

CREATE TABLE base_ai_supplier (
  f_id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  f_en_code VARCHAR(200) NULL COMMENT '编码', 
  f_full_name VARCHAR(200) NULL COMMENT '名称', 
  f_url VARCHAR(255) NULL COMMENT '地址', 
  f_credential VARCHAR(255) NULL COMMENT '密钥', 
  f_icon VARCHAR(250) NULL COMMENT '图标', 
  f_background_color VARCHAR(50) NULL COMMENT '图标背景色', 
  f_enabled_mark INT NULL COMMENT '有效标志(0-禁用，1-启用)', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_description VARCHAR(500) NULL COMMENT '描述或说明', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='ai供应商';

CREATE TABLE base_ai_tool (
  f_id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  f_full_name VARCHAR(200) NULL COMMENT '名称', 
  f_icon VARCHAR(2000) NULL COMMENT '图标', 
  f_en_code VARCHAR(200) NULL COMMENT '编码', 
  f_tool_json LONGTEXT NULL COMMENT '参数', 
  f_description VARCHAR(500) NULL COMMENT '描述或说明', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_enabled_mark INT NULL COMMENT '有效标志(0-禁用，1-启用)', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='工具';

CREATE TABLE base_app_data (
  f_id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  f_object_type VARCHAR(50) NULL COMMENT '对象类型', 
  f_object_id VARCHAR(50) NULL COMMENT '对象主键', 
  f_object_data LONGTEXT NULL COMMENT '对象json', 
  f_description VARCHAR(500) NULL COMMENT '描述或说明', 
  f_enabled_mark INT NULL COMMENT '有效标志(0-禁用，1-启用)', 
  f_system_id VARCHAR(50) NULL COMMENT '系统id', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='app常用数据';

CREATE TABLE base_authorize (
  f_id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  f_item_type VARCHAR(50) NULL COMMENT '项目类型', 
  f_item_id VARCHAR(50) NULL COMMENT '项目主键', 
  f_object_type VARCHAR(50) NULL COMMENT '对象类型', 
  f_object_id VARCHAR(50) NULL COMMENT '对象主键', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_org_id VARCHAR(50) NULL COMMENT '组织主键',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='操作权限';

CREATE TABLE base_bill_num (
  f_id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  f_rule_id VARCHAR(50) NULL COMMENT '单据规则id', 
  f_visual_id VARCHAR(50) NULL COMMENT '功能id', 
  f_flow_id VARCHAR(50) NULL COMMENT '流程id', 
  f_rule_config LONGTEXT NULL COMMENT '规则配置', 
  f_date_value VARCHAR(50) NULL COMMENT '时间规则值：用于判断是否重置', 
  f_num INT NULL COMMENT '单据递增序号', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='单据规则记录';

CREATE TABLE base_bill_rule (
  f_id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  f_full_name VARCHAR(200) NULL COMMENT '单据名称', 
  f_en_code VARCHAR(200) NULL COMMENT '单据编号', 
  f_prefix VARCHAR(50) NULL COMMENT '单据前缀', 
  f_date_format VARCHAR(50) NULL COMMENT '日期格式', 
  f_digit INT NULL COMMENT '流水位数', 
  f_start_number VARCHAR(50) NULL COMMENT '流水起始', 
  f_example VARCHAR(100) NULL COMMENT '流水范例', 
  f_this_number INT NULL COMMENT '当前流水号', 
  f_output_number VARCHAR(100) NULL COMMENT '输出流水号', 
  f_description VARCHAR(500) NULL COMMENT '描述或说明', 
  f_enabled_mark INT NULL COMMENT '有效标志(0-禁用，1-启用)', 
  f_category VARCHAR(50) NULL COMMENT '业务分类', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_type INT NULL COMMENT '方式 1-时间格式，2-随机数编号，3-UUID', 
  f_random_digit INT NULL COMMENT '随机数位数', 
  f_random_type INT NULL COMMENT '随机数类型', 
  f_suffix VARCHAR(50) NULL COMMENT '单据后缀',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='单据规则';

CREATE TABLE base_business_category (
  f_id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  f_full_name VARCHAR(200) NULL COMMENT '名称', 
  f_parent_id VARCHAR(255) NULL COMMENT '上级id', 
  f_en_code VARCHAR(255) NULL COMMENT '编码', 
  f_enabled_mark INT NULL COMMENT '有效标志(0-禁用，1-启用)', 
  f_type INT NOT NULL COMMENT '类型(0-系统，1-自建)', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_description VARCHAR(500) NULL COMMENT '描述或说明', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='业务类别';

CREATE TABLE base_code_num (
  f_id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  f_type VARCHAR(50) NULL COMMENT '编码分类', 
  f_date_value INT NULL COMMENT '日期：用于判断是否重置', 
  f_num INT NULL COMMENT '单据递增序号', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='编码序号';

CREATE TABLE base_columns_purview (
  f_id VARCHAR(50) NOT NULL COMMENT '主键Id', 
  f_field_list LONGTEXT NULL COMMENT '列表字段数组', 
  f_module_id VARCHAR(50) NULL COMMENT '模块ID', 
  f_enabled_mark INT NULL COMMENT '有效标志(0-禁用，1-启用)', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='模块列表权限';

CREATE TABLE base_common_fields (
  f_id VARCHAR(50) NOT NULL COMMENT '主键', 
  f_category VARCHAR(50) NULL COMMENT '分类（1-缺省字段,2-常用字段）', 
  f_type INT NULL COMMENT '是否系统（1-系统, 2-自定义）', 
  f_field_name VARCHAR(50) NULL COMMENT '列说名', 
  f_data_type VARCHAR(50) NULL COMMENT '类型', 
  f_data_length VARCHAR(50) NULL COMMENT '长度', 
  f_allow_null INT NULL COMMENT '是否为空（1允许，0不允许）', 
  f_allow_delete INT NULL COMMENT '允许删除（1允许，0不允许）', 
  f_field VARCHAR(50) NULL COMMENT '列名', 
  f_description VARCHAR(500) NULL COMMENT '描述或说明', 
  f_enabled_mark INT NULL COMMENT '有效标志(0-禁用，1-启用)', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='常用表字段';

CREATE TABLE base_common_variate (
  f_id VARCHAR(50) NOT NULL COMMENT '主键', 
  f_field VARCHAR(50) NULL COMMENT '变量名称', 
  f_description VARCHAR(500) NULL COMMENT '描述或说明', 
  f_value LONGTEXT NULL COMMENT '变量值', 
  f_expression LONGTEXT NULL COMMENT '表达式', 
  f_type INT NULL COMMENT '类型（0-公有 1-私有）', 
  f_enabled_mark INT NULL COMMENT '有效标志(0-禁用，1-启用)', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='公有变量表';

CREATE TABLE base_common_words (
  f_id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  f_system_ids VARCHAR(4000) NULL COMMENT '应用id', 
  f_common_words_text VARCHAR(4000) NULL COMMENT '常用语', 
  f_common_words_type INT NULL COMMENT '常用语类型(0:系统,1:个人)', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_enabled_mark INT NULL COMMENT '有效标志', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_uses_num BIGINT NULL COMMENT '使用次数',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='常用语';

CREATE TABLE base_data_base (
  f_id VARCHAR(50) NOT NULL COMMENT '主键_id', 
  f_full_name VARCHAR(50) NULL COMMENT '名称', 
  f_icon VARCHAR(255) NULL COMMENT '图标', 
  f_db_type VARCHAR(50) DEFAULT '0' NULL COMMENT '驱动类型', 
  f_db_drive VARCHAR(255) NULL COMMENT '驱动', 
  f_db_url VARCHAR(255) NULL COMMENT '连接', 
  f_type INT NULL COMMENT '是否系统（1-系统, 2-自定义）', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='数据库管理';

CREATE TABLE base_data_interface (
  f_id VARCHAR(50) NOT NULL COMMENT '主键ID', 
  f_full_name VARCHAR(200) NULL COMMENT '名称', 
  f_en_code VARCHAR(200) NULL COMMENT '编码', 
  f_category VARCHAR(50) NULL COMMENT '分类', 
  f_has_page INT NULL COMMENT '分页(0-禁用，1-启用)', 
  f_is_postposition INT NULL COMMENT '后置接口(0-否 1-是)', 
  f_data_config_json LONGTEXT NULL, 
  f_data_count_json LONGTEXT NULL, 
  f_data_echo_json LONGTEXT NULL, 
  f_data_exception_json LONGTEXT NULL COMMENT '异常验证json', 
  f_data_js_json LONGTEXT NULL, 
  f_parameter_json LONGTEXT NULL COMMENT '参数json', 
  f_field_json LONGTEXT NULL COMMENT '字段JSON', 
  f_description VARCHAR(500) NULL COMMENT '描述或说明', 
  f_enabled_mark INT NULL COMMENT '有效标志(0-禁用，1-启用)', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_type INT NULL COMMENT '类型(1-sql操作，2-api操作,3-静态数据)', 
  f_action INT NULL COMMENT '动作(1-增加，2-修改，3-查询，4-删除)',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='数据接口';

CREATE TABLE base_data_interface_log (
  f_id VARCHAR(50) NOT NULL COMMENT '主键id', 
  f_invok_time datetime(0) NULL COMMENT '调用时间', 
  f_user_id VARCHAR(50) NULL COMMENT '调用者id', 
  f_invok_ip VARCHAR(50) NULL COMMENT '请求ip', 
  f_invok_device VARCHAR(500) NULL COMMENT '请求设备', 
  f_invok_type VARCHAR(50) NULL COMMENT '请求类型', 
  f_invok_waste_time INT NULL COMMENT '请求耗时', 
  f_oauth_app_id VARCHAR(50) NULL COMMENT '接口授权AppId', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_full_name VARCHAR(255) NULL COMMENT '接口名称', 
  f_en_code VARCHAR(255) NULL COMMENT '接口编码', 
  f_invok_url VARCHAR(255) NULL COMMENT '请求路径',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='数据接口调用日志';

CREATE TABLE base_data_interface_oauth (
  f_id VARCHAR(50) NOT NULL COMMENT '主键', 
  f_app_id VARCHAR(200) NOT NULL COMMENT '应用id', 
  f_app_name VARCHAR(50) NOT NULL COMMENT '应用名称', 
  f_verify_signature INT NULL COMMENT '验证签名', 
  f_useful_life datetime(0) NULL COMMENT '使用期限', 
  f_white_list LONGTEXT NULL COMMENT '白名单', 
  f_black_list LONGTEXT NULL COMMENT '黑名单', 
  f_data_interface_ids LONGTEXT NULL COMMENT '接口列表', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_enabled_mark INT NULL COMMENT '状态', 
  f_description VARCHAR(500) NULL COMMENT '说明', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='接口认证';

CREATE TABLE base_data_interface_user (
  f_id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  f_user_id VARCHAR(50) NULL COMMENT '用户主键', 
  f_user_key VARCHAR(50) NULL COMMENT '用户密钥', 
  f_oauth_id VARCHAR(50) NULL COMMENT '接口认证主键', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='接口认证用户';

CREATE TABLE base_data_interface_variate (
  f_id VARCHAR(50) NOT NULL COMMENT '主键id', 
  f_interface_id VARCHAR(50) NOT NULL COMMENT '数据接口id', 
  f_full_name VARCHAR(200) NULL COMMENT '变量名', 
  f_expression VARCHAR(500) NULL COMMENT '表达式', 
  f_value LONGTEXT NULL COMMENT '变量值', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_field VARCHAR(50) NULL COMMENT '映射字段',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='数据接口变量';

CREATE TABLE base_data_set (
  f_id VARCHAR(50) NOT NULL COMMENT '主键_id', 
  f_object_type VARCHAR(50) NULL COMMENT '关联数据类型', 
  f_full_name VARCHAR(255) NOT NULL COMMENT '数据集名称', 
  f_data_config_json LONGTEXT NULL COMMENT '数据sql语句', 
  f_parameter_json LONGTEXT NULL COMMENT '输入参数', 
  f_field_json LONGTEXT NULL COMMENT '显示字段', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_description VARCHAR(500) NULL COMMENT '描述或说明', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_type INT NULL COMMENT '类型：1-sql语句，2-api，3-静态数据', 
  f_en_code VARCHAR(50) NULL COMMENT '编码', 
  f_category VARCHAR(50) NULL COMMENT '分类（字典）', 
  f_action INT NULL COMMENT '动作(1-增加，2-修改，3-查询，4-删除)', 
  f_return_type INT NULL COMMENT '输出类型(1-列表，2-键值对)', 
  f_variate_out INT NULL COMMENT '变量输出(0-否，1-是)', 
  f_has_page INT NULL COMMENT '分页(0-禁用，1-启用)', 
  f_data_echo_json LONGTEXT NULL COMMENT '数据回显json', 
  f_data_exception_json LONGTEXT NULL COMMENT '异常验证json', 
  f_data_js_json LONGTEXT NULL COMMENT '数据处理json', 
  f_enabled_mark INT NULL COMMENT '有效标志(0-禁用，1-启用)',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='数据集';

CREATE TABLE base_data_set_relation (
  f_id VARCHAR(50) NOT NULL COMMENT '主键_id', 
  f_interface_id VARCHAR(50) NULL COMMENT '接口id', 
  f_object_id VARCHAR(50) NULL COMMENT '数据id', 
  f_object_type VARCHAR(50) NULL COMMENT '数据类型（printVersion、reportVersion）', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='数据集关联表';

CREATE TABLE base_data_type (
  f_id VARCHAR(50) NOT NULL COMMENT '主键_id', 
  f_full_name VARCHAR(50) NULL COMMENT '名称', 
  f_en_code VARCHAR(50) NULL COMMENT '编码', 
  f_kingcmaioa_key VARCHAR(255) NULL COMMENT '控件类型', 
  f_type INT DEFAULT 0 NULL COMMENT '是否系统（1-系统, 2-自定义）', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='基准数据类型';

CREATE TABLE base_data_type_mapping (
  f_id VARCHAR(50) NOT NULL COMMENT '主键_id', 
  f_kingcmaioa_key VARCHAR(50) NULL COMMENT '控件类型', 
  f_type_id VARCHAR(50) NULL COMMENT '基准数据类型id', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='控件映射';

CREATE TABLE base_data_type_relation (
  f_id VARCHAR(50) NOT NULL COMMENT '主键_id', 
  f_base_id VARCHAR(50) NULL COMMENT '数据库类型id', 
  f_en_code VARCHAR(50) NULL COMMENT '编码', 
  f_type_id VARCHAR(50) NULL COMMENT '基准数据类型id', 
  f_type INT NULL COMMENT '是否系统（1-系统, 2-自定义）', 
  f_length_default INT NULL COMMENT '长度默认值', 
  f_length_max INT NULL COMMENT '长度最大值', 
  f_length_min INT NULL COMMENT '长度最小值', 
  f_precision_default INT NULL COMMENT '精度默认值', 
  f_precision_max INT NULL COMMENT '精度最大值', 
  f_precision_min INT NULL COMMENT '精度最小值', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='数据库字段类型映射';

CREATE TABLE base_db_link (
  f_id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  f_full_name VARCHAR(200) NULL COMMENT '连接名称', 
  f_db_type VARCHAR(50) NULL COMMENT '连接驱动', 
  f_host VARCHAR(50) NULL COMMENT '主机地址', 
  f_port INT NULL COMMENT '端口', 
  f_user_name VARCHAR(50) NULL COMMENT '用户', 
  f_password VARCHAR(100) NULL COMMENT '密码', 
  f_service_name VARCHAR(50) NULL COMMENT '服务名称', 
  f_description VARCHAR(500) NULL COMMENT '描述或说明', 
  f_db_schema VARCHAR(50) NULL COMMENT '模式', 
  f_table_space VARCHAR(50) NULL COMMENT '表空间', 
  f_oracle_param VARCHAR(500) NULL COMMENT 'oracle连接参数', 
  f_oracle_extend INT NULL COMMENT 'Oracle扩展开关 1:开启 0:关闭', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='数据连接';

CREATE TABLE base_dictionary_data (
  f_id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  f_parent_id VARCHAR(50) NULL COMMENT '上级', 
  f_full_name VARCHAR(200) NULL COMMENT '名称', 
  f_en_code VARCHAR(200) NULL COMMENT '编号', 
  f_simple_spelling VARCHAR(500) NULL COMMENT '拼音', 
  f_is_default INT NULL COMMENT '默认', 
  f_description VARCHAR(500) NULL COMMENT '描述', 
  f_enabled_mark INT NULL COMMENT '有效标志', 
  f_dictionary_type_id VARCHAR(50) NULL COMMENT '类别主键', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='字典数据';

CREATE TABLE base_dictionary_type (
  f_id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  f_parent_id VARCHAR(50) NULL COMMENT '上级', 
  f_full_name VARCHAR(200) NULL COMMENT '名称', 
  f_en_code VARCHAR(200) NULL COMMENT '编号', 
  f_is_tree INT NULL COMMENT '树形', 
  f_type INT NULL COMMENT '类型 1 系统 0 业务', 
  f_description VARCHAR(500) NULL COMMENT '描述或说明', 
  f_enabled_mark INT NULL COMMENT '有效标志(0-禁用，1-启用)', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='字典分类';

CREATE TABLE base_file (
  f_id VARCHAR(50) NOT NULL COMMENT '主键id', 
  f_file_version VARCHAR(500) NULL COMMENT '文件版本', 
  f_file_name VARCHAR(500) NULL COMMENT '文件名', 
  f_type INT NULL COMMENT '上传方式: 1.local 本地上传 2.http http上传 3.create 新建', 
  f_url VARCHAR(500) NULL COMMENT 'http上传的url', 
  f_old_file_version_id VARCHAR(500) NULL COMMENT '历史版本id', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='文件在线编辑';

CREATE TABLE base_group (
  f_id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  f_full_name VARCHAR(200) NULL COMMENT '名称', 
  f_en_code VARCHAR(200) NULL COMMENT '编码', 
  f_description VARCHAR(500) NULL COMMENT '描述或说明', 
  f_enabled_mark INT NULL COMMENT '有效标志(0-禁用，1-启用)', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='分组管理';

CREATE TABLE base_im_content (
  f_id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  f_send_user_id VARCHAR(50) NULL COMMENT '发送者', 
  f_send_time datetime(0) NULL COMMENT '发送时间', 
  f_receive_user_id VARCHAR(50) NULL COMMENT '接收者', 
  f_receive_time datetime(0) NULL COMMENT '接收时间', 
  f_content LONGTEXT NULL COMMENT '内容', 
  f_content_type VARCHAR(50) NULL COMMENT '内容类型：text、img、file', 
  f_enabled_mark INT NULL COMMENT '有效标志(0-未读，1-已读)', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='聊天内容';

CREATE TABLE base_im_reply (
  f_id VARCHAR(50) NOT NULL COMMENT '主键', 
  f_user_id VARCHAR(50) NULL COMMENT '用户主键', 
  f_receive_user_id VARCHAR(50) NULL COMMENT '接收用户', 
  f_receive_time datetime(0) NULL COMMENT '接收时间', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='聊天会话';

CREATE TABLE base_integrate (
  f_id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  f_full_name VARCHAR(200) NULL COMMENT '集成名称', 
  f_en_code VARCHAR(200) NULL COMMENT '集成编号', 
  f_template_json LONGTEXT NULL COMMENT '集成模板', 
  f_trigger_type INT NULL COMMENT '触发事件(1.新增 2.修改 3.删除)', 
  f_result_type INT NULL COMMENT '结果', 
  f_type INT NULL COMMENT '触发类型(1-事件，2-定时 )', 
  f_form_id VARCHAR(50) NULL COMMENT '表单id', 
  f_description VARCHAR(500) NULL COMMENT '描述或说明', 
  f_enabled_mark INT NULL COMMENT '有效标志(0-禁用，1-启用)', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='系统集成';

CREATE TABLE base_integrate_node (
  f_id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  f_task_id VARCHAR(50) NULL COMMENT '任务主键', 
  f_form_id VARCHAR(50) NULL COMMENT '表单主键', 
  f_node_type VARCHAR(50) NULL COMMENT '类型', 
  f_start_time datetime(0) NULL COMMENT '开始时间', 
  f_end_time datetime(0) NULL COMMENT '结束时间', 
  f_error_msg LONGTEXT NULL COMMENT '异常提示', 
  f_node_code VARCHAR(50) NULL COMMENT '节点编号', 
  f_node_name VARCHAR(50) NULL COMMENT '节点名称', 
  f_node_next VARCHAR(2000) NULL COMMENT '下节点', 
  f_result_type INT NULL COMMENT '是否完成', 
  f_node_property_json LONGTEXT NULL COMMENT '节点属性Json', 
  f_enabled_mark INT NULL COMMENT '有效标志(0-禁用，1-启用)', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_description VARCHAR(500) NULL COMMENT '描述或说明', 
  f_parent_id VARCHAR(50) NULL COMMENT '父节点id', 
  f_is_retry INT NULL COMMENT '能否重试',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='系统集成节点';

CREATE TABLE base_integrate_queue (
  f_id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  f_full_name VARCHAR(50) NULL COMMENT '集成名称', 
  f_integrate_id VARCHAR(200) NULL COMMENT '集成主键', 
  f_execution_time datetime(0) NULL COMMENT '执行时间', 
  f_state INT NULL COMMENT '状态', 
  f_enabled_mark INT NULL COMMENT '有效标志(0-禁用，1-启用)', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_description VARCHAR(4000) NULL COMMENT '描述', 
  f_sort_code BIGINT NULL COMMENT '排序',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='系统集成队列';

CREATE TABLE base_integrate_task (
  f_id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  f_process_id VARCHAR(50) NULL COMMENT '实例主键', 
  f_parent_time datetime(0) NULL COMMENT '父节点时间', 
  f_parent_id VARCHAR(50) NULL COMMENT '父节点id', 
  f_execution_time datetime(0) NULL COMMENT '执行时间', 
  f_template_json LONGTEXT NULL COMMENT '集成模板', 
  f_data LONGTEXT NULL COMMENT '数据', 
  f_data_id VARCHAR(50) NULL COMMENT '数据主键', 
  f_type INT NULL COMMENT '集成类型', 
  f_integrate_id VARCHAR(200) NULL COMMENT '集成主键', 
  f_result_type INT NULL COMMENT '结果', 
  f_description VARCHAR(500) NULL COMMENT '描述或说明', 
  f_enabled_mark INT NULL COMMENT '有效标志(0-失败，1-成功)', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='系统集成任务';

CREATE TABLE base_intg_supplier (
  f_id VARCHAR(50) NOT NULL COMMENT '主键id', 
  f_category VARCHAR(50) NULL COMMENT '分类-字典表供应商类型', 
  f_full_name VARCHAR(200) NULL COMMENT '名称', 
  f_en_code VARCHAR(200) NULL COMMENT '编码', 
  f_secret_id VARCHAR(50) NULL COMMENT '秘钥id', 
  f_secret_key VARCHAR(500) NULL COMMENT '秘钥key', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_description VARCHAR(500) NULL COMMENT '描述或说明', 
  f_enabled_mark INT NULL COMMENT '有效标志(0-禁用，1-启用)', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='集成中心-供应商';

CREATE TABLE base_intg_supplier_tpl (
  f_id VARCHAR(50) NOT NULL COMMENT '主键id', 
  f_full_name VARCHAR(200) NULL COMMENT '名称', 
  f_en_code VARCHAR(200) NULL COMMENT '编码', 
  f_message_type VARCHAR(50) NULL COMMENT '消息类型', 
  f_supplier_id VARCHAR(50) NULL COMMENT '供应商id', 
  f_content LONGTEXT NULL COMMENT '内容', 
  f_sms_signature VARCHAR(50) NULL COMMENT '短信签名', 
  f_description VARCHAR(500) NULL COMMENT '描述或说明', 
  f_enabled_mark INT NULL COMMENT '有效标志(0-禁用，1-启用)', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='供应商模板表';

CREATE TABLE base_language (
  f_id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  f_group_id VARCHAR(50) NULL COMMENT '翻译标记id', 
  f_en_code VARCHAR(200) NULL COMMENT '翻译标记', 
  f_full_name VARCHAR(500) NULL COMMENT '翻译内容', 
  f_language VARCHAR(50) NULL COMMENT '语种（数据字典添加）', 
  f_type INT NULL COMMENT '类型：0-客户端，1-java服务端，2-net服务端', 
  f_description VARCHAR(500) NULL COMMENT '描述', 
  f_enabled_mark INT NULL COMMENT '有效标志', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='字典数据';

CREATE TABLE base_message (
  f_id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  f_type INT NULL COMMENT '类型(1-公告 2-流程 3-系统 4-日程)', 
  f_title VARCHAR(200) NULL COMMENT '标题', 
  f_flow_type INT NULL COMMENT '流程类型(1:审批 2:委托)', 
  f_user_id VARCHAR(50) NULL COMMENT '用户id', 
  f_is_read INT NULL COMMENT '是否阅读(0-未读 1-已读 2-已读且回执)', 
  f_read_time datetime(0) NULL COMMENT '阅读时间', 
  f_read_count INT NULL COMMENT '阅读次数', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_body_text LONGTEXT NULL COMMENT '内容', 
  f_category VARCHAR(200) NULL COMMENT '业务类别', 
  f_monitor_id VARCHAR(50) NULL COMMENT '监控id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='消息实例';

CREATE TABLE base_module (
  f_id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  f_parent_id VARCHAR(50) NULL COMMENT '上级id', 
  f_type INT NULL COMMENT '类型(1-目录 2-页面 3-功能 4-字典 5-报表（原） 6-大屏 7-外链 8-门户, 9-流程，10-报表，11-回传)', 
  f_full_name VARCHAR(200) NULL COMMENT '名称', 
  f_en_code VARCHAR(200) NULL COMMENT '编码', 
  f_category VARCHAR(50) NULL COMMENT '分类', 
  f_url_address VARCHAR(500) NULL COMMENT '功能地址', 
  f_icon VARCHAR(500) NULL COMMENT '菜单图标', 
  f_link_target VARCHAR(50) NULL COMMENT '链接目标', 
  f_is_button_authorize INT NULL COMMENT '按钮权限', 
  f_is_column_authorize INT NULL COMMENT '列表权限', 
  f_is_data_authorize INT NULL COMMENT '数据权限', 
  f_is_form_authorize INT NULL COMMENT '表单权限', 
  f_module_id VARCHAR(50) NULL COMMENT '关联功能id', 
  f_system_id VARCHAR(50) NULL COMMENT '系统id', 
  f_property_json LONGTEXT NULL COMMENT '扩展属性', 
  f_description VARCHAR(500) NULL COMMENT '描述或说明', 
  f_enabled_mark INT NULL COMMENT '有效标志(0-禁用，1-启用)', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_page_address VARCHAR(500) NULL COMMENT '页面地址', 
  f_no_show INT DEFAULT 0 NULL COMMENT '是否隐藏1-是;',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='系统菜单';

CREATE TABLE base_module_authorize (
  f_id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  f_full_name VARCHAR(200) NULL COMMENT '字段名称', 
  f_en_code VARCHAR(200) NULL COMMENT '字段编号', 
  f_type VARCHAR(50) NULL COMMENT '字段类型', 
  f_condition_symbol VARCHAR(500) NULL COMMENT '条件符号', 
  f_condition_text VARCHAR(500) NULL COMMENT '条件内容', 
  f_property_json LONGTEXT NULL COMMENT '扩展属性', 
  f_module_id VARCHAR(50) NULL COMMENT '功能主键', 
  f_field_rule INT NULL COMMENT '字段规则(0-主表 1-副表 2-子表)', 
  f_child_table_key VARCHAR(50) NULL COMMENT '子表规则key', 
  f_bind_table VARCHAR(50) NULL COMMENT '绑定表格Id', 
  f_format VARCHAR(20) NULL COMMENT '时间格式', 
  f_description VARCHAR(500) NULL COMMENT '描述或说明', 
  f_enabled_mark INT NULL COMMENT '有效标志(0-禁用，1-启用)', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='数据权限配置';

CREATE TABLE base_module_button (
  f_id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  f_parent_id VARCHAR(50) NULL COMMENT '按钮上级', 
  f_full_name VARCHAR(200) NULL COMMENT '按钮名称', 
  f_en_code VARCHAR(200) NULL COMMENT '按钮编号', 
  f_icon VARCHAR(500) NULL COMMENT '按钮图标', 
  f_url_address VARCHAR(500) NULL COMMENT '请求地址', 
  f_property_json LONGTEXT NULL COMMENT '扩展属性', 
  f_module_id VARCHAR(50) NULL COMMENT '功能主键', 
  f_description VARCHAR(500) NULL COMMENT '描述或说明', 
  f_enabled_mark INT NULL COMMENT '有效标志(0-禁用，1-启用)', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='按钮权限';

CREATE TABLE base_module_column (
  f_id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  f_parent_id VARCHAR(50) NULL COMMENT '上级id', 
  f_full_name VARCHAR(200) NULL COMMENT '名称', 
  f_en_code VARCHAR(200) NULL COMMENT '编码', 
  f_bind_table VARCHAR(50) NULL COMMENT '绑定表格Id', 
  f_bind_table_name VARCHAR(50) NULL COMMENT '绑定表格描述', 
  f_property_json LONGTEXT NULL COMMENT '扩展属性', 
  f_module_id VARCHAR(50) NULL COMMENT '功能主键', 
  f_field_rule INT NULL COMMENT '字段规则(0-主表 1-副表 2-子表)', 
  f_child_table_key VARCHAR(50) NULL COMMENT '子表规则key', 
  f_description VARCHAR(500) NULL COMMENT '描述或说明', 
  f_enabled_mark INT NULL COMMENT '有效标志(0-禁用，1-启用)', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='列表权限';

CREATE TABLE base_module_data (
  f_id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  f_module_type VARCHAR(50) NULL COMMENT '对象类型', 
  f_module_id VARCHAR(50) NULL COMMENT '对象主键', 
  f_description VARCHAR(500) NULL COMMENT '描述或说明', 
  f_enabled_mark INT NULL COMMENT '有效标志(0-禁用，1-启用)', 
  f_system_id VARCHAR(50) NULL COMMENT '系统id', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='常用菜单';

CREATE TABLE base_module_form (
  f_id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  f_parent_id VARCHAR(50) NULL COMMENT '表单上级', 
  f_full_name VARCHAR(200) NULL COMMENT '名称', 
  f_en_code VARCHAR(200) NULL COMMENT '编码', 
  f_property_json LONGTEXT NULL COMMENT '扩展属性', 
  f_module_id VARCHAR(50) NULL COMMENT '功能主键', 
  f_field_rule INT NULL COMMENT '字段规则(0-主表 1-副表 2-子表)', 
  f_child_table_key VARCHAR(50) NULL COMMENT '子表规则key', 
  f_bind_table VARCHAR(50) NULL COMMENT '绑定表格Id', 
  f_description VARCHAR(500) NULL COMMENT '描述或说明', 
  f_enabled_mark INT NULL COMMENT '有效标志(0-禁用，1-启用)', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='表单权限';

CREATE TABLE base_module_link (
  f_id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  f_link_id VARCHAR(50) NULL COMMENT '数据源连接', 
  f_link_tables VARCHAR(200) NULL COMMENT '连接表名', 
  f_module_id VARCHAR(50) NULL COMMENT '菜单主键', 
  f_type INT NULL COMMENT '权限类型(1:列表权限，2：数据权限，3：表单权限)', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='数据权限连接管理';

CREATE TABLE base_module_scheme (
  f_id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  f_en_code VARCHAR(200) NULL COMMENT '方案编号', 
  f_full_name VARCHAR(100) NULL COMMENT '方案名称', 
  f_condition_json LONGTEXT NULL COMMENT '条件规则Json', 
  f_condition_text VARCHAR(500) NULL COMMENT '条件规则描述', 
  f_description VARCHAR(500) NULL COMMENT '描述或说明', 
  f_module_id VARCHAR(50) NULL COMMENT '功能主键', 
  f_all_data INT NULL COMMENT '全部数据标识', 
  f_enabled_mark INT NULL COMMENT '有效标志(0-禁用，1-启用)', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_match_logic VARCHAR(50) NULL COMMENT '分组匹配逻辑', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='数据权限方案';

CREATE TABLE base_module_use_num (
  f_id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  f_user_id VARCHAR(50) NULL COMMENT '用户id', 
  f_module_id VARCHAR(50) NULL COMMENT '功能id', 
  f_use_num INT NULL COMMENT '使用次数', 
  f_description VARCHAR(500) NULL COMMENT '描述或说明', 
  f_enabled_mark INT NULL COMMENT '有效标志(0-禁用，1-启用)', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_system_code VARCHAR(50) NULL COMMENT '系统编码',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='菜单使用次数';

CREATE TABLE base_msg_account (
  f_id VARCHAR(50) NOT NULL COMMENT '主键id', 
  f_category VARCHAR(50) NULL COMMENT '分类', 
  f_full_name VARCHAR(200) NULL COMMENT '名称', 
  f_en_code VARCHAR(200) NULL COMMENT '编码', 
  f_end_point VARCHAR(500) NULL COMMENT '服务端点', 
  f_supplier_id VARCHAR(50) NULL COMMENT '供应商id', 
  f_address_name VARCHAR(50) NULL COMMENT '发件人昵称', 
  f_smtp_server VARCHAR(50) NULL COMMENT 'SMTP服务器', 
  f_smtp_port INT NULL COMMENT 'SMTP端口', 
  f_ssl_link INT NULL COMMENT 'SSL安全链接', 
  f_smtp_user VARCHAR(50) NULL COMMENT 'SMTP用户', 
  f_smtp_password VARCHAR(50) NULL COMMENT 'SMTP密码', 
  f_message_type VARCHAR(50) NULL COMMENT '消息类型', 
  f_token VARCHAR(500) NULL COMMENT '令牌', 
  f_aes_key VARCHAR(50) NULL COMMENT '公众号消息加解秘钥(EncodingAESKey)', 
  f_region VARCHAR(50) NULL COMMENT '地域', 
  f_sdk_app_id VARCHAR(50) NULL COMMENT 'SDK AppID（腾讯云）', 
  f_webhook_address VARCHAR(500) NULL COMMENT 'WebHook地址', 
  f_approve_type INT NULL COMMENT '认证类型', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_description VARCHAR(500) NULL COMMENT '描述或说明', 
  f_enabled_mark INT NULL COMMENT '有效标志(0-禁用，1-启用)', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_is_default INT NULL COMMENT '是否默认', 
  f_sms_signature VARCHAR(50) NULL COMMENT '短信签名',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='账号配置表';

CREATE TABLE base_msg_monitor (
  f_id VARCHAR(50) NOT NULL COMMENT '主键id', 
  f_message_type VARCHAR(50) NULL COMMENT '消息类型', 
  f_category VARCHAR(200) NULL COMMENT '业务分类', 
  f_send_time datetime(0) NULL COMMENT '发送时间', 
  f_title VARCHAR(200) NULL COMMENT '标题', 
  f_send_type INT NULL COMMENT '发送方式(0-同步，1-异步)', 
  f_status INT NULL COMMENT '状态(0-成功，1-失败 2-正在发送)', 
  f_retry_json LONGTEXT NULL COMMENT '重试参数', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='消息监控表';

CREATE TABLE base_msg_receive (
  f_id VARCHAR(50) NOT NULL COMMENT '主键id', 
  f_type INT NULL COMMENT '数据来源（0-配置 1-个人）', 
  f_category VARCHAR(50) NULL COMMENT '业务分类(三级)', 
  f_config_json VARCHAR(5000) NULL COMMENT '接收配置', 
  f_enabled_mark INT NULL COMMENT '有效标志(0-禁用，1-启用)', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='接收配置表';

CREATE TABLE base_msg_record (
  f_id VARCHAR(50) NOT NULL COMMENT '主键id', 
  f_monitor_id VARCHAR(50) NULL COMMENT '监控id', 
  f_status INT NULL COMMENT '发送状态（0-成功 1-失败）', 
  f_send_time datetime(0) NULL COMMENT '发送时间', 
  f_receive_user VARCHAR(255) NULL COMMENT '接收用户', 
  f_description VARCHAR(500) NULL COMMENT '描述或说明', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='消息记录表';

CREATE TABLE base_msg_send (
  f_id VARCHAR(50) NOT NULL COMMENT '主键id', 
  f_full_name VARCHAR(200) NULL COMMENT '名称', 
  f_en_code VARCHAR(200) NULL COMMENT '编码', 
  f_template_type VARCHAR(50) NULL COMMENT '模板类型', 
  f_category VARCHAR(200) NULL COMMENT '业务分类', 
  f_send_type INT NULL COMMENT '发送方式(0-同步，1-异步)', 
  f_description VARCHAR(500) NULL COMMENT '描述或说明', 
  f_enabled_mark INT NULL COMMENT '有效标志(0-禁用，1-启用)', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='消息发送配置表';

CREATE TABLE base_msg_send_template (
  f_id VARCHAR(50) NOT NULL COMMENT '主键id', 
  f_send_config_id VARCHAR(50) NULL COMMENT '消息发送配置id', 
  f_message_type VARCHAR(50) NULL COMMENT '消息类型', 
  f_template_id VARCHAR(50) NULL COMMENT '消息模板id', 
  f_description VARCHAR(500) NULL COMMENT '描述或说明', 
  f_enabled_mark INT NULL COMMENT '有效标志(0-禁用，1-启用)', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='发送配置模板表';

CREATE TABLE base_msg_sensitive (
  f_id VARCHAR(50) NOT NULL COMMENT '主键id', 
  f_sensitive_word VARCHAR(50) NULL COMMENT '敏感词', 
  f_replace_text VARCHAR(5000) NULL COMMENT '替代内容', 
  f_enabled_mark INT NULL COMMENT '有效标志(0-禁用，1-启用)', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_description VARCHAR(500) NULL COMMENT '描述或说明',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='消息敏感词配置表';

CREATE TABLE base_msg_short_link (
  f_id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  f_short_link VARCHAR(200) NULL COMMENT '短链接', 
  f_real_pc_link VARCHAR(500) NULL COMMENT 'PC端链接', 
  f_real_app_link VARCHAR(500) NULL COMMENT 'App端链接', 
  f_body_text LONGTEXT NULL COMMENT '流程内容', 
  f_is_used INT NULL COMMENT '是否点击后失效', 
  f_click_num INT NULL COMMENT '点击次数', 
  f_unable_num INT NULL COMMENT '失效次数', 
  f_unable_time datetime(0) NULL COMMENT '失效时间', 
  f_user_id VARCHAR(50) NULL COMMENT '用户id', 
  f_enabled_mark INT NULL COMMENT '有效标志(0-禁用，1-启用)', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_sort_code BIGINT NULL COMMENT '排序',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='消息链接表';

CREATE TABLE base_msg_sms_field (
  f_id VARCHAR(50) NOT NULL COMMENT '主键id', 
  f_template_id VARCHAR(50) NULL COMMENT '消息模板id', 
  f_field_id VARCHAR(50) NULL COMMENT '参数id', 
  f_sms_field VARCHAR(50) NULL COMMENT '短信变量', 
  f_field VARCHAR(50) NULL COMMENT '参数', 
  f_is_title INT NULL COMMENT '是否标题', 
  f_enabled_mark INT NULL COMMENT '有效标志(0-禁用，1-启用)', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='短信变量表';

CREATE TABLE base_msg_template (
  f_id VARCHAR(50) NOT NULL COMMENT '主键id', 
  f_full_name VARCHAR(200) NULL COMMENT '名称', 
  f_en_code VARCHAR(200) NULL COMMENT '编码', 
  f_template_type VARCHAR(50) NULL COMMENT '模板类型', 
  f_category VARCHAR(255) NULL COMMENT '业务分类', 
  f_message_type VARCHAR(50) NULL COMMENT '消息类型', 
  f_wx_skip VARCHAR(50) NULL COMMENT '跳转方式', 
  f_xcx_app_id VARCHAR(50) NULL COMMENT '小程序id', 
  f_title VARCHAR(200) NULL COMMENT '消息标题', 
  f_content LONGTEXT NULL COMMENT '消息内容', 
  f_template_id VARCHAR(50) NULL COMMENT '供应商模板id', 
  f_description VARCHAR(500) NULL COMMENT '描述或说明', 
  f_enabled_mark INT NULL COMMENT '有效标志(0-禁用，1-启用)', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_email_type INT NULL COMMENT '邮件类型0-邮件模板 1-自定义模板',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='消息模板表';

CREATE TABLE base_msg_template_param (
  f_id VARCHAR(50) NOT NULL COMMENT '主键id', 
  f_template_id VARCHAR(50) NULL COMMENT '消息模板id', 
  f_field VARCHAR(50) NULL COMMENT '参数名称', 
  f_field_name VARCHAR(50) NULL COMMENT '参数说明', 
  f_enabled_mark INT NULL COMMENT '有效标志(0-禁用，1-启用)', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='消息模板参数表';

CREATE TABLE base_msg_variable (
  f_id VARCHAR(50) NOT NULL COMMENT '主键id', 
  f_template_id VARCHAR(50) NULL COMMENT '消息模板id', 
  f_field_id VARCHAR(50) NULL COMMENT '参数id', 
  f_variable VARCHAR(50) NULL COMMENT '变量', 
  f_field VARCHAR(50) NULL COMMENT '参数', 
  f_is_title INT NULL COMMENT '是否标题', 
  f_enabled_mark INT NULL COMMENT '有效标志(0-禁用，1-启用)', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='消息模版变量表';

CREATE TABLE base_msg_wechat_user (
  f_id VARCHAR(50) NOT NULL COMMENT '主键id', 
  f_gzh_id VARCHAR(50) NULL COMMENT '微信公众号id', 
  f_user_id VARCHAR(50) NULL COMMENT '用户id', 
  f_open_id VARCHAR(50) NULL COMMENT '微信公众号用户id', 
  f_close_mark INT NULL COMMENT '是否关注', 
  f_enabled_mark INT NULL COMMENT '有效标志(0-禁用，1-启用)', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_sort_code BIGINT NULL COMMENT '排序',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='微信公众号用户关联表';

CREATE TABLE base_notice (
  f_id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  f_title VARCHAR(200) NULL COMMENT '标题', 
  f_body_text LONGTEXT NULL COMMENT '正文', 
  f_to_user_ids LONGTEXT NULL COMMENT '收件用户', 
  f_cover_image LONGTEXT NULL COMMENT '封面图片', 
  f_files LONGTEXT NULL COMMENT '附件', 
  f_expiration_time datetime(0) NULL COMMENT '过期时间', 
  f_category VARCHAR(50) NULL COMMENT '分类', 
  f_type INT NULL COMMENT '提醒类型 1-站内信 2-自定义 3-不通知', 
  f_send_config_id VARCHAR(50) NULL COMMENT '发送配置', 
  f_description VARCHAR(500) NULL COMMENT '描述或说明', 
  f_enabled_mark INT NULL COMMENT '有效标志(0-禁用，1-启用)', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_reply_type INT NULL COMMENT '回执类型（0-未开启回执,1-阅读后即回执,2-手动发送回执）', 
  f_send_time datetime(0) NULL COMMENT '定时发送时间',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='消息实例';

CREATE TABLE base_organize (
  f_id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  f_parent_id VARCHAR(50) NULL COMMENT '机构上级', 
  f_category VARCHAR(50) NULL COMMENT '机构分类', 
  f_en_code VARCHAR(200) NULL COMMENT '机构编号', 
  f_full_name VARCHAR(200) NULL COMMENT '机构名称', 
  f_manager_id VARCHAR(50) NULL COMMENT '机构主管', 
  f_property_json LONGTEXT NULL COMMENT '扩展属性', 
  f_organize_id_tree LONGTEXT NULL COMMENT '父级组织', 
  f_description VARCHAR(500) NULL COMMENT '描述或说明', 
  f_enabled_mark INT NULL COMMENT '有效标志(0-禁用，1-启用)', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_duty_position VARCHAR(50) NULL COMMENT '责任岗位', 
  f_org_name_tree LONGTEXT NULL COMMENT '机构全名称',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='组织机构';

CREATE TABLE base_organize_administrator (
  f_id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  f_user_id VARCHAR(50) NULL COMMENT '用户主键', 
  f_organize_id VARCHAR(50) NULL COMMENT '机构主键', 
  f_organize_type VARCHAR(50) NULL COMMENT '机构类型', 
  f_this_layer_add INT NULL COMMENT '本层添加', 
  f_this_layer_edit INT NULL COMMENT '本层编辑', 
  f_this_layer_delete INT NULL COMMENT '本层删除', 
  f_sub_layer_add INT NULL COMMENT '子层添加', 
  f_sub_layer_edit INT NULL COMMENT '子层编辑', 
  f_sub_layer_delete INT NULL COMMENT '子层删除', 
  f_this_layer_select INT NULL COMMENT '本层查看', 
  f_sub_layer_select INT NULL COMMENT '子层查看', 
  f_description VARCHAR(500) NULL COMMENT '描述或说明', 
  f_enabled_mark INT NULL COMMENT '有效标志(0-禁用，1-启用)', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_manager_group VARCHAR(500) NULL COMMENT '管理组',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='机构分级管理员';

CREATE TABLE base_permission_group (
  f_id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  f_full_name VARCHAR(200) NULL COMMENT '名称', 
  f_en_code VARCHAR(200) NULL COMMENT '编码', 
  f_permission_member VARCHAR(4000) NULL COMMENT '成员', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_description VARCHAR(500) NULL COMMENT '说明', 
  f_enabled_mark INT NULL COMMENT '有效标志', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_type INT NULL COMMENT '类型',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='权限组表';

CREATE TABLE base_portal (
  f_id VARCHAR(50) NOT NULL COMMENT '主键', 
  f_full_name VARCHAR(200) NULL COMMENT '名称', 
  f_en_code VARCHAR(200) NULL COMMENT '编码', 
  f_category VARCHAR(50) NULL COMMENT '分类（数据字典）', 
  f_type INT DEFAULT 0 NULL COMMENT '类型(0-页面设计,1-自定义路径)', 
  f_state INT NULL COMMENT '状态', 
  f_custom_url VARCHAR(500) NULL COMMENT '静态页面路径', 
  f_link_type INT DEFAULT 0 NULL COMMENT '链接类型(0-页面,1-外链)', 
  f_enabled_lock INT NULL COMMENT '锁定（0-锁定，1-自定义）', 
  f_platform VARCHAR(50) NULL COMMENT 'PC:网页端 APP:手机端 MOD:模板', 
  f_description VARCHAR(500) NULL COMMENT '描述或说明', 
  f_enabled_mark INT NULL COMMENT '有效标志(0-禁用，1-启用)', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_platform_release VARCHAR(100) NULL COMMENT '发布选中平台', 
  f_system_id VARCHAR(50) NULL COMMENT '系统id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='门户表';

CREATE TABLE base_portal_data (
  f_id VARCHAR(50) NOT NULL COMMENT '主键id', 
  f_portal_id VARCHAR(50) NULL COMMENT '门户ID', 
  f_platform VARCHAR(50) NULL COMMENT 'PC:网页端 APP:手机端', 
  f_form_data LONGTEXT NULL COMMENT '表单配置JSON', 
  f_system_id VARCHAR(50) NULL COMMENT '系统ID', 
  f_type VARCHAR(50) NULL COMMENT '类型（mod：模型、custom：自定义）', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='门户数据';

CREATE TABLE base_portal_manage (
  f_id VARCHAR(50) NOT NULL COMMENT '主键_id', 
  f_portal_id VARCHAR(50) NOT NULL COMMENT '门户id', 
  f_system_id VARCHAR(50) NOT NULL COMMENT '系统id', 
  f_platform VARCHAR(50) NULL COMMENT '平台', 
  f_description VARCHAR(500) NULL COMMENT '说明', 
  f_enabled_mark INT NULL COMMENT '有效标志(0-禁用，1-启用)', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='门户管理';

CREATE TABLE base_position (
  f_id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  f_full_name VARCHAR(200) NULL COMMENT '岗位名称', 
  f_en_code VARCHAR(200) NULL COMMENT '岗位编号', 
  f_type VARCHAR(50) NULL COMMENT '岗位类型', 
  f_property_json LONGTEXT NULL COMMENT '扩展属性', 
  f_description VARCHAR(500) NULL COMMENT '描述或说明', 
  f_enabled_mark INT NULL COMMENT '有效标志(0-禁用，1-启用)', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_organize_id VARCHAR(50) NULL COMMENT '机构主键', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_parent_id VARCHAR(50) NULL COMMENT '上级岗位', 
  f_duty_user VARCHAR(50) NULL COMMENT '责任人', 
  f_position_id_tree LONGTEXT NULL COMMENT '岗位树形', 
  f_is_condition INT NULL COMMENT '岗位约束(0-关闭，1启用)', 
  f_condition_json LONGTEXT NULL COMMENT '约束内容', 
  f_default_mark INT NULL COMMENT '是否默认岗位（0-否1-是）',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='岗位信息';

CREATE TABLE base_print_log (
  f_id VARCHAR(50) NOT NULL COMMENT '主键', 
  f_print_num INT NULL COMMENT '打印条数', 
  f_print_title VARCHAR(255) NULL COMMENT '打印功能名称', 
  f_print_id VARCHAR(50) NULL COMMENT '模板id', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='打印模板日志';

CREATE TABLE base_print_template (
  f_id VARCHAR(50) NOT NULL COMMENT '主键_id', 
  f_full_name VARCHAR(200) NOT NULL COMMENT '名称', 
  f_en_code VARCHAR(50) NOT NULL COMMENT '编码', 
  f_category VARCHAR(50) NOT NULL COMMENT '分类', 
  f_description VARCHAR(500) NULL COMMENT '描述或说明', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_state INT NULL COMMENT '状态：0-未发布，1-已发布，2-已修改', 
  f_common_use INT DEFAULT 0 NULL COMMENT '通用-将该模板设为通用(0-表单用，1-业务打印模板用)', 
  f_visible_type INT NULL COMMENT '发布范围：1-公开，2-权限设置', 
  f_icon VARCHAR(255) NULL COMMENT '图标', 
  f_icon_background VARCHAR(255) NULL COMMENT '图标颜色', 
  f_system_id VARCHAR(50) NULL COMMENT '系统id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='打印模板';

CREATE TABLE base_print_version (
  f_id VARCHAR(50) NOT NULL COMMENT '主键_id', 
  f_template_id VARCHAR(50) NOT NULL COMMENT '打印模板id', 
  f_state INT NULL COMMENT '状态：0-设计中，1-启用中，2-已归档', 
  f_version INT NULL COMMENT '版本', 
  f_print_template LONGTEXT NULL COMMENT '打印模板json', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_description VARCHAR(500) NULL COMMENT '描述或说明', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_convert_config LONGTEXT NULL COMMENT '打印模板json', 
  f_global_config LONGTEXT NULL COMMENT '全局配置', 
  f_query_list LONGTEXT NULL COMMENT '模板查询json',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='打印模板版本';

CREATE TABLE base_province (
  f_id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  f_parent_id VARCHAR(50) NULL COMMENT '区域上级', 
  f_en_code VARCHAR(200) NULL COMMENT '区域编号', 
  f_full_name VARCHAR(200) NULL COMMENT '区域名称', 
  f_quick_query VARCHAR(100) NULL COMMENT '快速查询', 
  f_type VARCHAR(50) NULL COMMENT '区域类型', 
  f_description VARCHAR(500) NULL COMMENT '描述或说明', 
  f_enabled_mark INT NULL COMMENT '有效标志(0-禁用，1-启用)', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='行政区划';

CREATE TABLE base_province_atlas (
  f_id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  f_parent_id VARCHAR(50) NULL COMMENT '区域上级', 
  f_en_code VARCHAR(200) NULL COMMENT '区域编号', 
  f_full_name VARCHAR(200) NULL COMMENT '区域名称', 
  f_quick_query VARCHAR(50) NULL COMMENT '快速查询', 
  f_type VARCHAR(50) NULL COMMENT '区域类型', 
  f_division_code VARCHAR(50) NULL COMMENT '行政区划编码', 
  f_atlas_center VARCHAR(128) NULL COMMENT '中心经纬度', 
  f_description VARCHAR(500) NULL COMMENT '描述或说明', 
  f_enabled_mark INT NULL COMMENT '有效标志(0-禁用，1-启用)', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='行政区划_门户地图';

CREATE TABLE base_role (
  f_id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  f_full_name VARCHAR(200) NULL COMMENT '角色名称', 
  f_en_code VARCHAR(200) NULL COMMENT '角色编号', 
  f_type VARCHAR(50) NULL COMMENT '角色类型：user,Organize,Position', 
  f_property_json LONGTEXT NULL COMMENT '扩展属性', 
  f_global_mark INT NULL COMMENT '是否系统：1是，其他不是', 
  f_description VARCHAR(500) NULL COMMENT '描述或说明', 
  f_enabled_mark INT NULL COMMENT '有效标志(0-禁用，1-启用)', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_is_condition INT NULL COMMENT '角色约束(0-关闭，1启用)', 
  f_condition_json LONGTEXT NULL COMMENT '约束内容',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='系统角色';

CREATE TABLE base_role_relation (
  f_id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  f_role_id VARCHAR(50) NULL COMMENT '角色主键', 
  f_object_type VARCHAR(50) NULL COMMENT '对象类型', 
  f_object_id VARCHAR(50) NULL COMMENT '对象主键', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='角色关系';

CREATE TABLE base_schedule (
  f_id VARCHAR(50) NOT NULL COMMENT '主键', 
  f_category VARCHAR(50) NULL COMMENT '分类', 
  f_urgent INT NULL COMMENT '紧急程度', 
  f_title VARCHAR(500) NULL COMMENT '标题', 
  f_content LONGTEXT NULL COMMENT '内容', 
  f_all_day INT NULL COMMENT '全天', 
  f_start_day datetime(0) NULL COMMENT '开始时间', 
  f_start_time VARCHAR(50) NULL COMMENT '开始日期', 
  f_end_day datetime(0) NULL COMMENT '结束时间', 
  f_end_time VARCHAR(50) NULL COMMENT '结束日期', 
  f_duration INT NULL COMMENT '时长', 
  f_color VARCHAR(50) NULL COMMENT '颜色', 
  f_reminder_time INT NULL COMMENT '提醒时长', 
  f_reminder_type INT NULL COMMENT '提醒方式(1-默认 2-自定义)', 
  f_send_config_id VARCHAR(50) NULL COMMENT '发送配置id', 
  f_send_config_name VARCHAR(200) NULL COMMENT '发送配置名称', 
  f_repetition INT NULL COMMENT '重复提醒', 
  f_repeat_time datetime(0) NULL COMMENT '结束重复', 
  f_push_time datetime(0) NULL COMMENT '推送时间', 
  f_group_id VARCHAR(50) NULL COMMENT '分组id', 
  f_description VARCHAR(500) NULL COMMENT '描述或说明', 
  f_enabled_mark INT NULL COMMENT '有效标志(0-禁用，1-启用)', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_files LONGTEXT NULL COMMENT '附件',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='日程';

CREATE TABLE base_schedule_log (
  f_id VARCHAR(50) NOT NULL COMMENT '主键', 
  f_category VARCHAR(50) NULL COMMENT '分类', 
  f_urgent INT NULL COMMENT '紧急程度', 
  f_title VARCHAR(500) NULL COMMENT '标题', 
  f_content LONGTEXT NULL COMMENT '内容', 
  f_all_day INT NULL COMMENT '全天', 
  f_start_day datetime(0) NULL COMMENT '开始时间', 
  f_start_time VARCHAR(50) NULL COMMENT '开始日期', 
  f_end_day datetime(0) NULL COMMENT '结束时间', 
  f_end_time VARCHAR(50) NULL COMMENT '结束日期', 
  f_duration INT NULL COMMENT '时长', 
  f_color VARCHAR(50) NULL COMMENT '颜色', 
  f_reminder_time INT NULL COMMENT '提醒时长', 
  f_reminder_type INT NULL COMMENT '提醒方式(1-默认 2-自定义)', 
  f_send_config_id VARCHAR(50) NULL COMMENT '发送配置id', 
  f_send_config_name VARCHAR(200) NULL COMMENT '发送配置名称', 
  f_repetition INT NULL COMMENT '重复提醒', 
  f_repeat_time datetime(0) NULL COMMENT '结束重复', 
  f_push_time datetime(0) NULL COMMENT '推送时间', 
  f_group_id VARCHAR(50) NULL COMMENT '分组id', 
  f_user_id LONGTEXT NULL COMMENT '参与用户', 
  f_schedule_id VARCHAR(50) NULL COMMENT '日程id', 
  f_operation_type VARCHAR(1) NULL COMMENT '操作类型', 
  f_description VARCHAR(500) NULL COMMENT '描述或说明', 
  f_enabled_mark INT NULL COMMENT '有效标志(0-禁用，1-启用)', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='日程日志';

CREATE TABLE base_schedule_user (
  f_id VARCHAR(50) NOT NULL COMMENT '主键', 
  f_schedule_id VARCHAR(50) NULL COMMENT '日程id', 
  f_to_user_id VARCHAR(50) NULL COMMENT '用户id', 
  f_type INT NULL COMMENT '类型(1-系统添加 2-用户添加)', 
  f_description VARCHAR(500) NULL COMMENT '描述或说明', 
  f_enabled_mark INT NULL COMMENT '有效标志(0-禁用，1-启用)', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='日程用户';

CREATE TABLE base_sign_img (
  f_id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  f_sign_img LONGTEXT NULL COMMENT '签名图片', 
  f_is_default INT NULL COMMENT '是否默认', 
  f_description VARCHAR(500) NULL COMMENT '描述或说明', 
  f_enabled_mark INT NULL COMMENT '有效标志(0-禁用，1-启用)', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='个性签名';

CREATE TABLE base_signature (
  f_id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  f_full_name VARCHAR(200) NULL COMMENT '名称', 
  f_en_code VARCHAR(200) NULL COMMENT '编号', 
  f_icon LONGTEXT NULL COMMENT '签章', 
  f_enabled_mark INT NULL COMMENT '有效标志', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_description VARCHAR(500) NULL COMMENT '描述或说明', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='电子签章';

CREATE TABLE base_signature_user (
  f_id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  f_signature_id VARCHAR(50) NULL COMMENT '签章主键', 
  f_user_id VARCHAR(50) NULL COMMENT '用户主键', 
  f_enabled_mark INT NULL COMMENT '有效标志', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_description VARCHAR(500) NULL COMMENT '描述或说明', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='电子签章授权人';

CREATE TABLE base_socials_users (
  f_id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  f_user_id VARCHAR(50) NULL COMMENT '用户id', 
  f_social_type VARCHAR(50) NULL COMMENT '第三方类型', 
  f_social_id VARCHAR(100) NULL COMMENT '第三方账号id', 
  f_social_name VARCHAR(100) NULL COMMENT '第三方账号', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='第三方绑定用户表';

CREATE TABLE base_standing (
  f_id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  f_full_name VARCHAR(200) NULL COMMENT '名称', 
  f_en_code VARCHAR(200) NULL COMMENT '编码', 
  f_is_system INT NULL COMMENT '是否系统（1-系统，2-自定义）', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_description VARCHAR(500) NULL COMMENT '说明', 
  f_enabled_mark INT NULL COMMENT '有效标志', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='身份管理表';

CREATE TABLE base_syn_third_info (
  f_id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  f_third_type INT NULL COMMENT '第三方类型(1:企业微信，2:钉钉)', 
  f_data_type INT NULL COMMENT '数据类型(1:组织(公司与部门)，2:用户)', 
  f_sys_obj_id VARCHAR(50) NULL COMMENT '系统对象ID', 
  f_third_obj_id VARCHAR(50) NULL COMMENT '第三对象ID', 
  f_third_name VARCHAR(255) NULL COMMENT '第三对象名称', 
  f_description VARCHAR(500) NULL COMMENT '描述或说明', 
  f_enabled_mark INT NULL COMMENT '有效标志(0:未同步，1:同步成功，2:同步失败)', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='第三方同步信息';

CREATE TABLE base_sys_config (
  f_id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  f_full_name VARCHAR(50) NULL COMMENT '名称', 
  f_key VARCHAR(50) NULL COMMENT '键', 
  f_value LONGTEXT NULL COMMENT '值', 
  f_category VARCHAR(50) NULL COMMENT '分类', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='系统配置';

CREATE TABLE base_sys_log (
  f_id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  f_user_id VARCHAR(50) NULL COMMENT '用户主键', 
  f_user_name VARCHAR(100) NULL COMMENT '用户主键', 
  f_type INT NULL COMMENT '日志类型', 
  f_level INT NULL COMMENT '日志级别', 
  f_ip_address VARCHAR(50) NULL COMMENT 'IP地址', 
  f_ip_address_name VARCHAR(50) NULL COMMENT 'IP所在城市', 
  f_request_url VARCHAR(500) NULL COMMENT '请求地址', 
  f_request_method VARCHAR(50) NULL COMMENT '请求方法', 
  f_request_duration INT NULL COMMENT '请求耗时', 
  f_json LONGTEXT NULL COMMENT '日志内容', 
  f_plat_form VARCHAR(500) NULL COMMENT '平台设备', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_module_id VARCHAR(50) NULL COMMENT '功能主键', 
  f_module_name VARCHAR(50) NULL COMMENT '功能名称', 
  f_object_id VARCHAR(50) NULL COMMENT '对象Id', 
  f_description VARCHAR(500) NULL COMMENT '描述或说明', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_browser VARCHAR(50) NULL COMMENT '浏览器', 
  f_request_param LONGTEXT NULL COMMENT '请求参数', 
  f_request_target LONGTEXT NULL COMMENT '请求方法', 
  f_login_mark INT NULL COMMENT '是否登录成功标志', 
  f_login_type INT NULL COMMENT '登录类型',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='系统日志';

CREATE TABLE base_system (
  f_id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  f_full_name VARCHAR(200) NULL COMMENT '应用名称', 
  f_en_code VARCHAR(200) NULL COMMENT '应用编号', 
  f_icon VARCHAR(200) NULL COMMENT '系统图标', 
  f_is_main INT NULL COMMENT '是否是主系统（0-不是，1-是）', 
  f_property_json LONGTEXT NULL COMMENT '扩展属性', 
  f_description VARCHAR(500) NULL COMMENT '描述或说明', 
  f_enabled_mark INT NULL COMMENT '有效标志(0-禁用，1-启用)', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_portal_id VARCHAR(200) NULL COMMENT '门户数组', 
  f_app_portal_id VARCHAR(200) NULL COMMENT 'app门户数组', 
  f_preference_json LONGTEXT NULL COMMENT '偏好配置', 
  f_background_color VARCHAR(200) NULL COMMENT '图标背景色', 
  f_user_id VARCHAR(50) NULL COMMENT '所属用户', 
  f_authorize_id VARCHAR(4000) NULL COMMENT '授权id列表（用户id和角色id）', 
  f_tag_id VARCHAR(255) NULL COMMENT '标签id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='系统应用';

CREATE TABLE base_system_share (
  f_id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  f_system_id VARCHAR(50) NULL COMMENT '当前系统id', 
  f_source_id VARCHAR(50) NULL COMMENT '来源系统id', 
  f_object_id VARCHAR(50) NULL COMMENT '对象主键', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='跨应用表单';

CREATE TABLE base_system_top (
  f_id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  f_user_id VARCHAR(50) NULL COMMENT '用户id', 
  f_stand_id VARCHAR(50) NULL COMMENT '用户身份id', 
  f_object_id VARCHAR(50) NULL COMMENT '对象主键', 
  f_type VARCHAR(50) NULL COMMENT '置顶类型（home-首页，appCenter-应用中心）', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='应用置顶';

CREATE TABLE base_tag (
  f_id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  f_full_name VARCHAR(200) NULL COMMENT '名称', 
  f_type INT NULL COMMENT '类型(0-系统，1-自建)', 
  f_parent_id VARCHAR(255) NULL COMMENT '上级id', 
  f_icon VARCHAR(255) NULL COMMENT '图标', 
  f_enabled_mark INT NULL COMMENT '有效标志(0-禁用，1-启用)', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_description VARCHAR(500) NULL COMMENT '描述或说明', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_en_code VARCHAR(255) NULL COMMENT '编码', 
  f_background_color VARCHAR(255) NULL COMMENT '颜色',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='标签管理';

CREATE TABLE base_time_task (
  f_id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  f_en_code VARCHAR(200) NULL COMMENT '任务编码', 
  f_full_name VARCHAR(200) NULL COMMENT '任务名称', 
  f_execute_type INT NULL COMMENT '执行类型', 
  f_execute_content LONGTEXT NULL COMMENT '执行内容', 
  f_execute_cycle_json LONGTEXT NULL COMMENT '执行周期', 
  f_last_run_time datetime(0) NULL COMMENT '最后运行时间', 
  f_next_run_time datetime(0) NULL COMMENT '下次运行时间', 
  f_run_count INT NULL COMMENT '运行次数', 
  f_description VARCHAR(500) NULL COMMENT '描述或说明', 
  f_enabled_mark INT NULL COMMENT '有效标志(0-禁用，1-启用)', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='定时任务';

CREATE TABLE base_time_task_log (
  f_id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  f_task_id VARCHAR(50) NULL COMMENT '定时任务主键', 
  f_run_time datetime(0) NULL COMMENT '执行时间', 
  f_run_result INT NULL COMMENT '执行结果(0-成功，1-失败)', 
  f_description VARCHAR(500) NULL COMMENT '描述或说明', 
  f_enabled_mark INT NULL COMMENT '有效标志(0-禁用，1-启用)', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='定时任务记录';

CREATE TABLE base_user (
  f_id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  f_account VARCHAR(50) NULL COMMENT '账户', 
  f_real_name VARCHAR(50) NULL COMMENT '姓名', 
  f_quick_query VARCHAR(100) NULL COMMENT '快速查询', 
  f_nick_name VARCHAR(50) NULL COMMENT '呢称', 
  f_head_icon LONGTEXT NULL COMMENT '头像', 
  f_gender VARCHAR(50) NULL COMMENT '性别', 
  f_birthday datetime(0) NULL COMMENT '生日', 
  f_mobile_phone VARCHAR(20) NULL COMMENT '手机', 
  f_tele_phone VARCHAR(20) NULL COMMENT '电话', 
  f_landline VARCHAR(50) NULL COMMENT 'F_Landline', 
  f_email VARCHAR(50) NULL COMMENT '邮箱', 
  f_nation VARCHAR(50) NULL COMMENT '民族', 
  f_native_place VARCHAR(50) NULL COMMENT '籍贯', 
  f_entry_date datetime(0) NULL COMMENT '入职日期', 
  f_certificates_type VARCHAR(50) NULL COMMENT '证件类型', 
  f_certificates_number VARCHAR(50) NULL COMMENT '证件号码', 
  f_education VARCHAR(50) NULL COMMENT '文化程度', 
  f_urgent_contacts VARCHAR(50) NULL COMMENT 'F_UrgentContacts', 
  f_urgent_tele_phone VARCHAR(50) NULL COMMENT '紧急电话', 
  f_postal_address VARCHAR(500) NULL COMMENT '通讯地址', 
  f_signature VARCHAR(500) NULL COMMENT '自我介绍', 
  f_password VARCHAR(50) NULL COMMENT '密码', 
  f_secretkey VARCHAR(50) NULL COMMENT '秘钥', 
  f_first_log_time datetime(0) NULL COMMENT '首次登录时间', 
  f_first_log_ip VARCHAR(50) NULL COMMENT '首次登录IP', 
  f_prev_log_time datetime(0) NULL COMMENT '前次登录时间', 
  f_prev_log_ip VARCHAR(50) NULL COMMENT '前次登录IP', 
  f_last_log_time datetime(0) NULL COMMENT '最后登录时间', 
  f_last_log_ip VARCHAR(50) NULL COMMENT '最后登录IP', 
  f_log_success_count INT NULL COMMENT '登录成功次数', 
  f_log_error_count INT NULL COMMENT '登录错误次数', 
  f_change_password_date datetime(0) NULL COMMENT '最后修改密码时间', 
  f_language VARCHAR(50) NULL COMMENT '系统语言', 
  f_theme VARCHAR(50) NULL COMMENT '系统样式', 
  f_is_administrator INT NULL COMMENT '是否管理员', 
  f_manager_id VARCHAR(50) NULL COMMENT '主管主键', 
  f_organize_id VARCHAR(50) NULL COMMENT '组织主键', 
  f_position_id VARCHAR(50) NULL COMMENT '岗位主键', 
  f_role_id LONGTEXT NULL COMMENT '角色主键', 
  f_portal_id LONGTEXT NULL COMMENT '门户主键', 
  f_lock_mark INT NULL COMMENT '是否锁定', 
  f_unlock_time datetime(0) NULL COMMENT '解锁时间', 
  f_group_id VARCHAR(50) NULL COMMENT '分组id', 
  f_handover_mark INT NULL COMMENT '交接状态', 
  f_app_system_id VARCHAR(50) NULL COMMENT 'App系统id', 
  f_description VARCHAR(500) NULL COMMENT '描述或说明', 
  f_enabled_mark INT NULL COMMENT '有效标志(0-禁用，1-启用)', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_handover_userid VARCHAR(100) NULL COMMENT '离职工作被交接的UserId', 
  f_rank VARCHAR(50) NULL COMMENT '职级', 
  f_standing VARCHAR(50) NULL COMMENT 'pc身份', 
  f_app_standing VARCHAR(50) NULL COMMENT 'app身份',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='用户信息';

CREATE TABLE base_user_device (
  f_id VARCHAR(50) NOT NULL COMMENT '主键id', 
  f_client_id VARCHAR(50) NULL COMMENT '设备id', 
  f_user_id VARCHAR(50) NULL COMMENT '用户id', 
  f_enabled_mark INT NULL COMMENT '有效标志(0-禁用，1-启用)', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='用户登录设备id表';

CREATE TABLE base_user_extra (
  f_property_json LONGTEXT NULL COMMENT '扩展属性', 
  f_common_menu LONGTEXT NULL COMMENT '常用菜单', 
  f_preference_json LONGTEXT NULL COMMENT '主题外观', 
  f_id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  f_user_id VARCHAR(50) NULL COMMENT '用户主键', 
  f_description VARCHAR(500) NULL COMMENT '描述或说明', 
  f_enabled_mark INT NULL COMMENT '有效标志(0-禁用，1-启用)', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='用户额外信息';

CREATE TABLE base_user_old_password (
  f_id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  f_user_id VARCHAR(50) NULL COMMENT 'userid', 
  f_account VARCHAR(50) NULL COMMENT '账户', 
  f_old_password VARCHAR(50) NULL COMMENT '旧密码', 
  f_secretkey VARCHAR(50) NULL COMMENT '秘钥', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='用户旧密码记录表';

CREATE TABLE base_user_relation (
  f_id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  f_user_id VARCHAR(50) NULL COMMENT '用户主键', 
  f_object_type VARCHAR(50) NULL COMMENT '对象类型', 
  f_object_id VARCHAR(50) NULL COMMENT '对象主键', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='用户关系';

CREATE TABLE base_visual_alias (
  f_id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  f_visual_id VARCHAR(50) NULL COMMENT '表单主键', 
  f_alias_name VARCHAR(255) NULL COMMENT '规范名称', 
  f_table_name VARCHAR(255) NULL COMMENT '表名', 
  f_field_name VARCHAR(255) NULL COMMENT '字段名', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='代码生成命名规范';

CREATE TABLE base_visual_dev (
  f_id VARCHAR(50) NOT NULL COMMENT '主键', 
  f_full_name VARCHAR(200) NULL COMMENT '名称', 
  f_en_code VARCHAR(200) NULL COMMENT '编码', 
  f_state INT NULL COMMENT '状态(0-暂存（默认），1-发布)', 
  f_type INT NULL COMMENT '类型(1-在线开发,2-表单回传)', 
  f_tables_data LONGTEXT NULL COMMENT '关联的表', 
  f_category VARCHAR(50) NULL COMMENT '分类（数据字典）', 
  f_form_data LONGTEXT NULL COMMENT '表单配置JSON', 
  f_column_data LONGTEXT NULL COMMENT '列表配置JSON', 
  f_db_link_id VARCHAR(50) NULL COMMENT '关联数据连接id', 
  f_web_type INT NULL COMMENT '页面类型（1、纯表单，2、表单加列表，4、数据视图）', 
  f_app_column_data LONGTEXT NULL COMMENT 'app列表配置JSON', 
  f_enable_flow INT NULL COMMENT '启用流程', 
  f_interface_id VARCHAR(50) NULL COMMENT '接口id', 
  f_interface_param LONGTEXT NULL COMMENT '接口参数', 
  f_description VARCHAR(500) NULL COMMENT '描述或说明', 
  f_enabled_mark INT NULL COMMENT '有效标志(0-禁用，1-启用)', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_platform_release VARCHAR(100) NULL COMMENT '发布选中平台', 
  f_url_address VARCHAR(500) NULL COMMENT 'Web地址', 
  f_app_url_address VARCHAR(500) NULL COMMENT 'APP地址', 
  f_interface_url VARCHAR(500) NULL COMMENT '接口路径', 
  f_web_address VARCHAR(500) NULL COMMENT 'web页面地址', 
  f_button_data LONGTEXT NULL COMMENT '按钮json', 
  f_app_address VARCHAR(500) NULL COMMENT 'app页面地址', 
  f_app_button_data LONGTEXT NULL COMMENT 'app按钮json', 
  f_system_id VARCHAR(50) NULL COMMENT '系统id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='可视化开发功能表';

CREATE TABLE base_visual_filter (
  f_id VARCHAR(50) NOT NULL COMMENT '主键', 
  f_module_id VARCHAR(50) NULL COMMENT '在线和代码生成记录主键', 
  f_config LONGTEXT NULL COMMENT '过滤配置', 
  f_config_app LONGTEXT NULL COMMENT '过滤配置app', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='过滤配置表';

CREATE TABLE base_visual_kit (
  f_id VARCHAR(50) NOT NULL COMMENT '主键', 
  f_full_name VARCHAR(200) NULL COMMENT '名称', 
  f_en_code VARCHAR(200) NULL COMMENT '编码', 
  f_category VARCHAR(50) NULL COMMENT '分类（数据字典）', 
  f_form_data LONGTEXT NULL COMMENT '表单套件JSON', 
  f_icon VARCHAR(255) NULL COMMENT '图标', 
  f_description VARCHAR(500) NULL COMMENT '描述或说明', 
  f_enabled_mark INT NULL COMMENT '有效标志(0-禁用，1-启用)', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='表单套件表';

CREATE TABLE base_visual_link (
  f_id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  f_short_link VARCHAR(500) NULL COMMENT '短链接', 
  f_form_use INT NULL COMMENT '外链填单开关', 
  f_form_link VARCHAR(500) NULL COMMENT '外链填单', 
  f_form_pass_use INT NULL COMMENT '外链密码开关', 
  f_form_password VARCHAR(500) NULL COMMENT '外链填单密码', 
  f_column_use INT NULL COMMENT '公开查询开关', 
  f_column_link VARCHAR(500) NULL COMMENT '公开查询', 
  f_column_pass_use INT NULL COMMENT '查询密码开关', 
  f_column_password VARCHAR(500) NULL COMMENT '公开查询密码', 
  f_column_condition LONGTEXT NULL COMMENT '查询条件', 
  f_column_text LONGTEXT NULL COMMENT '显示内容', 
  f_real_pc_link VARCHAR(500) NULL COMMENT 'PC端链接', 
  f_real_app_link VARCHAR(500) NULL COMMENT 'App端链接', 
  f_user_id VARCHAR(50) NULL COMMENT '用户id', 
  f_enabled_mark INT NULL COMMENT '有效标志(0-禁用，1-启用)', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_sort_code BIGINT NULL COMMENT '排序',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='表单外链配置表';

CREATE TABLE base_visual_log (
  f_id VARCHAR(50) NOT NULL COMMENT '主键', 
  f_model_id VARCHAR(50) NULL COMMENT '模板id', 
  f_type INT NULL COMMENT '日志类型：0-新建，1-编辑', 
  f_data_id VARCHAR(50) NULL COMMENT '数据id', 
  f_data_log LONGTEXT NULL COMMENT '日志内容', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='在线开发数据日志表';

CREATE TABLE base_visual_personal (
  f_id VARCHAR(50) NOT NULL COMMENT '主键', 
  f_menu_id VARCHAR(50) NULL COMMENT '菜单id', 
  f_full_name VARCHAR(255) NULL COMMENT '视图名称', 
  f_type INT NULL COMMENT '类型：0-系统，1-其他', 
  f_status INT NULL COMMENT '状态：0-其他，1-默认', 
  f_search_list LONGTEXT NULL COMMENT '查询字段', 
  f_column_list LONGTEXT NULL COMMENT '列表字段', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='列表个性视图';

CREATE TABLE base_visual_release (
  f_id VARCHAR(50) NOT NULL COMMENT '主键', 
  f_full_name VARCHAR(200) NULL COMMENT '名称', 
  f_en_code VARCHAR(200) NULL COMMENT '编码', 
  f_state INT NULL COMMENT '状态(0-暂存（默认），1-发布)', 
  f_type INT NULL COMMENT '状态(0-暂存(默认),1-发布,2-已修改)', 
  f_tables_data LONGTEXT NULL COMMENT '关联的表', 
  f_category VARCHAR(50) NULL COMMENT '分类（数据字典）', 
  f_form_data LONGTEXT NULL COMMENT '表单配置JSON', 
  f_column_data LONGTEXT NULL COMMENT '列表配置JSON', 
  f_db_link_id VARCHAR(50) NULL COMMENT '关联数据连接id', 
  f_web_type INT NULL COMMENT '页面类型（1、纯表单，2、表单加列表，4、数据视图）', 
  f_app_column_data LONGTEXT NULL COMMENT 'app列表配置JSON', 
  f_enable_flow INT NULL COMMENT '启用流程', 
  f_interface_id VARCHAR(50) NULL COMMENT '接口id', 
  f_interface_param LONGTEXT NULL COMMENT '接口参数', 
  f_description VARCHAR(500) NULL COMMENT '描述或说明', 
  f_enabled_mark INT NULL COMMENT '有效标志(0-禁用，1-启用)', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_url_address VARCHAR(500) NULL COMMENT 'Web地址', 
  f_app_url_address VARCHAR(500) NULL COMMENT 'APP地址', 
  f_interface_url VARCHAR(500) NULL COMMENT '接口路径', 
  f_old_content LONGTEXT NULL COMMENT '旧版数据json', 
  f_web_address VARCHAR(500) NULL COMMENT 'web页面地址', 
  f_button_data LONGTEXT NULL COMMENT '按钮json', 
  f_app_address VARCHAR(500) NULL COMMENT 'app页面地址', 
  f_app_button_data LONGTEXT NULL COMMENT 'app按钮json', 
  f_system_id VARCHAR(50) NULL COMMENT '系统id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='可视化开发功能已发布表';

CREATE TABLE blade_visual (
  id VARCHAR(64) NOT NULL COMMENT '主键', 
  title VARCHAR(255) NULL COMMENT '大屏标题', 
  background_url LONGTEXT NULL COMMENT '大屏背景', 
  category INT NULL COMMENT '大屏类型', 
  password VARCHAR(255) NULL COMMENT '发布密码', 
  create_user VARCHAR(64) NULL COMMENT '创建人', 
  create_dept VARCHAR(64) NULL COMMENT '创建部门', 
  create_time datetime(0) NULL COMMENT '创建时间', 
  update_user VARCHAR(64) NULL COMMENT '修改人', 
  update_time datetime(0) NULL COMMENT '修改时间', 
  status INT NOT NULL COMMENT '状态', 
  is_deleted INT NOT NULL COMMENT '是否已删除', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  system_id VARCHAR(50) NULL COMMENT '应用id',
   PRIMARY KEY (id, f_tenant_id)
) COMMENT='大屏信息';

CREATE TABLE blade_visual_assets (
  id VARCHAR(64) NOT NULL COMMENT '主键', 
  assetsName VARCHAR(100) NULL COMMENT '资源名称', 
  assetsSize VARCHAR(50) NULL COMMENT '资源大小 1M', 
  assetsTime datetime(0) NULL COMMENT '资源上传时间', 
  assetsType VARCHAR(50) NULL COMMENT '资源后缀名', 
  assetsUrl VARCHAR(255) NULL COMMENT '资源地址', 
  f_tenant_id VARCHAR(50) NOT NULL COMMENT '租户id', 
  system_id VARCHAR(50) NULL COMMENT '应用id',
   PRIMARY KEY (id, f_tenant_id)
) COMMENT='大屏静态资源';

CREATE TABLE blade_visual_category (
  id VARCHAR(64) NOT NULL COMMENT '主键', 
  category_key VARCHAR(12) NULL COMMENT '分类键值', 
  category_value VARCHAR(64) NULL COMMENT '分类名称', 
  is_deleted INT DEFAULT 0 NOT NULL COMMENT '是否已删除', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  system_id VARCHAR(50) NULL COMMENT '应用id',
   PRIMARY KEY (id, f_tenant_id)
) COMMENT='大屏分类';

CREATE TABLE blade_visual_component (
  id VARCHAR(64) NOT NULL COMMENT '主键', 
  name VARCHAR(50) NULL COMMENT '组件名称', 
  content LONGTEXT NULL COMMENT '组件内容', 
  type INT NULL COMMENT '组件类型', 
  img VARCHAR(255) NULL COMMENT '组件图片', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  system_id VARCHAR(50) NULL COMMENT '应用id',
   PRIMARY KEY (id, f_tenant_id)
) COMMENT='大屏自定义组件';

CREATE TABLE blade_visual_config (
  id VARCHAR(64) NOT NULL COMMENT '主键', 
  visual_id VARCHAR(64) NULL COMMENT '可视化表主键', 
  detail LONGTEXT NULL COMMENT '配置json', 
  `component` LONGTEXT NULL COMMENT '组件json', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (id, f_tenant_id)
) COMMENT='大屏信息配置';

CREATE TABLE blade_visual_db (
  id VARCHAR(64) NOT NULL COMMENT '主键', 
  name VARCHAR(100) NULL COMMENT '名称', 
  driver_class VARCHAR(100) NULL COMMENT '驱动类', 
  url VARCHAR(500) NULL COMMENT '连接地址', 
  username VARCHAR(50) NULL COMMENT '用户名', 
  password VARCHAR(100) NULL COMMENT '密码', 
  remark VARCHAR(255) NULL COMMENT '备注', 
  create_user VARCHAR(64) NULL COMMENT '创建人', 
  create_dept VARCHAR(64) NULL COMMENT '创建部门', 
  create_time datetime(0) NULL COMMENT '创建时间', 
  update_user VARCHAR(64) NULL COMMENT '修改人', 
  update_time datetime(0) NULL COMMENT '修改时间', 
  status INT NULL COMMENT '状态', 
  is_deleted INT NULL COMMENT '是否已删除', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  system_id VARCHAR(50) NULL COMMENT '应用id',
   PRIMARY KEY (id, f_tenant_id)
) COMMENT='大屏数据源';

CREATE TABLE blade_visual_glob (
  id VARCHAR(64) NOT NULL COMMENT '主键', 
  globalName VARCHAR(255) NULL COMMENT '变量名称', 
  globalKey VARCHAR(255) NULL COMMENT '变量Key', 
  globalValue VARCHAR(4000) NULL COMMENT '变量值', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  system_id VARCHAR(50) NULL COMMENT '应用id',
   PRIMARY KEY (id, f_tenant_id)
) COMMENT='大屏全局变量';

CREATE TABLE blade_visual_map (
  id VARCHAR(64) NOT NULL COMMENT '主键', 
  name VARCHAR(255) NULL COMMENT '地图名称', 
  data LONGTEXT NULL COMMENT '地图数据', 
  code VARCHAR(20) NULL COMMENT '地图编码', 
  map_level INT NULL COMMENT '地图级别 0:国家 1:省份 2:城市 3:区县', 
  parent_id VARCHAR(64) NULL COMMENT '上级ID', 
  parent_code VARCHAR(20) NULL COMMENT '上级编码', 
  ancestors VARCHAR(255) NULL COMMENT '祖编码', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (id, f_tenant_id)
) COMMENT='大屏地图';

CREATE TABLE blade_visual_record (
  id VARCHAR(64) NOT NULL COMMENT '主键', 
  name VARCHAR(255) NULL COMMENT '名称', 
  url VARCHAR(255) NULL COMMENT '请求地址', 
  dataType INT NULL COMMENT '数据集类型', 
  dataMethod VARCHAR(255) NULL COMMENT '请求方法', 
  dataHeader VARCHAR(4000) NULL COMMENT '请求头部', 
  data VARCHAR(4000) NULL COMMENT '请求数据', 
  dataQuery VARCHAR(4000) NULL COMMENT '请求参数', 
  dataQueryType VARCHAR(255) NULL COMMENT '请求参数类型', 
  dataFormatter LONGTEXT NULL COMMENT '过滤器', 
  proxy INT NULL COMMENT '开启跨域', 
  wsUrl VARCHAR(255) NULL COMMENT 'WebSocket地址', 
  dbsql VARCHAR(255) NULL, 
  fsql LONGTEXT NULL, 
  result VARCHAR(255) NULL, 
  mqttUrl VARCHAR(255) NULL COMMENT 'MQTT地址', 
  mqttConfig LONGTEXT NULL COMMENT 'MQTT配置', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  system_id VARCHAR(50) NULL COMMENT '应用id',
   PRIMARY KEY (id, f_tenant_id)
) COMMENT='大屏数据集';

CREATE TABLE ct293714178055641925 (
  selectField107 VARCHAR(255) NULL COMMENT '乐器', 
  f_id VARCHAR(50) NOT NULL COMMENT '主键', 
  f_foreignId VARCHAR(50) NULL COMMENT '外键', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='子表';

CREATE TABLE ct294012196562705414 (
  dateField117 datetime(0) NULL COMMENT '开始日期', 
  dateField118 datetime(0) NULL COMMENT '结束日期', 
  comInputField119 VARCHAR(255) NULL COMMENT '公司名称', 
  comInputField120 VARCHAR(255) NULL COMMENT '担任职务', 
  textareaField121 VARCHAR(255) NULL COMMENT '主要工作内容', 
  f_id VARCHAR(50) NOT NULL COMMENT '主键', 
  f_foreignId VARCHAR(50) NULL COMMENT '外键', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='子表';

CREATE TABLE ct294022926200511493 (
  comInputField145 VARCHAR(255) NULL COMMENT '包保人社区工作者姓名', 
  comInputField146 VARCHAR(255) NULL COMMENT '包保人社区工作者联系方式', 
  comInputField147 VARCHAR(255) NULL COMMENT '包保人医务工作者姓名', 
  comInputField148 VARCHAR(255) NULL COMMENT '包保人医务工作者联系方式', 
  comInputField149 VARCHAR(255) NULL COMMENT '包保人公安民警姓名', 
  comInputField150 VARCHAR(255) NULL COMMENT '包保人公安民警联系方式', 
  comInputField151 VARCHAR(255) NULL COMMENT '包保人志愿者姓名', 
  comInputField152 VARCHAR(255) NULL COMMENT '包保人志愿者联系方式', 
  f_id VARCHAR(50) NOT NULL COMMENT '主键', 
  f_foreignId VARCHAR(50) NULL COMMENT '外键', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='子表';

CREATE TABLE ct294031961024928774 (
  selectField108 VARCHAR(255) NULL COMMENT '关联目标', 
  selectField109 VARCHAR(255) NULL COMMENT '目标达成度', 
  numInputField112 DECIMAL(10) NULL COMMENT '评分', 
  comInputField111 VARCHAR(255) NULL COMMENT '情况描述', 
  f_id VARCHAR(50) NOT NULL COMMENT '主键', 
  f_foreignId VARCHAR(50) NULL COMMENT '外键', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='子表';

CREATE TABLE ct294031961024928775 (
  selectField114 VARCHAR(255) NULL COMMENT '关联结果', 
  selectField115 VARCHAR(255) NULL COMMENT '关键结果达成度', 
  numInputField116 DECIMAL(10) NULL COMMENT '评分', 
  comInputField117 VARCHAR(255) NULL COMMENT '情况描述', 
  f_id VARCHAR(50) NOT NULL COMMENT '主键', 
  f_foreignId VARCHAR(50) NULL COMMENT '外键', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='子表';

CREATE TABLE ct294037561750363142 (
  comInputField108 VARCHAR(255) NULL COMMENT '巡检结果', 
  dateField109 datetime(0) NULL COMMENT '巡检日期', 
  comInputField110 VARCHAR(255) NULL COMMENT '情况说明', 
  userSelectField111 VARCHAR(255) NULL COMMENT '巡检人', 
  comInputField124 VARCHAR(255) NULL COMMENT '巡检人手机', 
  selectField112 VARCHAR(255) NULL COMMENT '巡检分类', 
  numInputField113 DECIMAL(10) NULL COMMENT '设备完好率', 
  uploadFzField114 LONGTEXT NULL COMMENT '现场照片', 
  f_id VARCHAR(50) NOT NULL COMMENT '主键', 
  f_foreignId VARCHAR(50) NULL COMMENT '外键', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='子表';

CREATE TABLE ct294037561750363143 (
  comInputField116 VARCHAR(255) NULL COMMENT '维修结果', 
  dateField117 datetime(0) NULL COMMENT '维修日期', 
  comInputField118 VARCHAR(255) NULL COMMENT '维修内容', 
  userSelectField119 VARCHAR(255) NULL COMMENT '维修人', 
  comInputField125 VARCHAR(255) NULL COMMENT '维修人手机', 
  uploadFzField122 LONGTEXT NULL COMMENT '现场照片', 
  f_id VARCHAR(50) NOT NULL COMMENT '主键', 
  f_foreignId VARCHAR(50) NULL COMMENT '外键', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='子表';

CREATE TABLE ct294099893327272966 (
  comInputField108 VARCHAR(255) NULL COMMENT '出差地点', 
  dateField109 datetime(0) NULL COMMENT '开始日期', 
  dateField110 datetime(0) NULL COMMENT '结束日期', 
  comInputField111 VARCHAR(255) NULL COMMENT '出差事由', 
  f_id VARCHAR(50) NOT NULL COMMENT '主键', 
  f_foreignId VARCHAR(50) NULL COMMENT '外键', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='子表';

CREATE TABLE ct294376098702073542 (
  comInputField106 VARCHAR(255) NULL COMMENT '商品名', 
  comInputField107 VARCHAR(255) NULL COMMENT '编号', 
  numInputField108 DECIMAL(10) NULL COMMENT '销售价', 
  numInputField109 DECIMAL(10) NULL COMMENT '当前库存', 
  numInputField110 DECIMAL(10) NULL COMMENT '数量', 
  numInputField111 DECIMAL(10) NULL COMMENT '单品总价', 
  f_id VARCHAR(50) NOT NULL COMMENT '主键', 
  f_foreignId VARCHAR(50) NULL COMMENT '外键', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='子表';

CREATE TABLE ct294382866144468678 (
  comInputField111 VARCHAR(255) NULL COMMENT '商品名称', 
  comInputField112 VARCHAR(255) NULL COMMENT '编号', 
  numInputField113 DECIMAL(10) NULL COMMENT '采购价', 
  numInputField114 DECIMAL(10) NULL COMMENT '数量', 
  calculateField118 VARCHAR(255) NULL COMMENT '单品总价', 
  numInputField116 DECIMAL(10) NULL COMMENT '当前库存', 
  numInputField117 DECIMAL(10) NULL COMMENT '入库后库存', 
  f_id VARCHAR(50) NOT NULL COMMENT '主键', 
  f_foreignId VARCHAR(50) NULL COMMENT '外键', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='子表';

CREATE TABLE ct395899726056134917 (
  comSelectField111 VARCHAR(255) NULL COMMENT '默认当前组织', 
  depSelectField112 VARCHAR(255) NULL COMMENT '默认当前部门', 
  userSelectField113 VARCHAR(255) NULL COMMENT '默认当前用户', 
  dateField114 datetime(0) NULL COMMENT '默认当前系统时间', 
  f_id VARCHAR(50) NOT NULL COMMENT '主键', 
  f_foreignId VARCHAR(50) NULL COMMENT '外键', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='3.4.6新增功能汇总示例-子表';

CREATE TABLE ct469496947162544645 (
  inputField110 VARCHAR(255) NULL COMMENT '摘要', 
  selectField112 VARCHAR(255) NULL COMMENT '下拉选择', 
  cascaderField114 VARCHAR(255) NULL COMMENT '级联选择', 
  textareaField113 VARCHAR(255) NULL COMMENT '说明', 
  inputNumberField115 DECIMAL(38, 15) NULL COMMENT '金额', 
  f_id VARCHAR(50) NOT NULL COMMENT '主键', 
  f_foreign_id VARCHAR(50) NULL COMMENT '外键', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='复杂表头示例-子表';

CREATE TABLE ct469499339585157637 (
  organizeSelectField114 VARCHAR(255) NULL COMMENT '组织选择', 
  depSelectField115 VARCHAR(255) NULL COMMENT '部门选择', 
  posSelectField116 VARCHAR(255) NULL COMMENT '岗位选择', 
  userSelectField117 VARCHAR(255) NULL COMMENT '用户选择', 
  usersSelectField118 VARCHAR(255) NULL COMMENT '用户组件', 
  groupSelectField119 VARCHAR(255) NULL COMMENT '分组选择', 
  f_id VARCHAR(50) NOT NULL COMMENT '主键', 
  f_foreign_id VARCHAR(50) NULL COMMENT '外键', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='高级控件和默认查询-子表';

CREATE TABLE ct585077626071155013 (
  inputField108 VARCHAR(255) NULL COMMENT '产品编号', 
  inputField109 VARCHAR(255) NULL COMMENT '产品名称', 
  inputField110 VARCHAR(255) NULL COMMENT '规格型号', 
  inputField112 VARCHAR(255) NULL COMMENT '单位', 
  inputNumberField113 DECIMAL(38, 15) NULL COMMENT '单价', 
  inputNumberField114 DECIMAL(38, 15) NULL COMMENT '数量', 
  calculateField115 DECIMAL(38, 2) NULL COMMENT '小计', 
  f_id VARCHAR(50) NOT NULL COMMENT '主键', 
  f_foreign_id VARCHAR(50) NULL COMMENT '外键', 
  f_tenant_id VARCHAR(50) NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='采购合同-子表';

CREATE TABLE ct585113061728190981 (
  datePickerField101 datetime(0) NULL COMMENT '费用月份', 
  inputNumberField103 DECIMAL(38, 15) NULL COMMENT '用水量', 
  inputNumberField104 DECIMAL(38, 15) NULL COMMENT '单价', 
  f_id VARCHAR(50) NOT NULL COMMENT '主键', 
  f_foreign_id VARCHAR(50) NULL COMMENT '外键', 
  f_tenant_id VARCHAR(50) NOT NULL COMMENT '租户id', 
  inputNumberField105 DECIMAL(65, 3) NULL COMMENT '合计',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='水电费用-子表';

CREATE TABLE ct585113061732385285 (
  datePickerField113 datetime(0) NULL COMMENT '费用月份', 
  inputNumberField114 DECIMAL(38, 15) NULL COMMENT '用电量', 
  inputNumberField115 DECIMAL(38, 15) NULL COMMENT '单价', 
  f_id VARCHAR(50) NOT NULL COMMENT '主键', 
  f_foreign_id VARCHAR(50) NULL COMMENT '外键', 
  f_tenant_id VARCHAR(50) NOT NULL COMMENT '租户id', 
  inputNumberField116 DECIMAL(65, 3) NULL COMMENT '合计',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='水电费用-子表';

CREATE TABLE ct585115948990595589 (
  inputField111 VARCHAR(255) NULL COMMENT '品名', 
  inputField112 VARCHAR(255) NULL COMMENT '规格', 
  inputField113 VARCHAR(255) NULL COMMENT '单位', 
  inputNumberField114 DECIMAL(38, 15) NULL COMMENT '单价', 
  inputNumberField115 DECIMAL(38, 15) NULL COMMENT '数量', 
  f_id VARCHAR(50) NOT NULL COMMENT '主键', 
  f_foreign_id VARCHAR(50) NULL COMMENT '外键', 
  f_tenant_id VARCHAR(50) NOT NULL COMMENT '租户id', 
  inputNumberField116 DECIMAL(18, 3) NULL COMMENT '小计',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='报价信息-子表';

CREATE TABLE ct585115958725575173 (
  datePickerField115 datetime(0) NULL COMMENT '开始年月', 
  datePickerField116 datetime(0) NULL COMMENT '日期选择', 
  inputField117 VARCHAR(255) NULL COMMENT '院校名称', 
  inputField118 VARCHAR(255) NULL COMMENT '专业', 
  f_id VARCHAR(50) NOT NULL COMMENT '主键', 
  f_foreign_id VARCHAR(50) NULL COMMENT '外键', 
  f_tenant_id VARCHAR(50) NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='入职申请-子表';

CREATE TABLE ct585115958725575174 (
  datePickerField120 datetime(0) NULL COMMENT '开始年月', 
  datePickerField121 datetime(0) NULL COMMENT '日期选择', 
  inputField122 VARCHAR(255) NULL COMMENT '工作单位', 
  inputField123 VARCHAR(255) NULL COMMENT '职位', 
  f_id VARCHAR(50) NOT NULL COMMENT '主键', 
  f_foreign_id VARCHAR(50) NULL COMMENT '外键', 
  f_tenant_id VARCHAR(50) NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='入职申请-子表';

CREATE TABLE data_report (
  F_Id VARCHAR(50) NOT NULL COMMENT '主键ID', 
  F_CategoryId VARCHAR(50) NULL COMMENT '分组ID', 
  F_FullName VARCHAR(50) NULL COMMENT '报表名称', 
  F_Content LONGTEXT NULL COMMENT '报表内容', 
  F_EnCode VARCHAR(50) NULL COMMENT '编码', 
  F_SortCode VARCHAR(50) NULL COMMENT '排序码(默认0)', 
  F_EnabledMark INT NULL COMMENT '状态(0-默认，禁用，1-启用)', 
  F_Description VARCHAR(500) NULL COMMENT '描述或说明', 
  F_CreatorTime datetime(0) NULL COMMENT '创建时间', 
  F_CreatorUserId VARCHAR(50) NULL COMMENT '创建用户', 
  F_LastModifyTime datetime(0) NULL COMMENT '修改时间', 
  F_LastModifyUserId VARCHAR(50) NULL COMMENT '修改用户', 
  F_DeleteMark INT NULL COMMENT '删除标志(默认0)', 
  F_DeleteTime datetime(0) NULL COMMENT '删除时间', 
  F_DeleteUserId VARCHAR(50) NULL COMMENT '删除用户id', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_system_id VARCHAR(50) NULL COMMENT '应用id',
   PRIMARY KEY (F_Id, f_tenant_id)
) COMMENT='数据报表';

CREATE TABLE ext_big_data (
  f_id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  f_en_code VARCHAR(200) NULL COMMENT '编号', 
  f_full_name VARCHAR(200) NULL COMMENT '名称', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='大数据测试';

CREATE TABLE ext_customer (
  f_id VARCHAR(50) NOT NULL COMMENT '主键', 
  f_en_code VARCHAR(50) NULL COMMENT '编码', 
  f_customer_name VARCHAR(50) NULL COMMENT '客户名称', 
  f_address VARCHAR(255) NULL COMMENT '地址', 
  f_full_name VARCHAR(50) NULL COMMENT '名称', 
  f_contact_tel VARCHAR(50) NULL COMMENT '联系方式', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='客户信息';

CREATE TABLE ext_document (
  f_id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  f_parent_id VARCHAR(50) NULL COMMENT '文档父级', 
  f_type INT NULL COMMENT '文档分类', 
  f_full_name VARCHAR(200) NULL COMMENT '文件名称', 
  f_file_path VARCHAR(2000) NULL COMMENT '文件路径', 
  f_file_size VARCHAR(50) NULL COMMENT '文件大小', 
  f_file_extension VARCHAR(50) NULL COMMENT '文件后缀', 
  f_read_count INT NULL COMMENT '阅读数量', 
  f_is_share INT NULL COMMENT '是否共享', 
  f_share_time datetime(0) NULL COMMENT '共享时间', 
  f_upload_url VARCHAR(255) NULL COMMENT '下载地址', 
  f_description VARCHAR(500) NULL COMMENT '描述或说明', 
  f_enabled_mark INT NULL COMMENT '有效标志(0-禁用，1-启用)', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_tag_id VARCHAR(255) NULL COMMENT '标签',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='知识文档';

CREATE TABLE ext_document_log (
  f_id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  f_document_id VARCHAR(50) NULL COMMENT '文档主键', 
  f_child_document VARCHAR(500) NULL COMMENT '子文件id', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='文档中心记录表';

CREATE TABLE ext_document_share (
  f_id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  f_document_id VARCHAR(50) NULL COMMENT '文档主键', 
  f_share_user_id VARCHAR(50) NULL COMMENT '共享人员', 
  f_share_time datetime(0) NULL COMMENT '共享时间', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='知识文档共享';

CREATE TABLE ext_email_config (
  f_id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  f_pop3_host VARCHAR(50) NULL COMMENT 'POP3服务', 
  f_pop3_port INT NULL COMMENT 'POP3端口', 
  f_smtp_host VARCHAR(50) NULL COMMENT 'SMTP服务', 
  f_smtp_port INT NULL COMMENT 'SMTP端口', 
  f_account VARCHAR(50) NULL COMMENT '账户', 
  f_password VARCHAR(50) NULL COMMENT '密码', 
  f_ssl INT NULL COMMENT 'SSL登录', 
  f_sender_name VARCHAR(50) NULL COMMENT '发件人名称', 
  f_folder_json LONGTEXT NULL COMMENT '我的文件夹', 
  f_description VARCHAR(500) NULL COMMENT '描述或说明', 
  f_enabled_mark INT NULL COMMENT '有效标志(0-禁用，1-启用)', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='邮件配置';

CREATE TABLE ext_email_receive (
  f_id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  f_type INT NULL COMMENT '类型', 
  f_maccount VARCHAR(50) NULL COMMENT '邮箱账户', 
  f_mid VARCHAR(200) NULL COMMENT 'F_MID', 
  f_sender VARCHAR(50) NULL COMMENT '发件人', 
  f_sender_name VARCHAR(50) NULL COMMENT '发件人名称', 
  f_subject VARCHAR(200) NULL COMMENT '主题', 
  f_body_text LONGTEXT NULL COMMENT '正文', 
  f_attachment LONGTEXT NULL COMMENT '附件', 
  f_read INT NULL COMMENT '阅读', 
  f_date datetime(0) NULL, 
  f_starred INT NULL COMMENT '星标', 
  f_description VARCHAR(500) NULL COMMENT '描述或说明', 
  f_enabled_mark INT NULL COMMENT '有效标志(0-禁用，1-启用)', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='邮件接收';

CREATE TABLE ext_email_send (
  f_id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  f_type INT NULL COMMENT '类型', 
  f_sender LONGTEXT NULL COMMENT '发件人', 
  f_to LONGTEXT NULL COMMENT '收件人', 
  f_cc LONGTEXT NULL COMMENT '抄送人', 
  f_bcc LONGTEXT NULL COMMENT '密送人', 
  f_colour VARCHAR(50) NULL COMMENT '颜色', 
  f_subject VARCHAR(200) NULL COMMENT '主题', 
  f_body_text LONGTEXT NULL COMMENT '正文', 
  f_attachment LONGTEXT NULL COMMENT '附件', 
  f_state INT NULL COMMENT '状态', 
  f_description VARCHAR(500) NULL COMMENT '描述或说明', 
  f_enabled_mark INT NULL COMMENT '有效标志(0-禁用，1-启用)', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='邮件发送';

CREATE TABLE ext_employee (
  f_id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  f_en_code VARCHAR(50) NULL COMMENT '工号', 
  f_full_name VARCHAR(50) NULL COMMENT '姓名', 
  f_gender VARCHAR(50) NULL COMMENT '性别', 
  f_department_name VARCHAR(255) NULL COMMENT '部门', 
  f_position_name VARCHAR(50) NULL COMMENT '职位', 
  f_working_nature VARCHAR(50) NULL COMMENT '用工性质', 
  f_id_number VARCHAR(50) NULL COMMENT '身份证号', 
  f_telephone VARCHAR(50) NULL COMMENT '联系电话', 
  f_attend_work_time datetime(0) NULL COMMENT '参加工作', 
  f_birthday datetime(0) NULL COMMENT '出生年月', 
  f_education VARCHAR(50) NULL COMMENT '最高学历', 
  f_major VARCHAR(50) NULL COMMENT '所学专业', 
  f_graduation_academy VARCHAR(50) NULL COMMENT '毕业院校', 
  f_graduation_time datetime(0) NULL COMMENT '毕业时间', 
  f_description VARCHAR(500) NULL COMMENT '描述或说明', 
  f_enabled_mark INT NULL COMMENT '有效标志(0-禁用，1-启用)', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='职员信息';

CREATE TABLE ext_order (
  f_id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  f_customer_id VARCHAR(50) NULL COMMENT '客户Id', 
  f_customer_name VARCHAR(50) NULL COMMENT '客户名称', 
  f_salesman_id VARCHAR(50) NULL COMMENT '业务员Id', 
  f_salesman_name VARCHAR(50) NULL COMMENT '业务员', 
  f_order_date datetime(0) NULL COMMENT '订单日期', 
  f_order_code VARCHAR(50) NULL COMMENT '订单编号', 
  f_transport_mode VARCHAR(50) NULL COMMENT '运输方式', 
  f_delivery_date datetime(0) NULL COMMENT '发货日期', 
  f_delivery_address LONGTEXT NULL COMMENT '发货地址', 
  f_payment_mode VARCHAR(50) NULL COMMENT '付款方式', 
  f_receivable_money DECIMAL(18, 2) NULL COMMENT '应收金额', 
  f_earnest_rate DECIMAL(18, 2) NULL COMMENT '定金比率', 
  f_prepay_earnest DECIMAL(18, 2) NULL COMMENT '预付定金', 
  f_current_state INT NULL COMMENT '当前状态', 
  f_file_json LONGTEXT NULL COMMENT '附件信息', 
  f_flow_id VARCHAR(50) NULL COMMENT '引擎id', 
  f_description VARCHAR(500) NULL COMMENT '描述或说明', 
  f_enabled_mark INT NULL COMMENT '有效标志(0-禁用，1-启用)', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='订单信息';

CREATE TABLE ext_order_2 (
  f_id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  f_customer_id VARCHAR(50) NULL COMMENT '客户Id', 
  f_customer_name VARCHAR(50) NULL COMMENT '客户名称', 
  f_salesman_id VARCHAR(50) NULL COMMENT '业务员Id', 
  f_salesman_name VARCHAR(50) NULL COMMENT '业务员', 
  f_order_date datetime(0) NULL COMMENT '订单日期', 
  f_order_code VARCHAR(50) NULL COMMENT '订单编号', 
  f_transport_mode VARCHAR(50) NULL COMMENT '运输方式', 
  f_delivery_date datetime(0) NULL COMMENT '发货日期', 
  f_delivery_address LONGTEXT NULL COMMENT '发货地址', 
  f_payment_mode VARCHAR(50) NULL COMMENT '付款方式', 
  f_receivable_money DECIMAL(18, 2) NULL COMMENT '应收金额', 
  f_earnest_rate DECIMAL(18, 2) NULL COMMENT '定金比率', 
  f_prepay_earnest DECIMAL(18, 2) NULL COMMENT '预付定金', 
  f_current_state INT NULL COMMENT '当前状态', 
  f_file_json LONGTEXT NULL COMMENT '附件信息', 
  f_flow_id VARCHAR(50) NULL COMMENT '引擎id', 
  f_description VARCHAR(500) NULL COMMENT '描述或说明', 
  f_enabled_mark INT NULL COMMENT '有效标志(0-禁用，1-启用)', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_flow_task_id VARCHAR(50) NULL COMMENT '流程任务主键', 
  f_inte_assistant INT NULL COMMENT '集成助手数据标识', 
  f_flow_state INT NULL COMMENT '流程任务状态',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='订单信息-在线';

CREATE TABLE ext_order_entry (
  f_id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  f_order_id VARCHAR(50) NULL COMMENT '订单主键', 
  f_goods_id VARCHAR(50) NULL COMMENT '商品Id', 
  f_goods_code VARCHAR(50) NULL COMMENT '商品编码', 
  f_goods_name VARCHAR(50) NULL COMMENT '商品名称', 
  f_specifications VARCHAR(50) NULL COMMENT '规格型号', 
  f_unit VARCHAR(50) NULL COMMENT '单位', 
  f_qty DECIMAL(18, 2) NULL COMMENT '数量', 
  f_price DECIMAL(18, 2) NULL COMMENT '单价', 
  f_amount DECIMAL(18, 2) NULL COMMENT '金额', 
  f_discount DECIMAL(18, 2) NULL COMMENT '折扣%', 
  f_cess DECIMAL(18, 2) NULL COMMENT '税率%', 
  f_actual_price DECIMAL(18, 2) NULL COMMENT '实际单价', 
  f_actual_amount DECIMAL(18, 2) NULL COMMENT '实际金额', 
  f_description VARCHAR(500) NULL COMMENT '描述或说明', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='订单明细';

CREATE TABLE ext_order_entry_2 (
  f_id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  f_order_id VARCHAR(50) NULL COMMENT '订单主键', 
  f_goods_id VARCHAR(50) NULL COMMENT '商品Id', 
  f_goods_code VARCHAR(50) NULL COMMENT '商品编码', 
  f_goods_name VARCHAR(50) NULL COMMENT '商品名称', 
  f_specifications VARCHAR(50) NULL COMMENT '规格型号', 
  f_unit VARCHAR(50) NULL COMMENT '单位', 
  f_qty DECIMAL(18, 2) NULL COMMENT '数量', 
  f_price DECIMAL(18, 2) NULL COMMENT '单价', 
  f_amount DECIMAL(18, 2) NULL COMMENT '金额', 
  f_discount DECIMAL(18, 2) NULL COMMENT '折扣%', 
  f_cess DECIMAL(18, 2) NULL COMMENT '税率%', 
  f_actual_price DECIMAL(18, 2) NULL COMMENT '实际单价', 
  f_actual_amount DECIMAL(18, 2) NULL COMMENT '实际金额', 
  f_description VARCHAR(500) NULL COMMENT '描述或说明', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='订单明细-在线';

CREATE TABLE ext_order_receivable (
  f_id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  f_order_id VARCHAR(50) NULL COMMENT '订单主键', 
  f_abstract VARCHAR(500) NULL COMMENT '收款摘要', 
  f_receivable_date datetime(0) NULL COMMENT '收款日期', 
  f_receivable_rate DECIMAL(18, 2) NULL COMMENT '收款比率', 
  f_receivable_money DECIMAL(18, 2) NULL COMMENT '收款金额', 
  f_receivable_mode VARCHAR(50) NULL COMMENT '收款方式', 
  f_receivable_state INT NULL COMMENT '收款状态', 
  f_description VARCHAR(500) NULL COMMENT '描述或说明', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='订单收款';

CREATE TABLE ext_order_receivable_2 (
  f_id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  f_order_id VARCHAR(50) NULL COMMENT '订单主键', 
  f_abstract VARCHAR(500) NULL COMMENT '收款摘要', 
  f_receivable_date datetime(0) NULL COMMENT '收款日期', 
  f_receivable_rate DECIMAL(18, 2) NULL COMMENT '收款比率', 
  f_receivable_money DECIMAL(18, 2) NULL COMMENT '收款金额', 
  f_receivable_mode VARCHAR(50) NULL COMMENT '收款方式', 
  f_receivable_state INT NULL COMMENT '收款状态', 
  f_description VARCHAR(500) NULL COMMENT '描述或说明', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='订单收款-在线';

CREATE TABLE ext_product (
  f_id VARCHAR(50) NOT NULL, 
  f_en_code VARCHAR(50) NULL COMMENT '订单编号', 
  f_type VARCHAR(50) NULL COMMENT '客户类别', 
  f_customer_id VARCHAR(50) NULL COMMENT '客户id', 
  f_customer_name VARCHAR(50) NULL COMMENT '客户名称', 
  f_salesman_id VARCHAR(50) NULL COMMENT '制单人id', 
  f_salesman_name VARCHAR(50) NULL COMMENT '制单人名称', 
  f_salesman_date datetime(0) NULL COMMENT '制单日期', 
  f_audit_name VARCHAR(50) NULL COMMENT '审核人', 
  f_audit_date datetime(0) NULL COMMENT '审核日期', 
  f_audit_state INT NULL COMMENT '审核状态', 
  f_goods_warehouse VARCHAR(50) NULL COMMENT '发货仓库', 
  f_goods_date datetime(0) NULL COMMENT '发货通知时间', 
  f_consignor VARCHAR(50) NULL COMMENT '发货通知人', 
  f_goods_state INT NULL COMMENT '发货通知', 
  f_close_state INT NULL COMMENT '关闭状态', 
  f_close_date datetime(0) NULL COMMENT '关闭日期', 
  f_gathering_type VARCHAR(50) NULL COMMENT '收款方式', 
  f_business VARCHAR(50) NULL COMMENT '业务员', 
  f_address VARCHAR(50) NULL COMMENT '送货地址', 
  f_contact_tel VARCHAR(50) NULL COMMENT '联系方式', 
  f_contact_name VARCHAR(50) NULL COMMENT '联系人', 
  f_harvest_msg INT NULL COMMENT '收货消息', 
  f_harvest_warehouse VARCHAR(50) NULL COMMENT '收货仓库', 
  f_issuing_name VARCHAR(50) NULL COMMENT '代发客户', 
  f_part_price DECIMAL(18, 2) NULL COMMENT '让利金额', 
  f_reduced_price DECIMAL(18, 2) NULL COMMENT '优惠金额', 
  f_discount_price DECIMAL(18, 2) NULL COMMENT '折后金额', 
  f_description VARCHAR(500) NULL COMMENT '描述或说明', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='销售订单';

CREATE TABLE ext_product_classify (
  f_id VARCHAR(50) NOT NULL COMMENT '主键', 
  f_parent_id VARCHAR(50) NULL COMMENT '上级', 
  f_full_name VARCHAR(50) NULL COMMENT '名称', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='产品分类';

CREATE TABLE ext_product_entry (
  f_id VARCHAR(50) NOT NULL COMMENT '主键', 
  f_product_id VARCHAR(50) NULL COMMENT '订单主键', 
  f_product_code VARCHAR(50) NULL COMMENT '产品编号', 
  f_product_name VARCHAR(50) NULL COMMENT '产品名称', 
  f_product_specification VARCHAR(50) NULL COMMENT '产品规格', 
  f_qty INT NULL COMMENT '数量', 
  f_command_type VARCHAR(50) NULL COMMENT '控制方式', 
  f_type VARCHAR(50) NULL COMMENT '订货类型', 
  f_money DECIMAL(18, 2) NULL COMMENT '单价', 
  f_util VARCHAR(50) NULL COMMENT '单位', 
  f_price DECIMAL(18, 2) NULL COMMENT '折后单价', 
  f_amount DECIMAL(18, 2) NULL COMMENT '金额', 
  f_activity VARCHAR(50) NULL COMMENT '活动', 
  f_description VARCHAR(500) NULL COMMENT '描述或说明', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='产品明细';

CREATE TABLE ext_product_goods (
  f_id VARCHAR(50) NOT NULL COMMENT '主键', 
  f_classify_id VARCHAR(50) NULL COMMENT '分类主键', 
  f_en_code VARCHAR(50) NULL COMMENT '产品编号', 
  f_full_name VARCHAR(50) NULL COMMENT '产品名称', 
  f_type VARCHAR(50) NULL COMMENT '产品分类', 
  f_amount DECIMAL(18, 2) NULL COMMENT '金额', 
  f_money DECIMAL(18, 2) NULL COMMENT '单价', 
  f_product_specification VARCHAR(50) NULL COMMENT '产品规格', 
  f_qty INT NULL COMMENT '库存数', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='产品商品';

CREATE TABLE ext_project_gantt (
  f_id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  f_parent_id VARCHAR(50) NULL COMMENT '项目上级', 
  f_project_id VARCHAR(50) NULL COMMENT '项目主键', 
  f_type INT NULL COMMENT '项目类型', 
  f_en_code VARCHAR(50) NULL COMMENT '项目编号', 
  f_full_name VARCHAR(50) NULL COMMENT '项目名称', 
  f_time_limit DECIMAL(18) NULL COMMENT '项目工期', 
  f_sign VARCHAR(50) NULL COMMENT '项目标记', 
  f_sign_color VARCHAR(50) NULL COMMENT '标记颜色', 
  f_start_time datetime(0) NULL COMMENT '开始时间', 
  f_end_time datetime(0) NULL COMMENT '结束时间', 
  f_schedule INT NULL COMMENT '当前进度', 
  f_manager_ids LONGTEXT NULL COMMENT '负责人', 
  f_description VARCHAR(500) NULL COMMENT '描述或说明', 
  f_enabled_mark INT NULL COMMENT '有效标志(0-禁用，1-启用)', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='项目计划';

CREATE TABLE ext_table_example (
  f_id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  f_interaction_date datetime(0) NULL COMMENT '交互日期', 
  f_project_code VARCHAR(50) NULL COMMENT '项目编码', 
  f_project_name VARCHAR(50) NULL COMMENT '项目名称', 
  f_principal VARCHAR(50) NULL COMMENT '负责人', 
  f_jack_stands VARCHAR(50) NULL COMMENT '立顶人', 
  f_project_type VARCHAR(50) NULL COMMENT '项目类型', 
  f_project_phase VARCHAR(200) NULL COMMENT '项目阶段', 
  f_customer_name VARCHAR(50) NULL COMMENT '客户名称', 
  f_cost_amount DECIMAL(18, 2) NULL COMMENT '费用金额', 
  f_tunes_amount DECIMAL(18, 2) NULL COMMENT '已用金额', 
  f_projected_income DECIMAL(18, 2) NULL COMMENT '预计收入', 
  f_registrant VARCHAR(50) NULL COMMENT '登记人', 
  f_register_date datetime(0) NULL COMMENT '登记时间', 
  f_sign LONGTEXT NULL COMMENT '标记', 
  f_postil_json LONGTEXT NULL COMMENT '批注列表Json', 
  f_postil_count INT NULL COMMENT '批注总数', 
  f_description VARCHAR(500) NULL COMMENT '描述或说明', 
  f_enabled_mark INT NULL COMMENT '有效标志(0-禁用，1-启用)', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='表格示例数据';

CREATE TABLE ext_work_log (
  f_id VARCHAR(50) NOT NULL, 
  f_title VARCHAR(50) NULL COMMENT '日志标题', 
  f_today_content VARCHAR(2000) NULL COMMENT '今天内容', 
  f_tomorrow_content VARCHAR(2000) NULL COMMENT '明天内容', 
  f_question VARCHAR(2000) NULL COMMENT '遇到问题', 
  f_to_user_id LONGTEXT NULL COMMENT '发送给谁', 
  f_description VARCHAR(500) NULL COMMENT '描述', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_enabled_mark INT NULL COMMENT '有效标志', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='工作日志';

CREATE TABLE ext_work_log_share (
  f_id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  f_work_log_id VARCHAR(50) NULL COMMENT '日志主键', 
  f_share_user_id VARCHAR(50) NULL COMMENT '共享人员', 
  f_share_time datetime(0) NULL COMMENT '共享时间', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='工作日志分享';

CREATE TABLE mt293714178051447621 (
  comInputField115 VARCHAR(255) NULL COMMENT '编号', 
  comInputField103 VARCHAR(255) NULL COMMENT '姓名', 
  dateField102 datetime(0) NULL COMMENT '报名时间', 
  selectField111 VARCHAR(255) NULL COMMENT '性别', 
  comInputField110 VARCHAR(255) NULL COMMENT '年纪', 
  comInputField104 VARCHAR(255) NULL COMMENT '联系电话', 
  comInputField112 VARCHAR(255) NULL COMMENT '籍贯', 
  comInputField113 VARCHAR(255) NULL COMMENT '家庭地址', 
  numInputField116 DECIMAL(10) NULL COMMENT '报名费用', 
  f_id VARCHAR(50) NOT NULL COMMENT '主键', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_flow_id VARCHAR(50) NULL COMMENT '流程id', 
  f_flow_task_id VARCHAR(50) NULL COMMENT '流程任务主键', 
  f_inte_assistant INT NULL COMMENT '集成助手数据标识', 
  f_flow_state INT NULL COMMENT '流程任务状态',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='主表';

CREATE TABLE mt293732572561709893 (
  billRuleField119 VARCHAR(255) NULL COMMENT '编号', 
  comInputField102 VARCHAR(255) NULL COMMENT '购药人', 
  comInputField103 VARCHAR(255) NULL COMMENT '药品名称', 
  comInputField104 VARCHAR(255) NULL COMMENT '身份证号', 
  comInputField105 VARCHAR(255) NULL COMMENT '现住址', 
  comInputField106 VARCHAR(255) NULL COMMENT '所属街道社区', 
  comInputField107 VARCHAR(255) NULL COMMENT '电话', 
  radioField108 VARCHAR(255) NULL COMMENT '是否有重点地区旅居史', 
  radioField109 VARCHAR(255) NULL COMMENT '症状描述（是否发热、咳嗽）', 
  comInputField110 VARCHAR(255) NULL COMMENT '工作单位', 
  comInputField111 VARCHAR(255) NULL COMMENT '症状', 
  comInputField112 VARCHAR(255) NULL COMMENT '营业员', 
  comInputField113 VARCHAR(255) NULL COMMENT '联系人电话', 
  dateField114 datetime(0) NULL COMMENT '销售时间', 
  comInputField115 VARCHAR(255) NULL COMMENT '药房名称', 
  comInputField116 VARCHAR(255) NULL COMMENT '许可证', 
  f_id VARCHAR(50) NOT NULL COMMENT '主键', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_flow_id VARCHAR(50) NULL COMMENT '流程id', 
  f_flow_task_id VARCHAR(50) NULL COMMENT '流程任务主键', 
  f_inte_assistant INT NULL COMMENT '集成助手数据标识', 
  f_flow_state INT NULL COMMENT '流程任务状态',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='主表';

CREATE TABLE mt293737725377420101 (
  billRuleField110 VARCHAR(255) NULL COMMENT '编号', 
  comInputField101 VARCHAR(255) NULL COMMENT '姓名', 
  comInputField102 VARCHAR(255) NULL COMMENT '身份证号/护照', 
  uploadFzField109 LONGTEXT NULL COMMENT '身份证', 
  dateField105 datetime(0) NULL COMMENT '核酸检测时间', 
  comInputField106 VARCHAR(255) NULL COMMENT '联系方式（手机或座机）', 
  comInputField107 VARCHAR(255) NULL COMMENT '家庭住址', 
  selectField108 VARCHAR(255) NULL COMMENT '所在社区', 
  f_id VARCHAR(50) NOT NULL COMMENT '主键', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_flow_id VARCHAR(50) NULL COMMENT '流程id', 
  f_flow_task_id VARCHAR(50) NULL COMMENT '流程任务主键', 
  f_inte_assistant INT NULL COMMENT '集成助手数据标识', 
  f_flow_state INT NULL COMMENT '流程任务状态',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='主表';

CREATE TABLE mt293740367726025541 (
  billRuleField101 VARCHAR(255) NULL COMMENT '产品编码', 
  selectField102 VARCHAR(255) NULL COMMENT '产品分类', 
  comInputField116 VARCHAR(255) NULL COMMENT '产品名称', 
  selectField115 VARCHAR(255) NULL COMMENT '产品型号', 
  numInputField105 DECIMAL(10) NULL COMMENT '采购单价', 
  numInputField106 DECIMAL(10) NULL COMMENT '销售单价', 
  uploadImgField107 LONGTEXT NULL COMMENT '产品图片', 
  textareaField108 VARCHAR(255) NULL COMMENT '产品描述', 
  createUserField110 VARCHAR(255) NULL COMMENT '提交人', 
  createTimeField111 datetime(0) NULL COMMENT '创建时间', 
  modifyTimeField113 datetime(0) NULL COMMENT '修改时间', 
  f_id VARCHAR(50) NOT NULL COMMENT '主键', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_flow_id VARCHAR(50) NULL COMMENT '流程id', 
  f_flow_task_id VARCHAR(50) NULL COMMENT '流程任务主键', 
  f_inte_assistant INT NULL COMMENT '集成助手数据标识', 
  f_flow_state INT NULL COMMENT '流程任务状态',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='主表';

CREATE TABLE mt293756710756064069 (
  billRuleField102 VARCHAR(255) NULL COMMENT '编号', 
  userSelectField103 VARCHAR(255) NULL COMMENT '申请人', 
  dateField108 datetime(0) NULL COMMENT '申请时间', 
  dateField104 datetime(0) NULL COMMENT '用车时间', 
  dateField105 datetime(0) NULL COMMENT '归还时间', 
  textareaField107 VARCHAR(255) NULL COMMENT '申请备注', 
  f_id VARCHAR(50) NOT NULL COMMENT '主键', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_flow_id VARCHAR(50) NULL COMMENT '流程id', 
  f_flow_task_id VARCHAR(50) NULL COMMENT '流程任务主键', 
  f_inte_assistant INT NULL COMMENT '集成助手数据标识', 
  f_flow_state INT NULL COMMENT '流程任务状态',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='主表';

CREATE TABLE mt294012196562705413 (
  comInputField102 VARCHAR(255) NULL COMMENT '姓名', 
  radioField103 VARCHAR(255) NULL COMMENT '性别', 
  numInputField113 DECIMAL(10) NULL COMMENT '年纪', 
  comInputField104 VARCHAR(255) NULL COMMENT '联系电话', 
  comInputField105 VARCHAR(255) NULL COMMENT '邮箱', 
  uploadFzField106 LONGTEXT NULL COMMENT '简历附件', 
  textareaField115 VARCHAR(255) NULL COMMENT '家庭地址', 
  comInputField107 VARCHAR(255) NULL COMMENT '身份证号', 
  comInputField108 VARCHAR(255) NULL COMMENT '出生日期', 
  comInputField109 VARCHAR(255) NULL COMMENT '毕业院校', 
  comInputField110 VARCHAR(255) NULL COMMENT '专业名称', 
  selectField112 VARCHAR(255) NULL COMMENT '最高学历', 
  f_id VARCHAR(50) NOT NULL COMMENT '主键', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_flow_id VARCHAR(50) NULL COMMENT '流程id', 
  f_inte_assistant INT NULL COMMENT '集成助手数据标识', 
  f_flow_task_id VARCHAR(50) NULL COMMENT '流程任务主键', 
  f_flow_state INT NULL COMMENT '流程任务状态',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='主表';

CREATE TABLE mt294022926196317189 (
  comInputField101 VARCHAR(255) NULL COMMENT '姓名', 
  radioField102 VARCHAR(255) NULL COMMENT '性别', 
  selectField103 VARCHAR(255) NULL COMMENT '送诊', 
  comInputField104 VARCHAR(255) NULL COMMENT '送诊地址', 
  selectField105 VARCHAR(255) NULL COMMENT '发热', 
  selectField106 VARCHAR(255) NULL COMMENT '证件类型', 
  comInputField107 VARCHAR(255) NULL COMMENT '证件号', 
  comInputField108 VARCHAR(255) NULL COMMENT '联系方式', 
  comInputField109 VARCHAR(255) NULL COMMENT '人员状态', 
  textareaField110 VARCHAR(255) NULL COMMENT '人员状态备注', 
  addressField111 LONGTEXT NULL COMMENT '区县', 
  comInputField153 VARCHAR(255) NULL COMMENT '街道', 
  comInputField114 VARCHAR(255) NULL COMMENT '社区', 
  comInputField117 VARCHAR(255) NULL COMMENT '具体地址', 
  selectField119 VARCHAR(255) NULL COMMENT '管控状态', 
  selectField120 VARCHAR(255) NULL COMMENT '管控隔离类型', 
  selectField121 VARCHAR(255) NULL COMMENT '人员类型（一级）', 
  selectField122 VARCHAR(255) NULL COMMENT '人员类型（二级）', 
  comInputField123 VARCHAR(255) NULL COMMENT '密接相关人', 
  dateField125 datetime(0) NULL COMMENT '返回时间', 
  selectField126 VARCHAR(255) NULL COMMENT '交通方式', 
  textareaField127 VARCHAR(255) NULL COMMENT '返回后活动路径', 
  comInputField128 VARCHAR(255) NULL COMMENT '返回经过地', 
  comInputField129 VARCHAR(255) NULL COMMENT '同行人员', 
  comInputField130 VARCHAR(255) NULL COMMENT '接触人员', 
  dateField131 datetime(0) NULL COMMENT '填写时间', 
  comInputField132 VARCHAR(255) NULL COMMENT '机构名称', 
  comInputField133 VARCHAR(255) NULL COMMENT '机构编号', 
  selectField134 VARCHAR(255) NULL COMMENT '社区/农村', 
  dateField135 datetime(0) NULL COMMENT '离开日期', 
  addressField138 LONGTEXT NULL COMMENT '返回前前出发地', 
  comInputField139 VARCHAR(255) NULL COMMENT '核酸检测', 
  comInputField140 VARCHAR(255) NULL COMMENT '第一次检测结果', 
  comInputField141 VARCHAR(255) NULL COMMENT '第二次检测结果', 
  selectField142 VARCHAR(255) NULL COMMENT '是否才去信息化管控', 
  dateField143 datetime(0) NULL COMMENT '本次管控日期', 
  f_id VARCHAR(50) NOT NULL COMMENT '主键', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_flow_id VARCHAR(50) NULL COMMENT '流程id', 
  f_inte_assistant INT NULL COMMENT '集成助手数据标识', 
  f_flow_task_id VARCHAR(50) NULL COMMENT '流程任务主键', 
  f_flow_state INT NULL COMMENT '流程任务状态',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='主表';

CREATE TABLE mt294027801932110853 (
  comInputField101 VARCHAR(255) NULL COMMENT '姓名', 
  comInputField102 VARCHAR(255) NULL COMMENT '工号', 
  currOrganizeField103 VARCHAR(255) NULL COMMENT '部门', 
  numInputField104 DECIMAL(10) NULL COMMENT '基本工资', 
  numInputField105 DECIMAL(10) NULL COMMENT '岗位工资', 
  numInputField106 DECIMAL(10) NULL COMMENT '补贴金额', 
  numInputField107 DECIMAL(10) NULL COMMENT '绩效/每月', 
  numInputField108 DECIMAL(10) NULL COMMENT '迟到早退扣款', 
  numInputField109 DECIMAL(10) NULL COMMENT '病假扣款', 
  numInputField110 DECIMAL(10) NULL COMMENT '事假扣款', 
  numInputField111 DECIMAL(10) NULL COMMENT '旷工扣款', 
  numInputField112 DECIMAL(10) NULL COMMENT '应发工资', 
  numInputField113 DECIMAL(10) NULL COMMENT '个人养老保险', 
  numInputField114 DECIMAL(10) NULL COMMENT '个人医疗保险', 
  numInputField115 DECIMAL(10) NULL COMMENT '个人事业险', 
  numInputField116 DECIMAL(10) NULL COMMENT '个人大病险', 
  numInputField117 DECIMAL(10) NULL COMMENT '个人公积金', 
  numInputField118 DECIMAL(10) NULL COMMENT '累计收入', 
  numInputField119 DECIMAL(10) NULL COMMENT '累计扣减个税', 
  numInputField120 DECIMAL(10) NULL COMMENT '累计应纳税所得额', 
  numInputField121 DECIMAL(10) NULL COMMENT '本期个税', 
  textareaField122 VARCHAR(255) NULL COMMENT '备注', 
  f_id VARCHAR(50) NOT NULL COMMENT '主键', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_flow_id VARCHAR(50) NULL COMMENT '流程id', 
  f_inte_assistant INT NULL COMMENT '集成助手数据标识', 
  f_flow_task_id VARCHAR(50) NULL COMMENT '流程任务主键', 
  f_flow_state INT NULL COMMENT '流程任务状态',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='主表';

CREATE TABLE mt294031961024928773 (
  selectField101 VARCHAR(255) NULL COMMENT '评估周期', 
  userSelectField102 VARCHAR(255) NULL COMMENT '评估人', 
  comInputField118 VARCHAR(255) NULL COMMENT '工号', 
  depSelectField105 VARCHAR(255) NULL COMMENT '部门', 
  f_id VARCHAR(50) NOT NULL COMMENT '主键', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_flow_id VARCHAR(50) NULL COMMENT '流程id', 
  f_flow_task_id VARCHAR(50) NULL COMMENT '流程任务主键', 
  f_inte_assistant INT NULL COMMENT '集成助手数据标识', 
  f_flow_state INT NULL COMMENT '流程任务状态',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='主表';

CREATE TABLE mt294037561750363141 (
  comInputField101 VARCHAR(255) NULL COMMENT '设备名称', 
  comInputField102 VARCHAR(255) NULL COMMENT '设备编号', 
  comInputField103 VARCHAR(255) NULL COMMENT '所在位置', 
  userSelectField104 VARCHAR(255) NULL COMMENT '责任人', 
  comInputField105 VARCHAR(255) NULL COMMENT '联系方式', 
  createUserField126 VARCHAR(255) NULL COMMENT '提交人', 
  createTimeField123 datetime(0) NULL COMMENT '创建时间', 
  modifyTimeField127 datetime(0) NULL COMMENT '修改时间', 
  uploadImgField106 LONGTEXT NULL COMMENT '设备图片', 
  f_id VARCHAR(50) NOT NULL COMMENT '主键', 
  f_version INT NULL COMMENT '乐观锁', 
  f_flowtaskid VARCHAR(50) NULL COMMENT '流程任务主键', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_flow_id VARCHAR(50) NULL COMMENT '流程id', 
  f_flow_task_id VARCHAR(50) NULL COMMENT '流程任务主键', 
  f_inte_assistant INT NULL COMMENT '集成助手数据标识', 
  f_flow_state INT NULL COMMENT '流程任务状态',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='主表';

CREATE TABLE mt294090217118276613 (
  selectField102 VARCHAR(255) NULL COMMENT '上报部门', 
  selectField103 VARCHAR(255) NULL COMMENT '药剂科分部门', 
  dateField104 datetime(0) NULL COMMENT '上报时间', 
  dateField105 datetime(0) NULL COMMENT '差错时间', 
  comInputField106 VARCHAR(255) NULL COMMENT '病历/门诊号', 
  comInputField107 VARCHAR(255) NULL COMMENT '患者姓名', 
  selectField108 VARCHAR(255) NULL COMMENT '性别', 
  comInputField109 VARCHAR(255) NULL COMMENT '年龄', 
  comInputField110 VARCHAR(255) NULL COMMENT '诊断', 
  comInputField111 VARCHAR(255) NULL COMMENT '发现人员', 
  comInputField112 VARCHAR(255) NULL COMMENT '差错人员', 
  dateField129 datetime(0) NULL COMMENT '发生日期', 
  comInputField113 VARCHAR(255) NULL COMMENT '药品名称', 
  userSelectField125 VARCHAR(255) NULL COMMENT '当前处理人', 
  selectField124 VARCHAR(255) NULL COMMENT '流程状态', 
  textareaField114 VARCHAR(255) NULL COMMENT '差错详情', 
  textareaField115 VARCHAR(255) NULL COMMENT '建议改进措施', 
  textareaField126 VARCHAR(255) NULL COMMENT '处理结果', 
  comInputField130 VARCHAR(255) NULL COMMENT '来文号', 
  dateField131 datetime(0) NULL COMMENT '来文日期', 
  selectField127 VARCHAR(255) NULL COMMENT '环节', 
  selectField128 VARCHAR(255) NULL COMMENT '原因', 
  selectField121 VARCHAR(255) NULL COMMENT '事件等级', 
  selectField122 VARCHAR(255) NULL COMMENT '事件级别', 
  uploadFzField123 LONGTEXT NULL COMMENT '附件', 
  f_id VARCHAR(50) NOT NULL COMMENT '主键', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_flowid VARCHAR(50) NULL COMMENT '流程id', 
  f_flow_task_id VARCHAR(50) NULL COMMENT '流程任务主键', 
  f_flow_id VARCHAR(50) NULL COMMENT '流程id', 
  f_inte_assistant INT NULL COMMENT '集成助手数据标识', 
  f_flow_state INT NULL COMMENT '流程任务状态',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='主表';

CREATE TABLE mt294099237023526085 (
  userSelectField101 VARCHAR(255) NULL COMMENT '用户选择', 
  f_id VARCHAR(50) NOT NULL COMMENT '主键', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='主表';

CREATE TABLE mt294099893327272965 (
  userSelectField102 VARCHAR(255) NULL COMMENT '出差申请人', 
  currOrganizeField103 VARCHAR(255) NULL COMMENT '所属部门', 
  dateField104 datetime(0) NULL COMMENT '申请日期', 
  dateField105 datetime(0) NULL COMMENT '出差日期', 
  dateField106 datetime(0) NULL COMMENT '归来日期', 
  createUserField112 VARCHAR(255) NULL COMMENT '申请人', 
  createTimeField113 datetime(0) NULL COMMENT '申请时间', 
  f_id VARCHAR(50) NOT NULL COMMENT '主键', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_flowid VARCHAR(50) NULL COMMENT '流程id', 
  f_flow_task_id VARCHAR(50) NULL COMMENT '流程任务主键', 
  f_flow_id VARCHAR(50) NULL COMMENT '流程id', 
  f_inte_assistant INT NULL COMMENT '集成助手数据标识', 
  f_flow_state INT NULL COMMENT '流程任务状态',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='主表';

CREATE TABLE mt294104577349819397 (
  depSelectField102 VARCHAR(255) NULL COMMENT '部门', 
  dateField103 datetime(0) NULL COMMENT '当前时间', 
  dateField104 datetime(0) NULL COMMENT '预算年份', 
  dateField105 datetime(0) NULL COMMENT '预算月份', 
  numInputField107 DECIMAL(10) NULL COMMENT '预算金额', 
  comInputField108 VARCHAR(255) NULL COMMENT '金额大写', 
  textareaField109 VARCHAR(255) NULL COMMENT '备注', 
  createUserField110 VARCHAR(255) NULL COMMENT '申请人', 
  createTimeField111 datetime(0) NULL COMMENT '申请时间', 
  f_id VARCHAR(50) NOT NULL COMMENT '主键', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='主表';

CREATE TABLE mt294376098702073541 (
  billRuleField101 VARCHAR(255) NULL COMMENT '内部订单号', 
  comInputField102 VARCHAR(255) NULL COMMENT '客户名称', 
  comInputField103 VARCHAR(255) NULL COMMENT '联系电话', 
  textareaField104 VARCHAR(255) NULL COMMENT '详细地址', 
  f_id VARCHAR(50) NOT NULL COMMENT '主键', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_flow_id VARCHAR(50) NULL COMMENT '流程id', 
  f_flow_task_id VARCHAR(50) NULL COMMENT '流程任务主键', 
  f_inte_assistant INT NULL COMMENT '集成助手数据标识', 
  f_flow_state INT NULL COMMENT '流程任务状态',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='主表';

CREATE TABLE mt294382866144468677 (
  billRuleField102 VARCHAR(255) NULL COMMENT '订单号', 
  comInputField104 VARCHAR(255) NULL COMMENT '供应商', 
  selectField105 VARCHAR(255) NULL COMMENT '仓库', 
  depSelectField106 VARCHAR(255) NULL COMMENT '采购部门', 
  comInputField108 VARCHAR(255) NULL COMMENT '部门代号', 
  userSelectField109 VARCHAR(255) NULL COMMENT '业务负责人', 
  uploadFzField119 LONGTEXT NULL COMMENT '发票上传', 
  f_id VARCHAR(50) NOT NULL COMMENT '主键', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_flowid VARCHAR(50) NULL COMMENT '流程id', 
  f_flow_id VARCHAR(50) NULL COMMENT '流程id', 
  f_inte_assistant INT NULL COMMENT '集成助手数据标识', 
  f_flow_task_id VARCHAR(50) NULL COMMENT '流程任务主键', 
  f_flow_state INT NULL COMMENT '流程任务状态',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='主表';

CREATE TABLE mt382811547782648325 (
  comInputField101 VARCHAR(255) NULL COMMENT '单行输入', 
  textareaField102 VARCHAR(255) NULL COMMENT '多行输入', 
  numInputField103 DECIMAL(65) NULL COMMENT '数字输入', 
  f_flowid VARCHAR(255) NULL COMMENT '流程引擎id', 
  f_version INT NULL COMMENT '乐观锁', 
  f_flowtaskid VARCHAR(255) NULL COMMENT '流程任务主键', 
  f_id VARCHAR(50) NOT NULL COMMENT '主键', 
  f_flow_id VARCHAR(50) NULL COMMENT '流程id', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_inte_assistant INT NULL COMMENT '集成助手数据标识', 
  f_flow_task_id VARCHAR(50) NULL COMMENT '流程任务主键', 
  f_flow_state INT NULL COMMENT '流程任务状态',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='0111流程表单-主表';

CREATE TABLE mt385453315686752389 (
  depSelectField102 VARCHAR(255) NULL COMMENT '部门', 
  dateField103 datetime(0) NULL COMMENT '当前时间', 
  dateField104 datetime(0) NULL COMMENT '预算年份', 
  dateField105 datetime(0) NULL COMMENT '预算月份', 
  numInputField107 DECIMAL(65) NULL COMMENT '预算金额', 
  comInputField108 VARCHAR(255) NULL COMMENT '金额大写', 
  textareaField109 VARCHAR(255) NULL COMMENT '备注', 
  createUserField110 VARCHAR(255) NULL COMMENT '申请人', 
  createTimeField111 datetime(0) NULL COMMENT '申请时间', 
  f_flowid VARCHAR(50) NULL COMMENT '流程id', 
  f_version BIGINT NULL COMMENT '乐观锁', 
  f_flowtaskid VARCHAR(50) NULL COMMENT '流程任务主键', 
  f_id VARCHAR(50) NOT NULL COMMENT '主键', 
  f_flow_id VARCHAR(50) NULL COMMENT '流程id', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_flow_task_id VARCHAR(50) NULL COMMENT '流程任务Id', 
  f_inte_assistant INT NULL COMMENT '集成助手数据标识', 
  f_flow_state INT NULL COMMENT '流程任务状态',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='预算管理-主表';

CREATE TABLE mt395179351563312389 (
  pid VARCHAR(255) NULL COMMENT '上级', 
  nametest VARCHAR(255) NULL COMMENT '名称', 
  encode VARCHAR(255) NULL COMMENT '编号', 
  f_flowid VARCHAR(50) NULL COMMENT '流程id', 
  f_version INT NULL COMMENT '乐观锁', 
  f_flowtaskid VARCHAR(50) NULL COMMENT '流程任务主键', 
  f_id VARCHAR(50) NOT NULL COMMENT '主键', 
  f_flow_id VARCHAR(50) NULL COMMENT '流程id', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_flow_task_id VARCHAR(50) NULL COMMENT '流程任务主键', 
  f_inte_assistant INT NULL COMMENT '集成助手数据标识', 
  f_flow_state INT NULL COMMENT '流程任务状态',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='列表树形表格-主表';

CREATE TABLE mt395899725691230469 (
  comInputField102 VARCHAR(255) NULL COMMENT '设计表单名称显示', 
  comInputField103 VARCHAR(255) NULL COMMENT '控件类型中文名', 
  comInputField106 VARCHAR(255) NULL COMMENT 'css示例添加', 
  selectField121 VARCHAR(255) NULL COMMENT '添加多个快捷入口', 
  uploadFzField107 LONGTEXT NULL COMMENT '支持自定义路径和分用户存储', 
  uploadFzField108 LONGTEXT NULL COMMENT '支持文件类型多选', 
  comInputField118 VARCHAR(255) NULL COMMENT '打印模板多选', 
  comInputField117 VARCHAR(255) NULL COMMENT '数据条件过滤', 
  comInputField119 VARCHAR(255) NULL COMMENT '批量打印/下载', 
  comInputField120 VARCHAR(255) NULL COMMENT '自定义按钮调整', 
  comInputField122 VARCHAR(255) NULL COMMENT '保存并新增', 
  comInputField123 VARCHAR(255) NULL COMMENT '支持控件多选查询', 
  treeSelectField126 VARCHAR(255) NULL COMMENT '列表树形表格', 
  f_flowid VARCHAR(50) NULL COMMENT '流程id', 
  f_version INT NULL COMMENT '乐观锁', 
  f_flowtaskid VARCHAR(50) NULL COMMENT '流程任务主键', 
  f_id VARCHAR(50) NOT NULL COMMENT '主键', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='3.4.6新增功能汇总示例-主表';

CREATE TABLE mt395964134161651973 (
  relationFormField101 VARCHAR(255) NULL COMMENT '产品名称', 
  popupSelectField104 VARCHAR(255) NULL COMMENT '人员名称', 
  f_flowid VARCHAR(50) NULL COMMENT '流程id', 
  f_version INT NULL COMMENT '乐观锁', 
  f_flowtaskid VARCHAR(50) NULL COMMENT '流程任务主键', 
  f_id VARCHAR(50) NOT NULL COMMENT '主键', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='列表数据链接查看详情页-主表';

CREATE TABLE mt400655094485373381 (
  comInputField101 VARCHAR(255) NULL COMMENT '单行输入', 
  f_flowid VARCHAR(50) NULL COMMENT '流程id', 
  f_version INT NULL COMMENT '乐观锁', 
  f_flowtaskid VARCHAR(50) NULL COMMENT '流程任务主键', 
  f_id VARCHAR(50) NOT NULL COMMENT '主键', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='cccccc-主表';

CREATE TABLE mt420589912199274117 (
  selectField101 VARCHAR(255) NULL COMMENT '省', 
  selectField102 VARCHAR(255) NULL COMMENT '市', 
  selectField103 VARCHAR(255) NULL COMMENT '区', 
  f_flowid VARCHAR(50) NULL COMMENT '流程id', 
  f_version INT NULL COMMENT '乐观锁', 
  f_flowtaskid VARCHAR(50) NULL COMMENT '流程任务主键', 
  f_id VARCHAR(50) NOT NULL COMMENT '主键', 
  f_flow_id VARCHAR(50) NULL COMMENT '流程id', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_flow_task_id VARCHAR(50) NULL COMMENT '流程任务主键', 
  f_inte_assistant INT NULL COMMENT '集成助手数据标识', 
  f_flow_state INT NULL COMMENT '流程任务状态',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='行政区划联动-主表';

CREATE TABLE mt456990191458975685 (
  F_Id VARCHAR(50) NOT NULL COMMENT '主键', 
  inputField101 VARCHAR(500) NULL COMMENT '单行输入', 
  textareaField102 VARCHAR(500) NULL COMMENT '多行输入', 
  inputNumberField103 VARCHAR(500) NULL COMMENT '数字输入', 
  switchField104 VARCHAR(500) NULL COMMENT '开关', 
  radioField105 VARCHAR(500) NULL COMMENT '单选框组', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (F_Id, f_tenant_id)
) COMMENT='Test08041';

CREATE TABLE mt469496947087047173 (
  inputField101 VARCHAR(255) NULL COMMENT '客户名称', 
  inputNumberField102 DECIMAL(38, 15) NULL COMMENT '金额', 
  datePickerField111 datetime(0) NULL COMMENT '日期', 
  selectField106 VARCHAR(255) NULL COMMENT '方式字典', 
  textareaField107 VARCHAR(255) NULL COMMENT '备注', 
  f_flow_id VARCHAR(50) NULL COMMENT '流程id', 
  f_version INT NULL COMMENT '乐观锁', 
  f_flow_task_id VARCHAR(50) NULL COMMENT '流程任务主键', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_id VARCHAR(50) NOT NULL COMMENT '主键', 
  f_inte_assistant INT NULL COMMENT '集成助手数据标识', 
  f_flow_state INT NULL COMMENT '流程任务状态',
   PRIMARY KEY (f_tenant_id, f_id)
) COMMENT='复杂表头示例-主表';

CREATE TABLE mt469499339534825989 (
  inputField112 VARCHAR(255) NULL COMMENT '姓名', 
  organizeSelectField105 VARCHAR(255) NULL COMMENT '组织选择', 
  depSelectField107 VARCHAR(255) NULL COMMENT '部门选择', 
  posSelectField108 VARCHAR(255) NULL COMMENT '岗位选择', 
  groupSelectField111 VARCHAR(255) NULL COMMENT '分组选择', 
  userSelectField109 VARCHAR(255) NULL COMMENT '用户选择', 
  usersSelectField110 VARCHAR(255) NULL COMMENT '用户组件', 
  f_flow_id VARCHAR(50) NULL COMMENT '流程id', 
  f_version INT NULL COMMENT '乐观锁', 
  f_flow_task_id VARCHAR(50) NULL COMMENT '流程任务主键', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_id VARCHAR(50) NOT NULL COMMENT '主键', 
  f_inte_assistant INT NULL COMMENT '集成助手数据标识', 
  f_flow_state INT NULL COMMENT '流程任务状态',
   PRIMARY KEY (f_tenant_id, f_id)
) COMMENT='高级控件和默认查询-主表';

CREATE TABLE mt469502670336489989 (
  inputField104 VARCHAR(255) NULL COMMENT '姓名', 
  radioField106 VARCHAR(255) NULL COMMENT '性别', 
  radioField101 VARCHAR(255) NULL COMMENT '单选框组', 
  checkboxField102 VARCHAR(255) NULL COMMENT '多选框组', 
  selectField103 VARCHAR(255) NULL COMMENT '下拉选择', 
  cascaderField107 VARCHAR(255) NULL COMMENT '级联选择', 
  treeSelectField108 VARCHAR(255) NULL COMMENT '树形', 
  popupTableSelectField109 VARCHAR(255) NULL COMMENT '下拉表格真分页', 
  autoCompleteField111 VARCHAR(255) NULL COMMENT '下拉补全', 
  popupSelectField110 VARCHAR(255) NULL COMMENT '弹窗选择', 
  f_flow_id VARCHAR(50) NULL COMMENT '流程id', 
  f_version INT NULL COMMENT '乐观锁', 
  f_flow_task_id VARCHAR(50) NULL COMMENT '流程任务主键', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_id VARCHAR(50) NOT NULL COMMENT '主键', 
  f_inte_assistant INT NULL COMMENT '集成助手数据标识', 
  f_flow_state INT NULL COMMENT '流程任务状态',
   PRIMARY KEY (f_tenant_id, f_id)
) COMMENT='数据接口字段示例-主表';

CREATE TABLE mt470888132380721605 (
  uploadImgField142 LONGTEXT NULL COMMENT '图片上传', 
  uploadImgField143 LONGTEXT NULL COMMENT '图片上传', 
  uploadImgField144 LONGTEXT NULL COMMENT '图片上传', 
  uploadImgField145 LONGTEXT NULL COMMENT '图片上传', 
  uploadImgField147 LONGTEXT NULL COMMENT '图片上传', 
  uploadImgField146 LONGTEXT NULL COMMENT '图片上传', 
  uploadImgField148 LONGTEXT NULL COMMENT '图片上传', 
  uploadImgField178 LONGTEXT NULL COMMENT '图片上传', 
  uploadImgField181 LONGTEXT NULL COMMENT '图片上传', 
  uploadImgField149 LONGTEXT NULL COMMENT '图片上传', 
  uploadImgField150 LONGTEXT NULL COMMENT '图片上传', 
  uploadImgField151 LONGTEXT NULL COMMENT '图片上传', 
  uploadImgField152 LONGTEXT NULL COMMENT '图片上传', 
  uploadImgField153 LONGTEXT NULL COMMENT '图片上传', 
  uploadImgField154 LONGTEXT NULL COMMENT '图片上传', 
  uploadImgField155 LONGTEXT NULL COMMENT '图片上传', 
  uploadImgField156 LONGTEXT NULL COMMENT '图片上传', 
  uploadImgField158 LONGTEXT NULL COMMENT '图片上传', 
  uploadImgField161 LONGTEXT NULL COMMENT '图片上传', 
  uploadImgField162 LONGTEXT NULL COMMENT '图片上传', 
  uploadImgField164 LONGTEXT NULL COMMENT '图片上传', 
  uploadImgField165 LONGTEXT NULL COMMENT '图片上传', 
  uploadImgField166 LONGTEXT NULL COMMENT '图片上传', 
  uploadImgField167 LONGTEXT NULL COMMENT '图片上传', 
  uploadImgField168 LONGTEXT NULL COMMENT '图片上传', 
  uploadImgField169 LONGTEXT NULL COMMENT '图片上传', 
  uploadImgField170 LONGTEXT NULL COMMENT '图片上传', 
  uploadImgField171 LONGTEXT NULL COMMENT '图片上传', 
  uploadImgField172 LONGTEXT NULL COMMENT '图片上传', 
  uploadImgField173 LONGTEXT NULL COMMENT '图片上传', 
  f_flow_id VARCHAR(50) NULL COMMENT '流程id', 
  f_version INT NULL COMMENT '乐观锁', 
  f_flow_task_id VARCHAR(50) NULL COMMENT '流程任务主键', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_id VARCHAR(50) NOT NULL COMMENT '主键', 
  uploadImgField157 LONGTEXT NULL COMMENT '图片上传', 
  uploadImgField11 VARCHAR(50) NULL COMMENT '文件上传', 
  uploadImgField12 LONGTEXT NULL COMMENT '文件上传1',
   PRIMARY KEY (f_tenant_id, f_id)
) COMMENT='3.5.0更新功能-主表';

CREATE TABLE mt470913062111543749 (
  inputField101 VARCHAR(255) NULL COMMENT '单行输入1', 
  inputField102 VARCHAR(255) NULL COMMENT '单行输入2', 
  inputField103 VARCHAR(255) NULL COMMENT '单行输入3', 
  inputField104 VARCHAR(255) NULL COMMENT '单行输入4', 
  f_flow_id VARCHAR(50) NULL COMMENT '流程id', 
  f_version INT NULL COMMENT '乐观锁', 
  f_flow_task_id VARCHAR(50) NULL COMMENT '流程任务主键', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_id VARCHAR(50) NOT NULL COMMENT '主键', 
  f_inte_assistant INT NULL COMMENT '集成助手数据标识', 
  f_flow_state INT NULL COMMENT '流程任务状态',
   PRIMARY KEY (f_tenant_id, f_id)
) COMMENT='集成助手暂存数据表-主表';

CREATE TABLE mt470929966582727173 (
  inputField101 VARCHAR(255) NULL COMMENT '内部订单号', 
  inputField102 VARCHAR(255) NULL COMMENT '客户名称', 
  inputField103 VARCHAR(255) NULL COMMENT '联系电话', 
  inputField104 VARCHAR(255) NULL COMMENT '详细地址', 
  inputField105 VARCHAR(255) NULL COMMENT '商品名', 
  inputField106 VARCHAR(255) NULL COMMENT '编号', 
  inputField107 VARCHAR(255) NULL COMMENT '销售价', 
  inputField108 VARCHAR(255) NULL COMMENT '当前库存', 
  inputField109 VARCHAR(255) NULL COMMENT '数量', 
  inputField110 VARCHAR(255) NULL COMMENT '单品总价', 
  f_flow_id VARCHAR(50) NULL COMMENT '流程id', 
  f_version INT NULL COMMENT '乐观锁', 
  f_flow_task_id VARCHAR(50) NULL COMMENT '流程任务主键', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_id VARCHAR(50) NOT NULL COMMENT '主键', 
  f_inte_assistant INT NULL COMMENT '集成助手数据标识', 
  f_flow_state INT NULL COMMENT '流程任务状态',
   PRIMARY KEY (f_tenant_id, f_id)
) COMMENT='客户管理记录表-主表';

CREATE TABLE mt517668914876910661 (
  createTimeField101 datetime(0) NULL COMMENT '创建时间', 
  datePickerField102 datetime(0) NULL COMMENT '年', 
  datePickerField104 datetime(0) NULL COMMENT '年月', 
  datePickerField105 datetime(0) NULL COMMENT '年月', 
  timePickerField103 VARCHAR(255) NULL COMMENT '时间选择', 
  selectField106 VARCHAR(255) NULL COMMENT '下拉选择', 
  cascaderField107 VARCHAR(255) NULL COMMENT '级联选择', 
  f_flow_id VARCHAR(50) NULL COMMENT '流程id', 
  f_version INT NULL COMMENT '乐观锁', 
  f_flow_task_id VARCHAR(50) NULL COMMENT '流程任务主键', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_id VARCHAR(50) NOT NULL COMMENT '主键',
   PRIMARY KEY (f_tenant_id, f_id)
) COMMENT='打印回显示例-主表';

CREATE TABLE mt585077626008240453 (
  billRuleField106 VARCHAR(255) NULL COMMENT '合同编号', 
  inputField101 VARCHAR(255) NULL COMMENT '供应商', 
  datePickerField102 datetime(0) NULL COMMENT '签订日期', 
  selectField103 VARCHAR(255) NULL COMMENT '付款方式', 
  userSelectField104 VARCHAR(255) NULL COMMENT '经手人', 
  userSelectField105 VARCHAR(255) NULL COMMENT '审核人', 
  calculateField116 DECIMAL(38, 2) NULL COMMENT '总数量', 
  calculateField117 DECIMAL(38, 2) NULL COMMENT '合同金额', 
  f_id VARCHAR(50) NOT NULL COMMENT '主键', 
  f_tenant_id VARCHAR(50) NOT NULL COMMENT '租户id', 
  f_flow_id VARCHAR(50) NULL COMMENT '流程id', 
  f_version INT NULL COMMENT '乐观锁', 
  f_flow_task_id VARCHAR(50) NULL COMMENT '流程任务主键', 
  f_inte_assistant INT NULL COMMENT '集成助手数据标识', 
  f_flow_state INT NULL COMMENT '流程任务状态',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='采购合同-主表';

CREATE TABLE mt585113061585584645 (
  inputField106 VARCHAR(255) NULL COMMENT '楼层号', 
  inputField107 VARCHAR(255) NULL COMMENT '业主姓名', 
  inputField111 VARCHAR(255) NULL COMMENT '联系方式', 
  calculateField119 DECIMAL(38, 2) NULL COMMENT '水电费用', 
  f_id VARCHAR(50) NOT NULL COMMENT '主键', 
  f_tenant_id VARCHAR(50) NOT NULL COMMENT '租户id', 
  f_flow_id VARCHAR(50) NULL COMMENT '流程id', 
  f_version INT NULL COMMENT '乐观锁', 
  f_flow_task_id VARCHAR(50) NULL COMMENT '流程任务主键', 
  f_inte_assistant INT NULL COMMENT '集成助手数据标识', 
  f_flow_state INT NULL COMMENT '流程任务状态',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='水电费用-主表';

CREATE TABLE mt585115948944458245 (
  inputField101 VARCHAR(255) NULL COMMENT '需方联系员', 
  inputField102 VARCHAR(255) NULL COMMENT '需方联系电话', 
  inputField106 VARCHAR(255) NULL COMMENT '需方邮编', 
  areaSelectField105 VARCHAR(255) NULL COMMENT '需方地址', 
  inputField107 VARCHAR(255) NULL COMMENT '供方联系人', 
  inputField104 VARCHAR(255) NULL COMMENT '供方联系电话', 
  areaSelectField108 VARCHAR(255) NULL COMMENT '供方邮编', 
  inputField119 VARCHAR(255) NULL COMMENT '供方地址', 
  f_id VARCHAR(50) NOT NULL COMMENT '主键', 
  f_tenant_id VARCHAR(50) NOT NULL COMMENT '租户id', 
  f_flow_id VARCHAR(50) NULL COMMENT '流程id', 
  f_version INT NULL COMMENT '乐观锁', 
  f_flow_task_id VARCHAR(50) NULL COMMENT '流程任务主键', 
  f_inte_assistant INT NULL COMMENT '集成助手数据标识', 
  f_flow_state INT NULL COMMENT '流程任务状态',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='报价信息-主表';

CREATE TABLE mt585115958712992261 (
  datePickerField126 datetime(0) NULL COMMENT '填表日期', 
  inputField101 VARCHAR(255) NULL COMMENT '姓名', 
  radioField102 VARCHAR(255) NULL COMMENT '性别', 
  datePickerField125 datetime(0) NULL COMMENT '出生年月', 
  inputField113 VARCHAR(255) NULL COMMENT '年龄', 
  selectField124 VARCHAR(255) NULL COMMENT '民族', 
  selectField104 VARCHAR(255) NULL COMMENT '学历', 
  inputField106 VARCHAR(255) NULL COMMENT '联系电话', 
  areaSelectField107 VARCHAR(255) NULL COMMENT '家庭住址', 
  radioField110 VARCHAR(255) NULL COMMENT '能否加班', 
  radioField111 VARCHAR(255) NULL COMMENT '能否出差', 
  radioField112 VARCHAR(255) NULL COMMENT '能否接受调动', 
  f_id VARCHAR(50) NOT NULL COMMENT '主键', 
  f_tenant_id VARCHAR(50) NOT NULL COMMENT '租户id', 
  f_flow_id VARCHAR(50) NULL COMMENT '流程id', 
  f_version INT NULL COMMENT '乐观锁', 
  f_flow_task_id VARCHAR(50) NULL COMMENT '流程任务主键', 
  f_inte_assistant INT NULL COMMENT '集成助手数据标识', 
  f_flow_state INT NULL COMMENT '流程任务状态',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='入职申请-主表';

CREATE TABLE mt585385026032501317 (
  billRuleField101 VARCHAR(255) NULL COMMENT '订单号', 
  inputField102 VARCHAR(255) NULL COMMENT '收件邮编', 
  inputField103 VARCHAR(255) NULL COMMENT '寄达局', 
  inputField104 VARCHAR(255) NULL COMMENT '收件人姓名', 
  inputField105 VARCHAR(255) NULL COMMENT '收件人电话', 
  inputField106 VARCHAR(255) NULL COMMENT '单位名称', 
  inputField130 VARCHAR(255) NULL COMMENT '详细地址', 
  inputField110 VARCHAR(255) NULL COMMENT '寄件人姓名', 
  inputField111 VARCHAR(255) NULL COMMENT '寄件人电话', 
  inputField112 VARCHAR(255) NULL COMMENT '单位名称', 
  inputField113 VARCHAR(255) NULL COMMENT '详细地址', 
  inputField114 VARCHAR(255) NULL COMMENT '大客户代码', 
  inputField131 VARCHAR(255) NULL COMMENT '邮政编码', 
  selectField132 VARCHAR(255) NULL COMMENT '品名', 
  inputNumberField118 DECIMAL(38) NULL COMMENT '数量', 
  inputNumberField126 DECIMAL(38, 15) NULL COMMENT '重量', 
  inputNumberField127 DECIMAL(38, 15) NULL COMMENT '金额', 
  inputNumberField119 DECIMAL(38, 15) NULL COMMENT '收款金额', 
  signField120 LONGTEXT NULL COMMENT '寄件人签名', 
  datePickerField122 datetime(0) NULL COMMENT '收寄日期', 
  inputField123 VARCHAR(255) NULL COMMENT '收寄局名', 
  signField124 LONGTEXT NULL COMMENT '收寄人签名', 
  datePickerField128 datetime(0) NULL COMMENT '收件日期', 
  signField129 LONGTEXT NULL COMMENT '收件人签名', 
  f_id VARCHAR(50) NOT NULL COMMENT '主键', 
  f_tenant_id VARCHAR(50) NOT NULL COMMENT '租户id', 
  f_flow_id VARCHAR(50) NULL COMMENT '流程id', 
  f_version INT NULL COMMENT '乐观锁', 
  f_flow_task_id VARCHAR(50) NULL COMMENT '流程任务主键', 
  f_inte_assistant INT NULL COMMENT '集成助手数据标识', 
  f_flow_state INT NULL COMMENT '流程任务状态',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='套打示例-主表';

CREATE TABLE mt585398421410546245 (
  datePickerField102 datetime(0) NULL COMMENT '申请日期', 
  depSelectField101 VARCHAR(255) NULL COMMENT '申请部门', 
  userSelectField108 VARCHAR(255) NULL COMMENT '申请人', 
  textareaField109 VARCHAR(255) NULL COMMENT '申请事由', 
  inputField105 VARCHAR(255) NULL COMMENT '开户银行', 
  inputField106 VARCHAR(255) NULL COMMENT '账户', 
  inputNumberField107 DECIMAL(38, 15) NULL COMMENT '款项金额', 
  f_id VARCHAR(50) NOT NULL COMMENT '主键', 
  f_tenant_id VARCHAR(50) NOT NULL COMMENT '租户id', 
  f_flow_id VARCHAR(50) NULL COMMENT '流程id', 
  f_version INT NULL COMMENT '乐观锁', 
  f_flow_task_id VARCHAR(50) NULL COMMENT '流程任务主键', 
  f_inte_assistant INT NULL COMMENT '集成助手数据标识', 
  f_flow_state INT NULL COMMENT '流程任务状态',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='付款申请-主表';

CREATE TABLE mt585441085065528069 (
  datePickerField107 datetime(0) NULL COMMENT '申请日期', 
  depSelectField102 VARCHAR(255) NULL COMMENT '所属部门', 
  userSelectField101 VARCHAR(255) NULL COMMENT '申请人', 
  inputField104 VARCHAR(255) NULL COMMENT '请购物资', 
  inputField105 VARCHAR(255) NULL COMMENT '规格型号', 
  inputNumberField106 DECIMAL(38, 15) NULL COMMENT '请购数量', 
  f_id VARCHAR(50) NOT NULL COMMENT '主键', 
  f_tenant_id VARCHAR(50) NOT NULL COMMENT '租户id', 
  f_flow_id VARCHAR(50) NULL COMMENT '流程id', 
  f_version INT NULL COMMENT '乐观锁', 
  f_flow_task_id VARCHAR(50) NULL COMMENT '流程任务主键', 
  f_flow_state INT NULL COMMENT '流程任务状态',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='采购申请-主表';

CREATE TABLE mt585441095630979845 (
  datePickerField107 datetime(0) NULL COMMENT '申请日期', 
  depSelectField101 VARCHAR(255) NULL COMMENT '申请部门', 
  userSelectField102 VARCHAR(255) NULL COMMENT '申请人', 
  inputField103 VARCHAR(255) NULL COMMENT '申请物资', 
  inputField104 VARCHAR(255) NULL COMMENT '规格型号', 
  inputNumberField105 DECIMAL(38, 15) NULL COMMENT '数量', 
  textareaField106 VARCHAR(255) NULL COMMENT '用途', 
  f_id VARCHAR(50) NOT NULL COMMENT '主键', 
  f_tenant_id VARCHAR(50) NOT NULL COMMENT '租户id', 
  f_flow_id VARCHAR(50) NULL COMMENT '流程id', 
  f_version INT NULL COMMENT '乐观锁', 
  f_flow_task_id VARCHAR(50) NULL COMMENT '流程任务主键', 
  inputField107 VARCHAR(255) NULL COMMENT '库存', 
  f_inte_assistant INT NULL COMMENT '集成助手数据标识', 
  f_flow_state INT NULL COMMENT '流程任务状态',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='物资申请-主表';

CREATE TABLE mt585484941698007941 (
  inputField101 VARCHAR(255) NULL COMMENT '单行输入', 
  f_id VARCHAR(50) NOT NULL COMMENT '主键', 
  f_tenant_id VARCHAR(50) NOT NULL COMMENT '租户id', 
  f_flow_id VARCHAR(50) NULL COMMENT '流程id', 
  f_version INT NULL COMMENT '乐观锁', 
  f_flow_task_id VARCHAR(50) NULL COMMENT '流程任务主键',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='JS控制列表上按钮的颜色-主表';

CREATE TABLE mt585806222716830853 (
  depSelectField101 VARCHAR(255) NULL COMMENT '部门选择', 
  inputField102 VARCHAR(255) NULL COMMENT '单行输入', 
  f_id VARCHAR(50) NOT NULL COMMENT '主键', 
  f_tenant_id VARCHAR(50) NOT NULL COMMENT '租户id', 
  f_flow_id VARCHAR(50) NULL COMMENT '流程id', 
  f_version INT NULL COMMENT '乐观锁', 
  f_flow_task_id VARCHAR(50) NULL COMMENT '流程任务主键', 
  f_flow_state INT NULL COMMENT '流程任务状态',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='列表左侧树-主表';

CREATE TABLE mt585825608643118213 (
  selectField101 VARCHAR(255) NULL COMMENT '客户分类', 
  inputField102 VARCHAR(255) NULL COMMENT '客户名称', 
  textareaField103 VARCHAR(255) NULL COMMENT '备注', 
  inputNumberField104 DECIMAL(38, 15) NULL COMMENT '需求数量', 
  f_id VARCHAR(50) NOT NULL COMMENT '主键', 
  f_tenant_id VARCHAR(50) NOT NULL COMMENT '租户id', 
  f_flow_id VARCHAR(50) NULL COMMENT '流程id', 
  f_version INT NULL COMMENT '乐观锁', 
  f_flow_task_id VARCHAR(50) NULL COMMENT '流程任务主键', 
  f_flow_state INT NULL COMMENT '流程任务状态',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='列表标签面板-主表';

CREATE TABLE mt585831812765320325 (
  inputField102 VARCHAR(255) NULL COMMENT '单行输入', 
  selectField103 VARCHAR(255) NULL COMMENT '下拉选择', 
  f_id VARCHAR(50) NOT NULL COMMENT '主键', 
  f_tenant_id VARCHAR(50) NOT NULL COMMENT '租户id', 
  f_flow_id VARCHAR(50) NULL COMMENT '流程id', 
  f_version INT NULL COMMENT '乐观锁', 
  f_flow_task_id VARCHAR(50) NULL COMMENT '流程任务主键',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='js列表按钮显隐-主表';

CREATE TABLE mt623163332936859845 (
  inputFielde343ea VARCHAR(255) NULL COMMENT '工号', 
  depSelectField3e4be5 VARCHAR(255) NULL COMMENT '所在部门', 
  userSelectFieldde46f0 VARCHAR(255) NULL COMMENT '姓名', 
  datePickerField8796e7 datetime(0) NULL COMMENT '预计离职日期', 
  radioFieldc7dbea VARCHAR(255) NULL COMMENT '离职类型', 
  textareaField5bece7 VARCHAR(255) NULL COMMENT '离职原因', 
  f_id VARCHAR(50) NOT NULL COMMENT '主键', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_flow_id VARCHAR(50) NULL COMMENT '流程id', 
  f_version INT NULL COMMENT '乐观锁', 
  f_flow_task_id VARCHAR(50) NULL COMMENT '流程任务主键', 
  f_flow_state INT NULL COMMENT '流程任务状态',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='离职申请-主表';

CREATE TABLE mt623163941190631621 (
  inputFieldb9b2fb VARCHAR(255) NULL COMMENT '工号', 
  userSelectField168af6 VARCHAR(255) NULL COMMENT '姓名', 
  depSelectField5a4271 VARCHAR(255) NULL COMMENT '部门', 
  datePickerField21a50a datetime(0) NULL COMMENT '入职日期', 
  inputField08827c VARCHAR(255) NULL COMMENT '在职状态', 
  inputField7cdfad VARCHAR(255) NULL COMMENT '联系方式', 
  inputFielda4e0a4 VARCHAR(255) NULL COMMENT '身份证号', 
  textareaFielde9424d VARCHAR(255) NULL COMMENT '家庭住址', 
  f_id VARCHAR(50) NOT NULL COMMENT '主键', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_flow_id VARCHAR(50) NULL COMMENT '流程id', 
  f_version INT NULL COMMENT '乐观锁', 
  f_flow_task_id VARCHAR(50) NULL COMMENT '流程任务主键', 
  f_dateht datetime(0) NULL COMMENT '合同到期时间', 
  f_flow_state INT NULL COMMENT '流程任务状态',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='员工信息-主表';

CREATE TABLE mt623183981692584133 (
  inputField9ee228 VARCHAR(255) NULL COMMENT '工号', 
  depSelectFieldf77c52 VARCHAR(255) NULL COMMENT '部门', 
  userSelectField39fc3a VARCHAR(255) NULL COMMENT '姓名', 
  datePickerField21e750 datetime(0) NULL COMMENT '离职日期', 
  inputField73d616 VARCHAR(255) NULL COMMENT '离职类型', 
  textareaField406675 VARCHAR(255) NULL COMMENT '离职原因', 
  f_id VARCHAR(50) NOT NULL COMMENT '主键', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_flow_id VARCHAR(50) NULL COMMENT '流程id', 
  f_version INT NULL COMMENT '乐观锁', 
  f_flow_task_id VARCHAR(50) NULL COMMENT '流程任务主键', 
  f_flow_state INT NULL COMMENT '流程任务状态',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='离职员工表-主表';

CREATE TABLE mt623417550885093381 (
  userSelectFieldc1737e VARCHAR(255) NULL COMMENT '离职员工', 
  depSelectFieldca3bda VARCHAR(255) NULL COMMENT '所在部门', 
  datePickerField6e1b8e datetime(0) NULL COMMENT '离职日期', 
  inputField0120f5 VARCHAR(255) NULL COMMENT '离职原因', 
  textareaField5131eb VARCHAR(255) NULL COMMENT '工作事项', 
  textareaField240d59 VARCHAR(255) NULL COMMENT '未完成事项', 
  uploadFileField567e4d LONGTEXT NULL COMMENT '文件交接', 
  f_id VARCHAR(50) NOT NULL COMMENT '主键', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_flow_id VARCHAR(50) NULL COMMENT '流程id', 
  f_version INT NULL COMMENT '乐观锁', 
  f_flow_task_id VARCHAR(50) NULL COMMENT '流程任务主键', 
  f_flow_state INT NULL COMMENT '流程任务状态',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='离职交接表-主表';

CREATE TABLE mt623425084727492613 (
  inputField16dc57 VARCHAR(255) NULL COMMENT '工号', 
  userSelectFieldd17ae6 VARCHAR(255) NULL COMMENT '姓名', 
  depSelectFielde34b42 VARCHAR(255) NULL COMMENT '所在部门', 
  inputFieldcd3bc7 VARCHAR(255) NULL COMMENT '合同类型', 
  datePickerField2032c2 datetime(0) NULL COMMENT '合同到期日', 
  uploadFileFieldb4e26c LONGTEXT NULL COMMENT '合同附件', 
  f_id VARCHAR(50) NOT NULL COMMENT '主键', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_flow_id VARCHAR(50) NULL COMMENT '流程id', 
  f_version INT NULL COMMENT '乐观锁', 
  f_flow_task_id VARCHAR(50) NULL COMMENT '流程任务主键', 
  f_flow_state INT NULL COMMENT '流程任务状态',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='劳动合同续签-主表';

CREATE TABLE mt624164005967037317 (
  inputField44a3a9 VARCHAR(255) NULL COMMENT '工号', 
  userSelectField570fc8 VARCHAR(255) NULL COMMENT '姓名', 
  depSelectField0c00ce VARCHAR(255) NULL COMMENT '部门', 
  datePickerFieldf1981d datetime(0) NULL COMMENT '入职时间', 
  inputField5fe3ce VARCHAR(255) NULL COMMENT '在职状态', 
  inputField8f47fd VARCHAR(255) NULL COMMENT '联系方式', 
  inputField51c3c2 VARCHAR(255) NULL COMMENT '身份证', 
  textareaField700cef VARCHAR(255) NULL COMMENT '家庭住址', 
  datePickerFieldcced1f datetime(0) NULL COMMENT '合同到期时间', 
  f_id VARCHAR(50) NOT NULL COMMENT '主键', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_flow_id VARCHAR(50) NULL COMMENT '流程id', 
  f_version INT NULL COMMENT '乐观锁', 
  f_flow_task_id VARCHAR(50) NULL COMMENT '流程任务主键', 
  f_flow_state INT NULL COMMENT '流程任务状态',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='入职申请-主表';

CREATE TABLE mt624165616286172037 (
  inputField5facef VARCHAR(255) NULL COMMENT '工号', 
  userSelectFieldd6fa6c VARCHAR(255) NULL COMMENT '培训申请人', 
  depSelectField0312fd VARCHAR(255) NULL COMMENT '所在部门', 
  inputFielda924aa VARCHAR(255) NULL COMMENT '培训项目', 
  datePickerField2f5617 datetime(0) NULL COMMENT '申请时间', 
  selectField1ce6ab VARCHAR(255) NULL COMMENT '培训方式', 
  textareaField0ef029 VARCHAR(255) NULL COMMENT '培训目的', 
  f_id VARCHAR(50) NOT NULL COMMENT '主键', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_flow_id VARCHAR(50) NULL COMMENT '流程id', 
  f_version INT NULL COMMENT '乐观锁', 
  f_flow_task_id VARCHAR(50) NULL COMMENT '流程任务主键', 
  f_flow_state INT NULL COMMENT '流程任务状态',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='员工培训-主表';

CREATE TABLE mt797103698193940997 (
  inputField5a78a5 VARCHAR(255) NULL COMMENT '编号', 
  inputField4af36e VARCHAR(255) NULL COMMENT '姓名', 
  f_id VARCHAR(50) NOT NULL COMMENT '主键', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_flow_id VARCHAR(50) NULL COMMENT '流程id', 
  f_version INT DEFAULT 0 NULL COMMENT '乐观锁', 
  f_flow_task_id VARCHAR(50) NULL COMMENT '流程任务主键', 
  f_flow_state INT DEFAULT 0 NULL COMMENT '流程任务状态',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='页签管理-主表';

CREATE TABLE mt797379549791781445 (
  inputField4266e0 VARCHAR(255) NULL COMMENT '姓名', 
  inputNumberField6cf30f DECIMAL(38, 15) NULL COMMENT '年龄', 
  selectField435cd1 VARCHAR(255) NULL COMMENT '学历', 
  f_id VARCHAR(50) NOT NULL COMMENT '主键', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_flow_id VARCHAR(50) NULL COMMENT '流程id', 
  f_version INT DEFAULT 0 NULL COMMENT '乐观锁', 
  f_flow_task_id VARCHAR(50) NULL COMMENT '流程任务主键', 
  f_flow_state INT DEFAULT 0 NULL COMMENT '流程任务状态',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='表单规则-主表';

CREATE TABLE mt797382937677922885 (
  inputFieldec72ef VARCHAR(255) NULL COMMENT '商品名称', 
  selectFielddc36df VARCHAR(255) NULL COMMENT '商品状态', 
  inputNumberFieldd179b0 DECIMAL(38, 15) NULL COMMENT '商品价格', 
  uploadImgField61193d LONGTEXT NULL COMMENT '商品图片', 
  datePickerFieldc1e9e9 datetime(0) NULL COMMENT '上架时间', 
  textareaFieldf97659 VARCHAR(255) NULL COMMENT '商品描述', 
  f_id VARCHAR(50) NOT NULL COMMENT '主键', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_flow_id VARCHAR(50) NULL COMMENT '流程id', 
  f_version INT DEFAULT 0 NULL COMMENT '乐观锁', 
  f_flow_task_id VARCHAR(50) NULL COMMENT '流程任务主键', 
  f_flow_state INT DEFAULT 0 NULL COMMENT '流程任务状态',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='纵向卡片表格-主表';

CREATE TABLE mt797382950151782981 (
  inputFieldec72ef VARCHAR(255) NULL COMMENT '商品名称', 
  selectFielddc36df VARCHAR(255) NULL COMMENT '商品状态', 
  inputNumberFieldd179b0 DECIMAL(38, 15) NULL COMMENT '商品价格', 
  uploadImgField61193d LONGTEXT NULL COMMENT '商品图片', 
  datePickerFieldc1e9e9 datetime(0) NULL COMMENT '上架时间', 
  textareaFieldf97659 VARCHAR(255) NULL COMMENT '商品描述', 
  f_id VARCHAR(50) NOT NULL COMMENT '主键', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_flow_id VARCHAR(50) NULL COMMENT '流程id', 
  f_version INT DEFAULT 0 NULL COMMENT '乐观锁', 
  f_flow_task_id VARCHAR(50) NULL COMMENT '流程任务主键', 
  f_flow_state INT DEFAULT 0 NULL COMMENT '流程任务状态',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='横向卡片表格-主表';

CREATE TABLE mt797437062755123781 (
  inputFieldd38768 VARCHAR(255) NULL COMMENT '单行输入', 
  inputNumberField564350 DECIMAL(38, 15) NULL COMMENT '数字输入', 
  radioFieldfcfa73 VARCHAR(255) NULL COMMENT '单选框组', 
  f_id VARCHAR(50) NOT NULL COMMENT '主键', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_flow_id VARCHAR(50) NULL COMMENT '流程id', 
  f_version INT DEFAULT 0 NULL COMMENT '乐观锁', 
  f_flow_task_id VARCHAR(50) NULL COMMENT '流程任务主键', 
  f_flow_state INT DEFAULT 0 NULL COMMENT '流程任务状态',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='跨应用测试表单-主表';

CREATE TABLE mt797437237917647429 (
  relationFormField75c250 VARCHAR(255) NULL COMMENT '访问其他应用表单', 
  f_id VARCHAR(50) NOT NULL COMMENT '主键', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_flow_id VARCHAR(50) NULL COMMENT '流程id', 
  f_version INT DEFAULT 0 NULL COMMENT '乐观锁', 
  f_flow_task_id VARCHAR(50) NULL COMMENT '流程任务主键', 
  f_flow_state INT DEFAULT 0 NULL COMMENT '流程任务状态',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='跨应用访问-主表';

CREATE TABLE mt797444613244715589 (
  inputFieldfc8164 VARCHAR(255) NULL COMMENT '单行输入', 
  inputNumberFieldbb7f3d DECIMAL(38, 15) NULL COMMENT '数字输入', 
  f_id VARCHAR(50) NOT NULL COMMENT '主键', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_flow_id VARCHAR(50) NULL COMMENT '流程id', 
  f_version INT DEFAULT 0 NULL COMMENT '乐观锁', 
  f_flow_task_id VARCHAR(50) NULL COMMENT '流程任务主键', 
  f_flow_state INT DEFAULT 0 NULL COMMENT '流程任务状态',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='二维码、条形码多组件值联动展示-主表';

CREATE TABLE mt797460209277600325 (
  selectField2cc5ab VARCHAR(255) NULL COMMENT '车头型号', 
  inputField794699 VARCHAR(255) NULL COMMENT '油耗系数', 
  inputNumberFielde4a29e DECIMAL(38, 15) NULL COMMENT '行驶里程', 
  inputField2133b4 VARCHAR(255) NULL COMMENT '计算油耗', 
  f_id VARCHAR(50) NOT NULL COMMENT '主键', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_flow_id VARCHAR(50) NULL COMMENT '流程id', 
  f_version INT DEFAULT 0 NULL COMMENT '乐观锁', 
  f_flow_task_id VARCHAR(50) NULL COMMENT '流程任务主键', 
  f_flow_state INT DEFAULT 0 NULL COMMENT '流程任务状态',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='油耗计算-主表';

CREATE TABLE mt797473624935105093 (
  inputField40892b VARCHAR(255) NULL COMMENT '申请人姓名', 
  inputFieldacd3c9 VARCHAR(255) NULL COMMENT '申请人身份证号', 
  inputNumberFieldfacaf1 DECIMAL(38, 15) NULL COMMENT '申请授信金额', 
  inputNumberField8d0ad6 DECIMAL(38, 15) NULL COMMENT '申请人月收入', 
  f_id VARCHAR(50) NOT NULL COMMENT '主键', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_flow_id VARCHAR(50) NULL COMMENT '流程id', 
  f_version INT DEFAULT 0 NULL COMMENT '乐观锁', 
  f_flow_task_id VARCHAR(50) NULL COMMENT '流程任务主键', 
  f_flow_state INT DEFAULT 0 NULL COMMENT '流程任务状态',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='信贷信息-主表';

CREATE TABLE report_charts (
  ID VARCHAR(50) NOT NULL, 
  QYBM VARCHAR(255) NULL, 
  FXDMC VARCHAR(255) NULL, 
  FXDJ VARCHAR(255) NULL, 
  PGRY VARCHAR(255) NULL, 
  PGRQ VARCHAR(255) NULL, 
  FXFXFF VARCHAR(255) NULL, 
  LECE VARCHAR(255) NULL, 
  LECC VARCHAR(255) NULL, 
  LSL VARCHAR(255) NULL, 
  LSS VARCHAR(255) NULL, 
  PGFXZ VARCHAR(255) NULL, 
  FPRQ VARCHAR(255) NULL, 
  STATUS VARCHAR(255) NULL, 
  createDate VARCHAR(255) NULL, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (ID, f_tenant_id)
) COMMENT='报表图表';

CREATE TABLE report_department (
  id VARCHAR(50) NOT NULL, 
  departmentName VARCHAR(255) NULL, 
  departmentNum VARCHAR(11) NULL, 
  organizationName VARCHAR(255) NULL, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (id, f_tenant_id)
) COMMENT='报表部门示例';

CREATE TABLE report_template (
  f_id VARCHAR(50) NOT NULL COMMENT '主键', 
  f_version_id VARCHAR(50) NULL COMMENT '版本主键', 
  f_full_name VARCHAR(200) NOT NULL COMMENT '名称', 
  f_en_code VARCHAR(50) NOT NULL COMMENT '编码', 
  f_category VARCHAR(50) NOT NULL COMMENT '分类', 
  f_description VARCHAR(500) NULL COMMENT '描述或说明', 
  f_enabled_mark INT NULL COMMENT '有效标志', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) NOT NULL COMMENT '租户id', 
  f_allow_export INT NULL COMMENT '是否导出', 
  f_allow_print INT NULL COMMENT '是否打印', 
  f_platform_release VARCHAR(100) NULL COMMENT '发布选中平台', 
  f_allow_watermark INT NULL COMMENT '允许水印', 
  f_watermark_config LONGTEXT NULL COMMENT '水印配置', 
  f_system_id VARCHAR(50) NULL COMMENT '应用id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='报表模板';

CREATE TABLE report_user (
  id VARCHAR(255) NOT NULL, 
  username VARCHAR(255) NULL, 
  education VARCHAR(255) NULL, 
  sex VARCHAR(255) NULL, 
  salary DECIMAL(10, 2) NULL, 
  departmentnum VARCHAR(255) NULL, 
  peoplenum VARCHAR(255) NULL, 
  month INT NULL, 
  year INT NULL, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (id, f_tenant_id)
) COMMENT='报表用户示例';

CREATE TABLE report_version (
  f_id VARCHAR(50) NOT NULL COMMENT '主键', 
  f_template_id VARCHAR(50) NULL COMMENT '报表模板id', 
  f_state INT NULL COMMENT '状态：0-设计中，1-启用中，2-已归档', 
  f_version INT NULL COMMENT '版本', 
  f_cells LONGTEXT NULL COMMENT '模板json', 
  f_snapshot LONGTEXT NULL COMMENT '模板json', 
  f_query_list LONGTEXT NULL COMMENT '模板json', 
  f_convert_config LONGTEXT NULL COMMENT '模板json', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_description VARCHAR(500) NULL COMMENT '描述或说明', 
  f_enabled_mark INT NULL COMMENT '有效标志', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) NOT NULL COMMENT '租户id', 
  f_sort_list LONGTEXT NULL COMMENT '排序json', 
  f_column_list LONGTEXT NULL COMMENT '筛选json', 
  f_fence_list LONGTEXT NULL COMMENT '分栏json',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='报表版本记录';

CREATE TABLE test_carapplication (
  F_Id VARCHAR(50) NOT NULL COMMENT '主键', 
  F_Applicationno VARCHAR(50) NULL COMMENT '申请单号', 
  F_Applicant VARCHAR(100) NULL COMMENT '申请人', 
  F_Applicantdate datetime(0) NULL COMMENT '申请日期', 
  f_Destination VARCHAR(100) NULL COMMENT '目的地', 
  F_Startdate datetime(0) NULL COMMENT '起始时间', 
  F_Enddate datetime(0) NULL COMMENT '结束时间', 
  F_Vehiclenumber VARCHAR(100) NULL COMMENT '车辆号码', 
  F_Driver VARCHAR(100) NULL COMMENT '驾驶员', 
  F_Estimated VARCHAR(200) NULL COMMENT '预计里程/KM', 
  F_Entourage VARCHAR(500) NULL COMMENT '随行人员', 
  F_Reasons VARCHAR(300) NULL COMMENT '用车事由', 
  F_Remarks VARCHAR(300) NULL COMMENT '备注', 
  F_CreatorUserId VARCHAR(50) NULL COMMENT '创建用户', 
  F_CreatorTime datetime(0) NULL COMMENT '创建时间', 
  F_LastModifyTime datetime(0) NULL COMMENT '修改时间', 
  F_LastModifyUserId VARCHAR(50) NULL COMMENT '修改用户', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (F_Id, f_tenant_id)
) COMMENT='用车申请表';

CREATE TABLE test_cost (
  F_Id VARCHAR(50) NOT NULL COMMENT '主键', 
  F_Reimbursementid VARCHAR(50) NULL COMMENT '主表主键', 
  F_Cost_classes VARCHAR(200) NULL COMMENT '费用类别', 
  F_Amount DECIMAL(18, 2) NULL COMMENT '报销金额', 
  F_Remarks VARCHAR(200) NULL COMMENT '备注', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (F_Id, f_tenant_id)
) COMMENT='费用明细表';

CREATE TABLE test_customer (
  F_Id VARCHAR(50) NOT NULL COMMENT '主键', 
  F_SortCode VARCHAR(50) NULL COMMENT '序号', 
  F_Depname VARCHAR(255) NULL COMMENT '所属部门', 
  F_Username VARCHAR(50) NULL COMMENT '业务员姓名', 
  F_Type VARCHAR(50) NULL COMMENT '客户类型', 
  F_Grade VARCHAR(50) NULL COMMENT '客户等级', 
  F_Customername VARCHAR(200) NULL COMMENT '客户全称', 
  F_Leveladdress VARCHAR(500) NULL COMMENT '省份', 
  F_Channel VARCHAR(200) NULL COMMENT '渠道全称', 
  F_Trade VARCHAR(200) NULL COMMENT '行业', 
  F_Nature VARCHAR(500) NULL COMMENT '企业性质', 
  F_Model VARCHAR(500) NULL COMMENT '企业规模', 
  F_Address VARCHAR(500) NULL COMMENT '企业地址（详细地址）', 
  F_CreatorTime datetime(0) NULL COMMENT '创建时间', 
  F_CreatorUserId VARCHAR(50) NULL COMMENT '创建用户', 
  F_LastModifyTime datetime(0) NULL COMMENT '修改时间', 
  F_LastModifyUserId VARCHAR(50) NULL COMMENT '修改用户', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_flow_id VARCHAR(50) NULL COMMENT '流程id', 
  f_flow_task_id VARCHAR(50) NULL COMMENT '流程任务主键', 
  f_inte_assistant INT NULL COMMENT '集成助手数据标识', 
  f_flow_state INT NULL COMMENT '流程任务状态',
   PRIMARY KEY (F_Id, f_tenant_id)
) COMMENT='大客户信息表';

CREATE TABLE test_details (
  F_Id VARCHAR(50) NOT NULL COMMENT '主键', 
  F_Receivableid VARCHAR(50) NULL COMMENT '主表主键', 
  F_Month VARCHAR(200) NULL COMMENT '缴费月份', 
  F_Rent DECIMAL(18, 2) NULL COMMENT '房租', 
  F_Water_rent DECIMAL(18, 2) NULL COMMENT '水费', 
  F_Powerrate DECIMAL(18, 2) NULL COMMENT '电费', 
  F_Property DECIMAL(18, 2) NULL COMMENT '物业费', 
  F_Cleaning DECIMAL(18, 2) NULL COMMENT '垃圾费', 
  F_Pollutant DECIMAL(18, 2) NULL COMMENT '排污费', 
  F_Totalbilling DECIMAL(18, 2) NULL COMMENT '累计应收费用', 
  F_CreatorTime datetime(0) NULL COMMENT '创建时间', 
  F_CreatorUserId VARCHAR(50) NULL COMMENT '创建用户', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (F_Id, f_tenant_id)
) COMMENT='应收费用明细表';

CREATE TABLE test_position (
  F_Id VARCHAR(50) NOT NULL COMMENT '主键', 
  F_Applys VARCHAR(50) NULL COMMENT '申请人', 
  F_Dep_name VARCHAR(255) NULL COMMENT '所属部门', 
  F_Station_name VARCHAR(100) NULL COMMENT '岗位名称', 
  F_Arrival_Date date NULL COMMENT '期望到岗日期', 
  F_Drade VARCHAR(50) NULL COMMENT '优先级', 
  F_Worknature VARCHAR(100) NULL COMMENT '工作性质', 
  F_Stationpay VARCHAR(100) NULL COMMENT '岗位平均薪资', 
  F_Add_number VARCHAR(50) NULL COMMENT '增补原因', 
  F_Education VARCHAR(50) NULL COMMENT '最低学历', 
  F_Gender VARCHAR(50) NULL COMMENT '性别', 
  F_Working_seniority VARCHAR(100) NULL COMMENT '工作经验年限', 
  F_Marriage VARCHAR(50) NULL COMMENT '婚姻状况', 
  F_Age VARCHAR(50) NULL COMMENT '年龄范围', 
  F_Stationpays VARCHAR(100) NULL COMMENT '薪资范围', 
  F_Duty VARCHAR(50) NULL COMMENT '职责描述', 
  F_Stationask VARCHAR(50) NULL COMMENT '岗位要求', 
  F_Stationkey VARCHAR(50) NULL COMMENT '岗位关键字', 
  F_Creator_Time datetime(0) NULL COMMENT '创建时间', 
  F_Creator_UserId VARCHAR(50) NULL COMMENT '创建用户', 
  F_LastModify_Time datetime(0) NULL COMMENT '修改时间', 
  F_LastModify_UserId VARCHAR(50) NULL COMMENT '修改用户', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_flow_id VARCHAR(50) NULL COMMENT '流程id', 
  f_flow_task_id VARCHAR(50) NULL COMMENT '流程任务主键', 
  f_inte_assistant INT NULL COMMENT '集成助手数据标识',
   PRIMARY KEY (F_Id, f_tenant_id)
) COMMENT='招聘表';

CREATE TABLE test_projects (
  F_Id VARCHAR(50) NOT NULL COMMENT '主键', 
  F_FlowId VARCHAR(50) NULL COMMENT '流程主键', 
  F_Projectname VARCHAR(200) NULL COMMENT '项目名称', 
  F_Projecttype VARCHAR(10) NULL COMMENT '项目类型', 
  F_Projectcode VARCHAR(50) NULL COMMENT '项目编号', 
  F_Projectfunding DECIMAL(18, 2) NULL COMMENT '项目经费', 
  F_Depname VARCHAR(255) NULL COMMENT '负责部门', 
  F_Person VARCHAR(100) NULL COMMENT '负责人', 
  F_Degree VARCHAR(10) NULL COMMENT '项目密级', 
  F_CreatorTime datetime(0) NULL COMMENT '创建时间', 
  F_CreatorUserId VARCHAR(50) NULL COMMENT '创建用户', 
  F_LastModifyTime datetime(0) NULL COMMENT '修改时间', 
  F_LastModifyUserId VARCHAR(50) NULL COMMENT '修改用户', 
  billno VARCHAR(50) NULL COMMENT '单据规则', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_flow_task_id VARCHAR(50) NULL COMMENT '流程任务主键', 
  f_flow_id VARCHAR(50) NULL COMMENT '流程id',
   PRIMARY KEY (F_Id, f_tenant_id)
) COMMENT='项目立项申请表';

CREATE TABLE test_purchase (
  F_Id VARCHAR(50) NOT NULL COMMENT '主键', 
  F_Purchase_number VARCHAR(50) NULL COMMENT '采购单号', 
  F_Sort_Code VARCHAR(50) NULL COMMENT '排序', 
  F_Applys VARCHAR(50) NULL COMMENT '采购申请人', 
  F_Dep_Name VARCHAR(255) NULL COMMENT '所属部门', 
  F_Purchase datetime(0) NULL COMMENT '采购申请日期', 
  F_Reasons VARCHAR(100) NULL COMMENT '采购原因', 
  F_Remarks VARCHAR(500) NULL COMMENT '备注', 
  F_CreatorTime datetime(0) NULL COMMENT '创建时间', 
  F_CreatorUserId VARCHAR(50) NULL COMMENT '创建用户', 
  F_LastModifyTime datetime(0) NULL COMMENT '修改时间', 
  F_LastModifyUserId VARCHAR(50) NULL COMMENT '修改用户', 
  F_Descz BIGINT NULL, 
  F_sasa time NULL, 
  F_asad INT NULL, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_flow_id VARCHAR(50) NULL COMMENT '流程id', 
  f_flow_task_id VARCHAR(50) NULL COMMENT '流程任务主键', 
  f_inte_assistant INT NULL COMMENT '集成助手数据标识',
   PRIMARY KEY (F_Id, f_tenant_id)
) COMMENT='采购申请表';

CREATE TABLE test_purchase_form (
  F_Id VARCHAR(50) NOT NULL COMMENT '主键', 
  F_FlowId VARCHAR(50) NULL COMMENT '流程主键', 
  F_Supplier_code VARCHAR(50) NULL COMMENT '供应商识别码', 
  F_SortCode VARCHAR(50) NULL COMMENT '排序', 
  F_Buyer VARCHAR(50) NULL COMMENT '采购员', 
  F_Depname VARCHAR(255) NULL COMMENT '所属部门', 
  F_Purchase_Date datetime(0) NULL COMMENT '采购日期', 
  F_Statuss VARCHAR(100) NULL COMMENT '入库状态', 
  F_Totals DECIMAL(38) NULL COMMENT '订单合计金额', 
  F_Supplier VARCHAR(100) NULL COMMENT '供应商对接人', 
  F_Phone VARCHAR(50) NULL COMMENT '联系电话', 
  F_Add_ress VARCHAR(200) NULL COMMENT '收货地址', 
  F_Creator_Time datetime(0) NULL COMMENT '创建时间', 
  F_CreatorUserId VARCHAR(50) NULL COMMENT '创建用户', 
  F_LastModifyTime datetime(0) NULL COMMENT '修改时间', 
  F_LastModifyUserId VARCHAR(50) NULL COMMENT '修改用户', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_flow_task_id VARCHAR(50) NULL COMMENT '流程任务主键', 
  f_flow_id VARCHAR(50) NULL COMMENT '流程id',
   PRIMARY KEY (F_Id, f_tenant_id)
) COMMENT='采购订单表';

CREATE TABLE test_purchase_form_order (
  F_Id VARCHAR(50) NOT NULL COMMENT '主键', 
  F_Purchase_id VARCHAR(50) NULL COMMENT '主表主键', 
  F_Product VARCHAR(50) NULL COMMENT '产品', 
  F_Product_name_2 VARCHAR(50) NULL COMMENT '产品名称', 
  F_Product_code VARCHAR(50) NULL COMMENT '产品编码', 
  F_Product_Category VARCHAR(50) NULL COMMENT '产品分类', 
  F_Specifications VARCHAR(50) NULL COMMENT '规格', 
  F_Unit DECIMAL(18, 2) NULL COMMENT '单位', 
  F_Unitprice DECIMAL(18, 2) NULL COMMENT '单价', 
  F_Discount DECIMAL(18, 2) NULL COMMENT '折扣（%）', 
  F_Actualunit_price_name DECIMAL(18, 2) NULL COMMENT '实际单价（元）', 
  F_Numbers DECIMAL(18, 2) NULL COMMENT '数量', 
  F_CreatorTime datetime(0) NULL COMMENT '创建时间', 
  F_CreatorUserId VARCHAR(50) NULL COMMENT '创建用户', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (F_Id, f_tenant_id)
) COMMENT='采购订单明细表';

CREATE TABLE test_purchaseorder (
  F_Id VARCHAR(50) NOT NULL COMMENT '主键', 
  F_Purchaseid VARCHAR(50) NULL COMMENT '主表主键', 
  F_Product VARCHAR(50) NULL COMMENT '产品', 
  F_Product_name VARCHAR(50) NULL COMMENT '产品名称', 
  F_Product_Code VARCHAR(50) NULL COMMENT '产品编码', 
  F_Product_category VARCHAR(50) NULL COMMENT '产品分类', 
  F_Specifications VARCHAR(100) NULL COMMENT '规格', 
  F_Unit VARCHAR(50) NULL COMMENT 'F_Unit', 
  F_Numbers DECIMAL(18, 2) NULL COMMENT '数量', 
  F_CreatorTime datetime(0) NULL COMMENT '创建时间', 
  F_CreatorUserId VARCHAR(50) NULL COMMENT '创建用户', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (F_Id, f_tenant_id)
) COMMENT='采购单明细表';

CREATE TABLE test_receivable (
  F_Id VARCHAR(50) NOT NULL COMMENT '主键', 
  F_Building VARCHAR(100) NULL COMMENT '楼宇号', 
  F_Room VARCHAR(100) NULL COMMENT '房间号', 
  F_Company_name VARCHAR(50) NULL COMMENT '公司名称', 
  F_Userid VARCHAR(50) NULL COMMENT '对接人', 
  F_Phone VARCHAR(50) NULL COMMENT '联系方式', 
  F_Ost VARCHAR(50) NULL COMMENT '职务', 
  F_Sort_Code BIGINT NULL COMMENT '排序', 
  F_EnabledMark INT NULL COMMENT '有效标志', 
  F_CreatorTime datetime(0) NULL COMMENT '创建时间', 
  F_CreatorUserId VARCHAR(50) NULL COMMENT '创建用户', 
  F_LastModifyTime datetime(0) NULL COMMENT '修改时间', 
  F_LastModifyUserId VARCHAR(50) NULL COMMENT '修改用户', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_version INT NULL COMMENT '乐观锁', 
  f_flowtaskid VARCHAR(50) NULL COMMENT '流程任务主键', 
  f_flow_id VARCHAR(50) NULL COMMENT '流程id', 
  f_flow_task_id VARCHAR(50) NULL COMMENT '流程任务主键', 
  f_inte_assistant INT NULL COMMENT '集成助手数据标识', 
  f_flow_state INT NULL COMMENT '流程任务状态',
   PRIMARY KEY (F_Id, f_tenant_id)
) COMMENT='应收费用主表';

CREATE TABLE test_reimbursement (
  F_Id VARCHAR(50) NOT NULL COMMENT '主键', 
  F_Reimburse_ment VARCHAR(50) NULL COMMENT '报销单号', 
  F_Reimbursement_date_AP VARCHAR(50) NULL COMMENT '项目名称', 
  F_Userid VARCHAR(200) NULL COMMENT '报销人', 
  F_Dep_Name VARCHAR(255) NULL COMMENT '所属部门', 
  F_Totala_Mount DECIMAL(18, 2) NULL COMMENT '总金额', 
  F_Reasons VARCHAR(300) NULL COMMENT '报销事由', 
  F_Remarks VARCHAR(500) NULL COMMENT '备注', 
  F_CreatorTime datetime(0) NULL COMMENT '创建时间', 
  F_CreatorUserId VARCHAR(50) NULL COMMENT '创建用户', 
  F_LastModify_Time datetime(0) NULL COMMENT '修改时间', 
  F_LastModify_UserId VARCHAR(50) NULL COMMENT '修改用户', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (F_Id, f_tenant_id)
) COMMENT='财务报销信息表';

CREATE TABLE test_subpackage (
  F_Id VARCHAR(50) NOT NULL COMMENT '主键', 
  F_Sort_Code BIGINT NULL COMMENT '序号', 
  F_Applys VARCHAR(500) NULL COMMENT '填单人', 
  F_Arrival_Date datetime(0) NULL COMMENT '填单日期', 
  F_Project_s VARCHAR(200) NULL COMMENT '所属项目', 
  F_Dep_name_A VARCHAR(255) NULL COMMENT '所属部门', 
  F_Contractor VARCHAR(100) NULL COMMENT '承包方', 
  F_Signer VARCHAR(100) NULL COMMENT '合同签订人', 
  F_Firstparty VARCHAR(300) NULL COMMENT '客户名称', 
  F_Contract VARCHAR(100) NULL COMMENT '合同', 
  F_Contract_number VARCHAR(100) NULL COMMENT '合同编号', 
  F_Contract_date datetime(0) NULL COMMENT '合同签订日期', 
  F_Start_date_AA datetime(0) NULL COMMENT '开始日期', 
  F_Enddate_QP datetime(0) NULL COMMENT '结束日期', 
  F_Contract_money DECIMAL(18, 2) NULL COMMENT '合同金额', 
  F_Remarks VARCHAR(1000) NULL COMMENT '备注', 
  F_fujian LONGTEXT NULL COMMENT '附件', 
  F_Invoiced DECIMAL(18, 2) NULL COMMENT '已付款金额', 
  F_CreatorUserId VARCHAR(50) NULL COMMENT '创建用户', 
  F_CreatorTime datetime(0) NULL COMMENT '创建时间', 
  F_LastModifyTime datetime(0) NULL COMMENT '修改时间', 
  F_LastModifyUserId VARCHAR(50) NULL COMMENT '修改用户', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_flowid VARCHAR(50) NULL COMMENT '流程id', 
  f_flow_task_id VARCHAR(50) NULL COMMENT '流程任务主键', 
  f_flow_id VARCHAR(50) NULL COMMENT '流程id',
   PRIMARY KEY (F_Id, f_tenant_id)
) COMMENT='分包合同表';

CREATE TABLE test_vehicleinfo (
  F_Id VARCHAR(50) NOT NULL COMMENT '主键', 
  F_SortCode VARCHAR(50) NULL COMMENT '序号', 
  F_Numberplate VARCHAR(50) NULL COMMENT '车辆号牌', 
  F_Brand VARCHAR(50) NULL COMMENT '车辆品牌', 
  F_Model VARCHAR(50) NULL COMMENT '车辆型号', 
  F_Type VARCHAR(50) NULL COMMENT '车辆类型', 
  F_Colour VARCHAR(50) NULL COMMENT '车身颜色', 
  F_Number VARCHAR(50) NULL COMMENT '乘坐人数', 
  F_Purchaseprice VARCHAR(50) NULL COMMENT '购置价格', 
  F_Purchasedate datetime(0) NULL COMMENT '购置日期', 
  F_Subordinate VARCHAR(50) NULL COMMENT '所属领导', 
  F_Depname VARCHAR(255) NULL COMMENT '所属部门', 
  F_EnableMark VARCHAR(50) NULL COMMENT '车辆状态', 
  F_Mileagetraveled VARCHAR(50) NULL COMMENT '已行驶里程/KM', 
  F_Credentials VARCHAR(50) NULL COMMENT '随车证件', 
  F_Remarks VARCHAR(500) NULL COMMENT '其他信息', 
  F_CreatorTime datetime(0) NULL COMMENT '创建时间', 
  F_CreatorUserId VARCHAR(50) NULL COMMENT '创建用户', 
  F_LastModifyTime datetime(0) NULL COMMENT '修改时间', 
  F_LastModifyUserId VARCHAR(50) NULL COMMENT '修改用户', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (F_Id, f_tenant_id)
) COMMENT='车辆信息表';

CREATE TABLE test_warehousing (
  F_Id VARCHAR(50) NOT NULL COMMENT '主键', 
  F_Purchase_number VARCHAR(50) NULL COMMENT '入库单号', 
  F_Sort_Code VARCHAR(50) NULL COMMENT '排序', 
  F_Applys VARCHAR(50) NULL COMMENT '入库员', 
  F_Dep_name VARCHAR(255) NULL COMMENT '所属部门', 
  F_Purchase datetime(0) NULL COMMENT '入库日期', 
  F_Creator_Time datetime(0) NULL COMMENT '创建时间', 
  F_Creator_UserId VARCHAR(50) NULL COMMENT '创建用户', 
  F_LastModify_time datetime(0) NULL COMMENT '修改时间', 
  F_LastModifyUserId VARCHAR(50) NULL COMMENT '修改用户', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (F_Id, f_tenant_id)
) COMMENT='采购入库表';

CREATE TABLE test_warehousingorder (
  F_Id VARCHAR(50) NOT NULL COMMENT '主键', 
  F_Purchaseid VARCHAR(50) NULL COMMENT '主表主键', 
  F_Product VARCHAR(50) NULL COMMENT '产品', 
  F_Product_name VARCHAR(50) NULL COMMENT '产品名称', 
  F_Product_Code VARCHAR(50) NULL COMMENT '产品编码', 
  F_Product_category_bb VARCHAR(50) NULL COMMENT '产品分类', 
  F_Specifications VARCHAR(100) NULL COMMENT '规格', 
  F_Unit VARCHAR(50) NULL COMMENT '单位', 
  F_Actualunitprice DECIMAL(18, 2) NULL COMMENT '单价', 
  F_Numbers DECIMAL(18, 2) NULL COMMENT '采购数量', 
  F_Creator_Time datetime(0) NULL COMMENT '创建时间', 
  F_CreatorUserId VARCHAR(50) NULL COMMENT '创建用户', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (F_Id, f_tenant_id)
) COMMENT='入库单明细表';

CREATE TABLE undo_log (
  id BIGINT AUTO_INCREMENT NOT NULL, 
  branch_id BIGINT NOT NULL, 
  xid VARCHAR(100) NOT NULL, 
  context VARCHAR(128) NOT NULL, 
  rollback_info LONGBLOB NOT NULL, 
  log_status INT NOT NULL, 
  log_created datetime(0) NULL, 
  log_modified datetime(0) NULL, 
  ext VARCHAR(100) NULL, 
  f_tenant_id VARCHAR(50) NULL COMMENT '租户id',
   PRIMARY KEY (id)
) COMMENT='事务表';

CREATE TABLE wform_applybanquet (
  F_Id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  F_FlowId VARCHAR(50) NULL COMMENT '流程主键', 
  F_FlowTitle VARCHAR(50) NULL COMMENT '流程标题', 
  F_FlowUrgent INT NULL COMMENT '紧急程度', 
  F_BillNo VARCHAR(50) NULL COMMENT '流程单据', 
  F_ApplyUser VARCHAR(50) NULL COMMENT '申请人员', 
  F_Position VARCHAR(50) NULL COMMENT '所属职务', 
  F_ApplyDate datetime(0) NULL COMMENT '申请日期', 
  F_BanquetNum VARCHAR(50) NULL COMMENT '宴请人数', 
  F_BanquetPeople LONGTEXT NULL COMMENT '宴请人员', 
  F_Total VARCHAR(50) NULL COMMENT '人员总数', 
  F_Place VARCHAR(50) NULL COMMENT '宴请地点', 
  F_ExpectedCost DECIMAL(18, 2) NULL COMMENT '预计费用', 
  F_Description LONGTEXT NULL COMMENT '备注', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_flow_id VARCHAR(50) NULL COMMENT '流程id',
   PRIMARY KEY (F_Id, f_tenant_id)
) COMMENT='宴请申请';

CREATE TABLE wform_applydelivergoods (
  F_Id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  F_FlowId VARCHAR(50) NULL COMMENT '流程主键', 
  F_FlowTitle VARCHAR(50) NULL COMMENT '流程标题', 
  F_FlowUrgent INT NULL COMMENT '紧急程度', 
  F_BillNo VARCHAR(50) NULL COMMENT '流程单据', 
  F_CustomerName VARCHAR(50) NULL COMMENT '客户名称', 
  F_Contacts VARCHAR(50) NULL COMMENT '联系人', 
  F_ContactPhone VARCHAR(50) NULL COMMENT '联系电话', 
  F_CustomerAddres VARCHAR(50) NULL COMMENT '客户地址', 
  F_GoodsBelonged VARCHAR(50) NULL COMMENT '货品所属', 
  F_InvoiceDate datetime(0) NULL COMMENT '发货日期', 
  F_FreightCompany VARCHAR(50) NULL COMMENT '货运公司', 
  F_DeliveryType VARCHAR(50) NULL COMMENT '发货类型', 
  F_RransportNum VARCHAR(50) NULL COMMENT '货运单号', 
  F_FreightCharges DECIMAL(18, 2) NULL COMMENT '货运费', 
  F_CargoInsurance DECIMAL(18, 2) NULL COMMENT '保险金额', 
  F_Description LONGTEXT NULL COMMENT '备注', 
  F_InvoiceValue DECIMAL(18, 2) NULL COMMENT '发货金额', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_flow_id VARCHAR(50) NULL COMMENT '流程id',
   PRIMARY KEY (F_Id, f_tenant_id)
) COMMENT='发货申请单';

CREATE TABLE wform_applydelivergoodsentry (
  F_Id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  F_InvoiceId VARCHAR(50) NULL COMMENT '发货主键', 
  F_GoodsName VARCHAR(50) NULL COMMENT '商品名称', 
  F_Specifications VARCHAR(50) NULL COMMENT '规格型号', 
  F_Unit LONGTEXT NULL COMMENT '单位', 
  F_Qty VARCHAR(50) NULL COMMENT '数量', 
  F_Price DECIMAL(18, 2) NULL COMMENT '单价', 
  F_Amount DECIMAL(18, 2) NULL COMMENT '金额', 
  F_Description LONGTEXT NULL COMMENT '描述', 
  F_SortCode BIGINT NULL COMMENT '排序码', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (F_Id, f_tenant_id)
) COMMENT='发货明细';

CREATE TABLE wform_applymeeting (
  F_Id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  F_FlowId VARCHAR(50) NULL COMMENT '流程主键', 
  F_FlowTitle VARCHAR(50) NULL COMMENT '流程标题', 
  F_FlowUrgent INT NULL COMMENT '紧急程度', 
  F_BillNo VARCHAR(50) NULL COMMENT '流程单据', 
  F_ApplyUser VARCHAR(50) NULL COMMENT '申请人', 
  F_Position VARCHAR(50) NULL COMMENT '所属职务', 
  F_ConferenceName VARCHAR(50) NULL COMMENT '会议名称', 
  F_ConferenceTheme VARCHAR(50) NULL COMMENT '会议主题', 
  F_ConferenceType VARCHAR(50) NULL COMMENT '会议类型', 
  F_EstimatePeople VARCHAR(50) NULL COMMENT '预计人数', 
  F_ConferenceRoom VARCHAR(50) NULL COMMENT '会议室', 
  F_Administrator VARCHAR(50) NULL COMMENT '管理人', 
  F_LookPeople VARCHAR(50) NULL COMMENT '查看人', 
  F_Memo VARCHAR(50) NULL COMMENT '纪要员', 
  F_Attendees VARCHAR(50) NULL COMMENT '出席人', 
  F_ApplyMaterial VARCHAR(50) NULL COMMENT '申请材料', 
  F_EstimatedAmount DECIMAL(18, 2) NULL COMMENT '预计金额', 
  F_OtherAttendee VARCHAR(50) NULL COMMENT '其他出席人', 
  F_StartDate datetime(0) NULL COMMENT '开始时间', 
  F_EndDate datetime(0) NULL COMMENT '结束时间', 
  F_FileJson LONGTEXT NULL COMMENT '相关附件', 
  F_Describe LONGTEXT NULL COMMENT '会议描述', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_flow_id VARCHAR(50) NULL COMMENT '流程id',
   PRIMARY KEY (F_Id, f_tenant_id)
) COMMENT='会议申请';

CREATE TABLE wform_archivalborrow (
  F_Id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  F_FlowId VARCHAR(50) NULL COMMENT '流程主键', 
  F_FlowTitle VARCHAR(50) NULL COMMENT '流程标题', 
  F_FlowUrgent INT NULL COMMENT '紧急程度', 
  F_BillNo VARCHAR(50) NULL COMMENT '流程单据', 
  F_ApplyUser VARCHAR(50) NULL COMMENT '申请人', 
  F_BorrowingDepartment VARCHAR(255) NULL COMMENT '借阅部门', 
  F_ArchivesName VARCHAR(50) NULL COMMENT '档案名称', 
  F_ArchivalAttributes VARCHAR(50) NULL COMMENT '档案属性', 
  F_BorrowMode VARCHAR(50) NULL COMMENT '借阅方式', 
  F_ApplyReason LONGTEXT NULL COMMENT '申请原因', 
  F_ArchivesId VARCHAR(50) NULL COMMENT '档案编号', 
  F_BorrowingDate datetime(0) NULL COMMENT '借阅时间', 
  F_ReturnDate datetime(0) NULL COMMENT '归还时间', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_flow_id VARCHAR(50) NULL COMMENT '流程id',
   PRIMARY KEY (F_Id, f_tenant_id)
) COMMENT='档案借阅申请';

CREATE TABLE wform_articleswarehous (
  F_Id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  F_FlowId VARCHAR(50) NULL COMMENT '流程主键', 
  F_FlowTitle VARCHAR(50) NULL COMMENT '流程标题', 
  F_FlowUrgent INT NULL COMMENT '紧急程度', 
  F_BillNo VARCHAR(50) NULL COMMENT '流程单据', 
  F_ApplyUser VARCHAR(50) NULL COMMENT '申请人', 
  F_Department VARCHAR(255) NULL COMMENT '所属部门', 
  F_Articles VARCHAR(50) NULL COMMENT '用品库存', 
  F_Classification VARCHAR(50) NULL COMMENT '用品分类', 
  F_ArticlesId VARCHAR(50) NULL COMMENT '用品编号', 
  F_Company VARCHAR(50) NULL COMMENT '单位', 
  F_EstimatePeople VARCHAR(50) NULL COMMENT '数量', 
  F_ApplyReasons LONGTEXT NULL COMMENT '申请原因', 
  F_ApplyDate datetime(0) NULL COMMENT '申请时间', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_flow_id VARCHAR(50) NULL COMMENT '流程id',
   PRIMARY KEY (F_Id, f_tenant_id)
) COMMENT='用品入库申请表';

CREATE TABLE wform_batchpack (
  F_Id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  F_FlowId VARCHAR(50) NULL COMMENT '流程主键', 
  F_FlowTitle VARCHAR(50) NULL COMMENT '流程标题', 
  F_FlowUrgent INT NULL COMMENT '紧急程度', 
  F_BillNo VARCHAR(50) NULL COMMENT '流程单据', 
  F_ProductName VARCHAR(50) NULL COMMENT '产品名称', 
  F_Production VARCHAR(50) NULL COMMENT '生产车间', 
  F_Compactor VARCHAR(50) NULL COMMENT '编制人员', 
  F_CompactorDate datetime(0) NULL COMMENT '编制日期', 
  F_Standard VARCHAR(50) NULL COMMENT '产品规格', 
  F_WarehousNo VARCHAR(50) NULL COMMENT '入库序号', 
  F_ProductionQuty VARCHAR(50) NULL COMMENT '批产数量', 
  F_OperationDate datetime(0) NULL COMMENT '操作日期', 
  F_Regulations VARCHAR(50) NULL COMMENT '工艺规程', 
  F_Packing VARCHAR(50) NULL COMMENT '包装规格', 
  F_Description LONGTEXT NULL COMMENT '备注', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_flow_id VARCHAR(50) NULL COMMENT '流程id',
   PRIMARY KEY (F_Id, f_tenant_id)
) COMMENT='批包装指令';

CREATE TABLE wform_batchtable (
  F_Id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  F_FlowId VARCHAR(50) NULL COMMENT '流程主键', 
  F_FlowTitle VARCHAR(50) NULL COMMENT '流程标题', 
  F_FlowUrgent INT NULL COMMENT '紧急程度', 
  F_BillNo VARCHAR(50) NULL COMMENT '流程单据', 
  F_FileTitle VARCHAR(50) NULL COMMENT '文件标题', 
  F_DraftedPerson VARCHAR(50) NULL COMMENT '主办单位', 
  F_FillNum VARCHAR(50) NULL COMMENT '文件编号', 
  F_SendUnit VARCHAR(50) NULL COMMENT '发往单位', 
  F_Typing VARCHAR(50) NULL COMMENT '打字', 
  F_WritingDate datetime(0) NULL COMMENT '发文日期', 
  F_ShareNum VARCHAR(50) NULL COMMENT '份数', 
  F_FileJson LONGTEXT NULL COMMENT '相关附件', 
  F_Description LONGTEXT NULL COMMENT '备注', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_flow_id VARCHAR(50) NULL COMMENT '流程id',
   PRIMARY KEY (F_Id, f_tenant_id)
) COMMENT='行文呈批表';

CREATE TABLE wform_conbilling (
  F_Id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  F_FlowId VARCHAR(50) NULL COMMENT '流程主键', 
  F_FlowTitle VARCHAR(50) NULL COMMENT '流程标题', 
  F_FlowUrgent INT NULL COMMENT '紧急程度', 
  F_BillNo VARCHAR(50) NULL COMMENT '流程单据', 
  F_Drawer VARCHAR(50) NULL COMMENT '开票人', 
  F_BillDate datetime(0) NULL COMMENT '开票日期', 
  F_CompanyName VARCHAR(50) NULL COMMENT '公司名称', 
  F_ConName VARCHAR(50) NULL COMMENT '关联名称', 
  F_Bank VARCHAR(50) NULL COMMENT '开户银行', 
  F_Amount VARCHAR(50) NULL COMMENT '开户账号', 
  F_BillAmount DECIMAL(18, 2) NULL COMMENT '开票金额', 
  F_TaxId VARCHAR(50) NULL COMMENT '税号', 
  F_InvoiceId VARCHAR(50) NULL COMMENT '发票号', 
  F_InvoAddress VARCHAR(50) NULL COMMENT '发票地址', 
  F_PayAmount DECIMAL(18, 2) NULL COMMENT '付款金额', 
  F_FileJson LONGTEXT NULL COMMENT '相关附件', 
  F_Description LONGTEXT NULL COMMENT '备注', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_flow_id VARCHAR(50) NULL COMMENT '流程id',
   PRIMARY KEY (F_Id, f_tenant_id)
) COMMENT='合同开票流程';

CREATE TABLE wform_contractapproval (
  F_Id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  F_FlowId VARCHAR(50) NULL COMMENT '流程主键', 
  F_FlowTitle VARCHAR(50) NULL COMMENT '流程标题', 
  F_FlowUrgent INT NULL COMMENT '紧急程度', 
  F_BillNo VARCHAR(50) NULL COMMENT '流程单据', 
  F_FirstPartyUnit VARCHAR(50) NULL COMMENT '甲方单位', 
  F_SecondPartyUnit VARCHAR(50) NULL COMMENT '乙方单位', 
  F_FirstPartyPerson VARCHAR(50) NULL COMMENT '甲方负责人', 
  F_SecondPartyPerson VARCHAR(50) NULL COMMENT '乙方负责人', 
  F_FirstPartyContact VARCHAR(50) NULL COMMENT '甲方联系方式', 
  F_SecondPartyContact VARCHAR(50) NULL COMMENT '乙方联系方式', 
  F_ContractName VARCHAR(50) NULL COMMENT '合同名称', 
  F_ContractClass VARCHAR(50) NULL COMMENT '合同分类', 
  F_ContractType VARCHAR(50) NULL COMMENT '合同类型', 
  F_ContractId VARCHAR(50) NULL COMMENT '合同编号', 
  F_BusinessPerson VARCHAR(50) NULL COMMENT '业务人员', 
  F_IncomeAmount DECIMAL(18, 2) NULL COMMENT '收入金额', 
  F_InputPerson VARCHAR(50) NULL COMMENT '填写人员', 
  F_FileJson LONGTEXT NULL COMMENT '相关附件', 
  F_PrimaryCoverage LONGTEXT NULL COMMENT '主要内容', 
  F_Description LONGTEXT NULL COMMENT '备注', 
  F_SigningDate datetime(0) NULL COMMENT '签约时间', 
  F_StartDate datetime(0) NULL COMMENT '开始时间', 
  F_EndDate datetime(0) NULL COMMENT '结束时间', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_flow_id VARCHAR(50) NULL COMMENT '流程id',
   PRIMARY KEY (F_Id, f_tenant_id)
) COMMENT='合同审批';

CREATE TABLE wform_contractapprovalsheet (
  F_Id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  F_FlowId VARCHAR(50) NULL COMMENT '流程主键', 
  F_FlowTitle VARCHAR(50) NULL COMMENT '流程标题', 
  F_FlowUrgent INT NULL COMMENT '紧急程度', 
  F_BillNo VARCHAR(50) NULL COMMENT '流程单据', 
  F_ApplyUser VARCHAR(50) NULL COMMENT '申请人', 
  F_ApplyDate datetime(0) NULL COMMENT '申请日期', 
  F_ContractId VARCHAR(50) NULL COMMENT '编号支出', 
  F_ContractNum VARCHAR(50) NULL COMMENT '合同号', 
  F_FirstParty VARCHAR(50) NULL COMMENT '签署方(甲方)', 
  F_SecondParty VARCHAR(50) NULL COMMENT '乙方', 
  F_ContractName VARCHAR(50) NULL COMMENT '合同名称', 
  F_ContractType VARCHAR(50) NULL COMMENT '合同类型', 
  F_PersonCharge VARCHAR(50) NULL COMMENT '合作负责人', 
  F_LeadDepartment VARCHAR(255) NULL COMMENT '所属部门', 
  F_SignArea VARCHAR(50) NULL COMMENT '签订地区', 
  F_IncomeAmount DECIMAL(18, 2) NULL COMMENT '收入金额', 
  F_TotalExpenditure DECIMAL(18, 2) NULL COMMENT '支出总额', 
  F_ContractPeriod VARCHAR(50) NULL COMMENT '合同期限', 
  F_PaymentMethod VARCHAR(50) NULL COMMENT '付款方式', 
  F_BudgetaryApproval VARCHAR(50) NULL COMMENT '预算批付', 
  F_StartContractDate datetime(0) NULL COMMENT '开始时间', 
  F_EndContractDate datetime(0) NULL, 
  F_FileJson LONGTEXT NULL COMMENT '相关附件', 
  F_ContractContent LONGTEXT NULL COMMENT '内容简要', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_flow_id VARCHAR(50) NULL COMMENT '流程id',
   PRIMARY KEY (F_Id, f_tenant_id)
) COMMENT='合同申请单表';

CREATE TABLE wform_debitbill (
  F_Id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  F_FlowId VARCHAR(50) NULL COMMENT '流程主键', 
  F_FlowTitle VARCHAR(50) NULL COMMENT '流程标题', 
  F_FlowUrgent INT NULL COMMENT '紧急程度', 
  F_BillNo VARCHAR(50) NULL COMMENT '流程单据', 
  F_Departmental VARCHAR(255) NULL COMMENT '工作部门', 
  F_ApplyDate datetime(0) NULL COMMENT '申请日期', 
  F_StaffName VARCHAR(50) NULL COMMENT '员工姓名', 
  F_StaffPost VARCHAR(50) NULL COMMENT '员工职务', 
  F_StaffId VARCHAR(50) NULL COMMENT '员工编号', 
  F_LoanMode VARCHAR(50) NULL COMMENT '借款方式', 
  F_AmountDebit DECIMAL(18, 2) NULL COMMENT '借支金额', 
  F_TransferAccount VARCHAR(50) NULL COMMENT '转账账户', 
  F_RepaymentBill VARCHAR(50) NULL COMMENT '还款票据', 
  F_TeachingDate datetime(0) NULL COMMENT '还款日期', 
  F_PaymentMethod VARCHAR(50) NULL COMMENT '支付方式', 
  F_Reason LONGTEXT NULL COMMENT '借款原因', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_flow_id VARCHAR(50) NULL COMMENT '流程id',
   PRIMARY KEY (F_Id, f_tenant_id)
) COMMENT='借支单';

CREATE TABLE wform_documentapproval (
  F_Id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  F_FlowId VARCHAR(50) NULL COMMENT '流程主键', 
  F_FlowTitle VARCHAR(50) NULL COMMENT '流程标题', 
  F_FlowUrgent INT NULL COMMENT '紧急程度', 
  F_BillNo VARCHAR(50) NULL COMMENT '流程单据', 
  F_FileName VARCHAR(50) NULL COMMENT '文件名称', 
  F_DraftedPerson VARCHAR(50) NULL COMMENT '拟稿人', 
  F_ServiceUnit VARCHAR(50) NULL COMMENT '发文单位', 
  F_FillPreparation VARCHAR(50) NULL COMMENT '文件拟办', 
  F_FillNum VARCHAR(50) NULL COMMENT '文件编号', 
  F_ReceiptDate datetime(0) NULL COMMENT '收文日期', 
  F_FileJson LONGTEXT NULL COMMENT '相关附件', 
  F_ModifyOpinion LONGTEXT NULL COMMENT '修改意见', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_flow_id VARCHAR(50) NULL COMMENT '流程id',
   PRIMARY KEY (F_Id, f_tenant_id)
) COMMENT='文件签批意见表';

CREATE TABLE wform_documentsigning (
  F_Id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  F_FlowId VARCHAR(50) NULL COMMENT '流程主键', 
  F_FlowTitle VARCHAR(50) NULL COMMENT '流程标题', 
  F_FlowUrgent INT NULL COMMENT '紧急程度', 
  F_BillNo VARCHAR(50) NULL COMMENT '流程单据', 
  F_FileName VARCHAR(50) NULL COMMENT '文件名称', 
  F_FillNum VARCHAR(50) NULL COMMENT '文件编号', 
  F_DraftedPerson VARCHAR(50) NULL COMMENT '拟稿人', 
  F_Reader VARCHAR(50) NULL COMMENT '签阅人', 
  F_FillPreparation VARCHAR(50) NULL COMMENT '文件拟办', 
  F_CheckDate datetime(0) NULL COMMENT '签阅时间', 
  F_PublicationDate datetime(0) NULL COMMENT '发稿日期', 
  F_FileJson LONGTEXT NULL COMMENT '相关附件', 
  F_DocumentContent LONGTEXT NULL COMMENT '文件内容', 
  F_AdviceColumn LONGTEXT NULL COMMENT '建议栏', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_flow_id VARCHAR(50) NULL COMMENT '流程id',
   PRIMARY KEY (F_Id, f_tenant_id)
) COMMENT='文件签阅表';

CREATE TABLE wform_expenseexpenditure (
  F_Id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  F_FlowId VARCHAR(50) NULL COMMENT '流程主键', 
  F_FlowTitle VARCHAR(50) NULL COMMENT '流程标题', 
  F_FlowUrgent INT NULL COMMENT '流程等级', 
  F_BillNo VARCHAR(50) NULL COMMENT '流程单据', 
  F_ApplyUser VARCHAR(50) NULL COMMENT '申请人员', 
  F_Department VARCHAR(255) NULL COMMENT '所在部门', 
  F_ApplyDate datetime(0) NULL COMMENT '申请日期', 
  F_ContractNum VARCHAR(50) NULL COMMENT '合同编号', 
  F_NonContract VARCHAR(50) NULL COMMENT '非合同支出', 
  F_AccountOpeningBank VARCHAR(50) NULL COMMENT '开户银行', 
  F_BankAccount VARCHAR(50) NULL COMMENT '银行账号', 
  F_OpenAccount VARCHAR(50) NULL COMMENT '开户姓名', 
  F_Total DECIMAL(18, 2) NULL COMMENT '合计费用', 
  F_PaymentMethod VARCHAR(50) NULL COMMENT '支付方式', 
  F_AmountPayment DECIMAL(18, 2) NULL COMMENT '支付金额', 
  F_Description LONGTEXT NULL COMMENT '备注', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_flow_id VARCHAR(50) NULL COMMENT '流程id',
   PRIMARY KEY (F_Id, f_tenant_id)
) COMMENT='费用支出单';

CREATE TABLE wform_finishedproduct (
  F_Id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  F_FlowId VARCHAR(50) NULL COMMENT '流程主键', 
  F_FlowTitle VARCHAR(50) NULL COMMENT '流程标题', 
  F_FlowUrgent INT NULL COMMENT '紧急程度', 
  F_BillNo VARCHAR(50) NULL COMMENT '流程单据', 
  F_WarehouseName VARCHAR(50) NULL COMMENT '入库人', 
  F_Warehouse VARCHAR(50) NULL COMMENT '仓库', 
  F_Description LONGTEXT NULL COMMENT '备注', 
  F_ReservoirDate datetime(0) NULL COMMENT '入库时间', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_flow_id VARCHAR(50) NULL COMMENT '流程id',
   PRIMARY KEY (F_Id, f_tenant_id)
) COMMENT='成品入库单';

CREATE TABLE wform_finishedproductentry (
  F_Id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  F_WarehouseId VARCHAR(50) NULL COMMENT '入库单号', 
  F_GoodsName VARCHAR(50) NULL COMMENT '商品名称', 
  F_Specifications VARCHAR(50) NULL COMMENT '规格型号', 
  F_Unit VARCHAR(50) NULL COMMENT '单位', 
  F_Qty VARCHAR(50) NULL COMMENT '数量', 
  F_Price DECIMAL(18, 2) NULL COMMENT '单价', 
  F_Amount DECIMAL(18, 2) NULL COMMENT '金额', 
  F_Description LONGTEXT NULL COMMENT '备注', 
  F_SortCode BIGINT NULL COMMENT '排序号', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (F_Id, f_tenant_id)
) COMMENT='成品入库单明细';

CREATE TABLE wform_incomerecognition (
  F_Id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  F_FlowId VARCHAR(50) NULL COMMENT '流程主题', 
  F_FlowTitle VARCHAR(50) NULL COMMENT '流程标题', 
  F_FlowUrgent INT NULL COMMENT '紧急程度', 
  F_BillNo VARCHAR(50) NULL COMMENT '流程单据', 
  F_SettlementMonth VARCHAR(50) NULL COMMENT '结算月份', 
  F_CustomerName VARCHAR(50) NULL COMMENT '客户名称', 
  F_ContractNum VARCHAR(50) NULL COMMENT '合同编号', 
  F_TotalAmount DECIMAL(18, 2) NULL COMMENT '合同金额', 
  F_MoneyBank VARCHAR(50) NULL COMMENT '到款银行', 
  F_ActualAmount DECIMAL(18, 2) NULL COMMENT '到款金额', 
  F_ContactName VARCHAR(50) NULL COMMENT '联系人姓名', 
  F_ContacPhone VARCHAR(50) NULL COMMENT '联系电话', 
  F_ContactQQ VARCHAR(50) NULL COMMENT '联系QQ', 
  F_UnpaidAmount DECIMAL(18, 2) NULL COMMENT '未付金额', 
  F_AmountPaid DECIMAL(18, 2) NULL COMMENT '已付金额', 
  F_Description LONGTEXT NULL COMMENT '备注', 
  F_PaymentDate datetime(0) NULL COMMENT '到款日期', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_flow_id VARCHAR(50) NULL COMMENT '流程id',
   PRIMARY KEY (F_Id, f_tenant_id)
) COMMENT='收入确认分析表';

CREATE TABLE wform_leaveapply (
  F_Id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  F_FlowId VARCHAR(50) NULL COMMENT '流程主键', 
  F_FlowTitle VARCHAR(200) NULL COMMENT '流程标题', 
  F_FlowUrgent INT NULL COMMENT '紧急程度', 
  F_BillNo VARCHAR(50) NULL COMMENT '单据编号', 
  F_ApplyUser VARCHAR(50) NULL COMMENT '申请人员', 
  F_ApplyDept VARCHAR(255) NULL COMMENT '申请部门', 
  F_ApplyPost VARCHAR(50) NULL COMMENT '申请职位', 
  F_LeaveType VARCHAR(50) NULL COMMENT '请假类别', 
  F_LeaveReason LONGTEXT NULL COMMENT '请假原因', 
  F_LeaveDayCount VARCHAR(50) NULL COMMENT '请假天数', 
  F_LeaveHour VARCHAR(50) NULL COMMENT '请假小时', 
  F_FileJson LONGTEXT NULL COMMENT '相关附件', 
  F_Description LONGTEXT NULL COMMENT '备注', 
  F_ApplyDate datetime(0) NULL COMMENT '申请日期', 
  F_LeaveStartTime datetime(0) NULL COMMENT '请假时间', 
  F_LeaveEndTime datetime(0) NULL COMMENT '结束时间', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (F_Id, f_tenant_id)
) COMMENT='流程表单【请假申请】';

CREATE TABLE wform_letterservice (
  F_Id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  F_FlowId VARCHAR(50) NULL COMMENT '流程主键', 
  F_FlowTitle VARCHAR(50) NULL COMMENT '流程标题', 
  F_FlowUrgent INT NULL COMMENT '紧急程度', 
  F_BillNo VARCHAR(50) NULL COMMENT '流程单据', 
  F_HostUnit VARCHAR(50) NULL COMMENT '主办单位', 
  F_Title VARCHAR(50) NULL COMMENT '发文标题', 
  F_IssuedNum VARCHAR(50) NULL COMMENT '发文字号', 
  F_WritingDate datetime(0) NULL COMMENT '发文日期', 
  F_ShareNum VARCHAR(50) NULL COMMENT '份数', 
  F_MainDelivery VARCHAR(50) NULL COMMENT '主送', 
  F_Copy VARCHAR(50) NULL COMMENT '抄送', 
  F_FileJson LONGTEXT NULL COMMENT '相关附件', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_flow_id VARCHAR(50) NULL COMMENT '流程id',
   PRIMARY KEY (F_Id, f_tenant_id)
) COMMENT='发文单';

CREATE TABLE wform_materialrequisition (
  F_Id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  F_FlowId VARCHAR(50) NULL COMMENT '流程主键', 
  F_FlowTitle VARCHAR(50) NULL COMMENT '流程标题', 
  F_FlowUrgent INT NULL COMMENT '紧急程度', 
  F_BillNo VARCHAR(50) NULL COMMENT '流程单据', 
  F_LeadPeople VARCHAR(50) NULL COMMENT '领料人', 
  F_LeadDepartment VARCHAR(255) NULL COMMENT '领料部门', 
  F_LeadDate datetime(0) NULL COMMENT '领料日期', 
  F_Warehouse VARCHAR(50) NULL COMMENT '仓库', 
  F_Description LONGTEXT NULL COMMENT '备注', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_flow_id VARCHAR(50) NULL COMMENT '流程id',
   PRIMARY KEY (F_Id, f_tenant_id)
) COMMENT='领料单';

CREATE TABLE wform_materialrequisitionentry (
  F_Id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  F_LeadeId VARCHAR(50) NULL COMMENT '领料主键', 
  F_GoodsName VARCHAR(50) NULL COMMENT '商品名称', 
  F_Specifications VARCHAR(50) NULL COMMENT '规格型号', 
  F_Unit VARCHAR(50) NULL COMMENT '单位', 
  F_MaterialDemand VARCHAR(50) NULL COMMENT '需数量', 
  F_Proportioning VARCHAR(50) NULL COMMENT '配数量', 
  F_Price DECIMAL(18, 2) NULL COMMENT '单价', 
  F_Amount DECIMAL(18, 2) NULL COMMENT '金额', 
  F_Description LONGTEXT NULL COMMENT '备注', 
  F_SortCode BIGINT NULL COMMENT '排序码', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (F_Id, f_tenant_id)
) COMMENT='领料明细';

CREATE TABLE wform_monthlyreport (
  F_Id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  F_FlowId VARCHAR(50) NULL COMMENT '流程主键', 
  F_FlowTitle VARCHAR(50) NULL COMMENT '流程标题', 
  F_FlowUrgent INT NULL COMMENT '紧急程度', 
  F_BillNo VARCHAR(50) NULL COMMENT '流程单据', 
  F_ApplyUser VARCHAR(50) NULL COMMENT '创建人', 
  F_ApplyDate datetime(0) NULL COMMENT '创建日期', 
  F_ApplyDept VARCHAR(255) NULL COMMENT '所属部门', 
  F_ApplyPost VARCHAR(50) NULL COMMENT '所属职务', 
  F_PlanEndTime datetime(0) NULL COMMENT '完成时间', 
  F_OveralEvaluat LONGTEXT NULL COMMENT '总体评价', 
  F_NPWorkMatter VARCHAR(50) NULL COMMENT '工作事项', 
  F_NPFinishTime datetime(0) NULL COMMENT '次月日期', 
  F_NFinishMethod LONGTEXT NULL COMMENT '次月目标', 
  F_FileJson LONGTEXT NULL COMMENT '相关附件', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_flow_id VARCHAR(50) NULL COMMENT '流程id',
   PRIMARY KEY (F_Id, f_tenant_id)
) COMMENT='月工作总结';

CREATE TABLE wform_officesupplies (
  F_Id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  F_FlowId VARCHAR(50) NULL COMMENT '流程主键', 
  F_FlowTitle VARCHAR(50) NULL COMMENT '流程标题', 
  F_FlowUrgent INT NULL COMMENT '紧急程度', 
  F_BillNo VARCHAR(50) NULL COMMENT '流程单据', 
  F_ApplyUser VARCHAR(255) NULL COMMENT '申请部门', 
  F_Department VARCHAR(255) NULL COMMENT '所属部门', 
  F_UseStock VARCHAR(50) NULL COMMENT '领用仓库', 
  F_Classification VARCHAR(50) NULL COMMENT '用品分类', 
  F_ArticlesName VARCHAR(50) NULL COMMENT '用品名称', 
  F_ArticlesNum VARCHAR(50) NULL COMMENT '用品数量', 
  F_ArticlesId VARCHAR(50) NULL COMMENT '用品编号', 
  F_ApplyReasons LONGTEXT NULL COMMENT '申请原因', 
  F_ApplyDate datetime(0) NULL COMMENT '申请时间', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_flow_id VARCHAR(50) NULL COMMENT '流程id',
   PRIMARY KEY (F_Id, f_tenant_id)
) COMMENT='领用办公用品申请表';

CREATE TABLE wform_outboundorder (
  F_Id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  F_FlowId VARCHAR(50) NULL COMMENT '流程主键', 
  F_FlowTitle VARCHAR(50) NULL COMMENT '流程标题', 
  F_FlowUrgent INT NULL COMMENT '紧急程度', 
  F_BillNo VARCHAR(50) NULL COMMENT '流程单据', 
  F_CustomerName VARCHAR(50) NULL COMMENT '客户名称', 
  F_Warehouse VARCHAR(50) NULL COMMENT '仓库', 
  F_OutStorage VARCHAR(50) NULL COMMENT '仓库人', 
  F_BusinessPeople VARCHAR(50) NULL COMMENT '业务人员', 
  F_BusinessType VARCHAR(50) NULL COMMENT '业务类型', 
  F_OutboundDate datetime(0) NULL COMMENT '出库日期', 
  F_Description LONGTEXT NULL COMMENT '备注', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_flow_id VARCHAR(50) NULL COMMENT '流程id',
   PRIMARY KEY (F_Id, f_tenant_id)
) COMMENT='出库单';

CREATE TABLE wform_outboundorderentry (
  F_Id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  F_OutboundId VARCHAR(50) NULL COMMENT '出库单号', 
  F_GoodsName VARCHAR(50) NULL COMMENT '商品名称', 
  F_Specifications VARCHAR(50) NULL COMMENT '规格型号', 
  F_Unit VARCHAR(50) NULL COMMENT '单位', 
  F_Qty VARCHAR(50) NULL COMMENT '数量', 
  F_Price DECIMAL(18, 2) NULL COMMENT '单价', 
  F_Amount DECIMAL(18, 2) NULL COMMENT '金额', 
  F_Description LONGTEXT NULL COMMENT '备注', 
  F_SortCode BIGINT NULL COMMENT '排序码', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (F_Id, f_tenant_id)
) COMMENT='出库单明细';

CREATE TABLE wform_outgoingapply (
  F_Id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  F_FlowId VARCHAR(50) NULL COMMENT '流程主键', 
  F_FlowTitle VARCHAR(50) NULL COMMENT '流程标题', 
  F_FlowUrgent INT NULL COMMENT '紧急程度', 
  F_BillNo VARCHAR(50) NULL COMMENT '流程单据', 
  F_ApplyUser VARCHAR(50) NULL COMMENT '申请人', 
  F_Department VARCHAR(255) NULL COMMENT '所在部门', 
  F_ApplyDate datetime(0) NULL COMMENT '申请日期', 
  F_OutgoingTotle VARCHAR(50) NULL COMMENT '外出总计', 
  F_StartTime datetime(0) NULL COMMENT '开始时间', 
  F_EndTime datetime(0) NULL COMMENT '结束时间', 
  F_Destination VARCHAR(50) NULL COMMENT '目的地', 
  F_FileJson LONGTEXT NULL COMMENT '相关附件', 
  F_OutgoingCause LONGTEXT NULL COMMENT '外出事由', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_flow_id VARCHAR(50) NULL COMMENT '流程id',
   PRIMARY KEY (F_Id, f_tenant_id)
) COMMENT='外出申请单';

CREATE TABLE wform_paydistribution (
  F_Id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  F_FlowId VARCHAR(50) NULL COMMENT '流程主键', 
  F_FlowTitle VARCHAR(50) NULL COMMENT '流程标题', 
  F_FlowUrgent INT NULL COMMENT '紧急程度', 
  F_BillNo VARCHAR(50) NULL COMMENT '流程单据', 
  F_Month VARCHAR(50) NULL COMMENT '所属月份', 
  F_IssuingUnit VARCHAR(50) NULL COMMENT '发放单位', 
  F_Department VARCHAR(255) NULL COMMENT '员工部门', 
  F_Position VARCHAR(50) NULL COMMENT '员工职位', 
  F_BaseSalary DECIMAL(18, 2) NULL COMMENT '基本薪资', 
  F_ActualAttendance VARCHAR(50) NULL COMMENT '出勤天数', 
  F_Allowance DECIMAL(18, 2) NULL COMMENT '员工津贴', 
  F_IncomeTax DECIMAL(18, 2) NULL COMMENT '所得税', 
  F_Insurance DECIMAL(18, 2) NULL COMMENT '员工保险', 
  F_Performance DECIMAL(18, 2) NULL COMMENT '员工绩效', 
  F_OvertimePay DECIMAL(18, 2) NULL COMMENT '加班费用', 
  F_GrossPay DECIMAL(18, 2) NULL COMMENT '应发工资', 
  F_Payroll DECIMAL(18, 2) NULL COMMENT '实发工资', 
  F_Description LONGTEXT NULL COMMENT '备注', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_flow_id VARCHAR(50) NULL COMMENT '流程id',
   PRIMARY KEY (F_Id, f_tenant_id)
) COMMENT='薪酬发放';

CREATE TABLE wform_paymentapply (
  F_Id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  F_FlowId VARCHAR(50) NULL COMMENT '流程主键', 
  F_FlowTitle VARCHAR(50) NULL COMMENT '流程标题', 
  F_FlowUrgent INT NULL COMMENT '紧急程度', 
  F_BillNo VARCHAR(50) NULL COMMENT '流程单据', 
  F_ApplyUser VARCHAR(50) NULL COMMENT '申请人', 
  F_Departmental VARCHAR(255) NULL COMMENT '申请部门', 
  F_PurposeName VARCHAR(50) NULL COMMENT '用途名称', 
  F_ProjectCategory VARCHAR(50) NULL COMMENT '项目类别', 
  F_ProjectLeader VARCHAR(50) NULL COMMENT '项目负责人', 
  F_OpeningBank VARCHAR(50) NULL COMMENT '开户银行', 
  F_BeneficiaryAccount VARCHAR(50) NULL COMMENT '收款账号', 
  F_ReceivableContact VARCHAR(50) NULL COMMENT '联系方式', 
  F_PaymentUnit VARCHAR(50) NULL COMMENT '付款单位', 
  F_ApplyAmount DECIMAL(18, 2) NULL COMMENT '申请金额', 
  F_SettlementMethod VARCHAR(50) NULL COMMENT '结算方式', 
  F_PaymentType VARCHAR(50) NULL COMMENT '付款类型', 
  F_AmountPaid DECIMAL(18, 2) NULL COMMENT '付款金额', 
  F_Description LONGTEXT NULL COMMENT '备注', 
  F_ApplyDate datetime(0) NULL COMMENT '申请日期', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_flow_id VARCHAR(50) NULL COMMENT '流程id',
   PRIMARY KEY (F_Id, f_tenant_id)
) COMMENT='付款申请单';

CREATE TABLE wform_postbatchtab (
  F_Id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  F_FlowId VARCHAR(50) NULL COMMENT '流程主键', 
  F_FlowTitle VARCHAR(50) NULL COMMENT '流程标题', 
  F_FlowUrgent INT NULL COMMENT '紧急程度', 
  F_BillNo VARCHAR(50) NULL COMMENT '流程单据', 
  F_FileTitle VARCHAR(50) NULL COMMENT '文件标题', 
  F_DraftedPerson VARCHAR(50) NULL COMMENT '主办单位', 
  F_SendUnit VARCHAR(50) NULL COMMENT '发往单位', 
  F_WritingNum VARCHAR(50) NULL COMMENT '发文编号', 
  F_WritingDate datetime(0) NULL COMMENT '发文日期', 
  F_ShareNum VARCHAR(50) NULL COMMENT '份数', 
  F_FileJson LONGTEXT NULL COMMENT '相关附件', 
  F_Description LONGTEXT NULL COMMENT '备注', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_flow_id VARCHAR(50) NULL COMMENT '流程id',
   PRIMARY KEY (F_Id, f_tenant_id)
) COMMENT='发文呈批表';

CREATE TABLE wform_procurementmaterial (
  F_Id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  F_FlowId VARCHAR(50) NULL COMMENT '流程主键', 
  F_FlowTitle VARCHAR(50) NULL COMMENT '流程标题', 
  F_FlowUrgent INT NULL COMMENT '紧急程度', 
  F_BillNo VARCHAR(50) NULL COMMENT '流程单据', 
  F_ApplyUser VARCHAR(50) NULL COMMENT '申请人', 
  F_Departmental VARCHAR(255) NULL COMMENT '申请部门', 
  F_ApplyDate datetime(0) NULL COMMENT '申请日期', 
  F_PurchaseUnit VARCHAR(50) NULL COMMENT '采购单位', 
  F_DeliveryMode VARCHAR(50) NULL COMMENT '送货方式', 
  F_DeliveryAddress VARCHAR(50) NULL COMMENT '送货地址', 
  F_PaymentMethod VARCHAR(50) NULL COMMENT '付款方式', 
  F_PaymentMoney DECIMAL(18, 2) NULL COMMENT '付款金额', 
  F_FileJson LONGTEXT NULL COMMENT '相关附件', 
  F_Reason LONGTEXT NULL COMMENT '用途原因', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_flow_id VARCHAR(50) NULL COMMENT '流程id',
   PRIMARY KEY (F_Id, f_tenant_id)
) COMMENT='采购原材料';

CREATE TABLE wform_procurementmaterialentry (
  F_Id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  F_ProcurementId VARCHAR(50) NULL COMMENT '采购主键', 
  F_GoodsName VARCHAR(50) NULL COMMENT '商品名称', 
  F_Specifications VARCHAR(50) NULL COMMENT '规格型号', 
  F_Unit LONGTEXT NULL COMMENT '单位', 
  F_Qty VARCHAR(50) NULL COMMENT '数量', 
  F_Price DECIMAL(18, 2) NULL COMMENT '单价', 
  F_Amount DECIMAL(18, 2) NULL COMMENT '金额', 
  F_Description LONGTEXT NULL COMMENT '备注', 
  F_SortCode BIGINT NULL COMMENT '排序码', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (F_Id, f_tenant_id)
) COMMENT='采购明细';

CREATE TABLE wform_purchaselist (
  F_Id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  F_FlowId VARCHAR(50) NULL COMMENT '流程主键', 
  F_FlowTitle VARCHAR(50) NULL COMMENT '流程标题', 
  F_FlowUrgent INT NULL COMMENT '紧急程度', 
  F_BillNo VARCHAR(50) NULL COMMENT '流程单据', 
  F_ApplyUser VARCHAR(50) NULL COMMENT '申请人', 
  F_Departmental VARCHAR(255) NULL COMMENT '所在部门', 
  F_VendorName VARCHAR(50) NULL COMMENT '供应商名称', 
  F_Buyer VARCHAR(50) NULL COMMENT '采购人员', 
  F_PurchaseDate datetime(0) NULL COMMENT '采购日期', 
  F_Warehouse VARCHAR(50) NULL COMMENT '仓库', 
  F_Telephone VARCHAR(50) NULL COMMENT '联系方式', 
  F_PaymentMethod VARCHAR(50) NULL COMMENT '支付方式', 
  F_PaymentMoney DECIMAL(18, 2) NULL COMMENT '支付总额', 
  F_FileJson LONGTEXT NULL COMMENT '相关附件', 
  F_Reason LONGTEXT NULL COMMENT '用途原因', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_flow_id VARCHAR(50) NULL COMMENT '流程id',
   PRIMARY KEY (F_Id, f_tenant_id)
) COMMENT='日常物品采购清单';

CREATE TABLE wform_purchaselistentry (
  F_Id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  F_PurchaseId VARCHAR(50) NULL COMMENT '采购主键', 
  F_GoodsName VARCHAR(50) NULL COMMENT '商品名称', 
  F_Specifications VARCHAR(50) NULL COMMENT '规格型号', 
  F_Unit VARCHAR(50) NULL COMMENT '单位', 
  F_Qty VARCHAR(50) NULL COMMENT '数量', 
  F_Price DECIMAL(18, 2) NULL COMMENT '单价', 
  F_Amount DECIMAL(18, 2) NULL COMMENT '金额', 
  F_Description LONGTEXT NULL COMMENT '备注', 
  F_SortCode BIGINT NULL COMMENT '排序码', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (F_Id, f_tenant_id)
) COMMENT='日常物品采购清单';

CREATE TABLE wform_quotationapproval (
  F_Id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  F_FlowId VARCHAR(50) NULL COMMENT '流程主键', 
  F_FlowTitle VARCHAR(50) NULL COMMENT '流程标题', 
  F_FlowUrgent INT NULL COMMENT '流程等级', 
  F_BillNo VARCHAR(50) NULL COMMENT '流程单据', 
  F_Writer VARCHAR(50) NULL COMMENT '填报人', 
  F_WriteDate datetime(0) NULL COMMENT '填表日期', 
  F_CustomerName VARCHAR(50) NULL COMMENT '客户名称', 
  F_QuotationType VARCHAR(50) NULL COMMENT '类型', 
  F_PartnerName VARCHAR(50) NULL COMMENT '合作人名', 
  F_StandardFile VARCHAR(50) NULL COMMENT '模板参考', 
  F_CustSituation LONGTEXT NULL COMMENT '情况描述', 
  F_FileJson LONGTEXT NULL COMMENT '相关附件', 
  F_type VARCHAR(255) NULL COMMENT '报价类型', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_flow_id VARCHAR(50) NULL COMMENT '流程id',
   PRIMARY KEY (F_Id, f_tenant_id)
) COMMENT='报价审批表';

CREATE TABLE wform_receiptprocessing (
  F_Id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  F_FlowId VARCHAR(50) NULL COMMENT '流程主键', 
  F_FlowTitle VARCHAR(50) NULL COMMENT '流程标题', 
  F_FlowUrgent INT NULL COMMENT '紧急程度', 
  F_BillNo VARCHAR(50) NULL COMMENT '流程单据', 
  F_FileTitle VARCHAR(50) NULL COMMENT '文件标题', 
  F_CommunicationUnit VARCHAR(50) NULL COMMENT '来文单位', 
  F_LetterNum VARCHAR(50) NULL COMMENT '来文字号', 
  F_ReceiptDate datetime(0) NULL COMMENT '收文日期', 
  F_FileJson LONGTEXT NULL COMMENT '相关附件', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_flow_id VARCHAR(50) NULL COMMENT '流程id',
   PRIMARY KEY (F_Id, f_tenant_id)
) COMMENT='收文处理表';

CREATE TABLE wform_receiptsign (
  F_Id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  F_FlowId VARCHAR(50) NULL COMMENT '流程主键', 
  F_FlowTitle VARCHAR(50) NULL COMMENT '流程标题', 
  F_FlowUrgent INT NULL COMMENT '紧急程度', 
  F_BillNo VARCHAR(50) NULL COMMENT '流程单据', 
  F_ReceiptTitle VARCHAR(50) NULL COMMENT '收文标题', 
  F_Department VARCHAR(255) NULL COMMENT '收文部门', 
  F_Collector VARCHAR(50) NULL COMMENT '收文人', 
  F_FileJson LONGTEXT NULL COMMENT '相关附件', 
  F_ReceiptPaper LONGTEXT NULL COMMENT '收文简述', 
  F_ReceiptDate datetime(0) NULL COMMENT '收文日期', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_flow_id VARCHAR(50) NULL COMMENT '流程id',
   PRIMARY KEY (F_Id, f_tenant_id)
) COMMENT='收文签呈单';

CREATE TABLE wform_rewardpunishment (
  F_Id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  F_FlowId VARCHAR(50) NULL COMMENT '主键', 
  F_FlowTitle VARCHAR(50) NULL COMMENT '流程标题', 
  F_FlowUrgent INT NULL COMMENT '紧急程度', 
  F_BillNo VARCHAR(50) NULL COMMENT '流程单据', 
  F_FullName VARCHAR(50) NULL COMMENT '员工姓名', 
  F_FillFromDate datetime(0) NULL COMMENT '填表日期', 
  F_Department VARCHAR(255) NULL COMMENT '员工部门', 
  F_Position VARCHAR(50) NULL COMMENT '员工职位', 
  F_RewardPun DECIMAL(18, 2) NULL COMMENT '赏罚金额', 
  F_Reason LONGTEXT NULL COMMENT '赏罚原因', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_flow_id VARCHAR(50) NULL COMMENT '流程id',
   PRIMARY KEY (F_Id, f_tenant_id)
) COMMENT='行政赏罚单';

CREATE TABLE wform_salesorder (
  F_Id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  F_FlowId VARCHAR(50) NULL COMMENT '流程主键', 
  F_FlowTitle VARCHAR(50) NULL COMMENT '流程标题', 
  F_FlowUrgent INT NULL COMMENT '流程等级', 
  F_BillNo VARCHAR(50) NULL COMMENT '流程单据', 
  F_Salesman VARCHAR(50) NULL COMMENT '业务人员', 
  F_CustomerName VARCHAR(50) NULL COMMENT '客户名称', 
  F_Contacts VARCHAR(50) NULL COMMENT '联系人', 
  F_ContactPhone VARCHAR(50) NULL COMMENT '联系电话', 
  F_CustomerAddres VARCHAR(50) NULL COMMENT '客户地址', 
  F_TicketNum VARCHAR(50) NULL COMMENT '发票编号', 
  F_InvoiceType VARCHAR(50) NULL COMMENT '发票类型', 
  F_PaymentMethod VARCHAR(50) NULL COMMENT '付款方式', 
  F_PaymentMoney DECIMAL(18, 2) NULL COMMENT '付款金额', 
  F_SalesDate datetime(0) NULL COMMENT '销售日期', 
  F_FileJson LONGTEXT NULL COMMENT '相关附件', 
  F_Description LONGTEXT NULL COMMENT '描述', 
  F_TicketDate datetime(0) NULL COMMENT '开票日期', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (F_Id, f_tenant_id)
) COMMENT='销售订单';

CREATE TABLE wform_salesorderentry (
  F_Id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  F_SalesOrderId VARCHAR(50) NULL COMMENT '订单主键', 
  F_GoodsName VARCHAR(50) NULL COMMENT '商品名称', 
  F_Specifications VARCHAR(50) NULL COMMENT '规格型号', 
  F_Unit LONGTEXT NULL COMMENT '单位', 
  F_Qty VARCHAR(50) NULL COMMENT '数量', 
  F_Price DECIMAL(18, 2) NULL COMMENT '单价', 
  F_Amount DECIMAL(18, 2) NULL COMMENT '金额', 
  F_Description LONGTEXT NULL COMMENT '描述', 
  F_SortCode BIGINT NULL, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (F_Id, f_tenant_id)
) COMMENT='销售订单明细';

CREATE TABLE wform_salessupport (
  F_Id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  F_FlowId VARCHAR(50) NULL COMMENT '流程主键', 
  F_FlowTitle VARCHAR(50) NULL COMMENT '流程标题', 
  F_FlowUrgent INT NULL COMMENT '紧急程度', 
  F_BillNo VARCHAR(50) NULL COMMENT '流程单据', 
  F_ApplyUser VARCHAR(50) NULL COMMENT '申请人', 
  F_ApplyDate datetime(0) NULL COMMENT '申请日期', 
  F_ApplyDept VARCHAR(255) NULL COMMENT '申请部门', 
  F_Customer VARCHAR(50) NULL COMMENT '相关客户', 
  F_Project VARCHAR(50) NULL COMMENT '相关项目', 
  F_PSaleSupInfo VARCHAR(50) NULL COMMENT '售前支持', 
  F_StartDate datetime(0) NULL COMMENT '开始时间', 
  F_EndDate datetime(0) NULL COMMENT '结束日期', 
  F_PSaleSupDays VARCHAR(50) NULL COMMENT '支持天数', 
  F_PSalePreDays VARCHAR(50) NULL COMMENT '准备天数', 
  F_ConsulManager VARCHAR(50) NULL COMMENT '机构咨询', 
  F_PSalSupConsul VARCHAR(50) NULL COMMENT '售前顾问', 
  F_FileJson LONGTEXT NULL, 
  F_SalSupConclu LONGTEXT NULL COMMENT '销售总结', 
  F_ConsultResult LONGTEXT NULL COMMENT '交付说明', 
  F_IEvaluation LONGTEXT NULL COMMENT '咨询评价', 
  F_Conclusion LONGTEXT NULL COMMENT '发起人总结', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_flow_id VARCHAR(50) NULL COMMENT '流程id',
   PRIMARY KEY (F_Id, f_tenant_id)
) COMMENT='销售支持表';

CREATE TABLE wform_staffovertime (
  F_Id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  F_FlowId VARCHAR(50) NULL COMMENT '流程标题', 
  F_FlowTitle VARCHAR(50) NULL COMMENT '流程标题', 
  F_FlowUrgent INT NULL COMMENT '紧急程度', 
  F_BillNo VARCHAR(50) NULL COMMENT '流程单据', 
  F_ApplyUser VARCHAR(50) NULL COMMENT '申请人', 
  F_Department VARCHAR(255) NULL COMMENT '申请部门', 
  F_ApplyDate datetime(0) NULL COMMENT '申请日期', 
  F_TotleTime VARCHAR(50) NULL COMMENT '总计时间', 
  F_StartTime datetime(0) NULL COMMENT '开始时间', 
  F_EndTime datetime(0) NULL COMMENT '结束时间', 
  F_Category VARCHAR(50) NULL COMMENT '记入类别', 
  F_Cause LONGTEXT NULL COMMENT '加班事由', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_flow_id VARCHAR(50) NULL COMMENT '流程id',
   PRIMARY KEY (F_Id, f_tenant_id)
) COMMENT='员工加班申请表';

CREATE TABLE wform_supplementcard (
  F_Id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  F_FlowId VARCHAR(50) NULL COMMENT '流程主键', 
  F_FlowTitle VARCHAR(50) NULL COMMENT '流程标题', 
  F_FlowUrgent INT NULL COMMENT '紧急程度', 
  F_BillNo VARCHAR(50) NULL COMMENT '流程单据', 
  F_FullName VARCHAR(50) NULL COMMENT '员工姓名', 
  F_Department VARCHAR(255) NULL COMMENT '所在部门', 
  F_Position VARCHAR(50) NULL COMMENT '所在职务', 
  F_Witness VARCHAR(50) NULL COMMENT '证明人', 
  F_SupplementNum VARCHAR(50) NULL COMMENT '补卡次数', 
  F_Description LONGTEXT NULL COMMENT '备注', 
  F_ApplyDate datetime(0) NULL COMMENT '申请日期', 
  F_StartTime datetime(0) NULL COMMENT '开始时间', 
  F_EndTime datetime(0) NULL COMMENT '结束日期', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_flow_id VARCHAR(50) NULL COMMENT '流程id',
   PRIMARY KEY (F_Id, f_tenant_id)
) COMMENT='补卡申请';

CREATE TABLE wform_travelapply (
  F_Id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  F_FlowId VARCHAR(50) NULL COMMENT '流程主键', 
  F_FlowTitle VARCHAR(50) NULL COMMENT '流程标题', 
  F_FlowUrgent INT NULL COMMENT '紧急程度', 
  F_BillNo VARCHAR(50) NULL COMMENT '流程单据', 
  F_TravelMan VARCHAR(50) NULL COMMENT '出差人', 
  F_ApplyDate datetime(0) NULL COMMENT '申请日期', 
  F_Departmental VARCHAR(255) NULL COMMENT '所属部门', 
  F_Position VARCHAR(50) NULL COMMENT '所属职务', 
  F_StartDate datetime(0) NULL COMMENT '开始日期', 
  F_EndDate datetime(0) NULL COMMENT '结束日期', 
  F_StartPlace VARCHAR(50) NULL COMMENT '起始地点', 
  F_Destination VARCHAR(50) NULL COMMENT '目的地', 
  F_PrepaidTravel DECIMAL(18, 2) NULL COMMENT '预支旅费', 
  F_Description LONGTEXT NULL COMMENT '备注', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_flow_id VARCHAR(50) NULL COMMENT '流程id',
   PRIMARY KEY (F_Id, f_tenant_id)
) COMMENT='出差预支申请单';

CREATE TABLE wform_travelreimbursement (
  F_Id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  F_FlowId VARCHAR(50) NULL COMMENT '流程主键', 
  F_FlowTitle VARCHAR(50) NULL COMMENT '流程标题', 
  F_FlowUrgent INT NULL COMMENT '流程等级', 
  F_BillNo VARCHAR(50) NULL COMMENT '流程单据', 
  F_ApplyUser VARCHAR(50) NULL COMMENT '申请人', 
  F_Departmental VARCHAR(255) NULL COMMENT '申请部门', 
  F_BillsNum VARCHAR(50) NULL COMMENT '票据数', 
  F_BusinessMission LONGTEXT NULL COMMENT '出差任务', 
  F_SetOutDate datetime(0) NULL COMMENT '出发日期', 
  F_ReturnDate datetime(0) NULL COMMENT '回归日期', 
  F_Destination VARCHAR(50) NULL COMMENT '到达地', 
  F_PlaneTicket DECIMAL(18, 2) NULL COMMENT '机票费', 
  F_Fare DECIMAL(18, 2) NULL COMMENT '车船费', 
  F_GetAccommodation DECIMAL(18, 2) NULL COMMENT '住宿费用', 
  F_TravelAllowance DECIMAL(18, 2) NULL COMMENT '出差补助', 
  F_Other DECIMAL(18, 2) NULL COMMENT '其他费用', 
  F_Total DECIMAL(18, 2) NULL COMMENT '合计', 
  F_ReimbursementAmount DECIMAL(18, 2) NULL COMMENT '报销金额', 
  F_LoanAmount DECIMAL(18, 2) NULL COMMENT '借款金额', 
  F_SumOfMoney DECIMAL(18, 2) NULL COMMENT '补找金额', 
  F_TravelerUser VARCHAR(50) NULL, 
  F_VehicleMileage DECIMAL(18, 2) NULL COMMENT '车辆里程', 
  F_RoadFee DECIMAL(18, 2) NULL COMMENT '过路费', 
  F_ParkingRate DECIMAL(18, 2) NULL COMMENT '停车费', 
  F_MealAllowance DECIMAL(18, 2) NULL COMMENT '餐补费用', 
  F_BreakdownFee DECIMAL(18, 2) NULL COMMENT '故障报修费', 
  F_ReimbursementId VARCHAR(50) NULL COMMENT '报销编号', 
  F_RailTransit DECIMAL(18, 2) NULL COMMENT '轨道交通费', 
  F_ApplyDate datetime(0) NULL COMMENT '申请时间', 
  f_versions INT NULL COMMENT '乐观锁', 
  f_flowtaskid VARCHAR(50) NULL COMMENT '流程任务主键', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_flow_id VARCHAR(50) NULL COMMENT '流程id',
   PRIMARY KEY (F_Id, f_tenant_id)
) COMMENT='差旅报销申请表';

CREATE TABLE wform_vehicleapply (
  F_Id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  F_FlowId VARCHAR(50) NULL COMMENT '流程主键', 
  F_FlowTitle VARCHAR(50) NULL COMMENT '流程标题', 
  F_FlowUrgent INT NULL COMMENT '紧急程度', 
  F_BillNo VARCHAR(50) NULL COMMENT '流程单据', 
  F_CarMan VARCHAR(50) NULL COMMENT '用车人', 
  F_Department VARCHAR(255) NULL COMMENT '所在部门', 
  F_PlateNum VARCHAR(50) NULL COMMENT '车牌号', 
  F_Destination VARCHAR(50) NULL COMMENT '目的地', 
  F_RoadFee DECIMAL(18, 2) NULL COMMENT '路费金额', 
  F_KilometreNum VARCHAR(50) NULL COMMENT '公里数', 
  F_Entourage VARCHAR(50) NULL COMMENT '随行人数', 
  F_Description LONGTEXT NULL COMMENT '备注', 
  F_StartDate datetime(0) NULL COMMENT '开始日期', 
  F_EndDate datetime(0) NULL COMMENT '结束日期', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_flow_id VARCHAR(50) NULL COMMENT '流程id',
   PRIMARY KEY (F_Id, f_tenant_id)
) COMMENT='车辆申请';

CREATE TABLE wform_violationhandling (
  F_Id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  F_FlowId VARCHAR(50) NULL COMMENT '流程主键', 
  F_FlowTitle VARCHAR(50) NULL COMMENT '流程标题', 
  F_FlowUrgent INT NULL COMMENT '紧急程度', 
  F_BillNo VARCHAR(50) NULL COMMENT '流程单据', 
  F_PlateNum VARCHAR(50) NULL COMMENT '车牌号', 
  F_Driver VARCHAR(50) NULL COMMENT '驾驶人', 
  F_LeadingOfficial VARCHAR(50) NULL COMMENT '负责人', 
  F_ViolationSite VARCHAR(50) NULL COMMENT '违章地点', 
  F_ViolationBehavior VARCHAR(50) NULL COMMENT '违章行为', 
  F_Deduction VARCHAR(50) NULL COMMENT '违章扣分', 
  F_AmountMoney DECIMAL(18, 2) NULL COMMENT '违章罚款', 
  F_Description LONGTEXT NULL COMMENT '备注', 
  F_NoticeDate datetime(0) NULL COMMENT '通知日期', 
  F_PeccancyDate datetime(0) NULL COMMENT '违章日期', 
  F_LimitDate datetime(0) NULL COMMENT '限处理日期', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_flow_id VARCHAR(50) NULL COMMENT '流程id',
   PRIMARY KEY (F_Id, f_tenant_id)
) COMMENT='违章处理申请表';

CREATE TABLE wform_warehousereceipt (
  F_Id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  F_FlowId VARCHAR(50) NULL COMMENT '流程主键', 
  F_FlowTitle VARCHAR(50) NULL COMMENT '流程标题', 
  F_FlowUrgent INT NULL COMMENT '紧急程度', 
  F_BillNo VARCHAR(50) NULL COMMENT '流程单据', 
  F_SupplierName VARCHAR(50) NULL COMMENT '供应商名称', 
  F_ContactPhone VARCHAR(50) NULL COMMENT '联系电话', 
  F_WarehousCategory VARCHAR(50) NULL COMMENT '入库类别', 
  F_Warehouse VARCHAR(50) NULL COMMENT '仓库', 
  F_WarehousesPeople VARCHAR(50) NULL COMMENT '入库人', 
  F_DeliveryNo VARCHAR(50) NULL COMMENT '送货单号', 
  F_WarehouseNo VARCHAR(50) NULL COMMENT '入库单号', 
  F_WarehousDate datetime(0) NULL COMMENT '入库日期', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_flow_id VARCHAR(50) NULL COMMENT '流程id',
   PRIMARY KEY (F_Id, f_tenant_id)
) COMMENT='入库申请单';

CREATE TABLE wform_warehousereceiptentry (
  F_Id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  F_WarehouseId VARCHAR(50) NULL COMMENT '入库主键', 
  F_GoodsName VARCHAR(50) NULL COMMENT '商品名称', 
  F_Specifications VARCHAR(50) NULL COMMENT '规格型号', 
  F_Unit VARCHAR(50) NULL COMMENT '单位', 
  F_Qty VARCHAR(50) NULL COMMENT '数量', 
  F_Price DECIMAL(18, 2) NULL COMMENT '单价', 
  F_Amount DECIMAL(18, 2) NULL COMMENT '金额', 
  F_Description LONGTEXT NULL COMMENT '备注', 
  F_SortCode BIGINT NULL COMMENT '排序码', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (F_Id, f_tenant_id)
) COMMENT='出库单明细';

CREATE TABLE wform_workcontactsheet (
  F_Id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  F_FlowId VARCHAR(50) NULL COMMENT '流程主键', 
  F_FlowTitle VARCHAR(50) NULL COMMENT '流程标题', 
  F_FlowUrgent INT NULL COMMENT '紧急程度', 
  F_BillNo VARCHAR(50) NULL COMMENT '流程单据', 
  F_DrawPeople VARCHAR(50) NULL COMMENT '发件人', 
  F_IssuingDepartment VARCHAR(255) NULL COMMENT '发件部门', 
  F_ServiceDepartment VARCHAR(255) NULL COMMENT '收件部门', 
  F_Recipients VARCHAR(50) NULL COMMENT '收件人', 
  F_Coordination LONGTEXT NULL COMMENT '协调事项', 
  F_FileJson LONGTEXT NULL COMMENT '相关附件', 
  F_ToDate datetime(0) NULL COMMENT '发件日期', 
  F_CollectionDate datetime(0) NULL COMMENT '收件日期', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_flow_id VARCHAR(50) NULL COMMENT '流程id',
   PRIMARY KEY (F_Id, f_tenant_id)
) COMMENT='工作联系单';

CREATE TABLE wform_zjf_wikxqi (
  userSelectField101 VARCHAR(255) NULL COMMENT '用户选择', 
  f_id VARCHAR(50) NOT NULL COMMENT '主键', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='主表';

CREATE TABLE workflow_candidates (
  f_id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  f_node_code VARCHAR(50) NULL COMMENT '节点编码', 
  f_task_id VARCHAR(50) NULL COMMENT '任务id', 
  f_handle_id VARCHAR(50) NULL COMMENT '审批人id', 
  f_account VARCHAR(50) NULL COMMENT '审批人账号', 
  f_candidates LONGTEXT NULL COMMENT '候选人', 
  f_operator_id VARCHAR(50) NULL COMMENT '经办主键', 
  f_type INT NULL COMMENT '审批类型(1-候选人 2-异常处理人)', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='流程候选人/异常处理人';

CREATE TABLE workflow_circulate (
  f_id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  f_user_id VARCHAR(50) NULL COMMENT '抄送人员', 
  f_task_id VARCHAR(50) NULL COMMENT '任务主键', 
  f_node_code VARCHAR(50) NULL COMMENT '节点编号', 
  f_node_name VARCHAR(50) NULL COMMENT '节点名称', 
  f_node_id VARCHAR(50) NULL COMMENT '节点主键', 
  f_operator_id VARCHAR(50) NULL COMMENT '经办主键', 
  f_read INT NULL COMMENT '是否已读', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='流程抄送';

CREATE TABLE workflow_comment (
  f_id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  f_task_id VARCHAR(50) NULL COMMENT '任务主键', 
  f_reply_id VARCHAR(50) NULL COMMENT '回复评论id', 
  f_text LONGTEXT NULL COMMENT '文本', 
  f_image LONGTEXT NULL COMMENT '图片', 
  f_file LONGTEXT NULL COMMENT '附件', 
  f_delete_show INT NULL COMMENT '评论删除显示', 
  f_enabled_mark INT NULL COMMENT '有效标志', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='流程评论';

CREATE TABLE workflow_common (
  f_id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  f_type VARCHAR(50) NULL COMMENT '类型 web、app', 
  f_flow_id VARCHAR(50) NULL COMMENT '流程版本id', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='常用流程';

CREATE TABLE workflow_delegate (
  f_id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  f_flow_id VARCHAR(4000) NULL COMMENT '委托流程（为空是全部流程）', 
  f_flow_name VARCHAR(4000) NULL COMMENT '委托流程名称', 
  f_start_time datetime(0) NULL COMMENT '开始时间', 
  f_end_time datetime(0) NULL COMMENT '结束时间', 
  f_user_id VARCHAR(50) NULL COMMENT '委托人', 
  f_user_name VARCHAR(50) NULL COMMENT '委托人名称', 
  f_type INT NULL COMMENT '委托类型（0-发起委托，1-审批委托）', 
  f_description VARCHAR(500) NULL COMMENT '描述或说明', 
  f_enabled_mark INT NULL COMMENT '有效标志(0-禁用，1-启用)', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='流程委托';

CREATE TABLE workflow_delegate_info (
  f_id VARCHAR(50) NOT NULL COMMENT '主键', 
  f_delegate_id VARCHAR(50) NOT NULL COMMENT '委托主键', 
  f_to_user_id VARCHAR(50) NULL COMMENT '被委托人id', 
  f_to_user_name VARCHAR(50) NULL COMMENT '被委托人', 
  f_status INT NULL COMMENT '状态(0.待确认 1.已接受 2.已拒绝)', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='委托信息';

CREATE TABLE workflow_event_log (
  f_id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  f_task_id VARCHAR(50) NULL COMMENT '任务主键', 
  f_node_id VARCHAR(50) NULL COMMENT '节点主键', 
  f_node_name VARCHAR(50) NULL COMMENT '节点名称', 
  f_node_code VARCHAR(50) NULL COMMENT '节点编码', 
  f_type VARCHAR(50) NULL COMMENT '事件类型', 
  f_up_node VARCHAR(50) NULL COMMENT '上一节点', 
  f_interface_id VARCHAR(50) NULL COMMENT '接口主键', 
  f_data LONGTEXT NULL COMMENT '执行参数', 
  f_result LONGTEXT NULL COMMENT '执行结果', 
  f_status INT NULL COMMENT '执行状态', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) NULL COMMENT '租户id',
   PRIMARY KEY (f_id)
) COMMENT='流程事件日志';

CREATE TABLE workflow_form_relation (
  f_id VARCHAR(50) NOT NULL COMMENT '主键', 
  f_flow_id VARCHAR(50) NULL COMMENT '流程id', 
  f_form_id VARCHAR(50) NULL COMMENT '表单id', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='流程表单关联表';

CREATE TABLE workflow_launch_user (
  f_id VARCHAR(50) NOT NULL COMMENT '主键', 
  f_organize_id LONGTEXT NULL COMMENT '组织主键', 
  f_position_id LONGTEXT NULL COMMENT '岗位主键', 
  f_manager_id LONGTEXT NULL COMMENT '主管主键', 
  f_superior VARCHAR(50) NULL COMMENT '上级用户', 
  f_subordinate LONGTEXT NULL COMMENT '下属用户', 
  f_task_id VARCHAR(50) NULL COMMENT '任务主键', 
  f_department LONGTEXT NULL COMMENT '公司下所有部门', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_node_code VARCHAR(50) NULL COMMENT '节点编码', 
  f_type INT NULL COMMENT '发起类型 1-任务发起 2-逐级发起',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='流程发起用户信息';

CREATE TABLE workflow_node (
  f_id VARCHAR(50) NOT NULL COMMENT '主键', 
  f_flow_id VARCHAR(50) NULL COMMENT '流程版本主键', 
  f_form_id VARCHAR(50) NULL COMMENT '表单主键', 
  f_node_type VARCHAR(50) NULL COMMENT '节点类型', 
  f_node_code VARCHAR(50) NULL COMMENT '节点编码', 
  f_node_json LONGTEXT NULL COMMENT '节点属性', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='流程节点';

CREATE TABLE workflow_node_record (
  f_id VARCHAR(50) NOT NULL COMMENT '主键', 
  f_task_id VARCHAR(50) NULL COMMENT '任务id', 
  f_node_id VARCHAR(50) NULL COMMENT '节点id', 
  f_node_code VARCHAR(50) NULL COMMENT '节点编码', 
  f_node_name VARCHAR(50) NULL COMMENT '节点名称', 
  f_node_status INT NULL COMMENT '节点状态', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_sort_code BIGINT NULL COMMENT '排序',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='节点流转';

CREATE TABLE workflow_operator (
  f_id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  f_node_name VARCHAR(50) NULL COMMENT '节点名称', 
  f_node_code VARCHAR(50) NULL COMMENT '节点编码', 
  f_task_id VARCHAR(50) NULL COMMENT '任务id', 
  f_node_id VARCHAR(50) NULL COMMENT '节点id（对应引擎的任务id）', 
  f_parent_id VARCHAR(50) NULL COMMENT '加签经办父级id', 
  f_handle_time datetime(0) NULL COMMENT '处理时间', 
  f_handle_id VARCHAR(50) NULL COMMENT '处理人id', 
  f_handle_all LONGTEXT NULL COMMENT '全部处理人', 
  f_handle_status INT NULL COMMENT '处理状态', 
  f_handle_parameter LONGTEXT NULL COMMENT '处理参数', 
  f_start_handle_time datetime(0) NULL COMMENT '开始处理时间', 
  f_duedate datetime(0) NULL COMMENT '截止时间', 
  f_sign_time datetime(0) NULL COMMENT '签收时间', 
  f_status INT NULL COMMENT '状态', 
  f_instance_id VARCHAR(50) NULL COMMENT '流程引擎任务id', 
  f_engine_type INT NULL COMMENT '流程引擎类型;1.flowable,2,activity,3.canmda', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_draft_data LONGTEXT NULL COMMENT '草稿数据', 
  f_completion INT NULL COMMENT '是否完成', 
  f_is_processing INT NULL COMMENT '是否办理节点(0否 1是)',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='流程经办';

CREATE TABLE workflow_record (
  f_id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  f_task_id VARCHAR(50) NULL COMMENT '任务主键', 
  f_operator_id VARCHAR(50) NULL COMMENT '经办主键', 
  f_node_id VARCHAR(2000) NULL COMMENT '节点id', 
  f_node_code VARCHAR(2000) NULL COMMENT '节点编号', 
  f_node_name VARCHAR(2000) NULL COMMENT '节点名称', 
  f_handle_type INT NULL COMMENT '经办类型', 
  f_handle_id VARCHAR(50) NULL COMMENT '经办人员', 
  f_handle_time datetime(0) NULL COMMENT '经办时间', 
  f_handle_opinion VARCHAR(500) NULL COMMENT '经办理由', 
  f_handle_user_id VARCHAR(4000) NULL COMMENT '流转操作人', 
  f_sign_img LONGTEXT NULL COMMENT '签名图片', 
  f_file_list LONGTEXT NULL COMMENT '经办文件', 
  f_status INT NULL COMMENT '状态', 
  f_expand_field LONGTEXT NULL COMMENT '拓展字段', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='流程记录';

CREATE TABLE workflow_reject_data (
  f_id VARCHAR(50) NOT NULL COMMENT '主键', 
  f_task_json LONGTEXT NULL COMMENT '任务json', 
  f_operator_json LONGTEXT NULL COMMENT '经办json', 
  f_node_code VARCHAR(50) NULL COMMENT '节点编码', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_event_log_json LONGTEXT NULL COMMENT '外部json',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='冻结审批';

CREATE TABLE workflow_revoke (
  f_id VARCHAR(50) NOT NULL COMMENT '主键', 
  f_task_id VARCHAR(50) NULL COMMENT '任务主键', 
  f_revoke_task_id VARCHAR(50) NULL COMMENT '撤销任务主键', 
  f_form_data LONGTEXT NULL COMMENT '表单数据', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='流程撤销';

CREATE TABLE workflow_subtask_data (
  f_id VARCHAR(50) NOT NULL COMMENT '主键', 
  f_subtask_json LONGTEXT NULL COMMENT '子流程发起参数', 
  f_parent_id VARCHAR(50) NULL COMMENT '父流程id', 
  f_node_code VARCHAR(50) NULL COMMENT '节点编码', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='子流程发起参数(依次发起)';

CREATE TABLE workflow_task (
  f_id VARCHAR(50) NOT NULL COMMENT '主键', 
  f_en_code VARCHAR(200) NULL COMMENT '编号', 
  f_full_name VARCHAR(200) NULL COMMENT '标题', 
  f_flow_name VARCHAR(200) NULL COMMENT '流程名称', 
  f_flow_code VARCHAR(200) NULL COMMENT '流程编号', 
  f_flow_category VARCHAR(50) NULL COMMENT '流程分类', 
  f_status INT NULL COMMENT '状态', 
  f_flow_type INT NULL COMMENT '流程类型', 
  f_flow_version VARCHAR(50) NULL COMMENT '流程版本', 
  f_is_async INT NULL COMMENT '同步异步（0：同步，1：异步）', 
  f_sub_parameter VARCHAR(2000) NULL COMMENT '子流程参数', 
  f_parent_id VARCHAR(50) NULL COMMENT '父级实例id', 
  f_urgent INT NULL COMMENT '紧急程度', 
  f_template_id VARCHAR(50) NULL COMMENT '流程主键', 
  f_flow_id VARCHAR(50) NULL COMMENT '流程版本主键', 
  f_instance_id VARCHAR(255) NULL COMMENT '流程引擎实例id', 
  f_engine_type INT NULL COMMENT '流程引擎类型;1.flowable,2,activity,3.canmda', 
  f_delegate_user_id VARCHAR(50) NULL COMMENT '委托用户', 
  f_start_time datetime(0) NULL COMMENT '开始时间', 
  f_end_time datetime(0) NULL COMMENT '结束时间', 
  f_current_node_name VARCHAR(2000) NULL COMMENT '当前节点名称', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_engine_id VARCHAR(50) NULL COMMENT '流程引擎id', 
  f_current_node_code VARCHAR(2000) NULL COMMENT '当前节点编码', 
  f_reject_data_id VARCHAR(50) NULL COMMENT '冻结审批', 
  f_sub_code VARCHAR(50) NULL COMMENT '子流程节点编码', 
  f_global_parameter LONGTEXT NULL COMMENT '全局参数', 
  f_his_status INT NULL COMMENT '历史状态', 
  f_restore INT NULL COMMENT '是否能恢复（0：能，1：不能）', 
  f_is_file INT NULL COMMENT '是否归档（null：未配置，0：未归档，1：已归档）', 
  f_type INT NULL COMMENT '类型(0-功能 1-发起)', 
  f_free_code VARCHAR(255) NULL COMMENT '自由流程初始节点编码;',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='流程任务';

CREATE TABLE workflow_task_line (
  f_id VARCHAR(50) NOT NULL COMMENT '主键', 
  f_task_id VARCHAR(50) NULL COMMENT '任务主键', 
  f_line_key VARCHAR(50) NULL COMMENT '线的键', 
  f_line_value VARCHAR(50) NULL COMMENT '线的值', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='任务条件';

CREATE TABLE workflow_template (
  f_id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  f_flow_id VARCHAR(50) NULL COMMENT '流程主版本id', 
  f_version VARCHAR(50) NULL COMMENT '流程主版本', 
  f_en_code VARCHAR(200) NULL COMMENT '流程编码', 
  f_full_name VARCHAR(200) NULL COMMENT '流程名称', 
  f_type INT NULL COMMENT '流程类型', 
  f_category VARCHAR(50) NULL COMMENT '流程分类', 
  f_icon VARCHAR(250) NULL COMMENT '图标', 
  f_icon_background VARCHAR(50) NULL COMMENT '图标背景色', 
  f_configuration LONGTEXT NULL COMMENT '流程参数设置', 
  f_activiti_id VARCHAR(50) NULL COMMENT 'activiti部署id', 
  f_flowable_id VARCHAR(50) NULL COMMENT 'flowable部署id', 
  f_camunda_id VARCHAR(50) NULL COMMENT 'camunda部署id', 
  f_description VARCHAR(500) NULL COMMENT '描述或说明', 
  f_enabled_mark INT NULL COMMENT '有效标志(0-禁用，1-启用)', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_visible_type INT NULL COMMENT '流程权限（1全局  2权限）', 
  f_flow_config LONGTEXT NULL COMMENT '流程设置', 
  f_show_type INT NULL COMMENT '流程显示类型（0-全局 1-流程 2-菜单）', 
  f_status INT NULL COMMENT '状态(0.未上架,1.上架,2.下架-继续审批，3.下架-隐藏审批)', 
  f_system_id VARCHAR(50) NULL COMMENT '应用主建', 
  f_decision_type INT NULL COMMENT '决策类型',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='流程定义';

CREATE TABLE workflow_template_use_num (
  f_id VARCHAR(50) NOT NULL, 
  f_template_id VARCHAR(50) NOT NULL, 
  f_user_id VARCHAR(50) NOT NULL, 
  f_use_num INT NULL, 
  f_description VARCHAR(500) NULL COMMENT '描述或说明', 
  f_enabled_mark INT NULL COMMENT '有效标志(0-禁用，1-启用)', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='流程使用次数';

CREATE TABLE workflow_trigger_launchflow (
  f_id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  f_trigger_id VARCHAR(50) NULL COMMENT '触发主键', 
  f_task_id VARCHAR(50) NULL COMMENT '标准任务主键', 
  f_node_id VARCHAR(50) NULL COMMENT '节点id', 
  f_record_id VARCHAR(50) NULL COMMENT '记录id', 
  f_node_code VARCHAR(50) NULL COMMENT '节点编号', 
  f_node_name VARCHAR(50) NULL COMMENT '节点名称', 
  f_event_model LONGTEXT NULL COMMENT '任务流程事件模型', 
  f_extra_data LONGTEXT NULL COMMENT '扩展参数', 
  f_task_ids LONGTEXT NULL COMMENT '发起审批的任务id', 
  f_group_id VARCHAR(500) NULL COMMENT '分组id(标准流程使用)', 
  f_ratio INT NULL COMMENT '比例值', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='触发流程同步';

CREATE TABLE workflow_trigger_record (
  f_id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  f_trigger_id VARCHAR(50) NULL COMMENT '触发主键', 
  f_task_id VARCHAR(50) NULL COMMENT '标准任务主键', 
  f_node_id VARCHAR(50) NULL COMMENT '节点id', 
  f_node_code VARCHAR(50) NULL COMMENT '节点编号', 
  f_node_name VARCHAR(50) NULL COMMENT '节点名称', 
  f_start_time datetime(0) NULL COMMENT '开始时间', 
  f_end_time datetime(0) NULL COMMENT '结束时间', 
  f_status INT NULL COMMENT '状态（0-通过 1-异常）', 
  f_error_tip VARCHAR(500) NULL COMMENT '错误提示', 
  f_error_data LONGTEXT NULL COMMENT '错误数据', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id', 
  f_result_data LONGTEXT NULL COMMENT '决策结果',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='触发记录';

CREATE TABLE workflow_trigger_task (
  f_id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  f_full_name VARCHAR(50) NULL COMMENT '任务名称', 
  f_parent_time datetime(0) NULL COMMENT '重试任务开始时间', 
  f_parent_id VARCHAR(50) NULL COMMENT '重试任务主键id', 
  f_task_id VARCHAR(50) NULL COMMENT '标准任务主键', 
  f_node_code VARCHAR(50) NULL COMMENT '节点编码', 
  f_node_id VARCHAR(50) NULL COMMENT '节点id', 
  f_is_async INT NULL COMMENT '0-同步 1-异步', 
  f_start_time datetime(0) NULL COMMENT '开始时间', 
  f_flow_id VARCHAR(50) NULL COMMENT '模板id', 
  f_data LONGTEXT NULL COMMENT '数据', 
  f_data_id VARCHAR(50) NULL COMMENT '数据主键', 
  f_instance_id VARCHAR(50) NULL COMMENT '引擎主键', 
  f_engine_type INT NULL COMMENT '流程引擎类型;1.flowable,2,activity,3.canmda', 
  f_status INT NULL COMMENT '状态(0-进行中 1-通过 2-异常 3-终止)', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='触发任务';

CREATE TABLE workflow_version (
  f_id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  f_template_id VARCHAR(50) NULL COMMENT '流程定义主键', 
  f_flowable_id VARCHAR(50) NULL COMMENT 'flowable部署id', 
  f_activiti_id VARCHAR(50) NULL COMMENT 'activiti部署id', 
  f_camunda_id VARCHAR(50) NULL COMMENT 'camunda部署id', 
  f_version VARCHAR(50) NULL COMMENT '流程版本', 
  f_xml LONGTEXT NULL COMMENT '流程xml', 
  f_status INT NULL COMMENT '状态(0.设计,1.启用,2.历史)', 
  f_sort_code BIGINT NULL COMMENT '排序', 
  f_send_config_ids LONGTEXT NULL COMMENT '消息配置id', 
  f_creator_time datetime(0) NULL COMMENT '创建时间', 
  f_creator_user_id VARCHAR(50) NULL COMMENT '创建用户', 
  f_last_modify_time datetime(0) NULL COMMENT '修改时间', 
  f_last_modify_user_id VARCHAR(50) NULL COMMENT '修改用户', 
  f_delete_time datetime(0) NULL COMMENT '删除时间', 
  f_delete_user_id VARCHAR(50) NULL COMMENT '删除用户', 
  f_delete_mark INT NULL COMMENT '删除标志', 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL COMMENT '租户id',
   PRIMARY KEY (f_id, f_tenant_id)
) COMMENT='流程定义版本';

CREATE INDEX i_ba_foi ON base_authorize(f_object_id);

CREATE INDEX i_bp_foi ON base_position(f_organize_id);

CREATE INDEX i_brr_fri ON base_role_relation(f_role_id);

CREATE INDEX i_bsl_ft_frm_fru_fct ON base_sys_log(f_type, f_request_method, f_request_url, f_creator_time);

CREATE INDEX i_bss_fsi ON base_system_share(f_system_id);

CREATE INDEX i_bst_fui ON base_system_top(f_user_id);

CREATE INDEX i_bu_fa ON base_user(f_account);

CREATE INDEX i_bu_fmi ON base_user(f_manager_id);

CREATE INDEX i_bur_fui ON base_user_relation(f_user_id);

CREATE INDEX i_wlu_ftid ON workflow_launch_user(f_task_id);

CREATE INDEX i_wo_fni ON workflow_operator(f_node_id);

CREATE INDEX i_wr_fti ON workflow_record(f_task_id);

CREATE INDEX i_wtr_fti ON workflow_trigger_record(f_task_id);

CREATE INDEX ux_undo_log ON undo_log(xid, branch_id);

INSERT INTO base_action (f_en_code, f_description, f_full_name, f_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id, f_type, f_enabled_mark) select f_en_code, f_description, f_full_name, f_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id, f_type, f_enabled_mark from ${dbName}.base_action where f_tenant_id = '0';

INSERT INTO base_advanced_query_scheme (f_id, f_full_name, f_match_logic, f_condition_json, f_module_id, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_sort_code, f_tenant_id) select f_id, f_full_name, f_match_logic, f_condition_json, f_module_id, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_sort_code, f_tenant_id from ${dbName}.base_advanced_query_scheme where f_tenant_id = '0';

INSERT INTO base_ai (f_id, f_full_name, f_model, f_baseurl, f_credential, f_enabled_mark, f_sort_code, f_description, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) select f_id, f_full_name, f_model, f_baseurl, f_credential, f_enabled_mark, f_sort_code, f_description, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id from ${dbName}.base_ai where f_tenant_id = '0';

INSERT INTO base_ai_agent (f_id, f_version_id, f_full_name, f_icon, f_icon_background, f_type, f_state, f_description, f_sort_code, f_enabled_mark, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) select f_id, f_version_id, f_full_name, f_icon, f_icon_background, f_type, f_state, f_description, f_sort_code, f_enabled_mark, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id from ${dbName}.base_ai_agent where f_tenant_id = '0';

INSERT INTO base_ai_agent_chat (f_id, f_full_name, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) select f_id, f_full_name, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id from ${dbName}.base_ai_agent_chat where f_tenant_id = '0';

INSERT INTO base_ai_agent_history (f_id, f_chat_id, f_question_text, f_content, f_type, f_knowledge_json, f_mcp_json, f_tool_json, f_skills_json, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) select f_id, f_chat_id, f_question_text, f_content, f_type, f_knowledge_json, f_mcp_json, f_tool_json, f_skills_json, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id from ${dbName}.base_ai_agent_history where f_tenant_id = '0';

INSERT INTO base_ai_agent_prompt (f_id, f_full_name, f_call_word, f_type, f_description, f_sort_code, f_enabled_mark, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) select f_id, f_full_name, f_call_word, f_type, f_description, f_sort_code, f_enabled_mark, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id from ${dbName}.base_ai_agent_prompt where f_tenant_id = '0';

INSERT INTO base_ai_agent_version (f_id, f_model_id, f_agent_id, f_version, f_config_json, f_chart_json, f_knowledge_json, f_skill_json, f_call_word, f_status, f_description, f_sort_code, f_enabled_mark, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) select f_id, f_model_id, f_agent_id, f_version, f_config_json, f_chart_json, f_knowledge_json, f_skill_json, f_call_word, f_status, f_description, f_sort_code, f_enabled_mark, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id from ${dbName}.base_ai_agent_version where f_tenant_id = '0';

INSERT INTO base_ai_chat (f_id, f_full_name, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) select f_id, f_full_name, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id from ${dbName}.base_ai_chat where f_tenant_id = '0';

INSERT INTO base_ai_default_model (f_id, f_model_id, f_supplier_id, f_full_name, f_tag_code, f_code, f_config_json, f_type, f_icon, f_description, f_sort_code, f_enabled_mark, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) select f_id, f_model_id, f_supplier_id, f_full_name, f_tag_code, f_code, f_config_json, f_type, f_icon, f_description, f_sort_code, f_enabled_mark, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id from ${dbName}.base_ai_default_model where f_tenant_id = '0';

INSERT INTO base_ai_document (f_id, f_knowledge_id, f_full_name, f_file_size, f_file_path, f_url, f_num, f_way, f_way_json, f_type, f_state, f_sort_code, f_enabled_mark, f_description, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) select f_id, f_knowledge_id, f_full_name, f_file_size, f_file_path, f_url, f_num, f_way, f_way_json, f_type, f_state, f_sort_code, f_enabled_mark, f_description, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id from ${dbName}.base_ai_document where f_tenant_id = '0';

INSERT INTO base_ai_history (f_id, f_chat_id, f_question_text, f_content, f_type, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) select f_id, f_chat_id, f_question_text, f_content, f_type, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id from ${dbName}.base_ai_history where f_tenant_id = '0';

INSERT INTO base_ai_knowledge (f_id, f_model_id, f_supplier_id, f_full_name, f_icon, f_icon_background, f_way, f_way_json, f_enabled_mark, f_description, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) select f_id, f_model_id, f_supplier_id, f_full_name, f_icon, f_icon_background, f_way, f_way_json, f_enabled_mark, f_description, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id from ${dbName}.base_ai_knowledge where f_tenant_id = '0';

INSERT INTO base_ai_mcp (f_id, f_full_name, f_icon, f_mcp_type, f_mcp_json, f_state, f_num, f_description, f_sort_code, f_enabled_mark, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) select f_id, f_full_name, f_icon, f_mcp_type, f_mcp_json, f_state, f_num, f_description, f_sort_code, f_enabled_mark, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id from ${dbName}.base_ai_mcp where f_tenant_id = '0';

INSERT INTO base_ai_mcp_tool (f_id, f_mcp_id, f_full_name, f_en_code, f_tool_json, f_description, f_sort_code, f_enabled_mark, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) select f_id, f_mcp_id, f_full_name, f_en_code, f_tool_json, f_description, f_sort_code, f_enabled_mark, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id from ${dbName}.base_ai_mcp_tool where f_tenant_id = '0';

INSERT INTO base_ai_model (f_id, f_supplier_id, f_full_name, f_model, f_type, f_vector_table_name, f_enabled_mark, f_sort_code, f_description, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) select f_id, f_supplier_id, f_full_name, f_model, f_type, f_vector_table_name, f_enabled_mark, f_sort_code, f_description, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id from ${dbName}.base_ai_model where f_tenant_id = '0';

INSERT INTO base_ai_serve (f_id, f_agent_id, f_en_code, f_full_name, f_type, f_description, f_sort_code, f_enabled_mark, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) select f_id, f_agent_id, f_en_code, f_full_name, f_type, f_description, f_sort_code, f_enabled_mark, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id from ${dbName}.base_ai_serve where f_tenant_id = '0';

INSERT INTO base_ai_skills (f_id, f_full_name, f_icon, f_en_code, f_skills_json, f_description, f_sort_code, f_enabled_mark, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) select f_id, f_full_name, f_icon, f_en_code, f_skills_json, f_description, f_sort_code, f_enabled_mark, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id from ${dbName}.base_ai_skills where f_tenant_id = '0';

INSERT INTO base_ai_supplier (f_id, f_en_code, f_full_name, f_url, f_credential, f_icon, f_background_color, f_enabled_mark, f_sort_code, f_description, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) select f_id, f_en_code, f_full_name, f_url, f_credential, f_icon, f_background_color, f_enabled_mark, f_sort_code, f_description, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id from ${dbName}.base_ai_supplier where f_tenant_id = '0';

INSERT INTO base_ai_tool (f_id, f_full_name, f_icon, f_en_code, f_tool_json, f_description, f_sort_code, f_enabled_mark, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) select f_id, f_full_name, f_icon, f_en_code, f_tool_json, f_description, f_sort_code, f_enabled_mark, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id from ${dbName}.base_ai_tool where f_tenant_id = '0';

INSERT INTO base_app_data (f_id, f_object_type, f_object_id, f_object_data, f_description, f_enabled_mark, f_system_id, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_sort_code, f_tenant_id) select f_id, f_object_type, f_object_id, f_object_data, f_description, f_enabled_mark, f_system_id, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_sort_code, f_tenant_id from ${dbName}.base_app_data where f_tenant_id = '0';

INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id, f_org_id) select f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id, f_org_id from ${dbName}.base_authorize where f_tenant_id = '0';

INSERT INTO base_bill_num (f_id, f_rule_id, f_visual_id, f_flow_id, f_rule_config, f_date_value, f_num, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) select f_id, f_rule_id, f_visual_id, f_flow_id, f_rule_config, f_date_value, f_num, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id from ${dbName}.base_bill_num where f_tenant_id = '0';

INSERT INTO base_bill_rule (f_id, f_full_name, f_en_code, f_prefix, f_date_format, f_digit, f_start_number, f_example, f_this_number, f_output_number, f_description, f_enabled_mark, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id, f_type, f_random_digit, f_random_type, f_suffix) select f_id, f_full_name, f_en_code, f_prefix, f_date_format, f_digit, f_start_number, f_example, f_this_number, f_output_number, f_description, f_enabled_mark, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id, f_type, f_random_digit, f_random_type, f_suffix from ${dbName}.base_bill_rule where f_tenant_id = '0';

INSERT INTO base_business_category (f_id, f_full_name, f_parent_id, f_en_code, f_enabled_mark, f_type, f_sort_code, f_description, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) select f_id, f_full_name, f_parent_id, f_en_code, f_enabled_mark, f_type, f_sort_code, f_description, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id from ${dbName}.base_business_category where f_tenant_id = '0';

INSERT INTO base_code_num (f_id, f_type, f_date_value, f_num, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) select f_id, f_type, f_date_value, f_num, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id from ${dbName}.base_code_num where f_tenant_id = '0';

INSERT INTO base_columns_purview (f_id, f_field_list, f_module_id, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) select f_id, f_field_list, f_module_id, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id from ${dbName}.base_columns_purview where f_tenant_id = '0';

INSERT INTO base_common_fields (f_id, f_category, f_type, f_field_name, f_data_type, f_data_length, f_allow_null, f_allow_delete, f_field, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) select f_id, f_category, f_type, f_field_name, f_data_type, f_data_length, f_allow_null, f_allow_delete, f_field, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id from ${dbName}.base_common_fields where f_tenant_id = '0';

INSERT INTO base_common_variate (f_id, f_field, f_description, f_value, f_expression, f_type, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) select f_id, f_field, f_description, f_value, f_expression, f_type, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id from ${dbName}.base_common_variate where f_tenant_id = '0';

INSERT INTO base_common_words (f_id, f_system_ids, f_common_words_text, f_common_words_type, f_sort_code, f_enabled_mark, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id, f_uses_num) select f_id, f_system_ids, f_common_words_text, f_common_words_type, f_sort_code, f_enabled_mark, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id, f_uses_num from ${dbName}.base_common_words where f_tenant_id = '0';

INSERT INTO base_data_base (f_id, f_full_name, f_icon, f_db_type, f_db_drive, f_db_url, f_type, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) select f_id, f_full_name, f_icon, f_db_type, f_db_drive, f_db_url, f_type, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id from ${dbName}.base_data_base where f_tenant_id = '0';

INSERT INTO base_data_interface (f_id, f_full_name, f_en_code, f_category, f_has_page, f_is_postposition, f_data_config_json, f_data_count_json, f_data_echo_json, f_data_exception_json, f_data_js_json, f_parameter_json, f_field_json, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id, f_type, f_action) select f_id, f_full_name, f_en_code, f_category, f_has_page, f_is_postposition, f_data_config_json, f_data_count_json, f_data_echo_json, f_data_exception_json, f_data_js_json, f_parameter_json, f_field_json, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id, f_type, f_action from ${dbName}.base_data_interface where f_tenant_id = '0';

INSERT INTO base_data_interface_log (f_id, f_invok_time, f_user_id, f_invok_ip, f_invok_device, f_invok_type, f_invok_waste_time, f_oauth_app_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id, f_full_name, f_en_code, f_invok_url) select f_id, f_invok_time, f_user_id, f_invok_ip, f_invok_device, f_invok_type, f_invok_waste_time, f_oauth_app_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id, f_full_name, f_en_code, f_invok_url from ${dbName}.base_data_interface_log where f_tenant_id = '0';

INSERT INTO base_data_interface_oauth (f_id, f_app_id, f_app_name, f_verify_signature, f_useful_life, f_white_list, f_black_list, f_data_interface_ids, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_enabled_mark, f_description, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) select f_id, f_app_id, f_app_name, f_verify_signature, f_useful_life, f_white_list, f_black_list, f_data_interface_ids, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_enabled_mark, f_description, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id from ${dbName}.base_data_interface_oauth where f_tenant_id = '0';

INSERT INTO base_data_interface_user (f_id, f_user_id, f_user_key, f_oauth_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) select f_id, f_user_id, f_user_key, f_oauth_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id from ${dbName}.base_data_interface_user where f_tenant_id = '0';

INSERT INTO base_data_interface_variate (f_id, f_interface_id, f_full_name, f_expression, f_value, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id, f_field) select f_id, f_interface_id, f_full_name, f_expression, f_value, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id, f_field from ${dbName}.base_data_interface_variate where f_tenant_id = '0';

INSERT INTO base_data_set (f_id, f_object_type, f_full_name, f_data_config_json, f_parameter_json, f_field_json, f_sort_code, f_description, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id, f_type, f_en_code, f_category, f_action, f_return_type, f_variate_out, f_has_page, f_data_echo_json, f_data_exception_json, f_data_js_json, f_enabled_mark) select f_id, f_object_type, f_full_name, f_data_config_json, f_parameter_json, f_field_json, f_sort_code, f_description, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id, f_type, f_en_code, f_category, f_action, f_return_type, f_variate_out, f_has_page, f_data_echo_json, f_data_exception_json, f_data_js_json, f_enabled_mark from ${dbName}.base_data_set where f_tenant_id = '0';

INSERT INTO base_data_set_relation (f_id, f_interface_id, f_object_id, f_object_type, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) select f_id, f_interface_id, f_object_id, f_object_type, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id from ${dbName}.base_data_set_relation where f_tenant_id = '0';

INSERT INTO base_data_type (f_id, f_full_name, f_en_code, f_kingcmaioa_key, f_type, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) select f_id, f_full_name, f_en_code, f_kingcmaioa_key, f_type, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id from ${dbName}.base_data_type where f_tenant_id = '0';

INSERT INTO base_data_type_mapping (f_id, f_kingcmaioa_key, f_type_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) select f_id, f_kingcmaioa_key, f_type_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id from ${dbName}.base_data_type_mapping where f_tenant_id = '0';

INSERT INTO base_data_type_relation (f_id, f_base_id, f_en_code, f_type_id, f_type, f_length_default, f_length_max, f_length_min, f_precision_default, f_precision_max, f_precision_min, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) select f_id, f_base_id, f_en_code, f_type_id, f_type, f_length_default, f_length_max, f_length_min, f_precision_default, f_precision_max, f_precision_min, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id from ${dbName}.base_data_type_relation where f_tenant_id = '0';

INSERT INTO base_db_link (f_id, f_full_name, f_db_type, f_host, f_port, f_user_name, f_password, f_service_name, f_description, f_db_schema, f_table_space, f_oracle_param, f_oracle_extend, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) select f_id, f_full_name, f_db_type, f_host, f_port, f_user_name, f_password, f_service_name, f_description, f_db_schema, f_table_space, f_oracle_param, f_oracle_extend, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id from ${dbName}.base_db_link where f_tenant_id = '0';

INSERT INTO base_dictionary_data (f_id, f_parent_id, f_full_name, f_en_code, f_simple_spelling, f_is_default, f_description, f_enabled_mark, f_dictionary_type_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) select f_id, f_parent_id, f_full_name, f_en_code, f_simple_spelling, f_is_default, f_description, f_enabled_mark, f_dictionary_type_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id from ${dbName}.base_dictionary_data where f_tenant_id = '0';

INSERT INTO base_dictionary_type (f_id, f_parent_id, f_full_name, f_en_code, f_is_tree, f_type, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) select f_id, f_parent_id, f_full_name, f_en_code, f_is_tree, f_type, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id from ${dbName}.base_dictionary_type where f_tenant_id = '0';

INSERT INTO base_file (f_id, f_file_version, f_file_name, f_type, f_url, f_old_file_version_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) select f_id, f_file_version, f_file_name, f_type, f_url, f_old_file_version_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id from ${dbName}.base_file where f_tenant_id = '0';

INSERT INTO base_group (f_id, f_full_name, f_en_code, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) select f_id, f_full_name, f_en_code, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id from ${dbName}.base_group where f_tenant_id = '0';

INSERT INTO base_im_content (f_id, f_send_user_id, f_send_time, f_receive_user_id, f_receive_time, f_content, f_content_type, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) select f_id, f_send_user_id, f_send_time, f_receive_user_id, f_receive_time, f_content, f_content_type, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id from ${dbName}.base_im_content where f_tenant_id = '0';

INSERT INTO base_im_reply (f_id, f_user_id, f_receive_user_id, f_receive_time, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) select f_id, f_user_id, f_receive_user_id, f_receive_time, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id from ${dbName}.base_im_reply where f_tenant_id = '0';

INSERT INTO base_integrate (f_id, f_full_name, f_en_code, f_template_json, f_trigger_type, f_result_type, f_type, f_form_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) select f_id, f_full_name, f_en_code, f_template_json, f_trigger_type, f_result_type, f_type, f_form_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id from ${dbName}.base_integrate where f_tenant_id = '0';

INSERT INTO base_integrate_node (f_id, f_task_id, f_form_id, f_node_type, f_start_time, f_end_time, f_error_msg, f_node_code, f_node_name, f_node_next, f_result_type, f_node_property_json, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id, f_description, f_parent_id, f_is_retry) select f_id, f_task_id, f_form_id, f_node_type, f_start_time, f_end_time, f_error_msg, f_node_code, f_node_name, f_node_next, f_result_type, f_node_property_json, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id, f_description, f_parent_id, f_is_retry from ${dbName}.base_integrate_node where f_tenant_id = '0';

INSERT INTO base_integrate_queue (f_id, f_full_name, f_integrate_id, f_execution_time, f_state, f_enabled_mark, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id, f_description, f_sort_code) select f_id, f_full_name, f_integrate_id, f_execution_time, f_state, f_enabled_mark, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id, f_description, f_sort_code from ${dbName}.base_integrate_queue where f_tenant_id = '0';

INSERT INTO base_integrate_task (f_id, f_process_id, f_parent_time, f_parent_id, f_execution_time, f_template_json, f_data, f_data_id, f_type, f_integrate_id, f_result_type, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) select f_id, f_process_id, f_parent_time, f_parent_id, f_execution_time, f_template_json, f_data, f_data_id, f_type, f_integrate_id, f_result_type, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id from ${dbName}.base_integrate_task where f_tenant_id = '0';

INSERT INTO base_intg_supplier (f_id, f_category, f_full_name, f_en_code, f_secret_id, f_secret_key, f_sort_code, f_description, f_enabled_mark, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) select f_id, f_category, f_full_name, f_en_code, f_secret_id, f_secret_key, f_sort_code, f_description, f_enabled_mark, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id from ${dbName}.base_intg_supplier where f_tenant_id = '0';

INSERT INTO base_intg_supplier_tpl (f_id, f_full_name, f_en_code, f_message_type, f_supplier_id, f_content, f_sms_signature, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) select f_id, f_full_name, f_en_code, f_message_type, f_supplier_id, f_content, f_sms_signature, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id from ${dbName}.base_intg_supplier_tpl where f_tenant_id = '0';

INSERT INTO base_language (f_id, f_group_id, f_en_code, f_full_name, f_language, f_type, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) select f_id, f_group_id, f_en_code, f_full_name, f_language, f_type, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id from ${dbName}.base_language where f_tenant_id = '0';

INSERT INTO base_message (f_id, f_type, f_title, f_flow_type, f_user_id, f_is_read, f_read_time, f_read_count, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id, f_body_text, f_category, f_monitor_id) select f_id, f_type, f_title, f_flow_type, f_user_id, f_is_read, f_read_time, f_read_count, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id, f_body_text, f_category, f_monitor_id from ${dbName}.base_message where f_tenant_id = '0';

INSERT INTO base_module (f_id, f_parent_id, f_type, f_full_name, f_en_code, f_category, f_url_address, f_icon, f_link_target, f_is_button_authorize, f_is_column_authorize, f_is_data_authorize, f_is_form_authorize, f_module_id, f_system_id, f_property_json, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id, f_page_address, f_no_show) select f_id, f_parent_id, f_type, f_full_name, f_en_code, f_category, f_url_address, f_icon, f_link_target, f_is_button_authorize, f_is_column_authorize, f_is_data_authorize, f_is_form_authorize, f_module_id, f_system_id, f_property_json, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id, f_page_address, f_no_show from ${dbName}.base_module where f_tenant_id = '0';

INSERT INTO base_module_authorize (f_id, f_full_name, f_en_code, f_type, f_condition_symbol, f_condition_text, f_property_json, f_module_id, f_field_rule, f_child_table_key, f_bind_table, f_format, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) select f_id, f_full_name, f_en_code, f_type, f_condition_symbol, f_condition_text, f_property_json, f_module_id, f_field_rule, f_child_table_key, f_bind_table, f_format, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id from ${dbName}.base_module_authorize where f_tenant_id = '0';

INSERT INTO base_module_button (f_id, f_parent_id, f_full_name, f_en_code, f_icon, f_url_address, f_property_json, f_module_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) select f_id, f_parent_id, f_full_name, f_en_code, f_icon, f_url_address, f_property_json, f_module_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id from ${dbName}.base_module_button where f_tenant_id = '0';

INSERT INTO base_module_column (f_id, f_parent_id, f_full_name, f_en_code, f_bind_table, f_bind_table_name, f_property_json, f_module_id, f_field_rule, f_child_table_key, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) select f_id, f_parent_id, f_full_name, f_en_code, f_bind_table, f_bind_table_name, f_property_json, f_module_id, f_field_rule, f_child_table_key, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id from ${dbName}.base_module_column where f_tenant_id = '0';

INSERT INTO base_module_data (f_id, f_module_type, f_module_id, f_description, f_enabled_mark, f_system_id, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_sort_code, f_tenant_id) select f_id, f_module_type, f_module_id, f_description, f_enabled_mark, f_system_id, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_sort_code, f_tenant_id from ${dbName}.base_module_data where f_tenant_id = '0';

INSERT INTO base_module_form (f_id, f_parent_id, f_full_name, f_en_code, f_property_json, f_module_id, f_field_rule, f_child_table_key, f_bind_table, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) select f_id, f_parent_id, f_full_name, f_en_code, f_property_json, f_module_id, f_field_rule, f_child_table_key, f_bind_table, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id from ${dbName}.base_module_form where f_tenant_id = '0';

INSERT INTO base_module_link (f_id, f_link_id, f_link_tables, f_module_id, f_type, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) select f_id, f_link_id, f_link_tables, f_module_id, f_type, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id from ${dbName}.base_module_link where f_tenant_id = '0';

INSERT INTO base_module_scheme (f_id, f_en_code, f_full_name, f_condition_json, f_condition_text, f_description, f_module_id, f_all_data, f_enabled_mark, f_sort_code, f_match_logic, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) select f_id, f_en_code, f_full_name, f_condition_json, f_condition_text, f_description, f_module_id, f_all_data, f_enabled_mark, f_sort_code, f_match_logic, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id from ${dbName}.base_module_scheme where f_tenant_id = '0';

INSERT INTO base_module_use_num (f_id, f_user_id, f_module_id, f_use_num, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id, f_system_code) select f_id, f_user_id, f_module_id, f_use_num, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id, f_system_code from ${dbName}.base_module_use_num where f_tenant_id = '0';

INSERT INTO base_msg_account (f_id, f_category, f_full_name, f_en_code, f_end_point, f_supplier_id, f_address_name, f_smtp_server, f_smtp_port, f_ssl_link, f_smtp_user, f_smtp_password, f_message_type, f_token, f_aes_key, f_region, f_sdk_app_id, f_webhook_address, f_approve_type, f_sort_code, f_description, f_enabled_mark, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id, f_is_default, f_sms_signature) select f_id, f_category, f_full_name, f_en_code, f_end_point, f_supplier_id, f_address_name, f_smtp_server, f_smtp_port, f_ssl_link, f_smtp_user, f_smtp_password, f_message_type, f_token, f_aes_key, f_region, f_sdk_app_id, f_webhook_address, f_approve_type, f_sort_code, f_description, f_enabled_mark, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id, f_is_default, f_sms_signature from ${dbName}.base_msg_account where f_tenant_id = '0';

INSERT INTO base_msg_monitor (f_id, f_message_type, f_category, f_send_time, f_title, f_send_type, f_status, f_retry_json, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) select f_id, f_message_type, f_category, f_send_time, f_title, f_send_type, f_status, f_retry_json, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id from ${dbName}.base_msg_monitor where f_tenant_id = '0';

INSERT INTO base_msg_receive (f_id, f_type, f_category, f_config_json, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) select f_id, f_type, f_category, f_config_json, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id from ${dbName}.base_msg_receive where f_tenant_id = '0';

INSERT INTO base_msg_record (f_id, f_monitor_id, f_status, f_send_time, f_receive_user, f_description, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) select f_id, f_monitor_id, f_status, f_send_time, f_receive_user, f_description, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id from ${dbName}.base_msg_record where f_tenant_id = '0';

INSERT INTO base_msg_send (f_id, f_full_name, f_en_code, f_template_type, f_category, f_send_type, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) select f_id, f_full_name, f_en_code, f_template_type, f_category, f_send_type, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id from ${dbName}.base_msg_send where f_tenant_id = '0';

INSERT INTO base_msg_send_template (f_id, f_send_config_id, f_message_type, f_template_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) select f_id, f_send_config_id, f_message_type, f_template_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id from ${dbName}.base_msg_send_template where f_tenant_id = '0';

INSERT INTO base_msg_sensitive (f_id, f_sensitive_word, f_replace_text, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id, f_description) select f_id, f_sensitive_word, f_replace_text, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id, f_description from ${dbName}.base_msg_sensitive where f_tenant_id = '0';

INSERT INTO base_msg_short_link (f_id, f_short_link, f_real_pc_link, f_real_app_link, f_body_text, f_is_used, f_click_num, f_unable_num, f_unable_time, f_user_id, f_enabled_mark, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id, f_sort_code) select f_id, f_short_link, f_real_pc_link, f_real_app_link, f_body_text, f_is_used, f_click_num, f_unable_num, f_unable_time, f_user_id, f_enabled_mark, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id, f_sort_code from ${dbName}.base_msg_short_link where f_tenant_id = '0';

INSERT INTO base_msg_sms_field (f_id, f_template_id, f_field_id, f_sms_field, f_field, f_is_title, f_enabled_mark, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_sort_code, f_tenant_id) select f_id, f_template_id, f_field_id, f_sms_field, f_field, f_is_title, f_enabled_mark, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_sort_code, f_tenant_id from ${dbName}.base_msg_sms_field where f_tenant_id = '0';

INSERT INTO base_msg_template (f_id, f_full_name, f_en_code, f_template_type, f_category, f_message_type, f_wx_skip, f_xcx_app_id, f_title, f_content, f_template_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id, f_email_type) select f_id, f_full_name, f_en_code, f_template_type, f_category, f_message_type, f_wx_skip, f_xcx_app_id, f_title, f_content, f_template_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id, f_email_type from ${dbName}.base_msg_template where f_tenant_id = '0';

INSERT INTO base_msg_template_param (f_id, f_template_id, f_field, f_field_name, f_enabled_mark, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_sort_code, f_tenant_id) select f_id, f_template_id, f_field, f_field_name, f_enabled_mark, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_sort_code, f_tenant_id from ${dbName}.base_msg_template_param where f_tenant_id = '0';

INSERT INTO base_msg_variable (f_id, f_template_id, f_field_id, f_variable, f_field, f_is_title, f_enabled_mark, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_sort_code, f_tenant_id) select f_id, f_template_id, f_field_id, f_variable, f_field, f_is_title, f_enabled_mark, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_sort_code, f_tenant_id from ${dbName}.base_msg_variable where f_tenant_id = '0';

INSERT INTO base_msg_wechat_user (f_id, f_gzh_id, f_user_id, f_open_id, f_close_mark, f_enabled_mark, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id, f_sort_code) select f_id, f_gzh_id, f_user_id, f_open_id, f_close_mark, f_enabled_mark, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id, f_sort_code from ${dbName}.base_msg_wechat_user where f_tenant_id = '0';

INSERT INTO base_notice (f_id, f_title, f_body_text, f_to_user_ids, f_cover_image, f_files, f_expiration_time, f_category, f_type, f_send_config_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id, f_reply_type, f_send_time) select f_id, f_title, f_body_text, f_to_user_ids, f_cover_image, f_files, f_expiration_time, f_category, f_type, f_send_config_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id, f_reply_type, f_send_time from ${dbName}.base_notice where f_tenant_id = '0';

INSERT INTO base_organize (f_id, f_parent_id, f_category, f_en_code, f_full_name, f_manager_id, f_property_json, f_organize_id_tree, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id, f_duty_position, f_org_name_tree) select f_id, f_parent_id, f_category, f_en_code, f_full_name, f_manager_id, f_property_json, f_organize_id_tree, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id, f_duty_position, f_org_name_tree from ${dbName}.base_organize where f_tenant_id = '0';

INSERT INTO base_organize_administrator (f_id, f_user_id, f_organize_id, f_organize_type, f_this_layer_add, f_this_layer_edit, f_this_layer_delete, f_sub_layer_add, f_sub_layer_edit, f_sub_layer_delete, f_this_layer_select, f_sub_layer_select, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id, f_manager_group) select f_id, f_user_id, f_organize_id, f_organize_type, f_this_layer_add, f_this_layer_edit, f_this_layer_delete, f_sub_layer_add, f_sub_layer_edit, f_sub_layer_delete, f_this_layer_select, f_sub_layer_select, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id, f_manager_group from ${dbName}.base_organize_administrator where f_tenant_id = '0';

INSERT INTO base_permission_group (f_id, f_full_name, f_en_code, f_permission_member, f_sort_code, f_description, f_enabled_mark, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_mark, f_delete_time, f_delete_user_id, f_tenant_id, f_type) select f_id, f_full_name, f_en_code, f_permission_member, f_sort_code, f_description, f_enabled_mark, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_mark, f_delete_time, f_delete_user_id, f_tenant_id, f_type from ${dbName}.base_permission_group where f_tenant_id = '0';

INSERT INTO base_portal (f_id, f_full_name, f_en_code, f_category, f_type, f_state, f_custom_url, f_link_type, f_enabled_lock, f_platform, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id, f_platform_release, f_system_id) select f_id, f_full_name, f_en_code, f_category, f_type, f_state, f_custom_url, f_link_type, f_enabled_lock, f_platform, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id, f_platform_release, f_system_id from ${dbName}.base_portal where f_tenant_id = '0';

INSERT INTO base_portal_data (f_id, f_portal_id, f_platform, f_form_data, f_system_id, f_type, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) select f_id, f_portal_id, f_platform, f_form_data, f_system_id, f_type, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id from ${dbName}.base_portal_data where f_tenant_id = '0';

INSERT INTO base_portal_manage (f_id, f_portal_id, f_system_id, f_platform, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) select f_id, f_portal_id, f_system_id, f_platform, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id from ${dbName}.base_portal_manage where f_tenant_id = '0';

INSERT INTO base_position (f_id, f_full_name, f_en_code, f_type, f_property_json, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_organize_id, f_tenant_id, f_parent_id, f_duty_user, f_position_id_tree, f_is_condition, f_condition_json, f_default_mark) select f_id, f_full_name, f_en_code, f_type, f_property_json, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_organize_id, f_tenant_id, f_parent_id, f_duty_user, f_position_id_tree, f_is_condition, f_condition_json, f_default_mark from ${dbName}.base_position where f_tenant_id = '0';

INSERT INTO base_print_log (f_id, f_print_num, f_print_title, f_print_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) select f_id, f_print_num, f_print_title, f_print_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id from ${dbName}.base_print_log where f_tenant_id = '0';

INSERT INTO base_print_template (f_id, f_full_name, f_en_code, f_category, f_description, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id, f_state, f_common_use, f_visible_type, f_icon, f_icon_background, f_system_id) select f_id, f_full_name, f_en_code, f_category, f_description, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id, f_state, f_common_use, f_visible_type, f_icon, f_icon_background, f_system_id from ${dbName}.base_print_template where f_tenant_id = '0';

INSERT INTO base_print_version (f_id, f_template_id, f_state, f_version, f_print_template, f_sort_code, f_description, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id, f_convert_config, f_global_config, f_query_list) select f_id, f_template_id, f_state, f_version, f_print_template, f_sort_code, f_description, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id, f_convert_config, f_global_config, f_query_list from ${dbName}.base_print_version where f_tenant_id = '0';

INSERT INTO base_province (f_id, f_parent_id, f_en_code, f_full_name, f_quick_query, f_type, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) select f_id, f_parent_id, f_en_code, f_full_name, f_quick_query, f_type, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id from ${dbName}.base_province where f_tenant_id = '0';

INSERT INTO base_province_atlas (f_id, f_parent_id, f_en_code, f_full_name, f_quick_query, f_type, f_division_code, f_atlas_center, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) select f_id, f_parent_id, f_en_code, f_full_name, f_quick_query, f_type, f_division_code, f_atlas_center, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id from ${dbName}.base_province_atlas where f_tenant_id = '0';

INSERT INTO base_role (f_id, f_full_name, f_en_code, f_type, f_property_json, f_global_mark, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id, f_is_condition, f_condition_json) select f_id, f_full_name, f_en_code, f_type, f_property_json, f_global_mark, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id, f_is_condition, f_condition_json from ${dbName}.base_role where f_tenant_id = '0';

INSERT INTO base_role_relation (f_id, f_role_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) select f_id, f_role_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id from ${dbName}.base_role_relation where f_tenant_id = '0';

INSERT INTO base_schedule (f_id, f_category, f_urgent, f_title, f_content, f_all_day, f_start_day, f_start_time, f_end_day, f_end_time, f_duration, f_color, f_reminder_time, f_reminder_type, f_send_config_id, f_send_config_name, f_repetition, f_repeat_time, f_push_time, f_group_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id, f_files) select f_id, f_category, f_urgent, f_title, f_content, f_all_day, f_start_day, f_start_time, f_end_day, f_end_time, f_duration, f_color, f_reminder_time, f_reminder_type, f_send_config_id, f_send_config_name, f_repetition, f_repeat_time, f_push_time, f_group_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id, f_files from ${dbName}.base_schedule where f_tenant_id = '0';

INSERT INTO base_schedule_log (f_id, f_category, f_urgent, f_title, f_content, f_all_day, f_start_day, f_start_time, f_end_day, f_end_time, f_duration, f_color, f_reminder_time, f_reminder_type, f_send_config_id, f_send_config_name, f_repetition, f_repeat_time, f_push_time, f_group_id, f_user_id, f_schedule_id, f_operation_type, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) select f_id, f_category, f_urgent, f_title, f_content, f_all_day, f_start_day, f_start_time, f_end_day, f_end_time, f_duration, f_color, f_reminder_time, f_reminder_type, f_send_config_id, f_send_config_name, f_repetition, f_repeat_time, f_push_time, f_group_id, f_user_id, f_schedule_id, f_operation_type, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id from ${dbName}.base_schedule_log where f_tenant_id = '0';

INSERT INTO base_schedule_user (f_id, f_schedule_id, f_to_user_id, f_type, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) select f_id, f_schedule_id, f_to_user_id, f_type, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id from ${dbName}.base_schedule_user where f_tenant_id = '0';

INSERT INTO base_sign_img (f_id, f_sign_img, f_is_default, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) select f_id, f_sign_img, f_is_default, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id from ${dbName}.base_sign_img where f_tenant_id = '0';

INSERT INTO base_signature (f_id, f_full_name, f_en_code, f_icon, f_enabled_mark, f_sort_code, f_description, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) select f_id, f_full_name, f_en_code, f_icon, f_enabled_mark, f_sort_code, f_description, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id from ${dbName}.base_signature where f_tenant_id = '0';

INSERT INTO base_signature_user (f_id, f_signature_id, f_user_id, f_enabled_mark, f_sort_code, f_description, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) select f_id, f_signature_id, f_user_id, f_enabled_mark, f_sort_code, f_description, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id from ${dbName}.base_signature_user where f_tenant_id = '0';

INSERT INTO base_socials_users (f_id, f_user_id, f_social_type, f_social_id, f_social_name, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) select f_id, f_user_id, f_social_type, f_social_id, f_social_name, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id from ${dbName}.base_socials_users where f_tenant_id = '0';

INSERT INTO base_standing (f_id, f_full_name, f_en_code, f_is_system, f_sort_code, f_description, f_enabled_mark, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_mark, f_delete_time, f_delete_user_id, f_tenant_id) select f_id, f_full_name, f_en_code, f_is_system, f_sort_code, f_description, f_enabled_mark, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_mark, f_delete_time, f_delete_user_id, f_tenant_id from ${dbName}.base_standing where f_tenant_id = '0';

INSERT INTO base_syn_third_info (f_id, f_third_type, f_data_type, f_sys_obj_id, f_third_obj_id, f_third_name, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) select f_id, f_third_type, f_data_type, f_sys_obj_id, f_third_obj_id, f_third_name, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id from ${dbName}.base_syn_third_info where f_tenant_id = '0';

INSERT INTO base_sys_config (f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) select f_id, f_full_name, f_key, f_value, f_category, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id from ${dbName}.base_sys_config where f_tenant_id = '0';

INSERT INTO base_sys_log (f_id, f_user_id, f_user_name, f_type, f_level, f_ip_address, f_ip_address_name, f_request_url, f_request_method, f_request_duration, f_json, f_plat_form, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_module_id, f_module_name, f_object_id, f_description, f_sort_code, f_creator_time, f_tenant_id, f_browser, f_request_param, f_request_target, f_login_mark, f_login_type) select f_id, f_user_id, f_user_name, f_type, f_level, f_ip_address, f_ip_address_name, f_request_url, f_request_method, f_request_duration, f_json, f_plat_form, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_module_id, f_module_name, f_object_id, f_description, f_sort_code, f_creator_time, f_tenant_id, f_browser, f_request_param, f_request_target, f_login_mark, f_login_type from ${dbName}.base_sys_log where f_tenant_id = '0';

INSERT INTO base_system (f_id, f_full_name, f_en_code, f_icon, f_is_main, f_property_json, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id, f_portal_id, f_app_portal_id, f_preference_json, f_background_color, f_user_id, f_authorize_id, f_tag_id) select f_id, f_full_name, f_en_code, f_icon, f_is_main, f_property_json, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id, f_portal_id, f_app_portal_id, f_preference_json, f_background_color, f_user_id, f_authorize_id, f_tag_id from ${dbName}.base_system where f_tenant_id = '0';

INSERT INTO base_system_share (f_id, f_system_id, f_source_id, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) select f_id, f_system_id, f_source_id, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id from ${dbName}.base_system_share where f_tenant_id = '0';

INSERT INTO base_system_top (f_id, f_user_id, f_stand_id, f_object_id, f_type, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) select f_id, f_user_id, f_stand_id, f_object_id, f_type, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id from ${dbName}.base_system_top where f_tenant_id = '0';

INSERT INTO base_tag (f_id, f_full_name, f_type, f_parent_id, f_icon, f_enabled_mark, f_sort_code, f_description, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id, f_en_code, f_background_color) select f_id, f_full_name, f_type, f_parent_id, f_icon, f_enabled_mark, f_sort_code, f_description, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id, f_en_code, f_background_color from ${dbName}.base_tag where f_tenant_id = '0';

INSERT INTO base_time_task (f_id, f_en_code, f_full_name, f_execute_type, f_execute_content, f_execute_cycle_json, f_last_run_time, f_next_run_time, f_run_count, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) select f_id, f_en_code, f_full_name, f_execute_type, f_execute_content, f_execute_cycle_json, f_last_run_time, f_next_run_time, f_run_count, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id from ${dbName}.base_time_task where f_tenant_id = '0';

INSERT INTO base_time_task_log (f_id, f_task_id, f_run_time, f_run_result, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) select f_id, f_task_id, f_run_time, f_run_result, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id from ${dbName}.base_time_task_log where f_tenant_id = '0';

INSERT INTO base_user (f_id, f_account, f_real_name, f_quick_query, f_nick_name, f_head_icon, f_gender, f_birthday, f_mobile_phone, f_tele_phone, f_landline, f_email, f_nation, f_native_place, f_entry_date, f_certificates_type, f_certificates_number, f_education, f_urgent_contacts, f_urgent_tele_phone, f_postal_address, f_signature, f_password, f_secretkey, f_first_log_time, f_first_log_ip, f_prev_log_time, f_prev_log_ip, f_last_log_time, f_last_log_ip, f_log_success_count, f_log_error_count, f_change_password_date, f_language, f_theme, f_is_administrator, f_manager_id, f_organize_id, f_position_id, f_role_id, f_portal_id, f_lock_mark, f_unlock_time, f_group_id, f_handover_mark, f_app_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id, f_handover_userid, f_rank, f_standing, f_app_standing) select f_id, f_account, f_real_name, f_quick_query, f_nick_name, f_head_icon, f_gender, f_birthday, f_mobile_phone, f_tele_phone, f_landline, f_email, f_nation, f_native_place, f_entry_date, f_certificates_type, f_certificates_number, f_education, f_urgent_contacts, f_urgent_tele_phone, f_postal_address, f_signature, f_password, f_secretkey, f_first_log_time, f_first_log_ip, f_prev_log_time, f_prev_log_ip, f_last_log_time, f_last_log_ip, f_log_success_count, f_log_error_count, f_change_password_date, f_language, f_theme, f_is_administrator, f_manager_id, f_organize_id, f_position_id, f_role_id, f_portal_id, f_lock_mark, f_unlock_time, f_group_id, f_handover_mark, f_app_system_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id, f_handover_userid, f_rank, f_standing, f_app_standing from ${dbName}.base_user where f_tenant_id = '0';

INSERT INTO base_user_device (f_id, f_client_id, f_user_id, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) select f_id, f_client_id, f_user_id, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id from ${dbName}.base_user_device where f_tenant_id = '0';

INSERT INTO base_user_extra (f_property_json, f_common_menu, f_preference_json, f_id, f_user_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) select f_property_json, f_common_menu, f_preference_json, f_id, f_user_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id from ${dbName}.base_user_extra where f_tenant_id = '0';

INSERT INTO base_user_old_password (f_id, f_user_id, f_account, f_old_password, f_secretkey, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) select f_id, f_user_id, f_account, f_old_password, f_secretkey, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id from ${dbName}.base_user_old_password where f_tenant_id = '0';

INSERT INTO base_user_relation (f_id, f_user_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) select f_id, f_user_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id from ${dbName}.base_user_relation where f_tenant_id = '0';

INSERT INTO base_visual_alias (f_id, f_visual_id, f_alias_name, f_table_name, f_field_name, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) select f_id, f_visual_id, f_alias_name, f_table_name, f_field_name, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id from ${dbName}.base_visual_alias where f_tenant_id = '0';

INSERT INTO base_visual_dev (f_id, f_full_name, f_en_code, f_state, f_type, f_tables_data, f_category, f_form_data, f_column_data, f_db_link_id, f_web_type, f_app_column_data, f_enable_flow, f_interface_id, f_interface_param, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id, f_platform_release, f_url_address, f_app_url_address, f_interface_url, f_web_address, f_button_data, f_app_address, f_app_button_data, f_system_id) select f_id, f_full_name, f_en_code, f_state, f_type, f_tables_data, f_category, f_form_data, f_column_data, f_db_link_id, f_web_type, f_app_column_data, f_enable_flow, f_interface_id, f_interface_param, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id, f_platform_release, f_url_address, f_app_url_address, f_interface_url, f_web_address, f_button_data, f_app_address, f_app_button_data, f_system_id from ${dbName}.base_visual_dev where f_tenant_id = '0';

INSERT INTO base_visual_filter (f_id, f_module_id, f_config, f_config_app, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) select f_id, f_module_id, f_config, f_config_app, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id from ${dbName}.base_visual_filter where f_tenant_id = '0';

INSERT INTO base_visual_kit (f_id, f_full_name, f_en_code, f_category, f_form_data, f_icon, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) select f_id, f_full_name, f_en_code, f_category, f_form_data, f_icon, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id from ${dbName}.base_visual_kit where f_tenant_id = '0';

INSERT INTO base_visual_link (f_id, f_short_link, f_form_use, f_form_link, f_form_pass_use, f_form_password, f_column_use, f_column_link, f_column_pass_use, f_column_password, f_column_condition, f_column_text, f_real_pc_link, f_real_app_link, f_user_id, f_enabled_mark, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id, f_sort_code) select f_id, f_short_link, f_form_use, f_form_link, f_form_pass_use, f_form_password, f_column_use, f_column_link, f_column_pass_use, f_column_password, f_column_condition, f_column_text, f_real_pc_link, f_real_app_link, f_user_id, f_enabled_mark, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id, f_sort_code from ${dbName}.base_visual_link where f_tenant_id = '0';

INSERT INTO base_visual_log (f_id, f_model_id, f_type, f_data_id, f_data_log, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) select f_id, f_model_id, f_type, f_data_id, f_data_log, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id from ${dbName}.base_visual_log where f_tenant_id = '0';

INSERT INTO base_visual_personal (f_id, f_menu_id, f_full_name, f_type, f_status, f_search_list, f_column_list, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) select f_id, f_menu_id, f_full_name, f_type, f_status, f_search_list, f_column_list, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id from ${dbName}.base_visual_personal where f_tenant_id = '0';

INSERT INTO base_visual_release (f_id, f_full_name, f_en_code, f_state, f_type, f_tables_data, f_category, f_form_data, f_column_data, f_db_link_id, f_web_type, f_app_column_data, f_enable_flow, f_interface_id, f_interface_param, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id, f_url_address, f_app_url_address, f_interface_url, f_old_content, f_web_address, f_button_data, f_app_address, f_app_button_data, f_system_id) select f_id, f_full_name, f_en_code, f_state, f_type, f_tables_data, f_category, f_form_data, f_column_data, f_db_link_id, f_web_type, f_app_column_data, f_enable_flow, f_interface_id, f_interface_param, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id, f_url_address, f_app_url_address, f_interface_url, f_old_content, f_web_address, f_button_data, f_app_address, f_app_button_data, f_system_id from ${dbName}.base_visual_release where f_tenant_id = '0';

INSERT INTO blade_visual (id, title, background_url, category, password, create_user, create_dept, create_time, update_user, update_time, status, is_deleted, f_tenant_id, system_id) select id, title, background_url, category, password, create_user, create_dept, create_time, update_user, update_time, status, is_deleted, f_tenant_id, system_id from ${dbName}.blade_visual where f_tenant_id = '0';

INSERT INTO blade_visual_assets (id, assetsName, assetsSize, assetsTime, assetsType, assetsUrl, f_tenant_id, system_id) select id, assetsName, assetsSize, assetsTime, assetsType, assetsUrl, f_tenant_id, system_id from ${dbName}.blade_visual_assets where f_tenant_id = '0';

INSERT INTO blade_visual_category (id, category_key, category_value, is_deleted, f_tenant_id, system_id) select id, category_key, category_value, is_deleted, f_tenant_id, system_id from ${dbName}.blade_visual_category where f_tenant_id = '0';

INSERT INTO blade_visual_component (id, name, content, type, img, f_tenant_id, system_id) select id, name, content, type, img, f_tenant_id, system_id from ${dbName}.blade_visual_component where f_tenant_id = '0';

INSERT INTO blade_visual_config (id, visual_id, detail, `component`, f_tenant_id) select id, visual_id, detail, `component`, f_tenant_id from ${dbName}.blade_visual_config where f_tenant_id = '0';

INSERT INTO blade_visual_db (id, name, driver_class, url, username, password, remark, create_user, create_dept, create_time, update_user, update_time, status, is_deleted, f_tenant_id, system_id) select id, name, driver_class, url, username, password, remark, create_user, create_dept, create_time, update_user, update_time, status, is_deleted, f_tenant_id, system_id from ${dbName}.blade_visual_db where f_tenant_id = '0';

INSERT INTO blade_visual_glob (id, globalName, globalKey, globalValue, f_tenant_id, system_id) select id, globalName, globalKey, globalValue, f_tenant_id, system_id from ${dbName}.blade_visual_glob where f_tenant_id = '0';

INSERT INTO blade_visual_map (id, name, data, code, map_level, parent_id, parent_code, ancestors, f_tenant_id) select id, name, data, code, map_level, parent_id, parent_code, ancestors, f_tenant_id from ${dbName}.blade_visual_map where f_tenant_id = '0';

INSERT INTO blade_visual_record (id, name, url, dataType, dataMethod, dataHeader, data, dataQuery, dataQueryType, dataFormatter, proxy, wsUrl, dbsql, fsql, result, mqttUrl, mqttConfig, f_tenant_id, system_id) select id, name, url, dataType, dataMethod, dataHeader, data, dataQuery, dataQueryType, dataFormatter, proxy, wsUrl, dbsql, fsql, result, mqttUrl, mqttConfig, f_tenant_id, system_id from ${dbName}.blade_visual_record where f_tenant_id = '0';

INSERT INTO ct293714178055641925 (selectField107, f_id, f_foreignId, f_tenant_id) select selectField107, f_id, f_foreignId, f_tenant_id from ${dbName}.ct293714178055641925 where f_tenant_id = '0';

INSERT INTO ct294012196562705414 (dateField117, dateField118, comInputField119, comInputField120, textareaField121, f_id, f_foreignId, f_tenant_id) select dateField117, dateField118, comInputField119, comInputField120, textareaField121, f_id, f_foreignId, f_tenant_id from ${dbName}.ct294012196562705414 where f_tenant_id = '0';

INSERT INTO ct294022926200511493 (comInputField145, comInputField146, comInputField147, comInputField148, comInputField149, comInputField150, comInputField151, comInputField152, f_id, f_foreignId, f_tenant_id) select comInputField145, comInputField146, comInputField147, comInputField148, comInputField149, comInputField150, comInputField151, comInputField152, f_id, f_foreignId, f_tenant_id from ${dbName}.ct294022926200511493 where f_tenant_id = '0';

INSERT INTO ct294031961024928774 (selectField108, selectField109, numInputField112, comInputField111, f_id, f_foreignId, f_tenant_id) select selectField108, selectField109, numInputField112, comInputField111, f_id, f_foreignId, f_tenant_id from ${dbName}.ct294031961024928774 where f_tenant_id = '0';

INSERT INTO ct294031961024928775 (selectField114, selectField115, numInputField116, comInputField117, f_id, f_foreignId, f_tenant_id) select selectField114, selectField115, numInputField116, comInputField117, f_id, f_foreignId, f_tenant_id from ${dbName}.ct294031961024928775 where f_tenant_id = '0';

INSERT INTO ct294037561750363142 (comInputField108, dateField109, comInputField110, userSelectField111, comInputField124, selectField112, numInputField113, uploadFzField114, f_id, f_foreignId, f_tenant_id) select comInputField108, dateField109, comInputField110, userSelectField111, comInputField124, selectField112, numInputField113, uploadFzField114, f_id, f_foreignId, f_tenant_id from ${dbName}.ct294037561750363142 where f_tenant_id = '0';

INSERT INTO ct294037561750363143 (comInputField116, dateField117, comInputField118, userSelectField119, comInputField125, uploadFzField122, f_id, f_foreignId, f_tenant_id) select comInputField116, dateField117, comInputField118, userSelectField119, comInputField125, uploadFzField122, f_id, f_foreignId, f_tenant_id from ${dbName}.ct294037561750363143 where f_tenant_id = '0';

INSERT INTO ct294099893327272966 (comInputField108, dateField109, dateField110, comInputField111, f_id, f_foreignId, f_tenant_id) select comInputField108, dateField109, dateField110, comInputField111, f_id, f_foreignId, f_tenant_id from ${dbName}.ct294099893327272966 where f_tenant_id = '0';

INSERT INTO ct294376098702073542 (comInputField106, comInputField107, numInputField108, numInputField109, numInputField110, numInputField111, f_id, f_foreignId, f_tenant_id) select comInputField106, comInputField107, numInputField108, numInputField109, numInputField110, numInputField111, f_id, f_foreignId, f_tenant_id from ${dbName}.ct294376098702073542 where f_tenant_id = '0';

INSERT INTO ct294382866144468678 (comInputField111, comInputField112, numInputField113, numInputField114, calculateField118, numInputField116, numInputField117, f_id, f_foreignId, f_tenant_id) select comInputField111, comInputField112, numInputField113, numInputField114, calculateField118, numInputField116, numInputField117, f_id, f_foreignId, f_tenant_id from ${dbName}.ct294382866144468678 where f_tenant_id = '0';

INSERT INTO ct395899726056134917 (comSelectField111, depSelectField112, userSelectField113, dateField114, f_id, f_foreignId, f_tenant_id) select comSelectField111, depSelectField112, userSelectField113, dateField114, f_id, f_foreignId, f_tenant_id from ${dbName}.ct395899726056134917 where f_tenant_id = '0';

INSERT INTO ct469496947162544645 (inputField110, selectField112, cascaderField114, textareaField113, inputNumberField115, f_id, f_foreign_id, f_tenant_id) select inputField110, selectField112, cascaderField114, textareaField113, inputNumberField115, f_id, f_foreign_id, f_tenant_id from ${dbName}.ct469496947162544645 where f_tenant_id = '0';

INSERT INTO ct469499339585157637 (organizeSelectField114, depSelectField115, posSelectField116, userSelectField117, usersSelectField118, groupSelectField119, f_id, f_foreign_id, f_tenant_id) select organizeSelectField114, depSelectField115, posSelectField116, userSelectField117, usersSelectField118, groupSelectField119, f_id, f_foreign_id, f_tenant_id from ${dbName}.ct469499339585157637 where f_tenant_id = '0';

INSERT INTO ct585077626071155013 (inputField108, inputField109, inputField110, inputField112, inputNumberField113, inputNumberField114, calculateField115, f_id, f_foreign_id, f_tenant_id) select inputField108, inputField109, inputField110, inputField112, inputNumberField113, inputNumberField114, calculateField115, f_id, f_foreign_id, f_tenant_id from ${dbName}.ct585077626071155013 where f_tenant_id = '0';

INSERT INTO ct585113061728190981 (datePickerField101, inputNumberField103, inputNumberField104, f_id, f_foreign_id, f_tenant_id, inputNumberField105) select datePickerField101, inputNumberField103, inputNumberField104, f_id, f_foreign_id, f_tenant_id, inputNumberField105 from ${dbName}.ct585113061728190981 where f_tenant_id = '0';

INSERT INTO ct585113061732385285 (datePickerField113, inputNumberField114, inputNumberField115, f_id, f_foreign_id, f_tenant_id, inputNumberField116) select datePickerField113, inputNumberField114, inputNumberField115, f_id, f_foreign_id, f_tenant_id, inputNumberField116 from ${dbName}.ct585113061732385285 where f_tenant_id = '0';

INSERT INTO ct585115948990595589 (inputField111, inputField112, inputField113, inputNumberField114, inputNumberField115, f_id, f_foreign_id, f_tenant_id, inputNumberField116) select inputField111, inputField112, inputField113, inputNumberField114, inputNumberField115, f_id, f_foreign_id, f_tenant_id, inputNumberField116 from ${dbName}.ct585115948990595589 where f_tenant_id = '0';

INSERT INTO ct585115958725575173 (datePickerField115, datePickerField116, inputField117, inputField118, f_id, f_foreign_id, f_tenant_id) select datePickerField115, datePickerField116, inputField117, inputField118, f_id, f_foreign_id, f_tenant_id from ${dbName}.ct585115958725575173 where f_tenant_id = '0';

INSERT INTO ct585115958725575174 (datePickerField120, datePickerField121, inputField122, inputField123, f_id, f_foreign_id, f_tenant_id) select datePickerField120, datePickerField121, inputField122, inputField123, f_id, f_foreign_id, f_tenant_id from ${dbName}.ct585115958725575174 where f_tenant_id = '0';

INSERT INTO data_report (F_Id, F_CategoryId, F_FullName, F_Content, F_EnCode, F_SortCode, F_EnabledMark, F_Description, F_CreatorTime, F_CreatorUserId, F_LastModifyTime, F_LastModifyUserId, F_DeleteMark, F_DeleteTime, F_DeleteUserId, f_tenant_id, f_system_id) select F_Id, F_CategoryId, F_FullName, F_Content, F_EnCode, F_SortCode, F_EnabledMark, F_Description, F_CreatorTime, F_CreatorUserId, F_LastModifyTime, F_LastModifyUserId, F_DeleteMark, F_DeleteTime, F_DeleteUserId, f_tenant_id, f_system_id from ${dbName}.data_report where f_tenant_id = '0';

INSERT INTO ext_big_data (f_id, f_en_code, f_full_name, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) select f_id, f_en_code, f_full_name, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id from ${dbName}.ext_big_data where f_tenant_id = '0';

INSERT INTO ext_customer (f_id, f_en_code, f_customer_name, f_address, f_full_name, f_contact_tel, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_mark, f_delete_time, f_delete_user_id, f_tenant_id) select f_id, f_en_code, f_customer_name, f_address, f_full_name, f_contact_tel, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_mark, f_delete_time, f_delete_user_id, f_tenant_id from ${dbName}.ext_customer where f_tenant_id = '0';

INSERT INTO ext_document (f_id, f_parent_id, f_type, f_full_name, f_file_path, f_file_size, f_file_extension, f_read_count, f_is_share, f_share_time, f_upload_url, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id, f_tag_id) select f_id, f_parent_id, f_type, f_full_name, f_file_path, f_file_size, f_file_extension, f_read_count, f_is_share, f_share_time, f_upload_url, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id, f_tag_id from ${dbName}.ext_document where f_tenant_id = '0';

INSERT INTO ext_document_log (f_id, f_document_id, f_child_document, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) select f_id, f_document_id, f_child_document, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id from ${dbName}.ext_document_log where f_tenant_id = '0';

INSERT INTO ext_document_share (f_id, f_document_id, f_share_user_id, f_share_time, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) select f_id, f_document_id, f_share_user_id, f_share_time, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id from ${dbName}.ext_document_share where f_tenant_id = '0';

INSERT INTO ext_email_config (f_id, f_pop3_host, f_pop3_port, f_smtp_host, f_smtp_port, f_account, f_password, f_ssl, f_sender_name, f_folder_json, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) select f_id, f_pop3_host, f_pop3_port, f_smtp_host, f_smtp_port, f_account, f_password, f_ssl, f_sender_name, f_folder_json, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id from ${dbName}.ext_email_config where f_tenant_id = '0';

INSERT INTO ext_email_receive (f_id, f_type, f_maccount, f_mid, f_sender, f_sender_name, f_subject, f_body_text, f_attachment, f_read, f_date, f_starred, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) select f_id, f_type, f_maccount, f_mid, f_sender, f_sender_name, f_subject, f_body_text, f_attachment, f_read, f_date, f_starred, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id from ${dbName}.ext_email_receive where f_tenant_id = '0';

INSERT INTO ext_email_send (f_id, f_type, f_sender, f_to, f_cc, f_bcc, f_colour, f_subject, f_body_text, f_attachment, f_state, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) select f_id, f_type, f_sender, f_to, f_cc, f_bcc, f_colour, f_subject, f_body_text, f_attachment, f_state, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id from ${dbName}.ext_email_send where f_tenant_id = '0';

INSERT INTO ext_employee (f_id, f_en_code, f_full_name, f_gender, f_department_name, f_position_name, f_working_nature, f_id_number, f_telephone, f_attend_work_time, f_birthday, f_education, f_major, f_graduation_academy, f_graduation_time, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) select f_id, f_en_code, f_full_name, f_gender, f_department_name, f_position_name, f_working_nature, f_id_number, f_telephone, f_attend_work_time, f_birthday, f_education, f_major, f_graduation_academy, f_graduation_time, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id from ${dbName}.ext_employee where f_tenant_id = '0';

INSERT INTO ext_order (f_id, f_customer_id, f_customer_name, f_salesman_id, f_salesman_name, f_order_date, f_order_code, f_transport_mode, f_delivery_date, f_delivery_address, f_payment_mode, f_receivable_money, f_earnest_rate, f_prepay_earnest, f_current_state, f_file_json, f_flow_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) select f_id, f_customer_id, f_customer_name, f_salesman_id, f_salesman_name, f_order_date, f_order_code, f_transport_mode, f_delivery_date, f_delivery_address, f_payment_mode, f_receivable_money, f_earnest_rate, f_prepay_earnest, f_current_state, f_file_json, f_flow_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id from ${dbName}.ext_order where f_tenant_id = '0';

INSERT INTO ext_order_2 (f_id, f_customer_id, f_customer_name, f_salesman_id, f_salesman_name, f_order_date, f_order_code, f_transport_mode, f_delivery_date, f_delivery_address, f_payment_mode, f_receivable_money, f_earnest_rate, f_prepay_earnest, f_current_state, f_file_json, f_flow_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id, f_flow_task_id, f_inte_assistant, f_flow_state) select f_id, f_customer_id, f_customer_name, f_salesman_id, f_salesman_name, f_order_date, f_order_code, f_transport_mode, f_delivery_date, f_delivery_address, f_payment_mode, f_receivable_money, f_earnest_rate, f_prepay_earnest, f_current_state, f_file_json, f_flow_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id, f_flow_task_id, f_inte_assistant, f_flow_state from ${dbName}.ext_order_2 where f_tenant_id = '0';

INSERT INTO ext_order_entry (f_id, f_order_id, f_goods_id, f_goods_code, f_goods_name, f_specifications, f_unit, f_qty, f_price, f_amount, f_discount, f_cess, f_actual_price, f_actual_amount, f_description, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) select f_id, f_order_id, f_goods_id, f_goods_code, f_goods_name, f_specifications, f_unit, f_qty, f_price, f_amount, f_discount, f_cess, f_actual_price, f_actual_amount, f_description, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id from ${dbName}.ext_order_entry where f_tenant_id = '0';

INSERT INTO ext_order_entry_2 (f_id, f_order_id, f_goods_id, f_goods_code, f_goods_name, f_specifications, f_unit, f_qty, f_price, f_amount, f_discount, f_cess, f_actual_price, f_actual_amount, f_description, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) select f_id, f_order_id, f_goods_id, f_goods_code, f_goods_name, f_specifications, f_unit, f_qty, f_price, f_amount, f_discount, f_cess, f_actual_price, f_actual_amount, f_description, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id from ${dbName}.ext_order_entry_2 where f_tenant_id = '0';

INSERT INTO ext_order_receivable (f_id, f_order_id, f_abstract, f_receivable_date, f_receivable_rate, f_receivable_money, f_receivable_mode, f_receivable_state, f_description, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) select f_id, f_order_id, f_abstract, f_receivable_date, f_receivable_rate, f_receivable_money, f_receivable_mode, f_receivable_state, f_description, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id from ${dbName}.ext_order_receivable where f_tenant_id = '0';

INSERT INTO ext_order_receivable_2 (f_id, f_order_id, f_abstract, f_receivable_date, f_receivable_rate, f_receivable_money, f_receivable_mode, f_receivable_state, f_description, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) select f_id, f_order_id, f_abstract, f_receivable_date, f_receivable_rate, f_receivable_money, f_receivable_mode, f_receivable_state, f_description, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id from ${dbName}.ext_order_receivable_2 where f_tenant_id = '0';

INSERT INTO ext_product (f_id, f_en_code, f_type, f_customer_id, f_customer_name, f_salesman_id, f_salesman_name, f_salesman_date, f_audit_name, f_audit_date, f_audit_state, f_goods_warehouse, f_goods_date, f_consignor, f_goods_state, f_close_state, f_close_date, f_gathering_type, f_business, f_address, f_contact_tel, f_contact_name, f_harvest_msg, f_harvest_warehouse, f_issuing_name, f_part_price, f_reduced_price, f_discount_price, f_description, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) select f_id, f_en_code, f_type, f_customer_id, f_customer_name, f_salesman_id, f_salesman_name, f_salesman_date, f_audit_name, f_audit_date, f_audit_state, f_goods_warehouse, f_goods_date, f_consignor, f_goods_state, f_close_state, f_close_date, f_gathering_type, f_business, f_address, f_contact_tel, f_contact_name, f_harvest_msg, f_harvest_warehouse, f_issuing_name, f_part_price, f_reduced_price, f_discount_price, f_description, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id from ${dbName}.ext_product where f_tenant_id = '0';

INSERT INTO ext_product_classify (f_id, f_parent_id, f_full_name, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) select f_id, f_parent_id, f_full_name, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id from ${dbName}.ext_product_classify where f_tenant_id = '0';

INSERT INTO ext_product_entry (f_id, f_product_id, f_product_code, f_product_name, f_product_specification, f_qty, f_command_type, f_type, f_money, f_util, f_price, f_amount, f_activity, f_description, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) select f_id, f_product_id, f_product_code, f_product_name, f_product_specification, f_qty, f_command_type, f_type, f_money, f_util, f_price, f_amount, f_activity, f_description, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id from ${dbName}.ext_product_entry where f_tenant_id = '0';

INSERT INTO ext_product_goods (f_id, f_classify_id, f_en_code, f_full_name, f_type, f_amount, f_money, f_product_specification, f_qty, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) select f_id, f_classify_id, f_en_code, f_full_name, f_type, f_amount, f_money, f_product_specification, f_qty, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id from ${dbName}.ext_product_goods where f_tenant_id = '0';

INSERT INTO ext_project_gantt (f_id, f_parent_id, f_project_id, f_type, f_en_code, f_full_name, f_time_limit, f_sign, f_sign_color, f_start_time, f_end_time, f_schedule, f_manager_ids, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) select f_id, f_parent_id, f_project_id, f_type, f_en_code, f_full_name, f_time_limit, f_sign, f_sign_color, f_start_time, f_end_time, f_schedule, f_manager_ids, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id from ${dbName}.ext_project_gantt where f_tenant_id = '0';

INSERT INTO ext_table_example (f_id, f_interaction_date, f_project_code, f_project_name, f_principal, f_jack_stands, f_project_type, f_project_phase, f_customer_name, f_cost_amount, f_tunes_amount, f_projected_income, f_registrant, f_register_date, f_sign, f_postil_json, f_postil_count, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) select f_id, f_interaction_date, f_project_code, f_project_name, f_principal, f_jack_stands, f_project_type, f_project_phase, f_customer_name, f_cost_amount, f_tunes_amount, f_projected_income, f_registrant, f_register_date, f_sign, f_postil_json, f_postil_count, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id from ${dbName}.ext_table_example where f_tenant_id = '0';

INSERT INTO ext_work_log (f_id, f_title, f_today_content, f_tomorrow_content, f_question, f_to_user_id, f_description, f_sort_code, f_enabled_mark, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_mark, f_delete_time, f_delete_user_id, f_tenant_id) select f_id, f_title, f_today_content, f_tomorrow_content, f_question, f_to_user_id, f_description, f_sort_code, f_enabled_mark, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_mark, f_delete_time, f_delete_user_id, f_tenant_id from ${dbName}.ext_work_log where f_tenant_id = '0';

INSERT INTO ext_work_log_share (f_id, f_work_log_id, f_share_user_id, f_share_time, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) select f_id, f_work_log_id, f_share_user_id, f_share_time, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id from ${dbName}.ext_work_log_share where f_tenant_id = '0';

INSERT INTO mt293714178051447621 (comInputField115, comInputField103, dateField102, selectField111, comInputField110, comInputField104, comInputField112, comInputField113, numInputField116, f_id, f_tenant_id, f_flow_id, f_flow_task_id, f_inte_assistant, f_flow_state) select comInputField115, comInputField103, dateField102, selectField111, comInputField110, comInputField104, comInputField112, comInputField113, numInputField116, f_id, f_tenant_id, f_flow_id, f_flow_task_id, f_inte_assistant, f_flow_state from ${dbName}.mt293714178051447621 where f_tenant_id = '0';

INSERT INTO mt293732572561709893 (billRuleField119, comInputField102, comInputField103, comInputField104, comInputField105, comInputField106, comInputField107, radioField108, radioField109, comInputField110, comInputField111, comInputField112, comInputField113, dateField114, comInputField115, comInputField116, f_id, f_tenant_id, f_flow_id, f_flow_task_id, f_inte_assistant, f_flow_state) select billRuleField119, comInputField102, comInputField103, comInputField104, comInputField105, comInputField106, comInputField107, radioField108, radioField109, comInputField110, comInputField111, comInputField112, comInputField113, dateField114, comInputField115, comInputField116, f_id, f_tenant_id, f_flow_id, f_flow_task_id, f_inte_assistant, f_flow_state from ${dbName}.mt293732572561709893 where f_tenant_id = '0';

INSERT INTO mt293737725377420101 (billRuleField110, comInputField101, comInputField102, uploadFzField109, dateField105, comInputField106, comInputField107, selectField108, f_id, f_tenant_id, f_flow_id, f_flow_task_id, f_inte_assistant, f_flow_state) select billRuleField110, comInputField101, comInputField102, uploadFzField109, dateField105, comInputField106, comInputField107, selectField108, f_id, f_tenant_id, f_flow_id, f_flow_task_id, f_inte_assistant, f_flow_state from ${dbName}.mt293737725377420101 where f_tenant_id = '0';

INSERT INTO mt293740367726025541 (billRuleField101, selectField102, comInputField116, selectField115, numInputField105, numInputField106, uploadImgField107, textareaField108, createUserField110, createTimeField111, modifyTimeField113, f_id, f_tenant_id, f_flow_id, f_flow_task_id, f_inte_assistant, f_flow_state) select billRuleField101, selectField102, comInputField116, selectField115, numInputField105, numInputField106, uploadImgField107, textareaField108, createUserField110, createTimeField111, modifyTimeField113, f_id, f_tenant_id, f_flow_id, f_flow_task_id, f_inte_assistant, f_flow_state from ${dbName}.mt293740367726025541 where f_tenant_id = '0';

INSERT INTO mt293756710756064069 (billRuleField102, userSelectField103, dateField108, dateField104, dateField105, textareaField107, f_id, f_tenant_id, f_flow_id, f_flow_task_id, f_inte_assistant, f_flow_state) select billRuleField102, userSelectField103, dateField108, dateField104, dateField105, textareaField107, f_id, f_tenant_id, f_flow_id, f_flow_task_id, f_inte_assistant, f_flow_state from ${dbName}.mt293756710756064069 where f_tenant_id = '0';

INSERT INTO mt294012196562705413 (comInputField102, radioField103, numInputField113, comInputField104, comInputField105, uploadFzField106, textareaField115, comInputField107, comInputField108, comInputField109, comInputField110, selectField112, f_id, f_tenant_id, f_flow_id, f_inte_assistant, f_flow_task_id, f_flow_state) select comInputField102, radioField103, numInputField113, comInputField104, comInputField105, uploadFzField106, textareaField115, comInputField107, comInputField108, comInputField109, comInputField110, selectField112, f_id, f_tenant_id, f_flow_id, f_inte_assistant, f_flow_task_id, f_flow_state from ${dbName}.mt294012196562705413 where f_tenant_id = '0';

INSERT INTO mt294022926196317189 (comInputField101, radioField102, selectField103, comInputField104, selectField105, selectField106, comInputField107, comInputField108, comInputField109, textareaField110, addressField111, comInputField153, comInputField114, comInputField117, selectField119, selectField120, selectField121, selectField122, comInputField123, dateField125, selectField126, textareaField127, comInputField128, comInputField129, comInputField130, dateField131, comInputField132, comInputField133, selectField134, dateField135, addressField138, comInputField139, comInputField140, comInputField141, selectField142, dateField143, f_id, f_tenant_id, f_flow_id, f_inte_assistant, f_flow_task_id, f_flow_state) select comInputField101, radioField102, selectField103, comInputField104, selectField105, selectField106, comInputField107, comInputField108, comInputField109, textareaField110, addressField111, comInputField153, comInputField114, comInputField117, selectField119, selectField120, selectField121, selectField122, comInputField123, dateField125, selectField126, textareaField127, comInputField128, comInputField129, comInputField130, dateField131, comInputField132, comInputField133, selectField134, dateField135, addressField138, comInputField139, comInputField140, comInputField141, selectField142, dateField143, f_id, f_tenant_id, f_flow_id, f_inte_assistant, f_flow_task_id, f_flow_state from ${dbName}.mt294022926196317189 where f_tenant_id = '0';

INSERT INTO mt294027801932110853 (comInputField101, comInputField102, currOrganizeField103, numInputField104, numInputField105, numInputField106, numInputField107, numInputField108, numInputField109, numInputField110, numInputField111, numInputField112, numInputField113, numInputField114, numInputField115, numInputField116, numInputField117, numInputField118, numInputField119, numInputField120, numInputField121, textareaField122, f_id, f_tenant_id, f_flow_id, f_inte_assistant, f_flow_task_id, f_flow_state) select comInputField101, comInputField102, currOrganizeField103, numInputField104, numInputField105, numInputField106, numInputField107, numInputField108, numInputField109, numInputField110, numInputField111, numInputField112, numInputField113, numInputField114, numInputField115, numInputField116, numInputField117, numInputField118, numInputField119, numInputField120, numInputField121, textareaField122, f_id, f_tenant_id, f_flow_id, f_inte_assistant, f_flow_task_id, f_flow_state from ${dbName}.mt294027801932110853 where f_tenant_id = '0';

INSERT INTO mt294031961024928773 (selectField101, userSelectField102, comInputField118, depSelectField105, f_id, f_tenant_id, f_flow_id, f_flow_task_id, f_inte_assistant, f_flow_state) select selectField101, userSelectField102, comInputField118, depSelectField105, f_id, f_tenant_id, f_flow_id, f_flow_task_id, f_inte_assistant, f_flow_state from ${dbName}.mt294031961024928773 where f_tenant_id = '0';

INSERT INTO mt294037561750363141 (comInputField101, comInputField102, comInputField103, userSelectField104, comInputField105, createUserField126, createTimeField123, modifyTimeField127, uploadImgField106, f_id, f_version, f_flowtaskid, f_tenant_id, f_flow_id, f_flow_task_id, f_inte_assistant, f_flow_state) select comInputField101, comInputField102, comInputField103, userSelectField104, comInputField105, createUserField126, createTimeField123, modifyTimeField127, uploadImgField106, f_id, f_version, f_flowtaskid, f_tenant_id, f_flow_id, f_flow_task_id, f_inte_assistant, f_flow_state from ${dbName}.mt294037561750363141 where f_tenant_id = '0';

INSERT INTO mt294090217118276613 (selectField102, selectField103, dateField104, dateField105, comInputField106, comInputField107, selectField108, comInputField109, comInputField110, comInputField111, comInputField112, dateField129, comInputField113, userSelectField125, selectField124, textareaField114, textareaField115, textareaField126, comInputField130, dateField131, selectField127, selectField128, selectField121, selectField122, uploadFzField123, f_id, f_tenant_id, f_flowid, f_flow_task_id, f_flow_id, f_inte_assistant, f_flow_state) select selectField102, selectField103, dateField104, dateField105, comInputField106, comInputField107, selectField108, comInputField109, comInputField110, comInputField111, comInputField112, dateField129, comInputField113, userSelectField125, selectField124, textareaField114, textareaField115, textareaField126, comInputField130, dateField131, selectField127, selectField128, selectField121, selectField122, uploadFzField123, f_id, f_tenant_id, f_flowid, f_flow_task_id, f_flow_id, f_inte_assistant, f_flow_state from ${dbName}.mt294090217118276613 where f_tenant_id = '0';

INSERT INTO mt294099237023526085 (userSelectField101, f_id, f_tenant_id) select userSelectField101, f_id, f_tenant_id from ${dbName}.mt294099237023526085 where f_tenant_id = '0';

INSERT INTO mt294099893327272965 (userSelectField102, currOrganizeField103, dateField104, dateField105, dateField106, createUserField112, createTimeField113, f_id, f_tenant_id, f_flowid, f_flow_task_id, f_flow_id, f_inte_assistant, f_flow_state) select userSelectField102, currOrganizeField103, dateField104, dateField105, dateField106, createUserField112, createTimeField113, f_id, f_tenant_id, f_flowid, f_flow_task_id, f_flow_id, f_inte_assistant, f_flow_state from ${dbName}.mt294099893327272965 where f_tenant_id = '0';

INSERT INTO mt294104577349819397 (depSelectField102, dateField103, dateField104, dateField105, numInputField107, comInputField108, textareaField109, createUserField110, createTimeField111, f_id, f_tenant_id) select depSelectField102, dateField103, dateField104, dateField105, numInputField107, comInputField108, textareaField109, createUserField110, createTimeField111, f_id, f_tenant_id from ${dbName}.mt294104577349819397 where f_tenant_id = '0';

INSERT INTO mt294376098702073541 (billRuleField101, comInputField102, comInputField103, textareaField104, f_id, f_tenant_id, f_flow_id, f_flow_task_id, f_inte_assistant, f_flow_state) select billRuleField101, comInputField102, comInputField103, textareaField104, f_id, f_tenant_id, f_flow_id, f_flow_task_id, f_inte_assistant, f_flow_state from ${dbName}.mt294376098702073541 where f_tenant_id = '0';

INSERT INTO mt294382866144468677 (billRuleField102, comInputField104, selectField105, depSelectField106, comInputField108, userSelectField109, uploadFzField119, f_id, f_tenant_id, f_flowid, f_flow_id, f_inte_assistant, f_flow_task_id, f_flow_state) select billRuleField102, comInputField104, selectField105, depSelectField106, comInputField108, userSelectField109, uploadFzField119, f_id, f_tenant_id, f_flowid, f_flow_id, f_inte_assistant, f_flow_task_id, f_flow_state from ${dbName}.mt294382866144468677 where f_tenant_id = '0';

INSERT INTO mt382811547782648325 (comInputField101, textareaField102, numInputField103, f_flowid, f_version, f_flowtaskid, f_id, f_flow_id, f_tenant_id, f_inte_assistant, f_flow_task_id, f_flow_state) select comInputField101, textareaField102, numInputField103, f_flowid, f_version, f_flowtaskid, f_id, f_flow_id, f_tenant_id, f_inte_assistant, f_flow_task_id, f_flow_state from ${dbName}.mt382811547782648325 where f_tenant_id = '0';

INSERT INTO mt385453315686752389 (depSelectField102, dateField103, dateField104, dateField105, numInputField107, comInputField108, textareaField109, createUserField110, createTimeField111, f_flowid, f_version, f_flowtaskid, f_id, f_flow_id, f_tenant_id, f_flow_task_id, f_inte_assistant, f_flow_state) select depSelectField102, dateField103, dateField104, dateField105, numInputField107, comInputField108, textareaField109, createUserField110, createTimeField111, f_flowid, f_version, f_flowtaskid, f_id, f_flow_id, f_tenant_id, f_flow_task_id, f_inte_assistant, f_flow_state from ${dbName}.mt385453315686752389 where f_tenant_id = '0';

INSERT INTO mt395179351563312389 (pid, nametest, encode, f_flowid, f_version, f_flowtaskid, f_id, f_flow_id, f_tenant_id, f_flow_task_id, f_inte_assistant, f_flow_state) select pid, nametest, encode, f_flowid, f_version, f_flowtaskid, f_id, f_flow_id, f_tenant_id, f_flow_task_id, f_inte_assistant, f_flow_state from ${dbName}.mt395179351563312389 where f_tenant_id = '0';

INSERT INTO mt395899725691230469 (comInputField102, comInputField103, comInputField106, selectField121, uploadFzField107, uploadFzField108, comInputField118, comInputField117, comInputField119, comInputField120, comInputField122, comInputField123, treeSelectField126, f_flowid, f_version, f_flowtaskid, f_id, f_tenant_id) select comInputField102, comInputField103, comInputField106, selectField121, uploadFzField107, uploadFzField108, comInputField118, comInputField117, comInputField119, comInputField120, comInputField122, comInputField123, treeSelectField126, f_flowid, f_version, f_flowtaskid, f_id, f_tenant_id from ${dbName}.mt395899725691230469 where f_tenant_id = '0';

INSERT INTO mt395964134161651973 (relationFormField101, popupSelectField104, f_flowid, f_version, f_flowtaskid, f_id, f_tenant_id) select relationFormField101, popupSelectField104, f_flowid, f_version, f_flowtaskid, f_id, f_tenant_id from ${dbName}.mt395964134161651973 where f_tenant_id = '0';

INSERT INTO mt400655094485373381 (comInputField101, f_flowid, f_version, f_flowtaskid, f_id, f_tenant_id) select comInputField101, f_flowid, f_version, f_flowtaskid, f_id, f_tenant_id from ${dbName}.mt400655094485373381 where f_tenant_id = '0';

INSERT INTO mt420589912199274117 (selectField101, selectField102, selectField103, f_flowid, f_version, f_flowtaskid, f_id, f_flow_id, f_tenant_id, f_flow_task_id, f_inte_assistant, f_flow_state) select selectField101, selectField102, selectField103, f_flowid, f_version, f_flowtaskid, f_id, f_flow_id, f_tenant_id, f_flow_task_id, f_inte_assistant, f_flow_state from ${dbName}.mt420589912199274117 where f_tenant_id = '0';

INSERT INTO mt456990191458975685 (F_Id, inputField101, textareaField102, inputNumberField103, switchField104, radioField105, f_tenant_id) select F_Id, inputField101, textareaField102, inputNumberField103, switchField104, radioField105, f_tenant_id from ${dbName}.mt456990191458975685 where f_tenant_id = '0';

INSERT INTO mt469496947087047173 (inputField101, inputNumberField102, datePickerField111, selectField106, textareaField107, f_flow_id, f_version, f_flow_task_id, f_tenant_id, f_id, f_inte_assistant, f_flow_state) select inputField101, inputNumberField102, datePickerField111, selectField106, textareaField107, f_flow_id, f_version, f_flow_task_id, f_tenant_id, f_id, f_inte_assistant, f_flow_state from ${dbName}.mt469496947087047173 where f_tenant_id = '0';

INSERT INTO mt469499339534825989 (inputField112, organizeSelectField105, depSelectField107, posSelectField108, groupSelectField111, userSelectField109, usersSelectField110, f_flow_id, f_version, f_flow_task_id, f_tenant_id, f_id, f_inte_assistant, f_flow_state) select inputField112, organizeSelectField105, depSelectField107, posSelectField108, groupSelectField111, userSelectField109, usersSelectField110, f_flow_id, f_version, f_flow_task_id, f_tenant_id, f_id, f_inte_assistant, f_flow_state from ${dbName}.mt469499339534825989 where f_tenant_id = '0';

INSERT INTO mt469502670336489989 (inputField104, radioField106, radioField101, checkboxField102, selectField103, cascaderField107, treeSelectField108, popupTableSelectField109, autoCompleteField111, popupSelectField110, f_flow_id, f_version, f_flow_task_id, f_tenant_id, f_id, f_inte_assistant, f_flow_state) select inputField104, radioField106, radioField101, checkboxField102, selectField103, cascaderField107, treeSelectField108, popupTableSelectField109, autoCompleteField111, popupSelectField110, f_flow_id, f_version, f_flow_task_id, f_tenant_id, f_id, f_inte_assistant, f_flow_state from ${dbName}.mt469502670336489989 where f_tenant_id = '0';

INSERT INTO mt470888132380721605 (uploadImgField142, uploadImgField143, uploadImgField144, uploadImgField145, uploadImgField147, uploadImgField146, uploadImgField148, uploadImgField178, uploadImgField181, uploadImgField149, uploadImgField150, uploadImgField151, uploadImgField152, uploadImgField153, uploadImgField154, uploadImgField155, uploadImgField156, uploadImgField158, uploadImgField161, uploadImgField162, uploadImgField164, uploadImgField165, uploadImgField166, uploadImgField167, uploadImgField168, uploadImgField169, uploadImgField170, uploadImgField171, uploadImgField172, uploadImgField173, f_flow_id, f_version, f_flow_task_id, f_tenant_id, f_id, uploadImgField157, uploadImgField11, uploadImgField12) select uploadImgField142, uploadImgField143, uploadImgField144, uploadImgField145, uploadImgField147, uploadImgField146, uploadImgField148, uploadImgField178, uploadImgField181, uploadImgField149, uploadImgField150, uploadImgField151, uploadImgField152, uploadImgField153, uploadImgField154, uploadImgField155, uploadImgField156, uploadImgField158, uploadImgField161, uploadImgField162, uploadImgField164, uploadImgField165, uploadImgField166, uploadImgField167, uploadImgField168, uploadImgField169, uploadImgField170, uploadImgField171, uploadImgField172, uploadImgField173, f_flow_id, f_version, f_flow_task_id, f_tenant_id, f_id, uploadImgField157, uploadImgField11, uploadImgField12 from ${dbName}.mt470888132380721605 where f_tenant_id = '0';

INSERT INTO mt470913062111543749 (inputField101, inputField102, inputField103, inputField104, f_flow_id, f_version, f_flow_task_id, f_tenant_id, f_id, f_inte_assistant, f_flow_state) select inputField101, inputField102, inputField103, inputField104, f_flow_id, f_version, f_flow_task_id, f_tenant_id, f_id, f_inte_assistant, f_flow_state from ${dbName}.mt470913062111543749 where f_tenant_id = '0';

INSERT INTO mt470929966582727173 (inputField101, inputField102, inputField103, inputField104, inputField105, inputField106, inputField107, inputField108, inputField109, inputField110, f_flow_id, f_version, f_flow_task_id, f_tenant_id, f_id, f_inte_assistant, f_flow_state) select inputField101, inputField102, inputField103, inputField104, inputField105, inputField106, inputField107, inputField108, inputField109, inputField110, f_flow_id, f_version, f_flow_task_id, f_tenant_id, f_id, f_inte_assistant, f_flow_state from ${dbName}.mt470929966582727173 where f_tenant_id = '0';

INSERT INTO mt517668914876910661 (createTimeField101, datePickerField102, datePickerField104, datePickerField105, timePickerField103, selectField106, cascaderField107, f_flow_id, f_version, f_flow_task_id, f_tenant_id, f_id) select createTimeField101, datePickerField102, datePickerField104, datePickerField105, timePickerField103, selectField106, cascaderField107, f_flow_id, f_version, f_flow_task_id, f_tenant_id, f_id from ${dbName}.mt517668914876910661 where f_tenant_id = '0';

INSERT INTO mt585077626008240453 (billRuleField106, inputField101, datePickerField102, selectField103, userSelectField104, userSelectField105, calculateField116, calculateField117, f_id, f_tenant_id, f_flow_id, f_version, f_flow_task_id, f_inte_assistant, f_flow_state) select billRuleField106, inputField101, datePickerField102, selectField103, userSelectField104, userSelectField105, calculateField116, calculateField117, f_id, f_tenant_id, f_flow_id, f_version, f_flow_task_id, f_inte_assistant, f_flow_state from ${dbName}.mt585077626008240453 where f_tenant_id = '0';

INSERT INTO mt585113061585584645 (inputField106, inputField107, inputField111, calculateField119, f_id, f_tenant_id, f_flow_id, f_version, f_flow_task_id, f_inte_assistant, f_flow_state) select inputField106, inputField107, inputField111, calculateField119, f_id, f_tenant_id, f_flow_id, f_version, f_flow_task_id, f_inte_assistant, f_flow_state from ${dbName}.mt585113061585584645 where f_tenant_id = '0';

INSERT INTO mt585115948944458245 (inputField101, inputField102, inputField106, areaSelectField105, inputField107, inputField104, areaSelectField108, inputField119, f_id, f_tenant_id, f_flow_id, f_version, f_flow_task_id, f_inte_assistant, f_flow_state) select inputField101, inputField102, inputField106, areaSelectField105, inputField107, inputField104, areaSelectField108, inputField119, f_id, f_tenant_id, f_flow_id, f_version, f_flow_task_id, f_inte_assistant, f_flow_state from ${dbName}.mt585115948944458245 where f_tenant_id = '0';

INSERT INTO mt585115958712992261 (datePickerField126, inputField101, radioField102, datePickerField125, inputField113, selectField124, selectField104, inputField106, areaSelectField107, radioField110, radioField111, radioField112, f_id, f_tenant_id, f_flow_id, f_version, f_flow_task_id, f_inte_assistant, f_flow_state) select datePickerField126, inputField101, radioField102, datePickerField125, inputField113, selectField124, selectField104, inputField106, areaSelectField107, radioField110, radioField111, radioField112, f_id, f_tenant_id, f_flow_id, f_version, f_flow_task_id, f_inte_assistant, f_flow_state from ${dbName}.mt585115958712992261 where f_tenant_id = '0';

INSERT INTO mt585385026032501317 (billRuleField101, inputField102, inputField103, inputField104, inputField105, inputField106, inputField130, inputField110, inputField111, inputField112, inputField113, inputField114, inputField131, selectField132, inputNumberField118, inputNumberField126, inputNumberField127, inputNumberField119, signField120, datePickerField122, inputField123, signField124, datePickerField128, signField129, f_id, f_tenant_id, f_flow_id, f_version, f_flow_task_id, f_inte_assistant, f_flow_state) select billRuleField101, inputField102, inputField103, inputField104, inputField105, inputField106, inputField130, inputField110, inputField111, inputField112, inputField113, inputField114, inputField131, selectField132, inputNumberField118, inputNumberField126, inputNumberField127, inputNumberField119, signField120, datePickerField122, inputField123, signField124, datePickerField128, signField129, f_id, f_tenant_id, f_flow_id, f_version, f_flow_task_id, f_inte_assistant, f_flow_state from ${dbName}.mt585385026032501317 where f_tenant_id = '0';

INSERT INTO mt585398421410546245 (datePickerField102, depSelectField101, userSelectField108, textareaField109, inputField105, inputField106, inputNumberField107, f_id, f_tenant_id, f_flow_id, f_version, f_flow_task_id, f_inte_assistant, f_flow_state) select datePickerField102, depSelectField101, userSelectField108, textareaField109, inputField105, inputField106, inputNumberField107, f_id, f_tenant_id, f_flow_id, f_version, f_flow_task_id, f_inte_assistant, f_flow_state from ${dbName}.mt585398421410546245 where f_tenant_id = '0';

INSERT INTO mt585441085065528069 (datePickerField107, depSelectField102, userSelectField101, inputField104, inputField105, inputNumberField106, f_id, f_tenant_id, f_flow_id, f_version, f_flow_task_id, f_flow_state) select datePickerField107, depSelectField102, userSelectField101, inputField104, inputField105, inputNumberField106, f_id, f_tenant_id, f_flow_id, f_version, f_flow_task_id, f_flow_state from ${dbName}.mt585441085065528069 where f_tenant_id = '0';

INSERT INTO mt585441095630979845 (datePickerField107, depSelectField101, userSelectField102, inputField103, inputField104, inputNumberField105, textareaField106, f_id, f_tenant_id, f_flow_id, f_version, f_flow_task_id, inputField107, f_inte_assistant, f_flow_state) select datePickerField107, depSelectField101, userSelectField102, inputField103, inputField104, inputNumberField105, textareaField106, f_id, f_tenant_id, f_flow_id, f_version, f_flow_task_id, inputField107, f_inte_assistant, f_flow_state from ${dbName}.mt585441095630979845 where f_tenant_id = '0';

INSERT INTO mt585484941698007941 (inputField101, f_id, f_tenant_id, f_flow_id, f_version, f_flow_task_id) select inputField101, f_id, f_tenant_id, f_flow_id, f_version, f_flow_task_id from ${dbName}.mt585484941698007941 where f_tenant_id = '0';

INSERT INTO mt585806222716830853 (depSelectField101, inputField102, f_id, f_tenant_id, f_flow_id, f_version, f_flow_task_id, f_flow_state) select depSelectField101, inputField102, f_id, f_tenant_id, f_flow_id, f_version, f_flow_task_id, f_flow_state from ${dbName}.mt585806222716830853 where f_tenant_id = '0';

INSERT INTO mt585825608643118213 (selectField101, inputField102, textareaField103, inputNumberField104, f_id, f_tenant_id, f_flow_id, f_version, f_flow_task_id, f_flow_state) select selectField101, inputField102, textareaField103, inputNumberField104, f_id, f_tenant_id, f_flow_id, f_version, f_flow_task_id, f_flow_state from ${dbName}.mt585825608643118213 where f_tenant_id = '0';

INSERT INTO mt585831812765320325 (inputField102, selectField103, f_id, f_tenant_id, f_flow_id, f_version, f_flow_task_id) select inputField102, selectField103, f_id, f_tenant_id, f_flow_id, f_version, f_flow_task_id from ${dbName}.mt585831812765320325 where f_tenant_id = '0';

INSERT INTO mt623163332936859845 (inputFielde343ea, depSelectField3e4be5, userSelectFieldde46f0, datePickerField8796e7, radioFieldc7dbea, textareaField5bece7, f_id, f_tenant_id, f_flow_id, f_version, f_flow_task_id, f_flow_state) select inputFielde343ea, depSelectField3e4be5, userSelectFieldde46f0, datePickerField8796e7, radioFieldc7dbea, textareaField5bece7, f_id, f_tenant_id, f_flow_id, f_version, f_flow_task_id, f_flow_state from ${dbName}.mt623163332936859845 where f_tenant_id = '0';

INSERT INTO mt623163941190631621 (inputFieldb9b2fb, userSelectField168af6, depSelectField5a4271, datePickerField21a50a, inputField08827c, inputField7cdfad, inputFielda4e0a4, textareaFielde9424d, f_id, f_tenant_id, f_flow_id, f_version, f_flow_task_id, f_dateht, f_flow_state) select inputFieldb9b2fb, userSelectField168af6, depSelectField5a4271, datePickerField21a50a, inputField08827c, inputField7cdfad, inputFielda4e0a4, textareaFielde9424d, f_id, f_tenant_id, f_flow_id, f_version, f_flow_task_id, f_dateht, f_flow_state from ${dbName}.mt623163941190631621 where f_tenant_id = '0';

INSERT INTO mt623183981692584133 (inputField9ee228, depSelectFieldf77c52, userSelectField39fc3a, datePickerField21e750, inputField73d616, textareaField406675, f_id, f_tenant_id, f_flow_id, f_version, f_flow_task_id, f_flow_state) select inputField9ee228, depSelectFieldf77c52, userSelectField39fc3a, datePickerField21e750, inputField73d616, textareaField406675, f_id, f_tenant_id, f_flow_id, f_version, f_flow_task_id, f_flow_state from ${dbName}.mt623183981692584133 where f_tenant_id = '0';

INSERT INTO mt623417550885093381 (userSelectFieldc1737e, depSelectFieldca3bda, datePickerField6e1b8e, inputField0120f5, textareaField5131eb, textareaField240d59, uploadFileField567e4d, f_id, f_tenant_id, f_flow_id, f_version, f_flow_task_id, f_flow_state) select userSelectFieldc1737e, depSelectFieldca3bda, datePickerField6e1b8e, inputField0120f5, textareaField5131eb, textareaField240d59, uploadFileField567e4d, f_id, f_tenant_id, f_flow_id, f_version, f_flow_task_id, f_flow_state from ${dbName}.mt623417550885093381 where f_tenant_id = '0';

INSERT INTO mt623425084727492613 (inputField16dc57, userSelectFieldd17ae6, depSelectFielde34b42, inputFieldcd3bc7, datePickerField2032c2, uploadFileFieldb4e26c, f_id, f_tenant_id, f_flow_id, f_version, f_flow_task_id, f_flow_state) select inputField16dc57, userSelectFieldd17ae6, depSelectFielde34b42, inputFieldcd3bc7, datePickerField2032c2, uploadFileFieldb4e26c, f_id, f_tenant_id, f_flow_id, f_version, f_flow_task_id, f_flow_state from ${dbName}.mt623425084727492613 where f_tenant_id = '0';

INSERT INTO mt624164005967037317 (inputField44a3a9, userSelectField570fc8, depSelectField0c00ce, datePickerFieldf1981d, inputField5fe3ce, inputField8f47fd, inputField51c3c2, textareaField700cef, datePickerFieldcced1f, f_id, f_tenant_id, f_flow_id, f_version, f_flow_task_id, f_flow_state) select inputField44a3a9, userSelectField570fc8, depSelectField0c00ce, datePickerFieldf1981d, inputField5fe3ce, inputField8f47fd, inputField51c3c2, textareaField700cef, datePickerFieldcced1f, f_id, f_tenant_id, f_flow_id, f_version, f_flow_task_id, f_flow_state from ${dbName}.mt624164005967037317 where f_tenant_id = '0';

INSERT INTO mt624165616286172037 (inputField5facef, userSelectFieldd6fa6c, depSelectField0312fd, inputFielda924aa, datePickerField2f5617, selectField1ce6ab, textareaField0ef029, f_id, f_tenant_id, f_flow_id, f_version, f_flow_task_id, f_flow_state) select inputField5facef, userSelectFieldd6fa6c, depSelectField0312fd, inputFielda924aa, datePickerField2f5617, selectField1ce6ab, textareaField0ef029, f_id, f_tenant_id, f_flow_id, f_version, f_flow_task_id, f_flow_state from ${dbName}.mt624165616286172037 where f_tenant_id = '0';

INSERT INTO mt797103698193940997 (inputField5a78a5, inputField4af36e, f_id, f_tenant_id, f_flow_id, f_version, f_flow_task_id, f_flow_state) select inputField5a78a5, inputField4af36e, f_id, f_tenant_id, f_flow_id, f_version, f_flow_task_id, f_flow_state from ${dbName}.mt797103698193940997 where f_tenant_id = '0';

INSERT INTO mt797379549791781445 (inputField4266e0, inputNumberField6cf30f, selectField435cd1, f_id, f_tenant_id, f_flow_id, f_version, f_flow_task_id, f_flow_state) select inputField4266e0, inputNumberField6cf30f, selectField435cd1, f_id, f_tenant_id, f_flow_id, f_version, f_flow_task_id, f_flow_state from ${dbName}.mt797379549791781445 where f_tenant_id = '0';

INSERT INTO mt797382937677922885 (inputFieldec72ef, selectFielddc36df, inputNumberFieldd179b0, uploadImgField61193d, datePickerFieldc1e9e9, textareaFieldf97659, f_id, f_tenant_id, f_flow_id, f_version, f_flow_task_id, f_flow_state) select inputFieldec72ef, selectFielddc36df, inputNumberFieldd179b0, uploadImgField61193d, datePickerFieldc1e9e9, textareaFieldf97659, f_id, f_tenant_id, f_flow_id, f_version, f_flow_task_id, f_flow_state from ${dbName}.mt797382937677922885 where f_tenant_id = '0';

INSERT INTO mt797382950151782981 (inputFieldec72ef, selectFielddc36df, inputNumberFieldd179b0, uploadImgField61193d, datePickerFieldc1e9e9, textareaFieldf97659, f_id, f_tenant_id, f_flow_id, f_version, f_flow_task_id, f_flow_state) select inputFieldec72ef, selectFielddc36df, inputNumberFieldd179b0, uploadImgField61193d, datePickerFieldc1e9e9, textareaFieldf97659, f_id, f_tenant_id, f_flow_id, f_version, f_flow_task_id, f_flow_state from ${dbName}.mt797382950151782981 where f_tenant_id = '0';

INSERT INTO mt797437062755123781 (inputFieldd38768, inputNumberField564350, radioFieldfcfa73, f_id, f_tenant_id, f_flow_id, f_version, f_flow_task_id, f_flow_state) select inputFieldd38768, inputNumberField564350, radioFieldfcfa73, f_id, f_tenant_id, f_flow_id, f_version, f_flow_task_id, f_flow_state from ${dbName}.mt797437062755123781 where f_tenant_id = '0';

INSERT INTO mt797437237917647429 (relationFormField75c250, f_id, f_tenant_id, f_flow_id, f_version, f_flow_task_id, f_flow_state) select relationFormField75c250, f_id, f_tenant_id, f_flow_id, f_version, f_flow_task_id, f_flow_state from ${dbName}.mt797437237917647429 where f_tenant_id = '0';

INSERT INTO mt797444613244715589 (inputFieldfc8164, inputNumberFieldbb7f3d, f_id, f_tenant_id, f_flow_id, f_version, f_flow_task_id, f_flow_state) select inputFieldfc8164, inputNumberFieldbb7f3d, f_id, f_tenant_id, f_flow_id, f_version, f_flow_task_id, f_flow_state from ${dbName}.mt797444613244715589 where f_tenant_id = '0';

INSERT INTO mt797460209277600325 (selectField2cc5ab, inputField794699, inputNumberFielde4a29e, inputField2133b4, f_id, f_tenant_id, f_flow_id, f_version, f_flow_task_id, f_flow_state) select selectField2cc5ab, inputField794699, inputNumberFielde4a29e, inputField2133b4, f_id, f_tenant_id, f_flow_id, f_version, f_flow_task_id, f_flow_state from ${dbName}.mt797460209277600325 where f_tenant_id = '0';

INSERT INTO mt797473624935105093 (inputField40892b, inputFieldacd3c9, inputNumberFieldfacaf1, inputNumberField8d0ad6, f_id, f_tenant_id, f_flow_id, f_version, f_flow_task_id, f_flow_state) select inputField40892b, inputFieldacd3c9, inputNumberFieldfacaf1, inputNumberField8d0ad6, f_id, f_tenant_id, f_flow_id, f_version, f_flow_task_id, f_flow_state from ${dbName}.mt797473624935105093 where f_tenant_id = '0';

INSERT INTO report_charts (ID, QYBM, FXDMC, FXDJ, PGRY, PGRQ, FXFXFF, LECE, LECC, LSL, LSS, PGFXZ, FPRQ, STATUS, createDate, f_tenant_id) select ID, QYBM, FXDMC, FXDJ, PGRY, PGRQ, FXFXFF, LECE, LECC, LSL, LSS, PGFXZ, FPRQ, STATUS, createDate, f_tenant_id from ${dbName}.report_charts where f_tenant_id = '0';

INSERT INTO report_department (id, departmentName, departmentNum, organizationName, f_tenant_id) select id, departmentName, departmentNum, organizationName, f_tenant_id from ${dbName}.report_department where f_tenant_id = '0';

INSERT INTO report_template (f_id, f_version_id, f_full_name, f_en_code, f_category, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id, f_allow_export, f_allow_print, f_platform_release, f_allow_watermark, f_watermark_config, f_system_id) select f_id, f_version_id, f_full_name, f_en_code, f_category, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id, f_allow_export, f_allow_print, f_platform_release, f_allow_watermark, f_watermark_config, f_system_id from ${dbName}.report_template where f_tenant_id = '0';

INSERT INTO report_user (id, username, education, sex, salary, departmentnum, peoplenum, month, year, f_tenant_id) select id, username, education, sex, salary, departmentnum, peoplenum, month, year, f_tenant_id from ${dbName}.report_user where f_tenant_id = '0';

INSERT INTO report_version (f_id, f_template_id, f_state, f_version, f_cells, f_snapshot, f_query_list, f_convert_config, f_sort_code, f_description, f_enabled_mark, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id, f_sort_list, f_column_list, f_fence_list) select f_id, f_template_id, f_state, f_version, f_cells, f_snapshot, f_query_list, f_convert_config, f_sort_code, f_description, f_enabled_mark, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id, f_sort_list, f_column_list, f_fence_list from ${dbName}.report_version where f_tenant_id = '0';

INSERT INTO test_carapplication (F_Id, F_Applicationno, F_Applicant, F_Applicantdate, f_Destination, F_Startdate, F_Enddate, F_Vehiclenumber, F_Driver, F_Estimated, F_Entourage, F_Reasons, F_Remarks, F_CreatorUserId, F_CreatorTime, F_LastModifyTime, F_LastModifyUserId, f_tenant_id) select F_Id, F_Applicationno, F_Applicant, F_Applicantdate, f_Destination, F_Startdate, F_Enddate, F_Vehiclenumber, F_Driver, F_Estimated, F_Entourage, F_Reasons, F_Remarks, F_CreatorUserId, F_CreatorTime, F_LastModifyTime, F_LastModifyUserId, f_tenant_id from ${dbName}.test_carapplication where f_tenant_id = '0';

INSERT INTO test_cost (F_Id, F_Reimbursementid, F_Cost_classes, F_Amount, F_Remarks, f_tenant_id) select F_Id, F_Reimbursementid, F_Cost_classes, F_Amount, F_Remarks, f_tenant_id from ${dbName}.test_cost where f_tenant_id = '0';

INSERT INTO test_customer (F_Id, F_SortCode, F_Depname, F_Username, F_Type, F_Grade, F_Customername, F_Leveladdress, F_Channel, F_Trade, F_Nature, F_Model, F_Address, F_CreatorTime, F_CreatorUserId, F_LastModifyTime, F_LastModifyUserId, f_tenant_id, f_flow_id, f_flow_task_id, f_inte_assistant, f_flow_state) select F_Id, F_SortCode, F_Depname, F_Username, F_Type, F_Grade, F_Customername, F_Leveladdress, F_Channel, F_Trade, F_Nature, F_Model, F_Address, F_CreatorTime, F_CreatorUserId, F_LastModifyTime, F_LastModifyUserId, f_tenant_id, f_flow_id, f_flow_task_id, f_inte_assistant, f_flow_state from ${dbName}.test_customer where f_tenant_id = '0';

INSERT INTO test_details (F_Id, F_Receivableid, F_Month, F_Rent, F_Water_rent, F_Powerrate, F_Property, F_Cleaning, F_Pollutant, F_Totalbilling, F_CreatorTime, F_CreatorUserId, f_tenant_id) select F_Id, F_Receivableid, F_Month, F_Rent, F_Water_rent, F_Powerrate, F_Property, F_Cleaning, F_Pollutant, F_Totalbilling, F_CreatorTime, F_CreatorUserId, f_tenant_id from ${dbName}.test_details where f_tenant_id = '0';

INSERT INTO test_position (F_Id, F_Applys, F_Dep_name, F_Station_name, F_Arrival_Date, F_Drade, F_Worknature, F_Stationpay, F_Add_number, F_Education, F_Gender, F_Working_seniority, F_Marriage, F_Age, F_Stationpays, F_Duty, F_Stationask, F_Stationkey, F_Creator_Time, F_Creator_UserId, F_LastModify_Time, F_LastModify_UserId, f_tenant_id, f_flow_id, f_flow_task_id, f_inte_assistant) select F_Id, F_Applys, F_Dep_name, F_Station_name, F_Arrival_Date, F_Drade, F_Worknature, F_Stationpay, F_Add_number, F_Education, F_Gender, F_Working_seniority, F_Marriage, F_Age, F_Stationpays, F_Duty, F_Stationask, F_Stationkey, F_Creator_Time, F_Creator_UserId, F_LastModify_Time, F_LastModify_UserId, f_tenant_id, f_flow_id, f_flow_task_id, f_inte_assistant from ${dbName}.test_position where f_tenant_id = '0';

INSERT INTO test_projects (F_Id, F_FlowId, F_Projectname, F_Projecttype, F_Projectcode, F_Projectfunding, F_Depname, F_Person, F_Degree, F_CreatorTime, F_CreatorUserId, F_LastModifyTime, F_LastModifyUserId, billno, f_tenant_id, f_flow_task_id, f_flow_id) select F_Id, F_FlowId, F_Projectname, F_Projecttype, F_Projectcode, F_Projectfunding, F_Depname, F_Person, F_Degree, F_CreatorTime, F_CreatorUserId, F_LastModifyTime, F_LastModifyUserId, billno, f_tenant_id, f_flow_task_id, f_flow_id from ${dbName}.test_projects where f_tenant_id = '0';

INSERT INTO test_purchase (F_Id, F_Purchase_number, F_Sort_Code, F_Applys, F_Dep_Name, F_Purchase, F_Reasons, F_Remarks, F_CreatorTime, F_CreatorUserId, F_LastModifyTime, F_LastModifyUserId, F_Descz, F_sasa, F_asad, f_tenant_id, f_flow_id, f_flow_task_id, f_inte_assistant) select F_Id, F_Purchase_number, F_Sort_Code, F_Applys, F_Dep_Name, F_Purchase, F_Reasons, F_Remarks, F_CreatorTime, F_CreatorUserId, F_LastModifyTime, F_LastModifyUserId, F_Descz, F_sasa, F_asad, f_tenant_id, f_flow_id, f_flow_task_id, f_inte_assistant from ${dbName}.test_purchase where f_tenant_id = '0';

INSERT INTO test_purchase_form (F_Id, F_FlowId, F_Supplier_code, F_SortCode, F_Buyer, F_Depname, F_Purchase_Date, F_Statuss, F_Totals, F_Supplier, F_Phone, F_Add_ress, F_Creator_Time, F_CreatorUserId, F_LastModifyTime, F_LastModifyUserId, f_tenant_id, f_flow_task_id, f_flow_id) select F_Id, F_FlowId, F_Supplier_code, F_SortCode, F_Buyer, F_Depname, F_Purchase_Date, F_Statuss, F_Totals, F_Supplier, F_Phone, F_Add_ress, F_Creator_Time, F_CreatorUserId, F_LastModifyTime, F_LastModifyUserId, f_tenant_id, f_flow_task_id, f_flow_id from ${dbName}.test_purchase_form where f_tenant_id = '0';

INSERT INTO test_purchase_form_order (F_Id, F_Purchase_id, F_Product, F_Product_name_2, F_Product_code, F_Product_Category, F_Specifications, F_Unit, F_Unitprice, F_Discount, F_Actualunit_price_name, F_Numbers, F_CreatorTime, F_CreatorUserId, f_tenant_id) select F_Id, F_Purchase_id, F_Product, F_Product_name_2, F_Product_code, F_Product_Category, F_Specifications, F_Unit, F_Unitprice, F_Discount, F_Actualunit_price_name, F_Numbers, F_CreatorTime, F_CreatorUserId, f_tenant_id from ${dbName}.test_purchase_form_order where f_tenant_id = '0';

INSERT INTO test_purchaseorder (F_Id, F_Purchaseid, F_Product, F_Product_name, F_Product_Code, F_Product_category, F_Specifications, F_Unit, F_Numbers, F_CreatorTime, F_CreatorUserId, f_tenant_id) select F_Id, F_Purchaseid, F_Product, F_Product_name, F_Product_Code, F_Product_category, F_Specifications, F_Unit, F_Numbers, F_CreatorTime, F_CreatorUserId, f_tenant_id from ${dbName}.test_purchaseorder where f_tenant_id = '0';

INSERT INTO test_receivable (F_Id, F_Building, F_Room, F_Company_name, F_Userid, F_Phone, F_Ost, F_Sort_Code, F_EnabledMark, F_CreatorTime, F_CreatorUserId, F_LastModifyTime, F_LastModifyUserId, f_tenant_id, f_version, f_flowtaskid, f_flow_id, f_flow_task_id, f_inte_assistant, f_flow_state) select F_Id, F_Building, F_Room, F_Company_name, F_Userid, F_Phone, F_Ost, F_Sort_Code, F_EnabledMark, F_CreatorTime, F_CreatorUserId, F_LastModifyTime, F_LastModifyUserId, f_tenant_id, f_version, f_flowtaskid, f_flow_id, f_flow_task_id, f_inte_assistant, f_flow_state from ${dbName}.test_receivable where f_tenant_id = '0';

INSERT INTO test_reimbursement (F_Id, F_Reimburse_ment, F_Reimbursement_date_AP, F_Userid, F_Dep_Name, F_Totala_Mount, F_Reasons, F_Remarks, F_CreatorTime, F_CreatorUserId, F_LastModify_Time, F_LastModify_UserId, f_tenant_id) select F_Id, F_Reimburse_ment, F_Reimbursement_date_AP, F_Userid, F_Dep_Name, F_Totala_Mount, F_Reasons, F_Remarks, F_CreatorTime, F_CreatorUserId, F_LastModify_Time, F_LastModify_UserId, f_tenant_id from ${dbName}.test_reimbursement where f_tenant_id = '0';

INSERT INTO test_subpackage (F_Id, F_Sort_Code, F_Applys, F_Arrival_Date, F_Project_s, F_Dep_name_A, F_Contractor, F_Signer, F_Firstparty, F_Contract, F_Contract_number, F_Contract_date, F_Start_date_AA, F_Enddate_QP, F_Contract_money, F_Remarks, F_fujian, F_Invoiced, F_CreatorUserId, F_CreatorTime, F_LastModifyTime, F_LastModifyUserId, f_tenant_id, f_flowid, f_flow_task_id, f_flow_id) select F_Id, F_Sort_Code, F_Applys, F_Arrival_Date, F_Project_s, F_Dep_name_A, F_Contractor, F_Signer, F_Firstparty, F_Contract, F_Contract_number, F_Contract_date, F_Start_date_AA, F_Enddate_QP, F_Contract_money, F_Remarks, F_fujian, F_Invoiced, F_CreatorUserId, F_CreatorTime, F_LastModifyTime, F_LastModifyUserId, f_tenant_id, f_flowid, f_flow_task_id, f_flow_id from ${dbName}.test_subpackage where f_tenant_id = '0';

INSERT INTO test_vehicleinfo (F_Id, F_SortCode, F_Numberplate, F_Brand, F_Model, F_Type, F_Colour, F_Number, F_Purchaseprice, F_Purchasedate, F_Subordinate, F_Depname, F_EnableMark, F_Mileagetraveled, F_Credentials, F_Remarks, F_CreatorTime, F_CreatorUserId, F_LastModifyTime, F_LastModifyUserId, f_tenant_id) select F_Id, F_SortCode, F_Numberplate, F_Brand, F_Model, F_Type, F_Colour, F_Number, F_Purchaseprice, F_Purchasedate, F_Subordinate, F_Depname, F_EnableMark, F_Mileagetraveled, F_Credentials, F_Remarks, F_CreatorTime, F_CreatorUserId, F_LastModifyTime, F_LastModifyUserId, f_tenant_id from ${dbName}.test_vehicleinfo where f_tenant_id = '0';

INSERT INTO test_warehousing (F_Id, F_Purchase_number, F_Sort_Code, F_Applys, F_Dep_name, F_Purchase, F_Creator_Time, F_Creator_UserId, F_LastModify_time, F_LastModifyUserId, f_tenant_id) select F_Id, F_Purchase_number, F_Sort_Code, F_Applys, F_Dep_name, F_Purchase, F_Creator_Time, F_Creator_UserId, F_LastModify_time, F_LastModifyUserId, f_tenant_id from ${dbName}.test_warehousing where f_tenant_id = '0';

INSERT INTO test_warehousingorder (F_Id, F_Purchaseid, F_Product, F_Product_name, F_Product_Code, F_Product_category_bb, F_Specifications, F_Unit, F_Actualunitprice, F_Numbers, F_Creator_Time, F_CreatorUserId, f_tenant_id) select F_Id, F_Purchaseid, F_Product, F_Product_name, F_Product_Code, F_Product_category_bb, F_Specifications, F_Unit, F_Actualunitprice, F_Numbers, F_Creator_Time, F_CreatorUserId, f_tenant_id from ${dbName}.test_warehousingorder where f_tenant_id = '0';

INSERT INTO undo_log (branch_id, xid, context, rollback_info, log_status, log_created, log_modified, ext, f_tenant_id) select branch_id, xid, context, rollback_info, log_status, log_created, log_modified, ext, f_tenant_id from ${dbName}.undo_log where f_tenant_id = '0';

INSERT INTO wform_applybanquet (F_Id, F_FlowId, F_FlowTitle, F_FlowUrgent, F_BillNo, F_ApplyUser, F_Position, F_ApplyDate, F_BanquetNum, F_BanquetPeople, F_Total, F_Place, F_ExpectedCost, F_Description, f_tenant_id, f_flow_id) select F_Id, F_FlowId, F_FlowTitle, F_FlowUrgent, F_BillNo, F_ApplyUser, F_Position, F_ApplyDate, F_BanquetNum, F_BanquetPeople, F_Total, F_Place, F_ExpectedCost, F_Description, f_tenant_id, f_flow_id from ${dbName}.wform_applybanquet where f_tenant_id = '0';

INSERT INTO wform_applydelivergoods (F_Id, F_FlowId, F_FlowTitle, F_FlowUrgent, F_BillNo, F_CustomerName, F_Contacts, F_ContactPhone, F_CustomerAddres, F_GoodsBelonged, F_InvoiceDate, F_FreightCompany, F_DeliveryType, F_RransportNum, F_FreightCharges, F_CargoInsurance, F_Description, F_InvoiceValue, f_tenant_id, f_flow_id) select F_Id, F_FlowId, F_FlowTitle, F_FlowUrgent, F_BillNo, F_CustomerName, F_Contacts, F_ContactPhone, F_CustomerAddres, F_GoodsBelonged, F_InvoiceDate, F_FreightCompany, F_DeliveryType, F_RransportNum, F_FreightCharges, F_CargoInsurance, F_Description, F_InvoiceValue, f_tenant_id, f_flow_id from ${dbName}.wform_applydelivergoods where f_tenant_id = '0';

INSERT INTO wform_applydelivergoodsentry (F_Id, F_InvoiceId, F_GoodsName, F_Specifications, F_Unit, F_Qty, F_Price, F_Amount, F_Description, F_SortCode, f_tenant_id) select F_Id, F_InvoiceId, F_GoodsName, F_Specifications, F_Unit, F_Qty, F_Price, F_Amount, F_Description, F_SortCode, f_tenant_id from ${dbName}.wform_applydelivergoodsentry where f_tenant_id = '0';

INSERT INTO wform_applymeeting (F_Id, F_FlowId, F_FlowTitle, F_FlowUrgent, F_BillNo, F_ApplyUser, F_Position, F_ConferenceName, F_ConferenceTheme, F_ConferenceType, F_EstimatePeople, F_ConferenceRoom, F_Administrator, F_LookPeople, F_Memo, F_Attendees, F_ApplyMaterial, F_EstimatedAmount, F_OtherAttendee, F_StartDate, F_EndDate, F_FileJson, F_Describe, f_tenant_id, f_flow_id) select F_Id, F_FlowId, F_FlowTitle, F_FlowUrgent, F_BillNo, F_ApplyUser, F_Position, F_ConferenceName, F_ConferenceTheme, F_ConferenceType, F_EstimatePeople, F_ConferenceRoom, F_Administrator, F_LookPeople, F_Memo, F_Attendees, F_ApplyMaterial, F_EstimatedAmount, F_OtherAttendee, F_StartDate, F_EndDate, F_FileJson, F_Describe, f_tenant_id, f_flow_id from ${dbName}.wform_applymeeting where f_tenant_id = '0';

INSERT INTO wform_archivalborrow (F_Id, F_FlowId, F_FlowTitle, F_FlowUrgent, F_BillNo, F_ApplyUser, F_BorrowingDepartment, F_ArchivesName, F_ArchivalAttributes, F_BorrowMode, F_ApplyReason, F_ArchivesId, F_BorrowingDate, F_ReturnDate, f_tenant_id, f_flow_id) select F_Id, F_FlowId, F_FlowTitle, F_FlowUrgent, F_BillNo, F_ApplyUser, F_BorrowingDepartment, F_ArchivesName, F_ArchivalAttributes, F_BorrowMode, F_ApplyReason, F_ArchivesId, F_BorrowingDate, F_ReturnDate, f_tenant_id, f_flow_id from ${dbName}.wform_archivalborrow where f_tenant_id = '0';

INSERT INTO wform_articleswarehous (F_Id, F_FlowId, F_FlowTitle, F_FlowUrgent, F_BillNo, F_ApplyUser, F_Department, F_Articles, F_Classification, F_ArticlesId, F_Company, F_EstimatePeople, F_ApplyReasons, F_ApplyDate, f_tenant_id, f_flow_id) select F_Id, F_FlowId, F_FlowTitle, F_FlowUrgent, F_BillNo, F_ApplyUser, F_Department, F_Articles, F_Classification, F_ArticlesId, F_Company, F_EstimatePeople, F_ApplyReasons, F_ApplyDate, f_tenant_id, f_flow_id from ${dbName}.wform_articleswarehous where f_tenant_id = '0';

INSERT INTO wform_batchpack (F_Id, F_FlowId, F_FlowTitle, F_FlowUrgent, F_BillNo, F_ProductName, F_Production, F_Compactor, F_CompactorDate, F_Standard, F_WarehousNo, F_ProductionQuty, F_OperationDate, F_Regulations, F_Packing, F_Description, f_tenant_id, f_flow_id) select F_Id, F_FlowId, F_FlowTitle, F_FlowUrgent, F_BillNo, F_ProductName, F_Production, F_Compactor, F_CompactorDate, F_Standard, F_WarehousNo, F_ProductionQuty, F_OperationDate, F_Regulations, F_Packing, F_Description, f_tenant_id, f_flow_id from ${dbName}.wform_batchpack where f_tenant_id = '0';

INSERT INTO wform_batchtable (F_Id, F_FlowId, F_FlowTitle, F_FlowUrgent, F_BillNo, F_FileTitle, F_DraftedPerson, F_FillNum, F_SendUnit, F_Typing, F_WritingDate, F_ShareNum, F_FileJson, F_Description, f_tenant_id, f_flow_id) select F_Id, F_FlowId, F_FlowTitle, F_FlowUrgent, F_BillNo, F_FileTitle, F_DraftedPerson, F_FillNum, F_SendUnit, F_Typing, F_WritingDate, F_ShareNum, F_FileJson, F_Description, f_tenant_id, f_flow_id from ${dbName}.wform_batchtable where f_tenant_id = '0';

INSERT INTO wform_conbilling (F_Id, F_FlowId, F_FlowTitle, F_FlowUrgent, F_BillNo, F_Drawer, F_BillDate, F_CompanyName, F_ConName, F_Bank, F_Amount, F_BillAmount, F_TaxId, F_InvoiceId, F_InvoAddress, F_PayAmount, F_FileJson, F_Description, f_tenant_id, f_flow_id) select F_Id, F_FlowId, F_FlowTitle, F_FlowUrgent, F_BillNo, F_Drawer, F_BillDate, F_CompanyName, F_ConName, F_Bank, F_Amount, F_BillAmount, F_TaxId, F_InvoiceId, F_InvoAddress, F_PayAmount, F_FileJson, F_Description, f_tenant_id, f_flow_id from ${dbName}.wform_conbilling where f_tenant_id = '0';

INSERT INTO wform_contractapproval (F_Id, F_FlowId, F_FlowTitle, F_FlowUrgent, F_BillNo, F_FirstPartyUnit, F_SecondPartyUnit, F_FirstPartyPerson, F_SecondPartyPerson, F_FirstPartyContact, F_SecondPartyContact, F_ContractName, F_ContractClass, F_ContractType, F_ContractId, F_BusinessPerson, F_IncomeAmount, F_InputPerson, F_FileJson, F_PrimaryCoverage, F_Description, F_SigningDate, F_StartDate, F_EndDate, f_tenant_id, f_flow_id) select F_Id, F_FlowId, F_FlowTitle, F_FlowUrgent, F_BillNo, F_FirstPartyUnit, F_SecondPartyUnit, F_FirstPartyPerson, F_SecondPartyPerson, F_FirstPartyContact, F_SecondPartyContact, F_ContractName, F_ContractClass, F_ContractType, F_ContractId, F_BusinessPerson, F_IncomeAmount, F_InputPerson, F_FileJson, F_PrimaryCoverage, F_Description, F_SigningDate, F_StartDate, F_EndDate, f_tenant_id, f_flow_id from ${dbName}.wform_contractapproval where f_tenant_id = '0';

INSERT INTO wform_contractapprovalsheet (F_Id, F_FlowId, F_FlowTitle, F_FlowUrgent, F_BillNo, F_ApplyUser, F_ApplyDate, F_ContractId, F_ContractNum, F_FirstParty, F_SecondParty, F_ContractName, F_ContractType, F_PersonCharge, F_LeadDepartment, F_SignArea, F_IncomeAmount, F_TotalExpenditure, F_ContractPeriod, F_PaymentMethod, F_BudgetaryApproval, F_StartContractDate, F_EndContractDate, F_FileJson, F_ContractContent, f_tenant_id, f_flow_id) select F_Id, F_FlowId, F_FlowTitle, F_FlowUrgent, F_BillNo, F_ApplyUser, F_ApplyDate, F_ContractId, F_ContractNum, F_FirstParty, F_SecondParty, F_ContractName, F_ContractType, F_PersonCharge, F_LeadDepartment, F_SignArea, F_IncomeAmount, F_TotalExpenditure, F_ContractPeriod, F_PaymentMethod, F_BudgetaryApproval, F_StartContractDate, F_EndContractDate, F_FileJson, F_ContractContent, f_tenant_id, f_flow_id from ${dbName}.wform_contractapprovalsheet where f_tenant_id = '0';

INSERT INTO wform_debitbill (F_Id, F_FlowId, F_FlowTitle, F_FlowUrgent, F_BillNo, F_Departmental, F_ApplyDate, F_StaffName, F_StaffPost, F_StaffId, F_LoanMode, F_AmountDebit, F_TransferAccount, F_RepaymentBill, F_TeachingDate, F_PaymentMethod, F_Reason, f_tenant_id, f_flow_id) select F_Id, F_FlowId, F_FlowTitle, F_FlowUrgent, F_BillNo, F_Departmental, F_ApplyDate, F_StaffName, F_StaffPost, F_StaffId, F_LoanMode, F_AmountDebit, F_TransferAccount, F_RepaymentBill, F_TeachingDate, F_PaymentMethod, F_Reason, f_tenant_id, f_flow_id from ${dbName}.wform_debitbill where f_tenant_id = '0';

INSERT INTO wform_documentapproval (F_Id, F_FlowId, F_FlowTitle, F_FlowUrgent, F_BillNo, F_FileName, F_DraftedPerson, F_ServiceUnit, F_FillPreparation, F_FillNum, F_ReceiptDate, F_FileJson, F_ModifyOpinion, f_tenant_id, f_flow_id) select F_Id, F_FlowId, F_FlowTitle, F_FlowUrgent, F_BillNo, F_FileName, F_DraftedPerson, F_ServiceUnit, F_FillPreparation, F_FillNum, F_ReceiptDate, F_FileJson, F_ModifyOpinion, f_tenant_id, f_flow_id from ${dbName}.wform_documentapproval where f_tenant_id = '0';

INSERT INTO wform_documentsigning (F_Id, F_FlowId, F_FlowTitle, F_FlowUrgent, F_BillNo, F_FileName, F_FillNum, F_DraftedPerson, F_Reader, F_FillPreparation, F_CheckDate, F_PublicationDate, F_FileJson, F_DocumentContent, F_AdviceColumn, f_tenant_id, f_flow_id) select F_Id, F_FlowId, F_FlowTitle, F_FlowUrgent, F_BillNo, F_FileName, F_FillNum, F_DraftedPerson, F_Reader, F_FillPreparation, F_CheckDate, F_PublicationDate, F_FileJson, F_DocumentContent, F_AdviceColumn, f_tenant_id, f_flow_id from ${dbName}.wform_documentsigning where f_tenant_id = '0';

INSERT INTO wform_expenseexpenditure (F_Id, F_FlowId, F_FlowTitle, F_FlowUrgent, F_BillNo, F_ApplyUser, F_Department, F_ApplyDate, F_ContractNum, F_NonContract, F_AccountOpeningBank, F_BankAccount, F_OpenAccount, F_Total, F_PaymentMethod, F_AmountPayment, F_Description, f_tenant_id, f_flow_id) select F_Id, F_FlowId, F_FlowTitle, F_FlowUrgent, F_BillNo, F_ApplyUser, F_Department, F_ApplyDate, F_ContractNum, F_NonContract, F_AccountOpeningBank, F_BankAccount, F_OpenAccount, F_Total, F_PaymentMethod, F_AmountPayment, F_Description, f_tenant_id, f_flow_id from ${dbName}.wform_expenseexpenditure where f_tenant_id = '0';

INSERT INTO wform_finishedproduct (F_Id, F_FlowId, F_FlowTitle, F_FlowUrgent, F_BillNo, F_WarehouseName, F_Warehouse, F_Description, F_ReservoirDate, f_tenant_id, f_flow_id) select F_Id, F_FlowId, F_FlowTitle, F_FlowUrgent, F_BillNo, F_WarehouseName, F_Warehouse, F_Description, F_ReservoirDate, f_tenant_id, f_flow_id from ${dbName}.wform_finishedproduct where f_tenant_id = '0';

INSERT INTO wform_finishedproductentry (F_Id, F_WarehouseId, F_GoodsName, F_Specifications, F_Unit, F_Qty, F_Price, F_Amount, F_Description, F_SortCode, f_tenant_id) select F_Id, F_WarehouseId, F_GoodsName, F_Specifications, F_Unit, F_Qty, F_Price, F_Amount, F_Description, F_SortCode, f_tenant_id from ${dbName}.wform_finishedproductentry where f_tenant_id = '0';

INSERT INTO wform_incomerecognition (F_Id, F_FlowId, F_FlowTitle, F_FlowUrgent, F_BillNo, F_SettlementMonth, F_CustomerName, F_ContractNum, F_TotalAmount, F_MoneyBank, F_ActualAmount, F_ContactName, F_ContacPhone, F_ContactQQ, F_UnpaidAmount, F_AmountPaid, F_Description, F_PaymentDate, f_tenant_id, f_flow_id) select F_Id, F_FlowId, F_FlowTitle, F_FlowUrgent, F_BillNo, F_SettlementMonth, F_CustomerName, F_ContractNum, F_TotalAmount, F_MoneyBank, F_ActualAmount, F_ContactName, F_ContacPhone, F_ContactQQ, F_UnpaidAmount, F_AmountPaid, F_Description, F_PaymentDate, f_tenant_id, f_flow_id from ${dbName}.wform_incomerecognition where f_tenant_id = '0';

INSERT INTO wform_leaveapply (F_Id, F_FlowId, F_FlowTitle, F_FlowUrgent, F_BillNo, F_ApplyUser, F_ApplyDept, F_ApplyPost, F_LeaveType, F_LeaveReason, F_LeaveDayCount, F_LeaveHour, F_FileJson, F_Description, F_ApplyDate, F_LeaveStartTime, F_LeaveEndTime, f_tenant_id) select F_Id, F_FlowId, F_FlowTitle, F_FlowUrgent, F_BillNo, F_ApplyUser, F_ApplyDept, F_ApplyPost, F_LeaveType, F_LeaveReason, F_LeaveDayCount, F_LeaveHour, F_FileJson, F_Description, F_ApplyDate, F_LeaveStartTime, F_LeaveEndTime, f_tenant_id from ${dbName}.wform_leaveapply where f_tenant_id = '0';

INSERT INTO wform_letterservice (F_Id, F_FlowId, F_FlowTitle, F_FlowUrgent, F_BillNo, F_HostUnit, F_Title, F_IssuedNum, F_WritingDate, F_ShareNum, F_MainDelivery, F_Copy, F_FileJson, f_tenant_id, f_flow_id) select F_Id, F_FlowId, F_FlowTitle, F_FlowUrgent, F_BillNo, F_HostUnit, F_Title, F_IssuedNum, F_WritingDate, F_ShareNum, F_MainDelivery, F_Copy, F_FileJson, f_tenant_id, f_flow_id from ${dbName}.wform_letterservice where f_tenant_id = '0';

INSERT INTO wform_materialrequisition (F_Id, F_FlowId, F_FlowTitle, F_FlowUrgent, F_BillNo, F_LeadPeople, F_LeadDepartment, F_LeadDate, F_Warehouse, F_Description, f_tenant_id, f_flow_id) select F_Id, F_FlowId, F_FlowTitle, F_FlowUrgent, F_BillNo, F_LeadPeople, F_LeadDepartment, F_LeadDate, F_Warehouse, F_Description, f_tenant_id, f_flow_id from ${dbName}.wform_materialrequisition where f_tenant_id = '0';

INSERT INTO wform_materialrequisitionentry (F_Id, F_LeadeId, F_GoodsName, F_Specifications, F_Unit, F_MaterialDemand, F_Proportioning, F_Price, F_Amount, F_Description, F_SortCode, f_tenant_id) select F_Id, F_LeadeId, F_GoodsName, F_Specifications, F_Unit, F_MaterialDemand, F_Proportioning, F_Price, F_Amount, F_Description, F_SortCode, f_tenant_id from ${dbName}.wform_materialrequisitionentry where f_tenant_id = '0';

INSERT INTO wform_monthlyreport (F_Id, F_FlowId, F_FlowTitle, F_FlowUrgent, F_BillNo, F_ApplyUser, F_ApplyDate, F_ApplyDept, F_ApplyPost, F_PlanEndTime, F_OveralEvaluat, F_NPWorkMatter, F_NPFinishTime, F_NFinishMethod, F_FileJson, f_tenant_id, f_flow_id) select F_Id, F_FlowId, F_FlowTitle, F_FlowUrgent, F_BillNo, F_ApplyUser, F_ApplyDate, F_ApplyDept, F_ApplyPost, F_PlanEndTime, F_OveralEvaluat, F_NPWorkMatter, F_NPFinishTime, F_NFinishMethod, F_FileJson, f_tenant_id, f_flow_id from ${dbName}.wform_monthlyreport where f_tenant_id = '0';

INSERT INTO wform_officesupplies (F_Id, F_FlowId, F_FlowTitle, F_FlowUrgent, F_BillNo, F_ApplyUser, F_Department, F_UseStock, F_Classification, F_ArticlesName, F_ArticlesNum, F_ArticlesId, F_ApplyReasons, F_ApplyDate, f_tenant_id, f_flow_id) select F_Id, F_FlowId, F_FlowTitle, F_FlowUrgent, F_BillNo, F_ApplyUser, F_Department, F_UseStock, F_Classification, F_ArticlesName, F_ArticlesNum, F_ArticlesId, F_ApplyReasons, F_ApplyDate, f_tenant_id, f_flow_id from ${dbName}.wform_officesupplies where f_tenant_id = '0';

INSERT INTO wform_outboundorder (F_Id, F_FlowId, F_FlowTitle, F_FlowUrgent, F_BillNo, F_CustomerName, F_Warehouse, F_OutStorage, F_BusinessPeople, F_BusinessType, F_OutboundDate, F_Description, f_tenant_id, f_flow_id) select F_Id, F_FlowId, F_FlowTitle, F_FlowUrgent, F_BillNo, F_CustomerName, F_Warehouse, F_OutStorage, F_BusinessPeople, F_BusinessType, F_OutboundDate, F_Description, f_tenant_id, f_flow_id from ${dbName}.wform_outboundorder where f_tenant_id = '0';

INSERT INTO wform_outboundorderentry (F_Id, F_OutboundId, F_GoodsName, F_Specifications, F_Unit, F_Qty, F_Price, F_Amount, F_Description, F_SortCode, f_tenant_id) select F_Id, F_OutboundId, F_GoodsName, F_Specifications, F_Unit, F_Qty, F_Price, F_Amount, F_Description, F_SortCode, f_tenant_id from ${dbName}.wform_outboundorderentry where f_tenant_id = '0';

INSERT INTO wform_outgoingapply (F_Id, F_FlowId, F_FlowTitle, F_FlowUrgent, F_BillNo, F_ApplyUser, F_Department, F_ApplyDate, F_OutgoingTotle, F_StartTime, F_EndTime, F_Destination, F_FileJson, F_OutgoingCause, f_tenant_id, f_flow_id) select F_Id, F_FlowId, F_FlowTitle, F_FlowUrgent, F_BillNo, F_ApplyUser, F_Department, F_ApplyDate, F_OutgoingTotle, F_StartTime, F_EndTime, F_Destination, F_FileJson, F_OutgoingCause, f_tenant_id, f_flow_id from ${dbName}.wform_outgoingapply where f_tenant_id = '0';

INSERT INTO wform_paydistribution (F_Id, F_FlowId, F_FlowTitle, F_FlowUrgent, F_BillNo, F_Month, F_IssuingUnit, F_Department, F_Position, F_BaseSalary, F_ActualAttendance, F_Allowance, F_IncomeTax, F_Insurance, F_Performance, F_OvertimePay, F_GrossPay, F_Payroll, F_Description, f_tenant_id, f_flow_id) select F_Id, F_FlowId, F_FlowTitle, F_FlowUrgent, F_BillNo, F_Month, F_IssuingUnit, F_Department, F_Position, F_BaseSalary, F_ActualAttendance, F_Allowance, F_IncomeTax, F_Insurance, F_Performance, F_OvertimePay, F_GrossPay, F_Payroll, F_Description, f_tenant_id, f_flow_id from ${dbName}.wform_paydistribution where f_tenant_id = '0';

INSERT INTO wform_paymentapply (F_Id, F_FlowId, F_FlowTitle, F_FlowUrgent, F_BillNo, F_ApplyUser, F_Departmental, F_PurposeName, F_ProjectCategory, F_ProjectLeader, F_OpeningBank, F_BeneficiaryAccount, F_ReceivableContact, F_PaymentUnit, F_ApplyAmount, F_SettlementMethod, F_PaymentType, F_AmountPaid, F_Description, F_ApplyDate, f_tenant_id, f_flow_id) select F_Id, F_FlowId, F_FlowTitle, F_FlowUrgent, F_BillNo, F_ApplyUser, F_Departmental, F_PurposeName, F_ProjectCategory, F_ProjectLeader, F_OpeningBank, F_BeneficiaryAccount, F_ReceivableContact, F_PaymentUnit, F_ApplyAmount, F_SettlementMethod, F_PaymentType, F_AmountPaid, F_Description, F_ApplyDate, f_tenant_id, f_flow_id from ${dbName}.wform_paymentapply where f_tenant_id = '0';

INSERT INTO wform_postbatchtab (F_Id, F_FlowId, F_FlowTitle, F_FlowUrgent, F_BillNo, F_FileTitle, F_DraftedPerson, F_SendUnit, F_WritingNum, F_WritingDate, F_ShareNum, F_FileJson, F_Description, f_tenant_id, f_flow_id) select F_Id, F_FlowId, F_FlowTitle, F_FlowUrgent, F_BillNo, F_FileTitle, F_DraftedPerson, F_SendUnit, F_WritingNum, F_WritingDate, F_ShareNum, F_FileJson, F_Description, f_tenant_id, f_flow_id from ${dbName}.wform_postbatchtab where f_tenant_id = '0';

INSERT INTO wform_procurementmaterial (F_Id, F_FlowId, F_FlowTitle, F_FlowUrgent, F_BillNo, F_ApplyUser, F_Departmental, F_ApplyDate, F_PurchaseUnit, F_DeliveryMode, F_DeliveryAddress, F_PaymentMethod, F_PaymentMoney, F_FileJson, F_Reason, f_tenant_id, f_flow_id) select F_Id, F_FlowId, F_FlowTitle, F_FlowUrgent, F_BillNo, F_ApplyUser, F_Departmental, F_ApplyDate, F_PurchaseUnit, F_DeliveryMode, F_DeliveryAddress, F_PaymentMethod, F_PaymentMoney, F_FileJson, F_Reason, f_tenant_id, f_flow_id from ${dbName}.wform_procurementmaterial where f_tenant_id = '0';

INSERT INTO wform_procurementmaterialentry (F_Id, F_ProcurementId, F_GoodsName, F_Specifications, F_Unit, F_Qty, F_Price, F_Amount, F_Description, F_SortCode, f_tenant_id) select F_Id, F_ProcurementId, F_GoodsName, F_Specifications, F_Unit, F_Qty, F_Price, F_Amount, F_Description, F_SortCode, f_tenant_id from ${dbName}.wform_procurementmaterialentry where f_tenant_id = '0';

INSERT INTO wform_purchaselist (F_Id, F_FlowId, F_FlowTitle, F_FlowUrgent, F_BillNo, F_ApplyUser, F_Departmental, F_VendorName, F_Buyer, F_PurchaseDate, F_Warehouse, F_Telephone, F_PaymentMethod, F_PaymentMoney, F_FileJson, F_Reason, f_tenant_id, f_flow_id) select F_Id, F_FlowId, F_FlowTitle, F_FlowUrgent, F_BillNo, F_ApplyUser, F_Departmental, F_VendorName, F_Buyer, F_PurchaseDate, F_Warehouse, F_Telephone, F_PaymentMethod, F_PaymentMoney, F_FileJson, F_Reason, f_tenant_id, f_flow_id from ${dbName}.wform_purchaselist where f_tenant_id = '0';

INSERT INTO wform_purchaselistentry (F_Id, F_PurchaseId, F_GoodsName, F_Specifications, F_Unit, F_Qty, F_Price, F_Amount, F_Description, F_SortCode, f_tenant_id) select F_Id, F_PurchaseId, F_GoodsName, F_Specifications, F_Unit, F_Qty, F_Price, F_Amount, F_Description, F_SortCode, f_tenant_id from ${dbName}.wform_purchaselistentry where f_tenant_id = '0';

INSERT INTO wform_quotationapproval (F_Id, F_FlowId, F_FlowTitle, F_FlowUrgent, F_BillNo, F_Writer, F_WriteDate, F_CustomerName, F_QuotationType, F_PartnerName, F_StandardFile, F_CustSituation, F_FileJson, F_type, f_tenant_id, f_flow_id) select F_Id, F_FlowId, F_FlowTitle, F_FlowUrgent, F_BillNo, F_Writer, F_WriteDate, F_CustomerName, F_QuotationType, F_PartnerName, F_StandardFile, F_CustSituation, F_FileJson, F_type, f_tenant_id, f_flow_id from ${dbName}.wform_quotationapproval where f_tenant_id = '0';

INSERT INTO wform_receiptprocessing (F_Id, F_FlowId, F_FlowTitle, F_FlowUrgent, F_BillNo, F_FileTitle, F_CommunicationUnit, F_LetterNum, F_ReceiptDate, F_FileJson, f_tenant_id, f_flow_id) select F_Id, F_FlowId, F_FlowTitle, F_FlowUrgent, F_BillNo, F_FileTitle, F_CommunicationUnit, F_LetterNum, F_ReceiptDate, F_FileJson, f_tenant_id, f_flow_id from ${dbName}.wform_receiptprocessing where f_tenant_id = '0';

INSERT INTO wform_receiptsign (F_Id, F_FlowId, F_FlowTitle, F_FlowUrgent, F_BillNo, F_ReceiptTitle, F_Department, F_Collector, F_FileJson, F_ReceiptPaper, F_ReceiptDate, f_tenant_id, f_flow_id) select F_Id, F_FlowId, F_FlowTitle, F_FlowUrgent, F_BillNo, F_ReceiptTitle, F_Department, F_Collector, F_FileJson, F_ReceiptPaper, F_ReceiptDate, f_tenant_id, f_flow_id from ${dbName}.wform_receiptsign where f_tenant_id = '0';

INSERT INTO wform_rewardpunishment (F_Id, F_FlowId, F_FlowTitle, F_FlowUrgent, F_BillNo, F_FullName, F_FillFromDate, F_Department, F_Position, F_RewardPun, F_Reason, f_tenant_id, f_flow_id) select F_Id, F_FlowId, F_FlowTitle, F_FlowUrgent, F_BillNo, F_FullName, F_FillFromDate, F_Department, F_Position, F_RewardPun, F_Reason, f_tenant_id, f_flow_id from ${dbName}.wform_rewardpunishment where f_tenant_id = '0';

INSERT INTO wform_salesorder (F_Id, F_FlowId, F_FlowTitle, F_FlowUrgent, F_BillNo, F_Salesman, F_CustomerName, F_Contacts, F_ContactPhone, F_CustomerAddres, F_TicketNum, F_InvoiceType, F_PaymentMethod, F_PaymentMoney, F_SalesDate, F_FileJson, F_Description, F_TicketDate, f_tenant_id) select F_Id, F_FlowId, F_FlowTitle, F_FlowUrgent, F_BillNo, F_Salesman, F_CustomerName, F_Contacts, F_ContactPhone, F_CustomerAddres, F_TicketNum, F_InvoiceType, F_PaymentMethod, F_PaymentMoney, F_SalesDate, F_FileJson, F_Description, F_TicketDate, f_tenant_id from ${dbName}.wform_salesorder where f_tenant_id = '0';

INSERT INTO wform_salesorderentry (F_Id, F_SalesOrderId, F_GoodsName, F_Specifications, F_Unit, F_Qty, F_Price, F_Amount, F_Description, F_SortCode, f_tenant_id) select F_Id, F_SalesOrderId, F_GoodsName, F_Specifications, F_Unit, F_Qty, F_Price, F_Amount, F_Description, F_SortCode, f_tenant_id from ${dbName}.wform_salesorderentry where f_tenant_id = '0';

INSERT INTO wform_salessupport (F_Id, F_FlowId, F_FlowTitle, F_FlowUrgent, F_BillNo, F_ApplyUser, F_ApplyDate, F_ApplyDept, F_Customer, F_Project, F_PSaleSupInfo, F_StartDate, F_EndDate, F_PSaleSupDays, F_PSalePreDays, F_ConsulManager, F_PSalSupConsul, F_FileJson, F_SalSupConclu, F_ConsultResult, F_IEvaluation, F_Conclusion, f_tenant_id, f_flow_id) select F_Id, F_FlowId, F_FlowTitle, F_FlowUrgent, F_BillNo, F_ApplyUser, F_ApplyDate, F_ApplyDept, F_Customer, F_Project, F_PSaleSupInfo, F_StartDate, F_EndDate, F_PSaleSupDays, F_PSalePreDays, F_ConsulManager, F_PSalSupConsul, F_FileJson, F_SalSupConclu, F_ConsultResult, F_IEvaluation, F_Conclusion, f_tenant_id, f_flow_id from ${dbName}.wform_salessupport where f_tenant_id = '0';

INSERT INTO wform_staffovertime (F_Id, F_FlowId, F_FlowTitle, F_FlowUrgent, F_BillNo, F_ApplyUser, F_Department, F_ApplyDate, F_TotleTime, F_StartTime, F_EndTime, F_Category, F_Cause, f_tenant_id, f_flow_id) select F_Id, F_FlowId, F_FlowTitle, F_FlowUrgent, F_BillNo, F_ApplyUser, F_Department, F_ApplyDate, F_TotleTime, F_StartTime, F_EndTime, F_Category, F_Cause, f_tenant_id, f_flow_id from ${dbName}.wform_staffovertime where f_tenant_id = '0';

INSERT INTO wform_supplementcard (F_Id, F_FlowId, F_FlowTitle, F_FlowUrgent, F_BillNo, F_FullName, F_Department, F_Position, F_Witness, F_SupplementNum, F_Description, F_ApplyDate, F_StartTime, F_EndTime, f_tenant_id, f_flow_id) select F_Id, F_FlowId, F_FlowTitle, F_FlowUrgent, F_BillNo, F_FullName, F_Department, F_Position, F_Witness, F_SupplementNum, F_Description, F_ApplyDate, F_StartTime, F_EndTime, f_tenant_id, f_flow_id from ${dbName}.wform_supplementcard where f_tenant_id = '0';

INSERT INTO wform_travelapply (F_Id, F_FlowId, F_FlowTitle, F_FlowUrgent, F_BillNo, F_TravelMan, F_ApplyDate, F_Departmental, F_Position, F_StartDate, F_EndDate, F_StartPlace, F_Destination, F_PrepaidTravel, F_Description, f_tenant_id, f_flow_id) select F_Id, F_FlowId, F_FlowTitle, F_FlowUrgent, F_BillNo, F_TravelMan, F_ApplyDate, F_Departmental, F_Position, F_StartDate, F_EndDate, F_StartPlace, F_Destination, F_PrepaidTravel, F_Description, f_tenant_id, f_flow_id from ${dbName}.wform_travelapply where f_tenant_id = '0';

INSERT INTO wform_travelreimbursement (F_Id, F_FlowId, F_FlowTitle, F_FlowUrgent, F_BillNo, F_ApplyUser, F_Departmental, F_BillsNum, F_BusinessMission, F_SetOutDate, F_ReturnDate, F_Destination, F_PlaneTicket, F_Fare, F_GetAccommodation, F_TravelAllowance, F_Other, F_Total, F_ReimbursementAmount, F_LoanAmount, F_SumOfMoney, F_TravelerUser, F_VehicleMileage, F_RoadFee, F_ParkingRate, F_MealAllowance, F_BreakdownFee, F_ReimbursementId, F_RailTransit, F_ApplyDate, f_versions, f_flowtaskid, f_tenant_id, f_flow_id) select F_Id, F_FlowId, F_FlowTitle, F_FlowUrgent, F_BillNo, F_ApplyUser, F_Departmental, F_BillsNum, F_BusinessMission, F_SetOutDate, F_ReturnDate, F_Destination, F_PlaneTicket, F_Fare, F_GetAccommodation, F_TravelAllowance, F_Other, F_Total, F_ReimbursementAmount, F_LoanAmount, F_SumOfMoney, F_TravelerUser, F_VehicleMileage, F_RoadFee, F_ParkingRate, F_MealAllowance, F_BreakdownFee, F_ReimbursementId, F_RailTransit, F_ApplyDate, f_versions, f_flowtaskid, f_tenant_id, f_flow_id from ${dbName}.wform_travelreimbursement where f_tenant_id = '0';

INSERT INTO wform_vehicleapply (F_Id, F_FlowId, F_FlowTitle, F_FlowUrgent, F_BillNo, F_CarMan, F_Department, F_PlateNum, F_Destination, F_RoadFee, F_KilometreNum, F_Entourage, F_Description, F_StartDate, F_EndDate, f_tenant_id, f_flow_id) select F_Id, F_FlowId, F_FlowTitle, F_FlowUrgent, F_BillNo, F_CarMan, F_Department, F_PlateNum, F_Destination, F_RoadFee, F_KilometreNum, F_Entourage, F_Description, F_StartDate, F_EndDate, f_tenant_id, f_flow_id from ${dbName}.wform_vehicleapply where f_tenant_id = '0';

INSERT INTO wform_violationhandling (F_Id, F_FlowId, F_FlowTitle, F_FlowUrgent, F_BillNo, F_PlateNum, F_Driver, F_LeadingOfficial, F_ViolationSite, F_ViolationBehavior, F_Deduction, F_AmountMoney, F_Description, F_NoticeDate, F_PeccancyDate, F_LimitDate, f_tenant_id, f_flow_id) select F_Id, F_FlowId, F_FlowTitle, F_FlowUrgent, F_BillNo, F_PlateNum, F_Driver, F_LeadingOfficial, F_ViolationSite, F_ViolationBehavior, F_Deduction, F_AmountMoney, F_Description, F_NoticeDate, F_PeccancyDate, F_LimitDate, f_tenant_id, f_flow_id from ${dbName}.wform_violationhandling where f_tenant_id = '0';

INSERT INTO wform_warehousereceipt (F_Id, F_FlowId, F_FlowTitle, F_FlowUrgent, F_BillNo, F_SupplierName, F_ContactPhone, F_WarehousCategory, F_Warehouse, F_WarehousesPeople, F_DeliveryNo, F_WarehouseNo, F_WarehousDate, f_tenant_id, f_flow_id) select F_Id, F_FlowId, F_FlowTitle, F_FlowUrgent, F_BillNo, F_SupplierName, F_ContactPhone, F_WarehousCategory, F_Warehouse, F_WarehousesPeople, F_DeliveryNo, F_WarehouseNo, F_WarehousDate, f_tenant_id, f_flow_id from ${dbName}.wform_warehousereceipt where f_tenant_id = '0';

INSERT INTO wform_warehousereceiptentry (F_Id, F_WarehouseId, F_GoodsName, F_Specifications, F_Unit, F_Qty, F_Price, F_Amount, F_Description, F_SortCode, f_tenant_id) select F_Id, F_WarehouseId, F_GoodsName, F_Specifications, F_Unit, F_Qty, F_Price, F_Amount, F_Description, F_SortCode, f_tenant_id from ${dbName}.wform_warehousereceiptentry where f_tenant_id = '0';

INSERT INTO wform_workcontactsheet (F_Id, F_FlowId, F_FlowTitle, F_FlowUrgent, F_BillNo, F_DrawPeople, F_IssuingDepartment, F_ServiceDepartment, F_Recipients, F_Coordination, F_FileJson, F_ToDate, F_CollectionDate, f_tenant_id, f_flow_id) select F_Id, F_FlowId, F_FlowTitle, F_FlowUrgent, F_BillNo, F_DrawPeople, F_IssuingDepartment, F_ServiceDepartment, F_Recipients, F_Coordination, F_FileJson, F_ToDate, F_CollectionDate, f_tenant_id, f_flow_id from ${dbName}.wform_workcontactsheet where f_tenant_id = '0';

INSERT INTO wform_zjf_wikxqi (userSelectField101, f_id, f_tenant_id) select userSelectField101, f_id, f_tenant_id from ${dbName}.wform_zjf_wikxqi where f_tenant_id = '0';

INSERT INTO workflow_candidates (f_id, f_node_code, f_task_id, f_handle_id, f_account, f_candidates, f_operator_id, f_type, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) select f_id, f_node_code, f_task_id, f_handle_id, f_account, f_candidates, f_operator_id, f_type, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id from ${dbName}.workflow_candidates where f_tenant_id = '0';

INSERT INTO workflow_circulate (f_id, f_user_id, f_task_id, f_node_code, f_node_name, f_node_id, f_operator_id, f_read, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) select f_id, f_user_id, f_task_id, f_node_code, f_node_name, f_node_id, f_operator_id, f_read, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id from ${dbName}.workflow_circulate where f_tenant_id = '0';

INSERT INTO workflow_comment (f_id, f_task_id, f_reply_id, f_text, f_image, f_file, f_delete_show, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_mark, f_delete_time, f_delete_user_id, f_tenant_id) select f_id, f_task_id, f_reply_id, f_text, f_image, f_file, f_delete_show, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_mark, f_delete_time, f_delete_user_id, f_tenant_id from ${dbName}.workflow_comment where f_tenant_id = '0';

INSERT INTO workflow_common (f_id, f_type, f_flow_id, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_sort_code, f_tenant_id) select f_id, f_type, f_flow_id, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_sort_code, f_tenant_id from ${dbName}.workflow_common where f_tenant_id = '0';

INSERT INTO workflow_delegate (f_id, f_flow_id, f_flow_name, f_start_time, f_end_time, f_user_id, f_user_name, f_type, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) select f_id, f_flow_id, f_flow_name, f_start_time, f_end_time, f_user_id, f_user_name, f_type, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id from ${dbName}.workflow_delegate where f_tenant_id = '0';

INSERT INTO workflow_delegate_info (f_id, f_delegate_id, f_to_user_id, f_to_user_name, f_status, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) select f_id, f_delegate_id, f_to_user_id, f_to_user_name, f_status, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id from ${dbName}.workflow_delegate_info where f_tenant_id = '0';

INSERT INTO workflow_event_log (f_id, f_task_id, f_node_id, f_node_name, f_node_code, f_type, f_up_node, f_interface_id, f_data, f_result, f_status, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) select f_id, f_task_id, f_node_id, f_node_name, f_node_code, f_type, f_up_node, f_interface_id, f_data, f_result, f_status, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id from ${dbName}.workflow_event_log where f_tenant_id = '0';

INSERT INTO workflow_form_relation (f_id, f_flow_id, f_form_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) select f_id, f_flow_id, f_form_id, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id from ${dbName}.workflow_form_relation where f_tenant_id = '0';

INSERT INTO workflow_launch_user (f_id, f_organize_id, f_position_id, f_manager_id, f_superior, f_subordinate, f_task_id, f_department, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id, f_node_code, f_type) select f_id, f_organize_id, f_position_id, f_manager_id, f_superior, f_subordinate, f_task_id, f_department, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id, f_node_code, f_type from ${dbName}.workflow_launch_user where f_tenant_id = '0';

INSERT INTO workflow_node (f_id, f_flow_id, f_form_id, f_node_type, f_node_code, f_node_json, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) select f_id, f_flow_id, f_form_id, f_node_type, f_node_code, f_node_json, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id from ${dbName}.workflow_node where f_tenant_id = '0';

INSERT INTO workflow_node_record (f_id, f_task_id, f_node_id, f_node_code, f_node_name, f_node_status, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id, f_sort_code) select f_id, f_task_id, f_node_id, f_node_code, f_node_name, f_node_status, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id, f_sort_code from ${dbName}.workflow_node_record where f_tenant_id = '0';

INSERT INTO workflow_operator (f_id, f_node_name, f_node_code, f_task_id, f_node_id, f_parent_id, f_handle_time, f_handle_id, f_handle_all, f_handle_status, f_handle_parameter, f_start_handle_time, f_duedate, f_sign_time, f_status, f_instance_id, f_engine_type, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id, f_draft_data, f_completion, f_is_processing) select f_id, f_node_name, f_node_code, f_task_id, f_node_id, f_parent_id, f_handle_time, f_handle_id, f_handle_all, f_handle_status, f_handle_parameter, f_start_handle_time, f_duedate, f_sign_time, f_status, f_instance_id, f_engine_type, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id, f_draft_data, f_completion, f_is_processing from ${dbName}.workflow_operator where f_tenant_id = '0';

INSERT INTO workflow_record (f_id, f_task_id, f_operator_id, f_node_id, f_node_code, f_node_name, f_handle_type, f_handle_id, f_handle_time, f_handle_opinion, f_handle_user_id, f_sign_img, f_file_list, f_status, f_expand_field, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) select f_id, f_task_id, f_operator_id, f_node_id, f_node_code, f_node_name, f_handle_type, f_handle_id, f_handle_time, f_handle_opinion, f_handle_user_id, f_sign_img, f_file_list, f_status, f_expand_field, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id from ${dbName}.workflow_record where f_tenant_id = '0';

INSERT INTO workflow_reject_data (f_id, f_task_json, f_operator_json, f_node_code, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id, f_event_log_json) select f_id, f_task_json, f_operator_json, f_node_code, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id, f_event_log_json from ${dbName}.workflow_reject_data where f_tenant_id = '0';

INSERT INTO workflow_revoke (f_id, f_task_id, f_revoke_task_id, f_form_data, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) select f_id, f_task_id, f_revoke_task_id, f_form_data, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id from ${dbName}.workflow_revoke where f_tenant_id = '0';

INSERT INTO workflow_subtask_data (f_id, f_subtask_json, f_parent_id, f_node_code, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) select f_id, f_subtask_json, f_parent_id, f_node_code, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id from ${dbName}.workflow_subtask_data where f_tenant_id = '0';

INSERT INTO workflow_task (f_id, f_en_code, f_full_name, f_flow_name, f_flow_code, f_flow_category, f_status, f_flow_type, f_flow_version, f_is_async, f_sub_parameter, f_parent_id, f_urgent, f_template_id, f_flow_id, f_instance_id, f_engine_type, f_delegate_user_id, f_start_time, f_end_time, f_current_node_name, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id, f_engine_id, f_current_node_code, f_reject_data_id, f_sub_code, f_global_parameter, f_his_status, f_restore, f_is_file, f_type, f_free_code) select f_id, f_en_code, f_full_name, f_flow_name, f_flow_code, f_flow_category, f_status, f_flow_type, f_flow_version, f_is_async, f_sub_parameter, f_parent_id, f_urgent, f_template_id, f_flow_id, f_instance_id, f_engine_type, f_delegate_user_id, f_start_time, f_end_time, f_current_node_name, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id, f_engine_id, f_current_node_code, f_reject_data_id, f_sub_code, f_global_parameter, f_his_status, f_restore, f_is_file, f_type, f_free_code from ${dbName}.workflow_task where f_tenant_id = '0';

INSERT INTO workflow_task_line (f_id, f_task_id, f_line_key, f_line_value, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) select f_id, f_task_id, f_line_key, f_line_value, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id from ${dbName}.workflow_task_line where f_tenant_id = '0';

INSERT INTO workflow_template (f_id, f_flow_id, f_version, f_en_code, f_full_name, f_type, f_category, f_icon, f_icon_background, f_configuration, f_activiti_id, f_flowable_id, f_camunda_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id, f_visible_type, f_flow_config, f_show_type, f_status, f_system_id, f_decision_type) select f_id, f_flow_id, f_version, f_en_code, f_full_name, f_type, f_category, f_icon, f_icon_background, f_configuration, f_activiti_id, f_flowable_id, f_camunda_id, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id, f_visible_type, f_flow_config, f_show_type, f_status, f_system_id, f_decision_type from ${dbName}.workflow_template where f_tenant_id = '0';

INSERT INTO workflow_template_use_num (f_id, f_template_id, f_user_id, f_use_num, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) select f_id, f_template_id, f_user_id, f_use_num, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id from ${dbName}.workflow_template_use_num where f_tenant_id = '0';

INSERT INTO workflow_trigger_launchflow (f_id, f_trigger_id, f_task_id, f_node_id, f_record_id, f_node_code, f_node_name, f_event_model, f_extra_data, f_task_ids, f_group_id, f_ratio, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) select f_id, f_trigger_id, f_task_id, f_node_id, f_record_id, f_node_code, f_node_name, f_event_model, f_extra_data, f_task_ids, f_group_id, f_ratio, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id from ${dbName}.workflow_trigger_launchflow where f_tenant_id = '0';

INSERT INTO workflow_trigger_record (f_id, f_trigger_id, f_task_id, f_node_id, f_node_code, f_node_name, f_start_time, f_end_time, f_status, f_error_tip, f_error_data, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id, f_result_data) select f_id, f_trigger_id, f_task_id, f_node_id, f_node_code, f_node_name, f_start_time, f_end_time, f_status, f_error_tip, f_error_data, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id, f_result_data from ${dbName}.workflow_trigger_record where f_tenant_id = '0';

INSERT INTO workflow_trigger_task (f_id, f_full_name, f_parent_time, f_parent_id, f_task_id, f_node_code, f_node_id, f_is_async, f_start_time, f_flow_id, f_data, f_data_id, f_instance_id, f_engine_type, f_status, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) select f_id, f_full_name, f_parent_time, f_parent_id, f_task_id, f_node_code, f_node_id, f_is_async, f_start_time, f_flow_id, f_data, f_data_id, f_instance_id, f_engine_type, f_status, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id from ${dbName}.workflow_trigger_task where f_tenant_id = '0';

INSERT INTO workflow_version (f_id, f_template_id, f_flowable_id, f_activiti_id, f_camunda_id, f_version, f_xml, f_status, f_sort_code, f_send_config_ids, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id) select f_id, f_template_id, f_flowable_id, f_activiti_id, f_camunda_id, f_version, f_xml, f_status, f_sort_code, f_send_config_ids, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id from ${dbName}.workflow_version where f_tenant_id = '0';

