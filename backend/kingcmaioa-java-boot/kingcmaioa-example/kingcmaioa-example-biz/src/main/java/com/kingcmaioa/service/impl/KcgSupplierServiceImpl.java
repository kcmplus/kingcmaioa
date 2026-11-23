package com.kingcmaioa.service.impl;

import com.baomidou.dynamic.datasource.annotation.DSTransactional;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.kingcmaioa.base.service.SuperServiceImpl;
import com.kingcmaioa.entity.KcgSupplierCertEntity;
import com.kingcmaioa.entity.KcgSupplierContractEntity;
import com.kingcmaioa.entity.KcgSupplierEntity;
import com.kingcmaioa.mapper.KcgSupplierCertMapper;
import com.kingcmaioa.mapper.KcgSupplierContractMapper;
import com.kingcmaioa.mapper.KcgProductSupplierMapper;
import com.kingcmaioa.mapper.KcgSupplierMapper;
import com.kingcmaioa.model.kcgsupplier.KcgSupplierCertModel;
import com.kingcmaioa.model.kcgsupplier.KcgSupplierContractModel;
import com.kingcmaioa.model.kcgsupplier.KcgSupplierForm;
import com.kingcmaioa.model.kcgsupplier.KcgSupplierPagination;
import com.kingcmaioa.base.UserInfo;
import com.kingcmaioa.database.model.query.SuperJsonModel;
import com.kingcmaioa.database.model.query.SuperQueryJsonModel;
import com.kingcmaioa.model.SystemParamModel;
import com.kingcmaioa.model.visualjson.FieLdsModel;
import com.kingcmaioa.permission.entity.AuthorizeEntity;
import com.kingcmaioa.permission.service.AuthorizeService;
import com.kingcmaioa.permission.service.UserService;
import com.kingcmaioa.service.KcgDataScopeService;
import com.kingcmaioa.service.KcgSupplierService;
import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONWriter;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.RandomUtil;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.UserProvider;
import com.kingcmaioa.util.context.RequestContext;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ThreadLocalRandom;
import java.util.stream.Collectors;

/**
 * 供应商中心
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class KcgSupplierServiceImpl extends SuperServiceImpl<KcgSupplierMapper, KcgSupplierEntity>
        implements KcgSupplierService {

    private final KcgSupplierCertMapper supplierCertMapper;
    private final KcgSupplierContractMapper supplierContractMapper;
    private final KcgProductSupplierMapper productSupplierMapper;
    private final KcgDataScopeService dataScopeService;
    private final AuthorizeService authorizeService;
    private final UserService userService;
    private final com.kingcmaioa.service.KcgPreCoopProductService kcgPreCoopProductService;

    @Override
    public List<KcgSupplierEntity> getList(KcgSupplierPagination pagination) {
        QueryWrapper<KcgSupplierEntity> qw = new QueryWrapper<>();
        // 优先走资源管理「数据权限」方案；未传 menuId 时回退旧版权限组数据范围
        applyDataPermission(qw, pagination.getMenuId());
        if (StringUtil.isNotEmpty(pagination.getKeyword())) {
            String kw = pagination.getKeyword().trim();
            qw.and(w -> w.like("supplierName", kw)
                    .or().like("supplierCode", kw)
                    .or().like("supplierShort", kw)
                    .or().like("creditCode", kw)
                    .or().like("contactName", kw)
                    .or().like("contactPhone", kw));
        }
        if (StringUtil.isNotEmpty(pagination.getSupplierName())) {
            qw.like("supplierName", pagination.getSupplierName());
        }
        if (StringUtil.isNotEmpty(pagination.getSupplierType())) {
            qw.eq("supplierType", pagination.getSupplierType());
        }
        if (StringUtil.isNotEmpty(pagination.getSupplierStatus())) {
            qw.eq("supplierStatus", pagination.getSupplierStatus());
        }
        if (StringUtil.isNotEmpty(pagination.getMainCategory())) {
            qw.eq("mainCategory", pagination.getMainCategory());
        }
        if (StringUtil.isNotEmpty(pagination.getSupplierRegion())) {
            qw.eq("supplierRegion", pagination.getSupplierRegion());
        }
        if (StringUtil.isNotEmpty(pagination.getCountry())) {
            qw.and(w -> w.likeRight("countryCity", pagination.getCountry())
                    .or().likeRight("provinceCityDistrict", pagination.getCountry()));
        }
        if (StringUtil.isNotEmpty(pagination.getQualification())) {
            qw.eq("qualification", pagination.getQualification());
        }
        if (StringUtil.isNotEmpty(pagination.getOwner())) {
            qw.eq("buyerOwner", pagination.getOwner());
        }
        String sidx = pagination.getSidx();
        String sort = pagination.getSort();
        Map<String, String> orderCols = new HashMap<>();
        orderCols.put("supplierName", "supplierName");
        orderCols.put("supplierCode", "supplierCode");
        orderCols.put("supplierType", "supplierType");
        orderCols.put("supplierStatus", "supplierStatus");
        orderCols.put("mainCategory", "mainCategory");
        orderCols.put("partnerLevel", "partnerLevel");
        orderCols.put("settleType", "settleType");
        orderCols.put("contactName", "contactName");
        orderCols.put("bizArea", "bizArea");
        orderCols.put("creditCode", "creditCode");
        orderCols.put("currency", "currency");
        orderCols.put("taxRate", "taxRate");
        orderCols.put("supplyMethod", "supplyMethod");
        orderCols.put("leadTimeDays", "leadTimeDays");
        orderCols.put("developDate", "developDate");
        orderCols.put("onTimeRate", "onTimeRate");
        orderCols.put("qualityRate", "qualityRate");
        orderCols.put("creatorTime", "f_creator_time");
        orderCols.put("f_creator_time", "f_creator_time");
        String orderCol = StringUtil.isNotEmpty(sidx) ? orderCols.get(sidx) : null;
        if (StringUtil.isNotEmpty(orderCol)) {
            boolean asc = !"desc".equalsIgnoreCase(sort);
            qw.orderBy(true, asc, orderCol);
        } else {
            qw.orderByDesc("f_creator_time");
        }
        qw.orderByDesc("f_id");

        Page<KcgSupplierEntity> page = new Page<>(pagination.getCurrentPage(), pagination.getPageSize());
        IPage<KcgSupplierEntity> result = this.page(page, qw);
        return pagination.setData(result.getRecords(), result.getTotal());
    }

    @Override
    public KcgSupplierEntity getInfo(String id) {
        KcgSupplierEntity entity = this.getById(id);
        if (entity == null) {
            return null;
        }
        assertRecordAccessible(entity);
        entity.setBusinessScope(entity.getBizScope());
        entity.setTableCert(supplierCertMapper.listByForeignId(id));
        entity.setTableContract(supplierContractMapper.listByForeignId(id));
        return entity;
    }

    /** NEW-20261028-02：详情/改删与列表同一数据范围，禁止仅凭 ID 越权读写 */
    private void assertRecordAccessible(KcgSupplierEntity entity) {
        if (entity == null) {
            throw new IllegalArgumentException("供应商不存在");
        }
        UserInfo userInfo = UserProvider.getUser();
        if (userInfo != null && Boolean.TRUE.equals(userInfo.getIsAdministrator())) {
            return;
        }
        List<String> visible = dataScopeService.visibleOwnerIds();
        if (visible == null) {
            return;
        }
        String creator = entity.getCreatorUserId();
        if (StringUtil.isEmpty(creator) || !visible.contains(creator)) {
            throw new IllegalArgumentException("无权访问该供应商");
        }
    }

    /** 新增/编辑/提审均不做必填校验，仅做经营范围字段归一 */
    private void assertRequiredFields(KcgSupplierForm form, boolean submitAudit) {
        if (form == null) {
            throw new IllegalArgumentException("参数为空");
        }
        normalizeBusinessScope(form);
    }

    private void normalizeBusinessScope(KcgSupplierForm form) {
        if (form == null) {
            return;
        }
        if (StringUtil.isEmpty(form.getBizScope()) && StringUtil.isNotEmpty(form.getBusinessScope())) {
            form.setBizScope(form.getBusinessScope().trim());
        }
        if (StringUtil.isNotEmpty(form.getBizScope())) {
            form.setBusinessScope(form.getBizScope());
        }
    }

    /**
     * 供应商列表数据隔离：
     * 0) 系统管理员 → 看全部（与详情 assertRecordAccessible 一致）
     * 1) 任一角色/组织/岗位绑了「全部数据」→ 不过滤（不受当前身份切换影响）
     * 2) 勾选「本人创建 / 本人及下属」→ 按 f_creator_user_id 过滤
     * 3) 传了 menuId 但未绑方案 → 无数据
     * 4) 未传 menuId → 兼容旧 KcgDataScope
     */
    private void applyDataPermission(QueryWrapper<KcgSupplierEntity> qw, String menuId) {
        UserInfo userInfo = UserProvider.getUser();
        String uid = userInfo != null ? userInfo.getUserId() : null;
        // 系统管理员始终看全部，不受 menuId / 数据权限方案限制
        if (userInfo != null && Boolean.TRUE.equals(userInfo.getIsAdministrator())) {
            return;
        }
        if (StringUtil.isEmpty(menuId)) {
            List<String> visible = dataScopeService.visibleOwnerIds();
            if (visible != null) {
                qw.in("f_creator_user_id", visible.isEmpty() ? Collections.singletonList("__none__") : visible);
            }
            return;
        }
        try {
            // 直接按用户全部权限对象取方案（绕过 standing 身份过滤，避免「全部数据」被切身份冲掉）
            List<Map<String, Object>> boundSchemes = loadBoundDataSchemes(menuId, userInfo);
            if (hasAllDataScheme(boundSchemes)) {
                log.info("[KcgSupplier] 全部数据方案生效 menuId={}, userId={}, schemes={}",
                        menuId, uid,
                        boundSchemes.stream().map(m -> m.get("enCode")).collect(Collectors.toList()));
                return;
            }
            List<SuperJsonModel> schemes = authorizeService.getConditionSql(menuId, RequestContext.getAppCode());
            // 平台偶发返回空条件；非管理员若无「全部数据」方案，按绑定方案收紧为本人，避免误放开
            boolean platformAllowsAll = schemes != null && schemes.stream()
                    .anyMatch(s -> s.getConditionList() == null || s.getConditionList().isEmpty());
            if (platformAllowsAll) {
                if (boundSchemes != null && !boundSchemes.isEmpty()) {
                    // 已确认无全部数据，仅本人类方案 → 强制本人
                    if (StringUtil.isNotEmpty(uid)) {
                        qw.in("f_creator_user_id", Collections.singletonList(uid));
                    } else {
                        qw.eq("f_id", "__no_data_permission__");
                    }
                    return;
                }
                // 无绑定方案也不放开（非管理员）
                if (StringUtil.isNotEmpty(uid)) {
                    qw.eq("f_creator_user_id", uid);
                } else {
                    qw.eq("f_id", "__no_data_permission__");
                }
                return;
            }
            if (schemes == null || schemes.isEmpty()) {
                // 身份过滤可能导致 getConditionSql 为空；若对象上仍绑了本人方案，按本人过滤
                if (boundSchemes != null && !boundSchemes.isEmpty() && StringUtil.isNotEmpty(uid)) {
                    qw.in("f_creator_user_id", Collections.singletonList(uid));
                    return;
                }
                qw.eq("f_id", "__no_data_permission__");
                return;
            }
            List<String> json = schemes.stream().map(Object::toString).collect(Collectors.toList());
            Map<String, String> systemParams = userService.getSystemFieldValue(new SystemParamModel(json));
            if (systemParams == null) {
                systemParams = Collections.emptyMap();
            }
            // 兜底：系统参数解析不到 @userId 时直接用当前用户
            if (!systemParams.containsKey("@userId") && StringUtil.isNotEmpty(uid)) {
                systemParams = new HashMap<>(systemParams);
                systemParams.put("@userId", uid);
            }
            List<List<String>> orGroups = new ArrayList<>();
            for (SuperJsonModel scheme : schemes) {
                Set<String> ids = resolveCreatorUserIds(scheme, systemParams);
                if (!ids.isEmpty()) {
                    orGroups.add(new ArrayList<>(ids));
                }
            }
            if (orGroups.isEmpty()) {
                // 条件解析失败时，宁可不返回数据，也不放开全部
                log.warn("[KcgSupplier] 数据权限条件未能解析出创建人过滤，menuId={}, userId={}", menuId, uid);
                qw.eq("f_id", "__no_data_permission__");
                return;
            }
            qw.and(w -> {
                for (int i = 0; i < orGroups.size(); i++) {
                    List<String> ids = orGroups.get(i);
                    if (i == 0) {
                        w.in("f_creator_user_id", ids);
                    } else {
                        w.or().in("f_creator_user_id", ids);
                    }
                }
            });
            log.info("[KcgSupplier] 已应用数据权限 menuId={}, userId={}, groups={}", menuId, uid, orGroups);
        } catch (Exception ex) {
            log.warn("[KcgSupplier] 平台数据权限解析失败，默认仅本人: {}", ex.getMessage());
            if (StringUtil.isNotEmpty(uid)) {
                qw.eq("f_creator_user_id", uid);
            } else {
                qw.eq("f_id", "__no_data_permission__");
            }
        }
    }

    /** 汇总用户组织/岗位/角色/分组上，针对该菜单实际绑定的数据权限方案 */
    private List<Map<String, Object>> loadBoundDataSchemes(String menuId, UserInfo userInfo) {
        LinkedHashSet<String> objectIds = new LinkedHashSet<>();
        if (userInfo != null) {
            if (StringUtil.isNotEmpty(userInfo.getOrganizeId())) {
                objectIds.add(userInfo.getOrganizeId());
            }
            if (userInfo.getOrganizeIds() != null) {
                objectIds.addAll(userInfo.getOrganizeIds());
            }
            if (StringUtil.isNotEmpty(userInfo.getPositionId())) {
                objectIds.add(userInfo.getPositionId());
            }
            if (userInfo.getPositionIds() != null) {
                objectIds.addAll(userInfo.getPositionIds());
            }
            if (userInfo.getRoleIds() != null) {
                objectIds.addAll(userInfo.getRoleIds());
            }
            if (userInfo.getGroupIds() != null) {
                objectIds.addAll(userInfo.getGroupIds());
            }
        }
        if (objectIds.isEmpty()) {
            return Collections.emptyList();
        }
        List<AuthorizeEntity> authList = authorizeService.getListByObjectId(new ArrayList<>(objectIds));
        if (authList == null || authList.isEmpty()) {
            return Collections.emptyList();
        }
        List<String> schemeIds = authList.stream()
                .filter(a -> a != null && "resource".equals(a.getItemType()) && StringUtil.isNotEmpty(a.getItemId()))
                .map(AuthorizeEntity::getItemId)
                .distinct()
                .collect(Collectors.toList());
        if (schemeIds.isEmpty()) {
            return Collections.emptyList();
        }
        List<Map<String, Object>> schemes = this.baseMapper.listBoundSchemes(menuId, schemeIds);
        return schemes == null ? Collections.emptyList() : schemes;
    }

    private boolean hasAllDataScheme(List<Map<String, Object>> schemes) {
        if (schemes == null || schemes.isEmpty()) {
            return false;
        }
        for (Map<String, Object> row : schemes) {
            if (row == null) {
                continue;
            }
            String enc = row.get("enCode") == null ? "" : String.valueOf(row.get("enCode"));
            Object allDataObj = row.get("allData");
            int allData = 0;
            if (allDataObj instanceof Number) {
                allData = ((Number) allDataObj).intValue();
            } else if (allDataObj != null) {
                try {
                    allData = Integer.parseInt(String.valueOf(allDataObj));
                } catch (Exception ignore) {
                    allData = 0;
                }
            }
            if (enc.startsWith("kingcmaioa_alldata") || allData == 1) {
                return true;
            }
        }
        return false;
    }

    /** 从方案条件中解析创建人 ID 集合（支持 == @userId / in @userAndSub） */
    private Set<String> resolveCreatorUserIds(SuperJsonModel scheme, Map<String, String> systemParams) {
        Set<String> ids = new LinkedHashSet<>();
        if (scheme == null || scheme.getConditionList() == null) {
            return ids;
        }
        for (SuperQueryJsonModel group : scheme.getConditionList()) {
            if (group == null || group.getGroups() == null) {
                continue;
            }
            for (FieLdsModel field : group.getGroups()) {
                if (field == null) {
                    continue;
                }
                String col = StringUtil.isNotEmpty(field.getVModel()) ? field.getVModel() : field.getId();
                if (StringUtil.isEmpty(col)) {
                    col = field.getField();
                }
                String key = null;
                try {
                    if (field.getConfig() != null) {
                        key = field.getConfig().getKingcmaioaKey();
                    }
                } catch (Exception ignore) {
                    // ignore
                }
                String colLower = col == null ? "" : col.toLowerCase();
                boolean creatorField = colLower.contains("creator_user")
                        || "f_creator_user_id".equalsIgnoreCase(col)
                        || "createUser".equalsIgnoreCase(key)
                        || "createuser".equalsIgnoreCase(colLower);
                // 无字段名时，只要值是系统用户变量也按创建人过滤
                String raw0 = field.getFieldValue();
                if (!creatorField && (raw0 == null || (!raw0.contains("@userId") && !raw0.contains("@userAndSub")))) {
                    continue;
                }
                String raw = raw0;
                if (raw != null && systemParams.containsKey(raw)) {
                    raw = systemParams.get(raw);
                } else if ("@userId".equals(raw) && systemParams.containsKey("@userId")) {
                    raw = systemParams.get("@userId");
                } else if ("@userAndSub".equals(raw) && systemParams.containsKey("@userAndSub")) {
                    raw = systemParams.get("@userAndSub");
                }
                if (StringUtil.isEmpty(raw)) {
                    continue;
                }
                String symbol = field.getSymbol() == null ? "==" : field.getSymbol();
                if ("in".equalsIgnoreCase(symbol) || "included".equalsIgnoreCase(symbol)
                        || "@userAndSub".equals(raw0)) {
                    try {
                        if (raw.trim().startsWith("[")) {
                            List<String> list = JsonUtil.getJsonToList(raw, String.class);
                            if (list != null) {
                                for (String id : list) {
                                    if (StringUtil.isNotEmpty(id)) {
                                        ids.add(id);
                                    }
                                }
                            }
                        } else {
                            ids.add(raw);
                        }
                    } catch (Exception e) {
                        ids.add(raw);
                    }
                } else {
                    ids.add(raw);
                }
            }
        }
        return ids;
    }

    /** Form→Entity：日期按 yyyy-MM-dd，避免 fastjson2 把 "2026-09-09" 当毫秒解析失败 */
    private static <T> T copyBean(Object source, Class<T> clazz) {
        String json = JSON.toJSONString(source, "yyyy-MM-dd", JSONWriter.Feature.WriteMapNullValue);
        return JSON.parseObject(json, clazz, "yyyy-MM-dd");
    }

    @Override
    public Map<String, Object> findByName(String supplierName, String excludeId) {
        Map<String, Object> result = new HashMap<>();
        if (StringUtil.isEmpty(supplierName)) {
            result.put("exists", false);
            return result;
        }
        String name = supplierName.trim();
        QueryWrapper<KcgSupplierEntity> qw = new QueryWrapper<>();
        qw.apply("LOWER(TRIM(supplierName)) = {0}", name.toLowerCase());
        if (StringUtil.isNotEmpty(excludeId)) {
            qw.ne("f_id", excludeId);
        }
        qw.last("LIMIT 1");
        KcgSupplierEntity exist = this.getOne(qw, false);
        if (exist == null) {
            result.put("exists", false);
            return result;
        }
        result.put("exists", true);
        result.put("id", exist.getId());
        result.put("supplierName", exist.getSupplierName());
        result.put("supplierCode", exist.getSupplierCode());
        result.put("supplierStatus", exist.getSupplierStatus());
        return result;
    }

    /** 保存兜底：名称重复时拒绝（正常应由前端输入时拦截） */
    private void assertSupplierNameUnique(String supplierName, String excludeId) {
        Map<String, Object> hit = findByName(supplierName, excludeId);
        if (Boolean.TRUE.equals(hit.get("exists"))) {
            throw new IllegalArgumentException("供应商名称已存在：" + hit.get("supplierName"));
        }
    }

    @Override
    @DSTransactional
    public void create(KcgSupplierForm form) {
        boolean submitAudit = form != null && "合作审核中".equals(form.getSupplierStatus());
        assertRequiredFields(form, submitAudit);
        KcgSupplierEntity entity = copyBean(form, KcgSupplierEntity.class);
        if (StringUtil.isEmpty(entity.getBizScope()) && StringUtil.isNotEmpty(form.getBusinessScope())) {
            entity.setBizScope(form.getBusinessScope().trim());
        }
        assertSupplierNameUnique(entity.getSupplierName(), null);
        entity.setId(RandomUtil.uuId());
        if (StringUtil.isEmpty(entity.getSupplierCode())) {
            entity.setSupplierCode(nextSupplierCode());
        } else {
            assertSupplierCodeUnique(entity.getSupplierCode().trim(), null);
            entity.setSupplierCode(entity.getSupplierCode().trim());
        }
        if (StringUtil.isEmpty(entity.getCurrency())) {
            entity.setCurrency("CNY");
        }
        if (StringUtil.isEmpty(entity.getSupplierStatus())) {
            entity.setSupplierStatus("建联中");
        }
        if (entity.getDisabledMark() == null) {
            entity.setDisabledMark(0);
        }
        Date now = new Date();
        entity.setCreatorTime(now);
        entity.setCreatorUserId(UserProvider.getLoginUserId());
        this.save(entity);
        saveCerts(entity.getId(), form.getTableCert());
        saveContracts(entity.getId(), form.getTableContract());
    }

    @Override
    @DSTransactional
    public void update(String id, KcgSupplierForm form) {
        KcgSupplierEntity db = this.getById(id);
        if (db == null) {
            return;
        }
        assertRecordAccessible(db);
        boolean enteringAudit = form != null && "合作审核中".equals(form.getSupplierStatus())
                && !"合作审核中".equals(db.getSupplierStatus());
        boolean keepAudit = form != null && "合作审核中".equals(form.getSupplierStatus());
        assertRequiredFields(form, enteringAudit || keepAudit);
        String keepCode = db.getSupplierCode();
        KcgSupplierEntity entity = copyBean(form, KcgSupplierEntity.class);
        if (StringUtil.isEmpty(entity.getBizScope()) && StringUtil.isNotEmpty(form.getBusinessScope())) {
            entity.setBizScope(form.getBusinessScope().trim());
        }
        assertSupplierNameUnique(entity.getSupplierName(), id);
        entity.setId(id);
        entity.setSupplierCode(keepCode);
        // 状态刚进入【合作审核中】时记录提交人
        if ("合作审核中".equals(entity.getSupplierStatus()) && !"合作审核中".equals(db.getSupplierStatus())) {
            entity.setLastSubmitBy(UserProvider.getLoginUserId());
        }
        entity.setLastModifyTime(new Date());
        entity.setLastModifyUserId(UserProvider.getLoginUserId());
        this.updateById(entity);
        saveCerts(id, form.getTableCert());
        saveContracts(id, form.getTableContract());
        // BUG-P09：供应商改名后同步商品供货冗余名称
        try {
            productSupplierMapper.refreshSupplierSnapshot(id);
            productSupplierMapper.refreshProductDefaultSupplier(id);
        } catch (Exception ex) {
            // 冗余刷新失败不阻断主档保存
        }
    }

    @Override
    @DSTransactional
    public void delete(String id) {
        KcgSupplierEntity db = this.getById(id);
        if (db == null) {
            return;
        }
        assertRecordAccessible(db);
        deleteChildren(id);
        this.removeById(id);
    }

    @Override
    @DSTransactional
    public void batchDelete(List<String> ids) {
        if (ids != null && !ids.isEmpty()) {
            for (String id : ids) {
                KcgSupplierEntity db = this.getById(id);
                if (db == null) {
                    continue;
                }
                assertRecordAccessible(db);
                deleteChildren(id);
                this.removeById(id);
            }
        }
    }

    private void deleteChildren(String supplierId) {
        supplierCertMapper.deleteByForeignId(supplierId);
        supplierContractMapper.deleteByForeignId(supplierId);
    }

    private void saveCerts(String supplierId, List<KcgSupplierCertModel> rows) {
        // null = 本次未携带子表（如仅改状态），保持原数据；空集合 = 清空
        if (rows == null) {
            return;
        }
        supplierCertMapper.deleteByForeignId(supplierId);
        if (rows.isEmpty()) {
            return;
        }
        for (KcgSupplierCertModel row : rows) {
            if (row == null || StringUtil.isEmpty(row.getCertType())) {
                continue;
            }
            KcgSupplierCertEntity ent = copyBean(row, KcgSupplierCertEntity.class);
            ent.setId(RandomUtil.uuId());
            ent.setForeignId(supplierId);
            if (ent.getCertWarnDays() == null) {
                ent.setCertWarnDays(30);
            }
            supplierCertMapper.insert(ent);
        }
    }

    private void saveContracts(String supplierId, List<KcgSupplierContractModel> rows) {
        // null = 本次未携带子表（如仅改状态），保持原数据；空集合 = 清空
        if (rows == null) {
            return;
        }
        supplierContractMapper.deleteByForeignId(supplierId);
        if (rows.isEmpty()) {
            return;
        }
        for (KcgSupplierContractModel row : rows) {
            if (row == null || StringUtil.isEmpty(row.getContractNo())) {
                continue;
            }
            KcgSupplierContractEntity ent = copyBean(row, KcgSupplierContractEntity.class);
            ent.setId(RandomUtil.uuId());
            ent.setForeignId(supplierId);
            supplierContractMapper.insert(ent);
        }
    }

    /**
     * 供应商关联单据：详情页底部展示由该供应商产生的需求单与采购单，供跳转查看。
     */
    @Override
    public Map<String, Object> listRelatedOrders(String supplierId) {
        Map<String, Object> result = new HashMap<>();
        List<Map<String, Object>> empty = Collections.<Map<String, Object>>emptyList();
        result.put("clue", empty);
        result.put("purchase", empty);
        if (StringUtil.isEmpty(supplierId)) {
            return result;
        }
        List<Map<String, Object>> clue = baseMapper.listClueOrdersBySupplier(supplierId);
        List<Map<String, Object>> purchase = baseMapper.listPurchaseOrdersBySupplier(supplierId);
        result.put("clue", clue == null ? empty : clue);
        result.put("purchase", purchase == null ? empty : purchase);
        return result;
    }

    @Override
    public List<Map<String, Object>> listProducts(
            String supplierId, com.kingcmaioa.model.kcgsupplier.KcgSupplierProductPagination pagination) {
        return kcgPreCoopProductService.listProductsBySupplier(supplierId, pagination);
    }

    /**
     * 供应商编码：英文字母前缀 + 4 位随机数（去掉日期），生成后查库校验唯一，冲突则重试。
     * 格式示例：SUP4827
     */
    private String nextSupplierCode() {
        final String prefix = "SUP";
        final int maxRetry = 100;
        for (int i = 0; i < maxRetry; i++) {
            int rnd = ThreadLocalRandom.current().nextInt(10000);
            String code = prefix + String.format("%04d", rnd);
            if (!supplierCodeExists(code, null)) {
                return code;
            }
        }
        throw new IllegalStateException("无法生成唯一的供应商编码，请重试");
    }

    private boolean supplierCodeExists(String code, String excludeId) {
        if (StringUtil.isEmpty(code)) {
            return false;
        }
        QueryWrapper<KcgSupplierEntity> qw = new QueryWrapper<>();
        qw.eq("supplierCode", code);
        if (StringUtil.isNotEmpty(excludeId)) {
            qw.ne("f_id", excludeId);
        }
        Long c = this.count(qw);
        return c != null && c > 0;
    }

    private void assertSupplierCodeUnique(String supplierCode, String excludeId) {
        if (supplierCodeExists(supplierCode, excludeId)) {
            throw new IllegalArgumentException("供应商编码已存在：" + supplierCode);
        }
    }

    @Override
    public void audit(String id, boolean pass, String comment) {
        KcgSupplierEntity db = this.getById(id);
        if (db == null) {
            throw new RuntimeException("供应商不存在");
        }
        assertRecordAccessible(db);
        if (!"合作审核中".equals(db.getSupplierStatus())) {
            throw new RuntimeException("仅【合作审核中】的供应商可以审核");
        }
        // 注意：主表字段 updateStrategy=ALWAYS，不能用 patch 实体 updateById（会把 null 写库），必须显式 set
        applyAudit(id, pass, comment);
    }

    @Override
    @DSTransactional
    public int batchAudit(List<String> ids, boolean pass, String comment) {
        if (ids == null || ids.isEmpty()) {
            return 0;
        }
        int count = 0;
        for (String id : ids) {
            if (StringUtil.isEmpty(id)) {
                continue;
            }
            KcgSupplierEntity db = this.getById(id);
            if (db == null || !"合作审核中".equals(db.getSupplierStatus())) {
                continue;
            }
            assertRecordAccessible(db);
            applyAudit(id, pass, comment);
            count++;
        }
        return count;
    }

    /** 审核字段显式 set，避免 ALWAYS 策略把 null 写库 */
    private void applyAudit(String id, boolean pass, String comment) {
        com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper<KcgSupplierEntity> uw =
                new com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper<>();
        uw.eq(KcgSupplierEntity::getId, id)
                .set(KcgSupplierEntity::getSupplierStatus, pass ? "合作中" : "建联中")
                .set(KcgSupplierEntity::getLastAuditBy, UserProvider.getLoginUserId())
                .set(KcgSupplierEntity::getLastAuditAt, new Date())
                .set(KcgSupplierEntity::getAuditComment, comment)
                .set(KcgSupplierEntity::getLastModifyTime, new Date())
                .set(KcgSupplierEntity::getLastModifyUserId, UserProvider.getLoginUserId());
        this.update(uw);
        // 预合作入池改由商品「供应商审核 + 内部审核」双通过驱动，不再依赖供应商合作状态
    }

    @Override
    @DSTransactional
    public int batchChangeStatus(List<String> ids, String supplierStatus, List<String> allowFrom) {
        if (ids == null || ids.isEmpty() || StringUtil.isEmpty(supplierStatus)) {
            return 0;
        }
        int count = 0;
        String loginUserId = UserProvider.getLoginUserId();
        Date now = new Date();
        for (String id : ids) {
            if (StringUtil.isEmpty(id)) {
                continue;
            }
            KcgSupplierEntity db = this.getById(id);
            if (db == null) {
                continue;
            }
            assertRecordAccessible(db);
            String from = db.getSupplierStatus();
            // 未传允许来源时不校验；传入则必须匹配
            if (allowFrom != null && !allowFrom.isEmpty()
                    && (from == null || !allowFrom.contains(from))) {
                continue;
            }
            com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper<KcgSupplierEntity> uw =
                    new com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper<>();
            uw.eq(KcgSupplierEntity::getId, id)
                    .set(KcgSupplierEntity::getSupplierStatus, supplierStatus)
                    .set(KcgSupplierEntity::getLastModifyTime, now)
                    .set(KcgSupplierEntity::getLastModifyUserId, loginUserId);
            // 提交审核时记录提交人
            if ("合作审核中".equals(supplierStatus) && !"合作审核中".equals(from)) {
                uw.set(KcgSupplierEntity::getLastSubmitBy, loginUserId);
            }
            this.update(uw);
            count++;
        }
        return count;
    }
}
