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

import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import com.kingcmaioa.util.StringUtil;
import lombok.Builder;
import lombok.Data;

/**
 * 飞书流程互动卡片组装。
 */
public final class FeishuCardBuilder {

    public static final String ACTION_APPROVE = "approve";

    public static final String ACTION_REJECT = "reject";

    public static final String ACTION_DETAIL = "detail";

    private FeishuCardBuilder() {
    }

    /**
     * 构建待办/流程通知卡片。
     */
    public static JSONObject buildFlowCard(FlowCardModel model) {
        JSONObject card = new JSONObject();
        JSONObject config = new JSONObject();
        config.put("wide_screen_mode", true);
        config.put("enable_forward", true);
        card.put("config", config);

        JSONObject header = new JSONObject();
        JSONObject title = new JSONObject();
        title.put("tag", "plain_text");
        title.put("content", StringUtil.isEmpty(model.getTitle()) ? "流程待办" : model.getTitle());
        header.put("title", title);
        header.put("template", model.isQuickAudit() ? "blue" : "turquoise");
        card.put("header", header);

        JSONArray elements = new JSONArray();
        elements.add(markdown(buildSummaryMarkdown(model)));

        if (!model.isQuickAudit() && model.isShowAuditHint()) {
            elements.add(markdown("**提示**：当前节点需填写表单或选择审批人，请点击「去办理」。"));
        }

        JSONObject action = new JSONObject();
        action.put("tag", "action");
        JSONArray actions = new JSONArray();

        if (StringUtil.isNotEmpty(model.getDetailUrl())) {
            actions.add(urlButton("查看详情", "default", model.getDetailUrl(), model.getAppUrl()));
        }
        if (StringUtil.isNotEmpty(model.getHandleUrl())) {
            actions.add(urlButton("去办理", "primary", model.getHandleUrl(), model.getAppUrl()));
        }
        if (model.isQuickAudit()) {
            actions.add(callbackButton("同意", "primary", ACTION_APPROVE, model));
            actions.add(callbackButton("驳回", "danger", ACTION_REJECT, model));
        }
        action.put("actions", actions);
        elements.add(action);
        card.put("elements", elements);
        return card;
    }

    /**
     * 构建表单提醒卡片（样式对齐流程卡，仅「查看详情」）。
     */
    public static JSONObject buildFormNotifyCard(FormNotifyCardModel model) {
        JSONObject card = new JSONObject();
        JSONObject config = new JSONObject();
        config.put("wide_screen_mode", true);
        config.put("enable_forward", true);
        card.put("config", config);

        JSONObject header = new JSONObject();
        JSONObject title = new JSONObject();
        title.put("tag", "plain_text");
        title.put("content", StringUtil.isEmpty(model.getTitle()) ? "任务提醒" : model.getTitle());
        header.put("title", title);
        header.put("template", "turquoise");
        card.put("header", header);

        JSONArray elements = new JSONArray();
        elements.add(markdown(buildFormSummaryMarkdown(model)));

        if (StringUtil.isNotEmpty(model.getDetailUrl())) {
            JSONObject action = new JSONObject();
            action.put("tag", "action");
            JSONArray actions = new JSONArray();
            actions.add(urlButton("查看详情", "primary", model.getDetailUrl(), model.getAppUrl()));
            action.put("actions", actions);
            elements.add(action);
        }
        card.put("elements", elements);
        return card;
    }

    private static String buildFormSummaryMarkdown(FormNotifyCardModel model) {
        StringBuilder sb = new StringBuilder();
        if (StringUtil.isNotEmpty(model.getFormName())) {
            sb.append("**表单**：").append(escapeMd(model.getFormName())).append("\n");
        }
        if (StringUtil.isNotEmpty(model.getCreatorName())) {
            sb.append("**操作人**：").append(escapeMd(model.getCreatorName())).append("\n");
        }
        if (StringUtil.isNotEmpty(model.getOperateTime())) {
            sb.append("**时间**：").append(escapeMd(model.getOperateTime())).append("\n");
        }
        if (StringUtil.isNotEmpty(model.getSummary())) {
            sb.append("**摘要**：\n").append(model.getSummary().replace("*", "\\*"));
        }
        if (sb.length() == 0) {
            return "您有一条新的表单数据提醒，请点击查看详情。";
        }
        return sb.toString().trim();
    }

    /**
     * 办结后更新卡片（禁用按钮）。
     */
    public static JSONObject buildSettledCard(String title, String summary, String statusText) {
        JSONObject card = new JSONObject();
        JSONObject config = new JSONObject();
        config.put("wide_screen_mode", true);
        card.put("config", config);

        JSONObject header = new JSONObject();
        JSONObject headerTitle = new JSONObject();
        headerTitle.put("tag", "plain_text");
        headerTitle.put("content", StringUtil.isEmpty(title) ? "流程待办" : title);
        header.put("title", headerTitle);
        header.put("template", "grey");
        card.put("header", header);

        JSONArray elements = new JSONArray();
        String body = StringUtil.isEmpty(summary) ? "" : summary;
        if (StringUtil.isNotEmpty(statusText)) {
            body = (StringUtil.isEmpty(body) ? "" : body + "\n\n") + "**状态**：" + statusText;
        }
        elements.add(markdown(body));
        card.put("elements", elements);
        return card;
    }

    private static String buildSummaryMarkdown(FlowCardModel model) {
        StringBuilder sb = new StringBuilder();
        if (StringUtil.isNotEmpty(model.getFlowName())) {
            sb.append("**流程**：").append(escapeMd(model.getFlowName())).append("\n");
        }
        if (StringUtil.isNotEmpty(model.getNodeName())) {
            sb.append("**节点**：").append(escapeMd(model.getNodeName())).append("\n");
        }
        if (StringUtil.isNotEmpty(model.getCreatorName())) {
            sb.append("**发起人**：").append(escapeMd(model.getCreatorName())).append("\n");
        }
        if (StringUtil.isNotEmpty(model.getArriveTime())) {
            sb.append("**到达时间**：").append(escapeMd(model.getArriveTime())).append("\n");
        }
        if (StringUtil.isNotEmpty(model.getSummary())) {
            sb.append("**摘要**：").append(escapeMd(model.getSummary()));
        }
        if (sb.length() == 0) {
            return "您有一条新的流程待办，请及时处理。";
        }
        return sb.toString().trim();
    }

    private static JSONObject markdown(String content) {
        JSONObject div = new JSONObject();
        div.put("tag", "div");
        JSONObject text = new JSONObject();
        text.put("tag", "lark_md");
        text.put("content", content == null ? "" : content);
        div.put("text", text);
        return div;
    }

    private static JSONObject urlButton(String label, String type, String pcUrl, String appUrl) {
        JSONObject btn = new JSONObject();
        btn.put("tag", "button");
        JSONObject text = new JSONObject();
        text.put("tag", "plain_text");
        text.put("content", label);
        btn.put("text", text);
        btn.put("type", type);
        JSONObject multiUrl = new JSONObject();
        String url = StringUtil.isEmpty(pcUrl) ? appUrl : pcUrl;
        multiUrl.put("url", url);
        multiUrl.put("pc_url", StringUtil.isEmpty(pcUrl) ? url : pcUrl);
        String mobile = StringUtil.isEmpty(appUrl) ? url : appUrl;
        multiUrl.put("android_url", mobile);
        multiUrl.put("ios_url", mobile);
        btn.put("multi_url", multiUrl);
        return btn;
    }

    private static JSONObject callbackButton(String label, String type, String action, FlowCardModel model) {
        JSONObject btn = new JSONObject();
        btn.put("tag", "button");
        JSONObject text = new JSONObject();
        text.put("tag", "plain_text");
        text.put("content", label);
        btn.put("text", text);
        btn.put("type", type);
        JSONObject value = new JSONObject();
        value.put("action", action);
        value.put("operatorId", nullToEmpty(model.getOperatorId()));
        value.put("taskId", nullToEmpty(model.getTaskId()));
        value.put("flowId", nullToEmpty(model.getFlowId()));
        value.put("tenantId", nullToEmpty(model.getTenantId()));
        value.put("sysUserId", nullToEmpty(model.getSysUserId()));
        btn.put("value", value);
        return btn;
    }

    private static String nullToEmpty(String v) {
        return v == null ? "" : v;
    }

    private static String escapeMd(String text) {
        if (text == null) {
            return "";
        }
        return text.replace("*", "\\*").replace("\n", " ");
    }

    @Data
    @Builder
    public static class FlowCardModel {
        private String title;
        private String flowName;
        private String nodeName;
        private String creatorName;
        private String arriveTime;
        private String summary;
        private String detailUrl;
        private String handleUrl;
        private String appUrl;
        private String operatorId;
        private String taskId;
        private String flowId;
        private String tenantId;
        private String sysUserId;
        /** 是否展示快捷同意/驳回 */
        private boolean quickAudit;
        /** 无快捷审批时是否展示提示 */
        @Builder.Default
        private boolean showAuditHint = true;
    }

    @Data
    @Builder
    public static class FormNotifyCardModel {
        private String title;
        private String formName;
        private String creatorName;
        private String operateTime;
        private String summary;
        private String detailUrl;
        private String appUrl;
    }
}
