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
package com.kingcmaioa.portal.service;

import com.kingcmaioa.base.entity.SystemEntity;
import com.kingcmaioa.base.service.SuperService;
import com.kingcmaioa.exception.WorkFlowException;
import com.kingcmaioa.permission.entity.UserEntity;
import com.kingcmaioa.portal.entity.PortalDataEntity;
import com.kingcmaioa.portal.model.PortalCustomPrimary;
import com.kingcmaioa.portal.model.PortalInfoAuthVO;
import com.kingcmaioa.portal.model.PortalListVO;
import com.kingcmaioa.portal.model.PortalModPrimary;
import com.kingcmaioa.portal.model.PortalReleasePrimary;
import com.kingcmaioa.portal.model.ReleaseModel;

import java.util.List;

/**
 * 门户数据接口
 * <p>
 * 后期门户模板数据，将会以platform再做区分， 故将formData抽离成单独的表
 *
 * @author
 * @since 2023-04-19
 */
public interface PortalDataService extends SuperService<PortalDataEntity> {
    
    String getModelDataForm(PortalModPrimary primary) throws IllegalAccessException;
    
    void releaseModule(ReleaseModel releaseModel, String portalId) throws IllegalAccessException, WorkFlowException;
    
    void deleteAll(String portalId);
    
    /**
     * 创建或更新门户自定义信息
     */
    void createOrUpdate(PortalCustomPrimary primary, String formData) throws IllegalAccessException;
    
    /**
     * 创建或更新门户模板信息
     */
    void createOrUpdate(PortalModPrimary primary, String formData) throws IllegalAccessException;
    
    /**
     * 创建或更新门户发布信息
     */
    void createOrUpdate(PortalReleasePrimary primary, String formData) throws IllegalAccessException;
    
    /**
     * 获取门户显示信息
     *
     * @param menuId   菜单id
     * @param platform 平台：app/pc
     */
    PortalInfoAuthVO getDataFormView(String menuId, String platform);
    
    /**
     * 设置默认门户
     */
    void setCurrentDefault(SystemEntity systemEntity, UserEntity userEntity, String platform, String portalId);
    
    /**
     * 获取当前系统默认门户
     *
     */
    String getCurrentDefault(List<String> authPortalIds, String systemId, String userId, String platform);
    
    List<PortalListVO> selectorMenu();
}
