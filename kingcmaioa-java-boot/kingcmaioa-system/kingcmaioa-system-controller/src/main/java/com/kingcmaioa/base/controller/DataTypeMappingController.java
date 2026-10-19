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
import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.base.entity.DataTypeEntity;
import com.kingcmaioa.base.entity.DataTypeMappingEntity;
import com.kingcmaioa.base.model.mapping.DataTypeKingcmaioaKeyVo;
import com.kingcmaioa.base.model.mapping.DataTypeMappingForm;
import com.kingcmaioa.base.model.mapping.DataTypeMappingPage;
import com.kingcmaioa.base.model.mapping.DataTypeMappingVo;
import com.kingcmaioa.base.service.DataTypeMappingService;
import com.kingcmaioa.base.service.DataTypeService;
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

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 控件映射Controller
 *
 * @author KINGCMAIOA开发平台组
 * @version v6.1.0
 * @copyright 高玥贸易有限公司
 * @date 2026-03-19
 */
@Tag(name = "控件映射", description = "DataTypeMapping")
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/system/DataTypeMapping")
public class DataTypeMappingController extends SuperController<DataTypeMappingService, DataTypeMappingEntity> {
    
    private final DataTypeMappingService dataTypeMappingService;
    
    private final DataTypeService dataTypeService;
    
    @Operation(summary = "列表")
    @SaCheckPermission("dataCenter.dataTypeMapping")
    @GetMapping
    public ActionResult<ListVO<DataTypeMappingVo>> list(DataTypeMappingPage mappingPage) {
        List<DataTypeMappingEntity> data = dataTypeMappingService.getList(mappingPage);
        List<DataTypeMappingVo> list = JsonUtil.getJsonToList(data, DataTypeMappingVo.class);
        Map<String, String> dataTypeMap = dataTypeService.getList()
                .stream()
                .collect(Collectors.toMap(DataTypeEntity::getId, DataTypeEntity::getFullName));
        
        for (DataTypeMappingVo item : list) {
            if (dataTypeMap.containsKey(item.getTypeId())) {
                item.setTypeId(dataTypeMap.get(item.getTypeId()));
            }
        }
        ListVO<DataTypeMappingVo> listVO = new ListVO<>();
        listVO.setList(list);
        return ActionResult.success(listVO);
    }
    
    @Operation(summary = "创建")
    @Parameter(name = "form", description = "新建模型", required = true)
    @SaCheckPermission("dataCenter.dataTypeMapping")
    @PostMapping
    public ActionResult<Object> create(@RequestBody DataTypeMappingForm form) {
        DataTypeMappingEntity entity = JsonUtil.getJsonToBean(form, DataTypeMappingEntity.class);
        boolean flag = dataTypeMappingService.create(entity);
        if (!flag) {
            return ActionResult.fail(MsgCode.FA101.get());
        }
        return ActionResult.success(MsgCode.SU002.get());
    }
    
    @Operation(summary = "修改")
    @Parameter(name = "id", description = "主键", required = true)
    @Parameter(name = "form", description = "修改模型", required = true)
    @SaCheckPermission("dataCenter.dataTypeMapping")
    @PutMapping("/{id}")
    public ActionResult<Object> update(@PathVariable("id") String id, @RequestBody DataTypeMappingForm form) {
        DataTypeMappingEntity entity = JsonUtil.getJsonToBean(form, DataTypeMappingEntity.class);
        boolean flag = dataTypeMappingService.update(id, entity);
        if (!flag) {
            return ActionResult.fail(MsgCode.FA102.get());
        }
        return ActionResult.success(MsgCode.SU004.get());
    }
    
    @Operation(summary = "删除")
    @Parameter(name = "id", description = "主键", required = true)
    @SaCheckPermission("dataCenter.dataTypeMapping")
    @DeleteMapping("/{id}")
    public ActionResult<Object> delete(@PathVariable("id") String id) {
        boolean flag = dataTypeMappingService.delete(id);
        if (!flag) {
            return ActionResult.fail(MsgCode.FA103.get());
        }
        return ActionResult.success(MsgCode.SU003.get());
    }
    
    @Operation(summary = "详情")
    @Parameter(name = "id", description = "主键", required = true)
    @SaCheckPermission("dataCenter.dataTypeMapping")
    @GetMapping("/{id}")
    public ActionResult<DataTypeMappingVo> info(@PathVariable("id") String id) {
        DataTypeMappingEntity entity = dataTypeMappingService.getInfo(id);
        if (entity == null) {
            return ActionResult.fail(MsgCode.FA001.get());
        }
        DataTypeMappingVo vo = JsonUtil.getJsonToBean(entity, DataTypeMappingVo.class);
        return ActionResult.success(vo);
    }
    
    @Operation(summary = "不同控件可选字段列表")
    @SaCheckPermission(value = {"dataCenter.dataTypeMapping", "onlineDev.formDesign"}, mode = SaMode.OR)
    @GetMapping("/getKeyList")
    public ActionResult<ListVO<DataTypeKingcmaioaKeyVo>> getKeyList() {
        List<DataTypeMappingEntity> data = dataTypeMappingService.getListAll();
        List<DataTypeEntity> list = dataTypeService.getList();
        
        List<DataTypeKingcmaioaKeyVo> res = new ArrayList<>();
        for (DataTypeEntity item : list) {
            DataTypeKingcmaioaKeyVo vo = new DataTypeKingcmaioaKeyVo();
            vo.setDataType(item.getEnCode());
            List<String> listKey = data.stream()
                    .filter(t -> item.getId().equals(t.getTypeId()))
                    .map(DataTypeMappingEntity::getKingcmaioaKey)
                    .collect(Collectors.toList());
            vo.setKingcmaioaKeyList(listKey);
            res.add(vo);
        }
        ListVO<DataTypeKingcmaioaKeyVo> listVO = new ListVO<>();
        listVO.setList(res);
        return ActionResult.success(listVO);
    }
}
