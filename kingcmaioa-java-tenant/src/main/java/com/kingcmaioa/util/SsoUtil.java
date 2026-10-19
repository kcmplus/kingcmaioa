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
package com.kingcmaioa.util;

import cn.hutool.http.HttpRequest;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.Base64;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/**
 * 流程设计
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.4.2
 * @copyright 高玥贸易有限公司
 * @date 2024/8/8 19:01:02
 */
@Component
public class SsoUtil {
    @Value("${spring.sso.enabled:false}")
    private boolean enabled;

    @Value("${spring.sso.url:}")
    private String maxkeyUrl;

    @Value("${spring.sso.appId:}")
    private String appId;

    @Value("${spring.sso.secret:}")
    private String secret;

    public static final String BASIC = "Basic ";

    public static final String INST_SYNCHRO_URI = "/api/idm/inst/synchro";

    /**
     * first UpperCase
     */
    public static final String HEADER_Authorization = "Authorization";


    /**
     * first UpperCase
     */
    public static final String RES_CODE = "code";
    /**
     * first UpperCase
     */
    public static final String SUCCESS = "0";

    /**
     * 调用租户初始化接口
     *
     * @param
     * @return
     * @copyright 高玥贸易有限公司
     * @date 2024/8/8
     */
    public boolean createdMaxkey(String tenantId) {
        Map<String, String> headers = new HashMap<>();
        headers.put(HEADER_Authorization, createBasic());
        try {

            String object = this.sendHttpHeaderGet(maxkeyUrl + INST_SYNCHRO_URI + "?tenantId=" + tenantId, headers);
            System.out.println(object);
            if (StringUtil.isNotEmpty(object)) {
                Map<String, Object> result = JsonUtil.stringToMap(object);
                if (result.get(RES_CODE) == null) {
                    return false;
                }
                String code = result.get(RES_CODE).toString();
                if (SUCCESS.equals(code)) {
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    private String createBasic() {
        String authUserPass = appId + ":" + secret;
        String encodedAuthUserPass = new String(Base64.getEncoder().encode(authUserPass.getBytes()));
        return SsoUtil.BASIC + encodedAuthUserPass;
    }

    private String sendHttpHeaderGet(String httpUrl, Map<String, String> headers) {
        HttpRequest request = HttpRequest.get(httpUrl)
                .timeout(210000);
        Iterator var3 = headers.entrySet().iterator();
        while (var3.hasNext()) {
            Map.Entry<String, String> entry = (Map.Entry) var3.next();
            String key = ((String) entry.getKey()).toString();
            String value = ((String) entry.getValue()).toString();
            request.header(key, value);
        }
        return request.execute().body();
    }

    public boolean isEnabled() {
        return enabled;
    }
}
