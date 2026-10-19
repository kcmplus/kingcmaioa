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
package com.kingcmaioa.base.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.base.Page;
import com.kingcmaioa.base.entity.CommonVariate;
import com.kingcmaioa.base.model.variate.CommonVariateCrModel;
import com.kingcmaioa.base.model.variate.CommonVariateUpModel;
import com.kingcmaioa.base.model.variate.CommonVariateVO;
import com.kingcmaioa.base.model.variate.FuncTreeVo;
import com.kingcmaioa.base.model.variate.FunctionCategory;
import com.kingcmaioa.base.model.variate.FunctionSelectModel;
import com.kingcmaioa.base.model.variate.FunctionTypeVo;
import com.kingcmaioa.base.model.variate.PaginationVariate;
import com.kingcmaioa.base.model.variate.SystemVariateListVo;
import com.kingcmaioa.base.service.CommonVariateService;
import com.kingcmaioa.base.vo.ListVO;
import com.kingcmaioa.base.vo.PageListVO;
import com.kingcmaioa.base.vo.PaginationVO;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.permission.entity.UserEntity;
import com.kingcmaioa.permission.service.UserService;
import com.kingcmaioa.util.JsonUtil;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.stream.Collectors;

@Tag(name = "通用中心", description = "CommonVariate")
@RestController
@RequestMapping("/api/system/Variate")
@RequiredArgsConstructor
public class CommonVariateController {
    
    private final CommonVariateService commonVariateService;
    
    private final UserService userService;
    
    /**
     * 获取变量列表
     *
     * @return ignore
     */
    @Operation(summary = "获取公有变量列表")
    @GetMapping
    public ActionResult<PageListVO<CommonVariateVO>> list(PaginationVariate paginationVariate) {
        List<CommonVariate> data = commonVariateService.getList(paginationVariate);
        List<CommonVariateVO> list = JsonUtil.getJsonToList(data, CommonVariateVO.class);
        List<String> userIdList = list.stream().map(CommonVariateVO::getCreatorUserId).collect(Collectors.toList());
        List<UserEntity> userName = userService.getUserName(userIdList);
        for (CommonVariateVO vo : list) {
            UserEntity userEntity = userName.stream()
                    .filter(e -> Objects.equals(e.getId(), vo.getCreatorUserId()))
                    .findFirst()
                    .orElse(null);
            vo.setCreatorUser(userEntity != null ? userEntity.getRealName() + "/" + userEntity.getAccount() : "");
        }
        PaginationVO paginationVO = JsonUtil.getJsonToBean(paginationVariate, PaginationVO.class);
        return ActionResult.page(list, paginationVO);
    }
    
    @Operation(summary = "获取公系统变量列表")
    @GetMapping("/sysvariate")
    public ActionResult<Object> systemList(String keyword) {
        List<SystemVariateListVo> data = commonVariateService.getSystemVariateList(keyword);
        return ActionResult.success(new ListVO<>(data));
    }
    
    @Operation(summary = "新增变量")
    @PostMapping
    public ActionResult<String> add(@RequestBody CommonVariateCrModel model) {
        boolean b = commonVariateService.create(model);
        if (!b) {
            return ActionResult.fail("变量名已存在");
        }
        return ActionResult.success(MsgCode.SU001.get());
    }
    
    @Operation(summary = "编辑变量")
    @PutMapping("/{id}")
    public ActionResult<String> update(@PathVariable String id, @RequestBody CommonVariateUpModel model) {
        model.setId(id);
        boolean b = commonVariateService.updateByModel(model);
        if (!b) {
            return ActionResult.fail("变量名已存在");
        }
        return ActionResult.success(MsgCode.SU002.get());
    }
    
    @Operation(summary = "删除变量")
    @DeleteMapping("/{id}")
    public ActionResult<String> delete(@PathVariable String id) {
        commonVariateService.deleteById(id);
        return ActionResult.success(MsgCode.SU003.get());
    }
    
    @Operation(summary = "查询变量详细数据")
    @GetMapping("/{id}")
    public ActionResult<CommonVariateVO> getInfoById(@PathVariable String id) {
        CommonVariateVO commonVariateVO = commonVariateService.getInfoById(id);
        return ActionResult.success(commonVariateVO);
    }
    
    @Operation(summary = "计算")
    @GetMapping("/count")
    public ActionResult<String> count(String content) {
        String result = commonVariateService.compute(content, Collections.emptyMap());
        return ActionResult.success(result);
    }
    
    @Operation(summary = "函数列表")
    @GetMapping("/{type}/sysfunc")
    public ActionResult<Object> functionList(FunctionSelectModel model, @PathVariable String type) {
        List<FunctionTypeVo> list = commonVariateService.getFunctionList(model);
        
        return ActionResult.success(list);
    }
    
    @Operation(summary = "函数分类列表")
    @GetMapping("/sysfunccategory")
    public ActionResult<ListVO<SystemVariateListVo>> functionCategoryList() {
        FunctionCategory[] list = commonVariateService.getFunctionCategoryList();
        List<SystemVariateListVo> collect = Arrays.stream(list).map(t -> {
            SystemVariateListVo systemVariateListVo = new SystemVariateListVo();
            systemVariateListVo.setDescription(t.getCategoryName());
            systemVariateListVo.setField(t.name());
            return systemVariateListVo;
        }).collect(Collectors.toList());
        ListVO<SystemVariateListVo> listVO = new ListVO<>();
        listVO.setList(collect);
        return ActionResult.success(listVO);
    }
    
    @Operation(summary = "函数分类列表")
    @GetMapping("/sysfunctree")
    public ActionResult<Object> systemFuncTree(String keyword) {
        
        List<FuncTreeVo> tree = commonVariateService.getTree(keyword);
        ListVO<FuncTreeVo> listVO = new ListVO<>();
        listVO.setList(tree);
        return ActionResult.success(listVO);
    }
    
    @Operation(summary = "下拉列表")
    @GetMapping("/selector")
    public ActionResult<Object> selector(Page page) {
        List<CommonVariate> tree = commonVariateService.getAllList();
        if (StringUtils.isNotEmpty(page.getKeyword())) {
            tree = tree.stream().filter(t -> {
                if (StringUtils.isNotEmpty(t.getDescription()) && t.getDescription()
                        .toUpperCase(Locale.ROOT)
                        .contains(page.getKeyword().toUpperCase(Locale.ROOT))) {
                    return true;
                }
                
                return t.getField().toUpperCase(Locale.ROOT).contains(page.getKeyword().toUpperCase(Locale.ROOT));
            }).collect(Collectors.toList());
        }
        ListVO<CommonVariate> listVO = new ListVO<>();
        listVO.setList(tree);
        return ActionResult.success(listVO);
    }
    
}
