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
package com.kingcmaioa.util;

import lombok.extern.slf4j.Slf4j;

/**
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024/3/16 10:45
 */
@Slf4j
public class CacheKeyUtil {
    
    /**
     * 忽略Key, 不清除, 查找全部Key不返回
     */
    public static final String IGNORE = "ignore:";
    
    /**
     * 忽略Key, 不清除, 查找全部Key不返回
     */
    public static final String FLOWABLE = IGNORE + "flowable:";
    
    /**
     * 系统配置
     */
    public static final String SYSTEMINFO = "systeminfo";
    
    /**
     * 系统配置
     */
    public static final String WECHATCONFIG = "wechatconfig";
    
    /**
     * 第三方配置
     */
    public static final String SOCIALSCONFIG = "socialsConfig";
    
    /**
     * 验证码
     */
    public static final String VALIDCODE = "validcode_";
    
    /**
     * 短信验证码
     */
    public static final String SMSVALIDCODE = "sms_validcode_";
    
    /**
     * 登陆token
     */
    public static final String LOGINTOKEN = "login_token_";
    
    /**
     * 登陆在线用户
     */
    public static final String LOGINONLINE = "login_online_";
    
    /**
     * 登陆在线用户 - 移动APP
     */
    public static final String MOBILELOGINONLINE = "login_online_mobile_";
    
    /**
     * 移动设备列表
     */
    public static final String MOBILEDEVICELIST = "mobiledevicelist";
    
    /**
     * 用户权限
     */
    public static final String USERAUTHORIZE = "authorize_";
    
    /**
     * 公司选择
     */
    public static final String COMPANYSELECT = "companyselect";
    
    /**
     * 组织选择
     */
    public static final String ORGANIZELIST = "organizeList";
    
    /**
     * 字典数据
     */
    public static final String DICTIONARY = "dictionary_";
    
    /**
     * 远端数据
     */
    public static final String DYNAMIC = "dynamic_";
    
    /**
     * 岗位列表
     */
    public static final String POSITIONLIST = "positionlist_";
    
    /**
     * 可视化数据包
     */
    public static final String VISIUALDATA = "visiualdata_";
    
    /**
     * ID生成器
     */
    public static final String IDGENERATOR = IGNORE + "idgenerator";
    
    /**
     * 组织信息集合
     */
    public static final String ORGANIZEINFOLIST = "organizeinfolist_";
    
    /**
     * 系统控件缓存key
     */
    //组织多级
    public static final String SYS_ORG_TREE = "_organizeTree";
    
    //部门单个id
    public static final String SYS_DEP = "_department";
    
    public static final String SYS_POS = "_position";
    
    public static final String SYS_USER = "_user";
    
    public static final String SYS_ROLE = "_role";
    
    public static final String SYS_GROUP = "_group";
    
    /**
     * Lock4J锁记录
     */
    public static final String LOCK = CacheKeyUtil.IGNORE + "lock:";
    
    private CacheKeyUtil() {
    }
    
    public static String getOrganizeInfoList() {
        String tenantId = TenantHolder.getDatasourceId();
        if (!StringUtil.isEmpty(tenantId)) {
            return tenantId + ORGANIZEINFOLIST;
        }
        return ORGANIZEINFOLIST;
    }
    
    public static String getVisiualData() {
        String tenantId = TenantHolder.getDatasourceId();
        if (!StringUtil.isEmpty(tenantId)) {
            return tenantId + VISIUALDATA;
        }
        return VISIUALDATA;
    }
    
    public static String getCompanySelect() {
        String tenantId = TenantHolder.getDatasourceId();
        if (!StringUtil.isEmpty(tenantId)) {
            return tenantId + COMPANYSELECT;
        }
        return COMPANYSELECT;
    }
    
    public static String getOrganizeList() {
        String tenantId = TenantHolder.getDatasourceId();
        if (!StringUtil.isEmpty(tenantId)) {
            return tenantId + ORGANIZELIST;
        }
        return ORGANIZELIST;
    }
    
    public static String getDictionary() {
        String tenantId = TenantHolder.getDatasourceId();
        if (!StringUtil.isEmpty(tenantId)) {
            return tenantId + DICTIONARY;
        }
        return DICTIONARY;
    }
    
    public static String getDynamic() {
        String tenantId = TenantHolder.getDatasourceId();
        if (!StringUtil.isEmpty(tenantId)) {
            return tenantId + DYNAMIC;
        }
        return DYNAMIC;
    }
    
    public static String getPositionList() {
        String tenantId = TenantHolder.getDatasourceId();
        if (!StringUtil.isEmpty(tenantId)) {
            return tenantId + POSITIONLIST;
        }
        return POSITIONLIST;
    }
    
    public static String getSystemInfo() {
        String tenantId = TenantHolder.getDatasourceId();
        if (!StringUtil.isEmpty(tenantId)) {
            return tenantId + SYSTEMINFO;
        }
        return SYSTEMINFO;
    }
    
    public static String getWechatConfig() {
        String tenantId = TenantHolder.getDatasourceId();
        if (!StringUtil.isEmpty(tenantId)) {
            return tenantId + WECHATCONFIG;
        }
        return WECHATCONFIG;
    }
    
    public static String getSocialsConfig() {
        String tenantId = TenantHolder.getDatasourceId();
        if (!StringUtil.isEmpty(tenantId)) {
            return tenantId + SOCIALSCONFIG;
        }
        return SOCIALSCONFIG;
    }
    
    public static String getValidCode() {
        String tenantId = TenantHolder.getDatasourceId();
        if (!StringUtil.isEmpty(tenantId)) {
            return tenantId + VALIDCODE;
        }
        return VALIDCODE;
    }
    
    public static String getSmsValidCode() {
        String tenantId = TenantHolder.getDatasourceId();
        if (!StringUtil.isEmpty(tenantId)) {
            return tenantId + SMSVALIDCODE;
        }
        return SMSVALIDCODE;
    }
    
    public static String getLoginToken(String tenantId) {
        if (!StringUtil.isEmpty(tenantId)) {
            return tenantId + LOGINTOKEN;
        }
        return LOGINTOKEN;
    }
    
    public static String getLoginOnline() {
        String tenantId = TenantHolder.getDatasourceId();
        if (!StringUtil.isEmpty(tenantId)) {
            return tenantId + LOGINONLINE;
        }
        return LOGINONLINE;
    }
    
    public static String getMobileLoginOnline() {
        String tenantId = TenantHolder.getDatasourceId();
        if (!StringUtil.isEmpty(tenantId)) {
            return tenantId + MOBILELOGINONLINE;
        }
        return MOBILELOGINONLINE;
    }
    
    public static String getMobileDeviceList() {
        String tenantId = TenantHolder.getDatasourceId();
        if (!StringUtil.isEmpty(tenantId)) {
            return tenantId + MOBILEDEVICELIST;
        }
        return MOBILEDEVICELIST;
    }
    
    /**
     * 用户权限集合
     */
    public static String getUserAuthorize() {
        String tenantId = TenantHolder.getDatasourceId();
        if (!StringUtil.isEmpty(tenantId)) {
            return tenantId + USERAUTHORIZE;
        }
        return USERAUTHORIZE;
    }
    
}
