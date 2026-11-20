package com.kingcmaioa.mapper;

import com.kingcmaioa.base.mapper.SuperMapper;
import com.kingcmaioa.entity.KcgSmStorePhotoEntity;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface KcgSmStorePhotoMapper extends SuperMapper<KcgSmStorePhotoEntity> {

    @Select("SELECT * FROM mt_kcg_sm_store_photo WHERE storeId = #{storeId} ORDER BY f_sort_code ASC, f_id ASC")
    List<KcgSmStorePhotoEntity> listByStoreId(@Param("storeId") String storeId);

    @Select("SELECT fileUrl FROM mt_kcg_sm_store_photo WHERE storeId = #{storeId} AND photoType = 'storefront' ORDER BY f_sort_code ASC, f_id ASC LIMIT 1")
    String storefrontUrl(@Param("storeId") String storeId);

    @Delete("DELETE FROM mt_kcg_sm_store_photo WHERE storeId = #{storeId}")
    int deleteByStoreId(@Param("storeId") String storeId);
}
