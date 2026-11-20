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
import com.kingcmaioa.base.entity.BusinessCategoryEntity;
import com.kingcmaioa.base.model.businesscategory.BusinessCategoryTreeModel;
import com.kingcmaioa.base.model.businesscategory.BusinessCategoryVo;
import com.kingcmaioa.base.model.businesscategory.BusinessSelectorVo;
import com.kingcmaioa.base.model.businesscategory.PaginationCategory;
import com.kingcmaioa.base.model.tag.TagCrModel;
import com.kingcmaioa.base.model.tag.TagUrModel;
import com.kingcmaioa.base.service.BusinessCategoryService;
import com.kingcmaioa.base.vo.ListVO;
import com.kingcmaioa.constant.MsgCode;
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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Tag(name = "业务类别", description = "BusinessCategory")
@RestController
@RequestMapping("/api/system/BusinessCategory")
@RequiredArgsConstructor
public class BusinessCategoryController {
    
    private final BusinessCategoryService businessCategoryService;
    
    @Operation(summary = "业务列表")
    @GetMapping
    public ActionResult<Object> list(PaginationCategory paginationCategory) {
        
        List<BusinessCategoryTreeModel> listModel = businessCategoryService.getListModel(paginationCategory);
        ListVO<BusinessCategoryTreeModel> listVO = new ListVO<>();
        listVO.setList(listModel);
        return ActionResult.success(listVO);
    }
    
    @Operation(summary = "新增业务")
    @PostMapping
    public ActionResult<Object> addTag(@RequestBody TagCrModel model) {
        if (StringUtils.isEmpty(model.getFullName())) {
            return ActionResult.fail("业务名称缺失");
        }
        if (businessCategoryService.check(model.getFullName(), model.getParentId(), null, false)) {
            return ActionResult.fail(MsgCode.EXIST001.get());
        }
        
        if (businessCategoryService.checkEncode(model.getEnCode(), null, false)) {
            return ActionResult.fail(MsgCode.EXIST002.get());
        }
        
        BusinessCategoryEntity entity = JsonUtil.getJsonToBean(model, BusinessCategoryEntity.class);
        entity.setType("1");
        businessCategoryService.create(entity);
        return ActionResult.success(MsgCode.SU001.get());
    }
    
    @Operation(summary = "更新业务")
    @PutMapping("/{id}")
    public ActionResult<Object> updateTag(@RequestBody TagUrModel model, @PathVariable String id) {
        if (StringUtils.isEmpty(model.getFullName())) {
            return ActionResult.fail("业务名称缺失");
        }
        if (businessCategoryService.check(model.getFullName(), model.getParentId(), model.getId(), true)) {
            return ActionResult.fail(MsgCode.EXIST001.get());
        }
        
        if (businessCategoryService.checkEncode(model.getEnCode(), id, true)) {
            return ActionResult.fail(MsgCode.EXIST002.get());
        }
        BusinessCategoryEntity entity = JsonUtil.getJsonToBean(model, BusinessCategoryEntity.class);
        businessCategoryService.updateById(entity);
        return ActionResult.success(MsgCode.SU004.get());
    }
    
    @Operation(summary = "删除业务")
    @DeleteMapping("/{id}")
    public ActionResult<Object> updateTag(@PathVariable String id) {
        businessCategoryService.deleteById(id);
        return ActionResult.success(MsgCode.SU003.get());
    }
    
    @Operation(summary = "业务详情")
    @GetMapping("/{id}")
    public ActionResult<Object> tagInfo(@PathVariable String id) {
        BusinessCategoryVo vo = businessCategoryService.getInfo(id);
        return ActionResult.success(vo);
    }
    
    @Operation(summary = "业务下拉框")
    @GetMapping("/treeList")
    public ActionResult<Object> treeList(@RequestParam("type") String type) {
        List<BusinessSelectorVo> list = businessCategoryService.getSelectorModel(type);
        ListVO<BusinessSelectorVo> listVO = new ListVO<>();
        listVO.setList(list);
        return ActionResult.success(listVO);
    }
    
    @Operation(summary = "接收配置")
    @GetMapping("/selector")
    public ActionResult<Object> selector(@RequestParam("parentId") String parentId) {
        List<String> pIds = new ArrayList<>();
        if ("-1".equals(parentId)) {
            List<BusinessCategoryEntity> listP = businessCategoryService.getListByParentIds(
                    Collections.singletonList(parentId));
            pIds.addAll(listP.stream().map(BusinessCategoryEntity::getId).collect(Collectors.toList()));
        } else {
            pIds.add(parentId);
        }
        List<BusinessCategoryEntity> list = businessCategoryService.getListByParentIds(pIds);
        ListVO<BusinessCategoryEntity> listVO = new ListVO<>();
        listVO.setList(list);
        return ActionResult.success(listVO);
    }
    
}
