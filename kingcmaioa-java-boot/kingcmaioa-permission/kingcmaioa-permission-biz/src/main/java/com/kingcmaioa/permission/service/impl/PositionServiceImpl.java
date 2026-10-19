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

import cn.hutool.core.collection.CollUtil;
import com.baomidou.dynamic.datasource.annotation.DSTransactional;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.google.common.collect.ImmutableList;
import com.kingcmaioa.base.Pagination;
import com.kingcmaioa.base.service.SuperServiceImpl;
import com.kingcmaioa.base.service.SysconfigService;
import com.kingcmaioa.constant.CodeConst;
import com.kingcmaioa.constant.PermissionConst;
import com.kingcmaioa.emnus.SysParamEnum;
import com.kingcmaioa.model.BaseSystemInfo;
import com.kingcmaioa.permission.entity.OrganizeEntity;
import com.kingcmaioa.permission.entity.PositionEntity;
import com.kingcmaioa.permission.entity.UserRelationEntity;
import com.kingcmaioa.permission.mapper.AuthorizeMapper;
import com.kingcmaioa.permission.mapper.OrganizeMapper;
import com.kingcmaioa.permission.mapper.PositionMapper;
import com.kingcmaioa.permission.mapper.RoleRelationMapper;
import com.kingcmaioa.permission.mapper.UserRelationMapper;
import com.kingcmaioa.permission.model.permission.PermissionModel;
import com.kingcmaioa.permission.model.position.PosConModel;
import com.kingcmaioa.permission.model.position.PositionListVO;
import com.kingcmaioa.permission.model.position.PositionPagination;
import com.kingcmaioa.permission.service.CodeNumService;
import com.kingcmaioa.permission.service.PositionService;
import com.kingcmaioa.util.CacheKeyUtil;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.RedisUtil;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.TenantHolder;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.StringJoiner;
import java.util.stream.Collectors;

/**
 * 岗位信息
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024-09-26 上午9:18
 */
@Service
@RequiredArgsConstructor
public class PositionServiceImpl extends SuperServiceImpl<PositionMapper, PositionEntity> implements PositionService {
    
    private final RedisUtil redisUtil;
    
    private final SysconfigService sysconfigApi;
    
    private final CodeNumService codeNumService;
    
    private final AuthorizeMapper authorizeMapper;
    
    private final UserRelationMapper userRelationMapper;
    
    private final RoleRelationMapper roleRelationMapper;
    
    private final OrganizeMapper organizeMapper;
    
    @Override
    public List<PositionEntity> getList(PositionPagination pagination) {
        return this.getBaseMapper().getList(pagination);
    }
    
    @Override
    public List<PositionEntity> getList(boolean filterEnabledMark) {
        return this.baseMapper.getList(filterEnabledMark);
    }
    
    @Override
    public boolean isExistByFullName(PositionEntity entity, boolean isFilter) {
        return this.getBaseMapper().isExistByFullName(entity, isFilter);
    }
    
    @Override
    public Boolean isExistByEnCode(String enCode, String id) {
        return this.getBaseMapper().isExistByEnCode(enCode, id);
    }
    
    @Override
    public void create(PositionEntity entity) {
        if (StringUtil.isEmpty(entity.getEnCode())) {
            entity.setEnCode(codeNumService.getCodeFunction(() -> codeNumService.getCodeOnce(CodeConst.GW),
                    code -> this.isExistByEnCode(code, null)));
        }
        this.baseMapper.create(entity);
        redisUtil.del(CacheKeyUtil.getPositionList());
        redisUtil.del(TenantHolder.getDatasourceId() + CacheKeyUtil.SYS_POS);
    }
    
    @Override
    public boolean update(String id, PositionEntity entity) {
        if (StringUtil.isEmpty(entity.getEnCode())) {
            entity.setEnCode(codeNumService.getCodeFunction(() -> codeNumService.getCodeOnce(CodeConst.GW),
                    code -> this.isExistByEnCode(code, id)));
        }
        if (Objects.equals(entity.getIsCondition(), 0)) {
            entity.setConditionJson("");
        }
        redisUtil.del(CacheKeyUtil.getPositionList());
        redisUtil.del(TenantHolder.getDatasourceId() + CacheKeyUtil.SYS_POS);
        return this.baseMapper.update(id, entity);
    }
    
    @Override
    public PositionEntity getInfo(String id) {
        return this.baseMapper.selectById(id);
    }
    
    @Override
    @DSTransactional
    public void delete(PositionEntity entity) {
        this.removeById(entity.getId());
        userRelationMapper.deleteAllByObjId(entity.getId());
        authorizeMapper.deleteByObjIds(Collections.singletonList(entity.getId()));
        roleRelationMapper.deleteAllByObjId(Collections.singletonList(entity.getId()));
        redisUtil.del(CacheKeyUtil.getPositionList());
        redisUtil.del(TenantHolder.getDatasourceId() + CacheKeyUtil.SYS_POS);
    }
    
    @Override
    public void deleteByOrgId(String orgId) {
        this.baseMapper.deleteByOrgId(orgId);
    }
    
    @Override
    public boolean checkLevel(PositionEntity entity) {
        BaseSystemInfo sysInfo = sysconfigApi.getSysInfo();
        Integer positionLevel = sysInfo.getPositionLevel();
        PositionEntity pEntity = this.getInfo(entity.getParentId());
        int thisLevel = 1;
        if (pEntity != null) {
            String[] parents = pEntity.getPositionIdTree().split(",");
            //创建修改不同判断
            if (StringUtil.isEmpty(entity.getId())) {
                thisLevel += parents.length;
            } else {
                int childMax = 1;
                List<PositionEntity> allChild = this.getAllChild(entity.getId());
                for (PositionEntity item : allChild) {
                    String[] trees = item.getPositionIdTree().split(entity.getId() + ",");
                    if (trees.length >= 2) {
                        String[] childs = trees[1].split(",");
                        int length = childs.length + 1;
                        if (length > childMax) {
                            childMax = length;
                        }
                    }
                }
                thisLevel = parents.length + childMax;
            }
        }
        return thisLevel > positionLevel;
    }
    
    @Override
    public List<PositionEntity> getParentList(String parentId) {
        return this.baseMapper.getParentList(parentId);
    }
    
    @Override
    public List<PositionEntity> getByParentId(String parentId) {
        return this.baseMapper.getByParentId(parentId);
    }
    
    @Override
    public List<PositionEntity> getListByOrgIds(List<String> orgIds) {
        return this.baseMapper.getListByOrgIds(orgIds);
    }
    
    @Override
    public List<PositionEntity> getListByOrgIdOneLevel(List<String> orgIds) {
        return this.baseMapper.getListByOrgIdOneLevel(orgIds);
    }
    
    @Override
    public List<PositionEntity> getAllChild(String id) {
        return this.baseMapper.getAllChild(id);
    }
    
    @Override
    public List<PositionEntity> getPosList(List<String> idList) {
        return this.baseMapper.getPosList(idList);
    }
    
    @Override
    public List<PositionEntity> getListByIds(List<String> idList) {
        return this.baseMapper.getListByIds(idList);
    }
    
    @Override
    public List<PositionEntity> getListByIds(Pagination pagination, List<String> idList) {
        return this.baseMapper.getListByIds(pagination, idList);
    }
    
    @Override
    public Map<String, String> getPosMap() {
        return this.baseMapper.getPosMap();
    }
    
    @Override
    public Map<String, String> getPosFullNameMap() {
        if (redisUtil.hasKey(CacheKeyUtil.getPositionList())) {
            return redisUtil.hmGet(CacheKeyUtil.getPositionList());
        } else {
            QueryWrapper<PositionEntity> queryWrapper = new QueryWrapper<>();
            queryWrapper.lambda()
                    .select(PositionEntity::getId, PositionEntity::getFullName, PositionEntity::getOrganizeId);
            List<PositionEntity> list = this.list(queryWrapper);
            Map<String, String> infoMap = new HashMap<>(list.size());
            Map<String, Object> allOrgTreeName = organizeMapper.getAllOrgsTreeName();
            for (PositionEntity t : list) {
                String fullName = t.getFullName();
                if (Objects.nonNull(allOrgTreeName.get(t.getOrganizeId()))) {
                    fullName = allOrgTreeName.get(t.getOrganizeId()) + "/" + t.getFullName();
                }
                infoMap.put(t.getId(), fullName);
            }
            redisUtil.hmSet(CacheKeyUtil.getPositionList(), infoMap);
            return infoMap;
        }
    }
    
    @Override
    public Map<String, Object> getPosEncodeAndName() {
        return getPosEncodeAndName(false);
    }
    
    @Override
    public Map<String, Object> getPosEncodeAndName(boolean enabledMark) {
        return this.baseMapper.getPosEncodeAndName(enabledMark);
    }
    
    @Override
    @DSTransactional
    public boolean first(String id) {
        return this.baseMapper.first(id);
    }
    
    @Override
    @DSTransactional
    public boolean next(String id) {
        return this.baseMapper.next(id);
    }
    
    @Override
    public List<PositionEntity> getPositionName(List<String> id, boolean filterEnabledMark) {
        return this.baseMapper.getPositionName(id, filterEnabledMark);
    }
    
    @Override
    public List<PositionEntity> getPositionName(List<String> id, String keyword) {
        return this.baseMapper.getPositionName(id, keyword);
    }
    
    @Override
    public List<PositionEntity> getListByOrganizeId(List<String> organizeIds, boolean enabledMark) {
        return this.baseMapper.getPositionName(organizeIds, enabledMark);
    }
    
    @Override
    public List<PositionEntity> getListByOrgIdAndUserId(String organizeId, String userId) {
        // 用户绑定的所有岗位
        List<String> positionIds = userRelationMapper.getListByUserIdAndObjType(userId, PermissionConst.POSITION)
                .stream()
                .map(UserRelationEntity::getObjectId)
                .collect(Collectors.toList());
        if (!positionIds.isEmpty()) {
            List<PositionEntity> positionEntities = this.listByIds(positionIds);
            return positionEntities.stream()
                    .filter(p -> p.getOrganizeId().equals(organizeId))
                    .collect(Collectors.toList());
        } else {
            return new ArrayList<>();
        }
    }
    
    @Override
    public List<PositionEntity> getListByFullName(String fullName, String enCode) {
        return this.baseMapper.getListByFullName(fullName, enCode);
    }
    
    @Override
    public List<PermissionModel> getListByOrganizeIds(List<String> organizeIds, boolean needCode, boolean enabledMark) {
        List<PermissionModel> permissionList = new LinkedList<>();
        for (String organizeId : organizeIds) {
            OrganizeEntity info = organizeMapper.getInfo(organizeId);
            if (info != null) {
                PermissionModel parentModel = new PermissionModel();
                List<PositionEntity> list = this.getListByOrganizeId(Collections.singletonList(organizeId),
                        enabledMark);
                list.forEach(t -> {
                    if (needCode) {
                        t.setFullName(t.getFullName() + "/" + t.getEnCode());
                    }
                });
                List<PermissionModel> positionModels = JsonUtil.getJsonToList(list, PermissionModel.class);
                parentModel.setChildren(ImmutableList.copyOf(positionModels));
                parentModel.setHasChildren(true);
                parentModel.setFullName(info.getFullName());
                parentModel.setId(info.getId());
                permissionList.add(parentModel);
            }
        }
        return permissionList;
    }
    
    @Override
    public List<PositionListVO> selectedList(List<String> idStrList) {
        if (CollUtil.isEmpty(idStrList)) {
            return Collections.emptyList();
        }
        List<String> idList = new ArrayList<>();
        
        for (String idStr : idStrList) {
            String[] split = idStr.split("--");
            idList.add(split[0]);
        }
        Map<String, Object> allOrgTreeName = organizeMapper.getAllOrgsTreeName();
        
        List<PositionEntity> listByIds = this.getListByIds(idList);
        List<PositionListVO> listVo = new ArrayList<>();
        for (String idStr : idStrList) {
            String[] split = idStr.split("--");
            String id = split[0];
            String type = split.length > 1 ? split[1] : "";
            SysParamEnum sysParamEnum = SysParamEnum.get(type);
            String suffix = sysParamEnum != null ? sysParamEnum.getSuffix() : "";
            PositionEntity positionEntity = listByIds.stream()
                    .filter(t -> t.getId().equals(id))
                    .findFirst()
                    .orElse(null);
            if (positionEntity != null) {
                PositionListVO vo = JsonUtil.getJsonToBean(positionEntity, PositionListVO.class);
                vo.setId(idStr);
                vo.setOrgNameTree(
                        allOrgTreeName.get(positionEntity.getOrganizeId()) + "/" + positionEntity.getFullName()
                                + suffix);
                listVo.add(vo);
            }
        }
        return listVo;
    }
    
    @Override
    public List<PositionEntity> positionCondition(List<String> idStrList) {
        return this.baseMapper.positionCondition(idStrList);
    }
    
    @Override
    public List<PositionEntity> getListByDutyUser(String userId) {
        return this.baseMapper.getListByDutyUser(userId);
    }
    
    @Override
    public List<PositionEntity> getListByParentIds(List<String> idList) {
        return this.baseMapper.getListByParentIds(idList);
    }
    
    @Override
    public void linkUpdate(String id, PosConModel posConModel) {
        this.baseMapper.linkUpdate(id, posConModel);
    }
    
    @Override
    public String getNameByIdStr(String idStr) {
        StringJoiner sj = new StringJoiner(",");
        if (StringUtil.isNotEmpty(idStr)) {
            try {
                List<String> ids = JsonUtil.getJsonToList(idStr, String.class);
                List<PositionEntity> listByIds = this.getListByIds(ids);
                for (PositionEntity item : listByIds) {
                    OrganizeEntity orgInfo = organizeMapper.getInfo(item.getOrganizeId());
                    sj.add(orgInfo.getOrgNameTree() + "/" + item.getFullName());
                }
            } catch (Exception e) {
                log.error(e.getMessage(), e);
            }
        }
        return sj.toString();
    }
    
    @Override
    public List<PositionEntity> getProgeny(List<String> idList, Integer enabledMark) {
        return this.baseMapper.getProgeny(idList, enabledMark);
    }
}
