package com.kingcmaioa.mapper;

import com.kingcmaioa.base.mapper.SuperMapper;
import com.kingcmaioa.entity.KcgProductSupplierTierEntity;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * 商品供应商阶梯价
 */
public interface KcgProductSupplierTierMapper extends SuperMapper<KcgProductSupplierTierEntity> {

    @Select("SELECT * FROM mt_kcg_product_supplier_tier WHERE f_foreign_id = #{foreignId} ORDER BY f_sort_code ASC, tierStartQty ASC")
    List<KcgProductSupplierTierEntity> listByForeignId(@Param("foreignId") String foreignId);

    @Select("SELECT * FROM mt_kcg_product_supplier_tier WHERE productId = #{productId} ORDER BY f_sort_code ASC, tierStartQty ASC")
    List<KcgProductSupplierTierEntity> listByProductId(@Param("productId") String productId);

    @Delete("DELETE FROM mt_kcg_product_supplier_tier WHERE f_foreign_id = #{foreignId}")
    int deleteByForeignId(@Param("foreignId") String foreignId);

    @Delete("DELETE FROM mt_kcg_product_supplier_tier WHERE productId = #{productId}")
    int deleteByProductId(@Param("productId") String productId);
}
