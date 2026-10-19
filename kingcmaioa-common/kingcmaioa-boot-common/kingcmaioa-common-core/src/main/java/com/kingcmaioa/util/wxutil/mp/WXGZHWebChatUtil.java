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
package com.kingcmaioa.util.wxutil.mp;

import cn.hutool.core.util.XmlUtil;
import com.alibaba.fastjson2.JSONObject;
import jakarta.servlet.http.HttpServletRequest;
import com.kingcmaioa.constant.GlobalConst;
import com.kingcmaioa.constant.KeyConst;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.wxutil.HttpUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.util.StreamUtils;

import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Map;
import java.util.TreeMap;

/**
 * 微信的接口类
 */
@Slf4j
public class WXGZHWebChatUtil {
    
    /**
     * api
     */
    public static final String API_DEFAULT_HOST_URL = "https://api.weixin.qq.com";
    
    /**
     * mq
     */
    public static final String MP_DEFAULT_HOST_URL = "https://mp.weixin.qq.com";
    
    /**
     * open
     */
    public static final String OPEN_DEFAULT_HOST_URL = "https://open.weixin.qq.com";
    
    private static final SecureRandom r = new SecureRandom();
    
    private WXGZHWebChatUtil() {
    }
    
    /**
     * 获取接口访问凭证
     *
     * @param appID
     * @param appsecret
     * @return 数据格式 { KeyConst.ACCESS_TOKEN: "token", "expires_in": 7200 }
     */
    public static String getAccessToken(String appID, String appsecret) {
        String requestUrl =
                API_DEFAULT_HOST_URL + "/cgi-bin/token?grant_type=client_credential&appid=" + appID + "&secret="
                        + appsecret;
        JSONObject rstObj = HttpUtil.httpRequest(requestUrl, "GET", null);
        String token = null;
        if (rstObj.containsKey(KeyConst.ACCESS_TOKEN)) {
            token = rstObj.getString(KeyConst.ACCESS_TOKEN);
        }
        return token;
    }
    
    /**
     * 获取用户列表
     *
     * @param accessToken token
     * @param nextOpenId  第一个拉取的OPENID，不填默认从头开始拉取,一次只能拉取100个用户,最后一个用户openId需要放进来拉取接下来的数据
     * @return 数据格式 { "total": 2, "count": 2, "data": { "openid": [ "oD09N5rLh6juzOPA55C3YTo-hYJk",
     * "oD09N5jXQ47rNed4oyAlqQz9X348" ] }, "next_openid": "oD09N5jXQ47rNed4oyAlqQz9X348" }
     */
    public static JSONObject getUsetList(String accessToken, String nextOpenId) {
        String requestUrl =
                API_DEFAULT_HOST_URL + "/cgi-bin/user/get?access_token=" + accessToken + "&next_openid=" + nextOpenId;
        return HttpUtil.httpRequest(requestUrl, "GET", null);
    }
    
    /**
     * 获取用户信息
     *
     * @param accessToken token
     * @param openid      openid
     * @return 数据格式 { "subscribe": 1, "openid": "o6FJX1tay8i-431nidzispv2xrhs", "nickname": "", "sex": 0, "language":
     * "zh_CN", "city": "", "province": "", "country": "", "headimgurl": "", "subscribe_time": 1648562407, "unionid":
     * "oear46TQmAj0UZmM3jMYVYU1rS8o", "remark": "", "groupid": 0, "tagid_list": [ ], "subscribe_scene":
     * "ADD_SCENE_QR_CODE", "qr_scene": 0, "qr_scene_str": "" }
     */
    public static JSONObject getUsetInfo(String accessToken, String openid) {
        String requestUrl =
                API_DEFAULT_HOST_URL + "/cgi-bin/user/info?access_token=" + accessToken + "&openid=" + openid;
        return HttpUtil.httpRequest(requestUrl, "GET", null);
    }
    
    /**
     * 返回消息模板列表
     *
     * @param accessToken
     * @return
     */
    public static JSONObject getMessageList(String accessToken) {
        String requestUrl =
                API_DEFAULT_HOST_URL + "/cgi-bin/template/get_all_private_template?access_token=" + accessToken;
        return HttpUtil.httpRequest(requestUrl, "GET", null);
    }
    
    /**
     * 发送消息
     *
     * @param accessToken
     * @return
     */
    public static JSONObject sendMessage(String accessToken, String message) {
        
        String messageUrl = API_DEFAULT_HOST_URL + "/cgi-bin/message/template/send?access_token=" + accessToken;
        
        JSONObject rst = new JSONObject();
        
        JSONObject rstMessageObj = HttpUtil.httpRequest(messageUrl, "POST", message);
        
        boolean codeFlag = Integer.parseInt(rstMessageObj.get("errcode").toString()) == 0;
        rst.put("code", codeFlag);
        rst.put("error", rstMessageObj.get("errmsg").toString());
        return rst;
    }
    
    /**
     * 发送消息--关注发送消息模板
     *
     * @param accessToken
     * @return
     */
    public static JSONObject sendMessageByGZ(String accessToken, String touser) {
        
        String messageUrl = API_DEFAULT_HOST_URL + "/cgi-bin/message/template/send?access_token=" + accessToken;
        
        JSONObject message = new JSONObject();
        JSONObject content = new JSONObject();
        JSONObject first = new JSONObject();
        JSONObject rst = new JSONObject();
        
        message.put("touser", touser);
        message.put("template_id", "qfrvB432USum5H2E1fipzpR8nhGgcS8Ullw-ImTScUQ");
        message.put("client_msg_id", "MSG_" + r.nextInt(99999999));
        
        first.put("value",
                "https://open.weixin.qq.com/connect/oauth2/authorize?appid=wx184aaa643b114a92&redirect_uri=http%3A%2F"
                        + "%2Facg53k.natappfree.cc&response_type=code&scope=snsapi_base&state=STATE#wechat_redirect");
        first.put("color", "#173177");
        
        content.put("first", first);
        
        message.put("data", content);
        
        JSONObject rstMessageObj = HttpUtil.httpRequest(messageUrl, "POST", message.toString());
        
        boolean codeFlag = Integer.parseInt(rstMessageObj.get("errcode").toString()) == 0;
        rst.put("code", codeFlag);
        rst.put("error", rstMessageObj.get("errmsg").toString());
        return rst;
    }
    
    /**
     * 获取接口访问凭证
     *
     * @return 数据格式 { KeyConst.ACCESS_TOKEN: "token", "expires_in": 7200 }
     */
    public static String getQRCodeTiket(String accessToken) {
        String requestUrl = API_DEFAULT_HOST_URL + "/cgi-bin/qrcode/create?access_token=" + accessToken;
        JSONObject rstObj = HttpUtil.httpRequest(requestUrl, "GET", null);
        String token = null;
        if (rstObj.containsKey(KeyConst.ACCESS_TOKEN)) {
            token = rstObj.getString(KeyConst.ACCESS_TOKEN);
        }
        return token;
    }
    
    /**
     * 参数排序
     *
     * @param token
     * @param timestamp
     * @param nonce
     * @return
     */
    public static String sort(String token, String timestamp, String nonce) {
        String[] strArray = {token, timestamp, nonce};
        Arrays.sort(strArray);
        StringBuilder sb = new StringBuilder();
        for (String str : strArray) {
            sb.append(str);
        }
        return sb.toString();
    }
    
    /**
     * 字符串进行shal加密
     *
     * @param str
     * @return
     */
    public static String shal(String str) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-1");
            digest.update(str.getBytes());
            byte[] messageDigest = digest.digest();
            
            //字节数组转换为十六进制数
            StringBuilder hexString = new StringBuilder();
            for (int i = 0; i < messageDigest.length; i++) {
                String shaHex = Integer.toHexString(messageDigest[i] & 0xFF);
                if (shaHex.length() < 2) {
                    hexString.append(0);
                }
                hexString.append(shaHex);
            }
            return hexString.toString();
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
        }
        return "";
    }
    
    /**
     * @param xml
     * @return Map
     * @description 将xml字符串转换成map
     */
    public static Map<String, Object> xmlToMap(String xml) {
        return XmlUtil.xmlToMap(xml);
    }
    
    /**
     * dom4j解析 xmL转换为map
     *
     * @param request
     * @return
     * @throws Exception
     */
    public static Map<String, Object> parseXml(HttpServletRequest request) throws IOException {
        String xmlContent = StreamUtils.copyToString(request.getInputStream(), GlobalConst.DEFAULT_CHARSET);
        return xmlToMap(xmlContent);
    }
    
    /**
     * 生成xml消息
     *
     * @param encrypt   加密后的消息密文
     * @param signature 安全签名
     * @param timestamp 时间戳
     * @param nonce     随机字符串
     * @return 生成的xml字符串
     */
    public static String generate(String encrypt, String signature, String timestamp, String nonce) {
        
        String format =
                "<xml>\n" + "<Encrypt><![CDATA[%1$s]]></Encrypt>\n" + "<MsgSignature><![CDATA[%2$s]]></MsgSignature>\n"
                        + "<TimeStamp>%3$s</TimeStamp>\n" + "<Nonce><![CDATA[%4$s]]></Nonce>\n" + "</xml>";
        return String.format(format, encrypt, signature, timestamp, nonce);
        
    }
    
    /**
     * 消息json组装
     */
    public static String messageJson(String templateId, String openId, String xcxAppId, String pagepath,
            Map<String, Object> parameterMap, String type, String link) {
        
        String color = "#173177";
        TreeMap<String, Map<String, String>> params = new TreeMap<>();
        WxTemplateMsg wxTemplateMsg = new WxTemplateMsg();
        for (Map.Entry<String, Object> entry : parameterMap.entrySet()) {
            String field = entry.getKey();
            String fieldValue = String.valueOf(entry.getValue());
            // 兼容 thing11 / {{thing11.DATA}} / {thing11.DATA}
            field = field.replace("{{", "").replace("}}", "").replace("{", "").replace("}", "");
            if (field.endsWith(".DATA")) {
                field = field.substring(0, field.length() - ".DATA".length());
            }
            //根据具体模板参数组装
            params.put(field, WxTemplateMsg.item(fieldValue, color));
        }
        // 模版ID
        wxTemplateMsg.setTemplateId(templateId);
        // openId
        wxTemplateMsg.setTouser(openId);
        // 关键字赋值
        wxTemplateMsg.setData(params);
        if (!"1".equals(type)) {
            wxTemplateMsg.setUrl(link);
        } else {
            // 跳转小程序
            wxTemplateMsg.setMiniprogram(WxTemplateMsg.miniprogramData(xcxAppId, pagepath));
            wxTemplateMsg.setUrl("");
        }
        String data = JsonUtil.getObjectToString(wxTemplateMsg);
        log.info("微信公众号消息参数封装" + data);
        return data;
    }
    
}
