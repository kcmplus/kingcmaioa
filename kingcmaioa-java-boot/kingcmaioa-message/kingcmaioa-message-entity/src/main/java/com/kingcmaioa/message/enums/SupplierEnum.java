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
package com.kingcmaioa.message.enums;

import com.google.common.collect.ImmutableList;

import java.util.Collections;
import java.util.List;

public enum SupplierEnum {
    
    SMS("3", ImmutableList.of("TencentCloud", "AlibabaCloud")),
    
    EMAIL("2", ImmutableList.of("TencentCloud", "AlibabaCloud")),
    
    SYS("1", Collections.emptyList()),
    
    DING("4", ImmutableList.of("DingTalk")),
    
    LARK("8", ImmutableList.of("Feishu")),
    WEB_HOOK("6", ImmutableList.of("TencentCloud", "AlibabaCloud", "FeiShu")),
    //公众号
    WECHAT("7", ImmutableList.of("WeMP")),
    //企微
    QY("5", ImmutableList.of("WeWork"));
    
    /**
     * 为防止与系统后续更新的功能的消息类型code冲突，客户自定义添加的消息类型code请以ZDY开头。例如：ZDY1
     */
    
    private final String code;
    
    private final List<String> categoryList;
    
    SupplierEnum(String code, List<String> categoryList) {
        this.code = code;
        this.categoryList = categoryList;
    }
    
    /**
     * 根据状态code获取枚举值
     */
    public static SupplierEnum getByCode(String code) {
        for (SupplierEnum status : SupplierEnum.values()) {
            if (status.getCode().equals(code)) {
                return status;
            }
        }
        return null;
    }
    
    public String getCode() {
        return code;
    }
    
    public List<String> getCategoryList() {
        return categoryList;
    }
}
