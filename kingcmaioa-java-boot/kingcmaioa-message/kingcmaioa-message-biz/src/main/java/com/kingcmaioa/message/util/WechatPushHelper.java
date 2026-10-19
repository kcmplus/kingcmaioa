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
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.kingcmaioa.constant.KeyConst;
import com.kingcmaioa.constant.MsgSysParam;
import com.kingcmaioa.message.entity.AccountEntity;
import com.kingcmaioa.message.entity.IntgSupplierTplEntity;
import com.kingcmaioa.message.entity.MessageTemplateConfigEntity;
import com.kingcmaioa.message.entity.MsgVariableEntity;
import com.kingcmaioa.message.entity.WechatUserEntity;
import com.kingcmaioa.message.enums.MessageTypeEnum;
import com.kingcmaioa.message.mapper.AccountConfigMapper;
import com.kingcmaioa.message.mapper.MessageTemplateConfigMapper;
import com.kingcmaioa.message.mapper.MsgVariableMapper;
import com.kingcmaioa.message.mapper.WechatUserMapper;
import com.kingcmaioa.message.model.supplier.IntgSupplierInfoVo;
import com.kingcmaioa.message.service.IntgSupplierService;
import com.kingcmaioa.message.service.IntgSupplierTplService;
import com.kingcmaioa.util.DateUtil;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.wxutil.mp.WXGZHWebChatUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * 公众号消息推送辅助：默认模板解析 + openId + 模板消息发送（站内信镜像用）
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class WechatPushHelper {

    private static final int THING_MAX_LEN = 20;

    private final AccountConfigMapper accountConfigMapper;

    private final MessageTemplateConfigMapper messageTemplateConfigMapper;

    private final MsgVariableMapper msgVariableMapper;

    private final WechatUserMapper wechatUserMapper;

    private final IntgSupplierService intgSupplierService;

    private final IntgSupplierTplService intgSupplierTplService;

    /**
     * 向多个系统用户推送站内信镜像公众号消息（失败仅记日志）。
     */
    public void pushTemplateToUsers(List<String> userIds, String title, String content) {
        if (CollUtil.isEmpty(userIds)) {
            return;
        }
        DefaultWxContext ctx = resolveDefaultContext();
        if (ctx == null) {
            log.warn("公众号镜像跳过：未找到可用的默认公众号账号或消息模板");
            return;
        }
        String token = WXGZHWebChatUtil.getAccessToken(ctx.appId, ctx.appSecret);
        if (StringUtil.isEmpty(token)) {
            log.warn("公众号镜像跳过：获取 access_token 失败 appId={}", ctx.appId);
            return;
        }
        String displayContent = sanitizeContent(title, content);
        String sendTime = DateUtil.getNow();
        Map<String, Object> smsMap = buildTemplateData(ctx.msgTemplateId, title, displayContent, sendTime);
        if (smsMap.isEmpty()) {
            log.warn("公众号镜像跳过：模板参数为空 templateId={}", ctx.msgTemplateId);
            return;
        }
        String type = StringUtil.isEmpty(ctx.wxSkip) ? "0" : ctx.wxSkip;
        for (String userId : userIds) {
            if (StringUtils.isEmpty(userId)) {
                continue;
            }
            String sysUserId = userId.split("-weituo")[0];
            try {
                WechatUserEntity wechatUser = wechatUserMapper.getInfoByGzhId(sysUserId, ctx.appId);
                if (wechatUser == null || StringUtils.isBlank(wechatUser.getOpenId())) {
                    log.warn("公众号镜像跳过：用户未绑定或未关注公众号 sysUserId={}", sysUserId);
                    continue;
                }
                String message = WXGZHWebChatUtil.messageJson(ctx.wxTemplateId, wechatUser.getOpenId(),
                        ctx.xcxAppId, "", smsMap, type, "");
                JSONObject ret = WXGZHWebChatUtil.sendMessage(token, message);
                if (ret == null || !ret.getBooleanValue(KeyConst.CODE)) {
                    log.warn("公众号镜像发送失败 sysUserId={}, msg={}", sysUserId,
                            ret == null ? "null" : ret.getString(KeyConst.ERROR));
                }
            } catch (Exception e) {
                log.warn("公众号镜像发送异常 sysUserId={}: {}", sysUserId, e.getMessage());
            }
        }
    }

    private DefaultWxContext resolveDefaultContext() {
        AccountEntity account = accountConfigMapper.getDefaultByMessageType(MessageTypeEnum.WECHAT_MESSAGE.getCode());
        if (account == null || Objects.equals(account.getEnabledMark(), 0)) {
            List<AccountEntity> accounts = accountConfigMapper.selectList(new LambdaQueryWrapper<AccountEntity>()
                    .eq(AccountEntity::getMessageType, MessageTypeEnum.WECHAT_MESSAGE.getCode())
                    .eq(AccountEntity::getEnabledMark, 1)
                    .orderByAsc(AccountEntity::getSortCode));
            account = CollUtil.isEmpty(accounts) ? null : accounts.get(0);
        }
        if (account == null || StringUtil.isEmpty(account.getSupplierId())) {
            return null;
        }
        MessageTemplateConfigEntity msgTem = findDefaultTemplate(account.getSupplierId());
        if (msgTem == null) {
            return null;
        }
        IntgSupplierTplEntity tplEntity = intgSupplierTplService.getById(msgTem.getTemplateId());
        if (tplEntity == null) {
            return null;
        }
        IntgSupplierInfoVo supplier;
        try {
            supplier = intgSupplierService.getInfo(account.getSupplierId());
        } catch (Exception e) {
            log.warn("公众号镜像：读取供应商失败 supplierId={}: {}", account.getSupplierId(), e.getMessage());
            return null;
        }
        if (supplier == null || StringUtil.isEmpty(supplier.getSecretId()) || StringUtil.isEmpty(
                supplier.getSecretKey())) {
            return null;
        }
        String wxTemplateId = StringUtils.isNotBlank(tplEntity.getEnCode()) ? tplEntity.getEnCode()
                : msgTem.getTemplateId();
        if (StringUtil.isEmpty(wxTemplateId)) {
            return null;
        }
        DefaultWxContext ctx = new DefaultWxContext();
        ctx.appId = supplier.getSecretId();
        ctx.appSecret = supplier.getSecretKey();
        ctx.wxTemplateId = wxTemplateId;
        ctx.msgTemplateId = msgTem.getId();
        ctx.wxSkip = msgTem.getWxSkip();
        ctx.xcxAppId = msgTem.getXcxAppId();
        return ctx;
    }

    /**
     * 优先取与默认账号同供应商、已启用、sort 最前的公众号消息模板。
     */
    private MessageTemplateConfigEntity findDefaultTemplate(String supplierId) {
        List<MessageTemplateConfigEntity> templates = messageTemplateConfigMapper.selectList(
                new LambdaQueryWrapper<MessageTemplateConfigEntity>()
                        .eq(MessageTemplateConfigEntity::getMessageType, MessageTypeEnum.WECHAT_MESSAGE.getCode())
                        .eq(MessageTemplateConfigEntity::getEnabledMark, 1)
                        .orderByAsc(MessageTemplateConfigEntity::getSortCode));
        if (CollUtil.isEmpty(templates)) {
            return null;
        }
        for (MessageTemplateConfigEntity t : templates) {
            if (t == null || StringUtil.isEmpty(t.getTemplateId())) {
                continue;
            }
            IntgSupplierTplEntity tpl = intgSupplierTplService.getById(t.getTemplateId());
            if (tpl != null && Objects.equals(supplierId, tpl.getSupplierId())) {
                return t;
            }
        }
        // 同供应商无匹配时退回第一条启用模板
        return templates.get(0);
    }

    /**
     * 按模板变量映射填充；无变量表时回退 thing/title 等常见字段。
     */
    private Map<String, Object> buildTemplateData(String msgTemplateId, String title, String content, String sendTime) {
        String safeTitle = truncateThing(title);
        String safeContent = truncateThing(content);
        Map<String, Object> sysParams = new HashMap<>();
        sysParams.put(MsgSysParam.TITLE, safeTitle);
        sysParams.put(MsgSysParam.CONTENT, safeContent);
        sysParams.put(MsgSysParam.REMARK, safeContent);
        sysParams.put(MsgSysParam.SEND_TIME, sendTime);
        sysParams.put("@Title", safeTitle);
        sysParams.put("@Content", safeContent);
        sysParams.put("@Remark", safeContent);
        sysParams.put("@SendTime", sendTime);

        Map<String, Object> smsMap = new HashMap<>();
        List<MsgVariableEntity> variables = msgVariableMapper.getDetailListByParentId(msgTemplateId);
        if (CollUtil.isNotEmpty(variables)) {
            for (MsgVariableEntity v : variables) {
                if (v == null || StringUtil.isEmpty(v.getVariable())) {
                    continue;
                }
                Object val = resolveVariableValue(v.getField(), sysParams, safeTitle, safeContent, sendTime);
                if (val != null) {
                    smsMap.put(v.getVariable(), applyThingLimit(v.getVariable(), String.valueOf(val)));
                }
            }
        }
        if (smsMap.isEmpty()) {
            // 无变量配置时给常见微信字段兜底，避免空 data
            smsMap.put("thing1", safeTitle);
            smsMap.put("thing2", safeContent);
            smsMap.put("time3", sendTime);
        }
        return smsMap;
    }

    private static Object resolveVariableValue(String field, Map<String, Object> sysParams, String title,
            String content, String sendTime) {
        if (StringUtil.isEmpty(field)) {
            return title;
        }
        if (sysParams.containsKey(field)) {
            return sysParams.get(field);
        }
        String lower = field.toLowerCase();
        if (MsgSysParam.TITLE.equals(field) || lower.contains("title")) {
            return title;
        }
        if (MsgSysParam.CONTENT.equals(field) || MsgSysParam.REMARK.equals(field) || lower.contains("content")
                || lower.contains("remark")) {
            return content;
        }
        if (MsgSysParam.SEND_TIME.equals(field) || lower.contains("time") || lower.contains("date")) {
            return sendTime;
        }
        if (lower.startsWith("thing")) {
            return "thing1".equals(lower) ? title : content;
        }
        return title;
    }

    private static String applyThingLimit(String wxField, String value) {
        if (value == null) {
            return "";
        }
        String field = wxField == null ? "" : wxField.toLowerCase();
        if (field.startsWith("thing") || field.contains("thing")) {
            return truncateThing(value);
        }
        return value;
    }

    private static String truncateThing(String text) {
        if (text == null) {
            return "";
        }
        String t = text.trim();
        if (t.length() <= THING_MAX_LEN) {
            return t;
        }
        return t.substring(0, THING_MAX_LEN);
    }

    private static String sanitizeContent(String title, String content) {
        String normalized = FeishuPushHelper.normalizeHumanContent(content);
        if (StringUtil.isEmpty(normalized)) {
            return StringUtil.isEmpty(title) ? "您有一条新消息" : title;
        }
        return normalized;
    }

    private static class DefaultWxContext {
        private String appId;
        private String appSecret;
        private String wxTemplateId;
        private String msgTemplateId;
        private String wxSkip;
        private String xcxAppId;
    }
}
