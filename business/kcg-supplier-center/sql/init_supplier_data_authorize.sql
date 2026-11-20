-- ============================================================
-- 供应商管理 · 平台数据权限方案初始化
-- 库：kingcmaioa_v7（或当前租户库）
--
-- 作用：
--   1) 在「资源管理 → 供应商管理/供应商中心 → 数据权限」写入可配置字段与方案
--   2) 在「系统管理 → 权限集合 → 配置权限 → 数据权限」勾选这些方案
--   3) 列表接口按方案过滤 mt_kcg_supplier.f_creator_user_id
--
-- 方案说明：
--   kingcmaioa_alldata  全部数据（老板/管理员权限组勾选）
--   supplier_self       本人创建：f_creator_user_id = @userId
--   supplier_self_sub   本人及下属：f_creator_user_id in @userAndSub
--                       （平台「下属」= 岗位树下属用户）
--
-- 使用步骤：
--   A. 执行本脚本
--   B. 打开 应用设置 → 资源管理 → 选中「供应商管理」→ 数据权限，确认有 3 条方案
--   C. 系统管理 → 权限集合 → 选权限组 → 配置权限 → 数据权限树勾选对应方案并保存
--      · 老板组勾选「全部数据」
--      · 业务员组勾选「本人创建」
--      · 主管组勾选「本人及下属」
--   D. 重新登录后验证供应商列表隔离效果
-- ============================================================

-- 解析供应商菜单 ID（兼容「供应商管理」「供应商中心」及历史编码）
SET @menuId := (
  SELECT f_id FROM base_module
  WHERE f_enabled_mark = 1
    AND (
      f_full_name IN ('供应商管理', '供应商中心')
      OR f_en_code LIKE 'kcgSupplier%'
      OR f_url_address LIKE '%supplierCenter%'
      OR f_page_address LIKE '%supplierCenter%'
      OR f_id = '870110000000000021'
    )
  ORDER BY
    CASE
      WHEN f_full_name = '供应商管理' THEN 1
      WHEN f_full_name = '供应商中心' THEN 2
      WHEN f_id = '870110000000000021' THEN 3
      ELSE 9
    END,
    f_creator_time DESC
  LIMIT 1
);

SELECT IF(@menuId IS NULL,
  '未找到供应商菜单，请先在资源管理确认菜单名称/编码后再执行',
  CONCAT('已定位供应商菜单 ID = ', @menuId)
) AS tip;

-- 开启菜单数据权限开关
UPDATE base_module
SET f_is_data_authorize = 1,
    f_last_modify_time = NOW()
WHERE f_id = @menuId;

-- ------------------------------------------------------------
-- 1) 数据权限字段：创建用户 → mt_kcg_supplier.f_creator_user_id
--    （资源管理里新建方案时可选此字段）
-- ------------------------------------------------------------
SET @fieldId := '870110000000000901';

DELETE FROM base_module_authorize
WHERE f_module_id = @menuId
  AND (f_en_code = 'f_creator_user_id' OR f_id = @fieldId);

INSERT INTO base_module_authorize (
  f_id, f_full_name, f_en_code, f_type,
  f_condition_symbol, f_condition_text,
  f_module_id, f_field_rule, f_bind_table,
  f_enabled_mark, f_sort_code,
  f_creator_time, f_creator_user_id, f_tenant_id, f_description
) VALUES (
  @fieldId,
  '创建用户',
  'f_creator_user_id',
  'varchar',
  '==,in,<>,notIn,null,notNull',
  '创建用户',
  @menuId,
  0,
  'mt_kcg_supplier',
  1,
  1,
  NOW(),
  '349057407209541',
  '0',
  '供应商数据权限字段：按创建人隔离'
);

-- ------------------------------------------------------------
-- 2) 方案：全部数据
-- ------------------------------------------------------------
SET @schemeAll := '870110000000000911';
DELETE FROM base_module_scheme
WHERE f_module_id = @menuId
  AND (f_en_code = 'kingcmaioa_alldata' OR f_id = @schemeAll);

INSERT INTO base_module_scheme (
  f_id, f_en_code, f_full_name,
  f_condition_json, f_condition_text,
  f_module_id, f_all_data, f_match_logic,
  f_enabled_mark, f_sort_code,
  f_creator_time, f_creator_user_id, f_tenant_id, f_description
) VALUES (
  @schemeAll,
  'kingcmaioa_alldata',
  '全部数据',
  NULL,
  '全部数据',
  @menuId,
  1,
  'and',
  1,
  0,
  NOW(),
  '349057407209541',
  '0',
  '供应商-全部数据（老板勾选）'
);

-- ------------------------------------------------------------
-- 3) 方案：本人创建
--    等效 SQL：WHERE f_creator_user_id = '{当前登录用户ID}'
-- ------------------------------------------------------------
SET @schemeSelf := '870110000000000912';
SET @condSelf := CONCAT(
  '{"matchLogic":"and","conditionList":[{',
  '"logic":"and","groups":[{',
  '"id":"f_creator_user_id",',
  '"field":"f_creator_user_id",',
  '"fieldId":"f_creator_user_id",',
  '"fieldName":"创建用户",',
  '"fullName":"创建用户",',
  '"symbol":"==",',
  '"symbolName":"等于",',
  '"kingcmaioaKey":"createUser",',
  '"fieldValueType":4,',
  '"fieldValue":"@userId",',
  '"tableName":"mt_kcg_supplier",',
  '"required":false,"multiple":false,"disabled":false,',
  '"config":{"kingcmaioaKey":"createUser","label":"创建用户"}',
  '}]}]}'
);

DELETE FROM base_module_scheme
WHERE f_module_id = @menuId
  AND (f_en_code = 'supplier_self' OR f_id = @schemeSelf);

INSERT INTO base_module_scheme (
  f_id, f_en_code, f_full_name,
  f_condition_json, f_condition_text,
  f_module_id, f_all_data, f_match_logic,
  f_enabled_mark, f_sort_code,
  f_creator_time, f_creator_user_id, f_tenant_id, f_description
) VALUES (
  @schemeSelf,
  'supplier_self',
  '本人创建',
  @condSelf,
  '创建用户 等于 当前用户',
  @menuId,
  0,
  'and',
  1,
  1,
  NOW(),
  '349057407209541',
  '0',
  '供应商-仅看自己创建：f_creator_user_id = @userId'
);

-- ------------------------------------------------------------
-- 4) 方案：本人及下属
--    等效 SQL：WHERE f_creator_user_id IN ({当前用户 + 岗位下属用户})
-- ------------------------------------------------------------
SET @schemeSub := '870110000000000913';
SET @condSub := CONCAT(
  '{"matchLogic":"and","conditionList":[{',
  '"logic":"and","groups":[{',
  '"id":"f_creator_user_id",',
  '"field":"f_creator_user_id",',
  '"fieldId":"f_creator_user_id",',
  '"fieldName":"创建用户",',
  '"fullName":"创建用户",',
  '"symbol":"in",',
  '"symbolName":"包含任意一个",',
  '"kingcmaioaKey":"createUser",',
  '"fieldValueType":4,',
  '"fieldValue":"@userAndSub",',
  '"tableName":"mt_kcg_supplier",',
  '"required":false,"multiple":false,"disabled":false,',
  '"config":{"kingcmaioaKey":"createUser","label":"创建用户"}',
  '}]}]}'
);

DELETE FROM base_module_scheme
WHERE f_module_id = @menuId
  AND (f_en_code = 'supplier_self_sub' OR f_id = @schemeSub);

INSERT INTO base_module_scheme (
  f_id, f_en_code, f_full_name,
  f_condition_json, f_condition_text,
  f_module_id, f_all_data, f_match_logic,
  f_enabled_mark, f_sort_code,
  f_creator_time, f_creator_user_id, f_tenant_id, f_description
) VALUES (
  @schemeSub,
  'supplier_self_sub',
  '本人及下属',
  @condSub,
  '创建用户 包含任意一个 当前用户及下属',
  @menuId,
  0,
  'and',
  1,
  2,
  NOW(),
  '349057407209541',
  '0',
  '供应商-本人及岗位下属：f_creator_user_id IN @userAndSub'
);

-- 结果核对
SELECT f_en_code AS 方案编码, f_full_name AS 方案名称, f_condition_text AS 过滤条件, f_all_data AS 全部标识
FROM base_module_scheme
WHERE f_module_id = @menuId
ORDER BY f_sort_code, f_en_code;

-- ------------------------------------------------------------
-- 5) 常见误配：账号被标成超级管理员会绕过全部数据权限
--    hostadmin 等业务账号必须 f_is_administrator = 0
-- ------------------------------------------------------------
UPDATE base_user
SET f_is_administrator = 0,
    f_last_modify_time = NOW()
WHERE f_account = 'hostadmin'
  AND IFNULL(f_is_administrator, 0) = 1;

-- ============================================================
-- 附录：运行时等效 SQL（由后端 AuthorizeService 解析后生成，勿直接当脚本执行）
--
-- 1) 全部数据 / 管理员：
--    SELECT * FROM mt_kcg_supplier WHERE ...业务筛选...
--
-- 2) 本人创建：
--    SELECT * FROM mt_kcg_supplier
--     WHERE f_creator_user_id = '{当前用户ID}'
--       AND ...业务筛选...
--
-- 3) 本人及下属：
--    SELECT * FROM mt_kcg_supplier
--     WHERE f_creator_user_id IN ('{当前用户ID}', '{下属1}', '{下属2}', ...)
--       AND ...业务筛选...
--
-- 4) 权限组未勾选任何数据权限方案（非管理员）：
--    列表返回空（与平台约定一致）
-- ============================================================
