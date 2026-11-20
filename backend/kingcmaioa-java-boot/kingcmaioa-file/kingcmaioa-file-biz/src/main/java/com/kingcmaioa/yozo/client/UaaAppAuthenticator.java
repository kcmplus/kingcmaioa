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

import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.yozo.utils.SecretSignatureUtils;

import java.io.UnsupportedEncodingException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;

public class UaaAppAuthenticator implements AppAuthenticator {
    
    public static final String OPEN_PARAM_PREFIX = "y_";
    
    public static final String OPEN_PARAM_APPID = "y_appid";
    
    public static final String OPEN_PARAM_SIGN = "y_SIGN";
    
    private String signParamName;
    
    private String paramNamePrefix;
    
    private String appidParamName;
    
    public UaaAppAuthenticator() {
    }
    
    public UaaAppAuthenticator(String signParamName, String paramNamePrefix, String appidParamName) {
        this.signParamName = signParamName;
        this.paramNamePrefix = paramNamePrefix;
        this.appidParamName = appidParamName;
    }
    
    public String getSignParamName() {
        return this.signParamName;
    }
    
    public void setSignParamName(String signParamName) {
        this.signParamName = signParamName;
    }
    
    public String getParamNamePrefix() {
        return this.paramNamePrefix;
    }
    
    public void setParamNamePrefix(String paramNamePrefix) {
        this.paramNamePrefix = paramNamePrefix;
    }
    
    public String getAppidParamName() {
        return this.appidParamName;
    }
    
    public void setAppidParamName(String appidParamName) {
        this.appidParamName = appidParamName;
    }
    
    @Override
    public String generateSign(String secret, Map<String, String[]> params)
            throws UnsupportedEncodingException, NoSuchAlgorithmException, InvalidKeyException {
        String fullParamStr = this.uniqSortParams(params);
        return SecretSignatureUtils.hmacSHA256(fullParamStr, secret);
    }
    
    private String uniqSortParams(Map<String, String[]> params) {
        boolean prefix = StringUtil.isNotEmpty(this.paramNamePrefix);
        params.remove(this.signParamName);
        String[] paramKeys = new String[params.size()];
        int idx = 0;
        Iterator<String> var5 = params.keySet().iterator();
        
        while (true) {
            String param;
            do {
                if (!var5.hasNext()) {
                    Arrays.sort(paramKeys, 0, idx);
                    StringBuilder builder = new StringBuilder();
                    int var7 = paramKeys.length;
                    
                    for (String key : paramKeys) {
                        String[] values = params.get(key);
                        if (values != null && values.length > 0) {
                            Arrays.sort(values);
                            
                            for (String val : values) {
                                builder.append(key).append("=").append(val);
                            }
                        } else {
                            builder.append(key).append("=");
                        }
                    }
                    
                    return builder.toString();
                }
                
                param = var5.next();
            } while (prefix && param.startsWith(this.paramNamePrefix));
            
            paramKeys[idx++] = param;
        }
    }
}
