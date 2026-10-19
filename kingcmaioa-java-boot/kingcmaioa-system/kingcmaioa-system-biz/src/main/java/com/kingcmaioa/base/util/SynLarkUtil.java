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
package com.kingcmaioa.base.util;

import com.alibaba.fastjson2.JSONObject;
import com.lark.oapi.Client;
import com.lark.oapi.core.request.RequestOptions;
import com.lark.oapi.core.response.RawResponse;
import com.lark.oapi.core.utils.Jsons;
import com.lark.oapi.service.auth.v3.model.InternalTenantAccessTokenReq;
import com.lark.oapi.service.auth.v3.model.InternalTenantAccessTokenReqBody;
import com.lark.oapi.service.auth.v3.model.InternalTenantAccessTokenResp;
import com.lark.oapi.service.contact.v3.model.CreateUserReq;
import com.lark.oapi.service.contact.v3.model.CreateUserResp;
import com.lark.oapi.service.contact.v3.model.PatchUserReq;
import com.lark.oapi.service.contact.v3.model.PatchUserResp;
import com.lark.oapi.service.contact.v3.model.User;

/**
 * 同步到飞书的接口
 *
 * @版本： V3.1.0
 * @版权： 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @作者： KINGCMAIOA开发平台组
 * @日期： 2026/3/21 16:11
 */
public class SynLarkUtil {
    
    public static final String ERROR = "error";
    
    public static final String ACCESS_TOKEN = "access_token";
    
    public static final String CONTENT = "获取飞书所有用户列表失败";
    
    /**
     * token 接口
     */
    public static final String TOKEN = "https://open.feishu.cn/open-apis/auth/v3/tenant_access_token/internal";
    
    public static final String GET_CODE = "https://accounts.feishu.cn/open-apis/authen/v1/authorize";
    
    public static final String DELETE_PATH =
            "/open-apis/directory/v1/departments/%s?department_id_type" + "=open_department_id";
    
    /**
     * 获取自建应用接口访问凭证
     */
    @SuppressWarnings("checkstyle:WhitespaceAfter")
    public static JSONObject getTenantAccessToken(String appId, String appSecret) throws Exception {
        JSONObject retMsg = new JSONObject();
        retMsg.put("code", true);
        Client client = Client.newBuilder(appId, appSecret).build();
        
        // 创建请求对象
        InternalTenantAccessTokenReq req = InternalTenantAccessTokenReq.newBuilder()
                .internalTenantAccessTokenReqBody(
                        InternalTenantAccessTokenReqBody.newBuilder().appId(appId).appSecret(appSecret).build())
                .build();
        
        // 发起请求
        InternalTenantAccessTokenResp resp = client.auth().v3().tenantAccessToken().internal(req);
        
        RawResponse rawResponse = resp.getRawResponse();
        byte[] body = rawResponse.getBody();
        retMsg.put("code", true);
        retMsg.put(ACCESS_TOKEN, resp.getData());
        
        // 业务数据处理
        System.out.println(Jsons.DEFAULT.toJson(resp.getData()));
        return retMsg;
    }
    
    public static JSONObject getUserAccessToken(String appId, String appSecret) throws Exception {
        JSONObject retMsg = new JSONObject();
        retMsg.put("code", true);
        Client client = Client.newBuilder(appId, appSecret).build();
        
        // 创建请求对象
        InternalTenantAccessTokenReq req = InternalTenantAccessTokenReq.newBuilder()
                .internalTenantAccessTokenReqBody(
                        InternalTenantAccessTokenReqBody.newBuilder().appId(appId).appSecret(appSecret).build())
                .build();
        
        // 发起请求
        InternalTenantAccessTokenResp resp = client.auth().v3().tenantAccessToken().internal(req);
        
        RawResponse rawResponse = resp.getRawResponse();
        byte[] body = rawResponse.getBody();
        retMsg.put("code", true);
        retMsg.put(ACCESS_TOKEN, resp.getData());
        
        // 业务数据处理
        System.out.println(Jsons.DEFAULT.toJson(resp.getData()));
        return retMsg;
    }
    
    public static JSONObject createUser(Client client, User user) throws Exception {
        JSONObject retMsg = new JSONObject();
        
        // 创建请求对象
        CreateUserReq req = CreateUserReq.newBuilder()
                .userIdType("open_id")
                .departmentIdType("open_department_id")
                .user(user)
                .build();
        
        // 发起请求
        CreateUserResp resp = client.contact().v3().user().create(req);
        if (resp.getCode() == 200) {
            retMsg.put("code", true);
            retMsg.put(CONTENT, resp.getData());
        } else {
            retMsg.put("code", false);
            retMsg.put(CONTENT, resp.getMsg());
            retMsg.put(ERROR, resp.getMsg());
        }
        return retMsg;
        
    }
    
    public static JSONObject updateUser(Client client, User user) throws Exception {
        JSONObject retMsg = new JSONObject();
        
        // 3. 构建更新请求
        PatchUserReq req = PatchUserReq.newBuilder().user(user).build();
        
        // 4. 发起请求
        PatchUserResp resp = client.contact().user().patch(req, RequestOptions.newBuilder().build());
        if (resp.getCode() == 0) {
            retMsg.put("code", true);
            retMsg.put(CONTENT, resp.getData());
        } else {
            retMsg.put("code", false);
            retMsg.put(CONTENT, resp.getMsg());
            retMsg.put(ERROR, resp.getMsg());
        }
        return retMsg;
        
    }
    
}
