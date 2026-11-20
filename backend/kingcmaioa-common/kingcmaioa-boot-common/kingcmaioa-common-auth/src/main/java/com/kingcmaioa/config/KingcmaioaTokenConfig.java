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
package com.kingcmaioa.config;

import cn.dev33.satoken.config.SaTokenConfig;
import com.kingcmaioa.consts.AuthConsts;
import com.kingcmaioa.model.BaseSystemInfo;
import com.kingcmaioa.util.Constants;
import com.kingcmaioa.util.TenantProvider;

import java.util.Optional;

/**
 *
 * @author KINGCMAIOA开发平台组
 * @copyright 高玥贸易有限公司
 */
public class KingcmaioaTokenConfig extends SaTokenConfig {
    
    @Override
    public long getTimeout() {
        BaseSystemInfo baseSystemInfo = getSycConfig();
        if (baseSystemInfo == null) {
            return super.getTimeout();
        } else {
            return Long.parseLong(getSycConfig().getTokenTimeout()) * 60L;
        }
    }
    
    @Override
    public Boolean getIsConcurrent() {
        BaseSystemInfo baseSystemInfo = getSycConfig();
        if (baseSystemInfo == null) {
            return super.getIsConcurrent();
        } else {
            return Optional.ofNullable(getSycConfig().getSingleLogin()).orElse(1) == 2;
        }
    }
    
    @Override
    public String getTokenPrefix() {
        return AuthConsts.TOKEN_PREFIX;
    }
    
    @Override
    public Boolean getTokenSessionCheckLogin() {
        return false;
    }
    
    @Override
    public Boolean getIsPrint() {
        return false;
    }
    
    @Override
    public Boolean getIsShare() {
        return false;
    }
    
    @Override
    public String getTokenName() {
        return Constants.AUTHORIZATION;
    }
    
    @Override
    public Boolean getIsReadCookie() {
        return false;
    }
    
    @Override
    public Boolean getIsReadBody() {
        return false;
    }
    
    @Override
    public Boolean getIsReadHeader() {
        return true;
    }
    
    @Override
    public int getMaxLoginCount() {
        return -1;
    }
    
    private BaseSystemInfo getSycConfig() {
        return TenantProvider.getBaseSystemInfo();
    }
    
}
