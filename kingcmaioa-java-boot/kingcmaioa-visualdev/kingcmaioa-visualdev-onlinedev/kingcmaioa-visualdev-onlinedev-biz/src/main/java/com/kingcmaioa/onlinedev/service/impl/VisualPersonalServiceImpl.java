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
package com.kingcmaioa.onlinedev.service.impl;

import com.kingcmaioa.base.service.SuperServiceImpl;
import com.kingcmaioa.onlinedev.entity.VisualPersonalEntity;
import com.kingcmaioa.onlinedev.mapper.VisualPersonalMapper;
import com.kingcmaioa.onlinedev.model.DataInfoVO;
import com.kingcmaioa.onlinedev.model.personal.VisualPersonalInfo;
import com.kingcmaioa.onlinedev.model.personal.VisualPersonalVo;
import com.kingcmaioa.onlinedev.service.VisualPersonalService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 个性化列表视图服务实现
 *
 * @author KINGCMAIOA开发平台组
 * @version v5.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024/8/27 18:24:42
 */
@Service
public class VisualPersonalServiceImpl extends SuperServiceImpl<VisualPersonalMapper, VisualPersonalEntity>
        implements VisualPersonalService {
    
    @Override
    public List<VisualPersonalEntity> getList(String menuId) {
        return this.baseMapper.getList(menuId);
    }
    
    @Override
    public List<VisualPersonalVo> getListVo(String menuId) {
        return this.baseMapper.getListVo(menuId);
    }
    
    @Override
    public VisualPersonalInfo getInfo(String id) {
        return this.baseMapper.getInfo(id);
    }
    
    @Override
    public boolean isExistByFullName(String fullName, String id, String menuId) {
        return this.baseMapper.isExistByFullName(fullName, id, menuId);
    }
    
    @Override
    public void setDataInfoVO(String menuId, DataInfoVO dataInfoVO) {
        this.baseMapper.setDataInfoVO(menuId, dataInfoVO);
    }
}
