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
package com.kingcmaioa.message.util;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.http.HttpRequest;
import cn.hutool.http.Method;
import com.alibaba.fastjson2.JSONObject;
import com.google.common.collect.ImmutableList;
import com.kingcmaioa.base.SmsModel;
import com.kingcmaioa.base.UserInfo;
import com.kingcmaioa.base.entity.SysConfigEntity;
import com.kingcmaioa.base.service.SysconfigService;
import com.kingcmaioa.config.ConfigValueUtil;
import com.kingcmaioa.constant.KeyConst;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.constant.MsgSysParam;
import com.kingcmaioa.exception.DataException;
import com.kingcmaioa.message.entity.AccountEntity;
import com.kingcmaioa.message.entity.IntgSupplierTplEntity;
import com.kingcmaioa.message.entity.MessageEntity;
import com.kingcmaioa.message.entity.MessageMonitorEntity;
import com.kingcmaioa.message.entity.MessageRecordEntity;
import com.kingcmaioa.message.entity.MessageTemplateConfigEntity;
import com.kingcmaioa.message.entity.MsgSensitiveEntity;
import com.kingcmaioa.message.entity.NoticeEntity;
import com.kingcmaioa.message.entity.SendConfigTemplateEntity;
import com.kingcmaioa.message.entity.SendMessageConfigEntity;
import com.kingcmaioa.message.entity.ShortLinkEntity;
import com.kingcmaioa.message.entity.SynThirdInfoEntity;
import com.kingcmaioa.message.entity.WechatUserEntity;
import com.kingcmaioa.message.enums.BusinessCategoryEnum;
import com.kingcmaioa.message.enums.MessageEnum;
import com.kingcmaioa.message.enums.MessageTypeEnum;
import com.kingcmaioa.message.mapper.AccountConfigMapper;
import com.kingcmaioa.message.mapper.MessageMapper;
import com.kingcmaioa.message.mapper.MessageMonitorMapper;
import com.kingcmaioa.message.mapper.MessageRecordMapper;
import com.kingcmaioa.message.mapper.MessageTemplateConfigMapper;
import com.kingcmaioa.message.mapper.MsgSensitiveMapper;
import com.kingcmaioa.message.mapper.MsgVariableMapper;
import com.kingcmaioa.message.mapper.SendMessageConfigMapper;
import com.kingcmaioa.message.mapper.ShortLInkMapper;
import com.kingcmaioa.message.mapper.WechatUserMapper;
import com.kingcmaioa.message.model.WxgzhMessageModel;
import com.kingcmaioa.message.model.message.DingTalkModel;
import com.kingcmaioa.message.model.message.EmailModel;
import com.kingcmaioa.message.model.message.MsgContModel;
import com.kingcmaioa.message.model.message.SendModel;
import com.kingcmaioa.message.model.supplier.IntgSupplierInfoVo;
import com.kingcmaioa.message.service.IntgSupplierService;
import com.kingcmaioa.message.service.IntgSupplierTplService;
import com.kingcmaioa.message.service.SynThirdInfoService;
import com.kingcmaioa.model.SocialsSysConfig;
import com.kingcmaioa.permission.entity.UserEntity;
import com.kingcmaioa.permission.service.UserService;
import com.kingcmaioa.util.AuthUtil;
import com.kingcmaioa.util.Constants;
import com.kingcmaioa.util.DateUtil;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.RandomUtil;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.message.SmsUtil;
import com.kingcmaioa.util.third.DingTalkUtil;
import com.kingcmaioa.util.wxutil.mp.WXGZHWebChatUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.text.StringSubstitutor;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

/**
 * 消息实体类
 *
 * @版本： V3.2.0
 * @版权： 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @作者： KINGCMAIOA开发平台组
 * @日期： 2021/4/22 9:06
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class SentMessageUtil {
    
    private static final String SHORT_LINK_URL = "/api/message/ShortLink/";
    
    private static final String WORK_FLOW_DETAIL = "/workFlowDetail?config=";
    
    private static final String FLOW_LINK_1 = "{@FlowLink}";
    
    private static final String FLOW_BEFORE = "/pages/workFlow/flowBefore/index?config=";
    
    private static final String MSG_NOUSER = "；用户不存在！";
    
    private final ConfigValueUtil configValueUtil;
    
    private final SysconfigService sysconfigService;
    
    private final UserService userApi;
    
    private final SynThirdInfoService synThirdInfoApi;
    
    private final AccountConfigMapper accountConfigMapper;
    
    private final MessageTemplateConfigMapper messageTemplateConfigMapper;
    
    private final MessageMonitorMapper messageMonitorMapper;
    
    private final MsgVariableMapper msgVariableMapper;
    
    private final ShortLInkMapper shortLInkMapper;
    
    private final WechatUserMapper wechatUserMapper;
    
    private final IntgSupplierService intgSupplierService;
    
    private final IntgSupplierTplService intgSupplierTplService;
    
    private final MessageRecordMapper messageRecordMapper;
    
    private final SendMessageConfigMapper sendMessageConfigMapper;
    
    private final MsgSensitiveMapper msgSensitiveMapper;
    
    private final MessageMapper messageMapper;

    private final FeishuPushHelper feishuPushHelper;

    private final SiteMsgOutChannelMirror siteMsgOutChannelMirror;

    private final FeishuFlowCardSender feishuFlowCardSender;
    
    public static Map<String, Object> getParamMap(String templateId, Map<String, Object> paramMap) {
        Map<String, Object> map = new HashMap<>();
        for (Map.Entry<String, Object> paramItem : paramMap.entrySet()) {
            if (paramItem.getKey().contains(templateId)) {
                map.put(paramItem.getKey().substring(templateId.length()), paramItem.getValue());
            } else {
                map.put(paramItem.getKey(), paramItem.getValue());
            }
        }
        return map;
    }
    
    public static Date getUnableTime(String linkTime) {
        double time = Double.parseDouble(linkTime);
        int second = (int) time * 60 * 60;
        return DateUtil.dateAddSeconds(DateUtil.getNowDate(), second);
    }
    
    public static boolean isPhone(String phone) {
        if (StringUtils.isNotBlank(phone) && !"null".equals(phone)) {
            return Pattern.matches("^1[3-9]\\d{9}$", phone);
        }
        return false;
    }
    
    /**
     * 个人消息开关配置
     */
    public List<String> getFilterToUserIdsList(List<String> toUserIdsList,
            Map<String, Map<String, Boolean>> personSwitch, String messageType) {
        if (CollUtil.isEmpty(toUserIdsList)) {
            return Collections.emptyList();
        }
        if (CollUtil.isEmpty(personSwitch)) {
            return toUserIdsList;
        }
        toUserIdsList = toUserIdsList.stream().filter(t -> {
            Map<String, Boolean> stringBooleanMap = personSwitch.get(t);
            if (stringBooleanMap == null) {
                return true;
            }
            return !Boolean.FALSE.equals(stringBooleanMap.get(messageType));
        }).collect(Collectors.toList());
        return toUserIdsList;
    }
    
    /**
     * 站内信发送（不设计失败）
     */
    public void inSiteMsg(SendModel model, MessageTemplateConfigEntity templateConfigEntity, Integer type,
            Integer flowType) {
        List<String> toUserIdsList = model.getToUserIdsList();
        String monitorId = model.getMonitorId();
        MessageMonitorEntity monitorEntity = messageMonitorMapper.getInfo(model.getMonitorId());
        String category = monitorEntity.getCategory();
        UserInfo userInfo = model.getUserInfo();
        List<SiteMsgOutChannelMirror.MirrorTarget> mirrorTargets = new ArrayList<>();
        
        // 站内消息、
        for (String toUserId : toUserIdsList) {
            String title = model.getTitle();
            String content = model.getContent();
            if (templateConfigEntity != null) {
                title = templateConfigEntity.getTitle();
                if (StringUtil.isNotEmpty(templateConfigEntity.getContent())) {
                    content = templateConfigEntity.getContent();
                }
            }
            SendModel param = BeanUtil.copyProperties(model, SendModel.class);
            param.setTitle(title);
            param.setContent(content);
            // 日程和应用走跳转,不替换内容
            if (Arrays.asList(BusinessCategoryEnum.SCHEDLE.getType(), BusinessCategoryEnum.APP.getType())
                    .contains(type)) {
                Map<String, String> contentMsg = new HashMap<>();
                contentMsg.put(toUserId, content);
                param.setContentMsg(contentMsg);
            }
            MsgContModel msgModel = getMsgModel(param, toUserId, templateConfigEntity.getMessageType());
            toUserId = msgModel.getToUserId();
            title = msgModel.getTitle();
            content = msgModel.getContent();
            
            MessageEntity messageEntity = new MessageEntity();
            messageEntity.setId(RandomUtil.uuId());
            messageEntity.setUserId(toUserId);
            messageEntity.setTitle(title);
            messageEntity.setBodyText(content);
            messageEntity.setType(type);
            messageEntity.setFlowType(flowType);
            messageEntity.setIsRead(0);
            messageEntity.setMonitorId(monitorId);
            messageEntity.setCategory(category);
            MessageRecordEntity recordEntity = new MessageRecordEntity();
            recordEntity.setReceiveUser(toUserId);
            recordEntity.setMonitorId(monitorId);
            recordEntity.setSendTime(new Date());
            recordEntity.setStatus(0);
            messageRecordMapper.insert(recordEntity);
            messageMapper.insert(messageEntity);
            monitorEntity.setTitle(title);
            //消息推送 - PC端
            Map<String, MessageEntity> map = new HashMap<>();
            map.put(toUserId, messageEntity);
            PushMessageUtil.pushMessage(map, userInfo, type);
            mirrorTargets.add(new SiteMsgOutChannelMirror.MirrorTarget(toUserId, title, content,
                    model.getParameterMap(), userInfo));
        }
        monitorEntity.setStatus(0);
        monitorEntity.setMessageType(MessageTypeEnum.SYS_MESSAGE.getCode());
        
        updateMonitor(model, monitorEntity);
        // 站内成功后镜像飞书/公众号；若发送配置已含正式通道则跳过对应镜像
        siteMsgOutChannelMirror.mirrorTargetsAsync(mirrorTargets,
                SiteMsgOutChannelMirror.MirrorOptions.of(model.isSkipMirrorFeishu(), model.isSkipMirrorWechat()));
    }
    
    /**
     * 发送企业微信消息
     */
    public JSONObject sendQyWebChat(SendModel model) {
        JSONObject retJson = new JSONObject();
        String monitorId = model.getMonitorId();
        MessageMonitorEntity monitorEntity = messageMonitorMapper.getInfo(model.getMonitorId());
        UserInfo userInfo = model.getUserInfo();
        List<String> toUserIdsList = model.getToUserIdsList();
        SendConfigTemplateEntity entity = model.getEntity();
        String sendType = model.getSendType();
        try {
            boolean code = true;
            StringBuilder error = new StringBuilder();
            monitorEntity.setMessageType(MessageTypeEnum.QY_MESSAGE.getCode());
            MessageTemplateConfigEntity msgTemEntity = messageTemplateConfigMapper.getInfo(entity.getTemplateId());
            if (msgTemEntity == null) {
                throw new DataException("消息模板数据不存在！");
            }
            SocialsSysConfig socialsConfig = sysconfigService.getSocialsConfig();
            if (socialsConfig.getQyhSupplierId() == null) {
                throw new DataException("同步未配置");
            }
            IntgSupplierInfoVo intgSupplierInfoVo = intgSupplierService.getInfo(socialsConfig.getQyhSupplierId());
            // 获取系统配置
            SocialsSysConfig config = sysconfigService.getSocialsConfig();
            String corpId = intgSupplierInfoVo.getSecretId();
            String agentId = config.getQyhAgentId();
            // 获取的应用的Secret值(某个修复导致俩个秘钥反了，只能反正修复了)
            String corpSecret = config.getQyhSyncSecret();
            String contentSour = msgTemEntity.getContent();
            // 相关参数验证
            if (StringUtils.isEmpty(corpId)) {
                throw new DataException("企业ID为空！");
            }
            if (StringUtils.isEmpty(corpSecret)) {
                throw new DataException("Secret为空！");
            }
            if (StringUtils.isEmpty(agentId)) {
                throw new DataException("AgentId为空！");
            }
            if (StringUtils.isEmpty(contentSour)) {
                throw new DataException("内容为空！");
            }
            boolean monitorChange = true;
            // 获取接收人员的企业微信号、创建消息用户实体
            for (String toUserId : toUserIdsList) {
                // 替换参数
                String title = msgTemEntity.getTitle();
                String content = msgTemEntity.getContent();
                MessageRecordEntity messageRecordEntity = new MessageRecordEntity();
                messageRecordEntity.setReceiveUser(toUserId);
                messageRecordEntity.setSendTime(new Date());
                messageRecordEntity.setMonitorId(monitorId);
                error = new StringBuilder();
                UserEntity userEntity = userApi.getInfo(toUserId.split("-weituo")[0]);
                if (StringUtils.isEmpty(toUserId) || ObjectUtil.isEmpty(userEntity)) {
                    code = false;
                    error = error.append(MSG_NOUSER);
                    messageRecordEntity.setStatus(1);
                    monitorChange = false;
                } else {
                    SendModel param = BeanUtil.copyProperties(model, SendModel.class);
                    param.setTitle(title);
                    param.setContent(content);
                    MsgContModel msgModel = getMsgModel(param, toUserId, msgTemEntity.getMessageType());
                    toUserId = msgModel.getToUserId();
                    title = msgModel.getTitle();
                    content = msgModel.getContent();
                    
                    String wxUserId = "";
                    StringBuilder toWxUserId = new StringBuilder();
                    String toUserIdAll = "";
                    StringBuilder nullUserInfo = new StringBuilder();
                    // 创建消息实体
                    NoticeEntity noticeEntity = KingcmaioaMessageUtil.setMessageEntity(userInfo.getUserId(), content, null,
                            Integer.parseInt(sendType));
                    // 从同步表获取对应的企业微信ID
                    SynThirdInfoEntity synThirdInfoEntity = synThirdInfoApi.getInfoBySysObjId(
                            SynThirdConsts.THIRD_TYPE_QY, SynThirdConsts.DATA_TYPE_USER, toUserId);
                    if (synThirdInfoEntity == null) {
                        messageRecordEntity.setStatus(1);
                        messageRecordEntity.setDescription("第三方未绑定");
                        monitorChange = false;
                        code = false;
                        error = error.append(" 第三方未绑定");
                    } else {
                        wxUserId = synThirdInfoEntity.getThirdObjId();
                        if (StringUtils.isEmpty(wxUserId)) {
                            nullUserInfo = nullUserInfo.append(",").append(toUserId);
                        } else {
                            toWxUserId = toWxUserId.append("|").append(wxUserId);
                        }
                        KingcmaioaMessageUtil.setMessageReceiveEntity(toUserId, title, Integer.valueOf(sendType));
                        // 处理企业微信号信息串并验证
                        toUserIdAll = toWxUserId.toString();
                        if (StringUtil.isNotEmpty(toUserIdAll)) {
                            toUserIdAll = toUserIdAll.substring(1);
                        }
                        if (StringUtils.isEmpty(toUserIdAll)) {
                            code = false;
                            error = error.append("；")
                                    .append(userEntity.getRealName())
                                    .append("：")
                                    .append("接收人对应的企业微信号全部为空！");
                            messageRecordEntity.setStatus(1);
                            messageRecordEntity.setDescription(error.toString());
                        } else {
                            // 发送企业信息信息
                            content = this.replaceContent(content);
                            retJson = QyWebChatUtil.sendWxMessage(corpId, corpSecret, agentId, toUserIdAll, content);
                            if (!retJson.getBooleanValue(KeyConst.CODE)) {
                                code = false;
                                error = error.append("；")
                                        .append(userEntity.getRealName())
                                        .append("：")
                                        .append(retJson.get(KeyConst.ERROR));
                                messageRecordEntity.setStatus(1);
                                messageRecordEntity.setDescription(error.toString());
                                monitorChange = false;
                            } else {
                                // 企业微信号为空的信息写入备注
                                if (StringUtil.isNotEmpty(nullUserInfo.toString())) {
                                    noticeEntity.setExcerpt(nullUserInfo.substring(1) + "对应的企业微信号为空");
                                    messageRecordEntity.setStatus(1);
                                    messageRecordEntity.setDescription("对应的企业微信号为空");
                                } else {
                                    messageRecordEntity.setStatus(0);
                                    if (monitorChange) {
                                        monitorEntity.setStatus(0);
                                    }
                                }
                            }
                        }
                    }
                    monitorEntity.setTitle(title);
                }
                messageRecordMapper.insert(messageRecordEntity);
                if (messageRecordEntity.getStatus() == 1 && !model.isRetry()) {
                    SendModel sendModel = BeanUtil.copyProperties(model, SendModel.class);
                    autoRetry(MessageTypeEnum.QY_MESSAGE, sendModel, toUserId);
                }
                
            }
            if (code) {
                retJson.put(KeyConst.CODE, true);
                retJson.put(KeyConst.ERROR, MsgCode.SU012.get());
            } else {
                monitorEntity.setStatus(1);
                String msg = error.toString();
                if (StringUtils.isNotBlank(msg)) {
                    msg = msg.substring(1);
                }
                retJson.put(KeyConst.CODE, false);
                retJson.put(KeyConst.ERROR, msg);
            }
        } catch (Exception e) {
            retJson.put(KeyConst.CODE, false);
            retJson.put(KeyConst.ERROR, e.getMessage());
            monitorEntity.setStatus(1);
            log.debug("发送企业微信消息异常{}", e.getMessage(), e);
        }
        if (!model.isRetry()) {
            updateMonitor(model, monitorEntity);
        }
        
        return retJson;
    }
    
    // 更新监控状态
    private void updateMonitor(SendModel model, MessageMonitorEntity monitorEntity) {
        if (monitorEntity.getStatus().equals(1)) {
            monitorEntity.setRetryJson(JsonUtil.getObjectToString(model));
        }
        messageMonitorMapper.updateById(monitorEntity);
    }
    
    /**
     * 钉钉消息发送
     */
    public JSONObject sendDingTalk(SendModel model) {
        JSONObject retJson = new JSONObject();
        String monitorId = model.getMonitorId();
        MessageMonitorEntity monitorEntity = messageMonitorMapper.getInfo(model.getMonitorId());
        UserInfo userInfo = model.getUserInfo();
        List<String> toUserIdsList = model.getToUserIdsList();
        SendConfigTemplateEntity entity = model.getEntity();
        String sendType = model.getSendType();
        try {
            boolean code = true;
            StringBuilder error = new StringBuilder();
            monitorEntity.setMessageType(MessageTypeEnum.DING_MESSAGE.getCode());
            MessageTemplateConfigEntity msgTemEntity = messageTemplateConfigMapper.getInfo(entity.getTemplateId());
            if (msgTemEntity == null) {
                throw new DataException("消息模板数据不存在！");
            }
            SocialsSysConfig socialsConfig = sysconfigService.getSocialsConfig();
            if (socialsConfig.getDingSupplierId() == null) {
                throw new DataException("同步未配置");
            }
            IntgSupplierInfoVo intgSupplierInfoVo = intgSupplierService.getInfo(socialsConfig.getDingSupplierId());
            
            Map<String, String> objModel = getSystemConfig();
            DingTalkModel dingTalkModel = JsonUtil.getJsonToBean(objModel, DingTalkModel.class);
            String appKey = intgSupplierInfoVo.getSecretId();
            String appSecret = intgSupplierInfoVo.getSecretKey();
            String agentId = dingTalkModel.getDingAgentId();
            
            // 相关参数验证
            if (StringUtils.isEmpty(appKey)) {
                throw new DataException("AppKey为空！");
            }
            if (StringUtils.isEmpty(appSecret)) {
                throw new DataException("AppSecret为空！");
            }
            if (StringUtils.isEmpty(agentId)) {
                throw new DataException("agentId为空！");
            }
            boolean monitorChange = true;
            for (String toUserId : toUserIdsList) {
                // 获取系统配置
                String title = msgTemEntity.getTitle();
                String content = msgTemEntity.getContent();
                MessageRecordEntity messageRecordEntity = new MessageRecordEntity();
                messageRecordEntity.setReceiveUser(toUserId);
                messageRecordEntity.setSendTime(new Date());
                messageRecordEntity.setMonitorId(monitorId);
                error = new StringBuilder();
                UserEntity userEntity = userApi.getInfo(toUserId.split("-weituo")[0]);
                if (StringUtils.isEmpty(toUserId) || ObjectUtil.isEmpty(userEntity)) {
                    code = false;
                    error = error.append(MSG_NOUSER);
                    monitorChange = false;
                } else {
                    SendModel param = BeanUtil.copyProperties(model, SendModel.class);
                    param.setTitle(title);
                    param.setContent(content);
                    MsgContModel msgModel = getMsgModel(param, toUserId, msgTemEntity.getMessageType());
                    toUserId = msgModel.getToUserId();
                    title = msgModel.getTitle();
                    content = msgModel.getContent();
                    String dingUserId = "";
                    StringBuilder toDingUserId = new StringBuilder();
                    String toUserIdAll = "";
                    StringBuilder nullUserInfo = new StringBuilder();
                    // 创建消息实体
                    NoticeEntity noticeEntity = KingcmaioaMessageUtil.setMessageEntity(userInfo.getUserId(), content, null,
                            Integer.parseInt(sendType));
                    // 从同步表获取对应用户的钉钉ID
                    SynThirdInfoEntity synThirdInfoEntity = synThirdInfoApi.getInfoBySysObjId(
                            SynThirdConsts.THIRD_TYPE_DING, SynThirdConsts.DATA_TYPE_USER, toUserId);
                    if (synThirdInfoEntity == null) {
                        messageRecordEntity.setStatus(1);
                        messageRecordEntity.setDescription("第三方未绑定");
                        code = false;
                        error = error.append(" 第三方未绑定");
                    } else {
                        dingUserId = synThirdInfoEntity.getThirdObjId();
                        if (StringUtils.isEmpty(dingUserId)) {
                            nullUserInfo = nullUserInfo.append(",").append(toUserId);
                        } else {
                            toDingUserId = toDingUserId.append(",").append(dingUserId);
                        }
                        KingcmaioaMessageUtil.setMessageReceiveEntity(toUserId, title, Integer.valueOf(sendType));
                        
                        // 处理接收人员的钉钉号信息串并验证
                        toUserIdAll = toDingUserId.toString();
                        if (StringUtil.isNotEmpty(toUserIdAll)) {
                            toUserIdAll = toUserIdAll.substring(1);
                        }
                        if (StringUtils.isEmpty(toUserIdAll)) {
                            messageRecordEntity.setStatus(1);
                            code = false;
                            error = error.append("；")
                                    .append(userEntity.getRealName())
                                    .append("：")
                                    .append("接收人对应的钉钉号为空！");
                            messageRecordEntity.setDescription(error.toString());
                            monitorChange = false;
                        } else {
                            content = this.replaceContent(content);
                            // 发送钉钉信息
                            retJson = DingTalkUtil.sendDingMessage(appKey, appSecret, agentId, toUserIdAll, content);
                            if (!retJson.getBooleanValue(KeyConst.CODE)) {
                                code = false;
                                error = error.append("；")
                                        .append(userEntity.getRealName())
                                        .append("：")
                                        .append(retJson.get(KeyConst.ERROR));
                                messageRecordEntity.setStatus(1);
                                messageRecordEntity.setDescription(error.toString());
                                monitorChange = false;
                            } else {
                                // 钉钉号为空的信息写入备注
                                if (StringUtil.isNotEmpty(nullUserInfo.toString())) {
                                    noticeEntity.setExcerpt(nullUserInfo.substring(1) + "对应的钉钉号为空");
                                    messageRecordEntity.setStatus(1);
                                    messageRecordEntity.setDescription("对应的钉钉号为空");
                                } else {
                                    messageRecordEntity.setStatus(0);
                                    if (monitorChange) {
                                        monitorEntity.setStatus(0);
                                    }
                                }
                                
                            }
                        }
                    }
                    monitorEntity.setTitle(title);
                }
                messageRecordMapper.insert(messageRecordEntity);
                if (messageRecordEntity.getStatus() == 1 && !model.isRetry()) {
                    SendModel sendModel = BeanUtil.copyProperties(model, SendModel.class);
                    autoRetry(MessageTypeEnum.DING_MESSAGE, sendModel, toUserId);
                }
            }
            if (code) {
                retJson.put(KeyConst.CODE, true);
                retJson.put(KeyConst.ERROR, MsgCode.SU012.get());
            } else {
                monitorEntity.setStatus(1);
                String msg = error.toString();
                if (StringUtils.isNotBlank(msg)) {
                    msg = msg.substring(1);
                }
                retJson.put(KeyConst.CODE, false);
                retJson.put(KeyConst.ERROR, msg);
            }
        } catch (Exception e) {
            retJson.put(KeyConst.CODE, false);
            retJson.put(KeyConst.ERROR, e.getMessage());
            monitorEntity.setStatus(1);
            log.debug("发送钉钉消息异常{}", e.getMessage(), e);
        }
        if (!model.isRetry()) {
            updateMonitor(model, monitorEntity);
        }
        
        return retJson;
    }
    
    /**
     * 飞书消息发送
     */
    public JSONObject sendLark(SendModel model) {
        JSONObject retJson = new JSONObject();
        String monitorId = model.getMonitorId();
        MessageMonitorEntity monitorEntity = messageMonitorMapper.getInfo(model.getMonitorId());
        List<String> toUserIdsList = model.getToUserIdsList();
        SendConfigTemplateEntity entity = model.getEntity();
        String sendType = model.getSendType();
        try {
            boolean code = true;
            StringBuilder error = new StringBuilder();
            monitorEntity.setMessageType(MessageTypeEnum.FEISHU_MESSAGE.getCode());
            MessageTemplateConfigEntity msgTemEntity = messageTemplateConfigMapper.getInfo(entity.getTemplateId());
            if (msgTemEntity == null) {
                throw new DataException("消息模板数据不存在！");
            }
            SocialsSysConfig socialsConfig = sysconfigService.getSocialsConfig();
            if (socialsConfig.getFsSupplierId() == null) {
                throw new DataException("同步未配置");
            }
            IntgSupplierInfoVo intgSupplierInfoVo = intgSupplierService.getInfo(socialsConfig.getFsSupplierId());
            
            String appKey = intgSupplierInfoVo.getSecretId();
            String appSecret = intgSupplierInfoVo.getSecretKey();
            
            // 相关参数验证
            if (StringUtils.isEmpty(appKey)) {
                throw new DataException("AppKey为空！");
            }
            if (StringUtils.isEmpty(appSecret)) {
                throw new DataException("AppSecret为空！");
            }
            boolean monitorChange = true;
            for (String toUserId : toUserIdsList) {
                // 替换参数
                String title = msgTemEntity.getTitle();
                String content = msgTemEntity.getContent();
                MessageRecordEntity messageRecordEntity = new MessageRecordEntity();
                messageRecordEntity.setReceiveUser(toUserId);
                messageRecordEntity.setSendTime(new Date());
                messageRecordEntity.setMonitorId(monitorId);
                error = new StringBuilder();
                UserEntity userEntity = userApi.getInfo(toUserId.split("-weituo")[0]);
                if (StringUtils.isEmpty(toUserId) || ObjectUtil.isEmpty(userEntity)) {
                    messageRecordEntity.setStatus(1);
                    monitorChange = false;
                    code = false;
                    error = error.append(MSG_NOUSER);
                } else {
                    String originToUserId = toUserId;
                    SendModel param = BeanUtil.copyProperties(model, SendModel.class);
                    param.setTitle(title);
                    param.setContent(content);
                    // 使用通道类型 8，避免飞书通道复用站内模板时被当成站内信取 body JSON
                    MsgContModel msgModel = getMsgModel(param, toUserId, MessageTypeEnum.FEISHU_MESSAGE.getCode());
                    toUserId = msgModel.getToUserId();
                    title = msgModel.getTitle();
                    content = msgModel.getContent();
                    
                    String larkUserId = feishuPushHelper.resolveLarkUserId(toUserId);
                    if (StringUtils.isEmpty(larkUserId)) {
                        messageRecordEntity.setStatus(1);
                        messageRecordEntity.setDescription("第三方未绑定");
                        code = false;
                        error = error.append(" 第三方未绑定");
                    } else {
                        KingcmaioaMessageUtil.setMessageReceiveEntity(toUserId, title, Integer.valueOf(sendType));
                        content = this.replaceContent(content);
                        String flowBody = null;
                        if (CollUtil.isNotEmpty(model.getContentMsg())) {
                            flowBody = model.getContentMsg().get(originToUserId);
                            if (StringUtil.isEmpty(flowBody)) {
                                flowBody = model.getContentMsg().get(toUserId);
                            }
                        }
                        JSONObject cont = FeishuFlowCardSender.parseFlowCont(flowBody);
                        if (cont != null) {
                            retJson = feishuFlowCardSender.send(toUserId, title, content, flowBody, model.getUserInfo(),
                                    model.getParameterMap());
                            // 卡片发送失败时回退纯文本，避免正式通道失败且镜像又被跳过导致完全收不到
                            if (!LarkUtil.isSuccess(retJson)) {
                                log.warn("飞书流程卡片发送失败，回退文本 sysUserId={}, msg={}", toUserId,
                                        retJson.getString("msg"));
                                String larkText = FeishuPushHelper.resolveOutChannelText(title, content,
                                        model.getParameterMap());
                                if (StringUtil.isEmpty(larkText)) {
                                    larkText = StringUtil.isNotEmpty(title) ? title : "您有一条新的流程待办";
                                }
                                retJson = LarkUtil.sendLarkMessage(appKey, appSecret, larkUserId, larkText);
                            }
                        } else {
                            String larkText = FeishuPushHelper.resolveOutChannelText(title, content,
                                    model.getParameterMap());
                            if (StringUtil.isEmpty(larkText)) {
                                larkText = StringUtil.isNotEmpty(title) ? title : "您有一条新消息";
                            }
                            retJson = LarkUtil.sendLarkMessage(appKey, appSecret, larkUserId, larkText);
                        }
                        if (!LarkUtil.isSuccess(retJson)) {
                            messageRecordEntity.setDescription(retJson.getString("msg"));
                            messageRecordEntity.setStatus(1);
                            monitorChange = false;
                        } else {
                            messageRecordEntity.setStatus(0);
                            if (monitorChange) {
                                monitorEntity.setStatus(0);
                            }
                        }
                    }
                    monitorEntity.setTitle(title);
                }
                messageRecordMapper.insert(messageRecordEntity);
                if (messageRecordEntity.getStatus() == 1 && !model.isRetry()) {
                    SendModel sendModel = BeanUtil.copyProperties(model, SendModel.class);
                    autoRetry(MessageTypeEnum.FEISHU_MESSAGE, sendModel, toUserId);
                }
            }
            if (code) {
                retJson.put(KeyConst.CODE, true);
                retJson.put(KeyConst.ERROR, MsgCode.SU012.get());
            } else {
                monitorEntity.setStatus(1);
                String msg = error.toString();
                if (StringUtils.isNotBlank(msg)) {
                    msg = msg.substring(1);
                }
                retJson.put(KeyConst.CODE, false);
                retJson.put(KeyConst.ERROR, msg);
            }
        } catch (Exception e) {
            retJson.put(KeyConst.CODE, false);
            retJson.put(KeyConst.ERROR, e.getMessage());
            monitorEntity.setStatus(1);
            log.debug("发送飞书消息异常{}", e.getMessage(), e);
        }
        if (!model.isRetry()) {
            updateMonitor(model, monitorEntity);
        }
        return retJson;
    }
    
    /**
     * 发送邮件
     */
    public List<String> sendMail(SendModel model) {
        List<String> errList = new ArrayList<>();
        MessageMonitorEntity monitorEntity = messageMonitorMapper.getInfo(model.getMonitorId());
        UserInfo userInfo = model.getUserInfo();
        List<String> toUserIdsList = model.getToUserIdsList();
        String sendType = model.getSendType();
        try {
            monitorEntity.setMessageType(MessageTypeEnum.MAIL_MESSAGE.getCode());
            MessageTemplateConfigEntity msgTemEntity = messageTemplateConfigMapper.getInfo(
                    model.getEntity().getTemplateId());
            if (msgTemEntity == null) {
                throw new DataException("消息模板数据不存在！");
            }
            AccountEntity accountEntity = null;
            if ("1".equals(msgTemEntity.getEmailType())) {
                accountEntity = accountConfigMapper.getDefaultByMessageType(MessageTypeEnum.MAIL_MESSAGE.getCode());
            } else {
                IntgSupplierTplEntity tplEntity = intgSupplierTplService.getById(msgTemEntity.getTemplateId());
                if (tplEntity != null) {
                    List<AccountEntity> accountEntities = accountConfigMapper.getInfoBySupplierId(
                            tplEntity.getSupplierId(), MessageTypeEnum.MAIL_MESSAGE.getCode());
                    accountEntity = CollUtil.isEmpty(accountEntities) ? null : accountEntities.get(0);
                }
            }
            
            if (accountEntity == null || Objects.equals(accountEntity.getEnabledMark(), 0)) {
                throw new DataException(MsgCode.FA070.get(MsgCode.FA066.get()));
            }
            
            // 获取系统配置
            Map<String, String> objModel = new HashMap<>();
            objModel.put("emailSmtpHost", accountEntity.getSmtpServer());
            objModel.put("emailSmtpPort",
                    accountEntity.getSmtpPort() != null ? accountEntity.getSmtpPort().toString() : "");
            objModel.put("emailSenderName", accountEntity.getAddressName());
            objModel.put("emailAccount", accountEntity.getSmtpUser());
            objModel.put("emailPassword", accountEntity.getSmtpPassword());
            if (null != accountEntity.getSslLink()) {
                objModel.put("emailSsl", Boolean.toString(accountEntity.getSslLink().equals(1)));
            }
            
            EmailModel emailModel = JsonUtil.getJsonToBean(objModel, EmailModel.class);
            if (StringUtils.isEmpty(emailModel.getEmailSmtpHost())) {
                throw new DataException("SMTP服务为空！");
            }
            if (StringUtils.isEmpty(emailModel.getEmailSmtpPort())) {
                throw new DataException("SMTP端口为空！");
            }
            if (StringUtils.isEmpty(emailModel.getEmailAccount())) {
                throw new DataException("发件人邮箱为空！");
            }
            if (StringUtils.isEmpty(emailModel.getEmailPassword())) {
                throw new DataException("发件人密码为空！");
            }
            boolean monitorChange = true;
            for (String toUserId : toUserIdsList) {
                String title = msgTemEntity.getTitle();
                String content = msgTemEntity.getContent();
                MessageRecordEntity messageRecordEntity = new MessageRecordEntity();
                messageRecordEntity.setReceiveUser(toUserId);
                messageRecordEntity.setSendTime(new Date());
                messageRecordEntity.setMonitorId(monitorEntity.getId());
                UserEntity userEntity = userApi.getInfo(toUserId.split("-weituo")[0]);
                if (StringUtils.isEmpty(toUserId) || userEntity == null) {
                    messageRecordEntity.setStatus(1);
                    monitorChange = false;
                    errList.add("接收人为空");
                } else {
                    SendModel param = BeanUtil.copyProperties(model, SendModel.class);
                    param.setTitle(title);
                    param.setContent(content);
                    MsgContModel msgModel = getMsgModel(param, toUserId, msgTemEntity.getMessageType());
                    toUserId = msgModel.getToUserId();
                    title = msgModel.getTitle();
                    content = msgModel.getContent();
                    
                    StringBuilder nullUserInfo = new StringBuilder();
                    StringBuilder toUserMail = new StringBuilder();
                    String userEmailAll = "";
                    String userEmail = "";
                    String userName = "";
                    // 设置邮件标题
                    emailModel.setEmailTitle(title);
                    // 设置邮件内容
                    emailModel.setEmailContent(content);
                    // 创建消息实体
                    NoticeEntity noticeEntity = KingcmaioaMessageUtil.setMessageEntity(userInfo.getUserId(), title,
                            emailModel.getEmailContent(), Integer.parseInt(sendType));
                    
                    // 获取收件人的邮箱地址、创建消息用户实体
                    userEmail = StringUtils.isEmpty(userEntity.getEmail()) ? "" : userEntity.getEmail();
                    userName = userEntity.getRealName();
                    if (userEmail != null && !userEmail.isEmpty()) {
                        if (EmailUtil.isEmail(userEmail)) {
                            toUserMail = toUserMail.append(",")
                                    .append(userName)
                                    .append("<")
                                    .append(userEmail)
                                    .append(">");
                        }
                    } else {
                        nullUserInfo = nullUserInfo.append(",").append(toUserId);
                    }
                    KingcmaioaMessageUtil.setMessageReceiveEntity(toUserId, title, Integer.parseInt(sendType));
                    // 处理接收人员的邮箱信息串并验证
                    userEmailAll = toUserMail.toString();
                    if (StringUtil.isNotEmpty(userEmailAll)) {
                        userEmailAll = userEmailAll.substring(1);
                    }
                    if (StringUtils.isEmpty(userEmailAll)) {
                        messageRecordEntity.setStatus(1);
                        messageRecordEntity.setDescription("接收人对应的邮箱格式错误");
                        monitorChange = false;
                        errList.add("接收人对应的邮箱格式错误");
                    } else {
                        // 设置接收人员
                        emailModel.setEmailToUsers(userEmailAll);
                        // 发送邮件
                        JSONObject retJson = EmailUtil.sendMail(emailModel);
                        
                        if (!retJson.getBooleanValue(KeyConst.CODE)) {
                            messageRecordEntity.setStatus(1);
                            monitorChange = false;
                            errList.add("发送失败");
                            messageRecordEntity.setDescription(errList.toString());
                        } else {
                            // 邮箱地址为空的信息写入备注
                            if (StringUtil.isNotEmpty(nullUserInfo.toString())) {
                                noticeEntity.setExcerpt(nullUserInfo.substring(1) + "对应的邮箱为空");
                                messageRecordEntity.setStatus(1);
                                messageRecordEntity.setDescription("对应的邮箱为空");
                            } else {
                                messageRecordEntity.setStatus(0);
                                if (monitorChange) {
                                    monitorEntity.setStatus(0);
                                }
                            }
                        }
                    }
                    monitorEntity.setTitle(title);
                }
                messageRecordMapper.insert(messageRecordEntity);
                if (messageRecordEntity.getStatus() == 1 && !model.isRetry()) {
                    SendModel sendModel = BeanUtil.copyProperties(model, SendModel.class);
                    autoRetry(MessageTypeEnum.MAIL_MESSAGE, sendModel, toUserId);
                }
            }
            if (CollUtil.isNotEmpty(errList)) {
                monitorEntity.setStatus(1);
            }
        } catch (Exception e) {
            monitorEntity.setStatus(1);
            errList.add(e.getMessage());
            log.debug("邮件发送错误{}", e.getMessage(), e);
        }
        if (!model.isRetry()) {
            updateMonitor(model, monitorEntity);
        }
        
        return errList;
    }
    
    /**
     * 发送短信
     */
    public List<String> sendSms(SendModel model) {
        List<String> errList = new ArrayList<>();
        MessageMonitorEntity monitorEntity = messageMonitorMapper.getInfo(model.getMonitorId());
        UserInfo userInfo = model.getUserInfo();
        List<String> toUserIdsList = model.getToUserIdsList();
        SendConfigTemplateEntity entity = model.getEntity();
        Map<String, Object> parameterMap = model.getParameterMap();
        Map<String, String> contentMsg = model.getContentMsg();
        try {
            String sendConfigId = entity.getSendConfigId();
            SendMessageConfigEntity sendMessageConfigEntity = sendMessageConfigMapper.getInfo(sendConfigId);
            if (sendMessageConfigEntity == null) {
                throw new DataException("发送配置数据不存在！");
            }
            // 获取消息模板详情
            MessageTemplateConfigEntity msgTemEntity = messageTemplateConfigMapper.getInfo(entity.getTemplateId());
            IntgSupplierTplEntity tplEntity = intgSupplierTplService.getById(msgTemEntity.getTemplateId());
            if (tplEntity == null) {
                throw new DataException("供应商模板数据不存在！");
            }
            IntgSupplierInfoVo info = intgSupplierService.getInfo(tplEntity.getSupplierId());
            //获取短信配置
            List<AccountEntity> accountEntities = accountConfigMapper.getInfoBySupplierId(info.getId(),
                    MessageTypeEnum.SMS_MESSAGE.getCode());
            AccountEntity accountEntity = CollUtil.isEmpty(accountEntities) ? null : accountEntities.get(0);
            if (accountEntity == null || Objects.equals(accountEntity.getEnabledMark(), 0)) {
                throw new DataException(MsgCode.FA070.get(MsgCode.FA067.get()));
            }
            
            //账号配置——短信
            Map<String, String> objModel = new HashMap<>(16);
            objModel.put("aliAccessKey", info.getSecretId());
            objModel.put("aliSecret", info.getSecretKey());
            objModel.put("tencentSecretId", info.getSecretId());
            objModel.put("tencentSecretKey", info.getSecretKey());
            objModel.put("tencentAppId", accountEntity.getSdkAppId());
            objModel.put("tencentAppKey", info.getSecretKey());
            SmsModel smsConfig = JsonUtil.getJsonToBean(objModel, SmsModel.class);
            boolean monitorChange = true;
            monitorEntity.setSendType(sendMessageConfigEntity.getSendType());
            monitorEntity.setMessageType(accountEntity.getMessageType());
            monitorEntity.setStatus(2);
            for (String toUserId : toUserIdsList) {
                MessageRecordEntity messageRecordEntity = new MessageRecordEntity();
                messageRecordEntity.setReceiveUser(toUserId);
                messageRecordEntity.setSendTime(new Date());
                messageRecordEntity.setMonitorId(monitorEntity.getId());
                String msg = contentMsg.get(toUserId) != null ? contentMsg.get(toUserId) : "{}";
                if (toUserId.contains("-weituo")) {
                    toUserId = toUserId.split("-weituo")[0];
                }
                byte[] bytes = msg.getBytes(StandardCharsets.UTF_8);
                String encode = Base64.getEncoder().encodeToString(bytes);
                //流程审批页面链接地址
                String pcLink = WORK_FLOW_DETAIL + encode;
                String appLink = FLOW_BEFORE + encode;
                //转换为短链
                String shortLink = shortLInkMapper.shortLink(pcLink + toUserId + msgTemEntity.getMessageType());
                shortLink = getShortLink(pcLink, toUserId, shortLink, msgTemEntity.getMessageType());
                //发送给用户的链接
                String link = configValueUtil.getApiDomain() + SHORT_LINK_URL + shortLink;
                if (StringUtils.isNotBlank(userInfo.getTenantId())) {
                    link = link + "/" + userInfo.getTenantId();
                }
                int company = 1;
                // 组装接受用户
                StringBuilder toUserIdList = new StringBuilder();
                UserEntity userEntity = userApi.getInfo(toUserId);
                if (isPhone(userEntity.getMobilePhone())) {
                    toUserIdList.append(userEntity.getMobilePhone());
                    toUserIdList.append(",");
                }
                //获取消息模板参数
                Map<String, Object> msgMap = getParamMap(entity.getId(), parameterMap);
                //短信参数
                Map<String, Object> smsMap;
                smsMap = msgVariableMapper.getParamMap(entity.getTemplateId(), msgMap);
                if (ObjectUtil.isNotEmpty(smsMap) && smsMap.containsValue(MsgSysParam.FLOW_LINK)) {
                    //链接数据保存
                    this.saveShortLink(pcLink, appLink, shortLink, userInfo, toUserId, msg);
                    for (Map.Entry<String, Object> keyItem : smsMap.entrySet()) {
                        if (keyItem.getValue() != null && MsgSysParam.FLOW_LINK.equals(keyItem.getValue().toString())) {
                            smsMap.put(keyItem.getKey(), link + " ");
                        }
                    }
                }
                String endPoint = "";
                endPoint = accountEntity.getEndPoint();
                String content = SmsUtil.querySmsTemplateContent(company, smsConfig, endPoint,
                        accountEntity.getRegion(), msgTemEntity.getTemplateId());
                if (StringUtils.isNotBlank(content) && !"null".equals(content) && ObjectUtil.isNotEmpty(smsMap)) {
                    if (accountEntity.getCategory().equals(MessageEnum.ALI_YUN.getCode())) {
                        if (content.contains("${")) {
                            for (Map.Entry<String, Object> keyItem : smsMap.entrySet()) {
                                content = content.replace("${" + keyItem.getKey() + "}", keyItem.getValue().toString());
                            }
                        }
                    } else if (accountEntity.getCategory().equals(MessageEnum.TENCENT.getCode()) && content.contains(
                            "{")) {
                        for (Map.Entry<String, Object> keyItem : smsMap.entrySet()) {
                            content = content.replace("{" + keyItem.getKey() + "}", keyItem.getValue().toString());
                        }
                    }
                }
                if (StringUtils.isEmpty(toUserIdList)) {
                    messageRecordEntity.setStatus(1);
                    messageRecordEntity.setDescription("接收人对应的手机号码格式错误");
                    monitorChange = false;
                    errList.add("全部接收人对应的手机号码格式错误");
                } else {
                    String string = SmsUtil.sentSms(company, smsConfig, endPoint, accountEntity.getRegion(),
                            toUserIdList.toString(), tplEntity.getSmsSignature(), tplEntity.getEnCode(), smsMap);
                    if (string.contains("发送短信失败")) {
                        messageRecordEntity.setDescription(string);
                        messageRecordEntity.setStatus(1);
                        errList.add(string);
                    } else {
                        messageRecordEntity.setStatus(0);
                        if (monitorChange) {
                            monitorEntity.setStatus(0);
                        }
                    }
                }
                messageRecordMapper.insert(messageRecordEntity);
                if (messageRecordEntity.getStatus() == 1 && !model.isRetry()) {
                    SendModel sendModel = BeanUtil.copyProperties(model, SendModel.class);
                    autoRetry(MessageTypeEnum.SMS_MESSAGE, sendModel, toUserId);
                }
            }
            if (CollUtil.isNotEmpty(errList)) {
                monitorEntity.setStatus(1);
            }
        } catch (Exception e) {
            errList.add(e.getMessage());
            monitorEntity.setStatus(1);
            log.debug("发送短信异常{}", e.getMessage(), e);
        }
        if (!model.isRetry()) {
            updateMonitor(model, monitorEntity);
        }
        
        return errList;
    }
    
    /**
     * 公众号消息发送
     */
    public JSONObject sendWXGzhChat(SendModel model) {
        //消息监控
        JSONObject retJson = new JSONObject();
        MessageMonitorEntity monitorEntity = messageMonitorMapper.getInfo(model.getMonitorId());
        UserInfo userInfo = model.getUserInfo();
        List<String> toUserIdsList = model.getToUserIdsList();
        SendConfigTemplateEntity entity = model.getEntity();
        Map<String, Object> parameterMap = model.getParameterMap();
        Map<String, String> contentMsg = model.getContentMsg();
        try {
            monitorEntity.setMessageType(MessageTypeEnum.WECHAT_MESSAGE.getCode());
            boolean code = true;
            StringBuilder error = new StringBuilder();
            // 获取消息模板详情
            MessageTemplateConfigEntity msgTemEntity = messageTemplateConfigMapper.getInfo(entity.getTemplateId());
            if (ObjectUtil.isEmpty(msgTemEntity)) {
                throw new DataException("消息模板数据不存在！");
            }
            IntgSupplierTplEntity tplEntity = intgSupplierTplService.getById(msgTemEntity.getTemplateId());
            if (tplEntity == null) {
                throw new DataException("供应商模板数据不存在！");
            }
            IntgSupplierInfoVo intgSupplierInfoVo = intgSupplierService.getInfo(tplEntity.getSupplierId());
            List<AccountEntity> accountEntities = accountConfigMapper.getInfoBySupplierId(tplEntity.getSupplierId(),
                    MessageTypeEnum.WECHAT_MESSAGE.getCode());
            AccountEntity accountEntity = CollUtil.isEmpty(accountEntities) ? null : accountEntities.get(0);
            if (accountEntity == null || Objects.equals(accountEntity.getEnabledMark(), 0)) {
                throw new DataException(MsgCode.FA070.get(MsgCode.FA068.get()));
            }
            
            // 获取系统配置
            IntgSupplierInfoVo info = intgSupplierService.getInfo(accountEntity.getSupplierId());
            String appId = info.getSecretId();
            String appsecret = info.getSecretKey();
            String wxxcxAppId = msgTemEntity.getXcxAppId();
            String type = msgTemEntity.getWxSkip();
            // 消息模板 f_template_id 存供应商模板主键；微信 template_id 在供应商模板 f_en_code
            String templateKId = StringUtils.isNotBlank(tplEntity.getEnCode()) ? tplEntity.getEnCode()
                    : msgTemEntity.getTemplateId();
            String content;
            if (StringUtil.isEmpty(templateKId)) {
                throw new DataException("微信公众号模板id未创建！");
            }
            if (StringUtil.isEmpty(appId)) {
                throw new DataException("公众号appid为空为空！");
            }
            if (StringUtil.isEmpty(appsecret)) {
                throw new DataException("公众号appsecret为空为空！");
            }
            // 获取微信公众号的token
            String token = WXGZHWebChatUtil.getAccessToken(appId, appsecret);
            if (StringUtil.isEmpty(token)) {
                throw new DataException("获取微信公众号token失败！");
            }
            //获取消息模板参数
            Map<String, Object> msgMap = SentMessageUtil.getParamMap(entity.getId(), parameterMap);
            //微信公众号参数
            Map<String, Object> smsMap;
            smsMap = msgVariableMapper.getParamMap(entity.getTemplateId(), msgMap);
            smsMap.remove(KeyConst.TITLE);
            if (smsMap.isEmpty()) {
                throw new DataException("公众号模板参数为空！");
            }
            boolean monitorChange = true;
            for (String toUserId : toUserIdsList) {
                MessageRecordEntity messageRecordEntity = new MessageRecordEntity();
                messageRecordEntity.setReceiveUser(toUserId);
                messageRecordEntity.setSendTime(new Date());
                messageRecordEntity.setMonitorId(monitorEntity.getId());
                error = new StringBuilder();
                UserEntity userEntity = userApi.getById(toUserId.split("-weituo")[0]);
                if (StringUtil.isEmpty(toUserId) || ObjectUtil.isEmpty(userApi.getById(toUserId))) {
                    messageRecordEntity.setStatus(1);
                    code = false;
                    error = error.append(MSG_NOUSER);
                } else {
                    // 微信公众号发送消息
                    String msg = contentMsg.get(toUserId) != null ? contentMsg.get(toUserId) : "{}";
                    if (toUserId.contains("-weituo")) {
                        toUserId = toUserId.split("-weituo")[0];
                    }
                    byte[] bytes = msg.getBytes(StandardCharsets.UTF_8);
                    String encode = Base64.getEncoder().encodeToString(bytes);
                    //流程审批页面链接地址
                    String pcLink = WORK_FLOW_DETAIL + encode;
                    String appLink = FLOW_BEFORE + encode;
                    //转换为短链
                    String shortLink = shortLInkMapper.shortLink(pcLink + toUserId + msgTemEntity.getMessageType());
                    shortLink = getShortLink(pcLink, toUserId, shortLink, msgTemEntity.getMessageType());
                    if (!"1".equals(type)) {
                        //链接数据保存
                        this.saveShortLink(pcLink, appLink, shortLink, userInfo, toUserId, msg);
                    }
                    String link = configValueUtil.getApiDomain() + SHORT_LINK_URL + shortLink;
                    String tenantId = userInfo != null ? userInfo.getTenantId() : null;
                    if (StringUtils.isNotBlank(tenantId)) {
                        link = link + "/" + tenantId;
                    }
                    if (ObjectUtil.isNotEmpty(smsMap)) {
                        for (Map.Entry<String, Object> keyItem : smsMap.entrySet()) {
                            if (keyItem.getValue() != null && MsgSysParam.FLOW_LINK.equals(
                                    keyItem.getValue().toString())) {
                                smsMap.put(keyItem.getKey(), link);
                            }
                        }
                    }
                    WechatUserEntity wechatUserEntity = wechatUserMapper.getInfoByGzhId(toUserId,
                            intgSupplierInfoVo.getSecretId());
                    
                    if (wechatUserEntity != null) {
                        // closeMark=1 表示已关注；取消关注后不再推送
                        if (Objects.equals(wechatUserEntity.getCloseMark(), 0)) {
                            code = false;
                            error = error.append("；")
                                    .append(userEntity.getRealName())
                                    .append("：")
                                    .append("用户已取消关注公众号");
                            messageRecordEntity.setStatus(1);
                            messageRecordEntity.setDescription(error.toString());
                            monitorChange = false;
                        } else if (StringUtils.isNotBlank(wechatUserEntity.getOpenId())) {
                            String openid = wechatUserEntity.getOpenId();
                            String apptoken = AuthUtil.loginTempUser(toUserId, tenantId);
                            String pagepath = FLOW_BEFORE + encode + "&token=" + apptoken;
                            if (ObjectUtil.isNotEmpty(smsMap)) {
                                //参数封装
                                String message = WXGZHWebChatUtil.messageJson(templateKId, openid, wxxcxAppId, pagepath,
                                        smsMap, type, link);
                                //发送信息
                                message = this.replaceContent(message);
                                retJson = WXGZHWebChatUtil.sendMessage(token, message);
                            }
                            JSONObject rstObj = WXGZHWebChatUtil.getMessageList(token);
                            List<WxgzhMessageModel> wxgzhMessageModelList = JsonUtil.getJsonToList(
                                    rstObj.get("template_list"), WxgzhMessageModel.class);
                            WxgzhMessageModel messageModel = wxgzhMessageModelList.stream()
                                    .filter(t -> t.getTemplateId().equals(templateKId))
                                    .findFirst()
                                    .orElse(null);
                            if (messageModel != null) {
                                content = messageModel.getContent();
                                if (StringUtils.isNotBlank(content) && !"null".equals(content) && ObjectUtil.isNotEmpty(
                                        smsMap) && content.contains(".DATA}")) {
                                    for (Map.Entry<String, Object> keyItem : smsMap.entrySet()) {
                                        content = content.replace(keyItem.getKey(), keyItem.getValue().toString());
                                    }
                                }
                            }
                            
                            if (!retJson.getBooleanValue(KeyConst.CODE)) {
                                code = false;
                                error = error.append("；")
                                        .append(userEntity.getRealName())
                                        .append("：")
                                        .append(retJson.get(KeyConst.ERROR));
                                messageRecordEntity.setStatus(1);
                                messageRecordEntity.setDescription(error.toString());
                                monitorChange = false;
                            } else {
                                messageRecordEntity.setStatus(0);
                                if (monitorChange) {
                                    monitorEntity.setStatus(0);
                                }
                            }
                        } else {
                            code = false;
                            error = error.append("；")
                                    .append(userEntity.getRealName())
                                    .append("：")
                                    .append("账号未绑定公众号");
                            monitorEntity.setStatus(0);
                            monitorChange = false;
                            messageRecordEntity.setStatus(0);
                            messageRecordEntity.setDescription(error.toString());
                        }
                    } else {
                        code = false;
                        error = error.append("；")
                                .append(userEntity.getRealName())
                                .append("：")
                                .append("账号未绑定公众号");
                        messageRecordEntity.setStatus(1);
                        messageRecordEntity.setDescription(error.toString());
                    }
                }
                messageRecordMapper.insert(messageRecordEntity);
                if (messageRecordEntity.getStatus() == 1 && !model.isRetry()) {
                    SendModel sendModel = BeanUtil.copyProperties(model, SendModel.class);
                    autoRetry(MessageTypeEnum.WECHAT_MESSAGE, sendModel, toUserId);
                }
            }
            if (code) {
                retJson.put(KeyConst.CODE, true);
                retJson.put(KeyConst.ERROR, MsgCode.SU012.get());
            } else {
                monitorEntity.setStatus(1);
                String msg = error.toString();
                if (StringUtils.isNotBlank(msg)) {
                    msg = msg.substring(1);
                }
                retJson.put(KeyConst.CODE, false);
                retJson.put(KeyConst.ERROR, msg);
            }
        } catch (Exception e) {
            retJson.put(KeyConst.CODE, false);
            retJson.put(KeyConst.ERROR, e.getMessage());
            monitorEntity.setStatus(1);
            log.debug("发送公众号信息异常{}", e.getMessage(), e);
        }
        if (!model.isRetry()) {
            updateMonitor(model, monitorEntity);
        }
        
        return retJson;
    }
    
    /**
     * 机器人消息发送
     */
    public JSONObject sendWebHook(SendModel model) {
        JSONObject retJson = new JSONObject();
        String monitorId = model.getMonitorId();
        MessageMonitorEntity monitorEntity = messageMonitorMapper.getInfo(model.getMonitorId());
        SendConfigTemplateEntity entity = model.getEntity();
        Map<String, Object> parameterMap = model.getParameterMap();
        try {
            monitorEntity.setMessageType(MessageTypeEnum.WEB_HOOK_MESSAGE.getCode());
            MessageTemplateConfigEntity msgTemEntity = messageTemplateConfigMapper.getInfo(entity.getTemplateId());
            
            AccountEntity accountEntity = accountConfigMapper.getDefaultByMessageType(
                    MessageTypeEnum.WEB_HOOK_MESSAGE.getCode());
            if (accountEntity == null || Objects.equals(accountEntity.getEnabledMark(), 0)) {
                throw new DataException(MsgCode.FA070.get(MsgCode.FA069.get()));
            }
            String title = msgTemEntity.getTitle();
            String content = msgTemEntity.getContent();
            if (StringUtil.isNotEmpty(title)) {
                StringSubstitutor strSubstitutor = new StringSubstitutor(parameterMap, "{", "}");
                title = strSubstitutor.replace(title);
            }
            if (StringUtil.isNotEmpty(content)) {
                StringSubstitutor strSubstitutor = new StringSubstitutor(parameterMap, "{", "}");
                content = strSubstitutor.replace(content);
            }
            MessageRecordEntity messageRecordEntity = new MessageRecordEntity();
            messageRecordEntity.setSendTime(new Date());
            messageRecordEntity.setMonitorId(monitorId);
            messageRecordEntity.setStatus(0);
            monitorEntity.setStatus(0);
            monitorEntity.setTitle(title);
            boolean hasErr = false;
            String errMsg = "";
            content = this.replaceContent(content);
            String category = accountEntity.getCategory();
            MessageEnum byCode = MessageEnum.getByCode(category);
            switch (Objects.requireNonNull(byCode)) {
                case DING:
                    //钉钉
                    JSONObject dingObject = new JSONObject();
                    if (Objects.equals(1, accountEntity.getApproveType())) {
                        dingObject = WebHookUtil.sendDDMessage(accountEntity.getWebhookAddress(), content);
                    } else if (Objects.equals(2, accountEntity.getApproveType())) {
                        dingObject = WebHookUtil.sendDingDing(accountEntity.getWebhookAddress(),
                                accountEntity.getToken(), content);
                    }
                    Integer dingCode = (Integer) dingObject.get("errcode");
                    if (dingCode == null || !dingCode.equals(0)) {
                        hasErr = true;
                        errMsg = dingObject.toString();
                    }
                    
                    break;
                case QY:
                    JSONObject qyObject = new JSONObject();
                    if (Objects.equals(1, accountEntity.getApproveType())) {
                        qyObject = WebHookUtil.callWeChatBot(accountEntity.getWebhookAddress(), content);
                    }
                    Integer qyCode = (Integer) qyObject.get("errcode");
                    if (qyCode == null || !qyCode.equals(0)) {
                        hasErr = true;
                        errMsg = qyObject.toString();
                    }
                    break;
                case LARK:
                    JSONObject larkObject = new JSONObject();
                    if (Objects.equals(1, accountEntity.getApproveType())) {
                        larkObject = WebHookUtil.sendLarkBot(accountEntity.getWebhookAddress(), content);
                        
                    } else if (Objects.equals(2, accountEntity.getApproveType())) {
                        larkObject = WebHookUtil.sendLarkBotEncryption(accountEntity.getWebhookAddress(),
                                accountEntity.getToken(), content);
                    }
                    boolean larkCode = larkObject.getBooleanValue("code");
                    if (!larkCode) {
                        hasErr = true;
                        errMsg = larkObject.getString("msg");
                    }
                    break;
                default:
                    break;
            }
            if (hasErr) {
                // 异常信息
                messageRecordEntity.setStatus(1);
                monitorEntity.setStatus(1);
                messageRecordEntity.setDescription(errMsg);
                retJson.put(KeyConst.CODE, false);
                retJson.put(KeyConst.ERROR, errMsg);
            } else {
                messageRecordEntity.setStatus(0);
                monitorEntity.setStatus(0);
                retJson.put(KeyConst.CODE, true);
                retJson.put(KeyConst.ERROR, MsgCode.SU012.get());
            }
            messageRecordMapper.insert(messageRecordEntity);
            if (messageRecordEntity.getStatus() == 1 && !model.isRetry()) {
                SendModel sendModel = BeanUtil.copyProperties(model, SendModel.class);
                autoRetry(MessageTypeEnum.WEB_HOOK_MESSAGE, sendModel, "");
            }
        } catch (Exception e) {
            retJson.put(KeyConst.CODE, true);
            retJson.put(KeyConst.ERROR, e.getMessage());
            monitorEntity.setStatus(1);
            log.debug("发送webhook信息异常{}", e.getMessage(), e);
        }
        if (!model.isRetry()) {
            updateMonitor(model, monitorEntity);
        }
        
        return retJson;
    }
    
    /**
     * 获取系统配置
     */
    private Map<String, String> getSystemConfig() {
        // 获取系统配置
        List<SysConfigEntity> configList = sysconfigService.getList("SysConfig");
        Map<String, String> objModel = new HashMap<>(16);
        for (SysConfigEntity entity : configList) {
            objModel.put(entity.getFkey(), entity.getValue());
        }
        return objModel;
    }
    
    private String getShortLink(String pcLink, String userId, String shortLink, String type) {
        if (StringUtils.isNotBlank(shortLink)) {
            ShortLinkEntity entity = shortLInkMapper.getInfoByLink(shortLink);
            if (entity != null) {
                if (pcLink.equals(entity.getRealPcLink())) {
                    return shortLink;
                } else {
                    shortLink = shortLInkMapper.shortLink(pcLink + userId + type);
                    return getShortLink(pcLink, userId, shortLink, type);
                }
            } else {
                return shortLink;
            }
        } else {
            shortLink = shortLInkMapper.shortLink(pcLink + userId + type);
            return getShortLink(pcLink, userId, shortLink, type);
        }
    }
    
    public void saveShortLink(String pcLink, String appLink, String shortLink, UserInfo userInfo, String userId,
            String bodyText) {
        ShortLinkEntity shortLinkEntity = shortLInkMapper.getInfoByLink(shortLink);
        if (shortLinkEntity == null) {
            ShortLinkEntity entity = new ShortLinkEntity();
            Map<String, String> sysConfig = getSystemConfig();
            String linkTime = sysConfig.get("linkTime");
            Integer isClick = 0;
            if (StringUtils.isNotBlank(sysConfig.get(KeyConst.IS_CLICK)) && !"null".equals(
                    sysConfig.get(KeyConst.IS_CLICK))) {
                isClick = Integer.parseInt(sysConfig.get(KeyConst.IS_CLICK));
            }
            int unClickNum = 20;
            if (StringUtils.isNotBlank(sysConfig.get(KeyConst.UN_CLICK_NUM)) && !"null".equals(
                    sysConfig.get(KeyConst.UN_CLICK_NUM))) {
                unClickNum = Integer.parseInt(sysConfig.get(KeyConst.UN_CLICK_NUM));
            }
            entity.setId(RandomUtil.uuId());
            entity.setRealPcLink(pcLink);
            entity.setRealAppLink(appLink);
            entity.setShortLink(shortLink);
            entity.setBodyText(bodyText);
            entity.setUserId(userId);
            entity.setIsUsed(isClick);
            entity.setUnableNum(unClickNum);
            entity.setClickNum(0);
            if (StringUtil.isNotEmpty(linkTime)) {
                Date unableTime = getUnableTime(linkTime);
                entity.setUnableTime(unableTime);
            } else {
                entity.setUnableTime(DateUtil.dateAddHours(DateUtil.getNowDate(), 24));
            }
            entity.setCreatorTime(DateUtil.getNowDate());
            entity.setCreatorUserId(userInfo.getUserId());
            shortLInkMapper.insert(entity);
        }
    }
    
    public String replaceContent(String content) {
        List<MsgSensitiveEntity> msgSensitiveEntities = msgSensitiveMapper.getList(1);
        for (MsgSensitiveEntity msgSensitiveEntity : msgSensitiveEntities) {
            String sensitiveWord = msgSensitiveEntity.getSensitiveWord();
            String replaceText = msgSensitiveEntity.getReplaceText();
            if (StringUtils.isNotEmpty(content) && content.contains(sensitiveWord) && StringUtils.isNotEmpty(
                    replaceText)) {
                content = content.replace(sensitiveWord, replaceText);
            }
        }
        return content;
    }
    
    // 替换单个用户消息的标题和内容
    public MsgContModel getMsgModel(SendModel model, String toUserId, String msgType) {
        String title = model.getTitle();
        String content = model.getContent();
        Map<String, String> contentMsg = model.getContentMsg();
        UserInfo userInfo = model.getUserInfo();
        Map<String, Object> parameterMap = model.getParameterMap();
        
        // 个人消息不为空的情况下才替换body
        String bodyContent = "";
        if (CollUtil.isNotEmpty(contentMsg) && contentMsg.get(toUserId) != null) {
            bodyContent = contentMsg.get(toUserId);
        }
        if (toUserId.contains("-weituo")) {
            toUserId = toUserId.split("-weituo")[0];
        }
        // 流程才有外链内容
        if ((StringUtils.isNotEmpty(title) && title.contains(FLOW_LINK_1)) || (StringUtils.isNotEmpty(content)
                && content.contains(FLOW_LINK_1))) {
            String linkContent = StringUtils.isNotEmpty(bodyContent) ? bodyContent : "{}";
            byte[] bytes = linkContent.getBytes(StandardCharsets.UTF_8);
            String encode = Base64.getEncoder().encodeToString(bytes);
            //流程审批页面链接地址
            String pcLink = WORK_FLOW_DETAIL + encode;
            String appLink = FLOW_BEFORE + encode;
            //转换为短链
            String shortLink = shortLInkMapper.shortLink(pcLink + toUserId + msgType);
            String link = configValueUtil.getApiDomain() + SHORT_LINK_URL + shortLink;
            if (StringUtils.isNotBlank(userInfo.getTenantId())) {
                link = link + "/" + userInfo.getTenantId();
            }
            if (StringUtils.isNotEmpty(title)) {
                title = title.replace(FLOW_LINK_1, link + " ");
            }
            if (StringUtils.isNotEmpty(content)) {
                content = content.replace(FLOW_LINK_1, link + " ");
            }
            //链接数据保存
            this.saveShortLink(pcLink, appLink, shortLink, userInfo, toUserId, linkContent);
        }
        if (StringUtil.isNotEmpty(title)) {
            StringSubstitutor strSubstitutor = new StringSubstitutor(parameterMap, "{", "}");
            title = strSubstitutor.replace(title);
        }
        if (StringUtil.isNotEmpty(content)) {
            StringSubstitutor strSubstitutor = new StringSubstitutor(parameterMap, "{", "}");
            content = strSubstitutor.replace(content);
        }
        title = this.replaceContent(title);
        content = this.replaceContent(content);
        return new MsgContModel(toUserId, title,
                StringUtil.isNotEmpty(bodyContent) && MessageTypeEnum.SYS_MESSAGE.getCode().equals(msgType)
                        ? bodyContent : content);
    }
    
    public void msgExecute(UserInfo userInfo, String templateId) {
        try {
            if (log.isDebugEnabled()) {
                log.debug("msgExecute-userInfo: {}", JsonUtil.getObjectToString(userInfo));
                log.debug("msgExecute-templateId: {}", templateId);
            }
            String url = configValueUtil.getApiDomain() + "/api/workflow/trigger/MsgExecute";
            Map<String, Object> map = new HashMap<>();
            map.put("id", templateId);
            map.put("userInfo", userInfo);
            HttpRequest request = HttpRequest.of(url).method(Method.POST).body(JsonUtil.getObjectToString(map));
            log.debug("map: {} ", JsonUtil.getObjectToString(map));
            log.debug("url: {} ", url);
            request.header(Constants.AUTHORIZATION, userInfo.getToken());
            String body = request.execute().body();
            log.debug("body: {}", body);
        } catch (Exception e) {
            log.debug("Exception: {}", e.getMessage());
        }
    }
    
    public MessageMonitorEntity createMonitor(Integer sendType, String title, UserInfo userInfo,
            MessageTemplateConfigEntity templateConfigEntity, Map<String, Object> msgMap) {
        MessageMonitorEntity monitorEntity = new MessageMonitorEntity();
        monitorEntity.setId(RandomUtil.uuId());
        monitorEntity.setSendTime(DateUtil.getNowDate());
        monitorEntity.setSendType(sendType);
        monitorEntity.setMessageType(templateConfigEntity.getMessageType());
        monitorEntity.setCreatorTime(DateUtil.getNowDate());
        monitorEntity.setCreatorUserId(userInfo.getUserId());
        monitorEntity.setStatus(2);
        if (BeanUtil.isNotEmpty(templateConfigEntity)) {
            title = templateConfigEntity.getTitle();
            monitorEntity.setCategory(templateConfigEntity.getCategory());
        }
        if (StringUtil.isNotEmpty(title)) {
            StringSubstitutor strSubstitutor = new StringSubstitutor(msgMap, "{", "}");
            title = strSubstitutor.replace(title);
        }
        monitorEntity.setTitle(title);
        messageMonitorMapper.insert(monitorEntity);
        return monitorEntity;
    }
    
    /**
     * 消息自动重发
     *
     * @param messageTypeEnum 消息类型
     * @param sendModel       发送实体
     * @param toUserId        用户信息
     */
    public void autoRetry(MessageTypeEnum messageTypeEnum, SendModel sendModel, String toUserId) {
        sendModel.setToUserIdsList(ImmutableList.of(toUserId));
        sendModel.setRetry(true);
        SocialsSysConfig socialsConfig = sysconfigService.getSysConfig();
        Integer messageResendMechanism = socialsConfig.getMessageResendMechanism();
        //重发次数
        Integer messageResendNumber = socialsConfig.getMessageResendNumber();
        if (messageResendMechanism == null || messageResendMechanism == 0 || messageResendNumber == null
                || messageResendNumber <= 0) {
            return;
        }
        for (int i = 0; i < messageResendNumber; i++) {
            switch (messageTypeEnum) {
                case SMS_MESSAGE:
                    sendSms(sendModel);
                    break;
                case WECHAT_MESSAGE:
                    sendWXGzhChat(sendModel);
                    break;
                case DING_MESSAGE:
                    sendDingTalk(sendModel);
                    break;
                case QY_MESSAGE:
                    sendQyWebChat(sendModel);
                    break;
                case MAIL_MESSAGE:
                    sendMail(sendModel);
                    break;
                case FEISHU_MESSAGE:
                    sendLark(sendModel);
                    break;
                case WEB_HOOK_MESSAGE:
                    sendWebHook(sendModel);
                    break;
                default:
                    break;
            }
        }
        
    }
}
