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

import cn.hutool.core.net.url.UrlBuilder;
import cn.hutool.core.util.ObjectUtil;
import com.kingcmaioa.constant.ConfigConst;
import com.kingcmaioa.constant.TableFieldsNameConst;
import com.kingcmaioa.util.ServletUtil;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.XSSEscape;
import com.kingcmaioa.util.context.RequestContext;
import lombok.Data;
import org.springframework.beans.factory.annotation.Value;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024/3/16 8:47
 */
@Data
public class ConfigValueUtil {
    
    public static final String PREFIX = "config";
    
    @Value("${spring.application.name:KINGCMAIOA}")
    private String applicationName;
    
    /**
     * 数据库备份文件路径
     */
    private String dataBackupFilePath;
    
    /**
     * 临时文件存储路径
     */
    private String temporaryFilePath;
    
    /**
     * 系统文件存储路径
     */
    private String systemFilePath;
    
    /**
     * 文件模板存储路径
     */
    private String templateFilePath;
    
    /**
     * 代码生成临时目录
     */
    private String codeTempPath;
    
    /**
     * vue3代码模板存储路径
     */
    private String templateCodePathVue3;
    
    /**
     * 邮件文件存储路径
     */
    private String emailFilePath;
    
    /**
     * 大屏图片存储目录
     */
    private String biVisualPath;
    
    /**
     * 文档管理存储路径
     */
    private String documentFilePath;
    
    /**
     * 文件在线预览存储pdf
     */
    private String documentPreviewPath;
    
    /**
     * 用户头像存储路径
     */
    private String userAvatarFilePath;
    
    /**
     * AI文件路径
     */
    private String aiFilePath;
    
    /**
     * 项目图标
     */
    private String projectLogoFilePath;
    
    /**
     * 头像
     */
    private String avatarFilePath;
    
    /**
     * AI模型图标
     */
    private String aiModelIconFilePath;
    
    /**
     * 数据库图标
     */
    private String databaseIconFilePath;
    
    /**
     * IM聊天图片+语音存储路径
     */
    private String imContentFilePath;
    
    /**
     * ZIP打包目录
     */
    private String zipPackagePath;
    
    /**
     * 电子签章目录
     */
    private String signaturePath;
    
    /**
     * 允许上传文件类型
     */
    private String allowUploadFileType;
    
    /**
     * 允许图片类型
     */
    private String allowUploadImageType;
    
    /**
     * 允许预览类型
     */
    private String allowPreviewFileType;
    
    /**
     * 预览方式
     */
    private String previewType;
    
    /**
     * 预览方式
     */
    private String kkFileUrl;
    
    /**
     * 前端文件目录
     */
    private String serviceDirectoryPath = ConfigConst.CODE_TEMP_FOLDER;
    
    /**
     * 前端附件文件目录
     */
    private String webAnnexFilePath;
    
    /**
     * ApacheShardingSphere 配置开关
     */
    private boolean shardingSphereEnabled;
    
    /**
     * 多租户启用：true、false
     */
    private boolean multiTenancy;
    
    /**
     * 多租户接口
     */
    private String multiTenancyUrl;
    
    /**
     * 租户版本：1-旧租户，2-新租户
     */
    private Integer multiTenancyVersion = 1;
    
    /**
     * 多租户主应用编码
     */
    private String multiTenancyAppCode;
    
    /**
     * 多租户字段
     */
    private String multiTenantColumn = TableFieldsNameConst.F_TENANT_ID;
    
    /**
     * 多租户登录短信验证接口
     */
    private String multiTenancyOfficialLoginCodeUrl = null;
    
    /**
     * 多租户重置密码短信验证接口
     */
    private String multiTenancyOfficialResetCodeUrl = null;
    
    /**
     * 开启逻辑删除功能
     *
     * @deprecated 已弃用配置, 如需使用逻辑删除请启用mybatis-plus.global-config.db-config.logic-delete-field配置
     */
    @Deprecated
    private boolean enableLogicDelete = false;
    
    /**
     * 扫码登录过期时间
     */
    private Long codeCertificateTimeout = 180L;
    
    /**
     * 逻辑删除字段
     */
    private String logicDeleteColumn = TableFieldsNameConst.F_DELETE_MARK;
    
    /**
     * 版本
     */
    private String softVersion;
    
    /**
     * 推送是否启动：false、true
     */
    private String igexinEnabled;    /**
     * 字段多租户忽略表
     */
    private List<String> multiTenantIgnoreTable = initMultiTenantIgnoreTable();
    
    private String appUpdateContent;
    
    private String appVersion;
    
    /**
     * pc端服务器域名
     */
    private String frontDomain;
    
    /**
     * app端服务器域名
     */
    private String appDomain;
    
    /**
     * 服务器域名
     */
    private String apiDomain;
    
    /**
     * 工作流域名
     */
    private String flowDomain;
    
    /**
     * 报表接口地址
     */
    private String reportDomain;
    
    /**
     * 旧报表接口地址
     */
    private String oldReportDomain;
    
    /**
     * 检查PDF文件安全
     */
    private boolean checkFilePdf;
    
    /**
     * -------------是否开启测试环境，admin账户可以无限登陆，并且无法修改密码-----------
     */
    private String testVersion;
    
    /**
     * -------------是否开启测试环境，admin账户可以无限登陆，并且无法修改密码-----------
     */
    private String ocrUrl;
    
    private String imageFileType;
    
    private String documentFileType;
    
    public String getMultiTenancyOfficialLoginCodeUrl() {
        if (multiTenancyOfficialLoginCodeUrl == null) {
            if (StringUtil.isNotEmpty(multiTenancyUrl)) {
                UrlBuilder urlBuilder1 = UrlBuilder.of(multiTenancyUrl);
                multiTenancyOfficialLoginCodeUrl = String.format("%s://%s:%s/api/Saas/Tenant/LoginSmsCodeCheck/",
                        urlBuilder1.getSchemeWithDefault(), urlBuilder1.getHost(), urlBuilder1.getPortWithDefault());
            } else {
                multiTenancyOfficialLoginCodeUrl = "";
            }
        }
        return multiTenancyOfficialLoginCodeUrl;
    }
    
    public String getMultiTenancyOfficialResetCodeUrl() {
        if (multiTenancyOfficialResetCodeUrl == null) {
            if (StringUtil.isNotEmpty(multiTenancyUrl)) {
                UrlBuilder urlBuilder1 = UrlBuilder.of(multiTenancyUrl);
                multiTenancyOfficialResetCodeUrl = String.format(
                        "%s://%s:%s/api/Saas/Tenant/ResetPasswordSmsCodeCheck/", urlBuilder1.getSchemeWithDefault(),
                        urlBuilder1.getHost(), urlBuilder1.getPortWithDefault());
            } else {
                multiTenancyOfficialResetCodeUrl = "";
            }
        }
        return multiTenancyOfficialResetCodeUrl;
    }
    
    public String getServiceDirectoryPath() {
        String folder =
                StringUtil.isNotEmpty(serviceDirectoryPath) ? serviceDirectoryPath : ConfigConst.CODE_TEMP_FOLDER;
        return getXssPath(folder + "/");
    }
    
    public String getDataBackupFilePath() {
        String folder = StringUtil.isNotEmpty(dataBackupFilePath) ? dataBackupFilePath : ConfigConst.DATA_BACKUP_FOLDER;
        return getXssPath(folder + "/");
    }
    
    public String getTemporaryFilePath() {
        String folder = StringUtil.isNotEmpty(temporaryFilePath) ? temporaryFilePath : ConfigConst.TEMPORARY_FOLDER;
        return getXssPath(folder + "/");
    }
    
    public String getSystemFilePath() {
        String folder = StringUtil.isNotEmpty(systemFilePath) ? systemFilePath : ConfigConst.SYSTEM_FOLDER;
        return getXssPath(folder + "/");
    }
    
    public String getTemplateFilePath() {
        String folder = StringUtil.isNotEmpty(templateFilePath) ? templateFilePath : ConfigConst.TEMPLATE_FOLDER;
        return getXssPath(folder + "/");
    }
    
    public String getCodeTempPath() {
        String folder = StringUtil.isNotEmpty(codeTempPath) ? codeTempPath : ConfigConst.CODE_TEMP_FOLDER;
        return getXssPath(folder + "/");
    }
    
    public String getTemplateCodePathVue3() {
        String folder = StringUtil.isNotEmpty(templateCodePathVue3) ? templateCodePathVue3
                : ConfigConst.TEMPLATEVUE3_CODE_FOLDER;
        return getXssPath(folder + "/");
    }
    
    public String getEmailFilePath() {
        String folder = StringUtil.isNotEmpty(emailFilePath) ? emailFilePath : ConfigConst.EMAIL_FOLDER;
        return getXssPath(folder + "/");
    }
    
    public String getDocumentPreviewPath() {
        String folder =
                StringUtil.isNotEmpty(documentPreviewPath) ? documentPreviewPath : ConfigConst.DOCUMENT_PREVIEW_FOLDER;
        return getXssPath(folder + "/");
    }
    
    public String getUserAvatarFilePath() {
        String folder = StringUtil.isNotEmpty(userAvatarFilePath) ? userAvatarFilePath : ConfigConst.USER_AVATAR_FOLDER;
        return getXssPath(folder + "/");
    }
    
    public String getImContentFilePath() {
        String folder = StringUtil.isNotEmpty(imContentFilePath) ? imContentFilePath : ConfigConst.IM_CONTENT_FOLDER;
        return getXssPath(folder + "/");
    }
    
    public String getDocumentFilePath() {
        String folder = StringUtil.isNotEmpty(documentFilePath) ? documentFilePath : ConfigConst.DOCUMENT_FOLDER;
        return getXssPath(folder + "/");
    }
    
    public String getWebAnnexFilePath() {
        String folder = StringUtil.isNotEmpty(webAnnexFilePath) ? webAnnexFilePath : ConfigConst.WEB_ANNEX_FOLDER;
        return getXssPath(folder + "/");
    }
    
    public String getBiVisualPath() {
        String folder = StringUtil.isNotEmpty(biVisualPath) ? biVisualPath : ConfigConst.BI_VISUAL_FOLDER;
        return getXssPath(folder + "/");
    }
    
    public String getAiFilePath() {
        String folder = StringUtil.isNotEmpty(aiFilePath) ? aiFilePath : ConfigConst.AI_FILE;
        return getXssPath(folder + "/");
    }
    
    public String getProjectLogoFilePath() {
        String folder = StringUtil.isNotEmpty(projectLogoFilePath) ? projectLogoFilePath : ConfigConst.PROJECT_LOGO;
        return getXssPath(folder + "/");
    }
    
    public String getAvatarFilePath() {
        String folder = StringUtil.isNotEmpty(avatarFilePath) ? avatarFilePath : ConfigConst.AVATAR;
        return getXssPath(folder + "/");
    }
    
    public String getAiModelIconFilePath() {
        String folder = StringUtil.isNotEmpty(aiModelIconFilePath) ? aiModelIconFilePath : ConfigConst.AI_MODEL_ICON;
        return getXssPath(folder + "/");
    }
    
    public String getDatabaseIconFilePath() {
        String folder = StringUtil.isNotEmpty(databaseIconFilePath) ? databaseIconFilePath : ConfigConst.DATABASE_ICON;
        return getXssPath(folder + "/");
    }
    
    public String getZipPackagePath() {
        String folder = StringUtil.isNotEmpty(zipPackagePath) ? zipPackagePath : ConfigConst.ZIP_PACKAGE_FOLDER;
        return getXssPath(folder + "/");
    }
    
    public String getSignaturePath() {
        String folder = StringUtil.isNotEmpty(signaturePath) ? signaturePath : ConfigConst.SIGNATURE;
        return getXssPath(folder + "/");
    }
    
    private String getXssPath(String path) {
        return XSSEscape.escapePath(path);
    }
    
    public List<String> getMultiTenantIgnoreTable() {
        return new ArrayList<>(this.multiTenantIgnoreTable);
    }
    
    public void setMultiTenantIgnoreTable(List<String> multiTenantIgnoreTable) {
        initMultiTenantIgnoreTable();
        this.multiTenantIgnoreTable.addAll(multiTenantIgnoreTable);
        // 全部转小写, 对比时也转小写
        this.multiTenantIgnoreTable = this.multiTenantIgnoreTable.stream()
                .map(String::toLowerCase)
                .collect(Collectors.toList());
    }
    
    private List<String> initMultiTenantIgnoreTable() {
        List<String> ignoreTable = this.multiTenantIgnoreTable;
        if (ignoreTable == null) {
            ignoreTable = new ArrayList<>();
        } else {
            ignoreTable.clear();
        }
        ignoreTable.add("dual");
        return ignoreTable;
    }
    
    /**
     * 是否独立域名
     *
     * @return
     */
    public boolean isOwnDomain() {
        String referer = ServletUtil.getHeader("Referer");
        if (StringUtil.isNotEmpty(referer)) {
            String remoteHost = UrlBuilder.of(referer).getHost();
            String apiHost = UrlBuilder.of(RequestContext.isOrignPc() ? this.getFrontDomain() : this.getAppDomain())
                    .getHost();
            return !ObjectUtil.equals(remoteHost, apiHost) && remoteHost.endsWith(apiHost);
        }
        return false;
    }
    

    
}
