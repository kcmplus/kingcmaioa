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
package com.kingcmaioa.socials.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 流程设计
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.4.2
 * @copyright 高玥贸易有限公司
 * @date 2024/9/6 14:58:23
 */
@Component
@ConfigurationProperties(prefix = SocialsConfig.PREFIX)
public class SocialsConfig {
    
    public static final String PREFIX = "socials";
    
    private boolean socialsEnabled = false;
    
    private List<CustomAuthConfig> config;
    
    private Map<String, CustomAuthConfig> socialMap;
    
    public SocialsConfig() {
    }
    
    @Autowired
    public SocialsConfig(List<CustomAuthConfig> config, Map<String, CustomAuthConfig> socialMap) {
        this.config = config;
        this.socialMap = socialMap.entrySet()
                .stream()
                .filter(item -> item.getValue().isEnabled())
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue, (oldValue, newValue) -> oldValue,
                        LinkedHashMap::new));
    }
    
    public boolean isSocialsEnabled() {
        return socialsEnabled;
    }
    
    public void setSocialsEnabled(boolean socialsEnabled) {
        this.socialsEnabled = socialsEnabled;
    }
    
    public List<CustomAuthConfig> getConfig() {
        return config;
    }
    
    public void setConfig(List<CustomAuthConfig> config) {
        this.config = config;
        this.socialMap = new HashMap<>();
        config.forEach(item -> this.socialMap.put(item.getProvider(), item));
    }
    
    public Map<String, CustomAuthConfig> getSocialMap() {
        return socialMap;
    }
    
}
