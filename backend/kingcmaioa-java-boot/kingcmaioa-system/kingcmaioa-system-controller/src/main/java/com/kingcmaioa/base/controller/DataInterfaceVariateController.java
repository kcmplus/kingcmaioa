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
import com.kingcmaioa.base.Page;
import com.kingcmaioa.base.entity.DataInterfaceVariateEntity;
import com.kingcmaioa.base.entity.DataSetEntity;
import com.kingcmaioa.base.model.datainterfacevariate.DataInterfaceVariateListVO;
import com.kingcmaioa.base.model.datainterfacevariate.DataInterfaceVariateModel;
import com.kingcmaioa.base.model.datainterfacevariate.DataInterfaceVariateSelectorVO;
import com.kingcmaioa.base.model.datainterfacevariate.DataInterfaceVariateVO;
import com.kingcmaioa.base.service.DataInterfaceVariateService;
import com.kingcmaioa.base.service.DataSetService;
import com.kingcmaioa.base.vo.DownloadVO;
import com.kingcmaioa.base.vo.ListVO;
import com.kingcmaioa.config.ConfigValueUtil;
import com.kingcmaioa.constant.FileTypeConstant;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.emnus.ModuleTypeEnum;
import com.kingcmaioa.exception.DataException;
import com.kingcmaioa.permission.entity.UserEntity;
import com.kingcmaioa.permission.service.UserService;
import com.kingcmaioa.util.DataFileExport;
import com.kingcmaioa.util.FileUtil;
import com.kingcmaioa.util.JsonUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * 数据接口变量
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @date 2024-03-15 10:29
 */
@Tag(name = "数据接口变量", description = "DataInterfaceVariate")
@RestController
@RequestMapping(value = "/api/system/DataInterfaceVariate")
@RequiredArgsConstructor
public class DataInterfaceVariateController {
    
    private final DataInterfaceVariateService dataInterfaceVariateService;
    
    private final UserService userApi;
    
    private final DataSetService dataSetApi;
    
    private final DataFileExport fileExport;
    
    private final ConfigValueUtil configValueUtil;
    
    /**
     * 获取数据接口变量
     *
     * @param id 主键
     */
    @Operation(summary = "获取数据接口变量")
    @SaCheckPermission("dataCenter.dataset")
    @Parameter(name = "id", description = "自然主键")
    @GetMapping("/{id}")
    public ActionResult<ListVO<DataInterfaceVariateListVO>> list(@PathVariable("id") String id, Page page) {
        List<DataInterfaceVariateListVO> list = new ArrayList<>();
        List<DataInterfaceVariateEntity> data = dataInterfaceVariateService.getList(id, page);
        data.forEach(t -> {
            DataInterfaceVariateListVO vo = new DataInterfaceVariateListVO();
            vo.setId(t.getId());
            vo.setInterfaceId(t.getInterfaceId());
            vo.setFullName(t.getFullName());
            vo.setValue(t.getValue());
            vo.setCreatorTime(t.getCreatorTime() != null ? t.getCreatorTime().getTime() : null);
            vo.setLastModifyTime(t.getLastModifyTime() != null ? t.getLastModifyTime().getTime() : null);
            UserEntity userEntity = userApi.getInfo(t.getCreatorUserId());
            vo.setCreatorUser(userEntity != null ? userEntity.getRealName() + "/" + userEntity.getAccount() : null);
            list.add(vo);
        });
        ListVO<DataInterfaceVariateListVO> listVO = new ListVO<>();
        listVO.setList(list);
        return ActionResult.success(listVO);
    }
    
    /**
     * 下拉列表
     */
    @Operation(summary = "下拉列表")
    @SaCheckPermission(value = {"dataCenter.dataset", "dataCenter.dataService"}, mode = SaMode.OR)
    @GetMapping("/Selector")
    public ActionResult<List<DataInterfaceVariateSelectorVO>> selector() {
        List<DataInterfaceVariateEntity> data = dataInterfaceVariateService.getList(null, null);
        List<DataSetEntity> list = dataSetApi.getList(
                data.stream().map(DataInterfaceVariateEntity::getInterfaceId).collect(Collectors.toList()));
        
        List<DataInterfaceVariateSelectorVO> resList = new ArrayList<>();
        for (DataSetEntity item : list) {
            if (!Objects.equals(item.getEnabledMark(), 1)) {
                continue;
            }
            DataInterfaceVariateSelectorVO t = JsonUtil.getJsonToBean(item, DataInterfaceVariateSelectorVO.class);
            t.setParentId("-1");
            t.setType(0);
            t.setName(item.getFullName());
            List<DataInterfaceVariateEntity> variateEntityList = data.stream()
                    .filter(variateEntity -> t.getId().equals(variateEntity.getInterfaceId()))
                    .collect(Collectors.toList());
            List<DataInterfaceVariateSelectorVO> childList = new ArrayList<>();
            for (DataInterfaceVariateEntity die : variateEntityList) {
                DataInterfaceVariateSelectorVO selectorVO = JsonUtil.getJsonToBean(die,
                        DataInterfaceVariateSelectorVO.class);
                selectorVO.setParentId(t.getId());
                selectorVO.setType(1);
                selectorVO.setName(die.getFullName());
                selectorVO.setFullName(item.getEnCode() + "." + die.getFullName());
                childList.add(selectorVO);
            }
            t.setChildren(childList);
            resList.add(t);
        }
        return ActionResult.success(resList);
    }
    
    /**
     * 详情
     *
     * @param id 主键
     */
    @Operation(summary = "详情")
    @SaCheckPermission("dataCenter.dataset")
    @Parameter(name = "id", description = "自然主键")
    @GetMapping("/{id}/Info")
    public ActionResult<DataInterfaceVariateVO> info(@PathVariable("id") String id) {
        DataInterfaceVariateEntity entity = dataInterfaceVariateService.getInfo(id);
        DataInterfaceVariateVO vo = JsonUtil.getJsonToBean(entity, DataInterfaceVariateVO.class);
        return ActionResult.success(vo);
    }
    
    /**
     * 导出
     *
     * @param id 自然主键
     */
    @Operation(summary = "导出")
    @SaCheckPermission("dataCenter.dataset")
    @Parameter(name = "id", description = "自然主键")
    @GetMapping("/{id}/Actions/Export")
    public ActionResult<DownloadVO> export(@PathVariable("id") String id) {
        DataInterfaceVariateEntity entity = dataInterfaceVariateService.getInfo(id);
        DownloadVO downloadVO = fileExport.exportFile(entity, FileTypeConstant.TEMPORARY, entity.getFullName(),
                ModuleTypeEnum.SYSTEM_DATAINTEFASE_VARIATE.getTableName());
        return ActionResult.success(downloadVO);
    }
    
    /**
     * 添加
     *
     * @param dataInterfaceVariateModel 模型
     */
    @Operation(summary = "添加")
    @SaCheckPermission("dataCenter.dataset")
    @Parameter(name = "dataInterfaceVariateModel", description = "模型")
    @PostMapping
    public ActionResult<String> create(@RequestBody DataInterfaceVariateModel dataInterfaceVariateModel) {
        DataInterfaceVariateEntity entity = JsonUtil.getJsonToBean(dataInterfaceVariateModel,
                DataInterfaceVariateEntity.class);
        if (entity.getFullName().contains("@")) {
            return ActionResult.fail(MsgCode.SYS009.get());
        }
        if (dataInterfaceVariateService.isExistByFullName(entity)) {
            return ActionResult.fail(MsgCode.SYS010.get());
        }
        dataInterfaceVariateService.create(entity);
        return ActionResult.success(MsgCode.SU001.get());
    }
    
    /**
     * 修改
     *
     * @param id                        自然主键
     * @param dataInterfaceVariateModel 模型
     */
    @Operation(summary = "修改")
    @SaCheckPermission("dataCenter.dataset")
    @Parameter(name = "id", description = "自然主键")
    @Parameter(name = "dataInterfaceVariateModel", description = "模型")
    @PutMapping("/{id}")
    public ActionResult<String> update(@PathVariable("id") String id,
            @RequestBody DataInterfaceVariateModel dataInterfaceVariateModel) {
        DataInterfaceVariateEntity entity = JsonUtil.getJsonToBean(dataInterfaceVariateModel,
                DataInterfaceVariateEntity.class);
        if (entity.getFullName().contains("@")) {
            return ActionResult.fail(MsgCode.SYS009.get());
        }
        entity.setId(id);
        if (dataInterfaceVariateService.isExistByFullName(entity)) {
            return ActionResult.fail(MsgCode.SYS010.get());
        }
        dataInterfaceVariateService.update(entity);
        return ActionResult.success(MsgCode.SU004.get());
    }
    
    /**
     * 删除
     *
     * @param id 自然主键
     */
    @Operation(summary = "删除")
    @SaCheckPermission("dataCenter.dataset")
    @Parameter(name = "id", description = "自然主键")
    @DeleteMapping("/{id}")
    public ActionResult<String> delete(@PathVariable("id") String id) {
        DataInterfaceVariateEntity entity = dataInterfaceVariateService.getInfo(id);
        if (entity == null) {
            return ActionResult.fail(MsgCode.FA001.get());
        }
        dataInterfaceVariateService.delete(entity);
        return ActionResult.success(MsgCode.SU003.get());
    }
    
    /**
     * 导入
     *
     * @param multipartFile 文件
     */
    @Operation(summary = "导入")
    @SaCheckPermission("dataCenter.dataset")
    @PostMapping(value = "/Actions/Import", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ActionResult<String> delete(@RequestPart("file") MultipartFile multipartFile) {
        //判断是否为.json结尾
        if (FileUtil.existsSuffix(multipartFile, ModuleTypeEnum.SYSTEM_DATAINTEFASE_VARIATE.getTableName())) {
            return ActionResult.fail(MsgCode.IMP002.get());
        }
        //读取文件内容
        String fileContent = FileUtil.getFileContent(multipartFile);
        try {
            DataInterfaceVariateEntity entity = JsonUtil.getJsonToBean(fileContent, DataInterfaceVariateEntity.class);
            if (dataInterfaceVariateService.getInfo(entity.getId()) == null
                    && !dataInterfaceVariateService.isExistByFullName(entity)) {
                dataInterfaceVariateService.create(entity);
                return ActionResult.success(MsgCode.IMP001.get());
            }
        } catch (Exception e) {
            throw new DataException(MsgCode.IMP004.get());
        }
        return ActionResult.fail(MsgCode.IMP003.get());
    }
    
    /**
     * 复制
     *
     * @param id 自然主键
     */
    @Operation(summary = "复制")
    @SaCheckPermission("dataCenter.dataset")
    @Parameter(name = "id", description = "自然主键", required = true)
    @PostMapping("/{id}/Actions/Copy")
    public ActionResult<String> copy(@PathVariable("id") String id) {
        String copyNum = UUID.randomUUID().toString().substring(0, 5);
        DataInterfaceVariateEntity entity = dataInterfaceVariateService.getInfo(id);
        entity.setFullName(entity.getFullName() + ".副本" + copyNum);
        if (entity.getFullName().length() > 50) {
            return ActionResult.fail(MsgCode.COPY001.get());
        }
        entity.setLastModifyTime(null);
        entity.setLastModifyUserId(null);
        dataInterfaceVariateService.create(entity);
        return ActionResult.success(MsgCode.SU007.get());
    }
    
}
