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

import cn.hutool.http.HttpUtil;
import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONObject;
import com.google.common.collect.Maps;
import com.kingcmaioa.constant.KeyConst;
import lombok.extern.slf4j.Slf4j;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.URI;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

@Slf4j
public class WebHookUtil {
    
    private static final String CONTENT_TYPE_JSON = "application/json";
    
    private static final Logger LOGGER = LoggerFactory.getLogger(WebHookUtil.class);
    
    WebHookUtil() {
    }
    
    /**
     * 把timestamp+"\n"+密钥当做签名字符串并计算签名
     *
     * @param secret    bearer令牌
     * @param timestamp 当前时间的时间戳格式
     */
    private static String genSign(String secret, Long timestamp) throws NoSuchAlgorithmException, InvalidKeyException {
        //把timestamp+"\n"+密钥当做签名字符串
        String stringToSign = timestamp + "\n" + secret;
        
        //使用HmacSHA256算法计算签名
        Mac mac = Mac.getInstance("HmacSHA256");
        mac.init(new SecretKeySpec(secret.getBytes(StandardCharsets.UTF_8), "HmacSHA256"));
        byte[] signData = mac.doFinal(stringToSign.getBytes(StandardCharsets.UTF_8));
        return new String(Base64.getEncoder().encode(signData));
    }
    
    /**
     * 发送POST请求，参数是Map, contentType=x-www-form-urlencoded
     */
    public static String sendPostByMap(String url, Map<String, Object> mapParam) {
        Map<String, String> headParam = new HashMap<>();
        headParam.put("Content-type", "application/json;charset=UTF-8");
        return sendPost(url, mapParam, headParam);
    }
    
    /**
     * 向指定 URL 发送POST方法的请求
     *
     * @param url   发送请求的 URL
     * @param param 请求参数，
     * @return 所代表远程资源的响应结果
     */
    public static String sendPost(String url, Map<String, Object> param, Map<String, String> headParam) {
        StringBuilder result = new StringBuilder();
        
        try {
            // 使用 URI 替换过时的 URL 构造函数
            URI uri = new URI(url);
            URL realUrl = uri.toURL();
            
            // 打开和URL之间的连接
            URLConnection conn = realUrl.openConnection();
            
            // 设置通用的请求属性 请求头
            conn.setRequestProperty("accept", "*/*");
            conn.setRequestProperty("connection", "Keep-Alive");
            conn.setRequestProperty("user-agent", "Fiddler");
            
            if (headParam != null) {
                for (Map.Entry<String, String> entry : headParam.entrySet()) {
                    conn.setRequestProperty(entry.getKey(), entry.getValue());
                }
            }
            
            // 发送POST请求必须设置如下两行
            conn.setDoOutput(true);
            conn.setDoInput(true);
            
            // 使用 try-with-resources 自动关闭资源
            try (PrintWriter out = new PrintWriter(conn.getOutputStream());
                    BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()))) {
                
                // 发送请求参数
                out.print(JSON.toJSONString(param));
                // flush输出流的缓冲
                out.flush();
                
                // 读取URL的响应
                String line;
                while ((line = in.readLine()) != null) {
                    result.append(line);
                }
            }
            
        } catch (Exception e) {
            LOGGER.error("发送 POST 请求出现异常！URL: {}", url, e);
        }
        
        return result.toString();
    }
    
    /**
     * 发送文字消息
     *
     * @param msg 需要发送的消息
     */
    public static String sendTextMsg(String msg) {
        JSONObject text = new JSONObject();
        text.put(KeyConst.CONTENT, msg);
        JSONObject reqBody = new JSONObject();
        reqBody.put(KeyConst.MSG_TYPE, KeyConst.TEXT);
        reqBody.put(KeyConst.TEXT, text);
        reqBody.put("safe", 0);
        
        return reqBody.toString();
    }
    
    /**
     * 对接企业微信机器人发送消息（webhook）
     *
     * @content：要发送的消息 WECHAT_GROUP：机器人的webhook
     */
    public static JSONObject callWeChatBot(String url, String content) {
        OkHttpClient client = new OkHttpClient().newBuilder().build();
        MediaType mediaType = MediaType.parse(CONTENT_TYPE_JSON);
        content = sendTextMsg(content);
        RequestBody body = RequestBody.create(content, mediaType);
        Request request = new Request.Builder().url(url)
                .method("POST", body)
                .addHeader("Content-Type", CONTENT_TYPE_JSON)
                .build();
        String result = "";
        try (Response response = client.newCall(request).execute()) {
            result = response.body().string();
        } catch (IOException e) {
            log.error(e.getMessage(), e);
        }
        
        return JSON.parseObject(result);
    }
    
    public static JSONObject sendLarkBot(String url, String content) {
        JSONObject message = new JSONObject();
        message.put("msg_type", "text");
        JSONObject contentText = new JSONObject();
        contentText.put("text", content);
        message.put("content", contentText);
        JSONObject jsonObject = new JSONObject();
        try {
            String responseBody = HttpUtil.post(url, message.toJSONString());
            log.info("【飞书消息通知】发送飞书消息结果: {}", responseBody);
            boolean equals = Objects.equals(JSON.parseObject(responseBody).get("StatusCode"), 0);
            if (equals) {
                jsonObject.put("code", true);
            } else {
                jsonObject.put("code", false);
                jsonObject.put("msg", responseBody);
            }
            return jsonObject;
        } catch (Exception e) {
            log.error("【飞书消息通知】发送消息时发生异常: {}", e.getMessage(), e);
            jsonObject.put("code", false);
            jsonObject.put("msg", e.getMessage());
            return jsonObject;
        }
    }
    
    /**
     * 对接钉钉机器人发送消息（webhook）
     *
     * @param url 钉钉上获取到的webhook的值
     * @param msg 发送的消息内容
     */
    public static JSONObject sendDDMessage(String url, String msg) {
        //钉钉的webhook
        //请求的JSON数据，这里用map在工具类里转成json格式
        JSONObject message = new JSONObject();
        message.put("msgtype", "text");
        JSONObject text = new JSONObject();
        text.put("content", msg);
        message.put("text", text);
        try {
            String responseBody = HttpUtil.post(url, message.toJSONString());
            return JSON.parseObject(responseBody);
        } catch (Exception e) {
            log.error(e.getMessage(), e);
            JSONObject jsonObject = new JSONObject();
            jsonObject.put("errcode", 31000);
            jsonObject.put("errmsg", e.getMessage());
            return jsonObject;
        }
    }
    
    /**
     * 通过加签方式调用钉钉机器人发送消息给所有人
     */
    public static JSONObject sendDingDing(String url, String secret, String content) {
        try {
            //钉钉机器人地址（配置机器人的webhook）
            Long timestamp = System.currentTimeMillis();
            String sign = genSign(secret, timestamp);
            String dingUrl = url + "&timestamp=" + timestamp + "&sign=" + URLEncoder.encode(sign, "UTF-8");
            //是否通知所有人
            boolean isAtAll = true;
            //通知人
            Map<String, Object> atMap = Maps.newHashMap();
            //1.是否通知所有人
            atMap.put("isAtAll", isAtAll);
            JSONObject message = new JSONObject();
            message.put("msgtype", "text");
            JSONObject text = new JSONObject();
            text.put("content", content);
            message.put("text", text);
            message.put("at", atMap);
            //推送消息（http请求）
            String responseBody = HttpUtil.post(dingUrl, message.toJSONString());
            return JSON.parseObject(responseBody);
        } catch (Exception e) {
            log.error(e.getMessage(), e);
            JSONObject jsonObject = new JSONObject();
            jsonObject.put("errcode", 31000);
            jsonObject.put("errmsg", e.getMessage());
            return jsonObject;
        }
    }
    
    public static JSONObject sendLarkBotEncryption(String url, String secret, String content) {
        JSONObject message = new JSONObject();
        message.put("msg_type", "text");
        JSONObject contentText = new JSONObject();
        contentText.put("text", content);
        message.put("content", contentText);
        JSONObject jsonObject = new JSONObject();
        Long timestamp = System.currentTimeMillis();
        
        try {
            String sign = genSign(secret, timestamp);
            message.put("timestamp", timestamp);
            message.put("sign", sign);
            String responseBody = HttpUtil.post(url, message.toJSONString());
            log.info("【飞书消息通知】发送飞书消息结果: {}", responseBody);
            boolean equals = Objects.equals(JSON.parseObject(responseBody).get("StatusCode"), 0);
            if (equals) {
                jsonObject.put("code", true);
            } else {
                jsonObject.put("code", false);
                jsonObject.put("msg", responseBody);
            }
            return jsonObject;
        } catch (Exception e) {
            log.error("【飞书消息通知】发送消息时发生异常: {}", e.getMessage(), e);
            jsonObject.put("code", false);
            jsonObject.put("msg", e.getMessage());
            return jsonObject;
        }
    }
}
