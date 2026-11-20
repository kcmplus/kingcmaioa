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

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.github.yulichang.toolkit.JoinWrappers;
import com.github.yulichang.wrapper.MPJLambdaWrapper;
import com.kingcmaioa.base.entity.SystemEntity;
import com.kingcmaioa.base.entity.SystemShareEntity;
import com.kingcmaioa.base.entity.VisualdevReleaseEntity;
import com.kingcmaioa.base.mapper.SystemShareMapper;
import com.kingcmaioa.base.model.share.SystemShareVo;
import com.kingcmaioa.base.service.SuperServiceImpl;
import com.kingcmaioa.base.service.SystemService;
import com.kingcmaioa.base.service.SystemShareService;
import com.kingcmaioa.base.service.VisualdevReleaseService;
import com.kingcmaioa.util.RandomUtil;
import com.kingcmaioa.util.context.RequestContext;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 跨应用数据mapper
 *
 * @author KINGCMAIOA开发平台组
 * @version v6.1.0
 * @copyright 高玥贸易有限公司
 * @date 2025/7/30 16:22:57
 */
@Service
@RequiredArgsConstructor
public class SystemShareServiceImpl extends SuperServiceImpl<SystemShareMapper, SystemShareEntity>
        implements SystemShareService {
    
    private final SystemService systemService;
    
    private final VisualdevReleaseService visualdevReleaseService;
    
    @Override
    public List<SystemShareEntity> getList() {
        SystemEntity sysInfo = systemService.getInfoByEnCode(RequestContext.getAppCode());
        QueryWrapper<SystemShareEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SystemShareEntity::getSystemId, sysInfo.getId());
        return this.list(queryWrapper);
    }
    
    @Override
    public void save(List<String> ids) {
        SystemEntity sysInfo = systemService.getInfoByEnCode(RequestContext.getAppCode());
        List<SystemShareEntity> list = this.getList();
        for (SystemShareEntity item : list) {
            this.removeById(item);
        }
        if (!ids.isEmpty()) {
            List<VisualdevReleaseEntity> vsList = visualdevReleaseService.selectByIds(ids,
                    VisualdevReleaseEntity::getId, VisualdevReleaseEntity::getSystemId);
            for (VisualdevReleaseEntity item : vsList) {
                SystemShareEntity entity = new SystemShareEntity();
                entity.setId(RandomUtil.uuId());
                entity.setSystemId(sysInfo.getId());
                entity.setObjectId(item.getId());
                entity.setSourceId(item.getSystemId());
                this.save(entity);
            }
        }
    }
    
    @Override
    public List<SystemShareVo> selectedList(List<String> ids) {
        List<SystemEntity> sysList = systemService.getList();
        Map<String, String> sysMap = sysList.stream()
                .collect(Collectors.toMap(SystemEntity::getId, SystemEntity::getFullName));
        List<VisualdevReleaseEntity> vsList = visualdevReleaseService.selectByIds(ids);
        List<SystemShareVo> voList = new ArrayList<>();
        for (VisualdevReleaseEntity item : vsList) {
            SystemShareVo vo = new SystemShareVo();
            vo.setId(item.getId());
            vo.setObjectId(item.getId());
            vo.setShowName(sysMap.get(item.getSystemId()) + "/" + item.getFullName());
            voList.add(vo);
        }
        return voList;
    }
    
    @Override
    public List<SystemShareVo> selector() {
        SystemEntity sysInfo = systemService.getInfoByEnCode(RequestContext.getAppCode());
        MPJLambdaWrapper<SystemShareEntity> queryWrapper = JoinWrappers.lambda(SystemShareEntity.class);
        queryWrapper.leftJoin(SystemEntity.class, SystemEntity::getId, SystemShareEntity::getSourceId);
        queryWrapper.leftJoin(VisualdevReleaseEntity.class, VisualdevReleaseEntity::getId,
                SystemShareEntity::getObjectId);
        queryWrapper.selectAs(SystemShareEntity::getId, SystemShareVo::getId);
        //应用名称
        queryWrapper.selectAs(SystemShareEntity::getSourceId, SystemShareVo::getSourceId);
        queryWrapper.selectAs(SystemEntity::getFullName, SystemShareVo::getSourceName);
        //功能名称
        queryWrapper.selectAs(SystemShareEntity::getObjectId, SystemShareVo::getObjectId);
        queryWrapper.selectAs(VisualdevReleaseEntity::getFullName, SystemShareVo::getObjectName);
        //条件
        queryWrapper.eq(SystemShareEntity::getSystemId, sysInfo.getId());
        List<SystemShareVo> voList = this.selectJoinList(SystemShareVo.class, queryWrapper);
        voList.stream().forEach(t -> t.setShowName(t.getSourceName() + "/" + t.getObjectName()));
        return voList;
    }
}
