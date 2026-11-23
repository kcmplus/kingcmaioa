package com.kingcmaioa.service.impl;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONWriter;
import com.baomidou.dynamic.datasource.annotation.DSTransactional;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.kingcmaioa.base.service.SuperServiceImpl;
import com.kingcmaioa.entity.KcgCustomerEntity;
import com.kingcmaioa.entity.KcgCustomerOwnerEntity;
import com.kingcmaioa.entity.KcgCustomerStoreEntity;
import com.kingcmaioa.entity.KcgCustomerTradeRefEntity;
import com.kingcmaioa.entity.KcgSmCompanyEntity;
import com.kingcmaioa.entity.KcgSmStoreEntity;
import com.kingcmaioa.mapper.KcgCustomerMapper;
import com.kingcmaioa.mapper.KcgCustomerOwnerMapper;
import com.kingcmaioa.mapper.KcgCustomerStoreMapper;
import com.kingcmaioa.mapper.KcgCustomerTradeRefMapper;
import com.kingcmaioa.mapper.KcgSmCompanyMapper;
import com.kingcmaioa.mapper.KcgSmStoreMapper;
import com.kingcmaioa.model.kcgcustomer.KcgCustomerForm;
import com.kingcmaioa.model.kcgcustomer.KcgCustomerOwnerModel;
import com.kingcmaioa.model.kcgcustomer.KcgCustomerPagination;
import com.kingcmaioa.model.kcgcustomer.KcgCustomerStoreModel;
import com.kingcmaioa.model.kcgcustomer.KcgCustomerTradeRefModel;
import com.kingcmaioa.service.KcgCustomerService;
import com.kingcmaioa.util.RandomUtil;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.UserProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;

/**
 * 客户档案（主数据）；可自动创建/同步门店管理侧客户公司壳
 */
@Service
@RequiredArgsConstructor
public class KcgCustomerServiceImpl extends SuperServiceImpl<KcgCustomerMapper, KcgCustomerEntity>
        implements KcgCustomerService {

    private final KcgCustomerOwnerMapper ownerMapper;
    private final KcgCustomerTradeRefMapper tradeRefMapper;
    private final KcgCustomerStoreMapper storeMapper;
    private final KcgSmCompanyMapper smCompanyMapper;
    private final KcgSmStoreMapper smStoreMapper;

    @Override
    public List<KcgCustomerEntity> getList(KcgCustomerPagination pagination) {
        QueryWrapper<KcgCustomerEntity> qw = new QueryWrapper<>();
        if (StringUtil.isNotEmpty(pagination.getKeyword())) {
            String kw = pagination.getKeyword().trim();
            qw.and(w -> w.like("applyNo", kw)
                    .or().like("legalName", kw)
                    .or().like("dbaName", kw)
                    .or().like("federalTaxId", kw)
                    .or().like("salesOwnerName", kw)
                    .or().like("apName", kw)
                    .or().like("apPhone", kw));
        }
        if (StringUtil.isNotEmpty(pagination.getCustomerSource())) {
            qw.eq("customerSource", pagination.getCustomerSource());
        }
        if (StringUtil.isNotEmpty(pagination.getBizRegion())) {
            qw.eq("bizRegion", pagination.getBizRegion());
        }
        if (StringUtil.isNotEmpty(pagination.getCustomerStatus())) {
            qw.eq("customerStatus", pagination.getCustomerStatus());
        }
        if (StringUtil.isNotEmpty(pagination.getSalesOwner())) {
            qw.eq("salesOwner", pagination.getSalesOwner());
        }
        if (StringUtil.isNotEmpty(pagination.getSmCompanyId())) {
            qw.eq("smCompanyId", pagination.getSmCompanyId());
        }
        String sidx = pagination.getSidx();
        String sort = pagination.getSort();
        Map<String, String> orderCols = new HashMap<>();
        orderCols.put("applyNo", "applyNo");
        orderCols.put("applyDate", "applyDate");
        orderCols.put("legalName", "legalName");
        orderCols.put("dbaName", "dbaName");
        orderCols.put("customerSource", "customerSource");
        orderCols.put("bizRegion", "bizRegion");
        orderCols.put("customerStatus", "customerStatus");
        orderCols.put("salesOwnerName", "salesOwnerName");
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

        Page<KcgCustomerEntity> page = new Page<>(pagination.getCurrentPage(), pagination.getPageSize());
        IPage<KcgCustomerEntity> result = this.page(page, qw);
        List<KcgCustomerEntity> records = result.getRecords();
        if (records != null) {
            for (KcgCustomerEntity e : records) {
                fillCompanySummary(e);
            }
        }
        return pagination.setData(records, result.getTotal());
    }

    @Override
    public KcgCustomerEntity getInfo(String id) {
        KcgCustomerEntity entity = this.getById(id);
        if (entity != null) {
            entity.setTableOwner(ownerMapper.listByForeignId(id));
            entity.setTableTradeRef(tradeRefMapper.listByForeignId(id));
            entity.setTableStore(mergeCustomerStores(id, entity.getSmCompanyId()));
            fillCompanySummary(entity);
        }
        return entity;
    }

    /**
     * 合并客户门店子表 + 门店管理中按 customerId/companyId 挂靠的门店，保证详情可点进门店。
     */
    private List<KcgCustomerStoreEntity> mergeCustomerStores(String customerId, String smCompanyId) {
        List<KcgCustomerStoreEntity> stores = storeMapper.listByForeignId(customerId);
        if (stores == null) {
            stores = new java.util.ArrayList<>();
        }
        java.util.Set<String> linked = new java.util.HashSet<>();
        for (KcgCustomerStoreEntity s : stores) {
            if (s != null && StringUtil.isNotEmpty(s.getSmStoreId())) {
                linked.add(s.getSmStoreId());
                KcgSmStoreEntity sm = smStoreMapper.selectById(s.getSmStoreId());
                if (sm != null) {
                    s.setStoreNo(sm.getStoreNo());
                    if (StringUtil.isEmpty(s.getStoreName())) {
                        s.setStoreName(sm.getStoreName());
                    }
                    if (StringUtil.isEmpty(s.getStoreCode())) {
                        s.setStoreCode(sm.getStoreNo());
                    }
                    if (StringUtil.isEmpty(s.getStorePhone())) {
                        s.setStorePhone(sm.getStorePhone());
                    }
                }
            }
        }
        QueryWrapper<KcgSmStoreEntity> sq = new QueryWrapper<>();
        if (StringUtil.isNotEmpty(smCompanyId)) {
            sq.and(w -> w.eq("customerId", customerId).or().eq("companyId", smCompanyId));
        } else {
            sq.eq("customerId", customerId);
        }
        sq.orderByDesc("f_creator_time");
        List<KcgSmStoreEntity> smList = smStoreMapper.selectList(sq);
        if (smList != null) {
            for (KcgSmStoreEntity sm : smList) {
                if (sm == null || StringUtil.isEmpty(sm.getId()) || linked.contains(sm.getId())) {
                    continue;
                }
                linked.add(sm.getId());
                KcgCustomerStoreEntity row = new KcgCustomerStoreEntity();
                row.setId(sm.getId());
                row.setForeignId(customerId);
                row.setSmStoreId(sm.getId());
                row.setStoreName(sm.getStoreName());
                row.setStoreCode(sm.getStoreNo());
                row.setStoreNo(sm.getStoreNo());
                row.setStorePhone(sm.getStorePhone());
                row.setShipContact(sm.getContactName());
                row.setShipPhone(sm.getContactPhone());
                row.setShipToAddress(sm.getAddress());
                stores.add(row);
            }
        }
        return stores;
    }

    private void fillCompanySummary(KcgCustomerEntity e) {
        if (e == null) {
            return;
        }
        if (StringUtil.isNotEmpty(e.getSmCompanyId())) {
            KcgSmCompanyEntity co = smCompanyMapper.selectById(e.getSmCompanyId());
            if (co != null) {
                e.setAccountNo(co.getAccountNo());
                e.setCompanyName(co.getCompanyName());
            }
        }
        QueryWrapper<KcgSmStoreEntity> sq = new QueryWrapper<>();
        if (StringUtil.isNotEmpty(e.getSmCompanyId())) {
            String companyId = e.getSmCompanyId();
            String customerId = e.getId();
            sq.and(w -> w.eq("customerId", customerId).or().eq("companyId", companyId));
        } else if (StringUtil.isNotEmpty(e.getId())) {
            sq.eq("customerId", e.getId());
        } else {
            e.setStoreCount(0);
            return;
        }
        Long cnt = smStoreMapper.selectCount(sq);
        e.setStoreCount(cnt == null ? 0 : cnt.intValue());
    }

    private static <T> T copyBean(Object source, Class<T> clazz) {
        String json = JSON.toJSONString(source, "yyyy-MM-dd", JSONWriter.Feature.WriteMapNullValue);
        return JSON.parseObject(json, clazz, "yyyy-MM-dd");
    }

    @Override
    @DSTransactional
    public void create(KcgCustomerForm form) {
        validateCompanyLink(null, form.getSmCompanyId());
        KcgCustomerEntity entity = copyBean(form, KcgCustomerEntity.class);
        entity.setId(RandomUtil.uuId());
        if (StringUtil.isEmpty(entity.getApplyNo())) {
            entity.setApplyNo(nextApplyNo());
        }
        if (entity.getApplyDate() == null) {
            entity.setApplyDate(new Date());
        }

        // 智能判断客户状态：根据填写内容决定是草稿还是待审核
        // 只填写了基础资料 -> draft（草稿）
        // 填写了完整申请信息 -> pending（待审核）
        if (StringUtil.isEmpty(entity.getCustomerStatus())) {
            boolean isFullApplication = StringUtil.isNotEmpty(entity.getFederalTaxId())
                    && entity.getApplyCreditLimit() != null
                    && StringUtil.isNotEmpty(entity.getBankAccountNo())
                    && StringUtil.isNotEmpty(entity.getSalesOwner());
            entity.setCustomerStatus(isFullApplication ? "pending" : "draft");
        }

        if (entity.getDisabledMark() == null) {
            entity.setDisabledMark(0);
        }
        if (entity.getLeasedPremises() == null) {
            entity.setLeasedPremises(0);
        }
        if (entity.getShipSameAsReg() == null) {
            entity.setShipSameAsReg(0);
        }
        if (entity.getNeedPersonalGuarantee() == null) {
            entity.setNeedPersonalGuarantee(0);
        }
        Date now = new Date();
        entity.setCreatorTime(now);
        entity.setCreatorUserId(UserProvider.getLoginUserId());
        this.save(entity);
        saveOwners(entity.getId(), form.getTableOwner());
        saveTradeRefs(entity.getId(), form.getTableTradeRef());
        // 无 smCompanyId 时自动建公司壳，再建/同步门店
        ensureCompanyShell(entity);
        validateStoreRows(entity.getSmCompanyId(), form.getTableStore());
        saveStores(entity.getId(), form.getTableStore());
        bindCompanyAndStores(entity.getId(), entity.getSmCompanyId());
    }

    @Override
    @DSTransactional
    public void update(String id, KcgCustomerForm form) {
        KcgCustomerEntity db = this.getById(id);
        if (db == null) {
            return;
        }
        // 表单未传公司时保留已有绑定，避免误清空后重复建壳
        String smCompanyId = form.getSmCompanyId();
        if (StringUtil.isEmpty(smCompanyId)) {
            smCompanyId = db.getSmCompanyId();
        }
        validateCompanyLink(id, smCompanyId);
        String keepApplyNo = db.getApplyNo();
        String oldCompanyId = db.getSmCompanyId();
        KcgCustomerEntity entity = copyBean(form, KcgCustomerEntity.class);
        entity.setId(id);
        entity.setApplyNo(keepApplyNo);
        entity.setSmCompanyId(smCompanyId);
        entity.setLastModifyTime(new Date());
        entity.setLastModifyUserId(UserProvider.getLoginUserId());
        this.updateById(entity);
        saveOwners(id, form.getTableOwner());
        saveTradeRefs(id, form.getTableTradeRef());
        ensureCompanyShell(entity);
        validateStoreRows(entity.getSmCompanyId(), form.getTableStore());
        saveStores(id, form.getTableStore());
        if (StringUtil.isNotEmpty(oldCompanyId)
                && StringUtil.isNotEmpty(entity.getSmCompanyId())
                && !oldCompanyId.equals(entity.getSmCompanyId())) {
            clearCompanyCustomer(oldCompanyId, id);
        }
        bindCompanyAndStores(id, entity.getSmCompanyId());
    }

    @Override
    @DSTransactional
    public void delete(String id) {
        KcgCustomerEntity db = this.getById(id);
        if (db != null && StringUtil.isNotEmpty(db.getSmCompanyId())) {
            clearCompanyCustomer(db.getSmCompanyId(), id);
        }
        deleteChildren(id);
        this.removeById(id);
    }

    @Override
    @DSTransactional
    public void batchDelete(List<String> ids) {
        if (ids != null && !ids.isEmpty()) {
            for (String id : ids) {
                KcgCustomerEntity db = this.getById(id);
                if (db != null && StringUtil.isNotEmpty(db.getSmCompanyId())) {
                    clearCompanyCustomer(db.getSmCompanyId(), id);
                }
                deleteChildren(id);
            }
            this.removeByIds(ids);
        }
    }

    /**
     * 允许创建时不选公司（后续 ensureCompanyShell 自动建壳）；
     * 若显式传入公司，仍强制客户↔公司 1:1。
     */
    private void validateCompanyLink(String customerId, String smCompanyId) {
        if (StringUtil.isEmpty(smCompanyId)) {
            return;
        }
        KcgSmCompanyEntity co = smCompanyMapper.selectById(smCompanyId);
        if (co == null) {
            throw new RuntimeException("客户公司不存在");
        }
        if (StringUtil.isNotEmpty(co.getCustomerId())
                && (customerId == null || !co.getCustomerId().equals(customerId))) {
            throw new RuntimeException("该公司已关联其他客户档案");
        }
        QueryWrapper<KcgCustomerEntity> qw = new QueryWrapper<>();
        qw.eq("smCompanyId", smCompanyId);
        if (StringUtil.isNotEmpty(customerId)) {
            qw.ne("f_id", customerId);
        }
        if (this.count(qw) > 0) {
            throw new RuntimeException("该公司已关联其他客户档案");
        }
    }

    @Override
    public String ensureCompanyShell(KcgCustomerEntity customer) {
        if (customer == null || StringUtil.isEmpty(customer.getId())) {
            return null;
        }
        String companyName = StringUtil.isNotEmpty(customer.getLegalName())
                ? customer.getLegalName() : customer.getDbaName();
        String regAddr = joinAddress(customer.getRegStreet(), customer.getRegCity(),
                customer.getRegStateAddr(), customer.getRegZip());
        String shipAddr = joinAddress(customer.getShipStreet(), customer.getShipCity(),
                customer.getShipState(), customer.getShipZip());

        if (StringUtil.isNotEmpty(customer.getSmCompanyId())) {
            KcgSmCompanyEntity co = smCompanyMapper.selectById(customer.getSmCompanyId());
            if (co != null) {
                UpdateWrapper<KcgSmCompanyEntity> uw = new UpdateWrapper<>();
                uw.eq("f_id", co.getId())
                        .set("companyName", companyName)
                        .set("legalName", customer.getLegalName())
                        .set("dbaName", customer.getDbaName())
                        .set("ein", customer.getFederalTaxId())
                        .set("contactName", customer.getApName())
                        .set("contactPhone", customer.getCompanyPhone())
                        .set("contactEmail", customer.getCompanyEmail())
                        .set("apName", customer.getApName())
                        .set("apEmail", customer.getApEmail())
                        .set("apPhone", customer.getApPhone())
                        .set("regAddress", regAddr)
                        .set("billAddress", regAddr)
                        .set("shipAddress", shipAddr)
                        .set("customerId", customer.getId())
                        .set("f_last_modify_time", new Date())
                        .set("f_last_modify_user_id", UserProvider.getLoginUserId());
                smCompanyMapper.update(null, uw);
                return co.getId();
            }
            // 绑定的公司已不存在，下面新建壳
        }

        KcgSmCompanyEntity co = new KcgSmCompanyEntity();
        co.setId(RandomUtil.uuId());
        co.setAccountNo(nextCompanyAccountNo());
        co.setCompanyName(companyName);
        co.setLegalName(customer.getLegalName());
        co.setDbaName(customer.getDbaName());
        co.setEin(customer.getFederalTaxId());
        co.setContactName(customer.getApName());
        co.setContactPhone(customer.getCompanyPhone());
        co.setContactEmail(customer.getCompanyEmail());
        co.setApName(customer.getApName());
        co.setApEmail(customer.getApEmail());
        co.setApPhone(customer.getApPhone());
        co.setRegAddress(regAddr);
        co.setBillAddress(regAddr);
        co.setShipAddress(shipAddr);
        co.setCustomerId(customer.getId());
        co.setAccountStatus("profile");
        co.setCreditStatus("none");
        co.setTradeMethod("cannot_order");
        co.setDisabledMark(0);
        Date now = new Date();
        co.setCreatorTime(now);
        co.setCreatorUserId(UserProvider.getLoginUserId());
        smCompanyMapper.insert(co);

        UpdateWrapper<KcgCustomerEntity> cuw = new UpdateWrapper<>();
        cuw.eq("f_id", customer.getId()).set("smCompanyId", co.getId());
        this.update(null, cuw);
        customer.setSmCompanyId(co.getId());
        return co.getId();
    }

    private static String joinAddress(String street, String city, String state, String zip) {
        StringBuilder sb = new StringBuilder();
        if (StringUtil.isNotEmpty(street)) {
            sb.append(street.trim());
        }
        if (StringUtil.isNotEmpty(city)) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(city.trim());
        }
        if (StringUtil.isNotEmpty(state)) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(state.trim());
        }
        if (StringUtil.isNotEmpty(zip)) {
            if (sb.length() > 0) {
                sb.append(" ");
            }
            sb.append(zip.trim());
        }
        return sb.length() == 0 ? null : sb.toString();
    }

    private String nextCompanyAccountNo() {
        QueryWrapper<KcgSmCompanyEntity> qw = new QueryWrapper<>();
        qw.orderByDesc("accountNo").last("LIMIT 50");
        int max = 0;
        List<KcgSmCompanyEntity> list = smCompanyMapper.selectList(qw);
        if (list != null) {
            for (KcgSmCompanyEntity c : list) {
                if (c.getAccountNo() == null) {
                    continue;
                }
                String digits = c.getAccountNo().replaceAll("\\D", "");
                if (digits.isEmpty()) {
                    continue;
                }
                try {
                    int v = Integer.parseInt(digits.substring(Math.max(0, digits.length() - 5)));
                    if (v > max) {
                        max = v;
                    }
                } catch (NumberFormatException ignore) {
                    // skip
                }
            }
        }
        return String.format("CUS-%05d", max + 1);
    }

    private void validateStoreRows(String smCompanyId, List<KcgCustomerStoreModel> rows) {
        if (rows == null || rows.isEmpty() || StringUtil.isEmpty(smCompanyId)) {
            return;
        }
        for (KcgCustomerStoreModel row : rows) {
            if (row == null || StringUtil.isEmpty(row.getSmStoreId())) {
                continue;
            }
            KcgSmStoreEntity sm = smStoreMapper.selectById(row.getSmStoreId());
            if (sm == null) {
                throw new RuntimeException("关联门店不存在：" + row.getSmStoreId());
            }
            if (!smCompanyId.equals(sm.getCompanyId())) {
                throw new RuntimeException("门店不属于所选客户公司：" + sm.getStoreName());
            }
        }
    }

    private void bindCompanyAndStores(String customerId, String smCompanyId) {
        if (StringUtil.isEmpty(smCompanyId)) {
            return;
        }
        KcgSmCompanyEntity upd = new KcgSmCompanyEntity();
        upd.setId(smCompanyId);
        upd.setCustomerId(customerId);
        smCompanyMapper.updateById(upd);

        UpdateWrapper<KcgSmStoreEntity> uw = new UpdateWrapper<>();
        uw.eq("companyId", smCompanyId).set("customerId", customerId);
        smStoreMapper.update(null, uw);
    }

    private void clearCompanyCustomer(String smCompanyId, String customerId) {
        if (StringUtil.isEmpty(smCompanyId)) {
            return;
        }
        KcgSmCompanyEntity co = smCompanyMapper.selectById(smCompanyId);
        if (co != null && customerId != null && customerId.equals(co.getCustomerId())) {
            UpdateWrapper<KcgSmCompanyEntity> uw = new UpdateWrapper<>();
            uw.eq("f_id", smCompanyId).set("customerId", null);
            smCompanyMapper.update(null, uw);
        }
        UpdateWrapper<KcgSmStoreEntity> sw = new UpdateWrapper<>();
        sw.eq("companyId", smCompanyId).eq("customerId", customerId).set("customerId", null);
        smStoreMapper.update(null, sw);
    }

    private void deleteChildren(String customerId) {
        ownerMapper.deleteByForeignId(customerId);
        tradeRefMapper.deleteByForeignId(customerId);
        storeMapper.deleteByForeignId(customerId);
    }

    private void saveOwners(String customerId, List<KcgCustomerOwnerModel> rows) {
        ownerMapper.deleteByForeignId(customerId);
        if (rows == null || rows.isEmpty()) {
            return;
        }
        long sort = 0;
        for (KcgCustomerOwnerModel row : rows) {
            if (row == null || StringUtil.isEmpty(row.getName())) {
                continue;
            }
            KcgCustomerOwnerEntity ent = copyBean(row, KcgCustomerOwnerEntity.class);
            ent.setId(RandomUtil.uuId());
            ent.setForeignId(customerId);
            ent.setSortCode(sort++);
            ownerMapper.insert(ent);
        }
    }

    private void saveTradeRefs(String customerId, List<KcgCustomerTradeRefModel> rows) {
        tradeRefMapper.deleteByForeignId(customerId);
        if (rows == null || rows.isEmpty()) {
            return;
        }
        long sort = 0;
        for (KcgCustomerTradeRefModel row : rows) {
            if (row == null || StringUtil.isEmpty(row.getCompanyName())) {
                continue;
            }
            KcgCustomerTradeRefEntity ent = copyBean(row, KcgCustomerTradeRefEntity.class);
            ent.setId(RandomUtil.uuId());
            ent.setForeignId(customerId);
            ent.setSortCode(sort++);
            tradeRefMapper.insert(ent);
        }
    }

    private void saveStores(String customerId, List<KcgCustomerStoreModel> rows) {
        storeMapper.deleteByForeignId(customerId);
        if (rows == null || rows.isEmpty()) {
            return;
        }
        long sort = 0;
        for (KcgCustomerStoreModel row : rows) {
            if (row == null || StringUtil.isEmpty(row.getStoreName())) {
                continue;
            }
            if (StringUtil.isNotEmpty(row.getSmStoreId())) {
                KcgSmStoreEntity sm = smStoreMapper.selectById(row.getSmStoreId());
                if (sm != null) {
                    if (StringUtil.isEmpty(row.getStoreName())) {
                        row.setStoreName(sm.getStoreName());
                    }
                    if (StringUtil.isEmpty(row.getStoreCode())) {
                        row.setStoreCode(sm.getStoreNo());
                    }
                    if (StringUtil.isEmpty(row.getStorePhone())) {
                        row.setStorePhone(sm.getStorePhone());
                    }
                    // 同步挂靠客户与公司
                    KcgCustomerEntity cust = this.getById(customerId);
                    String companyId = cust == null ? null : cust.getSmCompanyId();
                    UpdateWrapper<KcgSmStoreEntity> sw = new UpdateWrapper<>();
                    sw.eq("f_id", sm.getId()).set("customerId", customerId);
                    if (StringUtil.isNotEmpty(companyId)) {
                        sw.set("companyId", companyId);
                    }
                    smStoreMapper.update(null, sw);
                }
            } else {
                // 未关联门店档案：直接在门店管理中建档并挂载到该客户
                row.setSmStoreId(createStoreProfile(customerId, row));
            }
            KcgCustomerStoreEntity ent = copyBean(row, KcgCustomerStoreEntity.class);
            ent.setId(RandomUtil.uuId());
            ent.setForeignId(customerId);
            ent.setSmStoreId(row.getSmStoreId());
            ent.setSortCode(sort++);
            // 门店编码统一系统生成，忽略表单值，保证「KCGSTR-00128」格式且全局唯一
            String generated = uniqueStoreCode();
            ent.setStoreCode(generated);
            syncSmStoreNo(row.getSmStoreId(), generated);
            if (ent.getBillToSameAsReg() == null) {
                ent.setBillToSameAsReg(0);
            }
            if (ent.getShipToSameAsShip() == null) {
                ent.setShipToSameAsShip(0);
            }
            storeMapper.insert(ent);
        }
    }

    /**
     * 客户侧门店编码与门店管理侧门店编号保持一致，避免两处显示不同编号。
     */
    private void syncSmStoreNo(String smStoreId, String storeCode) {
        if (StringUtil.isEmpty(smStoreId) || StringUtil.isEmpty(storeCode)) {
            return;
        }
        KcgSmStoreEntity sm = smStoreMapper.selectById(smStoreId);
        if (sm == null || storeCode.equals(sm.getStoreNo())) {
            return;
        }
        com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper<KcgSmStoreEntity> uw =
                new com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper<>();
        uw.eq(KcgSmStoreEntity::getId, smStoreId).set(KcgSmStoreEntity::getStoreNo, storeCode);
        smStoreMapper.update(null, uw);
    }

    /**
     * 客户录入时新建门店，同步生成门店管理档案（此阶段不校验门头照片，后续在门店管理中补充）
     */
    private String createStoreProfile(String customerId, KcgCustomerStoreModel row) {
        KcgCustomerEntity customer = this.getById(customerId);
        KcgSmStoreEntity store = new KcgSmStoreEntity();
        store.setId(RandomUtil.uuId());
        store.setStoreName(row.getStoreName());
        // 门店编号只由系统生成，不再沿用表单里的历史编码
        String code = uniqueStoreCode();
        store.setStoreNo(code);
        row.setStoreCode(code);
        store.setCompanyId(customer == null ? null : customer.getSmCompanyId());
        store.setCustomerId(customerId);
        store.setStorePhone(row.getStorePhone());
        store.setContactName(row.getShipContact());
        store.setContactPhone(row.getShipPhone());
        store.setAddress(row.getShipToAddress());
        store.setRemark(row.getShipRemark());
        store.setAccountStatus("profile");
        store.setCreditStatus("none");
        store.setTradeMethod("cannot_order");
        store.setPhotoCount(0);
        store.setDisabledMark(0);
        store.setCreatorTime(new Date());
        store.setCreatorUserId(UserProvider.getLoginUserId());
        smStoreMapper.insert(store);
        return store.getId();
    }

    private String nextStoreNo() {
        QueryWrapper<KcgSmStoreEntity> qw = new QueryWrapper<>();
        qw.orderByDesc("storeNo").last("LIMIT 50");
        int max = 0;
        List<KcgSmStoreEntity> list = smStoreMapper.selectList(qw);
        if (list != null) {
            for (KcgSmStoreEntity s : list) {
                if (s.getStoreNo() == null) {
                    continue;
                }
                String digits = s.getStoreNo().replaceAll("\\D", "");
                if (digits.isEmpty()) {
                    continue;
                }
                try {
                    int v = Integer.parseInt(digits.substring(Math.max(0, digits.length() - 5)));
                    if (v > max) {
                        max = v;
                    }
                } catch (NumberFormatException ignore) {
                    // 非标准编号跳过
                }
            }
        }
        return String.format("KCGSTR-%05d", max + 1);
    }

    /**
     * 门店编码统一由系统生成，不允许表单自带值参与，
     * 避免历史版本产出 KCG-S00128 / STR-00128 / ST2026... 多种命名。
     */
    private String nextStoreCode() {
        return nextStoreNo();
    }

    /** 编码已存在时自增重试，保证唯一 */
    private String uniqueStoreCode() {
        String code = nextStoreCode();
        int guard = 0;
        while (storeCodeExists(code) && guard++ < 100) {
            String digits = code.replaceAll("\\D", "");
            int n = digits.isEmpty() ? 0 : Integer.parseInt(digits);
            code = String.format("KCGSTR-%05d", n + 1);
        }
        return code;
    }

    private boolean storeCodeExists(String code) {
        if (StringUtil.isEmpty(code)) {
            return false;
        }
        Long c = storeMapper.selectCount(
                new QueryWrapper<KcgCustomerStoreEntity>().eq("storeCode", code));
        if (c != null && c > 0) {
            return true;
        }
        Long c2 = smStoreMapper.selectCount(
                new QueryWrapper<KcgSmStoreEntity>().eq("storeNo", code));
        return c2 != null && c2 > 0;
    }

    private String nextApplyNo() {
        String day = new SimpleDateFormat("yyyyMMdd").format(new Date());
        int rnd = ThreadLocalRandom.current().nextInt(1000, 9999);
        return "CUS" + day + rnd;
    }
}
