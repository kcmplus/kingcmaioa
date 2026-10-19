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
package com.kingcmaioa.yozo.client;

import com.kingcmaioa.yozo.constants.EnumResultCode;
import com.kingcmaioa.yozo.utils.DefaultResult;
import com.kingcmaioa.yozo.utils.IResult;

import java.util.Map;

public class UaaAppConfigClient {
    
    public static final String APPID = "appId";
    
    public UaaAppConfigClient() {
        throw new UnsupportedOperationException("未实现，请等待版本发布。");
    }
    
    public IResult<String> generateSign(String appId, String secret, Map<String, String[]> params) {
        UaaAppAuthenticator authenticator = new UaaAppAuthenticator("sign", null, APPID);
        
        try {
            String[] appIds = params.get(APPID);
            if (appIds == null || appIds.length != 1 || appIds[0] == null || appIds[0].isEmpty()) {
                params.put(APPID, new String[] {appId});
            }
            
            String sign = authenticator.generateSign(secret, params);
            return DefaultResult.successResult(sign);
        } catch (Exception exception) {
            return DefaultResult.failResult(EnumResultCode.E_GENERATE_SIGN_FAIL.getInfo());
        }
    }
}
