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
package com.kingcmaioa.service.impl;

import com.kingcmaioa.base.service.SuperServiceImpl;
import com.kingcmaioa.entity.PromptEntity;
import com.kingcmaioa.mapper.PromptMapper;
import com.kingcmaioa.model.prompt.PromptPage;
import com.kingcmaioa.service.PromptService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 *
 * 提示词库
 *
 */
@Service
public class PromptServiceImpl extends SuperServiceImpl<PromptMapper, PromptEntity> implements PromptService {
    
    @Override
    public List<PromptEntity> getList(PromptPage page) {
        return this.baseMapper.getList(page);
    }
    
    @Override
    public PromptEntity getInfo(String id) {
        return this.baseMapper.getInfo(id);
    }
    
    @Override
    public void create(PromptEntity entity) {
        this.baseMapper.create(entity);
    }
    
    @Override
    public boolean isExistByFullName(String fullName, String id) {
        return this.baseMapper.isExistByFullName(fullName, id);
    }
    
    @Override
    public void update(String id, PromptEntity entity) {
        this.baseMapper.update(id, entity);
    }
    
    @Override
    public void delete(String id) {
        this.baseMapper.delete(id);
    }
}
