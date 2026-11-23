package com.kingcmaioa.service.impl;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONWriter;
import com.baomidou.dynamic.datasource.annotation.DSTransactional;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.kingcmaioa.base.service.SuperServiceImpl;
import com.kingcmaioa.entity.KcgCreditMemoEntity;
import com.kingcmaioa.entity.KcgCustomerEntity;
import com.kingcmaioa.entity.KcgCustomerStoreEntity;
import com.kingcmaioa.entity.KcgSalesInvoiceEntity;
import com.kingcmaioa.entity.KcgSmCompanyEntity;
import com.kingcmaioa.entity.KcgSmCreditEntity;
import com.kingcmaioa.entity.KcgSmCreditRefEntity;
import com.kingcmaioa.entity.KcgSmOnboardEntity;
import com.kingcmaioa.entity.KcgSmStoreEntity;
import com.kingcmaioa.entity.KcgSmStorePhotoEntity;
import com.kingcmaioa.entity.KcgStoreDeliveryEntity;
import com.kingcmaioa.entity.KcgStoreOutEntity;
import com.kingcmaioa.entity.KcgStoreReturnEntity;
import com.kingcmaioa.entity.KcgStoreSoEntity;
import com.kingcmaioa.mapper.KcgCreditMemoMapper;
import com.kingcmaioa.mapper.KcgCustomerMapper;
import com.kingcmaioa.mapper.KcgCustomerStoreMapper;
import com.kingcmaioa.mapper.KcgSalesInvoiceMapper;
import com.kingcmaioa.mapper.KcgSmCompanyMapper;
import com.kingcmaioa.mapper.KcgSmCreditMapper;
import com.kingcmaioa.mapper.KcgSmCreditRefMapper;
import com.kingcmaioa.mapper.KcgSmOnboardMapper;
import com.kingcmaioa.mapper.KcgSmStoreMapper;
import com.kingcmaioa.mapper.KcgSmStoreOrderMapper;
import com.kingcmaioa.mapper.KcgSmStorePhotoMapper;
import com.kingcmaioa.mapper.KcgStoreDeliveryMapper;
import com.kingcmaioa.mapper.KcgStoreOutMapper;
import com.kingcmaioa.mapper.KcgStoreReturnMapper;
import com.kingcmaioa.mapper.KcgStoreSoMapper;
import com.kingcmaioa.model.kcgstoremgmt.KcgSmAuditForm;
import com.kingcmaioa.model.kcgstoremgmt.KcgSmCompanyForm;
import com.kingcmaioa.model.kcgstoremgmt.KcgSmCompanyPagination;
import com.kingcmaioa.model.kcgstoremgmt.KcgSmCreditForm;
import com.kingcmaioa.model.kcgstoremgmt.KcgSmCreditPagination;
import com.kingcmaioa.model.kcgstoremgmt.KcgSmCreditRefModel;
import com.kingcmaioa.model.kcgstoremgmt.KcgSmOnboardForm;
import com.kingcmaioa.model.kcgstoremgmt.KcgSmOnboardPagination;
import com.kingcmaioa.model.kcgstoremgmt.KcgSmStoreForm;
import com.kingcmaioa.model.kcgstoremgmt.KcgSmStorePagination;
import com.kingcmaioa.model.kcgstoremgmt.KcgSmStorePhotoModel;
import com.kingcmaioa.permission.entity.UserEntity;
import com.kingcmaioa.permission.service.UserService;
import com.kingcmaioa.service.KcgCustomerService;
import com.kingcmaioa.service.KcgDataScopeService;
import com.kingcmaioa.service.KcgStoreMgmtService;
import com.kingcmaioa.util.RandomUtil;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.UserProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;
import java.util.stream.Collectors;

/**
 * 门店管理 + 开户 + 授信
 */
@Service
@RequiredArgsConstructor
public class KcgStoreMgmtServiceImpl extends SuperServiceImpl<KcgSmCompanyMapper, KcgSmCompanyEntity>
        implements KcgStoreMgmtService {

    private final KcgSmCompanyMapper companyMapper;
    private final KcgSmStoreMapper storeMapper;
    private final KcgSmStorePhotoMapper photoMapper;
    private final KcgSmOnboardMapper onboardMapper;
    private final KcgSmCreditMapper creditMapper;
    private final KcgSmCreditRefMapper creditRefMapper;
    private final KcgCustomerMapper customerMapper;
    private final KcgCustomerStoreMapper customerStoreMapper;
    private final KcgSmStoreOrderMapper storeOrderMapper;
    private final KcgStoreSoMapper storeSoMapper;
    private final KcgStoreOutMapper storeOutMapper;
    private final KcgStoreDeliveryMapper storeDeliveryMapper;
    private final KcgStoreReturnMapper storeReturnMapper;
    private final KcgSalesInvoiceMapper salesInvoiceMapper;
    private final KcgCreditMemoMapper creditMemoMapper;
    private final KcgDataScopeService dataScopeService;
    private final UserService userService;
    @Lazy
    private final KcgCustomerService kcgCustomerService;

    private static <T> T copyBean(Object source, Class<T> clazz) {
        String json = JSON.toJSONString(source, "yyyy-MM-dd", JSONWriter.Feature.WriteMapNullValue);
        return JSON.parseObject(json, clazz, "yyyy-MM-dd");
    }

    // ---------------- Company ----------------

    @Override
    public List<KcgSmCompanyEntity> getCompanyList(KcgSmCompanyPagination pagination) {
        QueryWrapper<KcgSmCompanyEntity> qw = new QueryWrapper<>();
        if (StringUtil.isNotEmpty(pagination.getKeyword())) {
            String kw = pagination.getKeyword().trim();
            qw.and(w -> w.like("accountNo", kw).or().like("companyName", kw).or().like("legalName", kw)
                    .or().like("dbaName", kw).or().like("ein", kw).or().like("apName", kw));
        }
        if (StringUtil.isNotEmpty(pagination.getAccountStatus())) {
            qw.eq("accountStatus", pagination.getAccountStatus());
        }
        if (StringUtil.isNotEmpty(pagination.getCreditStatus())) {
            qw.eq("creditStatus", pagination.getCreditStatus());
        }
        qw.orderByDesc("f_creator_time").orderByDesc("f_id");
        Page<KcgSmCompanyEntity> page = new Page<>(pagination.getCurrentPage(), pagination.getPageSize());
        IPage<KcgSmCompanyEntity> result = companyMapper.selectPage(page, qw);
        List<KcgSmCompanyEntity> records = result.getRecords();
        if (records != null) {
            for (KcgSmCompanyEntity c : records) {
                QueryWrapper<KcgSmStoreEntity> sq = new QueryWrapper<>();
                sq.eq("companyId", c.getId());
                Long cnt = storeMapper.selectCount(sq);
                c.setStoreCount(cnt == null ? 0 : cnt.intValue());
                fillCompanyCustomer(c);
            }
        }
        return pagination.setData(records, result.getTotal());
    }

    @Override
    public Map<String, Object> getCompanyInfo(String id) {
        KcgSmCompanyEntity entity = companyMapper.selectById(id);
        if (entity == null) {
            return null;
        }
        QueryWrapper<KcgSmStoreEntity> qw = new QueryWrapper<>();
        qw.eq("companyId", id).orderByDesc("f_creator_time");
        List<KcgSmStoreEntity> stores = storeMapper.selectList(qw);
        entity.setStoreCount(stores == null ? 0 : stores.size());
        fillCompanyCustomer(entity);
        String json = JSON.toJSONString(entity);
        Map<String, Object> map = JSON.parseObject(json, Map.class);
        if (map != null) {
            map.put("id", entity.getId());
            map.put("storeCount", entity.getStoreCount());
            map.put("stores", JSON.parseArray(JSON.toJSONString(stores), Map.class));
            map.put("customerId", entity.getCustomerId());
            map.put("customerApplyNo", entity.getCustomerApplyNo());
            map.put("customerLegalName", entity.getCustomerLegalName());
            map.put("customerStatus", entity.getCustomerStatus());
        }
        return map;
    }

    @Override
    @DSTransactional
    public void createCompany(KcgSmCompanyForm form) {
        KcgSmCompanyEntity entity = copyBean(form, KcgSmCompanyEntity.class);
        entity.setId(RandomUtil.uuId());
        if (StringUtil.isEmpty(entity.getAccountNo())) {
            entity.setAccountNo(nextNo("CUS-"));
        }
        if (StringUtil.isEmpty(entity.getAccountStatus())) {
            entity.setAccountStatus("profile");
        }
        if (StringUtil.isEmpty(entity.getCreditStatus())) {
            entity.setCreditStatus("none");
        }
        if (StringUtil.isEmpty(entity.getTradeMethod())) {
            entity.setTradeMethod("cannot_order");
        }
        Date now = new Date();
        entity.setCreatorTime(now);
        entity.setCreatorUserId(UserProvider.getLoginUserId());
        companyMapper.insert(entity);
    }

    @Override
    @DSTransactional
    public void updateCompany(String id, KcgSmCompanyForm form) {
        KcgSmCompanyEntity db = companyMapper.selectById(id);
        if (db == null) {
            return;
        }
        KcgSmCompanyEntity entity = copyBean(form, KcgSmCompanyEntity.class);
        entity.setId(id);
        entity.setAccountNo(db.getAccountNo());
        entity.setLastModifyTime(new Date());
        entity.setLastModifyUserId(UserProvider.getLoginUserId());
        companyMapper.updateById(entity);
    }

    @Override
    @DSTransactional
    public void deleteCompany(String id) {
        QueryWrapper<KcgSmStoreEntity> qw = new QueryWrapper<>();
        qw.eq("companyId", id);
        List<KcgSmStoreEntity> stores = storeMapper.selectList(qw);
        if (stores != null) {
            for (KcgSmStoreEntity s : stores) {
                photoMapper.deleteByStoreId(s.getId());
                storeMapper.deleteById(s.getId());
            }
        }
        QueryWrapper<KcgSmOnboardEntity> qo = new QueryWrapper<>();
        qo.eq("companyId", id);
        onboardMapper.delete(qo);
        QueryWrapper<KcgSmCreditEntity> qc = new QueryWrapper<>();
        qc.eq("companyId", id);
        List<KcgSmCreditEntity> credits = creditMapper.selectList(qc);
        if (credits != null) {
            for (KcgSmCreditEntity c : credits) {
                creditRefMapper.deleteByForeignId(c.getId());
            }
        }
        creditMapper.delete(qc);
        KcgSmCompanyEntity company = companyMapper.selectById(id);
        if (company != null && StringUtil.isNotEmpty(company.getCustomerId())) {
            clearCustomerCompanyLink(company.getCustomerId());
        }
        companyMapper.deleteById(id);
    }

    private void clearCustomerCompanyLink(String customerId) {
        if (StringUtil.isEmpty(customerId)) {
            return;
        }
        UpdateWrapper<KcgCustomerEntity> uw = new UpdateWrapper<>();
        uw.eq("f_id", customerId).set("smCompanyId", null);
        customerMapper.update(null, uw);
    }

    private void fillCompanyCustomer(KcgSmCompanyEntity c) {
        if (c == null || StringUtil.isEmpty(c.getCustomerId())) {
            return;
        }
        KcgCustomerEntity cust = customerMapper.selectById(c.getCustomerId());
        if (cust != null) {
            c.setCustomerApplyNo(cust.getApplyNo());
            c.setCustomerLegalName(cust.getLegalName());
            c.setCustomerStatus(cust.getCustomerStatus());
        }
    }

    @Override
    @DSTransactional
    public String createCustomerFromCompany(String companyId) {
        KcgSmCompanyEntity company = companyMapper.selectById(companyId);
        if (company == null) {
            throw new RuntimeException("客户公司不存在");
        }
        if (StringUtil.isNotEmpty(company.getCustomerId())) {
            throw new RuntimeException("该公司已关联客户档案");
        }
        QueryWrapper<KcgCustomerEntity> occupied = new QueryWrapper<>();
        occupied.eq("smCompanyId", companyId);
        if (customerMapper.selectCount(occupied) > 0) {
            throw new RuntimeException("该公司已关联客户档案");
        }

        String customerId = RandomUtil.uuId();
        KcgCustomerEntity cust = new KcgCustomerEntity();
        cust.setId(customerId);
        cust.setSmCompanyId(companyId);
        cust.setApplyNo(nextCustomerApplyNo());
        cust.setApplyDate(new Date());
        cust.setLegalName(StringUtil.isNotEmpty(company.getLegalName()) ? company.getLegalName() : company.getCompanyName());
        cust.setDbaName(company.getDbaName());
        cust.setFederalTaxId(company.getEin());
        cust.setApName(company.getApName());
        cust.setApEmail(company.getApEmail());
        cust.setApPhone(company.getApPhone());
        cust.setCompanyPhone(company.getContactPhone());
        cust.setCompanyEmail(company.getContactEmail());
        if (StringUtil.isNotEmpty(company.getRegAddress())) {
            cust.setRegStreet(company.getRegAddress());
        }
        if (StringUtil.isNotEmpty(company.getShipAddress())) {
            cust.setShipStreet(company.getShipAddress());
        }
        cust.setCustomerStatus("pending");
        cust.setDisabledMark(0);
        cust.setLeasedPremises(0);
        cust.setShipSameAsReg(0);
        cust.setNeedPersonalGuarantee(0);
        Date now = new Date();
        cust.setCreatorTime(now);
        cust.setCreatorUserId(UserProvider.getLoginUserId());
        customerMapper.insert(cust);

        QueryWrapper<KcgSmStoreEntity> sq = new QueryWrapper<>();
        sq.eq("companyId", companyId).orderByAsc("f_creator_time");
        List<KcgSmStoreEntity> stores = storeMapper.selectList(sq);
        long sort = 0;
        if (stores != null) {
            for (KcgSmStoreEntity s : stores) {
                KcgCustomerStoreEntity row = new KcgCustomerStoreEntity();
                row.setId(RandomUtil.uuId());
                row.setForeignId(customerId);
                row.setSmStoreId(s.getId());
                row.setStoreName(s.getStoreName());
                row.setStoreCode(s.getStoreNo());
                row.setStorePhone(s.getStorePhone());
                row.setShipContact(s.getContactName());
                row.setShipPhone(s.getContactPhone());
                row.setBillToSameAsReg(0);
                row.setShipToSameAsShip(0);
                row.setSortCode(sort++);
                customerStoreMapper.insert(row);

                UpdateWrapper<KcgSmStoreEntity> sw = new UpdateWrapper<>();
                sw.eq("f_id", s.getId()).set("customerId", customerId);
                storeMapper.update(null, sw);
            }
        }

        UpdateWrapper<KcgSmCompanyEntity> cw = new UpdateWrapper<>();
        cw.eq("f_id", companyId).set("customerId", customerId);
        companyMapper.update(null, cw);
        return customerId;
    }

    @Override
    @DSTransactional
    public void linkCustomer(String companyId, String customerId) {
        if (StringUtil.isEmpty(customerId)) {
            throw new RuntimeException("请选择客户档案");
        }
        KcgSmCompanyEntity company = companyMapper.selectById(companyId);
        if (company == null) {
            throw new RuntimeException("客户公司不存在");
        }
        if (StringUtil.isNotEmpty(company.getCustomerId())) {
            throw new RuntimeException("该公司已关联客户档案");
        }
        KcgCustomerEntity cust = customerMapper.selectById(customerId);
        if (cust == null) {
            throw new RuntimeException("客户档案不存在");
        }
        if (StringUtil.isNotEmpty(cust.getSmCompanyId()) && !companyId.equals(cust.getSmCompanyId())) {
            throw new RuntimeException("该客户档案已关联其他公司");
        }
        QueryWrapper<KcgSmCompanyEntity> cq = new QueryWrapper<>();
        cq.eq("customerId", customerId);
        if (companyMapper.selectCount(cq) > 0) {
            throw new RuntimeException("该客户档案已被其他公司关联");
        }

        UpdateWrapper<KcgCustomerEntity> cuw = new UpdateWrapper<>();
        cuw.eq("f_id", customerId)
                .set("smCompanyId", companyId)
                .set("f_last_modify_time", new Date())
                .set("f_last_modify_user_id", UserProvider.getLoginUserId());
        customerMapper.update(null, cuw);

        UpdateWrapper<KcgSmCompanyEntity> cow = new UpdateWrapper<>();
        cow.eq("f_id", companyId).set("customerId", customerId);
        companyMapper.update(null, cow);

        UpdateWrapper<KcgSmStoreEntity> sow = new UpdateWrapper<>();
        sow.eq("companyId", companyId).set("customerId", customerId);
        storeMapper.update(null, sow);
    }

    private String nextCustomerApplyNo() {
        String day = new SimpleDateFormat("yyyyMMdd").format(new Date());
        int rnd = ThreadLocalRandom.current().nextInt(1000, 9999);
        return "CUS" + day + rnd;
    }

    // ---------------- Store ----------------

    @Override
    public List<KcgSmStoreEntity> getStoreList(KcgSmStorePagination pagination) {
        QueryWrapper<KcgSmStoreEntity> qw = new QueryWrapper<>();
        if (StringUtil.isNotEmpty(pagination.getKeyword())) {
            String kw = pagination.getKeyword().trim();
            qw.and(w -> w.like("storeNo", kw).or().like("storeName", kw).or().like("city", kw)
                    .or().like("address", kw).or().like("contactName", kw).or().like("contactPhone", kw));
        }
        if (StringUtil.isNotEmpty(pagination.getAccountStatus())) {
            qw.eq("accountStatus", pagination.getAccountStatus());
        }
        if (StringUtil.isNotEmpty(pagination.getCreditStatus())) {
            qw.eq("creditStatus", pagination.getCreditStatus());
        }
        if (StringUtil.isNotEmpty(pagination.getCompanyId()) && StringUtil.isNotEmpty(pagination.getCustomerId())) {
            // 从客户带过来的筛选：门店可能挂在客户(customerId)或客户公司(companyId)上，二者满足其一即视为关联
            String companyId = pagination.getCompanyId();
            String customerId = pagination.getCustomerId();
            qw.and(w -> w.eq("customerId", customerId).or().eq("companyId", companyId));
        } else if (StringUtil.isNotEmpty(pagination.getCompanyId())) {
            qw.eq("companyId", pagination.getCompanyId());
        } else if (StringUtil.isNotEmpty(pagination.getCustomerId())) {
            qw.eq("customerId", pagination.getCustomerId());
        }
        qw.orderByDesc("f_creator_time").orderByDesc("f_id");
        Page<KcgSmStoreEntity> page = new Page<>(pagination.getCurrentPage(), pagination.getPageSize());
        IPage<KcgSmStoreEntity> result = storeMapper.selectPage(page, qw);
        List<KcgSmStoreEntity> records = result.getRecords();
        if (records != null) {
            for (KcgSmStoreEntity s : records) {
                fillStoreCompanyCustomer(s);
            }
        }
        return pagination.setData(records, result.getTotal());
    }

    @Override
    public Map<String, Object> getStoreStats() {
        Map<String, Object> map = new HashMap<>();
        map.put("total", storeMapper.selectCount(null));
        QueryWrapper<KcgSmStoreEntity> q1 = new QueryWrapper<>();
        q1.eq("accountStatus", "profile");
        map.put("profile", storeMapper.selectCount(q1));
        QueryWrapper<KcgSmStoreEntity> q2 = new QueryWrapper<>();
        q2.eq("accountStatus", "auditing");
        map.put("auditing", storeMapper.selectCount(q2));
        QueryWrapper<KcgSmStoreEntity> q3 = new QueryWrapper<>();
        q3.ne("tradeMethod", "cannot_order");
        map.put("tradeable", storeMapper.selectCount(q3));
        return map;
    }

    @Override
    public KcgSmStoreEntity getStoreInfo(String id) {
        KcgSmStoreEntity entity = storeMapper.selectById(id);
        if (entity != null) {
            entity.setPhotos(photoMapper.listByStoreId(id));
            fillStoreCompanyCustomer(entity);
        }
        return entity;
    }

    private void fillStoreCompanyCustomer(KcgSmStoreEntity s) {
        if (s == null) {
            return;
        }
        if (StringUtil.isNotEmpty(s.getCompanyId())) {
            KcgSmCompanyEntity c = companyMapper.selectById(s.getCompanyId());
            if (c != null) {
                s.setCompanyName(c.getCompanyName());
                s.setAccountNo(c.getAccountNo());
                if (StringUtil.isEmpty(s.getCustomerId()) && StringUtil.isNotEmpty(c.getCustomerId())) {
                    s.setCustomerId(c.getCustomerId());
                }
            }
        }
        String custId = s.getCustomerId();
        if (StringUtil.isNotEmpty(custId)) {
            KcgCustomerEntity cust = customerMapper.selectById(custId);
            if (cust != null) {
                s.setCustomerLegalName(cust.getLegalName());
                s.setCustomerApplyNo(cust.getApplyNo());
                s.setCustomerDbaName(cust.getDbaName());
                s.setCustomerEin(cust.getFederalTaxId());
                s.setCustomerPhone(cust.getCompanyPhone());
                s.setCustomerEmail(cust.getCompanyEmail());
                s.setCustomerStatus(cust.getCustomerStatus());
            }
        }
        if (StringUtil.isNotEmpty(s.getId())) {
            try {
                s.setStorefrontUrl(photoMapper.storefrontUrl(s.getId()));
            } catch (Exception ignore) {
                s.setStorefrontUrl(null);
            }
            try {
                Long cnt = storeOrderMapper.countByStoreId(s.getId());
                s.setOrderCount(cnt == null ? 0 : cnt.intValue());
            } catch (Exception ignore) {
                s.setOrderCount(0);
            }
        }
    }

    @Override
    @DSTransactional
    public void createStore(KcgSmStoreForm form) {
        boolean hasStorefront = false;
        if (form.getPhotos() != null) {
            for (KcgSmStorePhotoModel p : form.getPhotos()) {
                if (p != null && "storefront".equalsIgnoreCase(p.getPhotoType()) && StringUtil.isNotEmpty(p.getFileUrl())) {
                    hasStorefront = true;
                    break;
                }
            }
        }
        if (!hasStorefront) {
            throw new RuntimeException("至少需要一张门店照片");
        }
        if (StringUtil.isEmpty(form.getCustomerId()) && StringUtil.isEmpty(form.getCompanyId())) {
            throw new RuntimeException("请选择所属客户（或客户公司）");
        }
        KcgSmStoreEntity entity = copyBean(form, KcgSmStoreEntity.class);
        entity.setId(RandomUtil.uuId());
        if (StringUtil.isEmpty(entity.getStoreNo())) {
            // OBS-03 / 客户约定：门店编号统一为 KCGSTR-xxxxx，系统生成且唯一
            entity.setStoreNo(nextNo("KCGSTR-"));
        }
        resolveStoreCustomerCompany(entity, form.getCustomerId(), form.getCompanyId());
        entity.setAccountStatus("profile");
        entity.setCreditStatus("none");
        entity.setTradeMethod("cannot_order");
        Date now = new Date();
        entity.setCreatorTime(now);
        entity.setCreatorUserId(UserProvider.getLoginUserId());
        entity.setPhotos(null);
        storeMapper.insert(entity);
        savePhotos(entity.getId(), form.getPhotos());
        updatePhotoCount(entity.getId());
        syncCustomerStoreLink(entity);
    }

    @Override
    @DSTransactional
    public void updateStore(String id, KcgSmStoreForm form) {
        KcgSmStoreEntity db = storeMapper.selectById(id);
        if (db == null) {
            return;
        }
        KcgSmStoreEntity entity = copyBean(form, KcgSmStoreEntity.class);
        entity.setId(id);
        entity.setStoreNo(db.getStoreNo());
        // BUG-05：基础资料编辑不得覆盖开户/授信/交易等业务状态
        if (StringUtil.isEmpty(entity.getAccountStatus())) {
            entity.setAccountStatus(db.getAccountStatus());
        }
        if (StringUtil.isEmpty(entity.getCreditStatus())) {
            entity.setCreditStatus(db.getCreditStatus());
        }
        if (StringUtil.isEmpty(entity.getTradeMethod())) {
            entity.setTradeMethod(db.getTradeMethod());
        }
        if (entity.getCreditLimit() == null) {
            entity.setCreditLimit(db.getCreditLimit());
        }
        if (StringUtil.isEmpty(entity.getPaymentTerm())) {
            entity.setPaymentTerm(db.getPaymentTerm());
        }
        String customerId = StringUtil.isNotEmpty(form.getCustomerId()) ? form.getCustomerId() : db.getCustomerId();
        String companyId = StringUtil.isNotEmpty(form.getCompanyId()) ? form.getCompanyId() : db.getCompanyId();
        resolveStoreCustomerCompany(entity, customerId, companyId);
        entity.setLastModifyTime(new Date());
        entity.setLastModifyUserId(UserProvider.getLoginUserId());
        entity.setPhotos(null);
        // 编辑基础资料不得改写负责人；负责人变更走 transferStoreOwner
        entity.setCreatorUserId(db.getCreatorUserId());
        entity.setCreatorTime(db.getCreatorTime());
        storeMapper.updateById(entity);
        savePhotos(id, form.getPhotos());
        updatePhotoCount(id);
        syncCustomerStoreLink(entity);
    }

    @Override
    @DSTransactional
    public void transferStoreOwner(String id, String ownerId) {
        if (StringUtil.isEmpty(id)) {
            throw new RuntimeException("缺少门店ID");
        }
        String newOwnerId = ownerId == null ? null : ownerId.trim();
        if (StringUtil.isEmpty(newOwnerId)) {
            throw new RuntimeException("请选择新的负责人");
        }
        KcgSmStoreEntity store = storeMapper.selectById(id);
        if (store == null) {
            throw new RuntimeException("门店不存在");
        }
        String currentOwner = store.getCreatorUserId();
        if (newOwnerId.equals(currentOwner)) {
            throw new RuntimeException("新负责人与当前负责人相同，无需转让");
        }
        String uid = UserProvider.getLoginUserId();
        List<String> visible = dataScopeService.visibleOwnerIds();
        // 仅本人 / 可见范围内负责人 / 全部数据权限 可转让
        if (visible != null) {
            boolean canTransfer = (StringUtil.isNotEmpty(uid) && uid.equals(currentOwner))
                    || (StringUtil.isNotEmpty(currentOwner) && visible.contains(currentOwner))
                    || StringUtil.isEmpty(currentOwner);
            if (!canTransfer) {
                throw new RuntimeException("无权转让该门店负责人");
            }
        }
        UserEntity newOwner;
        try {
            newOwner = userService.getInfo(newOwnerId);
        } catch (Exception ex) {
            newOwner = null;
        }
        if (newOwner == null || StringUtil.isEmpty(newOwner.getId())) {
            throw new RuntimeException("新负责人不存在或已停用");
        }
        String newOwnerName = StringUtil.isNotEmpty(newOwner.getRealName())
                ? newOwner.getRealName()
                : (StringUtil.isNotEmpty(newOwner.getAccount()) ? newOwner.getAccount() : newOwnerId);
        Date now = new Date();
        UpdateWrapper<KcgSmStoreEntity> uw = new UpdateWrapper<>();
        uw.eq("f_id", id)
                .set("f_creator_user_id", newOwnerId)
                .set("f_last_modify_time", now)
                .set("f_last_modify_user_id", uid);
        storeMapper.update(null, uw);
        // 该门店下关联单据一并转让（订单销售员/Rep、出库/送货/退货、发票、Credit Memo）
        cascadeTransferRelatedDocs(id, newOwnerId, newOwnerName, uid, now);
    }

    /** 按 storeId 批量更新关联业务单据负责人（不含审核人等历史痕迹） */
    private void cascadeTransferRelatedDocs(String storeId, String newOwnerId, String newOwnerName,
                                            String operatorId, Date now) {
        UpdateWrapper<KcgStoreSoEntity> soUw = new UpdateWrapper<>();
        soUw.eq("storeId", storeId)
                .set("ordererId", newOwnerId)
                .set("ordererName", newOwnerName)
                .set("f_creator_user_id", newOwnerId)
                .set("f_last_modify_time", now)
                .set("f_last_modify_user_id", operatorId);
        storeSoMapper.update(null, soUw);

        UpdateWrapper<KcgStoreOutEntity> outUw = new UpdateWrapper<>();
        outUw.eq("storeId", storeId)
                .set("f_creator_user_id", newOwnerId)
                .set("f_last_modify_time", now)
                .set("f_last_modify_user_id", operatorId);
        storeOutMapper.update(null, outUw);

        UpdateWrapper<KcgStoreDeliveryEntity> deliveryUw = new UpdateWrapper<>();
        deliveryUw.eq("storeId", storeId)
                .set("f_creator_user_id", newOwnerId)
                .set("f_last_modify_time", now)
                .set("f_last_modify_user_id", operatorId);
        storeDeliveryMapper.update(null, deliveryUw);

        UpdateWrapper<KcgStoreReturnEntity> returnUw = new UpdateWrapper<>();
        returnUw.eq("storeId", storeId)
                .set("f_creator_user_id", newOwnerId)
                .set("f_last_modify_time", now)
                .set("f_last_modify_user_id", operatorId);
        storeReturnMapper.update(null, returnUw);

        UpdateWrapper<KcgSalesInvoiceEntity> invUw = new UpdateWrapper<>();
        invUw.eq("storeId", storeId)
                .set("f_creator_user_id", newOwnerId)
                .set("f_last_modify_time", now)
                .set("f_last_modify_user_id", operatorId);
        salesInvoiceMapper.update(null, invUw);

        UpdateWrapper<KcgCreditMemoEntity> cmUw = new UpdateWrapper<>();
        cmUw.eq("storeId", storeId)
                .set("f_creator_user_id", newOwnerId)
                .set("f_last_modify_time", now)
                .set("f_last_modify_user_id", operatorId);
        creditMemoMapper.update(null, cmUw);
    }

    /**
     * 门店档案 ↔ 客户门店子表双向同步，保证客户详情能看到门店管理新建的店。
     */
    private void syncCustomerStoreLink(KcgSmStoreEntity store) {
        if (store == null || StringUtil.isEmpty(store.getId()) || StringUtil.isEmpty(store.getCustomerId())) {
            return;
        }
        QueryWrapper<KcgCustomerStoreEntity> qw = new QueryWrapper<>();
        qw.eq("smStoreId", store.getId()).last("LIMIT 1");
        KcgCustomerStoreEntity exist = customerStoreMapper.selectOne(qw);
        if (exist == null) {
            KcgCustomerStoreEntity row = new KcgCustomerStoreEntity();
            row.setId(RandomUtil.uuId());
            row.setForeignId(store.getCustomerId());
            row.setSmStoreId(store.getId());
            row.setStoreName(store.getStoreName());
            row.setStoreCode(store.getStoreNo());
            row.setStorePhone(store.getStorePhone());
            row.setShipContact(store.getContactName());
            row.setShipPhone(store.getContactPhone());
            row.setBillToSameAsReg(0);
            row.setShipToSameAsShip(0);
            row.setSortCode(System.currentTimeMillis() % 100000);
            customerStoreMapper.insert(row);
            return;
        }
        UpdateWrapper<KcgCustomerStoreEntity> uw = new UpdateWrapper<>();
        uw.eq("f_id", exist.getId())
                .set("f_foreign_id", store.getCustomerId())
                .set("storeName", store.getStoreName())
                .set("storeCode", store.getStoreNo())
                .set("storePhone", store.getStorePhone())
                .set("shipContact", store.getContactName())
                .set("shipPhone", store.getContactPhone());
        customerStoreMapper.update(null, uw);
    }

    /**
     * 优先 customerId：从客户推导 companyId（必要时自动建公司壳）；
     * 仅有 companyId 时保持旧逻辑，从公司反推 customerId。
     */
    private void resolveStoreCustomerCompany(KcgSmStoreEntity entity, String customerId, String companyId) {
        if (StringUtil.isNotEmpty(customerId)) {
            KcgCustomerEntity cust = customerMapper.selectById(customerId);
            if (cust == null) {
                throw new RuntimeException("客户不存在");
            }
            entity.setCustomerId(customerId);
            if (StringUtil.isEmpty(companyId)) {
                kcgCustomerService.ensureCompanyShell(cust);
                companyId = cust.getSmCompanyId();
                if (StringUtil.isEmpty(companyId)) {
                    // ensure 可能只更新了库，刷新一次
                    KcgCustomerEntity again = customerMapper.selectById(customerId);
                    companyId = again == null ? null : again.getSmCompanyId();
                }
            }
            if (StringUtil.isEmpty(companyId)) {
                throw new RuntimeException("客户尚未关联客户公司，无法创建门店");
            }
            entity.setCompanyId(companyId);
            return;
        }
        if (StringUtil.isNotEmpty(companyId)) {
            entity.setCompanyId(companyId);
            if (StringUtil.isEmpty(entity.getCustomerId())) {
                KcgSmCompanyEntity co = companyMapper.selectById(companyId);
                if (co != null && StringUtil.isNotEmpty(co.getCustomerId())) {
                    entity.setCustomerId(co.getCustomerId());
                }
            }
        }
    }

    private void updatePhotoCount(String storeId) {
        List<KcgSmStorePhotoEntity> photos = photoMapper.listByStoreId(storeId);
        int count = 0;
        if (photos != null) {
            for (KcgSmStorePhotoEntity p : photos) {
                if (p != null && !"file".equalsIgnoreCase(p.getPhotoType())) {
                    count++;
                }
            }
        }
        UpdateWrapper<KcgSmStoreEntity> pc = new UpdateWrapper<>();
        pc.eq("f_id", storeId).set("photoCount", count);
        storeMapper.update(null, pc);
    }

    @Override
    @DSTransactional
    public void deleteStore(String id) {
        photoMapper.deleteByStoreId(id);
        customerStoreMapper.deleteBySmStoreId(id);
        storeMapper.deleteById(id);
    }

    private void savePhotos(String storeId, List<KcgSmStorePhotoModel> rows) {
        photoMapper.deleteByStoreId(storeId);
        if (rows == null || rows.isEmpty()) {
            return;
        }
        long sort = 1;
        for (KcgSmStorePhotoModel row : rows) {
            if (row == null || StringUtil.isEmpty(row.getFileUrl())) {
                continue;
            }
            KcgSmStorePhotoEntity ent = copyBean(row, KcgSmStorePhotoEntity.class);
            ent.setId(RandomUtil.uuId());
            ent.setStoreId(storeId);
            ent.setSortCode(sort++);
            ent.setCreatorTime(new Date());
            ent.setCreatorUserId(UserProvider.getLoginUserId());
            try {
                photoMapper.insert(ent);
            } catch (Exception e) {
                // 照片是门店的必要资料，写失败必须整体回滚，不能留下“门店已建但无照片”的脏数据
                throw new RuntimeException("门店照片保存失败：" + e.getMessage(), e);
            }
        }
    }

    // ---------------- Onboard ----------------

    @Override
    public List<KcgSmOnboardEntity> getOnboardList(KcgSmOnboardPagination pagination) {
        QueryWrapper<KcgSmOnboardEntity> qw = new QueryWrapper<>();
        if (StringUtil.isNotEmpty(pagination.getKeyword())) {
            String kw = pagination.getKeyword().trim();
            qw.and(w -> w.like("applyNo", kw).or().like("legalName", kw).or().like("dbaName", kw).or().like("apName", kw));
        }
        if (StringUtil.isNotEmpty(pagination.getStatus())) {
            qw.eq("status", pagination.getStatus());
        }
        if (StringUtil.isNotEmpty(pagination.getStoreId())) {
            qw.eq("storeId", pagination.getStoreId());
        }
        if (StringUtil.isNotEmpty(pagination.getCompanyId())) {
            qw.eq("companyId", pagination.getCompanyId());
        }
        applyCustomerStoreFilter(qw, pagination.getCustomerId());
        qw.orderByDesc("f_creator_time").orderByDesc("f_id");
        Page<KcgSmOnboardEntity> page = new Page<>(pagination.getCurrentPage(), pagination.getPageSize());
        IPage<KcgSmOnboardEntity> result = onboardMapper.selectPage(page, qw);
        fillOnboardNames(result.getRecords());
        return pagination.setData(result.getRecords(), result.getTotal());
    }

    /** 按客户下挂门店过滤开户/授信申请 */
    private void applyCustomerStoreFilter(QueryWrapper<?> qw, String customerId) {
        if (StringUtil.isEmpty(customerId)) {
            return;
        }
        QueryWrapper<KcgSmStoreEntity> sq = new QueryWrapper<>();
        sq.eq("customerId", customerId).select("f_id");
        List<KcgSmStoreEntity> stores = storeMapper.selectList(sq);
        if (stores == null || stores.isEmpty()) {
            qw.eq("storeId", "__none__");
            return;
        }
        List<String> storeIds = stores.stream().map(KcgSmStoreEntity::getId).filter(StringUtil::isNotEmpty).collect(Collectors.toList());
        if (storeIds.isEmpty()) {
            qw.eq("storeId", "__none__");
        } else {
            qw.in("storeId", storeIds);
        }
    }

    @Override
    public KcgSmOnboardEntity getOnboardInfo(String id) {
        KcgSmOnboardEntity entity = onboardMapper.selectById(id);
        if (entity != null) {
            fillOnboardNames(java.util.Collections.singletonList(entity));
        }
        return entity;
    }

    private void fillOnboardNames(List<KcgSmOnboardEntity> list) {
        if (list == null) {
            return;
        }
        for (KcgSmOnboardEntity e : list) {
            if (StringUtil.isNotEmpty(e.getStoreId())) {
                KcgSmStoreEntity s = storeMapper.selectById(e.getStoreId());
                if (s != null) {
                    e.setStoreName(s.getStoreName());
                    e.setStoreNo(s.getStoreNo());
                    e.setCustomerId(s.getCustomerId());
                    if (StringUtil.isNotEmpty(s.getCustomerId())) {
                        KcgCustomerEntity cust = customerMapper.selectById(s.getCustomerId());
                        if (cust != null) {
                            e.setCustomerLegalName(cust.getLegalName());
                        }
                    }
                }
            }
            if (StringUtil.isNotEmpty(e.getCompanyId())) {
                KcgSmCompanyEntity c = companyMapper.selectById(e.getCompanyId());
                if (c != null) {
                    e.setCompanyName(c.getCompanyName());
                }
            }
        }
    }

    @Override
    @DSTransactional
    public void saveOnboard(KcgSmOnboardForm form, boolean submit) {
        KcgSmOnboardEntity entity = copyBean(form, KcgSmOnboardEntity.class);
        entity.setId(RandomUtil.uuId());
        if (StringUtil.isEmpty(entity.getApplyNo())) {
            entity.setApplyNo("ONB-" + new SimpleDateFormat("yyyyMM").format(new Date()) + "-" + String.format("%04d", (int) (Math.random() * 9000) + 1000));
        }
        entity.setStatus(submit ? "pending" : "draft");
        entity.setApplyTime(new Date());
        entity.setApplicant(UserProvider.getLoginUserId());
        entity.setCreatorTime(new Date());
        entity.setCreatorUserId(UserProvider.getLoginUserId());
        onboardMapper.insert(entity);
        if (submit) {
            setAccountStatus(entity.getStoreId(), entity.getCompanyId(), "auditing", null);
        }
    }

    @Override
    @DSTransactional
    public void updateOnboard(String id, KcgSmOnboardForm form, boolean submit) {
        KcgSmOnboardEntity db = onboardMapper.selectById(id);
        if (db == null) {
            return;
        }
        KcgSmOnboardEntity entity = copyBean(form, KcgSmOnboardEntity.class);
        entity.setId(id);
        entity.setApplyNo(db.getApplyNo());
        entity.setStatus(submit ? "pending" : "draft");
        entity.setLastModifyTime(new Date());
        entity.setLastModifyUserId(UserProvider.getLoginUserId());
        onboardMapper.updateById(entity);
        if (submit) {
            setAccountStatus(entity.getStoreId() == null ? db.getStoreId() : entity.getStoreId(),
                    entity.getCompanyId() == null ? db.getCompanyId() : entity.getCompanyId(), "auditing", null);
        }
    }

    @Override
    @DSTransactional
    public void auditOnboard(KcgSmAuditForm form) {
        KcgSmOnboardEntity db = onboardMapper.selectById(form.getId());
        if (db == null) {
            throw new RuntimeException("开户申请不存在");
        }
        String action = form.getAction();
        UpdateWrapper<KcgSmOnboardEntity> uw = new UpdateWrapper<>();
        uw.eq("f_id", db.getId())
                .set("auditOpinion", form.getAuditOpinion())
                .set("auditUserId", UserProvider.getLoginUserId())
                .set("auditTime", new Date())
                .set("f_last_modify_time", new Date())
                .set("f_last_modify_user_id", UserProvider.getLoginUserId());
        if ("approve".equalsIgnoreCase(action)) {
            // 仅改状态与审核信息，保留申请正文全部字段
            uw.set("status", "approved");
            onboardMapper.update(null, uw);
            // 已授信门店保持 credit，否则开户通过后为预付款
            String trade = "prepaid";
            if (StringUtil.isNotEmpty(db.getStoreId())) {
                KcgSmStoreEntity store = storeMapper.selectById(db.getStoreId());
                if (store != null && "approved".equalsIgnoreCase(store.getCreditStatus())
                        && "credit".equalsIgnoreCase(store.getTradeMethod())) {
                    trade = "credit";
                }
            }
            setAccountStatus(db.getStoreId(), db.getCompanyId(), "opened", trade);
            syncCompanyFromOnboard(db);
        } else if ("reject".equalsIgnoreCase(action) || "return".equalsIgnoreCase(action)) {
            // 拒绝/退回：保留原填写数据，回退为草稿以便继续编辑再提交
            uw.set("status", "draft");
            onboardMapper.update(null, uw);
            setAccountStatus(db.getStoreId(), db.getCompanyId(), "profile", "cannot_order");
        } else {
            throw new RuntimeException("未知审核动作");
        }
    }

    private void setAccountStatus(String storeId, String companyId, String accountStatus, String tradeMethod) {
        if (StringUtil.isNotEmpty(storeId)) {
            UpdateWrapper<KcgSmStoreEntity> sw = new UpdateWrapper<>();
            sw.eq("f_id", storeId).set("accountStatus", accountStatus);
            if (tradeMethod != null) {
                sw.set("tradeMethod", tradeMethod);
            }
            storeMapper.update(null, sw);
        }
        if (StringUtil.isNotEmpty(companyId)) {
            UpdateWrapper<KcgSmCompanyEntity> cw = new UpdateWrapper<>();
            cw.eq("f_id", companyId).set("accountStatus", accountStatus);
            if (tradeMethod != null) {
                cw.set("tradeMethod", tradeMethod);
            }
            companyMapper.update(null, cw);
        }
    }

    private void syncCompanyFromOnboard(KcgSmOnboardEntity db) {
        KcgSmOnboardEntity full = onboardMapper.selectById(db.getId());
        if (full == null || StringUtil.isEmpty(full.getCompanyId())) {
            return;
        }
        UpdateWrapper<KcgSmCompanyEntity> cw = new UpdateWrapper<>();
        cw.eq("f_id", full.getCompanyId())
                .set("legalName", full.getLegalName())
                .set("dbaName", full.getDbaName())
                .set("companyType", full.getCompanyType())
                .set("ein", full.getEin())
                .set("regAddress", full.getRegAddress())
                .set("billAddress", full.getBillAddress())
                .set("apName", full.getApName())
                .set("apEmail", full.getApEmail())
                .set("bizLicense", full.getAttCompanyCert())
                .set("taxCert", full.getAttEinCert());
        companyMapper.update(null, cw);
    }

    // ---------------- Credit ----------------

    @Override
    public List<KcgSmCreditEntity> getCreditList(KcgSmCreditPagination pagination) {
        QueryWrapper<KcgSmCreditEntity> qw = new QueryWrapper<>();
        if (StringUtil.isNotEmpty(pagination.getKeyword())) {
            String kw = pagination.getKeyword().trim();
            qw.and(w -> w.like("applyNo", kw).or().like("reason", kw));
        }
        if (StringUtil.isNotEmpty(pagination.getStatus())) {
            qw.eq("status", pagination.getStatus());
        }
        if (StringUtil.isNotEmpty(pagination.getStoreId())) {
            qw.eq("storeId", pagination.getStoreId());
        }
        if (StringUtil.isNotEmpty(pagination.getCompanyId())) {
            qw.eq("companyId", pagination.getCompanyId());
        }
        applyCustomerStoreFilter(qw, pagination.getCustomerId());
        qw.orderByDesc("f_creator_time").orderByDesc("f_id");
        Page<KcgSmCreditEntity> page = new Page<>(pagination.getCurrentPage(), pagination.getPageSize());
        IPage<KcgSmCreditEntity> result = creditMapper.selectPage(page, qw);
        fillCreditNames(result.getRecords());
        return pagination.setData(result.getRecords(), result.getTotal());
    }

    @Override
    public KcgSmCreditEntity getCreditInfo(String id) {
        KcgSmCreditEntity entity = creditMapper.selectById(id);
        if (entity != null) {
            entity.setTradeRefs(creditRefMapper.listByForeignId(id));
            fillCreditNames(java.util.Collections.singletonList(entity));
        }
        return entity;
    }

    private void fillCreditNames(List<KcgSmCreditEntity> list) {
        if (list == null) {
            return;
        }
        for (KcgSmCreditEntity e : list) {
            if (StringUtil.isNotEmpty(e.getStoreId())) {
                KcgSmStoreEntity s = storeMapper.selectById(e.getStoreId());
                if (s != null) {
                    e.setStoreName(s.getStoreName());
                    e.setStoreNo(s.getStoreNo());
                    e.setAccountStatus(s.getAccountStatus());
                    e.setTradeMethod(s.getTradeMethod());
                    e.setCustomerId(s.getCustomerId());
                    if (StringUtil.isNotEmpty(s.getCustomerId())) {
                        KcgCustomerEntity cust = customerMapper.selectById(s.getCustomerId());
                        if (cust != null) {
                            e.setCustomerLegalName(cust.getLegalName());
                        }
                    }
                }
            }
            if (StringUtil.isNotEmpty(e.getCompanyId())) {
                KcgSmCompanyEntity c = companyMapper.selectById(e.getCompanyId());
                if (c != null) {
                    e.setCompanyName(c.getCompanyName());
                }
            }
        }
    }

    @Override
    @DSTransactional
    public void saveCredit(KcgSmCreditForm form, boolean submit) {
        if (submit && StringUtil.isNotEmpty(form.getStoreId())) {
            KcgSmStoreEntity s = storeMapper.selectById(form.getStoreId());
            if (s == null || !"opened".equalsIgnoreCase(s.getAccountStatus())) {
                throw new RuntimeException("门店未开户，不可提交授信");
            }
        }
        KcgSmCreditEntity entity = copyBean(form, KcgSmCreditEntity.class);
        entity.setId(RandomUtil.uuId());
        if (StringUtil.isEmpty(entity.getApplyNo())) {
            entity.setApplyNo("CR-" + new SimpleDateFormat("yyyyMM").format(new Date()) + "-" + String.format("%04d", (int) (Math.random() * 9000) + 1000));
        }
        entity.setStatus(submit ? "pending" : "draft");
        entity.setApplyTime(new Date());
        entity.setApplicant(UserProvider.getLoginUserId());
        entity.setCreatorTime(new Date());
        entity.setCreatorUserId(UserProvider.getLoginUserId());
        creditMapper.insert(entity);
        saveTradeRefs(entity.getId(), form.getTradeRefs());
        if (submit) {
            setCreditStatus(entity.getStoreId(), entity.getCompanyId(), "pending", null, null, null);
        }
    }

    @Override
    @DSTransactional
    public void updateCredit(String id, KcgSmCreditForm form, boolean submit) {
        KcgSmCreditEntity db = creditMapper.selectById(id);
        if (db == null) {
            return;
        }
        if (submit) {
            String sid = form.getStoreId() == null ? db.getStoreId() : form.getStoreId();
            if (StringUtil.isNotEmpty(sid)) {
                KcgSmStoreEntity s = storeMapper.selectById(sid);
                if (s == null || !"opened".equalsIgnoreCase(s.getAccountStatus())) {
                    throw new RuntimeException("门店未开户，不可提交授信");
                }
            }
        }
        KcgSmCreditEntity entity = copyBean(form, KcgSmCreditEntity.class);
        entity.setId(id);
        entity.setApplyNo(db.getApplyNo());
        entity.setStatus(submit ? "pending" : "draft");
        entity.setLastModifyTime(new Date());
        entity.setLastModifyUserId(UserProvider.getLoginUserId());
        creditMapper.updateById(entity);
        saveTradeRefs(id, form.getTradeRefs());
        if (submit) {
            String sid = entity.getStoreId() == null ? db.getStoreId() : entity.getStoreId();
            String cid = entity.getCompanyId() == null ? db.getCompanyId() : entity.getCompanyId();
            setCreditStatus(sid, cid, "pending", null, null, null);
        }
    }

    @Override
    @DSTransactional
    public void auditCredit(KcgSmAuditForm form) {
        KcgSmCreditEntity db = creditMapper.selectById(form.getId());
        if (db == null) {
            throw new RuntimeException("授信申请不存在");
        }
        String action = form.getAction();
        UpdateWrapper<KcgSmCreditEntity> uw = new UpdateWrapper<>();
        uw.eq("f_id", db.getId())
                .set("auditOpinion", form.getAuditOpinion())
                .set("auditUserId", UserProvider.getLoginUserId())
                .set("auditTime", new Date())
                .set("f_last_modify_time", new Date())
                .set("f_last_modify_user_id", UserProvider.getLoginUserId());
        if ("approve".equalsIgnoreCase(action)) {
            uw.set("status", "approved")
                    .set("approvedLimit", form.getApprovedLimit())
                    .set("approvedTerm", form.getApprovedTerm())
                    .set("effectiveDate", form.getEffectiveDate())
                    .set("expireDate", form.getExpireDate())
                    .set("overLimitHandle", StringUtil.isNotEmpty(form.getOverLimitHandle())
                            ? form.getOverLimitHandle() : "限制提交账期订单");
            creditMapper.update(null, uw);
            setCreditStatus(db.getStoreId(), db.getCompanyId(), "approved", "credit", form.getApprovedLimit(), form.getApprovedTerm());
        } else if ("reject".equalsIgnoreCase(action) || "return".equalsIgnoreCase(action)) {
            // 拒绝/退回：保留申请额度、贸易参考等全部字段，回退为草稿
            uw.set("status", "draft");
            creditMapper.update(null, uw);
            setCreditStatus(db.getStoreId(), db.getCompanyId(), "none", "prepaid", null, null);
        } else {
            throw new RuntimeException("未知审核动作");
        }
    }

    private void setCreditStatus(String storeId, String companyId, String creditStatus, String tradeMethod,
                                 java.math.BigDecimal limit, String term) {
        if (StringUtil.isNotEmpty(storeId)) {
            UpdateWrapper<KcgSmStoreEntity> sw = new UpdateWrapper<>();
            sw.eq("f_id", storeId).set("creditStatus", creditStatus);
            if (tradeMethod != null) {
                sw.set("tradeMethod", tradeMethod);
            }
            if (limit != null) {
                sw.set("creditLimit", limit);
            }
            if (term != null) {
                sw.set("paymentTerm", term);
            }
            storeMapper.update(null, sw);
        }
        if (StringUtil.isNotEmpty(companyId)) {
            UpdateWrapper<KcgSmCompanyEntity> cw = new UpdateWrapper<>();
            cw.eq("f_id", companyId).set("creditStatus", creditStatus);
            if (tradeMethod != null) {
                cw.set("tradeMethod", tradeMethod);
            }
            if (limit != null) {
                cw.set("creditLimit", limit);
            }
            if (term != null) {
                cw.set("paymentTerm", term);
            }
            companyMapper.update(null, cw);
        }
    }

    private void saveTradeRefs(String creditId, List<KcgSmCreditRefModel> rows) {
        creditRefMapper.deleteByForeignId(creditId);
        if (rows == null || rows.isEmpty()) {
            return;
        }
        long sort = 1;
        for (KcgSmCreditRefModel row : rows) {
            if (row == null || StringUtil.isEmpty(row.getCompanyName())) {
                continue;
            }
            KcgSmCreditRefEntity ent = copyBean(row, KcgSmCreditRefEntity.class);
            ent.setId(RandomUtil.uuId());
            ent.setForeignId(creditId);
            ent.setSortCode(sort++);
            creditRefMapper.insert(ent);
        }
    }

    private String nextNo(String prefix) {
        QueryWrapper<KcgSmStoreEntity> qw = new QueryWrapper<>();
        qw.orderByDesc("storeNo").last("LIMIT 20");
        int max = 0;
        try {
            List<KcgSmStoreEntity> list = storeMapper.selectList(qw);
            if (list != null) {
                for (KcgSmStoreEntity s : list) {
                    if (s.getStoreNo() != null) {
                        String digits = s.getStoreNo().replaceAll("\\D", "");
                        if (!digits.isEmpty()) {
                            try {
                                int v = Integer.parseInt(digits.substring(Math.max(0, digits.length() - 5)));
                                if (v > max) {
                                    max = v;
                                }
                            } catch (Exception ignore) {
                            }
                        }
                    }
                }
            }
            if ("CUS-".equals(prefix)) {
                QueryWrapper<KcgSmCompanyEntity> qc = new QueryWrapper<>();
                qc.orderByDesc("accountNo").last("LIMIT 20");
                List<KcgSmCompanyEntity> cl = companyMapper.selectList(qc);
                if (cl != null) {
                    for (KcgSmCompanyEntity c : cl) {
                        if (c.getAccountNo() != null) {
                            String digits = c.getAccountNo().replaceAll("\\D", "");
                            if (!digits.isEmpty()) {
                                try {
                                    int v = Integer.parseInt(digits.substring(Math.max(0, digits.length() - 5)));
                                    if (v > max) {
                                        max = v;
                                    }
                                } catch (Exception ignore) {
                                }
                            }
                        }
                    }
                }
            }
        } catch (Exception ignore) {
        }
        return prefix + String.format("%05d", max + 1);
    }

    @Override
    @DSTransactional
    public void batchDeleteCompany(List<String> ids) {
        if (ids == null || ids.isEmpty()) {
            return;
        }
        for (String id : ids) {
            deleteCompany(id);
        }
    }

    @Override
    @DSTransactional
    public void batchDeleteStore(List<String> ids) {
        if (ids == null || ids.isEmpty()) {
            return;
        }
        for (String id : ids) {
            deleteStore(id);
        }
    }

    @Override
    @DSTransactional
    public void deleteOnboard(String id) {
        if (StringUtil.isEmpty(id)) {
            return;
        }
        onboardMapper.deleteById(id);
    }

    @Override
    @DSTransactional
    public void batchDeleteOnboard(List<String> ids) {
        if (ids == null || ids.isEmpty()) {
            return;
        }
        for (String id : ids) {
            deleteOnboard(id);
        }
    }

    @Override
    @DSTransactional
    public void deleteCredit(String id) {
        if (StringUtil.isEmpty(id)) {
            return;
        }
        creditRefMapper.deleteByForeignId(id);
        creditMapper.deleteById(id);
    }

    @Override
    @DSTransactional
    public void batchDeleteCredit(List<String> ids) {
        if (ids == null || ids.isEmpty()) {
            return;
        }
        for (String id : ids) {
            deleteCredit(id);
        }
    }

}
