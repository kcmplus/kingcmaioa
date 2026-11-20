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

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.kingcmaioa.base.UserInfo;
import com.kingcmaioa.base.entity.ModuleEntity;
import com.kingcmaioa.base.entity.ModuleUserNumEntity;
import com.kingcmaioa.base.entity.SystemEntity;
import com.kingcmaioa.base.mapper.ModuleUseNumMapper;
import com.kingcmaioa.base.mapper.SystemMapper;
import com.kingcmaioa.base.model.module.MenuSelectByUseNumVo;
import com.kingcmaioa.base.service.ModuleUseNumService;
import com.kingcmaioa.base.service.SuperServiceImpl;
import com.kingcmaioa.constant.KingcmaioaConst;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.UserProvider;
import com.kingcmaioa.util.context.RequestContext;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ModuleUseNumServiceImpl extends SuperServiceImpl<ModuleUseNumMapper, ModuleUserNumEntity>
        implements ModuleUseNumService {
    
    private final SystemMapper systemMapper;
    
    @Override
    public Boolean insertOrUpdateUseNum(String moduleId) {
        return this.baseMapper.insertOrUpdateUseNum(moduleId);
    }
    
    @Override
    public void deleteUseNum(String moduleId) {
        this.baseMapper.deleteUseNum(moduleId);
    }
    
    /**
     * 获取常用数据
     *
     * @param type 0-最近常用 1-最近使用
     * @return 返回常用数据
     */
    @Override
    public List<MenuSelectByUseNumVo> getMenuUseNum(Integer type, List<String> authMenuList,
            List<ModuleEntity> allMenu) {
        if (CollUtil.isEmpty(authMenuList)) {
            return Collections.emptyList();
        }
        boolean isPc = RequestContext.isOrignPc();
        String category = isPc ? KingcmaioaConst.WEB : KingcmaioaConst.APP;
        String appCode = RequestContext.getAppCode();
        SystemEntity infoByEnCode = systemMapper.getInfoByEnCode(appCode);
        
        UserInfo user = UserProvider.getUser();
        LambdaQueryWrapper<ModuleUserNumEntity> queryWrapper = new LambdaQueryWrapper<>();
        
        queryWrapper.eq(ModuleUserNumEntity::getUserId, user.getUserId());
        List<ModuleUserNumEntity> moduleUserNumEntities = this.list(queryWrapper);
        if (moduleUserNumEntities == null || moduleUserNumEntities.isEmpty()) {
            return new ArrayList<>();
        }
        List<ModuleUserNumEntity> moduleUserNumEntityList = new ArrayList<>();
        if (type.equals(0)) {
            moduleUserNumEntityList = moduleUserNumEntities.stream()
                    .sorted(Comparator.comparing(ModuleUserNumEntity::getUseNum).reversed())
                    .distinct()
                    .collect(Collectors.toList());
        } else if (type.equals(1)) {
            moduleUserNumEntityList = moduleUserNumEntities.stream()
                    .sorted(Comparator.comparing(ModuleUserNumEntity::getLastModifyTime,
                            Comparator.nullsLast(Comparator.naturalOrder())).reversed())
                    .distinct()
                    .collect(Collectors.toList());
            
        }
        if (CollUtil.isEmpty(moduleUserNumEntityList)) {
            return new ArrayList<>();
        }
        
        List<MenuSelectByUseNumVo> menuSelectByUseNumVos = new ArrayList<>();
        Map<String, ModuleEntity> moduleEntityMap = allMenu.stream()
                .collect(Collectors.toMap(ModuleEntity::getId, t -> t));
        
        for (ModuleUserNumEntity moduleUserNumEntity : moduleUserNumEntityList) {
            ModuleEntity info = moduleEntityMap.get(moduleUserNumEntity.getModuleId());
            if (info != null && Objects.equals(info.getEnabledMark(), 1)) {
                MenuSelectByUseNumVo vo = JsonUtil.getJsonToBean(info, MenuSelectByUseNumVo.class);
                vo.setHasChildren(false);
                vo.setSystemCode(moduleUserNumEntity.getSystemCode());
                vo.setCategory(info.getCategory());
                if (menuSelectByUseNumVos.size() >= 12) {
                    break;
                }
                if (authMenuList.contains(vo.getId()) && category.equals(vo.getCategory()) && (
                        vo.getSystemId().equals(infoByEnCode.getId()) || KingcmaioaConst.MAIN_SYSTEM_CODE.equals(
                                infoByEnCode.getEnCode()))) {
                    menuSelectByUseNumVos.add(vo);
                }
                
            }
        }
        return menuSelectByUseNumVos;
    }
}
