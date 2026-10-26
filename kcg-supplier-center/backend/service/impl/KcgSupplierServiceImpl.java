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
import com.kingcmaioa.service.KcgSupplierService;
import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONWriter;
import com.kingcmaioa.util.RandomUtil;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.UserProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.text.SimpleDateFormat;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;

/**
 * 供应商中心
 */
@Service
@RequiredArgsConstructor
public class KcgSupplierServiceImpl extends SuperServiceImpl<KcgSupplierMapper, KcgSupplierEntity>
        implements KcgSupplierService {

    private final KcgSupplierCertMapper supplierCertMapper;
    private final KcgSupplierContractMapper supplierContractMapper;
    private final KcgProductSupplierMapper productSupplierMapper;

    @Override
    public List<KcgSupplierEntity> getList(KcgSupplierPagination pagination) {
        QueryWrapper<KcgSupplierEntity> qw = new QueryWrapper<>();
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
        if (entity != null) {
            entity.setTableCert(supplierCertMapper.listByForeignId(id));
            entity.setTableContract(supplierContractMapper.listByForeignId(id));
        }
        return entity;
    }

    /** Form→Entity：日期按 yyyy-MM-dd，避免 fastjson2 把 "2026-09-09" 当毫秒解析失败 */
    private static <T> T copyBean(Object source, Class<T> clazz) {
        String json = JSON.toJSONString(source, "yyyy-MM-dd", JSONWriter.Feature.WriteMapNullValue);
        return JSON.parseObject(json, clazz, "yyyy-MM-dd");
    }

    @Override
    @DSTransactional
    public void create(KcgSupplierForm form) {
        validateDraft(form);
        KcgSupplierEntity entity = copyBean(form, KcgSupplierEntity.class);
        entity.setId(RandomUtil.uuId());
        if (StringUtil.isEmpty(entity.getSupplierCode())) {
            entity.setSupplierCode(nextSupplierCode());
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
        String keepCode = db.getSupplierCode();
        KcgSupplierEntity entity = copyBean(form, KcgSupplierEntity.class);
        entity.setId(id);
        entity.setSupplierCode(keepCode);
        validateDraft(form);
        // 提交审核（进入合作审核中）时校验扩展必填项
        if ("合作审核中".equals(entity.getSupplierStatus()) && !"合作审核中".equals(db.getSupplierStatus())) {
            validateForAudit(form);
        }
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
        deleteChildren(id);
        this.removeById(id);
    }

    @Override
    @DSTransactional
    public void batchDelete(List<String> ids) {
        if (ids != null && !ids.isEmpty()) {
            for (String id : ids) {
                deleteChildren(id);
            }
            this.removeByIds(ids);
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

    /**
     * 草稿最低必填：供应商名称、联系人、联系方式。
     * 客户明确要求不允许再出现完全空白的供应商草稿。
     */
    private void validateDraft(KcgSupplierForm form) {
        if (form == null) {
            throw new RuntimeException("提交内容为空");
        }
        if (StringUtil.isEmpty(trim(form.getSupplierName()))) {
            throw new RuntimeException("请填写供应商名称");
        }
        if (StringUtil.isEmpty(trim(form.getContactName()))) {
            throw new RuntimeException("请填写联系人");
        }
        if (StringUtil.isEmpty(trim(form.getContactPhone())) && StringUtil.isEmpty(trim(form.getTelephone()))) {
            throw new RuntimeException("请填写联系方式");
        }
        String attach = form.getSupplierAttach();
        boolean hasQuote = StringUtil.isNotEmpty(attach) && (
                attach.contains("\"quote\"")
                || attach.contains("\"qual\"")
                || attach.contains("\"qualification\"")
                || (attach.trim().startsWith("[") && attach.contains("url")));
        if (!hasQuote) {
            throw new RuntimeException("请上传产品报价单（可放在资质与其他资料中）");
        }
    }

    /**
     * 提交审核前的扩展必填：品牌、品类、地区、营业执照。
     */
    private void validateForAudit(KcgSupplierForm form) {
        if (StringUtil.isEmpty(trim(form.getBrand()))) {
            throw new RuntimeException("提交审核前必须填写品牌");
        }
        if (StringUtil.isEmpty(trim(form.getMainCategory()))) {
            throw new RuntimeException("提交审核前必须选择品类");
        }
        if (StringUtil.isEmpty(trim(form.getProvinceCityDistrict())) && StringUtil.isEmpty(trim(form.getCountryCity()))) {
            throw new RuntimeException("提交审核前必须填写地区");
        }
        boolean hasLicense = false;
        String attach = form.getSupplierAttach();
        if (StringUtil.isNotEmpty(attach)) {
            // 营业执照在 supplierAttach 中以 group=license 标记
            hasLicense = attach.contains("\"group\":\"license\"") || attach.contains("\"group\": \"license\"");
        }
        if (!hasLicense) {
            throw new RuntimeException("提交审核前必须上传营业执照");
        }
    }

    private String trim(String v) {
        return v == null ? null : v.trim();
    }

    private String nextSupplierCode() {
        String day = new SimpleDateFormat("yyyyMMdd").format(new Date());
        int rnd = ThreadLocalRandom.current().nextInt(1000, 9999);
        return "SUP" + day + rnd;
    }

    @Override
    public void audit(String id, boolean pass, String comment) {
        KcgSupplierEntity db = this.getById(id);
        if (db == null) {
            throw new RuntimeException("供应商不存在");
        }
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
