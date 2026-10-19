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
package com.kingcmaioa.base.service;

import com.kingcmaioa.base.Page;
import com.kingcmaioa.base.Pagination;
import com.kingcmaioa.base.entity.ModuleDataEntity;
import com.kingcmaioa.base.model.module.ModuleModel;
import com.kingcmaioa.model.login.AllMenuSelectVO;

import java.util.List;

/**
 * @author ：KINGCMAIOA开发平台组
 * @version: V3.1.0
 * @copyright 高玥贸易有限公司
 * @date ：2024/5/6 上午10:48
 */
public interface ModuleDataService extends SuperService<ModuleDataEntity> {
    
    /**
     * 列表
     *
     */
    List<ModuleDataEntity> getList(String category, Page page);
    
    /**
     * 创建
     */
    void create(String moduleId);
    
    /**
     * 信息
     *
     * @param objectId 对象主键
     */
    ModuleDataEntity getInfo(String objectId);
    
    /**
     * 验证名称
     *
     * @param objectId 对象主键
     */
    boolean isExistByObjectId(String objectId);
    
    /**
     * 删除
     *
     * @param entity 实体对象
     */
    void delete(ModuleDataEntity entity);
    
    /**
     * 删除
     */
    void delete(String objectId);
    
    /**
     * app菜单
     *
     */
    List<AllMenuSelectVO> getDataList(Page page);
    
    /**
     * app常用菜单详情
     *
     */
    List<AllMenuSelectVO> getAppDataList(Pagination pagination);
    
    /**
     * 获取全部收藏菜单
     *
     */
    List<ModuleModel> getFavoritesList(List<ModuleModel> moduleList);
}
