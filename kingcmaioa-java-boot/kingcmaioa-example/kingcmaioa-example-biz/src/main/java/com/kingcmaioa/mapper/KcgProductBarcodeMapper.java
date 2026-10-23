package com.kingcmaioa.mapper;

import com.kingcmaioa.base.mapper.SuperMapper;
import com.kingcmaioa.entity.KcgProductBarcodeEntity;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * 商品条码
 */
public interface KcgProductBarcodeMapper extends SuperMapper<KcgProductBarcodeEntity> {

    @Select("SELECT * FROM mt_kcg_product_barcode WHERE f_foreign_id = #{foreignId} ORDER BY isPrimaryBarcode DESC, barcodeValue ASC")
    List<KcgProductBarcodeEntity> listByForeignId(@Param("foreignId") String foreignId);

    @Delete("DELETE FROM mt_kcg_product_barcode WHERE f_foreign_id = #{foreignId}")
    int deleteByForeignId(@Param("foreignId") String foreignId);
}
