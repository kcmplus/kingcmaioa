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
package com.kingcmaioa.selenium.properties;

import com.kingcmaioa.selenium.consts.SeleniumConsts;
import lombok.Data;

import java.time.Duration;

@Data
public class SeleniumProperties {
    
    /**
     * 浏览器类型
     */
    private String browserType = SeleniumConsts.BROWSER_TYPE_CHROME;
    
    /**
     * 浏览器路径
     */
    private String browserPath;
    
    /**
     * 浏览器驱动路径
     */
    private String driverPath;
    
    /**
     * 页面加载超时时间
     */
    private Duration pageLoadTimeout = Duration.ofSeconds(30L);
    
    /**
     * 查找元素超时时间
     */
    private Duration implicaitlyWaitTimeout = Duration.ofSeconds(30L);
    
    /**
     * 执行脚本超时时间
     */
    private Duration scriptTimeout = Duration.ofSeconds(30L);
    
}
