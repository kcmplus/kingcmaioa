package com.kingcmaioa.service;

import com.kingcmaioa.base.service.SuperService;
import com.kingcmaioa.entity.KcgOverseasStockEntity;
import com.kingcmaioa.entity.KcgPurchaseEntity;
import com.kingcmaioa.entity.KcgPurchaseItemEntity;
import com.kingcmaioa.model.kcgoverseasstock.KcgOverseasStockCartForm;
import com.kingcmaioa.model.kcgoverseasstock.KcgOverseasStockManualForm;
import com.kingcmaioa.model.kcgoverseasstock.KcgOverseasStockPagination;
import com.kingcmaioa.model.kcgoverseasstock.KcgOverseasStockSalePriceForm;

import java.util.List;
import java.util.Map;

/**
 * 国外仓库存
 */
public interface KcgOverseasStockService extends SuperService<KcgOverseasStockEntity> {

    List<KcgOverseasStockEntity> getList(KcgOverseasStockPagination pagination);

    List<Map<String, String>> warehouseOptions();

    void manualAdjust(KcgOverseasStockManualForm form);

    /** 采购确认收货后入账（幂等） */
    void receiveFromPurchase(KcgPurchaseEntity purchase, List<KcgPurchaseItemEntity> items);

    /**
     * 头程确认入库（幂等：bizId=shipId + changeType=first_mile_in）
     */
    void receiveFromFirstMile(String warehouseCode, String warehouseName,
                              String shipId, String shipNo,
                              java.util.List<java.util.Map<String, Object>> lines);

    /**
     * 分摊确认后回写库存成本（同仓同品取最近一次到岸成本并锁定）
     */
    void applyLandedCost(String warehouseCode, String productId,
                         java.math.BigDecimal originUnitPrice,
                         java.math.BigDecimal allocatedUnitCost,
                         java.math.BigDecimal landedUnitCost);

    /** 商品详情：库存 + 入库流水（含头程 first_mile_in） */
    Map<String, Object> getProductDetail(String warehouseCode, String productId);

    /** 建单占位 */
    Map<String, Object> createOrderFromCart(KcgOverseasStockCartForm form);

    /**
     * 门店订单锁定：available -= qty，lock += qty，流水 lock。
     * 幂等键：bizId + changeType=lock + productId + warehouseCode
     */
    void lockForOutbound(String warehouseCode, String productId, java.math.BigDecimal qty,
                         String bizId, String bizNo, String remark);

    /** 取消/驳回释放锁定：available += qty，lock -= qty，流水 unlock */
    void unlockForOutbound(String warehouseCode, String productId, java.math.BigDecimal qty,
                           String bizId, String bizNo, String remark);

    /**
     * 确认出库：仅 lock -= qty，写 outbound 流水（available 已在锁定时扣减）。
     */
    void confirmOutbound(String warehouseCode, String productId, java.math.BigDecimal qty,
                         String bizId, String bizNo, String remark);

    /** 退货可售回库：available += qty，流水 return_in */
    void returnIn(String warehouseCode, String productId, java.math.BigDecimal qty,
                  String bizId, String bizNo, String remark);

    /** 退货不可售记损耗：不改可用，仅记 return_loss 流水 */
    void returnLoss(String warehouseCode, String productId, java.math.BigDecimal qty,
                    String bizId, String bizNo, String remark);

    /** 批量改售卖价（门店进货价） */
    Map<String, Object> batchUpdateSalePrice(KcgOverseasStockSalePriceForm form);

    /**
     * 同步到门店进货商品池：将 storeSyncStatus 置为已同步，门店进货单仅展示已同步商品
     */
    Map<String, Object> syncStorePool(List<String> ids);

    void delete(String id);

    void batchDelete(List<String> ids);

}
