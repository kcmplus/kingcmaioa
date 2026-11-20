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
package com.kingcmaioa.database.util;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.http.HttpRequest;
import cn.hutool.http.HttpResponse;
import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import com.alibaba.fastjson2.TypeReference;
import com.kingcmaioa.base.UserInfo;
import com.kingcmaioa.config.ConfigValueUtil;
import com.kingcmaioa.constant.KeyConst;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.consts.AuthConsts;
import com.kingcmaioa.database.model.entity.DbLinkEntity;
import com.kingcmaioa.exception.LoginException;
import com.kingcmaioa.exception.TenantInvalidException;
import com.kingcmaioa.model.login.JoinCompanyVo;
import com.kingcmaioa.model.login.LoginSaasVo;
import com.kingcmaioa.model.login.TenantInfo;
import com.kingcmaioa.model.tenant.TenantAuthorizeModel;
import com.kingcmaioa.model.tenant.TenantLinkModel;
import com.kingcmaioa.model.tenant.TenantVO;
import com.kingcmaioa.util.DateUtil;
import com.kingcmaioa.util.DesUtil;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.RSAUtil;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.TenantHolder;
import com.kingcmaioa.util.UserProvider;
import com.kingcmaioa.util.context.SpringContext;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

@Slf4j
@Component
public class LoginSaasUtil {
    
    private static final String GET = "GET";
    
    private static final String POST = "POST";
    
    private static final ConfigValueUtil CONFIG_VALUE_UTIL = SpringContext.getBean(ConfigValueUtil.class);
    
    private LoginSaasUtil() {
    }
    
    //通用请求
    public static JSONObject exeHttpRequest(String url, String method, Map<String, String> headers, String body) {
        HttpResponse execute = null;
        try {
            HttpRequest request;
            if (GET.equalsIgnoreCase(method)) {
                request = HttpRequest.get(url);
            } else if (POST.equalsIgnoreCase(method)) {
                request = HttpRequest.post(url);
                if (StringUtil.isNotEmpty(body)) {
                    request.body(body);
                }
            } else {
                throw new IllegalArgumentException("不支持的HTTP方法: " + method);
            }
            
            if (headers != null && !headers.isEmpty()) {
                request.addHeaders(headers);
            }
            
            execute = request.execute();
            JSONObject object = JSON.parseObject(execute.body());
            
            if (object == null || "500".equals(object.get("code").toString())) {
                throw new LoginException(MsgCode.LOG105.get());
            }
            if ("400".equals(object.getString("code")) && StringUtil.isNotEmpty(object.getString("msg"))) {
                throw new LoginException(object.getString("msg"));
            }
            if ("200".equals(object.getString("code"))) {
                return object;
            }
        } catch (LoginException e) {
            throw new LoginException(e.getMessage());
        } catch (Exception e) {
            log.error("租户接口请求失败：{}", e.getMessage());
            throw new LoginException("租户接口请求失败");
        } finally {
            if (execute != null) {
                execute.close();
            }
        }
        throw new LoginException(MsgCode.LOG105.get());
    }
    
    /**
     * 获取加密请求头
     *
     * @return
     */
    public static Map<String, String> getAesHeader(boolean isAes) {
        Map<String, String> headers = new HashMap<>(2, 1);
        try {
            String kingcmaioaTenant;
            if (isAes) {
                kingcmaioaTenant = DesUtil.aesOrDecode(
                        CONFIG_VALUE_UTIL.getMultiTenancyAppCode() + "|" + DateUtil.getNowDate().getTime(), true, true);
            } else {
                TenantVO vo = TenantHolder.getLocalTenantCache();
                kingcmaioaTenant = RSAUtil.getEncrypt(vo.getAppId() + "|" + DateUtil.getNowDate().getTime(),
                        vo.getPublicKey());
                headers.put(AuthConsts.KINGCMAIOA_APPID, vo.getAppTenantRelationId());
            }
            headers.put(AuthConsts.KINGCMAIOA_TENANT, kingcmaioaTenant);
        } catch (Exception e) {
            e.printStackTrace();
            log.error("租户请求加密失败：{}", e.getMessage());
        }
        return headers;
    }
    
    //**********************以下AES加密接口**********************包含：获取租户信息，验证码，租户申请
    
    /**
     * 获取租户信息
     *
     * @param tenantCode
     * @return
     * @throws LoginException
     */
    public static TenantVO getRemoteTenantInfoNew(String tenantCode) throws LoginException {
        if (StringUtil.isEmpty(CONFIG_VALUE_UTIL.getMultiTenancyAppCode())) {
            throw new LoginException("多租户主应用编码未设置");
        }
        String url = CONFIG_VALUE_UTIL.getMultiTenancyUrl() + tenantCode + "?appCode="
                + CONFIG_VALUE_UTIL.getMultiTenancyAppCode();
        JSONObject object = exeHttpRequest(url, GET, getAesHeader(true), null);
        JSONObject resulList = object.getJSONObject("data");
        // 租户库名
        TenantVO vo;
        if (resulList.containsKey(KeyConst.DB_NAMES)) {
            vo = JsonUtil.getJsonToBean(resulList.getJSONObject(KeyConst.DB_NAMES), TenantVO.class);
            if (vo.getDbName() == null) {
                vo.setDbName((String) resulList.getJSONObject(KeyConst.DB_NAMES).get("java"));
            }
            vo.setWl_qrcode(resulList.getObject("wl_qrcode", new TypeReference<Map<String, String>>() {
            }));
        } else {
            vo = new TenantVO();
            vo.setDbName(resulList.getString("java"));
        }
        if (Objects.equals(vo.getType(), TenantVO.REMOTE) && CollectionUtils.isNotEmpty(vo.getLinkList())) {
            //取主库库名作为租户库名
            TenantLinkModel masterLinkModel = vo.getLinkList().get(0);
            masterLinkModel.setConfigType(0);
            DbLinkEntity masterLinkEntity = BeanUtil.copyProperties(masterLinkModel, DbLinkEntity.class);
            masterLinkEntity.setDbName(masterLinkModel.getServiceName());
            vo.setDbName(masterLinkEntity.getTenantDbName());
        } else {
            if (StringUtil.isEmpty(vo.getDbName())) {
                throw new TenantInvalidException().setLogMsg(MsgCode.LOG118.get());
            }
        }
        vo.setEnCode(tenantCode);
        TenantDataSourceUtil.setCacheTenantInfo(tenantCode, vo);
        
        //权限-菜单编码(urlAddress)黑名单（新版租户只有一个列表就是编码，用于统一存储编码和url）
        TenantAuthorizeModel tenantAuthorizeModel = new TenantAuthorizeModel();
        if (resulList.get("moduleEncodeList") != null) {
            List<String> ids = JsonUtil.getJsonToList(resulList.get("moduleEncodeList"), String.class);
            tenantAuthorizeModel.setModuleIdList(ids);
            tenantAuthorizeModel.setUrlAddressList(ids);
        }
        
        TenantDataSourceUtil.setCacheModuleAuthorize(tenantCode, tenantAuthorizeModel);
        return vo;
    }
    
    /**
     * 获取验证码
     *
     * @param mobile
     * @return
     */
    public static String mobileCode(String mobile) {
        String url = CONFIG_VALUE_UTIL.getMultiTenancyUrl() + "mobileCode?mobile=" + mobile;
        JSONObject object = exeHttpRequest(url, GET, getAesHeader(true), null);
        return object.getString("data");
    }
    
    /**
     * 外部申请
     *
     * @return
     */
    public static void saasApply(String body) {
        String url = CONFIG_VALUE_UTIL.getMultiTenancyUrl() + "apply";
        exeHttpRequest(url, POST, getAesHeader(true), body);
    }
    
    //**********************以下RSA加密接口**********************租户列表，企业信息，加入企业，退出企业
    
    /**
     * 获取多租户列表
     *
     * @return
     */
    public static List<LoginSaasVo> getSaasList() {
        UserInfo userInfo = UserProvider.getUser();
        String account = userInfo.getUserAccount();
        String url = CONFIG_VALUE_UTIL.getMultiTenancyUrl() + "list?account=" + account + "&tenantCode="
                + userInfo.getTenantId() + "&appCode=" + CONFIG_VALUE_UTIL.getMultiTenancyAppCode();
        JSONObject object = exeHttpRequest(url, GET, getAesHeader(false), null);
        JSONArray data = object.getJSONArray("data");
        if (data.isEmpty()) {
            return Collections.emptyList();
        }
        return data.toJavaList(LoginSaasVo.class);
    }
    
    /**
     * 获取应用信息
     *
     * @return
     */
    public static JoinCompanyVo getJoinCompanyVo(String id) {
        String url = CONFIG_VALUE_UTIL.getMultiTenancyUrl() + "joinCompany?id=" + id;
        JSONObject object = exeHttpRequest(url, GET, getAesHeader(false), null);
        JSONObject data = object.getJSONObject("data");
        return JsonUtil.getJsonToBean(data.toJSONString(), JoinCompanyVo.class);
    }
    
    /**
     * 获取租户信息
     *
     * @return
     */
    public static TenantInfo getTenantInfo() {
        UserInfo userInfo = UserProvider.getUser();
        String url =
                CONFIG_VALUE_UTIL.getMultiTenancyUrl() + "info?account=" + userInfo.getUserAccount() + "&tenantCode="
                        + userInfo.getTenantId() + "&appCode=" + CONFIG_VALUE_UTIL.getMultiTenancyAppCode();
        JSONObject object = exeHttpRequest(url, GET, getAesHeader(false), null);
        JSONObject data = object.getJSONObject("data");
        return JsonUtil.getJsonToBean(data.toJSONString(), TenantInfo.class);
    }
    
    /**
     * 加入企业
     *
     * @author KINGCMAIOA开发平台组
     * @version v6.0.0
     * @copyright 高玥贸易有限公司
     * @date 2025/9/22 17:34:40
     */
    public static boolean saasJoin(String bodyJosnString) {
        String url = CONFIG_VALUE_UTIL.getMultiTenancyUrl() + "join";
        JSONObject object = exeHttpRequest(url, POST, getAesHeader(false), bodyJosnString);
        return "200".equals(object.getString("code"));
    }
    
    /**
     * 退出企业
     *
     * @author KINGCMAIOA开发平台组
     * @version v6.0.0
     * @copyright 高玥贸易有限公司
     * @date 2025/9/22 17:34:40
     */
    public static boolean saasExit(String bodyJosnString) {
        String url = CONFIG_VALUE_UTIL.getMultiTenancyUrl() + "exit";
        JSONObject object = exeHttpRequest(url, POST, getAesHeader(false), bodyJosnString);
        return "200".equals(object.getString("code"));
    }
}
