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
package com.kingcmaioa.selenium.driver;

import lombok.extern.slf4j.Slf4j;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.springframework.util.Assert;
import org.springframework.util.StringUtils;

import java.util.function.Supplier;

@Slf4j
public class ChromeBrowser extends AbstractBrowser<ChromeDriver, ChromeDriverService, ChromeOptions> {
    
    public static final Supplier<ChromeOptions> DEFAULT_DRIVER_OPTIONS_SUPPLIER = () -> {
        System.setProperty(ChromeDriverService.CHROME_DRIVER_EXE_PROPERTY, getProperties().getDriverPath());
        ChromeOptions options = new ChromeOptions();
        //设置浏览器参数
        options.addArguments("--headless");
        options.addArguments("--disable-gpu");
        options.addArguments("--no-sandbox");
        options.addArguments("lang=zh_CN.UTF-8");
        options.addArguments("--disable-dev-shm-usage");
        //指定浏览器分辨率
        options.addArguments("window-size=1920x1080");
        //浏览器文件
        if (StringUtils.hasText(getProperties().getBrowserPath())) {
            options.setBinary(getProperties().getBrowserPath());
        }
        return options;
    };
    
    public static final Supplier<ChromeDriverService> DEFAULT_DRIVER_SERVICE_SUPPLIER = () -> null;
    
    @Override
    public ChromeOptions buildDriverOptions() {
        return DEFAULT_DRIVER_OPTIONS_SUPPLIER.get();
    }
    
    @Override
    public ChromeDriverService buildDriverService() {
        return DEFAULT_DRIVER_SERVICE_SUPPLIER.get();
    }
    
    @Override
    public ChromeDriver buildDriver(ChromeDriverService driverService, ChromeOptions driverOptions) {
        Assert.notNull(System.getProperty(ChromeDriverService.CHROME_DRIVER_EXE_PROPERTY), "未设置浏览器驱动路径");
        ChromeDriver driver;
        if (driverService != null && driverOptions != null) {
            driver = new ChromeDriver(driverService, driverOptions);
        } else if (driverOptions != null) {
            driver = new ChromeDriver(driverOptions);
        } else if (driverService != null) {
            driver = new ChromeDriver(driverService);
        } else {
            throw new IllegalArgumentException("service 或 options 不允许都为空");
        }
        return driver;
    }
    
}
