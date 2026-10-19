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
package com.kingcmaioa.message.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import com.aliyun.dm20151123.models.QueryTemplateByParamRequest;
import com.aliyun.dm20151123.models.QueryTemplateByParamResponse;
import com.aliyun.dm20151123.models.QueryTemplateByParamResponseBody;
import com.aliyun.dysmsapi20170525.Client;
import com.aliyun.dysmsapi20170525.models.QuerySmsTemplateListRequest;
import com.aliyun.dysmsapi20170525.models.QuerySmsTemplateListResponse;
import com.aliyun.dysmsapi20170525.models.QuerySmsTemplateListResponseBody;
import com.aliyun.teaopenapi.models.Config;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.github.yulichang.wrapper.MPJLambdaWrapper;
import com.tencentcloudapi.common.Credential;
import com.tencentcloudapi.common.exception.TencentCloudSDKException;
import com.tencentcloudapi.common.profile.ClientProfile;
import com.tencentcloudapi.common.profile.HttpProfile;
import com.tencentcloudapi.ses.v20201002.SesClient;
import com.tencentcloudapi.ses.v20201002.models.ListEmailTemplatesRequest;
import com.tencentcloudapi.ses.v20201002.models.ListEmailTemplatesResponse;
import com.tencentcloudapi.ses.v20201002.models.TemplatesMetadata;
import com.tencentcloudapi.sms.v20210111.SmsClient;
import com.tencentcloudapi.sms.v20210111.models.DescribeSmsTemplateListRequest;
import com.tencentcloudapi.sms.v20210111.models.DescribeSmsTemplateListResponse;
import com.tencentcloudapi.sms.v20210111.models.DescribeTemplateListStatus;
import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.base.entity.SuperBaseEntity;
import com.kingcmaioa.base.entity.SuperExtendEntity;
import com.kingcmaioa.base.service.SuperServiceImpl;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.exception.DataException;
import com.kingcmaioa.message.entity.AccountEntity;
import com.kingcmaioa.message.entity.IntgSupplierEntity;
import com.kingcmaioa.message.entity.IntgSupplierTplEntity;
import com.kingcmaioa.message.enums.MessageEnum;
import com.kingcmaioa.message.enums.MessageTypeEnum;
import com.kingcmaioa.message.mapper.AccountConfigMapper;
import com.kingcmaioa.message.mapper.IntgSupplierMapper;
import com.kingcmaioa.message.mapper.IntgSupplierTplMapper;
import com.kingcmaioa.message.model.accountconfig.AccountConfigCrModel;
import com.kingcmaioa.message.model.accountconfig.AccountConfigPagination;
import com.kingcmaioa.message.model.accountconfig.AccountConfigVo;
import com.kingcmaioa.message.model.accountconfig.AccountModel;
import com.kingcmaioa.message.model.message.SyncTemplateResult;
import com.kingcmaioa.message.service.AccountService;
import com.kingcmaioa.util.StringUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import me.chanjar.weixin.common.error.WxErrorException;
import me.chanjar.weixin.mp.api.WxMpService;
import me.chanjar.weixin.mp.api.impl.WxMpServiceImpl;
import me.chanjar.weixin.mp.bean.template.WxMpTemplate;
import me.chanjar.weixin.mp.config.impl.WxMpDefaultConfigImpl;
import org.apache.commons.lang3.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * 账号配置功能 版本： V3.2.0 版权： 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>） 作者： KINGCMAIOA开发平台组 日期： 2022-08-18
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class AccountServiceImpl extends SuperServiceImpl<AccountConfigMapper, AccountEntity> implements AccountService {
    
    private final IntgSupplierTplMapper intgSupplierTplMapper;
    
    private final IntgSupplierMapper intgSupplierMapper;
    
    @Override
    public List<AccountEntity> getList(AccountConfigPagination accountConfigPagination) {
        return this.getBaseMapper().getList(accountConfigPagination);
    }
    
    @Override
    public List<AccountEntity> getTypeList(AccountConfigPagination accountConfigPagination, String dataType) {
        return this.getBaseMapper().getTypeList(accountConfigPagination, dataType);
    }
    
    @Override
    public AccountEntity getInfo(String id) {
        return this.getBaseMapper().getInfo(id);
    }
    
    @Override
    public void create(AccountEntity entity) {
        this.save(entity);
    }
    
    @Override
    public boolean update(String id, AccountEntity entity) {
        entity.setId(id);
        return this.updateById(entity);
    }
    
    @Override
    public void delete(AccountEntity entity) {
        if (entity != null) {
            this.removeById(entity.getId());
        }
    }
    
    @Override
    public boolean checkForm(AccountConfigCrModel model, int i, String type, String id) {
        int total = 0;
        if (ObjectUtil.isNotEmpty(model.getEnCode())) {
            QueryWrapper<AccountEntity> codeWrapper = new QueryWrapper<>();
            codeWrapper.lambda().eq(AccountEntity::getEnCode, model.getEnCode());
            codeWrapper.lambda().eq(AccountEntity::getCategory, type);
            if (StringUtils.isNotBlank(id) && !"null".equals(id)) {
                codeWrapper.lambda().ne(AccountEntity::getId, id);
            }
            total += (int) this.count(codeWrapper);
        }
        int c = 0;
        return total > i + c;
    }
    
    @Override
    public AccountEntity getInfoByType(String appKey, String type) {
        return this.getBaseMapper().getInfoByType(appKey, type);
    }
    
    @Override
    public AccountEntity getInfoByEnCode(String enCode, String type) {
        if (StringUtils.isBlank(enCode)) {
            return null;
        }
        String code = enCode.trim();
        AccountEntity entity = this.getBaseMapper().getInfoByEnCode(code, type);
        if (entity != null) {
            return entity;
        }
        // 兼容历史数据：仅按编码匹配公众号账号（messageType 偶发未写入时）
        QueryWrapper<AccountEntity> wrapper = new QueryWrapper<>();
        wrapper.lambda().eq(AccountEntity::getEnCode, code);
        if (StringUtils.isNotBlank(type)) {
            wrapper.lambda().and(w -> w.eq(AccountEntity::getMessageType, type)
                    .or()
                    .eq(AccountEntity::getCategory, "WeMP"));
        }
        wrapper.last("LIMIT 1");
        return this.getOne(wrapper);
    }
    
    @Override
    public boolean checkGzhId(String gzhId, int i, String type, String id) {
        int total = 0;
        if (StringUtil.isNotEmpty(gzhId) && !"null".equals(gzhId)) {
            QueryWrapper<AccountEntity> codeWrapper = new QueryWrapper<>();
            //            codeWrapper.lambda().eq(AccountEntity::getAppId, gzhId);
            codeWrapper.lambda().eq(AccountEntity::getCategory, type);
            if (StringUtils.isNotBlank(id) && !"null".equals(id)) {
                codeWrapper.lambda().ne(AccountEntity::getId, id);
            }
            total += (int) this.count(codeWrapper);
        }
        int c = 0;
        return total > i + c;
    }
    
    @Override
    public List<AccountConfigVo> getListByCategory(String messageType) {
        MPJLambdaWrapper<AccountEntity> wrapper = new MPJLambdaWrapper<>();
        wrapper.leftJoin(IntgSupplierEntity.class, IntgSupplierEntity::getId, AccountEntity::getSupplierId);
        wrapper.selectAll(AccountEntity.class)
                .select(IntgSupplierEntity::getSecretId)
                .select(IntgSupplierEntity::getSecretKey);
        wrapper.eq(AccountEntity::getMessageType, messageType);
        return baseMapper.selectJoinList(AccountConfigVo.class, wrapper);
        
    }
    
    @Override
    public List<SyncTemplateResult> synThird(String msgType) throws Exception {
        LambdaQueryWrapper<IntgSupplierTplEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(IntgSupplierTplEntity::getMessageType, msgType);
        List<SyncTemplateResult> results = new ArrayList<>();
        Map<String, IntgSupplierEntity> map = intgSupplierMapper.list()
                .stream()
                .collect(Collectors.toMap(SuperBaseEntity::getId, t -> t));
        MessageTypeEnum byCode = MessageTypeEnum.getByCode(msgType);
        switch (Objects.requireNonNull(byCode)) {
            //短信
            case SMS_MESSAGE:
                //获取短信配置
                List<AccountConfigVo> listByCategory = getListByCategory(MessageTypeEnum.SMS_MESSAGE.getCode());
                if (CollUtil.isEmpty(listByCategory)) {
                    throw new DataException(MsgCode.FA063.get());
                }
                listByCategory = listByCategory.stream().peek(t -> {
                    if (t.getSupplierId() != null && map.get(t.getSupplierId()) != null) {
                        IntgSupplierEntity supplierEntity = map.get(t.getSupplierId());
                        t.setSupplierName(supplierEntity.getFullName());
                    }
                    
                }).collect(Collectors.toList());
                List<IntgSupplierTplEntity> smsEntities = new ArrayList<>();
                
                updateAliSmsTemplate(listByCategory.stream()
                        .filter(t -> t.getCategory().equals(MessageEnum.ALI_YUN.getCode()))
                        .collect(Collectors.toList()), smsEntities, results);
                updateTecentSmsTemplate(listByCategory.stream()
                        .filter(t -> t.getCategory().equals(MessageEnum.TENCENT.getCode()))
                        .collect(Collectors.toList()), smsEntities, results);
                intgSupplierTplMapper.insertOrUpdate(smsEntities);
                break;
            case MAIL_MESSAGE:
                //获取邮件配置
                List<AccountConfigVo> emailConfig = getListByCategory(MessageTypeEnum.MAIL_MESSAGE.getCode());
                if (CollUtil.isEmpty(emailConfig)) {
                    throw new DataException(MsgCode.FA064.get());
                }
                emailConfig = emailConfig.stream().peek(t -> {
                    if (t.getSupplierId() != null && map.get(t.getSupplierId()) != null) {
                        IntgSupplierEntity supplierEntity = map.get(t.getSupplierId());
                        t.setSupplierName(supplierEntity.getFullName());
                    }
                    
                }).collect(Collectors.toList());
                
                List<IntgSupplierTplEntity> emailNewEntities = new ArrayList<>();
                updateAliEmailTemplate(emailConfig.stream()
                        .filter(t -> t.getCategory().equals(MessageEnum.ALI_YUN.getCode()))
                        .collect(Collectors.toList()), emailNewEntities, results);
                updateTecentEmailTemplate(emailConfig.stream()
                        .filter(t -> t.getCategory().equals(MessageEnum.TENCENT.getCode()))
                        .collect(Collectors.toList()), emailNewEntities, results);
                intgSupplierTplMapper.insertOrUpdate(emailNewEntities);
                break;
            case WECHAT_MESSAGE:
                List<AccountConfigVo> weChatConfig = getListByCategory(MessageTypeEnum.WECHAT_MESSAGE.getCode());
                
                if (CollUtil.isEmpty(weChatConfig)) {
                    throw new DataException(MsgCode.FA065.get());
                }
                weChatConfig = weChatConfig.stream().peek(t -> {
                    if (t.getSupplierId() != null && map.get(t.getSupplierId()) != null) {
                        IntgSupplierEntity supplierEntity = map.get(t.getSupplierId());
                        t.setSupplierName(supplierEntity.getFullName());
                    }
                    
                }).collect(Collectors.toList());
                
                List<IntgSupplierTplEntity> weChatNewEntities = new ArrayList<>();
                
                updateWeChatTemplate(weChatConfig.stream()
                        .filter(t -> t.getCategory().equals(MessageEnum.WECHAT_MESSAGE.getCode()))
                        .collect(Collectors.toList()), weChatNewEntities, results);
                intgSupplierTplMapper.insertOrUpdate(
                        weChatNewEntities.stream().distinct().collect(Collectors.toList()));
                
                break;
            default:
                break;
            
        }
        return results;
    }
    
    private void updateWeChatTemplate(@NotNull List<AccountConfigVo> collect,
            List<IntgSupplierTplEntity> weChatNewEntities, List<SyncTemplateResult> results) {
        for (AccountConfigVo accountConfigVo : collect) {
            SyncTemplateResult syncTemplateResult = new SyncTemplateResult();
            syncTemplateResult.setFullName(accountConfigVo.getSupplierName());
            if (StringUtils.isEmpty(accountConfigVo.getSecretId()) || StringUtils.isEmpty(
                    accountConfigVo.getSecretKey())) {
                continue;
            }
            WxMpDefaultConfigImpl config = new WxMpDefaultConfigImpl();
            
            config.setAppId(accountConfigVo.getSecretId());
            config.setSecret(accountConfigVo.getSecretKey());
            WxMpService wxMpService = new WxMpServiceImpl();
            wxMpService.setWxMpConfigStorage(config);
            try {
                List<WxMpTemplate> templates = wxMpService.getTemplateMsgService().getAllPrivateTemplate();
                for (WxMpTemplate template : templates) {
                    
                    IntgSupplierTplEntity supplierTpl = intgSupplierTplMapper.getTplByEnCodeAndAccount(
                            String.valueOf(template.getTemplateId()), MessageTypeEnum.WECHAT_MESSAGE.getCode(),
                            accountConfigVo.getSupplierId());
                    if (supplierTpl == null) {
                        IntgSupplierTplEntity intgSupplierTplEntity = new IntgSupplierTplEntity();
                        intgSupplierTplEntity.setContent(template.getContent());
                        intgSupplierTplEntity.setFullName(template.getTitle());
                        intgSupplierTplEntity.setEnCode(template.getTemplateId());
                        intgSupplierTplEntity.setSupplierId(accountConfigVo.getSupplierId());
                        intgSupplierTplEntity.setMessageType(MessageTypeEnum.WECHAT_MESSAGE.getCode());
                        intgSupplierTplEntity.setEnabledMark(1);
                        weChatNewEntities.add(intgSupplierTplEntity);
                    } else {
                        weChatNewEntities.add(supplierTpl);
                    }
                    
                }
                syncTemplateResult.setIsSuccess("1");
                results.add(syncTemplateResult);
            } catch (WxErrorException e) {
                syncTemplateResult.setIsSuccess("0");
                syncTemplateResult.setResult(e.getMessage());
                results.add(syncTemplateResult);
                log.error("{}{}", accountConfigVo.getId(), e.getMessage());
            }
            
        }
    }
    
    private void updateTecentEmailTemplate(@NotNull List<AccountConfigVo> collect,
            List<IntgSupplierTplEntity> emailNewEntities, List<SyncTemplateResult> results)
            throws TencentCloudSDKException {
        for (AccountConfigVo accountConfigVo : collect) {
            SyncTemplateResult syncTemplateResult = new SyncTemplateResult();
            syncTemplateResult.setFullName(accountConfigVo.getSupplierName());
            if (StringUtils.isEmpty(accountConfigVo.getSecretId()) || StringUtils.isEmpty(
                    accountConfigVo.getSecretKey())) {
                continue;
            }
            Credential cred = new Credential(accountConfigVo.getSecretId(), accountConfigVo.getSecretKey());
            HttpProfile httpProfile = new HttpProfile();
            httpProfile.setEndpoint(accountConfigVo.getEndPoint());
            // 实例化一个client选项，可选的，没有特殊需求可以跳过
            ClientProfile clientProfile = new ClientProfile();
            clientProfile.setHttpProfile(httpProfile);
            // 实例化要请求产品的client对象,clientProfile是可选的
            SesClient client = new SesClient(cred, accountConfigVo.getRegion(), clientProfile);
            // 实例化一个请求对象,每个接口都会对应一个request对象
            ListEmailTemplatesRequest req = new ListEmailTemplatesRequest();
            req.setLimit(1000L);
            req.setOffset(0L);
            
            try {
                // 返回的resp是一个ListEmailTemplatesResponse的实例，与请求对象对应
                ListEmailTemplatesResponse resp = client.ListEmailTemplates(req);
                List<TemplatesMetadata> list = Arrays.stream(resp.getTemplatesMetadata()).collect(Collectors.toList());
                if (CollUtil.isNotEmpty(list)) {
                    for (TemplatesMetadata dataTemplate : list) {
                        
                        IntgSupplierTplEntity supplierTpl = intgSupplierTplMapper.getTplByEnCodeAndAccount(
                                String.valueOf(dataTemplate.getTemplateID()), MessageTypeEnum.MAIL_MESSAGE.getCode(),
                                accountConfigVo.getSupplierId());
                        
                        if (supplierTpl == null) {
                            IntgSupplierTplEntity intgSupplierTplEntity = new IntgSupplierTplEntity();
                            intgSupplierTplEntity.setEnCode(String.valueOf(dataTemplate.getTemplateID()));
                            intgSupplierTplEntity.setFullName(dataTemplate.getTemplateName());
                            intgSupplierTplEntity.setSupplierId(accountConfigVo.getSupplierId());
                            intgSupplierTplEntity.setMessageType(MessageTypeEnum.MAIL_MESSAGE.getCode());
                            emailNewEntities.add(intgSupplierTplEntity);
                        } else {
                            supplierTpl.setFullName(dataTemplate.getTemplateName());
                            emailNewEntities.add(supplierTpl);
                        }
                        
                    }
                    syncTemplateResult.setIsSuccess("1");
                    results.add(syncTemplateResult);
                }
            } catch (Exception e) {
                syncTemplateResult.setIsSuccess("0");
                syncTemplateResult.setResult(e.getMessage());
                results.add(syncTemplateResult);
                log.error("{}{}", accountConfigVo.getId(), e.getMessage());
            }
            
        }
    }
    
    private void updateAliEmailTemplate(@NotNull List<AccountConfigVo> collect,
            List<IntgSupplierTplEntity> emailNewEntities, List<SyncTemplateResult> results) throws Exception {
        for (AccountConfigVo accountConfigVo : collect) {
            SyncTemplateResult syncTemplateResult = new SyncTemplateResult();
            syncTemplateResult.setFullName(accountConfigVo.getSupplierName());
            if (StringUtils.isEmpty(accountConfigVo.getSecretId()) || StringUtils.isEmpty(
                    accountConfigVo.getSecretKey())) {
                continue;
            }
            Config config = new Config().setAccessKeyId(accountConfigVo.getSecretId())
                    .setAccessKeySecret(accountConfigVo.getSecretKey());
            // 访问的域名
            config.endpoint = accountConfigVo.getEndPoint();
            com.aliyun.dm20151123.Client client = new com.aliyun.dm20151123.Client(config);
            
            QueryTemplateByParamRequest request = new QueryTemplateByParamRequest();
            try {
                QueryTemplateByParamResponse response = client.queryTemplateByParam(request);
                List<QueryTemplateByParamResponseBody.QueryTemplateByParamResponseBodyDataTemplate> template =
                        response.getBody().data.template;
                if (CollUtil.isNotEmpty(template)) {
                    for (QueryTemplateByParamResponseBody.QueryTemplateByParamResponseBodyDataTemplate dataTemplate :
                            template) {
                        IntgSupplierTplEntity supplierTpl = intgSupplierTplMapper.getTplByEnCodeAndAccount(
                                String.valueOf(dataTemplate.smsTemplateCode), MessageTypeEnum.MAIL_MESSAGE.getCode(),
                                accountConfigVo.getSupplierId());
                        
                        if (supplierTpl == null) {
                            IntgSupplierTplEntity intgSupplierTplEntity = new IntgSupplierTplEntity();
                            intgSupplierTplEntity.setEnCode(String.valueOf(dataTemplate.smsTemplateCode));
                            intgSupplierTplEntity.setFullName(dataTemplate.templateName);
                            intgSupplierTplEntity.setSupplierId(accountConfigVo.getSupplierId());
                            intgSupplierTplEntity.setContent(dataTemplate.getTemplateComment());
                            intgSupplierTplEntity.setMessageType(MessageTypeEnum.MAIL_MESSAGE.getCode());
                            emailNewEntities.add(intgSupplierTplEntity);
                        } else {
                            supplierTpl.setFullName(dataTemplate.templateName);
                            emailNewEntities.add(supplierTpl);
                        }
                        
                    }
                    syncTemplateResult.setIsSuccess("1");
                    results.add(syncTemplateResult);
                }
                
            } catch (Exception e) {
                syncTemplateResult.setIsSuccess("0");
                syncTemplateResult.setResult(e.getMessage());
                results.add(syncTemplateResult);
                log.error("{}{}", accountConfigVo.getId(), e.getMessage());
            }
            
        }
    }
    
    @Override
    public void setDefault(AccountModel model) {
        Integer messageType = model.getMessageType();
        LambdaQueryWrapper<AccountEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(AccountEntity::getMessageType, messageType);
        wrapper.eq(AccountEntity::getIsDefault, 1);
        List<AccountEntity> accountEntities = baseMapper.selectList(wrapper);
        for (AccountEntity accountEntity : accountEntities) {
            accountEntity.setIsDefault(0);
        }
        baseMapper.updateById(accountEntities);
        String id = model.getId();
        AccountEntity info = this.getInfo(id);
        if (info.getEnabledMark() == 0) {
            throw new DataException("禁用配置无法设为默认");
        }
        info.setIsDefault(1);
        baseMapper.updateById(info);
    }
    
    @Override
    public List<AccountEntity> getListBySupplierId(String id) {
        LambdaQueryWrapper<AccountEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(AccountEntity::getSupplierId, id);
        return baseMapper.selectList(wrapper);
    }
    
    @Override
    public List<AccountEntity> getInfoBySupplierId(String supplierId, String code) {
        return baseMapper.getInfoBySupplierId(supplierId, code);
    }
    
    @Override
    public List<AccountEntity> getListByMessageType(String messageType) {
        LambdaQueryWrapper<AccountEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(AccountEntity::getMessageType, messageType);
        wrapper.eq(SuperExtendEntity.SuperExtendDEEntity::getEnabledMark, 1);
        return baseMapper.selectList(wrapper);
    }
    
    /**
     * 更新阿里云短信模版
     *
     * @param list     配置集合
     * @param entities 新增实体集合
     * @throws Exception 异常
     */
    private void updateAliSmsTemplate(@NotNull List<AccountConfigVo> list, List<IntgSupplierTplEntity> entities,
            List<SyncTemplateResult> results) throws Exception {
        for (AccountConfigVo accountConfigVo : list) {
            SyncTemplateResult syncTemplateResult = new SyncTemplateResult();
            syncTemplateResult.setFullName(accountConfigVo.getSupplierName());
            //如果配置为空，跳过
            if (StringUtils.isEmpty(accountConfigVo.getSecretId()) || StringUtils.isEmpty(
                    accountConfigVo.getSecretKey())) {
                continue;
            }
            // 1. 配置客户端，SDK会自动从环境变量中读取凭证
            Config config = new Config().setAccessKeyId(accountConfigVo.getSecretId())
                    .setAccessKeySecret(accountConfigVo.getSecretKey());
            Client client = new Client(config);
            // 2. 创建查询请求
            QuerySmsTemplateListRequest request = new QuerySmsTemplateListRequest();
            
            // 3. 发起调用并获取响应
            try {
                QuerySmsTemplateListResponse response = client.querySmsTemplateList(request);
                
                List<QuerySmsTemplateListResponseBody.QuerySmsTemplateListResponseBodySmsTemplateList> smsTemplateList = response.getBody().smsTemplateList;
                for (QuerySmsTemplateListResponseBody.QuerySmsTemplateListResponseBodySmsTemplateList template :
                        smsTemplateList) {
                    IntgSupplierTplEntity supplierTpl = intgSupplierTplMapper.getTplByEnCodeAndAccount(
                            template.templateCode, MessageTypeEnum.SMS_MESSAGE.getCode(),
                            accountConfigVo.getSupplierId());
                    if (supplierTpl == null) {
                        IntgSupplierTplEntity intgSupplierTplEntity = new IntgSupplierTplEntity();
                        intgSupplierTplEntity.setContent(template.templateContent);
                        intgSupplierTplEntity.setEnCode(template.templateCode);
                        intgSupplierTplEntity.setFullName(template.templateName);
                        intgSupplierTplEntity.setSupplierId(accountConfigVo.getSupplierId());
                        intgSupplierTplEntity.setMessageType(MessageTypeEnum.SMS_MESSAGE.getCode());
                        intgSupplierTplEntity.setSmsSignature(template.signatureName);
                        entities.add(intgSupplierTplEntity);
                    } else {
                        entities.add(supplierTpl);
                    }
                    
                }
                syncTemplateResult.setIsSuccess("1");
                results.add(syncTemplateResult);
            } catch (Exception e) {
                syncTemplateResult.setIsSuccess("0");
                syncTemplateResult.setResult(e.getMessage());
                results.add(syncTemplateResult);
                log.error("{}{}", accountConfigVo.getId(), e.getMessage());
            }
            
        }
    }
    
    @Override
    public List<AccountEntity> getListByType(String type) {
        return this.getBaseMapper().getListByType(type);
    }
    
    @Override
    public boolean isExistByFullName(String fullName, String id) {
        return this.getBaseMapper().isExistByFullName(fullName, id);
    }
    
    @Override
    public boolean isExistByEnCode(String enCode, String id, String type) {
        return this.getBaseMapper().isExistByEnCode(enCode, id, type);
    }
    
    /**
     * 新增腾讯云短信模版集合
     *
     * @param list     配置集合
     * @param entities 模版集合
     * @throws Exception 异常
     */
    private void updateTecentSmsTemplate(@NotNull List<AccountConfigVo> list, List<IntgSupplierTplEntity> entities,
            List<SyncTemplateResult> results) throws Exception {
        //获取签名信息
        for (AccountConfigVo accountConfigVo : list) {
            SyncTemplateResult syncTemplateResult = new SyncTemplateResult();
            syncTemplateResult.setFullName(accountConfigVo.getSupplierName());
            if (StringUtils.isEmpty(accountConfigVo.getSecretId()) || StringUtils.isEmpty(
                    accountConfigVo.getSecretKey())) {
                continue;
            }
            Credential cred = new Credential(accountConfigVo.getSecretId(), accountConfigVo.getSecretKey());
            
            // 2. 实例化客户端，指定地域
            SmsClient client = new SmsClient(cred, accountConfigVo.getRegion());
            
            // 3. 实例化请求对象
            DescribeSmsTemplateListRequest req = new DescribeSmsTemplateListRequest();
            
            req.setInternational(0L);
            
            try {
                // 发起请求并获取结果
                DescribeSmsTemplateListResponse resp = client.DescribeSmsTemplateList(req);
                DescribeTemplateListStatus[] describeTemplateStatusSet = resp.getDescribeTemplateStatusSet();
                for (DescribeTemplateListStatus describeTemplateListStatus : describeTemplateStatusSet) {
                    IntgSupplierTplEntity supplierTpl = intgSupplierTplMapper.getTplByEnCodeAndAccount(
                            String.valueOf(describeTemplateListStatus.getTemplateId()),
                            MessageTypeEnum.SMS_MESSAGE.getCode(), accountConfigVo.getSupplierId());
                    if (supplierTpl == null) {
                        IntgSupplierTplEntity intgSupplierTplEntity = new IntgSupplierTplEntity();
                        intgSupplierTplEntity.setContent(describeTemplateListStatus.getTemplateContent());
                        intgSupplierTplEntity.setEnCode(String.valueOf(describeTemplateListStatus.getTemplateId()));
                        intgSupplierTplEntity.setFullName(describeTemplateListStatus.getTemplateName());
                        intgSupplierTplEntity.setSupplierId(accountConfigVo.getSupplierId());
                        intgSupplierTplEntity.setMessageType(MessageTypeEnum.SMS_MESSAGE.getCode());
                        entities.add(intgSupplierTplEntity);
                    } else {
                        entities.add(supplierTpl);
                    }
                    
                }
                syncTemplateResult.setIsSuccess("1");
                results.add(syncTemplateResult);
            } catch (Exception e) {
                syncTemplateResult.setIsSuccess("0");
                syncTemplateResult.setResult(e.getMessage());
                results.add(syncTemplateResult);
                log.error("{}{}", accountConfigVo.getId(), e.getMessage());
            }
            
        }
    }
    
    @Override
    public ActionResult<Object> importData(AccountEntity entity) throws DataException {
        if (entity != null) {
            if (isExistByEnCode(entity.getEnCode(), entity.getId(), entity.getCategory())) {
                return ActionResult.fail(MsgCode.EXIST002.get());
            }
            try {
                this.save(entity);
            } catch (Exception e) {
                throw new DataException(MsgCode.IMP003.get());
            }
            return ActionResult.success(MsgCode.IMP001.get());
        }
        return ActionResult.fail(MsgCode.IMP006.get());
    }
    
    @Override
    public AccountEntity getDefaultByMessageType(String code) {
        return this.baseMapper.getDefaultByMessageType(code);
    }
}
