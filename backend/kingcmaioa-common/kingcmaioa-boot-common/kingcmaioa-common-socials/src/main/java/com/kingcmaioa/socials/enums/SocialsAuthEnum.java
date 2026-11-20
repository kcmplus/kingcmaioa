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
package com.kingcmaioa.socials.enums;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/**
 * 单点登录枚举
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.4.2
 * @copyright 高玥贸易有限公司
 * @date 2024/7/14 10:10:30
 */
public enum SocialsAuthEnum {
    WECHAT_OPEN("微信", "/cdn/socials/wechat_open.png", "绑定微信后，用户可通过微信扫码登录KINGCMAIOA系统。", "", "v1.1.0",
            true, "icon-ym icon-ym-logo-wechat"),
    QQ("QQ", "/cdn/socials/qq.png", "绑定QQ后，用户可通过QQ扫码登录KINGCMAIOA系统。", "", "v1.1.0", true,
            "icon-ym icon-ym-logo-qq"),
    WECHAT_ENTERPRISE("企业微信", "/cdn/socials/wxWork.png",
            "绑定企业微信后，您可在网页端扫码登录， 在企业微信应用内和小程序免登录， 并能实时接收小程序通知，沟通和协作将更加便捷。",
            "", "v1.10.0", true, "icon-ym icon-ym-logo-wxWork"),
    DINGTALK("钉钉", "/cdn/socials/dingtalk.png", "绑定阿里钉钉后，您可在网页端扫码登录并能接收相关通知。", "", true,
            "icon-ym icon-ym-logo-dingding"),
    FEISHU("飞书", "/cdn/socials/feishu.png", "绑定飞书后，用户可扫码登录 KINGCMAIOA。", "", "1.15.9", true,
            "icon-ym icon-ym-logo-feishu"),
    GITHUB("Github", "/cdn/socials/gitHub.png", "绑定GitHub后，用户可扫码登录 KINGCMAIOA。", "", true,
            "icon-ym icon-ym-logo-github"),
    GITEE("Gitee", "", "绑定Gitee后，用户可登录 KINGCMAIOA。", "", false, "icon-ym icon-ym-logo-github"),
    //企业微信商户服务
    WECHAT_ENTERPRISE_WW("企业微信", "/cdn/socials/wxWork.png",
            "绑定企业微信后，您可在网页端扫码登录， 在企业微信应用内和小程序免登录， 并能实时接收小程序通知，沟通和协作将更加便捷。",
            "", "v1.10.0", true, "icon-ym icon-ym-logo-wxWork"),
    YMSSO("KINGCMAIOA统一认证系统", "/cdn/socials/ymUIAM.png",
            "绑定KINGCMAIOA统一认证系统后，用户可通过KINGCMAIOA统一认证系统登录KINGCMAIOA系统。", "", "v1.1.0", true,
            "icon-ym icon-ym-logo-ymUIAM");
    
    // 平台名
    private final String name;
    
    // 帮助文档
    private final String logo;
    
    //描述
    private final String description;
    
    // 官网api文档
    private final String apiDoc;
    
    // 集成该平台的 版本
    private final String since;
    
    //首页展示
    private final boolean latest;
    
    // 官网api文档
    private final String icon;
    
    SocialsAuthEnum(String name, String logo, String description, String apiDoc, String since, boolean latest,
            String icon) {
        this.name = name;
        this.logo = logo;
        this.description = description;
        this.apiDoc = apiDoc;
        this.since = since;
        this.latest = latest;
        this.icon = icon;
    }
    
    SocialsAuthEnum(String name, String logo, String description, String apiDoc, boolean latest, String icon) {
        this.name = name;
        this.logo = logo;
        this.description = description;
        this.apiDoc = apiDoc;
        this.since = "v1.0.1";
        this.latest = latest;
        this.icon = icon;
    }
    
    public static List<Map<String, Object>> getPlatformInfos() {
        List<Map<String, Object>> list = new LinkedList<>();
        Map<String, Object> map = null;
        SocialsAuthEnum[] justAuthPlatformInfos = SocialsAuthEnum.values();
        for (SocialsAuthEnum justAuthPlatformInfo : justAuthPlatformInfos) {
            map = new HashMap<>();
            map.put("name", justAuthPlatformInfo.getName());
            map.put("logo", justAuthPlatformInfo.getLogo());
            map.put("description", justAuthPlatformInfo.getDescription());
            map.put("apiDoc", justAuthPlatformInfo.getApiDoc());
            map.put("since", justAuthPlatformInfo.getSince());
            map.put("enname", justAuthPlatformInfo.name().toLowerCase());
            map.put("isLatest", justAuthPlatformInfo.isLatest());
            map.put("icon", justAuthPlatformInfo.getIcon());
            list.add(map);
        }
        return list;
    }
    
    public String getIcon() {
        return icon;
    }
    
    public String getName() {
        return name;
    }
    
    public String getLogo() {
        return logo;
    }
    
    public String getDescription() {
        return description;
    }
    
    public String getApiDoc() {
        return apiDoc;
    }
    
    public String getSince() {
        return since;
    }
    
    public boolean isLatest() {
        return latest;
    }
}
