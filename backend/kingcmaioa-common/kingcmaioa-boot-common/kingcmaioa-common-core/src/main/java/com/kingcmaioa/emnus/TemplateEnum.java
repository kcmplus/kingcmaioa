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

import cn.hutool.core.util.ObjectUtil;

/**
 * 接口类型
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024-09-26 上午9:18
 */
public enum TemplateEnum {
    //字段
    FIELD(1, "字段"),
    //自定义
    CUSTOM(2, "自定义"),
    //为空
    EMPTY(3, "为空"),
    //系统
    SYSTEM(4, "系统");
    
    private final Integer code;
    
    private final String message;
    
    TemplateEnum(Integer code, String message) {
        this.code = code;
        this.message = message;
    }
    
    /**
     * 根据状态code获取枚举名称
     *
     * @return
     */
    public static String getMessageByCode(Integer code) {
        for (TemplateEnum status : TemplateEnum.values()) {
            if (ObjectUtil.equal(status.getCode(), code)) {
                return status.message;
            }
        }
        return null;
    }
    
    /**
     * 根据状态code获取枚举值
     *
     * @return
     */
    public static TemplateEnum getByCode(Integer code) {
        for (TemplateEnum status : TemplateEnum.values()) {
            if (ObjectUtil.equal(status.getCode(), code)) {
                return status;
            }
        }
        return null;
    }
    
    public Integer getCode() {
        return code;
    }
    
    public String getMessage() {
        return message;
    }
}
