package com.kingcmaioa.mapper;

import com.kingcmaioa.base.mapper.SuperMapper;
import com.kingcmaioa.entity.KcgPurchaseEntity;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Map;

@Mapper
public interface KcgPurchaseMapper extends SuperMapper<KcgPurchaseEntity> {

    @Select("SELECT IFNULL(poStatus,'draft') AS status, COUNT(1) AS cnt FROM mt_kcg_purchase GROUP BY IFNULL(poStatus,'draft')")
    List<Map<String, Object>> countByStatus();

    /** 仅已审核待汇总的线索行 AC03 */
    @Select("<script>SELECT l.orderId, l.productId, l.skuCode, l.qty, l.supplierId, l.supplierName "
            + "FROM mt_kcg_clue_order_line l JOIN mt_kcg_clue_order o ON o.f_id=l.orderId "
            + "WHERE o.auditStatus='audited' AND l.orderId IN "
            + "<foreach collection='ids' item='id' open='(' separator=',' close=')'>#{id}</foreach></script>")
    List<Map<String, Object>> selectClueLines(@org.apache.ibatis.annotations.Param("ids") List<String> ids);
    @Select("SELECT f_id id, orderNo, creatorName, researchNote, auditStatus, f_creator_time creatorTime FROM mt_kcg_clue_order ORDER BY f_creator_time DESC LIMIT 200")
    java.util.List<java.util.Map<String, Object>> listClueOrders();
    @Select("SELECT * FROM mt_kcg_clue_order_line WHERE orderId=#{orderId}")
    java.util.List<java.util.Map<String, Object>> listClueLines2(@org.apache.ibatis.annotations.Param("orderId") String orderId);
    @Select("SELECT f_id id, shipNo, fromWarehouse, toWarehouse, forwarder, status FROM mt_kcg_first_mile ORDER BY f_id DESC LIMIT 200")
    java.util.List<java.util.Map<String, Object>> listShips();
    @Select("SELECT f_id id, feeItem, actualAmount, baseType, confirmed FROM mt_kcg_freight_expense WHERE shipId=#{shipId}")
    java.util.List<java.util.Map<String, Object>> listExpenses(@org.apache.ibatis.annotations.Param("shipId") String shipId);
    @Select("SELECT s.f_id id, s.batchNo, s.skuCode ssku, s.intactQty, s.originUnitPrice, s.allocatedUnitCost, s.landedUnitCost, s.costStatus FROM mt_kcg_overseas_stock s WHERE s.shipId=#{shipId}")
    java.util.List<java.util.Map<String, Object>> listBatchesByShip(@org.apache.ibatis.annotations.Param("shipId") String shipId);
    @Select("SELECT s.f_id id, s.productName pname, s.skuCode sku, s.availableQty qty, s.landedUnitCost cost, s.expiryDate exp FROM mt_kcg_overseas_stock s WHERE s.costStatus='locked' AND s.availableQty>0 LIMIT 200")
    java.util.List<java.util.Map<String, Object>> listNewProducts();
    @Select("SELECT f_id id, docType, docNo, amount, status FROM mt_kcg_finance_doc ORDER BY f_id DESC LIMIT 200")
    java.util.List<java.util.Map<String, Object>> listFinanceDocs();
}
