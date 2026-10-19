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

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.dynamic.datasource.annotation.DSTransactional;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.toolkit.SqlHelper;
import com.kingcmaioa.base.UserInfo;
import com.kingcmaioa.base.entity.ModuleEntity;
import com.kingcmaioa.base.entity.SystemEntity;
import com.kingcmaioa.base.mapper.ModuleMapper;
import com.kingcmaioa.base.mapper.SystemMapper;
import com.kingcmaioa.base.model.AppAuthorizationModel;
import com.kingcmaioa.base.model.base.SystemPageVO;
import com.kingcmaioa.base.service.SuperServiceImpl;
import com.kingcmaioa.base.service.SystemService;
import com.kingcmaioa.constant.CodeConst;
import com.kingcmaioa.constant.KingcmaioaConst;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.constant.MsgSysParam;
import com.kingcmaioa.constant.PermissionConst;
import com.kingcmaioa.exception.DataException;
import com.kingcmaioa.message.enums.MsgConfigCodeEnum;
import com.kingcmaioa.message.model.SentMessageForm;
import com.kingcmaioa.message.service.SendMsgService;
import com.kingcmaioa.permission.entity.RoleEntity;
import com.kingcmaioa.permission.entity.UserEntity;
import com.kingcmaioa.permission.model.user.WorkHandoverModel;
import com.kingcmaioa.permission.service.CodeNumService;
import com.kingcmaioa.permission.service.RoleService;
import com.kingcmaioa.permission.service.UserService;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.RandomUtil;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.UserProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

/**
 * 系统
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2023/09/27
 */
@Service
@RequiredArgsConstructor
public class SystemServiceImpl extends SuperServiceImpl<SystemMapper, SystemEntity> implements SystemService {
    
    private final CodeNumService codeNumService;
    
    private final RoleService roleApi;
    
    private final UserService userApi;
    
    private final ModuleMapper moduleMapper;
    
    private final SendMsgService sendMsgApi;
    
    @Override
    public List<SystemEntity> getList() {
        return this.baseMapper.getList();
    }
    
    @Override
    public List<SystemEntity> getList(String keyword, boolean verifyAuth, boolean filterMain) {
        SystemPageVO pageVO = new SystemPageVO();
        pageVO.setKeyword(keyword);
        if (!verifyAuth) {
            pageVO.setType(null);
        } else {
            pageVO.setType(1);
        }
        pageVO.setFilterMain(filterMain);
        return this.baseMapper.getList(pageVO);
    }
    
    @Override
    public List<SystemEntity> getList(SystemPageVO pageVO) {
        return this.baseMapper.getList(pageVO);
    }
    
    @Override
    public List<SystemEntity> getListByIdsKey(List<String> ids, String keyword, String tagId) {
        return this.baseMapper.getListByIdsKey(ids, keyword, tagId);
    }
    
    @Override
    public SystemEntity getInfo(String id) {
        return this.baseMapper.getInfo(id);
    }
    
    @Override
    public Boolean isExistFullName(String id, String fullName) {
        return this.baseMapper.isExistFullName(id, fullName);
    }
    
    @Override
    public Boolean isExistEnCode(String id, String enCode) {
        return this.baseMapper.isExistEnCode(id, enCode);
    }
    
    @Override
    @DSTransactional
    public Boolean create(SystemEntity entity) {
        setAutoEnCode(entity);
        this.baseMapper.create(entity);
        //创建审批中心菜单
        this.createWorkMenu(entity.getId());
        return true;
    }
    
    private void createWorkMenu(String systemId) {
        SystemEntity workFlowSys = this.baseMapper.getInfoByEnCode(KingcmaioaConst.WORK_FLOW_CODE);
        QueryWrapper<ModuleEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().in(ModuleEntity::getEnCode, KingcmaioaConst.MODULE_CODE);
        queryWrapper.lambda().eq(ModuleEntity::getSystemId, workFlowSys.getId());
        List<ModuleEntity> list = moduleMapper.selectList(queryWrapper);
        String parentId;
        //审批中心 目录id
        String workId = RandomUtil.uuId();
        for (ModuleEntity item : list) {
            String id = RandomUtil.uuId();
            ModuleEntity moduleEntity = BeanUtil.copyProperties(item, ModuleEntity.class);
            if (KingcmaioaConst.WORK_FLOW_CODE.equals(moduleEntity.getEnCode())) {
                parentId = "-1";
                id = workId;
                moduleEntity.setSortCode(0L);
            } else {
                parentId = workId;
            }
            moduleEntity.setId(id);
            moduleEntity.setSystemId(systemId);
            moduleEntity.setParentId(parentId);
            moduleMapper.insert(moduleEntity);
        }
        String appParentId;
        //APP审批中心 目录id
        String appWorkId = RandomUtil.uuId();
        for (ModuleEntity item : list) {
            if (KingcmaioaConst.WORK_FLOWQUICKLAUNCH.equalsIgnoreCase(item.getEnCode())) {
                continue;
            }
            String appId = RandomUtil.uuId();
            ModuleEntity moduleEntity = BeanUtil.copyProperties(item, ModuleEntity.class);
            if (KingcmaioaConst.WORK_FLOW_CODE.equals(moduleEntity.getEnCode())) {
                appParentId = "-1";
                appId = appWorkId;
                moduleEntity.setSortCode(0L);
            } else {
                appParentId = appWorkId;
            }
            moduleEntity.setId(appId);
            moduleEntity.setCategory(KingcmaioaConst.APP);
            moduleEntity.setSystemId(systemId);
            moduleEntity.setParentId(appParentId);
            moduleMapper.insert(moduleEntity);
        }
    }
    
    @Override
    @DSTransactional
    public Boolean update(String id, SystemEntity entity) {
        entity.setId(id);
        setAutoEnCode(entity);
        return this.baseMapper.update(id, entity);
    }
    
    @Override
    @DSTransactional
    public Boolean delete(String id) {
        moduleMapper.deleteBySystemId(id);
        return this.removeById(id);
    }
    
    @Override
    public List<SystemEntity> getListByIds(List<String> list, List<String> moduleAuthorize) {
        return this.baseMapper.getListByIds(list, moduleAuthorize);
    }
    
    @Override
    public List<SystemEntity> getListByIds(List<String> list, List<String> moduleAuthorize, int type) {
        return this.baseMapper.getListByIds(list, moduleAuthorize, type);
    }
    
    @Override
    public SystemEntity getInfoByEnCode(String enCode) {
        return this.baseMapper.getInfoByEnCode(enCode);
    }
    
    @Override
    public List<SystemEntity> findSystemAdmin(List<String> moduleAuthorize) {
        return this.baseMapper.findSystemAdmin(moduleAuthorize);
    }
    
    @Override
    public boolean saveSystemAuthorizion(AppAuthorizationModel model) {
        SystemEntity info = this.getInfo(model.getSystemId());
        String newAuth;
        List<String> devUsers = model.getDevUsers() == null ? Collections.emptyList() : model.getDevUsers();
        if (model.getIsAllDevUser() == 1) {
            newAuth = PermissionConst.ALL_DEV_USER;
            devUsers = roleApi.getUserByRoleCode(PermissionConst.DEVELOPER_CODE);
        } else {
            newAuth = String.join(",", devUsers);
        }
        boolean b = true;
        if (!Objects.equals(info.getAuthorizeId(), newAuth)) {
            info.setAuthorizeId(newAuth);
            b = SqlHelper.retBool(this.baseMapper.updateById(info));
            if (!devUsers.isEmpty()) {
                sendMsg(info, devUsers, MsgConfigCodeEnum.APP_DEV.get());
            }
        }
        return b;
    }
    
    @Override
    public List<SystemEntity> getAuthListByUser(String userId, Boolean isStand) {
        UserEntity user = userApi.getInfo(userId);
        List<RoleEntity> userRoles = roleApi.getUserRoles(userId);
        boolean isDevRole = userRoles.stream().anyMatch(t -> PermissionConst.DEVELOPER_CODE.equals(t.getEnCode()));
        if (Boolean.TRUE.equals(isStand)) {
            isDevRole = UserProvider.getUser().getIsDevRole();
        }
        boolean isAdmin = Objects.equals(user.getIsAdministrator(), 1);
        
        QueryWrapper<SystemEntity> queryWrapper = new QueryWrapper<>();
        //开发人员才有编辑权限
        if (isDevRole || isAdmin) {
            //判断权限列表
            if (!isAdmin) {
                queryWrapper.lambda().eq(SystemEntity::getUserId, userId).or();
                queryWrapper.lambda().like(SystemEntity::getAuthorizeId, userId).or();
                queryWrapper.lambda().eq(SystemEntity::getAuthorizeId, PermissionConst.ALL_DEV_USER);
            }
        } else {
            queryWrapper.lambda().eq(SystemEntity::getUserId, userId);
        }
        return list(queryWrapper);
    }
    
    @Override
    public void workHandover(WorkHandoverModel workHandoverModel) {
        this.baseMapper.workHandover(workHandoverModel);
    }
    
    @Override
    public void changeSystemAuthorizion(AppAuthorizationModel model) {
        SystemEntity info = this.getInfo(model.getSystemId());
        this.baseMapper.changeSystemAuthorizion(model);
        sendMsg(info, Collections.singletonList(model.getCreateUserId()), MsgConfigCodeEnum.APP_CREATE.get());
    }
    
    @Override
    public List<SystemEntity> getListByCreUser(String userId) {
        return this.baseMapper.getListByCreUser(userId);
    }
    
    @Override
    public void setAutoEnCode(SystemEntity entity) {
        if (StringUtil.isEmpty(entity.getEnCode())) {
            entity.setEnCode(codeNumService.getCodeFunction(() -> codeNumService.getCodeOnce(CodeConst.YY),
                    code -> this.isExistEnCode(entity.getId(), code)));
        }
    }
    
    @Override
    public void importCopy(SystemEntity entity, boolean isImport) {
        if (Boolean.TRUE.equals(isExistFullName(entity.getId(), entity.getFullName()))) {
            String copyNum = UUID.randomUUID().toString().substring(0, 5);
            String fullName = entity.getFullName() + ".副本" + copyNum;
            if (fullName.length() > 50) {
                throw new DataException(MsgCode.PRI006.get());
            }
            entity.setFullName(fullName);
        }
        entity.setEnCode(null);
        entity.setAppPortalId(null);
        entity.setPortalId(null);
        entity.setLastModifyTime(null);
        entity.setLastModifyUserId(null);
        if (isImport && !PermissionConst.ALL_DEV_USER.equals(entity.getAuthorizeId())) {
            entity.setAuthorizeId(null);
        }
        this.create(entity);
    }
    
    @Override
    public List<SystemEntity> getMainList() {
        return this.baseMapper.getMainList();
    }
    
    // 消息发送
    private void sendMsg(SystemEntity appEnt, List<String> userIdList, String msgCode) {
        UserInfo userInfo = UserProvider.getUser();
        Map<String, Object> map = new HashMap<>();
        map.put(MsgSysParam.APPNAME, appEnt.getFullName());
        map.put(MsgSysParam.CREATOR, userInfo.getUserName());
        SentMessageForm sentMessageForm = new SentMessageForm(msgCode, userInfo, userIdList);
        sentMessageForm.setParameterMap(map);
        Map<String, String> content = new HashMap<>();
        content.put("appCode", appEnt.getEnCode());
        sentMessageForm.setContent(JsonUtil.getObjectToString(content));
        sendMsgApi.sendMessage(sentMessageForm);
    }
}
