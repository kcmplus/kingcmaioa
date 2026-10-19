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
import com.kingcmaioa.base.entity.ScheduleNewEntity;
import com.kingcmaioa.base.entity.SysConfigEntity;
import com.kingcmaioa.base.service.BusinessCategoryService;
import com.kingcmaioa.base.service.DictionaryDataService;
import com.kingcmaioa.base.service.ScheduleNewService;
import com.kingcmaioa.base.service.SysconfigService;
import com.kingcmaioa.base.vo.DownloadVO;
import com.kingcmaioa.base.vo.PageListVO;
import com.kingcmaioa.base.vo.PaginationVO;
import com.kingcmaioa.constant.FileTypeConstant;
import com.kingcmaioa.constant.KeyConst;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.emnus.ModuleTypeEnum;
import com.kingcmaioa.exception.DataException;
import com.kingcmaioa.message.entity.AccountEntity;
import com.kingcmaioa.message.entity.IntgSupplierTplEntity;
import com.kingcmaioa.message.entity.MessageTemplateConfigEntity;
import com.kingcmaioa.message.entity.NoticeEntity;
import com.kingcmaioa.message.entity.SendConfigTemplateEntity;
import com.kingcmaioa.message.entity.SendMessageConfigEntity;
import com.kingcmaioa.message.enums.MessageTypeEnum;
import com.kingcmaioa.message.model.message.DingTalkModel;
import com.kingcmaioa.message.model.messagetemplateconfig.TemplateParamModel;
import com.kingcmaioa.message.model.send.SendConfigTemplateVo;
import com.kingcmaioa.message.model.sendmessageconfig.MsgTemplateJsonModel;
import com.kingcmaioa.message.model.sendmessageconfig.SendConfigListVO;
import com.kingcmaioa.message.model.sendmessageconfig.SendConfigTemplateModel;
import com.kingcmaioa.message.model.sendmessageconfig.SendConfigTestResultModel;
import com.kingcmaioa.message.model.sendmessageconfig.SendMessageConfigForm;
import com.kingcmaioa.message.model.sendmessageconfig.SendMessageConfigInfoVO;
import com.kingcmaioa.message.model.sendmessageconfig.SendMessageConfigListVO;
import com.kingcmaioa.message.model.sendmessageconfig.SendMessageConfigPagination;
import com.kingcmaioa.message.service.AccountService;
import com.kingcmaioa.message.service.IntgSupplierTplService;
import com.kingcmaioa.message.service.MessageTemplateConfigService;
import com.kingcmaioa.message.service.NoticeService;
import com.kingcmaioa.message.service.SendConfigTemplateService;
import com.kingcmaioa.message.service.SendMessageConfigService;
import com.kingcmaioa.message.util.TestSendConfigUtil;
import com.kingcmaioa.model.SocialsSysConfig;
import com.kingcmaioa.permission.entity.UserEntity;
import com.kingcmaioa.permission.service.UserService;
import com.kingcmaioa.util.DateUtil;
import com.kingcmaioa.util.FileExport;
import com.kingcmaioa.util.FileUtil;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.RandomUtil;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.UserProvider;
import com.kingcmaioa.workflow.service.WorkFlowApi;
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
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * 消息发送配置
 *
 * @版本： V3.2.0
 * @版权： 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @作者： KINGCMAIOA开发平台组
 * @日期： 2022-08-19
 */
@Slf4j
@RestController
@RequiredArgsConstructor
@Tag(name = "消息发送配置", description = "message")
@RequestMapping("/api/message/Send")
public class SendMessageConfigController extends SuperController<SendMessageConfigService, SendMessageConfigEntity> {
    
    private final FileExport fileExport;
    
    private final UserService userApi;
    
    private final SysconfigService sysconfigService;
    
    private final SendMessageConfigService sendMessageConfigService;
    
    private final SendConfigTemplateService sendConfigTemplateService;
    
    private final AccountService accountService;
    
    private final MessageTemplateConfigService messageTemplateConfigService;
    
    private final DictionaryDataService dictionaryDataApi;
    
    private final TestSendConfigUtil testSendConfigUtil;
    
    private final BusinessCategoryService businessCategoryService;
    
    private final IntgSupplierTplService intgSupplierTplService;
    
    private final WorkFlowApi workFlowApi;
    
    private final NoticeService noticeService;
    
    private final ScheduleNewService scheduleNewService;
    
    /**
     * 列表
     *
     * @param sendMessageConfigPagination 分页模型
     */
    @Operation(summary = "消息发送配置列表")
    @SaCheckPermission("msgCenter.sendConfig")
    @GetMapping
    public ActionResult<PageListVO<SendMessageConfigListVO>> list(
            SendMessageConfigPagination sendMessageConfigPagination) {
        List<SendMessageConfigEntity> list = sendMessageConfigService.getList(sendMessageConfigPagination, null);
        List<DictionaryDataEntity> msgSendTypeList = dictionaryDataApi.getListByTypeDataCode(KeyConst.MSG_SEND_TYPE);
        //处理id字段转名称，若无需转或者为空可删除
        UserEntity userEntity;
        List<SendMessageConfigListVO> listVO = JsonUtil.getJsonToList(list, SendMessageConfigListVO.class);
        for (SendMessageConfigListVO sendMessageConfigVO : listVO) {
            List<Map<String, String>> mapList = new ArrayList<>();
            //子表数据转换
            List<SendConfigTemplateEntity> sendConfigTemplateList = sendConfigTemplateService.getDetailListByParentId(
                    sendMessageConfigVO.getId());
            if (sendConfigTemplateList != null && !sendConfigTemplateList.isEmpty()) {
                sendConfigTemplateList = sendConfigTemplateList.stream()
                        .sorted(Comparator.comparing(SendConfigTemplateEntity::getMessageType))
                        .collect(Collectors.toList());
                List<String> typeList = sendConfigTemplateList.stream()
                        .map(SendConfigTemplateEntity::getMessageType)
                        .distinct()
                        .collect(Collectors.toList());
                if (typeList != null && !typeList.isEmpty()) {
                    for (String type : typeList) {
                        String messageType = "";
                        Map<String, String> map = new HashMap<>();
                        DictionaryDataEntity dataTypeEntity = msgSendTypeList.stream()
                                .filter(t -> t.getEnCode().equals(type))
                                .findFirst()
                                .orElse(null);
                        if (dataTypeEntity != null) {
                            messageType = dataTypeEntity.getFullName();
                            map.put("fullName", messageType);
                            map.put("type", type);
                            mapList.add(map);
                        }
                    }
                    sendMessageConfigVO.setMessageType(mapList);
                }
            }
            if (StringUtil.isNotEmpty(sendMessageConfigVO.getCreatorUserId())) {
                userEntity = userApi.getInfo(sendMessageConfigVO.getCreatorUserId());
                if (userEntity != null) {
                    sendMessageConfigVO.setCreatorUser(userEntity.getRealName() + "/" + userEntity.getAccount());
                }
            }
            String category = sendMessageConfigVO.getCategory();
            List<String> jsonToList = JsonUtil.getJsonToList(category, String.class);
            List<BusinessCategoryEntity> listByIds = businessCategoryService.getListByIds(jsonToList);
            String collect = listByIds.stream()
                    .map(BusinessCategoryEntity::getFullName)
                    .collect(Collectors.joining("-"));
            sendMessageConfigVO.setCategory(collect);
        }
        
        PageListVO<SendMessageConfigListVO> vo = new PageListVO<>();
        vo.setList(listVO);
        PaginationVO page = JsonUtil.getJsonToBean(sendMessageConfigPagination, PaginationVO.class);
        vo.setPagination(page);
        return ActionResult.success(vo);
    }
    
    /**
     * 获取发送配置下拉框
     */
    @Operation(summary = "获取发送配置下拉框")
    @GetMapping("/Selector")
    public ActionResult<PageListVO<SendMessageConfigListVO>> selector(
            SendMessageConfigPagination sendMessageConfigPagination) {
        List<SendMessageConfigEntity> list = sendMessageConfigService.getSelectorList(sendMessageConfigPagination);
        List<SendMessageConfigListVO> listVO = JsonUtil.getJsonToList(list, SendMessageConfigListVO.class);
        PageListVO<SendMessageConfigListVO> vo = new PageListVO<>();
        vo.setList(listVO);
        PaginationVO page = JsonUtil.getJsonToBean(sendMessageConfigPagination, PaginationVO.class);
        vo.setPagination(page);
        return ActionResult.success(vo);
    }
    
    /**
     * 消息发送配置弹窗列表
     *
     * @param sendMessageConfigPagination 分页模型
     */
    @Operation(summary = "消息发送配置弹窗列表")
    @GetMapping("/getSendConfigList")
    public ActionResult<PageListVO<SendConfigListVO>> getSendConfigList(
            SendMessageConfigPagination sendMessageConfigPagination) {
        if (StringUtils.isBlank(sendMessageConfigPagination.getEnabledMark())) {
            sendMessageConfigPagination.setEnabledMark("1");
        }
        if (StringUtils.isBlank(sendMessageConfigPagination.getTemplateType())) {
            sendMessageConfigPagination.setTemplateType("0");
        }
        if (StringUtils.isNotEmpty(sendMessageConfigPagination.getCategory())) {
            List<BusinessCategoryEntity> listCate = businessCategoryService.getCategoryByEncode(
                    sendMessageConfigPagination.getCategory());
            String category = listCate.stream().map(BusinessCategoryEntity::getId).collect(Collectors.joining(","));
            sendMessageConfigPagination.setCategory(StringUtil.isNotEmpty(category) ? category : "none");
        }
        List<SendMessageConfigEntity> list = sendMessageConfigService.getList(sendMessageConfigPagination, "1");
        //处理id字段转名称，若无需转或者为空可删除
        List<DictionaryDataEntity> msgSendTypeList = dictionaryDataApi.getListByTypeDataCode(KeyConst.MSG_SEND_TYPE);
        List<SendConfigListVO> listVO = JsonUtil.getJsonToList(list, SendConfigListVO.class);
        for (SendConfigListVO sendConfigVO : listVO) {
            
            //业务类别转换
            String category = sendConfigVO.getCategory();
            if (StringUtils.isNotEmpty(category)) {
                List<String> jsonToList = JsonUtil.getJsonToList(category, String.class);
                List<BusinessCategoryEntity> listByIds = businessCategoryService.getListByIds(jsonToList);
                List<String> collect = listByIds.stream()
                        .map(BusinessCategoryEntity::getFullName)
                        .collect(Collectors.toList());
                sendConfigVO.setCategory(String.join("/", collect));
            }
            
            //子表数据转换
            List<SendConfigTemplateEntity> sendConfigTemplateList = sendConfigTemplateService.getDetailListByParentId(
                    sendConfigVO.getId());
            sendConfigTemplateList = sendConfigTemplateList.stream()
                    .filter(t -> "1".equals(String.valueOf(t.getEnabledMark())))
                    .collect(Collectors.toList());
            List<SendConfigTemplateModel> modelList = JsonUtil.getJsonToList(sendConfigTemplateList,
                    SendConfigTemplateModel.class);
            for (SendConfigTemplateModel model : modelList) {
                if (modelList != null && !modelList.isEmpty()) {
                    List<TemplateParamModel> list1 = messageTemplateConfigService.getParamJson(model.getTemplateId());
                    List<MsgTemplateJsonModel> jsonModels = new ArrayList<>();
                    for (TemplateParamModel paramModel : list1) {
                        MsgTemplateJsonModel jsonModel = new MsgTemplateJsonModel();
                        jsonModel.setField(paramModel.getField());
                        jsonModel.setFieldName(paramModel.getFieldName());
                        jsonModel.setMsgTemplateId(model.getId());
                        jsonModels.add(jsonModel);
                    }
                    model.setParamJson(jsonModels);
                    MessageTemplateConfigEntity msgTemEntity = messageTemplateConfigService.getInfo(
                            model.getTemplateId());
                    if (msgTemEntity != null) {
                        model.setMsgTemplateName(msgTemEntity.getFullName());
                    }
                    if (StringUtil.isNotEmpty(model.getMessageType())) {
                        msgSendTypeList.stream()
                                .filter(t -> model.getMessageType().equals(t.getEnCode()))
                                .findFirst()
                                .ifPresent(dataTypeEntity -> model.setMessageType(dataTypeEntity.getFullName()));
                    }
                }
                sendConfigVO.setTemplateJson(modelList);
            }
        }
        
        PageListVO<SendConfigListVO> vo = new PageListVO<>();
        vo.setList(listVO);
        return ActionResult.success(vo);
    }
    
    /**
     * 创建
     *
     * @param sendMessageConfigForm 发送消息配置模型
     */
    @Operation(summary = "创建")
    @Parameter(name = "sendMessageConfigForm", description = "发送消息配置模型", required = true)
    @SaCheckPermission("msgCenter.sendConfig")
    @PostMapping
    @DSTransactional
    public ActionResult<Object> create(@RequestBody @Valid SendMessageConfigForm sendMessageConfigForm)
            throws DataException {
        boolean b = sendMessageConfigService.checkForm(sendMessageConfigForm, 0, "");
        if (b) {
            return ActionResult.fail(MsgCode.EXIST002.get());
        }
        if (!"1".equals(sendMessageConfigForm.getTemplateType()) && sendMessageConfigForm.getEnCode()
                .contains("PZXT")) {
            return ActionResult.fail(MsgCode.MSERR114.get());
        }
        String mainId = RandomUtil.uuId();
        UserInfo userInfo = UserProvider.getUser();
        SendMessageConfigEntity entity = JsonUtil.getJsonToBean(sendMessageConfigForm, SendMessageConfigEntity.class);
        entity.setCreatorUserId(userInfo.getUserId());
        entity.setCreatorTime(DateUtil.getNowDate());
        entity.setId(mainId);
        
        if (sendMessageConfigForm.getSendConfigTemplateList() != null) {
            List<SendConfigTemplateEntity> sendConfigTemplateEntities = JsonUtil.getJsonToList(
                    sendMessageConfigForm.getSendConfigTemplateList(), SendConfigTemplateEntity.class);
            // 判断配置
            checkConfig(sendConfigTemplateEntities);
            Set<String> numSet = new HashSet<>();
            for (SendConfigTemplateEntity entitys : sendConfigTemplateEntities) {
                numSet.add(entitys.getTemplateId());
                entitys.setId(RandomUtil.uuId());
                entitys.setSendConfigId(entity.getId());
                sendConfigTemplateService.save(entitys);
            }
            if (CollUtil.isNotEmpty(sendConfigTemplateEntities) && sendConfigTemplateEntities.size() != numSet.size()) {
                throw new DataException(MsgCode.MSERR123.get());
            }
        }
        entity.setCategory(JsonUtil.getObjectToString(sendMessageConfigForm.getCategory()));
        sendMessageConfigService.save(entity);
        return ActionResult.success(MsgCode.SU001.get());
    }
    
    // 判断配置问题
    private void checkConfig(List<SendConfigTemplateEntity> sendConfigTemplateEntities) {
        long dd = sendConfigTemplateEntities.stream()
                .filter(t -> MessageTypeEnum.DING_MESSAGE.getCode().equals(t.getMessageType()))
                .count();
        long qy = sendConfigTemplateEntities.stream()
                .filter(t -> MessageTypeEnum.QY_MESSAGE.getCode().equals(t.getMessageType()))
                .count();
        long fs = sendConfigTemplateEntities.stream()
                .filter(t -> MessageTypeEnum.FEISHU_MESSAGE.getCode().equals(t.getMessageType()))
                .count();
        Map<String, String> objModel = getSysConfig();
        SocialsSysConfig config = sysconfigService.getSocialsConfig();
        if (qy > 0) {
            //供应商id
            String supplierId = config.getQyhSupplierId();
            // 应用id
            String agentId = config.getQyhAgentId();
            // 同步密钥
            String syncSecret = config.getQyhSyncSecret();
            String department = config.getQyhDepartment();
            if (StringUtil.isEmpty(supplierId) || StringUtil.isEmpty(agentId) || StringUtil.isEmpty(syncSecret)
                    || StringUtil.isEmpty(department)) {
                throw new DataException(MsgCode.MSERR120.get());
            }
        }
        if (dd > 0) {
            DingTalkModel dingTalkModel = JsonUtil.getJsonToBean(objModel, DingTalkModel.class);
            //供应商id
            String supplierId = config.getDingSupplierId();
            // 钉钉应用Id
            String agentId = dingTalkModel.getDingAgentId();
            String department = config.getDingDepartment();
            if (StringUtils.isEmpty(supplierId) || StringUtils.isEmpty(agentId) || StringUtils.isEmpty(department)) {
                throw new DataException(MsgCode.MSERR119.get());
            }
        }
        if (fs > 0) {
            //供应商id
            String supplierId = config.getFsSupplierId();
            String department = config.getFsDepartment();
            if (StringUtil.isEmpty(supplierId) || StringUtil.isEmpty(department)) {
                throw new DataException(MsgCode.MSERR122.get());
            }
        }
        
        for (SendConfigTemplateEntity item : sendConfigTemplateEntities) {
            String templateId = "";
            boolean isDefaltTemp = false;
            if (!MessageTypeEnum.WEB_HOOK_MESSAGE.getCode().equals(item.getMessageType())) {
                MessageTemplateConfigEntity msgTemEntity = messageTemplateConfigService.getInfo(item.getTemplateId());
                if (msgTemEntity != null) {
                    templateId = msgTemEntity.getTemplateId();
                    isDefaltTemp = "1".equals(msgTemEntity.getEmailType());
                }
            }
            if (MessageTypeEnum.MAIL_MESSAGE.getCode().equals(item.getMessageType())) {
                check2(templateId, isDefaltTemp, MessageTypeEnum.MAIL_MESSAGE.getCode(), MsgCode.FA066.get());
            }
            if (MessageTypeEnum.SMS_MESSAGE.getCode().equals(item.getMessageType())) {
                check2(templateId, false, MessageTypeEnum.SMS_MESSAGE.getCode(), MsgCode.FA067.get());
            }
            if (MessageTypeEnum.WEB_HOOK_MESSAGE.getCode().equals(item.getMessageType())) {
                check2(templateId, true, MessageTypeEnum.WEB_HOOK_MESSAGE.getCode(), MsgCode.FA069.get());
            }
            if (MessageTypeEnum.WECHAT_MESSAGE.getCode().equals(item.getMessageType())) {
                check2(templateId, false, MessageTypeEnum.WECHAT_MESSAGE.getCode(), MsgCode.FA068.get());
            }
        }
    }
    
    private void check2(String templateId, boolean isDefaltTemp, String messageTypeCode, String msgCont) {
        AccountEntity accountEntity = null;
        // 走默认模板
        if (isDefaltTemp) {
            accountEntity = accountService.getDefaultByMessageType(messageTypeCode);
        } else {
            IntgSupplierTplEntity tplEntity = intgSupplierTplService.getById(templateId);
            if (tplEntity != null) {
                List<AccountEntity> accountEntities = accountService.getInfoBySupplierId(tplEntity.getSupplierId(),
                        messageTypeCode);
                accountEntity = CollUtil.isEmpty(accountEntities) ? null : accountEntities.get(0);
            }
        }
        if (accountEntity == null || Objects.equals(accountEntity.getEnabledMark(), 0)) {
            throw new DataException(MsgCode.FA070.get(msgCont));
        }
    }
    
    /**
     * 信息
     *
     * @param id 主键
     */
    @Operation(summary = "信息")
    @Parameter(name = "id", description = "主键", required = true)
    @GetMapping("/{id}")
    public ActionResult<SendMessageConfigInfoVO> info(@PathVariable("id") String id) {
        SendMessageConfigEntity entity = sendMessageConfigService.getInfo(id);
        SendMessageConfigInfoVO vo = JsonUtil.getJsonToBean(entity, SendMessageConfigInfoVO.class);
        if (BeanUtil.isNotEmpty(entity) && StringUtils.isNotEmpty(entity.getCategory())) {
            List<String> jsonToList = JsonUtil.getJsonToList(entity.getCategory(), String.class);
            vo.setCategory(jsonToList);
            List<BusinessCategoryEntity> listByIds = businessCategoryService.getListByIds(jsonToList);
            vo.setCategoryName(
                    listByIds.stream().map(BusinessCategoryEntity::getFullName).collect(Collectors.joining("-")));
        }
        List<DictionaryDataEntity> msgSourceTypeList = dictionaryDataApi.getListByTypeDataCode(
                KeyConst.MSG_SOURCE_TYPE);
        if (StringUtil.isNotEmpty(vo.getMessageSource())) {
            msgSourceTypeList.stream()
                    .filter(t -> vo.getMessageSource().equals(t.getEnCode()))
                    .findFirst()
                    .ifPresent(dataTypeEntity -> vo.setMessageSourceName(dataTypeEntity.getFullName()));
        }
        //子表
        List<SendConfigTemplateEntity> sendConfigTemplateList = sendMessageConfigService.getSendConfigTemplateList(id);
        List<SendConfigTemplateVo> sendConfigTemplateVos = new ArrayList<>();
        for (SendConfigTemplateEntity sendconfigtemplateEntity : sendConfigTemplateList) {
            SendConfigTemplateVo jsonToBean = JsonUtil.getJsonToBean(sendconfigtemplateEntity,
                    SendConfigTemplateVo.class);
            MessageTemplateConfigEntity messageTemplateConfigEntity = messageTemplateConfigService.getInfo(
                    sendconfigtemplateEntity.getTemplateId());
            jsonToBean.setTemplateName(messageTemplateConfigEntity.getFullName());
            sendConfigTemplateVos.add(jsonToBean);
        }
        vo.setSendConfigTemplateList(sendConfigTemplateVos);
        //副表
        return ActionResult.success(vo);
    }
    
    /**
     * 根据编码获取信息
     *
     * @param enCode 编码
     */
    @Operation(summary = "根据编码获取信息")
    @Parameter(name = "enCode", description = "编码", required = true)
    @SaCheckPermission("msgCenter.sendConfig")
    @GetMapping("/getInfoByEnCode/{enCode}")
    public ActionResult<SendMessageConfigInfoVO> getInfo(@PathVariable("enCode") String enCode) {
        SendMessageConfigEntity entity = sendMessageConfigService.getInfoByEnCode(enCode);
        SendMessageConfigInfoVO vo = JsonUtil.getJsonToBean(entity, SendMessageConfigInfoVO.class);
        //子表
        List<SendConfigTemplateEntity> sendConfigTemplateList = sendMessageConfigService.getSendConfigTemplateList(
                entity.getId());
        List<SendConfigTemplateVo> sendConfigTemplateVos = new ArrayList<>();
        for (SendConfigTemplateEntity sendconfigtemplateEntity : sendConfigTemplateList) {
            SendConfigTemplateVo jsonToBean = JsonUtil.getJsonToBean(sendconfigtemplateEntity,
                    SendConfigTemplateVo.class);
            MessageTemplateConfigEntity messageTemplateConfigEntity = messageTemplateConfigService.getInfo(
                    sendconfigtemplateEntity.getTemplateId());
            jsonToBean.setTemplateName(messageTemplateConfigEntity.getFullName());
            sendConfigTemplateVos.add(jsonToBean);
        }
        vo.setSendConfigTemplateList(sendConfigTemplateVos);
        //副表
        return ActionResult.success(vo);
    }
    
    /**
     * 表单信息(详情页)
     *
     * @param id 主键
     */
    @Operation(summary = "表单信息(详情页)")
    @Parameter(name = "id", description = "主键", required = true)
    @SaCheckPermission("msgCenter.sendConfig")
    @GetMapping("/detail/{id}")
    public ActionResult<SendMessageConfigInfoVO> detailInfo(@PathVariable("id") String id) {
        SendMessageConfigEntity entity = sendMessageConfigService.getInfo(id);
        SendMessageConfigInfoVO vo = JsonUtil.getJsonToBean(entity, SendMessageConfigInfoVO.class);
        
        //子表数据转换
        List<SendConfigTemplateEntity> sendConfigTemplateList = sendMessageConfigService.getSendConfigTemplateList(id);
        List<SendConfigTemplateVo> sendConfigTemplateVos = new ArrayList<>();
        for (SendConfigTemplateEntity sendconfigtemplateEntity : sendConfigTemplateList) {
            SendConfigTemplateVo jsonToBean = JsonUtil.getJsonToBean(sendconfigtemplateEntity,
                    SendConfigTemplateVo.class);
            MessageTemplateConfigEntity messageTemplateConfigEntity = messageTemplateConfigService.getInfo(
                    sendconfigtemplateEntity.getTemplateId());
            jsonToBean.setTemplateName(messageTemplateConfigEntity.getFullName());
            sendConfigTemplateVos.add(jsonToBean);
        }
        vo.setSendConfigTemplateList(sendConfigTemplateVos);
        return ActionResult.success(vo);
    }
    
    /**
     * 更新
     *
     * @param id                    主键
     * @param sendMessageConfigForm 发送信息配置模型
     */
    @Operation(summary = "更新")
    @Parameter(name = "id", description = "主键", required = true)
    @Parameter(name = "sendMessageConfigForm", description = "发送信息配置模型", required = true)
    @SaCheckPermission("msgCenter.sendConfig")
    @PutMapping("/{id}")
    @DSTransactional
    public ActionResult<Object> update(@PathVariable("id") String id,
            @RequestBody @Valid SendMessageConfigForm sendMessageConfigForm) throws DataException {
        
        boolean b = sendMessageConfigService.checkForm(sendMessageConfigForm, 0, sendMessageConfigForm.getId());
        if (b) {
            return ActionResult.fail(MsgCode.EXIST002.get());
        }
        if (!"1".equals(sendMessageConfigForm.getTemplateType()) && sendMessageConfigForm.getEnCode()
                .contains("PZXT")) {
            return ActionResult.fail(MsgCode.MSERR114.get());
        }
        UserInfo userInfo = UserProvider.getUser();
        SendMessageConfigEntity entity = sendMessageConfigService.getInfo(id);
        if (entity != null) {
            if (Objects.equals(entity.getEnabledMark(), 1) && Objects.equals(sendMessageConfigForm.getEnabledMark(),
                    "0")) {
                isUsed(id, true);
            }
            
            SendMessageConfigEntity subentity = JsonUtil.getJsonToBean(sendMessageConfigForm,
                    SendMessageConfigEntity.class);
            subentity.setCreatorUserId(entity.getCreatorUserId());
            subentity.setCreatorTime(entity.getCreatorTime());
            subentity.setLastModifyUserId(userInfo.getUserId());
            subentity.setLastModifyTime(DateUtil.getNowDate());
            
            //明细表数据更新
            List<SendConfigTemplateEntity> addTemplateList = new ArrayList<>();
            List<SendConfigTemplateEntity> updTemplateList = new ArrayList<>();
            List<SendConfigTemplateEntity> delTemplateList = new ArrayList<>();
            if (sendMessageConfigForm.getSendConfigTemplateList() != null) {
                List<SendConfigTemplateEntity> sendConfigTemplateEntityList = JsonUtil.getJsonToList(
                        sendMessageConfigForm.getSendConfigTemplateList(), SendConfigTemplateEntity.class);
                // 判断配置
                checkConfig(sendConfigTemplateEntityList);
                // 判重数组
                Set<String> numSet = new HashSet<>();
                for (SendConfigTemplateEntity entitys : sendConfigTemplateEntityList) {
                    numSet.add(entitys.getTemplateId());
                    SendConfigTemplateEntity templateEntity =
                            StringUtil.isNotEmpty(entitys.getId()) ? sendConfigTemplateService.getInfo(entitys.getId())
                                    : null;
                    if (templateEntity != null) {
                        templateEntity.setSendConfigId(entity.getId());
                        templateEntity.setId(entitys.getId());
                        templateEntity.setMessageType(entitys.getMessageType());
                        templateEntity.setEnabledMark(entitys.getEnabledMark());
                        templateEntity.setCreatorTime(entitys.getCreatorTime());
                        templateEntity.setCreatorUserId(entitys.getCreatorUserId());
                        templateEntity.setDescription(entitys.getDescription());
                        templateEntity.setSortCode(entitys.getSortCode());
                        templateEntity.setLastModifyTime(DateUtil.getNowDate());
                        templateEntity.setLastModifyUserId(userInfo.getUserId());
                        templateEntity.setTemplateId(entitys.getTemplateId());
                        updTemplateList.add(templateEntity);
                    } else {
                        entitys.setId(RandomUtil.uuId());
                        entitys.setSendConfigId(entity.getId());
                        entitys.setCreatorUserId(userInfo.getUserId());
                        entitys.setCreatorTime(DateUtil.getNowDate());
                        addTemplateList.add(entitys);
                    }
                }
                if (CollUtil.isNotEmpty(sendConfigTemplateEntityList)
                        && sendConfigTemplateEntityList.size() != numSet.size()) {
                    throw new DataException(MsgCode.MSERR123.get());
                }
                //删除参数记录
                List<SendConfigTemplateEntity> paramEntityList = sendConfigTemplateService.getDetailListByParentId(
                        entity.getId());
                if (paramEntityList != null) {
                    for (SendConfigTemplateEntity templateEntity : paramEntityList) {
                        SendConfigTemplateEntity templateEntity1 = sendConfigTemplateEntityList.stream()
                                .filter(t -> t.getId().equals(templateEntity.getId()))
                                .findFirst()
                                .orElse(null);
                        if (templateEntity1 == null) {
                            delTemplateList.add(templateEntity);
                        }
                    }
                }
                if (!addTemplateList.isEmpty()) {
                    sendConfigTemplateService.saveBatch(addTemplateList);
                }
                if (!updTemplateList.isEmpty()) {
                    sendConfigTemplateService.updateBatchById(updTemplateList);
                }
                if (!delTemplateList.isEmpty()) {
                    sendConfigTemplateService.removeByIds(
                            delTemplateList.stream().map(SendConfigTemplateEntity::getId).collect(Collectors.toList()));
                }
            }
            boolean b1 = sendMessageConfigService.updateById(subentity);
            if (!b1) {
                return ActionResult.fail(MsgCode.VS405.get());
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
     */
    @Operation(summary = "删除")
    @Parameter(name = "id", description = "主键", required = true)
    @SaCheckPermission("msgCenter.sendConfig")
    @DeleteMapping("/{id}")
    @DSTransactional
    public ActionResult<Object> delete(@PathVariable("id") String id) {
        SendMessageConfigEntity entity = sendMessageConfigService.getInfo(id);
        if (entity != null) {
            isUsed(id, false);
            sendMessageConfigService.delete(entity);
            QueryWrapper<SendConfigTemplateEntity> queryWrapperSendConfigTemplate = new QueryWrapper<>();
            queryWrapperSendConfigTemplate.lambda().eq(SendConfigTemplateEntity::getSendConfigId, entity.getId());
            sendConfigTemplateService.remove(queryWrapperSendConfigTemplate);
            
        }
        return ActionResult.success(MsgCode.SU003.get());
    }
    
    /**
     * 获取消息发送配置
     *
     * @param id 发送配置id
     */
    @Operation(summary = "获取消息发送配置")
    @Parameter(name = "id", description = "主键", required = true)
    @SaCheckPermission("msgCenter.sendConfig")
    @PostMapping("/getTestConfig/{id}")
    @DSTransactional
    public ActionResult<Object> getTestConfig(@PathVariable("id") String id) {
        List<SendConfigTemplateEntity> configTemplateList = sendConfigTemplateService.getConfigTemplateListByConfigId(
                id);
        List<DictionaryDataEntity> msgSendTypeList = dictionaryDataApi.getListByTypeDataCode(KeyConst.MSG_SEND_TYPE);
        if (configTemplateList != null && !configTemplateList.isEmpty()) {
            List<SendConfigTemplateModel> modelList = JsonUtil.getJsonToList(configTemplateList,
                    SendConfigTemplateModel.class);
            for (SendConfigTemplateModel model : modelList) {
                List<TemplateParamModel> list = messageTemplateConfigService.getParamJson(model.getTemplateId());
                if (list != null && !list.isEmpty()) {
                    model.setParamJson(list);
                }
                MessageTemplateConfigEntity msgTemEntity = messageTemplateConfigService.getInfo(model.getTemplateId());
                if (msgTemEntity != null) {
                    model.setMsgTemplateName(msgTemEntity.getFullName());
                }
                if (StringUtil.isNotEmpty(model.getMessageType())) {
                    msgSendTypeList.stream()
                            .filter(t -> model.getMessageType().equals(t.getEnCode()))
                            .findFirst()
                            .ifPresent(dataTypeEntity -> model.setMessageType(dataTypeEntity.getFullName()));
                }
            }
            return ActionResult.success(modelList);
        } else {
            return ActionResult.fail(MsgCode.MSERR121.get());
        }
    }
    
    /**
     * 测试消息发送配置
     *
     * @param modelList 发送配置
     */
    @Operation(summary = "测试消息发送配置")
    @Parameter(name = "modelList", description = "发送配置", required = true)
    @SaCheckPermission("msgCenter.sendConfig")
    @PostMapping("/testSendConfig")
    @DSTransactional
    public ActionResult<Object> testSendConfig(@RequestBody @Valid List<SendConfigTemplateModel> modelList) {
        UserInfo userInfo = UserProvider.getUser();
        List<SendConfigTestResultModel> resultList = new ArrayList<>();
        List<DictionaryDataEntity> msgSendTypeList = dictionaryDataApi.getListByTypeDataCode(KeyConst.MSG_SEND_TYPE);
        if (modelList != null && !modelList.isEmpty()) {
            for (SendConfigTemplateModel model : modelList) {
                SendConfigTestResultModel resultModel = new SendConfigTestResultModel();
                String result = testSendConfigUtil.sendMessage(model, userInfo);
                MessageTemplateConfigEntity msgTemEntity = messageTemplateConfigService.getInfo(model.getTemplateId());
                if (msgTemEntity != null) {
                    msgSendTypeList.stream()
                            .filter(t -> msgTemEntity.getMessageType().equals(t.getEnCode()))
                            .findFirst()
                            .ifPresent(dataTypeEntity -> resultModel.setMessageType(
                                    "消息类型：" + dataTypeEntity.getFullName()));
                    resultModel.setResult(result);
                    if (result != null) {
                        resultModel.setIsSuccess("0");
                    } else {
                        resultModel.setIsSuccess("1");
                    }
                }
                resultList.add(resultModel);
            }
        }
        return ActionResult.success(resultList);
    }
    
    /**
     * 复制
     *
     * @param id 主键
     */
    @Operation(summary = "复制")
    @Parameter(name = "id", description = "主键", required = true)
    @SaCheckPermission("msgCenter.sendConfig")
    @PostMapping("/{id}/Actions/Copy")
    @DSTransactional
    public ActionResult<Object> copy(@PathVariable("id") String id) {
        UserInfo userInfo = UserProvider.getUser();
        SendMessageConfigEntity entity = sendMessageConfigService.getInfo(id);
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
            SendMessageConfigEntity copyEntity = JsonUtil.getJsonToBean(entity, SendMessageConfigEntity.class);
            if (copyEntity.getEnCode().length() > 50 || copyEntity.getFullName().length() > 50) {
                return ActionResult.fail(MsgCode.PRI006.get());
            }
            sendMessageConfigService.create(copyEntity);
            List<SendConfigTemplateEntity> copyConfigTemplateList = new ArrayList<>();
            List<SendConfigTemplateEntity> configTemplateList = sendConfigTemplateService.getDetailListByParentId(id);
            if (configTemplateList != null && !configTemplateList.isEmpty()) {
                for (SendConfigTemplateEntity entitys : configTemplateList) {
                    entitys.setId(RandomUtil.uuId());
                    entitys.setSendConfigId(copyEntity.getId());
                    entitys.setCreatorTime(DateUtil.getNowDate());
                    entitys.setCreatorUserId(userInfo.getUserId());
                    entitys.setLastModifyTime(null);
                    entitys.setLastModifyUserId(null);
                    copyConfigTemplateList.add(entitys);
                }
            }
            sendConfigTemplateService.saveBatch(copyConfigTemplateList);
            return ActionResult.success(MsgCode.SU007.get());
        } else {
            return ActionResult.fail(MsgCode.FA004.get());
        }
    }
    
    /**
     * 导出消息发送配置
     *
     * @param id 账号配置id
     * @return ignore
     */
    @Operation(summary = "导出")
    @GetMapping("/{id}/Action/Export")
    public ActionResult<Object> export(@PathVariable String id) {
        SendMessageConfigEntity entity = sendMessageConfigService.getInfo(id);
        SendMessageConfigInfoVO vo = JsonUtil.getJsonToBean(entity, SendMessageConfigInfoVO.class);
        
        //子表数据
        List<SendConfigTemplateEntity> sendConfigTemplateList = sendMessageConfigService.getSendConfigTemplateList(id);
        List<SendConfigTemplateVo> sendConfigTemplateVos = new ArrayList<>();
        for (SendConfigTemplateEntity sendconfigtemplateEntity : sendConfigTemplateList) {
            SendConfigTemplateVo jsonToBean = JsonUtil.getJsonToBean(sendconfigtemplateEntity,
                    SendConfigTemplateVo.class);
            MessageTemplateConfigEntity messageTemplateConfigEntity = messageTemplateConfigService.getInfo(
                    sendconfigtemplateEntity.getTemplateId());
            jsonToBean.setTemplateName(messageTemplateConfigEntity.getFullName());
            sendConfigTemplateVos.add(jsonToBean);
        }
        vo.setSendConfigTemplateList(sendConfigTemplateVos);
        //导出文件
        DownloadVO downloadVO = fileExport.exportFile(vo, FileTypeConstant.TEMPORARY, entity.getFullName(),
                ModuleTypeEnum.MESSAGE_SEND_CONFIG.getTableName());
        return ActionResult.success(downloadVO);
    }
    
    /**
     * 导入账号配置
     *
     * @param multipartFile 备份json文件
     * @return 执行结果标识
     */
    @Operation(summary = "导入")
    @PostMapping(value = "/Action/Import", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ActionResult<Object> importData(@RequestPart("file") MultipartFile multipartFile) throws DataException {
        UserInfo userInfo = UserProvider.getUser();
        //判断是否为.json结尾
        if (FileUtil.existsSuffix(multipartFile, ModuleTypeEnum.MESSAGE_SEND_CONFIG.getTableName())) {
            return ActionResult.fail(MsgCode.IMP002.get());
        }
        //获取文件内容
        String fileContent = FileUtil.getFileContent(multipartFile);
        SendMessageConfigInfoVO infoVO = JsonUtil.getJsonToBean(fileContent, SendMessageConfigInfoVO.class);
        SendMessageConfigEntity entity = JsonUtil.getJsonToBean(infoVO, SendMessageConfigEntity.class);
        entity.setCreatorUserId(userInfo.getUserId());
        entity.setCreatorTime(DateUtil.getNowDate());
        if (infoVO.getSendConfigTemplateList() != null) {
            List<SendConfigTemplateEntity> sendConfigTemplateList = JsonUtil.getJsonToList(
                    infoVO.getSendConfigTemplateList(), SendConfigTemplateEntity.class);
            sendConfigTemplateService.saveBatch(sendConfigTemplateList);
        }
        return sendMessageConfigService.importData(entity);
    }
    
    public Map<String, String> getSysConfig() {
        Map<String, String> objModel = new HashMap<>();
        List<SysConfigEntity> configList = sysconfigService.getList("SysConfig");
        for (SysConfigEntity entity : configList) {
            objModel.put(entity.getFkey(), entity.getValue());
        }
        return objModel;
    }
    
    private void isUsed(String sendId, boolean isUpdate) {
        List<String> flow = workFlowApi.getSendList(sendId);
        List<NoticeEntity> notice = noticeService.getBySendId(sendId);
        List<ScheduleNewEntity> schedule = scheduleNewService.getBySendId(sendId);
        String errMsg = "";
        if (CollUtil.isNotEmpty(flow)) {
            errMsg = MsgCode.MSERR126.get();
        }
        if (CollUtil.isNotEmpty(notice)) {
            errMsg = MsgCode.MSERR128.get();
        }
        if (CollUtil.isNotEmpty(schedule)) {
            errMsg = MsgCode.MSERR127.get();
        }
        if (StringUtil.isNotEmpty(errMsg)) {
            if (isUpdate) {
                errMsg = MsgCode.MSERR124.get(errMsg);
            } else {
                errMsg = MsgCode.MSERR125.get(errMsg);
            }
            throw new DataException(errMsg);
        }
    }
}
