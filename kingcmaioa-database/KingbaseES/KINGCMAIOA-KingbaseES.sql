CREATE TABLE base_action (
  f_en_code VARCHAR(255), 
  f_description VARCHAR(255), 
  f_full_name VARCHAR(50), 
  f_id VARCHAR(50) NOT NULL, 
  f_sort_code BIGINT, 
  f_creator_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_creator_user_id VARCHAR(50), 
  f_last_modify_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_last_modify_user_id VARCHAR(50), 
  f_delete_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_delete_user_id VARCHAR(50), 
  f_delete_mark INTEGER, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_type INTEGER, 
  f_enabled_mark VARCHAR(11),
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE base_action IS '动作管理';
COMMENT ON COLUMN base_action.f_en_code IS '动作编码';
COMMENT ON COLUMN base_action.f_description IS '说明';
COMMENT ON COLUMN base_action.f_full_name IS '动作名称';
COMMENT ON COLUMN base_action.f_id IS '自然主键';
COMMENT ON COLUMN base_action.f_sort_code IS '排序';
COMMENT ON COLUMN base_action.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_action.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_action.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_action.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_action.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_action.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_action.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_action.f_tenant_id IS '租户id';
COMMENT ON COLUMN base_action.f_type IS '是否系统（1-系统，2-自定义）';
COMMENT ON COLUMN base_action.f_enabled_mark IS '启用0,禁用1';

CREATE TABLE base_advanced_query_scheme (
  f_id VARCHAR(50) NOT NULL, 
  f_full_name VARCHAR(200), 
  f_match_logic VARCHAR(20), 
  f_condition_json TEXT, 
  f_module_id VARCHAR(50), 
  f_creator_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_creator_user_id VARCHAR(50), 
  f_last_modify_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_last_modify_user_id VARCHAR(50), 
  f_delete_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_delete_user_id VARCHAR(50), 
  f_delete_mark INTEGER, 
  f_sort_code BIGINT, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE base_advanced_query_scheme IS '高级查询方案';
COMMENT ON COLUMN base_advanced_query_scheme.f_id IS '自然主键';
COMMENT ON COLUMN base_advanced_query_scheme.f_full_name IS '方案名称';
COMMENT ON COLUMN base_advanced_query_scheme.f_match_logic IS '匹配逻辑';
COMMENT ON COLUMN base_advanced_query_scheme.f_condition_json IS '条件规则Json';
COMMENT ON COLUMN base_advanced_query_scheme.f_module_id IS '菜单主键';
COMMENT ON COLUMN base_advanced_query_scheme.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_advanced_query_scheme.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_advanced_query_scheme.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_advanced_query_scheme.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_advanced_query_scheme.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_advanced_query_scheme.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_advanced_query_scheme.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_advanced_query_scheme.f_sort_code IS '排序';
COMMENT ON COLUMN base_advanced_query_scheme.f_tenant_id IS '租户id';

CREATE TABLE base_ai (
  f_id VARCHAR(50) NOT NULL, 
  f_full_name VARCHAR(200), 
  f_model VARCHAR(200), 
  f_baseurl VARCHAR(255), 
  f_credential VARCHAR(255), 
  f_enabled_mark INTEGER, 
  f_sort_code BIGINT, 
  f_description VARCHAR(500), 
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
COMMENT ON TABLE base_ai IS 'ai配置';
COMMENT ON COLUMN base_ai.f_id IS '自然主键';
COMMENT ON COLUMN base_ai.f_full_name IS '名称';
COMMENT ON COLUMN base_ai.f_model IS '模型';
COMMENT ON COLUMN base_ai.f_baseurl IS '路径';
COMMENT ON COLUMN base_ai.f_credential IS '凭证';
COMMENT ON COLUMN base_ai.f_enabled_mark IS '有效标志(0-禁用，1-启用)';
COMMENT ON COLUMN base_ai.f_sort_code IS '排序';
COMMENT ON COLUMN base_ai.f_description IS '描述或说明';
COMMENT ON COLUMN base_ai.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_ai.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_ai.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_ai.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_ai.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_ai.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_ai.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_ai.f_tenant_id IS '租户id';

CREATE TABLE base_ai_agent (
  f_id VARCHAR(50) NOT NULL, 
  f_version_id VARCHAR(50), 
  f_full_name VARCHAR(200), 
  f_icon VARCHAR(200), 
  f_icon_background VARCHAR(50), 
  f_type INTEGER, 
  f_state INTEGER, 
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
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE base_ai_agent IS '智能体信息';
COMMENT ON COLUMN base_ai_agent.f_id IS '自然主键';
COMMENT ON COLUMN base_ai_agent.f_version_id IS '版本id';
COMMENT ON COLUMN base_ai_agent.f_full_name IS '名称';
COMMENT ON COLUMN base_ai_agent.f_icon IS '图标';
COMMENT ON COLUMN base_ai_agent.f_icon_background IS '背景颜色';
COMMENT ON COLUMN base_ai_agent.f_type IS '类型 0 系统 1自定义';
COMMENT ON COLUMN base_ai_agent.f_state IS '状态 0 未发布, 1 已发布';
COMMENT ON COLUMN base_ai_agent.f_description IS '描述或说明';
COMMENT ON COLUMN base_ai_agent.f_sort_code IS '排序';
COMMENT ON COLUMN base_ai_agent.f_enabled_mark IS '有效标志(0-禁用，1-启用)';
COMMENT ON COLUMN base_ai_agent.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_ai_agent.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_ai_agent.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_ai_agent.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_ai_agent.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_ai_agent.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_ai_agent.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_ai_agent.f_tenant_id IS '租户id';

CREATE TABLE base_ai_agent_chat (
  f_id VARCHAR(50) NOT NULL, 
  f_full_name VARCHAR(200), 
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
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE base_ai_agent_chat IS 'ai智能体会话列表';
COMMENT ON COLUMN base_ai_agent_chat.f_id IS '自然主键';
COMMENT ON COLUMN base_ai_agent_chat.f_full_name IS '会话标题';
COMMENT ON COLUMN base_ai_agent_chat.f_description IS '描述';
COMMENT ON COLUMN base_ai_agent_chat.f_enabled_mark IS '有效标志';
COMMENT ON COLUMN base_ai_agent_chat.f_sort_code IS '排序';
COMMENT ON COLUMN base_ai_agent_chat.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_ai_agent_chat.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_ai_agent_chat.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_ai_agent_chat.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_ai_agent_chat.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_ai_agent_chat.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_ai_agent_chat.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_ai_agent_chat.f_tenant_id IS '租户id';

CREATE TABLE base_ai_agent_history (
  f_id VARCHAR(50) NOT NULL, 
  f_chat_id VARCHAR(50), 
  f_question_text TEXT, 
  f_content TEXT, 
  f_type INTEGER, 
  f_knowledge_json TEXT, 
  f_mcp_json TEXT, 
  f_tool_json TEXT, 
  f_skills_json TEXT, 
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
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE base_ai_agent_history IS 'ai智能体会话记录';
COMMENT ON COLUMN base_ai_agent_history.f_id IS '自然主键';
COMMENT ON COLUMN base_ai_agent_history.f_chat_id IS '会话id';
COMMENT ON COLUMN base_ai_agent_history.f_question_text IS '问题内容';
COMMENT ON COLUMN base_ai_agent_history.f_content IS '会话内容';
COMMENT ON COLUMN base_ai_agent_history.f_type IS '类型（0-ai，1-用户）';
COMMENT ON COLUMN base_ai_agent_history.f_knowledge_json IS '知识库';
COMMENT ON COLUMN base_ai_agent_history.f_mcp_json IS 'mcp';
COMMENT ON COLUMN base_ai_agent_history.f_tool_json IS '工具';
COMMENT ON COLUMN base_ai_agent_history.f_skills_json IS 'skills';
COMMENT ON COLUMN base_ai_agent_history.f_description IS '描述';
COMMENT ON COLUMN base_ai_agent_history.f_enabled_mark IS '有效标志';
COMMENT ON COLUMN base_ai_agent_history.f_sort_code IS '排序';
COMMENT ON COLUMN base_ai_agent_history.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_ai_agent_history.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_ai_agent_history.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_ai_agent_history.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_ai_agent_history.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_ai_agent_history.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_ai_agent_history.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_ai_agent_history.f_tenant_id IS '租户id';

CREATE TABLE base_ai_agent_prompt (
  f_id VARCHAR(50) NOT NULL, 
  f_full_name VARCHAR(200), 
  f_call_word TEXT, 
  f_type INTEGER, 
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
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE base_ai_agent_prompt IS '智能体提示词';
COMMENT ON COLUMN base_ai_agent_prompt.f_id IS '自然主键';
COMMENT ON COLUMN base_ai_agent_prompt.f_full_name IS '名称';
COMMENT ON COLUMN base_ai_agent_prompt.f_call_word IS '提示词';
COMMENT ON COLUMN base_ai_agent_prompt.f_type IS '类型';
COMMENT ON COLUMN base_ai_agent_prompt.f_description IS '描述或说明';
COMMENT ON COLUMN base_ai_agent_prompt.f_sort_code IS '排序';
COMMENT ON COLUMN base_ai_agent_prompt.f_enabled_mark IS '有效标志(0-禁用，1-启用)';
COMMENT ON COLUMN base_ai_agent_prompt.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_ai_agent_prompt.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_ai_agent_prompt.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_ai_agent_prompt.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_ai_agent_prompt.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_ai_agent_prompt.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_ai_agent_prompt.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_ai_agent_prompt.f_tenant_id IS '租户id';

CREATE TABLE base_ai_agent_version (
  f_id VARCHAR(50) NOT NULL, 
  f_model_id VARCHAR(50), 
  f_agent_id VARCHAR(50), 
  f_version VARCHAR(50), 
  f_config_json VARCHAR(1000), 
  f_chart_json TEXT, 
  f_knowledge_json TEXT, 
  f_skill_json TEXT, 
  f_call_word TEXT, 
  f_status INTEGER, 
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
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE base_ai_agent_version IS '智能体版本';
COMMENT ON COLUMN base_ai_agent_version.f_id IS '自然主键';
COMMENT ON COLUMN base_ai_agent_version.f_model_id IS '模型配置id';
COMMENT ON COLUMN base_ai_agent_version.f_agent_id IS '智能体id';
COMMENT ON COLUMN base_ai_agent_version.f_version IS '版本';
COMMENT ON COLUMN base_ai_agent_version.f_config_json IS '模型配置json';
COMMENT ON COLUMN base_ai_agent_version.f_chart_json IS '对话';
COMMENT ON COLUMN base_ai_agent_version.f_knowledge_json IS '知识';
COMMENT ON COLUMN base_ai_agent_version.f_skill_json IS '技能';
COMMENT ON COLUMN base_ai_agent_version.f_call_word IS '角色提示词';
COMMENT ON COLUMN base_ai_agent_version.f_status IS '版本状态';
COMMENT ON COLUMN base_ai_agent_version.f_description IS '描述或说明';
COMMENT ON COLUMN base_ai_agent_version.f_sort_code IS '排序';
COMMENT ON COLUMN base_ai_agent_version.f_enabled_mark IS '有效标志';
COMMENT ON COLUMN base_ai_agent_version.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_ai_agent_version.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_ai_agent_version.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_ai_agent_version.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_ai_agent_version.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_ai_agent_version.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_ai_agent_version.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_ai_agent_version.f_tenant_id IS '租户id';

CREATE TABLE base_ai_chat (
  f_id VARCHAR(50) NOT NULL, 
  f_full_name VARCHAR(200), 
  f_enabled_mark INTEGER, 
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
COMMENT ON TABLE base_ai_chat IS 'ai会话列表';
COMMENT ON COLUMN base_ai_chat.f_id IS '自然主键';
COMMENT ON COLUMN base_ai_chat.f_full_name IS '会话标题';
COMMENT ON COLUMN base_ai_chat.f_enabled_mark IS '有效标志';
COMMENT ON COLUMN base_ai_chat.f_sort_code IS '排序';
COMMENT ON COLUMN base_ai_chat.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_ai_chat.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_ai_chat.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_ai_chat.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_ai_chat.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_ai_chat.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_ai_chat.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_ai_chat.f_tenant_id IS '租户id';

CREATE TABLE base_ai_default_model (
  f_id VARCHAR(50) NOT NULL, 
  f_model_id VARCHAR(50), 
  f_supplier_id VARCHAR(50), 
  f_full_name VARCHAR(200), 
  f_tag_code VARCHAR(50), 
  f_code VARCHAR(200), 
  f_config_json VARCHAR(1000), 
  f_type VARCHAR(255), 
  f_icon VARCHAR(200), 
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
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE base_ai_default_model IS 'ai模型';
COMMENT ON COLUMN base_ai_default_model.f_id IS '自然主键';
COMMENT ON COLUMN base_ai_default_model.f_model_id IS '模型id';
COMMENT ON COLUMN base_ai_default_model.f_supplier_id IS '供应商id';
COMMENT ON COLUMN base_ai_default_model.f_full_name IS '名称';
COMMENT ON COLUMN base_ai_default_model.f_tag_code IS '标签编码';
COMMENT ON COLUMN base_ai_default_model.f_code IS '编码';
COMMENT ON COLUMN base_ai_default_model.f_config_json IS '模型配置json';
COMMENT ON COLUMN base_ai_default_model.f_type IS '类型';
COMMENT ON COLUMN base_ai_default_model.f_icon IS '图标';
COMMENT ON COLUMN base_ai_default_model.f_description IS '描述或说明';
COMMENT ON COLUMN base_ai_default_model.f_sort_code IS '排序';
COMMENT ON COLUMN base_ai_default_model.f_enabled_mark IS '有效标志';
COMMENT ON COLUMN base_ai_default_model.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_ai_default_model.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_ai_default_model.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_ai_default_model.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_ai_default_model.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_ai_default_model.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_ai_default_model.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_ai_default_model.f_tenant_id IS '租户id';

CREATE TABLE base_ai_document (
  f_id VARCHAR(50) NOT NULL, 
  f_knowledge_id VARCHAR(200), 
  f_full_name VARCHAR(200), 
  f_file_size VARCHAR(250), 
  f_file_path VARCHAR(2000), 
  f_url VARCHAR(2000), 
  f_num INTEGER, 
  f_way INTEGER, 
  f_way_json TEXT, 
  f_type INTEGER, 
  f_state INTEGER, 
  f_sort_code BIGINT, 
  f_enabled_mark INTEGER, 
  f_description VARCHAR(500), 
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
COMMENT ON TABLE base_ai_document IS '知识库文档';
COMMENT ON COLUMN base_ai_document.f_id IS '自然主键';
COMMENT ON COLUMN base_ai_document.f_knowledge_id IS '知识库id';
COMMENT ON COLUMN base_ai_document.f_full_name IS '名称';
COMMENT ON COLUMN base_ai_document.f_file_size IS '大小';
COMMENT ON COLUMN base_ai_document.f_file_path IS '文件路径';
COMMENT ON COLUMN base_ai_document.f_url IS '网页路径';
COMMENT ON COLUMN base_ai_document.f_num IS '分段数量';
COMMENT ON COLUMN base_ai_document.f_way IS '分段方式 0 普通, 1 语义, 2 AI';
COMMENT ON COLUMN base_ai_document.f_way_json IS '分段配置json';
COMMENT ON COLUMN base_ai_document.f_type IS '类型 0 本地, 1 在线, 2 自定义';
COMMENT ON COLUMN base_ai_document.f_state IS '状态 0 待学习, 1 学习成功, 2 学习失败';
COMMENT ON COLUMN base_ai_document.f_sort_code IS '排序';
COMMENT ON COLUMN base_ai_document.f_enabled_mark IS '有效标志(0-禁用，1-启用)';
COMMENT ON COLUMN base_ai_document.f_description IS '描述或说明';
COMMENT ON COLUMN base_ai_document.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_ai_document.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_ai_document.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_ai_document.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_ai_document.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_ai_document.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_ai_document.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_ai_document.f_tenant_id IS '租户id';

CREATE TABLE base_ai_history (
  f_id VARCHAR(50) NOT NULL, 
  f_chat_id VARCHAR(50), 
  f_question_text TEXT, 
  f_content TEXT, 
  f_type INTEGER, 
  f_enabled_mark INTEGER, 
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
COMMENT ON TABLE base_ai_history IS 'ai会话记录';
COMMENT ON COLUMN base_ai_history.f_id IS '自然主键';
COMMENT ON COLUMN base_ai_history.f_chat_id IS '会话id';
COMMENT ON COLUMN base_ai_history.f_question_text IS '问题内容';
COMMENT ON COLUMN base_ai_history.f_content IS '会话内容';
COMMENT ON COLUMN base_ai_history.f_type IS '类型（0-ai，1-用户）';
COMMENT ON COLUMN base_ai_history.f_enabled_mark IS '有效标志';
COMMENT ON COLUMN base_ai_history.f_sort_code IS '排序';
COMMENT ON COLUMN base_ai_history.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_ai_history.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_ai_history.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_ai_history.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_ai_history.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_ai_history.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_ai_history.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_ai_history.f_tenant_id IS '租户id';

CREATE TABLE base_ai_knowledge (
  f_id VARCHAR(50) NOT NULL, 
  f_model_id VARCHAR(200), 
  f_supplier_id VARCHAR(50), 
  f_full_name VARCHAR(200), 
  f_icon VARCHAR(250), 
  f_icon_background VARCHAR(50), 
  f_way INTEGER, 
  f_way_json TEXT, 
  f_enabled_mark INTEGER, 
  f_description VARCHAR(500), 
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
COMMENT ON TABLE base_ai_knowledge IS '知识库信息';
COMMENT ON COLUMN base_ai_knowledge.f_id IS '自然主键';
COMMENT ON COLUMN base_ai_knowledge.f_model_id IS '模型id';
COMMENT ON COLUMN base_ai_knowledge.f_supplier_id IS '供应商id';
COMMENT ON COLUMN base_ai_knowledge.f_full_name IS '名称';
COMMENT ON COLUMN base_ai_knowledge.f_icon IS '图标';
COMMENT ON COLUMN base_ai_knowledge.f_icon_background IS '背景颜色';
COMMENT ON COLUMN base_ai_knowledge.f_way IS '分段方式 0 普通, 1 语义, 2 AI';
COMMENT ON COLUMN base_ai_knowledge.f_way_json IS '分段配置json';
COMMENT ON COLUMN base_ai_knowledge.f_enabled_mark IS '有效标志(0-禁用，1-启用)';
COMMENT ON COLUMN base_ai_knowledge.f_description IS '描述或说明';
COMMENT ON COLUMN base_ai_knowledge.f_sort_code IS '排序';
COMMENT ON COLUMN base_ai_knowledge.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_ai_knowledge.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_ai_knowledge.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_ai_knowledge.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_ai_knowledge.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_ai_knowledge.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_ai_knowledge.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_ai_knowledge.f_tenant_id IS '租户id';

CREATE TABLE base_ai_mcp (
  f_id VARCHAR(50) NOT NULL, 
  f_full_name VARCHAR(200), 
  f_icon VARCHAR(2000), 
  f_mcp_type INTEGER, 
  f_mcp_json TEXT, 
  f_state INTEGER, 
  f_num INTEGER, 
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
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE base_ai_mcp IS 'MCP';
COMMENT ON COLUMN base_ai_mcp.f_id IS '自然主键';
COMMENT ON COLUMN base_ai_mcp.f_full_name IS '名称';
COMMENT ON COLUMN base_ai_mcp.f_icon IS '图标';
COMMENT ON COLUMN base_ai_mcp.f_mcp_type IS 'mcp类型 0.sse 1.http 2.stdio';
COMMENT ON COLUMN base_ai_mcp.f_mcp_json IS 'mcpJson';
COMMENT ON COLUMN base_ai_mcp.f_state IS '同步 0.未同步 1.已同步';
COMMENT ON COLUMN base_ai_mcp.f_num IS '数量';
COMMENT ON COLUMN base_ai_mcp.f_description IS '描述或说明';
COMMENT ON COLUMN base_ai_mcp.f_sort_code IS '排序';
COMMENT ON COLUMN base_ai_mcp.f_enabled_mark IS '有效标志(0-禁用，1-启用)';
COMMENT ON COLUMN base_ai_mcp.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_ai_mcp.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_ai_mcp.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_ai_mcp.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_ai_mcp.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_ai_mcp.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_ai_mcp.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_ai_mcp.f_tenant_id IS '租户id';

CREATE TABLE base_ai_mcp_tool (
  f_id VARCHAR(50) NOT NULL, 
  f_mcp_id VARCHAR(50), 
  f_full_name VARCHAR(200), 
  f_en_code VARCHAR(200), 
  f_tool_json TEXT, 
  f_description TEXT, 
  f_sort_code BIGINT, 
  f_enabled_mark INTEGER, 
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
COMMENT ON TABLE base_ai_mcp_tool IS 'MCP工具';
COMMENT ON COLUMN base_ai_mcp_tool.f_id IS '自然主键';
COMMENT ON COLUMN base_ai_mcp_tool.f_mcp_id IS 'mcp主键';
COMMENT ON COLUMN base_ai_mcp_tool.f_full_name IS '名称';
COMMENT ON COLUMN base_ai_mcp_tool.f_en_code IS '编码';
COMMENT ON COLUMN base_ai_mcp_tool.f_tool_json IS '参数';
COMMENT ON COLUMN base_ai_mcp_tool.f_description IS '描述或说明';
COMMENT ON COLUMN base_ai_mcp_tool.f_sort_code IS '排序';
COMMENT ON COLUMN base_ai_mcp_tool.f_enabled_mark IS '有效标志(0-禁用，1-启用)';
COMMENT ON COLUMN base_ai_mcp_tool.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_ai_mcp_tool.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_ai_mcp_tool.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_ai_mcp_tool.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_ai_mcp_tool.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_ai_mcp_tool.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_ai_mcp_tool.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_ai_mcp_tool.f_tenant_id IS '租户id';

CREATE TABLE base_ai_model (
  f_id VARCHAR(50) NOT NULL, 
  f_supplier_id VARCHAR(50), 
  f_full_name VARCHAR(200), 
  f_model VARCHAR(200), 
  f_type VARCHAR(1000), 
  f_vector_table_name VARCHAR(200), 
  f_enabled_mark INTEGER, 
  f_sort_code BIGINT, 
  f_description VARCHAR(500), 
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
COMMENT ON TABLE base_ai_model IS 'ai模型';
COMMENT ON COLUMN base_ai_model.f_id IS '自然主键';
COMMENT ON COLUMN base_ai_model.f_supplier_id IS '供应商id';
COMMENT ON COLUMN base_ai_model.f_full_name IS '名称';
COMMENT ON COLUMN base_ai_model.f_model IS '模型';
COMMENT ON COLUMN base_ai_model.f_type IS '类型';
COMMENT ON COLUMN base_ai_model.f_vector_table_name IS '向量表';
COMMENT ON COLUMN base_ai_model.f_enabled_mark IS '有效标志(0-禁用，1-启用)';
COMMENT ON COLUMN base_ai_model.f_sort_code IS '排序';
COMMENT ON COLUMN base_ai_model.f_description IS '描述或说明';
COMMENT ON COLUMN base_ai_model.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_ai_model.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_ai_model.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_ai_model.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_ai_model.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_ai_model.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_ai_model.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_ai_model.f_tenant_id IS '租户id';

CREATE TABLE base_ai_serve (
  f_id VARCHAR(50) NOT NULL, 
  f_agent_id VARCHAR(50), 
  f_en_code VARCHAR(50), 
  f_full_name VARCHAR(200), 
  f_type INTEGER, 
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
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE base_ai_serve IS '智能服务';
COMMENT ON COLUMN base_ai_serve.f_id IS '自然主键';
COMMENT ON COLUMN base_ai_serve.f_agent_id IS '智能体主键';
COMMENT ON COLUMN base_ai_serve.f_en_code IS '编码';
COMMENT ON COLUMN base_ai_serve.f_full_name IS '名称';
COMMENT ON COLUMN base_ai_serve.f_type IS '类型 0 系统 1自定义';
COMMENT ON COLUMN base_ai_serve.f_description IS '描述或说明';
COMMENT ON COLUMN base_ai_serve.f_sort_code IS '排序';
COMMENT ON COLUMN base_ai_serve.f_enabled_mark IS '有效标志(0-禁用，1-启用)';
COMMENT ON COLUMN base_ai_serve.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_ai_serve.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_ai_serve.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_ai_serve.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_ai_serve.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_ai_serve.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_ai_serve.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_ai_serve.f_tenant_id IS '租户id';

CREATE TABLE base_ai_skills (
  f_id VARCHAR(50) NOT NULL, 
  f_full_name VARCHAR(200), 
  f_icon VARCHAR(2000), 
  f_en_code VARCHAR(255), 
  f_skills_json TEXT, 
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
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE base_ai_skills IS 'skills';
COMMENT ON COLUMN base_ai_skills.f_id IS '自然主键';
COMMENT ON COLUMN base_ai_skills.f_full_name IS '名称';
COMMENT ON COLUMN base_ai_skills.f_icon IS '图标';
COMMENT ON COLUMN base_ai_skills.f_en_code IS '编码';
COMMENT ON COLUMN base_ai_skills.f_skills_json IS '扩展属性';
COMMENT ON COLUMN base_ai_skills.f_description IS '描述或说明';
COMMENT ON COLUMN base_ai_skills.f_sort_code IS '排序';
COMMENT ON COLUMN base_ai_skills.f_enabled_mark IS '有效标志(0-禁用，1-启用)';
COMMENT ON COLUMN base_ai_skills.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_ai_skills.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_ai_skills.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_ai_skills.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_ai_skills.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_ai_skills.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_ai_skills.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_ai_skills.f_tenant_id IS '租户id';

CREATE TABLE base_ai_supplier (
  f_id VARCHAR(50) NOT NULL, 
  f_en_code VARCHAR(200), 
  f_full_name VARCHAR(200), 
  f_url VARCHAR(255), 
  f_credential VARCHAR(255), 
  f_icon VARCHAR(250), 
  f_background_color VARCHAR(50), 
  f_enabled_mark INTEGER, 
  f_sort_code BIGINT, 
  f_description VARCHAR(500), 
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
COMMENT ON TABLE base_ai_supplier IS 'ai供应商';
COMMENT ON COLUMN base_ai_supplier.f_id IS '自然主键';
COMMENT ON COLUMN base_ai_supplier.f_en_code IS '编码';
COMMENT ON COLUMN base_ai_supplier.f_full_name IS '名称';
COMMENT ON COLUMN base_ai_supplier.f_url IS '地址';
COMMENT ON COLUMN base_ai_supplier.f_credential IS '密钥';
COMMENT ON COLUMN base_ai_supplier.f_icon IS '图标';
COMMENT ON COLUMN base_ai_supplier.f_background_color IS '图标背景色';
COMMENT ON COLUMN base_ai_supplier.f_enabled_mark IS '有效标志(0-禁用，1-启用)';
COMMENT ON COLUMN base_ai_supplier.f_sort_code IS '排序';
COMMENT ON COLUMN base_ai_supplier.f_description IS '描述或说明';
COMMENT ON COLUMN base_ai_supplier.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_ai_supplier.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_ai_supplier.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_ai_supplier.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_ai_supplier.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_ai_supplier.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_ai_supplier.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_ai_supplier.f_tenant_id IS '租户id';

CREATE TABLE base_ai_tool (
  f_id VARCHAR(50) NOT NULL, 
  f_full_name VARCHAR(200), 
  f_icon VARCHAR(2000), 
  f_en_code VARCHAR(200), 
  f_tool_json TEXT, 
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
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE base_ai_tool IS '工具';
COMMENT ON COLUMN base_ai_tool.f_id IS '自然主键';
COMMENT ON COLUMN base_ai_tool.f_full_name IS '名称';
COMMENT ON COLUMN base_ai_tool.f_icon IS '图标';
COMMENT ON COLUMN base_ai_tool.f_en_code IS '编码';
COMMENT ON COLUMN base_ai_tool.f_tool_json IS '参数';
COMMENT ON COLUMN base_ai_tool.f_description IS '描述或说明';
COMMENT ON COLUMN base_ai_tool.f_sort_code IS '排序';
COMMENT ON COLUMN base_ai_tool.f_enabled_mark IS '有效标志(0-禁用，1-启用)';
COMMENT ON COLUMN base_ai_tool.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_ai_tool.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_ai_tool.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_ai_tool.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_ai_tool.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_ai_tool.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_ai_tool.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_ai_tool.f_tenant_id IS '租户id';

CREATE TABLE base_app_data (
  f_id VARCHAR(50) NOT NULL, 
  f_object_type VARCHAR(50), 
  f_object_id VARCHAR(50), 
  f_object_data TEXT, 
  f_description VARCHAR(500), 
  f_enabled_mark INTEGER, 
  f_system_id VARCHAR(50), 
  f_creator_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_creator_user_id VARCHAR(50), 
  f_last_modify_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_last_modify_user_id VARCHAR(50), 
  f_delete_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_delete_user_id VARCHAR(50), 
  f_delete_mark INTEGER, 
  f_sort_code BIGINT, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE base_app_data IS 'app常用数据';
COMMENT ON COLUMN base_app_data.f_id IS '自然主键';
COMMENT ON COLUMN base_app_data.f_object_type IS '对象类型';
COMMENT ON COLUMN base_app_data.f_object_id IS '对象主键';
COMMENT ON COLUMN base_app_data.f_object_data IS '对象json';
COMMENT ON COLUMN base_app_data.f_description IS '描述或说明';
COMMENT ON COLUMN base_app_data.f_enabled_mark IS '有效标志(0-禁用，1-启用)';
COMMENT ON COLUMN base_app_data.f_system_id IS '系统id';
COMMENT ON COLUMN base_app_data.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_app_data.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_app_data.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_app_data.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_app_data.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_app_data.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_app_data.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_app_data.f_sort_code IS '排序';
COMMENT ON COLUMN base_app_data.f_tenant_id IS '租户id';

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
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_org_id VARCHAR(50),
   PRIMARY KEY (f_id, f_tenant_id)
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
COMMENT ON COLUMN base_authorize.f_tenant_id IS '租户id';
COMMENT ON COLUMN base_authorize.f_org_id IS '组织主键';

CREATE TABLE base_bill_num (
  f_id VARCHAR(50) NOT NULL, 
  f_rule_id VARCHAR(50), 
  f_visual_id VARCHAR(50), 
  f_flow_id VARCHAR(50), 
  f_rule_config TEXT, 
  f_date_value VARCHAR(50), 
  f_num INTEGER, 
  f_creator_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_creator_user_id VARCHAR(50), 
  f_last_modify_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_last_modify_user_id VARCHAR(50), 
  f_delete_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_delete_user_id VARCHAR(50), 
  f_delete_mark INTEGER, 
  f_tenant_id VARCHAR(50) NOT NULL,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE base_bill_num IS '单据规则记录';
COMMENT ON COLUMN base_bill_num.f_id IS '自然主键';
COMMENT ON COLUMN base_bill_num.f_rule_id IS '单据规则id';
COMMENT ON COLUMN base_bill_num.f_visual_id IS '功能id';
COMMENT ON COLUMN base_bill_num.f_flow_id IS '流程id';
COMMENT ON COLUMN base_bill_num.f_rule_config IS '规则配置';
COMMENT ON COLUMN base_bill_num.f_date_value IS '时间规则值：用于判断是否重置';
COMMENT ON COLUMN base_bill_num.f_num IS '单据递增序号';
COMMENT ON COLUMN base_bill_num.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_bill_num.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_bill_num.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_bill_num.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_bill_num.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_bill_num.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_bill_num.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_bill_num.f_tenant_id IS '租户id';

CREATE TABLE base_bill_rule (
  f_id VARCHAR(50) NOT NULL, 
  f_full_name VARCHAR(200), 
  f_en_code VARCHAR(200), 
  f_prefix VARCHAR(50), 
  f_date_format VARCHAR(50), 
  f_digit INTEGER, 
  f_start_number VARCHAR(50), 
  f_example VARCHAR(100), 
  f_this_number INTEGER, 
  f_output_number VARCHAR(100), 
  f_description VARCHAR(500), 
  f_enabled_mark INTEGER, 
  f_category VARCHAR(50), 
  f_sort_code BIGINT, 
  f_creator_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_creator_user_id VARCHAR(50), 
  f_last_modify_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_last_modify_user_id VARCHAR(50), 
  f_delete_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_delete_user_id VARCHAR(50), 
  f_delete_mark INTEGER, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_type INTEGER, 
  f_random_digit INTEGER, 
  f_random_type INTEGER, 
  f_suffix VARCHAR(50),
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE base_bill_rule IS '单据规则';
COMMENT ON COLUMN base_bill_rule.f_id IS '自然主键';
COMMENT ON COLUMN base_bill_rule.f_full_name IS '单据名称';
COMMENT ON COLUMN base_bill_rule.f_en_code IS '单据编号';
COMMENT ON COLUMN base_bill_rule.f_prefix IS '单据前缀';
COMMENT ON COLUMN base_bill_rule.f_date_format IS '日期格式';
COMMENT ON COLUMN base_bill_rule.f_digit IS '流水位数';
COMMENT ON COLUMN base_bill_rule.f_start_number IS '流水起始';
COMMENT ON COLUMN base_bill_rule.f_example IS '流水范例';
COMMENT ON COLUMN base_bill_rule.f_this_number IS '当前流水号';
COMMENT ON COLUMN base_bill_rule.f_output_number IS '输出流水号';
COMMENT ON COLUMN base_bill_rule.f_description IS '描述或说明';
COMMENT ON COLUMN base_bill_rule.f_enabled_mark IS '有效标志(0-禁用，1-启用)';
COMMENT ON COLUMN base_bill_rule.f_category IS '业务分类';
COMMENT ON COLUMN base_bill_rule.f_sort_code IS '排序';
COMMENT ON COLUMN base_bill_rule.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_bill_rule.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_bill_rule.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_bill_rule.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_bill_rule.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_bill_rule.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_bill_rule.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_bill_rule.f_tenant_id IS '租户id';
COMMENT ON COLUMN base_bill_rule.f_type IS '方式 1-时间格式，2-随机数编号，3-UUID';
COMMENT ON COLUMN base_bill_rule.f_random_digit IS '随机数位数';
COMMENT ON COLUMN base_bill_rule.f_random_type IS '随机数类型';
COMMENT ON COLUMN base_bill_rule.f_suffix IS '单据后缀';

CREATE TABLE base_business_category (
  f_id VARCHAR(50) NOT NULL, 
  f_full_name VARCHAR(200), 
  f_parent_id VARCHAR(255), 
  f_en_code VARCHAR(255), 
  f_enabled_mark INTEGER, 
  f_type INTEGER NOT NULL, 
  f_sort_code BIGINT, 
  f_description VARCHAR(500), 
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
COMMENT ON TABLE base_business_category IS '业务类别';
COMMENT ON COLUMN base_business_category.f_id IS '自然主键';
COMMENT ON COLUMN base_business_category.f_full_name IS '名称';
COMMENT ON COLUMN base_business_category.f_parent_id IS '上级id';
COMMENT ON COLUMN base_business_category.f_en_code IS '编码';
COMMENT ON COLUMN base_business_category.f_enabled_mark IS '有效标志(0-禁用，1-启用)';
COMMENT ON COLUMN base_business_category.f_type IS '类型(0-系统，1-自建)';
COMMENT ON COLUMN base_business_category.f_sort_code IS '排序';
COMMENT ON COLUMN base_business_category.f_description IS '描述或说明';
COMMENT ON COLUMN base_business_category.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_business_category.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_business_category.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_business_category.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_business_category.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_business_category.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_business_category.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_business_category.f_tenant_id IS '租户id';

CREATE TABLE base_code_num (
  f_id VARCHAR(50) NOT NULL, 
  f_type VARCHAR(50), 
  f_date_value INTEGER, 
  f_num INTEGER, 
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
COMMENT ON TABLE base_code_num IS '编码序号';
COMMENT ON COLUMN base_code_num.f_id IS '自然主键';
COMMENT ON COLUMN base_code_num.f_type IS '编码分类';
COMMENT ON COLUMN base_code_num.f_date_value IS '日期：用于判断是否重置';
COMMENT ON COLUMN base_code_num.f_num IS '单据递增序号';
COMMENT ON COLUMN base_code_num.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_code_num.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_code_num.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_code_num.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_code_num.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_code_num.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_code_num.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_code_num.f_tenant_id IS '租户id';

CREATE TABLE base_columns_purview (
  f_id VARCHAR(50) NOT NULL, 
  f_field_list TEXT, 
  f_module_id VARCHAR(50), 
  f_enabled_mark INTEGER, 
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
COMMENT ON TABLE base_columns_purview IS '模块列表权限';
COMMENT ON COLUMN base_columns_purview.f_id IS '主键Id';
COMMENT ON COLUMN base_columns_purview.f_field_list IS '列表字段数组';
COMMENT ON COLUMN base_columns_purview.f_module_id IS '模块ID';
COMMENT ON COLUMN base_columns_purview.f_enabled_mark IS '有效标志(0-禁用，1-启用)';
COMMENT ON COLUMN base_columns_purview.f_sort_code IS '排序';
COMMENT ON COLUMN base_columns_purview.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_columns_purview.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_columns_purview.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_columns_purview.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_columns_purview.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_columns_purview.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_columns_purview.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_columns_purview.f_tenant_id IS '租户id';

CREATE TABLE base_common_fields (
  f_id VARCHAR(50) NOT NULL, 
  f_category VARCHAR(50), 
  f_type INTEGER, 
  f_field_name VARCHAR(50), 
  f_data_type VARCHAR(50), 
  f_data_length VARCHAR(50), 
  f_allow_null INTEGER, 
  f_allow_delete INTEGER, 
  f_field VARCHAR(50), 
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
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE base_common_fields IS '常用表字段';
COMMENT ON COLUMN base_common_fields.f_id IS '主键';
COMMENT ON COLUMN base_common_fields.f_category IS '分类（1-缺省字段,2-常用字段）';
COMMENT ON COLUMN base_common_fields.f_type IS '是否系统（1-系统, 2-自定义）';
COMMENT ON COLUMN base_common_fields.f_field_name IS '列说名';
COMMENT ON COLUMN base_common_fields.f_data_type IS '类型';
COMMENT ON COLUMN base_common_fields.f_data_length IS '长度';
COMMENT ON COLUMN base_common_fields.f_allow_null IS '是否为空（1允许，0不允许）';
COMMENT ON COLUMN base_common_fields.f_allow_delete IS '允许删除（1允许，0不允许）';
COMMENT ON COLUMN base_common_fields.f_field IS '列名';
COMMENT ON COLUMN base_common_fields.f_description IS '描述或说明';
COMMENT ON COLUMN base_common_fields.f_enabled_mark IS '有效标志(0-禁用，1-启用)';
COMMENT ON COLUMN base_common_fields.f_sort_code IS '排序';
COMMENT ON COLUMN base_common_fields.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_common_fields.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_common_fields.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_common_fields.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_common_fields.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_common_fields.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_common_fields.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_common_fields.f_tenant_id IS '租户id';

CREATE TABLE base_common_variate (
  f_id VARCHAR(50) NOT NULL, 
  f_field VARCHAR(50), 
  f_description VARCHAR(500), 
  f_value TEXT, 
  f_expression TEXT, 
  f_type INTEGER, 
  f_enabled_mark INTEGER, 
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
COMMENT ON TABLE base_common_variate IS '公有变量表';
COMMENT ON COLUMN base_common_variate.f_id IS '主键';
COMMENT ON COLUMN base_common_variate.f_field IS '变量名称';
COMMENT ON COLUMN base_common_variate.f_description IS '描述或说明';
COMMENT ON COLUMN base_common_variate.f_value IS '变量值';
COMMENT ON COLUMN base_common_variate.f_expression IS '表达式';
COMMENT ON COLUMN base_common_variate.f_type IS '类型（0-公有 1-私有）';
COMMENT ON COLUMN base_common_variate.f_enabled_mark IS '有效标志(0-禁用，1-启用)';
COMMENT ON COLUMN base_common_variate.f_sort_code IS '排序';
COMMENT ON COLUMN base_common_variate.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_common_variate.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_common_variate.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_common_variate.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_common_variate.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_common_variate.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_common_variate.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_common_variate.f_tenant_id IS '租户id';

CREATE TABLE base_common_words (
  f_id VARCHAR(50) NOT NULL, 
  f_system_ids VARCHAR(4000), 
  f_common_words_text VARCHAR(4000), 
  f_common_words_type INTEGER, 
  f_sort_code BIGINT, 
  f_enabled_mark INTEGER, 
  f_creator_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_creator_user_id VARCHAR(50), 
  f_last_modify_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_last_modify_user_id VARCHAR(50), 
  f_delete_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_delete_user_id VARCHAR(50), 
  f_delete_mark INTEGER, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_uses_num BIGINT,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE base_common_words IS '常用语';
COMMENT ON COLUMN base_common_words.f_id IS '自然主键';
COMMENT ON COLUMN base_common_words.f_system_ids IS '应用id';
COMMENT ON COLUMN base_common_words.f_common_words_text IS '常用语';
COMMENT ON COLUMN base_common_words.f_common_words_type IS '常用语类型(0:系统,1:个人)';
COMMENT ON COLUMN base_common_words.f_sort_code IS '排序';
COMMENT ON COLUMN base_common_words.f_enabled_mark IS '有效标志';
COMMENT ON COLUMN base_common_words.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_common_words.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_common_words.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_common_words.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_common_words.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_common_words.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_common_words.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_common_words.f_tenant_id IS '租户id';
COMMENT ON COLUMN base_common_words.f_uses_num IS '使用次数';

CREATE TABLE base_data_base (
  f_id VARCHAR(50) NOT NULL, 
  f_full_name VARCHAR(50), 
  f_icon VARCHAR(255), 
  f_db_type VARCHAR(50) DEFAULT '0', 
  f_db_drive VARCHAR(255), 
  f_db_url VARCHAR(255), 
  f_type INTEGER, 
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
COMMENT ON TABLE base_data_base IS '数据库管理';
COMMENT ON COLUMN base_data_base.f_id IS '主键_id';
COMMENT ON COLUMN base_data_base.f_full_name IS '名称';
COMMENT ON COLUMN base_data_base.f_icon IS '图标';
COMMENT ON COLUMN base_data_base.f_db_type IS '驱动类型';
COMMENT ON COLUMN base_data_base.f_db_drive IS '驱动';
COMMENT ON COLUMN base_data_base.f_db_url IS '连接';
COMMENT ON COLUMN base_data_base.f_type IS '是否系统（1-系统, 2-自定义）';
COMMENT ON COLUMN base_data_base.f_sort_code IS '排序';
COMMENT ON COLUMN base_data_base.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_data_base.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_data_base.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_data_base.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_data_base.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_data_base.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_data_base.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_data_base.f_tenant_id IS '租户id';

CREATE TABLE base_data_interface (
  f_id VARCHAR(50) NOT NULL, 
  f_full_name VARCHAR(200), 
  f_en_code VARCHAR(200), 
  f_category VARCHAR(50), 
  f_has_page INTEGER, 
  f_is_postposition INTEGER, 
  f_data_config_json TEXT, 
  f_data_count_json TEXT, 
  f_data_echo_json TEXT, 
  f_data_exception_json TEXT, 
  f_data_js_json TEXT, 
  f_parameter_json TEXT, 
  f_field_json TEXT, 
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
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_type INTEGER, 
  f_action INTEGER,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE base_data_interface IS '数据接口';
COMMENT ON COLUMN base_data_interface.f_id IS '主键ID';
COMMENT ON COLUMN base_data_interface.f_full_name IS '名称';
COMMENT ON COLUMN base_data_interface.f_en_code IS '编码';
COMMENT ON COLUMN base_data_interface.f_category IS '分类';
COMMENT ON COLUMN base_data_interface.f_has_page IS '分页(0-禁用，1-启用)';
COMMENT ON COLUMN base_data_interface.f_is_postposition IS '后置接口(0-否 1-是)';
COMMENT ON COLUMN base_data_interface.f_data_exception_json IS '异常验证json';
COMMENT ON COLUMN base_data_interface.f_parameter_json IS '参数json';
COMMENT ON COLUMN base_data_interface.f_field_json IS '字段JSON';
COMMENT ON COLUMN base_data_interface.f_description IS '描述或说明';
COMMENT ON COLUMN base_data_interface.f_enabled_mark IS '有效标志(0-禁用，1-启用)';
COMMENT ON COLUMN base_data_interface.f_sort_code IS '排序';
COMMENT ON COLUMN base_data_interface.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_data_interface.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_data_interface.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_data_interface.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_data_interface.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_data_interface.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_data_interface.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_data_interface.f_tenant_id IS '租户id';
COMMENT ON COLUMN base_data_interface.f_type IS '类型(1-sql操作，2-api操作,3-静态数据)';
COMMENT ON COLUMN base_data_interface.f_action IS '动作(1-增加，2-修改，3-查询，4-删除)';

CREATE TABLE base_data_interface_log (
  f_id VARCHAR(50) NOT NULL, 
  f_invok_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_user_id VARCHAR(50), 
  f_invok_ip VARCHAR(50), 
  f_invok_device VARCHAR(500), 
  f_invok_type VARCHAR(50), 
  f_invok_waste_time INTEGER, 
  f_oauth_app_id VARCHAR(50), 
  f_sort_code BIGINT, 
  f_creator_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_creator_user_id VARCHAR(50), 
  f_last_modify_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_last_modify_user_id VARCHAR(50), 
  f_delete_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_delete_user_id VARCHAR(50), 
  f_delete_mark INTEGER, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_full_name VARCHAR(255), 
  f_en_code VARCHAR(255), 
  f_invok_url VARCHAR(255),
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE base_data_interface_log IS '数据接口调用日志';
COMMENT ON COLUMN base_data_interface_log.f_id IS '主键id';
COMMENT ON COLUMN base_data_interface_log.f_invok_time IS '调用时间';
COMMENT ON COLUMN base_data_interface_log.f_user_id IS '调用者id';
COMMENT ON COLUMN base_data_interface_log.f_invok_ip IS '请求ip';
COMMENT ON COLUMN base_data_interface_log.f_invok_device IS '请求设备';
COMMENT ON COLUMN base_data_interface_log.f_invok_type IS '请求类型';
COMMENT ON COLUMN base_data_interface_log.f_invok_waste_time IS '请求耗时';
COMMENT ON COLUMN base_data_interface_log.f_oauth_app_id IS '接口授权AppId';
COMMENT ON COLUMN base_data_interface_log.f_sort_code IS '排序';
COMMENT ON COLUMN base_data_interface_log.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_data_interface_log.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_data_interface_log.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_data_interface_log.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_data_interface_log.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_data_interface_log.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_data_interface_log.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_data_interface_log.f_tenant_id IS '租户id';
COMMENT ON COLUMN base_data_interface_log.f_full_name IS '接口名称';
COMMENT ON COLUMN base_data_interface_log.f_en_code IS '接口编码';
COMMENT ON COLUMN base_data_interface_log.f_invok_url IS '请求路径';

CREATE TABLE base_data_interface_oauth (
  f_id VARCHAR(50) NOT NULL, 
  f_app_id VARCHAR(200) NOT NULL, 
  f_app_name VARCHAR(50) NOT NULL, 
  f_verify_signature INTEGER, 
  f_useful_life TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_white_list TEXT, 
  f_black_list TEXT, 
  f_data_interface_ids TEXT, 
  f_sort_code BIGINT, 
  f_creator_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_creator_user_id VARCHAR(50), 
  f_last_modify_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_last_modify_user_id VARCHAR(50), 
  f_enabled_mark INTEGER, 
  f_description VARCHAR(500), 
  f_delete_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_delete_user_id VARCHAR(50), 
  f_delete_mark INTEGER, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE base_data_interface_oauth IS '接口认证';
COMMENT ON COLUMN base_data_interface_oauth.f_id IS '主键';
COMMENT ON COLUMN base_data_interface_oauth.f_app_id IS '应用id';
COMMENT ON COLUMN base_data_interface_oauth.f_app_name IS '应用名称';
COMMENT ON COLUMN base_data_interface_oauth.f_verify_signature IS '验证签名';
COMMENT ON COLUMN base_data_interface_oauth.f_useful_life IS '使用期限';
COMMENT ON COLUMN base_data_interface_oauth.f_white_list IS '白名单';
COMMENT ON COLUMN base_data_interface_oauth.f_black_list IS '黑名单';
COMMENT ON COLUMN base_data_interface_oauth.f_data_interface_ids IS '接口列表';
COMMENT ON COLUMN base_data_interface_oauth.f_sort_code IS '排序';
COMMENT ON COLUMN base_data_interface_oauth.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_data_interface_oauth.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_data_interface_oauth.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_data_interface_oauth.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_data_interface_oauth.f_enabled_mark IS '状态';
COMMENT ON COLUMN base_data_interface_oauth.f_description IS '说明';
COMMENT ON COLUMN base_data_interface_oauth.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_data_interface_oauth.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_data_interface_oauth.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_data_interface_oauth.f_tenant_id IS '租户id';

CREATE TABLE base_data_interface_user (
  f_id VARCHAR(50) NOT NULL, 
  f_user_id VARCHAR(50), 
  f_user_key VARCHAR(50), 
  f_oauth_id VARCHAR(50), 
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
COMMENT ON TABLE base_data_interface_user IS '接口认证用户';
COMMENT ON COLUMN base_data_interface_user.f_id IS '自然主键';
COMMENT ON COLUMN base_data_interface_user.f_user_id IS '用户主键';
COMMENT ON COLUMN base_data_interface_user.f_user_key IS '用户密钥';
COMMENT ON COLUMN base_data_interface_user.f_oauth_id IS '接口认证主键';
COMMENT ON COLUMN base_data_interface_user.f_sort_code IS '排序';
COMMENT ON COLUMN base_data_interface_user.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_data_interface_user.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_data_interface_user.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_data_interface_user.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_data_interface_user.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_data_interface_user.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_data_interface_user.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_data_interface_user.f_tenant_id IS '租户id';

CREATE TABLE base_data_interface_variate (
  f_id VARCHAR(50) NOT NULL, 
  f_interface_id VARCHAR(50) NOT NULL, 
  f_full_name VARCHAR(200), 
  f_expression VARCHAR(500), 
  f_value TEXT, 
  f_sort_code BIGINT, 
  f_creator_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_creator_user_id VARCHAR(50), 
  f_last_modify_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_last_modify_user_id VARCHAR(50), 
  f_delete_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_delete_user_id VARCHAR(50), 
  f_delete_mark INTEGER, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_field VARCHAR(50),
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE base_data_interface_variate IS '数据接口变量';
COMMENT ON COLUMN base_data_interface_variate.f_id IS '主键id';
COMMENT ON COLUMN base_data_interface_variate.f_interface_id IS '数据接口id';
COMMENT ON COLUMN base_data_interface_variate.f_full_name IS '变量名';
COMMENT ON COLUMN base_data_interface_variate.f_expression IS '表达式';
COMMENT ON COLUMN base_data_interface_variate.f_value IS '变量值';
COMMENT ON COLUMN base_data_interface_variate.f_sort_code IS '排序';
COMMENT ON COLUMN base_data_interface_variate.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_data_interface_variate.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_data_interface_variate.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_data_interface_variate.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_data_interface_variate.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_data_interface_variate.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_data_interface_variate.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_data_interface_variate.f_tenant_id IS '租户id';
COMMENT ON COLUMN base_data_interface_variate.f_field IS '映射字段';

CREATE TABLE base_data_set (
  f_id VARCHAR(50) NOT NULL, 
  f_object_type VARCHAR(50), 
  f_full_name VARCHAR(255) NOT NULL, 
  f_data_config_json TEXT, 
  f_parameter_json TEXT, 
  f_field_json TEXT, 
  f_sort_code BIGINT, 
  f_description VARCHAR(500), 
  f_creator_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_creator_user_id VARCHAR(50), 
  f_last_modify_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_last_modify_user_id VARCHAR(50), 
  f_delete_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_delete_user_id VARCHAR(50), 
  f_delete_mark INTEGER, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_type INTEGER, 
  f_en_code VARCHAR(50), 
  f_category VARCHAR(50), 
  f_action INTEGER, 
  f_return_type INTEGER, 
  f_variate_out INTEGER, 
  f_has_page INTEGER, 
  f_data_echo_json TEXT, 
  f_data_exception_json TEXT, 
  f_data_js_json TEXT, 
  f_enabled_mark INTEGER,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE base_data_set IS '数据集';
COMMENT ON COLUMN base_data_set.f_id IS '主键_id';
COMMENT ON COLUMN base_data_set.f_object_type IS '关联数据类型';
COMMENT ON COLUMN base_data_set.f_full_name IS '数据集名称';
COMMENT ON COLUMN base_data_set.f_data_config_json IS '数据sql语句';
COMMENT ON COLUMN base_data_set.f_parameter_json IS '输入参数';
COMMENT ON COLUMN base_data_set.f_field_json IS '显示字段';
COMMENT ON COLUMN base_data_set.f_sort_code IS '排序';
COMMENT ON COLUMN base_data_set.f_description IS '描述或说明';
COMMENT ON COLUMN base_data_set.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_data_set.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_data_set.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_data_set.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_data_set.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_data_set.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_data_set.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_data_set.f_tenant_id IS '租户id';
COMMENT ON COLUMN base_data_set.f_type IS '类型：1-sql语句，2-api，3-静态数据';
COMMENT ON COLUMN base_data_set.f_en_code IS '编码';
COMMENT ON COLUMN base_data_set.f_category IS '分类（字典）';
COMMENT ON COLUMN base_data_set.f_action IS '动作(1-增加，2-修改，3-查询，4-删除)';
COMMENT ON COLUMN base_data_set.f_return_type IS '输出类型(1-列表，2-键值对)';
COMMENT ON COLUMN base_data_set.f_variate_out IS '变量输出(0-否，1-是)';
COMMENT ON COLUMN base_data_set.f_has_page IS '分页(0-禁用，1-启用)';
COMMENT ON COLUMN base_data_set.f_data_echo_json IS '数据回显json';
COMMENT ON COLUMN base_data_set.f_data_exception_json IS '异常验证json';
COMMENT ON COLUMN base_data_set.f_data_js_json IS '数据处理json';
COMMENT ON COLUMN base_data_set.f_enabled_mark IS '有效标志(0-禁用，1-启用)';

CREATE TABLE base_data_set_relation (
  f_id VARCHAR(50) NOT NULL, 
  f_interface_id VARCHAR(50), 
  f_object_id VARCHAR(50), 
  f_object_type VARCHAR(50), 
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
COMMENT ON TABLE base_data_set_relation IS '数据集关联表';
COMMENT ON COLUMN base_data_set_relation.f_id IS '主键_id';
COMMENT ON COLUMN base_data_set_relation.f_interface_id IS '接口id';
COMMENT ON COLUMN base_data_set_relation.f_object_id IS '数据id';
COMMENT ON COLUMN base_data_set_relation.f_object_type IS '数据类型（printVersion、reportVersion）';
COMMENT ON COLUMN base_data_set_relation.f_sort_code IS '排序';
COMMENT ON COLUMN base_data_set_relation.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_data_set_relation.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_data_set_relation.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_data_set_relation.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_data_set_relation.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_data_set_relation.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_data_set_relation.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_data_set_relation.f_tenant_id IS '租户id';

CREATE TABLE base_data_type (
  f_id VARCHAR(50) NOT NULL, 
  f_full_name VARCHAR(50), 
  f_en_code VARCHAR(50), 
  f_kingcmaioa_key VARCHAR(255), 
  f_type INTEGER DEFAULT 0, 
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
COMMENT ON TABLE base_data_type IS '基准数据类型';
COMMENT ON COLUMN base_data_type.f_id IS '主键_id';
COMMENT ON COLUMN base_data_type.f_full_name IS '名称';
COMMENT ON COLUMN base_data_type.f_en_code IS '编码';
COMMENT ON COLUMN base_data_type.f_kingcmaioa_key IS '控件类型';
COMMENT ON COLUMN base_data_type.f_type IS '是否系统（1-系统, 2-自定义）';
COMMENT ON COLUMN base_data_type.f_sort_code IS '排序';
COMMENT ON COLUMN base_data_type.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_data_type.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_data_type.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_data_type.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_data_type.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_data_type.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_data_type.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_data_type.f_tenant_id IS '租户id';

CREATE TABLE base_data_type_mapping (
  f_id VARCHAR(50) NOT NULL, 
  f_kingcmaioa_key VARCHAR(50), 
  f_type_id VARCHAR(50), 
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
COMMENT ON TABLE base_data_type_mapping IS '控件映射';
COMMENT ON COLUMN base_data_type_mapping.f_id IS '主键_id';
COMMENT ON COLUMN base_data_type_mapping.f_kingcmaioa_key IS '控件类型';
COMMENT ON COLUMN base_data_type_mapping.f_type_id IS '基准数据类型id';
COMMENT ON COLUMN base_data_type_mapping.f_sort_code IS '排序';
COMMENT ON COLUMN base_data_type_mapping.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_data_type_mapping.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_data_type_mapping.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_data_type_mapping.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_data_type_mapping.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_data_type_mapping.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_data_type_mapping.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_data_type_mapping.f_tenant_id IS '租户id';

CREATE TABLE base_data_type_relation (
  f_id VARCHAR(50) NOT NULL, 
  f_base_id VARCHAR(50), 
  f_en_code VARCHAR(50), 
  f_type_id VARCHAR(50), 
  f_type INTEGER, 
  f_length_default INTEGER, 
  f_length_max INTEGER, 
  f_length_min INTEGER, 
  f_precision_default INTEGER, 
  f_precision_max INTEGER, 
  f_precision_min INTEGER, 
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
COMMENT ON TABLE base_data_type_relation IS '数据库字段类型映射';
COMMENT ON COLUMN base_data_type_relation.f_id IS '主键_id';
COMMENT ON COLUMN base_data_type_relation.f_base_id IS '数据库类型id';
COMMENT ON COLUMN base_data_type_relation.f_en_code IS '编码';
COMMENT ON COLUMN base_data_type_relation.f_type_id IS '基准数据类型id';
COMMENT ON COLUMN base_data_type_relation.f_type IS '是否系统（1-系统, 2-自定义）';
COMMENT ON COLUMN base_data_type_relation.f_length_default IS '长度默认值';
COMMENT ON COLUMN base_data_type_relation.f_length_max IS '长度最大值';
COMMENT ON COLUMN base_data_type_relation.f_length_min IS '长度最小值';
COMMENT ON COLUMN base_data_type_relation.f_precision_default IS '精度默认值';
COMMENT ON COLUMN base_data_type_relation.f_precision_max IS '精度最大值';
COMMENT ON COLUMN base_data_type_relation.f_precision_min IS '精度最小值';
COMMENT ON COLUMN base_data_type_relation.f_sort_code IS '排序';
COMMENT ON COLUMN base_data_type_relation.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_data_type_relation.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_data_type_relation.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_data_type_relation.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_data_type_relation.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_data_type_relation.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_data_type_relation.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_data_type_relation.f_tenant_id IS '租户id';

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
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL,
   PRIMARY KEY (f_id, f_tenant_id)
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
COMMENT ON COLUMN base_db_link.f_tenant_id IS '租户id';

CREATE TABLE base_dictionary_data (
  f_id VARCHAR(50) NOT NULL, 
  f_parent_id VARCHAR(50), 
  f_full_name VARCHAR(200), 
  f_en_code VARCHAR(200), 
  f_simple_spelling VARCHAR(500), 
  f_is_default INTEGER, 
  f_description VARCHAR(500), 
  f_enabled_mark INTEGER, 
  f_dictionary_type_id VARCHAR(50), 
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
COMMENT ON TABLE base_dictionary_data IS '字典数据';
COMMENT ON COLUMN base_dictionary_data.f_id IS '自然主键';
COMMENT ON COLUMN base_dictionary_data.f_parent_id IS '上级';
COMMENT ON COLUMN base_dictionary_data.f_full_name IS '名称';
COMMENT ON COLUMN base_dictionary_data.f_en_code IS '编号';
COMMENT ON COLUMN base_dictionary_data.f_simple_spelling IS '拼音';
COMMENT ON COLUMN base_dictionary_data.f_is_default IS '默认';
COMMENT ON COLUMN base_dictionary_data.f_description IS '描述';
COMMENT ON COLUMN base_dictionary_data.f_enabled_mark IS '有效标志';
COMMENT ON COLUMN base_dictionary_data.f_dictionary_type_id IS '类别主键';
COMMENT ON COLUMN base_dictionary_data.f_sort_code IS '排序';
COMMENT ON COLUMN base_dictionary_data.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_dictionary_data.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_dictionary_data.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_dictionary_data.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_dictionary_data.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_dictionary_data.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_dictionary_data.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_dictionary_data.f_tenant_id IS '租户id';

CREATE TABLE base_dictionary_type (
  f_id VARCHAR(50) NOT NULL, 
  f_parent_id VARCHAR(50), 
  f_full_name VARCHAR(200), 
  f_en_code VARCHAR(200), 
  f_is_tree INTEGER, 
  f_type INTEGER, 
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
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE base_dictionary_type IS '字典分类';
COMMENT ON COLUMN base_dictionary_type.f_id IS '自然主键';
COMMENT ON COLUMN base_dictionary_type.f_parent_id IS '上级';
COMMENT ON COLUMN base_dictionary_type.f_full_name IS '名称';
COMMENT ON COLUMN base_dictionary_type.f_en_code IS '编号';
COMMENT ON COLUMN base_dictionary_type.f_is_tree IS '树形';
COMMENT ON COLUMN base_dictionary_type.f_type IS '类型 1 系统 0 业务';
COMMENT ON COLUMN base_dictionary_type.f_description IS '描述或说明';
COMMENT ON COLUMN base_dictionary_type.f_enabled_mark IS '有效标志(0-禁用，1-启用)';
COMMENT ON COLUMN base_dictionary_type.f_sort_code IS '排序';
COMMENT ON COLUMN base_dictionary_type.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_dictionary_type.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_dictionary_type.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_dictionary_type.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_dictionary_type.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_dictionary_type.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_dictionary_type.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_dictionary_type.f_tenant_id IS '租户id';

CREATE TABLE base_file (
  f_id VARCHAR(50) NOT NULL, 
  f_file_version VARCHAR(500), 
  f_file_name VARCHAR(500), 
  f_type INTEGER, 
  f_url VARCHAR(500), 
  f_old_file_version_id VARCHAR(500), 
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
COMMENT ON TABLE base_file IS '文件在线编辑';
COMMENT ON COLUMN base_file.f_id IS '主键id';
COMMENT ON COLUMN base_file.f_file_version IS '文件版本';
COMMENT ON COLUMN base_file.f_file_name IS '文件名';
COMMENT ON COLUMN base_file.f_type IS '上传方式: 1.local 本地上传 2.http http上传 3.create 新建';
COMMENT ON COLUMN base_file.f_url IS 'http上传的url';
COMMENT ON COLUMN base_file.f_old_file_version_id IS '历史版本id';
COMMENT ON COLUMN base_file.f_sort_code IS '排序';
COMMENT ON COLUMN base_file.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_file.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_file.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_file.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_file.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_file.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_file.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_file.f_tenant_id IS '租户id';

CREATE TABLE base_group (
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
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE base_group IS '分组管理';
COMMENT ON COLUMN base_group.f_id IS '自然主键';
COMMENT ON COLUMN base_group.f_full_name IS '名称';
COMMENT ON COLUMN base_group.f_en_code IS '编码';
COMMENT ON COLUMN base_group.f_description IS '描述或说明';
COMMENT ON COLUMN base_group.f_enabled_mark IS '有效标志(0-禁用，1-启用)';
COMMENT ON COLUMN base_group.f_sort_code IS '排序';
COMMENT ON COLUMN base_group.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_group.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_group.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_group.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_group.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_group.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_group.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_group.f_tenant_id IS '租户id';

CREATE TABLE base_im_content (
  f_id VARCHAR(50) NOT NULL, 
  f_send_user_id VARCHAR(50), 
  f_send_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_receive_user_id VARCHAR(50), 
  f_receive_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_content TEXT, 
  f_content_type VARCHAR(50), 
  f_enabled_mark INTEGER, 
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
COMMENT ON TABLE base_im_content IS '聊天内容';
COMMENT ON COLUMN base_im_content.f_id IS '自然主键';
COMMENT ON COLUMN base_im_content.f_send_user_id IS '发送者';
COMMENT ON COLUMN base_im_content.f_send_time IS '发送时间';
COMMENT ON COLUMN base_im_content.f_receive_user_id IS '接收者';
COMMENT ON COLUMN base_im_content.f_receive_time IS '接收时间';
COMMENT ON COLUMN base_im_content.f_content IS '内容';
COMMENT ON COLUMN base_im_content.f_content_type IS '内容类型：text、img、file';
COMMENT ON COLUMN base_im_content.f_enabled_mark IS '有效标志(0-未读，1-已读)';
COMMENT ON COLUMN base_im_content.f_sort_code IS '排序';
COMMENT ON COLUMN base_im_content.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_im_content.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_im_content.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_im_content.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_im_content.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_im_content.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_im_content.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_im_content.f_tenant_id IS '租户id';

CREATE TABLE base_im_reply (
  f_id VARCHAR(50) NOT NULL, 
  f_user_id VARCHAR(50), 
  f_receive_user_id VARCHAR(50), 
  f_receive_time TIMESTAMP(0) WITHOUT TIME ZONE, 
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
COMMENT ON TABLE base_im_reply IS '聊天会话';
COMMENT ON COLUMN base_im_reply.f_id IS '主键';
COMMENT ON COLUMN base_im_reply.f_user_id IS '用户主键';
COMMENT ON COLUMN base_im_reply.f_receive_user_id IS '接收用户';
COMMENT ON COLUMN base_im_reply.f_receive_time IS '接收时间';
COMMENT ON COLUMN base_im_reply.f_sort_code IS '排序';
COMMENT ON COLUMN base_im_reply.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_im_reply.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_im_reply.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_im_reply.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_im_reply.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_im_reply.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_im_reply.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_im_reply.f_tenant_id IS '租户id';

CREATE TABLE base_integrate (
  f_id VARCHAR(50) NOT NULL, 
  f_full_name VARCHAR(200), 
  f_en_code VARCHAR(200), 
  f_template_json TEXT, 
  f_trigger_type INTEGER, 
  f_result_type INTEGER, 
  f_type INTEGER, 
  f_form_id VARCHAR(50), 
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
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE base_integrate IS '系统集成';
COMMENT ON COLUMN base_integrate.f_id IS '自然主键';
COMMENT ON COLUMN base_integrate.f_full_name IS '集成名称';
COMMENT ON COLUMN base_integrate.f_en_code IS '集成编号';
COMMENT ON COLUMN base_integrate.f_template_json IS '集成模板';
COMMENT ON COLUMN base_integrate.f_trigger_type IS '触发事件(1.新增 2.修改 3.删除)';
COMMENT ON COLUMN base_integrate.f_result_type IS '结果';
COMMENT ON COLUMN base_integrate.f_type IS '触发类型(1-事件，2-定时 )';
COMMENT ON COLUMN base_integrate.f_form_id IS '表单id';
COMMENT ON COLUMN base_integrate.f_description IS '描述或说明';
COMMENT ON COLUMN base_integrate.f_enabled_mark IS '有效标志(0-禁用，1-启用)';
COMMENT ON COLUMN base_integrate.f_sort_code IS '排序';
COMMENT ON COLUMN base_integrate.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_integrate.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_integrate.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_integrate.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_integrate.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_integrate.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_integrate.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_integrate.f_tenant_id IS '租户id';

CREATE TABLE base_integrate_node (
  f_id VARCHAR(50) NOT NULL, 
  f_task_id VARCHAR(50), 
  f_form_id VARCHAR(50), 
  f_node_type VARCHAR(50), 
  f_start_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_end_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_error_msg TEXT, 
  f_node_code VARCHAR(50), 
  f_node_name VARCHAR(50), 
  f_node_next VARCHAR(2000), 
  f_result_type INTEGER, 
  f_node_property_json TEXT, 
  f_enabled_mark INTEGER, 
  f_sort_code BIGINT, 
  f_creator_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_creator_user_id VARCHAR(50), 
  f_last_modify_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_last_modify_user_id VARCHAR(50), 
  f_delete_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_delete_user_id VARCHAR(50), 
  f_delete_mark INTEGER, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_description VARCHAR(500), 
  f_parent_id VARCHAR(50), 
  f_is_retry INTEGER,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE base_integrate_node IS '系统集成节点';
COMMENT ON COLUMN base_integrate_node.f_id IS '自然主键';
COMMENT ON COLUMN base_integrate_node.f_task_id IS '任务主键';
COMMENT ON COLUMN base_integrate_node.f_form_id IS '表单主键';
COMMENT ON COLUMN base_integrate_node.f_node_type IS '类型';
COMMENT ON COLUMN base_integrate_node.f_start_time IS '开始时间';
COMMENT ON COLUMN base_integrate_node.f_end_time IS '结束时间';
COMMENT ON COLUMN base_integrate_node.f_error_msg IS '异常提示';
COMMENT ON COLUMN base_integrate_node.f_node_code IS '节点编号';
COMMENT ON COLUMN base_integrate_node.f_node_name IS '节点名称';
COMMENT ON COLUMN base_integrate_node.f_node_next IS '下节点';
COMMENT ON COLUMN base_integrate_node.f_result_type IS '是否完成';
COMMENT ON COLUMN base_integrate_node.f_node_property_json IS '节点属性Json';
COMMENT ON COLUMN base_integrate_node.f_enabled_mark IS '有效标志(0-禁用，1-启用)';
COMMENT ON COLUMN base_integrate_node.f_sort_code IS '排序';
COMMENT ON COLUMN base_integrate_node.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_integrate_node.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_integrate_node.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_integrate_node.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_integrate_node.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_integrate_node.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_integrate_node.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_integrate_node.f_tenant_id IS '租户id';
COMMENT ON COLUMN base_integrate_node.f_description IS '描述或说明';
COMMENT ON COLUMN base_integrate_node.f_parent_id IS '父节点id';
COMMENT ON COLUMN base_integrate_node.f_is_retry IS '能否重试';

CREATE TABLE base_integrate_queue (
  f_id VARCHAR(50) NOT NULL, 
  f_full_name VARCHAR(50), 
  f_integrate_id VARCHAR(200), 
  f_execution_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_state INTEGER, 
  f_enabled_mark INTEGER, 
  f_creator_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_creator_user_id VARCHAR(50), 
  f_last_modify_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_last_modify_user_id VARCHAR(50), 
  f_delete_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_delete_user_id VARCHAR(50), 
  f_delete_mark INTEGER, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_description VARCHAR(4000), 
  f_sort_code BIGINT,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE base_integrate_queue IS '系统集成队列';
COMMENT ON COLUMN base_integrate_queue.f_id IS '自然主键';
COMMENT ON COLUMN base_integrate_queue.f_full_name IS '集成名称';
COMMENT ON COLUMN base_integrate_queue.f_integrate_id IS '集成主键';
COMMENT ON COLUMN base_integrate_queue.f_execution_time IS '执行时间';
COMMENT ON COLUMN base_integrate_queue.f_state IS '状态';
COMMENT ON COLUMN base_integrate_queue.f_enabled_mark IS '有效标志(0-禁用，1-启用)';
COMMENT ON COLUMN base_integrate_queue.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_integrate_queue.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_integrate_queue.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_integrate_queue.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_integrate_queue.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_integrate_queue.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_integrate_queue.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_integrate_queue.f_tenant_id IS '租户id';
COMMENT ON COLUMN base_integrate_queue.f_description IS '描述';
COMMENT ON COLUMN base_integrate_queue.f_sort_code IS '排序';

CREATE TABLE base_integrate_task (
  f_id VARCHAR(50) NOT NULL, 
  f_process_id VARCHAR(50), 
  f_parent_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_parent_id VARCHAR(50), 
  f_execution_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_template_json TEXT, 
  f_data TEXT, 
  f_data_id VARCHAR(50), 
  f_type INTEGER, 
  f_integrate_id VARCHAR(200), 
  f_result_type INTEGER, 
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
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE base_integrate_task IS '系统集成任务';
COMMENT ON COLUMN base_integrate_task.f_id IS '自然主键';
COMMENT ON COLUMN base_integrate_task.f_process_id IS '实例主键';
COMMENT ON COLUMN base_integrate_task.f_parent_time IS '父节点时间';
COMMENT ON COLUMN base_integrate_task.f_parent_id IS '父节点id';
COMMENT ON COLUMN base_integrate_task.f_execution_time IS '执行时间';
COMMENT ON COLUMN base_integrate_task.f_template_json IS '集成模板';
COMMENT ON COLUMN base_integrate_task.f_data IS '数据';
COMMENT ON COLUMN base_integrate_task.f_data_id IS '数据主键';
COMMENT ON COLUMN base_integrate_task.f_type IS '集成类型';
COMMENT ON COLUMN base_integrate_task.f_integrate_id IS '集成主键';
COMMENT ON COLUMN base_integrate_task.f_result_type IS '结果';
COMMENT ON COLUMN base_integrate_task.f_description IS '描述或说明';
COMMENT ON COLUMN base_integrate_task.f_enabled_mark IS '有效标志(0-失败，1-成功)';
COMMENT ON COLUMN base_integrate_task.f_sort_code IS '排序';
COMMENT ON COLUMN base_integrate_task.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_integrate_task.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_integrate_task.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_integrate_task.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_integrate_task.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_integrate_task.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_integrate_task.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_integrate_task.f_tenant_id IS '租户id';

CREATE TABLE base_intg_supplier (
  f_id VARCHAR(50) NOT NULL, 
  f_category VARCHAR(50), 
  f_full_name VARCHAR(200), 
  f_en_code VARCHAR(200), 
  f_secret_id VARCHAR(50), 
  f_secret_key VARCHAR(500), 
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
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE base_intg_supplier IS '集成中心-供应商';
COMMENT ON COLUMN base_intg_supplier.f_id IS '主键id';
COMMENT ON COLUMN base_intg_supplier.f_category IS '分类-字典表供应商类型';
COMMENT ON COLUMN base_intg_supplier.f_full_name IS '名称';
COMMENT ON COLUMN base_intg_supplier.f_en_code IS '编码';
COMMENT ON COLUMN base_intg_supplier.f_secret_id IS '秘钥id';
COMMENT ON COLUMN base_intg_supplier.f_secret_key IS '秘钥key';
COMMENT ON COLUMN base_intg_supplier.f_sort_code IS '排序';
COMMENT ON COLUMN base_intg_supplier.f_description IS '描述或说明';
COMMENT ON COLUMN base_intg_supplier.f_enabled_mark IS '有效标志(0-禁用，1-启用)';
COMMENT ON COLUMN base_intg_supplier.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_intg_supplier.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_intg_supplier.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_intg_supplier.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_intg_supplier.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_intg_supplier.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_intg_supplier.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_intg_supplier.f_tenant_id IS '租户id';

CREATE TABLE base_intg_supplier_tpl (
  f_id VARCHAR(50) NOT NULL, 
  f_full_name VARCHAR(200), 
  f_en_code VARCHAR(200), 
  f_message_type VARCHAR(50), 
  f_supplier_id VARCHAR(50), 
  f_content TEXT, 
  f_sms_signature VARCHAR(50), 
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
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE base_intg_supplier_tpl IS '供应商模板表';
COMMENT ON COLUMN base_intg_supplier_tpl.f_id IS '主键id';
COMMENT ON COLUMN base_intg_supplier_tpl.f_full_name IS '名称';
COMMENT ON COLUMN base_intg_supplier_tpl.f_en_code IS '编码';
COMMENT ON COLUMN base_intg_supplier_tpl.f_message_type IS '消息类型';
COMMENT ON COLUMN base_intg_supplier_tpl.f_supplier_id IS '供应商id';
COMMENT ON COLUMN base_intg_supplier_tpl.f_content IS '内容';
COMMENT ON COLUMN base_intg_supplier_tpl.f_sms_signature IS '短信签名';
COMMENT ON COLUMN base_intg_supplier_tpl.f_description IS '描述或说明';
COMMENT ON COLUMN base_intg_supplier_tpl.f_enabled_mark IS '有效标志(0-禁用，1-启用)';
COMMENT ON COLUMN base_intg_supplier_tpl.f_sort_code IS '排序';
COMMENT ON COLUMN base_intg_supplier_tpl.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_intg_supplier_tpl.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_intg_supplier_tpl.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_intg_supplier_tpl.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_intg_supplier_tpl.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_intg_supplier_tpl.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_intg_supplier_tpl.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_intg_supplier_tpl.f_tenant_id IS '租户id';

CREATE TABLE base_language (
  f_id VARCHAR(50) NOT NULL, 
  f_group_id VARCHAR(50), 
  f_en_code VARCHAR(200), 
  f_full_name VARCHAR(500), 
  f_language VARCHAR(50), 
  f_type INTEGER, 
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
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE base_language IS '字典数据';
COMMENT ON COLUMN base_language.f_id IS '自然主键';
COMMENT ON COLUMN base_language.f_group_id IS '翻译标记id';
COMMENT ON COLUMN base_language.f_en_code IS '翻译标记';
COMMENT ON COLUMN base_language.f_full_name IS '翻译内容';
COMMENT ON COLUMN base_language.f_language IS '语种（数据字典添加）';
COMMENT ON COLUMN base_language.f_type IS '类型：0-客户端，1-java服务端，2-net服务端';
COMMENT ON COLUMN base_language.f_description IS '描述';
COMMENT ON COLUMN base_language.f_enabled_mark IS '有效标志';
COMMENT ON COLUMN base_language.f_sort_code IS '排序';
COMMENT ON COLUMN base_language.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_language.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_language.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_language.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_language.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_language.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_language.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_language.f_tenant_id IS '租户id';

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
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_body_text TEXT, 
  f_category VARCHAR(200), 
  f_monitor_id VARCHAR(50),
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE base_message IS '消息实例';
COMMENT ON COLUMN base_message.f_id IS '自然主键';
COMMENT ON COLUMN base_message.f_type IS '类型(1-公告 2-流程 3-系统 4-日程)';
COMMENT ON COLUMN base_message.f_title IS '标题';
COMMENT ON COLUMN base_message.f_flow_type IS '流程类型(1:审批 2:委托)';
COMMENT ON COLUMN base_message.f_user_id IS '用户id';
COMMENT ON COLUMN base_message.f_is_read IS '是否阅读(0-未读 1-已读 2-已读且回执)';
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
COMMENT ON COLUMN base_message.f_tenant_id IS '租户id';
COMMENT ON COLUMN base_message.f_body_text IS '内容';
COMMENT ON COLUMN base_message.f_category IS '业务类别';
COMMENT ON COLUMN base_message.f_monitor_id IS '监控id';

CREATE TABLE base_module (
  f_id VARCHAR(50) NOT NULL, 
  f_parent_id VARCHAR(50), 
  f_type INTEGER, 
  f_full_name VARCHAR(200), 
  f_en_code VARCHAR(200), 
  f_category VARCHAR(50), 
  f_url_address VARCHAR(500), 
  f_icon VARCHAR(500), 
  f_link_target VARCHAR(50), 
  f_is_button_authorize INTEGER, 
  f_is_column_authorize INTEGER, 
  f_is_data_authorize INTEGER, 
  f_is_form_authorize INTEGER, 
  f_module_id VARCHAR(50), 
  f_system_id VARCHAR(50), 
  f_property_json TEXT, 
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
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_page_address VARCHAR(500), 
  f_no_show INTEGER DEFAULT 0,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE base_module IS '系统菜单';
COMMENT ON COLUMN base_module.f_id IS '自然主键';
COMMENT ON COLUMN base_module.f_parent_id IS '上级id';
COMMENT ON COLUMN base_module.f_type IS '类型(1-目录 2-页面 3-功能 4-字典 5-报表（原） 6-大屏 7-外链 8-门户, 9-流程，10-报表，11-回传)';
COMMENT ON COLUMN base_module.f_full_name IS '名称';
COMMENT ON COLUMN base_module.f_en_code IS '编码';
COMMENT ON COLUMN base_module.f_category IS '分类';
COMMENT ON COLUMN base_module.f_url_address IS '功能地址';
COMMENT ON COLUMN base_module.f_icon IS '菜单图标';
COMMENT ON COLUMN base_module.f_link_target IS '链接目标';
COMMENT ON COLUMN base_module.f_is_button_authorize IS '按钮权限';
COMMENT ON COLUMN base_module.f_is_column_authorize IS '列表权限';
COMMENT ON COLUMN base_module.f_is_data_authorize IS '数据权限';
COMMENT ON COLUMN base_module.f_is_form_authorize IS '表单权限';
COMMENT ON COLUMN base_module.f_module_id IS '关联功能id';
COMMENT ON COLUMN base_module.f_system_id IS '系统id';
COMMENT ON COLUMN base_module.f_property_json IS '扩展属性';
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
COMMENT ON COLUMN base_module.f_tenant_id IS '租户id';
COMMENT ON COLUMN base_module.f_page_address IS '页面地址';
COMMENT ON COLUMN base_module.f_no_show IS '是否隐藏1-是;';

CREATE TABLE base_module_authorize (
  f_id VARCHAR(50) NOT NULL, 
  f_full_name VARCHAR(200), 
  f_en_code VARCHAR(200), 
  f_type VARCHAR(50), 
  f_condition_symbol VARCHAR(500), 
  f_condition_text VARCHAR(500), 
  f_property_json TEXT, 
  f_module_id VARCHAR(50), 
  f_field_rule INTEGER, 
  f_child_table_key VARCHAR(50), 
  f_bind_table VARCHAR(50), 
  f_format VARCHAR(20), 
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
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE base_module_authorize IS '数据权限配置';
COMMENT ON COLUMN base_module_authorize.f_id IS '自然主键';
COMMENT ON COLUMN base_module_authorize.f_full_name IS '字段名称';
COMMENT ON COLUMN base_module_authorize.f_en_code IS '字段编号';
COMMENT ON COLUMN base_module_authorize.f_type IS '字段类型';
COMMENT ON COLUMN base_module_authorize.f_condition_symbol IS '条件符号';
COMMENT ON COLUMN base_module_authorize.f_condition_text IS '条件内容';
COMMENT ON COLUMN base_module_authorize.f_property_json IS '扩展属性';
COMMENT ON COLUMN base_module_authorize.f_module_id IS '功能主键';
COMMENT ON COLUMN base_module_authorize.f_field_rule IS '字段规则(0-主表 1-副表 2-子表)';
COMMENT ON COLUMN base_module_authorize.f_child_table_key IS '子表规则key';
COMMENT ON COLUMN base_module_authorize.f_bind_table IS '绑定表格Id';
COMMENT ON COLUMN base_module_authorize.f_format IS '时间格式';
COMMENT ON COLUMN base_module_authorize.f_description IS '描述或说明';
COMMENT ON COLUMN base_module_authorize.f_enabled_mark IS '有效标志(0-禁用，1-启用)';
COMMENT ON COLUMN base_module_authorize.f_sort_code IS '排序';
COMMENT ON COLUMN base_module_authorize.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_module_authorize.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_module_authorize.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_module_authorize.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_module_authorize.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_module_authorize.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_module_authorize.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_module_authorize.f_tenant_id IS '租户id';

CREATE TABLE base_module_button (
  f_id VARCHAR(50) NOT NULL, 
  f_parent_id VARCHAR(50), 
  f_full_name VARCHAR(200), 
  f_en_code VARCHAR(200), 
  f_icon VARCHAR(500), 
  f_url_address VARCHAR(500), 
  f_property_json TEXT, 
  f_module_id VARCHAR(50), 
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
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE base_module_button IS '按钮权限';
COMMENT ON COLUMN base_module_button.f_id IS '自然主键';
COMMENT ON COLUMN base_module_button.f_parent_id IS '按钮上级';
COMMENT ON COLUMN base_module_button.f_full_name IS '按钮名称';
COMMENT ON COLUMN base_module_button.f_en_code IS '按钮编号';
COMMENT ON COLUMN base_module_button.f_icon IS '按钮图标';
COMMENT ON COLUMN base_module_button.f_url_address IS '请求地址';
COMMENT ON COLUMN base_module_button.f_property_json IS '扩展属性';
COMMENT ON COLUMN base_module_button.f_module_id IS '功能主键';
COMMENT ON COLUMN base_module_button.f_description IS '描述或说明';
COMMENT ON COLUMN base_module_button.f_enabled_mark IS '有效标志(0-禁用，1-启用)';
COMMENT ON COLUMN base_module_button.f_sort_code IS '排序';
COMMENT ON COLUMN base_module_button.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_module_button.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_module_button.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_module_button.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_module_button.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_module_button.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_module_button.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_module_button.f_tenant_id IS '租户id';

CREATE TABLE base_module_column (
  f_id VARCHAR(50) NOT NULL, 
  f_parent_id VARCHAR(50), 
  f_full_name VARCHAR(200), 
  f_en_code VARCHAR(200), 
  f_bind_table VARCHAR(50), 
  f_bind_table_name VARCHAR(50), 
  f_property_json TEXT, 
  f_module_id VARCHAR(50), 
  f_field_rule INTEGER, 
  f_child_table_key VARCHAR(50), 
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
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE base_module_column IS '列表权限';
COMMENT ON COLUMN base_module_column.f_id IS '自然主键';
COMMENT ON COLUMN base_module_column.f_parent_id IS '上级id';
COMMENT ON COLUMN base_module_column.f_full_name IS '名称';
COMMENT ON COLUMN base_module_column.f_en_code IS '编码';
COMMENT ON COLUMN base_module_column.f_bind_table IS '绑定表格Id';
COMMENT ON COLUMN base_module_column.f_bind_table_name IS '绑定表格描述';
COMMENT ON COLUMN base_module_column.f_property_json IS '扩展属性';
COMMENT ON COLUMN base_module_column.f_module_id IS '功能主键';
COMMENT ON COLUMN base_module_column.f_field_rule IS '字段规则(0-主表 1-副表 2-子表)';
COMMENT ON COLUMN base_module_column.f_child_table_key IS '子表规则key';
COMMENT ON COLUMN base_module_column.f_description IS '描述或说明';
COMMENT ON COLUMN base_module_column.f_enabled_mark IS '有效标志(0-禁用，1-启用)';
COMMENT ON COLUMN base_module_column.f_sort_code IS '排序';
COMMENT ON COLUMN base_module_column.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_module_column.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_module_column.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_module_column.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_module_column.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_module_column.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_module_column.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_module_column.f_tenant_id IS '租户id';

CREATE TABLE base_module_data (
  f_id VARCHAR(50) NOT NULL, 
  f_module_type VARCHAR(50), 
  f_module_id VARCHAR(50), 
  f_description VARCHAR(500), 
  f_enabled_mark INTEGER, 
  f_system_id VARCHAR(50), 
  f_creator_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_creator_user_id VARCHAR(50), 
  f_last_modify_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_last_modify_user_id VARCHAR(50), 
  f_delete_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_delete_user_id VARCHAR(50), 
  f_delete_mark INTEGER, 
  f_sort_code BIGINT, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE base_module_data IS '常用菜单';
COMMENT ON COLUMN base_module_data.f_id IS '自然主键';
COMMENT ON COLUMN base_module_data.f_module_type IS '对象类型';
COMMENT ON COLUMN base_module_data.f_module_id IS '对象主键';
COMMENT ON COLUMN base_module_data.f_description IS '描述或说明';
COMMENT ON COLUMN base_module_data.f_enabled_mark IS '有效标志(0-禁用，1-启用)';
COMMENT ON COLUMN base_module_data.f_system_id IS '系统id';
COMMENT ON COLUMN base_module_data.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_module_data.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_module_data.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_module_data.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_module_data.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_module_data.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_module_data.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_module_data.f_sort_code IS '排序';
COMMENT ON COLUMN base_module_data.f_tenant_id IS '租户id';

CREATE TABLE base_module_form (
  f_id VARCHAR(50) NOT NULL, 
  f_parent_id VARCHAR(50), 
  f_full_name VARCHAR(200), 
  f_en_code VARCHAR(200), 
  f_property_json TEXT, 
  f_module_id VARCHAR(50), 
  f_field_rule INTEGER, 
  f_child_table_key VARCHAR(50), 
  f_bind_table VARCHAR(50), 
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
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE base_module_form IS '表单权限';
COMMENT ON COLUMN base_module_form.f_id IS '自然主键';
COMMENT ON COLUMN base_module_form.f_parent_id IS '表单上级';
COMMENT ON COLUMN base_module_form.f_full_name IS '名称';
COMMENT ON COLUMN base_module_form.f_en_code IS '编码';
COMMENT ON COLUMN base_module_form.f_property_json IS '扩展属性';
COMMENT ON COLUMN base_module_form.f_module_id IS '功能主键';
COMMENT ON COLUMN base_module_form.f_field_rule IS '字段规则(0-主表 1-副表 2-子表)';
COMMENT ON COLUMN base_module_form.f_child_table_key IS '子表规则key';
COMMENT ON COLUMN base_module_form.f_bind_table IS '绑定表格Id';
COMMENT ON COLUMN base_module_form.f_description IS '描述或说明';
COMMENT ON COLUMN base_module_form.f_enabled_mark IS '有效标志(0-禁用，1-启用)';
COMMENT ON COLUMN base_module_form.f_sort_code IS '排序';
COMMENT ON COLUMN base_module_form.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_module_form.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_module_form.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_module_form.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_module_form.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_module_form.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_module_form.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_module_form.f_tenant_id IS '租户id';

CREATE TABLE base_module_link (
  f_id VARCHAR(50) NOT NULL, 
  f_link_id VARCHAR(50), 
  f_link_tables VARCHAR(200), 
  f_module_id VARCHAR(50), 
  f_type INTEGER, 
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
COMMENT ON TABLE base_module_link IS '数据权限连接管理';
COMMENT ON COLUMN base_module_link.f_id IS '自然主键';
COMMENT ON COLUMN base_module_link.f_link_id IS '数据源连接';
COMMENT ON COLUMN base_module_link.f_link_tables IS '连接表名';
COMMENT ON COLUMN base_module_link.f_module_id IS '菜单主键';
COMMENT ON COLUMN base_module_link.f_type IS '权限类型(1:列表权限，2：数据权限，3：表单权限)';
COMMENT ON COLUMN base_module_link.f_sort_code IS '排序';
COMMENT ON COLUMN base_module_link.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_module_link.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_module_link.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_module_link.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_module_link.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_module_link.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_module_link.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_module_link.f_tenant_id IS '租户id';

CREATE TABLE base_module_scheme (
  f_id VARCHAR(50) NOT NULL, 
  f_en_code VARCHAR(200), 
  f_full_name VARCHAR(100), 
  f_condition_json TEXT, 
  f_condition_text VARCHAR(500), 
  f_description VARCHAR(500), 
  f_module_id VARCHAR(50), 
  f_all_data INTEGER, 
  f_enabled_mark INTEGER, 
  f_sort_code BIGINT, 
  f_match_logic VARCHAR(50), 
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
COMMENT ON TABLE base_module_scheme IS '数据权限方案';
COMMENT ON COLUMN base_module_scheme.f_id IS '自然主键';
COMMENT ON COLUMN base_module_scheme.f_en_code IS '方案编号';
COMMENT ON COLUMN base_module_scheme.f_full_name IS '方案名称';
COMMENT ON COLUMN base_module_scheme.f_condition_json IS '条件规则Json';
COMMENT ON COLUMN base_module_scheme.f_condition_text IS '条件规则描述';
COMMENT ON COLUMN base_module_scheme.f_description IS '描述或说明';
COMMENT ON COLUMN base_module_scheme.f_module_id IS '功能主键';
COMMENT ON COLUMN base_module_scheme.f_all_data IS '全部数据标识';
COMMENT ON COLUMN base_module_scheme.f_enabled_mark IS '有效标志(0-禁用，1-启用)';
COMMENT ON COLUMN base_module_scheme.f_sort_code IS '排序';
COMMENT ON COLUMN base_module_scheme.f_match_logic IS '分组匹配逻辑';
COMMENT ON COLUMN base_module_scheme.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_module_scheme.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_module_scheme.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_module_scheme.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_module_scheme.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_module_scheme.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_module_scheme.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_module_scheme.f_tenant_id IS '租户id';

CREATE TABLE base_module_use_num (
  f_id VARCHAR(50) NOT NULL, 
  f_user_id VARCHAR(50), 
  f_module_id VARCHAR(50), 
  f_use_num INTEGER, 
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
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_system_code VARCHAR(50),
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE base_module_use_num IS '菜单使用次数';
COMMENT ON COLUMN base_module_use_num.f_id IS '自然主键';
COMMENT ON COLUMN base_module_use_num.f_user_id IS '用户id';
COMMENT ON COLUMN base_module_use_num.f_module_id IS '功能id';
COMMENT ON COLUMN base_module_use_num.f_use_num IS '使用次数';
COMMENT ON COLUMN base_module_use_num.f_description IS '描述或说明';
COMMENT ON COLUMN base_module_use_num.f_enabled_mark IS '有效标志(0-禁用，1-启用)';
COMMENT ON COLUMN base_module_use_num.f_sort_code IS '排序';
COMMENT ON COLUMN base_module_use_num.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_module_use_num.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_module_use_num.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_module_use_num.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_module_use_num.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_module_use_num.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_module_use_num.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_module_use_num.f_tenant_id IS '租户id';
COMMENT ON COLUMN base_module_use_num.f_system_code IS '系统编码';

CREATE TABLE base_msg_account (
  f_id VARCHAR(50) NOT NULL, 
  f_category VARCHAR(50), 
  f_full_name VARCHAR(200), 
  f_en_code VARCHAR(200), 
  f_end_point VARCHAR(500), 
  f_supplier_id VARCHAR(50), 
  f_address_name VARCHAR(50), 
  f_smtp_server VARCHAR(50), 
  f_smtp_port INTEGER, 
  f_ssl_link INTEGER, 
  f_smtp_user VARCHAR(50), 
  f_smtp_password VARCHAR(50), 
  f_message_type VARCHAR(50), 
  f_token VARCHAR(500), 
  f_aes_key VARCHAR(50), 
  f_region VARCHAR(50), 
  f_sdk_app_id VARCHAR(50), 
  f_webhook_address VARCHAR(500), 
  f_approve_type INTEGER, 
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
  f_is_default INTEGER, 
  f_sms_signature VARCHAR(50),
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE base_msg_account IS '账号配置表';
COMMENT ON COLUMN base_msg_account.f_id IS '主键id';
COMMENT ON COLUMN base_msg_account.f_category IS '分类';
COMMENT ON COLUMN base_msg_account.f_full_name IS '名称';
COMMENT ON COLUMN base_msg_account.f_en_code IS '编码';
COMMENT ON COLUMN base_msg_account.f_end_point IS '服务端点';
COMMENT ON COLUMN base_msg_account.f_supplier_id IS '供应商id';
COMMENT ON COLUMN base_msg_account.f_address_name IS '发件人昵称';
COMMENT ON COLUMN base_msg_account.f_smtp_server IS 'SMTP服务器';
COMMENT ON COLUMN base_msg_account.f_smtp_port IS 'SMTP端口';
COMMENT ON COLUMN base_msg_account.f_ssl_link IS 'SSL安全链接';
COMMENT ON COLUMN base_msg_account.f_smtp_user IS 'SMTP用户';
COMMENT ON COLUMN base_msg_account.f_smtp_password IS 'SMTP密码';
COMMENT ON COLUMN base_msg_account.f_message_type IS '消息类型';
COMMENT ON COLUMN base_msg_account.f_token IS '令牌';
COMMENT ON COLUMN base_msg_account.f_aes_key IS '公众号消息加解秘钥(EncodingAESKey)';
COMMENT ON COLUMN base_msg_account.f_region IS '地域';
COMMENT ON COLUMN base_msg_account.f_sdk_app_id IS 'SDK AppID（腾讯云）';
COMMENT ON COLUMN base_msg_account.f_webhook_address IS 'WebHook地址';
COMMENT ON COLUMN base_msg_account.f_approve_type IS '认证类型';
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
COMMENT ON COLUMN base_msg_account.f_is_default IS '是否默认';
COMMENT ON COLUMN base_msg_account.f_sms_signature IS '短信签名';

CREATE TABLE base_msg_monitor (
  f_id VARCHAR(50) NOT NULL, 
  f_message_type VARCHAR(50), 
  f_category VARCHAR(200), 
  f_send_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_title VARCHAR(200), 
  f_send_type INTEGER, 
  f_status INTEGER, 
  f_retry_json TEXT, 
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
COMMENT ON COLUMN base_msg_monitor.f_message_type IS '消息类型';
COMMENT ON COLUMN base_msg_monitor.f_category IS '业务分类';
COMMENT ON COLUMN base_msg_monitor.f_send_time IS '发送时间';
COMMENT ON COLUMN base_msg_monitor.f_title IS '标题';
COMMENT ON COLUMN base_msg_monitor.f_send_type IS '发送方式(0-同步，1-异步)';
COMMENT ON COLUMN base_msg_monitor.f_status IS '状态(0-成功，1-失败 2-正在发送)';
COMMENT ON COLUMN base_msg_monitor.f_retry_json IS '重试参数';
COMMENT ON COLUMN base_msg_monitor.f_sort_code IS '排序';
COMMENT ON COLUMN base_msg_monitor.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_msg_monitor.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_msg_monitor.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_msg_monitor.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_msg_monitor.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_msg_monitor.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_msg_monitor.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_msg_monitor.f_tenant_id IS '租户id';

CREATE TABLE base_msg_receive (
  f_id VARCHAR(50) NOT NULL, 
  f_type INTEGER, 
  f_category VARCHAR(50), 
  f_config_json VARCHAR(5000), 
  f_enabled_mark INTEGER, 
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
COMMENT ON TABLE base_msg_receive IS '接收配置表';
COMMENT ON COLUMN base_msg_receive.f_id IS '主键id';
COMMENT ON COLUMN base_msg_receive.f_type IS '数据来源（0-配置 1-个人）';
COMMENT ON COLUMN base_msg_receive.f_category IS '业务分类(三级)';
COMMENT ON COLUMN base_msg_receive.f_config_json IS '接收配置';
COMMENT ON COLUMN base_msg_receive.f_enabled_mark IS '有效标志(0-禁用，1-启用)';
COMMENT ON COLUMN base_msg_receive.f_sort_code IS '排序';
COMMENT ON COLUMN base_msg_receive.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_msg_receive.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_msg_receive.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_msg_receive.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_msg_receive.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_msg_receive.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_msg_receive.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_msg_receive.f_tenant_id IS '租户id';

CREATE TABLE base_msg_record (
  f_id VARCHAR(50) NOT NULL, 
  f_monitor_id VARCHAR(50), 
  f_status INTEGER, 
  f_send_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_receive_user VARCHAR(255), 
  f_description VARCHAR(500), 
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
COMMENT ON TABLE base_msg_record IS '消息记录表';
COMMENT ON COLUMN base_msg_record.f_id IS '主键id';
COMMENT ON COLUMN base_msg_record.f_monitor_id IS '监控id';
COMMENT ON COLUMN base_msg_record.f_status IS '发送状态（0-成功 1-失败）';
COMMENT ON COLUMN base_msg_record.f_send_time IS '发送时间';
COMMENT ON COLUMN base_msg_record.f_receive_user IS '接收用户';
COMMENT ON COLUMN base_msg_record.f_description IS '描述或说明';
COMMENT ON COLUMN base_msg_record.f_sort_code IS '排序';
COMMENT ON COLUMN base_msg_record.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_msg_record.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_msg_record.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_msg_record.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_msg_record.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_msg_record.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_msg_record.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_msg_record.f_tenant_id IS '租户id';

CREATE TABLE base_msg_send (
  f_id VARCHAR(50) NOT NULL, 
  f_full_name VARCHAR(200), 
  f_en_code VARCHAR(200), 
  f_template_type VARCHAR(50), 
  f_category VARCHAR(200), 
  f_send_type INTEGER, 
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
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE base_msg_send IS '消息发送配置表';
COMMENT ON COLUMN base_msg_send.f_id IS '主键id';
COMMENT ON COLUMN base_msg_send.f_full_name IS '名称';
COMMENT ON COLUMN base_msg_send.f_en_code IS '编码';
COMMENT ON COLUMN base_msg_send.f_template_type IS '模板类型';
COMMENT ON COLUMN base_msg_send.f_category IS '业务分类';
COMMENT ON COLUMN base_msg_send.f_send_type IS '发送方式(0-同步，1-异步)';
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
COMMENT ON COLUMN base_msg_send.f_tenant_id IS '租户id';

CREATE TABLE base_msg_send_template (
  f_id VARCHAR(50) NOT NULL, 
  f_send_config_id VARCHAR(50), 
  f_message_type VARCHAR(50), 
  f_template_id VARCHAR(50), 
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
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE base_msg_send_template IS '发送配置模板表';
COMMENT ON COLUMN base_msg_send_template.f_id IS '主键id';
COMMENT ON COLUMN base_msg_send_template.f_send_config_id IS '消息发送配置id';
COMMENT ON COLUMN base_msg_send_template.f_message_type IS '消息类型';
COMMENT ON COLUMN base_msg_send_template.f_template_id IS '消息模板id';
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
COMMENT ON COLUMN base_msg_send_template.f_tenant_id IS '租户id';

CREATE TABLE base_msg_sensitive (
  f_id VARCHAR(50) NOT NULL, 
  f_sensitive_word VARCHAR(50), 
  f_replace_text VARCHAR(5000), 
  f_enabled_mark INTEGER, 
  f_sort_code BIGINT, 
  f_creator_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_creator_user_id VARCHAR(50), 
  f_last_modify_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_last_modify_user_id VARCHAR(50), 
  f_delete_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_delete_user_id VARCHAR(50), 
  f_delete_mark INTEGER, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_description VARCHAR(500),
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE base_msg_sensitive IS '消息敏感词配置表';
COMMENT ON COLUMN base_msg_sensitive.f_id IS '主键id';
COMMENT ON COLUMN base_msg_sensitive.f_sensitive_word IS '敏感词';
COMMENT ON COLUMN base_msg_sensitive.f_replace_text IS '替代内容';
COMMENT ON COLUMN base_msg_sensitive.f_enabled_mark IS '有效标志(0-禁用，1-启用)';
COMMENT ON COLUMN base_msg_sensitive.f_sort_code IS '排序';
COMMENT ON COLUMN base_msg_sensitive.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_msg_sensitive.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_msg_sensitive.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_msg_sensitive.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_msg_sensitive.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_msg_sensitive.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_msg_sensitive.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_msg_sensitive.f_tenant_id IS '租户id';
COMMENT ON COLUMN base_msg_sensitive.f_description IS '描述或说明';

CREATE TABLE base_msg_short_link (
  f_id VARCHAR(50) NOT NULL, 
  f_short_link VARCHAR(200), 
  f_real_pc_link VARCHAR(500), 
  f_real_app_link VARCHAR(500), 
  f_body_text TEXT, 
  f_is_used INTEGER, 
  f_click_num INTEGER, 
  f_unable_num INTEGER, 
  f_unable_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_user_id VARCHAR(50), 
  f_enabled_mark INTEGER, 
  f_creator_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_creator_user_id VARCHAR(50), 
  f_last_modify_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_last_modify_user_id VARCHAR(50), 
  f_delete_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_delete_user_id VARCHAR(50), 
  f_delete_mark INTEGER, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_sort_code BIGINT,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE base_msg_short_link IS '消息链接表';
COMMENT ON COLUMN base_msg_short_link.f_id IS '自然主键';
COMMENT ON COLUMN base_msg_short_link.f_short_link IS '短链接';
COMMENT ON COLUMN base_msg_short_link.f_real_pc_link IS 'PC端链接';
COMMENT ON COLUMN base_msg_short_link.f_real_app_link IS 'App端链接';
COMMENT ON COLUMN base_msg_short_link.f_body_text IS '流程内容';
COMMENT ON COLUMN base_msg_short_link.f_is_used IS '是否点击后失效';
COMMENT ON COLUMN base_msg_short_link.f_click_num IS '点击次数';
COMMENT ON COLUMN base_msg_short_link.f_unable_num IS '失效次数';
COMMENT ON COLUMN base_msg_short_link.f_unable_time IS '失效时间';
COMMENT ON COLUMN base_msg_short_link.f_user_id IS '用户id';
COMMENT ON COLUMN base_msg_short_link.f_enabled_mark IS '有效标志(0-禁用，1-启用)';
COMMENT ON COLUMN base_msg_short_link.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_msg_short_link.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_msg_short_link.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_msg_short_link.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_msg_short_link.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_msg_short_link.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_msg_short_link.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_msg_short_link.f_tenant_id IS '租户id';
COMMENT ON COLUMN base_msg_short_link.f_sort_code IS '排序';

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
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL,
   PRIMARY KEY (f_id, f_tenant_id)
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
COMMENT ON COLUMN base_msg_sms_field.f_tenant_id IS '租户id';

CREATE TABLE base_msg_template (
  f_id VARCHAR(50) NOT NULL, 
  f_full_name VARCHAR(200), 
  f_en_code VARCHAR(200), 
  f_template_type VARCHAR(50), 
  f_category VARCHAR(255), 
  f_message_type VARCHAR(50), 
  f_wx_skip VARCHAR(50), 
  f_xcx_app_id VARCHAR(50), 
  f_title VARCHAR(200), 
  f_content TEXT, 
  f_template_id VARCHAR(50), 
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
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_email_type INTEGER,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE base_msg_template IS '消息模板表';
COMMENT ON COLUMN base_msg_template.f_id IS '主键id';
COMMENT ON COLUMN base_msg_template.f_full_name IS '名称';
COMMENT ON COLUMN base_msg_template.f_en_code IS '编码';
COMMENT ON COLUMN base_msg_template.f_template_type IS '模板类型';
COMMENT ON COLUMN base_msg_template.f_category IS '业务分类';
COMMENT ON COLUMN base_msg_template.f_message_type IS '消息类型';
COMMENT ON COLUMN base_msg_template.f_wx_skip IS '跳转方式';
COMMENT ON COLUMN base_msg_template.f_xcx_app_id IS '小程序id';
COMMENT ON COLUMN base_msg_template.f_title IS '消息标题';
COMMENT ON COLUMN base_msg_template.f_content IS '消息内容';
COMMENT ON COLUMN base_msg_template.f_template_id IS '供应商模板id';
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
COMMENT ON COLUMN base_msg_template.f_tenant_id IS '租户id';
COMMENT ON COLUMN base_msg_template.f_email_type IS '邮件类型0-邮件模板 1-自定义模板';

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
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL,
   PRIMARY KEY (f_id, f_tenant_id)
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
COMMENT ON COLUMN base_msg_template_param.f_tenant_id IS '租户id';

CREATE TABLE base_msg_variable (
  f_id VARCHAR(50) NOT NULL, 
  f_template_id VARCHAR(50), 
  f_field_id VARCHAR(50), 
  f_variable VARCHAR(50), 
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
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE base_msg_variable IS '消息模版变量表';
COMMENT ON COLUMN base_msg_variable.f_id IS '主键id';
COMMENT ON COLUMN base_msg_variable.f_template_id IS '消息模板id';
COMMENT ON COLUMN base_msg_variable.f_field_id IS '参数id';
COMMENT ON COLUMN base_msg_variable.f_variable IS '变量';
COMMENT ON COLUMN base_msg_variable.f_field IS '参数';
COMMENT ON COLUMN base_msg_variable.f_is_title IS '是否标题';
COMMENT ON COLUMN base_msg_variable.f_enabled_mark IS '有效标志(0-禁用，1-启用)';
COMMENT ON COLUMN base_msg_variable.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_msg_variable.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_msg_variable.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_msg_variable.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_msg_variable.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_msg_variable.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_msg_variable.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_msg_variable.f_sort_code IS '排序';
COMMENT ON COLUMN base_msg_variable.f_tenant_id IS '租户id';

CREATE TABLE base_msg_wechat_user (
  f_id VARCHAR(50) NOT NULL, 
  f_gzh_id VARCHAR(50), 
  f_user_id VARCHAR(50), 
  f_open_id VARCHAR(50), 
  f_close_mark INTEGER, 
  f_enabled_mark INTEGER, 
  f_creator_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_creator_user_id VARCHAR(50), 
  f_last_modify_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_last_modify_user_id VARCHAR(50), 
  f_delete_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_delete_user_id VARCHAR(50), 
  f_delete_mark INTEGER, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_sort_code BIGINT,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE base_msg_wechat_user IS '微信公众号用户关联表';
COMMENT ON COLUMN base_msg_wechat_user.f_id IS '主键id';
COMMENT ON COLUMN base_msg_wechat_user.f_gzh_id IS '微信公众号id';
COMMENT ON COLUMN base_msg_wechat_user.f_user_id IS '用户id';
COMMENT ON COLUMN base_msg_wechat_user.f_open_id IS '微信公众号用户id';
COMMENT ON COLUMN base_msg_wechat_user.f_close_mark IS '是否关注';
COMMENT ON COLUMN base_msg_wechat_user.f_enabled_mark IS '有效标志(0-禁用，1-启用)';
COMMENT ON COLUMN base_msg_wechat_user.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_msg_wechat_user.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_msg_wechat_user.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_msg_wechat_user.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_msg_wechat_user.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_msg_wechat_user.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_msg_wechat_user.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_msg_wechat_user.f_tenant_id IS '租户id';
COMMENT ON COLUMN base_msg_wechat_user.f_sort_code IS '排序';

CREATE TABLE base_notice (
  f_id VARCHAR(50) NOT NULL, 
  f_title VARCHAR(200), 
  f_body_text TEXT, 
  f_to_user_ids TEXT, 
  f_cover_image TEXT, 
  f_files TEXT, 
  f_expiration_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_category VARCHAR(50), 
  f_type INTEGER, 
  f_send_config_id VARCHAR(50), 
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
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_reply_type INTEGER, 
  f_send_time TIMESTAMP(0) WITHOUT TIME ZONE,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE base_notice IS '消息实例';
COMMENT ON COLUMN base_notice.f_id IS '自然主键';
COMMENT ON COLUMN base_notice.f_title IS '标题';
COMMENT ON COLUMN base_notice.f_body_text IS '正文';
COMMENT ON COLUMN base_notice.f_to_user_ids IS '收件用户';
COMMENT ON COLUMN base_notice.f_cover_image IS '封面图片';
COMMENT ON COLUMN base_notice.f_files IS '附件';
COMMENT ON COLUMN base_notice.f_expiration_time IS '过期时间';
COMMENT ON COLUMN base_notice.f_category IS '分类';
COMMENT ON COLUMN base_notice.f_type IS '提醒类型 1-站内信 2-自定义 3-不通知';
COMMENT ON COLUMN base_notice.f_send_config_id IS '发送配置';
COMMENT ON COLUMN base_notice.f_description IS '描述或说明';
COMMENT ON COLUMN base_notice.f_enabled_mark IS '有效标志(0-禁用，1-启用)';
COMMENT ON COLUMN base_notice.f_sort_code IS '排序';
COMMENT ON COLUMN base_notice.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_notice.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_notice.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_notice.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_notice.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_notice.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_notice.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_notice.f_tenant_id IS '租户id';
COMMENT ON COLUMN base_notice.f_reply_type IS '回执类型（0-未开启回执,1-阅读后即回执,2-手动发送回执）';
COMMENT ON COLUMN base_notice.f_send_time IS '定时发送时间';

CREATE TABLE base_organize (
  f_id VARCHAR(50) NOT NULL, 
  f_parent_id VARCHAR(50), 
  f_category VARCHAR(50), 
  f_en_code VARCHAR(200), 
  f_full_name VARCHAR(200), 
  f_manager_id VARCHAR(50), 
  f_property_json TEXT, 
  f_organize_id_tree TEXT, 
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
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_duty_position VARCHAR(50), 
  f_org_name_tree TEXT,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE base_organize IS '组织机构';
COMMENT ON COLUMN base_organize.f_id IS '自然主键';
COMMENT ON COLUMN base_organize.f_parent_id IS '机构上级';
COMMENT ON COLUMN base_organize.f_category IS '机构分类';
COMMENT ON COLUMN base_organize.f_en_code IS '机构编号';
COMMENT ON COLUMN base_organize.f_full_name IS '机构名称';
COMMENT ON COLUMN base_organize.f_manager_id IS '机构主管';
COMMENT ON COLUMN base_organize.f_property_json IS '扩展属性';
COMMENT ON COLUMN base_organize.f_organize_id_tree IS '父级组织';
COMMENT ON COLUMN base_organize.f_description IS '描述或说明';
COMMENT ON COLUMN base_organize.f_enabled_mark IS '有效标志(0-禁用，1-启用)';
COMMENT ON COLUMN base_organize.f_sort_code IS '排序';
COMMENT ON COLUMN base_organize.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_organize.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_organize.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_organize.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_organize.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_organize.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_organize.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_organize.f_tenant_id IS '租户id';
COMMENT ON COLUMN base_organize.f_duty_position IS '责任岗位';
COMMENT ON COLUMN base_organize.f_org_name_tree IS '机构全名称';

CREATE TABLE base_organize_administrator (
  f_id VARCHAR(50) NOT NULL, 
  f_user_id VARCHAR(50), 
  f_organize_id VARCHAR(50), 
  f_organize_type VARCHAR(50), 
  f_this_layer_add INTEGER, 
  f_this_layer_edit INTEGER, 
  f_this_layer_delete INTEGER, 
  f_sub_layer_add INTEGER, 
  f_sub_layer_edit INTEGER, 
  f_sub_layer_delete INTEGER, 
  f_this_layer_select INTEGER, 
  f_sub_layer_select INTEGER, 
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
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_manager_group VARCHAR(500),
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE base_organize_administrator IS '机构分级管理员';
COMMENT ON COLUMN base_organize_administrator.f_id IS '自然主键';
COMMENT ON COLUMN base_organize_administrator.f_user_id IS '用户主键';
COMMENT ON COLUMN base_organize_administrator.f_organize_id IS '机构主键';
COMMENT ON COLUMN base_organize_administrator.f_organize_type IS '机构类型';
COMMENT ON COLUMN base_organize_administrator.f_this_layer_add IS '本层添加';
COMMENT ON COLUMN base_organize_administrator.f_this_layer_edit IS '本层编辑';
COMMENT ON COLUMN base_organize_administrator.f_this_layer_delete IS '本层删除';
COMMENT ON COLUMN base_organize_administrator.f_sub_layer_add IS '子层添加';
COMMENT ON COLUMN base_organize_administrator.f_sub_layer_edit IS '子层编辑';
COMMENT ON COLUMN base_organize_administrator.f_sub_layer_delete IS '子层删除';
COMMENT ON COLUMN base_organize_administrator.f_this_layer_select IS '本层查看';
COMMENT ON COLUMN base_organize_administrator.f_sub_layer_select IS '子层查看';
COMMENT ON COLUMN base_organize_administrator.f_description IS '描述或说明';
COMMENT ON COLUMN base_organize_administrator.f_enabled_mark IS '有效标志(0-禁用，1-启用)';
COMMENT ON COLUMN base_organize_administrator.f_sort_code IS '排序';
COMMENT ON COLUMN base_organize_administrator.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_organize_administrator.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_organize_administrator.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_organize_administrator.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_organize_administrator.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_organize_administrator.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_organize_administrator.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_organize_administrator.f_tenant_id IS '租户id';
COMMENT ON COLUMN base_organize_administrator.f_manager_group IS '管理组';

CREATE TABLE base_permission_group (
  f_id VARCHAR(50) NOT NULL, 
  f_full_name VARCHAR(200), 
  f_en_code VARCHAR(200), 
  f_permission_member VARCHAR(4000), 
  f_sort_code BIGINT, 
  f_description VARCHAR(500), 
  f_enabled_mark INTEGER, 
  f_creator_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_creator_user_id VARCHAR(50), 
  f_last_modify_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_last_modify_user_id VARCHAR(50), 
  f_delete_mark INTEGER, 
  f_delete_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_delete_user_id VARCHAR(50), 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_type INTEGER,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE base_permission_group IS '权限组表';
COMMENT ON COLUMN base_permission_group.f_id IS '自然主键';
COMMENT ON COLUMN base_permission_group.f_full_name IS '名称';
COMMENT ON COLUMN base_permission_group.f_en_code IS '编码';
COMMENT ON COLUMN base_permission_group.f_permission_member IS '成员';
COMMENT ON COLUMN base_permission_group.f_sort_code IS '排序';
COMMENT ON COLUMN base_permission_group.f_description IS '说明';
COMMENT ON COLUMN base_permission_group.f_enabled_mark IS '有效标志';
COMMENT ON COLUMN base_permission_group.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_permission_group.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_permission_group.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_permission_group.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_permission_group.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_permission_group.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_permission_group.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_permission_group.f_tenant_id IS '租户id';
COMMENT ON COLUMN base_permission_group.f_type IS '类型';

CREATE TABLE base_portal (
  f_id VARCHAR(50) NOT NULL, 
  f_full_name VARCHAR(200), 
  f_en_code VARCHAR(200), 
  f_category VARCHAR(50), 
  f_type INTEGER DEFAULT 0, 
  f_state INTEGER, 
  f_custom_url VARCHAR(500), 
  f_link_type INTEGER DEFAULT 0, 
  f_enabled_lock INTEGER, 
  f_platform VARCHAR(50), 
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
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_platform_release VARCHAR(100), 
  f_system_id VARCHAR(50),
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE base_portal IS '门户表';
COMMENT ON COLUMN base_portal.f_id IS '主键';
COMMENT ON COLUMN base_portal.f_full_name IS '名称';
COMMENT ON COLUMN base_portal.f_en_code IS '编码';
COMMENT ON COLUMN base_portal.f_category IS '分类（数据字典）';
COMMENT ON COLUMN base_portal.f_type IS '类型(0-页面设计,1-自定义路径)';
COMMENT ON COLUMN base_portal.f_state IS '状态';
COMMENT ON COLUMN base_portal.f_custom_url IS '静态页面路径';
COMMENT ON COLUMN base_portal.f_link_type IS '链接类型(0-页面,1-外链)';
COMMENT ON COLUMN base_portal.f_enabled_lock IS '锁定（0-锁定，1-自定义）';
COMMENT ON COLUMN base_portal.f_platform IS 'PC:网页端 APP:手机端 MOD:模板';
COMMENT ON COLUMN base_portal.f_description IS '描述或说明';
COMMENT ON COLUMN base_portal.f_enabled_mark IS '有效标志(0-禁用，1-启用)';
COMMENT ON COLUMN base_portal.f_sort_code IS '排序';
COMMENT ON COLUMN base_portal.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_portal.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_portal.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_portal.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_portal.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_portal.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_portal.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_portal.f_tenant_id IS '租户id';
COMMENT ON COLUMN base_portal.f_platform_release IS '发布选中平台';
COMMENT ON COLUMN base_portal.f_system_id IS '系统id';

CREATE TABLE base_portal_data (
  f_id VARCHAR(50) NOT NULL, 
  f_portal_id VARCHAR(50), 
  f_platform VARCHAR(50), 
  f_form_data TEXT, 
  f_system_id VARCHAR(50), 
  f_type VARCHAR(50), 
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
COMMENT ON TABLE base_portal_data IS '门户数据';
COMMENT ON COLUMN base_portal_data.f_id IS '主键id';
COMMENT ON COLUMN base_portal_data.f_portal_id IS '门户ID';
COMMENT ON COLUMN base_portal_data.f_platform IS 'PC:网页端 APP:手机端';
COMMENT ON COLUMN base_portal_data.f_form_data IS '表单配置JSON';
COMMENT ON COLUMN base_portal_data.f_system_id IS '系统ID';
COMMENT ON COLUMN base_portal_data.f_type IS '类型（mod：模型、custom：自定义）';
COMMENT ON COLUMN base_portal_data.f_sort_code IS '排序';
COMMENT ON COLUMN base_portal_data.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_portal_data.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_portal_data.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_portal_data.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_portal_data.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_portal_data.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_portal_data.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_portal_data.f_tenant_id IS '租户id';

CREATE TABLE base_portal_manage (
  f_id VARCHAR(50) NOT NULL, 
  f_portal_id VARCHAR(50) NOT NULL, 
  f_system_id VARCHAR(50) NOT NULL, 
  f_platform VARCHAR(50), 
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
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE base_portal_manage IS '门户管理';
COMMENT ON COLUMN base_portal_manage.f_id IS '主键_id';
COMMENT ON COLUMN base_portal_manage.f_portal_id IS '门户id';
COMMENT ON COLUMN base_portal_manage.f_system_id IS '系统id';
COMMENT ON COLUMN base_portal_manage.f_platform IS '平台';
COMMENT ON COLUMN base_portal_manage.f_description IS '说明';
COMMENT ON COLUMN base_portal_manage.f_enabled_mark IS '有效标志(0-禁用，1-启用)';
COMMENT ON COLUMN base_portal_manage.f_sort_code IS '排序';
COMMENT ON COLUMN base_portal_manage.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_portal_manage.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_portal_manage.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_portal_manage.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_portal_manage.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_portal_manage.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_portal_manage.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_portal_manage.f_tenant_id IS '租户id';

CREATE TABLE base_position (
  f_id VARCHAR(50) NOT NULL, 
  f_full_name VARCHAR(200), 
  f_en_code VARCHAR(200), 
  f_type VARCHAR(50), 
  f_property_json TEXT, 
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
  f_organize_id VARCHAR(50), 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_parent_id VARCHAR(50), 
  f_duty_user VARCHAR(50), 
  f_position_id_tree TEXT, 
  f_is_condition INTEGER, 
  f_condition_json TEXT, 
  f_default_mark INTEGER,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE base_position IS '岗位信息';
COMMENT ON COLUMN base_position.f_id IS '自然主键';
COMMENT ON COLUMN base_position.f_full_name IS '岗位名称';
COMMENT ON COLUMN base_position.f_en_code IS '岗位编号';
COMMENT ON COLUMN base_position.f_type IS '岗位类型';
COMMENT ON COLUMN base_position.f_property_json IS '扩展属性';
COMMENT ON COLUMN base_position.f_description IS '描述或说明';
COMMENT ON COLUMN base_position.f_enabled_mark IS '有效标志(0-禁用，1-启用)';
COMMENT ON COLUMN base_position.f_sort_code IS '排序';
COMMENT ON COLUMN base_position.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_position.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_position.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_position.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_position.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_position.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_position.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_position.f_organize_id IS '机构主键';
COMMENT ON COLUMN base_position.f_tenant_id IS '租户id';
COMMENT ON COLUMN base_position.f_parent_id IS '上级岗位';
COMMENT ON COLUMN base_position.f_duty_user IS '责任人';
COMMENT ON COLUMN base_position.f_position_id_tree IS '岗位树形';
COMMENT ON COLUMN base_position.f_is_condition IS '岗位约束(0-关闭，1启用)';
COMMENT ON COLUMN base_position.f_condition_json IS '约束内容';
COMMENT ON COLUMN base_position.f_default_mark IS '是否默认岗位（0-否1-是）';

CREATE TABLE base_print_log (
  f_id VARCHAR(50) NOT NULL, 
  f_print_num INTEGER, 
  f_print_title VARCHAR(255), 
  f_print_id VARCHAR(50), 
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
COMMENT ON TABLE base_print_log IS '打印模板日志';
COMMENT ON COLUMN base_print_log.f_id IS '主键';
COMMENT ON COLUMN base_print_log.f_print_num IS '打印条数';
COMMENT ON COLUMN base_print_log.f_print_title IS '打印功能名称';
COMMENT ON COLUMN base_print_log.f_print_id IS '模板id';
COMMENT ON COLUMN base_print_log.f_sort_code IS '排序';
COMMENT ON COLUMN base_print_log.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_print_log.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_print_log.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_print_log.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_print_log.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_print_log.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_print_log.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_print_log.f_tenant_id IS '租户id';

CREATE TABLE base_print_template (
  f_id VARCHAR(50) NOT NULL, 
  f_full_name VARCHAR(200) NOT NULL, 
  f_en_code VARCHAR(50) NOT NULL, 
  f_category VARCHAR(50) NOT NULL, 
  f_description VARCHAR(500), 
  f_sort_code BIGINT, 
  f_creator_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_creator_user_id VARCHAR(50), 
  f_last_modify_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_last_modify_user_id VARCHAR(50), 
  f_delete_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_delete_user_id VARCHAR(50), 
  f_delete_mark INTEGER, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_state INTEGER, 
  f_common_use INTEGER DEFAULT 0, 
  f_visible_type INTEGER, 
  f_icon VARCHAR(255), 
  f_icon_background VARCHAR(255), 
  f_system_id VARCHAR(50),
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE base_print_template IS '打印模板';
COMMENT ON COLUMN base_print_template.f_id IS '主键_id';
COMMENT ON COLUMN base_print_template.f_full_name IS '名称';
COMMENT ON COLUMN base_print_template.f_en_code IS '编码';
COMMENT ON COLUMN base_print_template.f_category IS '分类';
COMMENT ON COLUMN base_print_template.f_description IS '描述或说明';
COMMENT ON COLUMN base_print_template.f_sort_code IS '排序';
COMMENT ON COLUMN base_print_template.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_print_template.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_print_template.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_print_template.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_print_template.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_print_template.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_print_template.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_print_template.f_tenant_id IS '租户id';
COMMENT ON COLUMN base_print_template.f_state IS '状态：0-未发布，1-已发布，2-已修改';
COMMENT ON COLUMN base_print_template.f_common_use IS '通用-将该模板设为通用(0-表单用，1-业务打印模板用)';
COMMENT ON COLUMN base_print_template.f_visible_type IS '发布范围：1-公开，2-权限设置';
COMMENT ON COLUMN base_print_template.f_icon IS '图标';
COMMENT ON COLUMN base_print_template.f_icon_background IS '图标颜色';
COMMENT ON COLUMN base_print_template.f_system_id IS '系统id';

CREATE TABLE base_print_version (
  f_id VARCHAR(50) NOT NULL, 
  f_template_id VARCHAR(50) NOT NULL, 
  f_state INTEGER, 
  f_version INTEGER, 
  f_print_template TEXT, 
  f_sort_code BIGINT, 
  f_description VARCHAR(500), 
  f_creator_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_creator_user_id VARCHAR(50), 
  f_last_modify_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_last_modify_user_id VARCHAR(50), 
  f_delete_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_delete_user_id VARCHAR(50), 
  f_delete_mark INTEGER, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_convert_config TEXT, 
  f_global_config TEXT, 
  f_query_list TEXT,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE base_print_version IS '打印模板版本';
COMMENT ON COLUMN base_print_version.f_id IS '主键_id';
COMMENT ON COLUMN base_print_version.f_template_id IS '打印模板id';
COMMENT ON COLUMN base_print_version.f_state IS '状态：0-设计中，1-启用中，2-已归档';
COMMENT ON COLUMN base_print_version.f_version IS '版本';
COMMENT ON COLUMN base_print_version.f_print_template IS '打印模板json';
COMMENT ON COLUMN base_print_version.f_sort_code IS '排序';
COMMENT ON COLUMN base_print_version.f_description IS '描述或说明';
COMMENT ON COLUMN base_print_version.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_print_version.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_print_version.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_print_version.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_print_version.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_print_version.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_print_version.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_print_version.f_tenant_id IS '租户id';
COMMENT ON COLUMN base_print_version.f_convert_config IS '打印模板json';
COMMENT ON COLUMN base_print_version.f_global_config IS '全局配置';
COMMENT ON COLUMN base_print_version.f_query_list IS '模板查询json';

CREATE TABLE base_province (
  f_id VARCHAR(50) NOT NULL, 
  f_parent_id VARCHAR(50), 
  f_en_code VARCHAR(200), 
  f_full_name VARCHAR(200), 
  f_quick_query VARCHAR(100), 
  f_type VARCHAR(50), 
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
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE base_province IS '行政区划';
COMMENT ON COLUMN base_province.f_id IS '自然主键';
COMMENT ON COLUMN base_province.f_parent_id IS '区域上级';
COMMENT ON COLUMN base_province.f_en_code IS '区域编号';
COMMENT ON COLUMN base_province.f_full_name IS '区域名称';
COMMENT ON COLUMN base_province.f_quick_query IS '快速查询';
COMMENT ON COLUMN base_province.f_type IS '区域类型';
COMMENT ON COLUMN base_province.f_description IS '描述或说明';
COMMENT ON COLUMN base_province.f_enabled_mark IS '有效标志(0-禁用，1-启用)';
COMMENT ON COLUMN base_province.f_sort_code IS '排序';
COMMENT ON COLUMN base_province.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_province.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_province.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_province.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_province.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_province.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_province.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_province.f_tenant_id IS '租户id';

CREATE TABLE base_province_atlas (
  f_id VARCHAR(50) NOT NULL, 
  f_parent_id VARCHAR(50), 
  f_en_code VARCHAR(200), 
  f_full_name VARCHAR(200), 
  f_quick_query VARCHAR(50), 
  f_type VARCHAR(50), 
  f_division_code VARCHAR(50), 
  f_atlas_center VARCHAR(128), 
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
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE base_province_atlas IS '行政区划_门户地图';
COMMENT ON COLUMN base_province_atlas.f_id IS '自然主键';
COMMENT ON COLUMN base_province_atlas.f_parent_id IS '区域上级';
COMMENT ON COLUMN base_province_atlas.f_en_code IS '区域编号';
COMMENT ON COLUMN base_province_atlas.f_full_name IS '区域名称';
COMMENT ON COLUMN base_province_atlas.f_quick_query IS '快速查询';
COMMENT ON COLUMN base_province_atlas.f_type IS '区域类型';
COMMENT ON COLUMN base_province_atlas.f_division_code IS '行政区划编码';
COMMENT ON COLUMN base_province_atlas.f_atlas_center IS '中心经纬度';
COMMENT ON COLUMN base_province_atlas.f_description IS '描述或说明';
COMMENT ON COLUMN base_province_atlas.f_enabled_mark IS '有效标志(0-禁用，1-启用)';
COMMENT ON COLUMN base_province_atlas.f_sort_code IS '排序';
COMMENT ON COLUMN base_province_atlas.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_province_atlas.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_province_atlas.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_province_atlas.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_province_atlas.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_province_atlas.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_province_atlas.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_province_atlas.f_tenant_id IS '租户id';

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
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_is_condition INTEGER, 
  f_condition_json TEXT,
   PRIMARY KEY (f_id, f_tenant_id)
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
COMMENT ON COLUMN base_role.f_tenant_id IS '租户id';
COMMENT ON COLUMN base_role.f_is_condition IS '角色约束(0-关闭，1启用)';
COMMENT ON COLUMN base_role.f_condition_json IS '约束内容';

CREATE TABLE base_role_relation (
  f_id VARCHAR(50) NOT NULL, 
  f_role_id VARCHAR(50), 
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
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE base_role_relation IS '角色关系';
COMMENT ON COLUMN base_role_relation.f_id IS '自然主键';
COMMENT ON COLUMN base_role_relation.f_role_id IS '角色主键';
COMMENT ON COLUMN base_role_relation.f_object_type IS '对象类型';
COMMENT ON COLUMN base_role_relation.f_object_id IS '对象主键';
COMMENT ON COLUMN base_role_relation.f_sort_code IS '排序';
COMMENT ON COLUMN base_role_relation.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_role_relation.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_role_relation.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_role_relation.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_role_relation.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_role_relation.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_role_relation.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_role_relation.f_tenant_id IS '租户id';

CREATE TABLE base_schedule (
  f_id VARCHAR(50) NOT NULL, 
  f_category VARCHAR(50), 
  f_urgent INTEGER, 
  f_title VARCHAR(500), 
  f_content TEXT, 
  f_all_day INTEGER, 
  f_start_day TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_start_time VARCHAR(50), 
  f_end_day TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_end_time VARCHAR(50), 
  f_duration INTEGER, 
  f_color VARCHAR(50), 
  f_reminder_time INTEGER, 
  f_reminder_type INTEGER, 
  f_send_config_id VARCHAR(50), 
  f_send_config_name VARCHAR(200), 
  f_repetition INTEGER, 
  f_repeat_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_push_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_group_id VARCHAR(50), 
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
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_files TEXT,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE base_schedule IS '日程';
COMMENT ON COLUMN base_schedule.f_id IS '主键';
COMMENT ON COLUMN base_schedule.f_category IS '分类';
COMMENT ON COLUMN base_schedule.f_urgent IS '紧急程度';
COMMENT ON COLUMN base_schedule.f_title IS '标题';
COMMENT ON COLUMN base_schedule.f_content IS '内容';
COMMENT ON COLUMN base_schedule.f_all_day IS '全天';
COMMENT ON COLUMN base_schedule.f_start_day IS '开始时间';
COMMENT ON COLUMN base_schedule.f_start_time IS '开始日期';
COMMENT ON COLUMN base_schedule.f_end_day IS '结束时间';
COMMENT ON COLUMN base_schedule.f_end_time IS '结束日期';
COMMENT ON COLUMN base_schedule.f_duration IS '时长';
COMMENT ON COLUMN base_schedule.f_color IS '颜色';
COMMENT ON COLUMN base_schedule.f_reminder_time IS '提醒时长';
COMMENT ON COLUMN base_schedule.f_reminder_type IS '提醒方式(1-默认 2-自定义)';
COMMENT ON COLUMN base_schedule.f_send_config_id IS '发送配置id';
COMMENT ON COLUMN base_schedule.f_send_config_name IS '发送配置名称';
COMMENT ON COLUMN base_schedule.f_repetition IS '重复提醒';
COMMENT ON COLUMN base_schedule.f_repeat_time IS '结束重复';
COMMENT ON COLUMN base_schedule.f_push_time IS '推送时间';
COMMENT ON COLUMN base_schedule.f_group_id IS '分组id';
COMMENT ON COLUMN base_schedule.f_description IS '描述或说明';
COMMENT ON COLUMN base_schedule.f_enabled_mark IS '有效标志(0-禁用，1-启用)';
COMMENT ON COLUMN base_schedule.f_sort_code IS '排序';
COMMENT ON COLUMN base_schedule.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_schedule.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_schedule.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_schedule.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_schedule.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_schedule.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_schedule.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_schedule.f_tenant_id IS '租户id';
COMMENT ON COLUMN base_schedule.f_files IS '附件';

CREATE TABLE base_schedule_log (
  f_id VARCHAR(50) NOT NULL, 
  f_category VARCHAR(50), 
  f_urgent INTEGER, 
  f_title VARCHAR(500), 
  f_content TEXT, 
  f_all_day INTEGER, 
  f_start_day TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_start_time VARCHAR(50), 
  f_end_day TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_end_time VARCHAR(50), 
  f_duration INTEGER, 
  f_color VARCHAR(50), 
  f_reminder_time INTEGER, 
  f_reminder_type INTEGER, 
  f_send_config_id VARCHAR(50), 
  f_send_config_name VARCHAR(200), 
  f_repetition INTEGER, 
  f_repeat_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_push_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_group_id VARCHAR(50), 
  f_user_id TEXT, 
  f_schedule_id VARCHAR(50), 
  f_operation_type VARCHAR(1), 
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
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE base_schedule_log IS '日程日志';
COMMENT ON COLUMN base_schedule_log.f_id IS '主键';
COMMENT ON COLUMN base_schedule_log.f_category IS '分类';
COMMENT ON COLUMN base_schedule_log.f_urgent IS '紧急程度';
COMMENT ON COLUMN base_schedule_log.f_title IS '标题';
COMMENT ON COLUMN base_schedule_log.f_content IS '内容';
COMMENT ON COLUMN base_schedule_log.f_all_day IS '全天';
COMMENT ON COLUMN base_schedule_log.f_start_day IS '开始时间';
COMMENT ON COLUMN base_schedule_log.f_start_time IS '开始日期';
COMMENT ON COLUMN base_schedule_log.f_end_day IS '结束时间';
COMMENT ON COLUMN base_schedule_log.f_end_time IS '结束日期';
COMMENT ON COLUMN base_schedule_log.f_duration IS '时长';
COMMENT ON COLUMN base_schedule_log.f_color IS '颜色';
COMMENT ON COLUMN base_schedule_log.f_reminder_time IS '提醒时长';
COMMENT ON COLUMN base_schedule_log.f_reminder_type IS '提醒方式(1-默认 2-自定义)';
COMMENT ON COLUMN base_schedule_log.f_send_config_id IS '发送配置id';
COMMENT ON COLUMN base_schedule_log.f_send_config_name IS '发送配置名称';
COMMENT ON COLUMN base_schedule_log.f_repetition IS '重复提醒';
COMMENT ON COLUMN base_schedule_log.f_repeat_time IS '结束重复';
COMMENT ON COLUMN base_schedule_log.f_push_time IS '推送时间';
COMMENT ON COLUMN base_schedule_log.f_group_id IS '分组id';
COMMENT ON COLUMN base_schedule_log.f_user_id IS '参与用户';
COMMENT ON COLUMN base_schedule_log.f_schedule_id IS '日程id';
COMMENT ON COLUMN base_schedule_log.f_operation_type IS '操作类型';
COMMENT ON COLUMN base_schedule_log.f_description IS '描述或说明';
COMMENT ON COLUMN base_schedule_log.f_enabled_mark IS '有效标志(0-禁用，1-启用)';
COMMENT ON COLUMN base_schedule_log.f_sort_code IS '排序';
COMMENT ON COLUMN base_schedule_log.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_schedule_log.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_schedule_log.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_schedule_log.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_schedule_log.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_schedule_log.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_schedule_log.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_schedule_log.f_tenant_id IS '租户id';

CREATE TABLE base_schedule_user (
  f_id VARCHAR(50) NOT NULL, 
  f_schedule_id VARCHAR(50), 
  f_to_user_id VARCHAR(50), 
  f_type INTEGER, 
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
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE base_schedule_user IS '日程用户';
COMMENT ON COLUMN base_schedule_user.f_id IS '主键';
COMMENT ON COLUMN base_schedule_user.f_schedule_id IS '日程id';
COMMENT ON COLUMN base_schedule_user.f_to_user_id IS '用户id';
COMMENT ON COLUMN base_schedule_user.f_type IS '类型(1-系统添加 2-用户添加)';
COMMENT ON COLUMN base_schedule_user.f_description IS '描述或说明';
COMMENT ON COLUMN base_schedule_user.f_enabled_mark IS '有效标志(0-禁用，1-启用)';
COMMENT ON COLUMN base_schedule_user.f_sort_code IS '排序';
COMMENT ON COLUMN base_schedule_user.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_schedule_user.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_schedule_user.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_schedule_user.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_schedule_user.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_schedule_user.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_schedule_user.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_schedule_user.f_tenant_id IS '租户id';

CREATE TABLE base_sign_img (
  f_id VARCHAR(50) NOT NULL, 
  f_sign_img TEXT, 
  f_is_default INTEGER, 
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
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE base_sign_img IS '个性签名';
COMMENT ON COLUMN base_sign_img.f_id IS '自然主键';
COMMENT ON COLUMN base_sign_img.f_sign_img IS '签名图片';
COMMENT ON COLUMN base_sign_img.f_is_default IS '是否默认';
COMMENT ON COLUMN base_sign_img.f_description IS '描述或说明';
COMMENT ON COLUMN base_sign_img.f_enabled_mark IS '有效标志(0-禁用，1-启用)';
COMMENT ON COLUMN base_sign_img.f_sort_code IS '排序';
COMMENT ON COLUMN base_sign_img.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_sign_img.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_sign_img.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_sign_img.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_sign_img.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_sign_img.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_sign_img.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_sign_img.f_tenant_id IS '租户id';

CREATE TABLE base_signature (
  f_id VARCHAR(50) NOT NULL, 
  f_full_name VARCHAR(200), 
  f_en_code VARCHAR(200), 
  f_icon TEXT, 
  f_enabled_mark INTEGER, 
  f_sort_code BIGINT, 
  f_description VARCHAR(500), 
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
COMMENT ON TABLE base_signature IS '电子签章';
COMMENT ON COLUMN base_signature.f_id IS '自然主键';
COMMENT ON COLUMN base_signature.f_full_name IS '名称';
COMMENT ON COLUMN base_signature.f_en_code IS '编号';
COMMENT ON COLUMN base_signature.f_icon IS '签章';
COMMENT ON COLUMN base_signature.f_enabled_mark IS '有效标志';
COMMENT ON COLUMN base_signature.f_sort_code IS '排序';
COMMENT ON COLUMN base_signature.f_description IS '描述或说明';
COMMENT ON COLUMN base_signature.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_signature.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_signature.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_signature.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_signature.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_signature.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_signature.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_signature.f_tenant_id IS '租户id';

CREATE TABLE base_signature_user (
  f_id VARCHAR(50) NOT NULL, 
  f_signature_id VARCHAR(50), 
  f_user_id VARCHAR(50), 
  f_enabled_mark INTEGER, 
  f_sort_code BIGINT, 
  f_description VARCHAR(500), 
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
COMMENT ON TABLE base_signature_user IS '电子签章授权人';
COMMENT ON COLUMN base_signature_user.f_id IS '自然主键';
COMMENT ON COLUMN base_signature_user.f_signature_id IS '签章主键';
COMMENT ON COLUMN base_signature_user.f_user_id IS '用户主键';
COMMENT ON COLUMN base_signature_user.f_enabled_mark IS '有效标志';
COMMENT ON COLUMN base_signature_user.f_sort_code IS '排序';
COMMENT ON COLUMN base_signature_user.f_description IS '描述或说明';
COMMENT ON COLUMN base_signature_user.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_signature_user.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_signature_user.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_signature_user.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_signature_user.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_signature_user.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_signature_user.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_signature_user.f_tenant_id IS '租户id';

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

CREATE TABLE base_standing (
  f_id VARCHAR(50) NOT NULL, 
  f_full_name VARCHAR(200), 
  f_en_code VARCHAR(200), 
  f_is_system INTEGER, 
  f_sort_code BIGINT, 
  f_description VARCHAR(500), 
  f_enabled_mark INTEGER, 
  f_creator_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_creator_user_id VARCHAR(50), 
  f_last_modify_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_last_modify_user_id VARCHAR(50), 
  f_delete_mark INTEGER, 
  f_delete_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_delete_user_id VARCHAR(50), 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE base_standing IS '身份管理表';
COMMENT ON COLUMN base_standing.f_id IS '自然主键';
COMMENT ON COLUMN base_standing.f_full_name IS '名称';
COMMENT ON COLUMN base_standing.f_en_code IS '编码';
COMMENT ON COLUMN base_standing.f_is_system IS '是否系统（1-系统，2-自定义）';
COMMENT ON COLUMN base_standing.f_sort_code IS '排序';
COMMENT ON COLUMN base_standing.f_description IS '说明';
COMMENT ON COLUMN base_standing.f_enabled_mark IS '有效标志';
COMMENT ON COLUMN base_standing.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_standing.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_standing.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_standing.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_standing.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_standing.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_standing.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_standing.f_tenant_id IS '租户id';

CREATE TABLE base_syn_third_info (
  f_id VARCHAR(50) NOT NULL, 
  f_third_type INTEGER, 
  f_data_type INTEGER, 
  f_sys_obj_id VARCHAR(50), 
  f_third_obj_id VARCHAR(50), 
  f_third_name VARCHAR(255), 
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
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE base_syn_third_info IS '第三方同步信息';
COMMENT ON COLUMN base_syn_third_info.f_id IS '自然主键';
COMMENT ON COLUMN base_syn_third_info.f_third_type IS '第三方类型(1:企业微信，2:钉钉)';
COMMENT ON COLUMN base_syn_third_info.f_data_type IS '数据类型(1:组织(公司与部门)，2:用户)';
COMMENT ON COLUMN base_syn_third_info.f_sys_obj_id IS '系统对象ID';
COMMENT ON COLUMN base_syn_third_info.f_third_obj_id IS '第三对象ID';
COMMENT ON COLUMN base_syn_third_info.f_third_name IS '第三对象名称';
COMMENT ON COLUMN base_syn_third_info.f_description IS '描述或说明';
COMMENT ON COLUMN base_syn_third_info.f_enabled_mark IS '有效标志(0:未同步，1:同步成功，2:同步失败)';
COMMENT ON COLUMN base_syn_third_info.f_sort_code IS '排序';
COMMENT ON COLUMN base_syn_third_info.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_syn_third_info.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_syn_third_info.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_syn_third_info.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_syn_third_info.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_syn_third_info.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_syn_third_info.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_syn_third_info.f_tenant_id IS '租户id';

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
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL,
   PRIMARY KEY (f_id, f_tenant_id)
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
COMMENT ON COLUMN base_sys_config.f_tenant_id IS '租户id';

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
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_browser VARCHAR(50), 
  f_request_param TEXT, 
  f_request_target TEXT, 
  f_login_mark INTEGER, 
  f_login_type INTEGER,
   PRIMARY KEY (f_id, f_tenant_id)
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
COMMENT ON COLUMN base_sys_log.f_tenant_id IS '租户id';
COMMENT ON COLUMN base_sys_log.f_browser IS '浏览器';
COMMENT ON COLUMN base_sys_log.f_request_param IS '请求参数';
COMMENT ON COLUMN base_sys_log.f_request_target IS '请求方法';
COMMENT ON COLUMN base_sys_log.f_login_mark IS '是否登录成功标志';
COMMENT ON COLUMN base_sys_log.f_login_type IS '登录类型';

CREATE TABLE base_system (
  f_id VARCHAR(50) NOT NULL, 
  f_full_name VARCHAR(200), 
  f_en_code VARCHAR(200), 
  f_icon VARCHAR(200), 
  f_is_main INTEGER, 
  f_property_json TEXT, 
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
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_portal_id VARCHAR(200), 
  f_app_portal_id VARCHAR(200), 
  f_preference_json TEXT, 
  f_background_color VARCHAR(200), 
  f_user_id VARCHAR(50), 
  f_authorize_id VARCHAR(4000), 
  f_tag_id VARCHAR(255),
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE base_system IS '系统应用';
COMMENT ON COLUMN base_system.f_id IS '自然主键';
COMMENT ON COLUMN base_system.f_full_name IS '应用名称';
COMMENT ON COLUMN base_system.f_en_code IS '应用编号';
COMMENT ON COLUMN base_system.f_icon IS '系统图标';
COMMENT ON COLUMN base_system.f_is_main IS '是否是主系统（0-不是，1-是）';
COMMENT ON COLUMN base_system.f_property_json IS '扩展属性';
COMMENT ON COLUMN base_system.f_description IS '描述或说明';
COMMENT ON COLUMN base_system.f_enabled_mark IS '有效标志(0-禁用，1-启用)';
COMMENT ON COLUMN base_system.f_sort_code IS '排序';
COMMENT ON COLUMN base_system.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_system.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_system.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_system.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_system.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_system.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_system.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_system.f_tenant_id IS '租户id';
COMMENT ON COLUMN base_system.f_portal_id IS '门户数组';
COMMENT ON COLUMN base_system.f_app_portal_id IS 'app门户数组';
COMMENT ON COLUMN base_system.f_preference_json IS '偏好配置';
COMMENT ON COLUMN base_system.f_background_color IS '图标背景色';
COMMENT ON COLUMN base_system.f_user_id IS '所属用户';
COMMENT ON COLUMN base_system.f_authorize_id IS '授权id列表（用户id和角色id）';
COMMENT ON COLUMN base_system.f_tag_id IS '标签id';

CREATE TABLE base_system_share (
  f_id VARCHAR(50) NOT NULL, 
  f_system_id VARCHAR(50), 
  f_source_id VARCHAR(50), 
  f_object_id VARCHAR(50), 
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
COMMENT ON TABLE base_system_share IS '跨应用表单';
COMMENT ON COLUMN base_system_share.f_id IS '自然主键';
COMMENT ON COLUMN base_system_share.f_system_id IS '当前系统id';
COMMENT ON COLUMN base_system_share.f_source_id IS '来源系统id';
COMMENT ON COLUMN base_system_share.f_object_id IS '对象主键';
COMMENT ON COLUMN base_system_share.f_sort_code IS '排序';
COMMENT ON COLUMN base_system_share.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_system_share.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_system_share.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_system_share.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_system_share.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_system_share.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_system_share.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_system_share.f_tenant_id IS '租户id';

CREATE TABLE base_system_top (
  f_id VARCHAR(50) NOT NULL, 
  f_user_id VARCHAR(50), 
  f_stand_id VARCHAR(50), 
  f_object_id VARCHAR(50), 
  f_type VARCHAR(50), 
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
COMMENT ON TABLE base_system_top IS '应用置顶';
COMMENT ON COLUMN base_system_top.f_id IS '自然主键';
COMMENT ON COLUMN base_system_top.f_user_id IS '用户id';
COMMENT ON COLUMN base_system_top.f_stand_id IS '用户身份id';
COMMENT ON COLUMN base_system_top.f_object_id IS '对象主键';
COMMENT ON COLUMN base_system_top.f_type IS '置顶类型（home-首页，appCenter-应用中心）';
COMMENT ON COLUMN base_system_top.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_system_top.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_system_top.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_system_top.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_system_top.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_system_top.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_system_top.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_system_top.f_tenant_id IS '租户id';

CREATE TABLE base_tag (
  f_id VARCHAR(50) NOT NULL, 
  f_full_name VARCHAR(200), 
  f_type INTEGER, 
  f_parent_id VARCHAR(255), 
  f_icon VARCHAR(255), 
  f_enabled_mark INTEGER, 
  f_sort_code BIGINT, 
  f_description VARCHAR(500), 
  f_creator_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_creator_user_id VARCHAR(50), 
  f_last_modify_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_last_modify_user_id VARCHAR(50), 
  f_delete_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_delete_user_id VARCHAR(50), 
  f_delete_mark INTEGER, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_en_code VARCHAR(255), 
  f_background_color VARCHAR(255),
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE base_tag IS '标签管理';
COMMENT ON COLUMN base_tag.f_id IS '自然主键';
COMMENT ON COLUMN base_tag.f_full_name IS '名称';
COMMENT ON COLUMN base_tag.f_type IS '类型(0-系统，1-自建)';
COMMENT ON COLUMN base_tag.f_parent_id IS '上级id';
COMMENT ON COLUMN base_tag.f_icon IS '图标';
COMMENT ON COLUMN base_tag.f_enabled_mark IS '有效标志(0-禁用，1-启用)';
COMMENT ON COLUMN base_tag.f_sort_code IS '排序';
COMMENT ON COLUMN base_tag.f_description IS '描述或说明';
COMMENT ON COLUMN base_tag.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_tag.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_tag.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_tag.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_tag.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_tag.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_tag.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_tag.f_tenant_id IS '租户id';
COMMENT ON COLUMN base_tag.f_en_code IS '编码';
COMMENT ON COLUMN base_tag.f_background_color IS '颜色';

CREATE TABLE base_time_task (
  f_id VARCHAR(50) NOT NULL, 
  f_en_code VARCHAR(200), 
  f_full_name VARCHAR(200), 
  f_execute_type INTEGER, 
  f_execute_content TEXT, 
  f_execute_cycle_json TEXT, 
  f_last_run_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_next_run_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_run_count INTEGER, 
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
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE base_time_task IS '定时任务';
COMMENT ON COLUMN base_time_task.f_id IS '自然主键';
COMMENT ON COLUMN base_time_task.f_en_code IS '任务编码';
COMMENT ON COLUMN base_time_task.f_full_name IS '任务名称';
COMMENT ON COLUMN base_time_task.f_execute_type IS '执行类型';
COMMENT ON COLUMN base_time_task.f_execute_content IS '执行内容';
COMMENT ON COLUMN base_time_task.f_execute_cycle_json IS '执行周期';
COMMENT ON COLUMN base_time_task.f_last_run_time IS '最后运行时间';
COMMENT ON COLUMN base_time_task.f_next_run_time IS '下次运行时间';
COMMENT ON COLUMN base_time_task.f_run_count IS '运行次数';
COMMENT ON COLUMN base_time_task.f_description IS '描述或说明';
COMMENT ON COLUMN base_time_task.f_enabled_mark IS '有效标志(0-禁用，1-启用)';
COMMENT ON COLUMN base_time_task.f_sort_code IS '排序';
COMMENT ON COLUMN base_time_task.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_time_task.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_time_task.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_time_task.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_time_task.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_time_task.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_time_task.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_time_task.f_tenant_id IS '租户id';

CREATE TABLE base_time_task_log (
  f_id VARCHAR(50) NOT NULL, 
  f_task_id VARCHAR(50), 
  f_run_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_run_result INTEGER, 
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
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE base_time_task_log IS '定时任务记录';
COMMENT ON COLUMN base_time_task_log.f_id IS '自然主键';
COMMENT ON COLUMN base_time_task_log.f_task_id IS '定时任务主键';
COMMENT ON COLUMN base_time_task_log.f_run_time IS '执行时间';
COMMENT ON COLUMN base_time_task_log.f_run_result IS '执行结果(0-成功，1-失败)';
COMMENT ON COLUMN base_time_task_log.f_description IS '描述或说明';
COMMENT ON COLUMN base_time_task_log.f_enabled_mark IS '有效标志(0-禁用，1-启用)';
COMMENT ON COLUMN base_time_task_log.f_sort_code IS '排序';
COMMENT ON COLUMN base_time_task_log.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_time_task_log.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_time_task_log.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_time_task_log.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_time_task_log.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_time_task_log.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_time_task_log.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_time_task_log.f_tenant_id IS '租户id';

CREATE TABLE base_user (
  f_id VARCHAR(50) NOT NULL, 
  f_account VARCHAR(50), 
  f_real_name VARCHAR(50), 
  f_quick_query VARCHAR(100), 
  f_nick_name VARCHAR(50), 
  f_head_icon TEXT, 
  f_gender VARCHAR(50), 
  f_birthday TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_mobile_phone VARCHAR(20), 
  f_tele_phone VARCHAR(20), 
  f_landline VARCHAR(50), 
  f_email VARCHAR(50), 
  f_nation VARCHAR(50), 
  f_native_place VARCHAR(50), 
  f_entry_date TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_certificates_type VARCHAR(50), 
  f_certificates_number VARCHAR(50), 
  f_education VARCHAR(50), 
  f_urgent_contacts VARCHAR(50), 
  f_urgent_tele_phone VARCHAR(50), 
  f_postal_address VARCHAR(500), 
  f_signature VARCHAR(500), 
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
  f_language VARCHAR(50), 
  f_theme VARCHAR(50), 
  f_is_administrator INTEGER, 
  f_manager_id VARCHAR(50), 
  f_organize_id VARCHAR(50), 
  f_position_id VARCHAR(50), 
  f_role_id TEXT, 
  f_portal_id TEXT, 
  f_lock_mark INTEGER, 
  f_unlock_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_group_id VARCHAR(50), 
  f_handover_mark INTEGER, 
  f_app_system_id VARCHAR(50), 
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
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_handover_userid VARCHAR(100), 
  f_rank VARCHAR(50), 
  f_standing VARCHAR(50), 
  f_app_standing VARCHAR(50),
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE base_user IS '用户信息';
COMMENT ON COLUMN base_user.f_id IS '自然主键';
COMMENT ON COLUMN base_user.f_account IS '账户';
COMMENT ON COLUMN base_user.f_real_name IS '姓名';
COMMENT ON COLUMN base_user.f_quick_query IS '快速查询';
COMMENT ON COLUMN base_user.f_nick_name IS '呢称';
COMMENT ON COLUMN base_user.f_head_icon IS '头像';
COMMENT ON COLUMN base_user.f_gender IS '性别';
COMMENT ON COLUMN base_user.f_birthday IS '生日';
COMMENT ON COLUMN base_user.f_mobile_phone IS '手机';
COMMENT ON COLUMN base_user.f_tele_phone IS '电话';
COMMENT ON COLUMN base_user.f_landline IS 'F_Landline';
COMMENT ON COLUMN base_user.f_email IS '邮箱';
COMMENT ON COLUMN base_user.f_nation IS '民族';
COMMENT ON COLUMN base_user.f_native_place IS '籍贯';
COMMENT ON COLUMN base_user.f_entry_date IS '入职日期';
COMMENT ON COLUMN base_user.f_certificates_type IS '证件类型';
COMMENT ON COLUMN base_user.f_certificates_number IS '证件号码';
COMMENT ON COLUMN base_user.f_education IS '文化程度';
COMMENT ON COLUMN base_user.f_urgent_contacts IS 'F_UrgentContacts';
COMMENT ON COLUMN base_user.f_urgent_tele_phone IS '紧急电话';
COMMENT ON COLUMN base_user.f_postal_address IS '通讯地址';
COMMENT ON COLUMN base_user.f_signature IS '自我介绍';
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
COMMENT ON COLUMN base_user.f_language IS '系统语言';
COMMENT ON COLUMN base_user.f_theme IS '系统样式';
COMMENT ON COLUMN base_user.f_is_administrator IS '是否管理员';
COMMENT ON COLUMN base_user.f_manager_id IS '主管主键';
COMMENT ON COLUMN base_user.f_organize_id IS '组织主键';
COMMENT ON COLUMN base_user.f_position_id IS '岗位主键';
COMMENT ON COLUMN base_user.f_role_id IS '角色主键';
COMMENT ON COLUMN base_user.f_portal_id IS '门户主键';
COMMENT ON COLUMN base_user.f_lock_mark IS '是否锁定';
COMMENT ON COLUMN base_user.f_unlock_time IS '解锁时间';
COMMENT ON COLUMN base_user.f_group_id IS '分组id';
COMMENT ON COLUMN base_user.f_handover_mark IS '交接状态';
COMMENT ON COLUMN base_user.f_app_system_id IS 'App系统id';
COMMENT ON COLUMN base_user.f_description IS '描述或说明';
COMMENT ON COLUMN base_user.f_enabled_mark IS '有效标志(0-禁用，1-启用)';
COMMENT ON COLUMN base_user.f_sort_code IS '排序';
COMMENT ON COLUMN base_user.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_user.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_user.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_user.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_user.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_user.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_user.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_user.f_tenant_id IS '租户id';
COMMENT ON COLUMN base_user.f_handover_userid IS '离职工作被交接的UserId';
COMMENT ON COLUMN base_user.f_rank IS '职级';
COMMENT ON COLUMN base_user.f_standing IS 'pc身份';
COMMENT ON COLUMN base_user.f_app_standing IS 'app身份';

CREATE TABLE base_user_device (
  f_id VARCHAR(50) NOT NULL, 
  f_client_id VARCHAR(50), 
  f_user_id VARCHAR(50), 
  f_enabled_mark INTEGER, 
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
COMMENT ON TABLE base_user_device IS '用户登录设备id表';
COMMENT ON COLUMN base_user_device.f_id IS '主键id';
COMMENT ON COLUMN base_user_device.f_client_id IS '设备id';
COMMENT ON COLUMN base_user_device.f_user_id IS '用户id';
COMMENT ON COLUMN base_user_device.f_enabled_mark IS '有效标志(0-禁用，1-启用)';
COMMENT ON COLUMN base_user_device.f_sort_code IS '排序';
COMMENT ON COLUMN base_user_device.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_user_device.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_user_device.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_user_device.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_user_device.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_user_device.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_user_device.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_user_device.f_tenant_id IS '租户id';

CREATE TABLE base_user_extra (
  f_property_json TEXT, 
  f_common_menu TEXT, 
  f_preference_json TEXT, 
  f_id VARCHAR(50) NOT NULL, 
  f_user_id VARCHAR(50), 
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
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE base_user_extra IS '用户额外信息';
COMMENT ON COLUMN base_user_extra.f_property_json IS '扩展属性';
COMMENT ON COLUMN base_user_extra.f_common_menu IS '常用菜单';
COMMENT ON COLUMN base_user_extra.f_preference_json IS '主题外观';
COMMENT ON COLUMN base_user_extra.f_id IS '自然主键';
COMMENT ON COLUMN base_user_extra.f_user_id IS '用户主键';
COMMENT ON COLUMN base_user_extra.f_description IS '描述或说明';
COMMENT ON COLUMN base_user_extra.f_enabled_mark IS '有效标志(0-禁用，1-启用)';
COMMENT ON COLUMN base_user_extra.f_sort_code IS '排序';
COMMENT ON COLUMN base_user_extra.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_user_extra.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_user_extra.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_user_extra.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_user_extra.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_user_extra.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_user_extra.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_user_extra.f_tenant_id IS '租户id';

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
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL,
   PRIMARY KEY (f_id, f_tenant_id)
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
COMMENT ON COLUMN base_user_old_password.f_tenant_id IS '租户id';

CREATE TABLE base_user_relation (
  f_id VARCHAR(50) NOT NULL, 
  f_user_id VARCHAR(50), 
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
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE base_user_relation IS '用户关系';
COMMENT ON COLUMN base_user_relation.f_id IS '自然主键';
COMMENT ON COLUMN base_user_relation.f_user_id IS '用户主键';
COMMENT ON COLUMN base_user_relation.f_object_type IS '对象类型';
COMMENT ON COLUMN base_user_relation.f_object_id IS '对象主键';
COMMENT ON COLUMN base_user_relation.f_sort_code IS '排序';
COMMENT ON COLUMN base_user_relation.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_user_relation.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_user_relation.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_user_relation.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_user_relation.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_user_relation.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_user_relation.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_user_relation.f_tenant_id IS '租户id';

CREATE TABLE base_visual_alias (
  f_id VARCHAR(50) NOT NULL, 
  f_visual_id VARCHAR(50), 
  f_alias_name VARCHAR(255), 
  f_table_name VARCHAR(255), 
  f_field_name VARCHAR(255), 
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
COMMENT ON TABLE base_visual_alias IS '代码生成命名规范';
COMMENT ON COLUMN base_visual_alias.f_id IS '自然主键';
COMMENT ON COLUMN base_visual_alias.f_visual_id IS '表单主键';
COMMENT ON COLUMN base_visual_alias.f_alias_name IS '规范名称';
COMMENT ON COLUMN base_visual_alias.f_table_name IS '表名';
COMMENT ON COLUMN base_visual_alias.f_field_name IS '字段名';
COMMENT ON COLUMN base_visual_alias.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_visual_alias.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_visual_alias.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_visual_alias.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_visual_alias.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_visual_alias.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_visual_alias.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_visual_alias.f_tenant_id IS '租户id';

CREATE TABLE base_visual_dev (
  f_id VARCHAR(50) NOT NULL, 
  f_full_name VARCHAR(200), 
  f_en_code VARCHAR(200), 
  f_state INTEGER, 
  f_type INTEGER, 
  f_tables_data TEXT, 
  f_category VARCHAR(50), 
  f_form_data TEXT, 
  f_column_data TEXT, 
  f_db_link_id VARCHAR(50), 
  f_web_type INTEGER, 
  f_app_column_data TEXT, 
  f_enable_flow INTEGER, 
  f_interface_id VARCHAR(50), 
  f_interface_param TEXT, 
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
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_platform_release VARCHAR(100), 
  f_url_address VARCHAR(500), 
  f_app_url_address VARCHAR(500), 
  f_interface_url VARCHAR(500), 
  f_web_address VARCHAR(500), 
  f_button_data TEXT, 
  f_app_address VARCHAR(500), 
  f_app_button_data TEXT, 
  f_system_id VARCHAR(50),
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE base_visual_dev IS '可视化开发功能表';
COMMENT ON COLUMN base_visual_dev.f_id IS '主键';
COMMENT ON COLUMN base_visual_dev.f_full_name IS '名称';
COMMENT ON COLUMN base_visual_dev.f_en_code IS '编码';
COMMENT ON COLUMN base_visual_dev.f_state IS '状态(0-暂存（默认），1-发布)';
COMMENT ON COLUMN base_visual_dev.f_type IS '类型(1-在线开发,2-表单回传)';
COMMENT ON COLUMN base_visual_dev.f_tables_data IS '关联的表';
COMMENT ON COLUMN base_visual_dev.f_category IS '分类（数据字典）';
COMMENT ON COLUMN base_visual_dev.f_form_data IS '表单配置JSON';
COMMENT ON COLUMN base_visual_dev.f_column_data IS '列表配置JSON';
COMMENT ON COLUMN base_visual_dev.f_db_link_id IS '关联数据连接id';
COMMENT ON COLUMN base_visual_dev.f_web_type IS '页面类型（1、纯表单，2、表单加列表，4、数据视图）';
COMMENT ON COLUMN base_visual_dev.f_app_column_data IS 'app列表配置JSON';
COMMENT ON COLUMN base_visual_dev.f_enable_flow IS '启用流程';
COMMENT ON COLUMN base_visual_dev.f_interface_id IS '接口id';
COMMENT ON COLUMN base_visual_dev.f_interface_param IS '接口参数';
COMMENT ON COLUMN base_visual_dev.f_description IS '描述或说明';
COMMENT ON COLUMN base_visual_dev.f_enabled_mark IS '有效标志(0-禁用，1-启用)';
COMMENT ON COLUMN base_visual_dev.f_sort_code IS '排序';
COMMENT ON COLUMN base_visual_dev.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_visual_dev.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_visual_dev.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_visual_dev.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_visual_dev.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_visual_dev.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_visual_dev.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_visual_dev.f_tenant_id IS '租户id';
COMMENT ON COLUMN base_visual_dev.f_platform_release IS '发布选中平台';
COMMENT ON COLUMN base_visual_dev.f_url_address IS 'Web地址';
COMMENT ON COLUMN base_visual_dev.f_app_url_address IS 'APP地址';
COMMENT ON COLUMN base_visual_dev.f_interface_url IS '接口路径';
COMMENT ON COLUMN base_visual_dev.f_web_address IS 'web页面地址';
COMMENT ON COLUMN base_visual_dev.f_button_data IS '按钮json';
COMMENT ON COLUMN base_visual_dev.f_app_address IS 'app页面地址';
COMMENT ON COLUMN base_visual_dev.f_app_button_data IS 'app按钮json';
COMMENT ON COLUMN base_visual_dev.f_system_id IS '系统id';

CREATE TABLE base_visual_filter (
  f_id VARCHAR(50) NOT NULL, 
  f_module_id VARCHAR(50), 
  f_config TEXT, 
  f_config_app TEXT, 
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
COMMENT ON TABLE base_visual_filter IS '过滤配置表';
COMMENT ON COLUMN base_visual_filter.f_id IS '主键';
COMMENT ON COLUMN base_visual_filter.f_module_id IS '在线和代码生成记录主键';
COMMENT ON COLUMN base_visual_filter.f_config IS '过滤配置';
COMMENT ON COLUMN base_visual_filter.f_config_app IS '过滤配置app';
COMMENT ON COLUMN base_visual_filter.f_sort_code IS '排序';
COMMENT ON COLUMN base_visual_filter.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_visual_filter.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_visual_filter.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_visual_filter.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_visual_filter.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_visual_filter.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_visual_filter.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_visual_filter.f_tenant_id IS '租户id';

CREATE TABLE base_visual_kit (
  f_id VARCHAR(50) NOT NULL, 
  f_full_name VARCHAR(200), 
  f_en_code VARCHAR(200), 
  f_category VARCHAR(50), 
  f_form_data TEXT, 
  f_icon VARCHAR(255), 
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
  f_tenant_id VARCHAR(50) NOT NULL,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE base_visual_kit IS '表单套件表';
COMMENT ON COLUMN base_visual_kit.f_id IS '主键';
COMMENT ON COLUMN base_visual_kit.f_full_name IS '名称';
COMMENT ON COLUMN base_visual_kit.f_en_code IS '编码';
COMMENT ON COLUMN base_visual_kit.f_category IS '分类（数据字典）';
COMMENT ON COLUMN base_visual_kit.f_form_data IS '表单套件JSON';
COMMENT ON COLUMN base_visual_kit.f_icon IS '图标';
COMMENT ON COLUMN base_visual_kit.f_description IS '描述或说明';
COMMENT ON COLUMN base_visual_kit.f_enabled_mark IS '有效标志(0-禁用，1-启用)';
COMMENT ON COLUMN base_visual_kit.f_sort_code IS '排序';
COMMENT ON COLUMN base_visual_kit.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_visual_kit.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_visual_kit.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_visual_kit.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_visual_kit.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_visual_kit.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_visual_kit.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_visual_kit.f_tenant_id IS '租户id';

CREATE TABLE base_visual_link (
  f_id VARCHAR(50) NOT NULL, 
  f_short_link VARCHAR(500), 
  f_form_use INTEGER, 
  f_form_link VARCHAR(500), 
  f_form_pass_use INTEGER, 
  f_form_password VARCHAR(500), 
  f_column_use INTEGER, 
  f_column_link VARCHAR(500), 
  f_column_pass_use INTEGER, 
  f_column_password VARCHAR(500), 
  f_column_condition TEXT, 
  f_column_text TEXT, 
  f_real_pc_link VARCHAR(500), 
  f_real_app_link VARCHAR(500), 
  f_user_id VARCHAR(50), 
  f_enabled_mark INTEGER, 
  f_creator_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_creator_user_id VARCHAR(50), 
  f_last_modify_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_last_modify_user_id VARCHAR(50), 
  f_delete_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_delete_user_id VARCHAR(50), 
  f_delete_mark INTEGER, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_sort_code BIGINT,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE base_visual_link IS '表单外链配置表';
COMMENT ON COLUMN base_visual_link.f_id IS '自然主键';
COMMENT ON COLUMN base_visual_link.f_short_link IS '短链接';
COMMENT ON COLUMN base_visual_link.f_form_use IS '外链填单开关';
COMMENT ON COLUMN base_visual_link.f_form_link IS '外链填单';
COMMENT ON COLUMN base_visual_link.f_form_pass_use IS '外链密码开关';
COMMENT ON COLUMN base_visual_link.f_form_password IS '外链填单密码';
COMMENT ON COLUMN base_visual_link.f_column_use IS '公开查询开关';
COMMENT ON COLUMN base_visual_link.f_column_link IS '公开查询';
COMMENT ON COLUMN base_visual_link.f_column_pass_use IS '查询密码开关';
COMMENT ON COLUMN base_visual_link.f_column_password IS '公开查询密码';
COMMENT ON COLUMN base_visual_link.f_column_condition IS '查询条件';
COMMENT ON COLUMN base_visual_link.f_column_text IS '显示内容';
COMMENT ON COLUMN base_visual_link.f_real_pc_link IS 'PC端链接';
COMMENT ON COLUMN base_visual_link.f_real_app_link IS 'App端链接';
COMMENT ON COLUMN base_visual_link.f_user_id IS '用户id';
COMMENT ON COLUMN base_visual_link.f_enabled_mark IS '有效标志(0-禁用，1-启用)';
COMMENT ON COLUMN base_visual_link.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_visual_link.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_visual_link.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_visual_link.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_visual_link.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_visual_link.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_visual_link.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_visual_link.f_tenant_id IS '租户id';
COMMENT ON COLUMN base_visual_link.f_sort_code IS '排序';

CREATE TABLE base_visual_log (
  f_id VARCHAR(50) NOT NULL, 
  f_model_id VARCHAR(50), 
  f_type INTEGER, 
  f_data_id VARCHAR(50), 
  f_data_log TEXT, 
  f_creator_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_creator_user_id VARCHAR(50), 
  f_last_modify_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_last_modify_user_id VARCHAR(50), 
  f_delete_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_delete_user_id VARCHAR(50), 
  f_delete_mark INTEGER, 
  f_tenant_id VARCHAR(50) NOT NULL,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE base_visual_log IS '在线开发数据日志表';
COMMENT ON COLUMN base_visual_log.f_id IS '主键';
COMMENT ON COLUMN base_visual_log.f_model_id IS '模板id';
COMMENT ON COLUMN base_visual_log.f_type IS '日志类型：0-新建，1-编辑';
COMMENT ON COLUMN base_visual_log.f_data_id IS '数据id';
COMMENT ON COLUMN base_visual_log.f_data_log IS '日志内容';
COMMENT ON COLUMN base_visual_log.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_visual_log.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_visual_log.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_visual_log.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_visual_log.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_visual_log.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_visual_log.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_visual_log.f_tenant_id IS '租户id';

CREATE TABLE base_visual_personal (
  f_id VARCHAR(50) NOT NULL, 
  f_menu_id VARCHAR(50), 
  f_full_name VARCHAR(255), 
  f_type INTEGER, 
  f_status INTEGER, 
  f_search_list TEXT, 
  f_column_list TEXT, 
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
COMMENT ON TABLE base_visual_personal IS '列表个性视图';
COMMENT ON COLUMN base_visual_personal.f_id IS '主键';
COMMENT ON COLUMN base_visual_personal.f_menu_id IS '菜单id';
COMMENT ON COLUMN base_visual_personal.f_full_name IS '视图名称';
COMMENT ON COLUMN base_visual_personal.f_type IS '类型：0-系统，1-其他';
COMMENT ON COLUMN base_visual_personal.f_status IS '状态：0-其他，1-默认';
COMMENT ON COLUMN base_visual_personal.f_search_list IS '查询字段';
COMMENT ON COLUMN base_visual_personal.f_column_list IS '列表字段';
COMMENT ON COLUMN base_visual_personal.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_visual_personal.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_visual_personal.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_visual_personal.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_visual_personal.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_visual_personal.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_visual_personal.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_visual_personal.f_tenant_id IS '租户id';

CREATE TABLE base_visual_release (
  f_id VARCHAR(50) NOT NULL, 
  f_full_name VARCHAR(200), 
  f_en_code VARCHAR(200), 
  f_state INTEGER, 
  f_type INTEGER, 
  f_tables_data TEXT, 
  f_category VARCHAR(50), 
  f_form_data TEXT, 
  f_column_data TEXT, 
  f_db_link_id VARCHAR(50), 
  f_web_type INTEGER, 
  f_app_column_data TEXT, 
  f_enable_flow INTEGER, 
  f_interface_id VARCHAR(50), 
  f_interface_param TEXT, 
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
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_url_address VARCHAR(500), 
  f_app_url_address VARCHAR(500), 
  f_interface_url VARCHAR(500), 
  f_old_content TEXT, 
  f_web_address VARCHAR(500), 
  f_button_data TEXT, 
  f_app_address VARCHAR(500), 
  f_app_button_data TEXT, 
  f_system_id VARCHAR(50),
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE base_visual_release IS '可视化开发功能已发布表';
COMMENT ON COLUMN base_visual_release.f_id IS '主键';
COMMENT ON COLUMN base_visual_release.f_full_name IS '名称';
COMMENT ON COLUMN base_visual_release.f_en_code IS '编码';
COMMENT ON COLUMN base_visual_release.f_state IS '状态(0-暂存（默认），1-发布)';
COMMENT ON COLUMN base_visual_release.f_type IS '状态(0-暂存(默认),1-发布,2-已修改)';
COMMENT ON COLUMN base_visual_release.f_tables_data IS '关联的表';
COMMENT ON COLUMN base_visual_release.f_category IS '分类（数据字典）';
COMMENT ON COLUMN base_visual_release.f_form_data IS '表单配置JSON';
COMMENT ON COLUMN base_visual_release.f_column_data IS '列表配置JSON';
COMMENT ON COLUMN base_visual_release.f_db_link_id IS '关联数据连接id';
COMMENT ON COLUMN base_visual_release.f_web_type IS '页面类型（1、纯表单，2、表单加列表，4、数据视图）';
COMMENT ON COLUMN base_visual_release.f_app_column_data IS 'app列表配置JSON';
COMMENT ON COLUMN base_visual_release.f_enable_flow IS '启用流程';
COMMENT ON COLUMN base_visual_release.f_interface_id IS '接口id';
COMMENT ON COLUMN base_visual_release.f_interface_param IS '接口参数';
COMMENT ON COLUMN base_visual_release.f_description IS '描述或说明';
COMMENT ON COLUMN base_visual_release.f_enabled_mark IS '有效标志(0-禁用，1-启用)';
COMMENT ON COLUMN base_visual_release.f_sort_code IS '排序';
COMMENT ON COLUMN base_visual_release.f_creator_time IS '创建时间';
COMMENT ON COLUMN base_visual_release.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN base_visual_release.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN base_visual_release.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN base_visual_release.f_delete_time IS '删除时间';
COMMENT ON COLUMN base_visual_release.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN base_visual_release.f_delete_mark IS '删除标志';
COMMENT ON COLUMN base_visual_release.f_tenant_id IS '租户id';
COMMENT ON COLUMN base_visual_release.f_url_address IS 'Web地址';
COMMENT ON COLUMN base_visual_release.f_app_url_address IS 'APP地址';
COMMENT ON COLUMN base_visual_release.f_interface_url IS '接口路径';
COMMENT ON COLUMN base_visual_release.f_old_content IS '旧版数据json';
COMMENT ON COLUMN base_visual_release.f_web_address IS 'web页面地址';
COMMENT ON COLUMN base_visual_release.f_button_data IS '按钮json';
COMMENT ON COLUMN base_visual_release.f_app_address IS 'app页面地址';
COMMENT ON COLUMN base_visual_release.f_app_button_data IS 'app按钮json';
COMMENT ON COLUMN base_visual_release.f_system_id IS '系统id';

CREATE TABLE blade_visual (
  id VARCHAR(64) NOT NULL, 
  title VARCHAR(255), 
  background_url TEXT, 
  category INTEGER, 
  password VARCHAR(255), 
  create_user VARCHAR(64), 
  create_dept VARCHAR(64), 
  create_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  update_user VARCHAR(64), 
  update_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  status INTEGER NOT NULL, 
  is_deleted INTEGER NOT NULL, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  system_id VARCHAR(50),
   PRIMARY KEY (id, f_tenant_id)
);
COMMENT ON TABLE blade_visual IS '大屏信息';
COMMENT ON COLUMN blade_visual.id IS '主键';
COMMENT ON COLUMN blade_visual.title IS '大屏标题';
COMMENT ON COLUMN blade_visual.background_url IS '大屏背景';
COMMENT ON COLUMN blade_visual.category IS '大屏类型';
COMMENT ON COLUMN blade_visual.password IS '发布密码';
COMMENT ON COLUMN blade_visual.create_user IS '创建人';
COMMENT ON COLUMN blade_visual.create_dept IS '创建部门';
COMMENT ON COLUMN blade_visual.create_time IS '创建时间';
COMMENT ON COLUMN blade_visual.update_user IS '修改人';
COMMENT ON COLUMN blade_visual.update_time IS '修改时间';
COMMENT ON COLUMN blade_visual.status IS '状态';
COMMENT ON COLUMN blade_visual.is_deleted IS '是否已删除';
COMMENT ON COLUMN blade_visual.f_tenant_id IS '租户id';
COMMENT ON COLUMN blade_visual.system_id IS '应用id';

CREATE TABLE blade_visual_assets (
  id VARCHAR(64) NOT NULL, 
  assetsname VARCHAR(100), 
  assetssize VARCHAR(50), 
  assetstime TIMESTAMP(0) WITHOUT TIME ZONE, 
  assetstype VARCHAR(50), 
  assetsurl VARCHAR(255), 
  f_tenant_id VARCHAR(50) NOT NULL, 
  system_id VARCHAR(50),
   PRIMARY KEY (id, f_tenant_id)
);
COMMENT ON TABLE blade_visual_assets IS '大屏静态资源';
COMMENT ON COLUMN blade_visual_assets.id IS '主键';
COMMENT ON COLUMN blade_visual_assets.assetsname IS '资源名称';
COMMENT ON COLUMN blade_visual_assets.assetssize IS '资源大小 1M';
COMMENT ON COLUMN blade_visual_assets.assetstime IS '资源上传时间';
COMMENT ON COLUMN blade_visual_assets.assetstype IS '资源后缀名';
COMMENT ON COLUMN blade_visual_assets.assetsurl IS '资源地址';
COMMENT ON COLUMN blade_visual_assets.f_tenant_id IS '租户id';
COMMENT ON COLUMN blade_visual_assets.system_id IS '应用id';

CREATE TABLE blade_visual_category (
  id VARCHAR(64) NOT NULL, 
  category_key VARCHAR(12), 
  category_value VARCHAR(64), 
  is_deleted INTEGER DEFAULT 0 NOT NULL, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  system_id VARCHAR(50),
   PRIMARY KEY (id, f_tenant_id)
);
COMMENT ON TABLE blade_visual_category IS '大屏分类';
COMMENT ON COLUMN blade_visual_category.id IS '主键';
COMMENT ON COLUMN blade_visual_category.category_key IS '分类键值';
COMMENT ON COLUMN blade_visual_category.category_value IS '分类名称';
COMMENT ON COLUMN blade_visual_category.is_deleted IS '是否已删除';
COMMENT ON COLUMN blade_visual_category.f_tenant_id IS '租户id';
COMMENT ON COLUMN blade_visual_category.system_id IS '应用id';

CREATE TABLE blade_visual_component (
  id VARCHAR(64) NOT NULL, 
  name VARCHAR(50), 
  content TEXT, 
  type INTEGER, 
  img VARCHAR(255), 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  system_id VARCHAR(50),
   PRIMARY KEY (id, f_tenant_id)
);
COMMENT ON TABLE blade_visual_component IS '大屏自定义组件';
COMMENT ON COLUMN blade_visual_component.id IS '主键';
COMMENT ON COLUMN blade_visual_component.name IS '组件名称';
COMMENT ON COLUMN blade_visual_component.content IS '组件内容';
COMMENT ON COLUMN blade_visual_component.type IS '组件类型';
COMMENT ON COLUMN blade_visual_component.img IS '组件图片';
COMMENT ON COLUMN blade_visual_component.f_tenant_id IS '租户id';
COMMENT ON COLUMN blade_visual_component.system_id IS '应用id';

CREATE TABLE blade_visual_config (
  id VARCHAR(64) NOT NULL, 
  visual_id VARCHAR(64), 
  detail TEXT, 
  component TEXT, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL,
   PRIMARY KEY (id, f_tenant_id)
);
COMMENT ON TABLE blade_visual_config IS '大屏信息配置';
COMMENT ON COLUMN blade_visual_config.id IS '主键';
COMMENT ON COLUMN blade_visual_config.visual_id IS '可视化表主键';
COMMENT ON COLUMN blade_visual_config.detail IS '配置json';
COMMENT ON COLUMN blade_visual_config.component IS '组件json';
COMMENT ON COLUMN blade_visual_config.f_tenant_id IS '租户id';

CREATE TABLE blade_visual_db (
  id VARCHAR(64) NOT NULL, 
  name VARCHAR(100), 
  driver_class VARCHAR(100), 
  url VARCHAR(500), 
  username VARCHAR(50), 
  password VARCHAR(100), 
  remark VARCHAR(255), 
  create_user VARCHAR(64), 
  create_dept VARCHAR(64), 
  create_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  update_user VARCHAR(64), 
  update_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  status INTEGER, 
  is_deleted INTEGER, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  system_id VARCHAR(50),
   PRIMARY KEY (id, f_tenant_id)
);
COMMENT ON TABLE blade_visual_db IS '大屏数据源';
COMMENT ON COLUMN blade_visual_db.id IS '主键';
COMMENT ON COLUMN blade_visual_db.name IS '名称';
COMMENT ON COLUMN blade_visual_db.driver_class IS '驱动类';
COMMENT ON COLUMN blade_visual_db.url IS '连接地址';
COMMENT ON COLUMN blade_visual_db.username IS '用户名';
COMMENT ON COLUMN blade_visual_db.password IS '密码';
COMMENT ON COLUMN blade_visual_db.remark IS '备注';
COMMENT ON COLUMN blade_visual_db.create_user IS '创建人';
COMMENT ON COLUMN blade_visual_db.create_dept IS '创建部门';
COMMENT ON COLUMN blade_visual_db.create_time IS '创建时间';
COMMENT ON COLUMN blade_visual_db.update_user IS '修改人';
COMMENT ON COLUMN blade_visual_db.update_time IS '修改时间';
COMMENT ON COLUMN blade_visual_db.status IS '状态';
COMMENT ON COLUMN blade_visual_db.is_deleted IS '是否已删除';
COMMENT ON COLUMN blade_visual_db.f_tenant_id IS '租户id';
COMMENT ON COLUMN blade_visual_db.system_id IS '应用id';

CREATE TABLE blade_visual_glob (
  id VARCHAR(64) NOT NULL, 
  globalname VARCHAR(255), 
  globalkey VARCHAR(255), 
  globalvalue VARCHAR(4000), 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  system_id VARCHAR(50),
   PRIMARY KEY (id, f_tenant_id)
);
COMMENT ON TABLE blade_visual_glob IS '大屏全局变量';
COMMENT ON COLUMN blade_visual_glob.id IS '主键';
COMMENT ON COLUMN blade_visual_glob.globalname IS '变量名称';
COMMENT ON COLUMN blade_visual_glob.globalkey IS '变量Key';
COMMENT ON COLUMN blade_visual_glob.globalvalue IS '变量值';
COMMENT ON COLUMN blade_visual_glob.f_tenant_id IS '租户id';
COMMENT ON COLUMN blade_visual_glob.system_id IS '应用id';

CREATE TABLE blade_visual_map (
  id VARCHAR(64) NOT NULL, 
  name VARCHAR(255), 
  data TEXT, 
  code VARCHAR(20), 
  map_level INTEGER, 
  parent_id VARCHAR(64), 
  parent_code VARCHAR(20), 
  ancestors VARCHAR(255), 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL,
   PRIMARY KEY (id, f_tenant_id)
);
COMMENT ON TABLE blade_visual_map IS '大屏地图';
COMMENT ON COLUMN blade_visual_map.id IS '主键';
COMMENT ON COLUMN blade_visual_map.name IS '地图名称';
COMMENT ON COLUMN blade_visual_map.data IS '地图数据';
COMMENT ON COLUMN blade_visual_map.code IS '地图编码';
COMMENT ON COLUMN blade_visual_map.map_level IS '地图级别 0:国家 1:省份 2:城市 3:区县';
COMMENT ON COLUMN blade_visual_map.parent_id IS '上级ID';
COMMENT ON COLUMN blade_visual_map.parent_code IS '上级编码';
COMMENT ON COLUMN blade_visual_map.ancestors IS '祖编码';
COMMENT ON COLUMN blade_visual_map.f_tenant_id IS '租户id';

CREATE TABLE blade_visual_record (
  id VARCHAR(64) NOT NULL, 
  name VARCHAR(255), 
  url VARCHAR(255), 
  datatype INTEGER, 
  datamethod VARCHAR(255), 
  dataheader VARCHAR(4000), 
  data VARCHAR(4000), 
  dataquery VARCHAR(4000), 
  dataquerytype VARCHAR(255), 
  dataformatter TEXT, 
  proxy INTEGER, 
  wsurl VARCHAR(255), 
  dbsql VARCHAR(255), 
  fsql TEXT, 
  result VARCHAR(255), 
  mqtturl VARCHAR(255), 
  mqttconfig TEXT, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  system_id VARCHAR(50),
   PRIMARY KEY (id, f_tenant_id)
);
COMMENT ON TABLE blade_visual_record IS '大屏数据集';
COMMENT ON COLUMN blade_visual_record.id IS '主键';
COMMENT ON COLUMN blade_visual_record.name IS '名称';
COMMENT ON COLUMN blade_visual_record.url IS '请求地址';
COMMENT ON COLUMN blade_visual_record.datatype IS '数据集类型';
COMMENT ON COLUMN blade_visual_record.datamethod IS '请求方法';
COMMENT ON COLUMN blade_visual_record.dataheader IS '请求头部';
COMMENT ON COLUMN blade_visual_record.data IS '请求数据';
COMMENT ON COLUMN blade_visual_record.dataquery IS '请求参数';
COMMENT ON COLUMN blade_visual_record.dataquerytype IS '请求参数类型';
COMMENT ON COLUMN blade_visual_record.dataformatter IS '过滤器';
COMMENT ON COLUMN blade_visual_record.proxy IS '开启跨域';
COMMENT ON COLUMN blade_visual_record.wsurl IS 'WebSocket地址';
COMMENT ON COLUMN blade_visual_record.mqtturl IS 'MQTT地址';
COMMENT ON COLUMN blade_visual_record.mqttconfig IS 'MQTT配置';
COMMENT ON COLUMN blade_visual_record.f_tenant_id IS '租户id';
COMMENT ON COLUMN blade_visual_record.system_id IS '应用id';

CREATE TABLE ct293714178055641925 (
  selectfield107 VARCHAR(255), 
  f_id VARCHAR(50) NOT NULL, 
  f_foreignid VARCHAR(50), 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE ct293714178055641925 IS '子表';
COMMENT ON COLUMN ct293714178055641925.selectfield107 IS '乐器';
COMMENT ON COLUMN ct293714178055641925.f_id IS '主键';
COMMENT ON COLUMN ct293714178055641925.f_foreignid IS '外键';
COMMENT ON COLUMN ct293714178055641925.f_tenant_id IS '租户id';

CREATE TABLE ct294012196562705414 (
  datefield117 TIMESTAMP(0) WITHOUT TIME ZONE, 
  datefield118 TIMESTAMP(0) WITHOUT TIME ZONE, 
  cominputfield119 VARCHAR(255), 
  cominputfield120 VARCHAR(255), 
  textareafield121 VARCHAR(255), 
  f_id VARCHAR(50) NOT NULL, 
  f_foreignid VARCHAR(50), 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE ct294012196562705414 IS '子表';
COMMENT ON COLUMN ct294012196562705414.datefield117 IS '开始日期';
COMMENT ON COLUMN ct294012196562705414.datefield118 IS '结束日期';
COMMENT ON COLUMN ct294012196562705414.cominputfield119 IS '公司名称';
COMMENT ON COLUMN ct294012196562705414.cominputfield120 IS '担任职务';
COMMENT ON COLUMN ct294012196562705414.textareafield121 IS '主要工作内容';
COMMENT ON COLUMN ct294012196562705414.f_id IS '主键';
COMMENT ON COLUMN ct294012196562705414.f_foreignid IS '外键';
COMMENT ON COLUMN ct294012196562705414.f_tenant_id IS '租户id';

CREATE TABLE ct294022926200511493 (
  cominputfield145 VARCHAR(255), 
  cominputfield146 VARCHAR(255), 
  cominputfield147 VARCHAR(255), 
  cominputfield148 VARCHAR(255), 
  cominputfield149 VARCHAR(255), 
  cominputfield150 VARCHAR(255), 
  cominputfield151 VARCHAR(255), 
  cominputfield152 VARCHAR(255), 
  f_id VARCHAR(50) NOT NULL, 
  f_foreignid VARCHAR(50), 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE ct294022926200511493 IS '子表';
COMMENT ON COLUMN ct294022926200511493.cominputfield145 IS '包保人社区工作者姓名';
COMMENT ON COLUMN ct294022926200511493.cominputfield146 IS '包保人社区工作者联系方式';
COMMENT ON COLUMN ct294022926200511493.cominputfield147 IS '包保人医务工作者姓名';
COMMENT ON COLUMN ct294022926200511493.cominputfield148 IS '包保人医务工作者联系方式';
COMMENT ON COLUMN ct294022926200511493.cominputfield149 IS '包保人公安民警姓名';
COMMENT ON COLUMN ct294022926200511493.cominputfield150 IS '包保人公安民警联系方式';
COMMENT ON COLUMN ct294022926200511493.cominputfield151 IS '包保人志愿者姓名';
COMMENT ON COLUMN ct294022926200511493.cominputfield152 IS '包保人志愿者联系方式';
COMMENT ON COLUMN ct294022926200511493.f_id IS '主键';
COMMENT ON COLUMN ct294022926200511493.f_foreignid IS '外键';
COMMENT ON COLUMN ct294022926200511493.f_tenant_id IS '租户id';

CREATE TABLE ct294031961024928774 (
  selectfield108 VARCHAR(255), 
  selectfield109 VARCHAR(255), 
  numinputfield112 DECIMAL(10), 
  cominputfield111 VARCHAR(255), 
  f_id VARCHAR(50) NOT NULL, 
  f_foreignid VARCHAR(50), 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE ct294031961024928774 IS '子表';
COMMENT ON COLUMN ct294031961024928774.selectfield108 IS '关联目标';
COMMENT ON COLUMN ct294031961024928774.selectfield109 IS '目标达成度';
COMMENT ON COLUMN ct294031961024928774.numinputfield112 IS '评分';
COMMENT ON COLUMN ct294031961024928774.cominputfield111 IS '情况描述';
COMMENT ON COLUMN ct294031961024928774.f_id IS '主键';
COMMENT ON COLUMN ct294031961024928774.f_foreignid IS '外键';
COMMENT ON COLUMN ct294031961024928774.f_tenant_id IS '租户id';

CREATE TABLE ct294031961024928775 (
  selectfield114 VARCHAR(255), 
  selectfield115 VARCHAR(255), 
  numinputfield116 DECIMAL(10), 
  cominputfield117 VARCHAR(255), 
  f_id VARCHAR(50) NOT NULL, 
  f_foreignid VARCHAR(50), 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE ct294031961024928775 IS '子表';
COMMENT ON COLUMN ct294031961024928775.selectfield114 IS '关联结果';
COMMENT ON COLUMN ct294031961024928775.selectfield115 IS '关键结果达成度';
COMMENT ON COLUMN ct294031961024928775.numinputfield116 IS '评分';
COMMENT ON COLUMN ct294031961024928775.cominputfield117 IS '情况描述';
COMMENT ON COLUMN ct294031961024928775.f_id IS '主键';
COMMENT ON COLUMN ct294031961024928775.f_foreignid IS '外键';
COMMENT ON COLUMN ct294031961024928775.f_tenant_id IS '租户id';

CREATE TABLE ct294037561750363142 (
  cominputfield108 VARCHAR(255), 
  datefield109 TIMESTAMP(0) WITHOUT TIME ZONE, 
  cominputfield110 VARCHAR(255), 
  userselectfield111 VARCHAR(255), 
  cominputfield124 VARCHAR(255), 
  selectfield112 VARCHAR(255), 
  numinputfield113 DECIMAL(10), 
  uploadfzfield114 TEXT, 
  f_id VARCHAR(50) NOT NULL, 
  f_foreignid VARCHAR(50), 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE ct294037561750363142 IS '子表';
COMMENT ON COLUMN ct294037561750363142.cominputfield108 IS '巡检结果';
COMMENT ON COLUMN ct294037561750363142.datefield109 IS '巡检日期';
COMMENT ON COLUMN ct294037561750363142.cominputfield110 IS '情况说明';
COMMENT ON COLUMN ct294037561750363142.userselectfield111 IS '巡检人';
COMMENT ON COLUMN ct294037561750363142.cominputfield124 IS '巡检人手机';
COMMENT ON COLUMN ct294037561750363142.selectfield112 IS '巡检分类';
COMMENT ON COLUMN ct294037561750363142.numinputfield113 IS '设备完好率';
COMMENT ON COLUMN ct294037561750363142.uploadfzfield114 IS '现场照片';
COMMENT ON COLUMN ct294037561750363142.f_id IS '主键';
COMMENT ON COLUMN ct294037561750363142.f_foreignid IS '外键';
COMMENT ON COLUMN ct294037561750363142.f_tenant_id IS '租户id';

CREATE TABLE ct294037561750363143 (
  cominputfield116 VARCHAR(255), 
  datefield117 TIMESTAMP(0) WITHOUT TIME ZONE, 
  cominputfield118 VARCHAR(255), 
  userselectfield119 VARCHAR(255), 
  cominputfield125 VARCHAR(255), 
  uploadfzfield122 TEXT, 
  f_id VARCHAR(50) NOT NULL, 
  f_foreignid VARCHAR(50), 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE ct294037561750363143 IS '子表';
COMMENT ON COLUMN ct294037561750363143.cominputfield116 IS '维修结果';
COMMENT ON COLUMN ct294037561750363143.datefield117 IS '维修日期';
COMMENT ON COLUMN ct294037561750363143.cominputfield118 IS '维修内容';
COMMENT ON COLUMN ct294037561750363143.userselectfield119 IS '维修人';
COMMENT ON COLUMN ct294037561750363143.cominputfield125 IS '维修人手机';
COMMENT ON COLUMN ct294037561750363143.uploadfzfield122 IS '现场照片';
COMMENT ON COLUMN ct294037561750363143.f_id IS '主键';
COMMENT ON COLUMN ct294037561750363143.f_foreignid IS '外键';
COMMENT ON COLUMN ct294037561750363143.f_tenant_id IS '租户id';

CREATE TABLE ct294099893327272966 (
  cominputfield108 VARCHAR(255), 
  datefield109 TIMESTAMP(0) WITHOUT TIME ZONE, 
  datefield110 TIMESTAMP(0) WITHOUT TIME ZONE, 
  cominputfield111 VARCHAR(255), 
  f_id VARCHAR(50) NOT NULL, 
  f_foreignid VARCHAR(50), 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE ct294099893327272966 IS '子表';
COMMENT ON COLUMN ct294099893327272966.cominputfield108 IS '出差地点';
COMMENT ON COLUMN ct294099893327272966.datefield109 IS '开始日期';
COMMENT ON COLUMN ct294099893327272966.datefield110 IS '结束日期';
COMMENT ON COLUMN ct294099893327272966.cominputfield111 IS '出差事由';
COMMENT ON COLUMN ct294099893327272966.f_id IS '主键';
COMMENT ON COLUMN ct294099893327272966.f_foreignid IS '外键';
COMMENT ON COLUMN ct294099893327272966.f_tenant_id IS '租户id';

CREATE TABLE ct294376098702073542 (
  cominputfield106 VARCHAR(255), 
  cominputfield107 VARCHAR(255), 
  numinputfield108 DECIMAL(10), 
  numinputfield109 DECIMAL(10), 
  numinputfield110 DECIMAL(10), 
  numinputfield111 DECIMAL(10), 
  f_id VARCHAR(50) NOT NULL, 
  f_foreignid VARCHAR(50), 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE ct294376098702073542 IS '子表';
COMMENT ON COLUMN ct294376098702073542.cominputfield106 IS '商品名';
COMMENT ON COLUMN ct294376098702073542.cominputfield107 IS '编号';
COMMENT ON COLUMN ct294376098702073542.numinputfield108 IS '销售价';
COMMENT ON COLUMN ct294376098702073542.numinputfield109 IS '当前库存';
COMMENT ON COLUMN ct294376098702073542.numinputfield110 IS '数量';
COMMENT ON COLUMN ct294376098702073542.numinputfield111 IS '单品总价';
COMMENT ON COLUMN ct294376098702073542.f_id IS '主键';
COMMENT ON COLUMN ct294376098702073542.f_foreignid IS '外键';
COMMENT ON COLUMN ct294376098702073542.f_tenant_id IS '租户id';

CREATE TABLE ct294382866144468678 (
  cominputfield111 VARCHAR(255), 
  cominputfield112 VARCHAR(255), 
  numinputfield113 DECIMAL(10), 
  numinputfield114 DECIMAL(10), 
  calculatefield118 VARCHAR(255), 
  numinputfield116 DECIMAL(10), 
  numinputfield117 DECIMAL(10), 
  f_id VARCHAR(50) NOT NULL, 
  f_foreignid VARCHAR(50), 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE ct294382866144468678 IS '子表';
COMMENT ON COLUMN ct294382866144468678.cominputfield111 IS '商品名称';
COMMENT ON COLUMN ct294382866144468678.cominputfield112 IS '编号';
COMMENT ON COLUMN ct294382866144468678.numinputfield113 IS '采购价';
COMMENT ON COLUMN ct294382866144468678.numinputfield114 IS '数量';
COMMENT ON COLUMN ct294382866144468678.calculatefield118 IS '单品总价';
COMMENT ON COLUMN ct294382866144468678.numinputfield116 IS '当前库存';
COMMENT ON COLUMN ct294382866144468678.numinputfield117 IS '入库后库存';
COMMENT ON COLUMN ct294382866144468678.f_id IS '主键';
COMMENT ON COLUMN ct294382866144468678.f_foreignid IS '外键';
COMMENT ON COLUMN ct294382866144468678.f_tenant_id IS '租户id';

CREATE TABLE ct395899726056134917 (
  comselectfield111 VARCHAR(255), 
  depselectfield112 VARCHAR(255), 
  userselectfield113 VARCHAR(255), 
  datefield114 TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_id VARCHAR(50) NOT NULL, 
  f_foreignid VARCHAR(50), 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE ct395899726056134917 IS '3.4.6新增功能汇总示例-子表';
COMMENT ON COLUMN ct395899726056134917.comselectfield111 IS '默认当前组织';
COMMENT ON COLUMN ct395899726056134917.depselectfield112 IS '默认当前部门';
COMMENT ON COLUMN ct395899726056134917.userselectfield113 IS '默认当前用户';
COMMENT ON COLUMN ct395899726056134917.datefield114 IS '默认当前系统时间';
COMMENT ON COLUMN ct395899726056134917.f_id IS '主键';
COMMENT ON COLUMN ct395899726056134917.f_foreignid IS '外键';
COMMENT ON COLUMN ct395899726056134917.f_tenant_id IS '租户id';

CREATE TABLE ct469496947162544645 (
  inputfield110 VARCHAR(255), 
  selectfield112 VARCHAR(255), 
  cascaderfield114 VARCHAR(255), 
  textareafield113 VARCHAR(255), 
  inputnumberfield115 DECIMAL(38, 15), 
  f_id VARCHAR(50) NOT NULL, 
  f_foreign_id VARCHAR(50), 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE ct469496947162544645 IS '复杂表头示例-子表';
COMMENT ON COLUMN ct469496947162544645.inputfield110 IS '摘要';
COMMENT ON COLUMN ct469496947162544645.selectfield112 IS '下拉选择';
COMMENT ON COLUMN ct469496947162544645.cascaderfield114 IS '级联选择';
COMMENT ON COLUMN ct469496947162544645.textareafield113 IS '说明';
COMMENT ON COLUMN ct469496947162544645.inputnumberfield115 IS '金额';
COMMENT ON COLUMN ct469496947162544645.f_id IS '主键';
COMMENT ON COLUMN ct469496947162544645.f_foreign_id IS '外键';
COMMENT ON COLUMN ct469496947162544645.f_tenant_id IS '租户id';

CREATE TABLE ct469499339585157637 (
  organizeselectfield114 VARCHAR(255), 
  depselectfield115 VARCHAR(255), 
  posselectfield116 VARCHAR(255), 
  userselectfield117 VARCHAR(255), 
  usersselectfield118 VARCHAR(255), 
  groupselectfield119 VARCHAR(255), 
  f_id VARCHAR(50) NOT NULL, 
  f_foreign_id VARCHAR(50), 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE ct469499339585157637 IS '高级控件和默认查询-子表';
COMMENT ON COLUMN ct469499339585157637.organizeselectfield114 IS '组织选择';
COMMENT ON COLUMN ct469499339585157637.depselectfield115 IS '部门选择';
COMMENT ON COLUMN ct469499339585157637.posselectfield116 IS '岗位选择';
COMMENT ON COLUMN ct469499339585157637.userselectfield117 IS '用户选择';
COMMENT ON COLUMN ct469499339585157637.usersselectfield118 IS '用户组件';
COMMENT ON COLUMN ct469499339585157637.groupselectfield119 IS '分组选择';
COMMENT ON COLUMN ct469499339585157637.f_id IS '主键';
COMMENT ON COLUMN ct469499339585157637.f_foreign_id IS '外键';
COMMENT ON COLUMN ct469499339585157637.f_tenant_id IS '租户id';

CREATE TABLE ct585077626071155013 (
  inputfield108 VARCHAR(255), 
  inputfield109 VARCHAR(255), 
  inputfield110 VARCHAR(255), 
  inputfield112 VARCHAR(255), 
  inputnumberfield113 DECIMAL(38, 15), 
  inputnumberfield114 DECIMAL(38, 15), 
  calculatefield115 DECIMAL(38, 2), 
  f_id VARCHAR(50) NOT NULL, 
  f_foreign_id VARCHAR(50), 
  f_tenant_id VARCHAR(50) NOT NULL,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE ct585077626071155013 IS '采购合同-子表';
COMMENT ON COLUMN ct585077626071155013.inputfield108 IS '产品编号';
COMMENT ON COLUMN ct585077626071155013.inputfield109 IS '产品名称';
COMMENT ON COLUMN ct585077626071155013.inputfield110 IS '规格型号';
COMMENT ON COLUMN ct585077626071155013.inputfield112 IS '单位';
COMMENT ON COLUMN ct585077626071155013.inputnumberfield113 IS '单价';
COMMENT ON COLUMN ct585077626071155013.inputnumberfield114 IS '数量';
COMMENT ON COLUMN ct585077626071155013.calculatefield115 IS '小计';
COMMENT ON COLUMN ct585077626071155013.f_id IS '主键';
COMMENT ON COLUMN ct585077626071155013.f_foreign_id IS '外键';
COMMENT ON COLUMN ct585077626071155013.f_tenant_id IS '租户id';

CREATE TABLE ct585113061728190981 (
  datepickerfield101 TIMESTAMP(0) WITHOUT TIME ZONE, 
  inputnumberfield103 DECIMAL(38, 15), 
  inputnumberfield104 DECIMAL(38, 15), 
  f_id VARCHAR(50) NOT NULL, 
  f_foreign_id VARCHAR(50), 
  f_tenant_id VARCHAR(50) NOT NULL, 
  inputnumberfield105 DECIMAL(65, 3),
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE ct585113061728190981 IS '水电费用-子表';
COMMENT ON COLUMN ct585113061728190981.datepickerfield101 IS '费用月份';
COMMENT ON COLUMN ct585113061728190981.inputnumberfield103 IS '用水量';
COMMENT ON COLUMN ct585113061728190981.inputnumberfield104 IS '单价';
COMMENT ON COLUMN ct585113061728190981.f_id IS '主键';
COMMENT ON COLUMN ct585113061728190981.f_foreign_id IS '外键';
COMMENT ON COLUMN ct585113061728190981.f_tenant_id IS '租户id';
COMMENT ON COLUMN ct585113061728190981.inputnumberfield105 IS '合计';

CREATE TABLE ct585113061732385285 (
  datepickerfield113 TIMESTAMP(0) WITHOUT TIME ZONE, 
  inputnumberfield114 DECIMAL(38, 15), 
  inputnumberfield115 DECIMAL(38, 15), 
  f_id VARCHAR(50) NOT NULL, 
  f_foreign_id VARCHAR(50), 
  f_tenant_id VARCHAR(50) NOT NULL, 
  inputnumberfield116 DECIMAL(65, 3),
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE ct585113061732385285 IS '水电费用-子表';
COMMENT ON COLUMN ct585113061732385285.datepickerfield113 IS '费用月份';
COMMENT ON COLUMN ct585113061732385285.inputnumberfield114 IS '用电量';
COMMENT ON COLUMN ct585113061732385285.inputnumberfield115 IS '单价';
COMMENT ON COLUMN ct585113061732385285.f_id IS '主键';
COMMENT ON COLUMN ct585113061732385285.f_foreign_id IS '外键';
COMMENT ON COLUMN ct585113061732385285.f_tenant_id IS '租户id';
COMMENT ON COLUMN ct585113061732385285.inputnumberfield116 IS '合计';

CREATE TABLE ct585115948990595589 (
  inputfield111 VARCHAR(255), 
  inputfield112 VARCHAR(255), 
  inputfield113 VARCHAR(255), 
  inputnumberfield114 DECIMAL(38, 15), 
  inputnumberfield115 DECIMAL(38, 15), 
  f_id VARCHAR(50) NOT NULL, 
  f_foreign_id VARCHAR(50), 
  f_tenant_id VARCHAR(50) NOT NULL, 
  inputnumberfield116 DECIMAL(18, 3),
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE ct585115948990595589 IS '报价信息-子表';
COMMENT ON COLUMN ct585115948990595589.inputfield111 IS '品名';
COMMENT ON COLUMN ct585115948990595589.inputfield112 IS '规格';
COMMENT ON COLUMN ct585115948990595589.inputfield113 IS '单位';
COMMENT ON COLUMN ct585115948990595589.inputnumberfield114 IS '单价';
COMMENT ON COLUMN ct585115948990595589.inputnumberfield115 IS '数量';
COMMENT ON COLUMN ct585115948990595589.f_id IS '主键';
COMMENT ON COLUMN ct585115948990595589.f_foreign_id IS '外键';
COMMENT ON COLUMN ct585115948990595589.f_tenant_id IS '租户id';
COMMENT ON COLUMN ct585115948990595589.inputnumberfield116 IS '小计';

CREATE TABLE ct585115958725575173 (
  datepickerfield115 TIMESTAMP(0) WITHOUT TIME ZONE, 
  datepickerfield116 TIMESTAMP(0) WITHOUT TIME ZONE, 
  inputfield117 VARCHAR(255), 
  inputfield118 VARCHAR(255), 
  f_id VARCHAR(50) NOT NULL, 
  f_foreign_id VARCHAR(50), 
  f_tenant_id VARCHAR(50) NOT NULL,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE ct585115958725575173 IS '入职申请-子表';
COMMENT ON COLUMN ct585115958725575173.datepickerfield115 IS '开始年月';
COMMENT ON COLUMN ct585115958725575173.datepickerfield116 IS '日期选择';
COMMENT ON COLUMN ct585115958725575173.inputfield117 IS '院校名称';
COMMENT ON COLUMN ct585115958725575173.inputfield118 IS '专业';
COMMENT ON COLUMN ct585115958725575173.f_id IS '主键';
COMMENT ON COLUMN ct585115958725575173.f_foreign_id IS '外键';
COMMENT ON COLUMN ct585115958725575173.f_tenant_id IS '租户id';

CREATE TABLE ct585115958725575174 (
  datepickerfield120 TIMESTAMP(0) WITHOUT TIME ZONE, 
  datepickerfield121 TIMESTAMP(0) WITHOUT TIME ZONE, 
  inputfield122 VARCHAR(255), 
  inputfield123 VARCHAR(255), 
  f_id VARCHAR(50) NOT NULL, 
  f_foreign_id VARCHAR(50), 
  f_tenant_id VARCHAR(50) NOT NULL,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE ct585115958725575174 IS '入职申请-子表';
COMMENT ON COLUMN ct585115958725575174.datepickerfield120 IS '开始年月';
COMMENT ON COLUMN ct585115958725575174.datepickerfield121 IS '日期选择';
COMMENT ON COLUMN ct585115958725575174.inputfield122 IS '工作单位';
COMMENT ON COLUMN ct585115958725575174.inputfield123 IS '职位';
COMMENT ON COLUMN ct585115958725575174.f_id IS '主键';
COMMENT ON COLUMN ct585115958725575174.f_foreign_id IS '外键';
COMMENT ON COLUMN ct585115958725575174.f_tenant_id IS '租户id';

CREATE TABLE data_report (
  f_id VARCHAR(50) NOT NULL, 
  f_categoryid VARCHAR(50), 
  f_fullname VARCHAR(50), 
  f_content TEXT, 
  f_encode VARCHAR(50), 
  f_sortcode VARCHAR(50), 
  f_enabledmark INTEGER, 
  f_description VARCHAR(500), 
  f_creatortime TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_creatoruserid VARCHAR(50), 
  f_lastmodifytime TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_lastmodifyuserid VARCHAR(50), 
  f_deletemark INTEGER, 
  f_deletetime TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_deleteuserid VARCHAR(50), 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_system_id VARCHAR(50),
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE data_report IS '数据报表';
COMMENT ON COLUMN data_report.f_id IS '主键ID';
COMMENT ON COLUMN data_report.f_categoryid IS '分组ID';
COMMENT ON COLUMN data_report.f_fullname IS '报表名称';
COMMENT ON COLUMN data_report.f_content IS '报表内容';
COMMENT ON COLUMN data_report.f_encode IS '编码';
COMMENT ON COLUMN data_report.f_sortcode IS '排序码(默认0)';
COMMENT ON COLUMN data_report.f_enabledmark IS '状态(0-默认，禁用，1-启用)';
COMMENT ON COLUMN data_report.f_description IS '描述或说明';
COMMENT ON COLUMN data_report.f_creatortime IS '创建时间';
COMMENT ON COLUMN data_report.f_creatoruserid IS '创建用户';
COMMENT ON COLUMN data_report.f_lastmodifytime IS '修改时间';
COMMENT ON COLUMN data_report.f_lastmodifyuserid IS '修改用户';
COMMENT ON COLUMN data_report.f_deletemark IS '删除标志(默认0)';
COMMENT ON COLUMN data_report.f_deletetime IS '删除时间';
COMMENT ON COLUMN data_report.f_deleteuserid IS '删除用户id';
COMMENT ON COLUMN data_report.f_tenant_id IS '租户id';
COMMENT ON COLUMN data_report.f_system_id IS '应用id';

CREATE TABLE ext_big_data (
  f_id VARCHAR(50) NOT NULL, 
  f_en_code VARCHAR(200), 
  f_full_name VARCHAR(200), 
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
COMMENT ON TABLE ext_big_data IS '大数据测试';
COMMENT ON COLUMN ext_big_data.f_id IS '自然主键';
COMMENT ON COLUMN ext_big_data.f_en_code IS '编号';
COMMENT ON COLUMN ext_big_data.f_full_name IS '名称';
COMMENT ON COLUMN ext_big_data.f_sort_code IS '排序';
COMMENT ON COLUMN ext_big_data.f_creator_time IS '创建时间';
COMMENT ON COLUMN ext_big_data.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN ext_big_data.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN ext_big_data.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN ext_big_data.f_delete_time IS '删除时间';
COMMENT ON COLUMN ext_big_data.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN ext_big_data.f_delete_mark IS '删除标志';
COMMENT ON COLUMN ext_big_data.f_tenant_id IS '租户id';

CREATE TABLE ext_customer (
  f_id VARCHAR(50) NOT NULL, 
  f_en_code VARCHAR(50), 
  f_customer_name VARCHAR(50), 
  f_address VARCHAR(255), 
  f_full_name VARCHAR(50), 
  f_contact_tel VARCHAR(50), 
  f_sort_code BIGINT, 
  f_creator_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_creator_user_id VARCHAR(50), 
  f_last_modify_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_last_modify_user_id VARCHAR(50), 
  f_delete_mark INTEGER, 
  f_delete_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_delete_user_id VARCHAR(50), 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE ext_customer IS '客户信息';
COMMENT ON COLUMN ext_customer.f_id IS '主键';
COMMENT ON COLUMN ext_customer.f_en_code IS '编码';
COMMENT ON COLUMN ext_customer.f_customer_name IS '客户名称';
COMMENT ON COLUMN ext_customer.f_address IS '地址';
COMMENT ON COLUMN ext_customer.f_full_name IS '名称';
COMMENT ON COLUMN ext_customer.f_contact_tel IS '联系方式';
COMMENT ON COLUMN ext_customer.f_sort_code IS '排序';
COMMENT ON COLUMN ext_customer.f_creator_time IS '创建时间';
COMMENT ON COLUMN ext_customer.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN ext_customer.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN ext_customer.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN ext_customer.f_delete_mark IS '删除标志';
COMMENT ON COLUMN ext_customer.f_delete_time IS '删除时间';
COMMENT ON COLUMN ext_customer.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN ext_customer.f_tenant_id IS '租户id';

CREATE TABLE ext_document (
  f_id VARCHAR(50) NOT NULL, 
  f_parent_id VARCHAR(50), 
  f_type INTEGER, 
  f_full_name VARCHAR(200), 
  f_file_path VARCHAR(2000), 
  f_file_size VARCHAR(50), 
  f_file_extension VARCHAR(50), 
  f_read_count INTEGER, 
  f_is_share INTEGER, 
  f_share_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_upload_url VARCHAR(255), 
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
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_tag_id VARCHAR(255),
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE ext_document IS '知识文档';
COMMENT ON COLUMN ext_document.f_id IS '自然主键';
COMMENT ON COLUMN ext_document.f_parent_id IS '文档父级';
COMMENT ON COLUMN ext_document.f_type IS '文档分类';
COMMENT ON COLUMN ext_document.f_full_name IS '文件名称';
COMMENT ON COLUMN ext_document.f_file_path IS '文件路径';
COMMENT ON COLUMN ext_document.f_file_size IS '文件大小';
COMMENT ON COLUMN ext_document.f_file_extension IS '文件后缀';
COMMENT ON COLUMN ext_document.f_read_count IS '阅读数量';
COMMENT ON COLUMN ext_document.f_is_share IS '是否共享';
COMMENT ON COLUMN ext_document.f_share_time IS '共享时间';
COMMENT ON COLUMN ext_document.f_upload_url IS '下载地址';
COMMENT ON COLUMN ext_document.f_description IS '描述或说明';
COMMENT ON COLUMN ext_document.f_enabled_mark IS '有效标志(0-禁用，1-启用)';
COMMENT ON COLUMN ext_document.f_sort_code IS '排序';
COMMENT ON COLUMN ext_document.f_creator_time IS '创建时间';
COMMENT ON COLUMN ext_document.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN ext_document.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN ext_document.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN ext_document.f_delete_time IS '删除时间';
COMMENT ON COLUMN ext_document.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN ext_document.f_delete_mark IS '删除标志';
COMMENT ON COLUMN ext_document.f_tenant_id IS '租户id';
COMMENT ON COLUMN ext_document.f_tag_id IS '标签';

CREATE TABLE ext_document_log (
  f_id VARCHAR(50) NOT NULL, 
  f_document_id VARCHAR(50), 
  f_child_document VARCHAR(500), 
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
COMMENT ON TABLE ext_document_log IS '文档中心记录表';
COMMENT ON COLUMN ext_document_log.f_id IS '自然主键';
COMMENT ON COLUMN ext_document_log.f_document_id IS '文档主键';
COMMENT ON COLUMN ext_document_log.f_child_document IS '子文件id';
COMMENT ON COLUMN ext_document_log.f_creator_time IS '创建时间';
COMMENT ON COLUMN ext_document_log.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN ext_document_log.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN ext_document_log.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN ext_document_log.f_delete_time IS '删除时间';
COMMENT ON COLUMN ext_document_log.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN ext_document_log.f_delete_mark IS '删除标志';
COMMENT ON COLUMN ext_document_log.f_tenant_id IS '租户id';

CREATE TABLE ext_document_share (
  f_id VARCHAR(50) NOT NULL, 
  f_document_id VARCHAR(50), 
  f_share_user_id VARCHAR(50), 
  f_share_time TIMESTAMP(0) WITHOUT TIME ZONE, 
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
COMMENT ON TABLE ext_document_share IS '知识文档共享';
COMMENT ON COLUMN ext_document_share.f_id IS '自然主键';
COMMENT ON COLUMN ext_document_share.f_document_id IS '文档主键';
COMMENT ON COLUMN ext_document_share.f_share_user_id IS '共享人员';
COMMENT ON COLUMN ext_document_share.f_share_time IS '共享时间';
COMMENT ON COLUMN ext_document_share.f_sort_code IS '排序';
COMMENT ON COLUMN ext_document_share.f_creator_time IS '创建时间';
COMMENT ON COLUMN ext_document_share.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN ext_document_share.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN ext_document_share.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN ext_document_share.f_delete_time IS '删除时间';
COMMENT ON COLUMN ext_document_share.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN ext_document_share.f_delete_mark IS '删除标志';
COMMENT ON COLUMN ext_document_share.f_tenant_id IS '租户id';

CREATE TABLE ext_email_config (
  f_id VARCHAR(50) NOT NULL, 
  f_pop3_host VARCHAR(50), 
  f_pop3_port INTEGER, 
  f_smtp_host VARCHAR(50), 
  f_smtp_port INTEGER, 
  f_account VARCHAR(50), 
  f_password VARCHAR(50), 
  f_ssl INTEGER, 
  f_sender_name VARCHAR(50), 
  f_folder_json TEXT, 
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
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE ext_email_config IS '邮件配置';
COMMENT ON COLUMN ext_email_config.f_id IS '自然主键';
COMMENT ON COLUMN ext_email_config.f_pop3_host IS 'POP3服务';
COMMENT ON COLUMN ext_email_config.f_pop3_port IS 'POP3端口';
COMMENT ON COLUMN ext_email_config.f_smtp_host IS 'SMTP服务';
COMMENT ON COLUMN ext_email_config.f_smtp_port IS 'SMTP端口';
COMMENT ON COLUMN ext_email_config.f_account IS '账户';
COMMENT ON COLUMN ext_email_config.f_password IS '密码';
COMMENT ON COLUMN ext_email_config.f_ssl IS 'SSL登录';
COMMENT ON COLUMN ext_email_config.f_sender_name IS '发件人名称';
COMMENT ON COLUMN ext_email_config.f_folder_json IS '我的文件夹';
COMMENT ON COLUMN ext_email_config.f_description IS '描述或说明';
COMMENT ON COLUMN ext_email_config.f_enabled_mark IS '有效标志(0-禁用，1-启用)';
COMMENT ON COLUMN ext_email_config.f_sort_code IS '排序';
COMMENT ON COLUMN ext_email_config.f_creator_time IS '创建时间';
COMMENT ON COLUMN ext_email_config.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN ext_email_config.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN ext_email_config.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN ext_email_config.f_delete_time IS '删除时间';
COMMENT ON COLUMN ext_email_config.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN ext_email_config.f_delete_mark IS '删除标志';
COMMENT ON COLUMN ext_email_config.f_tenant_id IS '租户id';

CREATE TABLE ext_email_receive (
  f_id VARCHAR(50) NOT NULL, 
  f_type INTEGER, 
  f_maccount VARCHAR(50), 
  f_mid VARCHAR(200), 
  f_sender VARCHAR(50), 
  f_sender_name VARCHAR(50), 
  f_subject VARCHAR(200), 
  f_body_text TEXT, 
  f_attachment TEXT, 
  f_read INTEGER, 
  f_date TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_starred INTEGER, 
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
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE ext_email_receive IS '邮件接收';
COMMENT ON COLUMN ext_email_receive.f_id IS '自然主键';
COMMENT ON COLUMN ext_email_receive.f_type IS '类型';
COMMENT ON COLUMN ext_email_receive.f_maccount IS '邮箱账户';
COMMENT ON COLUMN ext_email_receive.f_mid IS 'F_MID';
COMMENT ON COLUMN ext_email_receive.f_sender IS '发件人';
COMMENT ON COLUMN ext_email_receive.f_sender_name IS '发件人名称';
COMMENT ON COLUMN ext_email_receive.f_subject IS '主题';
COMMENT ON COLUMN ext_email_receive.f_body_text IS '正文';
COMMENT ON COLUMN ext_email_receive.f_attachment IS '附件';
COMMENT ON COLUMN ext_email_receive.f_read IS '阅读';
COMMENT ON COLUMN ext_email_receive.f_starred IS '星标';
COMMENT ON COLUMN ext_email_receive.f_description IS '描述或说明';
COMMENT ON COLUMN ext_email_receive.f_enabled_mark IS '有效标志(0-禁用，1-启用)';
COMMENT ON COLUMN ext_email_receive.f_sort_code IS '排序';
COMMENT ON COLUMN ext_email_receive.f_creator_time IS '创建时间';
COMMENT ON COLUMN ext_email_receive.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN ext_email_receive.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN ext_email_receive.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN ext_email_receive.f_delete_time IS '删除时间';
COMMENT ON COLUMN ext_email_receive.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN ext_email_receive.f_delete_mark IS '删除标志';
COMMENT ON COLUMN ext_email_receive.f_tenant_id IS '租户id';

CREATE TABLE ext_email_send (
  f_id VARCHAR(50) NOT NULL, 
  f_type INTEGER, 
  f_sender TEXT, 
  f_to TEXT, 
  f_cc TEXT, 
  f_bcc TEXT, 
  f_colour VARCHAR(50), 
  f_subject VARCHAR(200), 
  f_body_text TEXT, 
  f_attachment TEXT, 
  f_state INTEGER, 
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
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE ext_email_send IS '邮件发送';
COMMENT ON COLUMN ext_email_send.f_id IS '自然主键';
COMMENT ON COLUMN ext_email_send.f_type IS '类型';
COMMENT ON COLUMN ext_email_send.f_sender IS '发件人';
COMMENT ON COLUMN ext_email_send.f_to IS '收件人';
COMMENT ON COLUMN ext_email_send.f_cc IS '抄送人';
COMMENT ON COLUMN ext_email_send.f_bcc IS '密送人';
COMMENT ON COLUMN ext_email_send.f_colour IS '颜色';
COMMENT ON COLUMN ext_email_send.f_subject IS '主题';
COMMENT ON COLUMN ext_email_send.f_body_text IS '正文';
COMMENT ON COLUMN ext_email_send.f_attachment IS '附件';
COMMENT ON COLUMN ext_email_send.f_state IS '状态';
COMMENT ON COLUMN ext_email_send.f_description IS '描述或说明';
COMMENT ON COLUMN ext_email_send.f_enabled_mark IS '有效标志(0-禁用，1-启用)';
COMMENT ON COLUMN ext_email_send.f_sort_code IS '排序';
COMMENT ON COLUMN ext_email_send.f_creator_time IS '创建时间';
COMMENT ON COLUMN ext_email_send.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN ext_email_send.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN ext_email_send.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN ext_email_send.f_delete_time IS '删除时间';
COMMENT ON COLUMN ext_email_send.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN ext_email_send.f_delete_mark IS '删除标志';
COMMENT ON COLUMN ext_email_send.f_tenant_id IS '租户id';

CREATE TABLE ext_employee (
  f_id VARCHAR(50) NOT NULL, 
  f_en_code VARCHAR(50), 
  f_full_name VARCHAR(50), 
  f_gender VARCHAR(50), 
  f_department_name VARCHAR(255), 
  f_position_name VARCHAR(50), 
  f_working_nature VARCHAR(50), 
  f_id_number VARCHAR(50), 
  f_telephone VARCHAR(50), 
  f_attend_work_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_birthday TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_education VARCHAR(50), 
  f_major VARCHAR(50), 
  f_graduation_academy VARCHAR(50), 
  f_graduation_time TIMESTAMP(0) WITHOUT TIME ZONE, 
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
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE ext_employee IS '职员信息';
COMMENT ON COLUMN ext_employee.f_id IS '自然主键';
COMMENT ON COLUMN ext_employee.f_en_code IS '工号';
COMMENT ON COLUMN ext_employee.f_full_name IS '姓名';
COMMENT ON COLUMN ext_employee.f_gender IS '性别';
COMMENT ON COLUMN ext_employee.f_department_name IS '部门';
COMMENT ON COLUMN ext_employee.f_position_name IS '职位';
COMMENT ON COLUMN ext_employee.f_working_nature IS '用工性质';
COMMENT ON COLUMN ext_employee.f_id_number IS '身份证号';
COMMENT ON COLUMN ext_employee.f_telephone IS '联系电话';
COMMENT ON COLUMN ext_employee.f_attend_work_time IS '参加工作';
COMMENT ON COLUMN ext_employee.f_birthday IS '出生年月';
COMMENT ON COLUMN ext_employee.f_education IS '最高学历';
COMMENT ON COLUMN ext_employee.f_major IS '所学专业';
COMMENT ON COLUMN ext_employee.f_graduation_academy IS '毕业院校';
COMMENT ON COLUMN ext_employee.f_graduation_time IS '毕业时间';
COMMENT ON COLUMN ext_employee.f_description IS '描述或说明';
COMMENT ON COLUMN ext_employee.f_enabled_mark IS '有效标志(0-禁用，1-启用)';
COMMENT ON COLUMN ext_employee.f_sort_code IS '排序';
COMMENT ON COLUMN ext_employee.f_creator_time IS '创建时间';
COMMENT ON COLUMN ext_employee.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN ext_employee.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN ext_employee.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN ext_employee.f_delete_time IS '删除时间';
COMMENT ON COLUMN ext_employee.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN ext_employee.f_delete_mark IS '删除标志';
COMMENT ON COLUMN ext_employee.f_tenant_id IS '租户id';

CREATE TABLE ext_order (
  f_id VARCHAR(50) NOT NULL, 
  f_customer_id VARCHAR(50), 
  f_customer_name VARCHAR(50), 
  f_salesman_id VARCHAR(50), 
  f_salesman_name VARCHAR(50), 
  f_order_date TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_order_code VARCHAR(50), 
  f_transport_mode VARCHAR(50), 
  f_delivery_date TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_delivery_address TEXT, 
  f_payment_mode VARCHAR(50), 
  f_receivable_money DECIMAL(18, 2), 
  f_earnest_rate DECIMAL(18, 2), 
  f_prepay_earnest DECIMAL(18, 2), 
  f_current_state INTEGER, 
  f_file_json TEXT, 
  f_flow_id VARCHAR(50), 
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
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE ext_order IS '订单信息';
COMMENT ON COLUMN ext_order.f_id IS '自然主键';
COMMENT ON COLUMN ext_order.f_customer_id IS '客户Id';
COMMENT ON COLUMN ext_order.f_customer_name IS '客户名称';
COMMENT ON COLUMN ext_order.f_salesman_id IS '业务员Id';
COMMENT ON COLUMN ext_order.f_salesman_name IS '业务员';
COMMENT ON COLUMN ext_order.f_order_date IS '订单日期';
COMMENT ON COLUMN ext_order.f_order_code IS '订单编号';
COMMENT ON COLUMN ext_order.f_transport_mode IS '运输方式';
COMMENT ON COLUMN ext_order.f_delivery_date IS '发货日期';
COMMENT ON COLUMN ext_order.f_delivery_address IS '发货地址';
COMMENT ON COLUMN ext_order.f_payment_mode IS '付款方式';
COMMENT ON COLUMN ext_order.f_receivable_money IS '应收金额';
COMMENT ON COLUMN ext_order.f_earnest_rate IS '定金比率';
COMMENT ON COLUMN ext_order.f_prepay_earnest IS '预付定金';
COMMENT ON COLUMN ext_order.f_current_state IS '当前状态';
COMMENT ON COLUMN ext_order.f_file_json IS '附件信息';
COMMENT ON COLUMN ext_order.f_flow_id IS '引擎id';
COMMENT ON COLUMN ext_order.f_description IS '描述或说明';
COMMENT ON COLUMN ext_order.f_enabled_mark IS '有效标志(0-禁用，1-启用)';
COMMENT ON COLUMN ext_order.f_sort_code IS '排序';
COMMENT ON COLUMN ext_order.f_creator_time IS '创建时间';
COMMENT ON COLUMN ext_order.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN ext_order.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN ext_order.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN ext_order.f_delete_time IS '删除时间';
COMMENT ON COLUMN ext_order.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN ext_order.f_delete_mark IS '删除标志';
COMMENT ON COLUMN ext_order.f_tenant_id IS '租户id';

CREATE TABLE ext_order_2 (
  f_id VARCHAR(50) NOT NULL, 
  f_customer_id VARCHAR(50), 
  f_customer_name VARCHAR(50), 
  f_salesman_id VARCHAR(50), 
  f_salesman_name VARCHAR(50), 
  f_order_date TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_order_code VARCHAR(50), 
  f_transport_mode VARCHAR(50), 
  f_delivery_date TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_delivery_address TEXT, 
  f_payment_mode VARCHAR(50), 
  f_receivable_money DECIMAL(18, 2), 
  f_earnest_rate DECIMAL(18, 2), 
  f_prepay_earnest DECIMAL(18, 2), 
  f_current_state INTEGER, 
  f_file_json TEXT, 
  f_flow_id VARCHAR(50), 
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
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_flow_task_id VARCHAR(50), 
  f_inte_assistant INTEGER, 
  f_flow_state INTEGER,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE ext_order_2 IS '订单信息-在线';
COMMENT ON COLUMN ext_order_2.f_id IS '自然主键';
COMMENT ON COLUMN ext_order_2.f_customer_id IS '客户Id';
COMMENT ON COLUMN ext_order_2.f_customer_name IS '客户名称';
COMMENT ON COLUMN ext_order_2.f_salesman_id IS '业务员Id';
COMMENT ON COLUMN ext_order_2.f_salesman_name IS '业务员';
COMMENT ON COLUMN ext_order_2.f_order_date IS '订单日期';
COMMENT ON COLUMN ext_order_2.f_order_code IS '订单编号';
COMMENT ON COLUMN ext_order_2.f_transport_mode IS '运输方式';
COMMENT ON COLUMN ext_order_2.f_delivery_date IS '发货日期';
COMMENT ON COLUMN ext_order_2.f_delivery_address IS '发货地址';
COMMENT ON COLUMN ext_order_2.f_payment_mode IS '付款方式';
COMMENT ON COLUMN ext_order_2.f_receivable_money IS '应收金额';
COMMENT ON COLUMN ext_order_2.f_earnest_rate IS '定金比率';
COMMENT ON COLUMN ext_order_2.f_prepay_earnest IS '预付定金';
COMMENT ON COLUMN ext_order_2.f_current_state IS '当前状态';
COMMENT ON COLUMN ext_order_2.f_file_json IS '附件信息';
COMMENT ON COLUMN ext_order_2.f_flow_id IS '引擎id';
COMMENT ON COLUMN ext_order_2.f_description IS '描述或说明';
COMMENT ON COLUMN ext_order_2.f_enabled_mark IS '有效标志(0-禁用，1-启用)';
COMMENT ON COLUMN ext_order_2.f_sort_code IS '排序';
COMMENT ON COLUMN ext_order_2.f_creator_time IS '创建时间';
COMMENT ON COLUMN ext_order_2.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN ext_order_2.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN ext_order_2.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN ext_order_2.f_delete_time IS '删除时间';
COMMENT ON COLUMN ext_order_2.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN ext_order_2.f_delete_mark IS '删除标志';
COMMENT ON COLUMN ext_order_2.f_tenant_id IS '租户id';
COMMENT ON COLUMN ext_order_2.f_flow_task_id IS '流程任务主键';
COMMENT ON COLUMN ext_order_2.f_inte_assistant IS '集成助手数据标识';
COMMENT ON COLUMN ext_order_2.f_flow_state IS '流程任务状态';

CREATE TABLE ext_order_entry (
  f_id VARCHAR(50) NOT NULL, 
  f_order_id VARCHAR(50), 
  f_goods_id VARCHAR(50), 
  f_goods_code VARCHAR(50), 
  f_goods_name VARCHAR(50), 
  f_specifications VARCHAR(50), 
  f_unit VARCHAR(50), 
  f_qty DECIMAL(18, 2), 
  f_price DECIMAL(18, 2), 
  f_amount DECIMAL(18, 2), 
  f_discount DECIMAL(18, 2), 
  f_cess DECIMAL(18, 2), 
  f_actual_price DECIMAL(18, 2), 
  f_actual_amount DECIMAL(18, 2), 
  f_description VARCHAR(500), 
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
COMMENT ON TABLE ext_order_entry IS '订单明细';
COMMENT ON COLUMN ext_order_entry.f_id IS '自然主键';
COMMENT ON COLUMN ext_order_entry.f_order_id IS '订单主键';
COMMENT ON COLUMN ext_order_entry.f_goods_id IS '商品Id';
COMMENT ON COLUMN ext_order_entry.f_goods_code IS '商品编码';
COMMENT ON COLUMN ext_order_entry.f_goods_name IS '商品名称';
COMMENT ON COLUMN ext_order_entry.f_specifications IS '规格型号';
COMMENT ON COLUMN ext_order_entry.f_unit IS '单位';
COMMENT ON COLUMN ext_order_entry.f_qty IS '数量';
COMMENT ON COLUMN ext_order_entry.f_price IS '单价';
COMMENT ON COLUMN ext_order_entry.f_amount IS '金额';
COMMENT ON COLUMN ext_order_entry.f_discount IS '折扣%';
COMMENT ON COLUMN ext_order_entry.f_cess IS '税率%';
COMMENT ON COLUMN ext_order_entry.f_actual_price IS '实际单价';
COMMENT ON COLUMN ext_order_entry.f_actual_amount IS '实际金额';
COMMENT ON COLUMN ext_order_entry.f_description IS '描述或说明';
COMMENT ON COLUMN ext_order_entry.f_sort_code IS '排序';
COMMENT ON COLUMN ext_order_entry.f_creator_time IS '创建时间';
COMMENT ON COLUMN ext_order_entry.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN ext_order_entry.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN ext_order_entry.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN ext_order_entry.f_delete_time IS '删除时间';
COMMENT ON COLUMN ext_order_entry.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN ext_order_entry.f_delete_mark IS '删除标志';
COMMENT ON COLUMN ext_order_entry.f_tenant_id IS '租户id';

CREATE TABLE ext_order_entry_2 (
  f_id VARCHAR(50) NOT NULL, 
  f_order_id VARCHAR(50), 
  f_goods_id VARCHAR(50), 
  f_goods_code VARCHAR(50), 
  f_goods_name VARCHAR(50), 
  f_specifications VARCHAR(50), 
  f_unit VARCHAR(50), 
  f_qty DECIMAL(18, 2), 
  f_price DECIMAL(18, 2), 
  f_amount DECIMAL(18, 2), 
  f_discount DECIMAL(18, 2), 
  f_cess DECIMAL(18, 2), 
  f_actual_price DECIMAL(18, 2), 
  f_actual_amount DECIMAL(18, 2), 
  f_description VARCHAR(500), 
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
COMMENT ON TABLE ext_order_entry_2 IS '订单明细-在线';
COMMENT ON COLUMN ext_order_entry_2.f_id IS '自然主键';
COMMENT ON COLUMN ext_order_entry_2.f_order_id IS '订单主键';
COMMENT ON COLUMN ext_order_entry_2.f_goods_id IS '商品Id';
COMMENT ON COLUMN ext_order_entry_2.f_goods_code IS '商品编码';
COMMENT ON COLUMN ext_order_entry_2.f_goods_name IS '商品名称';
COMMENT ON COLUMN ext_order_entry_2.f_specifications IS '规格型号';
COMMENT ON COLUMN ext_order_entry_2.f_unit IS '单位';
COMMENT ON COLUMN ext_order_entry_2.f_qty IS '数量';
COMMENT ON COLUMN ext_order_entry_2.f_price IS '单价';
COMMENT ON COLUMN ext_order_entry_2.f_amount IS '金额';
COMMENT ON COLUMN ext_order_entry_2.f_discount IS '折扣%';
COMMENT ON COLUMN ext_order_entry_2.f_cess IS '税率%';
COMMENT ON COLUMN ext_order_entry_2.f_actual_price IS '实际单价';
COMMENT ON COLUMN ext_order_entry_2.f_actual_amount IS '实际金额';
COMMENT ON COLUMN ext_order_entry_2.f_description IS '描述或说明';
COMMENT ON COLUMN ext_order_entry_2.f_sort_code IS '排序';
COMMENT ON COLUMN ext_order_entry_2.f_creator_time IS '创建时间';
COMMENT ON COLUMN ext_order_entry_2.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN ext_order_entry_2.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN ext_order_entry_2.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN ext_order_entry_2.f_delete_time IS '删除时间';
COMMENT ON COLUMN ext_order_entry_2.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN ext_order_entry_2.f_delete_mark IS '删除标志';
COMMENT ON COLUMN ext_order_entry_2.f_tenant_id IS '租户id';

CREATE TABLE ext_order_receivable (
  f_id VARCHAR(50) NOT NULL, 
  f_order_id VARCHAR(50), 
  f_abstract VARCHAR(500), 
  f_receivable_date TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_receivable_rate DECIMAL(18, 2), 
  f_receivable_money DECIMAL(18, 2), 
  f_receivable_mode VARCHAR(50), 
  f_receivable_state INTEGER, 
  f_description VARCHAR(500), 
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
COMMENT ON TABLE ext_order_receivable IS '订单收款';
COMMENT ON COLUMN ext_order_receivable.f_id IS '自然主键';
COMMENT ON COLUMN ext_order_receivable.f_order_id IS '订单主键';
COMMENT ON COLUMN ext_order_receivable.f_abstract IS '收款摘要';
COMMENT ON COLUMN ext_order_receivable.f_receivable_date IS '收款日期';
COMMENT ON COLUMN ext_order_receivable.f_receivable_rate IS '收款比率';
COMMENT ON COLUMN ext_order_receivable.f_receivable_money IS '收款金额';
COMMENT ON COLUMN ext_order_receivable.f_receivable_mode IS '收款方式';
COMMENT ON COLUMN ext_order_receivable.f_receivable_state IS '收款状态';
COMMENT ON COLUMN ext_order_receivable.f_description IS '描述或说明';
COMMENT ON COLUMN ext_order_receivable.f_sort_code IS '排序';
COMMENT ON COLUMN ext_order_receivable.f_creator_time IS '创建时间';
COMMENT ON COLUMN ext_order_receivable.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN ext_order_receivable.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN ext_order_receivable.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN ext_order_receivable.f_delete_time IS '删除时间';
COMMENT ON COLUMN ext_order_receivable.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN ext_order_receivable.f_delete_mark IS '删除标志';
COMMENT ON COLUMN ext_order_receivable.f_tenant_id IS '租户id';

CREATE TABLE ext_order_receivable_2 (
  f_id VARCHAR(50) NOT NULL, 
  f_order_id VARCHAR(50), 
  f_abstract VARCHAR(500), 
  f_receivable_date TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_receivable_rate DECIMAL(18, 2), 
  f_receivable_money DECIMAL(18, 2), 
  f_receivable_mode VARCHAR(50), 
  f_receivable_state INTEGER, 
  f_description VARCHAR(500), 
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
COMMENT ON TABLE ext_order_receivable_2 IS '订单收款-在线';
COMMENT ON COLUMN ext_order_receivable_2.f_id IS '自然主键';
COMMENT ON COLUMN ext_order_receivable_2.f_order_id IS '订单主键';
COMMENT ON COLUMN ext_order_receivable_2.f_abstract IS '收款摘要';
COMMENT ON COLUMN ext_order_receivable_2.f_receivable_date IS '收款日期';
COMMENT ON COLUMN ext_order_receivable_2.f_receivable_rate IS '收款比率';
COMMENT ON COLUMN ext_order_receivable_2.f_receivable_money IS '收款金额';
COMMENT ON COLUMN ext_order_receivable_2.f_receivable_mode IS '收款方式';
COMMENT ON COLUMN ext_order_receivable_2.f_receivable_state IS '收款状态';
COMMENT ON COLUMN ext_order_receivable_2.f_description IS '描述或说明';
COMMENT ON COLUMN ext_order_receivable_2.f_sort_code IS '排序';
COMMENT ON COLUMN ext_order_receivable_2.f_creator_time IS '创建时间';
COMMENT ON COLUMN ext_order_receivable_2.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN ext_order_receivable_2.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN ext_order_receivable_2.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN ext_order_receivable_2.f_delete_time IS '删除时间';
COMMENT ON COLUMN ext_order_receivable_2.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN ext_order_receivable_2.f_delete_mark IS '删除标志';
COMMENT ON COLUMN ext_order_receivable_2.f_tenant_id IS '租户id';

CREATE TABLE ext_product (
  f_id VARCHAR(50) NOT NULL, 
  f_en_code VARCHAR(50), 
  f_type VARCHAR(50), 
  f_customer_id VARCHAR(50), 
  f_customer_name VARCHAR(50), 
  f_salesman_id VARCHAR(50), 
  f_salesman_name VARCHAR(50), 
  f_salesman_date TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_audit_name VARCHAR(50), 
  f_audit_date TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_audit_state INTEGER, 
  f_goods_warehouse VARCHAR(50), 
  f_goods_date TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_consignor VARCHAR(50), 
  f_goods_state INTEGER, 
  f_close_state INTEGER, 
  f_close_date TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_gathering_type VARCHAR(50), 
  f_business VARCHAR(50), 
  f_address VARCHAR(50), 
  f_contact_tel VARCHAR(50), 
  f_contact_name VARCHAR(50), 
  f_harvest_msg INTEGER, 
  f_harvest_warehouse VARCHAR(50), 
  f_issuing_name VARCHAR(50), 
  f_part_price DECIMAL(18, 2), 
  f_reduced_price DECIMAL(18, 2), 
  f_discount_price DECIMAL(18, 2), 
  f_description VARCHAR(500), 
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
COMMENT ON TABLE ext_product IS '销售订单';
COMMENT ON COLUMN ext_product.f_en_code IS '订单编号';
COMMENT ON COLUMN ext_product.f_type IS '客户类别';
COMMENT ON COLUMN ext_product.f_customer_id IS '客户id';
COMMENT ON COLUMN ext_product.f_customer_name IS '客户名称';
COMMENT ON COLUMN ext_product.f_salesman_id IS '制单人id';
COMMENT ON COLUMN ext_product.f_salesman_name IS '制单人名称';
COMMENT ON COLUMN ext_product.f_salesman_date IS '制单日期';
COMMENT ON COLUMN ext_product.f_audit_name IS '审核人';
COMMENT ON COLUMN ext_product.f_audit_date IS '审核日期';
COMMENT ON COLUMN ext_product.f_audit_state IS '审核状态';
COMMENT ON COLUMN ext_product.f_goods_warehouse IS '发货仓库';
COMMENT ON COLUMN ext_product.f_goods_date IS '发货通知时间';
COMMENT ON COLUMN ext_product.f_consignor IS '发货通知人';
COMMENT ON COLUMN ext_product.f_goods_state IS '发货通知';
COMMENT ON COLUMN ext_product.f_close_state IS '关闭状态';
COMMENT ON COLUMN ext_product.f_close_date IS '关闭日期';
COMMENT ON COLUMN ext_product.f_gathering_type IS '收款方式';
COMMENT ON COLUMN ext_product.f_business IS '业务员';
COMMENT ON COLUMN ext_product.f_address IS '送货地址';
COMMENT ON COLUMN ext_product.f_contact_tel IS '联系方式';
COMMENT ON COLUMN ext_product.f_contact_name IS '联系人';
COMMENT ON COLUMN ext_product.f_harvest_msg IS '收货消息';
COMMENT ON COLUMN ext_product.f_harvest_warehouse IS '收货仓库';
COMMENT ON COLUMN ext_product.f_issuing_name IS '代发客户';
COMMENT ON COLUMN ext_product.f_part_price IS '让利金额';
COMMENT ON COLUMN ext_product.f_reduced_price IS '优惠金额';
COMMENT ON COLUMN ext_product.f_discount_price IS '折后金额';
COMMENT ON COLUMN ext_product.f_description IS '描述或说明';
COMMENT ON COLUMN ext_product.f_sort_code IS '排序';
COMMENT ON COLUMN ext_product.f_creator_time IS '创建时间';
COMMENT ON COLUMN ext_product.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN ext_product.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN ext_product.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN ext_product.f_delete_time IS '删除时间';
COMMENT ON COLUMN ext_product.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN ext_product.f_delete_mark IS '删除标志';
COMMENT ON COLUMN ext_product.f_tenant_id IS '租户id';

CREATE TABLE ext_product_classify (
  f_id VARCHAR(50) NOT NULL, 
  f_parent_id VARCHAR(50), 
  f_full_name VARCHAR(50), 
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
COMMENT ON TABLE ext_product_classify IS '产品分类';
COMMENT ON COLUMN ext_product_classify.f_id IS '主键';
COMMENT ON COLUMN ext_product_classify.f_parent_id IS '上级';
COMMENT ON COLUMN ext_product_classify.f_full_name IS '名称';
COMMENT ON COLUMN ext_product_classify.f_sort_code IS '排序';
COMMENT ON COLUMN ext_product_classify.f_creator_time IS '创建时间';
COMMENT ON COLUMN ext_product_classify.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN ext_product_classify.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN ext_product_classify.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN ext_product_classify.f_delete_time IS '删除时间';
COMMENT ON COLUMN ext_product_classify.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN ext_product_classify.f_delete_mark IS '删除标志';
COMMENT ON COLUMN ext_product_classify.f_tenant_id IS '租户id';

CREATE TABLE ext_product_entry (
  f_id VARCHAR(50) NOT NULL, 
  f_product_id VARCHAR(50), 
  f_product_code VARCHAR(50), 
  f_product_name VARCHAR(50), 
  f_product_specification VARCHAR(50), 
  f_qty INTEGER, 
  f_command_type VARCHAR(50), 
  f_type VARCHAR(50), 
  f_money DECIMAL(18, 2), 
  f_util VARCHAR(50), 
  f_price DECIMAL(18, 2), 
  f_amount DECIMAL(18, 2), 
  f_activity VARCHAR(50), 
  f_description VARCHAR(500), 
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
COMMENT ON TABLE ext_product_entry IS '产品明细';
COMMENT ON COLUMN ext_product_entry.f_id IS '主键';
COMMENT ON COLUMN ext_product_entry.f_product_id IS '订单主键';
COMMENT ON COLUMN ext_product_entry.f_product_code IS '产品编号';
COMMENT ON COLUMN ext_product_entry.f_product_name IS '产品名称';
COMMENT ON COLUMN ext_product_entry.f_product_specification IS '产品规格';
COMMENT ON COLUMN ext_product_entry.f_qty IS '数量';
COMMENT ON COLUMN ext_product_entry.f_command_type IS '控制方式';
COMMENT ON COLUMN ext_product_entry.f_type IS '订货类型';
COMMENT ON COLUMN ext_product_entry.f_money IS '单价';
COMMENT ON COLUMN ext_product_entry.f_util IS '单位';
COMMENT ON COLUMN ext_product_entry.f_price IS '折后单价';
COMMENT ON COLUMN ext_product_entry.f_amount IS '金额';
COMMENT ON COLUMN ext_product_entry.f_activity IS '活动';
COMMENT ON COLUMN ext_product_entry.f_description IS '描述或说明';
COMMENT ON COLUMN ext_product_entry.f_sort_code IS '排序';
COMMENT ON COLUMN ext_product_entry.f_creator_time IS '创建时间';
COMMENT ON COLUMN ext_product_entry.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN ext_product_entry.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN ext_product_entry.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN ext_product_entry.f_delete_time IS '删除时间';
COMMENT ON COLUMN ext_product_entry.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN ext_product_entry.f_delete_mark IS '删除标志';
COMMENT ON COLUMN ext_product_entry.f_tenant_id IS '租户id';

CREATE TABLE ext_product_goods (
  f_id VARCHAR(50) NOT NULL, 
  f_classify_id VARCHAR(50), 
  f_en_code VARCHAR(50), 
  f_full_name VARCHAR(50), 
  f_type VARCHAR(50), 
  f_amount DECIMAL(18, 2), 
  f_money DECIMAL(18, 2), 
  f_product_specification VARCHAR(50), 
  f_qty INTEGER, 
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
COMMENT ON TABLE ext_product_goods IS '产品商品';
COMMENT ON COLUMN ext_product_goods.f_id IS '主键';
COMMENT ON COLUMN ext_product_goods.f_classify_id IS '分类主键';
COMMENT ON COLUMN ext_product_goods.f_en_code IS '产品编号';
COMMENT ON COLUMN ext_product_goods.f_full_name IS '产品名称';
COMMENT ON COLUMN ext_product_goods.f_type IS '产品分类';
COMMENT ON COLUMN ext_product_goods.f_amount IS '金额';
COMMENT ON COLUMN ext_product_goods.f_money IS '单价';
COMMENT ON COLUMN ext_product_goods.f_product_specification IS '产品规格';
COMMENT ON COLUMN ext_product_goods.f_qty IS '库存数';
COMMENT ON COLUMN ext_product_goods.f_sort_code IS '排序';
COMMENT ON COLUMN ext_product_goods.f_creator_time IS '创建时间';
COMMENT ON COLUMN ext_product_goods.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN ext_product_goods.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN ext_product_goods.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN ext_product_goods.f_delete_time IS '删除时间';
COMMENT ON COLUMN ext_product_goods.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN ext_product_goods.f_delete_mark IS '删除标志';
COMMENT ON COLUMN ext_product_goods.f_tenant_id IS '租户id';

CREATE TABLE ext_project_gantt (
  f_id VARCHAR(50) NOT NULL, 
  f_parent_id VARCHAR(50), 
  f_project_id VARCHAR(50), 
  f_type INTEGER, 
  f_en_code VARCHAR(50), 
  f_full_name VARCHAR(50), 
  f_time_limit DECIMAL(18), 
  f_sign VARCHAR(50), 
  f_sign_color VARCHAR(50), 
  f_start_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_end_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_schedule INTEGER, 
  f_manager_ids TEXT, 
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
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE ext_project_gantt IS '项目计划';
COMMENT ON COLUMN ext_project_gantt.f_id IS '自然主键';
COMMENT ON COLUMN ext_project_gantt.f_parent_id IS '项目上级';
COMMENT ON COLUMN ext_project_gantt.f_project_id IS '项目主键';
COMMENT ON COLUMN ext_project_gantt.f_type IS '项目类型';
COMMENT ON COLUMN ext_project_gantt.f_en_code IS '项目编号';
COMMENT ON COLUMN ext_project_gantt.f_full_name IS '项目名称';
COMMENT ON COLUMN ext_project_gantt.f_time_limit IS '项目工期';
COMMENT ON COLUMN ext_project_gantt.f_sign IS '项目标记';
COMMENT ON COLUMN ext_project_gantt.f_sign_color IS '标记颜色';
COMMENT ON COLUMN ext_project_gantt.f_start_time IS '开始时间';
COMMENT ON COLUMN ext_project_gantt.f_end_time IS '结束时间';
COMMENT ON COLUMN ext_project_gantt.f_schedule IS '当前进度';
COMMENT ON COLUMN ext_project_gantt.f_manager_ids IS '负责人';
COMMENT ON COLUMN ext_project_gantt.f_description IS '描述或说明';
COMMENT ON COLUMN ext_project_gantt.f_enabled_mark IS '有效标志(0-禁用，1-启用)';
COMMENT ON COLUMN ext_project_gantt.f_sort_code IS '排序';
COMMENT ON COLUMN ext_project_gantt.f_creator_time IS '创建时间';
COMMENT ON COLUMN ext_project_gantt.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN ext_project_gantt.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN ext_project_gantt.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN ext_project_gantt.f_delete_time IS '删除时间';
COMMENT ON COLUMN ext_project_gantt.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN ext_project_gantt.f_delete_mark IS '删除标志';
COMMENT ON COLUMN ext_project_gantt.f_tenant_id IS '租户id';

CREATE TABLE ext_table_example (
  f_id VARCHAR(50) NOT NULL, 
  f_interaction_date TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_project_code VARCHAR(50), 
  f_project_name VARCHAR(50), 
  f_principal VARCHAR(50), 
  f_jack_stands VARCHAR(50), 
  f_project_type VARCHAR(50), 
  f_project_phase VARCHAR(200), 
  f_customer_name VARCHAR(50), 
  f_cost_amount DECIMAL(18, 2), 
  f_tunes_amount DECIMAL(18, 2), 
  f_projected_income DECIMAL(18, 2), 
  f_registrant VARCHAR(50), 
  f_register_date TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_sign TEXT, 
  f_postil_json TEXT, 
  f_postil_count INTEGER, 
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
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE ext_table_example IS '表格示例数据';
COMMENT ON COLUMN ext_table_example.f_id IS '自然主键';
COMMENT ON COLUMN ext_table_example.f_interaction_date IS '交互日期';
COMMENT ON COLUMN ext_table_example.f_project_code IS '项目编码';
COMMENT ON COLUMN ext_table_example.f_project_name IS '项目名称';
COMMENT ON COLUMN ext_table_example.f_principal IS '负责人';
COMMENT ON COLUMN ext_table_example.f_jack_stands IS '立顶人';
COMMENT ON COLUMN ext_table_example.f_project_type IS '项目类型';
COMMENT ON COLUMN ext_table_example.f_project_phase IS '项目阶段';
COMMENT ON COLUMN ext_table_example.f_customer_name IS '客户名称';
COMMENT ON COLUMN ext_table_example.f_cost_amount IS '费用金额';
COMMENT ON COLUMN ext_table_example.f_tunes_amount IS '已用金额';
COMMENT ON COLUMN ext_table_example.f_projected_income IS '预计收入';
COMMENT ON COLUMN ext_table_example.f_registrant IS '登记人';
COMMENT ON COLUMN ext_table_example.f_register_date IS '登记时间';
COMMENT ON COLUMN ext_table_example.f_sign IS '标记';
COMMENT ON COLUMN ext_table_example.f_postil_json IS '批注列表Json';
COMMENT ON COLUMN ext_table_example.f_postil_count IS '批注总数';
COMMENT ON COLUMN ext_table_example.f_description IS '描述或说明';
COMMENT ON COLUMN ext_table_example.f_enabled_mark IS '有效标志(0-禁用，1-启用)';
COMMENT ON COLUMN ext_table_example.f_sort_code IS '排序';
COMMENT ON COLUMN ext_table_example.f_creator_time IS '创建时间';
COMMENT ON COLUMN ext_table_example.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN ext_table_example.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN ext_table_example.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN ext_table_example.f_delete_time IS '删除时间';
COMMENT ON COLUMN ext_table_example.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN ext_table_example.f_delete_mark IS '删除标志';
COMMENT ON COLUMN ext_table_example.f_tenant_id IS '租户id';

CREATE TABLE ext_work_log (
  f_id VARCHAR(50) NOT NULL, 
  f_title VARCHAR(50), 
  f_today_content VARCHAR(2000), 
  f_tomorrow_content VARCHAR(2000), 
  f_question VARCHAR(2000), 
  f_to_user_id TEXT, 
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
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE ext_work_log IS '工作日志';
COMMENT ON COLUMN ext_work_log.f_title IS '日志标题';
COMMENT ON COLUMN ext_work_log.f_today_content IS '今天内容';
COMMENT ON COLUMN ext_work_log.f_tomorrow_content IS '明天内容';
COMMENT ON COLUMN ext_work_log.f_question IS '遇到问题';
COMMENT ON COLUMN ext_work_log.f_to_user_id IS '发送给谁';
COMMENT ON COLUMN ext_work_log.f_description IS '描述';
COMMENT ON COLUMN ext_work_log.f_sort_code IS '排序';
COMMENT ON COLUMN ext_work_log.f_enabled_mark IS '有效标志';
COMMENT ON COLUMN ext_work_log.f_creator_time IS '创建时间';
COMMENT ON COLUMN ext_work_log.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN ext_work_log.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN ext_work_log.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN ext_work_log.f_delete_mark IS '删除标志';
COMMENT ON COLUMN ext_work_log.f_delete_time IS '删除时间';
COMMENT ON COLUMN ext_work_log.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN ext_work_log.f_tenant_id IS '租户id';

CREATE TABLE ext_work_log_share (
  f_id VARCHAR(50) NOT NULL, 
  f_work_log_id VARCHAR(50), 
  f_share_user_id VARCHAR(50), 
  f_share_time TIMESTAMP(0) WITHOUT TIME ZONE, 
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
COMMENT ON TABLE ext_work_log_share IS '工作日志分享';
COMMENT ON COLUMN ext_work_log_share.f_id IS '自然主键';
COMMENT ON COLUMN ext_work_log_share.f_work_log_id IS '日志主键';
COMMENT ON COLUMN ext_work_log_share.f_share_user_id IS '共享人员';
COMMENT ON COLUMN ext_work_log_share.f_share_time IS '共享时间';
COMMENT ON COLUMN ext_work_log_share.f_sort_code IS '排序';
COMMENT ON COLUMN ext_work_log_share.f_creator_time IS '创建时间';
COMMENT ON COLUMN ext_work_log_share.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN ext_work_log_share.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN ext_work_log_share.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN ext_work_log_share.f_delete_time IS '删除时间';
COMMENT ON COLUMN ext_work_log_share.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN ext_work_log_share.f_delete_mark IS '删除标志';
COMMENT ON COLUMN ext_work_log_share.f_tenant_id IS '租户id';

CREATE TABLE mt293714178051447621 (
  cominputfield115 VARCHAR(255), 
  cominputfield103 VARCHAR(255), 
  datefield102 TIMESTAMP(0) WITHOUT TIME ZONE, 
  selectfield111 VARCHAR(255), 
  cominputfield110 VARCHAR(255), 
  cominputfield104 VARCHAR(255), 
  cominputfield112 VARCHAR(255), 
  cominputfield113 VARCHAR(255), 
  numinputfield116 DECIMAL(10), 
  f_id VARCHAR(50) NOT NULL, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_flow_id VARCHAR(50), 
  f_flow_task_id VARCHAR(50), 
  f_inte_assistant INTEGER, 
  f_flow_state INTEGER,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE mt293714178051447621 IS '主表';
COMMENT ON COLUMN mt293714178051447621.cominputfield115 IS '编号';
COMMENT ON COLUMN mt293714178051447621.cominputfield103 IS '姓名';
COMMENT ON COLUMN mt293714178051447621.datefield102 IS '报名时间';
COMMENT ON COLUMN mt293714178051447621.selectfield111 IS '性别';
COMMENT ON COLUMN mt293714178051447621.cominputfield110 IS '年纪';
COMMENT ON COLUMN mt293714178051447621.cominputfield104 IS '联系电话';
COMMENT ON COLUMN mt293714178051447621.cominputfield112 IS '籍贯';
COMMENT ON COLUMN mt293714178051447621.cominputfield113 IS '家庭地址';
COMMENT ON COLUMN mt293714178051447621.numinputfield116 IS '报名费用';
COMMENT ON COLUMN mt293714178051447621.f_id IS '主键';
COMMENT ON COLUMN mt293714178051447621.f_tenant_id IS '租户id';
COMMENT ON COLUMN mt293714178051447621.f_flow_id IS '流程id';
COMMENT ON COLUMN mt293714178051447621.f_flow_task_id IS '流程任务主键';
COMMENT ON COLUMN mt293714178051447621.f_inte_assistant IS '集成助手数据标识';
COMMENT ON COLUMN mt293714178051447621.f_flow_state IS '流程任务状态';

CREATE TABLE mt293732572561709893 (
  billrulefield119 VARCHAR(255), 
  cominputfield102 VARCHAR(255), 
  cominputfield103 VARCHAR(255), 
  cominputfield104 VARCHAR(255), 
  cominputfield105 VARCHAR(255), 
  cominputfield106 VARCHAR(255), 
  cominputfield107 VARCHAR(255), 
  radiofield108 VARCHAR(255), 
  radiofield109 VARCHAR(255), 
  cominputfield110 VARCHAR(255), 
  cominputfield111 VARCHAR(255), 
  cominputfield112 VARCHAR(255), 
  cominputfield113 VARCHAR(255), 
  datefield114 TIMESTAMP(0) WITHOUT TIME ZONE, 
  cominputfield115 VARCHAR(255), 
  cominputfield116 VARCHAR(255), 
  f_id VARCHAR(50) NOT NULL, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_flow_id VARCHAR(50), 
  f_flow_task_id VARCHAR(50), 
  f_inte_assistant INTEGER, 
  f_flow_state INTEGER,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE mt293732572561709893 IS '主表';
COMMENT ON COLUMN mt293732572561709893.billrulefield119 IS '编号';
COMMENT ON COLUMN mt293732572561709893.cominputfield102 IS '购药人';
COMMENT ON COLUMN mt293732572561709893.cominputfield103 IS '药品名称';
COMMENT ON COLUMN mt293732572561709893.cominputfield104 IS '身份证号';
COMMENT ON COLUMN mt293732572561709893.cominputfield105 IS '现住址';
COMMENT ON COLUMN mt293732572561709893.cominputfield106 IS '所属街道社区';
COMMENT ON COLUMN mt293732572561709893.cominputfield107 IS '电话';
COMMENT ON COLUMN mt293732572561709893.radiofield108 IS '是否有重点地区旅居史';
COMMENT ON COLUMN mt293732572561709893.radiofield109 IS '症状描述（是否发热、咳嗽）';
COMMENT ON COLUMN mt293732572561709893.cominputfield110 IS '工作单位';
COMMENT ON COLUMN mt293732572561709893.cominputfield111 IS '症状';
COMMENT ON COLUMN mt293732572561709893.cominputfield112 IS '营业员';
COMMENT ON COLUMN mt293732572561709893.cominputfield113 IS '联系人电话';
COMMENT ON COLUMN mt293732572561709893.datefield114 IS '销售时间';
COMMENT ON COLUMN mt293732572561709893.cominputfield115 IS '药房名称';
COMMENT ON COLUMN mt293732572561709893.cominputfield116 IS '许可证';
COMMENT ON COLUMN mt293732572561709893.f_id IS '主键';
COMMENT ON COLUMN mt293732572561709893.f_tenant_id IS '租户id';
COMMENT ON COLUMN mt293732572561709893.f_flow_id IS '流程id';
COMMENT ON COLUMN mt293732572561709893.f_flow_task_id IS '流程任务主键';
COMMENT ON COLUMN mt293732572561709893.f_inte_assistant IS '集成助手数据标识';
COMMENT ON COLUMN mt293732572561709893.f_flow_state IS '流程任务状态';

CREATE TABLE mt293737725377420101 (
  billrulefield110 VARCHAR(255), 
  cominputfield101 VARCHAR(255), 
  cominputfield102 VARCHAR(255), 
  uploadfzfield109 TEXT, 
  datefield105 TIMESTAMP(0) WITHOUT TIME ZONE, 
  cominputfield106 VARCHAR(255), 
  cominputfield107 VARCHAR(255), 
  selectfield108 VARCHAR(255), 
  f_id VARCHAR(50) NOT NULL, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_flow_id VARCHAR(50), 
  f_flow_task_id VARCHAR(50), 
  f_inte_assistant INTEGER, 
  f_flow_state INTEGER,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE mt293737725377420101 IS '主表';
COMMENT ON COLUMN mt293737725377420101.billrulefield110 IS '编号';
COMMENT ON COLUMN mt293737725377420101.cominputfield101 IS '姓名';
COMMENT ON COLUMN mt293737725377420101.cominputfield102 IS '身份证号/护照';
COMMENT ON COLUMN mt293737725377420101.uploadfzfield109 IS '身份证';
COMMENT ON COLUMN mt293737725377420101.datefield105 IS '核酸检测时间';
COMMENT ON COLUMN mt293737725377420101.cominputfield106 IS '联系方式（手机或座机）';
COMMENT ON COLUMN mt293737725377420101.cominputfield107 IS '家庭住址';
COMMENT ON COLUMN mt293737725377420101.selectfield108 IS '所在社区';
COMMENT ON COLUMN mt293737725377420101.f_id IS '主键';
COMMENT ON COLUMN mt293737725377420101.f_tenant_id IS '租户id';
COMMENT ON COLUMN mt293737725377420101.f_flow_id IS '流程id';
COMMENT ON COLUMN mt293737725377420101.f_flow_task_id IS '流程任务主键';
COMMENT ON COLUMN mt293737725377420101.f_inte_assistant IS '集成助手数据标识';
COMMENT ON COLUMN mt293737725377420101.f_flow_state IS '流程任务状态';

CREATE TABLE mt293740367726025541 (
  billrulefield101 VARCHAR(255), 
  selectfield102 VARCHAR(255), 
  cominputfield116 VARCHAR(255), 
  selectfield115 VARCHAR(255), 
  numinputfield105 DECIMAL(10), 
  numinputfield106 DECIMAL(10), 
  uploadimgfield107 TEXT, 
  textareafield108 VARCHAR(255), 
  createuserfield110 VARCHAR(255), 
  createtimefield111 TIMESTAMP(0) WITHOUT TIME ZONE, 
  modifytimefield113 TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_id VARCHAR(50) NOT NULL, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_flow_id VARCHAR(50), 
  f_flow_task_id VARCHAR(50), 
  f_inte_assistant INTEGER, 
  f_flow_state INTEGER,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE mt293740367726025541 IS '主表';
COMMENT ON COLUMN mt293740367726025541.billrulefield101 IS '产品编码';
COMMENT ON COLUMN mt293740367726025541.selectfield102 IS '产品分类';
COMMENT ON COLUMN mt293740367726025541.cominputfield116 IS '产品名称';
COMMENT ON COLUMN mt293740367726025541.selectfield115 IS '产品型号';
COMMENT ON COLUMN mt293740367726025541.numinputfield105 IS '采购单价';
COMMENT ON COLUMN mt293740367726025541.numinputfield106 IS '销售单价';
COMMENT ON COLUMN mt293740367726025541.uploadimgfield107 IS '产品图片';
COMMENT ON COLUMN mt293740367726025541.textareafield108 IS '产品描述';
COMMENT ON COLUMN mt293740367726025541.createuserfield110 IS '提交人';
COMMENT ON COLUMN mt293740367726025541.createtimefield111 IS '创建时间';
COMMENT ON COLUMN mt293740367726025541.modifytimefield113 IS '修改时间';
COMMENT ON COLUMN mt293740367726025541.f_id IS '主键';
COMMENT ON COLUMN mt293740367726025541.f_tenant_id IS '租户id';
COMMENT ON COLUMN mt293740367726025541.f_flow_id IS '流程id';
COMMENT ON COLUMN mt293740367726025541.f_flow_task_id IS '流程任务主键';
COMMENT ON COLUMN mt293740367726025541.f_inte_assistant IS '集成助手数据标识';
COMMENT ON COLUMN mt293740367726025541.f_flow_state IS '流程任务状态';

CREATE TABLE mt293756710756064069 (
  billrulefield102 VARCHAR(255), 
  userselectfield103 VARCHAR(255), 
  datefield108 TIMESTAMP(0) WITHOUT TIME ZONE, 
  datefield104 TIMESTAMP(0) WITHOUT TIME ZONE, 
  datefield105 TIMESTAMP(0) WITHOUT TIME ZONE, 
  textareafield107 VARCHAR(255), 
  f_id VARCHAR(50) NOT NULL, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_flow_id VARCHAR(50), 
  f_flow_task_id VARCHAR(50), 
  f_inte_assistant INTEGER, 
  f_flow_state INTEGER,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE mt293756710756064069 IS '主表';
COMMENT ON COLUMN mt293756710756064069.billrulefield102 IS '编号';
COMMENT ON COLUMN mt293756710756064069.userselectfield103 IS '申请人';
COMMENT ON COLUMN mt293756710756064069.datefield108 IS '申请时间';
COMMENT ON COLUMN mt293756710756064069.datefield104 IS '用车时间';
COMMENT ON COLUMN mt293756710756064069.datefield105 IS '归还时间';
COMMENT ON COLUMN mt293756710756064069.textareafield107 IS '申请备注';
COMMENT ON COLUMN mt293756710756064069.f_id IS '主键';
COMMENT ON COLUMN mt293756710756064069.f_tenant_id IS '租户id';
COMMENT ON COLUMN mt293756710756064069.f_flow_id IS '流程id';
COMMENT ON COLUMN mt293756710756064069.f_flow_task_id IS '流程任务主键';
COMMENT ON COLUMN mt293756710756064069.f_inte_assistant IS '集成助手数据标识';
COMMENT ON COLUMN mt293756710756064069.f_flow_state IS '流程任务状态';

CREATE TABLE mt294012196562705413 (
  cominputfield102 VARCHAR(255), 
  radiofield103 VARCHAR(255), 
  numinputfield113 DECIMAL(10), 
  cominputfield104 VARCHAR(255), 
  cominputfield105 VARCHAR(255), 
  uploadfzfield106 TEXT, 
  textareafield115 VARCHAR(255), 
  cominputfield107 VARCHAR(255), 
  cominputfield108 VARCHAR(255), 
  cominputfield109 VARCHAR(255), 
  cominputfield110 VARCHAR(255), 
  selectfield112 VARCHAR(255), 
  f_id VARCHAR(50) NOT NULL, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_flow_id VARCHAR(50), 
  f_inte_assistant INTEGER, 
  f_flow_task_id VARCHAR(50), 
  f_flow_state INTEGER,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE mt294012196562705413 IS '主表';
COMMENT ON COLUMN mt294012196562705413.cominputfield102 IS '姓名';
COMMENT ON COLUMN mt294012196562705413.radiofield103 IS '性别';
COMMENT ON COLUMN mt294012196562705413.numinputfield113 IS '年纪';
COMMENT ON COLUMN mt294012196562705413.cominputfield104 IS '联系电话';
COMMENT ON COLUMN mt294012196562705413.cominputfield105 IS '邮箱';
COMMENT ON COLUMN mt294012196562705413.uploadfzfield106 IS '简历附件';
COMMENT ON COLUMN mt294012196562705413.textareafield115 IS '家庭地址';
COMMENT ON COLUMN mt294012196562705413.cominputfield107 IS '身份证号';
COMMENT ON COLUMN mt294012196562705413.cominputfield108 IS '出生日期';
COMMENT ON COLUMN mt294012196562705413.cominputfield109 IS '毕业院校';
COMMENT ON COLUMN mt294012196562705413.cominputfield110 IS '专业名称';
COMMENT ON COLUMN mt294012196562705413.selectfield112 IS '最高学历';
COMMENT ON COLUMN mt294012196562705413.f_id IS '主键';
COMMENT ON COLUMN mt294012196562705413.f_tenant_id IS '租户id';
COMMENT ON COLUMN mt294012196562705413.f_flow_id IS '流程id';
COMMENT ON COLUMN mt294012196562705413.f_inte_assistant IS '集成助手数据标识';
COMMENT ON COLUMN mt294012196562705413.f_flow_task_id IS '流程任务主键';
COMMENT ON COLUMN mt294012196562705413.f_flow_state IS '流程任务状态';

CREATE TABLE mt294022926196317189 (
  cominputfield101 VARCHAR(255), 
  radiofield102 VARCHAR(255), 
  selectfield103 VARCHAR(255), 
  cominputfield104 VARCHAR(255), 
  selectfield105 VARCHAR(255), 
  selectfield106 VARCHAR(255), 
  cominputfield107 VARCHAR(255), 
  cominputfield108 VARCHAR(255), 
  cominputfield109 VARCHAR(255), 
  textareafield110 VARCHAR(255), 
  addressfield111 TEXT, 
  cominputfield153 VARCHAR(255), 
  cominputfield114 VARCHAR(255), 
  cominputfield117 VARCHAR(255), 
  selectfield119 VARCHAR(255), 
  selectfield120 VARCHAR(255), 
  selectfield121 VARCHAR(255), 
  selectfield122 VARCHAR(255), 
  cominputfield123 VARCHAR(255), 
  datefield125 TIMESTAMP(0) WITHOUT TIME ZONE, 
  selectfield126 VARCHAR(255), 
  textareafield127 VARCHAR(255), 
  cominputfield128 VARCHAR(255), 
  cominputfield129 VARCHAR(255), 
  cominputfield130 VARCHAR(255), 
  datefield131 TIMESTAMP(0) WITHOUT TIME ZONE, 
  cominputfield132 VARCHAR(255), 
  cominputfield133 VARCHAR(255), 
  selectfield134 VARCHAR(255), 
  datefield135 TIMESTAMP(0) WITHOUT TIME ZONE, 
  addressfield138 TEXT, 
  cominputfield139 VARCHAR(255), 
  cominputfield140 VARCHAR(255), 
  cominputfield141 VARCHAR(255), 
  selectfield142 VARCHAR(255), 
  datefield143 TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_id VARCHAR(50) NOT NULL, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_flow_id VARCHAR(50), 
  f_inte_assistant INTEGER, 
  f_flow_task_id VARCHAR(50), 
  f_flow_state INTEGER,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE mt294022926196317189 IS '主表';
COMMENT ON COLUMN mt294022926196317189.cominputfield101 IS '姓名';
COMMENT ON COLUMN mt294022926196317189.radiofield102 IS '性别';
COMMENT ON COLUMN mt294022926196317189.selectfield103 IS '送诊';
COMMENT ON COLUMN mt294022926196317189.cominputfield104 IS '送诊地址';
COMMENT ON COLUMN mt294022926196317189.selectfield105 IS '发热';
COMMENT ON COLUMN mt294022926196317189.selectfield106 IS '证件类型';
COMMENT ON COLUMN mt294022926196317189.cominputfield107 IS '证件号';
COMMENT ON COLUMN mt294022926196317189.cominputfield108 IS '联系方式';
COMMENT ON COLUMN mt294022926196317189.cominputfield109 IS '人员状态';
COMMENT ON COLUMN mt294022926196317189.textareafield110 IS '人员状态备注';
COMMENT ON COLUMN mt294022926196317189.addressfield111 IS '区县';
COMMENT ON COLUMN mt294022926196317189.cominputfield153 IS '街道';
COMMENT ON COLUMN mt294022926196317189.cominputfield114 IS '社区';
COMMENT ON COLUMN mt294022926196317189.cominputfield117 IS '具体地址';
COMMENT ON COLUMN mt294022926196317189.selectfield119 IS '管控状态';
COMMENT ON COLUMN mt294022926196317189.selectfield120 IS '管控隔离类型';
COMMENT ON COLUMN mt294022926196317189.selectfield121 IS '人员类型（一级）';
COMMENT ON COLUMN mt294022926196317189.selectfield122 IS '人员类型（二级）';
COMMENT ON COLUMN mt294022926196317189.cominputfield123 IS '密接相关人';
COMMENT ON COLUMN mt294022926196317189.datefield125 IS '返回时间';
COMMENT ON COLUMN mt294022926196317189.selectfield126 IS '交通方式';
COMMENT ON COLUMN mt294022926196317189.textareafield127 IS '返回后活动路径';
COMMENT ON COLUMN mt294022926196317189.cominputfield128 IS '返回经过地';
COMMENT ON COLUMN mt294022926196317189.cominputfield129 IS '同行人员';
COMMENT ON COLUMN mt294022926196317189.cominputfield130 IS '接触人员';
COMMENT ON COLUMN mt294022926196317189.datefield131 IS '填写时间';
COMMENT ON COLUMN mt294022926196317189.cominputfield132 IS '机构名称';
COMMENT ON COLUMN mt294022926196317189.cominputfield133 IS '机构编号';
COMMENT ON COLUMN mt294022926196317189.selectfield134 IS '社区/农村';
COMMENT ON COLUMN mt294022926196317189.datefield135 IS '离开日期';
COMMENT ON COLUMN mt294022926196317189.addressfield138 IS '返回前前出发地';
COMMENT ON COLUMN mt294022926196317189.cominputfield139 IS '核酸检测';
COMMENT ON COLUMN mt294022926196317189.cominputfield140 IS '第一次检测结果';
COMMENT ON COLUMN mt294022926196317189.cominputfield141 IS '第二次检测结果';
COMMENT ON COLUMN mt294022926196317189.selectfield142 IS '是否才去信息化管控';
COMMENT ON COLUMN mt294022926196317189.datefield143 IS '本次管控日期';
COMMENT ON COLUMN mt294022926196317189.f_id IS '主键';
COMMENT ON COLUMN mt294022926196317189.f_tenant_id IS '租户id';
COMMENT ON COLUMN mt294022926196317189.f_flow_id IS '流程id';
COMMENT ON COLUMN mt294022926196317189.f_inte_assistant IS '集成助手数据标识';
COMMENT ON COLUMN mt294022926196317189.f_flow_task_id IS '流程任务主键';
COMMENT ON COLUMN mt294022926196317189.f_flow_state IS '流程任务状态';

CREATE TABLE mt294027801932110853 (
  cominputfield101 VARCHAR(255), 
  cominputfield102 VARCHAR(255), 
  currorganizefield103 VARCHAR(255), 
  numinputfield104 DECIMAL(10), 
  numinputfield105 DECIMAL(10), 
  numinputfield106 DECIMAL(10), 
  numinputfield107 DECIMAL(10), 
  numinputfield108 DECIMAL(10), 
  numinputfield109 DECIMAL(10), 
  numinputfield110 DECIMAL(10), 
  numinputfield111 DECIMAL(10), 
  numinputfield112 DECIMAL(10), 
  numinputfield113 DECIMAL(10), 
  numinputfield114 DECIMAL(10), 
  numinputfield115 DECIMAL(10), 
  numinputfield116 DECIMAL(10), 
  numinputfield117 DECIMAL(10), 
  numinputfield118 DECIMAL(10), 
  numinputfield119 DECIMAL(10), 
  numinputfield120 DECIMAL(10), 
  numinputfield121 DECIMAL(10), 
  textareafield122 VARCHAR(255), 
  f_id VARCHAR(50) NOT NULL, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_flow_id VARCHAR(50), 
  f_inte_assistant INTEGER, 
  f_flow_task_id VARCHAR(50), 
  f_flow_state INTEGER,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE mt294027801932110853 IS '主表';
COMMENT ON COLUMN mt294027801932110853.cominputfield101 IS '姓名';
COMMENT ON COLUMN mt294027801932110853.cominputfield102 IS '工号';
COMMENT ON COLUMN mt294027801932110853.currorganizefield103 IS '部门';
COMMENT ON COLUMN mt294027801932110853.numinputfield104 IS '基本工资';
COMMENT ON COLUMN mt294027801932110853.numinputfield105 IS '岗位工资';
COMMENT ON COLUMN mt294027801932110853.numinputfield106 IS '补贴金额';
COMMENT ON COLUMN mt294027801932110853.numinputfield107 IS '绩效/每月';
COMMENT ON COLUMN mt294027801932110853.numinputfield108 IS '迟到早退扣款';
COMMENT ON COLUMN mt294027801932110853.numinputfield109 IS '病假扣款';
COMMENT ON COLUMN mt294027801932110853.numinputfield110 IS '事假扣款';
COMMENT ON COLUMN mt294027801932110853.numinputfield111 IS '旷工扣款';
COMMENT ON COLUMN mt294027801932110853.numinputfield112 IS '应发工资';
COMMENT ON COLUMN mt294027801932110853.numinputfield113 IS '个人养老保险';
COMMENT ON COLUMN mt294027801932110853.numinputfield114 IS '个人医疗保险';
COMMENT ON COLUMN mt294027801932110853.numinputfield115 IS '个人事业险';
COMMENT ON COLUMN mt294027801932110853.numinputfield116 IS '个人大病险';
COMMENT ON COLUMN mt294027801932110853.numinputfield117 IS '个人公积金';
COMMENT ON COLUMN mt294027801932110853.numinputfield118 IS '累计收入';
COMMENT ON COLUMN mt294027801932110853.numinputfield119 IS '累计扣减个税';
COMMENT ON COLUMN mt294027801932110853.numinputfield120 IS '累计应纳税所得额';
COMMENT ON COLUMN mt294027801932110853.numinputfield121 IS '本期个税';
COMMENT ON COLUMN mt294027801932110853.textareafield122 IS '备注';
COMMENT ON COLUMN mt294027801932110853.f_id IS '主键';
COMMENT ON COLUMN mt294027801932110853.f_tenant_id IS '租户id';
COMMENT ON COLUMN mt294027801932110853.f_flow_id IS '流程id';
COMMENT ON COLUMN mt294027801932110853.f_inte_assistant IS '集成助手数据标识';
COMMENT ON COLUMN mt294027801932110853.f_flow_task_id IS '流程任务主键';
COMMENT ON COLUMN mt294027801932110853.f_flow_state IS '流程任务状态';

CREATE TABLE mt294031961024928773 (
  selectfield101 VARCHAR(255), 
  userselectfield102 VARCHAR(255), 
  cominputfield118 VARCHAR(255), 
  depselectfield105 VARCHAR(255), 
  f_id VARCHAR(50) NOT NULL, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_flow_id VARCHAR(50), 
  f_flow_task_id VARCHAR(50), 
  f_inte_assistant INTEGER, 
  f_flow_state INTEGER,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE mt294031961024928773 IS '主表';
COMMENT ON COLUMN mt294031961024928773.selectfield101 IS '评估周期';
COMMENT ON COLUMN mt294031961024928773.userselectfield102 IS '评估人';
COMMENT ON COLUMN mt294031961024928773.cominputfield118 IS '工号';
COMMENT ON COLUMN mt294031961024928773.depselectfield105 IS '部门';
COMMENT ON COLUMN mt294031961024928773.f_id IS '主键';
COMMENT ON COLUMN mt294031961024928773.f_tenant_id IS '租户id';
COMMENT ON COLUMN mt294031961024928773.f_flow_id IS '流程id';
COMMENT ON COLUMN mt294031961024928773.f_flow_task_id IS '流程任务主键';
COMMENT ON COLUMN mt294031961024928773.f_inte_assistant IS '集成助手数据标识';
COMMENT ON COLUMN mt294031961024928773.f_flow_state IS '流程任务状态';

CREATE TABLE mt294037561750363141 (
  cominputfield101 VARCHAR(255), 
  cominputfield102 VARCHAR(255), 
  cominputfield103 VARCHAR(255), 
  userselectfield104 VARCHAR(255), 
  cominputfield105 VARCHAR(255), 
  createuserfield126 VARCHAR(255), 
  createtimefield123 TIMESTAMP(0) WITHOUT TIME ZONE, 
  modifytimefield127 TIMESTAMP(0) WITHOUT TIME ZONE, 
  uploadimgfield106 TEXT, 
  f_id VARCHAR(50) NOT NULL, 
  f_version INTEGER, 
  f_flowtaskid VARCHAR(50), 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_flow_id VARCHAR(50), 
  f_flow_task_id VARCHAR(50), 
  f_inte_assistant INTEGER, 
  f_flow_state INTEGER,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE mt294037561750363141 IS '主表';
COMMENT ON COLUMN mt294037561750363141.cominputfield101 IS '设备名称';
COMMENT ON COLUMN mt294037561750363141.cominputfield102 IS '设备编号';
COMMENT ON COLUMN mt294037561750363141.cominputfield103 IS '所在位置';
COMMENT ON COLUMN mt294037561750363141.userselectfield104 IS '责任人';
COMMENT ON COLUMN mt294037561750363141.cominputfield105 IS '联系方式';
COMMENT ON COLUMN mt294037561750363141.createuserfield126 IS '提交人';
COMMENT ON COLUMN mt294037561750363141.createtimefield123 IS '创建时间';
COMMENT ON COLUMN mt294037561750363141.modifytimefield127 IS '修改时间';
COMMENT ON COLUMN mt294037561750363141.uploadimgfield106 IS '设备图片';
COMMENT ON COLUMN mt294037561750363141.f_id IS '主键';
COMMENT ON COLUMN mt294037561750363141.f_version IS '乐观锁';
COMMENT ON COLUMN mt294037561750363141.f_flowtaskid IS '流程任务主键';
COMMENT ON COLUMN mt294037561750363141.f_tenant_id IS '租户id';
COMMENT ON COLUMN mt294037561750363141.f_flow_id IS '流程id';
COMMENT ON COLUMN mt294037561750363141.f_flow_task_id IS '流程任务主键';
COMMENT ON COLUMN mt294037561750363141.f_inte_assistant IS '集成助手数据标识';
COMMENT ON COLUMN mt294037561750363141.f_flow_state IS '流程任务状态';

CREATE TABLE mt294090217118276613 (
  selectfield102 VARCHAR(255), 
  selectfield103 VARCHAR(255), 
  datefield104 TIMESTAMP(0) WITHOUT TIME ZONE, 
  datefield105 TIMESTAMP(0) WITHOUT TIME ZONE, 
  cominputfield106 VARCHAR(255), 
  cominputfield107 VARCHAR(255), 
  selectfield108 VARCHAR(255), 
  cominputfield109 VARCHAR(255), 
  cominputfield110 VARCHAR(255), 
  cominputfield111 VARCHAR(255), 
  cominputfield112 VARCHAR(255), 
  datefield129 TIMESTAMP(0) WITHOUT TIME ZONE, 
  cominputfield113 VARCHAR(255), 
  userselectfield125 VARCHAR(255), 
  selectfield124 VARCHAR(255), 
  textareafield114 VARCHAR(255), 
  textareafield115 VARCHAR(255), 
  textareafield126 VARCHAR(255), 
  cominputfield130 VARCHAR(255), 
  datefield131 TIMESTAMP(0) WITHOUT TIME ZONE, 
  selectfield127 VARCHAR(255), 
  selectfield128 VARCHAR(255), 
  selectfield121 VARCHAR(255), 
  selectfield122 VARCHAR(255), 
  uploadfzfield123 TEXT, 
  f_id VARCHAR(50) NOT NULL, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_flowid VARCHAR(50), 
  f_flow_task_id VARCHAR(50), 
  f_flow_id VARCHAR(50), 
  f_inte_assistant INTEGER, 
  f_flow_state INTEGER,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE mt294090217118276613 IS '主表';
COMMENT ON COLUMN mt294090217118276613.selectfield102 IS '上报部门';
COMMENT ON COLUMN mt294090217118276613.selectfield103 IS '药剂科分部门';
COMMENT ON COLUMN mt294090217118276613.datefield104 IS '上报时间';
COMMENT ON COLUMN mt294090217118276613.datefield105 IS '差错时间';
COMMENT ON COLUMN mt294090217118276613.cominputfield106 IS '病历/门诊号';
COMMENT ON COLUMN mt294090217118276613.cominputfield107 IS '患者姓名';
COMMENT ON COLUMN mt294090217118276613.selectfield108 IS '性别';
COMMENT ON COLUMN mt294090217118276613.cominputfield109 IS '年龄';
COMMENT ON COLUMN mt294090217118276613.cominputfield110 IS '诊断';
COMMENT ON COLUMN mt294090217118276613.cominputfield111 IS '发现人员';
COMMENT ON COLUMN mt294090217118276613.cominputfield112 IS '差错人员';
COMMENT ON COLUMN mt294090217118276613.datefield129 IS '发生日期';
COMMENT ON COLUMN mt294090217118276613.cominputfield113 IS '药品名称';
COMMENT ON COLUMN mt294090217118276613.userselectfield125 IS '当前处理人';
COMMENT ON COLUMN mt294090217118276613.selectfield124 IS '流程状态';
COMMENT ON COLUMN mt294090217118276613.textareafield114 IS '差错详情';
COMMENT ON COLUMN mt294090217118276613.textareafield115 IS '建议改进措施';
COMMENT ON COLUMN mt294090217118276613.textareafield126 IS '处理结果';
COMMENT ON COLUMN mt294090217118276613.cominputfield130 IS '来文号';
COMMENT ON COLUMN mt294090217118276613.datefield131 IS '来文日期';
COMMENT ON COLUMN mt294090217118276613.selectfield127 IS '环节';
COMMENT ON COLUMN mt294090217118276613.selectfield128 IS '原因';
COMMENT ON COLUMN mt294090217118276613.selectfield121 IS '事件等级';
COMMENT ON COLUMN mt294090217118276613.selectfield122 IS '事件级别';
COMMENT ON COLUMN mt294090217118276613.uploadfzfield123 IS '附件';
COMMENT ON COLUMN mt294090217118276613.f_id IS '主键';
COMMENT ON COLUMN mt294090217118276613.f_tenant_id IS '租户id';
COMMENT ON COLUMN mt294090217118276613.f_flowid IS '流程id';
COMMENT ON COLUMN mt294090217118276613.f_flow_task_id IS '流程任务主键';
COMMENT ON COLUMN mt294090217118276613.f_flow_id IS '流程id';
COMMENT ON COLUMN mt294090217118276613.f_inte_assistant IS '集成助手数据标识';
COMMENT ON COLUMN mt294090217118276613.f_flow_state IS '流程任务状态';

CREATE TABLE mt294099237023526085 (
  userselectfield101 VARCHAR(255), 
  f_id VARCHAR(50) NOT NULL, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE mt294099237023526085 IS '主表';
COMMENT ON COLUMN mt294099237023526085.userselectfield101 IS '用户选择';
COMMENT ON COLUMN mt294099237023526085.f_id IS '主键';
COMMENT ON COLUMN mt294099237023526085.f_tenant_id IS '租户id';

CREATE TABLE mt294099893327272965 (
  userselectfield102 VARCHAR(255), 
  currorganizefield103 VARCHAR(255), 
  datefield104 TIMESTAMP(0) WITHOUT TIME ZONE, 
  datefield105 TIMESTAMP(0) WITHOUT TIME ZONE, 
  datefield106 TIMESTAMP(0) WITHOUT TIME ZONE, 
  createuserfield112 VARCHAR(255), 
  createtimefield113 TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_id VARCHAR(50) NOT NULL, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_flowid VARCHAR(50), 
  f_flow_task_id VARCHAR(50), 
  f_flow_id VARCHAR(50), 
  f_inte_assistant INTEGER, 
  f_flow_state INTEGER,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE mt294099893327272965 IS '主表';
COMMENT ON COLUMN mt294099893327272965.userselectfield102 IS '出差申请人';
COMMENT ON COLUMN mt294099893327272965.currorganizefield103 IS '所属部门';
COMMENT ON COLUMN mt294099893327272965.datefield104 IS '申请日期';
COMMENT ON COLUMN mt294099893327272965.datefield105 IS '出差日期';
COMMENT ON COLUMN mt294099893327272965.datefield106 IS '归来日期';
COMMENT ON COLUMN mt294099893327272965.createuserfield112 IS '申请人';
COMMENT ON COLUMN mt294099893327272965.createtimefield113 IS '申请时间';
COMMENT ON COLUMN mt294099893327272965.f_id IS '主键';
COMMENT ON COLUMN mt294099893327272965.f_tenant_id IS '租户id';
COMMENT ON COLUMN mt294099893327272965.f_flowid IS '流程id';
COMMENT ON COLUMN mt294099893327272965.f_flow_task_id IS '流程任务主键';
COMMENT ON COLUMN mt294099893327272965.f_flow_id IS '流程id';
COMMENT ON COLUMN mt294099893327272965.f_inte_assistant IS '集成助手数据标识';
COMMENT ON COLUMN mt294099893327272965.f_flow_state IS '流程任务状态';

CREATE TABLE mt294104577349819397 (
  depselectfield102 VARCHAR(255), 
  datefield103 TIMESTAMP(0) WITHOUT TIME ZONE, 
  datefield104 TIMESTAMP(0) WITHOUT TIME ZONE, 
  datefield105 TIMESTAMP(0) WITHOUT TIME ZONE, 
  numinputfield107 DECIMAL(10), 
  cominputfield108 VARCHAR(255), 
  textareafield109 VARCHAR(255), 
  createuserfield110 VARCHAR(255), 
  createtimefield111 TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_id VARCHAR(50) NOT NULL, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE mt294104577349819397 IS '主表';
COMMENT ON COLUMN mt294104577349819397.depselectfield102 IS '部门';
COMMENT ON COLUMN mt294104577349819397.datefield103 IS '当前时间';
COMMENT ON COLUMN mt294104577349819397.datefield104 IS '预算年份';
COMMENT ON COLUMN mt294104577349819397.datefield105 IS '预算月份';
COMMENT ON COLUMN mt294104577349819397.numinputfield107 IS '预算金额';
COMMENT ON COLUMN mt294104577349819397.cominputfield108 IS '金额大写';
COMMENT ON COLUMN mt294104577349819397.textareafield109 IS '备注';
COMMENT ON COLUMN mt294104577349819397.createuserfield110 IS '申请人';
COMMENT ON COLUMN mt294104577349819397.createtimefield111 IS '申请时间';
COMMENT ON COLUMN mt294104577349819397.f_id IS '主键';
COMMENT ON COLUMN mt294104577349819397.f_tenant_id IS '租户id';

CREATE TABLE mt294376098702073541 (
  billrulefield101 VARCHAR(255), 
  cominputfield102 VARCHAR(255), 
  cominputfield103 VARCHAR(255), 
  textareafield104 VARCHAR(255), 
  f_id VARCHAR(50) NOT NULL, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_flow_id VARCHAR(50), 
  f_flow_task_id VARCHAR(50), 
  f_inte_assistant INTEGER, 
  f_flow_state INTEGER,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE mt294376098702073541 IS '主表';
COMMENT ON COLUMN mt294376098702073541.billrulefield101 IS '内部订单号';
COMMENT ON COLUMN mt294376098702073541.cominputfield102 IS '客户名称';
COMMENT ON COLUMN mt294376098702073541.cominputfield103 IS '联系电话';
COMMENT ON COLUMN mt294376098702073541.textareafield104 IS '详细地址';
COMMENT ON COLUMN mt294376098702073541.f_id IS '主键';
COMMENT ON COLUMN mt294376098702073541.f_tenant_id IS '租户id';
COMMENT ON COLUMN mt294376098702073541.f_flow_id IS '流程id';
COMMENT ON COLUMN mt294376098702073541.f_flow_task_id IS '流程任务主键';
COMMENT ON COLUMN mt294376098702073541.f_inte_assistant IS '集成助手数据标识';
COMMENT ON COLUMN mt294376098702073541.f_flow_state IS '流程任务状态';

CREATE TABLE mt294382866144468677 (
  billrulefield102 VARCHAR(255), 
  cominputfield104 VARCHAR(255), 
  selectfield105 VARCHAR(255), 
  depselectfield106 VARCHAR(255), 
  cominputfield108 VARCHAR(255), 
  userselectfield109 VARCHAR(255), 
  uploadfzfield119 TEXT, 
  f_id VARCHAR(50) NOT NULL, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_flowid VARCHAR(50), 
  f_flow_id VARCHAR(50), 
  f_inte_assistant INTEGER, 
  f_flow_task_id VARCHAR(50), 
  f_flow_state INTEGER,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE mt294382866144468677 IS '主表';
COMMENT ON COLUMN mt294382866144468677.billrulefield102 IS '订单号';
COMMENT ON COLUMN mt294382866144468677.cominputfield104 IS '供应商';
COMMENT ON COLUMN mt294382866144468677.selectfield105 IS '仓库';
COMMENT ON COLUMN mt294382866144468677.depselectfield106 IS '采购部门';
COMMENT ON COLUMN mt294382866144468677.cominputfield108 IS '部门代号';
COMMENT ON COLUMN mt294382866144468677.userselectfield109 IS '业务负责人';
COMMENT ON COLUMN mt294382866144468677.uploadfzfield119 IS '发票上传';
COMMENT ON COLUMN mt294382866144468677.f_id IS '主键';
COMMENT ON COLUMN mt294382866144468677.f_tenant_id IS '租户id';
COMMENT ON COLUMN mt294382866144468677.f_flowid IS '流程id';
COMMENT ON COLUMN mt294382866144468677.f_flow_id IS '流程id';
COMMENT ON COLUMN mt294382866144468677.f_inte_assistant IS '集成助手数据标识';
COMMENT ON COLUMN mt294382866144468677.f_flow_task_id IS '流程任务主键';
COMMENT ON COLUMN mt294382866144468677.f_flow_state IS '流程任务状态';

CREATE TABLE mt382811547782648325 (
  cominputfield101 VARCHAR(255), 
  textareafield102 VARCHAR(255), 
  numinputfield103 DECIMAL(65), 
  f_flowid VARCHAR(255), 
  f_version INTEGER, 
  f_flowtaskid VARCHAR(255), 
  f_id VARCHAR(50) NOT NULL, 
  f_flow_id VARCHAR(50), 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_inte_assistant INTEGER, 
  f_flow_task_id VARCHAR(50), 
  f_flow_state INTEGER,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE mt382811547782648325 IS '0111流程表单-主表';
COMMENT ON COLUMN mt382811547782648325.cominputfield101 IS '单行输入';
COMMENT ON COLUMN mt382811547782648325.textareafield102 IS '多行输入';
COMMENT ON COLUMN mt382811547782648325.numinputfield103 IS '数字输入';
COMMENT ON COLUMN mt382811547782648325.f_flowid IS '流程引擎id';
COMMENT ON COLUMN mt382811547782648325.f_version IS '乐观锁';
COMMENT ON COLUMN mt382811547782648325.f_flowtaskid IS '流程任务主键';
COMMENT ON COLUMN mt382811547782648325.f_id IS '主键';
COMMENT ON COLUMN mt382811547782648325.f_flow_id IS '流程id';
COMMENT ON COLUMN mt382811547782648325.f_tenant_id IS '租户id';
COMMENT ON COLUMN mt382811547782648325.f_inte_assistant IS '集成助手数据标识';
COMMENT ON COLUMN mt382811547782648325.f_flow_task_id IS '流程任务主键';
COMMENT ON COLUMN mt382811547782648325.f_flow_state IS '流程任务状态';

CREATE TABLE mt385453315686752389 (
  depselectfield102 VARCHAR(255), 
  datefield103 TIMESTAMP(0) WITHOUT TIME ZONE, 
  datefield104 TIMESTAMP(0) WITHOUT TIME ZONE, 
  datefield105 TIMESTAMP(0) WITHOUT TIME ZONE, 
  numinputfield107 DECIMAL(65), 
  cominputfield108 VARCHAR(255), 
  textareafield109 VARCHAR(255), 
  createuserfield110 VARCHAR(255), 
  createtimefield111 TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_flowid VARCHAR(50), 
  f_version BIGINT, 
  f_flowtaskid VARCHAR(50), 
  f_id VARCHAR(50) NOT NULL, 
  f_flow_id VARCHAR(50), 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_flow_task_id VARCHAR(50), 
  f_inte_assistant INTEGER, 
  f_flow_state INTEGER,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE mt385453315686752389 IS '预算管理-主表';
COMMENT ON COLUMN mt385453315686752389.depselectfield102 IS '部门';
COMMENT ON COLUMN mt385453315686752389.datefield103 IS '当前时间';
COMMENT ON COLUMN mt385453315686752389.datefield104 IS '预算年份';
COMMENT ON COLUMN mt385453315686752389.datefield105 IS '预算月份';
COMMENT ON COLUMN mt385453315686752389.numinputfield107 IS '预算金额';
COMMENT ON COLUMN mt385453315686752389.cominputfield108 IS '金额大写';
COMMENT ON COLUMN mt385453315686752389.textareafield109 IS '备注';
COMMENT ON COLUMN mt385453315686752389.createuserfield110 IS '申请人';
COMMENT ON COLUMN mt385453315686752389.createtimefield111 IS '申请时间';
COMMENT ON COLUMN mt385453315686752389.f_flowid IS '流程id';
COMMENT ON COLUMN mt385453315686752389.f_version IS '乐观锁';
COMMENT ON COLUMN mt385453315686752389.f_flowtaskid IS '流程任务主键';
COMMENT ON COLUMN mt385453315686752389.f_id IS '主键';
COMMENT ON COLUMN mt385453315686752389.f_flow_id IS '流程id';
COMMENT ON COLUMN mt385453315686752389.f_tenant_id IS '租户id';
COMMENT ON COLUMN mt385453315686752389.f_flow_task_id IS '流程任务Id';
COMMENT ON COLUMN mt385453315686752389.f_inte_assistant IS '集成助手数据标识';
COMMENT ON COLUMN mt385453315686752389.f_flow_state IS '流程任务状态';

CREATE TABLE mt395179351563312389 (
  pid VARCHAR(255), 
  nametest VARCHAR(255), 
  encode VARCHAR(255), 
  f_flowid VARCHAR(50), 
  f_version INTEGER, 
  f_flowtaskid VARCHAR(50), 
  f_id VARCHAR(50) NOT NULL, 
  f_flow_id VARCHAR(50), 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_flow_task_id VARCHAR(50), 
  f_inte_assistant INTEGER, 
  f_flow_state INTEGER,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE mt395179351563312389 IS '列表树形表格-主表';
COMMENT ON COLUMN mt395179351563312389.pid IS '上级';
COMMENT ON COLUMN mt395179351563312389.nametest IS '名称';
COMMENT ON COLUMN mt395179351563312389.encode IS '编号';
COMMENT ON COLUMN mt395179351563312389.f_flowid IS '流程id';
COMMENT ON COLUMN mt395179351563312389.f_version IS '乐观锁';
COMMENT ON COLUMN mt395179351563312389.f_flowtaskid IS '流程任务主键';
COMMENT ON COLUMN mt395179351563312389.f_id IS '主键';
COMMENT ON COLUMN mt395179351563312389.f_flow_id IS '流程id';
COMMENT ON COLUMN mt395179351563312389.f_tenant_id IS '租户id';
COMMENT ON COLUMN mt395179351563312389.f_flow_task_id IS '流程任务主键';
COMMENT ON COLUMN mt395179351563312389.f_inte_assistant IS '集成助手数据标识';
COMMENT ON COLUMN mt395179351563312389.f_flow_state IS '流程任务状态';

CREATE TABLE mt395899725691230469 (
  cominputfield102 VARCHAR(255), 
  cominputfield103 VARCHAR(255), 
  cominputfield106 VARCHAR(255), 
  selectfield121 VARCHAR(255), 
  uploadfzfield107 TEXT, 
  uploadfzfield108 TEXT, 
  cominputfield118 VARCHAR(255), 
  cominputfield117 VARCHAR(255), 
  cominputfield119 VARCHAR(255), 
  cominputfield120 VARCHAR(255), 
  cominputfield122 VARCHAR(255), 
  cominputfield123 VARCHAR(255), 
  treeselectfield126 VARCHAR(255), 
  f_flowid VARCHAR(50), 
  f_version INTEGER, 
  f_flowtaskid VARCHAR(50), 
  f_id VARCHAR(50) NOT NULL, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE mt395899725691230469 IS '3.4.6新增功能汇总示例-主表';
COMMENT ON COLUMN mt395899725691230469.cominputfield102 IS '设计表单名称显示';
COMMENT ON COLUMN mt395899725691230469.cominputfield103 IS '控件类型中文名';
COMMENT ON COLUMN mt395899725691230469.cominputfield106 IS 'css示例添加';
COMMENT ON COLUMN mt395899725691230469.selectfield121 IS '添加多个快捷入口';
COMMENT ON COLUMN mt395899725691230469.uploadfzfield107 IS '支持自定义路径和分用户存储';
COMMENT ON COLUMN mt395899725691230469.uploadfzfield108 IS '支持文件类型多选';
COMMENT ON COLUMN mt395899725691230469.cominputfield118 IS '打印模板多选';
COMMENT ON COLUMN mt395899725691230469.cominputfield117 IS '数据条件过滤';
COMMENT ON COLUMN mt395899725691230469.cominputfield119 IS '批量打印/下载';
COMMENT ON COLUMN mt395899725691230469.cominputfield120 IS '自定义按钮调整';
COMMENT ON COLUMN mt395899725691230469.cominputfield122 IS '保存并新增';
COMMENT ON COLUMN mt395899725691230469.cominputfield123 IS '支持控件多选查询';
COMMENT ON COLUMN mt395899725691230469.treeselectfield126 IS '列表树形表格';
COMMENT ON COLUMN mt395899725691230469.f_flowid IS '流程id';
COMMENT ON COLUMN mt395899725691230469.f_version IS '乐观锁';
COMMENT ON COLUMN mt395899725691230469.f_flowtaskid IS '流程任务主键';
COMMENT ON COLUMN mt395899725691230469.f_id IS '主键';
COMMENT ON COLUMN mt395899725691230469.f_tenant_id IS '租户id';

CREATE TABLE mt395964134161651973 (
  relationformfield101 VARCHAR(255), 
  popupselectfield104 VARCHAR(255), 
  f_flowid VARCHAR(50), 
  f_version INTEGER, 
  f_flowtaskid VARCHAR(50), 
  f_id VARCHAR(50) NOT NULL, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE mt395964134161651973 IS '列表数据链接查看详情页-主表';
COMMENT ON COLUMN mt395964134161651973.relationformfield101 IS '产品名称';
COMMENT ON COLUMN mt395964134161651973.popupselectfield104 IS '人员名称';
COMMENT ON COLUMN mt395964134161651973.f_flowid IS '流程id';
COMMENT ON COLUMN mt395964134161651973.f_version IS '乐观锁';
COMMENT ON COLUMN mt395964134161651973.f_flowtaskid IS '流程任务主键';
COMMENT ON COLUMN mt395964134161651973.f_id IS '主键';
COMMENT ON COLUMN mt395964134161651973.f_tenant_id IS '租户id';

CREATE TABLE mt400655094485373381 (
  cominputfield101 VARCHAR(255), 
  f_flowid VARCHAR(50), 
  f_version INTEGER, 
  f_flowtaskid VARCHAR(50), 
  f_id VARCHAR(50) NOT NULL, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE mt400655094485373381 IS 'cccccc-主表';
COMMENT ON COLUMN mt400655094485373381.cominputfield101 IS '单行输入';
COMMENT ON COLUMN mt400655094485373381.f_flowid IS '流程id';
COMMENT ON COLUMN mt400655094485373381.f_version IS '乐观锁';
COMMENT ON COLUMN mt400655094485373381.f_flowtaskid IS '流程任务主键';
COMMENT ON COLUMN mt400655094485373381.f_id IS '主键';
COMMENT ON COLUMN mt400655094485373381.f_tenant_id IS '租户id';

CREATE TABLE mt420589912199274117 (
  selectfield101 VARCHAR(255), 
  selectfield102 VARCHAR(255), 
  selectfield103 VARCHAR(255), 
  f_flowid VARCHAR(50), 
  f_version INTEGER, 
  f_flowtaskid VARCHAR(50), 
  f_id VARCHAR(50) NOT NULL, 
  f_flow_id VARCHAR(50), 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_flow_task_id VARCHAR(50), 
  f_inte_assistant INTEGER, 
  f_flow_state INTEGER,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE mt420589912199274117 IS '行政区划联动-主表';
COMMENT ON COLUMN mt420589912199274117.selectfield101 IS '省';
COMMENT ON COLUMN mt420589912199274117.selectfield102 IS '市';
COMMENT ON COLUMN mt420589912199274117.selectfield103 IS '区';
COMMENT ON COLUMN mt420589912199274117.f_flowid IS '流程id';
COMMENT ON COLUMN mt420589912199274117.f_version IS '乐观锁';
COMMENT ON COLUMN mt420589912199274117.f_flowtaskid IS '流程任务主键';
COMMENT ON COLUMN mt420589912199274117.f_id IS '主键';
COMMENT ON COLUMN mt420589912199274117.f_flow_id IS '流程id';
COMMENT ON COLUMN mt420589912199274117.f_tenant_id IS '租户id';
COMMENT ON COLUMN mt420589912199274117.f_flow_task_id IS '流程任务主键';
COMMENT ON COLUMN mt420589912199274117.f_inte_assistant IS '集成助手数据标识';
COMMENT ON COLUMN mt420589912199274117.f_flow_state IS '流程任务状态';

CREATE TABLE mt456990191458975685 (
  f_id VARCHAR(50) NOT NULL, 
  inputfield101 VARCHAR(500), 
  textareafield102 VARCHAR(500), 
  inputnumberfield103 VARCHAR(500), 
  switchfield104 VARCHAR(500), 
  radiofield105 VARCHAR(500), 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE mt456990191458975685 IS 'Test08041';
COMMENT ON COLUMN mt456990191458975685.f_id IS '主键';
COMMENT ON COLUMN mt456990191458975685.inputfield101 IS '单行输入';
COMMENT ON COLUMN mt456990191458975685.textareafield102 IS '多行输入';
COMMENT ON COLUMN mt456990191458975685.inputnumberfield103 IS '数字输入';
COMMENT ON COLUMN mt456990191458975685.switchfield104 IS '开关';
COMMENT ON COLUMN mt456990191458975685.radiofield105 IS '单选框组';
COMMENT ON COLUMN mt456990191458975685.f_tenant_id IS '租户id';

CREATE TABLE mt469496947087047173 (
  inputfield101 VARCHAR(255), 
  inputnumberfield102 DECIMAL(38, 15), 
  datepickerfield111 TIMESTAMP(0) WITHOUT TIME ZONE, 
  selectfield106 VARCHAR(255), 
  textareafield107 VARCHAR(255), 
  f_flow_id VARCHAR(50), 
  f_version INTEGER, 
  f_flow_task_id VARCHAR(50), 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_id VARCHAR(50) NOT NULL, 
  f_inte_assistant INTEGER, 
  f_flow_state INTEGER,
   PRIMARY KEY (f_tenant_id, f_id)
);
COMMENT ON TABLE mt469496947087047173 IS '复杂表头示例-主表';
COMMENT ON COLUMN mt469496947087047173.inputfield101 IS '客户名称';
COMMENT ON COLUMN mt469496947087047173.inputnumberfield102 IS '金额';
COMMENT ON COLUMN mt469496947087047173.datepickerfield111 IS '日期';
COMMENT ON COLUMN mt469496947087047173.selectfield106 IS '方式字典';
COMMENT ON COLUMN mt469496947087047173.textareafield107 IS '备注';
COMMENT ON COLUMN mt469496947087047173.f_flow_id IS '流程id';
COMMENT ON COLUMN mt469496947087047173.f_version IS '乐观锁';
COMMENT ON COLUMN mt469496947087047173.f_flow_task_id IS '流程任务主键';
COMMENT ON COLUMN mt469496947087047173.f_tenant_id IS '租户id';
COMMENT ON COLUMN mt469496947087047173.f_id IS '主键';
COMMENT ON COLUMN mt469496947087047173.f_inte_assistant IS '集成助手数据标识';
COMMENT ON COLUMN mt469496947087047173.f_flow_state IS '流程任务状态';

CREATE TABLE mt469499339534825989 (
  inputfield112 VARCHAR(255), 
  organizeselectfield105 VARCHAR(255), 
  depselectfield107 VARCHAR(255), 
  posselectfield108 VARCHAR(255), 
  groupselectfield111 VARCHAR(255), 
  userselectfield109 VARCHAR(255), 
  usersselectfield110 VARCHAR(255), 
  f_flow_id VARCHAR(50), 
  f_version INTEGER, 
  f_flow_task_id VARCHAR(50), 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_id VARCHAR(50) NOT NULL, 
  f_inte_assistant INTEGER, 
  f_flow_state INTEGER,
   PRIMARY KEY (f_tenant_id, f_id)
);
COMMENT ON TABLE mt469499339534825989 IS '高级控件和默认查询-主表';
COMMENT ON COLUMN mt469499339534825989.inputfield112 IS '姓名';
COMMENT ON COLUMN mt469499339534825989.organizeselectfield105 IS '组织选择';
COMMENT ON COLUMN mt469499339534825989.depselectfield107 IS '部门选择';
COMMENT ON COLUMN mt469499339534825989.posselectfield108 IS '岗位选择';
COMMENT ON COLUMN mt469499339534825989.groupselectfield111 IS '分组选择';
COMMENT ON COLUMN mt469499339534825989.userselectfield109 IS '用户选择';
COMMENT ON COLUMN mt469499339534825989.usersselectfield110 IS '用户组件';
COMMENT ON COLUMN mt469499339534825989.f_flow_id IS '流程id';
COMMENT ON COLUMN mt469499339534825989.f_version IS '乐观锁';
COMMENT ON COLUMN mt469499339534825989.f_flow_task_id IS '流程任务主键';
COMMENT ON COLUMN mt469499339534825989.f_tenant_id IS '租户id';
COMMENT ON COLUMN mt469499339534825989.f_id IS '主键';
COMMENT ON COLUMN mt469499339534825989.f_inte_assistant IS '集成助手数据标识';
COMMENT ON COLUMN mt469499339534825989.f_flow_state IS '流程任务状态';

CREATE TABLE mt469502670336489989 (
  inputfield104 VARCHAR(255), 
  radiofield106 VARCHAR(255), 
  radiofield101 VARCHAR(255), 
  checkboxfield102 VARCHAR(255), 
  selectfield103 VARCHAR(255), 
  cascaderfield107 VARCHAR(255), 
  treeselectfield108 VARCHAR(255), 
  popuptableselectfield109 VARCHAR(255), 
  autocompletefield111 VARCHAR(255), 
  popupselectfield110 VARCHAR(255), 
  f_flow_id VARCHAR(50), 
  f_version INTEGER, 
  f_flow_task_id VARCHAR(50), 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_id VARCHAR(50) NOT NULL, 
  f_inte_assistant INTEGER, 
  f_flow_state INTEGER,
   PRIMARY KEY (f_tenant_id, f_id)
);
COMMENT ON TABLE mt469502670336489989 IS '数据接口字段示例-主表';
COMMENT ON COLUMN mt469502670336489989.inputfield104 IS '姓名';
COMMENT ON COLUMN mt469502670336489989.radiofield106 IS '性别';
COMMENT ON COLUMN mt469502670336489989.radiofield101 IS '单选框组';
COMMENT ON COLUMN mt469502670336489989.checkboxfield102 IS '多选框组';
COMMENT ON COLUMN mt469502670336489989.selectfield103 IS '下拉选择';
COMMENT ON COLUMN mt469502670336489989.cascaderfield107 IS '级联选择';
COMMENT ON COLUMN mt469502670336489989.treeselectfield108 IS '树形';
COMMENT ON COLUMN mt469502670336489989.popuptableselectfield109 IS '下拉表格真分页';
COMMENT ON COLUMN mt469502670336489989.autocompletefield111 IS '下拉补全';
COMMENT ON COLUMN mt469502670336489989.popupselectfield110 IS '弹窗选择';
COMMENT ON COLUMN mt469502670336489989.f_flow_id IS '流程id';
COMMENT ON COLUMN mt469502670336489989.f_version IS '乐观锁';
COMMENT ON COLUMN mt469502670336489989.f_flow_task_id IS '流程任务主键';
COMMENT ON COLUMN mt469502670336489989.f_tenant_id IS '租户id';
COMMENT ON COLUMN mt469502670336489989.f_id IS '主键';
COMMENT ON COLUMN mt469502670336489989.f_inte_assistant IS '集成助手数据标识';
COMMENT ON COLUMN mt469502670336489989.f_flow_state IS '流程任务状态';

CREATE TABLE mt470888132380721605 (
  uploadimgfield142 TEXT, 
  uploadimgfield143 TEXT, 
  uploadimgfield144 TEXT, 
  uploadimgfield145 TEXT, 
  uploadimgfield147 TEXT, 
  uploadimgfield146 TEXT, 
  uploadimgfield148 TEXT, 
  uploadimgfield178 TEXT, 
  uploadimgfield181 TEXT, 
  uploadimgfield149 TEXT, 
  uploadimgfield150 TEXT, 
  uploadimgfield151 TEXT, 
  uploadimgfield152 TEXT, 
  uploadimgfield153 TEXT, 
  uploadimgfield154 TEXT, 
  uploadimgfield155 TEXT, 
  uploadimgfield156 TEXT, 
  uploadimgfield158 TEXT, 
  uploadimgfield161 TEXT, 
  uploadimgfield162 TEXT, 
  uploadimgfield164 TEXT, 
  uploadimgfield165 TEXT, 
  uploadimgfield166 TEXT, 
  uploadimgfield167 TEXT, 
  uploadimgfield168 TEXT, 
  uploadimgfield169 TEXT, 
  uploadimgfield170 TEXT, 
  uploadimgfield171 TEXT, 
  uploadimgfield172 TEXT, 
  uploadimgfield173 TEXT, 
  f_flow_id VARCHAR(50), 
  f_version INTEGER, 
  f_flow_task_id VARCHAR(50), 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_id VARCHAR(50) NOT NULL, 
  uploadimgfield157 TEXT, 
  uploadimgfield11 VARCHAR(50), 
  uploadimgfield12 TEXT,
   PRIMARY KEY (f_tenant_id, f_id)
);
COMMENT ON TABLE mt470888132380721605 IS '3.5.0更新功能-主表';
COMMENT ON COLUMN mt470888132380721605.uploadimgfield142 IS '图片上传';
COMMENT ON COLUMN mt470888132380721605.uploadimgfield143 IS '图片上传';
COMMENT ON COLUMN mt470888132380721605.uploadimgfield144 IS '图片上传';
COMMENT ON COLUMN mt470888132380721605.uploadimgfield145 IS '图片上传';
COMMENT ON COLUMN mt470888132380721605.uploadimgfield147 IS '图片上传';
COMMENT ON COLUMN mt470888132380721605.uploadimgfield146 IS '图片上传';
COMMENT ON COLUMN mt470888132380721605.uploadimgfield148 IS '图片上传';
COMMENT ON COLUMN mt470888132380721605.uploadimgfield178 IS '图片上传';
COMMENT ON COLUMN mt470888132380721605.uploadimgfield181 IS '图片上传';
COMMENT ON COLUMN mt470888132380721605.uploadimgfield149 IS '图片上传';
COMMENT ON COLUMN mt470888132380721605.uploadimgfield150 IS '图片上传';
COMMENT ON COLUMN mt470888132380721605.uploadimgfield151 IS '图片上传';
COMMENT ON COLUMN mt470888132380721605.uploadimgfield152 IS '图片上传';
COMMENT ON COLUMN mt470888132380721605.uploadimgfield153 IS '图片上传';
COMMENT ON COLUMN mt470888132380721605.uploadimgfield154 IS '图片上传';
COMMENT ON COLUMN mt470888132380721605.uploadimgfield155 IS '图片上传';
COMMENT ON COLUMN mt470888132380721605.uploadimgfield156 IS '图片上传';
COMMENT ON COLUMN mt470888132380721605.uploadimgfield158 IS '图片上传';
COMMENT ON COLUMN mt470888132380721605.uploadimgfield161 IS '图片上传';
COMMENT ON COLUMN mt470888132380721605.uploadimgfield162 IS '图片上传';
COMMENT ON COLUMN mt470888132380721605.uploadimgfield164 IS '图片上传';
COMMENT ON COLUMN mt470888132380721605.uploadimgfield165 IS '图片上传';
COMMENT ON COLUMN mt470888132380721605.uploadimgfield166 IS '图片上传';
COMMENT ON COLUMN mt470888132380721605.uploadimgfield167 IS '图片上传';
COMMENT ON COLUMN mt470888132380721605.uploadimgfield168 IS '图片上传';
COMMENT ON COLUMN mt470888132380721605.uploadimgfield169 IS '图片上传';
COMMENT ON COLUMN mt470888132380721605.uploadimgfield170 IS '图片上传';
COMMENT ON COLUMN mt470888132380721605.uploadimgfield171 IS '图片上传';
COMMENT ON COLUMN mt470888132380721605.uploadimgfield172 IS '图片上传';
COMMENT ON COLUMN mt470888132380721605.uploadimgfield173 IS '图片上传';
COMMENT ON COLUMN mt470888132380721605.f_flow_id IS '流程id';
COMMENT ON COLUMN mt470888132380721605.f_version IS '乐观锁';
COMMENT ON COLUMN mt470888132380721605.f_flow_task_id IS '流程任务主键';
COMMENT ON COLUMN mt470888132380721605.f_tenant_id IS '租户id';
COMMENT ON COLUMN mt470888132380721605.f_id IS '主键';
COMMENT ON COLUMN mt470888132380721605.uploadimgfield157 IS '图片上传';
COMMENT ON COLUMN mt470888132380721605.uploadimgfield11 IS '文件上传';
COMMENT ON COLUMN mt470888132380721605.uploadimgfield12 IS '文件上传1';

CREATE TABLE mt470913062111543749 (
  inputfield101 VARCHAR(255), 
  inputfield102 VARCHAR(255), 
  inputfield103 VARCHAR(255), 
  inputfield104 VARCHAR(255), 
  f_flow_id VARCHAR(50), 
  f_version INTEGER, 
  f_flow_task_id VARCHAR(50), 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_id VARCHAR(50) NOT NULL, 
  f_inte_assistant INTEGER, 
  f_flow_state INTEGER,
   PRIMARY KEY (f_tenant_id, f_id)
);
COMMENT ON TABLE mt470913062111543749 IS '集成助手暂存数据表-主表';
COMMENT ON COLUMN mt470913062111543749.inputfield101 IS '单行输入1';
COMMENT ON COLUMN mt470913062111543749.inputfield102 IS '单行输入2';
COMMENT ON COLUMN mt470913062111543749.inputfield103 IS '单行输入3';
COMMENT ON COLUMN mt470913062111543749.inputfield104 IS '单行输入4';
COMMENT ON COLUMN mt470913062111543749.f_flow_id IS '流程id';
COMMENT ON COLUMN mt470913062111543749.f_version IS '乐观锁';
COMMENT ON COLUMN mt470913062111543749.f_flow_task_id IS '流程任务主键';
COMMENT ON COLUMN mt470913062111543749.f_tenant_id IS '租户id';
COMMENT ON COLUMN mt470913062111543749.f_id IS '主键';
COMMENT ON COLUMN mt470913062111543749.f_inte_assistant IS '集成助手数据标识';
COMMENT ON COLUMN mt470913062111543749.f_flow_state IS '流程任务状态';

CREATE TABLE mt470929966582727173 (
  inputfield101 VARCHAR(255), 
  inputfield102 VARCHAR(255), 
  inputfield103 VARCHAR(255), 
  inputfield104 VARCHAR(255), 
  inputfield105 VARCHAR(255), 
  inputfield106 VARCHAR(255), 
  inputfield107 VARCHAR(255), 
  inputfield108 VARCHAR(255), 
  inputfield109 VARCHAR(255), 
  inputfield110 VARCHAR(255), 
  f_flow_id VARCHAR(50), 
  f_version INTEGER, 
  f_flow_task_id VARCHAR(50), 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_id VARCHAR(50) NOT NULL, 
  f_inte_assistant INTEGER, 
  f_flow_state INTEGER,
   PRIMARY KEY (f_tenant_id, f_id)
);
COMMENT ON TABLE mt470929966582727173 IS '客户管理记录表-主表';
COMMENT ON COLUMN mt470929966582727173.inputfield101 IS '内部订单号';
COMMENT ON COLUMN mt470929966582727173.inputfield102 IS '客户名称';
COMMENT ON COLUMN mt470929966582727173.inputfield103 IS '联系电话';
COMMENT ON COLUMN mt470929966582727173.inputfield104 IS '详细地址';
COMMENT ON COLUMN mt470929966582727173.inputfield105 IS '商品名';
COMMENT ON COLUMN mt470929966582727173.inputfield106 IS '编号';
COMMENT ON COLUMN mt470929966582727173.inputfield107 IS '销售价';
COMMENT ON COLUMN mt470929966582727173.inputfield108 IS '当前库存';
COMMENT ON COLUMN mt470929966582727173.inputfield109 IS '数量';
COMMENT ON COLUMN mt470929966582727173.inputfield110 IS '单品总价';
COMMENT ON COLUMN mt470929966582727173.f_flow_id IS '流程id';
COMMENT ON COLUMN mt470929966582727173.f_version IS '乐观锁';
COMMENT ON COLUMN mt470929966582727173.f_flow_task_id IS '流程任务主键';
COMMENT ON COLUMN mt470929966582727173.f_tenant_id IS '租户id';
COMMENT ON COLUMN mt470929966582727173.f_id IS '主键';
COMMENT ON COLUMN mt470929966582727173.f_inte_assistant IS '集成助手数据标识';
COMMENT ON COLUMN mt470929966582727173.f_flow_state IS '流程任务状态';

CREATE TABLE mt517668914876910661 (
  createtimefield101 TIMESTAMP(0) WITHOUT TIME ZONE, 
  datepickerfield102 TIMESTAMP(0) WITHOUT TIME ZONE, 
  datepickerfield104 TIMESTAMP(0) WITHOUT TIME ZONE, 
  datepickerfield105 TIMESTAMP(0) WITHOUT TIME ZONE, 
  timepickerfield103 VARCHAR(255), 
  selectfield106 VARCHAR(255), 
  cascaderfield107 VARCHAR(255), 
  f_flow_id VARCHAR(50), 
  f_version INTEGER, 
  f_flow_task_id VARCHAR(50), 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_id VARCHAR(50) NOT NULL,
   PRIMARY KEY (f_tenant_id, f_id)
);
COMMENT ON TABLE mt517668914876910661 IS '打印回显示例-主表';
COMMENT ON COLUMN mt517668914876910661.createtimefield101 IS '创建时间';
COMMENT ON COLUMN mt517668914876910661.datepickerfield102 IS '年';
COMMENT ON COLUMN mt517668914876910661.datepickerfield104 IS '年月';
COMMENT ON COLUMN mt517668914876910661.datepickerfield105 IS '年月';
COMMENT ON COLUMN mt517668914876910661.timepickerfield103 IS '时间选择';
COMMENT ON COLUMN mt517668914876910661.selectfield106 IS '下拉选择';
COMMENT ON COLUMN mt517668914876910661.cascaderfield107 IS '级联选择';
COMMENT ON COLUMN mt517668914876910661.f_flow_id IS '流程id';
COMMENT ON COLUMN mt517668914876910661.f_version IS '乐观锁';
COMMENT ON COLUMN mt517668914876910661.f_flow_task_id IS '流程任务主键';
COMMENT ON COLUMN mt517668914876910661.f_tenant_id IS '租户id';
COMMENT ON COLUMN mt517668914876910661.f_id IS '主键';

CREATE TABLE mt585077626008240453 (
  billrulefield106 VARCHAR(255), 
  inputfield101 VARCHAR(255), 
  datepickerfield102 TIMESTAMP(0) WITHOUT TIME ZONE, 
  selectfield103 VARCHAR(255), 
  userselectfield104 VARCHAR(255), 
  userselectfield105 VARCHAR(255), 
  calculatefield116 DECIMAL(38, 2), 
  calculatefield117 DECIMAL(38, 2), 
  f_id VARCHAR(50) NOT NULL, 
  f_tenant_id VARCHAR(50) NOT NULL, 
  f_flow_id VARCHAR(50), 
  f_version INTEGER, 
  f_flow_task_id VARCHAR(50), 
  f_inte_assistant INTEGER, 
  f_flow_state INTEGER,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE mt585077626008240453 IS '采购合同-主表';
COMMENT ON COLUMN mt585077626008240453.billrulefield106 IS '合同编号';
COMMENT ON COLUMN mt585077626008240453.inputfield101 IS '供应商';
COMMENT ON COLUMN mt585077626008240453.datepickerfield102 IS '签订日期';
COMMENT ON COLUMN mt585077626008240453.selectfield103 IS '付款方式';
COMMENT ON COLUMN mt585077626008240453.userselectfield104 IS '经手人';
COMMENT ON COLUMN mt585077626008240453.userselectfield105 IS '审核人';
COMMENT ON COLUMN mt585077626008240453.calculatefield116 IS '总数量';
COMMENT ON COLUMN mt585077626008240453.calculatefield117 IS '合同金额';
COMMENT ON COLUMN mt585077626008240453.f_id IS '主键';
COMMENT ON COLUMN mt585077626008240453.f_tenant_id IS '租户id';
COMMENT ON COLUMN mt585077626008240453.f_flow_id IS '流程id';
COMMENT ON COLUMN mt585077626008240453.f_version IS '乐观锁';
COMMENT ON COLUMN mt585077626008240453.f_flow_task_id IS '流程任务主键';
COMMENT ON COLUMN mt585077626008240453.f_inte_assistant IS '集成助手数据标识';
COMMENT ON COLUMN mt585077626008240453.f_flow_state IS '流程任务状态';

CREATE TABLE mt585113061585584645 (
  inputfield106 VARCHAR(255), 
  inputfield107 VARCHAR(255), 
  inputfield111 VARCHAR(255), 
  calculatefield119 DECIMAL(38, 2), 
  f_id VARCHAR(50) NOT NULL, 
  f_tenant_id VARCHAR(50) NOT NULL, 
  f_flow_id VARCHAR(50), 
  f_version INTEGER, 
  f_flow_task_id VARCHAR(50), 
  f_inte_assistant INTEGER, 
  f_flow_state INTEGER,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE mt585113061585584645 IS '水电费用-主表';
COMMENT ON COLUMN mt585113061585584645.inputfield106 IS '楼层号';
COMMENT ON COLUMN mt585113061585584645.inputfield107 IS '业主姓名';
COMMENT ON COLUMN mt585113061585584645.inputfield111 IS '联系方式';
COMMENT ON COLUMN mt585113061585584645.calculatefield119 IS '水电费用';
COMMENT ON COLUMN mt585113061585584645.f_id IS '主键';
COMMENT ON COLUMN mt585113061585584645.f_tenant_id IS '租户id';
COMMENT ON COLUMN mt585113061585584645.f_flow_id IS '流程id';
COMMENT ON COLUMN mt585113061585584645.f_version IS '乐观锁';
COMMENT ON COLUMN mt585113061585584645.f_flow_task_id IS '流程任务主键';
COMMENT ON COLUMN mt585113061585584645.f_inte_assistant IS '集成助手数据标识';
COMMENT ON COLUMN mt585113061585584645.f_flow_state IS '流程任务状态';

CREATE TABLE mt585115948944458245 (
  inputfield101 VARCHAR(255), 
  inputfield102 VARCHAR(255), 
  inputfield106 VARCHAR(255), 
  areaselectfield105 VARCHAR(255), 
  inputfield107 VARCHAR(255), 
  inputfield104 VARCHAR(255), 
  areaselectfield108 VARCHAR(255), 
  inputfield119 VARCHAR(255), 
  f_id VARCHAR(50) NOT NULL, 
  f_tenant_id VARCHAR(50) NOT NULL, 
  f_flow_id VARCHAR(50), 
  f_version INTEGER, 
  f_flow_task_id VARCHAR(50), 
  f_inte_assistant INTEGER, 
  f_flow_state INTEGER,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE mt585115948944458245 IS '报价信息-主表';
COMMENT ON COLUMN mt585115948944458245.inputfield101 IS '需方联系员';
COMMENT ON COLUMN mt585115948944458245.inputfield102 IS '需方联系电话';
COMMENT ON COLUMN mt585115948944458245.inputfield106 IS '需方邮编';
COMMENT ON COLUMN mt585115948944458245.areaselectfield105 IS '需方地址';
COMMENT ON COLUMN mt585115948944458245.inputfield107 IS '供方联系人';
COMMENT ON COLUMN mt585115948944458245.inputfield104 IS '供方联系电话';
COMMENT ON COLUMN mt585115948944458245.areaselectfield108 IS '供方邮编';
COMMENT ON COLUMN mt585115948944458245.inputfield119 IS '供方地址';
COMMENT ON COLUMN mt585115948944458245.f_id IS '主键';
COMMENT ON COLUMN mt585115948944458245.f_tenant_id IS '租户id';
COMMENT ON COLUMN mt585115948944458245.f_flow_id IS '流程id';
COMMENT ON COLUMN mt585115948944458245.f_version IS '乐观锁';
COMMENT ON COLUMN mt585115948944458245.f_flow_task_id IS '流程任务主键';
COMMENT ON COLUMN mt585115948944458245.f_inte_assistant IS '集成助手数据标识';
COMMENT ON COLUMN mt585115948944458245.f_flow_state IS '流程任务状态';

CREATE TABLE mt585115958712992261 (
  datepickerfield126 TIMESTAMP(0) WITHOUT TIME ZONE, 
  inputfield101 VARCHAR(255), 
  radiofield102 VARCHAR(255), 
  datepickerfield125 TIMESTAMP(0) WITHOUT TIME ZONE, 
  inputfield113 VARCHAR(255), 
  selectfield124 VARCHAR(255), 
  selectfield104 VARCHAR(255), 
  inputfield106 VARCHAR(255), 
  areaselectfield107 VARCHAR(255), 
  radiofield110 VARCHAR(255), 
  radiofield111 VARCHAR(255), 
  radiofield112 VARCHAR(255), 
  f_id VARCHAR(50) NOT NULL, 
  f_tenant_id VARCHAR(50) NOT NULL, 
  f_flow_id VARCHAR(50), 
  f_version INTEGER, 
  f_flow_task_id VARCHAR(50), 
  f_inte_assistant INTEGER, 
  f_flow_state INTEGER,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE mt585115958712992261 IS '入职申请-主表';
COMMENT ON COLUMN mt585115958712992261.datepickerfield126 IS '填表日期';
COMMENT ON COLUMN mt585115958712992261.inputfield101 IS '姓名';
COMMENT ON COLUMN mt585115958712992261.radiofield102 IS '性别';
COMMENT ON COLUMN mt585115958712992261.datepickerfield125 IS '出生年月';
COMMENT ON COLUMN mt585115958712992261.inputfield113 IS '年龄';
COMMENT ON COLUMN mt585115958712992261.selectfield124 IS '民族';
COMMENT ON COLUMN mt585115958712992261.selectfield104 IS '学历';
COMMENT ON COLUMN mt585115958712992261.inputfield106 IS '联系电话';
COMMENT ON COLUMN mt585115958712992261.areaselectfield107 IS '家庭住址';
COMMENT ON COLUMN mt585115958712992261.radiofield110 IS '能否加班';
COMMENT ON COLUMN mt585115958712992261.radiofield111 IS '能否出差';
COMMENT ON COLUMN mt585115958712992261.radiofield112 IS '能否接受调动';
COMMENT ON COLUMN mt585115958712992261.f_id IS '主键';
COMMENT ON COLUMN mt585115958712992261.f_tenant_id IS '租户id';
COMMENT ON COLUMN mt585115958712992261.f_flow_id IS '流程id';
COMMENT ON COLUMN mt585115958712992261.f_version IS '乐观锁';
COMMENT ON COLUMN mt585115958712992261.f_flow_task_id IS '流程任务主键';
COMMENT ON COLUMN mt585115958712992261.f_inte_assistant IS '集成助手数据标识';
COMMENT ON COLUMN mt585115958712992261.f_flow_state IS '流程任务状态';

CREATE TABLE mt585385026032501317 (
  billrulefield101 VARCHAR(255), 
  inputfield102 VARCHAR(255), 
  inputfield103 VARCHAR(255), 
  inputfield104 VARCHAR(255), 
  inputfield105 VARCHAR(255), 
  inputfield106 VARCHAR(255), 
  inputfield130 VARCHAR(255), 
  inputfield110 VARCHAR(255), 
  inputfield111 VARCHAR(255), 
  inputfield112 VARCHAR(255), 
  inputfield113 VARCHAR(255), 
  inputfield114 VARCHAR(255), 
  inputfield131 VARCHAR(255), 
  selectfield132 VARCHAR(255), 
  inputnumberfield118 DECIMAL(38), 
  inputnumberfield126 DECIMAL(38, 15), 
  inputnumberfield127 DECIMAL(38, 15), 
  inputnumberfield119 DECIMAL(38, 15), 
  signfield120 TEXT, 
  datepickerfield122 TIMESTAMP(0) WITHOUT TIME ZONE, 
  inputfield123 VARCHAR(255), 
  signfield124 TEXT, 
  datepickerfield128 TIMESTAMP(0) WITHOUT TIME ZONE, 
  signfield129 TEXT, 
  f_id VARCHAR(50) NOT NULL, 
  f_tenant_id VARCHAR(50) NOT NULL, 
  f_flow_id VARCHAR(50), 
  f_version INTEGER, 
  f_flow_task_id VARCHAR(50), 
  f_inte_assistant INTEGER, 
  f_flow_state INTEGER,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE mt585385026032501317 IS '套打示例-主表';
COMMENT ON COLUMN mt585385026032501317.billrulefield101 IS '订单号';
COMMENT ON COLUMN mt585385026032501317.inputfield102 IS '收件邮编';
COMMENT ON COLUMN mt585385026032501317.inputfield103 IS '寄达局';
COMMENT ON COLUMN mt585385026032501317.inputfield104 IS '收件人姓名';
COMMENT ON COLUMN mt585385026032501317.inputfield105 IS '收件人电话';
COMMENT ON COLUMN mt585385026032501317.inputfield106 IS '单位名称';
COMMENT ON COLUMN mt585385026032501317.inputfield130 IS '详细地址';
COMMENT ON COLUMN mt585385026032501317.inputfield110 IS '寄件人姓名';
COMMENT ON COLUMN mt585385026032501317.inputfield111 IS '寄件人电话';
COMMENT ON COLUMN mt585385026032501317.inputfield112 IS '单位名称';
COMMENT ON COLUMN mt585385026032501317.inputfield113 IS '详细地址';
COMMENT ON COLUMN mt585385026032501317.inputfield114 IS '大客户代码';
COMMENT ON COLUMN mt585385026032501317.inputfield131 IS '邮政编码';
COMMENT ON COLUMN mt585385026032501317.selectfield132 IS '品名';
COMMENT ON COLUMN mt585385026032501317.inputnumberfield118 IS '数量';
COMMENT ON COLUMN mt585385026032501317.inputnumberfield126 IS '重量';
COMMENT ON COLUMN mt585385026032501317.inputnumberfield127 IS '金额';
COMMENT ON COLUMN mt585385026032501317.inputnumberfield119 IS '收款金额';
COMMENT ON COLUMN mt585385026032501317.signfield120 IS '寄件人签名';
COMMENT ON COLUMN mt585385026032501317.datepickerfield122 IS '收寄日期';
COMMENT ON COLUMN mt585385026032501317.inputfield123 IS '收寄局名';
COMMENT ON COLUMN mt585385026032501317.signfield124 IS '收寄人签名';
COMMENT ON COLUMN mt585385026032501317.datepickerfield128 IS '收件日期';
COMMENT ON COLUMN mt585385026032501317.signfield129 IS '收件人签名';
COMMENT ON COLUMN mt585385026032501317.f_id IS '主键';
COMMENT ON COLUMN mt585385026032501317.f_tenant_id IS '租户id';
COMMENT ON COLUMN mt585385026032501317.f_flow_id IS '流程id';
COMMENT ON COLUMN mt585385026032501317.f_version IS '乐观锁';
COMMENT ON COLUMN mt585385026032501317.f_flow_task_id IS '流程任务主键';
COMMENT ON COLUMN mt585385026032501317.f_inte_assistant IS '集成助手数据标识';
COMMENT ON COLUMN mt585385026032501317.f_flow_state IS '流程任务状态';

CREATE TABLE mt585398421410546245 (
  datepickerfield102 TIMESTAMP(0) WITHOUT TIME ZONE, 
  depselectfield101 VARCHAR(255), 
  userselectfield108 VARCHAR(255), 
  textareafield109 VARCHAR(255), 
  inputfield105 VARCHAR(255), 
  inputfield106 VARCHAR(255), 
  inputnumberfield107 DECIMAL(38, 15), 
  f_id VARCHAR(50) NOT NULL, 
  f_tenant_id VARCHAR(50) NOT NULL, 
  f_flow_id VARCHAR(50), 
  f_version INTEGER, 
  f_flow_task_id VARCHAR(50), 
  f_inte_assistant INTEGER, 
  f_flow_state INTEGER,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE mt585398421410546245 IS '付款申请-主表';
COMMENT ON COLUMN mt585398421410546245.datepickerfield102 IS '申请日期';
COMMENT ON COLUMN mt585398421410546245.depselectfield101 IS '申请部门';
COMMENT ON COLUMN mt585398421410546245.userselectfield108 IS '申请人';
COMMENT ON COLUMN mt585398421410546245.textareafield109 IS '申请事由';
COMMENT ON COLUMN mt585398421410546245.inputfield105 IS '开户银行';
COMMENT ON COLUMN mt585398421410546245.inputfield106 IS '账户';
COMMENT ON COLUMN mt585398421410546245.inputnumberfield107 IS '款项金额';
COMMENT ON COLUMN mt585398421410546245.f_id IS '主键';
COMMENT ON COLUMN mt585398421410546245.f_tenant_id IS '租户id';
COMMENT ON COLUMN mt585398421410546245.f_flow_id IS '流程id';
COMMENT ON COLUMN mt585398421410546245.f_version IS '乐观锁';
COMMENT ON COLUMN mt585398421410546245.f_flow_task_id IS '流程任务主键';
COMMENT ON COLUMN mt585398421410546245.f_inte_assistant IS '集成助手数据标识';
COMMENT ON COLUMN mt585398421410546245.f_flow_state IS '流程任务状态';

CREATE TABLE mt585441085065528069 (
  datepickerfield107 TIMESTAMP(0) WITHOUT TIME ZONE, 
  depselectfield102 VARCHAR(255), 
  userselectfield101 VARCHAR(255), 
  inputfield104 VARCHAR(255), 
  inputfield105 VARCHAR(255), 
  inputnumberfield106 DECIMAL(38, 15), 
  f_id VARCHAR(50) NOT NULL, 
  f_tenant_id VARCHAR(50) NOT NULL, 
  f_flow_id VARCHAR(50), 
  f_version INTEGER, 
  f_flow_task_id VARCHAR(50), 
  f_flow_state INTEGER,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE mt585441085065528069 IS '采购申请-主表';
COMMENT ON COLUMN mt585441085065528069.datepickerfield107 IS '申请日期';
COMMENT ON COLUMN mt585441085065528069.depselectfield102 IS '所属部门';
COMMENT ON COLUMN mt585441085065528069.userselectfield101 IS '申请人';
COMMENT ON COLUMN mt585441085065528069.inputfield104 IS '请购物资';
COMMENT ON COLUMN mt585441085065528069.inputfield105 IS '规格型号';
COMMENT ON COLUMN mt585441085065528069.inputnumberfield106 IS '请购数量';
COMMENT ON COLUMN mt585441085065528069.f_id IS '主键';
COMMENT ON COLUMN mt585441085065528069.f_tenant_id IS '租户id';
COMMENT ON COLUMN mt585441085065528069.f_flow_id IS '流程id';
COMMENT ON COLUMN mt585441085065528069.f_version IS '乐观锁';
COMMENT ON COLUMN mt585441085065528069.f_flow_task_id IS '流程任务主键';
COMMENT ON COLUMN mt585441085065528069.f_flow_state IS '流程任务状态';

CREATE TABLE mt585441095630979845 (
  datepickerfield107 TIMESTAMP(0) WITHOUT TIME ZONE, 
  depselectfield101 VARCHAR(255), 
  userselectfield102 VARCHAR(255), 
  inputfield103 VARCHAR(255), 
  inputfield104 VARCHAR(255), 
  inputnumberfield105 DECIMAL(38, 15), 
  textareafield106 VARCHAR(255), 
  f_id VARCHAR(50) NOT NULL, 
  f_tenant_id VARCHAR(50) NOT NULL, 
  f_flow_id VARCHAR(50), 
  f_version INTEGER, 
  f_flow_task_id VARCHAR(50), 
  inputfield107 VARCHAR(255), 
  f_inte_assistant INTEGER, 
  f_flow_state INTEGER,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE mt585441095630979845 IS '物资申请-主表';
COMMENT ON COLUMN mt585441095630979845.datepickerfield107 IS '申请日期';
COMMENT ON COLUMN mt585441095630979845.depselectfield101 IS '申请部门';
COMMENT ON COLUMN mt585441095630979845.userselectfield102 IS '申请人';
COMMENT ON COLUMN mt585441095630979845.inputfield103 IS '申请物资';
COMMENT ON COLUMN mt585441095630979845.inputfield104 IS '规格型号';
COMMENT ON COLUMN mt585441095630979845.inputnumberfield105 IS '数量';
COMMENT ON COLUMN mt585441095630979845.textareafield106 IS '用途';
COMMENT ON COLUMN mt585441095630979845.f_id IS '主键';
COMMENT ON COLUMN mt585441095630979845.f_tenant_id IS '租户id';
COMMENT ON COLUMN mt585441095630979845.f_flow_id IS '流程id';
COMMENT ON COLUMN mt585441095630979845.f_version IS '乐观锁';
COMMENT ON COLUMN mt585441095630979845.f_flow_task_id IS '流程任务主键';
COMMENT ON COLUMN mt585441095630979845.inputfield107 IS '库存';
COMMENT ON COLUMN mt585441095630979845.f_inte_assistant IS '集成助手数据标识';
COMMENT ON COLUMN mt585441095630979845.f_flow_state IS '流程任务状态';

CREATE TABLE mt585484941698007941 (
  inputfield101 VARCHAR(255), 
  f_id VARCHAR(50) NOT NULL, 
  f_tenant_id VARCHAR(50) NOT NULL, 
  f_flow_id VARCHAR(50), 
  f_version INTEGER, 
  f_flow_task_id VARCHAR(50),
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE mt585484941698007941 IS 'JS控制列表上按钮的颜色-主表';
COMMENT ON COLUMN mt585484941698007941.inputfield101 IS '单行输入';
COMMENT ON COLUMN mt585484941698007941.f_id IS '主键';
COMMENT ON COLUMN mt585484941698007941.f_tenant_id IS '租户id';
COMMENT ON COLUMN mt585484941698007941.f_flow_id IS '流程id';
COMMENT ON COLUMN mt585484941698007941.f_version IS '乐观锁';
COMMENT ON COLUMN mt585484941698007941.f_flow_task_id IS '流程任务主键';

CREATE TABLE mt585806222716830853 (
  depselectfield101 VARCHAR(255), 
  inputfield102 VARCHAR(255), 
  f_id VARCHAR(50) NOT NULL, 
  f_tenant_id VARCHAR(50) NOT NULL, 
  f_flow_id VARCHAR(50), 
  f_version INTEGER, 
  f_flow_task_id VARCHAR(50), 
  f_flow_state INTEGER,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE mt585806222716830853 IS '列表左侧树-主表';
COMMENT ON COLUMN mt585806222716830853.depselectfield101 IS '部门选择';
COMMENT ON COLUMN mt585806222716830853.inputfield102 IS '单行输入';
COMMENT ON COLUMN mt585806222716830853.f_id IS '主键';
COMMENT ON COLUMN mt585806222716830853.f_tenant_id IS '租户id';
COMMENT ON COLUMN mt585806222716830853.f_flow_id IS '流程id';
COMMENT ON COLUMN mt585806222716830853.f_version IS '乐观锁';
COMMENT ON COLUMN mt585806222716830853.f_flow_task_id IS '流程任务主键';
COMMENT ON COLUMN mt585806222716830853.f_flow_state IS '流程任务状态';

CREATE TABLE mt585825608643118213 (
  selectfield101 VARCHAR(255), 
  inputfield102 VARCHAR(255), 
  textareafield103 VARCHAR(255), 
  inputnumberfield104 DECIMAL(38, 15), 
  f_id VARCHAR(50) NOT NULL, 
  f_tenant_id VARCHAR(50) NOT NULL, 
  f_flow_id VARCHAR(50), 
  f_version INTEGER, 
  f_flow_task_id VARCHAR(50), 
  f_flow_state INTEGER,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE mt585825608643118213 IS '列表标签面板-主表';
COMMENT ON COLUMN mt585825608643118213.selectfield101 IS '客户分类';
COMMENT ON COLUMN mt585825608643118213.inputfield102 IS '客户名称';
COMMENT ON COLUMN mt585825608643118213.textareafield103 IS '备注';
COMMENT ON COLUMN mt585825608643118213.inputnumberfield104 IS '需求数量';
COMMENT ON COLUMN mt585825608643118213.f_id IS '主键';
COMMENT ON COLUMN mt585825608643118213.f_tenant_id IS '租户id';
COMMENT ON COLUMN mt585825608643118213.f_flow_id IS '流程id';
COMMENT ON COLUMN mt585825608643118213.f_version IS '乐观锁';
COMMENT ON COLUMN mt585825608643118213.f_flow_task_id IS '流程任务主键';
COMMENT ON COLUMN mt585825608643118213.f_flow_state IS '流程任务状态';

CREATE TABLE mt585831812765320325 (
  inputfield102 VARCHAR(255), 
  selectfield103 VARCHAR(255), 
  f_id VARCHAR(50) NOT NULL, 
  f_tenant_id VARCHAR(50) NOT NULL, 
  f_flow_id VARCHAR(50), 
  f_version INTEGER, 
  f_flow_task_id VARCHAR(50),
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE mt585831812765320325 IS 'js列表按钮显隐-主表';
COMMENT ON COLUMN mt585831812765320325.inputfield102 IS '单行输入';
COMMENT ON COLUMN mt585831812765320325.selectfield103 IS '下拉选择';
COMMENT ON COLUMN mt585831812765320325.f_id IS '主键';
COMMENT ON COLUMN mt585831812765320325.f_tenant_id IS '租户id';
COMMENT ON COLUMN mt585831812765320325.f_flow_id IS '流程id';
COMMENT ON COLUMN mt585831812765320325.f_version IS '乐观锁';
COMMENT ON COLUMN mt585831812765320325.f_flow_task_id IS '流程任务主键';

CREATE TABLE mt623163332936859845 (
  inputfielde343ea VARCHAR(255), 
  depselectfield3e4be5 VARCHAR(255), 
  userselectfieldde46f0 VARCHAR(255), 
  datepickerfield8796e7 TIMESTAMP(0) WITHOUT TIME ZONE, 
  radiofieldc7dbea VARCHAR(255), 
  textareafield5bece7 VARCHAR(255), 
  f_id VARCHAR(50) NOT NULL, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_flow_id VARCHAR(50), 
  f_version INTEGER, 
  f_flow_task_id VARCHAR(50), 
  f_flow_state INTEGER,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE mt623163332936859845 IS '离职申请-主表';
COMMENT ON COLUMN mt623163332936859845.inputfielde343ea IS '工号';
COMMENT ON COLUMN mt623163332936859845.depselectfield3e4be5 IS '所在部门';
COMMENT ON COLUMN mt623163332936859845.userselectfieldde46f0 IS '姓名';
COMMENT ON COLUMN mt623163332936859845.datepickerfield8796e7 IS '预计离职日期';
COMMENT ON COLUMN mt623163332936859845.radiofieldc7dbea IS '离职类型';
COMMENT ON COLUMN mt623163332936859845.textareafield5bece7 IS '离职原因';
COMMENT ON COLUMN mt623163332936859845.f_id IS '主键';
COMMENT ON COLUMN mt623163332936859845.f_tenant_id IS '租户id';
COMMENT ON COLUMN mt623163332936859845.f_flow_id IS '流程id';
COMMENT ON COLUMN mt623163332936859845.f_version IS '乐观锁';
COMMENT ON COLUMN mt623163332936859845.f_flow_task_id IS '流程任务主键';
COMMENT ON COLUMN mt623163332936859845.f_flow_state IS '流程任务状态';

CREATE TABLE mt623163941190631621 (
  inputfieldb9b2fb VARCHAR(255), 
  userselectfield168af6 VARCHAR(255), 
  depselectfield5a4271 VARCHAR(255), 
  datepickerfield21a50a TIMESTAMP(0) WITHOUT TIME ZONE, 
  inputfield08827c VARCHAR(255), 
  inputfield7cdfad VARCHAR(255), 
  inputfielda4e0a4 VARCHAR(255), 
  textareafielde9424d VARCHAR(255), 
  f_id VARCHAR(50) NOT NULL, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_flow_id VARCHAR(50), 
  f_version INTEGER, 
  f_flow_task_id VARCHAR(50), 
  f_dateht TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_flow_state INTEGER,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE mt623163941190631621 IS '员工信息-主表';
COMMENT ON COLUMN mt623163941190631621.inputfieldb9b2fb IS '工号';
COMMENT ON COLUMN mt623163941190631621.userselectfield168af6 IS '姓名';
COMMENT ON COLUMN mt623163941190631621.depselectfield5a4271 IS '部门';
COMMENT ON COLUMN mt623163941190631621.datepickerfield21a50a IS '入职日期';
COMMENT ON COLUMN mt623163941190631621.inputfield08827c IS '在职状态';
COMMENT ON COLUMN mt623163941190631621.inputfield7cdfad IS '联系方式';
COMMENT ON COLUMN mt623163941190631621.inputfielda4e0a4 IS '身份证号';
COMMENT ON COLUMN mt623163941190631621.textareafielde9424d IS '家庭住址';
COMMENT ON COLUMN mt623163941190631621.f_id IS '主键';
COMMENT ON COLUMN mt623163941190631621.f_tenant_id IS '租户id';
COMMENT ON COLUMN mt623163941190631621.f_flow_id IS '流程id';
COMMENT ON COLUMN mt623163941190631621.f_version IS '乐观锁';
COMMENT ON COLUMN mt623163941190631621.f_flow_task_id IS '流程任务主键';
COMMENT ON COLUMN mt623163941190631621.f_dateht IS '合同到期时间';
COMMENT ON COLUMN mt623163941190631621.f_flow_state IS '流程任务状态';

CREATE TABLE mt623183981692584133 (
  inputfield9ee228 VARCHAR(255), 
  depselectfieldf77c52 VARCHAR(255), 
  userselectfield39fc3a VARCHAR(255), 
  datepickerfield21e750 TIMESTAMP(0) WITHOUT TIME ZONE, 
  inputfield73d616 VARCHAR(255), 
  textareafield406675 VARCHAR(255), 
  f_id VARCHAR(50) NOT NULL, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_flow_id VARCHAR(50), 
  f_version INTEGER, 
  f_flow_task_id VARCHAR(50), 
  f_flow_state INTEGER,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE mt623183981692584133 IS '离职员工表-主表';
COMMENT ON COLUMN mt623183981692584133.inputfield9ee228 IS '工号';
COMMENT ON COLUMN mt623183981692584133.depselectfieldf77c52 IS '部门';
COMMENT ON COLUMN mt623183981692584133.userselectfield39fc3a IS '姓名';
COMMENT ON COLUMN mt623183981692584133.datepickerfield21e750 IS '离职日期';
COMMENT ON COLUMN mt623183981692584133.inputfield73d616 IS '离职类型';
COMMENT ON COLUMN mt623183981692584133.textareafield406675 IS '离职原因';
COMMENT ON COLUMN mt623183981692584133.f_id IS '主键';
COMMENT ON COLUMN mt623183981692584133.f_tenant_id IS '租户id';
COMMENT ON COLUMN mt623183981692584133.f_flow_id IS '流程id';
COMMENT ON COLUMN mt623183981692584133.f_version IS '乐观锁';
COMMENT ON COLUMN mt623183981692584133.f_flow_task_id IS '流程任务主键';
COMMENT ON COLUMN mt623183981692584133.f_flow_state IS '流程任务状态';

CREATE TABLE mt623417550885093381 (
  userselectfieldc1737e VARCHAR(255), 
  depselectfieldca3bda VARCHAR(255), 
  datepickerfield6e1b8e TIMESTAMP(0) WITHOUT TIME ZONE, 
  inputfield0120f5 VARCHAR(255), 
  textareafield5131eb VARCHAR(255), 
  textareafield240d59 VARCHAR(255), 
  uploadfilefield567e4d TEXT, 
  f_id VARCHAR(50) NOT NULL, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_flow_id VARCHAR(50), 
  f_version INTEGER, 
  f_flow_task_id VARCHAR(50), 
  f_flow_state INTEGER,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE mt623417550885093381 IS '离职交接表-主表';
COMMENT ON COLUMN mt623417550885093381.userselectfieldc1737e IS '离职员工';
COMMENT ON COLUMN mt623417550885093381.depselectfieldca3bda IS '所在部门';
COMMENT ON COLUMN mt623417550885093381.datepickerfield6e1b8e IS '离职日期';
COMMENT ON COLUMN mt623417550885093381.inputfield0120f5 IS '离职原因';
COMMENT ON COLUMN mt623417550885093381.textareafield5131eb IS '工作事项';
COMMENT ON COLUMN mt623417550885093381.textareafield240d59 IS '未完成事项';
COMMENT ON COLUMN mt623417550885093381.uploadfilefield567e4d IS '文件交接';
COMMENT ON COLUMN mt623417550885093381.f_id IS '主键';
COMMENT ON COLUMN mt623417550885093381.f_tenant_id IS '租户id';
COMMENT ON COLUMN mt623417550885093381.f_flow_id IS '流程id';
COMMENT ON COLUMN mt623417550885093381.f_version IS '乐观锁';
COMMENT ON COLUMN mt623417550885093381.f_flow_task_id IS '流程任务主键';
COMMENT ON COLUMN mt623417550885093381.f_flow_state IS '流程任务状态';

CREATE TABLE mt623425084727492613 (
  inputfield16dc57 VARCHAR(255), 
  userselectfieldd17ae6 VARCHAR(255), 
  depselectfielde34b42 VARCHAR(255), 
  inputfieldcd3bc7 VARCHAR(255), 
  datepickerfield2032c2 TIMESTAMP(0) WITHOUT TIME ZONE, 
  uploadfilefieldb4e26c TEXT, 
  f_id VARCHAR(50) NOT NULL, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_flow_id VARCHAR(50), 
  f_version INTEGER, 
  f_flow_task_id VARCHAR(50), 
  f_flow_state INTEGER,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE mt623425084727492613 IS '劳动合同续签-主表';
COMMENT ON COLUMN mt623425084727492613.inputfield16dc57 IS '工号';
COMMENT ON COLUMN mt623425084727492613.userselectfieldd17ae6 IS '姓名';
COMMENT ON COLUMN mt623425084727492613.depselectfielde34b42 IS '所在部门';
COMMENT ON COLUMN mt623425084727492613.inputfieldcd3bc7 IS '合同类型';
COMMENT ON COLUMN mt623425084727492613.datepickerfield2032c2 IS '合同到期日';
COMMENT ON COLUMN mt623425084727492613.uploadfilefieldb4e26c IS '合同附件';
COMMENT ON COLUMN mt623425084727492613.f_id IS '主键';
COMMENT ON COLUMN mt623425084727492613.f_tenant_id IS '租户id';
COMMENT ON COLUMN mt623425084727492613.f_flow_id IS '流程id';
COMMENT ON COLUMN mt623425084727492613.f_version IS '乐观锁';
COMMENT ON COLUMN mt623425084727492613.f_flow_task_id IS '流程任务主键';
COMMENT ON COLUMN mt623425084727492613.f_flow_state IS '流程任务状态';

CREATE TABLE mt624164005967037317 (
  inputfield44a3a9 VARCHAR(255), 
  userselectfield570fc8 VARCHAR(255), 
  depselectfield0c00ce VARCHAR(255), 
  datepickerfieldf1981d TIMESTAMP(0) WITHOUT TIME ZONE, 
  inputfield5fe3ce VARCHAR(255), 
  inputfield8f47fd VARCHAR(255), 
  inputfield51c3c2 VARCHAR(255), 
  textareafield700cef VARCHAR(255), 
  datepickerfieldcced1f TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_id VARCHAR(50) NOT NULL, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_flow_id VARCHAR(50), 
  f_version INTEGER, 
  f_flow_task_id VARCHAR(50), 
  f_flow_state INTEGER,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE mt624164005967037317 IS '入职申请-主表';
COMMENT ON COLUMN mt624164005967037317.inputfield44a3a9 IS '工号';
COMMENT ON COLUMN mt624164005967037317.userselectfield570fc8 IS '姓名';
COMMENT ON COLUMN mt624164005967037317.depselectfield0c00ce IS '部门';
COMMENT ON COLUMN mt624164005967037317.datepickerfieldf1981d IS '入职时间';
COMMENT ON COLUMN mt624164005967037317.inputfield5fe3ce IS '在职状态';
COMMENT ON COLUMN mt624164005967037317.inputfield8f47fd IS '联系方式';
COMMENT ON COLUMN mt624164005967037317.inputfield51c3c2 IS '身份证';
COMMENT ON COLUMN mt624164005967037317.textareafield700cef IS '家庭住址';
COMMENT ON COLUMN mt624164005967037317.datepickerfieldcced1f IS '合同到期时间';
COMMENT ON COLUMN mt624164005967037317.f_id IS '主键';
COMMENT ON COLUMN mt624164005967037317.f_tenant_id IS '租户id';
COMMENT ON COLUMN mt624164005967037317.f_flow_id IS '流程id';
COMMENT ON COLUMN mt624164005967037317.f_version IS '乐观锁';
COMMENT ON COLUMN mt624164005967037317.f_flow_task_id IS '流程任务主键';
COMMENT ON COLUMN mt624164005967037317.f_flow_state IS '流程任务状态';

CREATE TABLE mt624165616286172037 (
  inputfield5facef VARCHAR(255), 
  userselectfieldd6fa6c VARCHAR(255), 
  depselectfield0312fd VARCHAR(255), 
  inputfielda924aa VARCHAR(255), 
  datepickerfield2f5617 TIMESTAMP(0) WITHOUT TIME ZONE, 
  selectfield1ce6ab VARCHAR(255), 
  textareafield0ef029 VARCHAR(255), 
  f_id VARCHAR(50) NOT NULL, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_flow_id VARCHAR(50), 
  f_version INTEGER, 
  f_flow_task_id VARCHAR(50), 
  f_flow_state INTEGER,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE mt624165616286172037 IS '员工培训-主表';
COMMENT ON COLUMN mt624165616286172037.inputfield5facef IS '工号';
COMMENT ON COLUMN mt624165616286172037.userselectfieldd6fa6c IS '培训申请人';
COMMENT ON COLUMN mt624165616286172037.depselectfield0312fd IS '所在部门';
COMMENT ON COLUMN mt624165616286172037.inputfielda924aa IS '培训项目';
COMMENT ON COLUMN mt624165616286172037.datepickerfield2f5617 IS '申请时间';
COMMENT ON COLUMN mt624165616286172037.selectfield1ce6ab IS '培训方式';
COMMENT ON COLUMN mt624165616286172037.textareafield0ef029 IS '培训目的';
COMMENT ON COLUMN mt624165616286172037.f_id IS '主键';
COMMENT ON COLUMN mt624165616286172037.f_tenant_id IS '租户id';
COMMENT ON COLUMN mt624165616286172037.f_flow_id IS '流程id';
COMMENT ON COLUMN mt624165616286172037.f_version IS '乐观锁';
COMMENT ON COLUMN mt624165616286172037.f_flow_task_id IS '流程任务主键';
COMMENT ON COLUMN mt624165616286172037.f_flow_state IS '流程任务状态';

CREATE TABLE mt797103698193940997 (
  inputfield5a78a5 VARCHAR(255), 
  inputfield4af36e VARCHAR(255), 
  f_id VARCHAR(50) NOT NULL, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_flow_id VARCHAR(50), 
  f_version INTEGER DEFAULT 0, 
  f_flow_task_id VARCHAR(50), 
  f_flow_state INTEGER DEFAULT 0,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE mt797103698193940997 IS '页签管理-主表';
COMMENT ON COLUMN mt797103698193940997.inputfield5a78a5 IS '编号';
COMMENT ON COLUMN mt797103698193940997.inputfield4af36e IS '姓名';
COMMENT ON COLUMN mt797103698193940997.f_id IS '主键';
COMMENT ON COLUMN mt797103698193940997.f_tenant_id IS '租户id';
COMMENT ON COLUMN mt797103698193940997.f_flow_id IS '流程id';
COMMENT ON COLUMN mt797103698193940997.f_version IS '乐观锁';
COMMENT ON COLUMN mt797103698193940997.f_flow_task_id IS '流程任务主键';
COMMENT ON COLUMN mt797103698193940997.f_flow_state IS '流程任务状态';

CREATE TABLE mt797379549791781445 (
  inputfield4266e0 VARCHAR(255), 
  inputnumberfield6cf30f DECIMAL(38, 15), 
  selectfield435cd1 VARCHAR(255), 
  f_id VARCHAR(50) NOT NULL, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_flow_id VARCHAR(50), 
  f_version INTEGER DEFAULT 0, 
  f_flow_task_id VARCHAR(50), 
  f_flow_state INTEGER DEFAULT 0,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE mt797379549791781445 IS '表单规则-主表';
COMMENT ON COLUMN mt797379549791781445.inputfield4266e0 IS '姓名';
COMMENT ON COLUMN mt797379549791781445.inputnumberfield6cf30f IS '年龄';
COMMENT ON COLUMN mt797379549791781445.selectfield435cd1 IS '学历';
COMMENT ON COLUMN mt797379549791781445.f_id IS '主键';
COMMENT ON COLUMN mt797379549791781445.f_tenant_id IS '租户id';
COMMENT ON COLUMN mt797379549791781445.f_flow_id IS '流程id';
COMMENT ON COLUMN mt797379549791781445.f_version IS '乐观锁';
COMMENT ON COLUMN mt797379549791781445.f_flow_task_id IS '流程任务主键';
COMMENT ON COLUMN mt797379549791781445.f_flow_state IS '流程任务状态';

CREATE TABLE mt797382937677922885 (
  inputfieldec72ef VARCHAR(255), 
  selectfielddc36df VARCHAR(255), 
  inputnumberfieldd179b0 DECIMAL(38, 15), 
  uploadimgfield61193d TEXT, 
  datepickerfieldc1e9e9 TIMESTAMP(0) WITHOUT TIME ZONE, 
  textareafieldf97659 VARCHAR(255), 
  f_id VARCHAR(50) NOT NULL, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_flow_id VARCHAR(50), 
  f_version INTEGER DEFAULT 0, 
  f_flow_task_id VARCHAR(50), 
  f_flow_state INTEGER DEFAULT 0,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE mt797382937677922885 IS '纵向卡片表格-主表';
COMMENT ON COLUMN mt797382937677922885.inputfieldec72ef IS '商品名称';
COMMENT ON COLUMN mt797382937677922885.selectfielddc36df IS '商品状态';
COMMENT ON COLUMN mt797382937677922885.inputnumberfieldd179b0 IS '商品价格';
COMMENT ON COLUMN mt797382937677922885.uploadimgfield61193d IS '商品图片';
COMMENT ON COLUMN mt797382937677922885.datepickerfieldc1e9e9 IS '上架时间';
COMMENT ON COLUMN mt797382937677922885.textareafieldf97659 IS '商品描述';
COMMENT ON COLUMN mt797382937677922885.f_id IS '主键';
COMMENT ON COLUMN mt797382937677922885.f_tenant_id IS '租户id';
COMMENT ON COLUMN mt797382937677922885.f_flow_id IS '流程id';
COMMENT ON COLUMN mt797382937677922885.f_version IS '乐观锁';
COMMENT ON COLUMN mt797382937677922885.f_flow_task_id IS '流程任务主键';
COMMENT ON COLUMN mt797382937677922885.f_flow_state IS '流程任务状态';

CREATE TABLE mt797382950151782981 (
  inputfieldec72ef VARCHAR(255), 
  selectfielddc36df VARCHAR(255), 
  inputnumberfieldd179b0 DECIMAL(38, 15), 
  uploadimgfield61193d TEXT, 
  datepickerfieldc1e9e9 TIMESTAMP(0) WITHOUT TIME ZONE, 
  textareafieldf97659 VARCHAR(255), 
  f_id VARCHAR(50) NOT NULL, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_flow_id VARCHAR(50), 
  f_version INTEGER DEFAULT 0, 
  f_flow_task_id VARCHAR(50), 
  f_flow_state INTEGER DEFAULT 0,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE mt797382950151782981 IS '横向卡片表格-主表';
COMMENT ON COLUMN mt797382950151782981.inputfieldec72ef IS '商品名称';
COMMENT ON COLUMN mt797382950151782981.selectfielddc36df IS '商品状态';
COMMENT ON COLUMN mt797382950151782981.inputnumberfieldd179b0 IS '商品价格';
COMMENT ON COLUMN mt797382950151782981.uploadimgfield61193d IS '商品图片';
COMMENT ON COLUMN mt797382950151782981.datepickerfieldc1e9e9 IS '上架时间';
COMMENT ON COLUMN mt797382950151782981.textareafieldf97659 IS '商品描述';
COMMENT ON COLUMN mt797382950151782981.f_id IS '主键';
COMMENT ON COLUMN mt797382950151782981.f_tenant_id IS '租户id';
COMMENT ON COLUMN mt797382950151782981.f_flow_id IS '流程id';
COMMENT ON COLUMN mt797382950151782981.f_version IS '乐观锁';
COMMENT ON COLUMN mt797382950151782981.f_flow_task_id IS '流程任务主键';
COMMENT ON COLUMN mt797382950151782981.f_flow_state IS '流程任务状态';

CREATE TABLE mt797437062755123781 (
  inputfieldd38768 VARCHAR(255), 
  inputnumberfield564350 DECIMAL(38, 15), 
  radiofieldfcfa73 VARCHAR(255), 
  f_id VARCHAR(50) NOT NULL, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_flow_id VARCHAR(50), 
  f_version INTEGER DEFAULT 0, 
  f_flow_task_id VARCHAR(50), 
  f_flow_state INTEGER DEFAULT 0,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE mt797437062755123781 IS '跨应用测试表单-主表';
COMMENT ON COLUMN mt797437062755123781.inputfieldd38768 IS '单行输入';
COMMENT ON COLUMN mt797437062755123781.inputnumberfield564350 IS '数字输入';
COMMENT ON COLUMN mt797437062755123781.radiofieldfcfa73 IS '单选框组';
COMMENT ON COLUMN mt797437062755123781.f_id IS '主键';
COMMENT ON COLUMN mt797437062755123781.f_tenant_id IS '租户id';
COMMENT ON COLUMN mt797437062755123781.f_flow_id IS '流程id';
COMMENT ON COLUMN mt797437062755123781.f_version IS '乐观锁';
COMMENT ON COLUMN mt797437062755123781.f_flow_task_id IS '流程任务主键';
COMMENT ON COLUMN mt797437062755123781.f_flow_state IS '流程任务状态';

CREATE TABLE mt797437237917647429 (
  relationformfield75c250 VARCHAR(255), 
  f_id VARCHAR(50) NOT NULL, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_flow_id VARCHAR(50), 
  f_version INTEGER DEFAULT 0, 
  f_flow_task_id VARCHAR(50), 
  f_flow_state INTEGER DEFAULT 0,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE mt797437237917647429 IS '跨应用访问-主表';
COMMENT ON COLUMN mt797437237917647429.relationformfield75c250 IS '访问其他应用表单';
COMMENT ON COLUMN mt797437237917647429.f_id IS '主键';
COMMENT ON COLUMN mt797437237917647429.f_tenant_id IS '租户id';
COMMENT ON COLUMN mt797437237917647429.f_flow_id IS '流程id';
COMMENT ON COLUMN mt797437237917647429.f_version IS '乐观锁';
COMMENT ON COLUMN mt797437237917647429.f_flow_task_id IS '流程任务主键';
COMMENT ON COLUMN mt797437237917647429.f_flow_state IS '流程任务状态';

CREATE TABLE mt797444613244715589 (
  inputfieldfc8164 VARCHAR(255), 
  inputnumberfieldbb7f3d DECIMAL(38, 15), 
  f_id VARCHAR(50) NOT NULL, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_flow_id VARCHAR(50), 
  f_version INTEGER DEFAULT 0, 
  f_flow_task_id VARCHAR(50), 
  f_flow_state INTEGER DEFAULT 0,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE mt797444613244715589 IS '二维码、条形码多组件值联动展示-主表';
COMMENT ON COLUMN mt797444613244715589.inputfieldfc8164 IS '单行输入';
COMMENT ON COLUMN mt797444613244715589.inputnumberfieldbb7f3d IS '数字输入';
COMMENT ON COLUMN mt797444613244715589.f_id IS '主键';
COMMENT ON COLUMN mt797444613244715589.f_tenant_id IS '租户id';
COMMENT ON COLUMN mt797444613244715589.f_flow_id IS '流程id';
COMMENT ON COLUMN mt797444613244715589.f_version IS '乐观锁';
COMMENT ON COLUMN mt797444613244715589.f_flow_task_id IS '流程任务主键';
COMMENT ON COLUMN mt797444613244715589.f_flow_state IS '流程任务状态';

CREATE TABLE mt797460209277600325 (
  selectfield2cc5ab VARCHAR(255), 
  inputfield794699 VARCHAR(255), 
  inputnumberfielde4a29e DECIMAL(38, 15), 
  inputfield2133b4 VARCHAR(255), 
  f_id VARCHAR(50) NOT NULL, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_flow_id VARCHAR(50), 
  f_version INTEGER DEFAULT 0, 
  f_flow_task_id VARCHAR(50), 
  f_flow_state INTEGER DEFAULT 0,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE mt797460209277600325 IS '油耗计算-主表';
COMMENT ON COLUMN mt797460209277600325.selectfield2cc5ab IS '车头型号';
COMMENT ON COLUMN mt797460209277600325.inputfield794699 IS '油耗系数';
COMMENT ON COLUMN mt797460209277600325.inputnumberfielde4a29e IS '行驶里程';
COMMENT ON COLUMN mt797460209277600325.inputfield2133b4 IS '计算油耗';
COMMENT ON COLUMN mt797460209277600325.f_id IS '主键';
COMMENT ON COLUMN mt797460209277600325.f_tenant_id IS '租户id';
COMMENT ON COLUMN mt797460209277600325.f_flow_id IS '流程id';
COMMENT ON COLUMN mt797460209277600325.f_version IS '乐观锁';
COMMENT ON COLUMN mt797460209277600325.f_flow_task_id IS '流程任务主键';
COMMENT ON COLUMN mt797460209277600325.f_flow_state IS '流程任务状态';

CREATE TABLE mt797473624935105093 (
  inputfield40892b VARCHAR(255), 
  inputfieldacd3c9 VARCHAR(255), 
  inputnumberfieldfacaf1 DECIMAL(38, 15), 
  inputnumberfield8d0ad6 DECIMAL(38, 15), 
  f_id VARCHAR(50) NOT NULL, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_flow_id VARCHAR(50), 
  f_version INTEGER DEFAULT 0, 
  f_flow_task_id VARCHAR(50), 
  f_flow_state INTEGER DEFAULT 0,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE mt797473624935105093 IS '信贷信息-主表';
COMMENT ON COLUMN mt797473624935105093.inputfield40892b IS '申请人姓名';
COMMENT ON COLUMN mt797473624935105093.inputfieldacd3c9 IS '申请人身份证号';
COMMENT ON COLUMN mt797473624935105093.inputnumberfieldfacaf1 IS '申请授信金额';
COMMENT ON COLUMN mt797473624935105093.inputnumberfield8d0ad6 IS '申请人月收入';
COMMENT ON COLUMN mt797473624935105093.f_id IS '主键';
COMMENT ON COLUMN mt797473624935105093.f_tenant_id IS '租户id';
COMMENT ON COLUMN mt797473624935105093.f_flow_id IS '流程id';
COMMENT ON COLUMN mt797473624935105093.f_version IS '乐观锁';
COMMENT ON COLUMN mt797473624935105093.f_flow_task_id IS '流程任务主键';
COMMENT ON COLUMN mt797473624935105093.f_flow_state IS '流程任务状态';

CREATE TABLE report_charts (
  id VARCHAR(50) NOT NULL, 
  qybm VARCHAR(255), 
  fxdmc VARCHAR(255), 
  fxdj VARCHAR(255), 
  pgry VARCHAR(255), 
  pgrq VARCHAR(255), 
  fxfxff VARCHAR(255), 
  lece VARCHAR(255), 
  lecc VARCHAR(255), 
  lsl VARCHAR(255), 
  lss VARCHAR(255), 
  pgfxz VARCHAR(255), 
  fprq VARCHAR(255), 
  status VARCHAR(255), 
  createdate VARCHAR(255), 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL,
   PRIMARY KEY (id, f_tenant_id)
);
COMMENT ON TABLE report_charts IS '报表图表';
COMMENT ON COLUMN report_charts.f_tenant_id IS '租户id';

CREATE TABLE report_department (
  id VARCHAR(50) NOT NULL, 
  departmentname VARCHAR(255), 
  departmentnum VARCHAR(11), 
  organizationname VARCHAR(255), 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL,
   PRIMARY KEY (id, f_tenant_id)
);
COMMENT ON TABLE report_department IS '报表部门示例';
COMMENT ON COLUMN report_department.f_tenant_id IS '租户id';

CREATE TABLE report_template (
  f_id VARCHAR(50) NOT NULL, 
  f_version_id VARCHAR(50), 
  f_full_name VARCHAR(200) NOT NULL, 
  f_en_code VARCHAR(50) NOT NULL, 
  f_category VARCHAR(50) NOT NULL, 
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
  f_tenant_id VARCHAR(50) NOT NULL, 
  f_allow_export INTEGER, 
  f_allow_print INTEGER, 
  f_platform_release VARCHAR(100), 
  f_allow_watermark INTEGER, 
  f_watermark_config TEXT, 
  f_system_id VARCHAR(50),
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE report_template IS '报表模板';
COMMENT ON COLUMN report_template.f_id IS '主键';
COMMENT ON COLUMN report_template.f_version_id IS '版本主键';
COMMENT ON COLUMN report_template.f_full_name IS '名称';
COMMENT ON COLUMN report_template.f_en_code IS '编码';
COMMENT ON COLUMN report_template.f_category IS '分类';
COMMENT ON COLUMN report_template.f_description IS '描述或说明';
COMMENT ON COLUMN report_template.f_enabled_mark IS '有效标志';
COMMENT ON COLUMN report_template.f_sort_code IS '排序';
COMMENT ON COLUMN report_template.f_creator_time IS '创建时间';
COMMENT ON COLUMN report_template.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN report_template.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN report_template.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN report_template.f_delete_time IS '删除时间';
COMMENT ON COLUMN report_template.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN report_template.f_delete_mark IS '删除标志';
COMMENT ON COLUMN report_template.f_tenant_id IS '租户id';
COMMENT ON COLUMN report_template.f_allow_export IS '是否导出';
COMMENT ON COLUMN report_template.f_allow_print IS '是否打印';
COMMENT ON COLUMN report_template.f_platform_release IS '发布选中平台';
COMMENT ON COLUMN report_template.f_allow_watermark IS '允许水印';
COMMENT ON COLUMN report_template.f_watermark_config IS '水印配置';
COMMENT ON COLUMN report_template.f_system_id IS '应用id';

CREATE TABLE report_user (
  id VARCHAR(255) NOT NULL, 
  username VARCHAR(255), 
  education VARCHAR(255), 
  sex VARCHAR(255), 
  salary DECIMAL(10, 2), 
  departmentnum VARCHAR(255), 
  peoplenum VARCHAR(255), 
  month INTEGER, 
  year INTEGER, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL,
   PRIMARY KEY (id, f_tenant_id)
);
COMMENT ON TABLE report_user IS '报表用户示例';
COMMENT ON COLUMN report_user.f_tenant_id IS '租户id';

CREATE TABLE report_version (
  f_id VARCHAR(50) NOT NULL, 
  f_template_id VARCHAR(50), 
  f_state INTEGER, 
  f_version INTEGER, 
  f_cells TEXT, 
  f_snapshot TEXT, 
  f_query_list TEXT, 
  f_convert_config TEXT, 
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
  f_tenant_id VARCHAR(50) NOT NULL, 
  f_sort_list TEXT, 
  f_column_list TEXT, 
  f_fence_list TEXT,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE report_version IS '报表版本记录';
COMMENT ON COLUMN report_version.f_id IS '主键';
COMMENT ON COLUMN report_version.f_template_id IS '报表模板id';
COMMENT ON COLUMN report_version.f_state IS '状态：0-设计中，1-启用中，2-已归档';
COMMENT ON COLUMN report_version.f_version IS '版本';
COMMENT ON COLUMN report_version.f_cells IS '模板json';
COMMENT ON COLUMN report_version.f_snapshot IS '模板json';
COMMENT ON COLUMN report_version.f_query_list IS '模板json';
COMMENT ON COLUMN report_version.f_convert_config IS '模板json';
COMMENT ON COLUMN report_version.f_sort_code IS '排序';
COMMENT ON COLUMN report_version.f_description IS '描述或说明';
COMMENT ON COLUMN report_version.f_enabled_mark IS '有效标志';
COMMENT ON COLUMN report_version.f_creator_time IS '创建时间';
COMMENT ON COLUMN report_version.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN report_version.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN report_version.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN report_version.f_delete_time IS '删除时间';
COMMENT ON COLUMN report_version.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN report_version.f_delete_mark IS '删除标志';
COMMENT ON COLUMN report_version.f_tenant_id IS '租户id';
COMMENT ON COLUMN report_version.f_sort_list IS '排序json';
COMMENT ON COLUMN report_version.f_column_list IS '筛选json';
COMMENT ON COLUMN report_version.f_fence_list IS '分栏json';

CREATE TABLE test_carapplication (
  f_id VARCHAR(50) NOT NULL, 
  f_applicationno VARCHAR(50), 
  f_applicant VARCHAR(100), 
  f_applicantdate TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_destination VARCHAR(100), 
  f_startdate TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_enddate TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_vehiclenumber VARCHAR(100), 
  f_driver VARCHAR(100), 
  f_estimated VARCHAR(200), 
  f_entourage VARCHAR(500), 
  f_reasons VARCHAR(300), 
  f_remarks VARCHAR(300), 
  f_creatoruserid VARCHAR(50), 
  f_creatortime TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_lastmodifytime TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_lastmodifyuserid VARCHAR(50), 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE test_carapplication IS '用车申请表';
COMMENT ON COLUMN test_carapplication.f_id IS '主键';
COMMENT ON COLUMN test_carapplication.f_applicationno IS '申请单号';
COMMENT ON COLUMN test_carapplication.f_applicant IS '申请人';
COMMENT ON COLUMN test_carapplication.f_applicantdate IS '申请日期';
COMMENT ON COLUMN test_carapplication.f_destination IS '目的地';
COMMENT ON COLUMN test_carapplication.f_startdate IS '起始时间';
COMMENT ON COLUMN test_carapplication.f_enddate IS '结束时间';
COMMENT ON COLUMN test_carapplication.f_vehiclenumber IS '车辆号码';
COMMENT ON COLUMN test_carapplication.f_driver IS '驾驶员';
COMMENT ON COLUMN test_carapplication.f_estimated IS '预计里程/KM';
COMMENT ON COLUMN test_carapplication.f_entourage IS '随行人员';
COMMENT ON COLUMN test_carapplication.f_reasons IS '用车事由';
COMMENT ON COLUMN test_carapplication.f_remarks IS '备注';
COMMENT ON COLUMN test_carapplication.f_creatoruserid IS '创建用户';
COMMENT ON COLUMN test_carapplication.f_creatortime IS '创建时间';
COMMENT ON COLUMN test_carapplication.f_lastmodifytime IS '修改时间';
COMMENT ON COLUMN test_carapplication.f_lastmodifyuserid IS '修改用户';
COMMENT ON COLUMN test_carapplication.f_tenant_id IS '租户id';

CREATE TABLE test_cost (
  f_id VARCHAR(50) NOT NULL, 
  f_reimbursementid VARCHAR(50), 
  f_cost_classes VARCHAR(200), 
  f_amount DECIMAL(18, 2), 
  f_remarks VARCHAR(200), 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE test_cost IS '费用明细表';
COMMENT ON COLUMN test_cost.f_id IS '主键';
COMMENT ON COLUMN test_cost.f_reimbursementid IS '主表主键';
COMMENT ON COLUMN test_cost.f_cost_classes IS '费用类别';
COMMENT ON COLUMN test_cost.f_amount IS '报销金额';
COMMENT ON COLUMN test_cost.f_remarks IS '备注';
COMMENT ON COLUMN test_cost.f_tenant_id IS '租户id';

CREATE TABLE test_customer (
  f_id VARCHAR(50) NOT NULL, 
  f_sortcode VARCHAR(50), 
  f_depname VARCHAR(255), 
  f_username VARCHAR(50), 
  f_type VARCHAR(50), 
  f_grade VARCHAR(50), 
  f_customername VARCHAR(200), 
  f_leveladdress VARCHAR(500), 
  f_channel VARCHAR(200), 
  f_trade VARCHAR(200), 
  f_nature VARCHAR(500), 
  f_model VARCHAR(500), 
  f_address VARCHAR(500), 
  f_creatortime TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_creatoruserid VARCHAR(50), 
  f_lastmodifytime TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_lastmodifyuserid VARCHAR(50), 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_flow_id VARCHAR(50), 
  f_flow_task_id VARCHAR(50), 
  f_inte_assistant INTEGER, 
  f_flow_state INTEGER,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE test_customer IS '大客户信息表';
COMMENT ON COLUMN test_customer.f_id IS '主键';
COMMENT ON COLUMN test_customer.f_sortcode IS '序号';
COMMENT ON COLUMN test_customer.f_depname IS '所属部门';
COMMENT ON COLUMN test_customer.f_username IS '业务员姓名';
COMMENT ON COLUMN test_customer.f_type IS '客户类型';
COMMENT ON COLUMN test_customer.f_grade IS '客户等级';
COMMENT ON COLUMN test_customer.f_customername IS '客户全称';
COMMENT ON COLUMN test_customer.f_leveladdress IS '省份';
COMMENT ON COLUMN test_customer.f_channel IS '渠道全称';
COMMENT ON COLUMN test_customer.f_trade IS '行业';
COMMENT ON COLUMN test_customer.f_nature IS '企业性质';
COMMENT ON COLUMN test_customer.f_model IS '企业规模';
COMMENT ON COLUMN test_customer.f_address IS '企业地址（详细地址）';
COMMENT ON COLUMN test_customer.f_creatortime IS '创建时间';
COMMENT ON COLUMN test_customer.f_creatoruserid IS '创建用户';
COMMENT ON COLUMN test_customer.f_lastmodifytime IS '修改时间';
COMMENT ON COLUMN test_customer.f_lastmodifyuserid IS '修改用户';
COMMENT ON COLUMN test_customer.f_tenant_id IS '租户id';
COMMENT ON COLUMN test_customer.f_flow_id IS '流程id';
COMMENT ON COLUMN test_customer.f_flow_task_id IS '流程任务主键';
COMMENT ON COLUMN test_customer.f_inte_assistant IS '集成助手数据标识';
COMMENT ON COLUMN test_customer.f_flow_state IS '流程任务状态';

CREATE TABLE test_details (
  f_id VARCHAR(50) NOT NULL, 
  f_receivableid VARCHAR(50), 
  f_month VARCHAR(200), 
  f_rent DECIMAL(18, 2), 
  f_water_rent DECIMAL(18, 2), 
  f_powerrate DECIMAL(18, 2), 
  f_property DECIMAL(18, 2), 
  f_cleaning DECIMAL(18, 2), 
  f_pollutant DECIMAL(18, 2), 
  f_totalbilling DECIMAL(18, 2), 
  f_creatortime TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_creatoruserid VARCHAR(50), 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE test_details IS '应收费用明细表';
COMMENT ON COLUMN test_details.f_id IS '主键';
COMMENT ON COLUMN test_details.f_receivableid IS '主表主键';
COMMENT ON COLUMN test_details.f_month IS '缴费月份';
COMMENT ON COLUMN test_details.f_rent IS '房租';
COMMENT ON COLUMN test_details.f_water_rent IS '水费';
COMMENT ON COLUMN test_details.f_powerrate IS '电费';
COMMENT ON COLUMN test_details.f_property IS '物业费';
COMMENT ON COLUMN test_details.f_cleaning IS '垃圾费';
COMMENT ON COLUMN test_details.f_pollutant IS '排污费';
COMMENT ON COLUMN test_details.f_totalbilling IS '累计应收费用';
COMMENT ON COLUMN test_details.f_creatortime IS '创建时间';
COMMENT ON COLUMN test_details.f_creatoruserid IS '创建用户';
COMMENT ON COLUMN test_details.f_tenant_id IS '租户id';

CREATE TABLE test_position (
  f_id VARCHAR(50) NOT NULL, 
  f_applys VARCHAR(50), 
  f_dep_name VARCHAR(255), 
  f_station_name VARCHAR(100), 
  f_arrival_date date, 
  f_drade VARCHAR(50), 
  f_worknature VARCHAR(100), 
  f_stationpay VARCHAR(100), 
  f_add_number VARCHAR(50), 
  f_education VARCHAR(50), 
  f_gender VARCHAR(50), 
  f_working_seniority VARCHAR(100), 
  f_marriage VARCHAR(50), 
  f_age VARCHAR(50), 
  f_stationpays VARCHAR(100), 
  f_duty VARCHAR(50), 
  f_stationask VARCHAR(50), 
  f_stationkey VARCHAR(50), 
  f_creator_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_creator_userid VARCHAR(50), 
  f_lastmodify_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_lastmodify_userid VARCHAR(50), 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_flow_id VARCHAR(50), 
  f_flow_task_id VARCHAR(50), 
  f_inte_assistant INTEGER,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE test_position IS '招聘表';
COMMENT ON COLUMN test_position.f_id IS '主键';
COMMENT ON COLUMN test_position.f_applys IS '申请人';
COMMENT ON COLUMN test_position.f_dep_name IS '所属部门';
COMMENT ON COLUMN test_position.f_station_name IS '岗位名称';
COMMENT ON COLUMN test_position.f_arrival_date IS '期望到岗日期';
COMMENT ON COLUMN test_position.f_drade IS '优先级';
COMMENT ON COLUMN test_position.f_worknature IS '工作性质';
COMMENT ON COLUMN test_position.f_stationpay IS '岗位平均薪资';
COMMENT ON COLUMN test_position.f_add_number IS '增补原因';
COMMENT ON COLUMN test_position.f_education IS '最低学历';
COMMENT ON COLUMN test_position.f_gender IS '性别';
COMMENT ON COLUMN test_position.f_working_seniority IS '工作经验年限';
COMMENT ON COLUMN test_position.f_marriage IS '婚姻状况';
COMMENT ON COLUMN test_position.f_age IS '年龄范围';
COMMENT ON COLUMN test_position.f_stationpays IS '薪资范围';
COMMENT ON COLUMN test_position.f_duty IS '职责描述';
COMMENT ON COLUMN test_position.f_stationask IS '岗位要求';
COMMENT ON COLUMN test_position.f_stationkey IS '岗位关键字';
COMMENT ON COLUMN test_position.f_creator_time IS '创建时间';
COMMENT ON COLUMN test_position.f_creator_userid IS '创建用户';
COMMENT ON COLUMN test_position.f_lastmodify_time IS '修改时间';
COMMENT ON COLUMN test_position.f_lastmodify_userid IS '修改用户';
COMMENT ON COLUMN test_position.f_tenant_id IS '租户id';
COMMENT ON COLUMN test_position.f_flow_id IS '流程id';
COMMENT ON COLUMN test_position.f_flow_task_id IS '流程任务主键';
COMMENT ON COLUMN test_position.f_inte_assistant IS '集成助手数据标识';

CREATE TABLE test_projects (
  f_id VARCHAR(50) NOT NULL, 
  f_flowid VARCHAR(50), 
  f_projectname VARCHAR(200), 
  f_projecttype VARCHAR(10), 
  f_projectcode VARCHAR(50), 
  f_projectfunding DECIMAL(18, 2), 
  f_depname VARCHAR(255), 
  f_person VARCHAR(100), 
  f_degree VARCHAR(10), 
  f_creatortime TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_creatoruserid VARCHAR(50), 
  f_lastmodifytime TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_lastmodifyuserid VARCHAR(50), 
  billno VARCHAR(50), 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_flow_task_id VARCHAR(50), 
  f_flow_id VARCHAR(50),
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE test_projects IS '项目立项申请表';
COMMENT ON COLUMN test_projects.f_id IS '主键';
COMMENT ON COLUMN test_projects.f_flowid IS '流程主键';
COMMENT ON COLUMN test_projects.f_projectname IS '项目名称';
COMMENT ON COLUMN test_projects.f_projecttype IS '项目类型';
COMMENT ON COLUMN test_projects.f_projectcode IS '项目编号';
COMMENT ON COLUMN test_projects.f_projectfunding IS '项目经费';
COMMENT ON COLUMN test_projects.f_depname IS '负责部门';
COMMENT ON COLUMN test_projects.f_person IS '负责人';
COMMENT ON COLUMN test_projects.f_degree IS '项目密级';
COMMENT ON COLUMN test_projects.f_creatortime IS '创建时间';
COMMENT ON COLUMN test_projects.f_creatoruserid IS '创建用户';
COMMENT ON COLUMN test_projects.f_lastmodifytime IS '修改时间';
COMMENT ON COLUMN test_projects.f_lastmodifyuserid IS '修改用户';
COMMENT ON COLUMN test_projects.billno IS '单据规则';
COMMENT ON COLUMN test_projects.f_tenant_id IS '租户id';
COMMENT ON COLUMN test_projects.f_flow_task_id IS '流程任务主键';
COMMENT ON COLUMN test_projects.f_flow_id IS '流程id';

CREATE TABLE test_purchase (
  f_id VARCHAR(50) NOT NULL, 
  f_purchase_number VARCHAR(50), 
  f_sort_code VARCHAR(50), 
  f_applys VARCHAR(50), 
  f_dep_name VARCHAR(255), 
  f_purchase TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_reasons VARCHAR(100), 
  f_remarks VARCHAR(500), 
  f_creatortime TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_creatoruserid VARCHAR(50), 
  f_lastmodifytime TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_lastmodifyuserid VARCHAR(50), 
  f_descz BIGINT, 
  f_sasa time WITHOUT TIME ZONE, 
  f_asad INTEGER, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_flow_id VARCHAR(50), 
  f_flow_task_id VARCHAR(50), 
  f_inte_assistant INTEGER,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE test_purchase IS '采购申请表';
COMMENT ON COLUMN test_purchase.f_id IS '主键';
COMMENT ON COLUMN test_purchase.f_purchase_number IS '采购单号';
COMMENT ON COLUMN test_purchase.f_sort_code IS '排序';
COMMENT ON COLUMN test_purchase.f_applys IS '采购申请人';
COMMENT ON COLUMN test_purchase.f_dep_name IS '所属部门';
COMMENT ON COLUMN test_purchase.f_purchase IS '采购申请日期';
COMMENT ON COLUMN test_purchase.f_reasons IS '采购原因';
COMMENT ON COLUMN test_purchase.f_remarks IS '备注';
COMMENT ON COLUMN test_purchase.f_creatortime IS '创建时间';
COMMENT ON COLUMN test_purchase.f_creatoruserid IS '创建用户';
COMMENT ON COLUMN test_purchase.f_lastmodifytime IS '修改时间';
COMMENT ON COLUMN test_purchase.f_lastmodifyuserid IS '修改用户';
COMMENT ON COLUMN test_purchase.f_tenant_id IS '租户id';
COMMENT ON COLUMN test_purchase.f_flow_id IS '流程id';
COMMENT ON COLUMN test_purchase.f_flow_task_id IS '流程任务主键';
COMMENT ON COLUMN test_purchase.f_inte_assistant IS '集成助手数据标识';

CREATE TABLE test_purchase_form (
  f_id VARCHAR(50) NOT NULL, 
  f_flowid VARCHAR(50), 
  f_supplier_code VARCHAR(50), 
  f_sortcode VARCHAR(50), 
  f_buyer VARCHAR(50), 
  f_depname VARCHAR(255), 
  f_purchase_date TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_statuss VARCHAR(100), 
  f_totals DECIMAL(38), 
  f_supplier VARCHAR(100), 
  f_phone VARCHAR(50), 
  f_add_ress VARCHAR(200), 
  f_creator_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_creatoruserid VARCHAR(50), 
  f_lastmodifytime TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_lastmodifyuserid VARCHAR(50), 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_flow_task_id VARCHAR(50), 
  f_flow_id VARCHAR(50),
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE test_purchase_form IS '采购订单表';
COMMENT ON COLUMN test_purchase_form.f_id IS '主键';
COMMENT ON COLUMN test_purchase_form.f_flowid IS '流程主键';
COMMENT ON COLUMN test_purchase_form.f_supplier_code IS '供应商识别码';
COMMENT ON COLUMN test_purchase_form.f_sortcode IS '排序';
COMMENT ON COLUMN test_purchase_form.f_buyer IS '采购员';
COMMENT ON COLUMN test_purchase_form.f_depname IS '所属部门';
COMMENT ON COLUMN test_purchase_form.f_purchase_date IS '采购日期';
COMMENT ON COLUMN test_purchase_form.f_statuss IS '入库状态';
COMMENT ON COLUMN test_purchase_form.f_totals IS '订单合计金额';
COMMENT ON COLUMN test_purchase_form.f_supplier IS '供应商对接人';
COMMENT ON COLUMN test_purchase_form.f_phone IS '联系电话';
COMMENT ON COLUMN test_purchase_form.f_add_ress IS '收货地址';
COMMENT ON COLUMN test_purchase_form.f_creator_time IS '创建时间';
COMMENT ON COLUMN test_purchase_form.f_creatoruserid IS '创建用户';
COMMENT ON COLUMN test_purchase_form.f_lastmodifytime IS '修改时间';
COMMENT ON COLUMN test_purchase_form.f_lastmodifyuserid IS '修改用户';
COMMENT ON COLUMN test_purchase_form.f_tenant_id IS '租户id';
COMMENT ON COLUMN test_purchase_form.f_flow_task_id IS '流程任务主键';
COMMENT ON COLUMN test_purchase_form.f_flow_id IS '流程id';

CREATE TABLE test_purchase_form_order (
  f_id VARCHAR(50) NOT NULL, 
  f_purchase_id VARCHAR(50), 
  f_product VARCHAR(50), 
  f_product_name_2 VARCHAR(50), 
  f_product_code VARCHAR(50), 
  f_product_category VARCHAR(50), 
  f_specifications VARCHAR(50), 
  f_unit DECIMAL(18, 2), 
  f_unitprice DECIMAL(18, 2), 
  f_discount DECIMAL(18, 2), 
  f_actualunit_price_name DECIMAL(18, 2), 
  f_numbers DECIMAL(18, 2), 
  f_creatortime TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_creatoruserid VARCHAR(50), 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE test_purchase_form_order IS '采购订单明细表';
COMMENT ON COLUMN test_purchase_form_order.f_id IS '主键';
COMMENT ON COLUMN test_purchase_form_order.f_purchase_id IS '主表主键';
COMMENT ON COLUMN test_purchase_form_order.f_product IS '产品';
COMMENT ON COLUMN test_purchase_form_order.f_product_name_2 IS '产品名称';
COMMENT ON COLUMN test_purchase_form_order.f_product_code IS '产品编码';
COMMENT ON COLUMN test_purchase_form_order.f_product_category IS '产品分类';
COMMENT ON COLUMN test_purchase_form_order.f_specifications IS '规格';
COMMENT ON COLUMN test_purchase_form_order.f_unit IS '单位';
COMMENT ON COLUMN test_purchase_form_order.f_unitprice IS '单价';
COMMENT ON COLUMN test_purchase_form_order.f_discount IS '折扣（%）';
COMMENT ON COLUMN test_purchase_form_order.f_actualunit_price_name IS '实际单价（元）';
COMMENT ON COLUMN test_purchase_form_order.f_numbers IS '数量';
COMMENT ON COLUMN test_purchase_form_order.f_creatortime IS '创建时间';
COMMENT ON COLUMN test_purchase_form_order.f_creatoruserid IS '创建用户';
COMMENT ON COLUMN test_purchase_form_order.f_tenant_id IS '租户id';

CREATE TABLE test_purchaseorder (
  f_id VARCHAR(50) NOT NULL, 
  f_purchaseid VARCHAR(50), 
  f_product VARCHAR(50), 
  f_product_name VARCHAR(50), 
  f_product_code VARCHAR(50), 
  f_product_category VARCHAR(50), 
  f_specifications VARCHAR(100), 
  f_unit VARCHAR(50), 
  f_numbers DECIMAL(18, 2), 
  f_creatortime TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_creatoruserid VARCHAR(50), 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE test_purchaseorder IS '采购单明细表';
COMMENT ON COLUMN test_purchaseorder.f_id IS '主键';
COMMENT ON COLUMN test_purchaseorder.f_purchaseid IS '主表主键';
COMMENT ON COLUMN test_purchaseorder.f_product IS '产品';
COMMENT ON COLUMN test_purchaseorder.f_product_name IS '产品名称';
COMMENT ON COLUMN test_purchaseorder.f_product_code IS '产品编码';
COMMENT ON COLUMN test_purchaseorder.f_product_category IS '产品分类';
COMMENT ON COLUMN test_purchaseorder.f_specifications IS '规格';
COMMENT ON COLUMN test_purchaseorder.f_unit IS 'F_Unit';
COMMENT ON COLUMN test_purchaseorder.f_numbers IS '数量';
COMMENT ON COLUMN test_purchaseorder.f_creatortime IS '创建时间';
COMMENT ON COLUMN test_purchaseorder.f_creatoruserid IS '创建用户';
COMMENT ON COLUMN test_purchaseorder.f_tenant_id IS '租户id';

CREATE TABLE test_receivable (
  f_id VARCHAR(50) NOT NULL, 
  f_building VARCHAR(100), 
  f_room VARCHAR(100), 
  f_company_name VARCHAR(50), 
  f_userid VARCHAR(50), 
  f_phone VARCHAR(50), 
  f_ost VARCHAR(50), 
  f_sort_code BIGINT, 
  f_enabledmark INTEGER, 
  f_creatortime TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_creatoruserid VARCHAR(50), 
  f_lastmodifytime TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_lastmodifyuserid VARCHAR(50), 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_version INTEGER, 
  f_flowtaskid VARCHAR(50), 
  f_flow_id VARCHAR(50), 
  f_flow_task_id VARCHAR(50), 
  f_inte_assistant INTEGER, 
  f_flow_state INTEGER,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE test_receivable IS '应收费用主表';
COMMENT ON COLUMN test_receivable.f_id IS '主键';
COMMENT ON COLUMN test_receivable.f_building IS '楼宇号';
COMMENT ON COLUMN test_receivable.f_room IS '房间号';
COMMENT ON COLUMN test_receivable.f_company_name IS '公司名称';
COMMENT ON COLUMN test_receivable.f_userid IS '对接人';
COMMENT ON COLUMN test_receivable.f_phone IS '联系方式';
COMMENT ON COLUMN test_receivable.f_ost IS '职务';
COMMENT ON COLUMN test_receivable.f_sort_code IS '排序';
COMMENT ON COLUMN test_receivable.f_enabledmark IS '有效标志';
COMMENT ON COLUMN test_receivable.f_creatortime IS '创建时间';
COMMENT ON COLUMN test_receivable.f_creatoruserid IS '创建用户';
COMMENT ON COLUMN test_receivable.f_lastmodifytime IS '修改时间';
COMMENT ON COLUMN test_receivable.f_lastmodifyuserid IS '修改用户';
COMMENT ON COLUMN test_receivable.f_tenant_id IS '租户id';
COMMENT ON COLUMN test_receivable.f_version IS '乐观锁';
COMMENT ON COLUMN test_receivable.f_flowtaskid IS '流程任务主键';
COMMENT ON COLUMN test_receivable.f_flow_id IS '流程id';
COMMENT ON COLUMN test_receivable.f_flow_task_id IS '流程任务主键';
COMMENT ON COLUMN test_receivable.f_inte_assistant IS '集成助手数据标识';
COMMENT ON COLUMN test_receivable.f_flow_state IS '流程任务状态';

CREATE TABLE test_reimbursement (
  f_id VARCHAR(50) NOT NULL, 
  f_reimburse_ment VARCHAR(50), 
  f_reimbursement_date_ap VARCHAR(50), 
  f_userid VARCHAR(200), 
  f_dep_name VARCHAR(255), 
  f_totala_mount DECIMAL(18, 2), 
  f_reasons VARCHAR(300), 
  f_remarks VARCHAR(500), 
  f_creatortime TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_creatoruserid VARCHAR(50), 
  f_lastmodify_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_lastmodify_userid VARCHAR(50), 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE test_reimbursement IS '财务报销信息表';
COMMENT ON COLUMN test_reimbursement.f_id IS '主键';
COMMENT ON COLUMN test_reimbursement.f_reimburse_ment IS '报销单号';
COMMENT ON COLUMN test_reimbursement.f_reimbursement_date_ap IS '项目名称';
COMMENT ON COLUMN test_reimbursement.f_userid IS '报销人';
COMMENT ON COLUMN test_reimbursement.f_dep_name IS '所属部门';
COMMENT ON COLUMN test_reimbursement.f_totala_mount IS '总金额';
COMMENT ON COLUMN test_reimbursement.f_reasons IS '报销事由';
COMMENT ON COLUMN test_reimbursement.f_remarks IS '备注';
COMMENT ON COLUMN test_reimbursement.f_creatortime IS '创建时间';
COMMENT ON COLUMN test_reimbursement.f_creatoruserid IS '创建用户';
COMMENT ON COLUMN test_reimbursement.f_lastmodify_time IS '修改时间';
COMMENT ON COLUMN test_reimbursement.f_lastmodify_userid IS '修改用户';
COMMENT ON COLUMN test_reimbursement.f_tenant_id IS '租户id';

CREATE TABLE test_subpackage (
  f_id VARCHAR(50) NOT NULL, 
  f_sort_code BIGINT, 
  f_applys VARCHAR(500), 
  f_arrival_date TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_project_s VARCHAR(200), 
  f_dep_name_a VARCHAR(255), 
  f_contractor VARCHAR(100), 
  f_signer VARCHAR(100), 
  f_firstparty VARCHAR(300), 
  f_contract VARCHAR(100), 
  f_contract_number VARCHAR(100), 
  f_contract_date TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_start_date_aa TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_enddate_qp TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_contract_money DECIMAL(18, 2), 
  f_remarks VARCHAR(1000), 
  f_fujian TEXT, 
  f_invoiced DECIMAL(18, 2), 
  f_creatoruserid VARCHAR(50), 
  f_creatortime TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_lastmodifytime TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_lastmodifyuserid VARCHAR(50), 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_flowid VARCHAR(50), 
  f_flow_task_id VARCHAR(50), 
  f_flow_id VARCHAR(50),
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE test_subpackage IS '分包合同表';
COMMENT ON COLUMN test_subpackage.f_id IS '主键';
COMMENT ON COLUMN test_subpackage.f_sort_code IS '序号';
COMMENT ON COLUMN test_subpackage.f_applys IS '填单人';
COMMENT ON COLUMN test_subpackage.f_arrival_date IS '填单日期';
COMMENT ON COLUMN test_subpackage.f_project_s IS '所属项目';
COMMENT ON COLUMN test_subpackage.f_dep_name_a IS '所属部门';
COMMENT ON COLUMN test_subpackage.f_contractor IS '承包方';
COMMENT ON COLUMN test_subpackage.f_signer IS '合同签订人';
COMMENT ON COLUMN test_subpackage.f_firstparty IS '客户名称';
COMMENT ON COLUMN test_subpackage.f_contract IS '合同';
COMMENT ON COLUMN test_subpackage.f_contract_number IS '合同编号';
COMMENT ON COLUMN test_subpackage.f_contract_date IS '合同签订日期';
COMMENT ON COLUMN test_subpackage.f_start_date_aa IS '开始日期';
COMMENT ON COLUMN test_subpackage.f_enddate_qp IS '结束日期';
COMMENT ON COLUMN test_subpackage.f_contract_money IS '合同金额';
COMMENT ON COLUMN test_subpackage.f_remarks IS '备注';
COMMENT ON COLUMN test_subpackage.f_fujian IS '附件';
COMMENT ON COLUMN test_subpackage.f_invoiced IS '已付款金额';
COMMENT ON COLUMN test_subpackage.f_creatoruserid IS '创建用户';
COMMENT ON COLUMN test_subpackage.f_creatortime IS '创建时间';
COMMENT ON COLUMN test_subpackage.f_lastmodifytime IS '修改时间';
COMMENT ON COLUMN test_subpackage.f_lastmodifyuserid IS '修改用户';
COMMENT ON COLUMN test_subpackage.f_tenant_id IS '租户id';
COMMENT ON COLUMN test_subpackage.f_flowid IS '流程id';
COMMENT ON COLUMN test_subpackage.f_flow_task_id IS '流程任务主键';
COMMENT ON COLUMN test_subpackage.f_flow_id IS '流程id';

CREATE TABLE test_vehicleinfo (
  f_id VARCHAR(50) NOT NULL, 
  f_sortcode VARCHAR(50), 
  f_numberplate VARCHAR(50), 
  f_brand VARCHAR(50), 
  f_model VARCHAR(50), 
  f_type VARCHAR(50), 
  f_colour VARCHAR(50), 
  f_number VARCHAR(50), 
  f_purchaseprice VARCHAR(50), 
  f_purchasedate TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_subordinate VARCHAR(50), 
  f_depname VARCHAR(255), 
  f_enablemark VARCHAR(50), 
  f_mileagetraveled VARCHAR(50), 
  f_credentials VARCHAR(50), 
  f_remarks VARCHAR(500), 
  f_creatortime TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_creatoruserid VARCHAR(50), 
  f_lastmodifytime TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_lastmodifyuserid VARCHAR(50), 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE test_vehicleinfo IS '车辆信息表';
COMMENT ON COLUMN test_vehicleinfo.f_id IS '主键';
COMMENT ON COLUMN test_vehicleinfo.f_sortcode IS '序号';
COMMENT ON COLUMN test_vehicleinfo.f_numberplate IS '车辆号牌';
COMMENT ON COLUMN test_vehicleinfo.f_brand IS '车辆品牌';
COMMENT ON COLUMN test_vehicleinfo.f_model IS '车辆型号';
COMMENT ON COLUMN test_vehicleinfo.f_type IS '车辆类型';
COMMENT ON COLUMN test_vehicleinfo.f_colour IS '车身颜色';
COMMENT ON COLUMN test_vehicleinfo.f_number IS '乘坐人数';
COMMENT ON COLUMN test_vehicleinfo.f_purchaseprice IS '购置价格';
COMMENT ON COLUMN test_vehicleinfo.f_purchasedate IS '购置日期';
COMMENT ON COLUMN test_vehicleinfo.f_subordinate IS '所属领导';
COMMENT ON COLUMN test_vehicleinfo.f_depname IS '所属部门';
COMMENT ON COLUMN test_vehicleinfo.f_enablemark IS '车辆状态';
COMMENT ON COLUMN test_vehicleinfo.f_mileagetraveled IS '已行驶里程/KM';
COMMENT ON COLUMN test_vehicleinfo.f_credentials IS '随车证件';
COMMENT ON COLUMN test_vehicleinfo.f_remarks IS '其他信息';
COMMENT ON COLUMN test_vehicleinfo.f_creatortime IS '创建时间';
COMMENT ON COLUMN test_vehicleinfo.f_creatoruserid IS '创建用户';
COMMENT ON COLUMN test_vehicleinfo.f_lastmodifytime IS '修改时间';
COMMENT ON COLUMN test_vehicleinfo.f_lastmodifyuserid IS '修改用户';
COMMENT ON COLUMN test_vehicleinfo.f_tenant_id IS '租户id';

CREATE TABLE test_warehousing (
  f_id VARCHAR(50) NOT NULL, 
  f_purchase_number VARCHAR(50), 
  f_sort_code VARCHAR(50), 
  f_applys VARCHAR(50), 
  f_dep_name VARCHAR(255), 
  f_purchase TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_creator_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_creator_userid VARCHAR(50), 
  f_lastmodify_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_lastmodifyuserid VARCHAR(50), 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE test_warehousing IS '采购入库表';
COMMENT ON COLUMN test_warehousing.f_id IS '主键';
COMMENT ON COLUMN test_warehousing.f_purchase_number IS '入库单号';
COMMENT ON COLUMN test_warehousing.f_sort_code IS '排序';
COMMENT ON COLUMN test_warehousing.f_applys IS '入库员';
COMMENT ON COLUMN test_warehousing.f_dep_name IS '所属部门';
COMMENT ON COLUMN test_warehousing.f_purchase IS '入库日期';
COMMENT ON COLUMN test_warehousing.f_creator_time IS '创建时间';
COMMENT ON COLUMN test_warehousing.f_creator_userid IS '创建用户';
COMMENT ON COLUMN test_warehousing.f_lastmodify_time IS '修改时间';
COMMENT ON COLUMN test_warehousing.f_lastmodifyuserid IS '修改用户';
COMMENT ON COLUMN test_warehousing.f_tenant_id IS '租户id';

CREATE TABLE test_warehousingorder (
  f_id VARCHAR(50) NOT NULL, 
  f_purchaseid VARCHAR(50), 
  f_product VARCHAR(50), 
  f_product_name VARCHAR(50), 
  f_product_code VARCHAR(50), 
  f_product_category_bb VARCHAR(50), 
  f_specifications VARCHAR(100), 
  f_unit VARCHAR(50), 
  f_actualunitprice DECIMAL(18, 2), 
  f_numbers DECIMAL(18, 2), 
  f_creator_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_creatoruserid VARCHAR(50), 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE test_warehousingorder IS '入库单明细表';
COMMENT ON COLUMN test_warehousingorder.f_id IS '主键';
COMMENT ON COLUMN test_warehousingorder.f_purchaseid IS '主表主键';
COMMENT ON COLUMN test_warehousingorder.f_product IS '产品';
COMMENT ON COLUMN test_warehousingorder.f_product_name IS '产品名称';
COMMENT ON COLUMN test_warehousingorder.f_product_code IS '产品编码';
COMMENT ON COLUMN test_warehousingorder.f_product_category_bb IS '产品分类';
COMMENT ON COLUMN test_warehousingorder.f_specifications IS '规格';
COMMENT ON COLUMN test_warehousingorder.f_unit IS '单位';
COMMENT ON COLUMN test_warehousingorder.f_actualunitprice IS '单价';
COMMENT ON COLUMN test_warehousingorder.f_numbers IS '采购数量';
COMMENT ON COLUMN test_warehousingorder.f_creator_time IS '创建时间';
COMMENT ON COLUMN test_warehousingorder.f_creatoruserid IS '创建用户';
COMMENT ON COLUMN test_warehousingorder.f_tenant_id IS '租户id';

CREATE TABLE undo_log (
  id BIGINT GENERATED BY DEFAULT AS IDENTITY NOT NULL, 
  branch_id BIGINT NOT NULL, 
  xid VARCHAR(100) NOT NULL, 
  context VARCHAR(128) NOT NULL, 
  rollback_info BYTEA NOT NULL, 
  log_status INTEGER NOT NULL, 
  log_created TIMESTAMP(0) WITHOUT TIME ZONE, 
  log_modified TIMESTAMP(0) WITHOUT TIME ZONE, 
  ext VARCHAR(100), 
  f_tenant_id VARCHAR(50),
   PRIMARY KEY (id)
);
COMMENT ON TABLE undo_log IS '事务表';
COMMENT ON COLUMN undo_log.f_tenant_id IS '租户id';

CREATE TABLE wform_applybanquet (
  f_id VARCHAR(50) NOT NULL, 
  f_flowid VARCHAR(50), 
  f_flowtitle VARCHAR(50), 
  f_flowurgent INTEGER, 
  f_billno VARCHAR(50), 
  f_applyuser VARCHAR(50), 
  f_position VARCHAR(50), 
  f_applydate TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_banquetnum VARCHAR(50), 
  f_banquetpeople TEXT, 
  f_total VARCHAR(50), 
  f_place VARCHAR(50), 
  f_expectedcost DECIMAL(18, 2), 
  f_description TEXT, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_flow_id VARCHAR(50),
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE wform_applybanquet IS '宴请申请';
COMMENT ON COLUMN wform_applybanquet.f_id IS '自然主键';
COMMENT ON COLUMN wform_applybanquet.f_flowid IS '流程主键';
COMMENT ON COLUMN wform_applybanquet.f_flowtitle IS '流程标题';
COMMENT ON COLUMN wform_applybanquet.f_flowurgent IS '紧急程度';
COMMENT ON COLUMN wform_applybanquet.f_billno IS '流程单据';
COMMENT ON COLUMN wform_applybanquet.f_applyuser IS '申请人员';
COMMENT ON COLUMN wform_applybanquet.f_position IS '所属职务';
COMMENT ON COLUMN wform_applybanquet.f_applydate IS '申请日期';
COMMENT ON COLUMN wform_applybanquet.f_banquetnum IS '宴请人数';
COMMENT ON COLUMN wform_applybanquet.f_banquetpeople IS '宴请人员';
COMMENT ON COLUMN wform_applybanquet.f_total IS '人员总数';
COMMENT ON COLUMN wform_applybanquet.f_place IS '宴请地点';
COMMENT ON COLUMN wform_applybanquet.f_expectedcost IS '预计费用';
COMMENT ON COLUMN wform_applybanquet.f_description IS '备注';
COMMENT ON COLUMN wform_applybanquet.f_tenant_id IS '租户id';
COMMENT ON COLUMN wform_applybanquet.f_flow_id IS '流程id';

CREATE TABLE wform_applydelivergoods (
  f_id VARCHAR(50) NOT NULL, 
  f_flowid VARCHAR(50), 
  f_flowtitle VARCHAR(50), 
  f_flowurgent INTEGER, 
  f_billno VARCHAR(50), 
  f_customername VARCHAR(50), 
  f_contacts VARCHAR(50), 
  f_contactphone VARCHAR(50), 
  f_customeraddres VARCHAR(50), 
  f_goodsbelonged VARCHAR(50), 
  f_invoicedate TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_freightcompany VARCHAR(50), 
  f_deliverytype VARCHAR(50), 
  f_rransportnum VARCHAR(50), 
  f_freightcharges DECIMAL(18, 2), 
  f_cargoinsurance DECIMAL(18, 2), 
  f_description TEXT, 
  f_invoicevalue DECIMAL(18, 2), 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_flow_id VARCHAR(50),
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE wform_applydelivergoods IS '发货申请单';
COMMENT ON COLUMN wform_applydelivergoods.f_id IS '自然主键';
COMMENT ON COLUMN wform_applydelivergoods.f_flowid IS '流程主键';
COMMENT ON COLUMN wform_applydelivergoods.f_flowtitle IS '流程标题';
COMMENT ON COLUMN wform_applydelivergoods.f_flowurgent IS '紧急程度';
COMMENT ON COLUMN wform_applydelivergoods.f_billno IS '流程单据';
COMMENT ON COLUMN wform_applydelivergoods.f_customername IS '客户名称';
COMMENT ON COLUMN wform_applydelivergoods.f_contacts IS '联系人';
COMMENT ON COLUMN wform_applydelivergoods.f_contactphone IS '联系电话';
COMMENT ON COLUMN wform_applydelivergoods.f_customeraddres IS '客户地址';
COMMENT ON COLUMN wform_applydelivergoods.f_goodsbelonged IS '货品所属';
COMMENT ON COLUMN wform_applydelivergoods.f_invoicedate IS '发货日期';
COMMENT ON COLUMN wform_applydelivergoods.f_freightcompany IS '货运公司';
COMMENT ON COLUMN wform_applydelivergoods.f_deliverytype IS '发货类型';
COMMENT ON COLUMN wform_applydelivergoods.f_rransportnum IS '货运单号';
COMMENT ON COLUMN wform_applydelivergoods.f_freightcharges IS '货运费';
COMMENT ON COLUMN wform_applydelivergoods.f_cargoinsurance IS '保险金额';
COMMENT ON COLUMN wform_applydelivergoods.f_description IS '备注';
COMMENT ON COLUMN wform_applydelivergoods.f_invoicevalue IS '发货金额';
COMMENT ON COLUMN wform_applydelivergoods.f_tenant_id IS '租户id';
COMMENT ON COLUMN wform_applydelivergoods.f_flow_id IS '流程id';

CREATE TABLE wform_applydelivergoodsentry (
  f_id VARCHAR(50) NOT NULL, 
  f_invoiceid VARCHAR(50), 
  f_goodsname VARCHAR(50), 
  f_specifications VARCHAR(50), 
  f_unit TEXT, 
  f_qty VARCHAR(50), 
  f_price DECIMAL(18, 2), 
  f_amount DECIMAL(18, 2), 
  f_description TEXT, 
  f_sortcode BIGINT, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE wform_applydelivergoodsentry IS '发货明细';
COMMENT ON COLUMN wform_applydelivergoodsentry.f_id IS '自然主键';
COMMENT ON COLUMN wform_applydelivergoodsentry.f_invoiceid IS '发货主键';
COMMENT ON COLUMN wform_applydelivergoodsentry.f_goodsname IS '商品名称';
COMMENT ON COLUMN wform_applydelivergoodsentry.f_specifications IS '规格型号';
COMMENT ON COLUMN wform_applydelivergoodsentry.f_unit IS '单位';
COMMENT ON COLUMN wform_applydelivergoodsentry.f_qty IS '数量';
COMMENT ON COLUMN wform_applydelivergoodsentry.f_price IS '单价';
COMMENT ON COLUMN wform_applydelivergoodsentry.f_amount IS '金额';
COMMENT ON COLUMN wform_applydelivergoodsentry.f_description IS '描述';
COMMENT ON COLUMN wform_applydelivergoodsentry.f_sortcode IS '排序码';
COMMENT ON COLUMN wform_applydelivergoodsentry.f_tenant_id IS '租户id';

CREATE TABLE wform_applymeeting (
  f_id VARCHAR(50) NOT NULL, 
  f_flowid VARCHAR(50), 
  f_flowtitle VARCHAR(50), 
  f_flowurgent INTEGER, 
  f_billno VARCHAR(50), 
  f_applyuser VARCHAR(50), 
  f_position VARCHAR(50), 
  f_conferencename VARCHAR(50), 
  f_conferencetheme VARCHAR(50), 
  f_conferencetype VARCHAR(50), 
  f_estimatepeople VARCHAR(50), 
  f_conferenceroom VARCHAR(50), 
  f_administrator VARCHAR(50), 
  f_lookpeople VARCHAR(50), 
  f_memo VARCHAR(50), 
  f_attendees VARCHAR(50), 
  f_applymaterial VARCHAR(50), 
  f_estimatedamount DECIMAL(18, 2), 
  f_otherattendee VARCHAR(50), 
  f_startdate TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_enddate TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_filejson TEXT, 
  f_describe TEXT, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_flow_id VARCHAR(50),
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE wform_applymeeting IS '会议申请';
COMMENT ON COLUMN wform_applymeeting.f_id IS '自然主键';
COMMENT ON COLUMN wform_applymeeting.f_flowid IS '流程主键';
COMMENT ON COLUMN wform_applymeeting.f_flowtitle IS '流程标题';
COMMENT ON COLUMN wform_applymeeting.f_flowurgent IS '紧急程度';
COMMENT ON COLUMN wform_applymeeting.f_billno IS '流程单据';
COMMENT ON COLUMN wform_applymeeting.f_applyuser IS '申请人';
COMMENT ON COLUMN wform_applymeeting.f_position IS '所属职务';
COMMENT ON COLUMN wform_applymeeting.f_conferencename IS '会议名称';
COMMENT ON COLUMN wform_applymeeting.f_conferencetheme IS '会议主题';
COMMENT ON COLUMN wform_applymeeting.f_conferencetype IS '会议类型';
COMMENT ON COLUMN wform_applymeeting.f_estimatepeople IS '预计人数';
COMMENT ON COLUMN wform_applymeeting.f_conferenceroom IS '会议室';
COMMENT ON COLUMN wform_applymeeting.f_administrator IS '管理人';
COMMENT ON COLUMN wform_applymeeting.f_lookpeople IS '查看人';
COMMENT ON COLUMN wform_applymeeting.f_memo IS '纪要员';
COMMENT ON COLUMN wform_applymeeting.f_attendees IS '出席人';
COMMENT ON COLUMN wform_applymeeting.f_applymaterial IS '申请材料';
COMMENT ON COLUMN wform_applymeeting.f_estimatedamount IS '预计金额';
COMMENT ON COLUMN wform_applymeeting.f_otherattendee IS '其他出席人';
COMMENT ON COLUMN wform_applymeeting.f_startdate IS '开始时间';
COMMENT ON COLUMN wform_applymeeting.f_enddate IS '结束时间';
COMMENT ON COLUMN wform_applymeeting.f_filejson IS '相关附件';
COMMENT ON COLUMN wform_applymeeting.f_describe IS '会议描述';
COMMENT ON COLUMN wform_applymeeting.f_tenant_id IS '租户id';
COMMENT ON COLUMN wform_applymeeting.f_flow_id IS '流程id';

CREATE TABLE wform_archivalborrow (
  f_id VARCHAR(50) NOT NULL, 
  f_flowid VARCHAR(50), 
  f_flowtitle VARCHAR(50), 
  f_flowurgent INTEGER, 
  f_billno VARCHAR(50), 
  f_applyuser VARCHAR(50), 
  f_borrowingdepartment VARCHAR(255), 
  f_archivesname VARCHAR(50), 
  f_archivalattributes VARCHAR(50), 
  f_borrowmode VARCHAR(50), 
  f_applyreason TEXT, 
  f_archivesid VARCHAR(50), 
  f_borrowingdate TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_returndate TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_flow_id VARCHAR(50),
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE wform_archivalborrow IS '档案借阅申请';
COMMENT ON COLUMN wform_archivalborrow.f_id IS '自然主键';
COMMENT ON COLUMN wform_archivalborrow.f_flowid IS '流程主键';
COMMENT ON COLUMN wform_archivalborrow.f_flowtitle IS '流程标题';
COMMENT ON COLUMN wform_archivalborrow.f_flowurgent IS '紧急程度';
COMMENT ON COLUMN wform_archivalborrow.f_billno IS '流程单据';
COMMENT ON COLUMN wform_archivalborrow.f_applyuser IS '申请人';
COMMENT ON COLUMN wform_archivalborrow.f_borrowingdepartment IS '借阅部门';
COMMENT ON COLUMN wform_archivalborrow.f_archivesname IS '档案名称';
COMMENT ON COLUMN wform_archivalborrow.f_archivalattributes IS '档案属性';
COMMENT ON COLUMN wform_archivalborrow.f_borrowmode IS '借阅方式';
COMMENT ON COLUMN wform_archivalborrow.f_applyreason IS '申请原因';
COMMENT ON COLUMN wform_archivalborrow.f_archivesid IS '档案编号';
COMMENT ON COLUMN wform_archivalborrow.f_borrowingdate IS '借阅时间';
COMMENT ON COLUMN wform_archivalborrow.f_returndate IS '归还时间';
COMMENT ON COLUMN wform_archivalborrow.f_tenant_id IS '租户id';
COMMENT ON COLUMN wform_archivalborrow.f_flow_id IS '流程id';

CREATE TABLE wform_articleswarehous (
  f_id VARCHAR(50) NOT NULL, 
  f_flowid VARCHAR(50), 
  f_flowtitle VARCHAR(50), 
  f_flowurgent INTEGER, 
  f_billno VARCHAR(50), 
  f_applyuser VARCHAR(50), 
  f_department VARCHAR(255), 
  f_articles VARCHAR(50), 
  f_classification VARCHAR(50), 
  f_articlesid VARCHAR(50), 
  f_company VARCHAR(50), 
  f_estimatepeople VARCHAR(50), 
  f_applyreasons TEXT, 
  f_applydate TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_flow_id VARCHAR(50),
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE wform_articleswarehous IS '用品入库申请表';
COMMENT ON COLUMN wform_articleswarehous.f_id IS '自然主键';
COMMENT ON COLUMN wform_articleswarehous.f_flowid IS '流程主键';
COMMENT ON COLUMN wform_articleswarehous.f_flowtitle IS '流程标题';
COMMENT ON COLUMN wform_articleswarehous.f_flowurgent IS '紧急程度';
COMMENT ON COLUMN wform_articleswarehous.f_billno IS '流程单据';
COMMENT ON COLUMN wform_articleswarehous.f_applyuser IS '申请人';
COMMENT ON COLUMN wform_articleswarehous.f_department IS '所属部门';
COMMENT ON COLUMN wform_articleswarehous.f_articles IS '用品库存';
COMMENT ON COLUMN wform_articleswarehous.f_classification IS '用品分类';
COMMENT ON COLUMN wform_articleswarehous.f_articlesid IS '用品编号';
COMMENT ON COLUMN wform_articleswarehous.f_company IS '单位';
COMMENT ON COLUMN wform_articleswarehous.f_estimatepeople IS '数量';
COMMENT ON COLUMN wform_articleswarehous.f_applyreasons IS '申请原因';
COMMENT ON COLUMN wform_articleswarehous.f_applydate IS '申请时间';
COMMENT ON COLUMN wform_articleswarehous.f_tenant_id IS '租户id';
COMMENT ON COLUMN wform_articleswarehous.f_flow_id IS '流程id';

CREATE TABLE wform_batchpack (
  f_id VARCHAR(50) NOT NULL, 
  f_flowid VARCHAR(50), 
  f_flowtitle VARCHAR(50), 
  f_flowurgent INTEGER, 
  f_billno VARCHAR(50), 
  f_productname VARCHAR(50), 
  f_production VARCHAR(50), 
  f_compactor VARCHAR(50), 
  f_compactordate TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_standard VARCHAR(50), 
  f_warehousno VARCHAR(50), 
  f_productionquty VARCHAR(50), 
  f_operationdate TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_regulations VARCHAR(50), 
  f_packing VARCHAR(50), 
  f_description TEXT, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_flow_id VARCHAR(50),
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE wform_batchpack IS '批包装指令';
COMMENT ON COLUMN wform_batchpack.f_id IS '自然主键';
COMMENT ON COLUMN wform_batchpack.f_flowid IS '流程主键';
COMMENT ON COLUMN wform_batchpack.f_flowtitle IS '流程标题';
COMMENT ON COLUMN wform_batchpack.f_flowurgent IS '紧急程度';
COMMENT ON COLUMN wform_batchpack.f_billno IS '流程单据';
COMMENT ON COLUMN wform_batchpack.f_productname IS '产品名称';
COMMENT ON COLUMN wform_batchpack.f_production IS '生产车间';
COMMENT ON COLUMN wform_batchpack.f_compactor IS '编制人员';
COMMENT ON COLUMN wform_batchpack.f_compactordate IS '编制日期';
COMMENT ON COLUMN wform_batchpack.f_standard IS '产品规格';
COMMENT ON COLUMN wform_batchpack.f_warehousno IS '入库序号';
COMMENT ON COLUMN wform_batchpack.f_productionquty IS '批产数量';
COMMENT ON COLUMN wform_batchpack.f_operationdate IS '操作日期';
COMMENT ON COLUMN wform_batchpack.f_regulations IS '工艺规程';
COMMENT ON COLUMN wform_batchpack.f_packing IS '包装规格';
COMMENT ON COLUMN wform_batchpack.f_description IS '备注';
COMMENT ON COLUMN wform_batchpack.f_tenant_id IS '租户id';
COMMENT ON COLUMN wform_batchpack.f_flow_id IS '流程id';

CREATE TABLE wform_batchtable (
  f_id VARCHAR(50) NOT NULL, 
  f_flowid VARCHAR(50), 
  f_flowtitle VARCHAR(50), 
  f_flowurgent INTEGER, 
  f_billno VARCHAR(50), 
  f_filetitle VARCHAR(50), 
  f_draftedperson VARCHAR(50), 
  f_fillnum VARCHAR(50), 
  f_sendunit VARCHAR(50), 
  f_typing VARCHAR(50), 
  f_writingdate TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_sharenum VARCHAR(50), 
  f_filejson TEXT, 
  f_description TEXT, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_flow_id VARCHAR(50),
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE wform_batchtable IS '行文呈批表';
COMMENT ON COLUMN wform_batchtable.f_id IS '自然主键';
COMMENT ON COLUMN wform_batchtable.f_flowid IS '流程主键';
COMMENT ON COLUMN wform_batchtable.f_flowtitle IS '流程标题';
COMMENT ON COLUMN wform_batchtable.f_flowurgent IS '紧急程度';
COMMENT ON COLUMN wform_batchtable.f_billno IS '流程单据';
COMMENT ON COLUMN wform_batchtable.f_filetitle IS '文件标题';
COMMENT ON COLUMN wform_batchtable.f_draftedperson IS '主办单位';
COMMENT ON COLUMN wform_batchtable.f_fillnum IS '文件编号';
COMMENT ON COLUMN wform_batchtable.f_sendunit IS '发往单位';
COMMENT ON COLUMN wform_batchtable.f_typing IS '打字';
COMMENT ON COLUMN wform_batchtable.f_writingdate IS '发文日期';
COMMENT ON COLUMN wform_batchtable.f_sharenum IS '份数';
COMMENT ON COLUMN wform_batchtable.f_filejson IS '相关附件';
COMMENT ON COLUMN wform_batchtable.f_description IS '备注';
COMMENT ON COLUMN wform_batchtable.f_tenant_id IS '租户id';
COMMENT ON COLUMN wform_batchtable.f_flow_id IS '流程id';

CREATE TABLE wform_conbilling (
  f_id VARCHAR(50) NOT NULL, 
  f_flowid VARCHAR(50), 
  f_flowtitle VARCHAR(50), 
  f_flowurgent INTEGER, 
  f_billno VARCHAR(50), 
  f_drawer VARCHAR(50), 
  f_billdate TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_companyname VARCHAR(50), 
  f_conname VARCHAR(50), 
  f_bank VARCHAR(50), 
  f_amount VARCHAR(50), 
  f_billamount DECIMAL(18, 2), 
  f_taxid VARCHAR(50), 
  f_invoiceid VARCHAR(50), 
  f_invoaddress VARCHAR(50), 
  f_payamount DECIMAL(18, 2), 
  f_filejson TEXT, 
  f_description TEXT, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_flow_id VARCHAR(50),
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE wform_conbilling IS '合同开票流程';
COMMENT ON COLUMN wform_conbilling.f_id IS '自然主键';
COMMENT ON COLUMN wform_conbilling.f_flowid IS '流程主键';
COMMENT ON COLUMN wform_conbilling.f_flowtitle IS '流程标题';
COMMENT ON COLUMN wform_conbilling.f_flowurgent IS '紧急程度';
COMMENT ON COLUMN wform_conbilling.f_billno IS '流程单据';
COMMENT ON COLUMN wform_conbilling.f_drawer IS '开票人';
COMMENT ON COLUMN wform_conbilling.f_billdate IS '开票日期';
COMMENT ON COLUMN wform_conbilling.f_companyname IS '公司名称';
COMMENT ON COLUMN wform_conbilling.f_conname IS '关联名称';
COMMENT ON COLUMN wform_conbilling.f_bank IS '开户银行';
COMMENT ON COLUMN wform_conbilling.f_amount IS '开户账号';
COMMENT ON COLUMN wform_conbilling.f_billamount IS '开票金额';
COMMENT ON COLUMN wform_conbilling.f_taxid IS '税号';
COMMENT ON COLUMN wform_conbilling.f_invoiceid IS '发票号';
COMMENT ON COLUMN wform_conbilling.f_invoaddress IS '发票地址';
COMMENT ON COLUMN wform_conbilling.f_payamount IS '付款金额';
COMMENT ON COLUMN wform_conbilling.f_filejson IS '相关附件';
COMMENT ON COLUMN wform_conbilling.f_description IS '备注';
COMMENT ON COLUMN wform_conbilling.f_tenant_id IS '租户id';
COMMENT ON COLUMN wform_conbilling.f_flow_id IS '流程id';

CREATE TABLE wform_contractapproval (
  f_id VARCHAR(50) NOT NULL, 
  f_flowid VARCHAR(50), 
  f_flowtitle VARCHAR(50), 
  f_flowurgent INTEGER, 
  f_billno VARCHAR(50), 
  f_firstpartyunit VARCHAR(50), 
  f_secondpartyunit VARCHAR(50), 
  f_firstpartyperson VARCHAR(50), 
  f_secondpartyperson VARCHAR(50), 
  f_firstpartycontact VARCHAR(50), 
  f_secondpartycontact VARCHAR(50), 
  f_contractname VARCHAR(50), 
  f_contractclass VARCHAR(50), 
  f_contracttype VARCHAR(50), 
  f_contractid VARCHAR(50), 
  f_businessperson VARCHAR(50), 
  f_incomeamount DECIMAL(18, 2), 
  f_inputperson VARCHAR(50), 
  f_filejson TEXT, 
  f_primarycoverage TEXT, 
  f_description TEXT, 
  f_signingdate TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_startdate TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_enddate TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_flow_id VARCHAR(50),
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE wform_contractapproval IS '合同审批';
COMMENT ON COLUMN wform_contractapproval.f_id IS '自然主键';
COMMENT ON COLUMN wform_contractapproval.f_flowid IS '流程主键';
COMMENT ON COLUMN wform_contractapproval.f_flowtitle IS '流程标题';
COMMENT ON COLUMN wform_contractapproval.f_flowurgent IS '紧急程度';
COMMENT ON COLUMN wform_contractapproval.f_billno IS '流程单据';
COMMENT ON COLUMN wform_contractapproval.f_firstpartyunit IS '甲方单位';
COMMENT ON COLUMN wform_contractapproval.f_secondpartyunit IS '乙方单位';
COMMENT ON COLUMN wform_contractapproval.f_firstpartyperson IS '甲方负责人';
COMMENT ON COLUMN wform_contractapproval.f_secondpartyperson IS '乙方负责人';
COMMENT ON COLUMN wform_contractapproval.f_firstpartycontact IS '甲方联系方式';
COMMENT ON COLUMN wform_contractapproval.f_secondpartycontact IS '乙方联系方式';
COMMENT ON COLUMN wform_contractapproval.f_contractname IS '合同名称';
COMMENT ON COLUMN wform_contractapproval.f_contractclass IS '合同分类';
COMMENT ON COLUMN wform_contractapproval.f_contracttype IS '合同类型';
COMMENT ON COLUMN wform_contractapproval.f_contractid IS '合同编号';
COMMENT ON COLUMN wform_contractapproval.f_businessperson IS '业务人员';
COMMENT ON COLUMN wform_contractapproval.f_incomeamount IS '收入金额';
COMMENT ON COLUMN wform_contractapproval.f_inputperson IS '填写人员';
COMMENT ON COLUMN wform_contractapproval.f_filejson IS '相关附件';
COMMENT ON COLUMN wform_contractapproval.f_primarycoverage IS '主要内容';
COMMENT ON COLUMN wform_contractapproval.f_description IS '备注';
COMMENT ON COLUMN wform_contractapproval.f_signingdate IS '签约时间';
COMMENT ON COLUMN wform_contractapproval.f_startdate IS '开始时间';
COMMENT ON COLUMN wform_contractapproval.f_enddate IS '结束时间';
COMMENT ON COLUMN wform_contractapproval.f_tenant_id IS '租户id';
COMMENT ON COLUMN wform_contractapproval.f_flow_id IS '流程id';

CREATE TABLE wform_contractapprovalsheet (
  f_id VARCHAR(50) NOT NULL, 
  f_flowid VARCHAR(50), 
  f_flowtitle VARCHAR(50), 
  f_flowurgent INTEGER, 
  f_billno VARCHAR(50), 
  f_applyuser VARCHAR(50), 
  f_applydate TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_contractid VARCHAR(50), 
  f_contractnum VARCHAR(50), 
  f_firstparty VARCHAR(50), 
  f_secondparty VARCHAR(50), 
  f_contractname VARCHAR(50), 
  f_contracttype VARCHAR(50), 
  f_personcharge VARCHAR(50), 
  f_leaddepartment VARCHAR(255), 
  f_signarea VARCHAR(50), 
  f_incomeamount DECIMAL(18, 2), 
  f_totalexpenditure DECIMAL(18, 2), 
  f_contractperiod VARCHAR(50), 
  f_paymentmethod VARCHAR(50), 
  f_budgetaryapproval VARCHAR(50), 
  f_startcontractdate TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_endcontractdate TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_filejson TEXT, 
  f_contractcontent TEXT, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_flow_id VARCHAR(50),
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE wform_contractapprovalsheet IS '合同申请单表';
COMMENT ON COLUMN wform_contractapprovalsheet.f_id IS '自然主键';
COMMENT ON COLUMN wform_contractapprovalsheet.f_flowid IS '流程主键';
COMMENT ON COLUMN wform_contractapprovalsheet.f_flowtitle IS '流程标题';
COMMENT ON COLUMN wform_contractapprovalsheet.f_flowurgent IS '紧急程度';
COMMENT ON COLUMN wform_contractapprovalsheet.f_billno IS '流程单据';
COMMENT ON COLUMN wform_contractapprovalsheet.f_applyuser IS '申请人';
COMMENT ON COLUMN wform_contractapprovalsheet.f_applydate IS '申请日期';
COMMENT ON COLUMN wform_contractapprovalsheet.f_contractid IS '编号支出';
COMMENT ON COLUMN wform_contractapprovalsheet.f_contractnum IS '合同号';
COMMENT ON COLUMN wform_contractapprovalsheet.f_firstparty IS '签署方(甲方)';
COMMENT ON COLUMN wform_contractapprovalsheet.f_secondparty IS '乙方';
COMMENT ON COLUMN wform_contractapprovalsheet.f_contractname IS '合同名称';
COMMENT ON COLUMN wform_contractapprovalsheet.f_contracttype IS '合同类型';
COMMENT ON COLUMN wform_contractapprovalsheet.f_personcharge IS '合作负责人';
COMMENT ON COLUMN wform_contractapprovalsheet.f_leaddepartment IS '所属部门';
COMMENT ON COLUMN wform_contractapprovalsheet.f_signarea IS '签订地区';
COMMENT ON COLUMN wform_contractapprovalsheet.f_incomeamount IS '收入金额';
COMMENT ON COLUMN wform_contractapprovalsheet.f_totalexpenditure IS '支出总额';
COMMENT ON COLUMN wform_contractapprovalsheet.f_contractperiod IS '合同期限';
COMMENT ON COLUMN wform_contractapprovalsheet.f_paymentmethod IS '付款方式';
COMMENT ON COLUMN wform_contractapprovalsheet.f_budgetaryapproval IS '预算批付';
COMMENT ON COLUMN wform_contractapprovalsheet.f_startcontractdate IS '开始时间';
COMMENT ON COLUMN wform_contractapprovalsheet.f_filejson IS '相关附件';
COMMENT ON COLUMN wform_contractapprovalsheet.f_contractcontent IS '内容简要';
COMMENT ON COLUMN wform_contractapprovalsheet.f_tenant_id IS '租户id';
COMMENT ON COLUMN wform_contractapprovalsheet.f_flow_id IS '流程id';

CREATE TABLE wform_debitbill (
  f_id VARCHAR(50) NOT NULL, 
  f_flowid VARCHAR(50), 
  f_flowtitle VARCHAR(50), 
  f_flowurgent INTEGER, 
  f_billno VARCHAR(50), 
  f_departmental VARCHAR(255), 
  f_applydate TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_staffname VARCHAR(50), 
  f_staffpost VARCHAR(50), 
  f_staffid VARCHAR(50), 
  f_loanmode VARCHAR(50), 
  f_amountdebit DECIMAL(18, 2), 
  f_transferaccount VARCHAR(50), 
  f_repaymentbill VARCHAR(50), 
  f_teachingdate TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_paymentmethod VARCHAR(50), 
  f_reason TEXT, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_flow_id VARCHAR(50),
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE wform_debitbill IS '借支单';
COMMENT ON COLUMN wform_debitbill.f_id IS '自然主键';
COMMENT ON COLUMN wform_debitbill.f_flowid IS '流程主键';
COMMENT ON COLUMN wform_debitbill.f_flowtitle IS '流程标题';
COMMENT ON COLUMN wform_debitbill.f_flowurgent IS '紧急程度';
COMMENT ON COLUMN wform_debitbill.f_billno IS '流程单据';
COMMENT ON COLUMN wform_debitbill.f_departmental IS '工作部门';
COMMENT ON COLUMN wform_debitbill.f_applydate IS '申请日期';
COMMENT ON COLUMN wform_debitbill.f_staffname IS '员工姓名';
COMMENT ON COLUMN wform_debitbill.f_staffpost IS '员工职务';
COMMENT ON COLUMN wform_debitbill.f_staffid IS '员工编号';
COMMENT ON COLUMN wform_debitbill.f_loanmode IS '借款方式';
COMMENT ON COLUMN wform_debitbill.f_amountdebit IS '借支金额';
COMMENT ON COLUMN wform_debitbill.f_transferaccount IS '转账账户';
COMMENT ON COLUMN wform_debitbill.f_repaymentbill IS '还款票据';
COMMENT ON COLUMN wform_debitbill.f_teachingdate IS '还款日期';
COMMENT ON COLUMN wform_debitbill.f_paymentmethod IS '支付方式';
COMMENT ON COLUMN wform_debitbill.f_reason IS '借款原因';
COMMENT ON COLUMN wform_debitbill.f_tenant_id IS '租户id';
COMMENT ON COLUMN wform_debitbill.f_flow_id IS '流程id';

CREATE TABLE wform_documentapproval (
  f_id VARCHAR(50) NOT NULL, 
  f_flowid VARCHAR(50), 
  f_flowtitle VARCHAR(50), 
  f_flowurgent INTEGER, 
  f_billno VARCHAR(50), 
  f_filename VARCHAR(50), 
  f_draftedperson VARCHAR(50), 
  f_serviceunit VARCHAR(50), 
  f_fillpreparation VARCHAR(50), 
  f_fillnum VARCHAR(50), 
  f_receiptdate TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_filejson TEXT, 
  f_modifyopinion TEXT, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_flow_id VARCHAR(50),
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE wform_documentapproval IS '文件签批意见表';
COMMENT ON COLUMN wform_documentapproval.f_id IS '自然主键';
COMMENT ON COLUMN wform_documentapproval.f_flowid IS '流程主键';
COMMENT ON COLUMN wform_documentapproval.f_flowtitle IS '流程标题';
COMMENT ON COLUMN wform_documentapproval.f_flowurgent IS '紧急程度';
COMMENT ON COLUMN wform_documentapproval.f_billno IS '流程单据';
COMMENT ON COLUMN wform_documentapproval.f_filename IS '文件名称';
COMMENT ON COLUMN wform_documentapproval.f_draftedperson IS '拟稿人';
COMMENT ON COLUMN wform_documentapproval.f_serviceunit IS '发文单位';
COMMENT ON COLUMN wform_documentapproval.f_fillpreparation IS '文件拟办';
COMMENT ON COLUMN wform_documentapproval.f_fillnum IS '文件编号';
COMMENT ON COLUMN wform_documentapproval.f_receiptdate IS '收文日期';
COMMENT ON COLUMN wform_documentapproval.f_filejson IS '相关附件';
COMMENT ON COLUMN wform_documentapproval.f_modifyopinion IS '修改意见';
COMMENT ON COLUMN wform_documentapproval.f_tenant_id IS '租户id';
COMMENT ON COLUMN wform_documentapproval.f_flow_id IS '流程id';

CREATE TABLE wform_documentsigning (
  f_id VARCHAR(50) NOT NULL, 
  f_flowid VARCHAR(50), 
  f_flowtitle VARCHAR(50), 
  f_flowurgent INTEGER, 
  f_billno VARCHAR(50), 
  f_filename VARCHAR(50), 
  f_fillnum VARCHAR(50), 
  f_draftedperson VARCHAR(50), 
  f_reader VARCHAR(50), 
  f_fillpreparation VARCHAR(50), 
  f_checkdate TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_publicationdate TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_filejson TEXT, 
  f_documentcontent TEXT, 
  f_advicecolumn TEXT, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_flow_id VARCHAR(50),
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE wform_documentsigning IS '文件签阅表';
COMMENT ON COLUMN wform_documentsigning.f_id IS '自然主键';
COMMENT ON COLUMN wform_documentsigning.f_flowid IS '流程主键';
COMMENT ON COLUMN wform_documentsigning.f_flowtitle IS '流程标题';
COMMENT ON COLUMN wform_documentsigning.f_flowurgent IS '紧急程度';
COMMENT ON COLUMN wform_documentsigning.f_billno IS '流程单据';
COMMENT ON COLUMN wform_documentsigning.f_filename IS '文件名称';
COMMENT ON COLUMN wform_documentsigning.f_fillnum IS '文件编号';
COMMENT ON COLUMN wform_documentsigning.f_draftedperson IS '拟稿人';
COMMENT ON COLUMN wform_documentsigning.f_reader IS '签阅人';
COMMENT ON COLUMN wform_documentsigning.f_fillpreparation IS '文件拟办';
COMMENT ON COLUMN wform_documentsigning.f_checkdate IS '签阅时间';
COMMENT ON COLUMN wform_documentsigning.f_publicationdate IS '发稿日期';
COMMENT ON COLUMN wform_documentsigning.f_filejson IS '相关附件';
COMMENT ON COLUMN wform_documentsigning.f_documentcontent IS '文件内容';
COMMENT ON COLUMN wform_documentsigning.f_advicecolumn IS '建议栏';
COMMENT ON COLUMN wform_documentsigning.f_tenant_id IS '租户id';
COMMENT ON COLUMN wform_documentsigning.f_flow_id IS '流程id';

CREATE TABLE wform_expenseexpenditure (
  f_id VARCHAR(50) NOT NULL, 
  f_flowid VARCHAR(50), 
  f_flowtitle VARCHAR(50), 
  f_flowurgent INTEGER, 
  f_billno VARCHAR(50), 
  f_applyuser VARCHAR(50), 
  f_department VARCHAR(255), 
  f_applydate TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_contractnum VARCHAR(50), 
  f_noncontract VARCHAR(50), 
  f_accountopeningbank VARCHAR(50), 
  f_bankaccount VARCHAR(50), 
  f_openaccount VARCHAR(50), 
  f_total DECIMAL(18, 2), 
  f_paymentmethod VARCHAR(50), 
  f_amountpayment DECIMAL(18, 2), 
  f_description TEXT, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_flow_id VARCHAR(50),
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE wform_expenseexpenditure IS '费用支出单';
COMMENT ON COLUMN wform_expenseexpenditure.f_id IS '自然主键';
COMMENT ON COLUMN wform_expenseexpenditure.f_flowid IS '流程主键';
COMMENT ON COLUMN wform_expenseexpenditure.f_flowtitle IS '流程标题';
COMMENT ON COLUMN wform_expenseexpenditure.f_flowurgent IS '流程等级';
COMMENT ON COLUMN wform_expenseexpenditure.f_billno IS '流程单据';
COMMENT ON COLUMN wform_expenseexpenditure.f_applyuser IS '申请人员';
COMMENT ON COLUMN wform_expenseexpenditure.f_department IS '所在部门';
COMMENT ON COLUMN wform_expenseexpenditure.f_applydate IS '申请日期';
COMMENT ON COLUMN wform_expenseexpenditure.f_contractnum IS '合同编号';
COMMENT ON COLUMN wform_expenseexpenditure.f_noncontract IS '非合同支出';
COMMENT ON COLUMN wform_expenseexpenditure.f_accountopeningbank IS '开户银行';
COMMENT ON COLUMN wform_expenseexpenditure.f_bankaccount IS '银行账号';
COMMENT ON COLUMN wform_expenseexpenditure.f_openaccount IS '开户姓名';
COMMENT ON COLUMN wform_expenseexpenditure.f_total IS '合计费用';
COMMENT ON COLUMN wform_expenseexpenditure.f_paymentmethod IS '支付方式';
COMMENT ON COLUMN wform_expenseexpenditure.f_amountpayment IS '支付金额';
COMMENT ON COLUMN wform_expenseexpenditure.f_description IS '备注';
COMMENT ON COLUMN wform_expenseexpenditure.f_tenant_id IS '租户id';
COMMENT ON COLUMN wform_expenseexpenditure.f_flow_id IS '流程id';

CREATE TABLE wform_finishedproduct (
  f_id VARCHAR(50) NOT NULL, 
  f_flowid VARCHAR(50), 
  f_flowtitle VARCHAR(50), 
  f_flowurgent INTEGER, 
  f_billno VARCHAR(50), 
  f_warehousename VARCHAR(50), 
  f_warehouse VARCHAR(50), 
  f_description TEXT, 
  f_reservoirdate TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_flow_id VARCHAR(50),
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE wform_finishedproduct IS '成品入库单';
COMMENT ON COLUMN wform_finishedproduct.f_id IS '自然主键';
COMMENT ON COLUMN wform_finishedproduct.f_flowid IS '流程主键';
COMMENT ON COLUMN wform_finishedproduct.f_flowtitle IS '流程标题';
COMMENT ON COLUMN wform_finishedproduct.f_flowurgent IS '紧急程度';
COMMENT ON COLUMN wform_finishedproduct.f_billno IS '流程单据';
COMMENT ON COLUMN wform_finishedproduct.f_warehousename IS '入库人';
COMMENT ON COLUMN wform_finishedproduct.f_warehouse IS '仓库';
COMMENT ON COLUMN wform_finishedproduct.f_description IS '备注';
COMMENT ON COLUMN wform_finishedproduct.f_reservoirdate IS '入库时间';
COMMENT ON COLUMN wform_finishedproduct.f_tenant_id IS '租户id';
COMMENT ON COLUMN wform_finishedproduct.f_flow_id IS '流程id';

CREATE TABLE wform_finishedproductentry (
  f_id VARCHAR(50) NOT NULL, 
  f_warehouseid VARCHAR(50), 
  f_goodsname VARCHAR(50), 
  f_specifications VARCHAR(50), 
  f_unit VARCHAR(50), 
  f_qty VARCHAR(50), 
  f_price DECIMAL(18, 2), 
  f_amount DECIMAL(18, 2), 
  f_description TEXT, 
  f_sortcode BIGINT, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE wform_finishedproductentry IS '成品入库单明细';
COMMENT ON COLUMN wform_finishedproductentry.f_id IS '自然主键';
COMMENT ON COLUMN wform_finishedproductentry.f_warehouseid IS '入库单号';
COMMENT ON COLUMN wform_finishedproductentry.f_goodsname IS '商品名称';
COMMENT ON COLUMN wform_finishedproductentry.f_specifications IS '规格型号';
COMMENT ON COLUMN wform_finishedproductentry.f_unit IS '单位';
COMMENT ON COLUMN wform_finishedproductentry.f_qty IS '数量';
COMMENT ON COLUMN wform_finishedproductentry.f_price IS '单价';
COMMENT ON COLUMN wform_finishedproductentry.f_amount IS '金额';
COMMENT ON COLUMN wform_finishedproductentry.f_description IS '备注';
COMMENT ON COLUMN wform_finishedproductentry.f_sortcode IS '排序号';
COMMENT ON COLUMN wform_finishedproductentry.f_tenant_id IS '租户id';

CREATE TABLE wform_incomerecognition (
  f_id VARCHAR(50) NOT NULL, 
  f_flowid VARCHAR(50), 
  f_flowtitle VARCHAR(50), 
  f_flowurgent INTEGER, 
  f_billno VARCHAR(50), 
  f_settlementmonth VARCHAR(50), 
  f_customername VARCHAR(50), 
  f_contractnum VARCHAR(50), 
  f_totalamount DECIMAL(18, 2), 
  f_moneybank VARCHAR(50), 
  f_actualamount DECIMAL(18, 2), 
  f_contactname VARCHAR(50), 
  f_contacphone VARCHAR(50), 
  f_contactqq VARCHAR(50), 
  f_unpaidamount DECIMAL(18, 2), 
  f_amountpaid DECIMAL(18, 2), 
  f_description TEXT, 
  f_paymentdate TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_flow_id VARCHAR(50),
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE wform_incomerecognition IS '收入确认分析表';
COMMENT ON COLUMN wform_incomerecognition.f_id IS '自然主键';
COMMENT ON COLUMN wform_incomerecognition.f_flowid IS '流程主题';
COMMENT ON COLUMN wform_incomerecognition.f_flowtitle IS '流程标题';
COMMENT ON COLUMN wform_incomerecognition.f_flowurgent IS '紧急程度';
COMMENT ON COLUMN wform_incomerecognition.f_billno IS '流程单据';
COMMENT ON COLUMN wform_incomerecognition.f_settlementmonth IS '结算月份';
COMMENT ON COLUMN wform_incomerecognition.f_customername IS '客户名称';
COMMENT ON COLUMN wform_incomerecognition.f_contractnum IS '合同编号';
COMMENT ON COLUMN wform_incomerecognition.f_totalamount IS '合同金额';
COMMENT ON COLUMN wform_incomerecognition.f_moneybank IS '到款银行';
COMMENT ON COLUMN wform_incomerecognition.f_actualamount IS '到款金额';
COMMENT ON COLUMN wform_incomerecognition.f_contactname IS '联系人姓名';
COMMENT ON COLUMN wform_incomerecognition.f_contacphone IS '联系电话';
COMMENT ON COLUMN wform_incomerecognition.f_contactqq IS '联系QQ';
COMMENT ON COLUMN wform_incomerecognition.f_unpaidamount IS '未付金额';
COMMENT ON COLUMN wform_incomerecognition.f_amountpaid IS '已付金额';
COMMENT ON COLUMN wform_incomerecognition.f_description IS '备注';
COMMENT ON COLUMN wform_incomerecognition.f_paymentdate IS '到款日期';
COMMENT ON COLUMN wform_incomerecognition.f_tenant_id IS '租户id';
COMMENT ON COLUMN wform_incomerecognition.f_flow_id IS '流程id';

CREATE TABLE wform_leaveapply (
  f_id VARCHAR(50) NOT NULL, 
  f_flowid VARCHAR(50), 
  f_flowtitle VARCHAR(200), 
  f_flowurgent INTEGER, 
  f_billno VARCHAR(50), 
  f_applyuser VARCHAR(50), 
  f_applydept VARCHAR(255), 
  f_applypost VARCHAR(50), 
  f_leavetype VARCHAR(50), 
  f_leavereason TEXT, 
  f_leavedaycount VARCHAR(50), 
  f_leavehour VARCHAR(50), 
  f_filejson TEXT, 
  f_description TEXT, 
  f_applydate TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_leavestarttime TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_leaveendtime TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE wform_leaveapply IS '流程表单【请假申请】';
COMMENT ON COLUMN wform_leaveapply.f_id IS '自然主键';
COMMENT ON COLUMN wform_leaveapply.f_flowid IS '流程主键';
COMMENT ON COLUMN wform_leaveapply.f_flowtitle IS '流程标题';
COMMENT ON COLUMN wform_leaveapply.f_flowurgent IS '紧急程度';
COMMENT ON COLUMN wform_leaveapply.f_billno IS '单据编号';
COMMENT ON COLUMN wform_leaveapply.f_applyuser IS '申请人员';
COMMENT ON COLUMN wform_leaveapply.f_applydept IS '申请部门';
COMMENT ON COLUMN wform_leaveapply.f_applypost IS '申请职位';
COMMENT ON COLUMN wform_leaveapply.f_leavetype IS '请假类别';
COMMENT ON COLUMN wform_leaveapply.f_leavereason IS '请假原因';
COMMENT ON COLUMN wform_leaveapply.f_leavedaycount IS '请假天数';
COMMENT ON COLUMN wform_leaveapply.f_leavehour IS '请假小时';
COMMENT ON COLUMN wform_leaveapply.f_filejson IS '相关附件';
COMMENT ON COLUMN wform_leaveapply.f_description IS '备注';
COMMENT ON COLUMN wform_leaveapply.f_applydate IS '申请日期';
COMMENT ON COLUMN wform_leaveapply.f_leavestarttime IS '请假时间';
COMMENT ON COLUMN wform_leaveapply.f_leaveendtime IS '结束时间';
COMMENT ON COLUMN wform_leaveapply.f_tenant_id IS '租户id';

CREATE TABLE wform_letterservice (
  f_id VARCHAR(50) NOT NULL, 
  f_flowid VARCHAR(50), 
  f_flowtitle VARCHAR(50), 
  f_flowurgent INTEGER, 
  f_billno VARCHAR(50), 
  f_hostunit VARCHAR(50), 
  f_title VARCHAR(50), 
  f_issuednum VARCHAR(50), 
  f_writingdate TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_sharenum VARCHAR(50), 
  f_maindelivery VARCHAR(50), 
  f_copy VARCHAR(50), 
  f_filejson TEXT, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_flow_id VARCHAR(50),
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE wform_letterservice IS '发文单';
COMMENT ON COLUMN wform_letterservice.f_id IS '自然主键';
COMMENT ON COLUMN wform_letterservice.f_flowid IS '流程主键';
COMMENT ON COLUMN wform_letterservice.f_flowtitle IS '流程标题';
COMMENT ON COLUMN wform_letterservice.f_flowurgent IS '紧急程度';
COMMENT ON COLUMN wform_letterservice.f_billno IS '流程单据';
COMMENT ON COLUMN wform_letterservice.f_hostunit IS '主办单位';
COMMENT ON COLUMN wform_letterservice.f_title IS '发文标题';
COMMENT ON COLUMN wform_letterservice.f_issuednum IS '发文字号';
COMMENT ON COLUMN wform_letterservice.f_writingdate IS '发文日期';
COMMENT ON COLUMN wform_letterservice.f_sharenum IS '份数';
COMMENT ON COLUMN wform_letterservice.f_maindelivery IS '主送';
COMMENT ON COLUMN wform_letterservice.f_copy IS '抄送';
COMMENT ON COLUMN wform_letterservice.f_filejson IS '相关附件';
COMMENT ON COLUMN wform_letterservice.f_tenant_id IS '租户id';
COMMENT ON COLUMN wform_letterservice.f_flow_id IS '流程id';

CREATE TABLE wform_materialrequisition (
  f_id VARCHAR(50) NOT NULL, 
  f_flowid VARCHAR(50), 
  f_flowtitle VARCHAR(50), 
  f_flowurgent INTEGER, 
  f_billno VARCHAR(50), 
  f_leadpeople VARCHAR(50), 
  f_leaddepartment VARCHAR(255), 
  f_leaddate TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_warehouse VARCHAR(50), 
  f_description TEXT, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_flow_id VARCHAR(50),
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE wform_materialrequisition IS '领料单';
COMMENT ON COLUMN wform_materialrequisition.f_id IS '自然主键';
COMMENT ON COLUMN wform_materialrequisition.f_flowid IS '流程主键';
COMMENT ON COLUMN wform_materialrequisition.f_flowtitle IS '流程标题';
COMMENT ON COLUMN wform_materialrequisition.f_flowurgent IS '紧急程度';
COMMENT ON COLUMN wform_materialrequisition.f_billno IS '流程单据';
COMMENT ON COLUMN wform_materialrequisition.f_leadpeople IS '领料人';
COMMENT ON COLUMN wform_materialrequisition.f_leaddepartment IS '领料部门';
COMMENT ON COLUMN wform_materialrequisition.f_leaddate IS '领料日期';
COMMENT ON COLUMN wform_materialrequisition.f_warehouse IS '仓库';
COMMENT ON COLUMN wform_materialrequisition.f_description IS '备注';
COMMENT ON COLUMN wform_materialrequisition.f_tenant_id IS '租户id';
COMMENT ON COLUMN wform_materialrequisition.f_flow_id IS '流程id';

CREATE TABLE wform_materialrequisitionentry (
  f_id VARCHAR(50) NOT NULL, 
  f_leadeid VARCHAR(50), 
  f_goodsname VARCHAR(50), 
  f_specifications VARCHAR(50), 
  f_unit VARCHAR(50), 
  f_materialdemand VARCHAR(50), 
  f_proportioning VARCHAR(50), 
  f_price DECIMAL(18, 2), 
  f_amount DECIMAL(18, 2), 
  f_description TEXT, 
  f_sortcode BIGINT, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE wform_materialrequisitionentry IS '领料明细';
COMMENT ON COLUMN wform_materialrequisitionentry.f_id IS '自然主键';
COMMENT ON COLUMN wform_materialrequisitionentry.f_leadeid IS '领料主键';
COMMENT ON COLUMN wform_materialrequisitionentry.f_goodsname IS '商品名称';
COMMENT ON COLUMN wform_materialrequisitionentry.f_specifications IS '规格型号';
COMMENT ON COLUMN wform_materialrequisitionentry.f_unit IS '单位';
COMMENT ON COLUMN wform_materialrequisitionentry.f_materialdemand IS '需数量';
COMMENT ON COLUMN wform_materialrequisitionentry.f_proportioning IS '配数量';
COMMENT ON COLUMN wform_materialrequisitionentry.f_price IS '单价';
COMMENT ON COLUMN wform_materialrequisitionentry.f_amount IS '金额';
COMMENT ON COLUMN wform_materialrequisitionentry.f_description IS '备注';
COMMENT ON COLUMN wform_materialrequisitionentry.f_sortcode IS '排序码';
COMMENT ON COLUMN wform_materialrequisitionentry.f_tenant_id IS '租户id';

CREATE TABLE wform_monthlyreport (
  f_id VARCHAR(50) NOT NULL, 
  f_flowid VARCHAR(50), 
  f_flowtitle VARCHAR(50), 
  f_flowurgent INTEGER, 
  f_billno VARCHAR(50), 
  f_applyuser VARCHAR(50), 
  f_applydate TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_applydept VARCHAR(255), 
  f_applypost VARCHAR(50), 
  f_planendtime TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_overalevaluat TEXT, 
  f_npworkmatter VARCHAR(50), 
  f_npfinishtime TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_nfinishmethod TEXT, 
  f_filejson TEXT, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_flow_id VARCHAR(50),
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE wform_monthlyreport IS '月工作总结';
COMMENT ON COLUMN wform_monthlyreport.f_id IS '自然主键';
COMMENT ON COLUMN wform_monthlyreport.f_flowid IS '流程主键';
COMMENT ON COLUMN wform_monthlyreport.f_flowtitle IS '流程标题';
COMMENT ON COLUMN wform_monthlyreport.f_flowurgent IS '紧急程度';
COMMENT ON COLUMN wform_monthlyreport.f_billno IS '流程单据';
COMMENT ON COLUMN wform_monthlyreport.f_applyuser IS '创建人';
COMMENT ON COLUMN wform_monthlyreport.f_applydate IS '创建日期';
COMMENT ON COLUMN wform_monthlyreport.f_applydept IS '所属部门';
COMMENT ON COLUMN wform_monthlyreport.f_applypost IS '所属职务';
COMMENT ON COLUMN wform_monthlyreport.f_planendtime IS '完成时间';
COMMENT ON COLUMN wform_monthlyreport.f_overalevaluat IS '总体评价';
COMMENT ON COLUMN wform_monthlyreport.f_npworkmatter IS '工作事项';
COMMENT ON COLUMN wform_monthlyreport.f_npfinishtime IS '次月日期';
COMMENT ON COLUMN wform_monthlyreport.f_nfinishmethod IS '次月目标';
COMMENT ON COLUMN wform_monthlyreport.f_filejson IS '相关附件';
COMMENT ON COLUMN wform_monthlyreport.f_tenant_id IS '租户id';
COMMENT ON COLUMN wform_monthlyreport.f_flow_id IS '流程id';

CREATE TABLE wform_officesupplies (
  f_id VARCHAR(50) NOT NULL, 
  f_flowid VARCHAR(50), 
  f_flowtitle VARCHAR(50), 
  f_flowurgent INTEGER, 
  f_billno VARCHAR(50), 
  f_applyuser VARCHAR(255), 
  f_department VARCHAR(255), 
  f_usestock VARCHAR(50), 
  f_classification VARCHAR(50), 
  f_articlesname VARCHAR(50), 
  f_articlesnum VARCHAR(50), 
  f_articlesid VARCHAR(50), 
  f_applyreasons TEXT, 
  f_applydate TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_flow_id VARCHAR(50),
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE wform_officesupplies IS '领用办公用品申请表';
COMMENT ON COLUMN wform_officesupplies.f_id IS '自然主键';
COMMENT ON COLUMN wform_officesupplies.f_flowid IS '流程主键';
COMMENT ON COLUMN wform_officesupplies.f_flowtitle IS '流程标题';
COMMENT ON COLUMN wform_officesupplies.f_flowurgent IS '紧急程度';
COMMENT ON COLUMN wform_officesupplies.f_billno IS '流程单据';
COMMENT ON COLUMN wform_officesupplies.f_applyuser IS '申请部门';
COMMENT ON COLUMN wform_officesupplies.f_department IS '所属部门';
COMMENT ON COLUMN wform_officesupplies.f_usestock IS '领用仓库';
COMMENT ON COLUMN wform_officesupplies.f_classification IS '用品分类';
COMMENT ON COLUMN wform_officesupplies.f_articlesname IS '用品名称';
COMMENT ON COLUMN wform_officesupplies.f_articlesnum IS '用品数量';
COMMENT ON COLUMN wform_officesupplies.f_articlesid IS '用品编号';
COMMENT ON COLUMN wform_officesupplies.f_applyreasons IS '申请原因';
COMMENT ON COLUMN wform_officesupplies.f_applydate IS '申请时间';
COMMENT ON COLUMN wform_officesupplies.f_tenant_id IS '租户id';
COMMENT ON COLUMN wform_officesupplies.f_flow_id IS '流程id';

CREATE TABLE wform_outboundorder (
  f_id VARCHAR(50) NOT NULL, 
  f_flowid VARCHAR(50), 
  f_flowtitle VARCHAR(50), 
  f_flowurgent INTEGER, 
  f_billno VARCHAR(50), 
  f_customername VARCHAR(50), 
  f_warehouse VARCHAR(50), 
  f_outstorage VARCHAR(50), 
  f_businesspeople VARCHAR(50), 
  f_businesstype VARCHAR(50), 
  f_outbounddate TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_description TEXT, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_flow_id VARCHAR(50),
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE wform_outboundorder IS '出库单';
COMMENT ON COLUMN wform_outboundorder.f_id IS '自然主键';
COMMENT ON COLUMN wform_outboundorder.f_flowid IS '流程主键';
COMMENT ON COLUMN wform_outboundorder.f_flowtitle IS '流程标题';
COMMENT ON COLUMN wform_outboundorder.f_flowurgent IS '紧急程度';
COMMENT ON COLUMN wform_outboundorder.f_billno IS '流程单据';
COMMENT ON COLUMN wform_outboundorder.f_customername IS '客户名称';
COMMENT ON COLUMN wform_outboundorder.f_warehouse IS '仓库';
COMMENT ON COLUMN wform_outboundorder.f_outstorage IS '仓库人';
COMMENT ON COLUMN wform_outboundorder.f_businesspeople IS '业务人员';
COMMENT ON COLUMN wform_outboundorder.f_businesstype IS '业务类型';
COMMENT ON COLUMN wform_outboundorder.f_outbounddate IS '出库日期';
COMMENT ON COLUMN wform_outboundorder.f_description IS '备注';
COMMENT ON COLUMN wform_outboundorder.f_tenant_id IS '租户id';
COMMENT ON COLUMN wform_outboundorder.f_flow_id IS '流程id';

CREATE TABLE wform_outboundorderentry (
  f_id VARCHAR(50) NOT NULL, 
  f_outboundid VARCHAR(50), 
  f_goodsname VARCHAR(50), 
  f_specifications VARCHAR(50), 
  f_unit VARCHAR(50), 
  f_qty VARCHAR(50), 
  f_price DECIMAL(18, 2), 
  f_amount DECIMAL(18, 2), 
  f_description TEXT, 
  f_sortcode BIGINT, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE wform_outboundorderentry IS '出库单明细';
COMMENT ON COLUMN wform_outboundorderentry.f_id IS '自然主键';
COMMENT ON COLUMN wform_outboundorderentry.f_outboundid IS '出库单号';
COMMENT ON COLUMN wform_outboundorderentry.f_goodsname IS '商品名称';
COMMENT ON COLUMN wform_outboundorderentry.f_specifications IS '规格型号';
COMMENT ON COLUMN wform_outboundorderentry.f_unit IS '单位';
COMMENT ON COLUMN wform_outboundorderentry.f_qty IS '数量';
COMMENT ON COLUMN wform_outboundorderentry.f_price IS '单价';
COMMENT ON COLUMN wform_outboundorderentry.f_amount IS '金额';
COMMENT ON COLUMN wform_outboundorderentry.f_description IS '备注';
COMMENT ON COLUMN wform_outboundorderentry.f_sortcode IS '排序码';
COMMENT ON COLUMN wform_outboundorderentry.f_tenant_id IS '租户id';

CREATE TABLE wform_outgoingapply (
  f_id VARCHAR(50) NOT NULL, 
  f_flowid VARCHAR(50), 
  f_flowtitle VARCHAR(50), 
  f_flowurgent INTEGER, 
  f_billno VARCHAR(50), 
  f_applyuser VARCHAR(50), 
  f_department VARCHAR(255), 
  f_applydate TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_outgoingtotle VARCHAR(50), 
  f_starttime TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_endtime TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_destination VARCHAR(50), 
  f_filejson TEXT, 
  f_outgoingcause TEXT, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_flow_id VARCHAR(50),
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE wform_outgoingapply IS '外出申请单';
COMMENT ON COLUMN wform_outgoingapply.f_id IS '自然主键';
COMMENT ON COLUMN wform_outgoingapply.f_flowid IS '流程主键';
COMMENT ON COLUMN wform_outgoingapply.f_flowtitle IS '流程标题';
COMMENT ON COLUMN wform_outgoingapply.f_flowurgent IS '紧急程度';
COMMENT ON COLUMN wform_outgoingapply.f_billno IS '流程单据';
COMMENT ON COLUMN wform_outgoingapply.f_applyuser IS '申请人';
COMMENT ON COLUMN wform_outgoingapply.f_department IS '所在部门';
COMMENT ON COLUMN wform_outgoingapply.f_applydate IS '申请日期';
COMMENT ON COLUMN wform_outgoingapply.f_outgoingtotle IS '外出总计';
COMMENT ON COLUMN wform_outgoingapply.f_starttime IS '开始时间';
COMMENT ON COLUMN wform_outgoingapply.f_endtime IS '结束时间';
COMMENT ON COLUMN wform_outgoingapply.f_destination IS '目的地';
COMMENT ON COLUMN wform_outgoingapply.f_filejson IS '相关附件';
COMMENT ON COLUMN wform_outgoingapply.f_outgoingcause IS '外出事由';
COMMENT ON COLUMN wform_outgoingapply.f_tenant_id IS '租户id';
COMMENT ON COLUMN wform_outgoingapply.f_flow_id IS '流程id';

CREATE TABLE wform_paydistribution (
  f_id VARCHAR(50) NOT NULL, 
  f_flowid VARCHAR(50), 
  f_flowtitle VARCHAR(50), 
  f_flowurgent INTEGER, 
  f_billno VARCHAR(50), 
  f_month VARCHAR(50), 
  f_issuingunit VARCHAR(50), 
  f_department VARCHAR(255), 
  f_position VARCHAR(50), 
  f_basesalary DECIMAL(18, 2), 
  f_actualattendance VARCHAR(50), 
  f_allowance DECIMAL(18, 2), 
  f_incometax DECIMAL(18, 2), 
  f_insurance DECIMAL(18, 2), 
  f_performance DECIMAL(18, 2), 
  f_overtimepay DECIMAL(18, 2), 
  f_grosspay DECIMAL(18, 2), 
  f_payroll DECIMAL(18, 2), 
  f_description TEXT, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_flow_id VARCHAR(50),
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE wform_paydistribution IS '薪酬发放';
COMMENT ON COLUMN wform_paydistribution.f_id IS '自然主键';
COMMENT ON COLUMN wform_paydistribution.f_flowid IS '流程主键';
COMMENT ON COLUMN wform_paydistribution.f_flowtitle IS '流程标题';
COMMENT ON COLUMN wform_paydistribution.f_flowurgent IS '紧急程度';
COMMENT ON COLUMN wform_paydistribution.f_billno IS '流程单据';
COMMENT ON COLUMN wform_paydistribution.f_month IS '所属月份';
COMMENT ON COLUMN wform_paydistribution.f_issuingunit IS '发放单位';
COMMENT ON COLUMN wform_paydistribution.f_department IS '员工部门';
COMMENT ON COLUMN wform_paydistribution.f_position IS '员工职位';
COMMENT ON COLUMN wform_paydistribution.f_basesalary IS '基本薪资';
COMMENT ON COLUMN wform_paydistribution.f_actualattendance IS '出勤天数';
COMMENT ON COLUMN wform_paydistribution.f_allowance IS '员工津贴';
COMMENT ON COLUMN wform_paydistribution.f_incometax IS '所得税';
COMMENT ON COLUMN wform_paydistribution.f_insurance IS '员工保险';
COMMENT ON COLUMN wform_paydistribution.f_performance IS '员工绩效';
COMMENT ON COLUMN wform_paydistribution.f_overtimepay IS '加班费用';
COMMENT ON COLUMN wform_paydistribution.f_grosspay IS '应发工资';
COMMENT ON COLUMN wform_paydistribution.f_payroll IS '实发工资';
COMMENT ON COLUMN wform_paydistribution.f_description IS '备注';
COMMENT ON COLUMN wform_paydistribution.f_tenant_id IS '租户id';
COMMENT ON COLUMN wform_paydistribution.f_flow_id IS '流程id';

CREATE TABLE wform_paymentapply (
  f_id VARCHAR(50) NOT NULL, 
  f_flowid VARCHAR(50), 
  f_flowtitle VARCHAR(50), 
  f_flowurgent INTEGER, 
  f_billno VARCHAR(50), 
  f_applyuser VARCHAR(50), 
  f_departmental VARCHAR(255), 
  f_purposename VARCHAR(50), 
  f_projectcategory VARCHAR(50), 
  f_projectleader VARCHAR(50), 
  f_openingbank VARCHAR(50), 
  f_beneficiaryaccount VARCHAR(50), 
  f_receivablecontact VARCHAR(50), 
  f_paymentunit VARCHAR(50), 
  f_applyamount DECIMAL(18, 2), 
  f_settlementmethod VARCHAR(50), 
  f_paymenttype VARCHAR(50), 
  f_amountpaid DECIMAL(18, 2), 
  f_description TEXT, 
  f_applydate TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_flow_id VARCHAR(50),
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE wform_paymentapply IS '付款申请单';
COMMENT ON COLUMN wform_paymentapply.f_id IS '自然主键';
COMMENT ON COLUMN wform_paymentapply.f_flowid IS '流程主键';
COMMENT ON COLUMN wform_paymentapply.f_flowtitle IS '流程标题';
COMMENT ON COLUMN wform_paymentapply.f_flowurgent IS '紧急程度';
COMMENT ON COLUMN wform_paymentapply.f_billno IS '流程单据';
COMMENT ON COLUMN wform_paymentapply.f_applyuser IS '申请人';
COMMENT ON COLUMN wform_paymentapply.f_departmental IS '申请部门';
COMMENT ON COLUMN wform_paymentapply.f_purposename IS '用途名称';
COMMENT ON COLUMN wform_paymentapply.f_projectcategory IS '项目类别';
COMMENT ON COLUMN wform_paymentapply.f_projectleader IS '项目负责人';
COMMENT ON COLUMN wform_paymentapply.f_openingbank IS '开户银行';
COMMENT ON COLUMN wform_paymentapply.f_beneficiaryaccount IS '收款账号';
COMMENT ON COLUMN wform_paymentapply.f_receivablecontact IS '联系方式';
COMMENT ON COLUMN wform_paymentapply.f_paymentunit IS '付款单位';
COMMENT ON COLUMN wform_paymentapply.f_applyamount IS '申请金额';
COMMENT ON COLUMN wform_paymentapply.f_settlementmethod IS '结算方式';
COMMENT ON COLUMN wform_paymentapply.f_paymenttype IS '付款类型';
COMMENT ON COLUMN wform_paymentapply.f_amountpaid IS '付款金额';
COMMENT ON COLUMN wform_paymentapply.f_description IS '备注';
COMMENT ON COLUMN wform_paymentapply.f_applydate IS '申请日期';
COMMENT ON COLUMN wform_paymentapply.f_tenant_id IS '租户id';
COMMENT ON COLUMN wform_paymentapply.f_flow_id IS '流程id';

CREATE TABLE wform_postbatchtab (
  f_id VARCHAR(50) NOT NULL, 
  f_flowid VARCHAR(50), 
  f_flowtitle VARCHAR(50), 
  f_flowurgent INTEGER, 
  f_billno VARCHAR(50), 
  f_filetitle VARCHAR(50), 
  f_draftedperson VARCHAR(50), 
  f_sendunit VARCHAR(50), 
  f_writingnum VARCHAR(50), 
  f_writingdate TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_sharenum VARCHAR(50), 
  f_filejson TEXT, 
  f_description TEXT, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_flow_id VARCHAR(50),
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE wform_postbatchtab IS '发文呈批表';
COMMENT ON COLUMN wform_postbatchtab.f_id IS '自然主键';
COMMENT ON COLUMN wform_postbatchtab.f_flowid IS '流程主键';
COMMENT ON COLUMN wform_postbatchtab.f_flowtitle IS '流程标题';
COMMENT ON COLUMN wform_postbatchtab.f_flowurgent IS '紧急程度';
COMMENT ON COLUMN wform_postbatchtab.f_billno IS '流程单据';
COMMENT ON COLUMN wform_postbatchtab.f_filetitle IS '文件标题';
COMMENT ON COLUMN wform_postbatchtab.f_draftedperson IS '主办单位';
COMMENT ON COLUMN wform_postbatchtab.f_sendunit IS '发往单位';
COMMENT ON COLUMN wform_postbatchtab.f_writingnum IS '发文编号';
COMMENT ON COLUMN wform_postbatchtab.f_writingdate IS '发文日期';
COMMENT ON COLUMN wform_postbatchtab.f_sharenum IS '份数';
COMMENT ON COLUMN wform_postbatchtab.f_filejson IS '相关附件';
COMMENT ON COLUMN wform_postbatchtab.f_description IS '备注';
COMMENT ON COLUMN wform_postbatchtab.f_tenant_id IS '租户id';
COMMENT ON COLUMN wform_postbatchtab.f_flow_id IS '流程id';

CREATE TABLE wform_procurementmaterial (
  f_id VARCHAR(50) NOT NULL, 
  f_flowid VARCHAR(50), 
  f_flowtitle VARCHAR(50), 
  f_flowurgent INTEGER, 
  f_billno VARCHAR(50), 
  f_applyuser VARCHAR(50), 
  f_departmental VARCHAR(255), 
  f_applydate TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_purchaseunit VARCHAR(50), 
  f_deliverymode VARCHAR(50), 
  f_deliveryaddress VARCHAR(50), 
  f_paymentmethod VARCHAR(50), 
  f_paymentmoney DECIMAL(18, 2), 
  f_filejson TEXT, 
  f_reason TEXT, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_flow_id VARCHAR(50),
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE wform_procurementmaterial IS '采购原材料';
COMMENT ON COLUMN wform_procurementmaterial.f_id IS '自然主键';
COMMENT ON COLUMN wform_procurementmaterial.f_flowid IS '流程主键';
COMMENT ON COLUMN wform_procurementmaterial.f_flowtitle IS '流程标题';
COMMENT ON COLUMN wform_procurementmaterial.f_flowurgent IS '紧急程度';
COMMENT ON COLUMN wform_procurementmaterial.f_billno IS '流程单据';
COMMENT ON COLUMN wform_procurementmaterial.f_applyuser IS '申请人';
COMMENT ON COLUMN wform_procurementmaterial.f_departmental IS '申请部门';
COMMENT ON COLUMN wform_procurementmaterial.f_applydate IS '申请日期';
COMMENT ON COLUMN wform_procurementmaterial.f_purchaseunit IS '采购单位';
COMMENT ON COLUMN wform_procurementmaterial.f_deliverymode IS '送货方式';
COMMENT ON COLUMN wform_procurementmaterial.f_deliveryaddress IS '送货地址';
COMMENT ON COLUMN wform_procurementmaterial.f_paymentmethod IS '付款方式';
COMMENT ON COLUMN wform_procurementmaterial.f_paymentmoney IS '付款金额';
COMMENT ON COLUMN wform_procurementmaterial.f_filejson IS '相关附件';
COMMENT ON COLUMN wform_procurementmaterial.f_reason IS '用途原因';
COMMENT ON COLUMN wform_procurementmaterial.f_tenant_id IS '租户id';
COMMENT ON COLUMN wform_procurementmaterial.f_flow_id IS '流程id';

CREATE TABLE wform_procurementmaterialentry (
  f_id VARCHAR(50) NOT NULL, 
  f_procurementid VARCHAR(50), 
  f_goodsname VARCHAR(50), 
  f_specifications VARCHAR(50), 
  f_unit TEXT, 
  f_qty VARCHAR(50), 
  f_price DECIMAL(18, 2), 
  f_amount DECIMAL(18, 2), 
  f_description TEXT, 
  f_sortcode BIGINT, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE wform_procurementmaterialentry IS '采购明细';
COMMENT ON COLUMN wform_procurementmaterialentry.f_id IS '自然主键';
COMMENT ON COLUMN wform_procurementmaterialentry.f_procurementid IS '采购主键';
COMMENT ON COLUMN wform_procurementmaterialentry.f_goodsname IS '商品名称';
COMMENT ON COLUMN wform_procurementmaterialentry.f_specifications IS '规格型号';
COMMENT ON COLUMN wform_procurementmaterialentry.f_unit IS '单位';
COMMENT ON COLUMN wform_procurementmaterialentry.f_qty IS '数量';
COMMENT ON COLUMN wform_procurementmaterialentry.f_price IS '单价';
COMMENT ON COLUMN wform_procurementmaterialentry.f_amount IS '金额';
COMMENT ON COLUMN wform_procurementmaterialentry.f_description IS '备注';
COMMENT ON COLUMN wform_procurementmaterialentry.f_sortcode IS '排序码';
COMMENT ON COLUMN wform_procurementmaterialentry.f_tenant_id IS '租户id';

CREATE TABLE wform_purchaselist (
  f_id VARCHAR(50) NOT NULL, 
  f_flowid VARCHAR(50), 
  f_flowtitle VARCHAR(50), 
  f_flowurgent INTEGER, 
  f_billno VARCHAR(50), 
  f_applyuser VARCHAR(50), 
  f_departmental VARCHAR(255), 
  f_vendorname VARCHAR(50), 
  f_buyer VARCHAR(50), 
  f_purchasedate TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_warehouse VARCHAR(50), 
  f_telephone VARCHAR(50), 
  f_paymentmethod VARCHAR(50), 
  f_paymentmoney DECIMAL(18, 2), 
  f_filejson TEXT, 
  f_reason TEXT, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_flow_id VARCHAR(50),
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE wform_purchaselist IS '日常物品采购清单';
COMMENT ON COLUMN wform_purchaselist.f_id IS '自然主键';
COMMENT ON COLUMN wform_purchaselist.f_flowid IS '流程主键';
COMMENT ON COLUMN wform_purchaselist.f_flowtitle IS '流程标题';
COMMENT ON COLUMN wform_purchaselist.f_flowurgent IS '紧急程度';
COMMENT ON COLUMN wform_purchaselist.f_billno IS '流程单据';
COMMENT ON COLUMN wform_purchaselist.f_applyuser IS '申请人';
COMMENT ON COLUMN wform_purchaselist.f_departmental IS '所在部门';
COMMENT ON COLUMN wform_purchaselist.f_vendorname IS '供应商名称';
COMMENT ON COLUMN wform_purchaselist.f_buyer IS '采购人员';
COMMENT ON COLUMN wform_purchaselist.f_purchasedate IS '采购日期';
COMMENT ON COLUMN wform_purchaselist.f_warehouse IS '仓库';
COMMENT ON COLUMN wform_purchaselist.f_telephone IS '联系方式';
COMMENT ON COLUMN wform_purchaselist.f_paymentmethod IS '支付方式';
COMMENT ON COLUMN wform_purchaselist.f_paymentmoney IS '支付总额';
COMMENT ON COLUMN wform_purchaselist.f_filejson IS '相关附件';
COMMENT ON COLUMN wform_purchaselist.f_reason IS '用途原因';
COMMENT ON COLUMN wform_purchaselist.f_tenant_id IS '租户id';
COMMENT ON COLUMN wform_purchaselist.f_flow_id IS '流程id';

CREATE TABLE wform_purchaselistentry (
  f_id VARCHAR(50) NOT NULL, 
  f_purchaseid VARCHAR(50), 
  f_goodsname VARCHAR(50), 
  f_specifications VARCHAR(50), 
  f_unit VARCHAR(50), 
  f_qty VARCHAR(50), 
  f_price DECIMAL(18, 2), 
  f_amount DECIMAL(18, 2), 
  f_description TEXT, 
  f_sortcode BIGINT, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE wform_purchaselistentry IS '日常物品采购清单';
COMMENT ON COLUMN wform_purchaselistentry.f_id IS '自然主键';
COMMENT ON COLUMN wform_purchaselistentry.f_purchaseid IS '采购主键';
COMMENT ON COLUMN wform_purchaselistentry.f_goodsname IS '商品名称';
COMMENT ON COLUMN wform_purchaselistentry.f_specifications IS '规格型号';
COMMENT ON COLUMN wform_purchaselistentry.f_unit IS '单位';
COMMENT ON COLUMN wform_purchaselistentry.f_qty IS '数量';
COMMENT ON COLUMN wform_purchaselistentry.f_price IS '单价';
COMMENT ON COLUMN wform_purchaselistentry.f_amount IS '金额';
COMMENT ON COLUMN wform_purchaselistentry.f_description IS '备注';
COMMENT ON COLUMN wform_purchaselistentry.f_sortcode IS '排序码';
COMMENT ON COLUMN wform_purchaselistentry.f_tenant_id IS '租户id';

CREATE TABLE wform_quotationapproval (
  f_id VARCHAR(50) NOT NULL, 
  f_flowid VARCHAR(50), 
  f_flowtitle VARCHAR(50), 
  f_flowurgent INTEGER, 
  f_billno VARCHAR(50), 
  f_writer VARCHAR(50), 
  f_writedate TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_customername VARCHAR(50), 
  f_quotationtype VARCHAR(50), 
  f_partnername VARCHAR(50), 
  f_standardfile VARCHAR(50), 
  f_custsituation TEXT, 
  f_filejson TEXT, 
  f_type VARCHAR(255), 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_flow_id VARCHAR(50),
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE wform_quotationapproval IS '报价审批表';
COMMENT ON COLUMN wform_quotationapproval.f_id IS '自然主键';
COMMENT ON COLUMN wform_quotationapproval.f_flowid IS '流程主键';
COMMENT ON COLUMN wform_quotationapproval.f_flowtitle IS '流程标题';
COMMENT ON COLUMN wform_quotationapproval.f_flowurgent IS '流程等级';
COMMENT ON COLUMN wform_quotationapproval.f_billno IS '流程单据';
COMMENT ON COLUMN wform_quotationapproval.f_writer IS '填报人';
COMMENT ON COLUMN wform_quotationapproval.f_writedate IS '填表日期';
COMMENT ON COLUMN wform_quotationapproval.f_customername IS '客户名称';
COMMENT ON COLUMN wform_quotationapproval.f_quotationtype IS '类型';
COMMENT ON COLUMN wform_quotationapproval.f_partnername IS '合作人名';
COMMENT ON COLUMN wform_quotationapproval.f_standardfile IS '模板参考';
COMMENT ON COLUMN wform_quotationapproval.f_custsituation IS '情况描述';
COMMENT ON COLUMN wform_quotationapproval.f_filejson IS '相关附件';
COMMENT ON COLUMN wform_quotationapproval.f_type IS '报价类型';
COMMENT ON COLUMN wform_quotationapproval.f_tenant_id IS '租户id';
COMMENT ON COLUMN wform_quotationapproval.f_flow_id IS '流程id';

CREATE TABLE wform_receiptprocessing (
  f_id VARCHAR(50) NOT NULL, 
  f_flowid VARCHAR(50), 
  f_flowtitle VARCHAR(50), 
  f_flowurgent INTEGER, 
  f_billno VARCHAR(50), 
  f_filetitle VARCHAR(50), 
  f_communicationunit VARCHAR(50), 
  f_letternum VARCHAR(50), 
  f_receiptdate TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_filejson TEXT, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_flow_id VARCHAR(50),
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE wform_receiptprocessing IS '收文处理表';
COMMENT ON COLUMN wform_receiptprocessing.f_id IS '自然主键';
COMMENT ON COLUMN wform_receiptprocessing.f_flowid IS '流程主键';
COMMENT ON COLUMN wform_receiptprocessing.f_flowtitle IS '流程标题';
COMMENT ON COLUMN wform_receiptprocessing.f_flowurgent IS '紧急程度';
COMMENT ON COLUMN wform_receiptprocessing.f_billno IS '流程单据';
COMMENT ON COLUMN wform_receiptprocessing.f_filetitle IS '文件标题';
COMMENT ON COLUMN wform_receiptprocessing.f_communicationunit IS '来文单位';
COMMENT ON COLUMN wform_receiptprocessing.f_letternum IS '来文字号';
COMMENT ON COLUMN wform_receiptprocessing.f_receiptdate IS '收文日期';
COMMENT ON COLUMN wform_receiptprocessing.f_filejson IS '相关附件';
COMMENT ON COLUMN wform_receiptprocessing.f_tenant_id IS '租户id';
COMMENT ON COLUMN wform_receiptprocessing.f_flow_id IS '流程id';

CREATE TABLE wform_receiptsign (
  f_id VARCHAR(50) NOT NULL, 
  f_flowid VARCHAR(50), 
  f_flowtitle VARCHAR(50), 
  f_flowurgent INTEGER, 
  f_billno VARCHAR(50), 
  f_receipttitle VARCHAR(50), 
  f_department VARCHAR(255), 
  f_collector VARCHAR(50), 
  f_filejson TEXT, 
  f_receiptpaper TEXT, 
  f_receiptdate TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_flow_id VARCHAR(50),
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE wform_receiptsign IS '收文签呈单';
COMMENT ON COLUMN wform_receiptsign.f_id IS '自然主键';
COMMENT ON COLUMN wform_receiptsign.f_flowid IS '流程主键';
COMMENT ON COLUMN wform_receiptsign.f_flowtitle IS '流程标题';
COMMENT ON COLUMN wform_receiptsign.f_flowurgent IS '紧急程度';
COMMENT ON COLUMN wform_receiptsign.f_billno IS '流程单据';
COMMENT ON COLUMN wform_receiptsign.f_receipttitle IS '收文标题';
COMMENT ON COLUMN wform_receiptsign.f_department IS '收文部门';
COMMENT ON COLUMN wform_receiptsign.f_collector IS '收文人';
COMMENT ON COLUMN wform_receiptsign.f_filejson IS '相关附件';
COMMENT ON COLUMN wform_receiptsign.f_receiptpaper IS '收文简述';
COMMENT ON COLUMN wform_receiptsign.f_receiptdate IS '收文日期';
COMMENT ON COLUMN wform_receiptsign.f_tenant_id IS '租户id';
COMMENT ON COLUMN wform_receiptsign.f_flow_id IS '流程id';

CREATE TABLE wform_rewardpunishment (
  f_id VARCHAR(50) NOT NULL, 
  f_flowid VARCHAR(50), 
  f_flowtitle VARCHAR(50), 
  f_flowurgent INTEGER, 
  f_billno VARCHAR(50), 
  f_fullname VARCHAR(50), 
  f_fillfromdate TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_department VARCHAR(255), 
  f_position VARCHAR(50), 
  f_rewardpun DECIMAL(18, 2), 
  f_reason TEXT, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_flow_id VARCHAR(50),
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE wform_rewardpunishment IS '行政赏罚单';
COMMENT ON COLUMN wform_rewardpunishment.f_id IS '自然主键';
COMMENT ON COLUMN wform_rewardpunishment.f_flowid IS '主键';
COMMENT ON COLUMN wform_rewardpunishment.f_flowtitle IS '流程标题';
COMMENT ON COLUMN wform_rewardpunishment.f_flowurgent IS '紧急程度';
COMMENT ON COLUMN wform_rewardpunishment.f_billno IS '流程单据';
COMMENT ON COLUMN wform_rewardpunishment.f_fullname IS '员工姓名';
COMMENT ON COLUMN wform_rewardpunishment.f_fillfromdate IS '填表日期';
COMMENT ON COLUMN wform_rewardpunishment.f_department IS '员工部门';
COMMENT ON COLUMN wform_rewardpunishment.f_position IS '员工职位';
COMMENT ON COLUMN wform_rewardpunishment.f_rewardpun IS '赏罚金额';
COMMENT ON COLUMN wform_rewardpunishment.f_reason IS '赏罚原因';
COMMENT ON COLUMN wform_rewardpunishment.f_tenant_id IS '租户id';
COMMENT ON COLUMN wform_rewardpunishment.f_flow_id IS '流程id';

CREATE TABLE wform_salesorder (
  f_id VARCHAR(50) NOT NULL, 
  f_flowid VARCHAR(50), 
  f_flowtitle VARCHAR(50), 
  f_flowurgent INTEGER, 
  f_billno VARCHAR(50), 
  f_salesman VARCHAR(50), 
  f_customername VARCHAR(50), 
  f_contacts VARCHAR(50), 
  f_contactphone VARCHAR(50), 
  f_customeraddres VARCHAR(50), 
  f_ticketnum VARCHAR(50), 
  f_invoicetype VARCHAR(50), 
  f_paymentmethod VARCHAR(50), 
  f_paymentmoney DECIMAL(18, 2), 
  f_salesdate TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_filejson TEXT, 
  f_description TEXT, 
  f_ticketdate TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE wform_salesorder IS '销售订单';
COMMENT ON COLUMN wform_salesorder.f_id IS '自然主键';
COMMENT ON COLUMN wform_salesorder.f_flowid IS '流程主键';
COMMENT ON COLUMN wform_salesorder.f_flowtitle IS '流程标题';
COMMENT ON COLUMN wform_salesorder.f_flowurgent IS '流程等级';
COMMENT ON COLUMN wform_salesorder.f_billno IS '流程单据';
COMMENT ON COLUMN wform_salesorder.f_salesman IS '业务人员';
COMMENT ON COLUMN wform_salesorder.f_customername IS '客户名称';
COMMENT ON COLUMN wform_salesorder.f_contacts IS '联系人';
COMMENT ON COLUMN wform_salesorder.f_contactphone IS '联系电话';
COMMENT ON COLUMN wform_salesorder.f_customeraddres IS '客户地址';
COMMENT ON COLUMN wform_salesorder.f_ticketnum IS '发票编号';
COMMENT ON COLUMN wform_salesorder.f_invoicetype IS '发票类型';
COMMENT ON COLUMN wform_salesorder.f_paymentmethod IS '付款方式';
COMMENT ON COLUMN wform_salesorder.f_paymentmoney IS '付款金额';
COMMENT ON COLUMN wform_salesorder.f_salesdate IS '销售日期';
COMMENT ON COLUMN wform_salesorder.f_filejson IS '相关附件';
COMMENT ON COLUMN wform_salesorder.f_description IS '描述';
COMMENT ON COLUMN wform_salesorder.f_ticketdate IS '开票日期';
COMMENT ON COLUMN wform_salesorder.f_tenant_id IS '租户id';

CREATE TABLE wform_salesorderentry (
  f_id VARCHAR(50) NOT NULL, 
  f_salesorderid VARCHAR(50), 
  f_goodsname VARCHAR(50), 
  f_specifications VARCHAR(50), 
  f_unit TEXT, 
  f_qty VARCHAR(50), 
  f_price DECIMAL(18, 2), 
  f_amount DECIMAL(18, 2), 
  f_description TEXT, 
  f_sortcode BIGINT, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE wform_salesorderentry IS '销售订单明细';
COMMENT ON COLUMN wform_salesorderentry.f_id IS '自然主键';
COMMENT ON COLUMN wform_salesorderentry.f_salesorderid IS '订单主键';
COMMENT ON COLUMN wform_salesorderentry.f_goodsname IS '商品名称';
COMMENT ON COLUMN wform_salesorderentry.f_specifications IS '规格型号';
COMMENT ON COLUMN wform_salesorderentry.f_unit IS '单位';
COMMENT ON COLUMN wform_salesorderentry.f_qty IS '数量';
COMMENT ON COLUMN wform_salesorderentry.f_price IS '单价';
COMMENT ON COLUMN wform_salesorderentry.f_amount IS '金额';
COMMENT ON COLUMN wform_salesorderentry.f_description IS '描述';
COMMENT ON COLUMN wform_salesorderentry.f_tenant_id IS '租户id';

CREATE TABLE wform_salessupport (
  f_id VARCHAR(50) NOT NULL, 
  f_flowid VARCHAR(50), 
  f_flowtitle VARCHAR(50), 
  f_flowurgent INTEGER, 
  f_billno VARCHAR(50), 
  f_applyuser VARCHAR(50), 
  f_applydate TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_applydept VARCHAR(255), 
  f_customer VARCHAR(50), 
  f_project VARCHAR(50), 
  f_psalesupinfo VARCHAR(50), 
  f_startdate TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_enddate TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_psalesupdays VARCHAR(50), 
  f_psalepredays VARCHAR(50), 
  f_consulmanager VARCHAR(50), 
  f_psalsupconsul VARCHAR(50), 
  f_filejson TEXT, 
  f_salsupconclu TEXT, 
  f_consultresult TEXT, 
  f_ievaluation TEXT, 
  f_conclusion TEXT, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_flow_id VARCHAR(50),
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE wform_salessupport IS '销售支持表';
COMMENT ON COLUMN wform_salessupport.f_id IS '自然主键';
COMMENT ON COLUMN wform_salessupport.f_flowid IS '流程主键';
COMMENT ON COLUMN wform_salessupport.f_flowtitle IS '流程标题';
COMMENT ON COLUMN wform_salessupport.f_flowurgent IS '紧急程度';
COMMENT ON COLUMN wform_salessupport.f_billno IS '流程单据';
COMMENT ON COLUMN wform_salessupport.f_applyuser IS '申请人';
COMMENT ON COLUMN wform_salessupport.f_applydate IS '申请日期';
COMMENT ON COLUMN wform_salessupport.f_applydept IS '申请部门';
COMMENT ON COLUMN wform_salessupport.f_customer IS '相关客户';
COMMENT ON COLUMN wform_salessupport.f_project IS '相关项目';
COMMENT ON COLUMN wform_salessupport.f_psalesupinfo IS '售前支持';
COMMENT ON COLUMN wform_salessupport.f_startdate IS '开始时间';
COMMENT ON COLUMN wform_salessupport.f_enddate IS '结束日期';
COMMENT ON COLUMN wform_salessupport.f_psalesupdays IS '支持天数';
COMMENT ON COLUMN wform_salessupport.f_psalepredays IS '准备天数';
COMMENT ON COLUMN wform_salessupport.f_consulmanager IS '机构咨询';
COMMENT ON COLUMN wform_salessupport.f_psalsupconsul IS '售前顾问';
COMMENT ON COLUMN wform_salessupport.f_salsupconclu IS '销售总结';
COMMENT ON COLUMN wform_salessupport.f_consultresult IS '交付说明';
COMMENT ON COLUMN wform_salessupport.f_ievaluation IS '咨询评价';
COMMENT ON COLUMN wform_salessupport.f_conclusion IS '发起人总结';
COMMENT ON COLUMN wform_salessupport.f_tenant_id IS '租户id';
COMMENT ON COLUMN wform_salessupport.f_flow_id IS '流程id';

CREATE TABLE wform_staffovertime (
  f_id VARCHAR(50) NOT NULL, 
  f_flowid VARCHAR(50), 
  f_flowtitle VARCHAR(50), 
  f_flowurgent INTEGER, 
  f_billno VARCHAR(50), 
  f_applyuser VARCHAR(50), 
  f_department VARCHAR(255), 
  f_applydate TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_totletime VARCHAR(50), 
  f_starttime TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_endtime TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_category VARCHAR(50), 
  f_cause TEXT, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_flow_id VARCHAR(50),
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE wform_staffovertime IS '员工加班申请表';
COMMENT ON COLUMN wform_staffovertime.f_id IS '自然主键';
COMMENT ON COLUMN wform_staffovertime.f_flowid IS '流程标题';
COMMENT ON COLUMN wform_staffovertime.f_flowtitle IS '流程标题';
COMMENT ON COLUMN wform_staffovertime.f_flowurgent IS '紧急程度';
COMMENT ON COLUMN wform_staffovertime.f_billno IS '流程单据';
COMMENT ON COLUMN wform_staffovertime.f_applyuser IS '申请人';
COMMENT ON COLUMN wform_staffovertime.f_department IS '申请部门';
COMMENT ON COLUMN wform_staffovertime.f_applydate IS '申请日期';
COMMENT ON COLUMN wform_staffovertime.f_totletime IS '总计时间';
COMMENT ON COLUMN wform_staffovertime.f_starttime IS '开始时间';
COMMENT ON COLUMN wform_staffovertime.f_endtime IS '结束时间';
COMMENT ON COLUMN wform_staffovertime.f_category IS '记入类别';
COMMENT ON COLUMN wform_staffovertime.f_cause IS '加班事由';
COMMENT ON COLUMN wform_staffovertime.f_tenant_id IS '租户id';
COMMENT ON COLUMN wform_staffovertime.f_flow_id IS '流程id';

CREATE TABLE wform_supplementcard (
  f_id VARCHAR(50) NOT NULL, 
  f_flowid VARCHAR(50), 
  f_flowtitle VARCHAR(50), 
  f_flowurgent INTEGER, 
  f_billno VARCHAR(50), 
  f_fullname VARCHAR(50), 
  f_department VARCHAR(255), 
  f_position VARCHAR(50), 
  f_witness VARCHAR(50), 
  f_supplementnum VARCHAR(50), 
  f_description TEXT, 
  f_applydate TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_starttime TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_endtime TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_flow_id VARCHAR(50),
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE wform_supplementcard IS '补卡申请';
COMMENT ON COLUMN wform_supplementcard.f_id IS '自然主键';
COMMENT ON COLUMN wform_supplementcard.f_flowid IS '流程主键';
COMMENT ON COLUMN wform_supplementcard.f_flowtitle IS '流程标题';
COMMENT ON COLUMN wform_supplementcard.f_flowurgent IS '紧急程度';
COMMENT ON COLUMN wform_supplementcard.f_billno IS '流程单据';
COMMENT ON COLUMN wform_supplementcard.f_fullname IS '员工姓名';
COMMENT ON COLUMN wform_supplementcard.f_department IS '所在部门';
COMMENT ON COLUMN wform_supplementcard.f_position IS '所在职务';
COMMENT ON COLUMN wform_supplementcard.f_witness IS '证明人';
COMMENT ON COLUMN wform_supplementcard.f_supplementnum IS '补卡次数';
COMMENT ON COLUMN wform_supplementcard.f_description IS '备注';
COMMENT ON COLUMN wform_supplementcard.f_applydate IS '申请日期';
COMMENT ON COLUMN wform_supplementcard.f_starttime IS '开始时间';
COMMENT ON COLUMN wform_supplementcard.f_endtime IS '结束日期';
COMMENT ON COLUMN wform_supplementcard.f_tenant_id IS '租户id';
COMMENT ON COLUMN wform_supplementcard.f_flow_id IS '流程id';

CREATE TABLE wform_travelapply (
  f_id VARCHAR(50) NOT NULL, 
  f_flowid VARCHAR(50), 
  f_flowtitle VARCHAR(50), 
  f_flowurgent INTEGER, 
  f_billno VARCHAR(50), 
  f_travelman VARCHAR(50), 
  f_applydate TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_departmental VARCHAR(255), 
  f_position VARCHAR(50), 
  f_startdate TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_enddate TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_startplace VARCHAR(50), 
  f_destination VARCHAR(50), 
  f_prepaidtravel DECIMAL(18, 2), 
  f_description TEXT, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_flow_id VARCHAR(50),
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE wform_travelapply IS '出差预支申请单';
COMMENT ON COLUMN wform_travelapply.f_id IS '自然主键';
COMMENT ON COLUMN wform_travelapply.f_flowid IS '流程主键';
COMMENT ON COLUMN wform_travelapply.f_flowtitle IS '流程标题';
COMMENT ON COLUMN wform_travelapply.f_flowurgent IS '紧急程度';
COMMENT ON COLUMN wform_travelapply.f_billno IS '流程单据';
COMMENT ON COLUMN wform_travelapply.f_travelman IS '出差人';
COMMENT ON COLUMN wform_travelapply.f_applydate IS '申请日期';
COMMENT ON COLUMN wform_travelapply.f_departmental IS '所属部门';
COMMENT ON COLUMN wform_travelapply.f_position IS '所属职务';
COMMENT ON COLUMN wform_travelapply.f_startdate IS '开始日期';
COMMENT ON COLUMN wform_travelapply.f_enddate IS '结束日期';
COMMENT ON COLUMN wform_travelapply.f_startplace IS '起始地点';
COMMENT ON COLUMN wform_travelapply.f_destination IS '目的地';
COMMENT ON COLUMN wform_travelapply.f_prepaidtravel IS '预支旅费';
COMMENT ON COLUMN wform_travelapply.f_description IS '备注';
COMMENT ON COLUMN wform_travelapply.f_tenant_id IS '租户id';
COMMENT ON COLUMN wform_travelapply.f_flow_id IS '流程id';

CREATE TABLE wform_travelreimbursement (
  f_id VARCHAR(50) NOT NULL, 
  f_flowid VARCHAR(50), 
  f_flowtitle VARCHAR(50), 
  f_flowurgent INTEGER, 
  f_billno VARCHAR(50), 
  f_applyuser VARCHAR(50), 
  f_departmental VARCHAR(255), 
  f_billsnum VARCHAR(50), 
  f_businessmission TEXT, 
  f_setoutdate TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_returndate TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_destination VARCHAR(50), 
  f_planeticket DECIMAL(18, 2), 
  f_fare DECIMAL(18, 2), 
  f_getaccommodation DECIMAL(18, 2), 
  f_travelallowance DECIMAL(18, 2), 
  f_other DECIMAL(18, 2), 
  f_total DECIMAL(18, 2), 
  f_reimbursementamount DECIMAL(18, 2), 
  f_loanamount DECIMAL(18, 2), 
  f_sumofmoney DECIMAL(18, 2), 
  f_traveleruser VARCHAR(50), 
  f_vehiclemileage DECIMAL(18, 2), 
  f_roadfee DECIMAL(18, 2), 
  f_parkingrate DECIMAL(18, 2), 
  f_mealallowance DECIMAL(18, 2), 
  f_breakdownfee DECIMAL(18, 2), 
  f_reimbursementid VARCHAR(50), 
  f_railtransit DECIMAL(18, 2), 
  f_applydate TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_versions INTEGER, 
  f_flowtaskid VARCHAR(50), 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_flow_id VARCHAR(50),
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE wform_travelreimbursement IS '差旅报销申请表';
COMMENT ON COLUMN wform_travelreimbursement.f_id IS '自然主键';
COMMENT ON COLUMN wform_travelreimbursement.f_flowid IS '流程主键';
COMMENT ON COLUMN wform_travelreimbursement.f_flowtitle IS '流程标题';
COMMENT ON COLUMN wform_travelreimbursement.f_flowurgent IS '流程等级';
COMMENT ON COLUMN wform_travelreimbursement.f_billno IS '流程单据';
COMMENT ON COLUMN wform_travelreimbursement.f_applyuser IS '申请人';
COMMENT ON COLUMN wform_travelreimbursement.f_departmental IS '申请部门';
COMMENT ON COLUMN wform_travelreimbursement.f_billsnum IS '票据数';
COMMENT ON COLUMN wform_travelreimbursement.f_businessmission IS '出差任务';
COMMENT ON COLUMN wform_travelreimbursement.f_setoutdate IS '出发日期';
COMMENT ON COLUMN wform_travelreimbursement.f_returndate IS '回归日期';
COMMENT ON COLUMN wform_travelreimbursement.f_destination IS '到达地';
COMMENT ON COLUMN wform_travelreimbursement.f_planeticket IS '机票费';
COMMENT ON COLUMN wform_travelreimbursement.f_fare IS '车船费';
COMMENT ON COLUMN wform_travelreimbursement.f_getaccommodation IS '住宿费用';
COMMENT ON COLUMN wform_travelreimbursement.f_travelallowance IS '出差补助';
COMMENT ON COLUMN wform_travelreimbursement.f_other IS '其他费用';
COMMENT ON COLUMN wform_travelreimbursement.f_total IS '合计';
COMMENT ON COLUMN wform_travelreimbursement.f_reimbursementamount IS '报销金额';
COMMENT ON COLUMN wform_travelreimbursement.f_loanamount IS '借款金额';
COMMENT ON COLUMN wform_travelreimbursement.f_sumofmoney IS '补找金额';
COMMENT ON COLUMN wform_travelreimbursement.f_vehiclemileage IS '车辆里程';
COMMENT ON COLUMN wform_travelreimbursement.f_roadfee IS '过路费';
COMMENT ON COLUMN wform_travelreimbursement.f_parkingrate IS '停车费';
COMMENT ON COLUMN wform_travelreimbursement.f_mealallowance IS '餐补费用';
COMMENT ON COLUMN wform_travelreimbursement.f_breakdownfee IS '故障报修费';
COMMENT ON COLUMN wform_travelreimbursement.f_reimbursementid IS '报销编号';
COMMENT ON COLUMN wform_travelreimbursement.f_railtransit IS '轨道交通费';
COMMENT ON COLUMN wform_travelreimbursement.f_applydate IS '申请时间';
COMMENT ON COLUMN wform_travelreimbursement.f_versions IS '乐观锁';
COMMENT ON COLUMN wform_travelreimbursement.f_flowtaskid IS '流程任务主键';
COMMENT ON COLUMN wform_travelreimbursement.f_tenant_id IS '租户id';
COMMENT ON COLUMN wform_travelreimbursement.f_flow_id IS '流程id';

CREATE TABLE wform_vehicleapply (
  f_id VARCHAR(50) NOT NULL, 
  f_flowid VARCHAR(50), 
  f_flowtitle VARCHAR(50), 
  f_flowurgent INTEGER, 
  f_billno VARCHAR(50), 
  f_carman VARCHAR(50), 
  f_department VARCHAR(255), 
  f_platenum VARCHAR(50), 
  f_destination VARCHAR(50), 
  f_roadfee DECIMAL(18, 2), 
  f_kilometrenum VARCHAR(50), 
  f_entourage VARCHAR(50), 
  f_description TEXT, 
  f_startdate TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_enddate TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_flow_id VARCHAR(50),
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE wform_vehicleapply IS '车辆申请';
COMMENT ON COLUMN wform_vehicleapply.f_id IS '自然主键';
COMMENT ON COLUMN wform_vehicleapply.f_flowid IS '流程主键';
COMMENT ON COLUMN wform_vehicleapply.f_flowtitle IS '流程标题';
COMMENT ON COLUMN wform_vehicleapply.f_flowurgent IS '紧急程度';
COMMENT ON COLUMN wform_vehicleapply.f_billno IS '流程单据';
COMMENT ON COLUMN wform_vehicleapply.f_carman IS '用车人';
COMMENT ON COLUMN wform_vehicleapply.f_department IS '所在部门';
COMMENT ON COLUMN wform_vehicleapply.f_platenum IS '车牌号';
COMMENT ON COLUMN wform_vehicleapply.f_destination IS '目的地';
COMMENT ON COLUMN wform_vehicleapply.f_roadfee IS '路费金额';
COMMENT ON COLUMN wform_vehicleapply.f_kilometrenum IS '公里数';
COMMENT ON COLUMN wform_vehicleapply.f_entourage IS '随行人数';
COMMENT ON COLUMN wform_vehicleapply.f_description IS '备注';
COMMENT ON COLUMN wform_vehicleapply.f_startdate IS '开始日期';
COMMENT ON COLUMN wform_vehicleapply.f_enddate IS '结束日期';
COMMENT ON COLUMN wform_vehicleapply.f_tenant_id IS '租户id';
COMMENT ON COLUMN wform_vehicleapply.f_flow_id IS '流程id';

CREATE TABLE wform_violationhandling (
  f_id VARCHAR(50) NOT NULL, 
  f_flowid VARCHAR(50), 
  f_flowtitle VARCHAR(50), 
  f_flowurgent INTEGER, 
  f_billno VARCHAR(50), 
  f_platenum VARCHAR(50), 
  f_driver VARCHAR(50), 
  f_leadingofficial VARCHAR(50), 
  f_violationsite VARCHAR(50), 
  f_violationbehavior VARCHAR(50), 
  f_deduction VARCHAR(50), 
  f_amountmoney DECIMAL(18, 2), 
  f_description TEXT, 
  f_noticedate TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_peccancydate TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_limitdate TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_flow_id VARCHAR(50),
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE wform_violationhandling IS '违章处理申请表';
COMMENT ON COLUMN wform_violationhandling.f_id IS '自然主键';
COMMENT ON COLUMN wform_violationhandling.f_flowid IS '流程主键';
COMMENT ON COLUMN wform_violationhandling.f_flowtitle IS '流程标题';
COMMENT ON COLUMN wform_violationhandling.f_flowurgent IS '紧急程度';
COMMENT ON COLUMN wform_violationhandling.f_billno IS '流程单据';
COMMENT ON COLUMN wform_violationhandling.f_platenum IS '车牌号';
COMMENT ON COLUMN wform_violationhandling.f_driver IS '驾驶人';
COMMENT ON COLUMN wform_violationhandling.f_leadingofficial IS '负责人';
COMMENT ON COLUMN wform_violationhandling.f_violationsite IS '违章地点';
COMMENT ON COLUMN wform_violationhandling.f_violationbehavior IS '违章行为';
COMMENT ON COLUMN wform_violationhandling.f_deduction IS '违章扣分';
COMMENT ON COLUMN wform_violationhandling.f_amountmoney IS '违章罚款';
COMMENT ON COLUMN wform_violationhandling.f_description IS '备注';
COMMENT ON COLUMN wform_violationhandling.f_noticedate IS '通知日期';
COMMENT ON COLUMN wform_violationhandling.f_peccancydate IS '违章日期';
COMMENT ON COLUMN wform_violationhandling.f_limitdate IS '限处理日期';
COMMENT ON COLUMN wform_violationhandling.f_tenant_id IS '租户id';
COMMENT ON COLUMN wform_violationhandling.f_flow_id IS '流程id';

CREATE TABLE wform_warehousereceipt (
  f_id VARCHAR(50) NOT NULL, 
  f_flowid VARCHAR(50), 
  f_flowtitle VARCHAR(50), 
  f_flowurgent INTEGER, 
  f_billno VARCHAR(50), 
  f_suppliername VARCHAR(50), 
  f_contactphone VARCHAR(50), 
  f_warehouscategory VARCHAR(50), 
  f_warehouse VARCHAR(50), 
  f_warehousespeople VARCHAR(50), 
  f_deliveryno VARCHAR(50), 
  f_warehouseno VARCHAR(50), 
  f_warehousdate TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_flow_id VARCHAR(50),
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE wform_warehousereceipt IS '入库申请单';
COMMENT ON COLUMN wform_warehousereceipt.f_id IS '自然主键';
COMMENT ON COLUMN wform_warehousereceipt.f_flowid IS '流程主键';
COMMENT ON COLUMN wform_warehousereceipt.f_flowtitle IS '流程标题';
COMMENT ON COLUMN wform_warehousereceipt.f_flowurgent IS '紧急程度';
COMMENT ON COLUMN wform_warehousereceipt.f_billno IS '流程单据';
COMMENT ON COLUMN wform_warehousereceipt.f_suppliername IS '供应商名称';
COMMENT ON COLUMN wform_warehousereceipt.f_contactphone IS '联系电话';
COMMENT ON COLUMN wform_warehousereceipt.f_warehouscategory IS '入库类别';
COMMENT ON COLUMN wform_warehousereceipt.f_warehouse IS '仓库';
COMMENT ON COLUMN wform_warehousereceipt.f_warehousespeople IS '入库人';
COMMENT ON COLUMN wform_warehousereceipt.f_deliveryno IS '送货单号';
COMMENT ON COLUMN wform_warehousereceipt.f_warehouseno IS '入库单号';
COMMENT ON COLUMN wform_warehousereceipt.f_warehousdate IS '入库日期';
COMMENT ON COLUMN wform_warehousereceipt.f_tenant_id IS '租户id';
COMMENT ON COLUMN wform_warehousereceipt.f_flow_id IS '流程id';

CREATE TABLE wform_warehousereceiptentry (
  f_id VARCHAR(50) NOT NULL, 
  f_warehouseid VARCHAR(50), 
  f_goodsname VARCHAR(50), 
  f_specifications VARCHAR(50), 
  f_unit VARCHAR(50), 
  f_qty VARCHAR(50), 
  f_price DECIMAL(18, 2), 
  f_amount DECIMAL(18, 2), 
  f_description TEXT, 
  f_sortcode BIGINT, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE wform_warehousereceiptentry IS '出库单明细';
COMMENT ON COLUMN wform_warehousereceiptentry.f_id IS '自然主键';
COMMENT ON COLUMN wform_warehousereceiptentry.f_warehouseid IS '入库主键';
COMMENT ON COLUMN wform_warehousereceiptentry.f_goodsname IS '商品名称';
COMMENT ON COLUMN wform_warehousereceiptentry.f_specifications IS '规格型号';
COMMENT ON COLUMN wform_warehousereceiptentry.f_unit IS '单位';
COMMENT ON COLUMN wform_warehousereceiptentry.f_qty IS '数量';
COMMENT ON COLUMN wform_warehousereceiptentry.f_price IS '单价';
COMMENT ON COLUMN wform_warehousereceiptentry.f_amount IS '金额';
COMMENT ON COLUMN wform_warehousereceiptentry.f_description IS '备注';
COMMENT ON COLUMN wform_warehousereceiptentry.f_sortcode IS '排序码';
COMMENT ON COLUMN wform_warehousereceiptentry.f_tenant_id IS '租户id';

CREATE TABLE wform_workcontactsheet (
  f_id VARCHAR(50) NOT NULL, 
  f_flowid VARCHAR(50), 
  f_flowtitle VARCHAR(50), 
  f_flowurgent INTEGER, 
  f_billno VARCHAR(50), 
  f_drawpeople VARCHAR(50), 
  f_issuingdepartment VARCHAR(255), 
  f_servicedepartment VARCHAR(255), 
  f_recipients VARCHAR(50), 
  f_coordination TEXT, 
  f_filejson TEXT, 
  f_todate TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_collectiondate TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_flow_id VARCHAR(50),
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE wform_workcontactsheet IS '工作联系单';
COMMENT ON COLUMN wform_workcontactsheet.f_id IS '自然主键';
COMMENT ON COLUMN wform_workcontactsheet.f_flowid IS '流程主键';
COMMENT ON COLUMN wform_workcontactsheet.f_flowtitle IS '流程标题';
COMMENT ON COLUMN wform_workcontactsheet.f_flowurgent IS '紧急程度';
COMMENT ON COLUMN wform_workcontactsheet.f_billno IS '流程单据';
COMMENT ON COLUMN wform_workcontactsheet.f_drawpeople IS '发件人';
COMMENT ON COLUMN wform_workcontactsheet.f_issuingdepartment IS '发件部门';
COMMENT ON COLUMN wform_workcontactsheet.f_servicedepartment IS '收件部门';
COMMENT ON COLUMN wform_workcontactsheet.f_recipients IS '收件人';
COMMENT ON COLUMN wform_workcontactsheet.f_coordination IS '协调事项';
COMMENT ON COLUMN wform_workcontactsheet.f_filejson IS '相关附件';
COMMENT ON COLUMN wform_workcontactsheet.f_todate IS '发件日期';
COMMENT ON COLUMN wform_workcontactsheet.f_collectiondate IS '收件日期';
COMMENT ON COLUMN wform_workcontactsheet.f_tenant_id IS '租户id';
COMMENT ON COLUMN wform_workcontactsheet.f_flow_id IS '流程id';

CREATE TABLE wform_zjf_wikxqi (
  userselectfield101 VARCHAR(255), 
  f_id VARCHAR(50) NOT NULL, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE wform_zjf_wikxqi IS '主表';
COMMENT ON COLUMN wform_zjf_wikxqi.userselectfield101 IS '用户选择';
COMMENT ON COLUMN wform_zjf_wikxqi.f_id IS '主键';
COMMENT ON COLUMN wform_zjf_wikxqi.f_tenant_id IS '租户id';

CREATE TABLE workflow_candidates (
  f_id VARCHAR(50) NOT NULL, 
  f_node_code VARCHAR(50), 
  f_task_id VARCHAR(50), 
  f_handle_id VARCHAR(50), 
  f_account VARCHAR(50), 
  f_candidates TEXT, 
  f_operator_id VARCHAR(50), 
  f_type INTEGER, 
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
COMMENT ON TABLE workflow_candidates IS '流程候选人/异常处理人';
COMMENT ON COLUMN workflow_candidates.f_id IS '自然主键';
COMMENT ON COLUMN workflow_candidates.f_node_code IS '节点编码';
COMMENT ON COLUMN workflow_candidates.f_task_id IS '任务id';
COMMENT ON COLUMN workflow_candidates.f_handle_id IS '审批人id';
COMMENT ON COLUMN workflow_candidates.f_account IS '审批人账号';
COMMENT ON COLUMN workflow_candidates.f_candidates IS '候选人';
COMMENT ON COLUMN workflow_candidates.f_operator_id IS '经办主键';
COMMENT ON COLUMN workflow_candidates.f_type IS '审批类型(1-候选人 2-异常处理人)';
COMMENT ON COLUMN workflow_candidates.f_sort_code IS '排序';
COMMENT ON COLUMN workflow_candidates.f_creator_time IS '创建时间';
COMMENT ON COLUMN workflow_candidates.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN workflow_candidates.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN workflow_candidates.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN workflow_candidates.f_delete_time IS '删除时间';
COMMENT ON COLUMN workflow_candidates.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN workflow_candidates.f_delete_mark IS '删除标志';
COMMENT ON COLUMN workflow_candidates.f_tenant_id IS '租户id';

CREATE TABLE workflow_circulate (
  f_id VARCHAR(50) NOT NULL, 
  f_user_id VARCHAR(50), 
  f_task_id VARCHAR(50), 
  f_node_code VARCHAR(50), 
  f_node_name VARCHAR(50), 
  f_node_id VARCHAR(50), 
  f_operator_id VARCHAR(50), 
  f_read INTEGER, 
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
COMMENT ON TABLE workflow_circulate IS '流程抄送';
COMMENT ON COLUMN workflow_circulate.f_id IS '自然主键';
COMMENT ON COLUMN workflow_circulate.f_user_id IS '抄送人员';
COMMENT ON COLUMN workflow_circulate.f_task_id IS '任务主键';
COMMENT ON COLUMN workflow_circulate.f_node_code IS '节点编号';
COMMENT ON COLUMN workflow_circulate.f_node_name IS '节点名称';
COMMENT ON COLUMN workflow_circulate.f_node_id IS '节点主键';
COMMENT ON COLUMN workflow_circulate.f_operator_id IS '经办主键';
COMMENT ON COLUMN workflow_circulate.f_read IS '是否已读';
COMMENT ON COLUMN workflow_circulate.f_sort_code IS '排序';
COMMENT ON COLUMN workflow_circulate.f_creator_time IS '创建时间';
COMMENT ON COLUMN workflow_circulate.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN workflow_circulate.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN workflow_circulate.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN workflow_circulate.f_delete_time IS '删除时间';
COMMENT ON COLUMN workflow_circulate.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN workflow_circulate.f_delete_mark IS '删除标志';
COMMENT ON COLUMN workflow_circulate.f_tenant_id IS '租户id';

CREATE TABLE workflow_comment (
  f_id VARCHAR(50) NOT NULL, 
  f_task_id VARCHAR(50), 
  f_reply_id VARCHAR(50), 
  f_text TEXT, 
  f_image TEXT, 
  f_file TEXT, 
  f_delete_show INTEGER, 
  f_enabled_mark INTEGER, 
  f_sort_code BIGINT, 
  f_creator_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_creator_user_id VARCHAR(50), 
  f_last_modify_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_last_modify_user_id VARCHAR(50), 
  f_delete_mark INTEGER, 
  f_delete_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_delete_user_id VARCHAR(50), 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE workflow_comment IS '流程评论';
COMMENT ON COLUMN workflow_comment.f_id IS '自然主键';
COMMENT ON COLUMN workflow_comment.f_task_id IS '任务主键';
COMMENT ON COLUMN workflow_comment.f_reply_id IS '回复评论id';
COMMENT ON COLUMN workflow_comment.f_text IS '文本';
COMMENT ON COLUMN workflow_comment.f_image IS '图片';
COMMENT ON COLUMN workflow_comment.f_file IS '附件';
COMMENT ON COLUMN workflow_comment.f_delete_show IS '评论删除显示';
COMMENT ON COLUMN workflow_comment.f_enabled_mark IS '有效标志';
COMMENT ON COLUMN workflow_comment.f_sort_code IS '排序';
COMMENT ON COLUMN workflow_comment.f_creator_time IS '创建时间';
COMMENT ON COLUMN workflow_comment.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN workflow_comment.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN workflow_comment.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN workflow_comment.f_delete_mark IS '删除标志';
COMMENT ON COLUMN workflow_comment.f_delete_time IS '删除时间';
COMMENT ON COLUMN workflow_comment.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN workflow_comment.f_tenant_id IS '租户id';

CREATE TABLE workflow_common (
  f_id VARCHAR(50) NOT NULL, 
  f_type VARCHAR(50), 
  f_flow_id VARCHAR(50), 
  f_creator_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_creator_user_id VARCHAR(50), 
  f_last_modify_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_last_modify_user_id VARCHAR(50), 
  f_delete_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_delete_user_id VARCHAR(50), 
  f_delete_mark INTEGER, 
  f_sort_code BIGINT, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE workflow_common IS '常用流程';
COMMENT ON COLUMN workflow_common.f_id IS '自然主键';
COMMENT ON COLUMN workflow_common.f_type IS '类型 web、app';
COMMENT ON COLUMN workflow_common.f_flow_id IS '流程版本id';
COMMENT ON COLUMN workflow_common.f_creator_time IS '创建时间';
COMMENT ON COLUMN workflow_common.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN workflow_common.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN workflow_common.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN workflow_common.f_delete_time IS '删除时间';
COMMENT ON COLUMN workflow_common.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN workflow_common.f_delete_mark IS '删除标志';
COMMENT ON COLUMN workflow_common.f_sort_code IS '排序';
COMMENT ON COLUMN workflow_common.f_tenant_id IS '租户id';

CREATE TABLE workflow_delegate (
  f_id VARCHAR(50) NOT NULL, 
  f_flow_id VARCHAR(4000), 
  f_flow_name VARCHAR(4000), 
  f_start_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_end_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_user_id VARCHAR(50), 
  f_user_name VARCHAR(50), 
  f_type INTEGER, 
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
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE workflow_delegate IS '流程委托';
COMMENT ON COLUMN workflow_delegate.f_id IS '自然主键';
COMMENT ON COLUMN workflow_delegate.f_flow_id IS '委托流程（为空是全部流程）';
COMMENT ON COLUMN workflow_delegate.f_flow_name IS '委托流程名称';
COMMENT ON COLUMN workflow_delegate.f_start_time IS '开始时间';
COMMENT ON COLUMN workflow_delegate.f_end_time IS '结束时间';
COMMENT ON COLUMN workflow_delegate.f_user_id IS '委托人';
COMMENT ON COLUMN workflow_delegate.f_user_name IS '委托人名称';
COMMENT ON COLUMN workflow_delegate.f_type IS '委托类型（0-发起委托，1-审批委托）';
COMMENT ON COLUMN workflow_delegate.f_description IS '描述或说明';
COMMENT ON COLUMN workflow_delegate.f_enabled_mark IS '有效标志(0-禁用，1-启用)';
COMMENT ON COLUMN workflow_delegate.f_sort_code IS '排序';
COMMENT ON COLUMN workflow_delegate.f_creator_time IS '创建时间';
COMMENT ON COLUMN workflow_delegate.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN workflow_delegate.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN workflow_delegate.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN workflow_delegate.f_delete_time IS '删除时间';
COMMENT ON COLUMN workflow_delegate.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN workflow_delegate.f_delete_mark IS '删除标志';
COMMENT ON COLUMN workflow_delegate.f_tenant_id IS '租户id';

CREATE TABLE workflow_delegate_info (
  f_id VARCHAR(50) NOT NULL, 
  f_delegate_id VARCHAR(50) NOT NULL, 
  f_to_user_id VARCHAR(50), 
  f_to_user_name VARCHAR(50), 
  f_status INTEGER, 
  f_sort_code BIGINT, 
  f_creator_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_creator_user_id VARCHAR(50), 
  f_last_modify_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_last_modify_user_id VARCHAR(50), 
  f_delete_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_delete_user_id VARCHAR(50), 
  f_delete_mark INTEGER, 
  f_tenant_id VARCHAR(50) NOT NULL,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE workflow_delegate_info IS '委托信息';
COMMENT ON COLUMN workflow_delegate_info.f_id IS '主键';
COMMENT ON COLUMN workflow_delegate_info.f_delegate_id IS '委托主键';
COMMENT ON COLUMN workflow_delegate_info.f_to_user_id IS '被委托人id';
COMMENT ON COLUMN workflow_delegate_info.f_to_user_name IS '被委托人';
COMMENT ON COLUMN workflow_delegate_info.f_status IS '状态(0.待确认 1.已接受 2.已拒绝)';
COMMENT ON COLUMN workflow_delegate_info.f_sort_code IS '排序';
COMMENT ON COLUMN workflow_delegate_info.f_creator_time IS '创建时间';
COMMENT ON COLUMN workflow_delegate_info.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN workflow_delegate_info.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN workflow_delegate_info.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN workflow_delegate_info.f_delete_time IS '删除时间';
COMMENT ON COLUMN workflow_delegate_info.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN workflow_delegate_info.f_delete_mark IS '删除标志';
COMMENT ON COLUMN workflow_delegate_info.f_tenant_id IS '租户id';

CREATE TABLE workflow_event_log (
  f_id VARCHAR(50) NOT NULL, 
  f_task_id VARCHAR(50), 
  f_node_id VARCHAR(50), 
  f_node_name VARCHAR(50), 
  f_node_code VARCHAR(50), 
  f_type VARCHAR(50), 
  f_up_node VARCHAR(50), 
  f_interface_id VARCHAR(50), 
  f_data TEXT, 
  f_result TEXT, 
  f_status INTEGER, 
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
COMMENT ON TABLE workflow_event_log IS '流程事件日志';
COMMENT ON COLUMN workflow_event_log.f_id IS '自然主键';
COMMENT ON COLUMN workflow_event_log.f_task_id IS '任务主键';
COMMENT ON COLUMN workflow_event_log.f_node_id IS '节点主键';
COMMENT ON COLUMN workflow_event_log.f_node_name IS '节点名称';
COMMENT ON COLUMN workflow_event_log.f_node_code IS '节点编码';
COMMENT ON COLUMN workflow_event_log.f_type IS '事件类型';
COMMENT ON COLUMN workflow_event_log.f_up_node IS '上一节点';
COMMENT ON COLUMN workflow_event_log.f_interface_id IS '接口主键';
COMMENT ON COLUMN workflow_event_log.f_data IS '执行参数';
COMMENT ON COLUMN workflow_event_log.f_result IS '执行结果';
COMMENT ON COLUMN workflow_event_log.f_status IS '执行状态';
COMMENT ON COLUMN workflow_event_log.f_sort_code IS '排序';
COMMENT ON COLUMN workflow_event_log.f_creator_time IS '创建时间';
COMMENT ON COLUMN workflow_event_log.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN workflow_event_log.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN workflow_event_log.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN workflow_event_log.f_delete_time IS '删除时间';
COMMENT ON COLUMN workflow_event_log.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN workflow_event_log.f_delete_mark IS '删除标志';
COMMENT ON COLUMN workflow_event_log.f_tenant_id IS '租户id';

CREATE TABLE workflow_form_relation (
  f_id VARCHAR(50) NOT NULL, 
  f_flow_id VARCHAR(50), 
  f_form_id VARCHAR(50), 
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
COMMENT ON TABLE workflow_form_relation IS '流程表单关联表';
COMMENT ON COLUMN workflow_form_relation.f_id IS '主键';
COMMENT ON COLUMN workflow_form_relation.f_flow_id IS '流程id';
COMMENT ON COLUMN workflow_form_relation.f_form_id IS '表单id';
COMMENT ON COLUMN workflow_form_relation.f_sort_code IS '排序';
COMMENT ON COLUMN workflow_form_relation.f_creator_time IS '创建时间';
COMMENT ON COLUMN workflow_form_relation.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN workflow_form_relation.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN workflow_form_relation.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN workflow_form_relation.f_delete_time IS '删除时间';
COMMENT ON COLUMN workflow_form_relation.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN workflow_form_relation.f_delete_mark IS '删除标志';
COMMENT ON COLUMN workflow_form_relation.f_tenant_id IS '租户id';

CREATE TABLE workflow_launch_user (
  f_id VARCHAR(50) NOT NULL, 
  f_organize_id TEXT, 
  f_position_id TEXT, 
  f_manager_id TEXT, 
  f_superior VARCHAR(50), 
  f_subordinate TEXT, 
  f_task_id VARCHAR(50), 
  f_department TEXT, 
  f_sort_code BIGINT, 
  f_creator_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_creator_user_id VARCHAR(50), 
  f_last_modify_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_last_modify_user_id VARCHAR(50), 
  f_delete_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_delete_user_id VARCHAR(50), 
  f_delete_mark INTEGER, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_node_code VARCHAR(50), 
  f_type INTEGER,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE workflow_launch_user IS '流程发起用户信息';
COMMENT ON COLUMN workflow_launch_user.f_id IS '主键';
COMMENT ON COLUMN workflow_launch_user.f_organize_id IS '组织主键';
COMMENT ON COLUMN workflow_launch_user.f_position_id IS '岗位主键';
COMMENT ON COLUMN workflow_launch_user.f_manager_id IS '主管主键';
COMMENT ON COLUMN workflow_launch_user.f_superior IS '上级用户';
COMMENT ON COLUMN workflow_launch_user.f_subordinate IS '下属用户';
COMMENT ON COLUMN workflow_launch_user.f_task_id IS '任务主键';
COMMENT ON COLUMN workflow_launch_user.f_department IS '公司下所有部门';
COMMENT ON COLUMN workflow_launch_user.f_sort_code IS '排序';
COMMENT ON COLUMN workflow_launch_user.f_creator_time IS '创建时间';
COMMENT ON COLUMN workflow_launch_user.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN workflow_launch_user.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN workflow_launch_user.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN workflow_launch_user.f_delete_time IS '删除时间';
COMMENT ON COLUMN workflow_launch_user.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN workflow_launch_user.f_delete_mark IS '删除标志';
COMMENT ON COLUMN workflow_launch_user.f_tenant_id IS '租户id';
COMMENT ON COLUMN workflow_launch_user.f_node_code IS '节点编码';
COMMENT ON COLUMN workflow_launch_user.f_type IS '发起类型 1-任务发起 2-逐级发起';

CREATE TABLE workflow_node (
  f_id VARCHAR(50) NOT NULL, 
  f_flow_id VARCHAR(50), 
  f_form_id VARCHAR(50), 
  f_node_type VARCHAR(50), 
  f_node_code VARCHAR(50), 
  f_node_json TEXT, 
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
COMMENT ON TABLE workflow_node IS '流程节点';
COMMENT ON COLUMN workflow_node.f_id IS '主键';
COMMENT ON COLUMN workflow_node.f_flow_id IS '流程版本主键';
COMMENT ON COLUMN workflow_node.f_form_id IS '表单主键';
COMMENT ON COLUMN workflow_node.f_node_type IS '节点类型';
COMMENT ON COLUMN workflow_node.f_node_code IS '节点编码';
COMMENT ON COLUMN workflow_node.f_node_json IS '节点属性';
COMMENT ON COLUMN workflow_node.f_sort_code IS '排序';
COMMENT ON COLUMN workflow_node.f_creator_time IS '创建时间';
COMMENT ON COLUMN workflow_node.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN workflow_node.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN workflow_node.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN workflow_node.f_delete_time IS '删除时间';
COMMENT ON COLUMN workflow_node.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN workflow_node.f_delete_mark IS '删除标志';
COMMENT ON COLUMN workflow_node.f_tenant_id IS '租户id';

CREATE TABLE workflow_node_record (
  f_id VARCHAR(50) NOT NULL, 
  f_task_id VARCHAR(50), 
  f_node_id VARCHAR(50), 
  f_node_code VARCHAR(50), 
  f_node_name VARCHAR(50), 
  f_node_status INTEGER, 
  f_creator_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_creator_user_id VARCHAR(50), 
  f_last_modify_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_last_modify_user_id VARCHAR(50), 
  f_delete_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_delete_user_id VARCHAR(50), 
  f_delete_mark INTEGER, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_sort_code BIGINT,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE workflow_node_record IS '节点流转';
COMMENT ON COLUMN workflow_node_record.f_id IS '主键';
COMMENT ON COLUMN workflow_node_record.f_task_id IS '任务id';
COMMENT ON COLUMN workflow_node_record.f_node_id IS '节点id';
COMMENT ON COLUMN workflow_node_record.f_node_code IS '节点编码';
COMMENT ON COLUMN workflow_node_record.f_node_name IS '节点名称';
COMMENT ON COLUMN workflow_node_record.f_node_status IS '节点状态';
COMMENT ON COLUMN workflow_node_record.f_creator_time IS '创建时间';
COMMENT ON COLUMN workflow_node_record.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN workflow_node_record.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN workflow_node_record.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN workflow_node_record.f_delete_time IS '删除时间';
COMMENT ON COLUMN workflow_node_record.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN workflow_node_record.f_delete_mark IS '删除标志';
COMMENT ON COLUMN workflow_node_record.f_tenant_id IS '租户id';
COMMENT ON COLUMN workflow_node_record.f_sort_code IS '排序';

CREATE TABLE workflow_operator (
  f_id VARCHAR(50) NOT NULL, 
  f_node_name VARCHAR(50), 
  f_node_code VARCHAR(50), 
  f_task_id VARCHAR(50), 
  f_node_id VARCHAR(50), 
  f_parent_id VARCHAR(50), 
  f_handle_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_handle_id VARCHAR(50), 
  f_handle_all TEXT, 
  f_handle_status INTEGER, 
  f_handle_parameter TEXT, 
  f_start_handle_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_duedate TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_sign_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_status INTEGER, 
  f_instance_id VARCHAR(50), 
  f_engine_type INTEGER, 
  f_sort_code BIGINT, 
  f_creator_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_creator_user_id VARCHAR(50), 
  f_last_modify_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_last_modify_user_id VARCHAR(50), 
  f_delete_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_delete_user_id VARCHAR(50), 
  f_delete_mark INTEGER, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_draft_data TEXT, 
  f_completion INTEGER, 
  f_is_processing INTEGER,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE workflow_operator IS '流程经办';
COMMENT ON COLUMN workflow_operator.f_id IS '自然主键';
COMMENT ON COLUMN workflow_operator.f_node_name IS '节点名称';
COMMENT ON COLUMN workflow_operator.f_node_code IS '节点编码';
COMMENT ON COLUMN workflow_operator.f_task_id IS '任务id';
COMMENT ON COLUMN workflow_operator.f_node_id IS '节点id（对应引擎的任务id）';
COMMENT ON COLUMN workflow_operator.f_parent_id IS '加签经办父级id';
COMMENT ON COLUMN workflow_operator.f_handle_time IS '处理时间';
COMMENT ON COLUMN workflow_operator.f_handle_id IS '处理人id';
COMMENT ON COLUMN workflow_operator.f_handle_all IS '全部处理人';
COMMENT ON COLUMN workflow_operator.f_handle_status IS '处理状态';
COMMENT ON COLUMN workflow_operator.f_handle_parameter IS '处理参数';
COMMENT ON COLUMN workflow_operator.f_start_handle_time IS '开始处理时间';
COMMENT ON COLUMN workflow_operator.f_duedate IS '截止时间';
COMMENT ON COLUMN workflow_operator.f_sign_time IS '签收时间';
COMMENT ON COLUMN workflow_operator.f_status IS '状态';
COMMENT ON COLUMN workflow_operator.f_instance_id IS '流程引擎任务id';
COMMENT ON COLUMN workflow_operator.f_engine_type IS '流程引擎类型;1.flowable,2,activity,3.canmda';
COMMENT ON COLUMN workflow_operator.f_sort_code IS '排序';
COMMENT ON COLUMN workflow_operator.f_creator_time IS '创建时间';
COMMENT ON COLUMN workflow_operator.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN workflow_operator.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN workflow_operator.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN workflow_operator.f_delete_time IS '删除时间';
COMMENT ON COLUMN workflow_operator.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN workflow_operator.f_delete_mark IS '删除标志';
COMMENT ON COLUMN workflow_operator.f_tenant_id IS '租户id';
COMMENT ON COLUMN workflow_operator.f_draft_data IS '草稿数据';
COMMENT ON COLUMN workflow_operator.f_completion IS '是否完成';
COMMENT ON COLUMN workflow_operator.f_is_processing IS '是否办理节点(0否 1是)';

CREATE TABLE workflow_record (
  f_id VARCHAR(50) NOT NULL, 
  f_task_id VARCHAR(50), 
  f_operator_id VARCHAR(50), 
  f_node_id VARCHAR(2000), 
  f_node_code VARCHAR(2000), 
  f_node_name VARCHAR(2000), 
  f_handle_type INTEGER, 
  f_handle_id VARCHAR(50), 
  f_handle_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_handle_opinion VARCHAR(500), 
  f_handle_user_id VARCHAR(4000), 
  f_sign_img TEXT, 
  f_file_list TEXT, 
  f_status INTEGER, 
  f_expand_field TEXT, 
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
COMMENT ON TABLE workflow_record IS '流程记录';
COMMENT ON COLUMN workflow_record.f_id IS '自然主键';
COMMENT ON COLUMN workflow_record.f_task_id IS '任务主键';
COMMENT ON COLUMN workflow_record.f_operator_id IS '经办主键';
COMMENT ON COLUMN workflow_record.f_node_id IS '节点id';
COMMENT ON COLUMN workflow_record.f_node_code IS '节点编号';
COMMENT ON COLUMN workflow_record.f_node_name IS '节点名称';
COMMENT ON COLUMN workflow_record.f_handle_type IS '经办类型';
COMMENT ON COLUMN workflow_record.f_handle_id IS '经办人员';
COMMENT ON COLUMN workflow_record.f_handle_time IS '经办时间';
COMMENT ON COLUMN workflow_record.f_handle_opinion IS '经办理由';
COMMENT ON COLUMN workflow_record.f_handle_user_id IS '流转操作人';
COMMENT ON COLUMN workflow_record.f_sign_img IS '签名图片';
COMMENT ON COLUMN workflow_record.f_file_list IS '经办文件';
COMMENT ON COLUMN workflow_record.f_status IS '状态';
COMMENT ON COLUMN workflow_record.f_expand_field IS '拓展字段';
COMMENT ON COLUMN workflow_record.f_sort_code IS '排序';
COMMENT ON COLUMN workflow_record.f_creator_time IS '创建时间';
COMMENT ON COLUMN workflow_record.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN workflow_record.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN workflow_record.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN workflow_record.f_delete_time IS '删除时间';
COMMENT ON COLUMN workflow_record.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN workflow_record.f_delete_mark IS '删除标志';
COMMENT ON COLUMN workflow_record.f_tenant_id IS '租户id';

CREATE TABLE workflow_reject_data (
  f_id VARCHAR(50) NOT NULL, 
  f_task_json TEXT, 
  f_operator_json TEXT, 
  f_node_code VARCHAR(50), 
  f_sort_code BIGINT, 
  f_creator_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_creator_user_id VARCHAR(50), 
  f_last_modify_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_last_modify_user_id VARCHAR(50), 
  f_delete_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_delete_user_id VARCHAR(50), 
  f_delete_mark INTEGER, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_event_log_json TEXT,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE workflow_reject_data IS '冻结审批';
COMMENT ON COLUMN workflow_reject_data.f_id IS '主键';
COMMENT ON COLUMN workflow_reject_data.f_task_json IS '任务json';
COMMENT ON COLUMN workflow_reject_data.f_operator_json IS '经办json';
COMMENT ON COLUMN workflow_reject_data.f_node_code IS '节点编码';
COMMENT ON COLUMN workflow_reject_data.f_sort_code IS '排序';
COMMENT ON COLUMN workflow_reject_data.f_creator_time IS '创建时间';
COMMENT ON COLUMN workflow_reject_data.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN workflow_reject_data.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN workflow_reject_data.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN workflow_reject_data.f_delete_time IS '删除时间';
COMMENT ON COLUMN workflow_reject_data.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN workflow_reject_data.f_delete_mark IS '删除标志';
COMMENT ON COLUMN workflow_reject_data.f_tenant_id IS '租户id';
COMMENT ON COLUMN workflow_reject_data.f_event_log_json IS '外部json';

CREATE TABLE workflow_revoke (
  f_id VARCHAR(50) NOT NULL, 
  f_task_id VARCHAR(50), 
  f_revoke_task_id VARCHAR(50), 
  f_form_data TEXT, 
  f_sort_code BIGINT, 
  f_creator_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_creator_user_id VARCHAR(50), 
  f_last_modify_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_last_modify_user_id VARCHAR(50), 
  f_delete_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_delete_user_id VARCHAR(50), 
  f_delete_mark INTEGER, 
  f_tenant_id VARCHAR(50) NOT NULL,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE workflow_revoke IS '流程撤销';
COMMENT ON COLUMN workflow_revoke.f_id IS '主键';
COMMENT ON COLUMN workflow_revoke.f_task_id IS '任务主键';
COMMENT ON COLUMN workflow_revoke.f_revoke_task_id IS '撤销任务主键';
COMMENT ON COLUMN workflow_revoke.f_form_data IS '表单数据';
COMMENT ON COLUMN workflow_revoke.f_sort_code IS '排序';
COMMENT ON COLUMN workflow_revoke.f_creator_time IS '创建时间';
COMMENT ON COLUMN workflow_revoke.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN workflow_revoke.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN workflow_revoke.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN workflow_revoke.f_delete_time IS '删除时间';
COMMENT ON COLUMN workflow_revoke.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN workflow_revoke.f_delete_mark IS '删除标志';
COMMENT ON COLUMN workflow_revoke.f_tenant_id IS '租户id';

CREATE TABLE workflow_subtask_data (
  f_id VARCHAR(50) NOT NULL, 
  f_subtask_json TEXT, 
  f_parent_id VARCHAR(50), 
  f_node_code VARCHAR(50), 
  f_sort_code BIGINT, 
  f_creator_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_creator_user_id VARCHAR(50), 
  f_last_modify_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_last_modify_user_id VARCHAR(50), 
  f_delete_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_delete_user_id VARCHAR(50), 
  f_delete_mark INTEGER, 
  f_tenant_id VARCHAR(50) NOT NULL,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE workflow_subtask_data IS '子流程发起参数(依次发起)';
COMMENT ON COLUMN workflow_subtask_data.f_id IS '主键';
COMMENT ON COLUMN workflow_subtask_data.f_subtask_json IS '子流程发起参数';
COMMENT ON COLUMN workflow_subtask_data.f_parent_id IS '父流程id';
COMMENT ON COLUMN workflow_subtask_data.f_node_code IS '节点编码';
COMMENT ON COLUMN workflow_subtask_data.f_sort_code IS '排序';
COMMENT ON COLUMN workflow_subtask_data.f_creator_time IS '创建时间';
COMMENT ON COLUMN workflow_subtask_data.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN workflow_subtask_data.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN workflow_subtask_data.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN workflow_subtask_data.f_delete_time IS '删除时间';
COMMENT ON COLUMN workflow_subtask_data.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN workflow_subtask_data.f_delete_mark IS '删除标志';
COMMENT ON COLUMN workflow_subtask_data.f_tenant_id IS '租户id';

CREATE TABLE workflow_task (
  f_id VARCHAR(50) NOT NULL, 
  f_en_code VARCHAR(200), 
  f_full_name VARCHAR(200), 
  f_flow_name VARCHAR(200), 
  f_flow_code VARCHAR(200), 
  f_flow_category VARCHAR(50), 
  f_status INTEGER, 
  f_flow_type INTEGER, 
  f_flow_version VARCHAR(50), 
  f_is_async INTEGER, 
  f_sub_parameter VARCHAR(2000), 
  f_parent_id VARCHAR(50), 
  f_urgent INTEGER, 
  f_template_id VARCHAR(50), 
  f_flow_id VARCHAR(50), 
  f_instance_id VARCHAR(255), 
  f_engine_type INTEGER, 
  f_delegate_user_id VARCHAR(50), 
  f_start_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_end_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_current_node_name VARCHAR(2000), 
  f_sort_code BIGINT, 
  f_creator_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_creator_user_id VARCHAR(50), 
  f_last_modify_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_last_modify_user_id VARCHAR(50), 
  f_delete_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_delete_user_id VARCHAR(50), 
  f_delete_mark INTEGER, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_engine_id VARCHAR(50), 
  f_current_node_code VARCHAR(2000), 
  f_reject_data_id VARCHAR(50), 
  f_sub_code VARCHAR(50), 
  f_global_parameter TEXT, 
  f_his_status INTEGER, 
  f_restore INTEGER, 
  f_is_file INTEGER, 
  f_type INTEGER, 
  f_free_code VARCHAR(255),
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE workflow_task IS '流程任务';
COMMENT ON COLUMN workflow_task.f_id IS '主键';
COMMENT ON COLUMN workflow_task.f_en_code IS '编号';
COMMENT ON COLUMN workflow_task.f_full_name IS '标题';
COMMENT ON COLUMN workflow_task.f_flow_name IS '流程名称';
COMMENT ON COLUMN workflow_task.f_flow_code IS '流程编号';
COMMENT ON COLUMN workflow_task.f_flow_category IS '流程分类';
COMMENT ON COLUMN workflow_task.f_status IS '状态';
COMMENT ON COLUMN workflow_task.f_flow_type IS '流程类型';
COMMENT ON COLUMN workflow_task.f_flow_version IS '流程版本';
COMMENT ON COLUMN workflow_task.f_is_async IS '同步异步（0：同步，1：异步）';
COMMENT ON COLUMN workflow_task.f_sub_parameter IS '子流程参数';
COMMENT ON COLUMN workflow_task.f_parent_id IS '父级实例id';
COMMENT ON COLUMN workflow_task.f_urgent IS '紧急程度';
COMMENT ON COLUMN workflow_task.f_template_id IS '流程主键';
COMMENT ON COLUMN workflow_task.f_flow_id IS '流程版本主键';
COMMENT ON COLUMN workflow_task.f_instance_id IS '流程引擎实例id';
COMMENT ON COLUMN workflow_task.f_engine_type IS '流程引擎类型;1.flowable,2,activity,3.canmda';
COMMENT ON COLUMN workflow_task.f_delegate_user_id IS '委托用户';
COMMENT ON COLUMN workflow_task.f_start_time IS '开始时间';
COMMENT ON COLUMN workflow_task.f_end_time IS '结束时间';
COMMENT ON COLUMN workflow_task.f_current_node_name IS '当前节点名称';
COMMENT ON COLUMN workflow_task.f_sort_code IS '排序';
COMMENT ON COLUMN workflow_task.f_creator_time IS '创建时间';
COMMENT ON COLUMN workflow_task.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN workflow_task.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN workflow_task.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN workflow_task.f_delete_time IS '删除时间';
COMMENT ON COLUMN workflow_task.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN workflow_task.f_delete_mark IS '删除标志';
COMMENT ON COLUMN workflow_task.f_tenant_id IS '租户id';
COMMENT ON COLUMN workflow_task.f_engine_id IS '流程引擎id';
COMMENT ON COLUMN workflow_task.f_current_node_code IS '当前节点编码';
COMMENT ON COLUMN workflow_task.f_reject_data_id IS '冻结审批';
COMMENT ON COLUMN workflow_task.f_sub_code IS '子流程节点编码';
COMMENT ON COLUMN workflow_task.f_global_parameter IS '全局参数';
COMMENT ON COLUMN workflow_task.f_his_status IS '历史状态';
COMMENT ON COLUMN workflow_task.f_restore IS '是否能恢复（0：能，1：不能）';
COMMENT ON COLUMN workflow_task.f_is_file IS '是否归档（null：未配置，0：未归档，1：已归档）';
COMMENT ON COLUMN workflow_task.f_type IS '类型(0-功能 1-发起)';
COMMENT ON COLUMN workflow_task.f_free_code IS '自由流程初始节点编码;';

CREATE TABLE workflow_task_line (
  f_id VARCHAR(50) NOT NULL, 
  f_task_id VARCHAR(50), 
  f_line_key VARCHAR(50), 
  f_line_value VARCHAR(50), 
  f_sort_code BIGINT, 
  f_creator_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_creator_user_id VARCHAR(50), 
  f_last_modify_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_last_modify_user_id VARCHAR(50), 
  f_delete_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_delete_user_id VARCHAR(50), 
  f_delete_mark INTEGER, 
  f_tenant_id VARCHAR(50) NOT NULL,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE workflow_task_line IS '任务条件';
COMMENT ON COLUMN workflow_task_line.f_id IS '主键';
COMMENT ON COLUMN workflow_task_line.f_task_id IS '任务主键';
COMMENT ON COLUMN workflow_task_line.f_line_key IS '线的键';
COMMENT ON COLUMN workflow_task_line.f_line_value IS '线的值';
COMMENT ON COLUMN workflow_task_line.f_sort_code IS '排序';
COMMENT ON COLUMN workflow_task_line.f_creator_time IS '创建时间';
COMMENT ON COLUMN workflow_task_line.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN workflow_task_line.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN workflow_task_line.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN workflow_task_line.f_delete_time IS '删除时间';
COMMENT ON COLUMN workflow_task_line.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN workflow_task_line.f_delete_mark IS '删除标志';
COMMENT ON COLUMN workflow_task_line.f_tenant_id IS '租户id';

CREATE TABLE workflow_template (
  f_id VARCHAR(50) NOT NULL, 
  f_flow_id VARCHAR(50), 
  f_version VARCHAR(50), 
  f_en_code VARCHAR(200), 
  f_full_name VARCHAR(200), 
  f_type INTEGER, 
  f_category VARCHAR(50), 
  f_icon VARCHAR(250), 
  f_icon_background VARCHAR(50), 
  f_configuration TEXT, 
  f_activiti_id VARCHAR(50), 
  f_flowable_id VARCHAR(50), 
  f_camunda_id VARCHAR(50), 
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
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_visible_type INTEGER, 
  f_flow_config TEXT, 
  f_show_type INTEGER, 
  f_status INTEGER, 
  f_system_id VARCHAR(50), 
  f_decision_type INTEGER,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE workflow_template IS '流程定义';
COMMENT ON COLUMN workflow_template.f_id IS '自然主键';
COMMENT ON COLUMN workflow_template.f_flow_id IS '流程主版本id';
COMMENT ON COLUMN workflow_template.f_version IS '流程主版本';
COMMENT ON COLUMN workflow_template.f_en_code IS '流程编码';
COMMENT ON COLUMN workflow_template.f_full_name IS '流程名称';
COMMENT ON COLUMN workflow_template.f_type IS '流程类型';
COMMENT ON COLUMN workflow_template.f_category IS '流程分类';
COMMENT ON COLUMN workflow_template.f_icon IS '图标';
COMMENT ON COLUMN workflow_template.f_icon_background IS '图标背景色';
COMMENT ON COLUMN workflow_template.f_configuration IS '流程参数设置';
COMMENT ON COLUMN workflow_template.f_activiti_id IS 'activiti部署id';
COMMENT ON COLUMN workflow_template.f_flowable_id IS 'flowable部署id';
COMMENT ON COLUMN workflow_template.f_camunda_id IS 'camunda部署id';
COMMENT ON COLUMN workflow_template.f_description IS '描述或说明';
COMMENT ON COLUMN workflow_template.f_enabled_mark IS '有效标志(0-禁用，1-启用)';
COMMENT ON COLUMN workflow_template.f_sort_code IS '排序';
COMMENT ON COLUMN workflow_template.f_creator_time IS '创建时间';
COMMENT ON COLUMN workflow_template.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN workflow_template.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN workflow_template.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN workflow_template.f_delete_time IS '删除时间';
COMMENT ON COLUMN workflow_template.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN workflow_template.f_delete_mark IS '删除标志';
COMMENT ON COLUMN workflow_template.f_tenant_id IS '租户id';
COMMENT ON COLUMN workflow_template.f_visible_type IS '流程权限（1全局  2权限）';
COMMENT ON COLUMN workflow_template.f_flow_config IS '流程设置';
COMMENT ON COLUMN workflow_template.f_show_type IS '流程显示类型（0-全局 1-流程 2-菜单）';
COMMENT ON COLUMN workflow_template.f_status IS '状态(0.未上架,1.上架,2.下架-继续审批，3.下架-隐藏审批)';
COMMENT ON COLUMN workflow_template.f_system_id IS '应用主建';
COMMENT ON COLUMN workflow_template.f_decision_type IS '决策类型';

CREATE TABLE workflow_template_use_num (
  f_id VARCHAR(50) NOT NULL, 
  f_template_id VARCHAR(50) NOT NULL, 
  f_user_id VARCHAR(50) NOT NULL, 
  f_use_num INTEGER, 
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
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE workflow_template_use_num IS '流程使用次数';
COMMENT ON COLUMN workflow_template_use_num.f_description IS '描述或说明';
COMMENT ON COLUMN workflow_template_use_num.f_enabled_mark IS '有效标志(0-禁用，1-启用)';
COMMENT ON COLUMN workflow_template_use_num.f_sort_code IS '排序';
COMMENT ON COLUMN workflow_template_use_num.f_creator_time IS '创建时间';
COMMENT ON COLUMN workflow_template_use_num.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN workflow_template_use_num.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN workflow_template_use_num.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN workflow_template_use_num.f_delete_time IS '删除时间';
COMMENT ON COLUMN workflow_template_use_num.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN workflow_template_use_num.f_delete_mark IS '删除标志';
COMMENT ON COLUMN workflow_template_use_num.f_tenant_id IS '租户id';

CREATE TABLE workflow_trigger_launchflow (
  f_id VARCHAR(50) NOT NULL, 
  f_trigger_id VARCHAR(50), 
  f_task_id VARCHAR(50), 
  f_node_id VARCHAR(50), 
  f_record_id VARCHAR(50), 
  f_node_code VARCHAR(50), 
  f_node_name VARCHAR(50), 
  f_event_model TEXT, 
  f_extra_data TEXT, 
  f_task_ids TEXT, 
  f_group_id VARCHAR(500), 
  f_ratio INTEGER, 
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
COMMENT ON TABLE workflow_trigger_launchflow IS '触发流程同步';
COMMENT ON COLUMN workflow_trigger_launchflow.f_id IS '自然主键';
COMMENT ON COLUMN workflow_trigger_launchflow.f_trigger_id IS '触发主键';
COMMENT ON COLUMN workflow_trigger_launchflow.f_task_id IS '标准任务主键';
COMMENT ON COLUMN workflow_trigger_launchflow.f_node_id IS '节点id';
COMMENT ON COLUMN workflow_trigger_launchflow.f_record_id IS '记录id';
COMMENT ON COLUMN workflow_trigger_launchflow.f_node_code IS '节点编号';
COMMENT ON COLUMN workflow_trigger_launchflow.f_node_name IS '节点名称';
COMMENT ON COLUMN workflow_trigger_launchflow.f_event_model IS '任务流程事件模型';
COMMENT ON COLUMN workflow_trigger_launchflow.f_extra_data IS '扩展参数';
COMMENT ON COLUMN workflow_trigger_launchflow.f_task_ids IS '发起审批的任务id';
COMMENT ON COLUMN workflow_trigger_launchflow.f_group_id IS '分组id(标准流程使用)';
COMMENT ON COLUMN workflow_trigger_launchflow.f_ratio IS '比例值';
COMMENT ON COLUMN workflow_trigger_launchflow.f_sort_code IS '排序';
COMMENT ON COLUMN workflow_trigger_launchflow.f_creator_time IS '创建时间';
COMMENT ON COLUMN workflow_trigger_launchflow.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN workflow_trigger_launchflow.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN workflow_trigger_launchflow.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN workflow_trigger_launchflow.f_delete_time IS '删除时间';
COMMENT ON COLUMN workflow_trigger_launchflow.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN workflow_trigger_launchflow.f_delete_mark IS '删除标志';
COMMENT ON COLUMN workflow_trigger_launchflow.f_tenant_id IS '租户id';

CREATE TABLE workflow_trigger_record (
  f_id VARCHAR(50) NOT NULL, 
  f_trigger_id VARCHAR(50), 
  f_task_id VARCHAR(50), 
  f_node_id VARCHAR(50), 
  f_node_code VARCHAR(50), 
  f_node_name VARCHAR(50), 
  f_start_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_end_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_status INTEGER, 
  f_error_tip VARCHAR(500), 
  f_error_data TEXT, 
  f_sort_code BIGINT, 
  f_creator_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_creator_user_id VARCHAR(50), 
  f_last_modify_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_last_modify_user_id VARCHAR(50), 
  f_delete_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_delete_user_id VARCHAR(50), 
  f_delete_mark INTEGER, 
  f_tenant_id VARCHAR(50) DEFAULT '0' NOT NULL, 
  f_result_data TEXT,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE workflow_trigger_record IS '触发记录';
COMMENT ON COLUMN workflow_trigger_record.f_id IS '自然主键';
COMMENT ON COLUMN workflow_trigger_record.f_trigger_id IS '触发主键';
COMMENT ON COLUMN workflow_trigger_record.f_task_id IS '标准任务主键';
COMMENT ON COLUMN workflow_trigger_record.f_node_id IS '节点id';
COMMENT ON COLUMN workflow_trigger_record.f_node_code IS '节点编号';
COMMENT ON COLUMN workflow_trigger_record.f_node_name IS '节点名称';
COMMENT ON COLUMN workflow_trigger_record.f_start_time IS '开始时间';
COMMENT ON COLUMN workflow_trigger_record.f_end_time IS '结束时间';
COMMENT ON COLUMN workflow_trigger_record.f_status IS '状态（0-通过 1-异常）';
COMMENT ON COLUMN workflow_trigger_record.f_error_tip IS '错误提示';
COMMENT ON COLUMN workflow_trigger_record.f_error_data IS '错误数据';
COMMENT ON COLUMN workflow_trigger_record.f_sort_code IS '排序';
COMMENT ON COLUMN workflow_trigger_record.f_creator_time IS '创建时间';
COMMENT ON COLUMN workflow_trigger_record.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN workflow_trigger_record.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN workflow_trigger_record.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN workflow_trigger_record.f_delete_time IS '删除时间';
COMMENT ON COLUMN workflow_trigger_record.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN workflow_trigger_record.f_delete_mark IS '删除标志';
COMMENT ON COLUMN workflow_trigger_record.f_tenant_id IS '租户id';
COMMENT ON COLUMN workflow_trigger_record.f_result_data IS '决策结果';

CREATE TABLE workflow_trigger_task (
  f_id VARCHAR(50) NOT NULL, 
  f_full_name VARCHAR(50), 
  f_parent_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_parent_id VARCHAR(50), 
  f_task_id VARCHAR(50), 
  f_node_code VARCHAR(50), 
  f_node_id VARCHAR(50), 
  f_is_async INTEGER, 
  f_start_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_flow_id VARCHAR(50), 
  f_data TEXT, 
  f_data_id VARCHAR(50), 
  f_instance_id VARCHAR(50), 
  f_engine_type INTEGER, 
  f_status INTEGER, 
  f_sort_code BIGINT, 
  f_creator_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_creator_user_id VARCHAR(50), 
  f_last_modify_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_last_modify_user_id VARCHAR(50), 
  f_delete_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_delete_user_id VARCHAR(50), 
  f_delete_mark INTEGER, 
  f_tenant_id VARCHAR(50) NOT NULL,
   PRIMARY KEY (f_id, f_tenant_id)
);
COMMENT ON TABLE workflow_trigger_task IS '触发任务';
COMMENT ON COLUMN workflow_trigger_task.f_id IS '自然主键';
COMMENT ON COLUMN workflow_trigger_task.f_full_name IS '任务名称';
COMMENT ON COLUMN workflow_trigger_task.f_parent_time IS '重试任务开始时间';
COMMENT ON COLUMN workflow_trigger_task.f_parent_id IS '重试任务主键id';
COMMENT ON COLUMN workflow_trigger_task.f_task_id IS '标准任务主键';
COMMENT ON COLUMN workflow_trigger_task.f_node_code IS '节点编码';
COMMENT ON COLUMN workflow_trigger_task.f_node_id IS '节点id';
COMMENT ON COLUMN workflow_trigger_task.f_is_async IS '0-同步 1-异步';
COMMENT ON COLUMN workflow_trigger_task.f_start_time IS '开始时间';
COMMENT ON COLUMN workflow_trigger_task.f_flow_id IS '模板id';
COMMENT ON COLUMN workflow_trigger_task.f_data IS '数据';
COMMENT ON COLUMN workflow_trigger_task.f_data_id IS '数据主键';
COMMENT ON COLUMN workflow_trigger_task.f_instance_id IS '引擎主键';
COMMENT ON COLUMN workflow_trigger_task.f_engine_type IS '流程引擎类型;1.flowable,2,activity,3.canmda';
COMMENT ON COLUMN workflow_trigger_task.f_status IS '状态(0-进行中 1-通过 2-异常 3-终止)';
COMMENT ON COLUMN workflow_trigger_task.f_sort_code IS '排序';
COMMENT ON COLUMN workflow_trigger_task.f_creator_time IS '创建时间';
COMMENT ON COLUMN workflow_trigger_task.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN workflow_trigger_task.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN workflow_trigger_task.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN workflow_trigger_task.f_delete_time IS '删除时间';
COMMENT ON COLUMN workflow_trigger_task.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN workflow_trigger_task.f_delete_mark IS '删除标志';
COMMENT ON COLUMN workflow_trigger_task.f_tenant_id IS '租户id';

CREATE TABLE workflow_version (
  f_id VARCHAR(50) NOT NULL, 
  f_template_id VARCHAR(50), 
  f_flowable_id VARCHAR(50), 
  f_activiti_id VARCHAR(50), 
  f_camunda_id VARCHAR(50), 
  f_version VARCHAR(50), 
  f_xml TEXT, 
  f_status INTEGER, 
  f_sort_code BIGINT, 
  f_send_config_ids TEXT, 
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
COMMENT ON TABLE workflow_version IS '流程定义版本';
COMMENT ON COLUMN workflow_version.f_id IS '自然主键';
COMMENT ON COLUMN workflow_version.f_template_id IS '流程定义主键';
COMMENT ON COLUMN workflow_version.f_flowable_id IS 'flowable部署id';
COMMENT ON COLUMN workflow_version.f_activiti_id IS 'activiti部署id';
COMMENT ON COLUMN workflow_version.f_camunda_id IS 'camunda部署id';
COMMENT ON COLUMN workflow_version.f_version IS '流程版本';
COMMENT ON COLUMN workflow_version.f_xml IS '流程xml';
COMMENT ON COLUMN workflow_version.f_status IS '状态(0.设计,1.启用,2.历史)';
COMMENT ON COLUMN workflow_version.f_sort_code IS '排序';
COMMENT ON COLUMN workflow_version.f_send_config_ids IS '消息配置id';
COMMENT ON COLUMN workflow_version.f_creator_time IS '创建时间';
COMMENT ON COLUMN workflow_version.f_creator_user_id IS '创建用户';
COMMENT ON COLUMN workflow_version.f_last_modify_time IS '修改时间';
COMMENT ON COLUMN workflow_version.f_last_modify_user_id IS '修改用户';
COMMENT ON COLUMN workflow_version.f_delete_time IS '删除时间';
COMMENT ON COLUMN workflow_version.f_delete_user_id IS '删除用户';
COMMENT ON COLUMN workflow_version.f_delete_mark IS '删除标志';
COMMENT ON COLUMN workflow_version.f_tenant_id IS '租户id';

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

INSERT INTO blade_visual_assets (id, assetsname, assetssize, assetstime, assetstype, assetsurl, f_tenant_id, system_id) select id, assetsname, assetssize, assetstime, assetstype, assetsurl, f_tenant_id, system_id from ${dbName}.blade_visual_assets where f_tenant_id = '0';

INSERT INTO blade_visual_category (id, category_key, category_value, is_deleted, f_tenant_id, system_id) select id, category_key, category_value, is_deleted, f_tenant_id, system_id from ${dbName}.blade_visual_category where f_tenant_id = '0';

INSERT INTO blade_visual_component (id, name, content, type, img, f_tenant_id, system_id) select id, name, content, type, img, f_tenant_id, system_id from ${dbName}.blade_visual_component where f_tenant_id = '0';

INSERT INTO blade_visual_config (id, visual_id, detail, component, f_tenant_id) select id, visual_id, detail, component, f_tenant_id from ${dbName}.blade_visual_config where f_tenant_id = '0';

INSERT INTO blade_visual_db (id, name, driver_class, url, username, password, remark, create_user, create_dept, create_time, update_user, update_time, status, is_deleted, f_tenant_id, system_id) select id, name, driver_class, url, username, password, remark, create_user, create_dept, create_time, update_user, update_time, status, is_deleted, f_tenant_id, system_id from ${dbName}.blade_visual_db where f_tenant_id = '0';

INSERT INTO blade_visual_glob (id, globalname, globalkey, globalvalue, f_tenant_id, system_id) select id, globalname, globalkey, globalvalue, f_tenant_id, system_id from ${dbName}.blade_visual_glob where f_tenant_id = '0';

INSERT INTO blade_visual_map (id, name, data, code, map_level, parent_id, parent_code, ancestors, f_tenant_id) select id, name, data, code, map_level, parent_id, parent_code, ancestors, f_tenant_id from ${dbName}.blade_visual_map where f_tenant_id = '0';

INSERT INTO blade_visual_record (id, name, url, datatype, datamethod, dataheader, data, dataquery, dataquerytype, dataformatter, proxy, wsurl, dbsql, fsql, result, mqtturl, mqttconfig, f_tenant_id, system_id) select id, name, url, datatype, datamethod, dataheader, data, dataquery, dataquerytype, dataformatter, proxy, wsurl, dbsql, fsql, result, mqtturl, mqttconfig, f_tenant_id, system_id from ${dbName}.blade_visual_record where f_tenant_id = '0';

INSERT INTO ct293714178055641925 (selectfield107, f_id, f_foreignid, f_tenant_id) select selectfield107, f_id, f_foreignid, f_tenant_id from ${dbName}.ct293714178055641925 where f_tenant_id = '0';

INSERT INTO ct294012196562705414 (datefield117, datefield118, cominputfield119, cominputfield120, textareafield121, f_id, f_foreignid, f_tenant_id) select datefield117, datefield118, cominputfield119, cominputfield120, textareafield121, f_id, f_foreignid, f_tenant_id from ${dbName}.ct294012196562705414 where f_tenant_id = '0';

INSERT INTO ct294022926200511493 (cominputfield145, cominputfield146, cominputfield147, cominputfield148, cominputfield149, cominputfield150, cominputfield151, cominputfield152, f_id, f_foreignid, f_tenant_id) select cominputfield145, cominputfield146, cominputfield147, cominputfield148, cominputfield149, cominputfield150, cominputfield151, cominputfield152, f_id, f_foreignid, f_tenant_id from ${dbName}.ct294022926200511493 where f_tenant_id = '0';

INSERT INTO ct294031961024928774 (selectfield108, selectfield109, numinputfield112, cominputfield111, f_id, f_foreignid, f_tenant_id) select selectfield108, selectfield109, numinputfield112, cominputfield111, f_id, f_foreignid, f_tenant_id from ${dbName}.ct294031961024928774 where f_tenant_id = '0';

INSERT INTO ct294031961024928775 (selectfield114, selectfield115, numinputfield116, cominputfield117, f_id, f_foreignid, f_tenant_id) select selectfield114, selectfield115, numinputfield116, cominputfield117, f_id, f_foreignid, f_tenant_id from ${dbName}.ct294031961024928775 where f_tenant_id = '0';

INSERT INTO ct294037561750363142 (cominputfield108, datefield109, cominputfield110, userselectfield111, cominputfield124, selectfield112, numinputfield113, uploadfzfield114, f_id, f_foreignid, f_tenant_id) select cominputfield108, datefield109, cominputfield110, userselectfield111, cominputfield124, selectfield112, numinputfield113, uploadfzfield114, f_id, f_foreignid, f_tenant_id from ${dbName}.ct294037561750363142 where f_tenant_id = '0';

INSERT INTO ct294037561750363143 (cominputfield116, datefield117, cominputfield118, userselectfield119, cominputfield125, uploadfzfield122, f_id, f_foreignid, f_tenant_id) select cominputfield116, datefield117, cominputfield118, userselectfield119, cominputfield125, uploadfzfield122, f_id, f_foreignid, f_tenant_id from ${dbName}.ct294037561750363143 where f_tenant_id = '0';

INSERT INTO ct294099893327272966 (cominputfield108, datefield109, datefield110, cominputfield111, f_id, f_foreignid, f_tenant_id) select cominputfield108, datefield109, datefield110, cominputfield111, f_id, f_foreignid, f_tenant_id from ${dbName}.ct294099893327272966 where f_tenant_id = '0';

INSERT INTO ct294376098702073542 (cominputfield106, cominputfield107, numinputfield108, numinputfield109, numinputfield110, numinputfield111, f_id, f_foreignid, f_tenant_id) select cominputfield106, cominputfield107, numinputfield108, numinputfield109, numinputfield110, numinputfield111, f_id, f_foreignid, f_tenant_id from ${dbName}.ct294376098702073542 where f_tenant_id = '0';

INSERT INTO ct294382866144468678 (cominputfield111, cominputfield112, numinputfield113, numinputfield114, calculatefield118, numinputfield116, numinputfield117, f_id, f_foreignid, f_tenant_id) select cominputfield111, cominputfield112, numinputfield113, numinputfield114, calculatefield118, numinputfield116, numinputfield117, f_id, f_foreignid, f_tenant_id from ${dbName}.ct294382866144468678 where f_tenant_id = '0';

INSERT INTO ct395899726056134917 (comselectfield111, depselectfield112, userselectfield113, datefield114, f_id, f_foreignid, f_tenant_id) select comselectfield111, depselectfield112, userselectfield113, datefield114, f_id, f_foreignid, f_tenant_id from ${dbName}.ct395899726056134917 where f_tenant_id = '0';

INSERT INTO ct469496947162544645 (inputfield110, selectfield112, cascaderfield114, textareafield113, inputnumberfield115, f_id, f_foreign_id, f_tenant_id) select inputfield110, selectfield112, cascaderfield114, textareafield113, inputnumberfield115, f_id, f_foreign_id, f_tenant_id from ${dbName}.ct469496947162544645 where f_tenant_id = '0';

INSERT INTO ct469499339585157637 (organizeselectfield114, depselectfield115, posselectfield116, userselectfield117, usersselectfield118, groupselectfield119, f_id, f_foreign_id, f_tenant_id) select organizeselectfield114, depselectfield115, posselectfield116, userselectfield117, usersselectfield118, groupselectfield119, f_id, f_foreign_id, f_tenant_id from ${dbName}.ct469499339585157637 where f_tenant_id = '0';

INSERT INTO ct585077626071155013 (inputfield108, inputfield109, inputfield110, inputfield112, inputnumberfield113, inputnumberfield114, calculatefield115, f_id, f_foreign_id, f_tenant_id) select inputfield108, inputfield109, inputfield110, inputfield112, inputnumberfield113, inputnumberfield114, calculatefield115, f_id, f_foreign_id, f_tenant_id from ${dbName}.ct585077626071155013 where f_tenant_id = '0';

INSERT INTO ct585113061728190981 (datepickerfield101, inputnumberfield103, inputnumberfield104, f_id, f_foreign_id, f_tenant_id, inputnumberfield105) select datepickerfield101, inputnumberfield103, inputnumberfield104, f_id, f_foreign_id, f_tenant_id, inputnumberfield105 from ${dbName}.ct585113061728190981 where f_tenant_id = '0';

INSERT INTO ct585113061732385285 (datepickerfield113, inputnumberfield114, inputnumberfield115, f_id, f_foreign_id, f_tenant_id, inputnumberfield116) select datepickerfield113, inputnumberfield114, inputnumberfield115, f_id, f_foreign_id, f_tenant_id, inputnumberfield116 from ${dbName}.ct585113061732385285 where f_tenant_id = '0';

INSERT INTO ct585115948990595589 (inputfield111, inputfield112, inputfield113, inputnumberfield114, inputnumberfield115, f_id, f_foreign_id, f_tenant_id, inputnumberfield116) select inputfield111, inputfield112, inputfield113, inputnumberfield114, inputnumberfield115, f_id, f_foreign_id, f_tenant_id, inputnumberfield116 from ${dbName}.ct585115948990595589 where f_tenant_id = '0';

INSERT INTO ct585115958725575173 (datepickerfield115, datepickerfield116, inputfield117, inputfield118, f_id, f_foreign_id, f_tenant_id) select datepickerfield115, datepickerfield116, inputfield117, inputfield118, f_id, f_foreign_id, f_tenant_id from ${dbName}.ct585115958725575173 where f_tenant_id = '0';

INSERT INTO ct585115958725575174 (datepickerfield120, datepickerfield121, inputfield122, inputfield123, f_id, f_foreign_id, f_tenant_id) select datepickerfield120, datepickerfield121, inputfield122, inputfield123, f_id, f_foreign_id, f_tenant_id from ${dbName}.ct585115958725575174 where f_tenant_id = '0';

INSERT INTO data_report (f_id, f_categoryid, f_fullname, f_content, f_encode, f_sortcode, f_enabledmark, f_description, f_creatortime, f_creatoruserid, f_lastmodifytime, f_lastmodifyuserid, f_deletemark, f_deletetime, f_deleteuserid, f_tenant_id, f_system_id) select f_id, f_categoryid, f_fullname, f_content, f_encode, f_sortcode, f_enabledmark, f_description, f_creatortime, f_creatoruserid, f_lastmodifytime, f_lastmodifyuserid, f_deletemark, f_deletetime, f_deleteuserid, f_tenant_id, f_system_id from ${dbName}.data_report where f_tenant_id = '0';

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

INSERT INTO mt293714178051447621 (cominputfield115, cominputfield103, datefield102, selectfield111, cominputfield110, cominputfield104, cominputfield112, cominputfield113, numinputfield116, f_id, f_tenant_id, f_flow_id, f_flow_task_id, f_inte_assistant, f_flow_state) select cominputfield115, cominputfield103, datefield102, selectfield111, cominputfield110, cominputfield104, cominputfield112, cominputfield113, numinputfield116, f_id, f_tenant_id, f_flow_id, f_flow_task_id, f_inte_assistant, f_flow_state from ${dbName}.mt293714178051447621 where f_tenant_id = '0';

INSERT INTO mt293732572561709893 (billrulefield119, cominputfield102, cominputfield103, cominputfield104, cominputfield105, cominputfield106, cominputfield107, radiofield108, radiofield109, cominputfield110, cominputfield111, cominputfield112, cominputfield113, datefield114, cominputfield115, cominputfield116, f_id, f_tenant_id, f_flow_id, f_flow_task_id, f_inte_assistant, f_flow_state) select billrulefield119, cominputfield102, cominputfield103, cominputfield104, cominputfield105, cominputfield106, cominputfield107, radiofield108, radiofield109, cominputfield110, cominputfield111, cominputfield112, cominputfield113, datefield114, cominputfield115, cominputfield116, f_id, f_tenant_id, f_flow_id, f_flow_task_id, f_inte_assistant, f_flow_state from ${dbName}.mt293732572561709893 where f_tenant_id = '0';

INSERT INTO mt293737725377420101 (billrulefield110, cominputfield101, cominputfield102, uploadfzfield109, datefield105, cominputfield106, cominputfield107, selectfield108, f_id, f_tenant_id, f_flow_id, f_flow_task_id, f_inte_assistant, f_flow_state) select billrulefield110, cominputfield101, cominputfield102, uploadfzfield109, datefield105, cominputfield106, cominputfield107, selectfield108, f_id, f_tenant_id, f_flow_id, f_flow_task_id, f_inte_assistant, f_flow_state from ${dbName}.mt293737725377420101 where f_tenant_id = '0';

INSERT INTO mt293740367726025541 (billrulefield101, selectfield102, cominputfield116, selectfield115, numinputfield105, numinputfield106, uploadimgfield107, textareafield108, createuserfield110, createtimefield111, modifytimefield113, f_id, f_tenant_id, f_flow_id, f_flow_task_id, f_inte_assistant, f_flow_state) select billrulefield101, selectfield102, cominputfield116, selectfield115, numinputfield105, numinputfield106, uploadimgfield107, textareafield108, createuserfield110, createtimefield111, modifytimefield113, f_id, f_tenant_id, f_flow_id, f_flow_task_id, f_inte_assistant, f_flow_state from ${dbName}.mt293740367726025541 where f_tenant_id = '0';

INSERT INTO mt293756710756064069 (billrulefield102, userselectfield103, datefield108, datefield104, datefield105, textareafield107, f_id, f_tenant_id, f_flow_id, f_flow_task_id, f_inte_assistant, f_flow_state) select billrulefield102, userselectfield103, datefield108, datefield104, datefield105, textareafield107, f_id, f_tenant_id, f_flow_id, f_flow_task_id, f_inte_assistant, f_flow_state from ${dbName}.mt293756710756064069 where f_tenant_id = '0';

INSERT INTO mt294012196562705413 (cominputfield102, radiofield103, numinputfield113, cominputfield104, cominputfield105, uploadfzfield106, textareafield115, cominputfield107, cominputfield108, cominputfield109, cominputfield110, selectfield112, f_id, f_tenant_id, f_flow_id, f_inte_assistant, f_flow_task_id, f_flow_state) select cominputfield102, radiofield103, numinputfield113, cominputfield104, cominputfield105, uploadfzfield106, textareafield115, cominputfield107, cominputfield108, cominputfield109, cominputfield110, selectfield112, f_id, f_tenant_id, f_flow_id, f_inte_assistant, f_flow_task_id, f_flow_state from ${dbName}.mt294012196562705413 where f_tenant_id = '0';

INSERT INTO mt294022926196317189 (cominputfield101, radiofield102, selectfield103, cominputfield104, selectfield105, selectfield106, cominputfield107, cominputfield108, cominputfield109, textareafield110, addressfield111, cominputfield153, cominputfield114, cominputfield117, selectfield119, selectfield120, selectfield121, selectfield122, cominputfield123, datefield125, selectfield126, textareafield127, cominputfield128, cominputfield129, cominputfield130, datefield131, cominputfield132, cominputfield133, selectfield134, datefield135, addressfield138, cominputfield139, cominputfield140, cominputfield141, selectfield142, datefield143, f_id, f_tenant_id, f_flow_id, f_inte_assistant, f_flow_task_id, f_flow_state) select cominputfield101, radiofield102, selectfield103, cominputfield104, selectfield105, selectfield106, cominputfield107, cominputfield108, cominputfield109, textareafield110, addressfield111, cominputfield153, cominputfield114, cominputfield117, selectfield119, selectfield120, selectfield121, selectfield122, cominputfield123, datefield125, selectfield126, textareafield127, cominputfield128, cominputfield129, cominputfield130, datefield131, cominputfield132, cominputfield133, selectfield134, datefield135, addressfield138, cominputfield139, cominputfield140, cominputfield141, selectfield142, datefield143, f_id, f_tenant_id, f_flow_id, f_inte_assistant, f_flow_task_id, f_flow_state from ${dbName}.mt294022926196317189 where f_tenant_id = '0';

INSERT INTO mt294027801932110853 (cominputfield101, cominputfield102, currorganizefield103, numinputfield104, numinputfield105, numinputfield106, numinputfield107, numinputfield108, numinputfield109, numinputfield110, numinputfield111, numinputfield112, numinputfield113, numinputfield114, numinputfield115, numinputfield116, numinputfield117, numinputfield118, numinputfield119, numinputfield120, numinputfield121, textareafield122, f_id, f_tenant_id, f_flow_id, f_inte_assistant, f_flow_task_id, f_flow_state) select cominputfield101, cominputfield102, currorganizefield103, numinputfield104, numinputfield105, numinputfield106, numinputfield107, numinputfield108, numinputfield109, numinputfield110, numinputfield111, numinputfield112, numinputfield113, numinputfield114, numinputfield115, numinputfield116, numinputfield117, numinputfield118, numinputfield119, numinputfield120, numinputfield121, textareafield122, f_id, f_tenant_id, f_flow_id, f_inte_assistant, f_flow_task_id, f_flow_state from ${dbName}.mt294027801932110853 where f_tenant_id = '0';

INSERT INTO mt294031961024928773 (selectfield101, userselectfield102, cominputfield118, depselectfield105, f_id, f_tenant_id, f_flow_id, f_flow_task_id, f_inte_assistant, f_flow_state) select selectfield101, userselectfield102, cominputfield118, depselectfield105, f_id, f_tenant_id, f_flow_id, f_flow_task_id, f_inte_assistant, f_flow_state from ${dbName}.mt294031961024928773 where f_tenant_id = '0';

INSERT INTO mt294037561750363141 (cominputfield101, cominputfield102, cominputfield103, userselectfield104, cominputfield105, createuserfield126, createtimefield123, modifytimefield127, uploadimgfield106, f_id, f_version, f_flowtaskid, f_tenant_id, f_flow_id, f_flow_task_id, f_inte_assistant, f_flow_state) select cominputfield101, cominputfield102, cominputfield103, userselectfield104, cominputfield105, createuserfield126, createtimefield123, modifytimefield127, uploadimgfield106, f_id, f_version, f_flowtaskid, f_tenant_id, f_flow_id, f_flow_task_id, f_inte_assistant, f_flow_state from ${dbName}.mt294037561750363141 where f_tenant_id = '0';

INSERT INTO mt294090217118276613 (selectfield102, selectfield103, datefield104, datefield105, cominputfield106, cominputfield107, selectfield108, cominputfield109, cominputfield110, cominputfield111, cominputfield112, datefield129, cominputfield113, userselectfield125, selectfield124, textareafield114, textareafield115, textareafield126, cominputfield130, datefield131, selectfield127, selectfield128, selectfield121, selectfield122, uploadfzfield123, f_id, f_tenant_id, f_flowid, f_flow_task_id, f_flow_id, f_inte_assistant, f_flow_state) select selectfield102, selectfield103, datefield104, datefield105, cominputfield106, cominputfield107, selectfield108, cominputfield109, cominputfield110, cominputfield111, cominputfield112, datefield129, cominputfield113, userselectfield125, selectfield124, textareafield114, textareafield115, textareafield126, cominputfield130, datefield131, selectfield127, selectfield128, selectfield121, selectfield122, uploadfzfield123, f_id, f_tenant_id, f_flowid, f_flow_task_id, f_flow_id, f_inte_assistant, f_flow_state from ${dbName}.mt294090217118276613 where f_tenant_id = '0';

INSERT INTO mt294099237023526085 (userselectfield101, f_id, f_tenant_id) select userselectfield101, f_id, f_tenant_id from ${dbName}.mt294099237023526085 where f_tenant_id = '0';

INSERT INTO mt294099893327272965 (userselectfield102, currorganizefield103, datefield104, datefield105, datefield106, createuserfield112, createtimefield113, f_id, f_tenant_id, f_flowid, f_flow_task_id, f_flow_id, f_inte_assistant, f_flow_state) select userselectfield102, currorganizefield103, datefield104, datefield105, datefield106, createuserfield112, createtimefield113, f_id, f_tenant_id, f_flowid, f_flow_task_id, f_flow_id, f_inte_assistant, f_flow_state from ${dbName}.mt294099893327272965 where f_tenant_id = '0';

INSERT INTO mt294104577349819397 (depselectfield102, datefield103, datefield104, datefield105, numinputfield107, cominputfield108, textareafield109, createuserfield110, createtimefield111, f_id, f_tenant_id) select depselectfield102, datefield103, datefield104, datefield105, numinputfield107, cominputfield108, textareafield109, createuserfield110, createtimefield111, f_id, f_tenant_id from ${dbName}.mt294104577349819397 where f_tenant_id = '0';

INSERT INTO mt294376098702073541 (billrulefield101, cominputfield102, cominputfield103, textareafield104, f_id, f_tenant_id, f_flow_id, f_flow_task_id, f_inte_assistant, f_flow_state) select billrulefield101, cominputfield102, cominputfield103, textareafield104, f_id, f_tenant_id, f_flow_id, f_flow_task_id, f_inte_assistant, f_flow_state from ${dbName}.mt294376098702073541 where f_tenant_id = '0';

INSERT INTO mt294382866144468677 (billrulefield102, cominputfield104, selectfield105, depselectfield106, cominputfield108, userselectfield109, uploadfzfield119, f_id, f_tenant_id, f_flowid, f_flow_id, f_inte_assistant, f_flow_task_id, f_flow_state) select billrulefield102, cominputfield104, selectfield105, depselectfield106, cominputfield108, userselectfield109, uploadfzfield119, f_id, f_tenant_id, f_flowid, f_flow_id, f_inte_assistant, f_flow_task_id, f_flow_state from ${dbName}.mt294382866144468677 where f_tenant_id = '0';

INSERT INTO mt382811547782648325 (cominputfield101, textareafield102, numinputfield103, f_flowid, f_version, f_flowtaskid, f_id, f_flow_id, f_tenant_id, f_inte_assistant, f_flow_task_id, f_flow_state) select cominputfield101, textareafield102, numinputfield103, f_flowid, f_version, f_flowtaskid, f_id, f_flow_id, f_tenant_id, f_inte_assistant, f_flow_task_id, f_flow_state from ${dbName}.mt382811547782648325 where f_tenant_id = '0';

INSERT INTO mt385453315686752389 (depselectfield102, datefield103, datefield104, datefield105, numinputfield107, cominputfield108, textareafield109, createuserfield110, createtimefield111, f_flowid, f_version, f_flowtaskid, f_id, f_flow_id, f_tenant_id, f_flow_task_id, f_inte_assistant, f_flow_state) select depselectfield102, datefield103, datefield104, datefield105, numinputfield107, cominputfield108, textareafield109, createuserfield110, createtimefield111, f_flowid, f_version, f_flowtaskid, f_id, f_flow_id, f_tenant_id, f_flow_task_id, f_inte_assistant, f_flow_state from ${dbName}.mt385453315686752389 where f_tenant_id = '0';

INSERT INTO mt395179351563312389 (pid, nametest, encode, f_flowid, f_version, f_flowtaskid, f_id, f_flow_id, f_tenant_id, f_flow_task_id, f_inte_assistant, f_flow_state) select pid, nametest, encode, f_flowid, f_version, f_flowtaskid, f_id, f_flow_id, f_tenant_id, f_flow_task_id, f_inte_assistant, f_flow_state from ${dbName}.mt395179351563312389 where f_tenant_id = '0';

INSERT INTO mt395899725691230469 (cominputfield102, cominputfield103, cominputfield106, selectfield121, uploadfzfield107, uploadfzfield108, cominputfield118, cominputfield117, cominputfield119, cominputfield120, cominputfield122, cominputfield123, treeselectfield126, f_flowid, f_version, f_flowtaskid, f_id, f_tenant_id) select cominputfield102, cominputfield103, cominputfield106, selectfield121, uploadfzfield107, uploadfzfield108, cominputfield118, cominputfield117, cominputfield119, cominputfield120, cominputfield122, cominputfield123, treeselectfield126, f_flowid, f_version, f_flowtaskid, f_id, f_tenant_id from ${dbName}.mt395899725691230469 where f_tenant_id = '0';

INSERT INTO mt395964134161651973 (relationformfield101, popupselectfield104, f_flowid, f_version, f_flowtaskid, f_id, f_tenant_id) select relationformfield101, popupselectfield104, f_flowid, f_version, f_flowtaskid, f_id, f_tenant_id from ${dbName}.mt395964134161651973 where f_tenant_id = '0';

INSERT INTO mt400655094485373381 (cominputfield101, f_flowid, f_version, f_flowtaskid, f_id, f_tenant_id) select cominputfield101, f_flowid, f_version, f_flowtaskid, f_id, f_tenant_id from ${dbName}.mt400655094485373381 where f_tenant_id = '0';

INSERT INTO mt420589912199274117 (selectfield101, selectfield102, selectfield103, f_flowid, f_version, f_flowtaskid, f_id, f_flow_id, f_tenant_id, f_flow_task_id, f_inte_assistant, f_flow_state) select selectfield101, selectfield102, selectfield103, f_flowid, f_version, f_flowtaskid, f_id, f_flow_id, f_tenant_id, f_flow_task_id, f_inte_assistant, f_flow_state from ${dbName}.mt420589912199274117 where f_tenant_id = '0';

INSERT INTO mt456990191458975685 (f_id, inputfield101, textareafield102, inputnumberfield103, switchfield104, radiofield105, f_tenant_id) select f_id, inputfield101, textareafield102, inputnumberfield103, switchfield104, radiofield105, f_tenant_id from ${dbName}.mt456990191458975685 where f_tenant_id = '0';

INSERT INTO mt469496947087047173 (inputfield101, inputnumberfield102, datepickerfield111, selectfield106, textareafield107, f_flow_id, f_version, f_flow_task_id, f_tenant_id, f_id, f_inte_assistant, f_flow_state) select inputfield101, inputnumberfield102, datepickerfield111, selectfield106, textareafield107, f_flow_id, f_version, f_flow_task_id, f_tenant_id, f_id, f_inte_assistant, f_flow_state from ${dbName}.mt469496947087047173 where f_tenant_id = '0';

INSERT INTO mt469499339534825989 (inputfield112, organizeselectfield105, depselectfield107, posselectfield108, groupselectfield111, userselectfield109, usersselectfield110, f_flow_id, f_version, f_flow_task_id, f_tenant_id, f_id, f_inte_assistant, f_flow_state) select inputfield112, organizeselectfield105, depselectfield107, posselectfield108, groupselectfield111, userselectfield109, usersselectfield110, f_flow_id, f_version, f_flow_task_id, f_tenant_id, f_id, f_inte_assistant, f_flow_state from ${dbName}.mt469499339534825989 where f_tenant_id = '0';

INSERT INTO mt469502670336489989 (inputfield104, radiofield106, radiofield101, checkboxfield102, selectfield103, cascaderfield107, treeselectfield108, popuptableselectfield109, autocompletefield111, popupselectfield110, f_flow_id, f_version, f_flow_task_id, f_tenant_id, f_id, f_inte_assistant, f_flow_state) select inputfield104, radiofield106, radiofield101, checkboxfield102, selectfield103, cascaderfield107, treeselectfield108, popuptableselectfield109, autocompletefield111, popupselectfield110, f_flow_id, f_version, f_flow_task_id, f_tenant_id, f_id, f_inte_assistant, f_flow_state from ${dbName}.mt469502670336489989 where f_tenant_id = '0';

INSERT INTO mt470888132380721605 (uploadimgfield142, uploadimgfield143, uploadimgfield144, uploadimgfield145, uploadimgfield147, uploadimgfield146, uploadimgfield148, uploadimgfield178, uploadimgfield181, uploadimgfield149, uploadimgfield150, uploadimgfield151, uploadimgfield152, uploadimgfield153, uploadimgfield154, uploadimgfield155, uploadimgfield156, uploadimgfield158, uploadimgfield161, uploadimgfield162, uploadimgfield164, uploadimgfield165, uploadimgfield166, uploadimgfield167, uploadimgfield168, uploadimgfield169, uploadimgfield170, uploadimgfield171, uploadimgfield172, uploadimgfield173, f_flow_id, f_version, f_flow_task_id, f_tenant_id, f_id, uploadimgfield157, uploadimgfield11, uploadimgfield12) select uploadimgfield142, uploadimgfield143, uploadimgfield144, uploadimgfield145, uploadimgfield147, uploadimgfield146, uploadimgfield148, uploadimgfield178, uploadimgfield181, uploadimgfield149, uploadimgfield150, uploadimgfield151, uploadimgfield152, uploadimgfield153, uploadimgfield154, uploadimgfield155, uploadimgfield156, uploadimgfield158, uploadimgfield161, uploadimgfield162, uploadimgfield164, uploadimgfield165, uploadimgfield166, uploadimgfield167, uploadimgfield168, uploadimgfield169, uploadimgfield170, uploadimgfield171, uploadimgfield172, uploadimgfield173, f_flow_id, f_version, f_flow_task_id, f_tenant_id, f_id, uploadimgfield157, uploadimgfield11, uploadimgfield12 from ${dbName}.mt470888132380721605 where f_tenant_id = '0';

INSERT INTO mt470913062111543749 (inputfield101, inputfield102, inputfield103, inputfield104, f_flow_id, f_version, f_flow_task_id, f_tenant_id, f_id, f_inte_assistant, f_flow_state) select inputfield101, inputfield102, inputfield103, inputfield104, f_flow_id, f_version, f_flow_task_id, f_tenant_id, f_id, f_inte_assistant, f_flow_state from ${dbName}.mt470913062111543749 where f_tenant_id = '0';

INSERT INTO mt470929966582727173 (inputfield101, inputfield102, inputfield103, inputfield104, inputfield105, inputfield106, inputfield107, inputfield108, inputfield109, inputfield110, f_flow_id, f_version, f_flow_task_id, f_tenant_id, f_id, f_inte_assistant, f_flow_state) select inputfield101, inputfield102, inputfield103, inputfield104, inputfield105, inputfield106, inputfield107, inputfield108, inputfield109, inputfield110, f_flow_id, f_version, f_flow_task_id, f_tenant_id, f_id, f_inte_assistant, f_flow_state from ${dbName}.mt470929966582727173 where f_tenant_id = '0';

INSERT INTO mt517668914876910661 (createtimefield101, datepickerfield102, datepickerfield104, datepickerfield105, timepickerfield103, selectfield106, cascaderfield107, f_flow_id, f_version, f_flow_task_id, f_tenant_id, f_id) select createtimefield101, datepickerfield102, datepickerfield104, datepickerfield105, timepickerfield103, selectfield106, cascaderfield107, f_flow_id, f_version, f_flow_task_id, f_tenant_id, f_id from ${dbName}.mt517668914876910661 where f_tenant_id = '0';

INSERT INTO mt585077626008240453 (billrulefield106, inputfield101, datepickerfield102, selectfield103, userselectfield104, userselectfield105, calculatefield116, calculatefield117, f_id, f_tenant_id, f_flow_id, f_version, f_flow_task_id, f_inte_assistant, f_flow_state) select billrulefield106, inputfield101, datepickerfield102, selectfield103, userselectfield104, userselectfield105, calculatefield116, calculatefield117, f_id, f_tenant_id, f_flow_id, f_version, f_flow_task_id, f_inte_assistant, f_flow_state from ${dbName}.mt585077626008240453 where f_tenant_id = '0';

INSERT INTO mt585113061585584645 (inputfield106, inputfield107, inputfield111, calculatefield119, f_id, f_tenant_id, f_flow_id, f_version, f_flow_task_id, f_inte_assistant, f_flow_state) select inputfield106, inputfield107, inputfield111, calculatefield119, f_id, f_tenant_id, f_flow_id, f_version, f_flow_task_id, f_inte_assistant, f_flow_state from ${dbName}.mt585113061585584645 where f_tenant_id = '0';

INSERT INTO mt585115948944458245 (inputfield101, inputfield102, inputfield106, areaselectfield105, inputfield107, inputfield104, areaselectfield108, inputfield119, f_id, f_tenant_id, f_flow_id, f_version, f_flow_task_id, f_inte_assistant, f_flow_state) select inputfield101, inputfield102, inputfield106, areaselectfield105, inputfield107, inputfield104, areaselectfield108, inputfield119, f_id, f_tenant_id, f_flow_id, f_version, f_flow_task_id, f_inte_assistant, f_flow_state from ${dbName}.mt585115948944458245 where f_tenant_id = '0';

INSERT INTO mt585115958712992261 (datepickerfield126, inputfield101, radiofield102, datepickerfield125, inputfield113, selectfield124, selectfield104, inputfield106, areaselectfield107, radiofield110, radiofield111, radiofield112, f_id, f_tenant_id, f_flow_id, f_version, f_flow_task_id, f_inte_assistant, f_flow_state) select datepickerfield126, inputfield101, radiofield102, datepickerfield125, inputfield113, selectfield124, selectfield104, inputfield106, areaselectfield107, radiofield110, radiofield111, radiofield112, f_id, f_tenant_id, f_flow_id, f_version, f_flow_task_id, f_inte_assistant, f_flow_state from ${dbName}.mt585115958712992261 where f_tenant_id = '0';

INSERT INTO mt585385026032501317 (billrulefield101, inputfield102, inputfield103, inputfield104, inputfield105, inputfield106, inputfield130, inputfield110, inputfield111, inputfield112, inputfield113, inputfield114, inputfield131, selectfield132, inputnumberfield118, inputnumberfield126, inputnumberfield127, inputnumberfield119, signfield120, datepickerfield122, inputfield123, signfield124, datepickerfield128, signfield129, f_id, f_tenant_id, f_flow_id, f_version, f_flow_task_id, f_inte_assistant, f_flow_state) select billrulefield101, inputfield102, inputfield103, inputfield104, inputfield105, inputfield106, inputfield130, inputfield110, inputfield111, inputfield112, inputfield113, inputfield114, inputfield131, selectfield132, inputnumberfield118, inputnumberfield126, inputnumberfield127, inputnumberfield119, signfield120, datepickerfield122, inputfield123, signfield124, datepickerfield128, signfield129, f_id, f_tenant_id, f_flow_id, f_version, f_flow_task_id, f_inte_assistant, f_flow_state from ${dbName}.mt585385026032501317 where f_tenant_id = '0';

INSERT INTO mt585398421410546245 (datepickerfield102, depselectfield101, userselectfield108, textareafield109, inputfield105, inputfield106, inputnumberfield107, f_id, f_tenant_id, f_flow_id, f_version, f_flow_task_id, f_inte_assistant, f_flow_state) select datepickerfield102, depselectfield101, userselectfield108, textareafield109, inputfield105, inputfield106, inputnumberfield107, f_id, f_tenant_id, f_flow_id, f_version, f_flow_task_id, f_inte_assistant, f_flow_state from ${dbName}.mt585398421410546245 where f_tenant_id = '0';

INSERT INTO mt585441085065528069 (datepickerfield107, depselectfield102, userselectfield101, inputfield104, inputfield105, inputnumberfield106, f_id, f_tenant_id, f_flow_id, f_version, f_flow_task_id, f_flow_state) select datepickerfield107, depselectfield102, userselectfield101, inputfield104, inputfield105, inputnumberfield106, f_id, f_tenant_id, f_flow_id, f_version, f_flow_task_id, f_flow_state from ${dbName}.mt585441085065528069 where f_tenant_id = '0';

INSERT INTO mt585441095630979845 (datepickerfield107, depselectfield101, userselectfield102, inputfield103, inputfield104, inputnumberfield105, textareafield106, f_id, f_tenant_id, f_flow_id, f_version, f_flow_task_id, inputfield107, f_inte_assistant, f_flow_state) select datepickerfield107, depselectfield101, userselectfield102, inputfield103, inputfield104, inputnumberfield105, textareafield106, f_id, f_tenant_id, f_flow_id, f_version, f_flow_task_id, inputfield107, f_inte_assistant, f_flow_state from ${dbName}.mt585441095630979845 where f_tenant_id = '0';

INSERT INTO mt585484941698007941 (inputfield101, f_id, f_tenant_id, f_flow_id, f_version, f_flow_task_id) select inputfield101, f_id, f_tenant_id, f_flow_id, f_version, f_flow_task_id from ${dbName}.mt585484941698007941 where f_tenant_id = '0';

INSERT INTO mt585806222716830853 (depselectfield101, inputfield102, f_id, f_tenant_id, f_flow_id, f_version, f_flow_task_id, f_flow_state) select depselectfield101, inputfield102, f_id, f_tenant_id, f_flow_id, f_version, f_flow_task_id, f_flow_state from ${dbName}.mt585806222716830853 where f_tenant_id = '0';

INSERT INTO mt585825608643118213 (selectfield101, inputfield102, textareafield103, inputnumberfield104, f_id, f_tenant_id, f_flow_id, f_version, f_flow_task_id, f_flow_state) select selectfield101, inputfield102, textareafield103, inputnumberfield104, f_id, f_tenant_id, f_flow_id, f_version, f_flow_task_id, f_flow_state from ${dbName}.mt585825608643118213 where f_tenant_id = '0';

INSERT INTO mt585831812765320325 (inputfield102, selectfield103, f_id, f_tenant_id, f_flow_id, f_version, f_flow_task_id) select inputfield102, selectfield103, f_id, f_tenant_id, f_flow_id, f_version, f_flow_task_id from ${dbName}.mt585831812765320325 where f_tenant_id = '0';

INSERT INTO mt623163332936859845 (inputfielde343ea, depselectfield3e4be5, userselectfieldde46f0, datepickerfield8796e7, radiofieldc7dbea, textareafield5bece7, f_id, f_tenant_id, f_flow_id, f_version, f_flow_task_id, f_flow_state) select inputfielde343ea, depselectfield3e4be5, userselectfieldde46f0, datepickerfield8796e7, radiofieldc7dbea, textareafield5bece7, f_id, f_tenant_id, f_flow_id, f_version, f_flow_task_id, f_flow_state from ${dbName}.mt623163332936859845 where f_tenant_id = '0';

INSERT INTO mt623163941190631621 (inputfieldb9b2fb, userselectfield168af6, depselectfield5a4271, datepickerfield21a50a, inputfield08827c, inputfield7cdfad, inputfielda4e0a4, textareafielde9424d, f_id, f_tenant_id, f_flow_id, f_version, f_flow_task_id, f_dateht, f_flow_state) select inputfieldb9b2fb, userselectfield168af6, depselectfield5a4271, datepickerfield21a50a, inputfield08827c, inputfield7cdfad, inputfielda4e0a4, textareafielde9424d, f_id, f_tenant_id, f_flow_id, f_version, f_flow_task_id, f_dateht, f_flow_state from ${dbName}.mt623163941190631621 where f_tenant_id = '0';

INSERT INTO mt623183981692584133 (inputfield9ee228, depselectfieldf77c52, userselectfield39fc3a, datepickerfield21e750, inputfield73d616, textareafield406675, f_id, f_tenant_id, f_flow_id, f_version, f_flow_task_id, f_flow_state) select inputfield9ee228, depselectfieldf77c52, userselectfield39fc3a, datepickerfield21e750, inputfield73d616, textareafield406675, f_id, f_tenant_id, f_flow_id, f_version, f_flow_task_id, f_flow_state from ${dbName}.mt623183981692584133 where f_tenant_id = '0';

INSERT INTO mt623417550885093381 (userselectfieldc1737e, depselectfieldca3bda, datepickerfield6e1b8e, inputfield0120f5, textareafield5131eb, textareafield240d59, uploadfilefield567e4d, f_id, f_tenant_id, f_flow_id, f_version, f_flow_task_id, f_flow_state) select userselectfieldc1737e, depselectfieldca3bda, datepickerfield6e1b8e, inputfield0120f5, textareafield5131eb, textareafield240d59, uploadfilefield567e4d, f_id, f_tenant_id, f_flow_id, f_version, f_flow_task_id, f_flow_state from ${dbName}.mt623417550885093381 where f_tenant_id = '0';

INSERT INTO mt623425084727492613 (inputfield16dc57, userselectfieldd17ae6, depselectfielde34b42, inputfieldcd3bc7, datepickerfield2032c2, uploadfilefieldb4e26c, f_id, f_tenant_id, f_flow_id, f_version, f_flow_task_id, f_flow_state) select inputfield16dc57, userselectfieldd17ae6, depselectfielde34b42, inputfieldcd3bc7, datepickerfield2032c2, uploadfilefieldb4e26c, f_id, f_tenant_id, f_flow_id, f_version, f_flow_task_id, f_flow_state from ${dbName}.mt623425084727492613 where f_tenant_id = '0';

INSERT INTO mt624164005967037317 (inputfield44a3a9, userselectfield570fc8, depselectfield0c00ce, datepickerfieldf1981d, inputfield5fe3ce, inputfield8f47fd, inputfield51c3c2, textareafield700cef, datepickerfieldcced1f, f_id, f_tenant_id, f_flow_id, f_version, f_flow_task_id, f_flow_state) select inputfield44a3a9, userselectfield570fc8, depselectfield0c00ce, datepickerfieldf1981d, inputfield5fe3ce, inputfield8f47fd, inputfield51c3c2, textareafield700cef, datepickerfieldcced1f, f_id, f_tenant_id, f_flow_id, f_version, f_flow_task_id, f_flow_state from ${dbName}.mt624164005967037317 where f_tenant_id = '0';

INSERT INTO mt624165616286172037 (inputfield5facef, userselectfieldd6fa6c, depselectfield0312fd, inputfielda924aa, datepickerfield2f5617, selectfield1ce6ab, textareafield0ef029, f_id, f_tenant_id, f_flow_id, f_version, f_flow_task_id, f_flow_state) select inputfield5facef, userselectfieldd6fa6c, depselectfield0312fd, inputfielda924aa, datepickerfield2f5617, selectfield1ce6ab, textareafield0ef029, f_id, f_tenant_id, f_flow_id, f_version, f_flow_task_id, f_flow_state from ${dbName}.mt624165616286172037 where f_tenant_id = '0';

INSERT INTO mt797103698193940997 (inputfield5a78a5, inputfield4af36e, f_id, f_tenant_id, f_flow_id, f_version, f_flow_task_id, f_flow_state) select inputfield5a78a5, inputfield4af36e, f_id, f_tenant_id, f_flow_id, f_version, f_flow_task_id, f_flow_state from ${dbName}.mt797103698193940997 where f_tenant_id = '0';

INSERT INTO mt797379549791781445 (inputfield4266e0, inputnumberfield6cf30f, selectfield435cd1, f_id, f_tenant_id, f_flow_id, f_version, f_flow_task_id, f_flow_state) select inputfield4266e0, inputnumberfield6cf30f, selectfield435cd1, f_id, f_tenant_id, f_flow_id, f_version, f_flow_task_id, f_flow_state from ${dbName}.mt797379549791781445 where f_tenant_id = '0';

INSERT INTO mt797382937677922885 (inputfieldec72ef, selectfielddc36df, inputnumberfieldd179b0, uploadimgfield61193d, datepickerfieldc1e9e9, textareafieldf97659, f_id, f_tenant_id, f_flow_id, f_version, f_flow_task_id, f_flow_state) select inputfieldec72ef, selectfielddc36df, inputnumberfieldd179b0, uploadimgfield61193d, datepickerfieldc1e9e9, textareafieldf97659, f_id, f_tenant_id, f_flow_id, f_version, f_flow_task_id, f_flow_state from ${dbName}.mt797382937677922885 where f_tenant_id = '0';

INSERT INTO mt797382950151782981 (inputfieldec72ef, selectfielddc36df, inputnumberfieldd179b0, uploadimgfield61193d, datepickerfieldc1e9e9, textareafieldf97659, f_id, f_tenant_id, f_flow_id, f_version, f_flow_task_id, f_flow_state) select inputfieldec72ef, selectfielddc36df, inputnumberfieldd179b0, uploadimgfield61193d, datepickerfieldc1e9e9, textareafieldf97659, f_id, f_tenant_id, f_flow_id, f_version, f_flow_task_id, f_flow_state from ${dbName}.mt797382950151782981 where f_tenant_id = '0';

INSERT INTO mt797437062755123781 (inputfieldd38768, inputnumberfield564350, radiofieldfcfa73, f_id, f_tenant_id, f_flow_id, f_version, f_flow_task_id, f_flow_state) select inputfieldd38768, inputnumberfield564350, radiofieldfcfa73, f_id, f_tenant_id, f_flow_id, f_version, f_flow_task_id, f_flow_state from ${dbName}.mt797437062755123781 where f_tenant_id = '0';

INSERT INTO mt797437237917647429 (relationformfield75c250, f_id, f_tenant_id, f_flow_id, f_version, f_flow_task_id, f_flow_state) select relationformfield75c250, f_id, f_tenant_id, f_flow_id, f_version, f_flow_task_id, f_flow_state from ${dbName}.mt797437237917647429 where f_tenant_id = '0';

INSERT INTO mt797444613244715589 (inputfieldfc8164, inputnumberfieldbb7f3d, f_id, f_tenant_id, f_flow_id, f_version, f_flow_task_id, f_flow_state) select inputfieldfc8164, inputnumberfieldbb7f3d, f_id, f_tenant_id, f_flow_id, f_version, f_flow_task_id, f_flow_state from ${dbName}.mt797444613244715589 where f_tenant_id = '0';

INSERT INTO mt797460209277600325 (selectfield2cc5ab, inputfield794699, inputnumberfielde4a29e, inputfield2133b4, f_id, f_tenant_id, f_flow_id, f_version, f_flow_task_id, f_flow_state) select selectfield2cc5ab, inputfield794699, inputnumberfielde4a29e, inputfield2133b4, f_id, f_tenant_id, f_flow_id, f_version, f_flow_task_id, f_flow_state from ${dbName}.mt797460209277600325 where f_tenant_id = '0';

INSERT INTO mt797473624935105093 (inputfield40892b, inputfieldacd3c9, inputnumberfieldfacaf1, inputnumberfield8d0ad6, f_id, f_tenant_id, f_flow_id, f_version, f_flow_task_id, f_flow_state) select inputfield40892b, inputfieldacd3c9, inputnumberfieldfacaf1, inputnumberfield8d0ad6, f_id, f_tenant_id, f_flow_id, f_version, f_flow_task_id, f_flow_state from ${dbName}.mt797473624935105093 where f_tenant_id = '0';

INSERT INTO report_charts (id, qybm, fxdmc, fxdj, pgry, pgrq, fxfxff, lece, lecc, lsl, lss, pgfxz, fprq, status, createdate, f_tenant_id) select id, qybm, fxdmc, fxdj, pgry, pgrq, fxfxff, lece, lecc, lsl, lss, pgfxz, fprq, status, createdate, f_tenant_id from ${dbName}.report_charts where f_tenant_id = '0';

INSERT INTO report_department (id, departmentname, departmentnum, organizationname, f_tenant_id) select id, departmentname, departmentnum, organizationname, f_tenant_id from ${dbName}.report_department where f_tenant_id = '0';

INSERT INTO report_template (f_id, f_version_id, f_full_name, f_en_code, f_category, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id, f_allow_export, f_allow_print, f_platform_release, f_allow_watermark, f_watermark_config, f_system_id) select f_id, f_version_id, f_full_name, f_en_code, f_category, f_description, f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id, f_allow_export, f_allow_print, f_platform_release, f_allow_watermark, f_watermark_config, f_system_id from ${dbName}.report_template where f_tenant_id = '0';

INSERT INTO report_user (id, username, education, sex, salary, departmentnum, peoplenum, month, year, f_tenant_id) select id, username, education, sex, salary, departmentnum, peoplenum, month, year, f_tenant_id from ${dbName}.report_user where f_tenant_id = '0';

INSERT INTO report_version (f_id, f_template_id, f_state, f_version, f_cells, f_snapshot, f_query_list, f_convert_config, f_sort_code, f_description, f_enabled_mark, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id, f_sort_list, f_column_list, f_fence_list) select f_id, f_template_id, f_state, f_version, f_cells, f_snapshot, f_query_list, f_convert_config, f_sort_code, f_description, f_enabled_mark, f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_delete_time, f_delete_user_id, f_delete_mark, f_tenant_id, f_sort_list, f_column_list, f_fence_list from ${dbName}.report_version where f_tenant_id = '0';

INSERT INTO test_carapplication (f_id, f_applicationno, f_applicant, f_applicantdate, f_destination, f_startdate, f_enddate, f_vehiclenumber, f_driver, f_estimated, f_entourage, f_reasons, f_remarks, f_creatoruserid, f_creatortime, f_lastmodifytime, f_lastmodifyuserid, f_tenant_id) select f_id, f_applicationno, f_applicant, f_applicantdate, f_destination, f_startdate, f_enddate, f_vehiclenumber, f_driver, f_estimated, f_entourage, f_reasons, f_remarks, f_creatoruserid, f_creatortime, f_lastmodifytime, f_lastmodifyuserid, f_tenant_id from ${dbName}.test_carapplication where f_tenant_id = '0';

INSERT INTO test_cost (f_id, f_reimbursementid, f_cost_classes, f_amount, f_remarks, f_tenant_id) select f_id, f_reimbursementid, f_cost_classes, f_amount, f_remarks, f_tenant_id from ${dbName}.test_cost where f_tenant_id = '0';

INSERT INTO test_customer (f_id, f_sortcode, f_depname, f_username, f_type, f_grade, f_customername, f_leveladdress, f_channel, f_trade, f_nature, f_model, f_address, f_creatortime, f_creatoruserid, f_lastmodifytime, f_lastmodifyuserid, f_tenant_id, f_flow_id, f_flow_task_id, f_inte_assistant, f_flow_state) select f_id, f_sortcode, f_depname, f_username, f_type, f_grade, f_customername, f_leveladdress, f_channel, f_trade, f_nature, f_model, f_address, f_creatortime, f_creatoruserid, f_lastmodifytime, f_lastmodifyuserid, f_tenant_id, f_flow_id, f_flow_task_id, f_inte_assistant, f_flow_state from ${dbName}.test_customer where f_tenant_id = '0';

INSERT INTO test_details (f_id, f_receivableid, f_month, f_rent, f_water_rent, f_powerrate, f_property, f_cleaning, f_pollutant, f_totalbilling, f_creatortime, f_creatoruserid, f_tenant_id) select f_id, f_receivableid, f_month, f_rent, f_water_rent, f_powerrate, f_property, f_cleaning, f_pollutant, f_totalbilling, f_creatortime, f_creatoruserid, f_tenant_id from ${dbName}.test_details where f_tenant_id = '0';

INSERT INTO test_position (f_id, f_applys, f_dep_name, f_station_name, f_arrival_date, f_drade, f_worknature, f_stationpay, f_add_number, f_education, f_gender, f_working_seniority, f_marriage, f_age, f_stationpays, f_duty, f_stationask, f_stationkey, f_creator_time, f_creator_userid, f_lastmodify_time, f_lastmodify_userid, f_tenant_id, f_flow_id, f_flow_task_id, f_inte_assistant) select f_id, f_applys, f_dep_name, f_station_name, f_arrival_date, f_drade, f_worknature, f_stationpay, f_add_number, f_education, f_gender, f_working_seniority, f_marriage, f_age, f_stationpays, f_duty, f_stationask, f_stationkey, f_creator_time, f_creator_userid, f_lastmodify_time, f_lastmodify_userid, f_tenant_id, f_flow_id, f_flow_task_id, f_inte_assistant from ${dbName}.test_position where f_tenant_id = '0';

INSERT INTO test_projects (f_id, f_flowid, f_projectname, f_projecttype, f_projectcode, f_projectfunding, f_depname, f_person, f_degree, f_creatortime, f_creatoruserid, f_lastmodifytime, f_lastmodifyuserid, billno, f_tenant_id, f_flow_task_id, f_flow_id) select f_id, f_flowid, f_projectname, f_projecttype, f_projectcode, f_projectfunding, f_depname, f_person, f_degree, f_creatortime, f_creatoruserid, f_lastmodifytime, f_lastmodifyuserid, billno, f_tenant_id, f_flow_task_id, f_flow_id from ${dbName}.test_projects where f_tenant_id = '0';

INSERT INTO test_purchase (f_id, f_purchase_number, f_sort_code, f_applys, f_dep_name, f_purchase, f_reasons, f_remarks, f_creatortime, f_creatoruserid, f_lastmodifytime, f_lastmodifyuserid, f_descz, f_sasa, f_asad, f_tenant_id, f_flow_id, f_flow_task_id, f_inte_assistant) select f_id, f_purchase_number, f_sort_code, f_applys, f_dep_name, f_purchase, f_reasons, f_remarks, f_creatortime, f_creatoruserid, f_lastmodifytime, f_lastmodifyuserid, f_descz, f_sasa, f_asad, f_tenant_id, f_flow_id, f_flow_task_id, f_inte_assistant from ${dbName}.test_purchase where f_tenant_id = '0';

INSERT INTO test_purchase_form (f_id, f_flowid, f_supplier_code, f_sortcode, f_buyer, f_depname, f_purchase_date, f_statuss, f_totals, f_supplier, f_phone, f_add_ress, f_creator_time, f_creatoruserid, f_lastmodifytime, f_lastmodifyuserid, f_tenant_id, f_flow_task_id, f_flow_id) select f_id, f_flowid, f_supplier_code, f_sortcode, f_buyer, f_depname, f_purchase_date, f_statuss, f_totals, f_supplier, f_phone, f_add_ress, f_creator_time, f_creatoruserid, f_lastmodifytime, f_lastmodifyuserid, f_tenant_id, f_flow_task_id, f_flow_id from ${dbName}.test_purchase_form where f_tenant_id = '0';

INSERT INTO test_purchase_form_order (f_id, f_purchase_id, f_product, f_product_name_2, f_product_code, f_product_category, f_specifications, f_unit, f_unitprice, f_discount, f_actualunit_price_name, f_numbers, f_creatortime, f_creatoruserid, f_tenant_id) select f_id, f_purchase_id, f_product, f_product_name_2, f_product_code, f_product_category, f_specifications, f_unit, f_unitprice, f_discount, f_actualunit_price_name, f_numbers, f_creatortime, f_creatoruserid, f_tenant_id from ${dbName}.test_purchase_form_order where f_tenant_id = '0';

INSERT INTO test_purchaseorder (f_id, f_purchaseid, f_product, f_product_name, f_product_code, f_product_category, f_specifications, f_unit, f_numbers, f_creatortime, f_creatoruserid, f_tenant_id) select f_id, f_purchaseid, f_product, f_product_name, f_product_code, f_product_category, f_specifications, f_unit, f_numbers, f_creatortime, f_creatoruserid, f_tenant_id from ${dbName}.test_purchaseorder where f_tenant_id = '0';

INSERT INTO test_receivable (f_id, f_building, f_room, f_company_name, f_userid, f_phone, f_ost, f_sort_code, f_enabledmark, f_creatortime, f_creatoruserid, f_lastmodifytime, f_lastmodifyuserid, f_tenant_id, f_version, f_flowtaskid, f_flow_id, f_flow_task_id, f_inte_assistant, f_flow_state) select f_id, f_building, f_room, f_company_name, f_userid, f_phone, f_ost, f_sort_code, f_enabledmark, f_creatortime, f_creatoruserid, f_lastmodifytime, f_lastmodifyuserid, f_tenant_id, f_version, f_flowtaskid, f_flow_id, f_flow_task_id, f_inte_assistant, f_flow_state from ${dbName}.test_receivable where f_tenant_id = '0';

INSERT INTO test_reimbursement (f_id, f_reimburse_ment, f_reimbursement_date_ap, f_userid, f_dep_name, f_totala_mount, f_reasons, f_remarks, f_creatortime, f_creatoruserid, f_lastmodify_time, f_lastmodify_userid, f_tenant_id) select f_id, f_reimburse_ment, f_reimbursement_date_ap, f_userid, f_dep_name, f_totala_mount, f_reasons, f_remarks, f_creatortime, f_creatoruserid, f_lastmodify_time, f_lastmodify_userid, f_tenant_id from ${dbName}.test_reimbursement where f_tenant_id = '0';

INSERT INTO test_subpackage (f_id, f_sort_code, f_applys, f_arrival_date, f_project_s, f_dep_name_a, f_contractor, f_signer, f_firstparty, f_contract, f_contract_number, f_contract_date, f_start_date_aa, f_enddate_qp, f_contract_money, f_remarks, f_fujian, f_invoiced, f_creatoruserid, f_creatortime, f_lastmodifytime, f_lastmodifyuserid, f_tenant_id, f_flowid, f_flow_task_id, f_flow_id) select f_id, f_sort_code, f_applys, f_arrival_date, f_project_s, f_dep_name_a, f_contractor, f_signer, f_firstparty, f_contract, f_contract_number, f_contract_date, f_start_date_aa, f_enddate_qp, f_contract_money, f_remarks, f_fujian, f_invoiced, f_creatoruserid, f_creatortime, f_lastmodifytime, f_lastmodifyuserid, f_tenant_id, f_flowid, f_flow_task_id, f_flow_id from ${dbName}.test_subpackage where f_tenant_id = '0';

INSERT INTO test_vehicleinfo (f_id, f_sortcode, f_numberplate, f_brand, f_model, f_type, f_colour, f_number, f_purchaseprice, f_purchasedate, f_subordinate, f_depname, f_enablemark, f_mileagetraveled, f_credentials, f_remarks, f_creatortime, f_creatoruserid, f_lastmodifytime, f_lastmodifyuserid, f_tenant_id) select f_id, f_sortcode, f_numberplate, f_brand, f_model, f_type, f_colour, f_number, f_purchaseprice, f_purchasedate, f_subordinate, f_depname, f_enablemark, f_mileagetraveled, f_credentials, f_remarks, f_creatortime, f_creatoruserid, f_lastmodifytime, f_lastmodifyuserid, f_tenant_id from ${dbName}.test_vehicleinfo where f_tenant_id = '0';

INSERT INTO test_warehousing (f_id, f_purchase_number, f_sort_code, f_applys, f_dep_name, f_purchase, f_creator_time, f_creator_userid, f_lastmodify_time, f_lastmodifyuserid, f_tenant_id) select f_id, f_purchase_number, f_sort_code, f_applys, f_dep_name, f_purchase, f_creator_time, f_creator_userid, f_lastmodify_time, f_lastmodifyuserid, f_tenant_id from ${dbName}.test_warehousing where f_tenant_id = '0';

INSERT INTO test_warehousingorder (f_id, f_purchaseid, f_product, f_product_name, f_product_code, f_product_category_bb, f_specifications, f_unit, f_actualunitprice, f_numbers, f_creator_time, f_creatoruserid, f_tenant_id) select f_id, f_purchaseid, f_product, f_product_name, f_product_code, f_product_category_bb, f_specifications, f_unit, f_actualunitprice, f_numbers, f_creator_time, f_creatoruserid, f_tenant_id from ${dbName}.test_warehousingorder where f_tenant_id = '0';

INSERT INTO undo_log (branch_id, xid, context, rollback_info, log_status, log_created, log_modified, ext, f_tenant_id) select branch_id, xid, context, rollback_info, log_status, log_created, log_modified, ext, f_tenant_id from ${dbName}.undo_log where f_tenant_id = '0';

INSERT INTO wform_applybanquet (f_id, f_flowid, f_flowtitle, f_flowurgent, f_billno, f_applyuser, f_position, f_applydate, f_banquetnum, f_banquetpeople, f_total, f_place, f_expectedcost, f_description, f_tenant_id, f_flow_id) select f_id, f_flowid, f_flowtitle, f_flowurgent, f_billno, f_applyuser, f_position, f_applydate, f_banquetnum, f_banquetpeople, f_total, f_place, f_expectedcost, f_description, f_tenant_id, f_flow_id from ${dbName}.wform_applybanquet where f_tenant_id = '0';

INSERT INTO wform_applydelivergoods (f_id, f_flowid, f_flowtitle, f_flowurgent, f_billno, f_customername, f_contacts, f_contactphone, f_customeraddres, f_goodsbelonged, f_invoicedate, f_freightcompany, f_deliverytype, f_rransportnum, f_freightcharges, f_cargoinsurance, f_description, f_invoicevalue, f_tenant_id, f_flow_id) select f_id, f_flowid, f_flowtitle, f_flowurgent, f_billno, f_customername, f_contacts, f_contactphone, f_customeraddres, f_goodsbelonged, f_invoicedate, f_freightcompany, f_deliverytype, f_rransportnum, f_freightcharges, f_cargoinsurance, f_description, f_invoicevalue, f_tenant_id, f_flow_id from ${dbName}.wform_applydelivergoods where f_tenant_id = '0';

INSERT INTO wform_applydelivergoodsentry (f_id, f_invoiceid, f_goodsname, f_specifications, f_unit, f_qty, f_price, f_amount, f_description, f_sortcode, f_tenant_id) select f_id, f_invoiceid, f_goodsname, f_specifications, f_unit, f_qty, f_price, f_amount, f_description, f_sortcode, f_tenant_id from ${dbName}.wform_applydelivergoodsentry where f_tenant_id = '0';

INSERT INTO wform_applymeeting (f_id, f_flowid, f_flowtitle, f_flowurgent, f_billno, f_applyuser, f_position, f_conferencename, f_conferencetheme, f_conferencetype, f_estimatepeople, f_conferenceroom, f_administrator, f_lookpeople, f_memo, f_attendees, f_applymaterial, f_estimatedamount, f_otherattendee, f_startdate, f_enddate, f_filejson, f_describe, f_tenant_id, f_flow_id) select f_id, f_flowid, f_flowtitle, f_flowurgent, f_billno, f_applyuser, f_position, f_conferencename, f_conferencetheme, f_conferencetype, f_estimatepeople, f_conferenceroom, f_administrator, f_lookpeople, f_memo, f_attendees, f_applymaterial, f_estimatedamount, f_otherattendee, f_startdate, f_enddate, f_filejson, f_describe, f_tenant_id, f_flow_id from ${dbName}.wform_applymeeting where f_tenant_id = '0';

INSERT INTO wform_archivalborrow (f_id, f_flowid, f_flowtitle, f_flowurgent, f_billno, f_applyuser, f_borrowingdepartment, f_archivesname, f_archivalattributes, f_borrowmode, f_applyreason, f_archivesid, f_borrowingdate, f_returndate, f_tenant_id, f_flow_id) select f_id, f_flowid, f_flowtitle, f_flowurgent, f_billno, f_applyuser, f_borrowingdepartment, f_archivesname, f_archivalattributes, f_borrowmode, f_applyreason, f_archivesid, f_borrowingdate, f_returndate, f_tenant_id, f_flow_id from ${dbName}.wform_archivalborrow where f_tenant_id = '0';

INSERT INTO wform_articleswarehous (f_id, f_flowid, f_flowtitle, f_flowurgent, f_billno, f_applyuser, f_department, f_articles, f_classification, f_articlesid, f_company, f_estimatepeople, f_applyreasons, f_applydate, f_tenant_id, f_flow_id) select f_id, f_flowid, f_flowtitle, f_flowurgent, f_billno, f_applyuser, f_department, f_articles, f_classification, f_articlesid, f_company, f_estimatepeople, f_applyreasons, f_applydate, f_tenant_id, f_flow_id from ${dbName}.wform_articleswarehous where f_tenant_id = '0';

INSERT INTO wform_batchpack (f_id, f_flowid, f_flowtitle, f_flowurgent, f_billno, f_productname, f_production, f_compactor, f_compactordate, f_standard, f_warehousno, f_productionquty, f_operationdate, f_regulations, f_packing, f_description, f_tenant_id, f_flow_id) select f_id, f_flowid, f_flowtitle, f_flowurgent, f_billno, f_productname, f_production, f_compactor, f_compactordate, f_standard, f_warehousno, f_productionquty, f_operationdate, f_regulations, f_packing, f_description, f_tenant_id, f_flow_id from ${dbName}.wform_batchpack where f_tenant_id = '0';

INSERT INTO wform_batchtable (f_id, f_flowid, f_flowtitle, f_flowurgent, f_billno, f_filetitle, f_draftedperson, f_fillnum, f_sendunit, f_typing, f_writingdate, f_sharenum, f_filejson, f_description, f_tenant_id, f_flow_id) select f_id, f_flowid, f_flowtitle, f_flowurgent, f_billno, f_filetitle, f_draftedperson, f_fillnum, f_sendunit, f_typing, f_writingdate, f_sharenum, f_filejson, f_description, f_tenant_id, f_flow_id from ${dbName}.wform_batchtable where f_tenant_id = '0';

INSERT INTO wform_conbilling (f_id, f_flowid, f_flowtitle, f_flowurgent, f_billno, f_drawer, f_billdate, f_companyname, f_conname, f_bank, f_amount, f_billamount, f_taxid, f_invoiceid, f_invoaddress, f_payamount, f_filejson, f_description, f_tenant_id, f_flow_id) select f_id, f_flowid, f_flowtitle, f_flowurgent, f_billno, f_drawer, f_billdate, f_companyname, f_conname, f_bank, f_amount, f_billamount, f_taxid, f_invoiceid, f_invoaddress, f_payamount, f_filejson, f_description, f_tenant_id, f_flow_id from ${dbName}.wform_conbilling where f_tenant_id = '0';

INSERT INTO wform_contractapproval (f_id, f_flowid, f_flowtitle, f_flowurgent, f_billno, f_firstpartyunit, f_secondpartyunit, f_firstpartyperson, f_secondpartyperson, f_firstpartycontact, f_secondpartycontact, f_contractname, f_contractclass, f_contracttype, f_contractid, f_businessperson, f_incomeamount, f_inputperson, f_filejson, f_primarycoverage, f_description, f_signingdate, f_startdate, f_enddate, f_tenant_id, f_flow_id) select f_id, f_flowid, f_flowtitle, f_flowurgent, f_billno, f_firstpartyunit, f_secondpartyunit, f_firstpartyperson, f_secondpartyperson, f_firstpartycontact, f_secondpartycontact, f_contractname, f_contractclass, f_contracttype, f_contractid, f_businessperson, f_incomeamount, f_inputperson, f_filejson, f_primarycoverage, f_description, f_signingdate, f_startdate, f_enddate, f_tenant_id, f_flow_id from ${dbName}.wform_contractapproval where f_tenant_id = '0';

INSERT INTO wform_contractapprovalsheet (f_id, f_flowid, f_flowtitle, f_flowurgent, f_billno, f_applyuser, f_applydate, f_contractid, f_contractnum, f_firstparty, f_secondparty, f_contractname, f_contracttype, f_personcharge, f_leaddepartment, f_signarea, f_incomeamount, f_totalexpenditure, f_contractperiod, f_paymentmethod, f_budgetaryapproval, f_startcontractdate, f_endcontractdate, f_filejson, f_contractcontent, f_tenant_id, f_flow_id) select f_id, f_flowid, f_flowtitle, f_flowurgent, f_billno, f_applyuser, f_applydate, f_contractid, f_contractnum, f_firstparty, f_secondparty, f_contractname, f_contracttype, f_personcharge, f_leaddepartment, f_signarea, f_incomeamount, f_totalexpenditure, f_contractperiod, f_paymentmethod, f_budgetaryapproval, f_startcontractdate, f_endcontractdate, f_filejson, f_contractcontent, f_tenant_id, f_flow_id from ${dbName}.wform_contractapprovalsheet where f_tenant_id = '0';

INSERT INTO wform_debitbill (f_id, f_flowid, f_flowtitle, f_flowurgent, f_billno, f_departmental, f_applydate, f_staffname, f_staffpost, f_staffid, f_loanmode, f_amountdebit, f_transferaccount, f_repaymentbill, f_teachingdate, f_paymentmethod, f_reason, f_tenant_id, f_flow_id) select f_id, f_flowid, f_flowtitle, f_flowurgent, f_billno, f_departmental, f_applydate, f_staffname, f_staffpost, f_staffid, f_loanmode, f_amountdebit, f_transferaccount, f_repaymentbill, f_teachingdate, f_paymentmethod, f_reason, f_tenant_id, f_flow_id from ${dbName}.wform_debitbill where f_tenant_id = '0';

INSERT INTO wform_documentapproval (f_id, f_flowid, f_flowtitle, f_flowurgent, f_billno, f_filename, f_draftedperson, f_serviceunit, f_fillpreparation, f_fillnum, f_receiptdate, f_filejson, f_modifyopinion, f_tenant_id, f_flow_id) select f_id, f_flowid, f_flowtitle, f_flowurgent, f_billno, f_filename, f_draftedperson, f_serviceunit, f_fillpreparation, f_fillnum, f_receiptdate, f_filejson, f_modifyopinion, f_tenant_id, f_flow_id from ${dbName}.wform_documentapproval where f_tenant_id = '0';

INSERT INTO wform_documentsigning (f_id, f_flowid, f_flowtitle, f_flowurgent, f_billno, f_filename, f_fillnum, f_draftedperson, f_reader, f_fillpreparation, f_checkdate, f_publicationdate, f_filejson, f_documentcontent, f_advicecolumn, f_tenant_id, f_flow_id) select f_id, f_flowid, f_flowtitle, f_flowurgent, f_billno, f_filename, f_fillnum, f_draftedperson, f_reader, f_fillpreparation, f_checkdate, f_publicationdate, f_filejson, f_documentcontent, f_advicecolumn, f_tenant_id, f_flow_id from ${dbName}.wform_documentsigning where f_tenant_id = '0';

INSERT INTO wform_expenseexpenditure (f_id, f_flowid, f_flowtitle, f_flowurgent, f_billno, f_applyuser, f_department, f_applydate, f_contractnum, f_noncontract, f_accountopeningbank, f_bankaccount, f_openaccount, f_total, f_paymentmethod, f_amountpayment, f_description, f_tenant_id, f_flow_id) select f_id, f_flowid, f_flowtitle, f_flowurgent, f_billno, f_applyuser, f_department, f_applydate, f_contractnum, f_noncontract, f_accountopeningbank, f_bankaccount, f_openaccount, f_total, f_paymentmethod, f_amountpayment, f_description, f_tenant_id, f_flow_id from ${dbName}.wform_expenseexpenditure where f_tenant_id = '0';

INSERT INTO wform_finishedproduct (f_id, f_flowid, f_flowtitle, f_flowurgent, f_billno, f_warehousename, f_warehouse, f_description, f_reservoirdate, f_tenant_id, f_flow_id) select f_id, f_flowid, f_flowtitle, f_flowurgent, f_billno, f_warehousename, f_warehouse, f_description, f_reservoirdate, f_tenant_id, f_flow_id from ${dbName}.wform_finishedproduct where f_tenant_id = '0';

INSERT INTO wform_finishedproductentry (f_id, f_warehouseid, f_goodsname, f_specifications, f_unit, f_qty, f_price, f_amount, f_description, f_sortcode, f_tenant_id) select f_id, f_warehouseid, f_goodsname, f_specifications, f_unit, f_qty, f_price, f_amount, f_description, f_sortcode, f_tenant_id from ${dbName}.wform_finishedproductentry where f_tenant_id = '0';

INSERT INTO wform_incomerecognition (f_id, f_flowid, f_flowtitle, f_flowurgent, f_billno, f_settlementmonth, f_customername, f_contractnum, f_totalamount, f_moneybank, f_actualamount, f_contactname, f_contacphone, f_contactqq, f_unpaidamount, f_amountpaid, f_description, f_paymentdate, f_tenant_id, f_flow_id) select f_id, f_flowid, f_flowtitle, f_flowurgent, f_billno, f_settlementmonth, f_customername, f_contractnum, f_totalamount, f_moneybank, f_actualamount, f_contactname, f_contacphone, f_contactqq, f_unpaidamount, f_amountpaid, f_description, f_paymentdate, f_tenant_id, f_flow_id from ${dbName}.wform_incomerecognition where f_tenant_id = '0';

INSERT INTO wform_leaveapply (f_id, f_flowid, f_flowtitle, f_flowurgent, f_billno, f_applyuser, f_applydept, f_applypost, f_leavetype, f_leavereason, f_leavedaycount, f_leavehour, f_filejson, f_description, f_applydate, f_leavestarttime, f_leaveendtime, f_tenant_id) select f_id, f_flowid, f_flowtitle, f_flowurgent, f_billno, f_applyuser, f_applydept, f_applypost, f_leavetype, f_leavereason, f_leavedaycount, f_leavehour, f_filejson, f_description, f_applydate, f_leavestarttime, f_leaveendtime, f_tenant_id from ${dbName}.wform_leaveapply where f_tenant_id = '0';

INSERT INTO wform_letterservice (f_id, f_flowid, f_flowtitle, f_flowurgent, f_billno, f_hostunit, f_title, f_issuednum, f_writingdate, f_sharenum, f_maindelivery, f_copy, f_filejson, f_tenant_id, f_flow_id) select f_id, f_flowid, f_flowtitle, f_flowurgent, f_billno, f_hostunit, f_title, f_issuednum, f_writingdate, f_sharenum, f_maindelivery, f_copy, f_filejson, f_tenant_id, f_flow_id from ${dbName}.wform_letterservice where f_tenant_id = '0';

INSERT INTO wform_materialrequisition (f_id, f_flowid, f_flowtitle, f_flowurgent, f_billno, f_leadpeople, f_leaddepartment, f_leaddate, f_warehouse, f_description, f_tenant_id, f_flow_id) select f_id, f_flowid, f_flowtitle, f_flowurgent, f_billno, f_leadpeople, f_leaddepartment, f_leaddate, f_warehouse, f_description, f_tenant_id, f_flow_id from ${dbName}.wform_materialrequisition where f_tenant_id = '0';

INSERT INTO wform_materialrequisitionentry (f_id, f_leadeid, f_goodsname, f_specifications, f_unit, f_materialdemand, f_proportioning, f_price, f_amount, f_description, f_sortcode, f_tenant_id) select f_id, f_leadeid, f_goodsname, f_specifications, f_unit, f_materialdemand, f_proportioning, f_price, f_amount, f_description, f_sortcode, f_tenant_id from ${dbName}.wform_materialrequisitionentry where f_tenant_id = '0';

INSERT INTO wform_monthlyreport (f_id, f_flowid, f_flowtitle, f_flowurgent, f_billno, f_applyuser, f_applydate, f_applydept, f_applypost, f_planendtime, f_overalevaluat, f_npworkmatter, f_npfinishtime, f_nfinishmethod, f_filejson, f_tenant_id, f_flow_id) select f_id, f_flowid, f_flowtitle, f_flowurgent, f_billno, f_applyuser, f_applydate, f_applydept, f_applypost, f_planendtime, f_overalevaluat, f_npworkmatter, f_npfinishtime, f_nfinishmethod, f_filejson, f_tenant_id, f_flow_id from ${dbName}.wform_monthlyreport where f_tenant_id = '0';

INSERT INTO wform_officesupplies (f_id, f_flowid, f_flowtitle, f_flowurgent, f_billno, f_applyuser, f_department, f_usestock, f_classification, f_articlesname, f_articlesnum, f_articlesid, f_applyreasons, f_applydate, f_tenant_id, f_flow_id) select f_id, f_flowid, f_flowtitle, f_flowurgent, f_billno, f_applyuser, f_department, f_usestock, f_classification, f_articlesname, f_articlesnum, f_articlesid, f_applyreasons, f_applydate, f_tenant_id, f_flow_id from ${dbName}.wform_officesupplies where f_tenant_id = '0';

INSERT INTO wform_outboundorder (f_id, f_flowid, f_flowtitle, f_flowurgent, f_billno, f_customername, f_warehouse, f_outstorage, f_businesspeople, f_businesstype, f_outbounddate, f_description, f_tenant_id, f_flow_id) select f_id, f_flowid, f_flowtitle, f_flowurgent, f_billno, f_customername, f_warehouse, f_outstorage, f_businesspeople, f_businesstype, f_outbounddate, f_description, f_tenant_id, f_flow_id from ${dbName}.wform_outboundorder where f_tenant_id = '0';

INSERT INTO wform_outboundorderentry (f_id, f_outboundid, f_goodsname, f_specifications, f_unit, f_qty, f_price, f_amount, f_description, f_sortcode, f_tenant_id) select f_id, f_outboundid, f_goodsname, f_specifications, f_unit, f_qty, f_price, f_amount, f_description, f_sortcode, f_tenant_id from ${dbName}.wform_outboundorderentry where f_tenant_id = '0';

INSERT INTO wform_outgoingapply (f_id, f_flowid, f_flowtitle, f_flowurgent, f_billno, f_applyuser, f_department, f_applydate, f_outgoingtotle, f_starttime, f_endtime, f_destination, f_filejson, f_outgoingcause, f_tenant_id, f_flow_id) select f_id, f_flowid, f_flowtitle, f_flowurgent, f_billno, f_applyuser, f_department, f_applydate, f_outgoingtotle, f_starttime, f_endtime, f_destination, f_filejson, f_outgoingcause, f_tenant_id, f_flow_id from ${dbName}.wform_outgoingapply where f_tenant_id = '0';

INSERT INTO wform_paydistribution (f_id, f_flowid, f_flowtitle, f_flowurgent, f_billno, f_month, f_issuingunit, f_department, f_position, f_basesalary, f_actualattendance, f_allowance, f_incometax, f_insurance, f_performance, f_overtimepay, f_grosspay, f_payroll, f_description, f_tenant_id, f_flow_id) select f_id, f_flowid, f_flowtitle, f_flowurgent, f_billno, f_month, f_issuingunit, f_department, f_position, f_basesalary, f_actualattendance, f_allowance, f_incometax, f_insurance, f_performance, f_overtimepay, f_grosspay, f_payroll, f_description, f_tenant_id, f_flow_id from ${dbName}.wform_paydistribution where f_tenant_id = '0';

INSERT INTO wform_paymentapply (f_id, f_flowid, f_flowtitle, f_flowurgent, f_billno, f_applyuser, f_departmental, f_purposename, f_projectcategory, f_projectleader, f_openingbank, f_beneficiaryaccount, f_receivablecontact, f_paymentunit, f_applyamount, f_settlementmethod, f_paymenttype, f_amountpaid, f_description, f_applydate, f_tenant_id, f_flow_id) select f_id, f_flowid, f_flowtitle, f_flowurgent, f_billno, f_applyuser, f_departmental, f_purposename, f_projectcategory, f_projectleader, f_openingbank, f_beneficiaryaccount, f_receivablecontact, f_paymentunit, f_applyamount, f_settlementmethod, f_paymenttype, f_amountpaid, f_description, f_applydate, f_tenant_id, f_flow_id from ${dbName}.wform_paymentapply where f_tenant_id = '0';

INSERT INTO wform_postbatchtab (f_id, f_flowid, f_flowtitle, f_flowurgent, f_billno, f_filetitle, f_draftedperson, f_sendunit, f_writingnum, f_writingdate, f_sharenum, f_filejson, f_description, f_tenant_id, f_flow_id) select f_id, f_flowid, f_flowtitle, f_flowurgent, f_billno, f_filetitle, f_draftedperson, f_sendunit, f_writingnum, f_writingdate, f_sharenum, f_filejson, f_description, f_tenant_id, f_flow_id from ${dbName}.wform_postbatchtab where f_tenant_id = '0';

INSERT INTO wform_procurementmaterial (f_id, f_flowid, f_flowtitle, f_flowurgent, f_billno, f_applyuser, f_departmental, f_applydate, f_purchaseunit, f_deliverymode, f_deliveryaddress, f_paymentmethod, f_paymentmoney, f_filejson, f_reason, f_tenant_id, f_flow_id) select f_id, f_flowid, f_flowtitle, f_flowurgent, f_billno, f_applyuser, f_departmental, f_applydate, f_purchaseunit, f_deliverymode, f_deliveryaddress, f_paymentmethod, f_paymentmoney, f_filejson, f_reason, f_tenant_id, f_flow_id from ${dbName}.wform_procurementmaterial where f_tenant_id = '0';

INSERT INTO wform_procurementmaterialentry (f_id, f_procurementid, f_goodsname, f_specifications, f_unit, f_qty, f_price, f_amount, f_description, f_sortcode, f_tenant_id) select f_id, f_procurementid, f_goodsname, f_specifications, f_unit, f_qty, f_price, f_amount, f_description, f_sortcode, f_tenant_id from ${dbName}.wform_procurementmaterialentry where f_tenant_id = '0';

INSERT INTO wform_purchaselist (f_id, f_flowid, f_flowtitle, f_flowurgent, f_billno, f_applyuser, f_departmental, f_vendorname, f_buyer, f_purchasedate, f_warehouse, f_telephone, f_paymentmethod, f_paymentmoney, f_filejson, f_reason, f_tenant_id, f_flow_id) select f_id, f_flowid, f_flowtitle, f_flowurgent, f_billno, f_applyuser, f_departmental, f_vendorname, f_buyer, f_purchasedate, f_warehouse, f_telephone, f_paymentmethod, f_paymentmoney, f_filejson, f_reason, f_tenant_id, f_flow_id from ${dbName}.wform_purchaselist where f_tenant_id = '0';

INSERT INTO wform_purchaselistentry (f_id, f_purchaseid, f_goodsname, f_specifications, f_unit, f_qty, f_price, f_amount, f_description, f_sortcode, f_tenant_id) select f_id, f_purchaseid, f_goodsname, f_specifications, f_unit, f_qty, f_price, f_amount, f_description, f_sortcode, f_tenant_id from ${dbName}.wform_purchaselistentry where f_tenant_id = '0';

INSERT INTO wform_quotationapproval (f_id, f_flowid, f_flowtitle, f_flowurgent, f_billno, f_writer, f_writedate, f_customername, f_quotationtype, f_partnername, f_standardfile, f_custsituation, f_filejson, f_type, f_tenant_id, f_flow_id) select f_id, f_flowid, f_flowtitle, f_flowurgent, f_billno, f_writer, f_writedate, f_customername, f_quotationtype, f_partnername, f_standardfile, f_custsituation, f_filejson, f_type, f_tenant_id, f_flow_id from ${dbName}.wform_quotationapproval where f_tenant_id = '0';

INSERT INTO wform_receiptprocessing (f_id, f_flowid, f_flowtitle, f_flowurgent, f_billno, f_filetitle, f_communicationunit, f_letternum, f_receiptdate, f_filejson, f_tenant_id, f_flow_id) select f_id, f_flowid, f_flowtitle, f_flowurgent, f_billno, f_filetitle, f_communicationunit, f_letternum, f_receiptdate, f_filejson, f_tenant_id, f_flow_id from ${dbName}.wform_receiptprocessing where f_tenant_id = '0';

INSERT INTO wform_receiptsign (f_id, f_flowid, f_flowtitle, f_flowurgent, f_billno, f_receipttitle, f_department, f_collector, f_filejson, f_receiptpaper, f_receiptdate, f_tenant_id, f_flow_id) select f_id, f_flowid, f_flowtitle, f_flowurgent, f_billno, f_receipttitle, f_department, f_collector, f_filejson, f_receiptpaper, f_receiptdate, f_tenant_id, f_flow_id from ${dbName}.wform_receiptsign where f_tenant_id = '0';

INSERT INTO wform_rewardpunishment (f_id, f_flowid, f_flowtitle, f_flowurgent, f_billno, f_fullname, f_fillfromdate, f_department, f_position, f_rewardpun, f_reason, f_tenant_id, f_flow_id) select f_id, f_flowid, f_flowtitle, f_flowurgent, f_billno, f_fullname, f_fillfromdate, f_department, f_position, f_rewardpun, f_reason, f_tenant_id, f_flow_id from ${dbName}.wform_rewardpunishment where f_tenant_id = '0';

INSERT INTO wform_salesorder (f_id, f_flowid, f_flowtitle, f_flowurgent, f_billno, f_salesman, f_customername, f_contacts, f_contactphone, f_customeraddres, f_ticketnum, f_invoicetype, f_paymentmethod, f_paymentmoney, f_salesdate, f_filejson, f_description, f_ticketdate, f_tenant_id) select f_id, f_flowid, f_flowtitle, f_flowurgent, f_billno, f_salesman, f_customername, f_contacts, f_contactphone, f_customeraddres, f_ticketnum, f_invoicetype, f_paymentmethod, f_paymentmoney, f_salesdate, f_filejson, f_description, f_ticketdate, f_tenant_id from ${dbName}.wform_salesorder where f_tenant_id = '0';

INSERT INTO wform_salesorderentry (f_id, f_salesorderid, f_goodsname, f_specifications, f_unit, f_qty, f_price, f_amount, f_description, f_sortcode, f_tenant_id) select f_id, f_salesorderid, f_goodsname, f_specifications, f_unit, f_qty, f_price, f_amount, f_description, f_sortcode, f_tenant_id from ${dbName}.wform_salesorderentry where f_tenant_id = '0';

INSERT INTO wform_salessupport (f_id, f_flowid, f_flowtitle, f_flowurgent, f_billno, f_applyuser, f_applydate, f_applydept, f_customer, f_project, f_psalesupinfo, f_startdate, f_enddate, f_psalesupdays, f_psalepredays, f_consulmanager, f_psalsupconsul, f_filejson, f_salsupconclu, f_consultresult, f_ievaluation, f_conclusion, f_tenant_id, f_flow_id) select f_id, f_flowid, f_flowtitle, f_flowurgent, f_billno, f_applyuser, f_applydate, f_applydept, f_customer, f_project, f_psalesupinfo, f_startdate, f_enddate, f_psalesupdays, f_psalepredays, f_consulmanager, f_psalsupconsul, f_filejson, f_salsupconclu, f_consultresult, f_ievaluation, f_conclusion, f_tenant_id, f_flow_id from ${dbName}.wform_salessupport where f_tenant_id = '0';

INSERT INTO wform_staffovertime (f_id, f_flowid, f_flowtitle, f_flowurgent, f_billno, f_applyuser, f_department, f_applydate, f_totletime, f_starttime, f_endtime, f_category, f_cause, f_tenant_id, f_flow_id) select f_id, f_flowid, f_flowtitle, f_flowurgent, f_billno, f_applyuser, f_department, f_applydate, f_totletime, f_starttime, f_endtime, f_category, f_cause, f_tenant_id, f_flow_id from ${dbName}.wform_staffovertime where f_tenant_id = '0';

INSERT INTO wform_supplementcard (f_id, f_flowid, f_flowtitle, f_flowurgent, f_billno, f_fullname, f_department, f_position, f_witness, f_supplementnum, f_description, f_applydate, f_starttime, f_endtime, f_tenant_id, f_flow_id) select f_id, f_flowid, f_flowtitle, f_flowurgent, f_billno, f_fullname, f_department, f_position, f_witness, f_supplementnum, f_description, f_applydate, f_starttime, f_endtime, f_tenant_id, f_flow_id from ${dbName}.wform_supplementcard where f_tenant_id = '0';

INSERT INTO wform_travelapply (f_id, f_flowid, f_flowtitle, f_flowurgent, f_billno, f_travelman, f_applydate, f_departmental, f_position, f_startdate, f_enddate, f_startplace, f_destination, f_prepaidtravel, f_description, f_tenant_id, f_flow_id) select f_id, f_flowid, f_flowtitle, f_flowurgent, f_billno, f_travelman, f_applydate, f_departmental, f_position, f_startdate, f_enddate, f_startplace, f_destination, f_prepaidtravel, f_description, f_tenant_id, f_flow_id from ${dbName}.wform_travelapply where f_tenant_id = '0';

INSERT INTO wform_travelreimbursement (f_id, f_flowid, f_flowtitle, f_flowurgent, f_billno, f_applyuser, f_departmental, f_billsnum, f_businessmission, f_setoutdate, f_returndate, f_destination, f_planeticket, f_fare, f_getaccommodation, f_travelallowance, f_other, f_total, f_reimbursementamount, f_loanamount, f_sumofmoney, f_traveleruser, f_vehiclemileage, f_roadfee, f_parkingrate, f_mealallowance, f_breakdownfee, f_reimbursementid, f_railtransit, f_applydate, f_versions, f_flowtaskid, f_tenant_id, f_flow_id) select f_id, f_flowid, f_flowtitle, f_flowurgent, f_billno, f_applyuser, f_departmental, f_billsnum, f_businessmission, f_setoutdate, f_returndate, f_destination, f_planeticket, f_fare, f_getaccommodation, f_travelallowance, f_other, f_total, f_reimbursementamount, f_loanamount, f_sumofmoney, f_traveleruser, f_vehiclemileage, f_roadfee, f_parkingrate, f_mealallowance, f_breakdownfee, f_reimbursementid, f_railtransit, f_applydate, f_versions, f_flowtaskid, f_tenant_id, f_flow_id from ${dbName}.wform_travelreimbursement where f_tenant_id = '0';

INSERT INTO wform_vehicleapply (f_id, f_flowid, f_flowtitle, f_flowurgent, f_billno, f_carman, f_department, f_platenum, f_destination, f_roadfee, f_kilometrenum, f_entourage, f_description, f_startdate, f_enddate, f_tenant_id, f_flow_id) select f_id, f_flowid, f_flowtitle, f_flowurgent, f_billno, f_carman, f_department, f_platenum, f_destination, f_roadfee, f_kilometrenum, f_entourage, f_description, f_startdate, f_enddate, f_tenant_id, f_flow_id from ${dbName}.wform_vehicleapply where f_tenant_id = '0';

INSERT INTO wform_violationhandling (f_id, f_flowid, f_flowtitle, f_flowurgent, f_billno, f_platenum, f_driver, f_leadingofficial, f_violationsite, f_violationbehavior, f_deduction, f_amountmoney, f_description, f_noticedate, f_peccancydate, f_limitdate, f_tenant_id, f_flow_id) select f_id, f_flowid, f_flowtitle, f_flowurgent, f_billno, f_platenum, f_driver, f_leadingofficial, f_violationsite, f_violationbehavior, f_deduction, f_amountmoney, f_description, f_noticedate, f_peccancydate, f_limitdate, f_tenant_id, f_flow_id from ${dbName}.wform_violationhandling where f_tenant_id = '0';

INSERT INTO wform_warehousereceipt (f_id, f_flowid, f_flowtitle, f_flowurgent, f_billno, f_suppliername, f_contactphone, f_warehouscategory, f_warehouse, f_warehousespeople, f_deliveryno, f_warehouseno, f_warehousdate, f_tenant_id, f_flow_id) select f_id, f_flowid, f_flowtitle, f_flowurgent, f_billno, f_suppliername, f_contactphone, f_warehouscategory, f_warehouse, f_warehousespeople, f_deliveryno, f_warehouseno, f_warehousdate, f_tenant_id, f_flow_id from ${dbName}.wform_warehousereceipt where f_tenant_id = '0';

INSERT INTO wform_warehousereceiptentry (f_id, f_warehouseid, f_goodsname, f_specifications, f_unit, f_qty, f_price, f_amount, f_description, f_sortcode, f_tenant_id) select f_id, f_warehouseid, f_goodsname, f_specifications, f_unit, f_qty, f_price, f_amount, f_description, f_sortcode, f_tenant_id from ${dbName}.wform_warehousereceiptentry where f_tenant_id = '0';

INSERT INTO wform_workcontactsheet (f_id, f_flowid, f_flowtitle, f_flowurgent, f_billno, f_drawpeople, f_issuingdepartment, f_servicedepartment, f_recipients, f_coordination, f_filejson, f_todate, f_collectiondate, f_tenant_id, f_flow_id) select f_id, f_flowid, f_flowtitle, f_flowurgent, f_billno, f_drawpeople, f_issuingdepartment, f_servicedepartment, f_recipients, f_coordination, f_filejson, f_todate, f_collectiondate, f_tenant_id, f_flow_id from ${dbName}.wform_workcontactsheet where f_tenant_id = '0';

INSERT INTO wform_zjf_wikxqi (userselectfield101, f_id, f_tenant_id) select userselectfield101, f_id, f_tenant_id from ${dbName}.wform_zjf_wikxqi where f_tenant_id = '0';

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

