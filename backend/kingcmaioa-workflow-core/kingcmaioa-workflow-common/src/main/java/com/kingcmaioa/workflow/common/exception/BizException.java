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
package com.kingcmaioa.workflow.common.exception;

import lombok.Getter;

/**
 * 业务异常类
 *
 * @author KINGCMAIOA FlowableKINGCMAIOA开发组
 * @version 1.0.0
 * @since 2024/4/3 15:31
 */
@Getter
public class BizException extends RuntimeException {
    public ResultCode resultCode;

    public BizException(ResultCode errorCode) {
        super(errorCode.getMsg());
        this.resultCode = errorCode;
    }

    public BizException(String message) {
        super(message);
        this.resultCode = ResultCode.SYSTEM_EXECUTION_ERROR;
    }

    public BizException(String message, Throwable cause) {
        super(message, cause);
        this.resultCode = ResultCode.SYSTEM_EXECUTION_ERROR;
    }

    public BizException(Throwable cause) {
        super(cause);
        this.resultCode = ResultCode.SYSTEM_EXECUTION_ERROR;
    }
}
