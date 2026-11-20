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
package com.kingcmaioa.message.util;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.kingcmaioa.constant.PermissionConst;
import com.kingcmaioa.message.entity.SynThirdInfoEntity;
import com.kingcmaioa.message.mapper.SynThirdInfoMapper;
import com.kingcmaioa.permission.entity.PositionEntity;
import com.kingcmaioa.permission.entity.UserRelationEntity;
import com.kingcmaioa.permission.service.PositionService;
import com.kingcmaioa.permission.service.UserRelationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class SynThirdUtil {
    
    private final PositionService positionServiceApi;
    
    private final UserRelationService userRelationApi;
    
    private final SynThirdInfoMapper synThirdInfoMapper;
    
    public void syncUserRelation(String sysObjId, List<Long> deptIdList, String thirdType) {
        // 查询对应的中间表，获取到对应的本地组织列表
        QueryWrapper<SynThirdInfoEntity> wrapper = new QueryWrapper<>();
        wrapper.lambda().eq(SynThirdInfoEntity::getThirdType, Integer.valueOf(thirdType));
        wrapper.lambda().eq(SynThirdInfoEntity::getDataType, Integer.valueOf(SynThirdConsts.DATA_TYPE_ORG));
        List<SynThirdInfoEntity> synThirdInfoLists = synThirdInfoMapper.selectList(wrapper);
        //要添加的数据
        List<SynThirdInfoEntity> addEntities = synThirdInfoLists.stream()
                .filter(t -> deptIdList.contains(Long.parseLong(t.getThirdObjId())))
                .collect(Collectors.toList());
        List<String> addOrgIds = addEntities.stream().map(SynThirdInfoEntity::getSysObjId).collect(Collectors.toList());
        // 已经存在的数据
        List<String> collect = synThirdInfoLists.stream()
                .map(SynThirdInfoEntity::getSysObjId)
                .collect(Collectors.toList());
        List<UserRelationEntity> userRelationEntities = userRelationApi.getListByUserId(sysObjId,
                        PermissionConst.ORGANIZE)
                .stream()
                .filter(t -> collect.contains(t.getId()))
                .collect(Collectors.toList());
        
        List<PositionEntity> positionEntities = positionServiceApi.getList(true);
        //删除id集合
        userRelationApi.removeOrgRelation(userRelationEntities, sysObjId);
        
        //新增
        for (String string : addOrgIds) {
            UserRelationEntity userRelationEntity = new UserRelationEntity();
            
            userRelationEntity.setObjectType(PermissionConst.ORGANIZE);
            userRelationEntity.setUserId(sysObjId);
            userRelationEntity.setObjectId(string);
            
            List<PositionEntity> positionEntityList = positionEntities.stream()
                    .filter(t -> t.getOrganizeId().equals(string) && t.getDefaultMark().equals(1))
                    .collect(Collectors.toList());
            if (CollUtil.isNotEmpty(positionEntityList)) {
                UserRelationEntity positionUserRelation = new UserRelationEntity();
                positionUserRelation.setObjectType(PermissionConst.POSITION);
                positionUserRelation.setObjectId(positionEntityList.get(0).getId());
                positionUserRelation.setUserId(sysObjId);
                userRelationApi.save(positionUserRelation);
            }
            userRelationApi.save(userRelationEntity);
        }
    }
}
