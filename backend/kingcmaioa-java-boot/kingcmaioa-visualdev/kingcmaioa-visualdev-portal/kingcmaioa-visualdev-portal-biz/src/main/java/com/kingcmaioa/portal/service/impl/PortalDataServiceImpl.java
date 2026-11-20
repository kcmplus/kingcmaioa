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
package com.kingcmaioa.portal.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.alibaba.fastjson2.JSON;
import com.kingcmaioa.base.entity.ModuleEntity;
import com.kingcmaioa.base.entity.SystemEntity;
import com.kingcmaioa.base.model.module.ModuleModel;
import com.kingcmaioa.base.model.online.VisualMenuModel;
import com.kingcmaioa.base.service.ModuleService;
import com.kingcmaioa.base.service.SuperServiceImpl;
import com.kingcmaioa.base.service.SystemService;
import com.kingcmaioa.base.util.visualutil.PubulishUtil;
import com.kingcmaioa.constant.KingcmaioaConst;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.exception.DataException;
import com.kingcmaioa.exception.WorkFlowException;
import com.kingcmaioa.permission.entity.UserEntity;
import com.kingcmaioa.permission.model.authorize.AuthorizeVO;
import com.kingcmaioa.permission.service.AuthorizeService;
import com.kingcmaioa.permission.service.UserService;
import com.kingcmaioa.portal.entity.PortalDataEntity;
import com.kingcmaioa.portal.entity.PortalEntity;
import com.kingcmaioa.portal.mapper.PortalDataMapper;
import com.kingcmaioa.portal.mapper.PortalMapper;
import com.kingcmaioa.portal.model.PortalCustomPrimary;
import com.kingcmaioa.portal.model.PortalInfoAuthVO;
import com.kingcmaioa.portal.model.PortalListVO;
import com.kingcmaioa.portal.model.PortalModPrimary;
import com.kingcmaioa.portal.model.PortalReleasePrimary;
import com.kingcmaioa.portal.model.ReleaseModel;
import com.kingcmaioa.portal.service.PortalDataService;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.UserProvider;
import com.kingcmaioa.util.context.RequestContext;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * <p>
 * 服务实现类
 * </p>
 *
 * @author
 * @since 2023-04-19
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class PortalDataServiceImpl extends SuperServiceImpl<PortalDataMapper, PortalDataEntity>
        implements PortalDataService {
    
    private final UserService userApi;
    
    private final ModuleService moduleApi;
    
    private final SystemService systemApi;
    
    private final AuthorizeService authorizeApi;
    
    private final PubulishUtil pubulishUtil;
    
    private final PortalMapper portalMapper;
    
    @Override
    public String getModelDataForm(PortalModPrimary primary) throws IllegalAccessException {
        return this.baseMapper.getModelDataForm(primary);
    }
    
    @Override
    public void releaseModule(ReleaseModel releaseModel, String portalId)
            throws IllegalAccessException, WorkFlowException {
        PortalEntity info = portalMapper.getInfo(portalId);
        if (info != null) {
            VisualMenuModel visual = new VisualMenuModel();
            visual.setApp(releaseModel.getApp());
            visual.setPc(releaseModel.getPc());
            visual.setPcModuleParentId(releaseModel.getPcModuleParentId());
            visual.setAppModuleParentId(releaseModel.getAppModuleParentId());
            String formData = getModelDataForm(new PortalModPrimary(portalId));
            if (releaseModel.getPc() == 1) {
                createOrUpdate(new PortalReleasePrimary(portalId, KingcmaioaConst.WEB), formData);
                // 查询所有相关的自定义数据
                List<PortalDataEntity> list = list(new PortalCustomPrimary(KingcmaioaConst.WEB, portalId).getQuery());
                final String finalFormData = formData;
                if (!list.isEmpty()) {
                    // 把所有数据进行重置formData
                    list.forEach(entity -> entity.setFormData(finalFormData));
                    this.baseMapper.updateById(list);
                }
            }
            if (releaseModel.getApp() == 1) {
                createOrUpdate(new PortalReleasePrimary(portalId, KingcmaioaConst.APP), formData);
                // 查询所有相关的自定义数据
                List<PortalDataEntity> list = list(new PortalCustomPrimary(KingcmaioaConst.WEB, portalId).getQuery());
                final String finalFormData = formData;
                if (!list.isEmpty()) {
                    // 把所有数据进行重置formData
                    list.forEach(entity -> entity.setFormData(finalFormData));
                    this.baseMapper.updateById(list);
                }
            }
            
            visual.setType(8);
            visual.setFullName(info.getFullName());
            visual.setEnCode(info.getEnCode());
            visual.setId(info.getId());
            pubulishUtil.publishMenu(visual);
            info.setState(1);
            info.setEnabledMark(1);
            info.setPlatformRelease(releaseModel.getPlatformRelease());
            portalMapper.update(portalId, info);
        }
    }
    
    @Override
    public void deleteAll(String portalId) {
        this.baseMapper.deleteAll(portalId);
    }
    
    /**
     * 创建或更新
     * <p>
     * 门户ID ->（平台、系统ID、用户ID）-> 排版信息 基础：门户ID绑定排版信息（一对多）、 条件：平台、系统ID、用户ID
     */
    @Override
    public void createOrUpdate(PortalCustomPrimary primary, String formData) throws IllegalAccessException {
        this.baseMapper.createOrUpdate(primary, formData);
    }
    
    @Override
    public void createOrUpdate(PortalModPrimary primary, String formData) throws IllegalAccessException {
        this.baseMapper.createOrUpdate(primary, formData);
    }
    
    @Override
    public void createOrUpdate(PortalReleasePrimary primary, String formData) throws IllegalAccessException {
        this.baseMapper.createOrUpdate(primary, formData);
    }
    
    /**
     * 根据id返回门户信息
     */
    @Override
    public PortalInfoAuthVO getDataFormView(String menuId, String platform) {
        //        portalId当前版本这个是菜单id
        PortalEntity entity;
        PortalEntity pEnt = portalMapper.getInfo(menuId);
        if (pEnt != null) {
            entity = pEnt;
        } else {
            ModuleEntity info = moduleApi.getInfo(menuId);
            if (info == null) {
                throw new DataException(MsgCode.FA001.get());
            }
            entity = portalMapper.getInfo(info.getModuleId());
            if (entity == null) {
                throw new DataException(MsgCode.VS415.get());
            }
        }
        String portalId = entity.getId();
        PortalInfoAuthVO infoVo = JsonUtil.getJsonToBean(
                JsonUtil.getObjectToStringDateFormat(entity, "yyyy-MM-dd HH:mm:ss"), PortalInfoAuthVO.class);
        // 查询自定义设计的门户信息
        infoVo.setFormData(getDataForm(platform, portalId));
        return infoVo;
    }
    
    private String getDataForm(String platform, String portalId) {
        List<PortalDataEntity> dataList = list(new PortalCustomPrimary(platform, portalId).getQuery());
        if (CollUtil.isEmpty(dataList)) {
            dataList = list(new PortalReleasePrimary(portalId, platform).getQuery());
        }
        // 当没有自定义的排版信息时，使用已发布模板排版信息
        if (CollUtil.isNotEmpty(dataList)) {
            PortalDataEntity entity = dataList.get(0);
            if (dataList.size() != 1) {
                List<String> ids = dataList.stream()
                        .map(PortalDataEntity::getId)
                        .filter(id -> !id.equals(entity.getId()))
                        .collect(Collectors.toList());
                this.baseMapper.deleteByIds(ids);
            }
            return entity.getFormData();
        }
        return null;
    }
    
    /**
     * 设置门户默认主页
     * <p>
     * 用户ID -> (平台、系统ID) -> 门户ID 基础：用户ID绑定门户ID（多对多）、条件：平台、系统ID Map格式：Map <platform:systemId, portalId>
     *
     * @param portalId 门户ID
     * @param platform 平台
     */
    @Override
    public void setCurrentDefault(SystemEntity systemEntity, UserEntity userEntity, String platform, String portalId) {
        if (systemEntity == null) {
            String appCode = RequestContext.getAppCode();
            systemEntity = systemApi.getInfoByEnCode(appCode);
        }
        if (userEntity == null) {
            userEntity = userApi.getInfo(UserProvider.getUser().getUserId());
        }
        Map<String, Object> map = new HashMap<>();
        try {
            map = JSON.parseObject(userEntity.getPortalId());
        } catch (Exception e) {
            log.error("设置默认门户报错：{}", e.getMessage());
        }
        if (map == null) {
            map = new HashMap<>();
        }
        map.put(platform + ":" + systemEntity.getId(), portalId);
        //移除null和空字符串
        map.entrySet().removeIf(entry -> entry.getValue() == null || "".equals(entry.getValue().toString()));
        
        UserEntity update = new UserEntity();
        update.setId(userEntity.getId());
        update.setPortalId(JSON.toJSONString(map));
        userApi.updateById(update);
    }
    
    @Override
    public String getCurrentDefault(List<String> authPortalIds, String systemId, String userId, String platform) {
        SystemEntity systemEntity = systemApi.getInfo(systemId);
        UserEntity userEntity = userApi.getInfo(userId);
        //应用设置的门户首页资源(存储的是菜单id)
        List<String> sysPortalMenuIdList = new ArrayList<>();
        if (KingcmaioaConst.WEB.equalsIgnoreCase(platform)) {
            if (StringUtils.isNotBlank(systemEntity.getPortalId())) {
                sysPortalMenuIdList.addAll(Arrays.asList(systemEntity.getPortalId().split(",")));
            }
        } else {
            if (StringUtils.isNotBlank(systemEntity.getAppPortalId())) {
                sysPortalMenuIdList.addAll(Arrays.asList(systemEntity.getAppPortalId().split(",")));
            }
        }
        
        String menuId = "";
        try {
            Map<String, Object> map = JSON.parseObject(userEntity.getPortalId());
            menuId = map.get(platform + ":" + systemId).toString();
        } catch (Exception e) {
            log.error("获取默认门户报错：{}", e.getMessage());
        }
        
        //获取有权限的门户菜单集合
        authPortalIds = authPortalIds.stream().filter(sysPortalMenuIdList::contains).collect(Collectors.toList());
        
        ModuleEntity info = moduleApi.getInfo(menuId);
        PortalEntity mainPortal = info != null ? portalMapper.getInfo(info.getModuleId()) : null;
        // 校验门户有效性
        if (mainPortal != null && mainPortal.getEnabledMark().equals(1) && CollUtil.isNotEmpty(authPortalIds)
                && authPortalIds.contains(menuId)) {
            return menuId;
        }
        // 当前存储的门户不在权限范围内，重新设置一个有权限的门户首页为默认门户
        if (CollUtil.isNotEmpty(authPortalIds)) {
            for (String item : authPortalIds) {
                ModuleEntity itemInfo = moduleApi.getInfo(item);
                PortalEntity itemPort = itemInfo != null ? portalMapper.getInfo(itemInfo.getModuleId()) : null;
                if (itemPort != null) {
                    setCurrentDefault(systemEntity, userEntity, platform, item);
                    return item;
                }
            }
        }
        return null;
    }
    
    @Override
    public List<PortalListVO> selectorMenu() {
        List<PortalListVO> list = new ArrayList<>();
        String appCode = RequestContext.getAppCode();
        SystemEntity systemEntity = systemApi.getInfoByEnCode(appCode);
        AuthorizeVO authorize = authorizeApi.getAuthorize(false, appCode, null);
        String category = RequestContext.isOrignPc() ? KingcmaioaConst.WEB : KingcmaioaConst.APP;
        //门户菜单
        List<ModuleModel> portalMenu = authorize.getModuleList()
                .stream()
                .filter(t -> Objects.equals(t.getType(), 8) && category.equals(t.getCategory()))
                .collect(Collectors.toList());
        String portalId = RequestContext.isOrignPc() ? systemEntity.getPortalId() : systemEntity.getAppPortalId();
        List<String> portalIds = new ArrayList<>();
        if (StringUtil.isNotEmpty(portalId)) {
            portalIds.addAll(Arrays.asList(portalId.split(",")));
        }
        for (String id : portalIds) {
            ModuleModel moduleModel = portalMenu.stream()
                    .filter(t -> Objects.equals(t.getId(), id))
                    .findFirst()
                    .orElse(null);
            if (moduleModel != null) {
                PortalListVO vo = new PortalListVO();
                vo.setId(moduleModel.getId());
                vo.setFullName(moduleModel.getFullName());
                list.add(vo);
            }
        }
        return list;
    }
}
