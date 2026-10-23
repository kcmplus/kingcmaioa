-- ============================================================
-- 修复：登录/CurrentUser 报错
--   Cannot invoke "String.contains(java.lang.CharSequence)" because the return value of
--   "com.kingcmaioa.permission.entity.AuthorizeEntity.getItemId()" is null
--
-- 根因（数据 + 代码）：
--   1. base_module 中有 8 个 KCG 自定义菜单的 f_system_id 为空（历史脚本导入时漏填）；
--   2. 保存角色/权限组权限时，AuthorizeServiceImpl.save() 会把这些菜单的 systemId(null)
--      写入 moduleIds / systemIds，向 base_authorize 插入 f_item_id 为 NULL 的授权行，
--      同时产生 f_item_id='nullWeb' 之类的垃圾行；
--   3. 该角色下所有账号登录时 getAuthorize() 对 itemId 调用 contains()，直接空指针，
--      表现为“很多账号系统异常”（本次命中 17 个账号）。
--
-- 代码侧已在 AuthorizeServiceImpl / AuthorizeMapper / PermissionGroupServiceImpl 增加空值防护，
-- 本脚本负责清理存量脏数据并修复菜单归属。幂等，可重复执行。
-- ============================================================

USE `kingcmaioa_v7`;

-- 1) 修复菜单所属系统（这 8 个菜单挂在 KCG供应链 下，系统ID 870110000000000001）
UPDATE `base_module`
SET `f_system_id` = '870110000000000001'
WHERE `f_system_id` IS NULL OR `f_system_id` = '';

-- 2) 清理 f_item_id 为空的授权脏数据（空指针直接来源）
DELETE FROM `base_authorize` WHERE `f_item_id` IS NULL OR `f_item_id` = '';

-- 3) 清理 f_item_id 为 nullWeb / nullApp / null / undefined 等的垃圾授权行
DELETE FROM `base_authorize`
WHERE LOWER(`f_item_id`) LIKE 'null%' OR LOWER(`f_item_id`) LIKE 'undefined%';

-- 4) 清理 f_object_id 为空的授权行（同样会引发分组/查询异常）
DELETE FROM `base_authorize` WHERE `f_object_id` IS NULL OR `f_object_id` = '';

-- 5) 校验，结果均应为 0
-- SELECT COUNT(*) FROM base_authorize WHERE f_item_id IS NULL OR f_item_id = '';
-- SELECT COUNT(*) FROM base_authorize WHERE LOWER(f_item_id) LIKE 'null%' OR LOWER(f_item_id) LIKE 'undefined%';
-- SELECT COUNT(*) FROM base_module WHERE f_system_id IS NULL OR f_system_id = '';
