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

import com.kingcmaioa.selenium.SeleniumHelper;
import com.kingcmaioa.selenium.consts.SeleniumConsts;
import com.kingcmaioa.selenium.properties.SeleniumProperties;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.openqa.selenium.remote.AbstractDriverOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.remote.service.DriverService;

@Data
@Slf4j
public abstract class AbstractBrowser<D extends RemoteWebDriver, S extends DriverService,
        O extends AbstractDriverOptions<?>>
        implements SeleniumBrowser<D, S, O> {
    
    protected D driverInstance;
    
    protected S driverServiceInstance;
    
    protected O driverOptionsInstance;
    
    protected AbstractBrowser() {
        this(null, null, null);
    }
    
    protected AbstractBrowser(D driver, S driverService, O driverOptions) {
        this.driverInstance = driver;
        this.driverServiceInstance = driverService;
        this.driverOptionsInstance = driverOptions;
        if (this.driverInstance == null) {
            if (this.driverServiceInstance == null && this.driverOptionsInstance == null) {
                this.driverServiceInstance = buildDriverService();
                this.driverOptionsInstance = buildDriverOptions();
            }
            if (log.isDebugEnabled()) {
                log.debug(SeleniumConsts.MARKER, "创建浏览器, {}, {}", this.driverServiceInstance,
                        this.driverOptionsInstance);
            }
            this.driverInstance = buildDriver(this.driverServiceInstance, this.driverOptionsInstance);
        }
    }
    
    protected static SeleniumProperties getProperties() {
        return SeleniumHelper.getSeleniumProperties();
    }
    
    protected abstract O buildDriverOptions();
    
    protected abstract S buildDriverService();
    
    protected abstract D buildDriver(S driverService, O driverOptions);
    
    D buildDriver() {
        return buildDriver(buildDriverService(), buildDriverOptions());
    }
    
    @Override
    public D getDriver() {
        return this.driverInstance;
    }
    
    @Override
    public S getDriverService() {
        return this.driverServiceInstance;
    }
    
    @Override
    public O getDriverOptions() {
        return this.driverOptionsInstance;
    }
    
    /**
     * 初始化调用
     */
    public void init() {
        if (log.isDebugEnabled()) {
            log.debug(SeleniumConsts.MARKER, "浏览器实例初始化方法调用");
        }
        if (driverInstance != null) {
            setScriptTimeout(getProperties().getScriptTimeout());
            setPageLoadTimeout(getProperties().getPageLoadTimeout());
            setImplicaitlyWaitTimeout(getProperties().getImplicaitlyWaitTimeout());
        }
    }
    
    @Override
    public void close() {
        if (log.isDebugEnabled()) {
            log.debug(SeleniumConsts.MARKER, "浏览器实例销毁化方法调用");
        }
        if (driverInstance != null) {
            try {
                driverInstance.quit();
            } catch (Exception e) {
                log.error(SeleniumConsts.MARKER, "关闭浏览器出错", e);
            }
        }
    }
}
