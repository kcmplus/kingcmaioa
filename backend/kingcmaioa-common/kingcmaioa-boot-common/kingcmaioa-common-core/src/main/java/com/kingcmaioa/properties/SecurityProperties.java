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
package com.kingcmaioa.properties;

import com.kingcmaioa.util.Md5Util;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public class SecurityProperties {
    
    public static final String PREFIX = "security";
    
    private static SecurityProperties instance;
    
    /**
     * AES, DES 公钥 长度 16/24/32
     *
     * @return
     */
    private String securityKey = "";
    
    /**
     * 开启数据传输加密
     */
    private boolean enableRestEncrypt;
    
    /**
     * 是否开启接口鉴权
     */
    private boolean enablePreAuth;
    
    /**
     * 是否验证请求是否来自内部
     */
    private boolean enableInnerAuth;
    
    /**
     * 忽略XSS过滤路径
     */
    private List<String> ignoreXssUrl = new ArrayList<>();
    
    public SecurityProperties() {
        initIgnoreXssUrl();
    }
    
    public static SecurityProperties getInstance() {
        return instance;
    }
    
    public static void setInstance(SecurityProperties instance) {
        SecurityProperties.instance = instance;
    }
    
    public List<String> getIgnoreXssUrl() {
        return new ArrayList<>(ignoreXssUrl);
    }
    
    public void setIgnoreXssUrl(List<String> ignoreXssUrl) {
        initIgnoreXssUrl();
        this.ignoreXssUrl.addAll(ignoreXssUrl);
    }
    
    private void initIgnoreXssUrl() {
        ignoreXssUrl.clear();
        //添加默认URL
    }
    
    public void setSecurityKey(String securityKey) {
        this.securityKey = Md5Util.getStringMd5(securityKey);
    }
}
