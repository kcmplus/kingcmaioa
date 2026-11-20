CREATE TABLE base_handlername (
  F_Id nvarchar(50) NOT NULL, 
  F_HandlerName nvarchar(50), 
  F_Executor nvarchar(50),
   PRIMARY KEY (F_Id)
);
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'主键' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_handlername' , @level2type = N'COLUMN' , @level2name = N'F_Id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'任务名称' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_handlername' , @level2type = N'COLUMN' , @level2name = N'F_HandlerName';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'执行器名称' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_handlername' , @level2type = N'COLUMN' , @level2name = N'F_Executor';

CREATE TABLE base_timetask (
  F_Id nvarchar(50) NOT NULL, 
  F_EnCode nvarchar(50), 
  F_FullName nvarchar(100), 
  F_ExecuteType nvarchar(50), 
  F_ExecuteContent nvarchar(MAX), 
  F_ExecuteCycleJson nvarchar(MAX), 
  F_LastRunTime datetime, 
  F_NextRunTime datetime, 
  F_RunCount int, 
  F_Description nvarchar(MAX), 
  F_SortCode bigint, 
  F_EnabledMark int, 
  F_CreatorTime datetime, 
  F_CreatorUserId nvarchar(50), 
  F_LastModifyTime datetime, 
  F_LastModifyUserId nvarchar(50), 
  F_DeleteMark int, 
  F_DeleteTime datetime, 
  F_DeleteUserId nvarchar(50), 
  F_ExecutorName nvarchar(50), 
  F_TenantId nvarchar(50),
   PRIMARY KEY (F_Id)
);
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'定时任务' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_timetask';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'自然主键' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_timetask' , @level2type = N'COLUMN' , @level2name = N'F_Id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'任务编码' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_timetask' , @level2type = N'COLUMN' , @level2name = N'F_EnCode';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'任务名称' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_timetask' , @level2type = N'COLUMN' , @level2name = N'F_FullName';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'执行类型' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_timetask' , @level2type = N'COLUMN' , @level2name = N'F_ExecuteType';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'执行内容' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_timetask' , @level2type = N'COLUMN' , @level2name = N'F_ExecuteContent';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'执行周期' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_timetask' , @level2type = N'COLUMN' , @level2name = N'F_ExecuteCycleJson';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'最后运行时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_timetask' , @level2type = N'COLUMN' , @level2name = N'F_LastRunTime';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'下次运行时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_timetask' , @level2type = N'COLUMN' , @level2name = N'F_NextRunTime';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'运行次数' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_timetask' , @level2type = N'COLUMN' , @level2name = N'F_RunCount';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'描述' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_timetask' , @level2type = N'COLUMN' , @level2name = N'F_Description';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'排序' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_timetask' , @level2type = N'COLUMN' , @level2name = N'F_SortCode';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'有效标志' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_timetask' , @level2type = N'COLUMN' , @level2name = N'F_EnabledMark';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'创建时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_timetask' , @level2type = N'COLUMN' , @level2name = N'F_CreatorTime';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'创建用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_timetask' , @level2type = N'COLUMN' , @level2name = N'F_CreatorUserId';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'修改时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_timetask' , @level2type = N'COLUMN' , @level2name = N'F_LastModifyTime';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'修改用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_timetask' , @level2type = N'COLUMN' , @level2name = N'F_LastModifyUserId';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除标志' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_timetask' , @level2type = N'COLUMN' , @level2name = N'F_DeleteMark';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_timetask' , @level2type = N'COLUMN' , @level2name = N'F_DeleteTime';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'删除用户' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_timetask' , @level2type = N'COLUMN' , @level2name = N'F_DeleteUserId';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'执行器名称' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_timetask' , @level2type = N'COLUMN' , @level2name = N'F_ExecutorName';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'租户id' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_timetask' , @level2type = N'COLUMN' , @level2name = N'F_TenantId';

CREATE TABLE base_timetasklog (
  F_Id nvarchar(50) NOT NULL, 
  F_TaskId nvarchar(50), 
  F_RunTime datetime, 
  F_RunResult int, 
  F_Description nvarchar(MAX),
   PRIMARY KEY (F_Id)
);
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'定时任务记录' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_timetasklog';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'自然主键' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_timetasklog' , @level2type = N'COLUMN' , @level2name = N'F_Id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'定时任务主键' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_timetasklog' , @level2type = N'COLUMN' , @level2name = N'F_TaskId';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'执行时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_timetasklog' , @level2type = N'COLUMN' , @level2name = N'F_RunTime';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'执行结果' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_timetasklog' , @level2type = N'COLUMN' , @level2name = N'F_RunResult';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'执行说明' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'base_timetasklog' , @level2type = N'COLUMN' , @level2name = N'F_Description';

CREATE TABLE xxl_job_group (
  id nvarchar(50) NOT NULL, 
  app_name nvarchar(64) NOT NULL, 
  title nvarchar(64) NOT NULL, 
  address_type tinyint CONSTRAINT DF_xxl_job_group_address_type DEFAULT 0 NOT NULL, 
  address_list nvarchar(MAX), 
  update_time datetime,
   PRIMARY KEY (id)
);
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'执行器AppName' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'xxl_job_group' , @level2type = N'COLUMN' , @level2name = N'app_name';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'执行器名称' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'xxl_job_group' , @level2type = N'COLUMN' , @level2name = N'title';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'执行器地址类型：0=自动注册、1=手动录入' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'xxl_job_group' , @level2type = N'COLUMN' , @level2name = N'address_type';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'执行器地址列表，多地址逗号分隔' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'xxl_job_group' , @level2type = N'COLUMN' , @level2name = N'address_list';

CREATE TABLE xxl_job_info (
  id nvarchar(50) NOT NULL, 
  job_group nvarchar(50) NOT NULL, 
  job_desc nvarchar(255) NOT NULL, 
  add_time datetime, 
  update_time datetime, 
  author nvarchar(64), 
  alarm_email nvarchar(255), 
  schedule_type nvarchar(50) CONSTRAINT DF_xxl_job_info_schedule_type DEFAULT 'NONE' NOT NULL, 
  schedule_conf nvarchar(128), 
  misfire_strategy nvarchar(50) CONSTRAINT DF_xxl_job_info_misfire_strategy DEFAULT 'DO_NOTHING' NOT NULL, 
  executor_route_strategy nvarchar(50), 
  executor_handler nvarchar(255), 
  executor_param nvarchar(MAX), 
  executor_block_strategy nvarchar(50), 
  executor_timeout int CONSTRAINT DF_xxl_job_info_executor_timeout DEFAULT 0 NOT NULL, 
  executor_fail_retry_count int CONSTRAINT DF_xxl_job_info_executor_fail_retry_count DEFAULT 0 NOT NULL, 
  glue_type nvarchar(50) NOT NULL, 
  glue_source nvarchar(MAX), 
  glue_remark nvarchar(128), 
  glue_updatetime datetime, 
  child_jobid nvarchar(255), 
  trigger_status tinyint CONSTRAINT DF_xxl_job_info_trigger_status DEFAULT 0 NOT NULL, 
  trigger_last_time bigint CONSTRAINT DF_xxl_job_info_trigger_last_time DEFAULT 0 NOT NULL, 
  trigger_next_time bigint CONSTRAINT DF_xxl_job_info_trigger_next_time DEFAULT 0 NOT NULL, 
  tenantId nvarchar(50), 
  taskId nvarchar(50),
   PRIMARY KEY (id)
);
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'执行器主键ID' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'xxl_job_info' , @level2type = N'COLUMN' , @level2name = N'job_group';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'作者' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'xxl_job_info' , @level2type = N'COLUMN' , @level2name = N'author';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'报警邮件' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'xxl_job_info' , @level2type = N'COLUMN' , @level2name = N'alarm_email';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'调度类型' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'xxl_job_info' , @level2type = N'COLUMN' , @level2name = N'schedule_type';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'调度配置，值含义取决于调度类型' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'xxl_job_info' , @level2type = N'COLUMN' , @level2name = N'schedule_conf';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'调度过期策略' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'xxl_job_info' , @level2type = N'COLUMN' , @level2name = N'misfire_strategy';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'执行器路由策略' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'xxl_job_info' , @level2type = N'COLUMN' , @level2name = N'executor_route_strategy';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'执行器任务handler' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'xxl_job_info' , @level2type = N'COLUMN' , @level2name = N'executor_handler';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'执行器任务参数' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'xxl_job_info' , @level2type = N'COLUMN' , @level2name = N'executor_param';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'阻塞处理策略' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'xxl_job_info' , @level2type = N'COLUMN' , @level2name = N'executor_block_strategy';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'任务执行超时时间，单位秒' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'xxl_job_info' , @level2type = N'COLUMN' , @level2name = N'executor_timeout';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'失败重试次数' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'xxl_job_info' , @level2type = N'COLUMN' , @level2name = N'executor_fail_retry_count';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'GLUE类型' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'xxl_job_info' , @level2type = N'COLUMN' , @level2name = N'glue_type';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'GLUE源代码' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'xxl_job_info' , @level2type = N'COLUMN' , @level2name = N'glue_source';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'GLUE备注' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'xxl_job_info' , @level2type = N'COLUMN' , @level2name = N'glue_remark';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'GLUE更新时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'xxl_job_info' , @level2type = N'COLUMN' , @level2name = N'glue_updatetime';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'子任务ID，多个逗号分隔' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'xxl_job_info' , @level2type = N'COLUMN' , @level2name = N'child_jobid';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'调度状态：0-停止，1-运行' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'xxl_job_info' , @level2type = N'COLUMN' , @level2name = N'trigger_status';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'上次调度时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'xxl_job_info' , @level2type = N'COLUMN' , @level2name = N'trigger_last_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'下次调度时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'xxl_job_info' , @level2type = N'COLUMN' , @level2name = N'trigger_next_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'租户编码' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'xxl_job_info' , @level2type = N'COLUMN' , @level2name = N'tenantId';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'任务id' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'xxl_job_info' , @level2type = N'COLUMN' , @level2name = N'taskId';

CREATE TABLE xxl_job_lock (
  lock_name nvarchar(50) NOT NULL,
   PRIMARY KEY (lock_name)
);
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'锁名称' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'xxl_job_lock' , @level2type = N'COLUMN' , @level2name = N'lock_name';

CREATE TABLE xxl_job_log (
  id nvarchar(50) NOT NULL, 
  job_group nvarchar(50) NOT NULL, 
  job_id nvarchar(50) NOT NULL, 
  executor_address nvarchar(255), 
  executor_handler nvarchar(255), 
  executor_param nvarchar(MAX), 
  executor_sharding_param nvarchar(20), 
  executor_fail_retry_count int CONSTRAINT DF_xxl_job_log_executor_fail_retry_count DEFAULT 0 NOT NULL, 
  trigger_time datetime, 
  trigger_code int NOT NULL, 
  trigger_msg nvarchar(MAX), 
  handle_time datetime, 
  handle_code int NOT NULL, 
  handle_msg nvarchar(MAX), 
  alarm_status tinyint CONSTRAINT DF_xxl_job_log_alarm_status DEFAULT 0 NOT NULL,
   PRIMARY KEY (id)
);
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'执行器主键ID' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'xxl_job_log' , @level2type = N'COLUMN' , @level2name = N'job_group';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'任务，主键ID' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'xxl_job_log' , @level2type = N'COLUMN' , @level2name = N'job_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'执行器地址，本次执行的地址' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'xxl_job_log' , @level2type = N'COLUMN' , @level2name = N'executor_address';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'执行器任务handler' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'xxl_job_log' , @level2type = N'COLUMN' , @level2name = N'executor_handler';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'执行器任务参数' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'xxl_job_log' , @level2type = N'COLUMN' , @level2name = N'executor_param';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'执行器任务分片参数，格式如 1/2' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'xxl_job_log' , @level2type = N'COLUMN' , @level2name = N'executor_sharding_param';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'失败重试次数' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'xxl_job_log' , @level2type = N'COLUMN' , @level2name = N'executor_fail_retry_count';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'调度-时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'xxl_job_log' , @level2type = N'COLUMN' , @level2name = N'trigger_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'调度-结果' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'xxl_job_log' , @level2type = N'COLUMN' , @level2name = N'trigger_code';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'调度-日志' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'xxl_job_log' , @level2type = N'COLUMN' , @level2name = N'trigger_msg';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'执行-时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'xxl_job_log' , @level2type = N'COLUMN' , @level2name = N'handle_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'执行-状态' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'xxl_job_log' , @level2type = N'COLUMN' , @level2name = N'handle_code';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'执行-日志' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'xxl_job_log' , @level2type = N'COLUMN' , @level2name = N'handle_msg';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'告警状态：0-默认、1-无需告警、2-告警成功、3-告警失败' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'xxl_job_log' , @level2type = N'COLUMN' , @level2name = N'alarm_status';

CREATE TABLE xxl_job_log_report (
  id nvarchar(50) NOT NULL, 
  trigger_day datetime, 
  running_count int CONSTRAINT DF_xxl_job_log_report_running_count DEFAULT 0 NOT NULL, 
  suc_count int CONSTRAINT DF_xxl_job_log_report_suc_count DEFAULT 0 NOT NULL, 
  fail_count int CONSTRAINT DF_xxl_job_log_report_fail_count DEFAULT 0 NOT NULL, 
  update_time datetime,
   PRIMARY KEY (id),
   CONSTRAINT i_trigger_day UNIQUE (trigger_day)
);
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'调度-时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'xxl_job_log_report' , @level2type = N'COLUMN' , @level2name = N'trigger_day';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'运行中-日志数量' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'xxl_job_log_report' , @level2type = N'COLUMN' , @level2name = N'running_count';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'执行成功-日志数量' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'xxl_job_log_report' , @level2type = N'COLUMN' , @level2name = N'suc_count';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'执行失败-日志数量' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'xxl_job_log_report' , @level2type = N'COLUMN' , @level2name = N'fail_count';

CREATE TABLE xxl_job_logglue (
  id nvarchar(50) NOT NULL, 
  job_id nvarchar(50) NOT NULL, 
  glue_type nvarchar(50), 
  glue_source nvarchar(MAX), 
  glue_remark nvarchar(128) NOT NULL, 
  add_time datetime, 
  update_time datetime,
   PRIMARY KEY (id)
);
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'任务，主键ID' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'xxl_job_logglue' , @level2type = N'COLUMN' , @level2name = N'job_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'GLUE类型' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'xxl_job_logglue' , @level2type = N'COLUMN' , @level2name = N'glue_type';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'GLUE源代码' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'xxl_job_logglue' , @level2type = N'COLUMN' , @level2name = N'glue_source';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'GLUE备注' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'xxl_job_logglue' , @level2type = N'COLUMN' , @level2name = N'glue_remark';

CREATE TABLE xxl_job_registry (
  id nvarchar(50) NOT NULL, 
  registry_group nvarchar(50) NOT NULL, 
  registry_key nvarchar(255) NOT NULL, 
  registry_value nvarchar(255) NOT NULL, 
  update_time datetime,
   PRIMARY KEY (id)
);

CREATE TABLE xxl_job_user (
  id nvarchar(50) NOT NULL, 
  username nvarchar(50) NOT NULL, 
  password nvarchar(50) NOT NULL, 
  role tinyint NOT NULL, 
  permission nvarchar(255),
   PRIMARY KEY (id),
   CONSTRAINT i_username UNIQUE (username)
);
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'账号' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'xxl_job_user' , @level2type = N'COLUMN' , @level2name = N'username';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'密码' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'xxl_job_user' , @level2type = N'COLUMN' , @level2name = N'password';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'角色：0-普通用户、1-管理员' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'xxl_job_user' , @level2type = N'COLUMN' , @level2name = N'role';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'权限：执行器ID列表，多个逗号分割' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'xxl_job_user' , @level2type = N'COLUMN' , @level2name = N'permission';

ALTER TABLE xxl_job_registry ADD CONSTRAINT i_g_k_v UNIQUE (registry_group, registry_key, registry_value);

CREATE NONCLUSTERED INDEX I_handle_code ON xxl_job_log(handle_code);

CREATE NONCLUSTERED INDEX I_job_id ON xxl_job_log(job_id);

CREATE NONCLUSTERED INDEX I_jobid_jobgroup ON xxl_job_log(id, job_group);

CREATE NONCLUSTERED INDEX I_trigger_time ON xxl_job_log(trigger_time);

INSERT INTO xxl_job_group (id, app_name, title, address_type, address_list, update_time) VALUES ('8', 'xxl-job-executor-sample1', 'xxl-job-executor-sample1', 0, 'http://192.168.20.116:9999/', '2022-12-12T14:26:23');

INSERT INTO xxl_job_lock (lock_name) VALUES ('schedule_lock');

INSERT INTO xxl_job_registry (id, registry_group, registry_key, registry_value, update_time) VALUES ('1602187332896980993', 'EXECUTOR', 'xxl-job-executor-sample1', 'http://192.168.20.116:9999/', '2022-12-12T14:26:22');

INSERT INTO xxl_job_user (id, username, password, role, permission) VALUES ('1', 'admin', 'e10adc3949ba59abbe56e057f20f883e', 1, NULL);

