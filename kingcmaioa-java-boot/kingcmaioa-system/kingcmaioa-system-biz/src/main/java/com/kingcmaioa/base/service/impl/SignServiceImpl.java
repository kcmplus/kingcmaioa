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
package com.kingcmaioa.base.service.impl;

import com.kingcmaioa.base.mapper.SignMapper;
import com.kingcmaioa.base.service.SignService;
import com.kingcmaioa.base.service.SuperServiceImpl;
import com.kingcmaioa.permission.entity.SignEntity;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 个人签名
 *
 * @author KINGCMAIOA开发平台组
 * @copyright 高玥贸易有限公司
 * @date 2023/09/28
 */
@Service
public class SignServiceImpl extends SuperServiceImpl<SignMapper, SignEntity> implements SignService {
    
    @Override
    public List<SignEntity> getList() {
        return this.baseMapper.getList();
    }
    
    @Override
    public boolean create(SignEntity entity) {
        return this.baseMapper.create(entity);
    }
    
    @Override
    public boolean delete(String id) {
        return this.removeById(id);
    }
    
    @Override
    public boolean updateDefault(String id) {
        return this.baseMapper.updateDefault(id);
    }
    
    @Override
    public SignEntity getDefaultByUserId(String id) {
        return this.baseMapper.getDefaultByUserId(id);
    }
}
