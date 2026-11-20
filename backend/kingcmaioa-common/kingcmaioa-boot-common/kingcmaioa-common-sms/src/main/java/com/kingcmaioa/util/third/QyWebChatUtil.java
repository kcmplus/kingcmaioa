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
package com.kingcmaioa.util.third;

import com.alibaba.fastjson2.JSONObject;
import com.kingcmaioa.util.wxutil.HttpUtil;

/**
 * 企业微信的接口类
 *
 * @版本： V3.1.0
 * @版权： 高玥贸易有限公司（https://www.kcm123.com）
 * @作者： KINGCMAIOA开发平台组
 * @日期： 2021/4/21 8:20
 */
public class QyWebChatUtil {
    
    /**
     * 获取企业微信TOKEN的接口路径
     */
    public static final String TOKEN = "https://qyapi.weixin.qq.com/cgi-bin/gettoken?corpid=%s&corpsecret=%s";
    
    /**
     * 往企业微信发送消息的接口路径
     */
    public static final String SEND_MESSAGE = "https://qyapi.weixin.qq.com/cgi-bin/message/send?access_token=%s";
    
    private QyWebChatUtil() {
    }
    
    /**
     * 获取接口访问凭证
     */
    public static JSONObject getAccessToken(String corpId, String corpSecret) {
        return HttpUtil.httpRequest(String.format(TOKEN, corpId, corpSecret), "GET", null);
    }
    
    /**
     * 发送消息 20210416 Add By GongXishan 不抛出异常，返回Json
     */
    public static JSONObject sendMessage(String message, String accessToken) {
        JSONObject retMsg = new JSONObject();
        boolean codeFlag = true;
        String errorMsg = "";
        JSONObject rstObj = HttpUtil.httpRequest(String.format(SEND_MESSAGE, accessToken), "POST", message);
        if (HttpUtil.isWxError(rstObj)) {
            codeFlag = false;
            errorMsg = rstObj.toString();
        }
        retMsg.put("code", codeFlag);
        retMsg.put("error", errorMsg);
        return retMsg;
    }
    
    /**
     * 向企业微信发送信息
     *
     * @param corpId
     * @param corpSecret
     * @param agentId
     * @param toUserId
     * @param contents
     * @return
     */
    public static JSONObject sendWxMessage(String corpId, String corpSecret, String agentId, String toUserId,
            String contents) {
        JSONObject retMsg = new JSONObject();
        JSONObject message = null;
        JSONObject tokenObject = null;
        JSONObject content = null;
        
        message = new JSONObject();
        message.put("touser", toUserId);
        message.put("agentid", agentId);
        content = new JSONObject();
        content.put("content", contents);
        message.put("text", content);
        message.put("msgtype", "text");
        tokenObject = getAccessToken(corpId, corpSecret);
        if (tokenObject.getString(DingTalkUtil.ACCESS_TOKEN) != null && !"".equals(
                tokenObject.getString(DingTalkUtil.ACCESS_TOKEN))) {
            retMsg = sendMessage(message.toJSONString(), tokenObject.getString(DingTalkUtil.ACCESS_TOKEN));
        } else {
            retMsg.put("code", false);
            retMsg.put("error", "access_token值为空,不能发送信息！");
        }
        return retMsg;
    }
    
}
