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
import cn.dev33.satoken.annotation.SaMode;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.base.entity.ComFieldsEntity;
import com.kingcmaioa.base.entity.DataTypeEntity;
import com.kingcmaioa.base.model.comfields.ComFieldsCrForm;
import com.kingcmaioa.base.model.comfields.ComFieldsInfoVO;
import com.kingcmaioa.base.model.comfields.ComFieldsListPage;
import com.kingcmaioa.base.model.comfields.ComFieldsListVO;
import com.kingcmaioa.base.model.comfields.ComFieldsUpForm;
import com.kingcmaioa.base.service.ComFieldsService;
import com.kingcmaioa.base.service.DataTypeService;
import com.kingcmaioa.base.vo.ListVO;
import com.kingcmaioa.constant.GenerateConstant;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.exception.DataException;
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

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 常用字段
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024/3/12 15:31
 */
@Tag(name = "常用字段", description = "CommonFields")
@RestController
@RequestMapping("/api/system/CommonFields")
@RequiredArgsConstructor
public class ComFieldsController extends SuperController<ComFieldsService, ComFieldsEntity> {
    
    private final ComFieldsService comFieldsService;
    
    private final DataTypeService dataTypeService;
    
    /**
     * 获取常用字段列表
     *
     * @return ignore
     */
    @Operation(summary = "获取常用字段列表")
    @SaCheckPermission(value = {"dataCenter.dataModel", "dataCenter.basicField"}, mode = SaMode.OR)
    @GetMapping
    public ActionResult<ListVO<ComFieldsListVO>> list(ComFieldsListPage page) {
        List<ComFieldsEntity> data = comFieldsService.getList(page);
        Map<String, String> typeMap = dataTypeService.list()
                .stream()
                .collect(Collectors.toMap(DataTypeEntity::getEnCode, DataTypeEntity::getFullName));
        List<ComFieldsListVO> list = JsonUtil.getJsonToList(data, ComFieldsListVO.class);
        list.stream().forEach(t -> t.setDataTypeName(typeMap.get(t.getDataType())));
        ListVO<ComFieldsListVO> vo = new ListVO<>();
        vo.setList(list);
        return ActionResult.success(vo);
    }
    
    /**
     * 获取常用字段
     *
     * @param id 主键
     * @return ignore
     */
    @Operation(summary = "获取常用字段")
    @Parameter(name = "id", description = "主键", required = true)
    @SaCheckPermission(value = {"dataCenter.dataModel", "dataCenter.basicField"}, mode = SaMode.OR)
    @GetMapping("/{id}")
    public ActionResult<ComFieldsInfoVO> info(@PathVariable("id") String id) throws DataException {
        ComFieldsEntity entity = comFieldsService.getInfo(id);
        ComFieldsInfoVO vo = JsonUtil.getJsonToBeanEx(entity, ComFieldsInfoVO.class);
        return ActionResult.success(vo);
    }
    
    /**
     * 新增常用字段
     *
     * @param comFieldsCrForm 新增常用字段模型
     * @return ignore
     */
    @Operation(summary = "添加常用字段")
    @Parameter(name = "comFieldsCrForm", description = "新建模型", required = true)
    @SaCheckPermission("dataCenter.basicField")
    @PostMapping
    public ActionResult<Object> create(@RequestBody @Valid ComFieldsCrForm comFieldsCrForm) {
        ComFieldsEntity entity = JsonUtil.getJsonToBean(comFieldsCrForm, ComFieldsEntity.class);
        List<String> javaSql = new ArrayList<>();
        javaSql.addAll(GenerateConstant.getJavaKeyword());
        javaSql.addAll(GenerateConstant.getSqlKeyword());
        if (javaSql.contains(entity.getField())) {
            return ActionResult.fail(MsgCode.SYS128.get("列名" + entity.getField()));
        }
        if (comFieldsService.isExistByFullName(entity.getField(), entity.getId())) {
            return ActionResult.fail(MsgCode.EXIST001.get());
        }
        comFieldsService.create(entity);
        return ActionResult.success(MsgCode.SU001.get());
    }
    
    /**
     * 修改常用字段
     *
     * @param id              主键
     * @param comFieldsUpForm 修改常用字段模型
     * @return ignore
     */
    @Operation(summary = "修改常用字段")
    @Parameter(name = "id", description = "主键", required = true)
    @Parameter(name = "comFieldsUpForm", description = "修改模型", required = true)
    @SaCheckPermission("dataCenter.basicField")
    @PutMapping("/{id}")
    public ActionResult<Object> update(@PathVariable("id") String id,
            @RequestBody @Valid ComFieldsUpForm comFieldsUpForm) {
        ComFieldsEntity entity = JsonUtil.getJsonToBean(comFieldsUpForm, ComFieldsEntity.class);
        List<String> javaSql = new ArrayList<>();
        javaSql.addAll(GenerateConstant.getJavaKeyword());
        javaSql.addAll(GenerateConstant.getSqlKeyword());
        if (javaSql.contains(entity.getField())) {
            return ActionResult.fail(MsgCode.SYS128.get("列名" + entity.getField()));
        }
        if (comFieldsService.isExistByFullName(entity.getField(), id)) {
            return ActionResult.fail(MsgCode.EXIST001.get());
        }
        boolean flag = comFieldsService.update(id, entity);
        if (!flag) {
            return ActionResult.fail(MsgCode.FA002.get());
        }
        return ActionResult.success(MsgCode.SU004.get());
    }
    
    /**
     * 删除常用字段
     *
     * @param id 主键
     * @return ignore
     */
    @Operation(summary = "删除常用字段")
    @Parameter(name = "id", description = "主键", required = true)
    @SaCheckPermission("dataCenter.basicField")
    @DeleteMapping("/{id}")
    public ActionResult<Object> delete(@PathVariable("id") String id) {
        ComFieldsEntity entity = comFieldsService.getInfo(id);
        if (entity != null) {
            comFieldsService.delete(entity);
            return ActionResult.success(MsgCode.SU003.get());
        }
        return ActionResult.fail(MsgCode.FA003.get());
    }
}

