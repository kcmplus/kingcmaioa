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
package com.kingcmaioa.base;

import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.constant.model.MCode;

/**
 * 错误提示枚举类
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @date 2024-09-26 上午9:18
 */
public enum ActionResultCode {
    
    /**
     * 成功
     */
    SUCCESS(200, MsgCode.GT101),
    /**
     * 失败
     */
    FAIL(400, MsgCode.GT102),
    /**
     * 验证错误
     */
    VALIDATEERROR(401, MsgCode.GT103),
    /**
     * 异常
     */
    EXCEPTION(500, MsgCode.GT104),
    /**
     * 登录过期提示
     */
    SESSIONOVERDUE(600, MsgCode.GT105),
    /**
     * 踢出提示
     */
    SESSIONOFFLINE(601, MsgCode.GT106),
    /**
     * token失效
     */
    SESSIONERROR(602, MsgCode.GT107),
    /**
     * 权限异常
     */
    PEIMISSIONEXP(403, MsgCode.GT109);
    
    private final int code;
    
    private final MCode message;
    
    ActionResultCode(int code, MCode message) {
        this.code = code;
        this.message = message;
    }
    
    public Integer getCode() {
        return code;
    }
    
    public String getMessage() {
        return message.get();
    }
    
}
