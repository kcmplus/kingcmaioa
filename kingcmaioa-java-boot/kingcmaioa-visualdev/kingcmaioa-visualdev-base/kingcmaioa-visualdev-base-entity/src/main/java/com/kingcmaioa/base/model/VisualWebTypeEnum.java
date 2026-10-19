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
package com.kingcmaioa.base.model;

/**
 * 模板类型
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.2.9
 * @copyright 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @date 2024/12/4
 */
public enum VisualWebTypeEnum {
    /**
     * 模板类型
     */
    FORM(1, "表单"),
    FORM_LIST(2, "列表"),
    DATA_VIEW(4, "视图");
    
    private final Integer type;
    
    private final String modelName;
    
    VisualWebTypeEnum(Integer type, String modelName) {
        this.type = type;
        this.modelName = modelName;
    }
    
    public Integer getType() {
        return type;
    }
    
    public String getModelName() {
        return modelName;
    }
    
}
