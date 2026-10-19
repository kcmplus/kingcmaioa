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
package com.kingcmaioa.onlinedev.model.online;

import lombok.Data;

import java.util.ArrayList;
import java.util.List;

/**
 * 验证结果类
 *
 * @author KINGCMAIOA开发平台组
 * @version v6.0.0
 * @copyright 高玥贸易有限公司
 * @date 2025/11/12 10:10:56
 */
@Data
public class ValidationRes {
    
    private boolean success;
    
    private String msg;
    
    private Object value;
    
    private List<String> list = new ArrayList<>();
    
    public ValidationRes(boolean success, String msg, Object value, List<String> list) {
        this.success = success;
        this.msg = msg;
        this.value = value;
        this.list = list;
    }
    
    public static ValidationRes success() {
        return new ValidationRes(true, null, null, null);
    }
    
    public static ValidationRes success(Object value) {
        return new ValidationRes(true, null, value, null);
    }
    
    public static ValidationRes success(Object value, List<String> list) {
        return new ValidationRes(true, null, value, list);
    }
    
    public static ValidationRes failure(String msg) {
        return new ValidationRes(false, msg, null, null);
    }
    
}
