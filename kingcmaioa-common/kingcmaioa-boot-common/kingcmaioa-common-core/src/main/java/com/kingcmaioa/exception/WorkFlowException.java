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
package com.kingcmaioa.exception;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024/3/16 10:57
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class WorkFlowException extends Exception {
    
    private Integer code = 400;
    
    private String dataMsg;
    
    public WorkFlowException(Integer code, String message) {
        super(message);
        this.code = code;
    }
    
    public WorkFlowException(String message, Throwable e) {
        super(message, e);
    }
    
    public WorkFlowException(String message) {
        super(message);
    }
    
    public WorkFlowException(String message, String dataMsg) {
        super(message);
        this.dataMsg = dataMsg;
    }
    
}
