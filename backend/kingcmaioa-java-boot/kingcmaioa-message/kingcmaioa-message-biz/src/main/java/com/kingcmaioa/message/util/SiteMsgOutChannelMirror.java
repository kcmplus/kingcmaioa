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
 * THIS KingcmaioaSofttware IS PROVIDED "AS IS", WITHOUT WARRANTY. The author is
 * not liable for any claims arising from Kingcmaioa or illegal development.
 * <p>
 * Author: 高玥贸易有限公司
 */
package com.kingcmaioa.message.util;

import cn.hutool.core.collection.CollUtil;
import com.alibaba.fastjson2.JSONObject;
import com.kingcmaioa.base.UserInfo;
import com.kingcmaioa.util.ThreadPoolExecutorUtil;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 站内信写库成功后，异步镜像推送到飞书 / 公众号。
 * 发送配置若已含对应正式通道，由调用方设置 skip 标志以避免重复发送。
 * 流程待办（content 为 ContModel JSON）优先发飞书互动卡片；
 * 用户选择表单提醒（content 含 userSelectRemind）发表单详情卡片。
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class SiteMsgOutChannelMirror {

    private final FeishuPushHelper feishuPushHelper;

    private final WechatPushHelper wechatPushHelper;

    private final FeishuFlowCardSender feishuFlowCardSender;

    public void mirrorAsync(List<String> userIds, String title, String content) {
        mirrorAsync(userIds, title, content, null, MirrorOptions.all());
    }

    public void mirrorAsync(List<String> userIds, String title, String content, MirrorOptions options) {
        mirrorAsync(userIds, title, content, null, options);
    }

    public void mirrorAsync(List<String> userIds, String title, String content, Map<String, Object> parameterMap,
            MirrorOptions options) {
        if (CollUtil.isEmpty(userIds)) {
            return;
        }
        MirrorOptions opts = options == null ? MirrorOptions.all() : options;
        if (opts.isSkipFeishu() && opts.isSkipWechat()) {
            return;
        }
        List<String> copy = userIds.stream().filter(StringUtils::isNotEmpty).collect(Collectors.toList());
        if (CollUtil.isEmpty(copy)) {
            return;
        }
        final String t = title;
        final String c = content;
        final Map<String, Object> params = copyParams(parameterMap);
        ThreadPoolExecutorUtil.getExecutor().execute(() -> mirror(copy, t, c, params, opts, null));
    }

    /**
     * 按用户个性化标题/正文镜像（同一异步任务内逐条发送）。
     */
    public void mirrorTargetsAsync(List<MirrorTarget> targets, MirrorOptions options) {
        if (CollUtil.isEmpty(targets)) {
            return;
        }
        MirrorOptions opts = options == null ? MirrorOptions.all() : options;
        if (opts.isSkipFeishu() && opts.isSkipWechat()) {
            return;
        }
        List<MirrorTarget> copy = targets.stream()
                .filter(t -> t != null && StringUtils.isNotEmpty(t.getUserId()))
                .collect(Collectors.toList());
        if (CollUtil.isEmpty(copy)) {
            return;
        }
        ThreadPoolExecutorUtil.getExecutor().execute(() -> {
            for (MirrorTarget target : copy) {
                mirror(Collections.singletonList(target.getUserId()), target.getTitle(), target.getContent(),
                        target.getParameterMap(), opts, target.getUserInfo());
            }
        });
    }

    public void mirror(List<String> userIds, String title, String content, MirrorOptions options) {
        mirror(userIds, title, content, null, options, null);
    }

    public void mirror(List<String> userIds, String title, String content, Map<String, Object> parameterMap,
            MirrorOptions options) {
        mirror(userIds, title, content, parameterMap, options, null);
    }

    public void mirror(List<String> userIds, String title, String content, Map<String, Object> parameterMap,
            MirrorOptions options, UserInfo userInfo) {
        MirrorOptions opts = options == null ? MirrorOptions.all() : options;
        String outText = FeishuPushHelper.resolveOutChannelText(title, content, parameterMap);
        String humanTitle;
        String humanContent;
        int nl = outText == null ? -1 : outText.indexOf('\n');
        if (nl > 0) {
            humanTitle = outText.substring(0, nl);
            humanContent = outText.substring(nl + 1);
        } else {
            humanTitle = StringUtils.isBlank(outText) ? "您有一条新消息" : outText;
            humanContent = "";
        }
        JSONObject flowCont = FeishuFlowCardSender.parseFlowCont(content);
        JSONObject formRemindCont = flowCont == null ? FeishuFlowCardSender.parseFormRemindCont(content) : null;
        if (!opts.isSkipFeishu()) {
            try {
                if (flowCont != null) {
                    for (String userId : userIds) {
                        if (StringUtils.isEmpty(userId)) {
                            continue;
                        }
                        JSONObject ret = feishuFlowCardSender.send(userId, title, humanContent, content, userInfo,
                                parameterMap);
                        if (!LarkUtil.isSuccess(ret)) {
                            log.warn("站内信镜像飞书卡片失败，回退文本 sysUserId={}, msg={}", userId,
                                    ret.getString("msg"));
                            feishuPushHelper.pushTextToUsers(Collections.singletonList(userId), humanTitle,
                                    humanContent, null);
                        }
                    }
                } else if (formRemindCont != null) {
                    String formTitle = StringUtils.isNotBlank(title) ? title : "任务提醒";
                    String formSummary = formRemindCont.getString("summary");
                    if (StringUtils.isBlank(formSummary)) {
                        formSummary = humanContent;
                    }
                    for (String userId : userIds) {
                        if (StringUtils.isEmpty(userId)) {
                            continue;
                        }
                        JSONObject ret = feishuFlowCardSender.sendFormNotify(userId, formTitle, content, userInfo);
                        if (!LarkUtil.isSuccess(ret)) {
                            log.warn("站内信镜像飞书表单卡片失败，回退文本 sysUserId={}, msg={}", userId,
                                    ret.getString("msg"));
                            String fallbackContent = StringUtils.isNotBlank(formSummary) ? formSummary : humanContent;
                            feishuPushHelper.pushTextToUsers(Collections.singletonList(userId), formTitle,
                                    fallbackContent, null);
                        }
                    }
                } else {
                    feishuPushHelper.pushTextToUsers(userIds, humanTitle, humanContent, null);
                }
            } catch (Exception e) {
                log.warn("站内信镜像飞书异常: {}", e.getMessage());
            }
        }
        if (!opts.isSkipWechat()) {
            try {
                String wxTitle = humanTitle;
                String wxContent = humanContent;
                if (formRemindCont != null) {
                    wxTitle = StringUtils.isNotBlank(title) ? title : "任务提醒";
                    String summary = formRemindCont.getString("summary");
                    wxContent = StringUtils.isNotBlank(summary) ? summary : humanContent;
                }
                wechatPushHelper.pushTemplateToUsers(userIds, wxTitle, wxContent);
            } catch (Exception e) {
                log.warn("站内信镜像公众号异常: {}", e.getMessage());
            }
        }
    }

    private static Map<String, Object> copyParams(Map<String, Object> parameterMap) {
        if (parameterMap == null || parameterMap.isEmpty()) {
            return null;
        }
        return new HashMap<>(parameterMap);
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class MirrorOptions {
        private boolean skipFeishu;
        private boolean skipWechat;

        public static MirrorOptions all() {
            return new MirrorOptions(false, false);
        }

        public static MirrorOptions of(boolean skipFeishu, boolean skipWechat) {
            return new MirrorOptions(skipFeishu, skipWechat);
        }
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class MirrorTarget {
        private String userId;
        private String title;
        private String content;
        private Map<String, Object> parameterMap;
        private UserInfo userInfo;

        public MirrorTarget(String userId, String title, String content) {
            this.userId = userId;
            this.title = title;
            this.content = content;
        }

        public MirrorTarget(String userId, String title, String content, Map<String, Object> parameterMap) {
            this.userId = userId;
            this.title = title;
            this.content = content;
            this.parameterMap = parameterMap;
        }
    }
}
