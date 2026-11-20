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
package com.kingcmaioa.message.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.dev33.satoken.annotation.SaMode;
import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import com.baomidou.dynamic.datasource.annotation.DSTransactional;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.base.UserInfo;
import com.kingcmaioa.base.controller.SuperController;
import com.kingcmaioa.base.entity.BusinessCategoryEntity;
import com.kingcmaioa.base.entity.DictionaryDataEntity;
import com.kingcmaioa.base.service.BusinessCategoryService;
import com.kingcmaioa.base.service.DictionaryDataService;
import com.kingcmaioa.base.vo.DownloadVO;
import com.kingcmaioa.base.vo.PageListVO;
import com.kingcmaioa.base.vo.PaginationVO;
import com.kingcmaioa.constant.FileTypeConstant;
import com.kingcmaioa.constant.KeyConst;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.emnus.ModuleTypeEnum;
import com.kingcmaioa.exception.DataException;
import com.kingcmaioa.message.entity.IntgSupplierTplEntity;
import com.kingcmaioa.message.entity.MessageTemplateConfigEntity;
import com.kingcmaioa.message.entity.MsgVariableEntity;
import com.kingcmaioa.message.entity.SendConfigTemplateEntity;
import com.kingcmaioa.message.entity.TemplateParamEntity;
import com.kingcmaioa.message.mapper.MsgVariableMapper;
import com.kingcmaioa.message.model.messagetemplateconfig.MessageTemplateConfigForm;
import com.kingcmaioa.message.model.messagetemplateconfig.MessageTemplateConfigInfoVO;
import com.kingcmaioa.message.model.messagetemplateconfig.MessageTemplateConfigListVO;
import com.kingcmaioa.message.model.messagetemplateconfig.MessageTemplateConfigPagination;
import com.kingcmaioa.message.model.messagetemplateconfig.VariableModel;
import com.kingcmaioa.message.service.IntgSupplierTplService;
import com.kingcmaioa.message.service.MessageTemplateConfigService;
import com.kingcmaioa.message.service.SendConfigTemplateService;
import com.kingcmaioa.message.service.SmsFieldService;
import com.kingcmaioa.message.service.TemplateParamService;
import com.kingcmaioa.permission.entity.UserEntity;
import com.kingcmaioa.permission.service.UserService;
import com.kingcmaioa.util.DateUtil;
import com.kingcmaioa.util.FileExport;
import com.kingcmaioa.util.FileUtil;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.RandomUtil;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.UserProvider;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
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
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * 消息模板（新）
 *
 * @版本： V3.2.0
 * @版权： 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @作者： KINGCMAIOA开发平台组
 * @日期： 2022-08-18
 */
@Slf4j
@RestController
@RequiredArgsConstructor
@Tag(name = "消息模板（新）", description = "message")
@RequestMapping("/api/message/Template")
public class MessageTemplateConfigController
        extends SuperController<MessageTemplateConfigService, MessageTemplateConfigEntity> {
    
    private final FileExport fileExport;
    
    private final UserService userApi;
    
    private final MessageTemplateConfigService messageTemplateConfigService;
    
    private final TemplateParamService templateParamService;
    
    private final SmsFieldService smsFieldService;
    
    private final DictionaryDataService dictionaryDataApi;
    
    private final SendConfigTemplateService sendConfigTemplateService;
    
    private final IntgSupplierTplService intgSupplierTplService;
    
    private final BusinessCategoryService businessCategoryService;
    
    private final MsgVariableMapper msgVariableMapper;
    
    /**
     * 列表
     *
     * @param messageTemplateConfigPagination 消息模板分页模型
     */
    @Operation(summary = "列表")
    @SaCheckPermission(value = {"msgCenter.msgTemplate", "integrationCenter.sms",
            "integrationCenter.email"}, mode = SaMode.OR)
    @GetMapping
    public ActionResult<PageListVO<MessageTemplateConfigListVO>> list(
            MessageTemplateConfigPagination messageTemplateConfigPagination) {
        List<MessageTemplateConfigEntity> list = messageTemplateConfigService.getList(messageTemplateConfigPagination);
        List<DictionaryDataEntity> msgSendTypeList = dictionaryDataApi.getListByTypeDataCode(KeyConst.MSG_SEND_TYPE);
        //处理id字段转名称，若无需转或者为空可删除
        UserEntity userEntity;
        List<MessageTemplateConfigListVO> listVO = JsonUtil.getJsonToList(list, MessageTemplateConfigListVO.class);
        for (MessageTemplateConfigListVO messageTemplateNewVO : listVO) {
            //消息类型
            if (StringUtil.isNotEmpty(messageTemplateNewVO.getMessageType())) {
                msgSendTypeList.stream()
                        .filter(t -> messageTemplateNewVO.getMessageType().equals(t.getEnCode()))
                        .findFirst()
                        .ifPresent(dataTypeEntity -> messageTemplateNewVO.setMessageType(dataTypeEntity.getFullName()));
            }
            //创建人员
            if (StringUtils.isNotBlank(messageTemplateNewVO.getCreatorUserId()) && !"null".equals(
                    messageTemplateNewVO.getCreatorUserId())) {
                userEntity = userApi.getInfo(messageTemplateNewVO.getCreatorUserId());
                if (userEntity != null) {
                    messageTemplateNewVO.setCreatorUser(userEntity.getRealName() + "/" + userEntity.getAccount());
                }
            }
            //业务类别
            if (StringUtil.isNotEmpty(messageTemplateNewVO.getCategory())) {
                String category = messageTemplateNewVO.getCategory();
                List<String> jsonToList = JsonUtil.getJsonToList(category, String.class);
                if (CollUtil.isNotEmpty(jsonToList)) {
                    List<BusinessCategoryEntity> listByIds = businessCategoryService.getListByIds(jsonToList);
                    if (CollUtil.isNotEmpty(listByIds)) {
                        category = listByIds.stream()
                                .map(BusinessCategoryEntity::getFullName)
                                .collect(Collectors.joining("-"));
                        messageTemplateNewVO.setCategory(category);
                    }
                }
                
            }
        }
        
        PageListVO<MessageTemplateConfigListVO> vo = new PageListVO<>();
        vo.setList(listVO);
        PaginationVO page = JsonUtil.getJsonToBean(messageTemplateConfigPagination, PaginationVO.class);
        vo.setPagination(page);
        return ActionResult.success(vo);
    }
    
    /**
     * 创建
     *
     * @param messageTemplateConfigForm 消息模板页模型
     * @return ignore
     */
    @Operation(summary = "创建")
    @Parameter(name = "messageTemplateConfigForm", description = "消息模板页模型", required = true)
    @SaCheckPermission("msgCenter.msgTemplate")
    @PostMapping
    @DSTransactional
    public ActionResult<Object> create(@RequestBody @Valid MessageTemplateConfigForm messageTemplateConfigForm)
            throws DataException {
        boolean b = messageTemplateConfigService.checkForm(messageTemplateConfigForm, 0, "");
        if (b) {
            return ActionResult.fail(MsgCode.EXIST002.get());
        }
        if (!"1".equals(messageTemplateConfigForm.getTemplateType()) && messageTemplateConfigForm.getEnCode()
                .contains("MBXT")) {
            return ActionResult.fail(MsgCode.MSERR114.get());
        }
        if (messageTemplateConfigForm.getMsgVariableEntityList() != null && "7".equals(
                messageTemplateConfigForm.getMessageType())) {
            List<MsgVariableEntity> msgVariableEntityList = JsonUtil.getJsonToList(
                    messageTemplateConfigForm.getMsgVariableEntityList(), MsgVariableEntity.class);
            List<MsgVariableEntity> list = msgVariableEntityList.stream()
                    .filter(t -> StringUtil.isNotEmpty(String.valueOf(t.getIsTitle())) && !"null".equals(
                            String.valueOf(t.getIsTitle())) && t.getIsTitle() == 1)
                    .collect(Collectors.toList());
            if (CollUtil.isNotEmpty(list)) {
                return ActionResult.fail(MsgCode.MSERR115.get());
            }
        }
        String mainId = RandomUtil.uuId();
        UserInfo userInfo = UserProvider.getUser();
        MessageTemplateConfigEntity entity = JsonUtil.getJsonToBean(messageTemplateConfigForm,
                MessageTemplateConfigEntity.class);
        entity.setCreatorTime(DateUtil.getNowDate());
        List<String> category = messageTemplateConfigForm.getCategory();
        if (CollUtil.isNotEmpty(category)) {
            entity.setCategory(JsonUtil.getObjectToString(category));
        }
        entity.setCreatorUserId(userInfo.getUserId());
        entity.setId(mainId);
        if ("1".equals(entity.getMessageType()) && "2".equals(entity.getCategory())) {
            entity.setContent(null);
        }
        messageTemplateConfigService.save(entity);
        if (messageTemplateConfigForm.getTemplateParamList() != null) {
            List<TemplateParamEntity> templateParamList = JsonUtil.getJsonToList(
                    messageTemplateConfigForm.getTemplateParamList(), TemplateParamEntity.class);
            for (TemplateParamEntity entitys : templateParamList) {
                entitys.setId(RandomUtil.uuId());
                entitys.setTemplateId(entity.getId());
                templateParamService.save(entitys);
            }
        }
        
        if (messageTemplateConfigForm.getVariableList() != null) {
            List<VariableModel> variableList = messageTemplateConfigForm.getVariableList();
            List<MsgVariableEntity> msgVariableEntityList = JsonUtil.getJsonToList(variableList,
                    MsgVariableEntity.class);
            msgVariableEntityList = msgVariableEntityList.stream().peek(t -> {
                t.setTemplateId(entity.getId());
                String variable = t.getVariable();
                if (variable.startsWith("${") && variable.endsWith("}")) {
                    t.setVariable(variable.substring(2, variable.length() - 1));
                }
            }).collect(Collectors.toList());
            msgVariableMapper.insert(msgVariableEntityList);
        }
        
        return ActionResult.success(MsgCode.SU001.get());
    }
    
    /**
     * 信息
     *
     * @param id 主键
     * @return ignore
     */
    @Operation(summary = "信息")
    @Parameter(name = "id", description = "主键", required = true)
    @SaCheckPermission(value = {"msgCenter.msgTemplate", "integrationCenter.sms",
            "integrationCenter.email"}, mode = SaMode.OR)
    @GetMapping("/{id}")
    public ActionResult<MessageTemplateConfigInfoVO> info(@PathVariable("id") String id) {
        MessageTemplateConfigEntity entity = messageTemplateConfigService.getInfo(id);
        
        MessageTemplateConfigInfoVO vo = JsonUtil.getJsonToBean(entity, MessageTemplateConfigInfoVO.class);
        List<String> jsonToList = JsonUtil.getJsonToList(entity.getCategory(), String.class);
        vo.setCategory(jsonToList);
        StringBuilder categoryName = new StringBuilder();
        for (String s : jsonToList) {
            BusinessCategoryEntity byId = businessCategoryService.getById(s);
            if (BeanUtil.isNotEmpty(byId)) {
                String fullName = byId.getFullName();
                categoryName.append(fullName).append("-");
            }
            
        }
        categoryName = new StringBuilder(categoryName.substring(0, categoryName.length() - 1));
        vo.setCategoryName(categoryName.toString());
        
        if (BeanUtil.isNotEmpty(entity) && StringUtils.isNotEmpty(entity.getTemplateId())) {
            IntgSupplierTplEntity byId = intgSupplierTplService.getById(entity.getTemplateId());
            if (byId != null) {
                vo.setTemplateName(byId.getFullName());
            }
            
        }
        
        //子表
        List<TemplateParamEntity> baseTemplateParamList = messageTemplateConfigService.getTemplateParamList(id);
        vo.setTemplateParamList(baseTemplateParamList);
        List<MsgVariableEntity> msgVariableList = messageTemplateConfigService.getMsgVariableList(id);
        if (CollUtil.isNotEmpty(msgVariableList)) {
            msgVariableList = msgVariableList.stream().peek(t -> {
                t.setTemplateId(entity.getId());
                String variable = t.getVariable();
                if (variable.startsWith("${") && variable.endsWith("}")) {
                    return;
                } else {
                    variable = "${" + variable + "}";
                    t.setVariable(variable);
                }
            }).collect(Collectors.toList());
            
        }
        
        vo.setVariableList(CollUtil.isNotEmpty(msgVariableList) ? msgVariableList : new ArrayList<>());
        List<SendConfigTemplateEntity> list = sendConfigTemplateService.getByTemplateId(vo.getId());
        vo.setDisabled(CollUtil.isNotEmpty(list));
        return ActionResult.success(vo);
    }
    
    /**
     * 表单信息(详情页)
     *
     * @param id 主键
     * @return ignore
     */
    @Operation(summary = "表单信息(详情页)")
    @Parameter(name = "id", description = "主键", required = true)
    @SaCheckPermission("msgCenter.msgTemplate")
    @GetMapping("/detail/{id}")
    public ActionResult<MessageTemplateConfigInfoVO> detailInfo(@PathVariable("id") String id) {
        MessageTemplateConfigEntity entity = messageTemplateConfigService.getInfo(id);
        MessageTemplateConfigInfoVO vo = JsonUtil.getJsonToBean(entity, MessageTemplateConfigInfoVO.class);
        
        //子表数据转换
        List<TemplateParamEntity> baseTemplateParamList = messageTemplateConfigService.getTemplateParamList(id);
        vo.setTemplateParamList(baseTemplateParamList);
        List<MsgVariableEntity> baseSmsFieldList = messageTemplateConfigService.getMsgVariableList(id);
        vo.setMsgVariableEntityList(baseSmsFieldList);
        
        return ActionResult.success(vo);
    }
    
    /**
     * 更新
     *
     * @param id                        主键
     * @param messageTemplateConfigForm 消息模板页模型
     */
    @Operation(summary = "更新")
    @Parameter(name = "id", description = "主键", required = true)
    @Parameter(name = "messageTemplateConfigForm", description = "消息模板页模型", required = true)
    @SaCheckPermission("msgCenter.msgTemplate")
    @PutMapping("/{id}")
    @DSTransactional
    public ActionResult<Object> update(@PathVariable("id") String id,
            @RequestBody @Valid MessageTemplateConfigForm messageTemplateConfigForm) throws DataException {
        
        boolean b = messageTemplateConfigService.checkForm(messageTemplateConfigForm, 0,
                messageTemplateConfigForm.getId());
        if (b) {
            return ActionResult.fail(MsgCode.EXIST002.get());
        }
        if (!"1".equals(messageTemplateConfigForm.getTemplateType()) && messageTemplateConfigForm.getEnCode()
                .contains("MBXT")) {
            return ActionResult.fail(MsgCode.MSERR114.get());
        }
        
        //判断配置是否被引用
        if ("0".equals(String.valueOf(messageTemplateConfigForm.getEnabledMark()))
                && sendConfigTemplateService.isUsedTemplate(messageTemplateConfigForm.getId())) {
            return ActionResult.fail(MsgCode.FA049.get());
        }
        if (messageTemplateConfigForm.getVariableList() != null && "7".equals(
                messageTemplateConfigForm.getMessageType())) {
            List<MsgVariableEntity> smsFieldList = JsonUtil.getJsonToList(messageTemplateConfigForm.getVariableList(),
                    MsgVariableEntity.class);
            List<MsgVariableEntity> list = smsFieldList.stream()
                    .filter(t -> StringUtil.isNotEmpty(String.valueOf(t.getIsTitle())) && !"null".equals(
                            String.valueOf(t.getIsTitle())) && t.getIsTitle() == 1)
                    .collect(Collectors.toList());
            if (CollUtil.isNotEmpty(list)) {
                return ActionResult.fail(MsgCode.MSERR117.get());
            }
        }
        UserInfo userInfo = UserProvider.getUser();
        MessageTemplateConfigEntity entity = messageTemplateConfigService.getInfo(id);
        if (entity != null) {
            MessageTemplateConfigEntity subentity = JsonUtil.getJsonToBean(messageTemplateConfigForm,
                    MessageTemplateConfigEntity.class);
            subentity.setCreatorTime(entity.getCreatorTime());
            subentity.setCreatorUserId(entity.getCreatorUserId());
            subentity.setLastModifyTime(DateUtil.getNowDate());
            subentity.setLastModifyUserId(userInfo.getUserId());
            if ("1".equals(subentity.getMessageType()) && "2".equals(subentity.getCategory())) {
                subentity.setContent(null);
            }
            List<String> category = messageTemplateConfigForm.getCategory();
            if (CollUtil.isNotEmpty(category)) {
                subentity.setCategory(JsonUtil.getObjectToString(category));
            }
            boolean b1 = messageTemplateConfigService.updateById(subentity);
            if (!b1) {
                return ActionResult.fail(MsgCode.VS405.get());
            }
            
            //明细表数据更新
            List<TemplateParamEntity> addParamList = new ArrayList<>();
            List<TemplateParamEntity> updParamList = new ArrayList<>();
            List<TemplateParamEntity> delParamList = new ArrayList<>();
            if (messageTemplateConfigForm.getTemplateParamList() != null) {
                List<TemplateParamEntity> templateParamList = JsonUtil.getJsonToList(
                        messageTemplateConfigForm.getTemplateParamList(), TemplateParamEntity.class);
                for (TemplateParamEntity entitys : templateParamList) {
                    if (StringUtils.isNotBlank(entitys.getId()) && !"null".equals(entitys.getId())) {
                        TemplateParamEntity paramEntity = templateParamService.getInfo(entitys.getId());
                        if (paramEntity != null) {
                            paramEntity.setId(entitys.getId());
                            paramEntity.setTemplateId(entitys.getTemplateId());
                            paramEntity.setField(entitys.getField());
                            paramEntity.setFieldName(entitys.getFieldName());
                            paramEntity.setCreatorUserId(entity.getCreatorUserId());
                            paramEntity.setCreatorTime(entitys.getCreatorTime());
                            paramEntity.setLastModifyUserId(userInfo.getUserId());
                            paramEntity.setLastModifyTime(DateUtil.getNowDate());
                            updParamList.add(paramEntity);
                        }
                    } else {
                        entitys.setId(RandomUtil.uuId());
                        entitys.setTemplateId(entity.getId());
                        entitys.setCreatorUserId(userInfo.getUserId());
                        entitys.setCreatorTime(DateUtil.getNowDate());
                        addParamList.add(entitys);
                    }
                }
                
                //删除参数记录
                List<TemplateParamEntity> paramEntityList = templateParamService.getDetailListByParentId(
                        entity.getId());
                if (paramEntityList != null) {
                    for (TemplateParamEntity paramEntity : paramEntityList) {
                        TemplateParamEntity paramEntity1 = templateParamList.stream()
                                .filter(t -> t.getId().equals(paramEntity.getId()))
                                .findFirst()
                                .orElse(null);
                        if (paramEntity1 == null) {
                            delParamList.add(paramEntity);
                        }
                    }
                }
                if (addParamList != null && !addParamList.isEmpty()) {
                    templateParamService.saveBatch(addParamList);
                }
                if (updParamList != null && !updParamList.isEmpty()) {
                    templateParamService.updateBatchById(updParamList);
                }
                if (delParamList != null && !delParamList.isEmpty()) {
                    templateParamService.removeByIds(
                            delParamList.stream().map(TemplateParamEntity::getId).collect(Collectors.toList()));
                }
            }
            
            //短信参数明细表数据更新
            List<MsgVariableEntity> addSmsList = new ArrayList<>();
            List<MsgVariableEntity> updSmsList = new ArrayList<>();
            List<MsgVariableEntity> delSmsList = new ArrayList<>();
            if (messageTemplateConfigForm.getVariableList() != null) {
                List<MsgVariableEntity> smsFieldList = JsonUtil.getJsonToList(
                        messageTemplateConfigForm.getVariableList(), MsgVariableEntity.class);
                for (MsgVariableEntity entitys : smsFieldList) {
                    if (StringUtils.isNotBlank(entitys.getId()) && !"null".equals(entitys.getId())) {
                        MsgVariableEntity msgVariableEntity = smsFieldService.getInfo(entitys.getId());
                        if (msgVariableEntity != null) {
                            msgVariableEntity.setId(entitys.getId());
                            msgVariableEntity.setTemplateId(entity.getId());
                            msgVariableEntity.setFieldId(entitys.getFieldId());
                            msgVariableEntity.setField(entitys.getField());
                            String variable = entitys.getVariable();
                            if (variable.startsWith("${") && variable.endsWith("}")) {
                                msgVariableEntity.setVariable(variable.substring(2, variable.length() - 1));
                            } else {
                                msgVariableEntity.setVariable(variable);
                            }
                            msgVariableEntity.setCreatorTime(entitys.getCreatorTime());
                            msgVariableEntity.setCreatorUserId(entitys.getCreatorUserId());
                            msgVariableEntity.setLastModifyTime(DateUtil.getNowDate());
                            msgVariableEntity.setLastModifyUserId(userInfo.getUserId());
                            msgVariableEntity.setIsTitle(entitys.getIsTitle());
                            updSmsList.add(msgVariableEntity);
                        }
                    } else {
                        entitys.setId(RandomUtil.uuId());
                        entitys.setTemplateId(entity.getId());
                        entitys.setCreatorTime(DateUtil.getNowDate());
                        entitys.setCreatorUserId(userInfo.getUserId());
                        addSmsList.add(entitys);
                    }
                }
                //删除短信参数明细表
                List<MsgVariableEntity> msgVariableEntityList = smsFieldService.getDetailListByParentId(entity.getId());
                if (msgVariableEntityList != null && !msgVariableEntityList.isEmpty()) {
                    for (MsgVariableEntity msgVariableEntity : msgVariableEntityList) {
                        MsgVariableEntity msgVariableEntity1 = smsFieldList.stream()
                                .filter(t -> t.getId().equals(msgVariableEntity.getId()))
                                .findFirst()
                                .orElse(null);
                        if (msgVariableEntity1 == null) {
                            delSmsList.add(msgVariableEntity);
                        }
                    }
                }
                if (CollUtil.isNotEmpty(addSmsList)) {
                    smsFieldService.saveBatch(addSmsList);
                }
                if (CollUtil.isNotEmpty(updSmsList)) {
                    smsFieldService.updateBatchById(updSmsList);
                }
                if (CollUtil.isNotEmpty(delSmsList)) {
                    smsFieldService.removeByIds(
                            delSmsList.stream().map(MsgVariableEntity::getId).collect(Collectors.toList()));
                }
            }
            return ActionResult.success(MsgCode.SU004.get());
        } else {
            return ActionResult.fail(MsgCode.FA002.get());
        }
    }
    
    /**
     * 删除
     *
     * @param id 主键
     * @return ignore
     */
    @Operation(summary = "删除")
    @Parameter(name = "id", description = "主键", required = true)
    @SaCheckPermission("msgCenter.msgTemplate")
    @DeleteMapping("/{id}")
    @DSTransactional
    public ActionResult<Object> delete(@PathVariable("id") String id) {
        MessageTemplateConfigEntity entity = messageTemplateConfigService.getInfo(id);
        if (entity != null) {
            if (sendConfigTemplateService.isUsedTemplate(entity.getId())) {
                return ActionResult.fail(MsgCode.FA050.get());
            }
            messageTemplateConfigService.delete(entity);
            QueryWrapper<TemplateParamEntity> queryWrapperTemplateParam = new QueryWrapper<>();
            queryWrapperTemplateParam.lambda().eq(TemplateParamEntity::getTemplateId, entity.getId());
            templateParamService.remove(queryWrapperTemplateParam);
            QueryWrapper<MsgVariableEntity> queryWrapperSmsField = new QueryWrapper<>();
            queryWrapperSmsField.lambda().eq(MsgVariableEntity::getTemplateId, entity.getId());
            smsFieldService.remove(queryWrapperSmsField);
            
        }
        return ActionResult.success(MsgCode.SU003.get());
    }
    
    /**
     * 开启或禁用
     */
    @Operation(summary = "开启或禁用")
    @Parameter(name = "id", description = "主键", required = true)
    @SaCheckPermission("msgCenter.msgTemplate")
    @PostMapping("/unable/{id}")
    @DSTransactional
    public ActionResult<Object> unable(@PathVariable("id") String id) {
        MessageTemplateConfigEntity entity = messageTemplateConfigService.getInfo(id);
        if (entity != null) {
            if ("1".equals(String.valueOf(entity.getEnabledMark()))) {
                entity.setEnabledMark(0);
                return ActionResult.success(MsgCode.WF027.get());
            } else {
                //判断是否被引用
                
                entity.setEnabledMark(1);
                return ActionResult.success(MsgCode.WF026.get());
            }
        } else {
            return ActionResult.fail(MsgCode.FA007.get());
        }
    }
    
    /**
     * 复制
     */
    @Operation(summary = "复制")
    @Parameter(name = "id", description = "主键", required = true)
    @SaCheckPermission("msgCenter.msgTemplate")
    @PostMapping("/{id}/Actions/Copy")
    @DSTransactional
    public ActionResult<Object> copy(@PathVariable("id") String id) {
        UserInfo userInfo = UserProvider.getUser();
        MessageTemplateConfigEntity entity = messageTemplateConfigService.getInfo(id);
        if (entity != null) {
            entity.setEnabledMark(0);
            String copyNum = UUID.randomUUID().toString().substring(0, 5);
            entity.setFullName(entity.getFullName() + ".副本" + copyNum);
            entity.setEnCode(entity.getEnCode() + copyNum);
            entity.setCreatorTime(DateUtil.getNowDate());
            entity.setCreatorUserId(userInfo.getUserId());
            entity.setLastModifyTime(null);
            entity.setLastModifyUserId(null);
            entity.setTemplateType("0");
            entity.setId(RandomUtil.uuId());
            MessageTemplateConfigEntity copyEntity = JsonUtil.getJsonToBean(entity, MessageTemplateConfigEntity.class);
            if (copyEntity.getEnCode().length() > 50 || copyEntity.getFullName().length() > 50) {
                return ActionResult.fail(MsgCode.PRI006.get());
            }
            messageTemplateConfigService.create(copyEntity);
            List<TemplateParamEntity> copyParamList = new ArrayList<>();
            List<TemplateParamEntity> baseParamList = templateParamService.getDetailListByParentId(id);
            if (baseParamList != null && !baseParamList.isEmpty()) {
                for (TemplateParamEntity entitys : baseParamList) {
                    entitys.setId(RandomUtil.uuId());
                    entitys.setTemplateId(copyEntity.getId());
                    entitys.setCreatorTime(DateUtil.getNowDate());
                    entitys.setCreatorUserId(userInfo.getUserId());
                    entitys.setLastModifyTime(null);
                    entitys.setLastModifyUserId(null);
                    copyParamList.add(entitys);
                }
            }
            templateParamService.saveBatch(copyParamList);
            List<MsgVariableEntity> copySmsList = new ArrayList<>();
            List<MsgVariableEntity> baseSmsFieldList = smsFieldService.getDetailListByParentId(id);
            if (baseSmsFieldList != null && !baseSmsFieldList.isEmpty()) {
                for (MsgVariableEntity entitys : baseSmsFieldList) {
                    entitys.setId(RandomUtil.uuId());
                    entitys.setTemplateId(copyEntity.getId());
                    entitys.setCreatorTime(DateUtil.getNowDate());
                    entitys.setCreatorUserId(userInfo.getUserId());
                    entitys.setLastModifyTime(null);
                    entitys.setLastModifyUserId(null);
                    copySmsList.add(entitys);
                }
            }
            smsFieldService.saveBatch(copySmsList);
            return ActionResult.success(MsgCode.SU007.get());
        } else {
            return ActionResult.fail(MsgCode.FA004.get());
        }
    }
    
    /**
     * 导出消息模板
     *
     * @param id 消息模板id
     * @return ignore
     */
    @Operation(summary = "导出")
    @GetMapping("/{id}/Action/Export")
    public ActionResult<Object> export(@PathVariable String id) {
        MessageTemplateConfigEntity entity = messageTemplateConfigService.getInfo(id);
        MessageTemplateConfigInfoVO vo = JsonUtil.getJsonToBean(entity, MessageTemplateConfigInfoVO.class);
        //子表
        List<TemplateParamEntity> baseTemplateParamList = messageTemplateConfigService.getTemplateParamList(id);
        vo.setTemplateParamList(baseTemplateParamList);
        List<MsgVariableEntity> baseSmsFieldList = messageTemplateConfigService.getMsgVariableList(id);
        vo.setMsgVariableEntityList(baseSmsFieldList);
        //导出文件
        DownloadVO downloadVO = fileExport.exportFile(vo, FileTypeConstant.TEMPORARY, entity.getFullName(),
                ModuleTypeEnum.MESSAGE_TEMPLATE.getTableName());
        return ActionResult.success(downloadVO);
    }
    
    /**
     * 导入消息模板
     *
     * @param multipartFile 备份json文件
     * @return 执行结果标识
     */
    @Operation(summary = "导入")
    @PostMapping(value = "/Action/Import", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ActionResult<Object> importData(@RequestPart("file") MultipartFile multipartFile) throws DataException {
        UserInfo userInfo = UserProvider.getUser();
        //判断是否为.json结尾
        if (FileUtil.existsSuffix(multipartFile, ModuleTypeEnum.MESSAGE_TEMPLATE.getTableName())) {
            return ActionResult.fail(MsgCode.IMP002.get());
        }
        //获取文件内容
        String fileContent = FileUtil.getFileContent(multipartFile);
        MessageTemplateConfigInfoVO infoVO = JsonUtil.getJsonToBean(fileContent, MessageTemplateConfigInfoVO.class);
        MessageTemplateConfigEntity entity = JsonUtil.getJsonToBean(infoVO, MessageTemplateConfigEntity.class);
        entity.setCreatorUserId(userInfo.getUserId());
        entity.setCreatorTime(DateUtil.getNowDate());
        //子表数据导入
        if (infoVO.getTemplateParamList() != null && !infoVO.getTemplateParamList().isEmpty()) {
            List<TemplateParamEntity> templateParamList = JsonUtil.getJsonToList(infoVO.getTemplateParamList(),
                    TemplateParamEntity.class);
            templateParamService.saveBatch(templateParamList);
        }
        if (infoVO.getMsgVariableEntityList() != null && !infoVO.getMsgVariableEntityList().isEmpty()) {
            List<MsgVariableEntity> smsFieldList = JsonUtil.getJsonToList(infoVO.getMsgVariableEntityList(),
                    MsgVariableEntity.class);
            smsFieldService.saveBatch(smsFieldList);
        }
        return messageTemplateConfigService.importData(entity);
    }
    
}
