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
package com.kingcmaioa.portal.model;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.kingcmaioa.base.MyBatisPrimaryBase;
import com.kingcmaioa.portal.constant.PortalConst;
import com.kingcmaioa.portal.entity.PortalDataEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 类功能
 *
 * @author KINGCMAIOA开发平台组
 * @version v3.4.8
 * @copyrignt 高玥贸易有限公司
 * @date 2023-04-21
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class PortalReleasePrimary extends MyBatisPrimaryBase<PortalDataEntity> {
    
    /**
     * 门户ID
     */
    private String portalId;
    
    private String platform;
    
    /**
     * 类型（model：模型、custom：自定义、release：发布）
     */
    private String type = PortalConst.RELEASE;
    
    public PortalReleasePrimary(String portalId, String platform) {
        this.portalId = portalId;
        this.platform = platform;
    }
    
    @Override
    public QueryWrapper<PortalDataEntity> getQuery() {
        queryWrapper.lambda().eq(PortalDataEntity::getType, type);
        if (this.portalId != null) {
            queryWrapper.lambda().eq(PortalDataEntity::getPortalId, portalId);
        }
        if (this.platform != null) {
            queryWrapper.lambda().eq(PortalDataEntity::getPlatform, platform);
        }
        return queryWrapper;
    }
    
}
