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

import com.kingcmaioa.base.MyBatisPrimaryBase;
import com.kingcmaioa.base.UserInfo;
import com.kingcmaioa.constant.KingcmaioaConst;
import com.kingcmaioa.portal.entity.PortalEntity;
import com.kingcmaioa.util.UserProvider;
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
public class PortalViewPrimary extends MyBatisPrimaryBase<PortalEntity> {
    
    private String creatorId;
    
    private String portalId;
    
    private String platForm = KingcmaioaConst.WEB;
    
    private String systemId;
    
    public PortalViewPrimary(String platForm, String portalId) {
        if (platForm != null) {
            this.platForm = platForm;
        }
        this.portalId = portalId;
        UserInfo userInfo = UserProvider.getUser();
        this.systemId = KingcmaioaConst.WEB.equals(platForm) ? userInfo.getSystemId() : userInfo.getAppSystemId();
        this.creatorId = userInfo.getId();
    }
    
}
