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
package com.kingcmaioa.constant.model;

import com.kingcmaioa.i18n.util.I18nUtil;
import lombok.Data;

/**
 * 类功能
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.2.0
 * @copyright 高玥贸易有限公司
 * @date 2024/12/20
 */
@Data
public class MCode {
    
    /**
     * 提示信息类型
     */
    private final String type;
    
    /**
     * 错误编码
     */
    private final String code;
    
    /**
     * description 描述
     */
    private final String desc;
    
    public MCode(String type, String code, String desc) {
        this.type = type;
        this.code = code;
        this.desc = desc;
    }
    
    public String get(Object... args) {
        return I18nUtil.getMessageStr(this, args);
    }
    
    public String getMsg() {
        return type + ":" + code + " " + desc;
    }
    
}
