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
package com.kingcmaioa.granter;

import cn.dev33.satoken.context.SaHolder;
import cn.dev33.satoken.context.model.SaRequest;
import cn.dev33.satoken.stp.StpUtil;
import cn.dev33.satoken.util.SaFoxUtil;
import cn.hutool.core.collection.CollUtil;
import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import jakarta.servlet.http.HttpServletResponse;
import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.base.UserInfo;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.consts.AuthConsts;
import com.kingcmaioa.consts.LoginTicketStatus;
import com.kingcmaioa.exception.LoginException;
import com.kingcmaioa.model.BaseSystemInfo;
import com.kingcmaioa.model.LoginTicketModel;
import com.kingcmaioa.model.LoginVO;
import com.kingcmaioa.model.SocialUnbindModel;
import com.kingcmaioa.permission.controller.SocialsUserController;
import com.kingcmaioa.permission.model.socails.SocialsUserInfo;
import com.kingcmaioa.util.ServletUtil;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.TicketUtil;
import com.kingcmaioa.util.UserProvider;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.io.PrintWriter;
import java.util.Map;
import java.util.Objects;

import static com.kingcmaioa.granter.SocialsTokenGranter.GRANT_TYPE;

@Slf4j
@Component(GRANT_TYPE)
public class SocialsTokenGranter extends AbstractTokenGranter {
    
    public static final String GRANT_TYPE = "socials";
    
    public static final Integer ORDER = 5;
    
    private static final String URL_LOGIN = "/Login/socials/**";
    
    private SocialsUserController socialsUserApi;
    
    public SocialsTokenGranter() {
        super(URL_LOGIN);
    }
    
    @Autowired
    public void setSocialsUserApi(SocialsUserController socialsUserApi) {
        this.socialsUserApi = socialsUserApi;
    }
    
    @Override
    protected String getGrantType() {
        return GRANT_TYPE;
    }
    
    @Override
    public ActionResult granter(Map<String, String> map) throws LoginException {
        SaRequest req = SaHolder.getRequest();
        String code = req.getParam("code");
        String state = req.getParam("state");
        String source = req.getParam("source");
        String uuid = req.getParam("uuid");
        if (StringUtil.isEmpty(code)) {
            code = req.getParam("authCode") != null ? req.getParam("authCode") : req.getParam("auth_code");
        }
        //是否是微信qq唤醒或者小程序登录
        if (StringUtil.isNotEmpty(uuid)) {
            try {
                return loginByCode(source, code, null, uuid, null);
            } catch (Exception e) {
                //更新登录结果
                outError(e.getMessage());
            }
        }
        
        //租户列表登陆标识
        boolean tenantLogin = "true".equalsIgnoreCase(req.getParam("tenantLogin"));
        if (tenantLogin) {
            //租户多绑定选择登录
            if (configValueUtil.isMultiTenancy()) {
                LoginVO loginVO = tenantLogin(req);
                return ActionResult.success(MsgCode.OA015.get(), loginVO);
            }
        } else if (StringUtil.isEmpty(req.getParam(AuthConsts.PARAMS_KINGCMAIOA_TICKET))) {
            //个人中心绑定
            if (SaFoxUtil.isNotEmpty(code)) {
                socialsBinding(req, code, state, source);
            }
        } else {
            //票据登陆
            if (!isValidKingcmaioaTicket()) {
                outError(MsgCode.OA016.get());
                return null;
            }
            //接受CODE 进行登录
            if (SaFoxUtil.isNotEmpty(code)) {
                try {
                    String socialName = req.getParam("socialName");
                    ActionResult<Object> actionResult = loginByCode(source, code, state, null, socialName);
                    if (400 == actionResult.getCode() || "wechat_applets".equals(req.getParam("source"))) {
                        return actionResult;
                    }
                    return null;
                } catch (Exception e) {
                    //更新登录结果
                    outError(e.getMessage());
                }
                return null;
            }
        }
        return null;
    }
    
    /**
     * 租户列表登录
     *
     * @copyright 高玥贸易有限公司
     * @date 2024/9/21
     */
    private LoginVO tenantLogin(SaRequest req) throws LoginException {
        String ticket = getKingcmaioaTicket();
        if (StringUtil.isEmpty(ticket)) {
            throw new LoginException(MsgCode.OA016.get());
        }
        LoginTicketModel loginTicketModel = TicketUtil.parseTicket(ticket);
        if (loginTicketModel == null) {
            throw new LoginException(MsgCode.OA016.get());
        }
        TicketUtil.deleteTicket(ticket);
        JSONArray tenantArr = JSON.parseArray(loginTicketModel.getValue());
        String id = req.getParam("id");
        JSONObject tenantInfo = null;
        for (int i = 0; i < tenantArr.size(); i++) {
            JSONObject o = tenantArr.getJSONObject(i);
            if (Objects.equals(id, o.getString("id"))) {
                tenantInfo = o;
                break;
            }
        }
        if (tenantInfo != null) {
            String userId = tenantInfo.getString("userId");
            String account = tenantInfo.getString("account");
            String tenantId = tenantInfo.getString("tenantId");
            UserInfo userInfo = UserProvider.getLocalLoginUser();
            userInfo.setUserId(userId);
            userInfo.setTenantId(tenantId);
            if (Objects.equals(configValueUtil.getMultiTenancyVersion(), 1)) {
                userInfo.setUserAccount(tenantId + "@" + account);
            } else {
                userInfo.setUserAccount(account + "@" + tenantId);
            }
            //切换租户
            switchTenant(userInfo);
            //获取系统配置
            BaseSystemInfo baseSystemInfo = getSysconfig(userInfo);
            //登录账号
            super.loginAccount(userInfo, baseSystemInfo);
            //返回登录信息
            return getLoginVo(userInfo);
        }
        throw new LoginException(MsgCode.OA016.get());
    }
    
    /**
     * 第三方绑定
     */
    private void socialsBinding(SaRequest req, String code, String state, String source) {
        String userId = req.getParam("userId");
        String tenantId = req.getParam("tenantId");
        try {
            HttpServletResponse response = ServletUtil.getResponse();
            response.setCharacterEncoding("utf-8");
            response.setHeader("content-type", "text/html;charset=utf-8");
            PrintWriter out = response.getWriter();
            JSONObject binding = socialsUserApi.binding(source, userId, tenantId, code, state);
            out.print("<script>\n" + "window.opener.postMessage('" + binding.toJSONString() + "', '*');\n"
                    + "window.open('','_self','');\n" + "window.close();\n" + "</script>");
        } catch (Exception e) {
            log.error("socialsBinding", e);
        }
    }
    
    @Override
    public int getOrder() {
        return ORDER;
    }
    
    protected void outError(String message) {
        updateTicketError(message);
    }
    
    @Override
    protected String getUserDetailKey() {
        return AuthConsts.USERDETAIL_USER_ID;
    }
    
    protected LoginTicketModel getTicketUnbind(String socialType, String socialUnionid, String socialName) {
        LoginTicketModel loginTicketModel = null;
        SocialUnbindModel obj = new SocialUnbindModel(socialType, socialUnionid, socialName);
        String ticket = this.getKingcmaioaTicket();
        if (!ticket.isEmpty()) {
            loginTicketModel = (new LoginTicketModel()).setStatus(LoginTicketStatus.UN_BIND.getStatus())
                    .setValue(JSON.toJSONString(obj));
        }
        return loginTicketModel;
    }
    
    protected LoginTicketModel getTicketMultitenancy(JSONArray jsonArray) {
        LoginTicketModel loginTicketModel = null;
        String ticket = this.getKingcmaioaTicket();
        if (!ticket.isEmpty()) {
            loginTicketModel = (new LoginTicketModel()).setStatus(LoginTicketStatus.MULTITENANCY.getStatus())
                    .setValue(jsonArray.toJSONString());
        }
        return loginTicketModel;
    }
    
    protected LoginTicketModel getTicketSuccessReturn(UserInfo userInfo) {
        LoginTicketModel loginTicketModel = null;
        String ticket = getKingcmaioaTicket();
        if (!ticket.isEmpty()) {
            loginTicketModel = new LoginTicketModel().setStatus(LoginTicketStatus.SUCCESS.getStatus())
                    .setValue(StpUtil.getTokenValueNotCut())
                    .setTheme(userInfo.getTheme());
            TicketUtil.updateTicket(ticket, loginTicketModel, null);
        }
        return loginTicketModel;
    }
    
    protected LoginTicketModel updateTicket(LoginTicketModel loginTicketModel) {
        String ticket = getKingcmaioaTicket();
        if (!ticket.isEmpty()) {
            boolean needClose = false;
            String userAgent = ServletUtil.getUserAgent();
            if (userAgent.contains("wxwork")) {
                needClose = true;
            }
            if (needClose) {
                // 浏览器中扫码， 选择客户端打开， 需要把客户端打开的页面关闭
                try {
                    HttpServletResponse response = ServletUtil.getResponse();
                    PrintWriter out = response.getWriter();
                    response.setCharacterEncoding("utf-8");
                    response.setHeader("content-type", "text/html;charset=utf-8");
                    out.print("<script>\n" + "window.close();\n" + "</script>");
                } catch (Exception e) {
                    log.error(e.getMessage(), e);
                }
            }
            TicketUtil.updateTicket(ticket, loginTicketModel, null);
        }
        return loginTicketModel;
    }
    
    protected LoginVO getLoginVo(UserInfo userInfo) {
        LoginVO loginVO = new LoginVO();
        loginVO.setTheme(userInfo.getTheme());
        loginVO.setToken(userInfo.getToken());
        return loginVO;
    }
    
    /**
     * 小程序登录微信授权 app微信，qq唤醒
     *
     */
    protected ActionResult<Object> loginByCode(String source, String code, String state, String uuid, String socialName)
            throws LoginException {
        log.debug("Auth2 Code: {}", code);
        SocialsUserInfo socialsUserInfo = null;
        if (StringUtil.isNotEmpty(code)) {
            socialsUserInfo = socialsUserApi.getSocialsUserInfo(source, code, state);
        } else if (StringUtil.isNotEmpty(uuid)) {
            socialsUserInfo = socialsUserApi.getUserInfo(source, uuid, state);
            if (StringUtil.isEmpty(socialsUserInfo.getSocialName()) && StringUtil.isNotEmpty(socialName)) {
                socialsUserInfo.setSocialName(socialName);
            }
        }
        if (configValueUtil.isMultiTenancy()) {
            if (socialsUserInfo == null || CollUtil.isEmpty(socialsUserInfo.getTenantUserInfo())) {
                //第三方未绑定账号!
                LoginTicketModel ticketModel = getTicketUnbind(source, socialsUserInfo.getSocialUnionid(),
                        socialsUserInfo.getSocialName());
                updateTicket(ticketModel);
                return ActionResult.fail(MsgCode.OA017.get());
            }
            if (socialsUserInfo.getTenantUserInfo().size() == 1) {
                UserInfo userInfo = socialsUserInfo.getUserInfo();
                if (Objects.equals(configValueUtil.getMultiTenancyVersion(), 2)) {
                    String[] split = userInfo.getUserAccount().split("@");
                    userInfo.setUserAccount(split[1] + "@" + split[0]);
                }
                //切换租户
                switchTenant(userInfo);
                //获取系统配置
                BaseSystemInfo baseSystemInfo = getSysconfig(userInfo);
                //登录账号
                super.loginAccount(userInfo, baseSystemInfo);
                //返回登录信息
                LoginTicketModel loginTicketModel = getTicketSuccessReturn(userInfo);
                updateTicket(loginTicketModel);
                return ActionResult.success();
            } else {
                JSONArray tenantUserInfo = socialsUserInfo.getTenantUserInfo();
                for (int i = 0; i < tenantUserInfo.size(); i++) {
                    JSONObject o = tenantUserInfo.getJSONObject(i);
                    o.remove("socialId");
                    o.remove("socialType");
                }
                LoginTicketModel loginTicketModel = getTicketMultitenancy(tenantUserInfo);
                updateTicket(loginTicketModel);
                return ActionResult.success(loginTicketModel);
            }
        } else {
            if (socialsUserInfo == null || socialsUserInfo.getUserInfo() == null) {
                LoginTicketModel ticketModel = getTicketUnbind(source, socialsUserInfo.getSocialUnionid(),
                        socialsUserInfo.getSocialName());
                updateTicket(ticketModel);
                return ActionResult.fail(MsgCode.OA017.get());
            }
            UserInfo userInfo = socialsUserInfo.getUserInfo();
            //切换租户
            switchTenant(userInfo);
            //获取系统配置
            BaseSystemInfo baseSystemInfo = getSysconfig(userInfo);
            //登录账号
            super.loginAccount(userInfo, baseSystemInfo);
            LoginTicketModel loginTicketModel = getTicketSuccessReturn(userInfo);
            updateTicket(loginTicketModel);
            return ActionResult.success();
        }
    }
}
