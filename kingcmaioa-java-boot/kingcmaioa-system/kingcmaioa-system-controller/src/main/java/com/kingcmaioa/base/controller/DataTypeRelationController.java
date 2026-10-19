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

import cn.dev33.satoken.annotation.SaCheckPermission;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.base.entity.DataTypeEntity;
import com.kingcmaioa.base.entity.DataTypeRelationEntity;
import com.kingcmaioa.base.model.relation.DataTypeRelationForm;
import com.kingcmaioa.base.model.relation.DataTypeRelationPage;
import com.kingcmaioa.base.model.relation.DataTypeRelationVo;
import com.kingcmaioa.base.service.DataTypeRelationService;
import com.kingcmaioa.base.service.DataTypeService;
import com.kingcmaioa.base.util.dataset.ComUtil;
import com.kingcmaioa.base.vo.PageListVO;
import com.kingcmaioa.base.vo.PaginationVO;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.util.JsonUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 数据库字段类型映射Controller
 *
 * @author KINGCMAIOA开发平台组
 * @version v6.1.0
 * @copyright 高玥贸易有限公司
 * @date 2026-03-18
 */
@Tag(name = "数据库字段类型映射", description = "DataTypeRelation")
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/system/DataTypeRelation")
public class DataTypeRelationController extends SuperController<DataTypeRelationService, DataTypeRelationEntity> {
    
    private final DataTypeRelationService dataTypeRelationService;
    
    private final DataTypeService dataTypeService;
    
    @Operation(summary = "列表")
    @GetMapping
    public ActionResult<PageListVO<DataTypeRelationVo>> list(DataTypeRelationPage dataTypeRelationPage) {
        List<DataTypeRelationEntity> data = dataTypeRelationService.getList(dataTypeRelationPage);
        List<DataTypeRelationVo> list = JsonUtil.getJsonToList(data, DataTypeRelationVo.class);
        Map<String, String> dataTypeMap = dataTypeService.getList()
                .stream()
                .collect(Collectors.toMap(DataTypeEntity::getId, DataTypeEntity::getFullName));
        
        for (DataTypeRelationVo item : list) {
            if (dataTypeMap.containsKey(item.getTypeId())) {
                item.setTypeId(dataTypeMap.get(item.getTypeId()));
            }
        }
        PaginationVO pageVo = JsonUtil.getJsonToBean(dataTypeRelationPage, PaginationVO.class);
        return ActionResult.page(list, pageVo);
    }
    
    @Operation(summary = "创建")
    @Parameter(name = "form", description = "新建模型", required = true)
    @SaCheckPermission("dataCenter.database")
    @PostMapping
    public ActionResult<Object> create(@RequestBody DataTypeRelationForm form) {
        ComUtil.checkEnCode(form.getEnCode());
        if (dataTypeRelationService.existByEncode(null, form.getEnCode(), form.getBaseId())) {
            return ActionResult.fail(MsgCode.DB021.get());
        }
        DataTypeRelationEntity entity = JsonUtil.getJsonToBean(form, DataTypeRelationEntity.class);
        boolean flag = dataTypeRelationService.create(entity);
        if (!flag) {
            return ActionResult.fail(MsgCode.FA101.get());
        }
        return ActionResult.success(MsgCode.SU002.get());
    }
    
    @Operation(summary = "修改")
    @Parameter(name = "id", description = "主键", required = true)
    @Parameter(name = "form", description = "修改模型", required = true)
    @SaCheckPermission("dataCenter.database")
    @PutMapping("/{id}")
    public ActionResult<Object> update(@PathVariable("id") String id, @RequestBody DataTypeRelationForm form) {
        ComUtil.checkEnCode(form.getEnCode());
        if (dataTypeRelationService.existByEncode(id, form.getEnCode(), form.getBaseId())) {
            return ActionResult.fail(MsgCode.DB021.get());
        }
        DataTypeRelationEntity entity = JsonUtil.getJsonToBean(form, DataTypeRelationEntity.class);
        boolean flag = dataTypeRelationService.update(id, entity);
        if (!flag) {
            return ActionResult.fail(MsgCode.FA102.get());
        }
        return ActionResult.success(MsgCode.SU004.get());
    }
    
    @Operation(summary = "删除")
    @Parameter(name = "id", description = "主键", required = true)
    @SaCheckPermission("dataCenter.database")
    @DeleteMapping("/{id}")
    public ActionResult<Object> delete(@PathVariable("id") String id) {
        boolean flag = dataTypeRelationService.delete(id);
        if (!flag) {
            return ActionResult.fail(MsgCode.FA103.get());
        }
        return ActionResult.success(MsgCode.SU003.get());
    }
    
    @Operation(summary = "详情")
    @Parameter(name = "id", description = "主键", required = true)
    @SaCheckPermission("dataCenter.database")
    @GetMapping("/{id}")
    public ActionResult<DataTypeRelationVo> info(@PathVariable("id") String id) {
        DataTypeRelationEntity entity = dataTypeRelationService.getInfo(id);
        if (entity == null) {
            return ActionResult.fail(MsgCode.FA001.get());
        }
        DataTypeRelationVo vo = JsonUtil.getJsonToBean(entity, DataTypeRelationVo.class);
        return ActionResult.success(vo);
    }
    
}
