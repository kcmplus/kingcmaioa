CREATE TABLE branch_table (
                              branch_id bigint NOT NULL,
                              xid nvarchar(128) NOT NULL,
                              transaction_id bigint,
                              resource_group_id nvarchar(32),
                              resource_id nvarchar(256),
                              branch_type nvarchar(8),
                              status tinyint,
                              client_id nvarchar(64),
                              application_data nvarchar(2000),
                              gmt_create datetime,
                              gmt_modified datetime,
                              PRIMARY KEY (branch_id)
);

CREATE TABLE config_info (
                             id bigint IDENTITY (1, 1) NOT NULL,
                             data_id nvarchar(255) NOT NULL,
                             group_id nvarchar(128),
                             content nvarchar(MAX) NOT NULL,
                             md5 nvarchar(32),
                             gmt_create datetime CONSTRAINT DF_config_info_gmt_create DEFAULT GETDATE() NOT NULL,
                             gmt_modified datetime CONSTRAINT DF_config_info_gmt_modified DEFAULT GETDATE() NOT NULL,
                             src_user nvarchar(MAX),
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
                                  src_user nvarchar(MAX),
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

CREATE TABLE distributed_lock (
                                  lock_key char(20) NOT NULL,
                                  lock_value nvarchar(20) NOT NULL,
                                  expire bigint,
                                  PRIMARY KEY (lock_key)
);

CREATE TABLE global_table (
                              xid nvarchar(128) NOT NULL,
                              transaction_id bigint,
                              status tinyint NOT NULL,
                              application_id nvarchar(32),
                              transaction_service_group nvarchar(32),
                              transaction_name nvarchar(128),
                              timeout int,
                              begin_time bigint,
                              application_data nvarchar(2000),
                              gmt_create datetime,
                              gmt_modified datetime,
                              PRIMARY KEY (xid)
);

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
                                CONSTRAINT uk_gc_g UNIQUE (group_id)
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
                                 src_user nvarchar(MAX),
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

CREATE TABLE lock_table (
                            row_key nvarchar(500) NOT NULL,
                            xid nvarchar(128),
                            transaction_id bigint,
                            branch_id bigint NOT NULL,
                            resource_id nvarchar(256),
                            table_name nvarchar(1000),
                            pk nvarchar(128),
                            status tinyint CONSTRAINT DF_lock_table_status DEFAULT 0 NOT NULL,
                            gmt_create datetime,
                            gmt_modified datetime,
                            PRIMARY KEY (row_key)
);
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'0:locked ,1:rollbacking' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'lock_table' , @level2type = N'COLUMN' , @level2name = N'status';

CREATE TABLE permissions (
                             role nvarchar(50) NOT NULL,
                             resource nvarchar(128) NOT NULL,
                             action nvarchar(8) NOT NULL
);
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'role' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'permissions' , @level2type = N'COLUMN' , @level2name = N'role';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'resource' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'permissions' , @level2type = N'COLUMN' , @level2name = N'resource';
EXEC sys.sp_addextendedproperty @name = N'MS_Description' , @value = N'action' , @level0type = N'SCHEMA' , @level0name = N'dbo' , @level1type = N'TABLE' , @level1name = N'permissions' , @level2type = N'COLUMN' , @level2name = N'action';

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
                                 CONSTRAINT uk_tc_t UNIQUE (tenant_id)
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

CREATE TABLE vgroup_table (
                              vGroup nvarchar(255),
                              namespace nvarchar(255),
                              cluster nvarchar(255)
);

ALTER TABLE roles ADD CONSTRAINT idx_r_ur UNIQUE (username, role);

ALTER TABLE vgroup_table ADD CONSTRAINT idx_vt_vnc UNIQUE (vGroup, namespace, cluster);

ALTER TABLE config_info ADD CONSTRAINT uk_ci_dgt UNIQUE (data_id, group_id, tenant_id);

ALTER TABLE config_info_gray ADD CONSTRAINT uk_cig_dgtg UNIQUE (data_id, group_id, tenant_id, gray_name);

ALTER TABLE config_tags_relation ADD CONSTRAINT uk_ctr_itt UNIQUE (id, tag_name, tag_type);

ALTER TABLE permissions ADD CONSTRAINT uk_p_rra UNIQUE (role, resource, action);

ALTER TABLE tenant_info ADD CONSTRAINT uk_ti_kt UNIQUE (kp, tenant_id);

CREATE NONCLUSTERED INDEX idx_bt_x ON branch_table(xid);

CREATE NONCLUSTERED INDEX idx_cig_dg ON config_info_gray(data_id, gmt_modified);

CREATE NONCLUSTERED INDEX idx_cig_g ON config_info_gray(gmt_modified);

CREATE NONCLUSTERED INDEX idx_ctr_t ON config_tags_relation(tenant_id);

CREATE NONCLUSTERED INDEX idx_gt_sg ON global_table(status, gmt_modified);

CREATE NONCLUSTERED INDEX idx_gt_t ON global_table(transaction_id);

CREATE NONCLUSTERED INDEX idx_hci_d ON his_config_info(data_id);

CREATE NONCLUSTERED INDEX idx_hci_g ON his_config_info(gmt_create);

CREATE NONCLUSTERED INDEX idx_hci_gm ON his_config_info(gmt_modified);

CREATE NONCLUSTERED INDEX idx_lt_b ON lock_table(branch_id);

CREATE NONCLUSTERED INDEX idx_lt_s ON lock_table(status);

CREATE NONCLUSTERED INDEX idx_lt_x ON lock_table(xid);

CREATE NONCLUSTERED INDEX idx_ti_t ON tenant_info(tenant_id);

INSERT INTO distributed_lock (lock_key, lock_value, expire) VALUES ('AsyncCommitting', ' ', 0);
INSERT INTO distributed_lock (lock_key, lock_value, expire) VALUES ('RetryCommitting', ' ', 0);
INSERT INTO distributed_lock (lock_key, lock_value, expire) VALUES ('RetryRollbacking', ' ', 0);
INSERT INTO distributed_lock (lock_key, lock_value, expire) VALUES ('TxTimeoutCheck', ' ', 0);

INSERT INTO roles (username, role) VALUES ('nacos', 'ROLE_ADMIN');

INSERT INTO tenant_info (kp, tenant_id, tenant_name, tenant_desc, create_source, gmt_create, gmt_modified) VALUES ('1', '69c4eecb-05bd-4041-81fe-1473f95f578c', 'develop', N'开发环境', 'nacos', 1677054668677, 1677054668677);
INSERT INTO tenant_info (kp, tenant_id, tenant_name, tenant_desc, create_source, gmt_create, gmt_modified) VALUES ('1', '1e017954-eb52-4d21-a843-0286d9013cf3', 'staging', N'测试环境', 'nacos', 1677054684715, 1677054684715);
INSERT INTO tenant_info (kp, tenant_id, tenant_name, tenant_desc, create_source, gmt_create, gmt_modified) VALUES ('1', 'f50f4948-3ca2-48af-8bb1-1a47950b503d', 'pre', N'预发环境', 'nacos', 1677054697235, 1677054697235);
INSERT INTO tenant_info (kp, tenant_id, tenant_name, tenant_desc, create_source, gmt_create, gmt_modified) VALUES ('1', '3baec428-9669-486c-b359-a76f7a1f1ac7', 'production', N'生产环境', 'nacos', 1677054708581, 1677054708581);

INSERT INTO users (username, password, enabled) VALUES ('nacos', '$2a$10$EuWPZHzz32dJN7jexM34MOeYirDdFAZm2kuWj7VEOJhhZkDrxfvUu', 1);

