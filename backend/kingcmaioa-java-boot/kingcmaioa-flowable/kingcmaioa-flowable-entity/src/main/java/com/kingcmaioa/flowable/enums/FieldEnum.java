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
package com.kingcmaioa.flowable.enums;

import lombok.Getter;

@Getter
public enum FieldEnum {
    /**
     * 字段
     */
    FIELD(1, "字段"),
    /**
     * 自定义
     */
    CUSTOM(2, "自定义"),
    /**
     * 节点、条件的系统参数
     */
    CONDITION(3, "系统参数"),
    /**
     * 全局变量
     */
    GLOBAL(4, "全局变量"),
    /**
     * 公有变量
     */
    PUBLIC(5, "公有变量"),
    /**
     * 节点变量
     */
    NODE(6, "节点变量"),
    
    //---------------------------任务流程-------------------------
    /**
     * 接口的系统参数
     */
    SOURCE_SYSTEM(4, "系统参数"),
    /**
     * 全局变量
     */
    SOURCE_GLOBAL(5, "全局变量");
    
    private final Integer code;
    
    private final String message;
    
    FieldEnum(int code, String message) {
        this.code = code;
        this.message = message;
    }
}
