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
package com.kingcmaioa.flowable.service.impl;

import com.kingcmaioa.base.service.SuperServiceImpl;
import com.kingcmaioa.flowable.entity.RevokeEntity;
import com.kingcmaioa.flowable.mapper.RevokeMapper;
import com.kingcmaioa.flowable.service.RevokeService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 类的描述
 *
 * @author KINGCMAIOAKINGCMAIOA开发组
 * @version 5.0.x
 * @since 2024/8/24 13:40
 */
@Service
public class RevokeServiceImpl extends SuperServiceImpl<RevokeMapper, RevokeEntity> implements RevokeService {
    
    @Override
    public RevokeEntity getRevokeTask(String revokeTaskId) {
        return this.baseMapper.getRevokeTask(revokeTaskId);
    }
    
    @Override
    public Boolean checkExist(String taskId) {
        return this.baseMapper.checkExist(taskId);
    }
    
    @Override
    public void deleteRevoke(String revokeTaskId) {
        this.baseMapper.deleteRevoke(revokeTaskId);
    }
    
    @Override
    public List<String> getByTaskId(List<String> ids) {
        return this.baseMapper.getByTaskId(ids);
    }
    
}
