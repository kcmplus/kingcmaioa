CREATE TABLE ai_resource (
  id bigint IDENTITY (1, 1) NOT NULL, 
  gmt_create datetime CONSTRAINT DF_ai_resource_gmt_create DEFAULT GETDATE() NOT NULL, 
  gmt_modified datetime CONSTRAINT DF_ai_resource_gmt_modified DEFAULT GETDATE() NOT NULL, 
  name nvarchar(256) NOT NULL, 
  type nvarchar(32) NOT NULL, 
  c_desc nvarchar(2048), 
  status nvarchar(32), 
  namespace_id nvarchar(128) CONSTRAINT DF_ai_resource_namespace_id DEFAULT '' NOT NULL, 
  biz_tags nvarchar(1024), 
  ext nvarchar(MAX), 
  c_from nvarchar(256) CONSTRAINT DF_ai_resource_c_from DEFAULT 'local' NOT NULL, 
  version_info nvarchar(MAX), 
  meta_version bigint CONSTRAINT DF_ai_resource_meta_version DEFAULT 1 NOT NULL, 
  scope nvarchar(16) CONSTRAINT DF_ai_resource_scope DEFAULT 'PRIVATE' NOT NULL, 
  owner nvarchar(128) CONSTRAINT DF_ai_resource_owner DEFAULT '' NOT NULL, 
  download_count bigint CONSTRAINT DF_ai_resource_download_count DEFAULT 0 NOT NULL,
   PRIMARY KEY (id)
);
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'AI资源元数据表' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'ai_resource';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'id' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'ai_resource' , @level2type = N'COLUMN' , @level2name = N'id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'创建时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'ai_resource' , @level2type = N'COLUMN' , @level2name = N'gmt_create';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'修改时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'ai_resource' , @level2type = N'COLUMN' , @level2name = N'gmt_modified';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'资源名称' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'ai_resource' , @level2type = N'COLUMN' , @level2name = N'name';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'资源类型' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'ai_resource' , @level2type = N'COLUMN' , @level2name = N'type';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'资源描述' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'ai_resource' , @level2type = N'COLUMN' , @level2name = N'c_desc';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'资源状态' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'ai_resource' , @level2type = N'COLUMN' , @level2name = N'status';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'命名空间ID' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'ai_resource' , @level2type = N'COLUMN' , @level2name = N'namespace_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'业务标签' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'ai_resource' , @level2type = N'COLUMN' , @level2name = N'biz_tags';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'扩展信息(JSON)' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'ai_resource' , @level2type = N'COLUMN' , @level2name = N'ext';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'来源标识(导入/同步来源)' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'ai_resource' , @level2type = N'COLUMN' , @level2name = N'c_from';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'版本信息(JSON)' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'ai_resource' , @level2type = N'COLUMN' , @level2name = N'version_info';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'元数据版本(乐观锁)' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'ai_resource' , @level2type = N'COLUMN' , @level2name = N'meta_version';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'可见性: PUBLIC/PRIVATE' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'ai_resource' , @level2type = N'COLUMN' , @level2name = N'scope';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'创建者用户名' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'ai_resource' , @level2type = N'COLUMN' , @level2name = N'owner';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'下载次数' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'ai_resource' , @level2type = N'COLUMN' , @level2name = N'download_count';

CREATE TABLE ai_resource_version (
  id bigint IDENTITY (1, 1) NOT NULL, 
  gmt_create datetime CONSTRAINT DF_ai_resource_version_gmt_create DEFAULT GETDATE() NOT NULL, 
  gmt_modified datetime CONSTRAINT DF_ai_resource_version_gmt_modified DEFAULT GETDATE() NOT NULL, 
  type nvarchar(32) NOT NULL, 
  author nvarchar(128), 
  name nvarchar(256) NOT NULL, 
  c_desc nvarchar(2048), 
  status nvarchar(32) NOT NULL, 
  version nvarchar(64) NOT NULL, 
  namespace_id nvarchar(128) CONSTRAINT DF_ai_resource_version_namespace_id DEFAULT '' NOT NULL, 
  storage nvarchar(MAX), 
  publish_pipeline_info nvarchar(MAX), 
  download_count bigint CONSTRAINT DF_ai_resource_version_download_count DEFAULT 0 NOT NULL,
   PRIMARY KEY (id)
);
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'AI资源版本表' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'ai_resource_version';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'id' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'ai_resource_version' , @level2type = N'COLUMN' , @level2name = N'id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'创建时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'ai_resource_version' , @level2type = N'COLUMN' , @level2name = N'gmt_create';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'修改时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'ai_resource_version' , @level2type = N'COLUMN' , @level2name = N'gmt_modified';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'资源类型' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'ai_resource_version' , @level2type = N'COLUMN' , @level2name = N'type';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'作者' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'ai_resource_version' , @level2type = N'COLUMN' , @level2name = N'author';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'资源名称' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'ai_resource_version' , @level2type = N'COLUMN' , @level2name = N'name';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'版本描述' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'ai_resource_version' , @level2type = N'COLUMN' , @level2name = N'c_desc';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'版本状态' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'ai_resource_version' , @level2type = N'COLUMN' , @level2name = N'status';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'版本号' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'ai_resource_version' , @level2type = N'COLUMN' , @level2name = N'version';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'命名空间ID' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'ai_resource_version' , @level2type = N'COLUMN' , @level2name = N'namespace_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'存储信息(JSON)' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'ai_resource_version' , @level2type = N'COLUMN' , @level2name = N'storage';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'发布流水线信息(JSON)' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'ai_resource_version' , @level2type = N'COLUMN' , @level2name = N'publish_pipeline_info';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'下载次数' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'ai_resource_version' , @level2type = N'COLUMN' , @level2name = N'download_count';

CREATE TABLE config_info (
  id bigint IDENTITY (1, 1) NOT NULL, 
  data_id nvarchar(255) NOT NULL, 
  group_id nvarchar(128), 
  content nvarchar(MAX) NOT NULL, 
  md5 nvarchar(32), 
  gmt_create datetime CONSTRAINT DF_config_info_gmt_create DEFAULT GETDATE() NOT NULL, 
  gmt_modified datetime CONSTRAINT DF_config_info_gmt_modified DEFAULT GETDATE() NOT NULL, 
  src_user nvarchar(128), 
  src_ip nvarchar(50), 
  app_name nvarchar(128), 
  tenant_id nvarchar(128) CONSTRAINT DF_config_info_tenant_id DEFAULT '', 
  c_desc nvarchar(256), 
  c_use nvarchar(64), 
  effect nvarchar(64), 
  type nvarchar(64), 
  c_schema nvarchar(MAX), 
  encrypted_data_key nvarchar(1024) CONSTRAINT DF_config_info_encrypted_data_key DEFAULT '',
   PRIMARY KEY (id)
);
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'config_info' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'config_info';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'id' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'config_info' , @level2type = N'COLUMN' , @level2name = N'id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'data_id' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'config_info' , @level2type = N'COLUMN' , @level2name = N'data_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'group_id' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'config_info' , @level2type = N'COLUMN' , @level2name = N'group_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'content' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'config_info' , @level2type = N'COLUMN' , @level2name = N'content';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'md5' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'config_info' , @level2type = N'COLUMN' , @level2name = N'md5';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'创建时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'config_info' , @level2type = N'COLUMN' , @level2name = N'gmt_create';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'修改时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'config_info' , @level2type = N'COLUMN' , @level2name = N'gmt_modified';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'source user' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'config_info' , @level2type = N'COLUMN' , @level2name = N'src_user';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'source ip' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'config_info' , @level2type = N'COLUMN' , @level2name = N'src_ip';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'app_name' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'config_info' , @level2type = N'COLUMN' , @level2name = N'app_name';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'租户字段' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'config_info' , @level2type = N'COLUMN' , @level2name = N'tenant_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'configuration description' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'config_info' , @level2type = N'COLUMN' , @level2name = N'c_desc';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'configuration usage' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'config_info' , @level2type = N'COLUMN' , @level2name = N'c_use';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'配置生效的描述' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'config_info' , @level2type = N'COLUMN' , @level2name = N'effect';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'配置的类型' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'config_info' , @level2type = N'COLUMN' , @level2name = N'type';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'配置的模式' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'config_info' , @level2type = N'COLUMN' , @level2name = N'c_schema';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'密钥' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'config_info' , @level2type = N'COLUMN' , @level2name = N'encrypted_data_key';

CREATE TABLE config_info_gray (
  id bigint IDENTITY (1, 1) NOT NULL, 
  data_id nvarchar(255) NOT NULL, 
  group_id nvarchar(128) NOT NULL, 
  content nvarchar(MAX) NOT NULL, 
  md5 nvarchar(32), 
  src_user nvarchar(128), 
  src_ip nvarchar(100), 
  gmt_create datetime CONSTRAINT DF_config_info_gray_gmt_create DEFAULT GETDATE() NOT NULL, 
  gmt_modified datetime CONSTRAINT DF_config_info_gray_gmt_modified DEFAULT GETDATE() NOT NULL, 
  app_name nvarchar(128), 
  tenant_id nvarchar(128) CONSTRAINT DF_config_info_gray_tenant_id DEFAULT '', 
  gray_name nvarchar(128) NOT NULL, 
  gray_rule nvarchar(MAX) NOT NULL, 
  encrypted_data_key nvarchar(256) CONSTRAINT DF_config_info_gray_encrypted_data_key DEFAULT '',
   PRIMARY KEY (id)
);
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'config_info_gray' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'config_info_gray';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'id' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'config_info_gray' , @level2type = N'COLUMN' , @level2name = N'id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'data_id' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'config_info_gray' , @level2type = N'COLUMN' , @level2name = N'data_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'group_id' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'config_info_gray' , @level2type = N'COLUMN' , @level2name = N'group_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'content' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'config_info_gray' , @level2type = N'COLUMN' , @level2name = N'content';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'md5' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'config_info_gray' , @level2type = N'COLUMN' , @level2name = N'md5';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'src_user' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'config_info_gray' , @level2type = N'COLUMN' , @level2name = N'src_user';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'src_ip' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'config_info_gray' , @level2type = N'COLUMN' , @level2name = N'src_ip';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'gmt_create' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'config_info_gray' , @level2type = N'COLUMN' , @level2name = N'gmt_create';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'gmt_modified' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'config_info_gray' , @level2type = N'COLUMN' , @level2name = N'gmt_modified';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'app_name' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'config_info_gray' , @level2type = N'COLUMN' , @level2name = N'app_name';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'tenant_id' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'config_info_gray' , @level2type = N'COLUMN' , @level2name = N'tenant_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'gray_name' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'config_info_gray' , @level2type = N'COLUMN' , @level2name = N'gray_name';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'gray_rule' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'config_info_gray' , @level2type = N'COLUMN' , @level2name = N'gray_rule';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'encrypted_data_key' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'config_info_gray' , @level2type = N'COLUMN' , @level2name = N'encrypted_data_key';

CREATE TABLE config_tags_relation (
  id bigint NOT NULL, 
  tag_name nvarchar(128) NOT NULL, 
  tag_type nvarchar(64), 
  data_id nvarchar(255) NOT NULL, 
  group_id nvarchar(128) NOT NULL, 
  tenant_id nvarchar(128) CONSTRAINT DF_config_tags_relation_tenant_id DEFAULT '', 
  nid bigint IDENTITY (1, 1) NOT NULL,
   PRIMARY KEY (nid)
);
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'config_tag_relation' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'config_tags_relation';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'id' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'config_tags_relation' , @level2type = N'COLUMN' , @level2name = N'id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'tag_name' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'config_tags_relation' , @level2type = N'COLUMN' , @level2name = N'tag_name';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'tag_type' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'config_tags_relation' , @level2type = N'COLUMN' , @level2name = N'tag_type';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'data_id' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'config_tags_relation' , @level2type = N'COLUMN' , @level2name = N'data_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'group_id' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'config_tags_relation' , @level2type = N'COLUMN' , @level2name = N'group_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'tenant_id' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'config_tags_relation' , @level2type = N'COLUMN' , @level2name = N'tenant_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'nid, 自增长标识' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'config_tags_relation' , @level2type = N'COLUMN' , @level2name = N'nid';

CREATE TABLE group_capacity (
  id bigint IDENTITY (1, 1) NOT NULL, 
  group_id nvarchar(128) CONSTRAINT DF_group_capacity_group_id DEFAULT '' NOT NULL, 
  quota int CONSTRAINT DF_group_capacity_quota DEFAULT 0 NOT NULL, 
  usage int CONSTRAINT DF_group_capacity_usage DEFAULT 0 NOT NULL, 
  max_size int CONSTRAINT DF_group_capacity_max_size DEFAULT 0 NOT NULL, 
  max_aggr_count int CONSTRAINT DF_group_capacity_max_aggr_count DEFAULT 0 NOT NULL, 
  max_aggr_size int CONSTRAINT DF_group_capacity_max_aggr_size DEFAULT 0 NOT NULL, 
  max_history_count int CONSTRAINT DF_group_capacity_max_history_count DEFAULT 0 NOT NULL, 
  gmt_create datetime CONSTRAINT DF_group_capacity_gmt_create DEFAULT GETDATE() NOT NULL, 
  gmt_modified datetime CONSTRAINT DF_group_capacity_gmt_modified DEFAULT GETDATE() NOT NULL,
   PRIMARY KEY (id),
   CONSTRAINT uk_group_id UNIQUE (group_id)
);
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'集群、各Group容量信息表' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'group_capacity';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'主键ID' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'group_capacity' , @level2type = N'COLUMN' , @level2name = N'id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'Group ID，空字符表示整个集群' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'group_capacity' , @level2type = N'COLUMN' , @level2name = N'group_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'配额，0表示使用默认值' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'group_capacity' , @level2type = N'COLUMN' , @level2name = N'quota';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'使用量' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'group_capacity' , @level2type = N'COLUMN' , @level2name = N'usage';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'单个配置大小上限，单位为字节，0表示使用默认值' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'group_capacity' , @level2type = N'COLUMN' , @level2name = N'max_size';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'聚合子配置最大个数，，0表示使用默认值' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'group_capacity' , @level2type = N'COLUMN' , @level2name = N'max_aggr_count';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'单个聚合数据的子配置大小上限，单位为字节，0表示使用默认值' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'group_capacity' , @level2type = N'COLUMN' , @level2name = N'max_aggr_size';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'最大变更历史数量' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'group_capacity' , @level2type = N'COLUMN' , @level2name = N'max_history_count';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'创建时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'group_capacity' , @level2type = N'COLUMN' , @level2name = N'gmt_create';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'修改时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'group_capacity' , @level2type = N'COLUMN' , @level2name = N'gmt_modified';

CREATE TABLE his_config_info (
  id bigint NOT NULL, 
  nid bigint IDENTITY (1, 1) NOT NULL, 
  data_id nvarchar(255) NOT NULL, 
  group_id nvarchar(128) NOT NULL, 
  app_name nvarchar(128), 
  content nvarchar(MAX) NOT NULL, 
  md5 nvarchar(32), 
  gmt_create datetime CONSTRAINT DF_his_config_info_gmt_create DEFAULT GETDATE() NOT NULL, 
  gmt_modified datetime CONSTRAINT DF_his_config_info_gmt_modified DEFAULT GETDATE() NOT NULL, 
  src_user nvarchar(128), 
  src_ip nvarchar(50), 
  op_type char(10), 
  tenant_id nvarchar(128) CONSTRAINT DF_his_config_info_tenant_id DEFAULT '', 
  encrypted_data_key nvarchar(1024) CONSTRAINT DF_his_config_info_encrypted_data_key DEFAULT '', 
  publish_type nvarchar(50) CONSTRAINT DF_his_config_info_publish_type DEFAULT 'formal', 
  gray_name nvarchar(50), 
  ext_info nvarchar(MAX),
   PRIMARY KEY (nid)
);
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'多租户改造' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'his_config_info';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'id' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'his_config_info' , @level2type = N'COLUMN' , @level2name = N'id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'nid, 自增标识' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'his_config_info' , @level2type = N'COLUMN' , @level2name = N'nid';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'data_id' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'his_config_info' , @level2type = N'COLUMN' , @level2name = N'data_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'group_id' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'his_config_info' , @level2type = N'COLUMN' , @level2name = N'group_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'app_name' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'his_config_info' , @level2type = N'COLUMN' , @level2name = N'app_name';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'content' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'his_config_info' , @level2type = N'COLUMN' , @level2name = N'content';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'md5' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'his_config_info' , @level2type = N'COLUMN' , @level2name = N'md5';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'创建时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'his_config_info' , @level2type = N'COLUMN' , @level2name = N'gmt_create';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'修改时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'his_config_info' , @level2type = N'COLUMN' , @level2name = N'gmt_modified';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'source user' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'his_config_info' , @level2type = N'COLUMN' , @level2name = N'src_user';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'source ip' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'his_config_info' , @level2type = N'COLUMN' , @level2name = N'src_ip';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'operation type' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'his_config_info' , @level2type = N'COLUMN' , @level2name = N'op_type';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'租户字段' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'his_config_info' , @level2type = N'COLUMN' , @level2name = N'tenant_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'密钥' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'his_config_info' , @level2type = N'COLUMN' , @level2name = N'encrypted_data_key';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'publish type gray or formal' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'his_config_info' , @level2type = N'COLUMN' , @level2name = N'publish_type';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'gray name' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'his_config_info' , @level2type = N'COLUMN' , @level2name = N'gray_name';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'ext info' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'his_config_info' , @level2type = N'COLUMN' , @level2name = N'ext_info';

CREATE TABLE permissions (
  role nvarchar(50) NOT NULL, 
  resource nvarchar(128) NOT NULL, 
  action nvarchar(8) NOT NULL
);
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'role' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'permissions' , @level2type = N'COLUMN' , @level2name = N'role';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'resource' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'permissions' , @level2type = N'COLUMN' , @level2name = N'resource';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'action' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'permissions' , @level2type = N'COLUMN' , @level2name = N'action';

CREATE TABLE pipeline_execution (
  execution_id nvarchar(64) NOT NULL, 
  resource_type nvarchar(32) NOT NULL, 
  resource_name nvarchar(256) NOT NULL, 
  namespace_id nvarchar(128), 
  version nvarchar(64), 
  status nvarchar(32) NOT NULL, 
  pipeline nvarchar(MAX) NOT NULL, 
  create_time bigint NOT NULL, 
  update_time bigint NOT NULL,
   PRIMARY KEY (execution_id)
);
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'AI资源发布审核Pipeline执行记录' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'pipeline_execution';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'执行ID' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'pipeline_execution' , @level2type = N'COLUMN' , @level2name = N'execution_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'资源类型' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'pipeline_execution' , @level2type = N'COLUMN' , @level2name = N'resource_type';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'资源名称' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'pipeline_execution' , @level2type = N'COLUMN' , @level2name = N'resource_name';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'命名空间ID' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'pipeline_execution' , @level2type = N'COLUMN' , @level2name = N'namespace_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'版本' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'pipeline_execution' , @level2type = N'COLUMN' , @level2name = N'version';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'执行状态' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'pipeline_execution' , @level2type = N'COLUMN' , @level2name = N'status';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'pipeline节点结果JSON' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'pipeline_execution' , @level2type = N'COLUMN' , @level2name = N'pipeline';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'创建时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'pipeline_execution' , @level2type = N'COLUMN' , @level2name = N'create_time';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'修改时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'pipeline_execution' , @level2type = N'COLUMN' , @level2name = N'update_time';

CREATE TABLE roles (
  username nvarchar(50) NOT NULL, 
  role nvarchar(50) NOT NULL
);
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'username' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'roles' , @level2type = N'COLUMN' , @level2name = N'username';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'role' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'roles' , @level2type = N'COLUMN' , @level2name = N'role';

CREATE TABLE tenant_capacity (
  id bigint IDENTITY (1, 1) NOT NULL, 
  tenant_id nvarchar(128) CONSTRAINT DF_tenant_capacity_tenant_id DEFAULT '' NOT NULL, 
  quota int CONSTRAINT DF_tenant_capacity_quota DEFAULT 0 NOT NULL, 
  usage int CONSTRAINT DF_tenant_capacity_usage DEFAULT 0 NOT NULL, 
  max_size int CONSTRAINT DF_tenant_capacity_max_size DEFAULT 0 NOT NULL, 
  max_aggr_count int CONSTRAINT DF_tenant_capacity_max_aggr_count DEFAULT 0 NOT NULL, 
  max_aggr_size int CONSTRAINT DF_tenant_capacity_max_aggr_size DEFAULT 0 NOT NULL, 
  max_history_count int CONSTRAINT DF_tenant_capacity_max_history_count DEFAULT 0 NOT NULL, 
  gmt_create datetime CONSTRAINT DF_tenant_capacity_gmt_create DEFAULT GETDATE() NOT NULL, 
  gmt_modified datetime CONSTRAINT DF_tenant_capacity_gmt_modified DEFAULT GETDATE() NOT NULL,
   PRIMARY KEY (id),
   CONSTRAINT uk_tenant_id UNIQUE (tenant_id)
);
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'租户容量信息表' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'tenant_capacity';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'主键ID' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'tenant_capacity' , @level2type = N'COLUMN' , @level2name = N'id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'Tenant ID' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'tenant_capacity' , @level2type = N'COLUMN' , @level2name = N'tenant_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'配额，0表示使用默认值' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'tenant_capacity' , @level2type = N'COLUMN' , @level2name = N'quota';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'使用量' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'tenant_capacity' , @level2type = N'COLUMN' , @level2name = N'usage';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'单个配置大小上限，单位为字节，0表示使用默认值' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'tenant_capacity' , @level2type = N'COLUMN' , @level2name = N'max_size';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'聚合子配置最大个数' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'tenant_capacity' , @level2type = N'COLUMN' , @level2name = N'max_aggr_count';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'单个聚合数据的子配置大小上限，单位为字节，0表示使用默认值' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'tenant_capacity' , @level2type = N'COLUMN' , @level2name = N'max_aggr_size';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'最大变更历史数量' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'tenant_capacity' , @level2type = N'COLUMN' , @level2name = N'max_history_count';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'创建时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'tenant_capacity' , @level2type = N'COLUMN' , @level2name = N'gmt_create';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'修改时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'tenant_capacity' , @level2type = N'COLUMN' , @level2name = N'gmt_modified';

CREATE TABLE tenant_info (
  id bigint IDENTITY (1, 1) NOT NULL, 
  kp nvarchar(128) NOT NULL, 
  tenant_id nvarchar(128) CONSTRAINT DF_tenant_info_tenant_id DEFAULT '', 
  tenant_name nvarchar(128) CONSTRAINT DF_tenant_info_tenant_name DEFAULT '', 
  tenant_desc nvarchar(256), 
  create_source nvarchar(32), 
  gmt_create bigint NOT NULL, 
  gmt_modified bigint NOT NULL,
   PRIMARY KEY (id)
);
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'tenant_info' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'tenant_info';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'id' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'tenant_info' , @level2type = N'COLUMN' , @level2name = N'id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'kp' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'tenant_info' , @level2type = N'COLUMN' , @level2name = N'kp';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'tenant_id' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'tenant_info' , @level2type = N'COLUMN' , @level2name = N'tenant_id';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'tenant_name' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'tenant_info' , @level2type = N'COLUMN' , @level2name = N'tenant_name';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'tenant_desc' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'tenant_info' , @level2type = N'COLUMN' , @level2name = N'tenant_desc';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'create_source' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'tenant_info' , @level2type = N'COLUMN' , @level2name = N'create_source';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'创建时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'tenant_info' , @level2type = N'COLUMN' , @level2name = N'gmt_create';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'修改时间' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'tenant_info' , @level2type = N'COLUMN' , @level2name = N'gmt_modified';

CREATE TABLE users (
  username nvarchar(50) NOT NULL, 
  password nvarchar(500) NOT NULL, 
  enabled bit NOT NULL,
   PRIMARY KEY (username)
);
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'username' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'users' , @level2type = N'COLUMN' , @level2name = N'username';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'password' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'users' , @level2type = N'COLUMN' , @level2name = N'password';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'enabled' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'users' , @level2type = N'COLUMN' , @level2name = N'enabled';

ALTER TABLE roles ADD CONSTRAINT idx_user_role UNIQUE (username, role);

ALTER TABLE ai_resource ADD CONSTRAINT uk_ai_resource_ns_name_type UNIQUE (namespace_id, name, type, c_from);

ALTER TABLE ai_resource_version ADD CONSTRAINT uk_ai_resource_ver_ns_name_type_ver UNIQUE (namespace_id, name, type, version);

ALTER TABLE config_info ADD CONSTRAINT uk_configinfo_datagrouptenant UNIQUE (data_id, group_id, tenant_id);

ALTER TABLE config_info_gray ADD CONSTRAINT uk_configinfogray_datagrouptenantgray UNIQUE (data_id, group_id, tenant_id, gray_name);

ALTER TABLE config_tags_relation ADD CONSTRAINT uk_configtagrelation_configidtag UNIQUE (id, tag_name, tag_type);

ALTER TABLE permissions ADD CONSTRAINT uk_role_permission UNIQUE (role, resource, action);

ALTER TABLE tenant_info ADD CONSTRAINT uk_tenant_info_kptenantid UNIQUE (kp, tenant_id);

CREATE NONCLUSTERED INDEX idx_ai_resource_gmt_modified ON ai_resource(gmt_modified);

CREATE NONCLUSTERED INDEX idx_ai_resource_name ON ai_resource(name);

CREATE NONCLUSTERED INDEX idx_ai_resource_type ON ai_resource(type);

CREATE NONCLUSTERED INDEX idx_ai_resource_ver_gmt_modified ON ai_resource_version(gmt_modified);

CREATE NONCLUSTERED INDEX idx_ai_resource_ver_name ON ai_resource_version(name);

CREATE NONCLUSTERED INDEX idx_ai_resource_ver_status ON ai_resource_version(status);

CREATE NONCLUSTERED INDEX idx_dataid_gmt_modified ON config_info_gray(data_id, gmt_modified);

CREATE NONCLUSTERED INDEX idx_did ON his_config_info(data_id);

CREATE NONCLUSTERED INDEX idx_gmt_create ON his_config_info(gmt_create);

CREATE NONCLUSTERED INDEX idx_gmt_modified ON config_info_gray(gmt_modified);

CREATE NONCLUSTERED INDEX idx_hci_gmt_modified ON his_config_info(gmt_modified);

CREATE NONCLUSTERED INDEX idx_tenant_id ON config_tags_relation(tenant_id);

CREATE NONCLUSTERED INDEX idx_ti_tenant_id ON tenant_info(tenant_id);










INSERT INTO roles (username, role) VALUES ('nacos', 'ROLE_ADMIN');


INSERT INTO tenant_info (kp, tenant_id, tenant_name, tenant_desc, create_source, gmt_create, gmt_modified) VALUES ('1', '69c4eecb-05bd-4041-81fe-1473f95f578c', 'develop', N'开发环境', 'nacos', 1677054668677, 1677054668677);
INSERT INTO tenant_info (kp, tenant_id, tenant_name, tenant_desc, create_source, gmt_create, gmt_modified) VALUES ('1', '1e017954-eb52-4d21-a843-0286d9013cf3', 'staging', N'测试环境', 'nacos', 1677054684715, 1677054684715);
INSERT INTO tenant_info (kp, tenant_id, tenant_name, tenant_desc, create_source, gmt_create, gmt_modified) VALUES ('1', 'f50f4948-3ca2-48af-8bb1-1a47950b503d', 'pre', N'预发环境', 'nacos', 1677054697235, 1677054697235);
INSERT INTO tenant_info (kp, tenant_id, tenant_name, tenant_desc, create_source, gmt_create, gmt_modified) VALUES ('1', '3baec428-9669-486c-b359-a76f7a1f1ac7', 'production', N'生产环境', 'nacos', 1677054708581, 1677054708581);

INSERT INTO users (username, password, enabled) VALUES ('nacos', '$2a$10$EuWPZHzz32dJN7jexM34MOeYirDdFAZm2kuWj7VEOJhhZkDrxfvUu', 1);

