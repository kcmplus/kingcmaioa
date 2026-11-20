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

import com.kingcmaioa.base.entity.ModuleEntity;
import com.kingcmaioa.base.model.module.MenuSelectByUseNumVo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface ModuleUseNumService {
    
    /**
     * 新增，更新用户访问数据
     *
     */
    Boolean insertOrUpdateUseNum(String moduleId);
    
    /**
     * 删除常用功能
     *
     * @param moduleId 功能id
     */
    void deleteUseNum(String moduleId);
    
    /**
     * 获取常用功能
     *
     * @return 返回数据
     */
    List<MenuSelectByUseNumVo> getMenuUseNum(Integer type, List<String> authMenuList, List<ModuleEntity> allMenu);
}
