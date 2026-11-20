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
import com.kingcmaioa.base.UserInfo;
import com.kingcmaioa.constant.KingcmaioaConst;
import com.kingcmaioa.portal.constant.PortalConst;
import com.kingcmaioa.portal.entity.PortalDataEntity;
import com.kingcmaioa.util.UserProvider;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Objects;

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
public class PortalCustomPrimary extends MyBatisPrimaryBase<PortalDataEntity> {
    
    /**
     * 平台
     */
    private String platform = KingcmaioaConst.WEB;
    
    /**
     * 门户ID
     */
    private String portalId;
    
    /**
     * 系统ID
     */
    private String systemId;
    
    /**
     * 用户ID
     */
    private String creatorId;
    
    /**
     * 类型（mod：模型、custom：自定义）
     */
    private String type = PortalConst.CUSTOM;
    
    public PortalCustomPrimary(String platform, String portalId, String systemId, String userId) {
        if (platform != null) {
            this.platform = platform;
        }
        this.portalId = portalId;
        this.systemId = systemId;
        this.creatorId = userId;
    }
    
    public PortalCustomPrimary(String platform, String portalId) {
        if (platform != null) {
            this.platform = platform;
        }
        this.portalId = portalId;
        UserInfo userInfo = UserProvider.getUser();
        this.systemId = Objects.equals(platform, KingcmaioaConst.WEB) ? userInfo.getSystemId() : userInfo.getAppSystemId();
        this.creatorId = userInfo.getUserId();
    }
    
    @Override
    public QueryWrapper<PortalDataEntity> getQuery() {
        queryWrapper.lambda().eq(PortalDataEntity::getType, type);
        if (this.platform != null) {
            queryWrapper.lambda().eq(PortalDataEntity::getPlatform, platform);
        }
        if (this.portalId != null) {
            queryWrapper.lambda().eq(PortalDataEntity::getPortalId, portalId);
        }
        if (this.creatorId != null) {
            queryWrapper.lambda().eq(PortalDataEntity::getCreatorUserId, creatorId);
        }
        return queryWrapper;
    }
    
}
