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
import com.kingcmaioa.constant.MsgSysParam;
import com.kingcmaioa.exception.DataException;
import com.kingcmaioa.message.entity.MessageMonitorEntity;
import com.kingcmaioa.message.entity.MessageTemplateConfigEntity;
import com.kingcmaioa.message.entity.NoticeEntity;
import com.kingcmaioa.message.entity.SendConfigTemplateEntity;
import com.kingcmaioa.message.entity.SendMessageConfigEntity;
import com.kingcmaioa.message.enums.BusinessCategoryEnum;
import com.kingcmaioa.message.enums.MessageTypeEnum;
import com.kingcmaioa.message.enums.MsgConfigCodeEnum;
import com.kingcmaioa.message.mapper.MessageTemplateConfigMapper;
import com.kingcmaioa.message.mapper.NoticeMapper;
import com.kingcmaioa.message.mapper.SendConfigTemplateMapper;
import com.kingcmaioa.message.mapper.SendMessageConfigMapper;
import com.kingcmaioa.message.model.SentMessageForm;
import com.kingcmaioa.message.model.message.SendModel;
import com.kingcmaioa.message.service.SendMsgService;
import com.kingcmaioa.util.DateUtil;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.RandomUtil;
import com.kingcmaioa.util.RedisUtil;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.ThreadPoolExecutorUtil;
import com.kingcmaioa.util.UserProvider;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.quartz.JobBuilder;
import org.quartz.JobDetail;
import org.quartz.JobKey;
import org.quartz.Scheduler;
import org.quartz.SchedulerException;
import org.quartz.SchedulerFactory;
import org.quartz.SimpleScheduleBuilder;
import org.quartz.Trigger;
import org.quartz.TriggerBuilder;
import org.quartz.impl.StdSchedulerFactory;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.stream.Collectors;

@Component
@Slf4j
@RequiredArgsConstructor
public class SendFlowMsgUtil implements SendMsgService {
    
    private static final SchedulerFactory STD_SCHEDULER_FACTORY = new StdSchedulerFactory();
    
    private final RedisUtil redisUtil;
    
    private final SentMessageUtil sentMessageUtil;
    
    private final NoticeMapper noticeMapper;
    
    private final SendMessageConfigMapper sendMessageConfigMapper;
    
    private final SendConfigTemplateMapper sendConfigTemplateMapper;
    
    private final MessageTemplateConfigMapper messageTemplateConfigMapper;
    
    private final BusinessCategoryMapper businessCategoryMapper;
    
    private final PersonalSwitchUtil switchUtil;
    
    // 系统参数补充
    public static void setParam(SentMessageForm sentMessageForm, SendConfigTemplateEntity sendConfigTemplateEntity,
            Map<String, Object> parameterMap) {
        parameterMap.computeIfAbsent(sendConfigTemplateEntity.getId() + MsgSysParam.TITLE,
                k -> sentMessageForm.getTitle());
        String senderName = sentMessageForm.getUserInfo() != null
                ? StringUtil.isNotEmpty(sentMessageForm.getUserInfo().getUserName())
                ? sentMessageForm.getUserInfo().getUserName() : "系统"
                : "系统";
        if (parameterMap.get(sendConfigTemplateEntity.getId() + MsgSysParam.CREATOR_USER_NAME) == null
                || StringUtil.isEmpty(
                String.valueOf(parameterMap.get(sendConfigTemplateEntity.getId() + MsgSysParam.CREATOR_USER_NAME)))) {
            parameterMap.put(sendConfigTemplateEntity.getId() + MsgSysParam.CREATOR_USER_NAME, senderName);
        }
        if (parameterMap.get(sendConfigTemplateEntity.getId() + MsgSysParam.APPROVER) == null || StringUtil.isEmpty(
                String.valueOf(parameterMap.get(sendConfigTemplateEntity.getId() + MsgSysParam.APPROVER)))) {
            parameterMap.put(sendConfigTemplateEntity.getId() + MsgSysParam.APPROVER, senderName);
        }
        if (parameterMap.get(sendConfigTemplateEntity.getId() + MsgSysParam.SEND_TIME) == null || StringUtil.isEmpty(
                String.valueOf(parameterMap.get(sendConfigTemplateEntity.getId() + MsgSysParam.SEND_TIME)))) {
            parameterMap.put(sendConfigTemplateEntity.getId() + MsgSysParam.SEND_TIME, DateUtil.getNow().substring(11));
        }
        parameterMap.putIfAbsent(sendConfigTemplateEntity.getId() + MsgSysParam.FLOW_LINK, "");
        if (parameterMap.containsKey(MsgSysParam.FORM_DATA_ID)) {
            parameterMap.put("formDataId", parameterMap.get(MsgSysParam.FORM_DATA_ID));
        }
        if (parameterMap.containsKey(MsgSysParam.FORM_TEMPLATE_ID)) {
            parameterMap.put("formTemplateId", parameterMap.get(MsgSysParam.FORM_TEMPLATE_ID));
        }
    }
    
    private static Scheduler getScheduler() {
        try {
            return STD_SCHEDULER_FACTORY.getScheduler();
        } catch (SchedulerException e) {
            e.getStackTrace();
        }
        return null;
    }
    
    @Override
    public List<String> sendMessage(SentMessageForm sentMessageForm) {
        List<String> errList = new ArrayList<>();
        List<String> toUserIdsList = sentMessageForm.getToUserIds();
        String templateId = sentMessageForm.getTemplateId();
        Map<String, Object> msgMap = sentMessageForm.getParameterMap();
        if (sentMessageForm.getUserInfo() == null) {
            sentMessageForm.setUserInfo(new UserInfo());
        }
        // 供后续 lambda 使用，需保持 effectively final
        final UserInfo userInfo = sentMessageForm.getUserInfo();
        if (StringUtil.isNotEmpty(userInfo.getId()) || StringUtil.isNotEmpty(userInfo.getUserId())) {
            UserProvider.setLocalLoginUser(userInfo);
        }
        if (!(toUserIdsList != null && !toUserIdsList.isEmpty()) || StringUtil.isEmpty(templateId)) {
            log.error("接收人员为空或者模板Id为空{}", templateId);
            return errList;
        }
        // 获取发送配置详情（兼容 enCode / 主键 id）
        SendMessageConfigEntity entity = sendMessageConfigMapper.getInfoByEnCode(templateId);
        if (entity == null) {
            log.error("发送配置不存在: {}", templateId);
            errList.add("发送配置不存在");
            return errList;
        }
        //获取全局开关
        Map<String, Boolean> globalSwitch = switchUtil.getGlobalSwitch(entity.getCategory());
        //获取个人开关
        Map<String, Map<String, Boolean>> personSwitch = switchUtil.getPersonSwitch(entity.getCategory(),
                toUserIdsList);
        if (Objects.equals(entity.getEnabledMark(), 1)) {
            List<SendConfigTemplateEntity> list = sendConfigTemplateMapper.getDetailListByParentId(entity.getId());
                        // 原始接收人：循环内按通道过滤时不能覆盖，否则后续飞书通道可能被滤空
            final List<String> originToUserIds = new ArrayList<>(toUserIdsList);
            // 有站内通道时，飞书正式通道仍发送（卡片），镜像侧跳过飞书防重复；公众号仍走镜像
            boolean hasInSiteChannel = list.stream()
                    .anyMatch(t -> MessageTypeEnum.SYS_MESSAGE.getCode().equals(t.getMessageType())
                            && "1".equals(String.valueOf(t.getEnabledMark())));
            boolean hasFeishuChannel = list.stream()
                    .anyMatch(t -> MessageTypeEnum.FEISHU_MESSAGE.getCode().equals(t.getMessageType())
                            && "1".equals(String.valueOf(t.getEnabledMark())));
            boolean hasWechatChannel = list.stream()
                    .anyMatch(t -> MessageTypeEnum.WECHAT_MESSAGE.getCode().equals(t.getMessageType())
                            && "1".equals(String.valueOf(t.getEnabledMark())));
            boolean skipMirrorFeishu = hasFeishuChannel;
            boolean skipMirrorWechat = hasWechatChannel;
            for (SendConfigTemplateEntity sendConfigTemplateEntity : list) {
                String messageType = sendConfigTemplateEntity.getMessageType();
                // 有站内时跳过正式公众号（仍由镜像推送）；飞书正式通道保留以发送互动卡片
                if (hasInSiteChannel && MessageTypeEnum.WECHAT_MESSAGE.getCode().equals(messageType)) {
                    continue;
                }
                // 个人开关过滤用户（始终基于原始名单）
                toUserIdsList = sentMessageUtil.getFilterToUserIdsList(originToUserIds, personSwitch, messageType);
                // 全局开关，取到开关未开启，跳过创建
                if (Boolean.FALSE.equals(globalSwitch.get(sendConfigTemplateEntity.getMessageType()))
                        || CollUtil.isEmpty(toUserIdsList)) {
                    continue;
                }
                // 系统参数补充
                setParam(sentMessageForm, sendConfigTemplateEntity, msgMap);
                // 系统转换
                Map<String, Object> parameterMap = SentMessageUtil.getParamMap(sendConfigTemplateEntity.getId(),
                        msgMap);
                // 获取模板配置
                MessageTemplateConfigEntity templateConfigEntity = messageTemplateConfigMapper.getInfo(
                        sendConfigTemplateEntity.getTemplateId());
                BusinessCategoryEntity byCategory = businessCategoryMapper.getByCategory(
                        templateConfigEntity.getCategory());
                Integer type = BusinessCategoryEnum.getTypeByEnCode(byCategory == null ? "" : byCategory.getEnCode());
                //消息监控写入
                MessageMonitorEntity monitorEntity = sentMessageUtil.createMonitor(entity.getSendType(),
                        sentMessageForm.getTitle(), userInfo, templateConfigEntity, parameterMap);
                if ("1".equals(String.valueOf(sendConfigTemplateEntity.getEnabledMark()))) {
                    MessageTypeEnum typeEnum = MessageTypeEnum.getByCode(messageType);
                    Map<String, String> contentMsg = sentMessageForm.getContentMsg() == null ? Collections.emptyMap()
                            : sentMessageForm.getContentMsg();
                    // 发送参数组装
                    SendModel sendModel = new SendModel(sentMessageForm.getTitle(), sentMessageForm.getContent(),
                            toUserIdsList, userInfo, messageType, sendConfigTemplateEntity, parameterMap, contentMsg,
                            monitorEntity.getId());
                    sendModel.setSkipMirrorFeishu(skipMirrorFeishu);
                    sendModel.setSkipMirrorWechat(skipMirrorWechat);
                    switch (Objects.requireNonNull(typeEnum)) {
                        case SYS_MESSAGE:
                            sentMessageUtil.inSiteMsg(sendModel, templateConfigEntity, type,
                                    sentMessageForm.getFlowType());
                            // 流程消息监控触发器
                            ThreadPoolExecutorUtil.getExecutor()
                                    .execute(() -> sentMessageUtil.msgExecute(userInfo, templateConfigEntity.getId()));
                            break;
                        case SMS_MESSAGE:
                            // 发送短信
                            List<String> smsErrs = sentMessageUtil.sendSms(sendModel);
                            errList.addAll(smsErrs.stream().distinct().collect(Collectors.toList()));
                            break;
                        case MAIL_MESSAGE:
                            // 邮件
                            List<String> mailErrs = sentMessageUtil.sendMail(sendModel);
                            errList.addAll(mailErrs.stream().distinct().collect(Collectors.toList()));
                            break;
                        case QY_MESSAGE:
                            // 企业微信
                            JSONObject jsonObject = sentMessageUtil.sendQyWebChat(sendModel);
                            if (!jsonObject.getBooleanValue(KeyConst.CODE)) {
                                errList.add("发送企业微信消息失败，错误：" + jsonObject.get(KeyConst.ERROR));
                            }
                            break;
                        case DING_MESSAGE:
                            // 钉钉
                            JSONObject jsonObject1 = sentMessageUtil.sendDingTalk(sendModel);
                            if (!jsonObject1.getBooleanValue(KeyConst.CODE)) {
                                errList.add("发送钉钉消息失败，错误：" + jsonObject1.get(KeyConst.ERROR));
                            }
                            break;
                        case WEB_HOOK_MESSAGE:
                            // webhook
                            JSONObject jsonObject2 = sentMessageUtil.sendWebHook(sendModel);
                            if (!jsonObject2.getBooleanValue(KeyConst.CODE)) {
                                errList.add("发送webhook消息失败，错误：" + jsonObject2.get(KeyConst.ERROR));
                            }
                            break;
                        case WECHAT_MESSAGE:
                            // 微信公众号
                            JSONObject jsonObject3 = sentMessageUtil.sendWXGzhChat(sendModel);
                            if (!jsonObject3.getBooleanValue(KeyConst.CODE)) {
                                errList.add("发送微信公众号消息失败，错误：" + jsonObject3.get(KeyConst.ERROR));
                            }
                            break;
                        case FEISHU_MESSAGE:
                            JSONObject jsonObject4 = sentMessageUtil.sendLark(sendModel);
                            if (!jsonObject4.getBooleanValue(KeyConst.CODE)) {
                                errList.add("发送飞书消息失败，错误：" + jsonObject4.get(KeyConst.ERROR));
                            }
                            break;
                        default:
                            break;
                    }
                }
            }
        }
        return errList;
    }
    
    public boolean cancelScheduledNotice(String entityId, String userId) {
        try {
            Scheduler scheduler = getScheduler();
            JobKey jobKey = new JobKey(entityId, userId);
            if (scheduler.checkExists(jobKey)) {
                scheduler.deleteJob(jobKey);
                log.info("任务已取消: entityId={}, userId={}", entityId, userId);
            }
            return true;
        } catch (Exception e) {
            log.error("取消任务失败", e);
            return false;
        }
    }
    
    public boolean sentScheduleNotice(List<String> userIdList, NoticeEntity entity, Date sendTime) {
        // 存到redis中的key对象
        UserInfo userInfo = UserProvider.getUser();
        List<String> idList = new ArrayList<>();
        // 修改发送状态
        entity.setEnabledMark(3);
        entity.setLastModifyTime(new Date());
        entity.setLastModifyUserId(userInfo.getUserId());
        noticeMapper.updateById(entity);
        // 存到redis，生成Redis的key
        Callable<Boolean> executeInsert = () -> {
            executeInsert(userIdList, idList);
            return true;
        };
        Future<Boolean> submit = ThreadPoolExecutorUtil.getExecutor().submit(executeInsert);
        try {
            if (Boolean.TRUE.equals(submit.get())) {
                JobDetail jobDetail = JobBuilder.newJob(NoticeSendJob.class)
                        .withIdentity(entity.getId(), userInfo.getUserId())
                        .usingJobData("notice", JsonUtil.getObjectToString(entity))
                        .usingJobData("toUserIdList", JsonUtil.getObjectToString(userIdList))
                        .usingJobData("userInfo", JsonUtil.getObjectToString(userInfo))
                        .build();
                Trigger trigger = TriggerBuilder.newTrigger()
                        .withIdentity(entity.getId(), userInfo.getUserId())
                        .startAt(sendTime)
                        .withSchedule(SimpleScheduleBuilder.simpleSchedule().withRepeatCount(0))
                        .build();
                
                //获取实例化的 Scheduler。
                Scheduler scheduler = getScheduler();
                if (scheduler != null) {
                    //将任务及其触发器放入调度器
                    scheduler.scheduleJob(jobDetail, trigger);
                    scheduler.start();
                    log.info("任务已设定，将于 {} 执行", sendTime);
                }
                
            }
        } catch (Exception e) {
            // 还原公告状态
            entity.setEnabledMark(0);
            entity.setLastModifyTime(null);
            entity.setLastModifyUserId(null);
            noticeMapper.updateById(entity);
            // 如果是中断异常，恢复中断状态
            if (e instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            return false;
        }
        
        return true;
    }
    
    public boolean sentNotice(List<String> toUserIds, NoticeEntity entity) {
        // 存到redis中的key对象
        UserInfo userInfo = UserProvider.getUser();
        //如果有定时任务就取消
        cancelScheduledNotice(entity.getId(), userInfo.getUserId());
        List<String> idList = new ArrayList<>();
        // 修改发送状态
        entity.setEnabledMark(1);
        entity.setLastModifyTime(new Date());
        entity.setLastModifyUserId(userInfo.getUserId());
        noticeMapper.updateById(entity);
        // 存到redis，生成Redis的key
        Callable<Boolean> executeInsert = () -> {
            executeInsert(toUserIds, idList);
            return true;
        };
        Future<Boolean> submit = ThreadPoolExecutorUtil.getExecutor().submit(executeInsert);
        try {
            if (Boolean.TRUE.equals(submit.get())) {
                // 执行发送公告操作
                Runnable runnable = () -> executeBatch(idList, entity, userInfo, false);
                ThreadPoolExecutorUtil.getExecutor().submit(runnable);
            }
            return true;
        } catch (Exception e) {
            // 还原公告状态
            entity.setEnabledMark(0);
            entity.setLastModifyTime(null);
            entity.setLastModifyUserId(null);
            noticeMapper.updateById(entity);
            // 如果是中断异常，恢复中断状态
            if (e instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            return false;
        }
    }
    
    public void executeBatch(List<String> idList, NoticeEntity entity, UserInfo userInfo, boolean isSchedule) {
        if (idList.isEmpty() || "3".equals(String.valueOf(entity.getRemindCategory()))) {
            return;
        }
        List<String> toUserId = new ArrayList<>();
        if (isSchedule) {
            entity.setEnabledMark(1);
            entity.setLastModifyTime(new Date());
            entity.setLastModifyUserId(userInfo.getUserId());
            noticeMapper.updateById(entity);
            toUserId.addAll(idList);
        } else {
            for (String cacheKey : idList) {
                List<String> cacheValue = redisUtil.lGet(cacheKey);
                toUserId.addAll(cacheValue);
            }
        }
        Map<String, String> bodyMap = new HashMap<>();
        bodyMap.put("id", entity.getId());
        SentMessageForm sentMessageForm = new SentMessageForm();
        sentMessageForm.setToUserIds(toUserId);
        sentMessageForm.setTitle(entity.getTitle());
        sentMessageForm.setContent(JsonUtil.getObjectToString(bodyMap));
        sentMessageForm.setUserInfo(userInfo);
        Map<String, Object> paramMap = new HashMap<>();
        paramMap.put(MsgSysParam.TITLE, entity.getTitle());
        paramMap.put(MsgSysParam.CONTENT, entity.getBodyText());
        paramMap.put(MsgSysParam.REMARK, entity.getExcerpt());
        paramMap.put(MsgSysParam.CREATOR_USER_NAME, userInfo.getUserName());
        paramMap.put(MsgSysParam.SEND_TIME, DateUtil.getNow().substring(11));
        sentMessageForm.setParameterMap(paramMap);
        if ("1".equals(String.valueOf(entity.getRemindCategory()))) {
            // 走系统模版-仅发站内信
            sentMessageForm.setTemplateId(MsgConfigCodeEnum.NOTICE.get());
            sendMessage(sentMessageForm);
        } else if ("2".equals(String.valueOf(entity.getRemindCategory()))) {
            // 自定义的走模板
            sentMessageForm.setTemplateId(entity.getSendConfigId());
            sendMessage(sentMessageForm);
        }
    }
    
    /**
     * 数据存到redis中
     *
     * @param toUserIds 接受者id
     */
    private void executeInsert(List<String> toUserIds, List<String> idList) {
        List<String> key = new ArrayList<>();
        try {
            int frequency = 10000;
            int count = toUserIds.size() / frequency + 1;
            if (toUserIds.isEmpty()) {
                return;
            }
            for (int i = 0; i < count; i++) {
                // 生成redis的key
                String cacheKey = RandomUtil.uuId() + toUserIds.get(i);
                // 存到redis
                int endSize = Math.min(((i + 1) * frequency), toUserIds.size());
                redisUtil.lSet(cacheKey, toUserIds.subList(i * frequency, endSize));
                key.add(cacheKey);
            }
        } catch (Exception e) {
            redisUtil.del(key);
            key.clear();
            throw new DataException();
        }
        idList.addAll(key);
    }
    
}
