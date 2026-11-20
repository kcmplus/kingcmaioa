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

import com.alibaba.fastjson2.JSONObject;
import com.kingcmaioa.constant.KeyConst;
import com.lark.oapi.okhttp.MediaType;
import com.lark.oapi.okhttp.OkHttpClient;
import com.lark.oapi.okhttp.Request;
import com.lark.oapi.okhttp.RequestBody;
import com.lark.oapi.okhttp.Response;
import lombok.extern.slf4j.Slf4j;

import java.io.IOException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Slf4j
public class LarkUtil {

    public static final String BATH_URL = "https://open.feishu.cn";

    public static final String TOKEN_URL = "/open-apis/auth/v3/tenant_access_token/internal";

    public static final String MESSAGE_URL = "/open-apis/im/v1/messages?receive_id_type=";

    public static final String MESSAGE_PATCH_URL = "/open-apis/im/v1/messages/";

    public static final String MEDIA_TYPE = "application/json";

    private static final OkHttpClient CLIENT = new OkHttpClient();

    private static final long TOKEN_EXPIRE_BUFFER_MS = 60_000L;

    private static final Map<String, TokenCache> TOKEN_CACHE = new ConcurrentHashMap<>();

    private LarkUtil() {
    }

    /**
     * 按飞书 ID 前缀推断 receive_id_type：
     * ou_ → open_id；on_ → union_id；其它 → user_id
     */
    public static String resolveReceiveIdType(String receiveId) {
        if (receiveId == null) {
            return "user_id";
        }
        if (receiveId.startsWith("ou_")) {
            return "open_id";
        }
        if (receiveId.startsWith("on_")) {
            return "union_id";
        }
        return "user_id";
    }

    /**
     * 飞书 API 成功：响应 body 中 code == 0
     */
    public static boolean isSuccess(JSONObject result) {
        return result != null && result.getIntValue(KeyConst.CODE) == 0;
    }

    public static JSONObject sendLarkMessage(String appId, String appSecret, String receiveId, String content) {
        return sendLarkMessage(appId, appSecret, receiveId, content, resolveReceiveIdType(receiveId));
    }

    public static JSONObject sendLarkMessage(String appId, String appSecret, String receiveId, String content,
            String receiveIdType) {
        JSONObject text = new JSONObject();
        text.put("text", content);
        return sendMessage(appId, appSecret, receiveId, receiveIdType, "text", text.toJSONString());
    }

    /**
     * 发送飞书互动卡片（msg_type=interactive）
     *
     * @param cardJson 卡片 JSON 对象或已序列化的 content 字符串
     */
    public static JSONObject sendInteractiveCard(String appId, String appSecret, String receiveId, Object cardJson) {
        return sendInteractiveCard(appId, appSecret, receiveId, cardJson, resolveReceiveIdType(receiveId));
    }

    public static JSONObject sendInteractiveCard(String appId, String appSecret, String receiveId, Object cardJson,
            String receiveIdType) {
        String content = cardJson instanceof String ? (String) cardJson
                : (cardJson == null ? "{}" : JSONObject.toJSONString(cardJson));
        return sendMessage(appId, appSecret, receiveId, receiveIdType, "interactive", content);
    }

    /**
     * 更新已发送的卡片消息内容
     */
    public static JSONObject updateMessageCard(String appId, String appSecret, String messageId, Object cardJson) {
        JSONObject result = new JSONObject();
        if (messageId == null || messageId.trim().isEmpty()) {
            result.put(KeyConst.CODE, 1);
            result.put("msg", "messageId 为空");
            return result;
        }
        try {
            String tenantAccessToken = getTenantAccessToken(appId, appSecret);
            if (tenantAccessToken == null) {
                result.put(KeyConst.CODE, 1);
                result.put("msg", "获取 tenant_access_token 失败");
                return result;
            }
            String content = cardJson instanceof String ? (String) cardJson
                    : (cardJson == null ? "{}" : JSONObject.toJSONString(cardJson));
            JSONObject body = new JSONObject();
            body.put("content", content);
            String url = BATH_URL + MESSAGE_PATCH_URL + messageId;
            RequestBody msgBody = RequestBody.create(MediaType.parse(MEDIA_TYPE), body.toJSONString());
            Request msgRequest = new Request.Builder().url(url)
                    .patch(msgBody)
                    .addHeader("Authorization", "Bearer " + tenantAccessToken)
                    .addHeader("Content-Type", MEDIA_TYPE)
                    .build();
            try (Response msgResponse = CLIENT.newCall(msgRequest).execute()) {
                String respBody = msgResponse.body() != null ? msgResponse.body().string() : "";
                JSONObject msgJson = parseResponseBody(respBody);
                fillResult(result, msgJson, msgResponse);
                if (!isSuccess(result)) {
                    log.warn("飞书卡片更新失败 messageId={}, code={}, msg={}", messageId, result.get(KeyConst.CODE),
                            result.getString("msg"));
                }
            }
            return result;
        } catch (Exception e) {
            log.error("飞书卡片更新异常 messageId={}: {}", messageId, e.getMessage(), e);
            result.put(KeyConst.CODE, 1);
            result.put("msg", e.getMessage());
            return result;
        }
    }

    /**
     * 从发送响应中提取 message_id
     */
    public static String extractMessageId(JSONObject result) {
        if (result == null) {
            return null;
        }
        JSONObject data = result.getJSONObject("data");
        if (data != null && data.getString("message_id") != null) {
            return data.getString("message_id");
        }
        return result.getString("message_id");
    }

    private static JSONObject sendMessage(String appId, String appSecret, String receiveId, String receiveIdType,
            String msgType, String content) {
        JSONObject result = new JSONObject();
        try {
            String tenantAccessToken = getTenantAccessToken(appId, appSecret);
            if (tenantAccessToken == null) {
                result.put(KeyConst.CODE, 1);
                result.put("msg", "获取 tenant_access_token 失败");
                return result;
            }
            if (receiveIdType == null || receiveIdType.trim().isEmpty()) {
                receiveIdType = resolveReceiveIdType(receiveId);
            }

            JSONObject message = new JSONObject();
            message.put("receive_id", receiveId);
            message.put("msg_type", msgType);
            message.put("content", content);

            String messageUrl = BATH_URL + MESSAGE_URL + receiveIdType;
            RequestBody msgBody = RequestBody.create(MediaType.parse(MEDIA_TYPE), message.toJSONString());
            Request msgRequest = new Request.Builder().url(messageUrl)
                    .post(msgBody)
                    .addHeader("Authorization", "Bearer " + tenantAccessToken)
                    .addHeader("Content-Type", MEDIA_TYPE)
                    .build();
            try (Response msgResponse = CLIENT.newCall(msgRequest).execute()) {
                String respBody = msgResponse.body() != null ? msgResponse.body().string() : "";
                JSONObject msgJson = parseResponseBody(respBody);
                fillResult(result, msgJson, msgResponse);
                if (isSuccess(result) && msgJson.getJSONObject("data") != null) {
                    result.put("data", msgJson.getJSONObject("data"));
                }
                if (!isSuccess(result)) {
                    log.warn("飞书消息发送失败 receiveId={}, type={}, msgType={}, code={}, msg={}", receiveId,
                            receiveIdType, msgType, result.get(KeyConst.CODE), result.getString("msg"));
                }
            }
            return result;
        } catch (Exception e) {
            log.error("飞书消息发送异常 receiveId={}: {}", receiveId, e.getMessage(), e);
            result.put(KeyConst.CODE, 1);
            result.put("msg", e.getMessage());
            return result;
        }
    }

    private static void fillResult(JSONObject result, JSONObject msgJson, Response msgResponse) {
        result.put(KeyConst.CODE, msgJson.getIntValue(KeyConst.CODE));
        result.put("msg", msgJson.getString("msg"));
        if (!msgResponse.isSuccessful() && result.getIntValue(KeyConst.CODE) == 0) {
            result.put(KeyConst.CODE, msgResponse.code());
            result.put("msg", "HTTP " + msgResponse.code() + ": " + msgResponse.message());
        }
    }

    private static String getTenantAccessToken(String appId, String appSecret) throws IOException {
        TokenCache cached = TOKEN_CACHE.get(appId);
        if (cached != null && cached.expireAt > System.currentTimeMillis()) {
            return cached.token;
        }

        JSONObject jsonObject = new JSONObject();
        jsonObject.put("app_id", appId);
        jsonObject.put("app_secret", appSecret);
        RequestBody body = RequestBody.create(MediaType.parse(MEDIA_TYPE), jsonObject.toJSONString());
        Request request = new Request.Builder().url(BATH_URL + TOKEN_URL).post(body).build();
        try (Response response = CLIENT.newCall(request).execute()) {
            String respBody = response.body() != null ? response.body().string() : "";
            JSONObject tokenJson = parseResponseBody(respBody);
            if (tokenJson.getIntValue(KeyConst.CODE) != 0) {
                log.warn("获取飞书 token 失败 appId={}, code={}, msg={}", appId, tokenJson.get(KeyConst.CODE),
                        tokenJson.getString("msg"));
                return null;
            }
            String tenantAccessToken = tokenJson.getString("tenant_access_token");
            int expire = tokenJson.getIntValue("expire");
            long expireAt = System.currentTimeMillis() + Math.max(expire, 60) * 1000L - TOKEN_EXPIRE_BUFFER_MS;
            TOKEN_CACHE.put(appId, new TokenCache(tenantAccessToken, expireAt));
            return tenantAccessToken;
        }
    }

    private static JSONObject parseResponseBody(String respBody) {
        if (respBody == null || respBody.trim().isEmpty()) {
            JSONObject empty = new JSONObject();
            empty.put(KeyConst.CODE, 1);
            empty.put("msg", "响应体为空");
            return empty;
        }
        return JSONObject.parseObject(respBody);
    }

    private static final class TokenCache {
        private final String token;
        private final long expireAt;

        private TokenCache(String token, long expireAt) {
            this.token = token;
            this.expireAt = expireAt;
        }
    }
}
