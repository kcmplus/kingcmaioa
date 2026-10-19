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
package com.kingcmaioa.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.base.Page;
import com.kingcmaioa.base.UserInfo;
import com.kingcmaioa.base.model.base.SystemBaeModel;
import com.kingcmaioa.base.model.module.ModuleModel;
import com.kingcmaioa.base.vo.ListVO;
import com.kingcmaioa.constant.KingcmaioaConst;
import com.kingcmaioa.model.AppMenuListVO;
import com.kingcmaioa.model.UserMenuModel;
import com.kingcmaioa.model.login.UserSystemVO;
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
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * app应用
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @date 2024-07-08
 */
@Tag(name = "app应用", description = "Menu")
@RestController
@RequestMapping("/api/app/Menu")
@RequiredArgsConstructor
public class AppMenuController {
    
    private final AuthorizeService authorizeService;
    
    /**
     * 获取菜单列表
     *
     * @param page 分页模型
     */
    @Operation(summary = "获取菜单列表")
    @GetMapping
    public ActionResult<ListVO<AppMenuListVO>> list(Page page) {
        AuthorizeVO authorizeModel = authorizeService.getAuthorize(false, RequestContext.getAppCode(), 0);
        List<ModuleModel> buttonListAll = authorizeModel.getModuleList()
                .stream()
                .filter(t -> KingcmaioaConst.APP.equals(t.getCategory()) && !Objects.equals(t.getNoShow(), 1)
                        && !KingcmaioaConst.MODULE_CODE.contains(t.getEnCode()))
                .collect(Collectors.toList());
        // 通过系统id捞取相应的菜单
        buttonListAll = buttonListAll.stream()
                .filter(t -> UserProvider.getUser().getAppSystemId() != null && UserProvider.getUser()
                        .getAppSystemId()
                        .equals(t.getSystemId()))
                .collect(Collectors.toList());
        List<ModuleModel> buttonList = buttonListAll;
        if (StringUtil.isNotEmpty(page.getKeyword())) {
            buttonList = buttonListAll.stream()
                    .filter(t -> t.getFullName().contains(page.getKeyword()))
                    .collect(Collectors.toList());
        }
        List<UserMenuModel> list = JsonUtil.getJsonToList(ListToTreeUtil.treeWhere(buttonList, buttonListAll),
                UserMenuModel.class);
        List<SumTree<UserMenuModel>> menuAll = TreeDotUtils.convertListToTreeDot(list, "-1");
        List<AppMenuListVO> data = JsonUtil.getJsonToList(menuAll, AppMenuListVO.class);
        ListVO<AppMenuListVO> listVO = new ListVO<>();
        listVO.setList(data);
        return ActionResult.success(listVO);
    }
    
    /**
     * 获取子集菜单
     *
     */
    @Operation(summary = "获取子集菜单")
    @GetMapping("/getChildList/{id}")
    public ActionResult<List<AppMenuListVO>> getChildList(@PathVariable("id") String id) {
        AuthorizeVO authorizeModel = authorizeService.getAuthorize(false, RequestContext.getAppCode(), 0);
        List<ModuleModel> buttonListAll = authorizeModel.getModuleList()
                .stream()
                .filter(t -> KingcmaioaConst.APP.equals(t.getCategory()))
                .collect(Collectors.toList());
        // 通过系统id捞取相应的菜单
        buttonListAll = buttonListAll.stream()
                .filter(t -> UserProvider.getUser().getAppSystemId() != null && UserProvider.getUser()
                        .getAppSystemId()
                        .equals(t.getSystemId()))
                .collect(Collectors.toList());
        Set<ModuleModel> models = new HashSet<>();
        next(buttonListAll, id, models);
        List<UserMenuModel> list = JsonUtil.getJsonToList(models, UserMenuModel.class);
        List<SumTree<UserMenuModel>> menuAll = TreeDotUtils.convertListToTreeDot(list);
        List<AppMenuListVO> data = JsonUtil.getJsonToList(menuAll, AppMenuListVO.class);
        return ActionResult.success(data);
    }
    
    private void next(List<ModuleModel> buttonListAll, String parentId, Set<ModuleModel> list) {
        List<ModuleModel> menuList = buttonListAll.stream()
                .filter(t -> t.getId().equals(parentId) || t.getParentId().equals(parentId))
                .collect(Collectors.toList());
        for (ModuleModel model : menuList) {
            if (!list.contains(model)) {
                list.add(model);
                next(buttonListAll, model.getId(), list);
            }
        }
    }
    
    @Operation(summary = "获取应用列表")
    @GetMapping("/sys")
    public ActionResult<List<UserSystemVO>> listSys() {
        AuthorizeVO authorizeModel = authorizeService.getAuthorizeByUser(false);
        List<SystemBaeModel> systemList = authorizeModel.getSystemList();
        UserInfo userInfo = UserProvider.getUser();
        List<UserSystemVO> jsonToList1 = new ArrayList<>();
        systemList.forEach(t -> {
            UserSystemVO systemVO = new UserSystemVO();
            systemVO.setId(t.getId());
            systemVO.setName(t.getFullName());
            systemVO.setIcon(t.getIcon());
            if (userInfo.getAppSystemId().equals(t.getId())) {
                systemVO.setCurrentSystem(true);
            }
            systemVO.setEnCode(t.getEnCode());
            jsonToList1.add(systemVO);
        });
        return ActionResult.success(jsonToList1);
    }
    
}
