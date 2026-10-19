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
package com.kingcmaioa.visualdata.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.base.controller.SuperController;
import com.kingcmaioa.base.entity.SystemEntity;
import com.kingcmaioa.base.service.SystemService;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.context.RequestContext;
import com.kingcmaioa.visualdata.entity.VisualCategoryEntity;
import com.kingcmaioa.visualdata.model.VisualPageVO;
import com.kingcmaioa.visualdata.model.visual.VisualPaginationModel;
import com.kingcmaioa.visualdata.model.visualcategory.VisualCategoryCrForm;
import com.kingcmaioa.visualdata.model.visualcategory.VisualCategoryInfoVO;
import com.kingcmaioa.visualdata.model.visualcategory.VisualCategoryListVO;
import com.kingcmaioa.visualdata.model.visualcategory.VisualCategoryUpForm;
import com.kingcmaioa.visualdata.service.VisualCategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * 大屏分类
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024年6月15日
 */
@RestController
@Tag(name = "大屏分类", description = "category")
@RequestMapping("/api/blade-visual/category")
@RequiredArgsConstructor
public class VisualCategoryController extends SuperController<VisualCategoryService, VisualCategoryEntity> {
    
    private final VisualCategoryService categoryService;
    
    private final SystemService systemService;
    
    /**
     * 列表
     *
     * @param pagination 分页模型
     */
    @Operation(summary = "列表")
    @GetMapping("/page")
    @SaCheckPermission("onlineDev.dataScreen")
    public ActionResult<VisualPageVO<VisualCategoryListVO>> page(VisualPaginationModel pagination) {
        List<VisualCategoryEntity> data = categoryService.getList(pagination, true);
        List<VisualCategoryListVO> list = JsonUtil.getJsonToList(data, VisualCategoryListVO.class);
        VisualPageVO<VisualCategoryListVO> paginationVO = JsonUtil.getJsonToBean(pagination, VisualPageVO.class);
        paginationVO.setRecords(list);
        return ActionResult.success(paginationVO);
    }
    
    /**
     * 列表
     *
     */
    @Operation(summary = "列表")
    @GetMapping("/list")
    @SaCheckPermission("onlineDev.dataScreen")
    public ActionResult<List<VisualCategoryListVO>> list(VisualPaginationModel pagination) {
        List<VisualCategoryEntity> data = categoryService.getList(pagination, false);
        List<VisualCategoryListVO> list = JsonUtil.getJsonToList(data, VisualCategoryListVO.class);
        return ActionResult.success(list);
    }
    
    /**
     * 详情
     *
     * @param id 主键
     */
    @Operation(summary = "详情")
    @GetMapping("/detail")
    @Parameter(name = "id", description = "主键", required = true)
    public ActionResult<VisualCategoryInfoVO> info(@RequestParam("id") String id) {
        VisualCategoryEntity entity = categoryService.getInfo(id);
        VisualCategoryInfoVO vo = JsonUtil.getJsonToBean(entity, VisualCategoryInfoVO.class);
        return ActionResult.success(vo);
    }
    
    /**
     * 新增
     *
     * @param categoryCrForm 大屏分类模型
     */
    @Operation(summary = "新增")
    @PostMapping("/save")
    @Parameter(name = "categoryCrForm", description = "大屏分类模型", required = true)
    @SaCheckPermission("onlineDev.dataScreen")
    public ActionResult<Object> create(@RequestBody @Valid VisualCategoryCrForm categoryCrForm) {
        VisualCategoryEntity entity = JsonUtil.getJsonToBean(categoryCrForm, VisualCategoryEntity.class);
        SystemEntity sysInfo = systemService.getInfoByEnCode(RequestContext.getAppCode());
        if (categoryService.isExistByValue(entity.getCategoryValue(), entity.getId(), sysInfo.getId())) {
            return ActionResult.fail(MsgCode.EXIST003.get());
        }
        categoryService.create(entity);
        return ActionResult.success(MsgCode.SU001.get());
    }
    
    /**
     * 修改
     *
     * @param categoryUpForm 大屏分类模型
     */
    @Operation(summary = "修改")
    @PostMapping("/update")
    @Parameter(name = "categoryUpForm", description = "大屏分类模型", required = true)
    @SaCheckPermission("onlineDev.dataScreen")
    public ActionResult<Object> update(@RequestBody VisualCategoryUpForm categoryUpForm) {
        VisualCategoryEntity entity = JsonUtil.getJsonToBean(categoryUpForm, VisualCategoryEntity.class);
        SystemEntity sysInfo = systemService.getInfoByEnCode(RequestContext.getAppCode());
        if (categoryService.isExistByValue(entity.getCategoryValue(), entity.getId(), sysInfo.getId())) {
            return ActionResult.fail(MsgCode.EXIST003.get());
        }
        boolean flag = categoryService.update(categoryUpForm.getId(), entity);
        if (!flag) {
            return ActionResult.fail(MsgCode.FA001.get());
        }
        return ActionResult.success(MsgCode.SU004.get());
    }
    
    /**
     * 删除
     *
     * @param ids 主键
     */
    @Operation(summary = "删除")
    @PostMapping("/remove")
    @Parameter(name = "ids", description = "主键", required = true)
    @SaCheckPermission("onlineDev.dataScreen")
    public ActionResult<Object> delete(String ids) {
        VisualCategoryEntity entity = categoryService.getInfo(ids);
        if (entity != null) {
            categoryService.delete(entity);
            return ActionResult.success(MsgCode.SU003.get());
        }
        return ActionResult.fail(MsgCode.FA003.get());
    }
    
}
