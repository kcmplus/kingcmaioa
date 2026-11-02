package com.kingcmaioa.mapper;

import com.kingcmaioa.base.mapper.SuperMapper;
import com.kingcmaioa.entity.KcgSupplierEntity;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Map;

/**
 * 供应商中心 Mapper
 */
@Mapper
public interface KcgSupplierMapper extends SuperMapper<KcgSupplierEntity> {

    /**
     * 该供应商产生的需求单（线索单）明细。
     * 一个单据可能有多行，按单据聚合出商品摘要与数量。
     */
    @Select("SELECT o.f_id AS orderId, o.orderNo, o.auditStatus, o.creatorName, o.f_creator_time AS creatorTime, "
            + "COUNT(l.f_id) AS lineCount, "
            + "SUM(IFNULL(l.qty,0)) AS qty, "
            + "GROUP_CONCAT(DISTINCT IFNULL(NULLIF(l.productName,''), l.skuCode) ORDER BY l.f_id SEPARATOR '、') AS productSummary "
            + "FROM mt_kcg_clue_order_line l "
            + "INNER JOIN mt_kcg_clue_order o ON o.f_id = l.orderId "
            + "WHERE l.supplierId = #{supplierId} "
            + "GROUP BY o.f_id, o.orderNo, o.auditStatus, o.creatorName, o.f_creator_time "
            + "ORDER BY o.f_creator_time DESC LIMIT 200")
    List<Map<String, Object>> listClueOrdersBySupplier(@Param("supplierId") String supplierId);

    /**
     * 该供应商产生的采购单明细。
     */
    @Select("SELECT p.f_id AS purchaseId, p.poNo, p.poStatus, p.f_creator_time AS creatorTime, "
            + "COUNT(i.f_id) AS lineCount, "
            + "SUM(IFNULL(i.qty,0)) AS qty, "
            + "SUM(IFNULL(i.lineAmount,0)) AS amount, "
            + "GROUP_CONCAT(DISTINCT IFNULL(NULLIF(i.productName,''), i.skuCode) ORDER BY i.f_id SEPARATOR '、') AS productSummary "
            + "FROM mt_kcg_purchase_item i "
            + "INNER JOIN mt_kcg_purchase p ON p.f_id = i.f_foreign_id "
            + "WHERE p.supplierId = #{supplierId} "
            + "GROUP BY p.f_id, p.poNo, p.poStatus, p.f_creator_time "
            + "ORDER BY p.f_creator_time DESC LIMIT 200")
    List<Map<String, Object>> listPurchaseOrdersBySupplier(@Param("supplierId") String supplierId);

    /**
     * 按方案主键查菜单下数据权限方案（绕过管理员「全部方案」短路，只看实际授权绑定的方案）
     */
    @Select("<script>"
            + "SELECT f_id AS id, f_en_code AS enCode, f_all_data AS allData, f_condition_json AS conditionJson "
            + "FROM base_module_scheme "
            + "WHERE f_module_id = #{menuId} AND f_id IN "
            + "<foreach collection='ids' item='id' open='(' separator=',' close=')'>#{id}</foreach>"
            + "</script>")
    List<Map<String, Object>> listBoundSchemes(@Param("menuId") String menuId, @Param("ids") List<String> ids);
}
