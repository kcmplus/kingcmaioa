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
 * 连接关系枚举
 *
 * @author KINGCMAIOA开发平台组
 * @version v5.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024/9/12 9:36:05
 */
public enum DsJoinTypeEnum {
    LEFT_JOIN(1, "LEFT JOIN", "左连接"),
    
    RIGHT_JOIN(2, "LEFT JOIN", "右连接"),
    
    INNER_JOIN(3, "INNER JOIN", "内连接"),
    
    FULL_JOIN(4, "FULL JOIN", "全连接");
    
    private final Integer type;
    
    private final String code;
    
    private final String fullName;
    
    DsJoinTypeEnum(Integer type, String code, String fullName) {
        this.type = type;
        this.code = code;
        this.fullName = fullName;
    }
    
    public static String getCodeByType(Integer type) {
        String code = null;
        switch (type) {
            case 1:
                code = LEFT_JOIN.getCode();
                break;
            case 2:
                code = RIGHT_JOIN.getCode();
                break;
            case 3:
                code = INNER_JOIN.getCode();
                break;
            case 4:
                code = FULL_JOIN.getCode();
                break;
            default:
                code = LEFT_JOIN.getCode();
                break;
        }
        return code;
    }
    
    public Integer getType() {
        return type;
    }
    
    public String getCode() {
        return code;
    }
    
    public String getFullName() {
        return fullName;
    }
}
