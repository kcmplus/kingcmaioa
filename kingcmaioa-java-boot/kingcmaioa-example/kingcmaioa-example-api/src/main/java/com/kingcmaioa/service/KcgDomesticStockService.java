package com.kingcmaioa.service;

import com.kingcmaioa.base.service.SuperService;
import com.kingcmaioa.entity.KcgDomesticStockEntity;
import com.kingcmaioa.entity.KcgPurchaseEntity;
import com.kingcmaioa.entity.KcgPurchaseItemEntity;
import com.kingcmaioa.model.kcgdomesticstock.KcgDomesticStockManualForm;
import com.kingcmaioa.model.kcgdomesticstock.KcgDomesticStockPagination;

import java.util.List;
import java.util.Map;

/**
 * 国内仓库存
 */
public interface KcgDomesticStockService extends SuperService<KcgDomesticStockEntity> {

    /** 商品视图分页（附 latestPoNo / poCount） */
    List<KcgDomesticStockEntity> getList(KcgDomesticStockPagination pagination);

    /** 采购单视图：按采购单分组 */
    List<Map<String, Object>> getListByPo(KcgDomesticStockPagination pagination);

    /** 商品详情：总库存 + 各采购单追溯 + 出库占位 */
    Map<String, Object> getProductDetail(String warehouseCode, String productId);

    void manualAdjust(KcgDomesticStockManualForm form);

    /** 采购确认收货后入账（幂等） */
    void receiveFromPurchase(KcgPurchaseEntity purchase, List<KcgPurchaseItemEntity> items);

    /** 采购单是否已通过采购收货或国内仓入库任一路径入账 */
    boolean hasReceived(String purchaseId);

    /**
     * 国内仓入库单确认后入账（幂等：purchaseId + changeType=inbound）。
     * lines 每行 {productId, qty}，仅完好数量入可售库存。
     */
    void receiveFromInbound(String inboundId, String inboundNo, String purchaseId, String purchaseNo,
                            String warehouseCode, String warehouseName, List<Map<String, Object>> lines);

    /**
     * 头程创建锁定：available -= qty，lock += qty，流水 lock。
     * 幂等键：bizId + changeType=lock + productId（按行，bizId 传 shipId:productId）
     */
    void lockForOutbound(String warehouseCode, String productId, java.math.BigDecimal qty,
                         String bizId, String bizNo, String remark);

    /** 作废释放锁定：available += qty，lock -= qty，流水 unlock */
    void unlockForOutbound(String warehouseCode, String productId, java.math.BigDecimal qty,
                           String bizId, String bizNo, String remark);

    /**
     * 确认发运出库：仅 lock -= qty，写 outbound 流水（available 已在锁定时扣减）。
     * 幂等：bizId + outbound
     */
    void confirmOutbound(String warehouseCode, String productId, java.math.BigDecimal qty,
                         String bizId, String bizNo, String remark);

    /** 出库占位（兼容旧接口） */
    Map<String, Object> outboundStub(Map<String, Object> body);

    void delete(String id);

    void batchDelete(List<String> ids);

}
