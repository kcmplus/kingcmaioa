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
package com.kingcmaioa.permissions;

import cn.dev33.satoken.session.SaSession;
import cn.dev33.satoken.stp.StpInterface;
import cn.dev33.satoken.stp.StpUtil;
import com.kingcmaioa.base.UserInfo;
import com.kingcmaioa.model.BaseSystemInfo;
import com.kingcmaioa.properties.SecurityProperties;
import com.kingcmaioa.util.RedisUtil;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.TenantHolder;
import com.kingcmaioa.util.TenantProvider;
import com.kingcmaioa.util.UserProvider;
import com.kingcmaioa.util.context.SpringContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static com.kingcmaioa.util.Constants.ADMIN_KEY;

/**
 * 权限认证接口实现
 *
 * @author KINGCMAIOA开发平台组
 * @copyright 高玥贸易有限公司
 */
@Component
public class PermissionInterfaceImpl implements StpInterface {
    
    public static final String PERMISSION_KEY = "user_permission";
    
    public static final String ROLE_KEY = "user_roles";
    
    public static final String COLUMN_KEY = "user_columns";
    
    public static final String FORM_KEY = "user_forms";
    
    public static final String OTHER_PERMISSION = "permission:";
    
    public static final String USER_AUTH = "user_auth";
    
    private static final RedisUtil REDIS_UTIL = SpringContext.getBean(RedisUtil.class);
    
    private SecurityProperties securityProperties;
    
    public static Map<String, Object> getColumnMap() {
        return getMapByType(COLUMN_KEY);
    }
    
    public static Map<String, Object> getFormMap() {
        return getMapByType(FORM_KEY);
    }
    
    public static void setMap(String userAccount, String sysId, Map<String, List<Map<String, Object>>> columnsMap,
            Map<String, List<Map<String, Object>>> formMap) {
        userAccount = UserProvider.splicingLoginId(userAccount);
        Map<String, Object> map = getMap();
        Map<String, Object> mapAuth = new HashMap<>();
        if (map.containsKey(sysId)) {
            mapAuth = (Map<String, Object>) map.get(sysId);
        }
        if (!columnsMap.isEmpty()) {
            mapAuth.put(PermissionInterfaceImpl.COLUMN_KEY, columnsMap);
        }
        if (!formMap.isEmpty()) {
            mapAuth.put(PermissionInterfaceImpl.FORM_KEY, formMap);
        }
        Map<String, Object> mapRes = new HashMap<>(map);
        mapRes.put(sysId, mapAuth);
        String tenantId = TenantHolder.getDatasourceId();
        String cacheKey = StringUtil.isEmpty(tenantId) ? "" : tenantId + "_";
        REDIS_UTIL.hmSet(OTHER_PERMISSION + cacheKey + userAccount, mapRes, 86400);
    }
    
    public static Map<String, Object> getMap() {
        UserInfo userInfo = UserProvider.getUser();
        String account = Boolean.TRUE.equals(userInfo.getIsAdministrator()) ? ADMIN_KEY : userInfo.getUserId();
        account = UserProvider.splicingLoginId(account);
        String tenantId = TenantHolder.getDatasourceId();
        String cacheKey = StringUtil.isEmpty(tenantId) ? "" : tenantId + "_";
        Map<String, Object> mapRes = REDIS_UTIL.hmGet(OTHER_PERMISSION + cacheKey + account);
        if (mapRes == null) {
            return Collections.emptyMap();
        }
        return mapRes;
    }
    
    private static Map<String, Object> getMapByType(String typeKey) {
        Map<String, Object> map = getMap();
        Map<String, Object> res = new HashMap<>();
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            Map<String, Object> obj = (Map<String, Object>) entry.getValue();
            if (obj != null && obj.containsKey(typeKey)) {
                res.putAll((Map<String, Object>) obj.get(typeKey));
            }
        }
        return res;
    }
    
    /**
     * 添加系统权限map map(系统id，和全部权限map)
     *
     * @param userAccount
     * @param baseSystemInfo
     */
    public static void setUserAuth(String userAccount, String sysId, Set<String> authorityList,
            Set<String> roleAuthorityList, BaseSystemInfo baseSystemInfo) {
        userAccount = UserProvider.splicingLoginId(userAccount);
        try {
            TenantProvider.setBaseSystemInfo(baseSystemInfo);
            Map<String, Object> map = PermissionInterfaceImpl.getUserAuth();
            Map<String, Object> mapAuth = new HashMap<>();
            if (map.containsKey(sysId)) {
                mapAuth = (Map<String, Object>) map.get(sysId);
            }
            if (!authorityList.isEmpty()) {
                mapAuth.put(PermissionInterfaceImpl.PERMISSION_KEY, authorityList);
            }
            if (!roleAuthorityList.isEmpty()) {
                mapAuth.put(PermissionInterfaceImpl.ROLE_KEY, roleAuthorityList);
            }
            Map<String, Object> mapRes = new HashMap<>(map);
            mapRes.put(sysId, mapAuth);
            StpUtil.getSessionByLoginId(userAccount, true).set(USER_AUTH, mapRes);
        } finally {
            TenantProvider.clearBaseSystemIfo();
        }
    }
    
    public static Map<String, Object> getUserAuth() {
        UserInfo userInfo = UserProvider.getUser();
        String account = Boolean.TRUE.equals(userInfo.getIsAdministrator()) ? ADMIN_KEY : userInfo.getUserId();
        account = UserProvider.splicingLoginId(account);
        SaSession saSession = StpUtil.getSessionByLoginId(account, false);
        if (saSession == null) {
            return Collections.emptyMap();
        }
        return saSession.get(USER_AUTH, Collections.emptyMap());
    }
    
    private static List<String> getListByType(String typeKey) {
        Map<String, Object> userAuth = PermissionInterfaceImpl.getUserAuth();
        List<String> list = new ArrayList<>();
        if (userAuth != null) {
            for (Map.Entry<String, Object> entry : userAuth.entrySet()) {
                Map<String, Object> obj = (Map<String, Object>) entry.getValue();
                if (obj != null && obj.containsKey(typeKey)) {
                    list.addAll((Set<String>) obj.get(typeKey));
                }
            }
        }
        return list;
    }
    
    @Autowired
    public void setSecurityProperties(SecurityProperties securityProperties) {
        this.securityProperties = securityProperties;
    }
    
    @Override
    public List<String> getPermissionList(Object loginId, String loginType) {
        if (!securityProperties.isEnablePreAuth()) {
            return Collections.emptyList();
        }
        return getListByType(PERMISSION_KEY);
    }
    
    @Override
    public List<String> getRoleList(Object loginId, String loginType) {
        if (!securityProperties.isEnablePreAuth()) {
            return Collections.emptyList();
        }
        return getListByType(ROLE_KEY);
    }
}
