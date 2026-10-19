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
import com.kingcmaioa.constant.CodeConst;
import com.kingcmaioa.permission.entity.GroupEntity;
import com.kingcmaioa.permission.mapper.GroupMapper;
import com.kingcmaioa.permission.model.usergroup.GroupPagination;
import com.kingcmaioa.permission.service.CodeNumService;
import com.kingcmaioa.permission.service.GroupService;
import com.kingcmaioa.util.StringUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

/**
 * 分组管理业务类实现类
 *
 * @author ：KINGCMAIOA开发平台组
 * @version: V3.1.0
 * @copyright 高玥贸易有限公司
 * @date ：2022/3/10 18:00
 */
@Service
@RequiredArgsConstructor
public class GroupServiceImpl extends SuperServiceImpl<GroupMapper, GroupEntity> implements GroupService {
    
    private final CodeNumService codeNumService;
    
    @Override
    public List<GroupEntity> getList(GroupPagination pagination) {
        return this.baseMapper.getList(pagination);
    }
    
    @Override
    public List<GroupEntity> list() {
        return this.baseMapper.list();
    }
    
    @Override
    public Map<String, Object> getGroupMap() {
        return this.baseMapper.getGroupMap();
    }
    
    @Override
    public Map<String, Object> getGroupEncodeMap() {
        return this.baseMapper.getGroupEncodeMap(false);
    }
    
    @Override
    public Map<String, Object> getGroupEncodeMap(boolean enabledMark) {
        return this.baseMapper.getGroupEncodeMap(enabledMark);
    }
    
    @Override
    public GroupEntity getInfo(String id) {
        return this.baseMapper.getInfo(id);
    }
    
    @Override
    public GroupEntity getInfo(String fullName, String enCode) {
        return this.baseMapper.getInfo(fullName, enCode);
    }
    
    @Override
    public void crete(GroupEntity entity) {
        if (StringUtil.isEmpty(entity.getEnCode())) {
            entity.setEnCode(codeNumService.getCodeFunction(() -> codeNumService.getCodeOnce(CodeConst.YHZ),
                    code -> this.isExistByEnCode(code, null)));
        }
        this.baseMapper.crete(entity);
    }
    
    @Override
    public Boolean update(String id, GroupEntity entity) {
        if (StringUtil.isEmpty(entity.getEnCode())) {
            entity.setEnCode(codeNumService.getCodeFunction(() -> codeNumService.getCodeOnce(CodeConst.YHZ),
                    code -> this.isExistByEnCode(code, id)));
        }
        return this.baseMapper.update(id, entity);
    }
    
    @Override
    public void delete(GroupEntity entity) {
        this.baseMapper.delete(entity);
    }
    
    @Override
    public Boolean isExistByFullName(String fullName, String id) {
        return this.baseMapper.isExistByFullName(fullName, id);
    }
    
    @Override
    public Boolean isExistByEnCode(String enCode, String id) {
        return this.baseMapper.isExistByEnCode(enCode, id);
    }
    
    @Override
    public List<GroupEntity> getListByIds(List<String> idList) {
        return this.baseMapper.getListByIds(idList, true);
    }
    
    @Override
    public List<GroupEntity> getListByIds(List<String> idList, Boolean filterEnabledMark) {
        return this.baseMapper.getListByIds(idList, filterEnabledMark);
    }
    
}
