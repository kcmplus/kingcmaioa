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
package com.kingcmaioa.yozo.constants;

public enum EnumResultCode {
    E_SUCCESS(0, "操作成功"),
    E_GENERATE_SIGN_FAIL(1000, "获取签名失败");
    
    private final Integer value;
    
    private final String info;
    
    EnumResultCode(Integer value, String info) {
        this.value = value;
        this.info = info;
    }
    
    public static EnumResultCode getEnum(Integer value) {
        EnumResultCode[] var1 = values();
        
        for (EnumResultCode code : var1) {
            if (code.getValue().equals(value)) {
                return code;
            }
        }
        
        return null;
    }
    
    public Integer getValue() {
        return this.value;
    }
    
    public String getInfo() {
        return this.info;
    }
}
