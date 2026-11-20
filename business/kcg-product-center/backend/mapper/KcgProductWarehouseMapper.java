package com.kingcmaioa.mapper;

import com.kingcmaioa.base.mapper.SuperMapper;
import com.kingcmaioa.entity.KcgProductWarehouseEntity;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * 商品分仓库存
 */
public interface KcgProductWarehouseMapper extends SuperMapper<KcgProductWarehouseEntity> {

    @Select("SELECT * FROM mt_kcg_product_warehouse WHERE f_foreign_id = #{foreignId} ORDER BY f_sort_code ASC")
    List<KcgProductWarehouseEntity> listByForeignId(@Param("foreignId") String foreignId);

    @Delete("DELETE FROM mt_kcg_product_warehouse WHERE f_foreign_id = #{foreignId}")
    int deleteByForeignId(@Param("foreignId") String foreignId);
}
