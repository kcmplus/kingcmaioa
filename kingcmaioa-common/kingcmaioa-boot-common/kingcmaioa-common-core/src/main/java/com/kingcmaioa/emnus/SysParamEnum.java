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
package com.kingcmaioa.emnus;

/**
 * 当前系统参数枚举类
 *
 * @author KINGCMAIOA开发平台组
 * @version v6.0.0
 * @copyright 高玥贸易有限公司
 * @date 2025/3/5 10:34:36
 */
public enum SysParamEnum {
    
    USER("user", "当前用户", ""),
    ORG("org", "当前组织", ""),
    SUBORG("subOrg", "当前组织及子组织", "及子组织"),
    PROGENYORG("progenyOrg", "当前组织及子孙组织", "及子孙组织"),
    POS("pos", "当前岗位", ""),
    SUBPOS("subPos", "当前岗位及子岗位", "及子岗位"),
    PROGENYPOS("progenyPos", "当前岗位及子孙岗位", "及子孙岗位"),
    GROUP("group", "用户组", ""),
    ROLE("role", "角色", "");
    
    private final String code;
    
    private final String name;
    
    private final String suffix;
    
    SysParamEnum(String code, String name, String suffix) {
        this.code = code;
        this.name = name;
        this.suffix = suffix;
    }
    
    public static SysParamEnum get(String code) {
        for (SysParamEnum item : SysParamEnum.values()) {
            if (item.getCode().equals(code)) {
                return item;
            }
        }
        return null;
    }
    
    public String getCode() {
        return code;
    }
    
    public String getName() {
        return name;
    }
    
    public String getSuffix() {
        return suffix;
    }
}
