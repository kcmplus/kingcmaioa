package com.kingcmaioa.mapper;

import com.kingcmaioa.base.mapper.SuperMapper;
import com.kingcmaioa.entity.KcgCustomerEntity;
import org.apache.ibatis.annotations.Mapper;

/**
 * 客户与门店 Mapper
 */
@Mapper
public interface KcgCustomerMapper extends SuperMapper<KcgCustomerEntity> {
}
