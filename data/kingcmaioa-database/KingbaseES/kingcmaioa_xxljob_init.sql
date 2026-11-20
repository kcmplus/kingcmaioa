CREATE TABLE base_handlername (
  f_id VARCHAR(50) NOT NULL, 
  f_handlername VARCHAR(50), 
  f_executor VARCHAR(50),
   PRIMARY KEY (f_id)
);
COMMENT ON COLUMN base_handlername.f_id IS '主键';
COMMENT ON COLUMN base_handlername.f_handlername IS '任务名称';
COMMENT ON COLUMN base_handlername.f_executor IS '执行器名称';

CREATE TABLE base_timetask (
  f_id VARCHAR(50) NOT NULL, 
  f_encode VARCHAR(50), 
  f_fullname VARCHAR(100), 
  f_executetype VARCHAR(50), 
  f_executecontent TEXT, 
  f_executecyclejson TEXT, 
  f_lastruntime TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_nextruntime TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_runcount INTEGER, 
  f_description TEXT, 
  f_sortcode BIGINT, 
  f_enabledmark INTEGER, 
  f_creatortime TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_creatoruserid VARCHAR(50), 
  f_lastmodifytime TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_lastmodifyuserid VARCHAR(50), 
  f_deletemark INTEGER, 
  f_deletetime TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_deleteuserid VARCHAR(50), 
  f_executorname VARCHAR(50), 
  f_tenantid VARCHAR(50),
   PRIMARY KEY (f_id)
);
COMMENT ON TABLE base_timetask IS '定时任务';
COMMENT ON COLUMN base_timetask.f_id IS '自然主键';
COMMENT ON COLUMN base_timetask.f_encode IS '任务编码';
COMMENT ON COLUMN base_timetask.f_fullname IS '任务名称';
COMMENT ON COLUMN base_timetask.f_executetype IS '执行类型';
COMMENT ON COLUMN base_timetask.f_executecontent IS '执行内容';
COMMENT ON COLUMN base_timetask.f_executecyclejson IS '执行周期';
COMMENT ON COLUMN base_timetask.f_lastruntime IS '最后运行时间';
COMMENT ON COLUMN base_timetask.f_nextruntime IS '下次运行时间';
COMMENT ON COLUMN base_timetask.f_runcount IS '运行次数';
COMMENT ON COLUMN base_timetask.f_description IS '描述';
COMMENT ON COLUMN base_timetask.f_sortcode IS '排序';
COMMENT ON COLUMN base_timetask.f_enabledmark IS '有效标志';
COMMENT ON COLUMN base_timetask.f_creatortime IS '创建时间';
COMMENT ON COLUMN base_timetask.f_creatoruserid IS '创建用户';
COMMENT ON COLUMN base_timetask.f_lastmodifytime IS '修改时间';
COMMENT ON COLUMN base_timetask.f_lastmodifyuserid IS '修改用户';
COMMENT ON COLUMN base_timetask.f_deletemark IS '删除标志';
COMMENT ON COLUMN base_timetask.f_deletetime IS '删除时间';
COMMENT ON COLUMN base_timetask.f_deleteuserid IS '删除用户';
COMMENT ON COLUMN base_timetask.f_executorname IS '执行器名称';
COMMENT ON COLUMN base_timetask.f_tenantid IS '租户id';

CREATE TABLE base_timetasklog (
  f_id VARCHAR(50) NOT NULL, 
  f_taskid VARCHAR(50), 
  f_runtime TIMESTAMP(0) WITHOUT TIME ZONE, 
  f_runresult INTEGER, 
  f_description TEXT,
   PRIMARY KEY (f_id)
);
COMMENT ON TABLE base_timetasklog IS '定时任务记录';
COMMENT ON COLUMN base_timetasklog.f_id IS '自然主键';
COMMENT ON COLUMN base_timetasklog.f_taskid IS '定时任务主键';
COMMENT ON COLUMN base_timetasklog.f_runtime IS '执行时间';
COMMENT ON COLUMN base_timetasklog.f_runresult IS '执行结果';
COMMENT ON COLUMN base_timetasklog.f_description IS '执行说明';

CREATE TABLE xxl_job_group (
  id VARCHAR(50) NOT NULL, 
  app_name VARCHAR(64) NOT NULL, 
  title VARCHAR(64) NOT NULL, 
  address_type SMALLINT DEFAULT 0 NOT NULL, 
  address_list TEXT, 
  update_time TIMESTAMP(0) WITHOUT TIME ZONE,
   PRIMARY KEY (id)
);
COMMENT ON COLUMN xxl_job_group.app_name IS '执行器AppName';
COMMENT ON COLUMN xxl_job_group.title IS '执行器名称';
COMMENT ON COLUMN xxl_job_group.address_type IS '执行器地址类型：0=自动注册、1=手动录入';
COMMENT ON COLUMN xxl_job_group.address_list IS '执行器地址列表，多地址逗号分隔';

CREATE TABLE xxl_job_info (
  id VARCHAR(50) NOT NULL, 
  job_group VARCHAR(50) NOT NULL, 
  job_desc VARCHAR(255) NOT NULL, 
  add_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  update_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  author VARCHAR(64), 
  alarm_email VARCHAR(255), 
  schedule_type VARCHAR(50) DEFAULT 'NONE' NOT NULL, 
  schedule_conf VARCHAR(128), 
  misfire_strategy VARCHAR(50) DEFAULT 'DO_NOTHING' NOT NULL, 
  executor_route_strategy VARCHAR(50), 
  executor_handler VARCHAR(255), 
  executor_param TEXT, 
  executor_block_strategy VARCHAR(50), 
  executor_timeout INTEGER DEFAULT 0 NOT NULL, 
  executor_fail_retry_count INTEGER DEFAULT 0 NOT NULL, 
  glue_type VARCHAR(50) NOT NULL, 
  glue_source TEXT, 
  glue_remark VARCHAR(128), 
  glue_updatetime TIMESTAMP(0) WITHOUT TIME ZONE, 
  child_jobid VARCHAR(255), 
  trigger_status SMALLINT DEFAULT 0 NOT NULL, 
  trigger_last_time BIGINT DEFAULT 0 NOT NULL, 
  trigger_next_time BIGINT DEFAULT 0 NOT NULL, 
  tenantid VARCHAR(50), 
  taskid VARCHAR(50),
   PRIMARY KEY (id)
);
COMMENT ON COLUMN xxl_job_info.job_group IS '执行器主键ID';
COMMENT ON COLUMN xxl_job_info.author IS '作者';
COMMENT ON COLUMN xxl_job_info.alarm_email IS '报警邮件';
COMMENT ON COLUMN xxl_job_info.schedule_type IS '调度类型';
COMMENT ON COLUMN xxl_job_info.schedule_conf IS '调度配置，值含义取决于调度类型';
COMMENT ON COLUMN xxl_job_info.misfire_strategy IS '调度过期策略';
COMMENT ON COLUMN xxl_job_info.executor_route_strategy IS '执行器路由策略';
COMMENT ON COLUMN xxl_job_info.executor_handler IS '执行器任务handler';
COMMENT ON COLUMN xxl_job_info.executor_param IS '执行器任务参数';
COMMENT ON COLUMN xxl_job_info.executor_block_strategy IS '阻塞处理策略';
COMMENT ON COLUMN xxl_job_info.executor_timeout IS '任务执行超时时间，单位秒';
COMMENT ON COLUMN xxl_job_info.executor_fail_retry_count IS '失败重试次数';
COMMENT ON COLUMN xxl_job_info.glue_type IS 'GLUE类型';
COMMENT ON COLUMN xxl_job_info.glue_source IS 'GLUE源代码';
COMMENT ON COLUMN xxl_job_info.glue_remark IS 'GLUE备注';
COMMENT ON COLUMN xxl_job_info.glue_updatetime IS 'GLUE更新时间';
COMMENT ON COLUMN xxl_job_info.child_jobid IS '子任务ID，多个逗号分隔';
COMMENT ON COLUMN xxl_job_info.trigger_status IS '调度状态：0-停止，1-运行';
COMMENT ON COLUMN xxl_job_info.trigger_last_time IS '上次调度时间';
COMMENT ON COLUMN xxl_job_info.trigger_next_time IS '下次调度时间';
COMMENT ON COLUMN xxl_job_info.tenantid IS '租户编码';
COMMENT ON COLUMN xxl_job_info.taskid IS '任务id';

CREATE TABLE xxl_job_lock (
  lock_name VARCHAR(50) NOT NULL,
   PRIMARY KEY (lock_name)
);
COMMENT ON COLUMN xxl_job_lock.lock_name IS '锁名称';

CREATE TABLE xxl_job_log (
  id VARCHAR(50) NOT NULL, 
  job_group VARCHAR(50) NOT NULL, 
  job_id VARCHAR(50) NOT NULL, 
  executor_address VARCHAR(255), 
  executor_handler VARCHAR(255), 
  executor_param TEXT, 
  executor_sharding_param VARCHAR(20), 
  executor_fail_retry_count INTEGER DEFAULT 0 NOT NULL, 
  trigger_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  trigger_code INTEGER NOT NULL, 
  trigger_msg TEXT, 
  handle_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  handle_code INTEGER NOT NULL, 
  handle_msg TEXT, 
  alarm_status SMALLINT DEFAULT 0 NOT NULL,
   PRIMARY KEY (id)
);
COMMENT ON COLUMN xxl_job_log.job_group IS '执行器主键ID';
COMMENT ON COLUMN xxl_job_log.job_id IS '任务，主键ID';
COMMENT ON COLUMN xxl_job_log.executor_address IS '执行器地址，本次执行的地址';
COMMENT ON COLUMN xxl_job_log.executor_handler IS '执行器任务handler';
COMMENT ON COLUMN xxl_job_log.executor_param IS '执行器任务参数';
COMMENT ON COLUMN xxl_job_log.executor_sharding_param IS '执行器任务分片参数，格式如 1/2';
COMMENT ON COLUMN xxl_job_log.executor_fail_retry_count IS '失败重试次数';
COMMENT ON COLUMN xxl_job_log.trigger_time IS '调度-时间';
COMMENT ON COLUMN xxl_job_log.trigger_code IS '调度-结果';
COMMENT ON COLUMN xxl_job_log.trigger_msg IS '调度-日志';
COMMENT ON COLUMN xxl_job_log.handle_time IS '执行-时间';
COMMENT ON COLUMN xxl_job_log.handle_code IS '执行-状态';
COMMENT ON COLUMN xxl_job_log.handle_msg IS '执行-日志';
COMMENT ON COLUMN xxl_job_log.alarm_status IS '告警状态：0-默认、1-无需告警、2-告警成功、3-告警失败';

CREATE TABLE xxl_job_log_report (
  id VARCHAR(50) NOT NULL, 
  trigger_day TIMESTAMP(0) WITHOUT TIME ZONE, 
  running_count INTEGER DEFAULT 0 NOT NULL, 
  suc_count INTEGER DEFAULT 0 NOT NULL, 
  fail_count INTEGER DEFAULT 0 NOT NULL, 
  update_time TIMESTAMP(0) WITHOUT TIME ZONE,
   PRIMARY KEY (id),
   CONSTRAINT i_trigger_day UNIQUE (trigger_day)
);
COMMENT ON COLUMN xxl_job_log_report.trigger_day IS '调度-时间';
COMMENT ON COLUMN xxl_job_log_report.running_count IS '运行中-日志数量';
COMMENT ON COLUMN xxl_job_log_report.suc_count IS '执行成功-日志数量';
COMMENT ON COLUMN xxl_job_log_report.fail_count IS '执行失败-日志数量';

CREATE TABLE xxl_job_logglue (
  id VARCHAR(50) NOT NULL, 
  job_id VARCHAR(50) NOT NULL, 
  glue_type VARCHAR(50), 
  glue_source TEXT, 
  glue_remark VARCHAR(128) NOT NULL, 
  add_time TIMESTAMP(0) WITHOUT TIME ZONE, 
  update_time TIMESTAMP(0) WITHOUT TIME ZONE,
   PRIMARY KEY (id)
);
COMMENT ON COLUMN xxl_job_logglue.job_id IS '任务，主键ID';
COMMENT ON COLUMN xxl_job_logglue.glue_type IS 'GLUE类型';
COMMENT ON COLUMN xxl_job_logglue.glue_source IS 'GLUE源代码';
COMMENT ON COLUMN xxl_job_logglue.glue_remark IS 'GLUE备注';

CREATE TABLE xxl_job_registry (
  id VARCHAR(50) NOT NULL, 
  registry_group VARCHAR(50) NOT NULL, 
  registry_key VARCHAR(255) NOT NULL, 
  registry_value VARCHAR(255) NOT NULL, 
  update_time TIMESTAMP(0) WITHOUT TIME ZONE,
   PRIMARY KEY (id)
);

CREATE TABLE xxl_job_user (
  id VARCHAR(50) NOT NULL, 
  username VARCHAR(50) NOT NULL, 
  password VARCHAR(50) NOT NULL, 
  role SMALLINT NOT NULL, 
  permission VARCHAR(255),
   PRIMARY KEY (id),
   CONSTRAINT i_username UNIQUE (username)
);
COMMENT ON COLUMN xxl_job_user.username IS '账号';
COMMENT ON COLUMN xxl_job_user.password IS '密码';
COMMENT ON COLUMN xxl_job_user.role IS '角色：0-普通用户、1-管理员';
COMMENT ON COLUMN xxl_job_user.permission IS '权限：执行器ID列表，多个逗号分割';

ALTER TABLE xxl_job_registry ADD CONSTRAINT i_g_k_v UNIQUE (registry_group, registry_key, registry_value);

CREATE INDEX i_handle_code ON xxl_job_log(handle_code);

CREATE INDEX i_job_id ON xxl_job_log(job_id);

CREATE INDEX i_jobid_jobgroup ON xxl_job_log(id, job_group);

CREATE INDEX i_trigger_time ON xxl_job_log(trigger_time);

INSERT INTO xxl_job_group (id, app_name, title, address_type, address_list, update_time) VALUES ('8', 'xxl-job-executor-sample1', 'xxl-job-executor-sample1', 0, 'http://192.168.20.116:9999/', '2022-12-12 14:26:23');

INSERT INTO xxl_job_lock (lock_name) VALUES ('schedule_lock');

INSERT INTO xxl_job_registry (id, registry_group, registry_key, registry_value, update_time) VALUES ('1602187332896980993', 'EXECUTOR', 'xxl-job-executor-sample1', 'http://192.168.20.116:9999/', '2022-12-12 14:26:22');

INSERT INTO xxl_job_user (id, username, password, role, permission) VALUES ('1', 'admin', 'e10adc3949ba59abbe56e057f20f883e', 1, NULL);

