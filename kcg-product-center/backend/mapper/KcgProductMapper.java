package com.kingcmaioa.mapper;

import com.kingcmaioa.base.mapper.SuperMapper;
import com.kingcmaioa.entity.KcgProductEntity;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Map;

/**
 * 商品中心 Mapper
 */
@Mapper
public interface KcgProductMapper extends SuperMapper<KcgProductEntity> {

    @Select("<script>"
            + "SELECT f_foreign_id AS productId, COUNT(1) AS cnt FROM mt_kcg_product_supplier "
            + "WHERE f_foreign_id IN "
            + "<foreach collection='ids' item='id' open='(' separator=',' close=')'>#{id}</foreach> "
            + "GROUP BY f_foreign_id"
            + "</script>")
    List<Map<String, Object>> countSuppliersByProductIds(@Param("ids") List<String> ids);

    @Select("<script>"
            + "SELECT f_foreign_id AS productId, "
            + "SUM(CASE WHEN warehouseName IS NULL OR ("
            + "  warehouseName NOT LIKE '%美国%' AND warehouseName NOT LIKE '%US-%' "
            + "  AND warehouseName NOT LIKE '%新泽西%' AND warehouseName NOT LIKE '%洛杉矶%' "
            + "  AND warehouseName NOT LIKE '%纽约%') THEN IFNULL(actualStock,0) ELSE 0 END) AS domesticQty, "
            + "SUM(CASE WHEN warehouseName LIKE '%美国%' OR warehouseName LIKE '%US-%' "
            + "  OR warehouseName LIKE '%新泽西%' OR warehouseName LIKE '%洛杉矶%' "
            + "  OR warehouseName LIKE '%纽约%' THEN IFNULL(actualStock,0) ELSE 0 END) AS usQty "
            + "FROM mt_kcg_product_warehouse WHERE f_foreign_id IN "
            + "<foreach collection='ids' item='id' open='(' separator=',' close=')'>#{id}</foreach> "
            + "GROUP BY f_foreign_id"
            + "</script>")
    List<Map<String, Object>> sumWarehouseStockByProductIds(@Param("ids") List<String> ids);

    @Select("<script>"
            + "SELECT productId, SUM(IFNULL(availableQty,0)) AS qty FROM mt_kcg_overseas_stock "
            + "WHERE productId IN "
            + "<foreach collection='ids' item='id' open='(' separator=',' close=')'>#{id}</foreach> "
            + "GROUP BY productId"
            + "</script>")
    List<Map<String, Object>> sumOverseasStockByProductIds(@Param("ids") List<String> ids);

    @Select("<script>"
            + "SELECT l.productId AS productId, SUM(IFNULL(l.qty,0)) AS qty "
            + "FROM mt_kcg_first_mile_line l "
            + "INNER JOIN mt_kcg_first_mile m ON m.f_id = l.shipId "
            + "WHERE l.productId IN "
            + "<foreach collection='ids' item='id' open='(' separator=',' close=')'>#{id}</foreach> "
            + "AND (m.status IS NULL OR m.status NOT IN ('arrived','cancelled','done','inbounded','已到仓','已取消','已入库')) "
            + "GROUP BY l.productId"
            + "</script>")
    List<Map<String, Object>> sumTransitStockByProductIds(@Param("ids") List<String> ids);

    @Select("<script>"
            + "SELECT productId, COUNT(DISTINCT orderId) AS cnt, SUM(IFNULL(qty,0)) AS qty "
            + "FROM mt_kcg_clue_order_line WHERE productId IN "
            + "<foreach collection='ids' item='id' open='(' separator=',' close=')'>#{id}</foreach> "
            + "GROUP BY productId"
            + "</script>")
    List<Map<String, Object>> sumClueOrdersByProductIds(@Param("ids") List<String> ids);

    @Select("<script>"
            + "SELECT l.productId AS productId, COUNT(DISTINCT l.soId) AS cnt, SUM(IFNULL(l.orderQty,0)) AS qty "
            + "FROM mt_kcg_store_so_line l "
            + "INNER JOIN mt_kcg_store_so o ON o.f_id = l.soId "
            + "WHERE l.productId IN "
            + "<foreach collection='ids' item='id' open='(' separator=',' close=')'>#{id}</foreach> "
            + "AND (o.status IS NULL OR o.status NOT IN ('cancelled','canceled','作废')) "
            + "GROUP BY l.productId"
            + "</script>")
    List<Map<String, Object>> sumStoreOrdersByProductIds(@Param("ids") List<String> ids);

    @Select("<script>"
            + "SELECT f_foreign_id AS productId, "
            + "MIN(CASE WHEN currency='USD' OR currency='usd' THEN supplierPurchasePrice END) AS minUsd, "
            + "MAX(CASE WHEN currency='USD' OR currency='usd' THEN supplierPurchasePrice END) AS maxUsd, "
            + "MIN(CASE WHEN currency IS NULL OR currency='' OR currency='CNY' OR currency='cny' THEN supplierPurchasePrice END) AS minCny, "
            + "MAX(CASE WHEN currency IS NULL OR currency='' OR currency='CNY' OR currency='cny' THEN supplierPurchasePrice END) AS maxCny, "
            + "MIN(priceExpiryDate) AS minExpiry "
            + "FROM mt_kcg_product_supplier WHERE f_foreign_id IN "
            + "<foreach collection='ids' item='id' open='(' separator=',' close=')'>#{id}</foreach> "
            + "GROUP BY f_foreign_id"
            + "</script>")
    List<Map<String, Object>> sumPriceRangeByProductIds(@Param("ids") List<String> ids);

    @Select("SELECT o.f_id AS orderId, o.orderNo, o.auditStatus, o.creatorName, o.f_creator_time AS creatorTime, "
            + "l.qty, l.skuCode, l.supplierName "
            + "FROM mt_kcg_clue_order_line l "
            + "INNER JOIN mt_kcg_clue_order o ON o.f_id = l.orderId "
            + "WHERE l.productId = #{productId} ORDER BY o.f_creator_time DESC LIMIT 200")
    List<Map<String, Object>> listClueOrdersByProductId(@Param("productId") String productId);

    @Select("SELECT o.f_id AS orderId, o.soNo AS orderNo, o.storeId, o.storeName, o.status, o.totalAmount, "
            + "o.f_creator_time AS creatorTime, l.orderQty AS qty, l.unitPrice AS salePrice, "
            + "IFNULL(l.amount, IFNULL(l.orderQty,0)*IFNULL(l.unitPrice,0)) AS lineAmount, l.skuCode "
            + "FROM mt_kcg_store_so_line l "
            + "INNER JOIN mt_kcg_store_so o ON o.f_id = l.soId "
            + "WHERE l.productId = #{productId} ORDER BY o.f_creator_time DESC LIMIT 200")
    List<Map<String, Object>> listStoreOrdersByProductId(@Param("productId") String productId);

    /**
     * 写入/更新采购需求池。productId 上有唯一键，重复同步覆盖主档最新资料。
     */
    @org.apache.ibatis.annotations.Insert("INSERT INTO mt_kcg_clue_pool"
            + "(f_id, productId, skuCode, productName, brand, supplierName, purchasePrice, specModel, mainImage, syncStatus, syncTime)"
            + " VALUES(REPLACE(UUID(),'-',''), #{productId}, #{skuCode}, #{productName}, #{brand}, #{supplierName},"
            + " #{purchasePrice}, #{specModel}, #{mainImage}, 'synced', NOW())"
            + " ON DUPLICATE KEY UPDATE skuCode=VALUES(skuCode), productName=VALUES(productName),"
            + " brand=VALUES(brand), supplierName=VALUES(supplierName), purchasePrice=VALUES(purchasePrice),"
            + " specModel=VALUES(specModel), mainImage=VALUES(mainImage), syncStatus='synced', syncTime=NOW()")
    int upsertCluePool(@Param("productId") String productId,
                       @Param("skuCode") String skuCode,
                       @Param("productName") String productName,
                       @Param("brand") String brand,
                       @Param("supplierName") String supplierName,
                       @Param("purchasePrice") java.math.BigDecimal purchasePrice,
                       @Param("specModel") String specModel,
                       @Param("mainImage") String mainImage);

    /**
     * 商品被撤销同步/删除时从需求池移除，避免池内残留。
     */
    @org.apache.ibatis.annotations.Delete("DELETE FROM mt_kcg_clue_pool WHERE productId = #{productId}")
    int removeCluePool(@Param("productId") String productId);
}
