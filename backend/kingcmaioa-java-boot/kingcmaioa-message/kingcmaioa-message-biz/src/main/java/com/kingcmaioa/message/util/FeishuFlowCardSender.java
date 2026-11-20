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
 * Author: 高玥贸易有限公司
 */
package com.kingcmaioa.message.util;

import com.alibaba.fastjson2.JSONObject;
import com.kingcmaioa.base.UserInfo;
import com.kingcmaioa.config.ConfigValueUtil;
import com.kingcmaioa.constant.KeyConst;
import com.kingcmaioa.constant.MsgSysParam;
import com.kingcmaioa.message.entity.ShortLinkEntity;
import com.kingcmaioa.message.enums.MessageTypeEnum;
import com.kingcmaioa.message.mapper.ShortLInkMapper;
import com.kingcmaioa.util.DateUtil;
import com.kingcmaioa.util.RandomUtil;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.workflow.service.FeishuFlowAuditApi;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.Date;
import java.util.Map;

/**
 * 流程待办飞书互动卡片发送（正式通道与站内镜像共用）。
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class FeishuFlowCardSender {

    private static final String SHORT_LINK_URL = "/api/message/ShortLink/";

    private static final String WORK_FLOW_DETAIL = "/workFlowDetail?config=";

    private static final String FLOW_BEFORE = "/pages/workFlow/flowBefore/index?config=";

    /** 在线表单数据详情（PC / 数据管理定位） */
    private static final String FORM_DATA_DETAIL = "/dataManage?isDataManage=1&id=";

    private final FeishuPushHelper feishuPushHelper;

    private final FeishuCardRecordHelper feishuCardRecordHelper;

    private final ConfigValueUtil configValueUtil;

    private final ShortLInkMapper shortLInkMapper;

    private final ObjectProvider<FeishuFlowAuditApi> feishuFlowAuditApiProvider;

    public static JSONObject parseFlowCont(String body) {
        if (StringUtil.isEmpty(body)) {
            return null;
        }
        String trimmed = body.trim();
        if (!trimmed.startsWith("{") || !trimmed.contains("\"operatorId\"")) {
            if (!trimmed.startsWith("{") || !trimmed.contains("operatorId")) {
                return null;
            }
        }
        try {
            JSONObject json = JSONObject.parseObject(trimmed);
            if (json == null || StringUtil.isEmpty(json.getString("operatorId"))) {
                return null;
            }
            return json;
        } catch (Exception e) {
            return null;
        }
    }

    /**
     * 解析用户选择表单提醒载荷（含 formTemplateId / formDataId / userSelectRemind）。
     */
    public static JSONObject parseFormRemindCont(String body) {
        if (StringUtil.isEmpty(body)) {
            return null;
        }
        String trimmed = body.trim();
        if (!trimmed.startsWith("{")) {
            return null;
        }
        if (!trimmed.contains("userSelectRemind") || !trimmed.contains("formTemplateId")
                || !trimmed.contains("formDataId")) {
            return null;
        }
        try {
            JSONObject json = JSONObject.parseObject(trimmed);
            if (json == null) {
                return null;
            }
            Object flag = json.get("userSelectRemind");
            if (flag == null || "0".equals(String.valueOf(flag)) || "false".equalsIgnoreCase(String.valueOf(flag))) {
                return null;
            }
            if (StringUtil.isEmpty(json.getString("formTemplateId"))
                    || StringUtil.isEmpty(json.getString("formDataId"))) {
                return null;
            }
            return json;
        } catch (Exception e) {
            return null;
        }
    }

    /**
     * 向指定系统用户发送表单提醒卡片（仅「查看详情」）。
     */
    public JSONObject sendFormNotify(String sysUserId, String title, String formBody, UserInfo userInfo) {
        JSONObject result = new JSONObject();
        result.put(KeyConst.CODE, 1);
        if (StringUtil.isEmpty(sysUserId)) {
            result.put("msg", "用户为空");
            return result;
        }
        JSONObject cont = parseFormRemindCont(formBody);
        if (cont == null) {
            result.put("msg", "非表单提醒");
            return result;
        }
        String[] cred = feishuPushHelper.resolveAppCredentials();
        if (cred == null) {
            result.put("msg", "飞书未配置");
            return result;
        }
        String pureUserId = sysUserId.split("-weituo")[0];
        String larkUserId = feishuPushHelper.resolveLarkUserId(pureUserId);
        if (StringUtil.isEmpty(larkUserId)) {
            result.put("msg", "第三方未绑定");
            return result;
        }
        if (userInfo == null) {
            userInfo = new UserInfo();
        }
        String formTemplateId = cont.getString("formTemplateId");
        String formDataId = cont.getString("formDataId");
        String pcLink = FORM_DATA_DETAIL + formTemplateId + "&bizTodoDataId=" + formDataId;
        String appLink = pcLink;
        String msgType = MessageTypeEnum.FEISHU_MESSAGE.getCode();
        String shortLink = shortLInkMapper.shortLink(pcLink + pureUserId + msgType);
        shortLink = resolveShortLink(pcLink, pureUserId, shortLink, msgType);
        String detailUrl = configValueUtil.getApiDomain() + SHORT_LINK_URL + shortLink;
        if (StringUtils.isNotBlank(userInfo.getTenantId())) {
            detailUrl = detailUrl + "/" + userInfo.getTenantId();
        }
        saveShortLink(pcLink, appLink, shortLink, userInfo, pureUserId, formBody);

        String formName = cont.getString("formName");
        String creatorName = cont.getString("creatorName");
        if (StringUtil.isEmpty(creatorName)) {
            creatorName = userInfo.getUserName();
        }
        String operateTime = cont.getString("operateTime");
        if (StringUtil.isEmpty(operateTime)) {
            operateTime = DateUtil.getNow();
        }
        String summary = cont.getString("summary");
        if (StringUtil.isEmpty(summary) || FeishuPushHelper.isMachinePayload(summary)) {
            summary = "您有一条新的表单数据提醒，请及时查看。";
        }

        FeishuCardBuilder.FormNotifyCardModel cardModel = FeishuCardBuilder.FormNotifyCardModel.builder()
                .title(StringUtil.isEmpty(title) ? "任务提醒" : title)
                .formName(formName)
                .creatorName(creatorName)
                .operateTime(operateTime)
                .summary(summary)
                .detailUrl(detailUrl)
                .appUrl(detailUrl)
                .build();

        JSONObject card = FeishuCardBuilder.buildFormNotifyCard(cardModel);
        return LarkUtil.sendInteractiveCard(cred[0], cred[1], larkUserId, card);
    }

    /**
     * 向指定系统用户发送流程卡片。
     *
     * @param flowBody ContModel JSON
     * @param content  模板可读正文（可为空）
     */
    public JSONObject send(String sysUserId, String title, String content, String flowBody, UserInfo userInfo,
            Map<String, Object> parameterMap) {
        JSONObject result = new JSONObject();
        result.put(KeyConst.CODE, 1);
        if (StringUtil.isEmpty(sysUserId)) {
            result.put("msg", "用户为空");
            return result;
        }
        JSONObject cont = parseFlowCont(flowBody);
        if (cont == null) {
            result.put("msg", "非流程待办");
            return result;
        }
        String[] cred = feishuPushHelper.resolveAppCredentials();
        if (cred == null) {
            result.put("msg", "飞书未配置");
            return result;
        }
        String pureUserId = sysUserId.split("-weituo")[0];
        String larkUserId = feishuPushHelper.resolveLarkUserId(pureUserId);
        if (StringUtil.isEmpty(larkUserId)) {
            result.put("msg", "第三方未绑定");
            return result;
        }
        if (userInfo == null) {
            userInfo = new UserInfo();
        }
        String linkContent = StringUtil.isEmpty(flowBody) ? "{}" : flowBody;
        byte[] bytes = linkContent.getBytes(StandardCharsets.UTF_8);
        String encode = Base64.getEncoder().encodeToString(bytes);
        String pcLink = WORK_FLOW_DETAIL + encode;
        String appLink = FLOW_BEFORE + encode;
        String msgType = MessageTypeEnum.FEISHU_MESSAGE.getCode();
        String shortLink = shortLInkMapper.shortLink(pcLink + pureUserId + msgType);
        shortLink = resolveShortLink(pcLink, pureUserId, shortLink, msgType);
        String detailUrl = configValueUtil.getApiDomain() + SHORT_LINK_URL + shortLink;
        if (StringUtils.isNotBlank(userInfo.getTenantId())) {
            detailUrl = detailUrl + "/" + userInfo.getTenantId();
        }
        saveShortLink(pcLink, appLink, shortLink, userInfo, pureUserId, linkContent);

        String operatorId = cont.getString("operatorId");
        String opType = cont.getString("opType");
        boolean circulate = "5".equals(opType);
        boolean quickAudit = !circulate;
        FeishuFlowAuditApi auditApi = feishuFlowAuditApiProvider.getIfAvailable();
        if (quickAudit && auditApi != null && StringUtil.isNotEmpty(operatorId)) {
            try {
                quickAudit = auditApi.canQuickAudit(operatorId);
            } catch (Exception e) {
                log.debug("飞书快捷审批预检异常: {}", e.getMessage());
                quickAudit = false;
            }
        }

        String summary = FeishuPushHelper.resolveOutChannelText(null, content, parameterMap);
        if (StringUtil.isEmpty(summary) || (title != null && title.equals(summary))) {
            summary = FeishuPushHelper.toPlainText(content);
        }
        if (StringUtil.isEmpty(summary) || FeishuPushHelper.isMachinePayload(summary)) {
            summary = "您有一条新的流程待办，请及时处理。";
        }
        String creator = userInfo.getUserName();
        if (StringUtil.isEmpty(creator) && parameterMap != null) {
            Object v = parameterMap.get(MsgSysParam.CREATOR_USER_NAME);
            if (v != null) {
                creator = String.valueOf(v);
            }
        }

        FeishuCardBuilder.FlowCardModel cardModel = FeishuCardBuilder.FlowCardModel.builder()
                .title(StringUtil.isEmpty(title) ? "流程待办" : title)
                .flowName(title)
                .nodeName(cont.getString("nodeName"))
                .creatorName(creator)
                .arriveTime(DateUtil.getNow())
                .summary(summary)
                .detailUrl(detailUrl)
                .handleUrl(circulate ? null : detailUrl)
                .appUrl(detailUrl)
                .operatorId(operatorId)
                .taskId(cont.getString("taskId"))
                .flowId(cont.getString("flowId"))
                .tenantId(userInfo.getTenantId())
                .sysUserId(pureUserId)
                .quickAudit(quickAudit)
                .showAuditHint(!quickAudit && !circulate)
                .build();

        JSONObject card = FeishuCardBuilder.buildFlowCard(cardModel);
        JSONObject retJson = LarkUtil.sendInteractiveCard(cred[0], cred[1], larkUserId, card);
        if (LarkUtil.isSuccess(retJson)) {
            String messageId = LarkUtil.extractMessageId(retJson);
            feishuCardRecordHelper.save(operatorId, messageId, cardModel.getTitle(), summary);
        }
        return retJson;
    }

    /**
     * 办结后更新卡片。
     */
    public void settleCard(String operatorId, String statusText) {
        if (StringUtil.isEmpty(operatorId)) {
            return;
        }
        JSONObject meta = feishuCardRecordHelper.getByOperatorId(operatorId);
        if (meta == null) {
            return;
        }
        String messageId = meta.getString("messageId");
        if (StringUtil.isEmpty(messageId)) {
            return;
        }
        JSONObject card = FeishuCardBuilder.buildSettledCard(meta.getString("title"), meta.getString("summary"),
                statusText);
        JSONObject ret = feishuPushHelper.updateFlowCard(messageId, card);
        if (LarkUtil.isSuccess(ret)) {
            feishuCardRecordHelper.markStatus(operatorId, statusText);
        } else {
            log.warn("飞书卡片办结更新失败 operatorId={}, msg={}", operatorId, ret.getString("msg"));
        }
    }

    private String resolveShortLink(String pcLink, String userId, String shortLink, String type) {
        if (StringUtils.isNotBlank(shortLink)) {
            ShortLinkEntity entity = shortLInkMapper.getInfoByLink(shortLink);
            if (entity != null) {
                if (entity.getUserId() != null && entity.getUserId().equals(userId)) {
                    return shortLink;
                }
                shortLink = shortLInkMapper.shortLink(pcLink + userId + type);
                return resolveShortLink(pcLink, userId, shortLink, type);
            }
            return shortLink;
        }
        shortLink = shortLInkMapper.shortLink(pcLink + userId + type);
        return resolveShortLink(pcLink, userId, shortLink, type);
    }

    private void saveShortLink(String pcLink, String appLink, String shortLink, UserInfo userInfo, String userId,
            String bodyText) {
        ShortLinkEntity exists = shortLInkMapper.getInfoByLink(shortLink);
        if (exists != null) {
            return;
        }
        ShortLinkEntity entity = new ShortLinkEntity();
        entity.setId(RandomUtil.uuId());
        entity.setRealPcLink(pcLink);
        entity.setRealAppLink(appLink);
        entity.setShortLink(shortLink);
        entity.setBodyText(bodyText);
        entity.setUserId(userId);
        entity.setIsUsed(0);
        entity.setUnableNum(20);
        entity.setClickNum(0);
        entity.setUnableTime(DateUtil.dateAddHours(DateUtil.getNowDate(), 24 * 30));
        entity.setCreatorTime(new Date());
        entity.setCreatorUserId(userInfo.getUserId());
        shortLInkMapper.insert(entity);
    }
}
