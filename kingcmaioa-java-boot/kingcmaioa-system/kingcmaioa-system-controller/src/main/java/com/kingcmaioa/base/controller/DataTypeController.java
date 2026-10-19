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
import com.kingcmaioa.base.model.type.DataTypeForm;
import com.kingcmaioa.base.model.type.DataTypeVo;
import com.kingcmaioa.base.service.DataTypeService;
import com.kingcmaioa.base.util.dataset.ComUtil;
import com.kingcmaioa.base.vo.ListVO;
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
import java.util.Objects;

/**
 * 基准数据类型Controller
 *
 * @author KINGCMAIOA开发平台组
 * @version v6.1.0
 * @copyright 高玥贸易有限公司
 * @date 2026-03-18
 */
@Tag(name = "基准数据类型", description = "DataType")
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/system/BasicDataType")
public class DataTypeController extends SuperController<DataTypeService, DataTypeEntity> {
    
    private final DataTypeService dataTypeService;
    
    @Operation(summary = "列表")
    @GetMapping
    public ActionResult<ListVO<DataTypeVo>> list() {
        List<DataTypeEntity> data = dataTypeService.getList();
        List<DataTypeVo> list = JsonUtil.getJsonToList(data, DataTypeVo.class);
        ListVO<DataTypeVo> listVO = new ListVO<>();
        listVO.setList(list);
        return ActionResult.success(listVO);
    }
    
    @Operation(summary = "创建")
    @Parameter(name = "form", description = "新建模型", required = true)
    @SaCheckPermission("dataCenter.basicDataType")
    @PostMapping
    public ActionResult<Object> create(@RequestBody DataTypeForm form) {
        ComUtil.checkEnCode(form.getEnCode());
        if (dataTypeService.existByEncode(null, form.getEnCode())) {
            return ActionResult.fail(MsgCode.DB021.get());
        }
        if (dataTypeService.existByName(null, form.getFullName())) {
            return ActionResult.fail(MsgCode.DB025.get());
        }
        DataTypeEntity entity = JsonUtil.getJsonToBean(form, DataTypeEntity.class);
        boolean flag = dataTypeService.create(entity);
        if (!flag) {
            return ActionResult.fail(MsgCode.FA101.get());
        }
        return ActionResult.success(MsgCode.SU002.get());
    }
    
    @Operation(summary = "修改")
    @Parameter(name = "id", description = "主键", required = true)
    @Parameter(name = "form", description = "修改模型", required = true)
    @SaCheckPermission("dataCenter.basicDataType")
    @PutMapping("/{id}")
    public ActionResult<Object> update(@PathVariable("id") String id, @RequestBody DataTypeForm form) {
        ComUtil.checkEnCode(form.getEnCode());
        if (dataTypeService.existByEncode(id, form.getEnCode())) {
            return ActionResult.fail(MsgCode.DB021.get());
        }
        if (dataTypeService.existByName(id, form.getFullName())) {
            return ActionResult.fail(MsgCode.DB025.get());
        }
        DataTypeEntity entity = JsonUtil.getJsonToBean(form, DataTypeEntity.class);
        boolean flag = dataTypeService.update(id, entity);
        if (!flag) {
            return ActionResult.fail(MsgCode.FA102.get());
        }
        return ActionResult.success(MsgCode.SU004.get());
    }
    
    @Operation(summary = "删除")
    @Parameter(name = "id", description = "主键", required = true)
    @SaCheckPermission("dataCenter.basicDataType")
    @DeleteMapping("/{id}")
    public ActionResult<Object> delete(@PathVariable("id") String id) {
        DataTypeEntity info = dataTypeService.getInfo(id);
        if (info == null || Objects.equals(info.getType(), 1)) {
            return ActionResult.fail(MsgCode.FA103.get());
        }
        if (dataTypeService.isUsed(info)) {
            return ActionResult.fail(MsgCode.DB023.get());
        }
        boolean flag = dataTypeService.delete(id);
        if (!flag) {
            return ActionResult.fail(MsgCode.FA103.get());
        }
        return ActionResult.success(MsgCode.SU003.get());
    }
    
    @Operation(summary = "详情")
    @Parameter(name = "id", description = "主键", required = true)
    @SaCheckPermission("dataCenter.basicDataType")
    @GetMapping("/{id}")
    public ActionResult<DataTypeVo> info(@PathVariable("id") String id) {
        DataTypeEntity entity = dataTypeService.getInfo(id);
        if (entity == null) {
            return ActionResult.fail(MsgCode.FA001.get());
        }
        DataTypeVo vo = JsonUtil.getJsonToBean(entity, DataTypeVo.class);
        return ActionResult.success(vo);
    }
}
