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
package com.kingcmaioa.consts;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 *
 * @author KINGCMAIOA开发平台组
 * @copyright 高玥贸易有限公司
 */
@Getter
@AllArgsConstructor
public enum DeviceType {
    
    /**
     * pc端
     */
    PC("PC"),
    
    /**
     * app端 手机都归为移动 自行扩展
     */
    APP("APP"),
    
    /**
     * 程序运行中使用的无限制临时用户
     */
    TEMPUSER("TEMPUSER"),
    
    /**
     * 程序运行中使用的限制临时用户， 不可访问主系统, CurrentUser接口报错
     */
    TEMPUSERLIMITED("TEMPUSERLIMITED");
    
    private final String device;
    
}
