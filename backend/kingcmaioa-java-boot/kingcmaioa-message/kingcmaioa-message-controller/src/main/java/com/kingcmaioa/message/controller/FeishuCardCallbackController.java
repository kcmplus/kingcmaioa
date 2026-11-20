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
package com.kingcmaioa.message.controller;

import com.alibaba.fastjson2.JSONObject;
import com.kingcmaioa.config.ConfigValueUtil;
import com.kingcmaioa.database.util.TenantDataSourceUtil;
import com.kingcmaioa.message.util.FeishuCardBuilder;
import com.kingcmaioa.message.util.FeishuFlowCardSender;
import com.kingcmaioa.message.util.FeishuPushHelper;
import com.kingcmaioa.util.NoDataSourceBind;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.ThreadPoolExecutorUtil;
import com.kingcmaioa.workflow.service.FeishuFlowAuditApi;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 飞书互动卡片回调（同意/驳回）。
 * 路径含 /white/ ，网关默认免 Token。
 */
@Tag(name = "飞书卡片回调", description = "FeishuCardCallback")
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/message/feishu")
@Slf4j
public class FeishuCardCallbackController {

    private final FeishuPushHelper feishuPushHelper;

    private final FeishuFlowCardSender feishuFlowCardSender;

    private final ConfigValueUtil configValueUtil;

    private final ObjectProvider<FeishuFlowAuditApi> feishuFlowAuditApiProvider;

    @NoDataSourceBind
    @PostMapping("/white/cardCallback")
    public JSONObject cardCallback(HttpServletRequest request, @RequestBody(required = false) String body) {
        JSONObject resp = new JSONObject();
        if (StringUtil.isEmpty(body)) {
            resp.put("code", 0);
            return resp;
        }
        JSONObject payload;
        try {
            payload = JSONObject.parseObject(body);
        } catch (Exception e) {
            log.warn("飞书卡片回调解析失败: {}", e.getMessage());
            resp.put("toast", toast("请求无效"));
            return resp;
        }
        if (payload == null) {
            resp.put("toast", toast("请求无效"));
            return resp;
        }

        // URL 校验 challenge
        if ("url_verification".equals(payload.getString("type"))
                || StringUtil.isNotEmpty(payload.getString("challenge"))) {
            resp.put("challenge", payload.getString("challenge"));
            return resp;
        }

        JSONObject actionValue = extractActionValue(payload);
        String openMessageId = extractMessageId(payload);
        String larkUserId = extractOperatorId(payload);
        if (actionValue == null) {
            resp.put("toast", toast("未识别的操作"));
            return resp;
        }

        String action = actionValue.getString("action");
        String operatorId = actionValue.getString("operatorId");
        String tenantId = actionValue.getString("tenantId");
        String expectedSysUserId = actionValue.getString("sysUserId");

        if (StringUtil.isEmpty(operatorId) || StringUtil.isEmpty(action)) {
            resp.put("toast", toast("参数不完整"));
            return resp;
        }
        if (!FeishuCardBuilder.ACTION_APPROVE.equals(action) && !FeishuCardBuilder.ACTION_REJECT.equals(action)) {
            resp.put("toast", toast("不支持的操作"));
            return resp;
        }

        try {
            if (configValueUtil.isMultiTenancy() && StringUtil.isNotEmpty(tenantId)) {
                TenantDataSourceUtil.switchTenant(tenantId);
            }
        } catch (Exception e) {
            log.warn("飞书回调切租户失败 tenantId={}: {}", tenantId, e.getMessage());
            resp.put("toast", toast("租户切换失败"));
            return resp;
        }

        String sysUserId = feishuPushHelper.resolveSysUserIdByLarkId(larkUserId);
        if (StringUtil.isEmpty(sysUserId) && StringUtil.isNotEmpty(expectedSysUserId)) {
            // 卡片内已带系统用户，飞书侧 ID 映射失败时兜底校验
            sysUserId = expectedSysUserId;
        }
        if (StringUtil.isEmpty(sysUserId)) {
            resp.put("toast", toast("未绑定系统账号"));
            return resp;
        }
        if (StringUtil.isNotEmpty(expectedSysUserId) && !expectedSysUserId.equals(sysUserId)
                && !sysUserId.equals(expectedSysUserId.split("-weituo")[0])) {
            resp.put("toast", toast("无权办理"));
            return resp;
        }

        Integer handleStatus = FeishuCardBuilder.ACTION_APPROVE.equals(action) ? 1 : 0;

        FeishuFlowAuditApi auditApi = feishuFlowAuditApiProvider.getIfAvailable();
        if (auditApi == null) {
            resp.put("toast", toast("审批服务不可用"));
            return resp;
        }

        // 尽快返回 toast，审批与更新卡片异步执行（满足飞书约 3s 响应）
        final String finalSysUserId = sysUserId;
        final String finalOperatorId = operatorId;
        final String finalAction = action;
        ThreadPoolExecutorUtil.getExecutor().execute(() -> {
            try {
                String tip = auditApi.auditFromCard(finalOperatorId, handleStatus, finalSysUserId);
                String statusText = FeishuCardBuilder.ACTION_APPROVE.equals(finalAction) ? "已同意" : "已驳回";
                if (tip != null && tip.contains("已处理")) {
                    statusText = "已在系统办理";
                }
                feishuFlowCardSender.settleCard(finalOperatorId, statusText);
            } catch (Exception e) {
                log.warn("飞书卡片审批失败 operatorId={}: {}", finalOperatorId, e.getMessage());
            }
        });

        String toastMsg = FeishuCardBuilder.ACTION_APPROVE.equals(action) ? "已提交同意" : "已提交驳回";
        resp.put("toast", toast(toastMsg));
        // 同步返回时可附带 card 更新；异步场景下由 settleCard 完成
        if (StringUtil.isNotEmpty(openMessageId)) {
            // no-op: message id 已由发送时 Redis 映射
        }
        return resp;
    }

    private static JSONObject toast(String content) {
        JSONObject t = new JSONObject();
        t.put("type", "info");
        t.put("content", content);
        return t;
    }

    private static JSONObject extractActionValue(JSONObject payload) {
        // 旧版卡片回调
        JSONObject action = payload.getJSONObject("action");
        if (action != null && action.get("value") != null) {
            Object value = action.get("value");
            if (value instanceof JSONObject) {
                return (JSONObject) value;
            }
            if (value instanceof String) {
                return JSONObject.parseObject((String) value);
            }
        }
        // 新版 event
        JSONObject event = payload.getJSONObject("event");
        if (event != null) {
            JSONObject eventAction = event.getJSONObject("action");
            if (eventAction != null && eventAction.get("value") != null) {
                Object value = eventAction.get("value");
                if (value instanceof JSONObject) {
                    return (JSONObject) value;
                }
                if (value instanceof String) {
                    return JSONObject.parseObject((String) value);
                }
            }
        }
        return null;
    }

    private static String extractMessageId(JSONObject payload) {
        String id = payload.getString("open_message_id");
        if (StringUtil.isNotEmpty(id)) {
            return id;
        }
        JSONObject event = payload.getJSONObject("event");
        if (event != null) {
            JSONObject context = event.getJSONObject("context");
            if (context != null) {
                return context.getString("open_message_id");
            }
            return event.getString("open_message_id");
        }
        return null;
    }

    private static String extractOperatorId(JSONObject payload) {
        String userId = payload.getString("user_id");
        if (StringUtil.isEmpty(userId)) {
            userId = payload.getString("open_id");
        }
        JSONObject event = payload.getJSONObject("event");
        if (StringUtil.isEmpty(userId) && event != null) {
            JSONObject operator = event.getJSONObject("operator");
            if (operator != null) {
                userId = operator.getString("user_id");
                if (StringUtil.isEmpty(userId)) {
                    userId = operator.getString("open_id");
                }
            }
        }
        return userId;
    }
}
