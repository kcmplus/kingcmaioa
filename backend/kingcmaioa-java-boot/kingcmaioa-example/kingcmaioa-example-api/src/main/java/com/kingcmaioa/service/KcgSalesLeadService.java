package com.kingcmaioa.service;

import com.kingcmaioa.base.service.SuperService;
import com.kingcmaioa.entity.KcgSalesLeadEntity;
import com.kingcmaioa.model.kcgsaleslead.KcgSalesLeadForm;
import com.kingcmaioa.model.kcgsaleslead.KcgSalesLeadPagination;

import java.util.List;
import java.util.Map;

/**
 * 销售线索表单
 */
public interface KcgSalesLeadService extends SuperService<KcgSalesLeadEntity> {

    List<KcgSalesLeadEntity> getList(KcgSalesLeadPagination pagination);

    KcgSalesLeadEntity getInfo(String id);

    /** 新建并生成 SL- 单号，返回含 id/leadNo 的结果 */
    Map<String, Object> create(KcgSalesLeadForm form);

    void update(String id, KcgSalesLeadForm form);

    void delete(String id);

    void batchDelete(List<String> ids);
}
