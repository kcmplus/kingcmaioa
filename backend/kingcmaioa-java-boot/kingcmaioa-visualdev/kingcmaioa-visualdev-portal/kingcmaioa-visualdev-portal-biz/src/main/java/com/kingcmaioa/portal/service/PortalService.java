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

import com.kingcmaioa.base.model.VisualFunctionModel;
import com.kingcmaioa.base.model.base.SystemListVO;
import com.kingcmaioa.base.model.export.PortalExportDataVo;
import com.kingcmaioa.base.service.SuperService;
import com.kingcmaioa.portal.entity.PortalEntity;
import com.kingcmaioa.portal.model.PortalPagination;
import com.kingcmaioa.portal.model.PortalSelectModel;

import java.util.List;

/**
 * base_portal 版本： V3.0.0 版权： 高玥贸易有限公司 作者： 管理员/admin 日期： 2020-10-21 14:23:30
 */

public interface PortalService extends SuperService<PortalEntity> {
    
    PortalEntity getInfo(String id);
    
    /**
     * 是否重名(应用内判重)
     */
    boolean isExistByFullName(String fullName, String id, String systemId);
    
    /**
     * 是否重码
     */
    boolean isExistByEnCode(String encode, String id);
    
    /**
     * 设置自动生成编码
     *
     */
    void setAutoEnCode(PortalEntity entity);
    
    void create(PortalEntity entity);
    
    Boolean update(String id, PortalEntity entity);
    
    void delete(PortalEntity entity);
    
    List<PortalEntity> getList(PortalPagination pagination);
    
    List<PortalSelectModel> getModSelectList();
    
    /**
     * 获取门户模型集合
     *
     * @param pagination 分页信息
     * @return 模型集合
     */
    List<VisualFunctionModel> getModelList(PortalPagination pagination);
    
    /**
     * 获取可选系统列表
     *
     */
    List<SystemListVO> systemFilterList(String id, String category);
    
    /**
     * 获取发布信息
     *
     */
    VisualFunctionModel getReleaseInfo(String id);
    
    List<PortalExportDataVo> getExportList(String systemId);
    
    void deleteBySystemId(String systemId);
}
