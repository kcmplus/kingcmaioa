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
import com.dingtalk.api.DefaultDingTalkClient;
import com.dingtalk.api.DingTalkClient;
import com.dingtalk.api.request.OapiGettokenRequest;
import com.dingtalk.api.request.OapiMessageCorpconversationAsyncsendV2Request;
import com.dingtalk.api.response.OapiGettokenResponse;
import com.dingtalk.api.response.OapiMessageCorpconversationAsyncsendV2Response;
import com.taobao.api.ApiException;
import com.kingcmaioa.util.RandomUtil;

/**
 * 通过钉钉用户ID串进行发送消息，传入就是接收人的钉钉用户ID串
 *
 * @版本： V3.1.0
 * @版权： 高玥贸易有限公司（https://www.kcm123.com）
 * @作者： KINGCMAIOA开发平台组
 * @日期： 2021/4/21 16:10
 */
public class DingTalkUtil {
    
    /**
     * 钉钉发送消息的接口路径
     */
    public static final String SEND_MESSAGE = "https://oapi.dingtalk.com/topapi/message/corpconversation/asyncsend_v2";
    
    /**
     * 钉钉获取TOKEN的接口路径
     */
    public static final String TOKEN = "https://oapi.dingtalk.com/gettoken";
    
    public static final String ACCESS_TOKEN = "access_token";
    
    public static final String ERROR = "error";
    
    private DingTalkUtil() {
    }
    
    /**
     * 获取token
     *
     * @param appkey
     * @param appsecret
     * @return
     */
    public static JSONObject getAccessToken(String appkey, String appsecret) {
        JSONObject retMsg = new JSONObject();
        retMsg.put("code", true);
        retMsg.put(ERROR, "");
        
        try {
            DingTalkClient client = new DefaultDingTalkClient(TOKEN);
            OapiGettokenRequest req = new OapiGettokenRequest();
            req.setAppkey(appkey);
            req.setAppsecret(appsecret);
            req.setHttpMethod("GET");
            OapiGettokenResponse rsp = client.execute(req);
            retMsg.put(ACCESS_TOKEN, rsp.getAccessToken());
            if (!rsp.isSuccess()) {
                retMsg.put("code", false);
                retMsg.put(ERROR, rsp.getErrmsg());
                retMsg.put(ACCESS_TOKEN, "");
            }
        } catch (ApiException e) {
            retMsg.put("code", false);
            retMsg.put(ERROR, e.toString());
            retMsg.put(ACCESS_TOKEN, "");
        }
        
        return retMsg;
    }
    
    /**
     * 给用户推送消息（文字消息）
     *
     * @param appkey
     * @param appsecret
     * @param agentid
     * @param userIds
     * @param content
     * @return 收到消息格式如下： 发送的内容
     */
    public static JSONObject sendDingMessage(String appkey, String appsecret, String agentid, String userIds,
            String content) {
        JSONObject retMsg = new JSONObject();
        DingTalkClient client = new DefaultDingTalkClient(SEND_MESSAGE);
        
        OapiMessageCorpconversationAsyncsendV2Request request = new OapiMessageCorpconversationAsyncsendV2Request();
        request.setUseridList(userIds);
        request.setAgentId(Long.parseLong(agentid));
        request.setToAllUser(false);
        
        OapiMessageCorpconversationAsyncsendV2Request.Msg msg = new OapiMessageCorpconversationAsyncsendV2Request.Msg();
        msg.setMsgtype("text");
        msg.setText(new OapiMessageCorpconversationAsyncsendV2Request.Text());
        String randomCode = "随机验证码：" + RandomUtil.uuId();
        msg.getText().setContent(content + randomCode);
        request.setMsg(msg);
        
        try {
            retMsg = getAccessToken(appkey, appsecret);
            if (Boolean.TRUE.equals(retMsg.getBoolean("code"))) {
                OapiMessageCorpconversationAsyncsendV2Response response = client.execute(request,
                        retMsg.getString(ACCESS_TOKEN));
                if (response.getErrcode() > 0) {
                    retMsg.put("code", false);
                    retMsg.put(ERROR, response.getErrmsg());
                } else {
                    retMsg.put("code", true);
                    retMsg.put(ERROR, "");
                }
            } else {
                retMsg.put("code", false);
                retMsg.put(ERROR, "获取token失败:" + retMsg.getString(ERROR));
            }
            return retMsg;
        } catch (ApiException e) {
            retMsg.put("code", false);
            retMsg.put(ERROR, e.toString());
            return retMsg;
        }
    }
    
}
