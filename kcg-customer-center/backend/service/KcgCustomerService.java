package com.kingcmaioa.service;

import com.kingcmaioa.base.service.SuperService;
import com.kingcmaioa.entity.KcgCustomerEntity;
import com.kingcmaioa.model.kcgcustomer.KcgCustomerForm;
import com.kingcmaioa.model.kcgcustomer.KcgCustomerPagination;

import java.util.List;

/**
 * 客户与门店
 */
public interface KcgCustomerService extends SuperService<KcgCustomerEntity> {

    List<KcgCustomerEntity> getList(KcgCustomerPagination pagination);

    KcgCustomerEntity getInfo(String id);

    void create(KcgCustomerForm form);

    void update(String id, KcgCustomerForm form);

    void delete(String id);

    void batchDelete(List<String> ids);

    /**
     * 确保客户已绑定 mt_kcg_sm_company 壳记录（无则自动创建并双向绑定）。
     *
     * @return 客户公司 ID，客户为空时返回 null
     */
    String ensureCompanyShell(KcgCustomerEntity customer);
}
