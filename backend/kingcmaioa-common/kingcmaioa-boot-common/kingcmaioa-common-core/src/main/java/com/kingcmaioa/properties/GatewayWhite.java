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
package com.kingcmaioa.properties;

import lombok.Getter;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 放行的url 由下方的URL列表加上配置里的URL组合
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司（https://www.kcm123.com）
 * @date 2024-03-24
 */
public class GatewayWhite {
    
    public static final String PREFIX = "gateway";
    
    protected final List<String> innerExcludeUrl = new ArrayList<>();
    
    /**
     * 不验证Token, 记录访问
     */
    protected final List<String> innerWhiteUrl = new ArrayList<>();
    
    /**
     * 禁止访问
     */
    protected final List<String> innerBlockUrl = new ArrayList<>();
    
    /**
     * 禁止访问地址的白名单IP startsWith匹配, 访问IP.startsWith(whiteIP)
     */
    protected final List<String> innerWhiteIp = new ArrayList<>();
    
    /**
     * 使用用户个人中心的AppSecret验证的接口
     */
    protected final List<String> innerAppSecretUrl = new ArrayList<>();
    
    /**
     * 放行不记录
     */
    @Getter
    private final List<String> excludeUrl = new ArrayList<>();
    
    /**
     * 不验证Token, 记录访问
     */
    @Getter
    private final List<String> whiteUrl = new ArrayList<>();
    
    /**
     * 禁止访问
     */
    @Getter
    private final List<String> blockUrl = new ArrayList<>();
    
    /**
     * 禁止访问地址的白名单IP startsWith匹配, 访问IP.startsWith(whiteIP)
     */
    @Getter
    private final List<String> whiteIp = new ArrayList<>();
    
    /**
     * 使用用户个人中心的AppSecret验证的接口
     */
    @Getter
    private final List<String> appSecretUrl = new ArrayList<>();
    
    public GatewayWhite() {
        interceptPath();
        whitePath();
        excludePath();
        whiteIp();
        appSecretUrl();
    }
    
    public void setWhiteUrl(List<String> whiteUrl) {
        whiteUrl = filterValue(whiteUrl);
        this.whiteUrl.clear();
        this.whiteUrl.addAll(innerWhiteUrl);
        this.whiteUrl.addAll(whiteUrl);
    }
    
    public void setBlockUrl(List<String> blockUrl) {
        blockUrl = filterValue(blockUrl);
        this.blockUrl.clear();
        this.blockUrl.addAll(innerBlockUrl);
        this.blockUrl.addAll(blockUrl);
    }
    
    public void setExcludeUrl(List<String> excludeUrl) {
        excludeUrl = filterValue(excludeUrl);
        this.excludeUrl.clear();
        this.excludeUrl.addAll(innerExcludeUrl);
        this.excludeUrl.addAll(excludeUrl);
    }
    
    public void setWhiteIp(List<String> whiteIp) {
        whiteIp = filterValue(whiteIp);
        this.whiteIp.clear();
        this.whiteIp.addAll(innerWhiteIp);
        this.whiteIp.addAll(whiteIp);
    }
    
    public void setAppSecretUrl(List<String> appSecretUrl) {
        appSecretUrl = filterValue(appSecretUrl);
        this.appSecretUrl.clear();
        this.appSecretUrl.addAll(innerAppSecretUrl);
        this.appSecretUrl.addAll(appSecretUrl);
    }
    
    protected void interceptPath() {
        innerBlockUrl.clear();
        innerBlockUrl.add("/actuator/**");
        innerBlockUrl.add("/api/*/actuator/**");
        innerBlockUrl.add("/doc.html");
        innerBlockUrl.add("/swagger-resources/**");
        innerBlockUrl.add("/swagger-ui/**");
        innerBlockUrl.add("/api/*/v?/api-docs/**");
        innerBlockUrl.add("/v?/api-docs/**");
        innerBlockUrl.add("/druid/**");
    }
    
    protected void whitePath() {
        innerWhiteUrl.clear();
        //oauth
        innerWhiteUrl.add("/api/oauth/Login/**");
        innerWhiteUrl.add("/api/oauth/Logout/**");
        innerWhiteUrl.add("/api/oauth/resetOfficialPassword/**");
        innerWhiteUrl.add("/api/oauth/codeCertificate");
        innerWhiteUrl.add("/api/oauth/codeCertificateStatus/*");
        // APP
        innerWhiteUrl.add("/api/app/Version");
        
        //websocket
        innerWhiteUrl.add("/api/message/websocket/*");
        //大屏图片
        innerWhiteUrl.add("/api/file/VisusalImg/**");
        innerWhiteUrl.add("/api/blade-visual/map/data");
        innerWhiteUrl.add("/api/blade-visual/category/list");
        innerWhiteUrl.add("/api/blade-visual/visual/put-file/**");
        //数据地图
        innerWhiteUrl.add("/api/system/DataMap/**");
        //代码下载接口
        innerWhiteUrl.add("/api/visualdev/Generater/DownloadVisCode");
        //多租户
        innerWhiteUrl.add("/api/tenant/DbName/**");
        innerWhiteUrl.add("/api/tenant/login");
        innerWhiteUrl.add("/api/tenant/logout");
        //报表导出
        innerWhiteUrl.add("/api/Report/data/Download");
        //extend KK
        innerWhiteUrl.add("/api/extend/DocumentPreview/**");
        //file模块不拦截
        //文件下载接口
        innerWhiteUrl.add("/api/file/VisusalImg/**");
        innerWhiteUrl.add("/api/file/AppStartInfo/*");
        innerWhiteUrl.add("/api/file/Image/**");
        innerWhiteUrl.add("/api/file/Download");
        innerWhiteUrl.add("/api/file/ImageCode/**");
        
        innerWhiteUrl.add("/api/system/DictionaryData/*/Data/Selector");
        innerWhiteUrl.add("/api/datareport/pdf/show");
        innerWhiteUrl.add("/api/datareport/preview/loadPagePaper");
        innerWhiteUrl.add("/api/datareport/pdf");
        innerWhiteUrl.add("/api/datareport/word");
        innerWhiteUrl.add("/api/datareport/excel/**");
        innerWhiteUrl.add("/api/datareport/Data/*/Actions/Export");
        //报表模板导入
        innerWhiteUrl.add("/api/datareport/import");
        innerWhiteUrl.add("/api/system/DataInterface/*/Actions/Response");
        innerWhiteUrl.add("/api/system/DataInterface/Actions/GetAuth");
        //swagger3
        innerWhiteUrl.add("/doc.html");
        innerWhiteUrl.add("/webjars/**");
        innerWhiteUrl.add("/api/*/v?/api-docs/**");
        innerWhiteUrl.add("/v?/api-docs/**");
        innerWhiteUrl.add("/swagger-ui/**");
        innerWhiteUrl.add("/swagger-resources/**");
        // Druid Web
        innerWhiteUrl.add("/druid/**");
        
        innerWhiteUrl.add("/csrf");
        innerWhiteUrl.add("/api/oauth/ImageCode/**");
        innerWhiteUrl.add("/api/oauth/getConfig/*");
        innerWhiteUrl.add("/api/oauth/getLoginConfig");
        innerWhiteUrl.add("/api/oauth/getTicketStatus/*");
        innerWhiteUrl.add("/api/oauth/getTicket");
        //扫描登录放行调用接口
        innerWhiteUrl.add("/api/oauth/setCodeCertificateStatus/{ticket}/{status}");
        
        innerWhiteUrl.add("/api/message/ShortLink/**");
        innerWhiteUrl.add("/api/message/WechatOpen/token/**");
        
        //在线表单外链触发接口
        innerWhiteUrl.add("/api/visualdev/ShortLink/**");
        
        //webhook两个接口
        innerWhiteUrl.add("/api/visualdev/Hooks/*");
        innerWhiteUrl.add("/api/visualdev/Hooks/*/params/*");
        innerWhiteUrl.add("/api/workflow/Hooks/*");
        innerWhiteUrl.add("/api/workflow/task/Hooks");
        innerWhiteUrl.add("/api/workflow/Hooks/*/params/*");
        
        innerWhiteUrl.add("/api/system/Location/*");
        innerWhiteUrl.add("/api/*/white/**");
        innerWhiteUrl.add("/api/*/*/white/**");
        //申请租户
        innerWhiteUrl.add("/api/Saas/tenant/applyTenant");
        
        //租户
        innerWhiteUrl.add("/api/Saas/tenant/**");
        //租户验证链接接口
        innerWhiteUrl.add("/api/tenant/analysisUrl");
        //申请租户
        innerWhiteUrl.add("/api/oauth/apply/saas");
        
        //租户验证链接接口
        innerWhiteUrl.add("/api/tenant/analysisUrl");
        //申请租户短信验证码
        innerWhiteUrl.add("/api/oauth/mobilecode/saas");
        
        innerWhiteUrl.add("/api/Saas/tenant/InviteUrl");
        
        innerWhiteUrl.add("/api/system/tenant/saas/inviteurl");
        
        //sso单点登录对接接口
        innerWhiteUrl.add("/api/permission/sso/**");
        
        //开放接口
        innerWhiteUrl.add("/api/system/openapi/**");
    }
    
    protected void excludePath() {
        innerExcludeUrl.clear();
        innerExcludeUrl.add("/favicon.ico");
        innerExcludeUrl.add("/api/message/websocket/*");
    }
    
    protected void whiteIp() {
        innerWhiteIp.clear();
        innerWhiteIp.add("127.0.0.1");
    }
    
    protected void appSecretUrl() {
        innerAppSecretUrl.clear();
    }
    
    protected List<String> filterValue(List<String> list) {
        // 忽略未取到配置的属性占位符
        return list.stream().filter(url -> !url.startsWith("$")).collect(Collectors.toList());
    }
    
}
