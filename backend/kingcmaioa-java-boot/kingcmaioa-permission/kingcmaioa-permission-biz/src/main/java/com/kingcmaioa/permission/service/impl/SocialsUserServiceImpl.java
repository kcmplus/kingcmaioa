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
package com.kingcmaioa.permission.service.impl;

import com.kingcmaioa.base.service.SuperServiceImpl;
import com.kingcmaioa.permission.entity.SocialsUserEntity;
import com.kingcmaioa.permission.mapper.SocialsUserMapper;
import com.kingcmaioa.permission.service.SocialsUserService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 流程设计
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.4.2
 * @copyright 高玥贸易有限公司
 * @date 2024/7/14 9:33:16
 */
@Service
public class SocialsUserServiceImpl extends SuperServiceImpl<SocialsUserMapper, SocialsUserEntity>
        implements SocialsUserService {
    
    @Override
    public List<SocialsUserEntity> getListByUserId(String userId) {
        return this.baseMapper.getListByUserId(userId);
    }
    
    @Override
    public List<SocialsUserEntity> getUserIfnoBySocialIdAndType(String socialId, String socialType) {
        return this.baseMapper.getUserIfnoBySocialIdAndType(socialId, socialType);
    }
    
    @Override
    public List<SocialsUserEntity> getListByUserIdAndSource(String userId, String socialType) {
        return this.baseMapper.getListByUserIdAndSource(userId, socialType);
    }
    
    @Override
    public SocialsUserEntity getInfoBySocialId(String socialId, String socialType) {
        return this.baseMapper.getInfoBySocialId(socialId, socialType);
    }
    
}
