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
package com.kingcmaioa.base.model.read;

import com.kingcmaioa.util.StringUtil;

/**
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024/8/20
 */
public enum ReadEnum {
    /**
     * 模型
     */
    MODEL("model"),
    /**
     * 控制器
     */
    CONTROLLER("controller"),
    /**
     * 业务层
     */
    SERVICE("service"),
    /**
     * 数据层
     */
    MAPPER("mapper"),
    /**
     * 实体
     */
    ENTITY("entity"),
    /**
     * web
     */
    WEB("web"),
    /**
     * json
     */
    JSON("json"),
    /**
     * app
     */
    APP("app");
    
    private final String message;
    
    ReadEnum(String message) {
        this.message = message;
    }
    
    /**
     * 根据状态code获取枚举名称
     *
     */
    public static ReadEnum getMessage(String path) {
        if (StringUtil.isNotEmpty(path)) {
            for (ReadEnum status : ReadEnum.values()) {
                if (path.contains(status.getMessage())) {
                    return status;
                }
            }
        }
        return null;
    }
    
    public String getMessage() {
        return message;
    }
    
}
