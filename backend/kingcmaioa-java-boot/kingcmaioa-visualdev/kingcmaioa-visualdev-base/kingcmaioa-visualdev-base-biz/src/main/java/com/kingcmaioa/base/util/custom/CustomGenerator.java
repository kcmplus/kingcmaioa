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
package com.kingcmaioa.base.util.custom;

import com.baomidou.mybatisplus.generator.config.DataSourceConfig;
import com.baomidou.mybatisplus.generator.config.GlobalConfig;
import com.baomidou.mybatisplus.generator.config.InjectionConfig;
import com.baomidou.mybatisplus.generator.config.PackageConfig;
import com.baomidou.mybatisplus.generator.config.StrategyConfig;
import com.baomidou.mybatisplus.generator.config.builder.ConfigBuilder;
import com.baomidou.mybatisplus.generator.engine.AbstractTemplateEngine;
import lombok.extern.slf4j.Slf4j;

import java.util.Map;

@Slf4j
public class CustomGenerator {
    
    private final Map<String, Object> customParams;
    
    private ConfigBuilder config;
    
    private InjectionConfig injectionConfig;
    
    private DataSourceConfig dataSource;
    
    private StrategyConfig strategy;
    
    private PackageConfig packageInfo;
    
    private GlobalConfig globalConfig;
    
    private AbstractTemplateEngine templateEngine;
    
    public CustomGenerator(Map<String, Object> customParams) {
        this.customParams = customParams;
    }
    
    public void execute(String path) {
        if (null == this.config) {
            this.config = new ConfigBuilder(packageInfo, dataSource, strategy, null, globalConfig, injectionConfig);
        }
        if (null == this.templateEngine) {
            if (customParams != null) {
                this.templateEngine = new CustomTemplateEngine(customParams, path);
            } else {
                this.templateEngine = new CustomTemplateEngine(path);
            }
        }
        this.templateEngine.init(this.config).batchOutput().open();
    }
    
    public DataSourceConfig getDataSource() {
        return this.dataSource;
    }
    
    public CustomGenerator setDataSource(DataSourceConfig dataSource) {
        this.dataSource = dataSource;
        return this;
    }
    
    public StrategyConfig getStrategy() {
        return this.strategy;
    }
    
    public CustomGenerator setStrategy(StrategyConfig strategy) {
        this.strategy = strategy;
        return this;
    }
    
    public PackageConfig getPackageInfo() {
        return this.packageInfo;
    }
    
    public CustomGenerator setPackageInfo(PackageConfig packageInfo) {
        this.packageInfo = packageInfo;
        return this;
    }
    
    public ConfigBuilder getConfig() {
        return this.config;
    }
    
    public CustomGenerator setConfig(ConfigBuilder config) {
        this.config = config;
        return this;
    }
    
    public GlobalConfig getGlobalConfig() {
        return this.globalConfig;
    }
    
    public CustomGenerator setGlobalConfig(GlobalConfig globalConfig) {
        this.globalConfig = globalConfig;
        return this;
    }
    
    public InjectionConfig getCfg() {
        return this.injectionConfig;
    }
    
    public CustomGenerator setCfg(InjectionConfig injectionConfig) {
        this.injectionConfig = injectionConfig;
        return this;
    }
    
    public AbstractTemplateEngine getTemplateEngine() {
        return this.templateEngine;
    }
    
    public CustomGenerator setTemplateEngine(AbstractTemplateEngine templateEngine) {
        this.templateEngine = templateEngine;
        return this;
    }
}
