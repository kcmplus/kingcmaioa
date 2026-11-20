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
import com.kingcmaioa.base.Page;
import com.kingcmaioa.base.Pagination;
import com.kingcmaioa.base.UserInfo;
import com.kingcmaioa.base.entity.ModuleDataEntity;
import com.kingcmaioa.base.entity.SystemEntity;
import com.kingcmaioa.base.mapper.ModuleDataMapper;
import com.kingcmaioa.base.mapper.SystemMapper;
import com.kingcmaioa.base.model.module.ModuleModel;
import com.kingcmaioa.base.service.ModuleDataService;
import com.kingcmaioa.base.service.SuperServiceImpl;
import com.kingcmaioa.constant.KingcmaioaConst;
import com.kingcmaioa.model.UserMenuModel;
import com.kingcmaioa.model.login.AllMenuSelectVO;
import com.kingcmaioa.permission.model.authorize.AuthorizeVO;
import com.kingcmaioa.permission.service.AuthorizeService;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.UserProvider;
import com.kingcmaioa.util.context.RequestContext;
import com.kingcmaioa.util.treeutil.ListToTreeUtil;
import com.kingcmaioa.util.treeutil.SumTree;
import com.kingcmaioa.util.treeutil.newtreeutil.TreeDotUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * @author KINGCMAIOA开发平台组
 * @version V3.4.2
 * @copyright 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @date 2024/5/30
 */
@Service
@RequiredArgsConstructor
public class ModuleDataServiceImpl extends SuperServiceImpl<ModuleDataMapper, ModuleDataEntity>
        implements ModuleDataService {
    
    private final AuthorizeService authorizeApi;
    
    private final SystemMapper systemService;
    
    @Override
    public List<ModuleDataEntity> getList(String category, Page page) {
        List<ModuleModel> moduleModels = menuList(category).stream()
                .filter(t -> category.equals(t.getCategory()))
                .collect(Collectors.toList());
        if (StringUtil.isNotEmpty(page.getKeyword())) {
            moduleModels = moduleModels.stream()
                    .filter(t -> t.getFullName().contains(page.getKeyword()))
                    .collect(Collectors.toList());
        }
        List<String> moduleId = moduleModels.stream().map(ModuleModel::getId).collect(Collectors.toList());
        if (moduleId.isEmpty()) {
            return new ArrayList<>();
        }
        return this.baseMapper.getList(category, moduleId);
    }
    
    @Override
    public void create(String moduleId) {
        this.baseMapper.create(moduleId);
    }
    
    @Override
    public ModuleDataEntity getInfo(String objectId) {
        return this.baseMapper.getInfo(objectId);
    }
    
    @Override
    public boolean isExistByObjectId(String moduleId) {
        return this.baseMapper.isExistByObjectId(moduleId);
    }
    
    @Override
    public void delete(ModuleDataEntity entity) {
        this.removeById(entity.getId());
    }
    
    @Override
    public void delete(String moduleId) {
        this.baseMapper.deleteByModuleId(moduleId);
    }
    
    @Override
    public List<AllMenuSelectVO> getDataList(Page page) {
        List<String> idAll = getList(KingcmaioaConst.APP, new Page()).stream()
                .map(ModuleDataEntity::getModuleId)
                .collect(Collectors.toList());
        List<ModuleModel> menuListAll = menuList();
        List<ModuleModel> menuList = menuListAll;
        if (StringUtil.isNotEmpty(page.getKeyword())) {
            menuList = menuList.stream()
                    .filter(t -> t.getFullName().contains(page.getKeyword()))
                    .collect(Collectors.toList());
        }
        List<UserMenuModel> list = JsonUtil.getJsonToList(ListToTreeUtil.treeWhere(menuList, menuListAll),
                UserMenuModel.class);
        for (UserMenuModel model : list) {
            model.setIsData(idAll.contains(model.getId()));
        }
        List<UserMenuModel> modelList = modelList(list);
        List<SumTree<UserMenuModel>> menuAll = TreeDotUtils.convertListToTreeDot(modelList, "-1");
        return JsonUtil.getJsonToList(menuAll, AllMenuSelectVO.class);
    }
    
    @Override
    public List<AllMenuSelectVO> getAppDataList(Pagination pagination) {
        List<String> idAll = getList(KingcmaioaConst.APP, new Page()).stream()
                .map(ModuleDataEntity::getModuleId)
                .collect(Collectors.toList());
        List<ModuleModel> moduleModels = menuList();
        List<ModuleModel> appData = moduleModels.stream()
                .filter(t -> idAll.contains(t.getId()))
                .collect(Collectors.toList());
        String keyword = pagination.getKeyword();
        if (StringUtil.isNotEmpty(keyword)) {
            appData = appData.stream().filter(t -> t.getFullName().contains(keyword)).collect(Collectors.toList());
        }
        if (appData.isEmpty()) {
            return new ArrayList<>();
        }
        List<UserMenuModel> list = JsonUtil.getJsonToList(ListToTreeUtil.treeWhere(appData, moduleModels),
                UserMenuModel.class);
        List<UserMenuModel> modelList = modelList(list);
        List<SumTree<UserMenuModel>> menuAll = TreeDotUtils.convertListToTreeDot(modelList);
        return new LinkedList<>(JsonUtil.getJsonToList(menuAll, AllMenuSelectVO.class));
    }
    
    private List<UserMenuModel> modelList(List<UserMenuModel> list) {
        List<UserMenuModel> lists = list.stream()
                .filter(t -> "-1".equals(t.getParentId()))
                .collect(Collectors.toList());
        List<UserMenuModel> modelList = new ArrayList<>();
        for (UserMenuModel userMenuModel : lists) {
            List<String> idList = new ArrayList<>();
            String id = userMenuModel.getId();
            parentList(list, id, idList);
            List<UserMenuModel> collect = list.stream()
                    .filter(t -> idList.contains(t.getId()))
                    .collect(Collectors.toList());
            for (UserMenuModel menuModel : collect) {
                menuModel.setParentId(id);
            }
            modelList.addAll(collect);
            modelList.add(userMenuModel);
        }
        return modelList;
    }
    
    private void parentList(List<UserMenuModel> list, String parentId, List<String> idList) {
        List<UserMenuModel> menuList = list.stream()
                .filter(t -> parentId.equals(t.getParentId()))
                .collect(Collectors.toList());
        for (UserMenuModel menu : menuList) {
            List<UserMenuModel> collect = list.stream()
                    .filter(t -> t.getParentId().equals(menu.getId()))
                    .collect(Collectors.toList());
            idList.addAll(collect.stream()
                    .filter(t -> !Objects.equals(t.getType(), 1))
                    .map(UserMenuModel::getId)
                    .collect(Collectors.toList()));
            if (!collect.isEmpty()) {
                parentList(list, menu.getId(), idList);
            }
            if (!Objects.equals(menu.getType(), 1)) {
                idList.add(menu.getId());
            }
        }
    }
    
    private List<ModuleModel> menuList() {
        String appSystemId = UserProvider.getUser().getAppSystemId();
        AuthorizeVO authorizeModel = authorizeApi.getAuthorizeByUser(false);
        return authorizeModel.getModuleList()
                .stream()
                .filter(t -> !KingcmaioaConst.MODULE_CODE.contains(t.getEnCode()) && KingcmaioaConst.APP.equals(t.getCategory())
                        && t.getSystemId().equals(appSystemId))
                .collect(Collectors.toList());
    }
    
    private List<ModuleModel> menuList(String category) {
        String appCode = RequestContext.getAppCode();
        AuthorizeVO authorizeModel = authorizeApi.getAuthorizeByUser(true);
        List<ModuleModel> menuList = authorizeModel.getModuleList()
                .stream()
                .filter(t -> category.equals(t.getCategory()))
                .collect(Collectors.toList());
        if (!KingcmaioaConst.MAIN_SYSTEM_CODE.equals(appCode)) {
            SystemEntity systemEntity = systemService.getInfoByEnCode(appCode);
            String systemId =
                    KingcmaioaConst.WEB.equals(category) ? systemEntity.getId() : UserProvider.getUser().getAppSystemId();
            menuList = menuList.stream().filter(t -> t.getSystemId().equals(systemId)).collect(Collectors.toList());
        }
        return menuList;
    }
    
    @Override
    public List<ModuleModel> getFavoritesList(List<ModuleModel> moduleList) {
        String category = RequestContext.isOrignPc() ? KingcmaioaConst.WEB : KingcmaioaConst.APP;
        SystemEntity infoByEnCode = systemService.getInfoByEnCode(RequestContext.getAppCode());
        List<ModuleModel> moduleModels = moduleList.stream()
                .filter(t -> category.equals(t.getCategory()))
                .collect(Collectors.toList());
        Map<String, ModuleModel> map = moduleModels.stream().collect(Collectors.toMap(ModuleModel::getId, t -> t));
        List<String> moduleId = moduleModels.stream().map(ModuleModel::getId).collect(Collectors.toList());
        if (moduleId.isEmpty()) {
            return new ArrayList<>();
        }
        UserInfo userInfo = UserProvider.getUser();
        QueryWrapper<ModuleDataEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModuleDataEntity::getCreatorUserId, userInfo.getUserId());
        queryWrapper.lambda().eq(ModuleDataEntity::getModuleType, category);
        queryWrapper.lambda().in(ModuleDataEntity::getModuleId, moduleId);
        if (!RequestContext.isOrignPc() && infoByEnCode != null) {
            queryWrapper.lambda().in(ModuleDataEntity::getSystemId, infoByEnCode.getId());
        }
        List<ModuleDataEntity> list = this.list(queryWrapper);
        List<ModuleModel> listRes = new ArrayList<>();
        for (ModuleDataEntity moduleDataEntity : list) {
            ModuleModel moduleModel = map.get(moduleDataEntity.getModuleId());
            listRes.add(moduleModel);
        }
        return listRes;
    }
    
}
