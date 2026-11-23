package com.kingcmaioa.service;

import com.kingcmaioa.entity.KcgSmCompanyEntity;
import com.kingcmaioa.entity.KcgSmCreditEntity;
import com.kingcmaioa.entity.KcgSmOnboardEntity;
import com.kingcmaioa.entity.KcgSmStoreEntity;
import com.kingcmaioa.model.kcgstoremgmt.KcgSmAuditForm;
import com.kingcmaioa.model.kcgstoremgmt.KcgSmCompanyForm;
import com.kingcmaioa.model.kcgstoremgmt.KcgSmCompanyPagination;
import com.kingcmaioa.model.kcgstoremgmt.KcgSmCreditForm;
import com.kingcmaioa.model.kcgstoremgmt.KcgSmCreditPagination;
import com.kingcmaioa.model.kcgstoremgmt.KcgSmOnboardForm;
import com.kingcmaioa.model.kcgstoremgmt.KcgSmOnboardPagination;
import com.kingcmaioa.model.kcgstoremgmt.KcgSmStoreForm;
import com.kingcmaioa.model.kcgstoremgmt.KcgSmStorePagination;

import java.util.List;
import java.util.Map;

public interface KcgStoreMgmtService {

    List<KcgSmCompanyEntity> getCompanyList(KcgSmCompanyPagination pagination);

    Map<String, Object> getCompanyInfo(String id);

    void createCompany(KcgSmCompanyForm form);

    void updateCompany(String id, KcgSmCompanyForm form);

    void deleteCompany(String id);

    /** 从客户公司创建客户档案草稿，返回客户档案ID */
    String createCustomerFromCompany(String companyId);

    /** 绑定已有客户档案到客户公司 */
    void linkCustomer(String companyId, String customerId);

    List<KcgSmStoreEntity> getStoreList(KcgSmStorePagination pagination);

    Map<String, Object> getStoreStats();

    KcgSmStoreEntity getStoreInfo(String id);

    void createStore(KcgSmStoreForm form);

    void updateStore(String id, KcgSmStoreForm form);

    /** 转让门店负责人（更新 f_creator_user_id，影响门店订单「我的门店」归属） */
    void transferStoreOwner(String id, String ownerId);

    void deleteStore(String id);

    List<KcgSmOnboardEntity> getOnboardList(KcgSmOnboardPagination pagination);

    KcgSmOnboardEntity getOnboardInfo(String id);

    void saveOnboard(KcgSmOnboardForm form, boolean submit);

    void updateOnboard(String id, KcgSmOnboardForm form, boolean submit);

    void auditOnboard(KcgSmAuditForm form);

    List<KcgSmCreditEntity> getCreditList(KcgSmCreditPagination pagination);

    KcgSmCreditEntity getCreditInfo(String id);

    void saveCredit(KcgSmCreditForm form, boolean submit);

    void updateCredit(String id, KcgSmCreditForm form, boolean submit);

    void auditCredit(KcgSmAuditForm form);

    void batchDeleteCompany(List<String> ids);

    void batchDeleteStore(List<String> ids);

    void deleteOnboard(String id);

    void batchDeleteOnboard(List<String> ids);

    void deleteCredit(String id);

    void batchDeleteCredit(List<String> ids);
}
