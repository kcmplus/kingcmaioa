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
package com.kingcmaioa.message.controller;

import cn.hutool.core.util.ObjectUtil;
import com.alibaba.fastjson2.JSONObject;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import com.kingcmaioa.message.entity.AccountEntity;
import com.kingcmaioa.message.model.supplier.IntgSupplierInfoVo;
import com.kingcmaioa.message.service.AccountService;
import com.kingcmaioa.message.service.IntgSupplierService;
import com.kingcmaioa.message.service.WechatUserService;
import com.kingcmaioa.permission.entity.SocialsUserEntity;
import com.kingcmaioa.permission.service.SocialsUserService;
import com.kingcmaioa.util.wxutil.mp.WXGZHWebChatUtil;
import com.kingcmaioa.util.wxutil.mp.aes.WXBizMsgCrypt;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

/**
 * 发送消息模型
 */
@Tag(name = "微信公众号事件接收", description = "WechatOpen")
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/message/WechatOpen")
@Slf4j
public class WxGZHFunctionController {
    
    private static final String ERR_MSG = "微信公众号未绑定系统账号，请登录小程序绑定";
    
    private static final String UNIONID = "unionid";
    
    private final AccountService accountService;
    
    private final SocialsUserService socialsUserService;
    
    private final WechatUserService wechatUserService;
    
    private final IntgSupplierService intgSupplierService;
    
    /**
     * 服务器基本配置链接微信公众号验证
     *
     * @param request  请求对象
     * @param response 响应对象
     */
    @Operation(summary = "服务器基本配置链接微信公众号验证")
    @Parameter(name = "enCode", description = "微信公众号账号配置编码", required = true)
    @GetMapping("/token/{enCode}")
    public String token(@PathVariable("enCode") String enCode, HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        //获取微信公众号账号配置
        AccountEntity accountEntity = accountService.getInfoByEnCode(enCode, "7");
        if (ObjectUtil.isEmpty(accountEntity)) {
            log.warn("微信公众号验签失败：未找到账号配置 enCode={}", enCode);
            logWxOfficialConfiguration();
            return "";
        }
        //微信公众号服务器配置token（勿对 echostr 做 XSS 过滤，否则微信验签回显会被清空）
        String wxToken = StringUtils.trimToEmpty(accountEntity.getToken());
        String signature = request.getParameter("signature");
        String echostr = request.getParameter("echostr");
        String timestamp = request.getParameter("timestamp");
        String nonce = request.getParameter("nonce");
        
        String sortStr = WXGZHWebChatUtil.sort(wxToken, timestamp, nonce);
        String mySinStr = WXGZHWebChatUtil.shal(sortStr);
        if (StringUtils.isNotBlank(signature) && mySinStr.equals(signature)) {
            return echostr == null ? "" : echostr;
        } else {
            log.info("微信公众号链接失败 enCode={} signatureMatch=false", enCode);
            return "";
        }
    }
    
    private void logWxOfficialConfiguration() {
        log.info("未找到与编码相对应的微信公众号配置");
    }
    
    private void logWxOfficialToken() {
        log.error("微信公众号token错误，请查看配置");
    }
    
    /**
     * 微信公众号事件请求
     *
     * @param request  请求对象
     * @param response 响应对象
     */
    @Operation(summary = "微信公众号事件请求")
    @PostMapping("/token/{enCode}")
    public String tokenPost(@PathVariable("enCode") String enCode, HttpServletRequest request,
            HttpServletResponse response) throws Exception {
        log.info("微信公众号请求事件");
        //获取微信公众号账号配置
        AccountEntity accountEntity = accountService.getInfoByEnCode(enCode, "7");
        if (ObjectUtil.isEmpty(accountEntity)) {
            log.warn("微信公众号事件失败：未找到账号配置 enCode={}", enCode);
            logWxOfficialConfiguration();
            return "";
        }
        IntgSupplierInfoVo info = intgSupplierService.getInfo(accountEntity.getSupplierId());
        if (ObjectUtil.isEmpty(info) || StringUtils.isBlank(info.getSecretId())) {
            log.warn("微信公众号事件失败：供应商 AppId 为空 enCode={}", enCode);
            logWxOfficialConfiguration();
            return "";
        }
        //微信公众号服务器配置token
        String wxToken = StringUtils.trimToEmpty(accountEntity.getToken());
        //微信公众号服务器配置EncodingAesKey
        String encodingAesKey = accountEntity.getAesKey();
        //微信公众号AppId（与发送侧 gzhId 查询一致）
        String wxAppId = info.getSecretId();
        
        // 获取系统配置
        String msgSignature = request.getParameter("msg_signature");
        String encryptType = request.getParameter("encrypt_type");
        String signature = request.getParameter("signature");
        String timestamp = request.getParameter("timestamp");
        String nonce = request.getParameter("nonce");
        
        String sortStr = WXGZHWebChatUtil.sort(wxToken, timestamp, nonce);
        String mySinStr = WXGZHWebChatUtil.shal(sortStr);
        //验签
        if (StringUtils.isNotBlank(signature) && mySinStr.equals(signature)) {
            //事件信息
            Map<String, Object> map = WXGZHWebChatUtil.parseXml(request);
            //事件信息
            String event = String.valueOf(map.get("Event"));
            String openid = String.valueOf(map.get("FromUserName"));
            if ("aes".equals(encryptType)) {
                WXBizMsgCrypt pc = new WXBizMsgCrypt(wxToken, encodingAesKey, wxAppId);
                String encrypt = String.valueOf(map.get("Encrypt"));
                String format = "<xml><ToUserName><![CDATA[toUser]]></ToUserName><Encrypt><![CDATA[%1$s]]></Encrypt"
                        + "></xml>";
                String fromXML = String.format(format, encrypt);
                // 获取解密后消息明文
                String result = pc.decryptMsg(msgSignature, timestamp, nonce, fromXML);
                
                Map<String, Object> resultMap = WXGZHWebChatUtil.xmlToMap(result);
                // 获取解密后事件信息
                event = String.valueOf(resultMap.get("Event"));
                openid = String.valueOf(resultMap.get("FromUserName"));
            }
            
            String appId = info.getSecretId();
            String appsecret = info.getSecretKey();
            String token = WXGZHWebChatUtil.getAccessToken(appId, appsecret);
            if ("subscribe".equals(event)) {
                //用户关注事件；gzhId 统一存 AppId，与 sendWXGzhChat 查询一致
                if (StringUtils.isNotBlank(token)) {
                    return webUserHandle(token, openid, appId, 1);
                } else {
                    logWxOfficialToken();
                    return "";
                }
            } else if ("unsubscribe".equals(event)) {
                //用户取消关注事件
                if (StringUtils.isNotBlank(token)) {
                    return webUserHandle(token, openid, appId, 0);
                } else {
                    logWxOfficialToken();
                    return "";
                }
            } else {
                return "";
            }
        } else {
            log.info("微信公众号事件请求失败");
            return "";
        }
    }
    
    /**
     * 关注/取消关注时绑定系统用户与公众号 openId。
     *
     * @param gzhId 供应商 AppId（与 SentMessageUtil.sendWXGzhChat 查询键一致）
     */
    private String webUserHandle(String token, String openid, String gzhId, int targetCloseMark) {
        JSONObject rstObj = WXGZHWebChatUtil.getUsetInfo(token, openid);
        if (!rstObj.containsKey(UNIONID)) {
            log.info(ERR_MSG);
            return "";
        }
        
        String unionid = rstObj.getString(UNIONID);
        SocialsUserEntity socialsUserEntity = socialsUserService.getInfoBySocialId(unionid, "wechat_open");
        if (socialsUserEntity == null) {
            log.info(ERR_MSG);
            return "";
        }
        
        wechatUserService.bindOrUpdate(socialsUserEntity.getUserId(), gzhId, openid, targetCloseMark);
        return "";
    }
}
