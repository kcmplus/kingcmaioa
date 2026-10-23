package com.kingcmaioa.mapper;

import com.kingcmaioa.base.mapper.SuperMapper;
import com.kingcmaioa.entity.KcgClueOrderEntity;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.math.BigDecimal;

/**
 * 线索订单主表 Mapper（走 MySQL master，与采购单同级）
 */
@Mapper
public interface KcgClueOrderMapper extends SuperMapper<KcgClueOrderEntity> {

    @Select("SELECT COUNT(1) FROM mt_kcg_clue_order")
    Long countAll();

    @Select("SELECT COUNT(1) FROM mt_kcg_clue_order WHERE auditStatus IN ('pending','sales_pending','purchase_pending')")
    Long countPending();

    @Select("SELECT COUNT(1) FROM mt_kcg_clue_order WHERE auditStatus IN ('audited','approved')")
    Long countAudited();

    @Select("SELECT COUNT(1) FROM mt_kcg_clue_order WHERE auditStatus='merged'")
    Long countMerged();

    @Select("SELECT IFNULL(SUM(GREATEST(IFNULL(qty,0)-IFNULL(purchasedQty,0),0)),0) "
            + "FROM mt_kcg_clue_order_line WHERE orderId=#{orderId}")
    BigDecimal sumRemainQty(@Param("orderId") String orderId);

    @Update("UPDATE mt_kcg_clue_order SET auditStatus=#{status}, purchaseLink=#{link} WHERE f_id=#{id}")
    int updateStatusAndLink(@Param("id") String id, @Param("status") String status, @Param("link") String link);

    @Update("UPDATE mt_kcg_clue_order SET purchaseLink=#{link} WHERE f_id=#{id} AND auditStatus IN ('audited','approved')")
    int updateLinkIfApproved(@Param("id") String id, @Param("link") String link);
}
