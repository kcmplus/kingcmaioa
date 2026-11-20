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
import cn.hutool.http.HtmlUtil;
import com.alibaba.fastjson2.JSONObject;
import com.kingcmaioa.base.service.SysconfigService;
import com.kingcmaioa.constant.MsgSysParam;
import com.kingcmaioa.message.entity.SynThirdInfoEntity;
import com.kingcmaioa.message.model.supplier.IntgSupplierInfoVo;
import com.kingcmaioa.message.service.IntgSupplierService;
import com.kingcmaioa.message.service.SynThirdInfoService;
import com.kingcmaioa.model.SocialsSysConfig;
import com.kingcmaioa.permission.entity.SocialsUserEntity;
import com.kingcmaioa.permission.service.SocialsUserService;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.ThreadPoolExecutorUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

/**
 * 飞书消息推送辅助：用户映射解析 + 文本消息发送
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class FeishuPushHelper {

    public static final String FEISHU_SOCIAL_TYPE = "feishu";

    private static final int OUT_CHANNEL_CONTENT_MAX = 2000;

    private final SysconfigService sysconfigService;

    private final IntgSupplierService intgSupplierService;

    private final SynThirdInfoService synThirdInfoService;

    private final SocialsUserService socialsUserService;

    public boolean isFeishuConfigured() {
        SocialsSysConfig socialsConfig = sysconfigService.getSocialsConfig();
        return socialsConfig != null && StringUtil.isNotEmpty(socialsConfig.getFsSupplierId());
    }

    /**
     * 解析系统用户对应的飞书接收人 ID：优先同步表，其次 OAuth 绑定表。
     * 返回值可能是 user_id / open_id(ou_) / union_id(on_)，发送时会按前缀自动识别类型。
     */
    public String resolveLarkUserId(String sysUserId) {
        if (StringUtils.isEmpty(sysUserId)) {
            return null;
        }
        String userId = sysUserId.split("-weituo")[0];
        SynThirdInfoEntity synThirdInfoEntity = synThirdInfoService.getInfoBySysObjId(
                SynThirdConsts.THIRD_TYPE_LARK, SynThirdConsts.DATA_TYPE_USER, userId);
        if (synThirdInfoEntity != null && StringUtils.isNotEmpty(synThirdInfoEntity.getThirdObjId())) {
            return synThirdInfoEntity.getThirdObjId();
        }
        List<SocialsUserEntity> socialsUsers = socialsUserService.getListByUserIdAndSource(userId,
                FEISHU_SOCIAL_TYPE);
        if (CollUtil.isNotEmpty(socialsUsers)) {
            for (SocialsUserEntity socialsUser : socialsUsers) {
                if (socialsUser != null && StringUtils.isNotEmpty(socialsUser.getSocialId())) {
                    return socialsUser.getSocialId();
                }
            }
        }
        return null;
    }

    public String[] resolveAppCredentials() {
        if (!isFeishuConfigured()) {
            return null;
        }
        try {
            SocialsSysConfig socialsConfig = sysconfigService.getSocialsConfig();
            IntgSupplierInfoVo supplier = intgSupplierService.getInfo(socialsConfig.getFsSupplierId());
            if (supplier == null || StringUtils.isEmpty(supplier.getSecretId())
                    || StringUtils.isEmpty(supplier.getSecretKey())) {
                return null;
            }
            return new String[] {supplier.getSecretId(), supplier.getSecretKey()};
        } catch (Exception e) {
            log.warn("读取飞书凭证失败: {}", e.getMessage());
            return null;
        }
    }

    public JSONObject sendTextToUser(String sysUserId, String content) {
        JSONObject skip = new JSONObject();
        skip.put("code", 1);
        skip.put("msg", "飞书未配置");
        String[] cred = resolveAppCredentials();
        if (cred == null) {
            return skip;
        }
        String larkUserId = resolveLarkUserId(sysUserId);
        if (StringUtils.isEmpty(larkUserId)) {
            skip.put("msg", "第三方未绑定");
            return skip;
        }
        return LarkUtil.sendLarkMessage(cred[0], cred[1], larkUserId, content);
    }

    /**
     * 向用户发送流程互动卡片，成功时返回含 message_id 的结果。
     */
    public JSONObject sendFlowCardToUser(String sysUserId, JSONObject card) {
        JSONObject skip = new JSONObject();
        skip.put("code", 1);
        skip.put("msg", "飞书未配置");
        String[] cred = resolveAppCredentials();
        if (cred == null) {
            return skip;
        }
        String larkUserId = resolveLarkUserId(sysUserId);
        if (StringUtils.isEmpty(larkUserId)) {
            skip.put("msg", "第三方未绑定");
            return skip;
        }
        return LarkUtil.sendInteractiveCard(cred[0], cred[1], larkUserId, card);
    }

    /**
     * 更新已发送卡片。
     */
    public JSONObject updateFlowCard(String messageId, JSONObject card) {
        JSONObject skip = new JSONObject();
        skip.put("code", 1);
        skip.put("msg", "飞书未配置");
        String[] cred = resolveAppCredentials();
        if (cred == null) {
            return skip;
        }
        return LarkUtil.updateMessageCard(cred[0], cred[1], messageId, card);
    }

    /**
     * 解析飞书用户 ID 对应的系统用户（同步表优先）。
     */
    public String resolveSysUserIdByLarkId(String larkUserId) {
        if (StringUtils.isEmpty(larkUserId)) {
            return null;
        }
        SynThirdInfoEntity syn = synThirdInfoService.getInfoByThirdObjId(SynThirdConsts.THIRD_TYPE_LARK,
                SynThirdConsts.DATA_TYPE_USER, larkUserId);
        if (syn != null && StringUtils.isNotEmpty(syn.getSysObjId())) {
            return syn.getSysObjId();
        }
        SocialsUserEntity socialsUser = socialsUserService.getInfoBySocialId(larkUserId, FEISHU_SOCIAL_TYPE);
        if (socialsUser != null && StringUtils.isNotEmpty(socialsUser.getUserId())) {
            return socialsUser.getUserId();
        }
        return null;
    }

    public void pushTextToUsersAsync(List<String> userIds, String title, String content) {
        if (CollUtil.isEmpty(userIds)) {
            return;
        }
        ThreadPoolExecutorUtil.getExecutor().execute(() -> pushTextToUsers(userIds, title, content));
    }

    public void pushTextToUsers(List<String> userIds, String title, String content) {
        pushTextToUsers(userIds, title, content, null);
    }

    public void pushTextToUsers(List<String> userIds, String title, String content,
            Map<String, Object> parameterMap) {
        if (!isFeishuConfigured() || CollUtil.isEmpty(userIds)) {
            return;
        }
        String text = resolveOutChannelText(title, content, parameterMap);
        for (String userId : userIds) {
            if (StringUtils.isEmpty(userId)) {
                continue;
            }
            String larkUserId = resolveLarkUserId(userId);
            if (StringUtils.isEmpty(larkUserId)) {
                log.warn("飞书镜像跳过：用户未绑定飞书 sysUserId={}", userId);
                continue;
            }
            JSONObject result = sendTextToUser(userId, text);
            if (!LarkUtil.isSuccess(result)) {
                log.warn("飞书镜像发送失败 sysUserId={}, msg={}", userId, result.getString("msg"));
            }
        }
    }

    /**
     * 组装站外可读文本：机器 JSON 正文时从 @Content/@Remark 兜底，HTML 转纯文本。
     */
    public static String resolveOutChannelText(String title, String content, Map<String, Object> parameterMap) {
        String resolvedTitle = StringUtil.isEmpty(title) ? "" : title.trim();
        if (StringUtil.isEmpty(resolvedTitle)) {
            resolvedTitle = paramText(parameterMap, MsgSysParam.TITLE);
        }
        String rawBody;
        if (isMachinePayload(content) || StringUtil.isEmpty(normalizeHumanContent(content))) {
            rawBody = firstNonBlank(paramText(parameterMap, MsgSysParam.CONTENT),
                    paramText(parameterMap, MsgSysParam.REMARK),
                    normalizeHumanContent(content));
        } else {
            rawBody = content;
        }
        String plainBody = toPlainText(rawBody);
        return buildMessageText(resolvedTitle, plainBody);
    }

    public static String buildMessageText(String title, String content) {
        String safeTitle = StringUtil.isEmpty(title) ? "" : title.trim();
        String safeContent = normalizeHumanContent(content);
        if (StringUtil.isEmpty(safeTitle)) {
            return StringUtil.isEmpty(safeContent) ? "您有一条新消息" : safeContent;
        }
        if (StringUtil.isEmpty(safeContent) || safeTitle.equals(safeContent)) {
            return safeTitle;
        }
        return safeTitle + "\n" + safeContent;
    }

    /**
     * 过滤站内信跳转用的机器可读正文（如业务待办 form JSON），避免推到飞书/公众号。
     */
    public static String normalizeHumanContent(String content) {
        if (StringUtil.isEmpty(content)) {
            return "";
        }
        String trimmed = content.trim();
        if (isMachinePayload(trimmed)) {
            return "";
        }
        return trimmed;
    }

    public static boolean isMachinePayload(String content) {
        if (StringUtil.isEmpty(content)) {
            return false;
        }
        String trimmed = content.trim();
        if (!(trimmed.startsWith("{") || trimmed.startsWith("["))) {
            return false;
        }
        // JSON 对象/数组（站内跳转载荷、结构化 body），不向站外推送
        return trimmed.contains("\":")
                || trimmed.contains("\"formTemplateId\"")
                || trimmed.contains("\"bizTodo\"");
    }

    public static String toPlainText(String htmlOrText) {
        if (StringUtil.isEmpty(htmlOrText)) {
            return "";
        }
        if (isMachinePayload(htmlOrText)) {
            return "";
        }
        String text = htmlOrText;
        if (text.contains("<") && text.contains(">")) {
            text = HtmlUtil.cleanHtmlTag(text);
            text = HtmlUtil.unescape(text);
        }
        text = text.replace('\u00A0', ' ')
                .replaceAll("[ \\t\\x0B\\f\\r]+", " ")
                .replaceAll(" ?\\n ?", "\n")
                .replaceAll("\\n{3,}", "\n\n")
                .trim();
        if (text.length() > OUT_CHANNEL_CONTENT_MAX) {
            return text.substring(0, OUT_CHANNEL_CONTENT_MAX) + "…";
        }
        return text;
    }

    private static String paramText(Map<String, Object> parameterMap, String key) {
        if (parameterMap == null || StringUtil.isEmpty(key) || !parameterMap.containsKey(key)) {
            return "";
        }
        Object val = parameterMap.get(key);
        return val == null ? "" : String.valueOf(val).trim();
    }

    private static String firstNonBlank(String... values) {
        if (values == null) {
            return "";
        }
        for (String v : values) {
            if (StringUtil.isNotEmpty(v)) {
                return v;
            }
        }
        return "";
    }
}
