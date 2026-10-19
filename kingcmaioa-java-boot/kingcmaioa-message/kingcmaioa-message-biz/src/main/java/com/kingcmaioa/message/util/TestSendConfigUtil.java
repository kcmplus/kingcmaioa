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

import cn.hutool.core.collection.CollUtil;
import com.alibaba.fastjson2.JSONObject;
import com.kingcmaioa.base.UserInfo;
import com.kingcmaioa.base.entity.BusinessCategoryEntity;
import com.kingcmaioa.base.mapper.BusinessCategoryMapper;
import com.kingcmaioa.constant.KeyConst;
import com.kingcmaioa.exception.DataException;
import com.kingcmaioa.message.entity.MessageMonitorEntity;
import com.kingcmaioa.message.entity.MessageTemplateConfigEntity;
import com.kingcmaioa.message.entity.SendConfigTemplateEntity;
import com.kingcmaioa.message.entity.SendMessageConfigEntity;
import com.kingcmaioa.message.enums.BusinessCategoryEnum;
import com.kingcmaioa.message.enums.MessageTypeEnum;
import com.kingcmaioa.message.model.SentMessageForm;
import com.kingcmaioa.message.model.message.SendModel;
import com.kingcmaioa.message.model.messagetemplateconfig.TemplateParamModel;
import com.kingcmaioa.message.model.sendmessageconfig.SendConfigTemplateModel;
import com.kingcmaioa.message.service.MessageTemplateConfigService;
import com.kingcmaioa.message.service.SendConfigTemplateService;
import com.kingcmaioa.message.service.SendMessageConfigService;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.ThreadPoolExecutorUtil;
import com.kingcmaioa.util.UserProvider;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

@Slf4j
@Component
@RequiredArgsConstructor
public class TestSendConfigUtil {
    
    private final MessageTemplateConfigService messageTemplateConfigService;
    
    private final BusinessCategoryMapper businessCategoryMapper;
    
    private final SentMessageUtil sentMessageUtil;
    
    private final SendMessageConfigService sendMessageConfigService;
    
    private final SendConfigTemplateService sendConfigTemplateService;
    
    private final PersonalSwitchUtil switchUtil;
    
    /**
     * 测试发送配置
     */
    public String sendMessage(SendConfigTemplateModel model, UserInfo userInfo) {
        // 获取消息模板详情
        MessageTemplateConfigEntity msgTemEntity = messageTemplateConfigService.getInfo(model.getTemplateId());
        List<String> toUserIdsList = model.getToUser();
        if (msgTemEntity == null || toUserIdsList == null) {
            throw new DataException("消息模板数据不存在！");
        }
        // 参数
        Map<String, Object> parameterMap = new HashMap<>();
        List<TemplateParamModel> paramModelList = JsonUtil.getJsonToList(model.getParamJson(),
                TemplateParamModel.class);
        
        SentMessageForm sentMessageForm = new SentMessageForm();
        sentMessageForm.setUserInfo(UserProvider.getUser());
        
        SendConfigTemplateEntity config = new SendConfigTemplateEntity();
        config.setId("");
        SendFlowMsgUtil.setParam(sentMessageForm, config, parameterMap);
        if (paramModelList != null && !paramModelList.isEmpty()) {
            for (TemplateParamModel paramModel : paramModelList) {
                parameterMap.put(paramModel.getField(), paramModel.getValue());
            }
        }
        MessageTypeEnum typeEnum = MessageTypeEnum.getByCode(msgTemEntity.getMessageType());
        String messageType = msgTemEntity.getMessageType();
        
        BusinessCategoryEntity byCategory = businessCategoryMapper.getByCategory(msgTemEntity.getCategory());
        Integer type = BusinessCategoryEnum.getTypeByEnCode(byCategory == null ? "" : byCategory.getEnCode());
        
        String sendConfigId = model.getSendConfigId();
        SendMessageConfigEntity sendMessageConfigEntity = sendMessageConfigService.getInfo(sendConfigId);
        SendConfigTemplateEntity sendConfigTemplateEntity = sendConfigTemplateService.getBySendIdAndTemplateId(
                sendConfigId, model.getTemplateId());
        
        //获取全局开关
        Map<String, Boolean> globalSwitch = switchUtil.getGlobalSwitch(sendMessageConfigEntity.getCategory());
        //获取个人开关
        Map<String, Map<String, Boolean>> personSwitch = switchUtil.getPersonSwitch(
                sendMessageConfigEntity.getCategory(), toUserIdsList);
        
        MessageMonitorEntity monitor = sentMessageUtil.createMonitor(sendMessageConfigEntity.getSendType(), "",
                userInfo, msgTemEntity, parameterMap);
        // 发送参数组装
        SendModel sendModel = new SendModel(msgTemEntity.getTitle(), msgTemEntity.getContent(), toUserIdsList, userInfo,
                messageType, sendConfigTemplateEntity, parameterMap, new HashMap<>(), monitor.getId());
        
        // 个人开关过滤用户
        toUserIdsList = sentMessageUtil.getFilterToUserIdsList(toUserIdsList, personSwitch, messageType);
        // 取到开关未开启，跳过创建
        if (Boolean.FALSE.equals(globalSwitch.get(sendConfigTemplateEntity.getMessageType())) || CollUtil.isEmpty(
                toUserIdsList)) {
            return null;
        }
        switch (Objects.requireNonNull(typeEnum)) {
            case SYS_MESSAGE:
                // 站内消息
                sentMessageUtil.inSiteMsg(sendModel, msgTemEntity, type, 1);
                // 流程消息监控触发器
                ThreadPoolExecutorUtil.getExecutor()
                        .execute(() -> sentMessageUtil.msgExecute(userInfo, msgTemEntity.getId()));
                break;
            case SMS_MESSAGE:
                // 发送短信
                List<String> sendSms = sentMessageUtil.sendSms(sendModel);
                if (CollUtil.isNotEmpty(sendSms)) {
                    return "发送短信消息失败，错误：" + String.join(",", sendSms);
                }
                break;
            case MAIL_MESSAGE:
                // 邮件
                List<String> sendMail = sentMessageUtil.sendMail(sendModel);
                if (CollUtil.isNotEmpty(sendMail)) {
                    return "发送邮件消息失败，错误：" + String.join(",", sendMail);
                }
                break;
            case QY_MESSAGE:
                // 企业微信
                JSONObject jsonObject3 = sentMessageUtil.sendQyWebChat(sendModel);
                if (!jsonObject3.getBooleanValue(KeyConst.CODE)) {
                    return "发送企业微信消息失败，错误：" + jsonObject3.get(KeyConst.ERROR);
                }
                break;
            case DING_MESSAGE:
                // 钉钉
                JSONObject jsonObject4 = sentMessageUtil.sendDingTalk(sendModel);
                if (!jsonObject4.getBooleanValue(KeyConst.CODE)) {
                    return "发送钉钉消息失败，错误：" + jsonObject4.get(KeyConst.ERROR);
                }
                break;
            case WEB_HOOK_MESSAGE:
                // webhook
                JSONObject jsonObject5 = sentMessageUtil.sendWebHook(sendModel);
                if (!jsonObject5.getBooleanValue(KeyConst.CODE)) {
                    return "发送群机器人消息失败，错误：" + jsonObject5.get(KeyConst.ERROR);
                }
                break;
            case WECHAT_MESSAGE:
                // 微信公众号
                JSONObject jsonObject6 = sentMessageUtil.sendWXGzhChat(sendModel);
                if (!jsonObject6.getBooleanValue(KeyConst.CODE)) {
                    return "发送微信公众号消息失败，错误：" + jsonObject6.get(KeyConst.ERROR);
                }
                break;
            
            case FEISHU_MESSAGE:
                JSONObject jsonObject7 = sentMessageUtil.sendLark(sendModel);
                if (!jsonObject7.getBooleanValue(KeyConst.CODE)) {
                    return "发送飞书消息失败，错误：" + jsonObject7.get(KeyConst.ERROR);
                }
                break;
            default:
                break;
        }
        return null;
    }
    
}
