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
import cn.hutool.core.collection.CollUtil;
import com.alibaba.fastjson2.JSONObject;
import com.baomidou.dynamic.datasource.annotation.DSTransactional;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.base.UserInfo;
import com.kingcmaioa.base.controller.SuperController;
import com.kingcmaioa.base.entity.DictionaryDataEntity;
import com.kingcmaioa.base.entity.MessageTemplateEntity;
import com.kingcmaioa.base.entity.SuperBaseEntity;
import com.kingcmaioa.base.service.DictionaryDataService;
import com.kingcmaioa.base.service.MessageTemplateService;
import com.kingcmaioa.base.vo.DownloadVO;
import com.kingcmaioa.base.vo.PageListVO;
import com.kingcmaioa.base.vo.PaginationVO;
import com.kingcmaioa.constant.FileTypeConstant;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.emnus.ModuleTypeEnum;
import com.kingcmaioa.exception.DataException;
import com.kingcmaioa.message.entity.AccountEntity;
import com.kingcmaioa.message.entity.IntgSupplierEntity;
import com.kingcmaioa.message.entity.IntgSupplierTplEntity;
import com.kingcmaioa.message.enums.MessageEnum;
import com.kingcmaioa.message.model.accountconfig.AccountConfigCrModel;
import com.kingcmaioa.message.model.accountconfig.AccountConfigForm;
import com.kingcmaioa.message.model.accountconfig.AccountConfigInfoVO;
import com.kingcmaioa.message.model.accountconfig.AccountConfigListVO;
import com.kingcmaioa.message.model.accountconfig.AccountConfigPagination;
import com.kingcmaioa.message.model.accountconfig.AccountModel;
import com.kingcmaioa.message.model.message.EmailModel;
import com.kingcmaioa.message.model.supplier.IntgSupplierInfoVo;
import com.kingcmaioa.message.service.AccountService;
import com.kingcmaioa.message.service.IntgSupplierService;
import com.kingcmaioa.message.service.IntgSupplierTplService;
import com.kingcmaioa.message.service.SendConfigTemplateService;
import com.kingcmaioa.message.service.WechatUserService;
import com.kingcmaioa.message.util.EmailUtil;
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

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * 账号配置功能
 * <p>
 *
 * @version V3.2.0 @copyright 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>） @author KINGCMAIOA开发平台组
 * @date 2024-08-18
 */
@Slf4j
@RestController
@RequiredArgsConstructor
@Tag(name = "配置功能", description = "message")
@RequestMapping("/api/message/Account")
public class AccountController extends SuperController<AccountService, AccountEntity> {
    
    private final FileExport fileExport;
    
    private final UserService userApi;
    
    private final AccountService accountService;
    
    private final WechatUserService wechatUserService;
    
    private final DictionaryDataService dictionaryDataApi;
    
    private final SendConfigTemplateService sendConfigTemplateService;
    
    private final IntgSupplierService intgSupplierService;
    
    private final IntgSupplierTplService intgSupplierTplService;
    
    private final MessageTemplateService messageTemplateService;
    
    /**
     * 列表
     *
     * @param accountConfigPagination 账号配置分页模型
     */
    @Operation(summary = "列表")
    @SaCheckPermission(value = {"integrationCenter.sms", "integrationCenter.email", "integrationCenter.weChatMp",
            "integrationCenter.webhook"}, mode = SaMode.OR)
    @GetMapping
    public ActionResult<PageListVO<AccountConfigListVO>> list(AccountConfigPagination accountConfigPagination) {
        List<AccountEntity> list = accountService.getList(accountConfigPagination);
        List<IntgSupplierEntity> intgSupplierEntities = intgSupplierService.list();
        List<DictionaryDataEntity> webHookList = dictionaryDataApi.getListByTypeDataCode("msgWebHookSendType");
        //处理id字段转名称，若无需转或者为空可删除
        List<AccountConfigListVO> listVO = list.stream().map(t -> {
            AccountConfigListVO jsonToBean = JsonUtil.getJsonToBean(t, AccountConfigListVO.class);
            if (jsonToBean != null && null != t.getSupplierId()) {
                intgSupplierEntities.stream()
                        .filter(m -> m.getId().equals(t.getSupplierId()))
                        .findFirst()
                        .ifPresent(n -> jsonToBean.setFullName(n.getFullName()));
            }
            if (null != jsonToBean && null != jsonToBean.getCategory()) {
                String category = jsonToBean.getCategory();
                if (!category.equals(MessageEnum.SMTP.getCode())) {
                    String categoryName = Objects.requireNonNull(MessageEnum.getByCode(category)).getCategoryName();
                    jsonToBean.setCategory(categoryName);
                }
                
            }
            
            //webhook类型
            if (jsonToBean.getWebhookType() != null) {
                webHookList.stream()
                        .filter(m -> jsonToBean.getWebhookType().equals(m.getEnCode()))
                        .findFirst()
                        .ifPresent(dataTypeEntity -> jsonToBean.setWebhookType(dataTypeEntity.getFullName()));
            }
            
            if (StringUtil.isNotEmpty(jsonToBean.getCreatorUserId())) {
                UserEntity user = userApi.getInfo(jsonToBean.getCreatorUserId());
                if (user != null) {
                    jsonToBean.setCreatorUser(user.getRealName() + "/" + user.getAccount());
                }
            }
            return jsonToBean;
        }).collect(Collectors.toList());
        PageListVO<AccountConfigListVO> vo = new PageListVO<>();
        vo.setList(listVO);
        PaginationVO page = JsonUtil.getJsonToBean(accountConfigPagination, PaginationVO.class);
        vo.setPagination(page);
        return ActionResult.success(vo);
    }
    
    @Operation(summary = "设为默认")
    @PutMapping("/setdefault")
    public ActionResult<Object> setDefault(@RequestBody AccountModel model) {
        accountService.setDefault(model);
        return ActionResult.success(MsgCode.SU005.get());
    }
    
    /**
     * 创建
     *
     * @param accountConfigCrModel 新建账号配置模型
     * @return ignore
     */
    @Operation(summary = "新建")
    @Parameter(name = "accountConfigForm", description = "新建账号配置模型")
    @SaCheckPermission(value = {"integrationCenter.sms", "integrationCenter.email", "integrationCenter.weChatMp",
            "integrationCenter.webhook"}, mode = SaMode.OR)
    @PostMapping
    @DSTransactional
    public ActionResult<Object> create(@RequestBody @Valid AccountConfigCrModel accountConfigCrModel)
            throws DataException {
        boolean b = accountService.checkForm(accountConfigCrModel, 0, accountConfigCrModel.getType(), "");
        if (b) {
            return ActionResult.fail(MsgCode.EXIST002.get());
        }
        boolean c = accountService.checkGzhId(accountConfigCrModel.getAppKey(), 0, "7", "");
        if ("7".equals(accountConfigCrModel.getType()) && c) {
            return ActionResult.fail(MsgCode.FA048.get());
        }
        String mainId = RandomUtil.uuId();
        UserInfo userInfo = UserProvider.getUser();
        AccountEntity entity = JsonUtil.getJsonToBean(accountConfigCrModel, AccountEntity.class);
        if (accountConfigCrModel.getMessageType() != null) {
            entity.setMessageType(String.valueOf(accountConfigCrModel.getMessageType()));
        }
        // 公众号等账号：未传编码/名称时回填供应商，供 WechatOpen 回调 URL 使用
        fillAccountFromSupplier(entity, accountConfigCrModel.getSupplierId());
        entity.setCreatorTime(DateUtil.getNowDate());
        entity.setCreatorUserId(userInfo.getUserId());
        entity.setId(mainId);
        accountService.save(entity);
        return ActionResult.success(MsgCode.SU001.get());
    }
    
    /**
     * 账号未填写编码/名称时，使用关联供应商的编码与名称。
     */
    private void fillAccountFromSupplier(AccountEntity entity, String supplierId) {
        if (StringUtils.isBlank(supplierId)) {
            return;
        }
        IntgSupplierInfoVo supplier = intgSupplierService.getInfo(supplierId);
        if (supplier == null) {
            return;
        }
        if (StringUtils.isBlank(entity.getEnCode()) && StringUtils.isNotBlank(supplier.getEnCode())) {
            entity.setEnCode(supplier.getEnCode());
        }
        if (StringUtils.isBlank(entity.getFullName()) && StringUtils.isNotBlank(supplier.getFullName())) {
            entity.setFullName(supplier.getFullName());
        }
        if (StringUtils.isBlank(entity.getCategory()) && StringUtils.isNotBlank(supplier.getCategory())) {
            entity.setCategory(supplier.getCategory());
        }
    }
    
    /**
     * 信息
     *
     * @param id 主键
     * @return ignore
     */
    @Operation(summary = "信息")
    @GetMapping("/{id}")
    @Parameter(name = "id", description = "主键", required = true)
    @SaCheckPermission(value = {"integrationCenter.sms", "integrationCenter.email", "integrationCenter.weChatMp",
            "integrationCenter.webhook"}, mode = SaMode.OR)
    public ActionResult<AccountConfigInfoVO> info(@PathVariable("id") String id) {
        AccountEntity entity = accountService.getInfo(id);
        AccountConfigInfoVO vo = JsonUtil.getJsonToBean(entity, AccountConfigInfoVO.class);
        List<IntgSupplierTplEntity> tplEntities = intgSupplierTplService.getListBySupplierId(vo.getSupplierId(),
                entity.getMessageType());
        vo.setIsEditor(true);
        if (CollUtil.isNotEmpty(tplEntities)) {
            List<MessageTemplateEntity> listByTemplateIds = messageTemplateService.getListByTemplateIds(
                    tplEntities.stream().map(SuperBaseEntity::getId).collect(Collectors.toList()),
                    entity.getMessageType());
            vo.setIsEditor(!CollUtil.isNotEmpty(listByTemplateIds));
        }
        
        if (entity.getSupplierId() != null) {
            IntgSupplierInfoVo info = intgSupplierService.getInfo(entity.getSupplierId());
            if (StringUtils.isNotEmpty(info.getFullName())) {
                vo.setFullName(info.getFullName());
            }
            
        }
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
    @SaCheckPermission(value = {"integrationCenter.sms", "integrationCenter.email", "integrationCenter.weChatMp",
            "integrationCenter.webhook"}, mode = SaMode.OR)
    @GetMapping("/detail/{id}")
    public ActionResult<AccountConfigInfoVO> detailInfo(@PathVariable("id") String id) {
        return info(id);
    }
    
    /**
     * 同步公众号粉丝 openId 到系统（按 unionId 匹配个人中心微信绑定）
     */
    @Operation(summary = "同步公众号粉丝绑定")
    @Parameter(name = "id", description = "公众号账号配置主键", required = true)
    @SaCheckPermission("integrationCenter.weChatMp")
    @PostMapping("/syncWechatUsers/{id}")
    public ActionResult<Object> syncWechatUsers(@PathVariable("id") String id) {
        return ActionResult.success(wechatUserService.syncFollowersByAccountId(id));
    }
    
    /**
     * 更新
     *
     * @param id                   主键
     * @param accountConfigCrModel 修改账号配置模型
     * @return ignore
     */
    @Operation(summary = "更新")
    @PutMapping("/{id}")
    @Parameter(name = "id", description = "主键", required = true)
    @Parameter(name = "accountConfigForm", description = "修改账号配置模型", required = true)
    @SaCheckPermission(value = {"integrationCenter.sms", "integrationCenter.email", "integrationCenter.weChatMp",
            "integrationCenter.webhook"}, mode = SaMode.OR)
    @DSTransactional
    public ActionResult<Object> update(@PathVariable("id") String id,
            @RequestBody @Valid AccountConfigCrModel accountConfigCrModel) throws DataException {
        
        boolean b = accountService.checkForm(accountConfigCrModel, 0, accountConfigCrModel.getType(),
                accountConfigCrModel.getId());
        if (b) {
            return ActionResult.fail(MsgCode.EXIST002.get());
        }
        boolean c = accountService.checkGzhId(accountConfigCrModel.getAppKey(), 0, "7", id);
        if ("7".equals(accountConfigCrModel.getType()) && c) {
            return ActionResult.fail(MsgCode.FA048.get());
        }
        boolean isUsed = false;
        if (!accountConfigCrModel.getCategory().equals(MessageEnum.SMTP.getCode())) {
            Integer messageType = accountConfigCrModel.getMessageType();
            String supplierId = accountConfigCrModel.getSupplierId();
            List<IntgSupplierTplEntity> tplEntities = intgSupplierTplService.getListBySupplierId(supplierId,
                    messageType.toString());
            if (CollUtil.isNotEmpty(tplEntities)) {
                List<MessageTemplateEntity> listByTemplateIds = messageTemplateService.getListByTemplateIds(
                        tplEntities.stream().map(IntgSupplierTplEntity::getId).collect(Collectors.toList()),
                        messageType.toString());
                if (CollUtil.isNotEmpty(listByTemplateIds)) {
                    isUsed = true;
                }
            }
        }
        
        //判断配置是否被引用
        if (Objects.equals(0, accountConfigCrModel.getEnabledMark()) && isUsed) {
            return ActionResult.fail(MsgCode.FA049.get());
        }
        UserInfo userInfo = UserProvider.getUser();
        AccountEntity entity = accountService.getInfo(id);
        if (entity != null) {
            if (entity.getEnabledMark() == 1 && accountConfigCrModel.getEnabledMark() == 0
                    && entity.getIsDefault() != null && entity.getIsDefault() == 1) {
                return ActionResult.fail("默认配置无法禁用");
            }
            AccountEntity subentity = JsonUtil.getJsonToBean(accountConfigCrModel, AccountEntity.class);
            subentity.setId(id);
            subentity.setMessageType(String.valueOf(accountConfigCrModel.getMessageType()));
            subentity.setCategory(accountConfigCrModel.getCategory());
            // 表单未传编码时保留原值，避免覆盖后微信回调 URL 失效
            if (StringUtils.isBlank(subentity.getEnCode())) {
                subentity.setEnCode(entity.getEnCode());
            }
            if (StringUtils.isBlank(subentity.getFullName())) {
                subentity.setFullName(entity.getFullName());
            }
            fillAccountFromSupplier(subentity, accountConfigCrModel.getSupplierId() != null
                    ? accountConfigCrModel.getSupplierId() : entity.getSupplierId());
            subentity.setCreatorTime(entity.getCreatorTime());
            subentity.setCreatorUserId(entity.getCreatorUserId());
            subentity.setLastModifyTime(DateUtil.getNowDate());
            subentity.setLastModifyUserId(userInfo.getUserId());
            boolean b1 = accountService.updateById(subentity);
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
     * @return ignore
     */
    @Operation(summary = "删除")
    @DeleteMapping("/{id}")
    @Parameter(name = "id", description = "主键", required = true)
    @SaCheckPermission(value = {"integrationCenter.sms", "integrationCenter.email", "integrationCenter.weChatMp",
            "integrationCenter.webhook"}, mode = SaMode.OR)
    @DSTransactional
    public ActionResult<Object> delete(@PathVariable("id") String id) {
        AccountEntity entity = accountService.getInfo(id);
        
        if (entity != null) {
            if (null != entity.getIsDefault() && entity.getIsDefault() == 1) {
                return ActionResult.fail(MsgCode.FA062.get());
            }
            //判断是否与消息发送配置关联
            List<IntgSupplierTplEntity> tplEntities = intgSupplierTplService.getListBySupplierId(entity.getSupplierId(),
                    entity.getMessageType());
            if (CollUtil.isNotEmpty(tplEntities)) {
                List<MessageTemplateEntity> messageTemplateEntities = messageTemplateService.getListByTemplateIds(
                        tplEntities.stream().map(IntgSupplierTplEntity::getId).collect(Collectors.toList()),
                        entity.getMessageType());
                if (CollUtil.isNotEmpty(messageTemplateEntities)) {
                    throw new DataException(MsgCode.FA050.get());
                } else {
                    intgSupplierTplService.deleteList(tplEntities);
                }
            }
            
            accountService.delete(entity);
            
        }
        return ActionResult.success(MsgCode.SU003.get());
    }
    
    /**
     * 开启或禁用
     *
     * @param id 主键
     * @return ignore
     */
    @Operation(summary = "开启或禁用")
    @PostMapping("/unable/{id}")
    @Parameter(name = "id", description = "主键", required = true)
    @SaCheckPermission(value = {"integrationCenter.sms", "integrationCenter.email", "integrationCenter.weChatMp",
            "integrationCenter.webhook"}, mode = SaMode.OR)
    @DSTransactional
    public ActionResult<Object> unable(@PathVariable("id") String id) {
        AccountEntity entity = accountService.getInfo(id);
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
     *
     * @param id 主键
     */
    @Operation(summary = "复制")
    @Parameter(name = "id", description = "主键", required = true)
    @SaCheckPermission(value = {"integrationCenter.sms", "integrationCenter.email", "integrationCenter.weChatMp",
            "integrationCenter.webhook"}, mode = SaMode.OR)
    @PostMapping("/{id}/Actions/Copy")
    @DSTransactional
    public ActionResult<Object> copy(@PathVariable("id") String id) {
        UserInfo userInfo = UserProvider.getUser();
        AccountEntity entity = accountService.getInfo(id);
        if (entity != null) {
            entity.setEnabledMark(0);
            String copyNum = UUID.randomUUID().toString().substring(0, 5);
            entity.setFullName(entity.getFullName() + ".副本" + copyNum);
            entity.setEnCode(entity.getEnCode() + copyNum);
            entity.setCreatorTime(DateUtil.getNowDate());
            entity.setCreatorUserId(userInfo.getUserId());
            if ("7".equals(entity.getCategory())) {
                //                entity.setAppKey(entity.getAppKey() + "副本" + copyNum);
            }
            entity.setLastModifyTime(null);
            entity.setLastModifyUserId(null);
            entity.setId(RandomUtil.uuId());
            AccountEntity copyEntity = JsonUtil.getJsonToBean(entity, AccountEntity.class);
            if (copyEntity.getEnCode().length() > 50 || copyEntity.getFullName().length() > 50) {
                return ActionResult.fail(MsgCode.PRI006.get());
            }
            accountService.create(copyEntity);
            return ActionResult.success(MsgCode.SU007.get());
        } else {
            return ActionResult.fail(MsgCode.FA004.get());
        }
    }
    
    /**
     * 导出账号配置
     *
     * @param id 账号配置id
     * @return ignore
     */
    @Operation(summary = "导出")
    @GetMapping("/{id}/Action/Export")
    public ActionResult<Object> export(@PathVariable String id) {
        AccountEntity entity = accountService.getInfo(id);
        //导出文件
        DownloadVO downloadVO = fileExport.exportFile(entity, FileTypeConstant.TEMPORARY, entity.getFullName(),
                ModuleTypeEnum.ACCOUNT_CONFIG.getTableName());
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
        if (FileUtil.existsSuffix(multipartFile, ModuleTypeEnum.ACCOUNT_CONFIG.getTableName())) {
            return ActionResult.fail(MsgCode.IMP002.get());
        }
        //获取文件内容
        String fileContent = FileUtil.getFileContent(multipartFile);
        AccountEntity entity = JsonUtil.getJsonToBean(fileContent, AccountEntity.class);
        entity.setCreatorUserId(userInfo.getUserId());
        entity.setCreatorTime(DateUtil.getNowDate());
        return accountService.importData(entity);
    }
    
    /**
     * 测试发送邮件
     *
     * @param accountConfigForm 账号测试模型
     */
    @Operation(summary = "测试发送邮箱")
    @Parameter(name = "accountConfigForm", description = "账号测试模型", required = true)
    @SaCheckPermission(value = {"integrationCenter.sms", "integrationCenter.email", "integrationCenter.weChatMp",
            "integrationCenter.webhook"}, mode = SaMode.OR)
    @PostMapping("/testSendMail")
    @DSTransactional
    public ActionResult<Object> testSendMail(@RequestBody @Valid AccountConfigForm accountConfigForm) {
        List<String> toMails = accountConfigForm.getTestSendEmail();
        // 获取邮箱配置
        Map<String, String> objModel = new HashMap<>();
        objModel.put("emailSmtpHost", accountConfigForm.getSmtpServer());
        objModel.put("emailSmtpPort", accountConfigForm.getSmtpPort().toString());
        objModel.put("emailSenderName", accountConfigForm.getAddressName());
        objModel.put("emailAccount", accountConfigForm.getSmtpUser());
        objModel.put("emailPassword", accountConfigForm.getSmtpPassword());
        objModel.put("emailSsl", Boolean.toString(accountConfigForm.getSslLink() == 1));
        
        EmailModel emailModel = JsonUtil.getJsonToBean(objModel, EmailModel.class);
        StringBuilder toUserMail = new StringBuilder();
        String userEmailAll = "";
        String userEmail = "";
        String userName = "";
        
        // 相关参数验证
        if (StringUtil.isEmpty(emailModel.getEmailSmtpHost())) {
            return ActionResult.fail(MsgCode.MSERR101.get());
        } else if (StringUtil.isEmpty(emailModel.getEmailSmtpPort())) {
            return ActionResult.fail(MsgCode.MSERR101.get());
        } else if (StringUtil.isEmpty(emailModel.getEmailAccount())) {
            return ActionResult.fail(MsgCode.MSERR102.get());
        } else if (StringUtil.isEmpty(emailModel.getEmailPassword())) {
            return ActionResult.fail(MsgCode.MSERR103.get());
        } else if (toMails == null || toMails.isEmpty()) {
            return ActionResult.fail(MsgCode.MSERR104.get());
        } else {
            // 设置邮件标题
            emailModel.setEmailTitle(accountConfigForm.getTestEmailTitle());
            // 设置邮件内容
            String content = accountConfigForm.getTestEmailContent();
            emailModel.setEmailContent(content);
            
            // 获取收件人的邮箱地址、创建消息用户实体
            for (String userId : toMails) {
                UserEntity userEntity = userApi.getInfo(userId);
                if (userEntity != null) {
                    userEmail = StringUtil.isEmpty(userEntity.getEmail()) ? "" : userEntity.getEmail();
                    userName = userEntity.getRealName();
                }
                if (StringUtils.isNotBlank(userEmail) && !"null".equals(userEmail)) {
                    //校验用户邮箱格式
                    if (!EmailUtil.isEmail(userEmail)) {
                        return ActionResult.fail(MsgCode.MSERR105.get(userName));
                    }
                    toUserMail = toUserMail.append(",").append(userName).append("<").append(userEmail).append(">");
                } else {
                    return ActionResult.fail(MsgCode.MSERR106.get(userName));
                }
            }
            // 处理接收人员的邮箱信息串并验证
            userEmailAll = toUserMail.toString();
            if (StringUtil.isNotEmpty(userEmailAll)) {
                userEmailAll = userEmailAll.substring(1);
            }
            if (StringUtil.isEmpty(userEmailAll)) {
                return ActionResult.fail(MsgCode.MSERR107.get());
            } else {
                // 设置接收人员
                emailModel.setEmailToUsers(userEmailAll);
                // 发送邮件
                JSONObject retJson = EmailUtil.sendMail(emailModel);
                if (!retJson.getBooleanValue("code")) {
                    return ActionResult.fail(MsgCode.MSERR108.get(retJson.get("error")));
                }
            }
        }
        return ActionResult.success(MsgCode.MSERR111.get());
    }
    
    //    /**
    //     * 测试企业微信配置的连接功能
    //     *
    //     * @param accountConfigForm 账号测试模型
    //     * @return ignore
    //     */
    //    @Operation(summary = "测试企业微信配置的连接")
    //    @Parameter(name = "accountConfigForm", description = "账号测试模型", required = true)
    //    @SaCheckPermission(value = {"integrationCenter.sms", "integrationCenter.email", "integrationCenter.weChatMp",
    //            "integrationCenter.webhook"}, mode = SaMode.OR)
    //    @PostMapping("/testQyWebChatConnect")
    //    public ActionResult<Object> testQyWebChatConnect(@RequestBody @Valid AccountConfigForm accountConfigForm) {
    //        JSONObject retMsg;
    //        // 测试发送消息、组织同步的连接
    //        //企业微信企业id
    //        String corpId = accountConfigForm.getEnterpriseId();
    //        //企业微信应用secret
    //        String agentSecret = accountConfigForm.getAppSecret();
    //        // 测试发送消息的连接
    //        retMsg = QyWebChatUtil.getAccessToken(corpId, agentSecret);
    //        if (HttpUtil.isWxError(retMsg)) {
    //            return ActionResult.fail(MsgCode.MSERR110.get(retMsg.getString("errmsg")));
    //        }
    //        return ActionResult.success(MsgCode.MSERR109.get());
    //    }
    //
    //    /**
    //     * 测试钉钉配置的连接功能
    //     *
    //     * @param accountConfigForm 账号测试模型
    //     * @return ignore
    //     */
    //    @Operation(summary = "测试钉钉配置的连接")
    //    @Parameter(name = "accountConfigForm", description = "账号测试模型", required = true)
    //    @SaCheckPermission(value = {"integrationCenter.sms", "integrationCenter.email", "integrationCenter.weChatMp",
    //            "integrationCenter.webhook"}, mode = SaMode.OR)
    //    @PostMapping("/testDingTalkConnect")
    //    public ActionResult<Object> testDingTalkConnect(@RequestBody @Valid AccountConfigForm accountConfigForm) {
    //        JSONObject retMsg;
    //        // 测试钉钉配置的连接
    //        String appKey = accountConfigForm.getAppId();
    //        String appSecret = accountConfigForm.getAppSecret();
    //        // 测试钉钉的连接
    //        retMsg = DingTalkUtil.getAccessToken(appKey, appSecret);
    //        if (!retMsg.getBooleanValue("code")) {
    //            return ActionResult.fail(MsgCode.MSERR110.get(retMsg.getString("error")));
    //        }
    //        return ActionResult.success(MsgCode.MSERR109.get());
    //    }
    
}
