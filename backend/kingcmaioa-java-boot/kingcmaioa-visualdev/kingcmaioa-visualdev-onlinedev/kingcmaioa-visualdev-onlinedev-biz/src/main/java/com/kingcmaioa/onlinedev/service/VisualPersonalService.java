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
package com.kingcmaioa.onlinedev.service;

import com.kingcmaioa.base.service.SuperService;
import com.kingcmaioa.onlinedev.entity.VisualPersonalEntity;
import com.kingcmaioa.onlinedev.model.DataInfoVO;
import com.kingcmaioa.onlinedev.model.personal.VisualPersonalInfo;
import com.kingcmaioa.onlinedev.model.personal.VisualPersonalVo;

import java.util.List;

/**
 * 列表个性视图 服务
 *
 * @author KINGCMAIOA开发平台组
 * @version v5.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024/11/5 16:50:00
 */
public interface VisualPersonalService extends SuperService<VisualPersonalEntity> {
    
    /**
     * 查询个性视图列表
     *
     */
    List<VisualPersonalEntity> getList(String menuId);
    
    /**
     * 查询个性视图列表
     *
     */
    List<VisualPersonalVo> getListVo(String menuId);
    
    /**
     * 查询个性视图详情
     *
     */
    VisualPersonalInfo getInfo(String id);
    
    /**
     * 重名检测 同菜单下不能同名
     *
     */
    boolean isExistByFullName(String fullName, String id, String menuId);
    
    /**
     * 页面初始化获取个性化配置
     *
     */
    void setDataInfoVO(String menuId, DataInfoVO dataInfoVO);
}
