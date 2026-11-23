package com.kingcmaioa.service;

import com.kingcmaioa.entity.KcgStoreDeliveryEntity;
import com.kingcmaioa.entity.KcgStoreOutEntity;
import com.kingcmaioa.entity.KcgStoreReturnEntity;
import com.kingcmaioa.entity.KcgStoreSoEntity;
import com.kingcmaioa.model.kcgstoresales.KcgStoreSalesPagination;

import java.util.List;
import java.util.Map;

/**
 * 门店销售履约：进货单/订单/出库/送货/退货
 */
public interface KcgStoreSalesService {

    List<Map<String, Object>> myStores(boolean onlyMine, String ownerId);

    /** 可切换的销售人员（主管可见其下属，普通销售仅自己） */
    List<Map<String, Object>> salesStaff();

    List<Map<String, Object>> productPool(Map<String, Object> query);

    Map<String, Object> createSo(Map<String, Object> body);

    /** 修改门店订单下单日期（业务日期，写入 f_creator_time） */
    void updateSoOrderDate(String id, Map<String, Object> body);

    List<KcgStoreSoEntity> listSo(KcgStoreSalesPagination pagination);

    Map<String, Object> soKpi(String storeId, Boolean onlyMine, String ownerId);

    Map<String, Object> soDetail(String id);

    void auditSo(String id, Map<String, Object> body);

    void cancelSo(String id, String reason);

    Map<String, Object> createOut(Map<String, Object> body);

    List<KcgStoreOutEntity> listOut(KcgStoreSalesPagination pagination);

    Map<String, Object> outDetail(String id);

    Map<String, Object> confirmOut(String id, Map<String, Object> body);

    List<KcgStoreDeliveryEntity> listDelivery(KcgStoreSalesPagination pagination);

    Map<String, Object> deliveryDetail(String id);

    void signDelivery(String id, Map<String, Object> body);

    Map<String, Object> createReturn(Map<String, Object> body);

    List<KcgStoreReturnEntity> listReturn(KcgStoreSalesPagination pagination);

    Map<String, Object> returnDetail(String id);

    Map<String, Object> inspectReturn(String id, Map<String, Object> body);

    void deleteSo(String id);

    void batchDeleteSo(List<String> ids);

    void deleteOut(String id);

    void batchDeleteOut(List<String> ids);

    void deleteDelivery(String id);

    void batchDeleteDelivery(List<String> ids);

    void deleteReturn(String id);

    void batchDeleteReturn(List<String> ids);
}
