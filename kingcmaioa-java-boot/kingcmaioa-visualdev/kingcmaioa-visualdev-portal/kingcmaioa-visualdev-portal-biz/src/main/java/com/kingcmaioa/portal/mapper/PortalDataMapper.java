/**
 *  Kingcmaioa License Agreement
 * Copyright (c) 2018-2099, http://www.kcm123.com. All rights reserved.
 * <p>
 * Use of this software is governed by the Kingcmaioa License Agreement
 * obtained after purchasing a license from Kingcmaioa.
 * <p>
 * 1. This software is for development use only under a valid license
 * from Kingcmaioa.
 * <p>
 * 2. Redistribution of this software's source code to any third party
 * without a commercial license is strictly prohibited.
 * <p>
 * 3. Licensees may copyright their own code but cannot use segments
 * from this software for such purposes. Copyright of this software
 * remains with Kingcmaioa.
 * <p>
 * Using this software signifies agreement to this License, and the software
 * must not be used for illegal purposes.
 * <p>
 * THIS KingcmaioaSofttware IS PROVIDED "AS IS", WITHOUT WARRANTY. The author is
 * not liable for any claims arising from Kingcmaioa or illegal development.
 * <p>
 * Author: 高玥贸易有限公司
 */
package com.kingcmaioa.portal.mapper;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.kingcmaioa.base.MyBatisPrimaryBase;
import com.kingcmaioa.base.mapper.SuperMapper;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.exception.DataException;
import com.kingcmaioa.portal.entity.PortalDataEntity;
import com.kingcmaioa.portal.model.PortalCustomPrimary;
import com.kingcmaioa.portal.model.PortalModPrimary;
import com.kingcmaioa.portal.model.PortalReleasePrimary;
import com.kingcmaioa.util.DateUtil;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * <p>
 * Mapper 接口
 * </p>
 *
 * @author
 * @since 2023-04-19
 */
@Mapper
public interface PortalDataMapper extends SuperMapper<PortalDataEntity> {
    
    default String getModelDataForm(PortalModPrimary primary) throws IllegalAccessException {
        PortalDataEntity one = selectOne(primary.getQuery());
        if (one != null) {
            return one.getFormData();
        } else {
            insert(primary.getEntity());
        }
        return "";
    }
    
    default void deleteAll(String portalId) {
        QueryWrapper<PortalDataEntity> query = new QueryWrapper<>();
        query.lambda().eq(PortalDataEntity::getPortalId, portalId);
        this.deleteByIds(this.selectList(query));
    }
    
    /**
     * 创建或更新
     * <p>
     * 门户ID ->（平台、系统ID、用户ID）-> 排版信息 基础：门户ID绑定排版信息（一对多）、 条件：平台、系统ID、用户ID
     */
    default void createOrUpdate(PortalCustomPrimary primary, String formData) throws IllegalAccessException {
        creUpCom(primary, formData);
    }
    
    default void createOrUpdate(PortalModPrimary primary, String formData) throws IllegalAccessException {
        creUpCom(primary, formData);
    }
    
    default void createOrUpdate(PortalReleasePrimary primary, String formData) throws IllegalAccessException {
        creUpCom(primary, formData);
    }
    
    default void creUpCom(MyBatisPrimaryBase<PortalDataEntity> primary, String formData) throws IllegalAccessException {
        // 自定义数据变量条件：0、门户 1、用户 2、系统 3、平台
        List<PortalDataEntity> list = this.selectList(primary.getQuery());
        if (list.isEmpty()) {
            PortalDataEntity creEntity = primary.getEntity();
            creEntity.setFormData(formData);
            insert(creEntity);
        } else if (list.size() == 1) {
            PortalDataEntity upEntity = list.get(0);
            upEntity.setFormData(formData);
            upEntity.setLastModifyTime(DateUtil.getNowDate());
            updateById(upEntity);
        } else {
            throw new DataException(MsgCode.VS414.get());
        }
    }
}
