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
package com.kingcmaioa.constant;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

public class GlobalConst {
    
    /**
     * 网关、Feign转发后携带原有HOST(网关或者FEIGN转发后HOST不准确)
     */
    public static final String HEADER_HOST = "MY_HOST";
    
    /**
     * 默认租户字段值
     */
    public static final String DEFAULT_TENANT_VALUE = "0";
    
    public static final Charset DEFAULT_CHARSET = StandardCharsets.UTF_8;
    
    public static final String DEFAULT_CHARSET_STR = DEFAULT_CHARSET.name();
    
    /**
     * 默认语种
     */
    public static final String DEFAULT_LANGUAGE = "zh-CN";
    
    /**
     * 扫包路径 多个使用封号分割
     */
    public static final String PROJECT_SCAN_PACKAGES = "com.kingcmaioa";
    
    /**
     * 逻辑删除 未删除数据默认值
     */
    public static final Integer LOGIC_NO_DELETE_VALUE = null;
    
    /**
     * 逻辑删除 已删除数据默认值
     */
    public static final Integer LOGIC_DELETE_VALUE = 1;
    
    private GlobalConst() {
    }
    
}
