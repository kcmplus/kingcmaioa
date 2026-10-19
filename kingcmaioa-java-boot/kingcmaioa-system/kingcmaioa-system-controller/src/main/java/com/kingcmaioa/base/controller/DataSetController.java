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
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.base.entity.DataInterfaceVariateEntity;
import com.kingcmaioa.base.entity.DataSetEntity;
import com.kingcmaioa.base.model.datainterface.DataInterfacePage;
import com.kingcmaioa.base.model.datainterface.DitfModel;
import com.kingcmaioa.base.model.datainterface.SqlDateModel;
import com.kingcmaioa.base.model.dataset.DataSetDesModel;
import com.kingcmaioa.base.model.dataset.DataSetDesVo;
import com.kingcmaioa.base.model.dataset.DataSetFieldsForm;
import com.kingcmaioa.base.model.dataset.DataSetForm;
import com.kingcmaioa.base.model.dataset.DataSetListVO;
import com.kingcmaioa.base.model.dataset.DataSetPagination;
import com.kingcmaioa.base.model.dataset.DataSetSelectVO;
import com.kingcmaioa.base.model.dataset.DsDownloadModel;
import com.kingcmaioa.base.model.dataset.TableTreeModel;
import com.kingcmaioa.base.model.enums.DataReturnTypeEnum;
import com.kingcmaioa.base.model.enums.DataTypeEnum;
import com.kingcmaioa.base.service.DataInterfaceVariateService;
import com.kingcmaioa.base.service.DataSetService;
import com.kingcmaioa.base.util.interfaceutil.CallAssembleUtil;
import com.kingcmaioa.base.util.interfaceutil.InterfacePramUtil;
import com.kingcmaioa.base.vo.DownloadVO;
import com.kingcmaioa.base.vo.PageListVO;
import com.kingcmaioa.base.vo.PaginationVO;
import com.kingcmaioa.constant.FileTypeConstant;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.emnus.ModuleTypeEnum;
import com.kingcmaioa.util.DataFileExport;
import com.kingcmaioa.util.FileUtil;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.RandomUtil;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.UserProvider;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.StringJoiner;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * 数据集控制器
 *
 * @author KINGCMAIOA开发平台组
 * @version v5.0.0
 * @copyright 高玥贸易有限公司
 * @date 2024/5/7 10:09:18
 */
@Tag(name = "数据集", description = "DataSet")
@RestController
@RequestMapping("/api/system/Dataset")
@RequiredArgsConstructor
@Slf4j
public class DataSetController {
    
    private final DataSetService dataSetService;
    
    private final DataInterfaceVariateService variateService;
    
    private final DataFileExport fileExport;
    
    //#region +++++普通增删改查+++++
    @Operation(summary = "列表")
    @SaCheckPermission(value = {"dataCenter.dataset"}, mode = SaMode.OR)
    @GetMapping
    public ActionResult<PageListVO<DataSetListVO>> list(DataSetPagination pagination) {
        List<DataSetEntity> data = dataSetService.getList(pagination);
        List<DataSetListVO> list = JsonUtil.getJsonToList(data, DataSetListVO.class);
        // 类别转换
        list.forEach(vo -> {
            vo.setType(DataTypeEnum.getNameByCode(vo.getType()));
            vo.setReturnType(DataReturnTypeEnum.getNameByCode(vo.getReturnType()));
            if (StringUtil.isNotEmpty(UserProvider.getUser().getTenantId())) {
                vo.setTenantId(UserProvider.getUser().getTenantId());
            }
        });
        PaginationVO paginationVO = JsonUtil.getJsonToBean(pagination, PaginationVO.class);
        return ActionResult.page(list, paginationVO);
    }
    
    @Operation(summary = "创建")
    @Parameter(name = "form", description = "新建模型", required = true)
    @SaCheckPermission("dataCenter.dataset")
    @PostMapping
    public ActionResult<Object> create(@RequestBody @Valid DataSetForm form) {
        DataSetEntity entity = JsonUtil.getJsonToBean(form, DataSetEntity.class);
        if (dataSetService.isExist(null, entity.getFullName(), null)) {
            return ActionResult.fail(MsgCode.EXIST001.get());
        }
        if (dataSetService.isExist(null, null, entity.getEnCode())) {
            return ActionResult.fail(MsgCode.EXIST002.get());
        }
        boolean flag = dataSetService.create(entity);
        if (!flag) {
            return ActionResult.fail(MsgCode.FA101.get());
        }
        return ActionResult.success(MsgCode.SU002.get(), entity.getId());
    }
    
    @Operation(summary = "修改")
    @Parameter(name = "id", description = "主键", required = true)
    @Parameter(name = "form", description = "修改模型", required = true)
    @SaCheckPermission("dataCenter.dataset")
    @PutMapping("/{id}")
    public ActionResult<Object> update(@PathVariable("id") String id, @RequestBody @Valid DataSetForm form) {
        DataSetEntity entity = JsonUtil.getJsonToBean(form, DataSetEntity.class);
        if (dataSetService.isExist(id, entity.getFullName(), null)) {
            return ActionResult.fail(MsgCode.EXIST001.get());
        }
        if (dataSetService.isExist(id, null, entity.getEnCode())) {
            return ActionResult.fail(MsgCode.EXIST002.get());
        }
        boolean flag = dataSetService.update(id, entity);
        if (!flag) {
            return ActionResult.fail(MsgCode.FA102.get());
        }
        return ActionResult.success(MsgCode.SU004.get());
    }
    
    @Operation(summary = "删除")
    @Parameter(name = "id", description = "主键", required = true)
    @SaCheckPermission("dataCenter.dataset")
    @DeleteMapping("/{id}")
    public ActionResult<Object> delete(@PathVariable("id") String id) {
        DataSetEntity info = dataSetService.getInfo(id);
        if (info == null) {
            return ActionResult.fail(MsgCode.FA103.get());
        }
        boolean flag = dataSetService.delete(id);
        if (!flag) {
            return ActionResult.fail(MsgCode.FA103.get());
        }
        return ActionResult.success(MsgCode.SU003.get());
    }
    
    @Operation(summary = "详情")
    @Parameter(name = "id", description = "主键", required = true)
    @SaCheckPermission("dataCenter.dataset")
    @GetMapping("/{id}")
    public ActionResult<DataSetForm> info(@PathVariable("id") String id) {
        DataSetEntity entity = dataSetService.getInfo(id);
        if (entity == null) {
            return ActionResult.fail(MsgCode.FA001.get());
        }
        DataSetForm vo = JsonUtil.getJsonToBean(entity, DataSetForm.class);
        return ActionResult.success(vo);
    }
    
    @Operation(summary = "设计获取")
    @Parameter(name = "id", description = "主键", required = true)
    @GetMapping("/{id}/get")
    public ActionResult<DataSetDesVo> desGet(@PathVariable("id") String id) {
        DataSetEntity entity = dataSetService.getInfo(id);
        if (entity == null) {
            return ActionResult.fail(MsgCode.FA001.get());
        }
        DataSetDesVo vo = JsonUtil.getJsonToBean(entity, DataSetDesVo.class);
        //变量获取
        List<DataInterfaceVariateEntity> list = variateService.getList(id, null);
        vo.setVariateJson(JsonUtil.getObjectToString(list));
        vo.initFileds();
        return ActionResult.success(vo);
    }
    
    @Operation(summary = "设计保存")
    @Parameter(name = "id", description = "主键", required = true)
    @SaCheckPermission("dataCenter.dataset")
    @PostMapping("/{id}/save")
    public ActionResult<Object> desSave(@PathVariable("id") String id, @RequestBody DataSetDesModel form) {
        DataSetEntity entity = JsonUtil.getJsonToBean(form, DataSetEntity.class);
        boolean flag = dataSetService.update(id, entity);
        if (!flag) {
            return ActionResult.fail(MsgCode.FA102.get());
        }
        //变量写入
        variateService.saveVariateOut(id, form.getVariateJson());
        return ActionResult.success(MsgCode.SU004.get());
    }
    //#endregion
    
    //#region +++++复制导出动作+++++
    @Operation(summary = "导出")
    @Parameter(name = "id", description = "主键", required = true)
    @SaCheckPermission("dataCenter.dataset")
    @GetMapping("/{id}/Actions/Export")
    public ActionResult<Object> exportFile(@PathVariable("id") String id) {
        DataSetEntity entity = dataSetService.getInfo(id);
        DsDownloadModel model = new DsDownloadModel();
        model.setDataSetEntity(entity);
        model.setVariateEntityList(variateService.getList(id, null));
        //导出文件
        DownloadVO downloadVO = fileExport.exportFile(model, FileTypeConstant.TEMPORARY, entity.getFullName(),
                ModuleTypeEnum.SYSTEM_DATASET.getTableName());
        return ActionResult.success(downloadVO);
    }
    
    @Operation(summary = "导入")
    @SaCheckPermission("dataCenter.dataset")
    @PostMapping(value = "/Actions/Import", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ActionResult<Object> importFile(@RequestPart("file") MultipartFile multipartFile,
            @RequestParam("type") Integer type) {
        //判断是否为.json结尾
        if (FileUtil.existsSuffix(multipartFile, ModuleTypeEnum.SYSTEM_DATASET.getTableName())) {
            return ActionResult.fail(MsgCode.IMP002.get());
        }
        try {
            //读取文件内容
            String fileContent = FileUtil.getFileContent(multipartFile);
            DsDownloadModel model = JsonUtil.getJsonToBean(fileContent, DsDownloadModel.class);
            DataSetEntity entity = model.getDataSetEntity();
            StringJoiner stringJoiner = new StringJoiner("、");
            QueryWrapper<DataSetEntity> queryWrapper = new QueryWrapper<>();
            queryWrapper.lambda().eq(DataSetEntity::getId, entity.getId());
            if (dataSetService.count(queryWrapper) > 0) {
                if (Objects.equals(type, 0)) {
                    stringJoiner.add("ID");
                } else {
                    entity.setId(RandomUtil.uuId());
                }
            }
            queryWrapper = new QueryWrapper<>();
            queryWrapper.lambda().eq(DataSetEntity::getEnCode, entity.getEnCode());
            if (dataSetService.count(queryWrapper) > 0) {
                stringJoiner.add(MsgCode.IMP009.get());
            }
            queryWrapper = new QueryWrapper<>();
            queryWrapper.lambda().eq(DataSetEntity::getFullName, entity.getFullName());
            if (dataSetService.count(queryWrapper) > 0) {
                stringJoiner.add(MsgCode.IMP008.get());
            }
            if (stringJoiner.length() > 0 && ObjectUtil.equal(type, 1)) {
                String copyNum = UUID.randomUUID().toString().substring(0, 5);
                entity.setFullName(entity.getFullName() + ".副本" + copyNum);
                entity.setEnCode(entity.getEnCode() + copyNum);
            } else if (ObjectUtil.equal(type, 0) && stringJoiner.length() > 0) {
                return ActionResult.fail(stringJoiner + MsgCode.IMP007.get());
            }
            entity.setCreatorTime(new Date());
            entity.setCreatorUserId(UserProvider.getLoginUserId());
            entity.setLastModifyTime(null);
            entity.setLastModifyUserId(null);
            dataSetService.setIgnoreLogicDelete().removeById(entity);
            entity.setEnabledMark(0);
            dataSetService.setIgnoreLogicDelete().saveOrUpdate(entity);
            dataSetService.clearIgnoreLogicDelete();
            //变量列表添加
            variateService.saveList(model.getVariateEntityList(), entity.getId());
            return ActionResult.success(MsgCode.IMP001.get());
        } catch (Exception e) {
            log.error(e.getMessage(), e);
            return ActionResult.fail(MsgCode.IMP004.get());
        }
    }
    
    @Operation(summary = "复制")
    @Parameter(name = "id", description = "数据接口ID", required = true)
    @SaCheckPermission("dataCenter.dataset")
    @PostMapping("/{id}/Actions/Copy")
    public ActionResult<Object> copy(@PathVariable("id") String id) {
        String copyNum = UUID.randomUUID().toString().substring(0, 5);
        DataSetEntity entity = dataSetService.getInfo(id);
        entity.setFullName(entity.getFullName() + ".副本" + copyNum);
        if (entity.getFullName().length() > 50) {
            return ActionResult.fail(MsgCode.COPY001.get());
        }
        entity.setEnCode(entity.getEnCode() + copyNum);
        entity.setEnabledMark(0);
        dataSetService.create(entity);
        //变量列表添加
        variateService.saveList(variateService.getList(entity.getId(), null), entity.getId());
        return ActionResult.success(MsgCode.SU007.get());
    }
    //#endregion
    
    //#region +++++其他接口+++++
    @Operation(summary = "弹窗数据集选择控件列表数据")
    @GetMapping("/getList")
    public ActionResult<PageListVO<DataSetSelectVO>> getList(DataSetPagination pagination) {
        List<DataSetEntity> data = dataSetService.getList(pagination);
        List<DataSetSelectVO> list = JsonUtil.getJsonToList(data, DataSetSelectVO.class);
        // 类别转换
        list.forEach(vo -> {
            vo.setType(DataTypeEnum.getNameByCode(vo.getType()));
            vo.setReturnType(DataReturnTypeEnum.getNameByCode(vo.getReturnType()));
            vo.initFileds();
            if (StringUtil.isNotEmpty(vo.getParameterJson())) {
                List<DitfModel> ditfModels = JsonUtil.getJsonToList(vo.getParameterJson(), DitfModel.class)
                        .stream()
                        .filter(t -> !Objects.equals(t.getIsSystem(), 1))
                        .collect(Collectors.toList());
                vo.setParameterJson(JsonUtil.getObjectToString(ditfModels));
            }
        });
        PaginationVO paginationVO = JsonUtil.getJsonToBean(pagination, PaginationVO.class);
        return ActionResult.page(list, paginationVO);
    }
    
    @Operation(summary = "预览sql")
    @Parameter(name = "dateModel", description = "预览数据模型", required = true)
    @SaCheckPermission("dataCenter.dataset")
    @PostMapping("/previewSql")
    public ActionResult<String> previewSql(@RequestBody SqlDateModel dateModel) {
        return ActionResult.success(MsgCode.SU019.get(), CallAssembleUtil.getPreviewSql(dateModel));
    }
    
    @Operation(summary = "获取返回结果")
    @Parameter(name = "id", description = "数据接口ID", required = true)
    @SaCheckPermission("dataCenter.dataset")
    @PostMapping("/{id}/Actions/getRes")
    public ActionResult<Object> getRes(@PathVariable("id") String id, @RequestBody DataSetDesModel form) {
        form.setId(id);
        return ActionResult.success(dataSetService.getRes(form));
    }
    
    @Operation(summary = "接口调用获取数据")
    @Parameter(name = "id", description = "数据接口ID", required = true)
    @PostMapping("/{id}/Actions/Preview")
    public ActionResult<Object> callData(@PathVariable("id") String id,
            @RequestBody(required = false) Map<String, Object> paramMap) {
        //组装参数
        InterfacePramUtil.paramValue(paramMap);
        //调用数据
        return dataSetService.callData(id, paramMap);
    }
    
    @Operation(summary = "分页数据调用")
    @Parameter(name = "id", description = "数据接口ID", required = true)
    @PostMapping("/{id}/Actions/List")
    public ActionResult<Object> actionsList(@PathVariable("id") String id, @RequestBody DataInterfacePage page) {
        return dataSetService.actionsList(id, page);
    }
    
    @Operation(summary = "回显接口")
    @Parameter(name = "id", description = "数据接口ID", required = true)
    @PostMapping("/{id}/Actions/InfoByIds")
    public ActionResult<Object> infoByIds(@PathVariable("id") String id, @RequestBody DataInterfacePage page) {
        return ActionResult.success(dataSetService.infoByIds(id, page));
    }
    
    @Operation(summary = "获取字段")
    @PostMapping("/fields")
    public ActionResult<List<TableTreeModel>> getFields(@RequestBody DataSetFieldsForm form) {
        List<TableTreeModel> printTableFields = dataSetService.getFields(form);
        return ActionResult.success(printTableFields);
    }
    
    @Operation(summary = "获取接口参数列表下拉框")
    @Parameter(name = "id", description = "主键", required = true)
    @GetMapping("/GetParam/{id}")
    public ActionResult<Object> getSelector(@PathVariable("id") String id) {
        DataSetEntity entity = dataSetService.getInfo(id);
        if (entity != null) {
            String parameterJson = entity.getParameterJson();
            List<DitfModel> jsonToList = JsonUtil.getJsonToList(parameterJson, DitfModel.class);
            return ActionResult.success(jsonToList == null ? new ArrayList<>() : jsonToList);
        }
        return ActionResult.fail(MsgCode.FA001.get());
    }
    //#endregion
}
