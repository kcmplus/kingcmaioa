CREATE TABLE base_handlername (
  F_Id VARCHAR(50) NOT NULL COMMENT '主键', 
  F_HandlerName VARCHAR(50) NULL COMMENT '任务名称', 
  F_Executor VARCHAR(50) NULL COMMENT '执行器名称',
   PRIMARY KEY (F_Id)
);

CREATE TABLE base_timetask (
  F_Id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  F_EnCode VARCHAR(50) NULL COMMENT '任务编码', 
  F_FullName VARCHAR(100) NULL COMMENT '任务名称', 
  F_ExecuteType VARCHAR(50) NULL COMMENT '执行类型', 
  F_ExecuteContent LONGTEXT NULL COMMENT '执行内容', 
  F_ExecuteCycleJson LONGTEXT NULL COMMENT '执行周期', 
  F_LastRunTime datetime(0) NULL COMMENT '最后运行时间', 
  F_NextRunTime datetime(0) NULL COMMENT '下次运行时间', 
  F_RunCount INT NULL COMMENT '运行次数', 
  F_Description LONGTEXT NULL COMMENT '描述', 
  F_SortCode BIGINT NULL COMMENT '排序', 
  F_EnabledMark INT NULL COMMENT '有效标志', 
  F_CreatorTime datetime(0) NULL COMMENT '创建时间', 
  F_CreatorUserId VARCHAR(50) NULL COMMENT '创建用户', 
  F_LastModifyTime datetime(0) NULL COMMENT '修改时间', 
  F_LastModifyUserId VARCHAR(50) NULL COMMENT '修改用户', 
  F_DeleteMark INT NULL COMMENT '删除标志', 
  F_DeleteTime datetime(0) NULL COMMENT '删除时间', 
  F_DeleteUserId VARCHAR(50) NULL COMMENT '删除用户', 
  F_ExecutorName VARCHAR(50) NULL COMMENT '执行器名称', 
  F_TenantId VARCHAR(50) NULL COMMENT '租户id',
   PRIMARY KEY (F_Id)
) COMMENT='定时任务';

CREATE TABLE base_timetasklog (
  F_Id VARCHAR(50) NOT NULL COMMENT '自然主键', 
  F_TaskId VARCHAR(50) NULL COMMENT '定时任务主键', 
  F_RunTime datetime(0) NULL COMMENT '执行时间', 
  F_RunResult INT NULL COMMENT '执行结果', 
  F_Description LONGTEXT NULL COMMENT '执行说明',
   PRIMARY KEY (F_Id)
) COMMENT='定时任务记录';

CREATE TABLE xxl_job_group (
  id VARCHAR(50) NOT NULL, 
  app_name VARCHAR(64) NOT NULL COMMENT '执行器AppName', 
  title VARCHAR(64) NOT NULL COMMENT '执行器名称', 
  address_type TINYINT(3) DEFAULT 0 NOT NULL COMMENT '执行器地址类型：0=自动注册、1=手动录入', 
  address_list LONGTEXT NULL COMMENT '执行器地址列表，多地址逗号分隔', 
  update_time datetime(0) NULL,
   PRIMARY KEY (id)
);

CREATE TABLE xxl_job_info (
  id VARCHAR(50) NOT NULL, 
  job_group VARCHAR(50) NOT NULL COMMENT '执行器主键ID', 
  job_desc VARCHAR(255) NOT NULL, 
  add_time datetime(0) NULL, 
  update_time datetime(0) NULL, 
  author VARCHAR(64) NULL COMMENT '作者', 
  alarm_email VARCHAR(255) NULL COMMENT '报警邮件', 
  schedule_type VARCHAR(50) DEFAULT 'NONE' NOT NULL COMMENT '调度类型', 
  schedule_conf VARCHAR(128) NULL COMMENT '调度配置，值含义取决于调度类型', 
  misfire_strategy VARCHAR(50) DEFAULT 'DO_NOTHING' NOT NULL COMMENT '调度过期策略', 
  executor_route_strategy VARCHAR(50) NULL COMMENT '执行器路由策略', 
  executor_handler VARCHAR(255) NULL COMMENT '执行器任务handler', 
  executor_param LONGTEXT NULL COMMENT '执行器任务参数', 
  executor_block_strategy VARCHAR(50) NULL COMMENT '阻塞处理策略', 
  executor_timeout INT DEFAULT 0 NOT NULL COMMENT '任务执行超时时间，单位秒', 
  executor_fail_retry_count INT DEFAULT 0 NOT NULL COMMENT '失败重试次数', 
  glue_type VARCHAR(50) NOT NULL COMMENT 'GLUE类型', 
  glue_source MEDIUMTEXT NULL COMMENT 'GLUE源代码', 
  glue_remark VARCHAR(128) NULL COMMENT 'GLUE备注', 
  glue_updatetime datetime(0) NULL COMMENT 'GLUE更新时间', 
  child_jobid VARCHAR(255) NULL COMMENT '子任务ID，多个逗号分隔', 
  trigger_status TINYINT(3) DEFAULT 0 NOT NULL COMMENT '调度状态：0-停止，1-运行', 
  trigger_last_time BIGINT DEFAULT 0 NOT NULL COMMENT '上次调度时间', 
  trigger_next_time BIGINT DEFAULT 0 NOT NULL COMMENT '下次调度时间', 
  tenantId VARCHAR(50) NULL COMMENT '租户编码', 
  taskId VARCHAR(50) NULL COMMENT '任务id',
   PRIMARY KEY (id)
);

CREATE TABLE xxl_job_lock (
  lock_name VARCHAR(50) NOT NULL COMMENT '锁名称',
   PRIMARY KEY (lock_name)
);

CREATE TABLE xxl_job_log (
  id VARCHAR(50) NOT NULL, 
  job_group VARCHAR(50) NOT NULL COMMENT '执行器主键ID', 
  job_id VARCHAR(50) NOT NULL COMMENT '任务，主键ID', 
  executor_address VARCHAR(255) NULL COMMENT '执行器地址，本次执行的地址', 
  executor_handler VARCHAR(255) NULL COMMENT '执行器任务handler', 
  executor_param LONGTEXT NULL COMMENT '执行器任务参数', 
  executor_sharding_param VARCHAR(20) NULL COMMENT '执行器任务分片参数，格式如 1/2', 
  executor_fail_retry_count INT DEFAULT 0 NOT NULL COMMENT '失败重试次数', 
  trigger_time datetime(0) NULL COMMENT '调度-时间', 
  trigger_code INT NOT NULL COMMENT '调度-结果', 
  trigger_msg LONGTEXT NULL COMMENT '调度-日志', 
  handle_time datetime(0) NULL COMMENT '执行-时间', 
  handle_code INT NOT NULL COMMENT '执行-状态', 
  handle_msg LONGTEXT NULL COMMENT '执行-日志', 
  alarm_status TINYINT(3) DEFAULT 0 NOT NULL COMMENT '告警状态：0-默认、1-无需告警、2-告警成功、3-告警失败',
   PRIMARY KEY (id)
);

CREATE TABLE xxl_job_log_report (
  id VARCHAR(50) NOT NULL, 
  trigger_day datetime(0) NULL COMMENT '调度-时间', 
  running_count INT DEFAULT 0 NOT NULL COMMENT '运行中-日志数量', 
  suc_count INT DEFAULT 0 NOT NULL COMMENT '执行成功-日志数量', 
  fail_count INT DEFAULT 0 NOT NULL COMMENT '执行失败-日志数量', 
  update_time datetime(0) NULL,
   PRIMARY KEY (id),
   CONSTRAINT i_trigger_day UNIQUE (trigger_day)
);

CREATE TABLE xxl_job_logglue (
  id VARCHAR(50) NOT NULL, 
  job_id VARCHAR(50) NOT NULL COMMENT '任务，主键ID', 
  glue_type VARCHAR(50) NULL COMMENT 'GLUE类型', 
  glue_source MEDIUMTEXT NULL COMMENT 'GLUE源代码', 
  glue_remark VARCHAR(128) NOT NULL COMMENT 'GLUE备注', 
  add_time datetime(0) NULL, 
  update_time datetime(0) NULL,
   PRIMARY KEY (id)
);

CREATE TABLE xxl_job_registry (
  id VARCHAR(50) NOT NULL, 
  registry_group VARCHAR(50) NOT NULL, 
  registry_key VARCHAR(255) NOT NULL, 
  registry_value VARCHAR(255) NOT NULL, 
  update_time datetime(0) NULL,
   PRIMARY KEY (id)
);

CREATE TABLE xxl_job_user (
  id VARCHAR(50) NOT NULL, 
  username VARCHAR(50) NOT NULL COMMENT '账号', 
  password VARCHAR(50) NOT NULL COMMENT '密码', 
  `role` TINYINT(3) NOT NULL COMMENT '角色：0-普通用户、1-管理员', 
  permission VARCHAR(255) NULL COMMENT '权限：执行器ID列表，多个逗号分割',
   PRIMARY KEY (id),
   CONSTRAINT i_username UNIQUE (username)
);

ALTER TABLE xxl_job_registry ADD CONSTRAINT i_g_k_v UNIQUE (registry_group, registry_key, registry_value);

CREATE INDEX I_handle_code ON xxl_job_log(handle_code);

CREATE INDEX I_job_id ON xxl_job_log(job_id);

CREATE INDEX I_jobid_jobgroup ON xxl_job_log(id, job_group);

CREATE INDEX I_trigger_time ON xxl_job_log(trigger_time);

INSERT INTO xxl_job_group (id, app_name, title, address_type, address_list, update_time) VALUES ('8', 'xxl-job-executor-sample1', 'xxl-job-executor-sample1', 0, 'http://192.168.20.116:9999/', '2022-12-12 14:26:23');

INSERT INTO xxl_job_lock (lock_name) VALUES ('schedule_lock');

INSERT INTO xxl_job_registry (id, registry_group, registry_key, registry_value, update_time) VALUES ('1602187332896980993', 'EXECUTOR', 'xxl-job-executor-sample1', 'http://192.168.20.116:9999/', '2022-12-12 14:26:22');

INSERT INTO xxl_job_user (id, username, password, `role`, permission) VALUES ('1', 'admin', 'e10adc3949ba59abbe56e057f20f883e', 1, NULL);

