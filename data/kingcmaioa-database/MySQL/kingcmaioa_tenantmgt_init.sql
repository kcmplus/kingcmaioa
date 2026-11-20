
SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for base_authorize
-- ----------------------------
DROP TABLE IF EXISTS `base_authorize`;
CREATE TABLE `base_authorize`  (
  `f_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '自然主键',
  `f_item_type` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '项目类型',
  `f_item_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '项目主键',
  `f_object_type` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '对象类型',
  `f_object_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '对象主键',
  `f_sort_code` bigint NULL DEFAULT NULL COMMENT '排序',
  `f_creator_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `f_creator_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `f_last_modify_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `f_last_modify_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改用户',
  `f_delete_time` datetime NULL DEFAULT NULL COMMENT '删除时间',
  `f_delete_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '删除用户',
  `f_delete_mark` int NULL DEFAULT NULL COMMENT '删除标志',
  PRIMARY KEY (`f_id`) USING BTREE,
  INDEX `i_ba_foi`(`f_object_id` ASC) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '操作权限' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of base_authorize
-- ----------------------------
INSERT INTO `base_authorize` VALUES ('751088959970345413', 'module', 'XTCD', 'role', '666911261245571844', NULL, '2025-10-23 16:59:25', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `base_authorize` VALUES ('751088960020677061', 'module', '643238393593952', 'role', '666911261245571844', NULL, '2025-10-23 16:59:25', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `base_authorize` VALUES ('751088960062620101', 'module', '643238393593925', 'role', '666911261245571844', NULL, '2025-10-23 16:59:25', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `base_authorize` VALUES ('751088960112951749', 'module', '643238393593938', 'role', '666911261245571844', NULL, '2025-10-23 16:59:25', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `base_authorize` VALUES ('751088960163283397', 'module', '643238393593953', 'role', '666911261245571844', NULL, '2025-10-23 16:59:25', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `base_authorize` VALUES ('751088960209420741', 'module', '643238393593954', 'role', '666911261245571844', NULL, '2025-10-23 16:59:25', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `base_authorize` VALUES ('751088960255558085', 'module', '643238393593955', 'role', '666911261245571844', NULL, '2025-10-23 16:59:25', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `base_authorize` VALUES ('751088960339444165', 'module', '643238393593927', 'role', '666911261245571844', NULL, '2025-10-23 16:59:25', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `base_authorize` VALUES ('751088960381387205', 'module', '643238393593926', 'role', '666911261245571844', NULL, '2025-10-23 16:59:25', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `base_authorize` VALUES ('751088960423330245', 'module', '643238393593928', 'role', '666911261245571844', NULL, '2025-10-23 16:59:25', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `base_authorize` VALUES ('751088960465273285', 'module', '643238393593939', 'role', '666911261245571844', NULL, '2025-10-23 16:59:25', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `base_authorize` VALUES ('751088960503022021', 'module', '643238393593948', 'role', '666911261245571844', NULL, '2025-10-23 16:59:25', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `base_authorize` VALUES ('751088960549159365', 'module', '643238393593957', 'role', '666911261245571844', NULL, '2025-10-23 16:59:25', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `base_authorize` VALUES ('751088960582713797', 'module', '643238393593967', 'role', '666911261245571844', NULL, '2025-10-23 16:59:25', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `base_authorize` VALUES ('751088960637239749', 'module', '643238393593941', 'role', '666911261245571844', NULL, '2025-10-23 16:59:25', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `base_authorize` VALUES ('751088960679182789', 'module', '643238393593942', 'role', '666911261245571844', NULL, '2025-10-23 16:59:25', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `base_authorize` VALUES ('751088960712737221', 'module', '643238393593946', 'role', '666911261245571844', NULL, '2025-10-23 16:59:25', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `base_authorize` VALUES ('751088960767263173', 'module', '643238393593944', 'role', '666911261245571844', NULL, '2025-10-23 16:59:25', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `base_authorize` VALUES ('751088960813400517', 'module', '643238393593932', 'role', '666911261245571844', NULL, '2025-10-23 16:59:25', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `base_authorize` VALUES ('751088960859537861', 'module', '643238393593950', 'role', '666911261245571844', NULL, '2025-10-23 16:59:25', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `base_authorize` VALUES ('751088960914063813', 'module', '643238393593951', 'role', '666911261245571844', NULL, '2025-10-23 16:59:25', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `base_authorize` VALUES ('751088960960201157', 'module', '643238393593960', 'role', '666911261245571844', NULL, '2025-10-23 16:59:25', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `base_authorize` VALUES ('751088960993755589', 'module', '643238393593959', 'role', '666911261245571844', NULL, '2025-10-23 16:59:25', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `base_authorize` VALUES ('751088961023115717', 'module', '643238393593968', 'role', '666911261245571844', NULL, '2025-10-23 16:59:25', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `base_authorize` VALUES ('751088961073447365', 'module', '643238393593969', 'role', '666911261245571844', NULL, '2025-10-23 16:59:25', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `base_authorize` VALUES ('751088961123779013', 'module', '643238393593970', 'role', '666911261245571844', NULL, '2025-10-23 16:59:25', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `base_authorize` VALUES ('751088961161527749', 'module', '643238393593971', 'role', '666911261245571844', NULL, '2025-10-23 16:59:25', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `base_authorize` VALUES ('751089035249713605', 'module', '643238393593952', 'role', '666911261245571845', NULL, '2025-10-23 16:59:43', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `base_authorize` VALUES ('751089035291656645', 'module', '643238393593953', 'role', '666911261245571845', NULL, '2025-10-23 16:59:43', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `base_authorize` VALUES ('751089035333599685', 'module', '643238393593954', 'role', '666911261245571845', NULL, '2025-10-23 16:59:43', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `base_authorize` VALUES ('751089035375542725', 'module', '643238393593955', 'role', '666911261245571845', NULL, '2025-10-23 16:59:43', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `base_authorize` VALUES ('751089035413291461', 'module', '643238393593925', 'role', '666911261245571845', NULL, '2025-10-23 16:59:43', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `base_authorize` VALUES ('751089035451040197', 'module', '643238393593927', 'role', '666911261245571845', NULL, '2025-10-23 16:59:43', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `base_authorize` VALUES ('751089035492983237', 'module', '643238393593926', 'role', '666911261245571845', NULL, '2025-10-23 16:59:43', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `base_authorize` VALUES ('751089035526537669', 'module', '643238393593928', 'role', '666911261245571845', NULL, '2025-10-23 16:59:43', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `base_authorize` VALUES ('751089035564286405', 'module', 'XTCD', 'role', '666911261245571845', NULL, '2025-10-23 16:59:43', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `base_authorize` VALUES ('751089052337308101', 'module', '643238393593955', 'role', '666911261245571846', NULL, '2025-10-23 16:59:47', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `base_authorize` VALUES ('751089052375056837', 'module', '643238393593952', 'role', '666911261245571846', NULL, '2025-10-23 16:59:47', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `base_authorize` VALUES ('751089052412805573', 'module', 'XTCD', 'role', '666911261245571846', NULL, '2025-10-23 16:59:47', '349057407209541', NULL, NULL, NULL, NULL, NULL);

-- ----------------------------
-- Table structure for base_db_link
-- ----------------------------
DROP TABLE IF EXISTS `base_db_link`;
CREATE TABLE `base_db_link`  (
  `f_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '自然主键',
  `f_full_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '连接名称',
  `f_db_type` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '连接驱动',
  `f_host` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '主机地址',
  `f_port` int NULL DEFAULT NULL COMMENT '端口',
  `f_user_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '用户',
  `f_password` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '密码',
  `f_service_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '服务名称',
  `f_description` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '描述或说明',
  `f_db_schema` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '模式',
  `f_table_space` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '表空间',
  `f_oracle_param` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'oracle连接参数',
  `f_oracle_extend` int NULL DEFAULT NULL COMMENT 'Oracle扩展开关 1:开启 0:关闭',
  `f_sort_code` bigint NULL DEFAULT NULL COMMENT '排序',
  `f_creator_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `f_creator_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `f_last_modify_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `f_last_modify_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改用户',
  `f_delete_time` datetime NULL DEFAULT NULL COMMENT '删除时间',
  `f_delete_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '删除用户',
  `f_delete_mark` int NULL DEFAULT NULL COMMENT '删除标志',
  `f_tenant_id` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  PRIMARY KEY (`f_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '数据连接' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of base_db_link
-- ----------------------------

-- ----------------------------
-- Table structure for base_message
-- ----------------------------
DROP TABLE IF EXISTS `base_message`;
CREATE TABLE `base_message`  (
  `f_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '自然主键',
  `f_type` int NULL DEFAULT NULL COMMENT '类型(1-公告 2-流程 3-系统 4-日程)',
  `f_title` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '标题',
  `f_flow_type` int NULL DEFAULT NULL COMMENT '流程类型(1:审批 2:委托)',
  `f_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '用户id',
  `f_is_read` int NULL DEFAULT NULL COMMENT '是否阅读',
  `f_read_time` datetime NULL DEFAULT NULL COMMENT '阅读时间',
  `f_read_count` int NULL DEFAULT NULL COMMENT '阅读次数',
  `f_sort_code` bigint NULL DEFAULT NULL COMMENT '排序',
  `f_creator_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `f_creator_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `f_last_modify_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `f_last_modify_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改用户',
  `f_delete_time` datetime NULL DEFAULT NULL COMMENT '删除时间',
  `f_delete_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '删除用户',
  `f_delete_mark` int NULL DEFAULT NULL COMMENT '删除标志',
  `f_body_text` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '内容',
  PRIMARY KEY (`f_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '消息实例' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of base_message
-- ----------------------------

-- ----------------------------
-- Table structure for base_module
-- ----------------------------
DROP TABLE IF EXISTS `base_module`;
CREATE TABLE `base_module`  (
  `f_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '自然主键',
  `f_parent_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '上级id',
  `f_type` int NULL DEFAULT NULL COMMENT '类型(1-目录 2-正文)',
  `f_full_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '名称',
  `f_en_code` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '编码（Key）',
  `f_system_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '应用id',
  `f_description` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '描述或说明',
  `f_enabled_mark` int NULL DEFAULT NULL COMMENT '有效标志(0-禁用，1-启用)',
  `f_sort_code` bigint NULL DEFAULT NULL COMMENT '排序',
  `f_creator_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `f_creator_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `f_last_modify_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `f_last_modify_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改用户',
  `f_delete_time` datetime NULL DEFAULT NULL COMMENT '删除时间',
  `f_delete_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '删除用户',
  `f_delete_mark` int NULL DEFAULT NULL COMMENT '删除标志',
  `f_category` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '平台分类（WEB，APP）',
  `f_url_address` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '功能地址',
  `f_page_address` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '页面地址',
  `f_icon` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '菜单图标',
  `f_link_target` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '链接目标',
  `f_property_json` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '扩展属性',
  `f_module_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '关联功能id',
  PRIMARY KEY (`f_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '应用菜单' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of base_module
-- ----------------------------
INSERT INTO `base_module` VALUES ('643238393593925', '-1', 1, '应用中心', 'appCenter', '309228585019769285', NULL, 1, 1, '2025-02-08 12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', '', '', 'icon-ym icon-ym-route-appCenter', '_self', '{\"moduleId\":\"\",\"iconBackgroundColor\":\"\",\"isTree\":0}', NULL);
INSERT INTO `base_module` VALUES ('643238393593926', '643238393593925', 2, '应用管理', 'appCenter.appManage', '309228585019769285', NULL, 1, 1, '2025-02-08 12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'appCenter/appManage', 'appCenter/appManage', 'icon-ym icon-ym-route-appManage', '_self', '{\"moduleId\":\"\",\"iconBackgroundColor\":\"\",\"isTree\":0}', NULL);
INSERT INTO `base_module` VALUES ('643238393593927', '643238393593925', 2, '数据源链接', 'appCenter.dataSource', '309228585019769285', NULL, 1, 0, '2025-02-08 12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'appCenter/dataSource', 'appCenter/dataSource', 'icon-ym icon-ym-route-dataSource', '_self', '{\"moduleId\":\"\",\"iconBackgroundColor\":\"\",\"isTree\":0}', NULL);
INSERT INTO `base_module` VALUES ('643238393593928', '643238393593925', 2, '应用审核', 'appCenter.appExamine', '309228585019769285', NULL, 1, 2, '2025-02-08 12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'appCenter/appExamine', 'appCenter/appExamine', 'icon-ym icon-ym-route-appExamine', '_self', '{\"moduleId\":\"\",\"iconBackgroundColor\":\"\",\"isTree\":0}', NULL);
INSERT INTO `base_module` VALUES ('643238393593932', '643238393593948', 2, '短信服务', 'msgCenter.sms', '309228585019769285', NULL, 1, 0, '2025-02-08 12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'msgCenter/sms', 'msgCenter/sms', 'icon-ym icon-ym-route-sms', '_self', '{\"moduleId\":\"\",\"iconBackgroundColor\":\"\",\"isTree\":0}', NULL);
INSERT INTO `base_module` VALUES ('643238393593938', '-1', 1, '系统管理', 'systemCenter', '309228585019769285', NULL, 1, 2, '2025-02-08 12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', '', '', 'icon-ym icon-ym-system', '_self', '{\"moduleId\":\"\",\"iconBackgroundColor\":\"\",\"isTree\":0}', NULL);
INSERT INTO `base_module` VALUES ('643238393593939', '643238393593938', 1, '用户权限', 'permission', '309228585019769285', NULL, 1, 0, '2025-02-08 12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', '', '', 'icon-ym icon-ym-permission', '_self', '{\"moduleId\":\"\",\"iconBackgroundColor\":\"\",\"isTree\":0}', NULL);
INSERT INTO `base_module` VALUES ('643238393593941', '643238393593939', 2, '用户管理', 'permission.user', '309228585019769285', NULL, 1, 1, '2025-02-08 12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'permission/user', 'permission/user', 'icon-ym icon-ym-user', '_self', '{\"moduleId\":\"\",\"iconBackgroundColor\":\"\",\"isTree\":0}', NULL);
INSERT INTO `base_module` VALUES ('643238393593942', '643238393593939', 2, '角色管理', 'permission.role', '309228585019769285', NULL, 1, 2, '2025-02-08 12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'permission/role', 'permission/role', 'icon-ym icon-ym-role', '_self', '{\"moduleId\":\"\",\"iconBackgroundColor\":\"\",\"isTree\":0}', NULL);
INSERT INTO `base_module` VALUES ('643238393593944', '643238393593939', 2, '权限管理', 'permission.auth', '309228585019769285', NULL, 1, 4, '2025-02-08 12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'permission/auth', 'permission/auth', 'icon-ym icon-ym-authorize', '_self', '{\"moduleId\":\"\",\"iconBackgroundColor\":\"\",\"isTree\":0}', NULL);
INSERT INTO `base_module` VALUES ('643238393593946', '643238393593939', 2, '菜单管理', 'permission.menu', '309228585019769285', NULL, 1, 3, '2025-02-08 12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'permission/menu', 'permission/menu', 'icon-ym icon-ym-route-menu', '_self', '{\"moduleId\":\"\",\"iconBackgroundColor\":\"\",\"isTree\":0}', NULL);
INSERT INTO `base_module` VALUES ('643238393593948', '643238393593938', 1, '消息中心', 'msgCenter', '309228585019769285', NULL, 1, 2, '2025-02-08 12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', '', '', 'icon-ym icon-ym-msgCenter', '_self', '{\"moduleId\":\"\",\"iconBackgroundColor\":\"\",\"isTree\":0}', NULL);
INSERT INTO `base_module` VALUES ('643238393593950', '643238393593948', 2, '消息模板', 'msgCenter.msgTemplate', '309228585019769285', NULL, 1, 1, '2025-02-08 12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'msgCenter/msgTemplate', 'msgCenter/msgTemplate', 'icon-ym icon-ym-msgTemplate', '_self', '{\"moduleId\":\"\",\"iconBackgroundColor\":\"\",\"isTree\":0}', NULL);
INSERT INTO `base_module` VALUES ('643238393593951', '643238393593948', 2, '发送配置', 'msgCenter.sendConfig', '309228585019769285', NULL, 1, 2, '2025-02-08 12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'msgCenter/sendConfig', 'msgCenter/sendConfig', 'icon-ym icon-ym-route-sendConfig', '_self', '{\"moduleId\":\"\",\"iconBackgroundColor\":\"\",\"isTree\":0}', NULL);
INSERT INTO `base_module` VALUES ('643238393593952', '-1', 1, '租户中心', 'tenantCenter', '309228585019769285', NULL, 1, 0, '2025-02-08 12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', '', '', 'icon-ym icon-ym-route-tenantManage', '_self', '{\"moduleId\":\"\",\"iconBackgroundColor\":\"\",\"isTree\":0}', NULL);
INSERT INTO `base_module` VALUES ('643238393593953', '643238393593952', 2, '租户管理', 'tenantCenter.tenantManage', '309228585019769285', NULL, 1, 1, '2025-02-08 12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'tenantCenter/tenantManage', 'tenantCenter/tenantManage', 'icon-ym icon-ym-route-tenantManage', '_self', '{\"moduleId\":\"\",\"iconBackgroundColor\":\"\",\"isTree\":0}', NULL);
INSERT INTO `base_module` VALUES ('643238393593954', '643238393593952', 2, '租户审核', 'tenantCenter.tenantExamine', '309228585019769285', NULL, 1, 2, '2025-02-08 12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'tenantCenter/tenantExamine', 'tenantCenter/tenantExamine', 'icon-ym icon-ym-route-tenantExamine', '_self', '{\"moduleId\":\"\",\"iconBackgroundColor\":\"\",\"isTree\":0}', NULL);
INSERT INTO `base_module` VALUES ('643238393593955', '643238393593952', 2, '租户应用', 'tenantCenter.tenantApp', '309228585019769285', NULL, 1, 3, '2025-02-08 12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'tenantCenter/tenantApp', 'tenantCenter/tenantApp', 'icon-ym icon-ym-route-tenantApp', '_self', '{\"moduleId\":\"\",\"iconBackgroundColor\":\"\",\"isTree\":0}', NULL);
INSERT INTO `base_module` VALUES ('643238393593957', '643238393593938', 1, '系统设置', 'sysConfig', '309228585019769285', NULL, 1, 3, '2025-02-08 12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', '', '', 'icon-ym icon-ym-sysConfig', '_self', '{\"moduleId\":\"\",\"iconBackgroundColor\":\"\",\"isTree\":0}', NULL);
INSERT INTO `base_module` VALUES ('643238393593959', '643238393593957', 2, '系统策略', 'sysConfig.strategy', '309228585019769285', NULL, 1, 1, '2025-02-08 12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'sysConfig/strategy', 'sysConfig/strategy', 'icon-ym icon-ym-route-strategy', '_self', '{\"moduleId\":\"\",\"iconBackgroundColor\":\"\",\"isTree\":0}', NULL);
INSERT INTO `base_module` VALUES ('643238393593960', '643238393593957', 2, '推送提醒', 'sysConfig.pushConfig', '309228585019769285', NULL, 1, 1, '2025-02-08 12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'sysConfig/pushConfig', 'sysConfig/pushConfig', 'icon-ym icon-ym-route-parameter', '_self', '{\"moduleId\":\"\",\"iconBackgroundColor\":\"\",\"isTree\":0}', NULL);
INSERT INTO `base_module` VALUES ('643238393593967', '643238393593938', 1, '系统日志', 'sysLog', '309228585019769285', NULL, 1, 4, '2025-02-08 12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', '', '', 'icon-ym icon-ym-route-sysLog', '_self', '{\"moduleId\":\"\",\"iconBackgroundColor\":\"\",\"isTree\":0}', NULL);
INSERT INTO `base_module` VALUES ('643238393593968', '643238393593967', 2, '登录日志', 'sysLog.loginLog', '309228585019769285', NULL, 1, 0, '2025-02-08 12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'sysLog/loginLog', 'sysLog/loginLog', 'icon-ym icon-ym-route-loginLog', '_self', '{\"moduleId\":\"\",\"iconBackgroundColor\":\"\",\"isTree\":0}', NULL);
INSERT INTO `base_module` VALUES ('643238393593969', '643238393593967', 2, '请求日志', 'sysLog.requestLog', '309228585019769285', NULL, 1, 1, '2025-02-08 12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'sysLog/requestLog', 'sysLog/requestLog', 'icon-ym icon-ym-route-requestLog', '_self', '{\"moduleId\":\"\",\"iconBackgroundColor\":\"\",\"isTree\":0}', NULL);
INSERT INTO `base_module` VALUES ('643238393593970', '643238393593967', 2, '操作日志', 'sysLog.operateLog', '309228585019769285', NULL, 1, 2, '2025-02-08 12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'sysLog/operateLog', 'sysLog/operateLog', 'icon-ym icon-ym-route-operateLog', '_self', '{\"moduleId\":\"\",\"iconBackgroundColor\":\"\",\"isTree\":0}', NULL);
INSERT INTO `base_module` VALUES ('643238393593971', '643238393593967', 2, '异常日志', 'sysLog.errorLog', '309228585019769285', NULL, 1, 3, '2025-02-08 12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'sysLog/errorLog', 'sysLog/errorLog', 'icon-ym icon-ym-route-errorLog', '_self', '{\"moduleId\":\"\",\"iconBackgroundColor\":\"\",\"isTree\":0}', NULL);

-- ----------------------------
-- Table structure for base_msg_account
-- ----------------------------
DROP TABLE IF EXISTS `base_msg_account`;
CREATE TABLE `base_msg_account`  (
  `f_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '主键id',
  `f_category` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '分类',
  `f_full_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '名称',
  `f_en_code` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '编码',
  `f_channel` int NULL DEFAULT NULL COMMENT '渠道',
  `f_sms_signature` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '短信签名',
  `f_app_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '应用ID',
  `f_app_secret` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '应用Secret',
  `f_end_point` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'EndPoint（阿里云）',
  `f_sdk_app_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'SDK AppID（腾讯云）',
  `f_app_key` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'AppKey（腾讯云）',
  `f_zone_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '地域域名（腾讯云）',
  `f_zone_param` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '地域参数（腾讯云）',
  `f_sort_code` bigint NULL DEFAULT NULL COMMENT '排序',
  `f_description` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '描述或说明',
  `f_enabled_mark` int NULL DEFAULT NULL COMMENT '有效标志(0-禁用，1-启用)',
  `f_creator_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `f_creator_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `f_last_modify_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `f_last_modify_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改用户',
  `f_delete_time` datetime NULL DEFAULT NULL COMMENT '删除时间',
  `f_delete_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '删除用户',
  `f_delete_mark` int NULL DEFAULT NULL COMMENT '删除标志',
  PRIMARY KEY (`f_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '账号配置表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of base_msg_account
-- ----------------------------

-- ----------------------------
-- Table structure for base_msg_send
-- ----------------------------
DROP TABLE IF EXISTS `base_msg_send`;
CREATE TABLE `base_msg_send`  (
  `f_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '主键id',
  `f_full_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '名称',
  `f_en_code` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '编码',
  `f_description` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '描述或说明',
  `f_enabled_mark` int NULL DEFAULT NULL COMMENT '有效标志(0-禁用，1-启用)',
  `f_sort_code` bigint NULL DEFAULT NULL COMMENT '排序',
  `f_creator_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `f_creator_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `f_last_modify_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `f_last_modify_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改用户',
  `f_delete_time` datetime NULL DEFAULT NULL COMMENT '删除时间',
  `f_delete_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '删除用户',
  `f_delete_mark` int NULL DEFAULT NULL COMMENT '删除标志',
  `f_template_type` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '模板类型',
  PRIMARY KEY (`f_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '消息发送配置表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of base_msg_send
-- ----------------------------
INSERT INTO `base_msg_send` VALUES ('1958820613007216640', '短信验证码', 'PZXTYZM001', '', 1, 0, '2025-08-22 17:16:42', '349057407209541', '2025-09-08 18:00:46', '349057407209541', NULL, NULL, NULL, '1');
INSERT INTO `base_msg_send` VALUES ('1965002519923003392', '应用审核通过提醒', 'ZXTYZM0010a9ab', '', 1, 0, '2025-09-08 18:41:23', '349057407209541', '2025-10-23 16:32:19', '349057407209541', NULL, NULL, NULL, '0');
INSERT INTO `base_msg_send` VALUES ('1965002819291451392', '应用审核拒绝提醒', 'ZXTYZM002', '', 1, 0, '2025-09-08 18:42:35', '349057407209541', '2025-10-23 16:32:30', '349057407209541', NULL, NULL, NULL, '0');
INSERT INTO `base_msg_send` VALUES ('392697159901795845', '密码过期提醒', 'PZXTXX001', '', 1, 0, '2023-02-07 17:38:21', '349057407209541', NULL, NULL, NULL, NULL, NULL, '1');

-- ----------------------------
-- Table structure for base_msg_send_template
-- ----------------------------
DROP TABLE IF EXISTS `base_msg_send_template`;
CREATE TABLE `base_msg_send_template`  (
  `f_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '主键id',
  `f_send_config_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '消息发送配置id',
  `f_message_type` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '消息类型',
  `f_template_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '消息模板id',
  `f_account_config_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '账号配置id',
  `f_description` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '描述或说明',
  `f_enabled_mark` int NULL DEFAULT NULL COMMENT '有效标志(0-禁用，1-启用)',
  `f_sort_code` bigint NULL DEFAULT NULL COMMENT '排序',
  `f_creator_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `f_creator_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `f_last_modify_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `f_last_modify_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改用户',
  `f_delete_time` datetime NULL DEFAULT NULL COMMENT '删除时间',
  `f_delete_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '删除用户',
  `f_delete_mark` int NULL DEFAULT NULL COMMENT '删除标志',
  PRIMARY KEY (`f_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '发送配置模板表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of base_msg_send_template
-- ----------------------------
INSERT INTO `base_msg_send_template` VALUES ('1964992295895961600', '1958820613007216640', '3', '1964992126580297728', '742738850631203525', NULL, 1, 0, '2025-09-08 18:00:46', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `base_msg_send_template` VALUES ('1965002785640550400', '1965002519923003392', '1', '1965001881575100416', '', NULL, 1, 0, '2025-09-08 18:42:27', '349057407209541', '2025-10-23 16:32:19', '349057407209541', NULL, NULL, NULL);
INSERT INTO `base_msg_send_template` VALUES ('1965002980591800320', '1965002819291451392', '1', '1965001881575100416', '', NULL, 1, 0, '2025-09-08 18:43:13', '349057407209541', '2025-10-23 16:32:30', '349057407209541', NULL, NULL, NULL);
INSERT INTO `base_msg_send_template` VALUES ('392697159947933189', '392697159901795845', '1', '392696570841159173', '', '', 1, 0, '2023-02-07 17:38:21', '349057407209541', NULL, NULL, NULL, NULL, NULL);

-- ----------------------------
-- Table structure for base_msg_sms_field
-- ----------------------------
DROP TABLE IF EXISTS `base_msg_sms_field`;
CREATE TABLE `base_msg_sms_field`  (
  `f_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '主键id',
  `f_template_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '消息模板id',
  `f_field_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '参数id',
  `f_sms_field` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '短信变量',
  `f_field` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '参数',
  `f_is_title` int NULL DEFAULT NULL COMMENT '是否标题',
  `f_enabled_mark` int NULL DEFAULT NULL COMMENT '有效标志(0-禁用，1-启用)',
  `f_creator_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `f_creator_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `f_last_modify_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `f_last_modify_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改用户',
  `f_delete_time` datetime NULL DEFAULT NULL COMMENT '删除时间',
  `f_delete_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '删除用户',
  `f_delete_mark` int NULL DEFAULT NULL COMMENT '删除标志',
  `f_sort_code` bigint NULL DEFAULT NULL COMMENT '排序',
  `f_tenant_id` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  PRIMARY KEY (`f_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '短信变量表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of base_msg_sms_field
-- ----------------------------
INSERT INTO `base_msg_sms_field` VALUES ('1964992127813423104', '1964992126580297728', '8b049e', 'code', '@mobileCode', NULL, 1, '2025-09-08 18:00:06', '349057407209541', NULL, NULL, NULL, NULL, NULL, 0, NULL);
INSERT INTO `base_msg_sms_field` VALUES ('1980525425658564608', '1980525425205579776', 'd43ebb', '账号', '@appAccount', NULL, 1, '2025-10-21 14:43:53', '349057407209541', NULL, NULL, NULL, NULL, NULL, 0, NULL);

-- ----------------------------
-- Table structure for base_msg_template
-- ----------------------------
DROP TABLE IF EXISTS `base_msg_template`;
CREATE TABLE `base_msg_template`  (
  `f_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '主键id',
  `f_full_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '名称',
  `f_en_code` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '编码',
  `f_message_type` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '消息类型',
  `f_title` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '消息标题',
  `f_content` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '消息内容',
  `f_template_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '模板编号',
  `f_description` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '描述或说明',
  `f_enabled_mark` int NULL DEFAULT NULL COMMENT '有效标志(0-禁用，1-启用)',
  `f_sort_code` bigint NULL DEFAULT NULL COMMENT '排序',
  `f_creator_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `f_creator_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `f_last_modify_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `f_last_modify_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改用户',
  `f_delete_time` datetime NULL DEFAULT NULL COMMENT '删除时间',
  `f_delete_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '删除用户',
  `f_delete_mark` int NULL DEFAULT NULL COMMENT '删除标志',
  `f_template_type` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '模板类型',
  PRIMARY KEY (`f_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '消息模板表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of base_msg_template
-- ----------------------------
INSERT INTO `base_msg_template` VALUES ('1964992126580297728', '短信验证码', 'PZXTYZM001', '3', '', '', 'SMS_215705014', '', 1, 0, '2025-09-08 18:00:05', '349057407209541', NULL, NULL, NULL, NULL, NULL, '1');
INSERT INTO `base_msg_template` VALUES ('1965001881575100416', '应用审核通过提醒', 'XTYY001', '1', '恭喜您，申请的{@appName}已审核通过，请用账号：{@appAccount}，密码： {@appPwd}登录。', '{@appName}{@appAccount}{@TenantID}{@appPwd}', '', '', 1, 0, '2025-09-08 18:38:51', '349057407209541', '2025-10-23 16:32:07', '349057407209541', NULL, NULL, NULL, '0');
INSERT INTO `base_msg_template` VALUES ('1965001927985074176', '应用审核拒绝提醒', 'XTYY002', '1', '很遗憾，您申请的{@appName}申请失败！失败原因：{@appReason}', '{@appName}{@appName}{@appName}{@appReason}', '', '', 1, 0, '2025-09-08 18:39:02', '349057407209541', '2025-10-23 16:32:00', '349057407209541', NULL, NULL, NULL, '0');
INSERT INTO `base_msg_template` VALUES ('392696570841159173', '密码过期提醒', 'XTXXTX001', '1', '当前密码即将过期，请尽快修改', '当前密码即将过期，请尽快修改', '', '', 1, 0, '2023-02-07 17:36:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, '1');

-- ----------------------------
-- Table structure for base_msg_template_param
-- ----------------------------
DROP TABLE IF EXISTS `base_msg_template_param`;
CREATE TABLE `base_msg_template_param`  (
  `f_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '主键id',
  `f_template_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '消息模板id',
  `f_field` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '参数名称',
  `f_field_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '参数说明',
  `f_enabled_mark` int NULL DEFAULT NULL COMMENT '有效标志(0-禁用，1-启用)',
  `f_creator_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `f_creator_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `f_last_modify_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `f_last_modify_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改用户',
  `f_delete_time` datetime NULL DEFAULT NULL COMMENT '删除时间',
  `f_delete_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '删除用户',
  `f_delete_mark` int NULL DEFAULT NULL COMMENT '删除标志',
  `f_sort_code` bigint NULL DEFAULT NULL COMMENT '排序',
  `f_tenant_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  PRIMARY KEY (`f_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '消息模板参数表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of base_msg_template_param
-- ----------------------------
INSERT INTO `base_msg_template_param` VALUES ('1964992126802595840', '1964992126580297728', '@appName', '应用名称', 1, '2025-09-08 18:00:05', '349057407209541', NULL, NULL, NULL, NULL, NULL, 0, NULL);
INSERT INTO `base_msg_template_param` VALUES ('1964992127507238912', '1964992126580297728', '@appAccount', '账号', 1, '2025-09-08 18:00:06', '349057407209541', NULL, NULL, NULL, NULL, NULL, 0, NULL);
INSERT INTO `base_msg_template_param` VALUES ('1964992127595319296', '1964992126580297728', '@appPwd', '密码', 1, '2025-09-08 18:00:06', '349057407209541', NULL, NULL, NULL, NULL, NULL, 0, NULL);
INSERT INTO `base_msg_template_param` VALUES ('1964992127654039552', '1964992126580297728', '@appReason', '审批意见', 1, '2025-09-08 18:00:06', '349057407209541', NULL, NULL, NULL, NULL, NULL, 0, NULL);
INSERT INTO `base_msg_template_param` VALUES ('1964992127746314240', '1964992126580297728', '@appLocation', '登录地址', 1, '2025-09-08 18:00:06', '349057407209541', NULL, NULL, NULL, NULL, NULL, 0, NULL);
INSERT INTO `base_msg_template_param` VALUES ('1964992127746314241', '1964992126580297728', '@mobileCode', '验证码', 1, '2025-09-08 18:00:06', '349057407209541', NULL, NULL, NULL, NULL, NULL, 0, NULL);
INSERT INTO `base_msg_template_param` VALUES ('544877189365878', '392696570841159173', '@Title', '标题', 1, '2023-06-05 15:01:51', '349057407209541', NULL, NULL, NULL, NULL, NULL, 0, NULL);
INSERT INTO `base_msg_template_param` VALUES ('544877189365879', '392696570841159173', '@CreatorUserName', '创建人', 0, '2023-06-05 15:01:51', '349057407209541', NULL, NULL, NULL, NULL, NULL, 0, NULL);
INSERT INTO `base_msg_template_param` VALUES ('544877189365880', '392696570841159173', '@SendTime', '发送时间', 0, '2023-06-05 15:01:51', '349057407209541', NULL, NULL, NULL, NULL, NULL, 0, NULL);
INSERT INTO `base_msg_template_param` VALUES ('751082062600995013', '1965001927985074176', '@appName', '应用名称', 1, '2025-10-23 16:32:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO `base_msg_template_param` VALUES ('751082062600995014', '1965001927985074176', '@appAccount', '账号', 1, '2025-10-23 16:32:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO `base_msg_template_param` VALUES ('751082062600995015', '1965001927985074176', '@appPwd', '密码', 1, '2025-10-23 16:32:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO `base_msg_template_param` VALUES ('751082062600995016', '1965001927985074176', '@appReason', '审批意见', 1, '2025-10-23 16:32:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO `base_msg_template_param` VALUES ('751082062600995017', '1965001927985074176', '@appLocation', '登录地址', 1, '2025-10-23 16:32:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO `base_msg_template_param` VALUES ('751082062600995018', '1965001927985074176', '@TenantID', '租户号', 1, '2025-10-23 16:32:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO `base_msg_template_param` VALUES ('751082091994677445', '1965001881575100416', '@appName', '应用名称', 1, '2025-10-23 16:32:07', '349057407209541', NULL, NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO `base_msg_template_param` VALUES ('751082091994677446', '1965001881575100416', '@appAccount', '账号', 1, '2025-10-23 16:32:07', '349057407209541', NULL, NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO `base_msg_template_param` VALUES ('751082091994677447', '1965001881575100416', '@appPwd', '密码', 1, '2025-10-23 16:32:07', '349057407209541', NULL, NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO `base_msg_template_param` VALUES ('751082091994677448', '1965001881575100416', '@appReason', '审批意见', 1, '2025-10-23 16:32:07', '349057407209541', NULL, NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO `base_msg_template_param` VALUES ('751082091994677449', '1965001881575100416', '@appLocation', '登录地址', 1, '2025-10-23 16:32:07', '349057407209541', NULL, NULL, NULL, NULL, NULL, NULL, '0');

-- ----------------------------
-- Table structure for base_role
-- ----------------------------
DROP TABLE IF EXISTS `base_role`;
CREATE TABLE `base_role`  (
  `f_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '自然主键',
  `f_full_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '角色名称',
  `f_en_code` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '角色编号',
  `f_type` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '角色类型：user,Organize,Position',
  `f_property_json` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '扩展属性',
  `f_global_mark` int NULL DEFAULT NULL COMMENT '是否系统：1是，其他不是',
  `f_description` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '描述或说明',
  `f_enabled_mark` int NULL DEFAULT NULL COMMENT '有效标志(0-禁用，1-启用)',
  `f_sort_code` bigint NULL DEFAULT NULL COMMENT '排序',
  `f_creator_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `f_creator_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `f_last_modify_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `f_last_modify_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改用户',
  `f_delete_time` datetime NULL DEFAULT NULL COMMENT '删除时间',
  `f_delete_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '删除用户',
  `f_delete_mark` int NULL DEFAULT NULL COMMENT '删除标志',
  PRIMARY KEY (`f_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '系统角色' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of base_role
-- ----------------------------
INSERT INTO `base_role` VALUES ('666911261245571844', '管理员', 'manager', 'user', NULL, 1, '系统内置的管理员角色，不可删除修改', 1, 0, '2025-03-05 10:07:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `base_role` VALUES ('666911261245571845', '运营者', 'operater', 'user', NULL, 1, '系统内置的开发者角色，不可删除修改', 1, 0, '2025-03-05 10:07:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `base_role` VALUES ('666911261245571846', '租户', 'tenant', 'user', NULL, 1, '系统内置的使用者角色，不可删除修改', 1, 0, '2025-03-05 10:07:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);

-- ----------------------------
-- Table structure for base_sys_config
-- ----------------------------
DROP TABLE IF EXISTS `base_sys_config`;
CREATE TABLE `base_sys_config`  (
  `f_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '自然主键',
  `f_full_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '名称',
  `f_key` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '键',
  `f_value` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '值',
  `f_category` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '分类',
  `f_sort_code` bigint NULL DEFAULT NULL COMMENT '排序',
  `f_creator_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `f_creator_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `f_last_modify_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `f_last_modify_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改用户',
  `f_delete_time` datetime NULL DEFAULT NULL COMMENT '删除时间',
  `f_delete_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '删除用户',
  `f_delete_mark` int NULL DEFAULT NULL COMMENT '删除标志',
  PRIMARY KEY (`f_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '系统配置' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of base_sys_config
-- ----------------------------
INSERT INTO `base_sys_config` VALUES ('751082841592299717', NULL, 'mandatoryModificationOfInitialPassword', '0', 'SysConfig', NULL, '2025-10-23 16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `base_sys_config` VALUES ('751082841592299718', NULL, 'lastLoginTimeSwitch', '0', 'SysConfig', NULL, '2025-10-23 16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `base_sys_config` VALUES ('751082841592299719', NULL, 'passwordLengthMinNumber', '6', 'SysConfig', NULL, '2025-10-23 16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `base_sys_config` VALUES ('751082841592299720', NULL, 'isLog', '1', 'SysConfig', NULL, '2025-10-23 16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `base_sys_config` VALUES ('751082841592299721', NULL, 'pageSize', '30', 'SysConfig', NULL, '2025-10-23 16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `base_sys_config` VALUES ('751082841592299722', NULL, 'containsNumbers', '1', 'SysConfig', NULL, '2025-10-23 16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `base_sys_config` VALUES ('751082841592299723', NULL, 'orgLevel', '9', 'SysConfig', NULL, '2025-10-23 16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `base_sys_config` VALUES ('751082841592299724', NULL, 'lockType', '2', 'SysConfig', NULL, '2025-10-23 16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `base_sys_config` VALUES ('751082841592299725', NULL, 'passwordStrengthLimit', '1', 'SysConfig', NULL, '2025-10-23 16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `base_sys_config` VALUES ('751082841592299726', NULL, 'delegateScope', '1', 'SysConfig', NULL, '2025-10-23 16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `base_sys_config` VALUES ('751082841592299727', NULL, 'approvedApplyMsgConfig', '{\"on\":1,\"msgId\":\"1965002519923003392\",\"msgName\":\"应用审核通过提醒\",\"templateJson\":[{\"id\":\"1965002785640550400\",\"toUser\":null,\"paramJson\":[{\"field\":\"@appName\",\"fieldName\":\"应用名称\",\"relationField\":null,\"id\":null,\"isSubTable\":false,\"msgTemplateId\":\"1965002785640550400\"},{\"field\":\"@appAccount\",\"fieldName\":\"账号\",\"relationField\":null,\"id\":null,\"isSubTable\":false,\"msgTemplateId\":\"1965002785640550400\"},{\"field\":\"@appPwd\",\"fieldName\":\"密码\",\"relationField\":null,\"id\":null,\"isSubTable\":false,\"msgTemplateId\":\"1965002785640550400\"},{\"field\":\"@TenantID\",\"fieldName\":\"租户号\",\"relationField\":null,\"id\":null,\"isSubTable\":false,\"msgTemplateId\":\"1965002785640550400\"}],\"msgTemplateName\":\"应用审核通过提醒\",\"value\":null,\"sendConfigId\":\"1965002519923003392\",\"messageType\":\"1\",\"templateId\":\"1965001881575100416\",\"accountConfigId\":\"\"}]}', 'SysConfig', NULL, '2025-10-23 16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `base_sys_config` VALUES ('751082841592299728', NULL, 'rejectApplyMsgConfig', '{\"on\":1,\"msgId\":\"1965002819291451392\",\"msgName\":\"应用审核拒绝提醒\",\"templateJson\":[{\"id\":\"1965002980591800320\",\"toUser\":null,\"paramJson\":[{\"field\":\"@appName\",\"fieldName\":\"应用名称\",\"relationField\":null,\"id\":null,\"isSubTable\":false,\"msgTemplateId\":\"1965002980591800320\"},{\"field\":\"@appAccount\",\"fieldName\":\"账号\",\"relationField\":null,\"id\":null,\"isSubTable\":false,\"msgTemplateId\":\"1965002980591800320\"},{\"field\":\"@appPwd\",\"fieldName\":\"密码\",\"relationField\":null,\"id\":null,\"isSubTable\":false,\"msgTemplateId\":\"1965002980591800320\"},{\"field\":\"@TenantID\",\"fieldName\":\"租户号\",\"relationField\":null,\"id\":null,\"isSubTable\":false,\"msgTemplateId\":\"1965002980591800320\"}],\"msgTemplateName\":\"应用审核通过提醒\",\"value\":null,\"sendConfigId\":\"1965002819291451392\",\"messageType\":\"1\",\"templateId\":\"1965001881575100416\",\"accountConfigId\":\"\"}]}', 'SysConfig', NULL, '2025-10-23 16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `base_sys_config` VALUES ('751082841592299729', NULL, 'duration', '60', 'SysConfig', NULL, '2025-10-23 16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `base_sys_config` VALUES ('751082841592299730', NULL, 'orgNotCheck', '1', 'SysConfig', NULL, '2025-10-23 16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `base_sys_config` VALUES ('751082841592299731', NULL, 'sysPositionName', '默认岗位', 'SysConfig', NULL, '2025-10-23 16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `base_sys_config` VALUES ('751082841592299732', NULL, 'updateCycle', '1', 'SysConfig', NULL, '2025-10-23 16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `base_sys_config` VALUES ('751082841592299733', NULL, 'lockTime', '1', 'SysConfig', NULL, '2025-10-23 16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `base_sys_config` VALUES ('751082841592299734', NULL, 'passwordIsUpdatedRegularly', '0', 'SysConfig', NULL, '2025-10-23 16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `base_sys_config` VALUES ('751082841592299735', NULL, 'openAccountMsgConfig', '{\"on\":0,\"msgId\":\"742751625331948229\",\"msgName\":\"申请租户验证码\",\"templateJson\":[{\"id\":\"742751625487137477\",\"toUser\":null,\"paramJson\":[{\"field\":\"@appName\",\"fieldName\":\"应用名称\",\"relationField\":null,\"id\":null,\"isSubTable\":false,\"msgTemplateId\":\"742751625487137477\"}],\"msgTemplateName\":\"申请租户验证码\",\"sendConfigId\":\"742751625331948229\",\"messageType\":\"短信\",\"templateId\":\"742741634634037957\",\"accountConfigId\":\"742738850631203525\"}]}', 'SysConfig', NULL, '2025-10-23 16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `base_sys_config` VALUES ('751082841592299736', NULL, 'passwordLengthMin', '1', 'SysConfig', NULL, '2025-10-23 16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `base_sys_config` VALUES ('751082841592299737', NULL, 'disableOldPassword', '0', 'SysConfig', NULL, '2025-10-23 16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `base_sys_config` VALUES ('751082841592299738', NULL, 'includeUppercaseLetters', '1', 'SysConfig', NULL, '2025-10-23 16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `base_sys_config` VALUES ('751082841592299739', NULL, 'positionLevel', '9', 'SysConfig', NULL, '2025-10-23 16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `base_sys_config` VALUES ('751082841592299740', NULL, 'flowTodo', '0', 'SysConfig', NULL, '2025-10-23 16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `base_sys_config` VALUES ('751082841592299741', NULL, 'newUserDefaultPassword', '0000', 'SysConfig', NULL, '2025-10-23 16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `base_sys_config` VALUES ('751082841592299742', NULL, 'proxyScope', '1', 'SysConfig', NULL, '2025-10-23 16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `base_sys_config` VALUES ('751082841592299743', NULL, 'updateInAdvance', '1', 'SysConfig', NULL, '2025-10-23 16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `base_sys_config` VALUES ('751082841592299744', NULL, 'enableVerificationCode', '0', 'SysConfig', NULL, '2025-10-23 16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `base_sys_config` VALUES ('751082841592299745', NULL, 'tokenTimeout', '900', 'SysConfig', NULL, '2025-10-23 16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `base_sys_config` VALUES ('751082841592299746', NULL, 'whiteListIp', '192.168.0.1,192.168.0.2,192.168.0.3,192.168.0.4,192.168.0.5,192.168.0.6,192.168.20.116,192.168.20.128,192.168.20.119', 'SysConfig', NULL, '2025-10-23 16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `base_sys_config` VALUES ('751082841592299747', NULL, 'whitelistSwitch', '0', 'SysConfig', NULL, '2025-10-23 16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `base_sys_config` VALUES ('751082841592299748', NULL, 'passwordErrorsNumber', '3', 'SysConfig', NULL, '2025-10-23 16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `base_sys_config` VALUES ('751082841592299749', NULL, 'verificationCodeNumber', '3', 'SysConfig', NULL, '2025-10-23 16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `base_sys_config` VALUES ('751082841592299750', NULL, 'addSignLevel', '1', 'SysConfig', NULL, '2025-10-23 16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `base_sys_config` VALUES ('751082841592299751', NULL, 'approvedTenantMsgConfig', '{\"on\":0,\"msgId\":\"741937530668061445\",\"msgName\":\"应用审核拒绝提醒\",\"templateJson\":[{\"id\":\"741937530710004485\",\"toUser\":null,\"paramJson\":[],\"msgTemplateName\":\"应用审核通过提醒\",\"sendConfigId\":\"741937530668061445\",\"messageType\":\"1\",\"templateId\":\"1965001881575100416\",\"accountConfigId\":\"\"}]}', 'SysConfig', NULL, '2025-10-23 16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `base_sys_config` VALUES ('751082841592299752', NULL, 'lastLoginTime', '1', 'SysConfig', NULL, '2025-10-23 16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `base_sys_config` VALUES ('751082841592299753', NULL, 'defaultView', 'dayGridMonth', 'SysConfig', NULL, '2025-10-23 16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `base_sys_config` VALUES ('751082841592299754', NULL, 'includeLowercaseLetters', '1', 'SysConfig', NULL, '2025-10-23 16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `base_sys_config` VALUES ('751082841592299755', NULL, 'firstDay', '0', 'SysConfig', NULL, '2025-10-23 16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `base_sys_config` VALUES ('751082841592299756', NULL, 'disableTheNumberOfOldPasswords', '3', 'SysConfig', NULL, '2025-10-23 16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `base_sys_config` VALUES ('751082841592299757', NULL, 'containsCharacters', '1', 'SysConfig', NULL, '2025-10-23 16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `base_sys_config` VALUES ('751082841592299758', NULL, 'singleLogin', '2', 'SysConfig', NULL, '2025-10-23 16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `base_sys_config` VALUES ('751082841592299759', NULL, 'showLunarCalendar', 'false', 'SysConfig', NULL, '2025-10-23 16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `base_sys_config` VALUES ('751082841592299760', NULL, 'delegateAck', '0', 'SysConfig', NULL, '2025-10-23 16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `base_sys_config` VALUES ('751082841592299761', NULL, 'sysTheme', '1', 'SysConfig', NULL, '2025-10-23 16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `base_sys_config` VALUES ('751082841592299762', NULL, 'flowSign', '0', 'SysConfig', NULL, '2025-10-23 16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `base_sys_config` VALUES ('751082841592299763', NULL, 'proxyAck', '0', 'SysConfig', NULL, '2025-10-23 16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `base_sys_config` VALUES ('751082841592299764', NULL, 'rejectTenantMsgConfig', '{\"on\":0,\"msgId\":\"741980230763156229\",\"msgName\":\"应用审核通过提醒2432432\",\"templateJson\":[{\"id\":\"1972231842178404352\",\"toUser\":null,\"paramJson\":[],\"msgTemplateName\":\"应用审核通过提醒\",\"sendConfigId\":\"741980230763156229\",\"messageType\":\"1\",\"templateId\":\"1965001881575100416\",\"accountConfigId\":\"\"},{\"id\":\"1972231842216153088\",\"toUser\":null,\"paramJson\":[],\"msgTemplateName\":\"短信验证码自定义\",\"sendConfigId\":\"741980230763156229\",\"messageType\":\"3\",\"templateId\":\"741937313159844613\",\"accountConfigId\":\"739817161899378757\"}]}', 'SysConfig', NULL, '2025-10-23 16:35:06', '349057407209541', NULL, NULL, NULL, NULL, NULL);

-- ----------------------------
-- Table structure for base_sys_log
-- ----------------------------
DROP TABLE IF EXISTS `base_sys_log`;
CREATE TABLE `base_sys_log`  (
  `f_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '自然主键',
  `f_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '用户主键',
  `f_user_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '用户主键',
  `f_type` int NULL DEFAULT NULL COMMENT '日志类型',
  `f_level` int NULL DEFAULT NULL COMMENT '日志级别',
  `f_ip_address` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'IP地址',
  `f_ip_address_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'IP所在城市',
  `f_request_url` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '请求地址',
  `f_request_method` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '请求方法',
  `f_request_duration` int NULL DEFAULT NULL COMMENT '请求耗时',
  `f_json` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '日志内容',
  `f_plat_form` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '平台设备',
  `f_creator_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `f_last_modify_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `f_last_modify_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改用户',
  `f_delete_time` datetime NULL DEFAULT NULL COMMENT '删除时间',
  `f_delete_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '删除用户',
  `f_delete_mark` int NULL DEFAULT NULL COMMENT '删除标志',
  `f_module_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '功能主键',
  `f_module_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '功能名称',
  `f_object_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '对象Id',
  `f_description` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '描述或说明',
  `f_sort_code` bigint NULL DEFAULT NULL COMMENT '排序',
  `f_creator_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `f_browser` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '浏览器',
  `f_request_param` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '请求参数',
  `f_request_target` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '请求方法',
  `f_login_mark` int NULL DEFAULT NULL COMMENT '是否登录成功标志',
  `f_login_type` int NULL DEFAULT NULL COMMENT '登录类型',
  PRIMARY KEY (`f_id`) USING BTREE,
  INDEX `i_bsl_ft_frm_fru_fct`(`f_type` ASC, `f_request_method` ASC, `f_request_url` ASC, `f_creator_time` ASC) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '系统日志' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of base_sys_log
-- ----------------------------

-- ----------------------------
-- Table structure for base_tenant
-- ----------------------------
DROP TABLE IF EXISTS `base_tenant`;
CREATE TABLE `base_tenant`  (
  `f_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '自然主键',
  `f_en_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '租户号',
  `f_company_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '企业名称',
  `f_description` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '描述',
  `f_sort_code` bigint NULL DEFAULT 0 COMMENT '排序',
  `f_enabled_mark` int NULL DEFAULT NULL COMMENT '有效标志',
  `f_creator_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `f_creator_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `f_last_modify_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `f_last_modify_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改用户',
  `f_delete_mark` int NULL DEFAULT NULL COMMENT '删除标志',
  `f_delete_time` datetime NULL DEFAULT NULL COMMENT '删除时间',
  `f_delete_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '删除用户',
  `f_is_main` int NULL DEFAULT NULL COMMENT '是否主租户',
  `f_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '租户账号',
  `f_mobile` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '手机号',
  `f_user_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '联系人',
  `f_start_time` datetime NULL DEFAULT NULL COMMENT '起始时间',
  `f_end_time` datetime NULL DEFAULT NULL COMMENT '过期时间',
  PRIMARY KEY (`f_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '租户表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of base_tenant
-- ----------------------------
INSERT INTO `base_tenant` VALUES ('728637470207422468', 'defaulttenant', '主租户', '', 0, 1, '2025-08-22 16:03:36', '349057407209541', '2025-08-22 16:03:41', '349057407209541', NULL, NULL, NULL, 1, '349057407209541', '15563956587', '李白', '2025-08-09 11:34:38', '2025-12-09 11:34:38');

-- ----------------------------
-- Table structure for base_tenant_account_relation
-- ----------------------------
DROP TABLE IF EXISTS `base_tenant_account_relation`;
CREATE TABLE `base_tenant_account_relation`  (
  `f_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '主键',
  `f_app_id` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '目标应用',
  `f_source_tenant_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '来源租户号',
  `f_target_tenant_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '目标租户号',
  `f_source_account` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '来源第三方系统账号',
  `f_target_account` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '目标第三方系统账号',
  `f_creator_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `f_creator_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `f_last_modify_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `f_last_modify_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改用户',
  `f_delete_time` datetime NULL DEFAULT NULL COMMENT '删除时间',
  `f_delete_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '删除用户',
  `f_delete_mark` int NULL DEFAULT NULL COMMENT '删除标志',
  `f_sort_code` bigint NULL DEFAULT NULL COMMENT '排序',
  PRIMARY KEY (`f_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '租户企业账号关系表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of base_tenant_account_relation
-- ----------------------------

-- ----------------------------
-- Table structure for base_tenant_app
-- ----------------------------
DROP TABLE IF EXISTS `base_tenant_app`;
CREATE TABLE `base_tenant_app`  (
  `f_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '主键',
  `f_full_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '应用名称',
  `f_en_code` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '应用编号',
  `f_icon` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '系统图标',
  `f_description` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '描述或说明',
  `f_enabled_mark` int NULL DEFAULT NULL COMMENT '有效标志(0-禁用，1-启用)',
  `f_creator_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `f_creator_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `f_last_modify_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `f_last_modify_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改用户',
  `f_delete_time` datetime NULL DEFAULT NULL COMMENT '删除时间',
  `f_delete_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '删除用户',
  `f_delete_mark` int NULL DEFAULT NULL COMMENT '删除标志',
  `f_mode` int NULL DEFAULT NULL COMMENT '租户模式（0-无租户，1-多租户）',
  `f_quarantine_mode` int NULL DEFAULT NULL COMMENT '隔离模式（0-库隔离，1-字段隔离，2-实例隔离）',
  `f_link_id` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '初始库配置',
  `f_sort_code` bigint NULL DEFAULT NULL COMMENT '排序码',
  `f_menu_type` int NULL DEFAULT NULL COMMENT '菜单权限类型（0-白名单 1-黑名单）',
  `f_db_link_id` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '实例连接库配置',
  `f_domain` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '域名',
  `f_app_domain` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'app域名',
  `f_account` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '应用初始账号',
  `f_password` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '应用初始密码',
  PRIMARY KEY (`f_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '租户应用' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of base_tenant_app
-- ----------------------------

-- ----------------------------
-- Table structure for base_tenant_app_menu
-- ----------------------------
DROP TABLE IF EXISTS `base_tenant_app_menu`;
CREATE TABLE `base_tenant_app_menu`  (
  `f_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '自然主键',
  `f_parent_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '上级id',
  `f_type` int NULL DEFAULT NULL COMMENT '类型(0-目录 1-正文 )',
  `f_full_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '名称',
  `f_en_code` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '编码key',
  `f_category` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '分类',
  `f_enabled_mark` int NULL DEFAULT NULL COMMENT '有效标志(0-禁用，1-启用)',
  `f_sort_code` bigint NULL DEFAULT NULL COMMENT '排序',
  `f_creator_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `f_creator_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `f_last_modify_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `f_last_modify_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改用户',
  `f_delete_time` datetime NULL DEFAULT NULL COMMENT '删除时间',
  `f_delete_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '删除用户',
  `f_delete_mark` int NULL DEFAULT NULL COMMENT '删除标志',
  `f_app_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '应用id',
  PRIMARY KEY (`f_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '应用资源菜单' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of base_tenant_app_menu
-- ----------------------------

-- ----------------------------
-- Table structure for base_tenant_app_menu_authorize
-- ----------------------------
DROP TABLE IF EXISTS `base_tenant_app_menu_authorize`;
CREATE TABLE `base_tenant_app_menu_authorize`  (
  `f_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '主键',
  `f_tenant_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '租户id',
  `f_app_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '应用id',
  `f_menu_id` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '菜单id',
  `f_sort_code` bigint NULL DEFAULT NULL COMMENT '排序',
  `f_creator_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `f_creator_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `f_last_modify_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `f_last_modify_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改用户',
  `f_delete_mark` int NULL DEFAULT NULL COMMENT '删除标志',
  `f_delete_time` datetime NULL DEFAULT NULL COMMENT '删除时间',
  `f_delete_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '删除用户',
  PRIMARY KEY (`f_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '租户应用菜单关系表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of base_tenant_app_menu_authorize
-- ----------------------------

-- ----------------------------
-- Table structure for base_tenant_app_relation
-- ----------------------------
DROP TABLE IF EXISTS `base_tenant_app_relation`;
CREATE TABLE `base_tenant_app_relation`  (
  `f_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '主键',
  `f_tenant_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '租户账号',
  `f_app_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '应用id',
  `f_enabled_mark` int NULL DEFAULT NULL COMMENT '申请状态（0-待审核，1-已通过，2-已拒绝）',
  `f_description` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '申请理由',
  `f_creator_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `f_creator_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `f_last_modify_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `f_last_modify_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改用户',
  `f_delete_mark` int NULL DEFAULT NULL COMMENT '删除标志',
  `f_delete_time` datetime NULL DEFAULT NULL COMMENT '删除时间',
  `f_delete_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '删除用户',
  `f_review_opinion` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '审核意见',
  `f_quarantine_mode` int NULL DEFAULT 0 COMMENT '隔离模式（0-库隔离，1-字段隔离 2-实例隔离）',
  `f_member_num` int NULL DEFAULT NULL COMMENT '成员数量',
  `f_invitation_code_time` int NULL DEFAULT NULL COMMENT '邀请码有效期（0-永久，1-7天，2-15天，3-30天，4-90天）',
  `f_application_type` int NULL DEFAULT NULL COMMENT '申请类型（0-内部，1-外部）',
  `f_database_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '租户数据库名',
  `f_sort_code` bigint NULL DEFAULT NULL COMMENT '排序',
  `f_endpoint_info` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '端点信息',
  `f_db_link_id` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '实例连接库配置',
  PRIMARY KEY (`f_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '租户应用关系表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of base_tenant_app_relation
-- ----------------------------

-- ----------------------------
-- Table structure for base_tenant_socials
-- ----------------------------
DROP TABLE IF EXISTS `base_tenant_socials`;
CREATE TABLE `base_tenant_socials`  (
  `f_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '自然主键',
  `f_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '用户id',
  `f_account` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '用户账号',
  `f_account_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '用户账号名称',
  `f_social_type` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '第三方类型',
  `f_social_id` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '第三方账号id',
  `f_social_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '第三方账号',
  `f_tenant_id` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '租户id',
  `f_description` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '备注',
  `f_sort_code` bigint NULL DEFAULT NULL COMMENT '排序',
  `f_creator_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `f_creator_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `f_last_modify_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `f_last_modify_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改用户',
  `f_delete_mark` int NULL DEFAULT NULL COMMENT '删除标记',
  `f_delete_time` datetime NULL DEFAULT NULL COMMENT '删除时间',
  `f_delete_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '删除用户',
  PRIMARY KEY (`f_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '多租户第三方绑定表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of base_tenant_socials
-- ----------------------------

-- ----------------------------
-- Table structure for base_user
-- ----------------------------
DROP TABLE IF EXISTS `base_user`;
CREATE TABLE `base_user`  (
  `f_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '主键',
  `f_full_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '姓名',
  `f_account` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '账户',
  `f_mobile` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '手机号码',
  `f_email` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '电子邮箱',
  `f_head_icon` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '头像',
  `f_enabled_mark` int NULL DEFAULT NULL COMMENT '有效标志(0-禁用，1-启用)',
  `f_creator_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `f_creator_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `f_last_modify_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `f_last_modify_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改用户',
  `f_delete_time` datetime NULL DEFAULT NULL COMMENT '删除时间',
  `f_delete_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '删除用户',
  `f_delete_mark` int NULL DEFAULT NULL COMMENT '删除标志',
  `f_tenant_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '租户主键',
  `f_is_administrator` int NULL DEFAULT NULL COMMENT '是否管理员',
  `f_sort_code` bigint NULL DEFAULT NULL COMMENT '排序',
  `f_password` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '密码',
  `f_secretkey` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '秘钥',
  `f_first_log_time` datetime NULL DEFAULT NULL COMMENT '首次登录时间',
  `f_first_log_ip` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '首次登录IP',
  `f_prev_log_time` datetime NULL DEFAULT NULL COMMENT '前次登录时间',
  `f_prev_log_ip` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '前次登录IP',
  `f_last_log_time` datetime NULL DEFAULT NULL COMMENT '最后登录时间',
  `f_last_log_ip` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '最后登录IP',
  `f_log_success_count` int NULL DEFAULT NULL COMMENT '登录成功次数',
  `f_log_error_count` int NULL DEFAULT NULL COMMENT '登录错误次数',
  `f_change_password_date` datetime NULL DEFAULT NULL COMMENT '最后修改密码时间',
  `f_lock_mark` int NULL DEFAULT NULL COMMENT '是否锁定',
  `f_unlock_time` datetime NULL DEFAULT NULL COMMENT '解锁时间',
  `f_preference_json` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '主题外观',
  PRIMARY KEY (`f_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '用户表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of base_user
-- ----------------------------
INSERT INTO `base_user` VALUES ('349057407209541', '管理员', 'admin', '18588888888', '555555@163.com', '207.jpg', 1, NULL, NULL, '2025-10-21 17:11:54', '349057407209541', NULL, NULL, NULL, '0', 1, NULL, '045cbd671a8d67d2110a0b6098025551', '26916bdf390242c9b0ac7ec1442a329e', '2025-08-20 14:59:16', '127.0.0.1', '2025-10-23 16:57:48', '127.0.0.1', '2025-10-23 16:57:48', '127.0.0.1', 291, 0, '2025-09-30 14:21:51', NULL, NULL, '{\"app\":{\"colorGrayMode\":false,\"colorWeakMode\":false},\"theme\":{\"bgType\":\"\",\"builtinType\":\"default\",\"colorPrimary\":\"hsl(209 100% 55%)\",\"mode\":\"light\",\"semiDarkHeader\":false,\"semiDarkSidebar\":false},\"transition\":{\"enable\":true,\"loading\":true,\"name\":\"fade-slide\",\"progress\":true},\"tabbar\":{\"draggable\":true,\"enable\":true,\"keepAlive\":false,\"maxCount\":0,\"middleClickToClose\":false,\"showIcon\":true,\"styleType\":\"chrome\",\"wheelable\":true},\"widget\":{\"fullscreen\":true,\"globalSearch\":true,\"languageToggle\":true,\"lockScreen\":true,\"notification\":true,\"refresh\":true,\"sidebarToggle\":true}}');

-- ----------------------------
-- Table structure for base_user_old_password
-- ----------------------------
DROP TABLE IF EXISTS `base_user_old_password`;
CREATE TABLE `base_user_old_password`  (
  `f_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '自然主键',
  `f_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'userid',
  `f_account` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '账户',
  `f_old_password` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '旧密码',
  `f_secretkey` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '秘钥',
  `f_sort_code` bigint NULL DEFAULT NULL COMMENT '排序',
  `f_creator_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `f_creator_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `f_last_modify_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `f_last_modify_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改用户',
  `f_delete_time` datetime NULL DEFAULT NULL COMMENT '删除时间',
  `f_delete_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '删除用户',
  `f_delete_mark` int NULL DEFAULT NULL COMMENT '删除标志',
  `f_tenant_id` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  PRIMARY KEY (`f_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '用户旧密码记录表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of base_user_old_password
-- ----------------------------

SET FOREIGN_KEY_CHECKS = 1;
