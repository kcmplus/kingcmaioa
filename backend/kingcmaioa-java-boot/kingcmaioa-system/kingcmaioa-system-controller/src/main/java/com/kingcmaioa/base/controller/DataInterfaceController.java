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
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.base.entity.DataInterfaceEntity;
import com.kingcmaioa.base.entity.DictionaryDataEntity;
import com.kingcmaioa.base.model.datainterface.DataConfigJsonModel;
import com.kingcmaioa.base.model.datainterface.DataInterfaceCrForm;
import com.kingcmaioa.base.model.datainterface.DataInterfaceJsonForm;
import com.kingcmaioa.base.model.datainterface.DataInterfaceListVO;
import com.kingcmaioa.base.model.datainterface.DataInterfaceModel;
import com.kingcmaioa.base.model.datainterface.DataInterfaceTreeModel;
import com.kingcmaioa.base.model.datainterface.DataInterfaceTreeVO;
import com.kingcmaioa.base.model.datainterface.DataInterfaceVo;
import com.kingcmaioa.base.model.datainterface.PaginationDataInterface;
import com.kingcmaioa.base.model.dataset.DataSetPagination;
import com.kingcmaioa.base.model.dataset.DataSetSelectVO;
import com.kingcmaioa.base.model.enums.DataTypeEnum;
import com.kingcmaioa.base.service.DataInterfaceService;
import com.kingcmaioa.base.service.DataSetService;
import com.kingcmaioa.base.service.DictionaryDataService;
import com.kingcmaioa.base.service.DictionaryTypeService;
import com.kingcmaioa.base.util.interfaceutil.CallSqlUtil;
import com.kingcmaioa.base.util.interfaceutil.InterfacePramUtil;
import com.kingcmaioa.base.vo.DownloadVO;
import com.kingcmaioa.base.vo.PageListVO;
import com.kingcmaioa.base.vo.PaginationVO;
import com.kingcmaioa.constant.DbSensitiveConstant;
import com.kingcmaioa.constant.FileTypeConstant;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.emnus.ModuleTypeEnum;
import com.kingcmaioa.util.DataFileExport;
import com.kingcmaioa.util.FileUtil;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.ParameterUtil;
import com.kingcmaioa.util.RandomUtil;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.UserProvider;
import com.kingcmaioa.util.enums.DictionaryDataEnum;
import com.kingcmaioa.util.treeutil.SumTree;
import com.kingcmaioa.util.treeutil.TreeDotUtils;
import lombok.RequiredArgsConstructor;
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

/**
 * 数据接口
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @date 2024-03-15 10:29
 */
@Tag(name = "数据接口", description = "DataInterface")
@RestController
@RequestMapping(value = "/api/system/DataInterface")
@RequiredArgsConstructor
public class DataInterfaceController extends SuperController<DataInterfaceService, DataInterfaceEntity> {
    
    private final DataInterfaceService dataInterfaceService;
    
    private final DictionaryDataService dictionaryDataService;
    
    private final DictionaryTypeService dictionaryTypeService;
    
    private final DataFileExport fileExport;
    
    private final DataSetService dataSetService;
    
    @Operation(summary = "获取接口列表(分页)")
    @SaCheckPermission("dataCenter.dataService")
    @GetMapping
    public ActionResult<PageListVO<DataInterfaceListVO>> getList(PaginationDataInterface pagination) {
        List<DataInterfaceEntity> data = dataInterfaceService.getList(pagination, 0);
        List<DataInterfaceListVO> list = JsonUtil.getJsonToList(data, DataInterfaceListVO.class);
        // 类别转换
        list.forEach(vo -> {
            vo.setType(DataTypeEnum.getNameByCode(vo.getType()));
            if (StringUtil.isNotEmpty(UserProvider.getUser().getTenantId())) {
                vo.setTenantId(UserProvider.getUser().getTenantId());
            }
        });
        PaginationVO paginationVO = JsonUtil.getJsonToBean(pagination, PaginationVO.class);
        return ActionResult.page(list, paginationVO);
    }
    
    @Operation(summary = "弹窗数据服务选择控件列表数据")
    @GetMapping("/getList")
    public ActionResult<PageListVO<DataSetSelectVO>> getList(DataSetPagination pagination) {
        PaginationDataInterface dataInterface = JsonUtil.getJsonToBean(pagination, PaginationDataInterface.class);
        List<DataInterfaceEntity> data = dataInterfaceService.getList(dataInterface, 0);
        List<DataSetSelectVO> list = JsonUtil.getJsonToList(data, DataSetSelectVO.class);
        // 类别转换
        list.forEach(vo -> {
            vo.setType(DataTypeEnum.getNameByCode(vo.getType()));
        });
        PaginationVO paginationVO = JsonUtil.getJsonToBean(dataInterface, PaginationVO.class);
        return ActionResult.page(list, paginationVO);
    }
    
    @Operation(summary = "添加接口")
    @Parameter(name = "dataInterfaceCrForm", description = "实体模型", required = true)
    @SaCheckPermission("dataCenter.dataService")
    @PostMapping
    public ActionResult<Object> create(@RequestBody @Valid DataInterfaceCrForm form) {
        DataInterfaceEntity entity = JsonUtil.getJsonToBean(form, DataInterfaceEntity.class);
        if (dataInterfaceService.isExistByFullNameOrEnCode(entity.getId(), entity.getFullName(), null)) {
            return ActionResult.fail(MsgCode.EXIST001.get());
        }
        if (dataInterfaceService.isExistByFullNameOrEnCode(entity.getId(), null, entity.getEnCode())) {
            return ActionResult.fail(MsgCode.EXIST002.get());
        }
        dataInterfaceService.create(entity);
        return ActionResult.success(MsgCode.SYS005.get(), entity.getId());
    }
    
    @Operation(summary = "修改接口")
    @Parameter(name = "dataInterfaceUpForm", description = "实体模型", required = true)
    @Parameter(name = "id", description = "主键", required = true)
    @SaCheckPermission("dataCenter.dataService")
    @PutMapping("/{id}")
    public ActionResult<Object> update(@PathVariable("id") String id, @RequestBody @Valid DataInterfaceCrForm form) {
        DataInterfaceEntity entity = JsonUtil.getJsonToBeanEx(form, DataInterfaceEntity.class);
        if (dataInterfaceService.isExistByFullNameOrEnCode(id, entity.getFullName(), null)) {
            return ActionResult.fail(MsgCode.EXIST001.get());
        }
        if (dataInterfaceService.isExistByFullNameOrEnCode(id, null, entity.getEnCode())) {
            return ActionResult.fail(MsgCode.EXIST002.get());
        }
        boolean flag = dataInterfaceService.update(entity, id);
        if (!flag) {
            return ActionResult.fail(MsgCode.FA001.get());
        }
        return ActionResult.success(MsgCode.SU004.get());
    }
    
    private String containsSensitive(DataInterfaceEntity entity) {
        // 判断是否有敏感字
        if (entity.getType() == 1 && (entity.getAction() != null && entity.getAction() == 2)) {
            DataConfigJsonModel dataConfigJsonModel = JsonUtil.getJsonToBean(entity.getDataConfigJson(),
                    DataConfigJsonModel.class);
            String sql = dataConfigJsonModel.getSqlData().getSql();
            if (StringUtil.isNotEmpty(sql)) {
                return ParameterUtil.checkContainsSensitive(sql, DbSensitiveConstant.SENSITIVE);
            }
        }
        return "";
    }
    
    @Operation(summary = "删除接口")
    @Parameter(name = "id", description = "主键", required = true)
    @SaCheckPermission("dataCenter.dataService")
    @DeleteMapping("/{id}")
    public ActionResult<Object> delete(@PathVariable String id) {
        DataInterfaceEntity entity = dataInterfaceService.getInfo(id);
        if (entity != null) {
            dataInterfaceService.delete(entity);
            return ActionResult.success(MsgCode.SU003.get());
        }
        return ActionResult.fail(MsgCode.FA001.get());
    }
    
    @Operation(summary = "获取接口数据")
    @Parameter(name = "id", description = "主键", required = true)
    @SaCheckPermission("dataCenter.dataService")
    @GetMapping("/{id}")
    public ActionResult<DataInterfaceCrForm> getInfo(@PathVariable("id") String id) {
        DataInterfaceEntity entity = dataInterfaceService.getInfo(id);
        DataInterfaceCrForm vo = JsonUtil.getJsonToBean(entity, DataInterfaceCrForm.class);
        return ActionResult.success(vo);
    }
    
    @Operation(summary = "获取设计")
    @Parameter(name = "id", description = "主键", required = true)
    @SaCheckPermission("dataCenter.dataService")
    @GetMapping("/{id}/get")
    public ActionResult<Object> get(@PathVariable("id") String id) {
        DataInterfaceEntity entity = dataInterfaceService.getInfo(id);
        DataInterfaceVo vo = JsonUtil.getJsonToBean(entity, DataInterfaceVo.class);
        return ActionResult.success(vo);
    }
    
    @Operation(summary = "保存设计")
    @Parameter(name = "dataInterfaceCrForm", description = "实体模型", required = true)
    @SaCheckPermission("dataCenter.dataService")
    @PostMapping("/{id}/save")
    public ActionResult<Object> save(@PathVariable("id") String id, @RequestBody DataInterfaceJsonForm form) {
        DataInterfaceEntity entity = JsonUtil.getJsonToBean(form, DataInterfaceEntity.class);
        // 判断是否有敏感字
        String containsSensitive = containsSensitive(entity);
        if (StringUtil.isNotEmpty(containsSensitive)) {
            return ActionResult.fail(MsgCode.SYS006.get(containsSensitive));
        }
        DataConfigJsonModel config = JsonUtil.getJsonToBean(form.getDataConfigJson(), DataConfigJsonModel.class);
        //语句验证
        if (config != null && config.getSqlData() != null && StringUtil.isNotEmpty(config.getSqlData().getSql())) {
            CallSqlUtil.checkSaveSql(form.getAction(), config.getSqlData().getSql());
        }
        boolean flag = dataInterfaceService.update(entity, form.getId());
        if (!flag) {
            return ActionResult.fail(MsgCode.FA001.get());
        }
        return ActionResult.success(MsgCode.SU004.get());
    }
    
    @Operation(summary = "获取接口列表下拉框")
    @GetMapping("/Selector")
    public ActionResult<List<DataInterfaceTreeVO>> getSelector() {
        List<DataInterfaceTreeModel> tree = new ArrayList<>();
        List<DataInterfaceEntity> data = dataInterfaceService.getList(true);
        List<DictionaryDataEntity> dataEntityList = dictionaryDataService.getList(
                dictionaryTypeService.getInfoByEnCode(DictionaryDataEnum.SYSTEM_DATAINTERFACE.getDictionaryTypeId())
                        .getId());
        // 获取数据接口外层菜单
        for (DictionaryDataEntity dictionaryDataEntity : dataEntityList) {
            DataInterfaceTreeModel firstModel = JsonUtil.getJsonToBean(dictionaryDataEntity,
                    DataInterfaceTreeModel.class);
            firstModel.setId(dictionaryDataEntity.getId());
            firstModel.setCategory("0");
            long num = data.stream().filter(t -> t.getCategory().equals(dictionaryDataEntity.getId())).count();
            if (num > 0) {
                tree.add(firstModel);
            }
        }
        for (DataInterfaceEntity entity : data) {
            DataInterfaceTreeModel treeModel = JsonUtil.getJsonToBean(entity, DataInterfaceTreeModel.class);
            treeModel.setCategory("1");
            treeModel.setParentId(entity.getCategory());
            treeModel.setId(entity.getId());
            DictionaryDataEntity dataEntity = dictionaryDataService.getInfo(entity.getCategory());
            if (dataEntity != null) {
                tree.add(treeModel);
            }
        }
        List<SumTree<DataInterfaceTreeModel>> sumTrees = TreeDotUtils.convertListToTreeDot(tree);
        List<DataInterfaceTreeVO> list = JsonUtil.getJsonToList(sumTrees, DataInterfaceTreeVO.class);
        return ActionResult.success(list);
    }
    
    @Operation(summary = "获取接口参数列表下拉框")
    @Parameter(name = "id", description = "主键", required = true)
    @GetMapping("/GetParam/{id}")
    public ActionResult<List<DataInterfaceModel>> getParam(@PathVariable("id") String id) {
        DataInterfaceEntity entity = dataInterfaceService.getInfo(id);
        if (entity != null) {
            String parameterJson = entity.getParameterJson();
            List<DataInterfaceModel> jsonToList = JsonUtil.getJsonToList(parameterJson, DataInterfaceModel.class);
            return ActionResult.success(jsonToList == null ? new ArrayList<>() : jsonToList);
        }
        return ActionResult.fail(MsgCode.FA001.get());
    }
    
    //+++++++++++++++++++++导出导入复制+++++++++++++++++++++
    @Operation(summary = "导出数据接口数据")
    @Parameter(name = "id", description = "主键", required = true)
    @SaCheckPermission("dataCenter.dataService")
    @GetMapping("/{id}/Actions/Export")
    public ActionResult<Object> exportFile(@PathVariable("id") String id) {
        DataInterfaceEntity entity = dataInterfaceService.getInfo(id);
        //导出文件
        DownloadVO downloadVO = fileExport.exportFile(entity, FileTypeConstant.TEMPORARY, entity.getFullName(),
                ModuleTypeEnum.SYSTEM_DATAINTEFASE.getTableName());
        return ActionResult.success(downloadVO);
    }
    
    @Operation(summary = "数据接口导入功能")
    @SaCheckPermission("dataCenter.dataService")
    @PostMapping(value = "/Actions/Import", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ActionResult<Object> importFile(@RequestPart("file") MultipartFile multipartFile,
            @RequestParam("type") Integer type) {
        //判断是否为.json结尾
        if (FileUtil.existsSuffix(multipartFile, ModuleTypeEnum.SYSTEM_DATAINTEFASE.getTableName())) {
            return ActionResult.fail(MsgCode.IMP002.get());
        }
        try {
            //读取文件内容
            String fileContent = FileUtil.getFileContent(multipartFile);
            DataInterfaceEntity entity = JsonUtil.getJsonToBean(fileContent, DataInterfaceEntity.class);
            // 验证数据是否正常
            if (dictionaryDataService.getInfo(entity.getCategory()) == null) {
                return ActionResult.fail(MsgCode.IMP004.get());
            }
            StringJoiner stringJoiner = new StringJoiner("、");
            QueryWrapper<DataInterfaceEntity> queryWrapper = new QueryWrapper<>();
            queryWrapper.lambda().eq(DataInterfaceEntity::getId, entity.getId());
            if (dataInterfaceService.count(queryWrapper) > 0) {
                if (Objects.equals(type, 0)) {
                    stringJoiner.add("ID");
                } else {
                    entity.setId(RandomUtil.uuId());
                }
            }
            queryWrapper = new QueryWrapper<>();
            queryWrapper.lambda().eq(DataInterfaceEntity::getEnCode, entity.getEnCode());
            if (dataInterfaceService.count(queryWrapper) > 0) {
                stringJoiner.add(MsgCode.IMP009.get());
            }
            queryWrapper = new QueryWrapper<>();
            queryWrapper.lambda().eq(DataInterfaceEntity::getFullName, entity.getFullName());
            if (dataInterfaceService.count(queryWrapper) > 0) {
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
            dataInterfaceService.setIgnoreLogicDelete().removeById(entity);
            entity.setEnabledMark(0);
            dataInterfaceService.setIgnoreLogicDelete().saveOrUpdate(entity);
            dataInterfaceService.clearIgnoreLogicDelete();
            return ActionResult.success(MsgCode.IMP001.get());
        } catch (Exception e) {
            return ActionResult.fail(MsgCode.IMP004.get());
        }
    }
    
    @Operation(summary = "复制数据接口")
    @Parameter(name = "id", description = "数据接口ID", required = true)
    @SaCheckPermission("dataCenter.dataService")
    @PostMapping("/{id}/Actions/Copy")
    public ActionResult<Object> copy(@PathVariable("id") String id) {
        String copyNum = UUID.randomUUID().toString().substring(0, 5);
        DataInterfaceEntity entity = dataInterfaceService.getInfo(id);
        entity.setFullName(entity.getFullName() + ".副本" + copyNum);
        if (entity.getFullName().length() > 50) {
            return ActionResult.fail(MsgCode.COPY001.get());
        }
        entity.setEnCode(entity.getEnCode() + copyNum);
        entity.setEnabledMark(0);
        dataInterfaceService.create(entity);
        return ActionResult.success(MsgCode.SU007.get());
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
}
