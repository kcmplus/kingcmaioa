package com.kingcmaioa.service;

import com.kingcmaioa.base.service.SuperService;
import com.kingcmaioa.entity.KcgPurchaseEntity;
import com.kingcmaioa.model.kcgpurchase.KcgPurchaseCartForm;
import com.kingcmaioa.model.kcgpurchase.KcgPurchaseForm;
import com.kingcmaioa.model.kcgpurchase.KcgPurchasePagination;

import java.util.List;
import java.util.Map;

/**
 * 采购订单
 */
public interface KcgPurchaseService extends SuperService<KcgPurchaseEntity> {

    List<KcgPurchaseEntity> getList(KcgPurchasePagination pagination);

    KcgPurchaseEntity getInfo(String id);

    void create(KcgPurchaseForm form);

    void update(String id, KcgPurchaseForm form);

    void delete(String id);

    void batchDelete(List<String> ids);

    Map<String, Object> createFromCart(KcgPurchaseCartForm form);

    Map<String, Object> replenish(String id, KcgPurchaseForm form);

    void submitApprove(String id);

    /** 待审批 → 通过 → 待发货 */
    void approvePass(String id);

    /** 草稿/待审批 → 作废关闭 */
    void invalidate(String id);

    /** 待发货 → 国内运输中（须填发货单号） */
    void markShip(String id, Map<String, Object> body);

    /** 国内运输中 → 已到国内仓 */
    void markArriveDomestic(String id);

    /** 已到国内仓 → 头程运输中 */
    void markFirstLeg(String id, Map<String, Object> body);

    /** 头程运输中 → 已到国外仓（待收货） */
    void markArrive(String id);

    /** 待收货 → 已完成 */
    void markReceive(String id);

    Map<String, Object> kpi();

    /** 预览：已通过线索单按供应商归类 */
    Map<String, Object> previewFromClueOrders(List<String> clueOrderIds);

    /** 从已审核线索订单按供应商拆单 AC03/AC04：一单只对一供应商 */
    Map<String, Object> createFromClueOrders(List<String> clueOrderIds);

    /** 按预览分组提交创建多张采购单 */
    Map<String, Object> createFromClueOrders(Map<String, Object> body);
    java.util.Map<String, Object> listClueOrders();
    default java.util.Map<String, Object> listClueOrders(java.util.Map<String, Object> query) {
        return listClueOrders();
    }
    java.util.Map<String, Object> clueCounts();
    java.util.Map<String, Object> createClueOrder(java.util.Map<String, Object> body);
    void auditClueOrder(String id, boolean pass, int level, String opinion);
    java.util.Map<String, Object> createShip(java.util.Map<String, Object> body);
    void confirmExpense(String shipId);
    java.util.Map<String, Object> calcAllocation(String shipId);
    java.util.Map<String, Object> createFinanceDoc(String type, String salesOrderId, java.math.BigDecimal amount);
    java.util.List<java.util.Map<String,Object>> dashboard();
    java.util.List<java.util.Map<String,Object>> listNewProducts();
    java.util.Map<String,Object> createSalesOrder(java.util.Map<String,Object> body);
    java.util.List<java.util.Map<String,Object>> listSalesOrders();
    void shipSalesOrder(String id);
    void approveStore(String id, boolean pass);
    java.util.Map<String,Object> createVisit(java.util.Map<String,Object> body);
    java.util.List<java.util.Map<String,Object>> listVisits();
}
