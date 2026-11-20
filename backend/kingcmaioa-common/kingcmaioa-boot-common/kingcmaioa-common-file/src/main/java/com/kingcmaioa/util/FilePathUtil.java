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

import com.kingcmaioa.config.ConfigValueUtil;
import com.kingcmaioa.constant.FileTypeConstant;
import com.kingcmaioa.util.context.SpringContext;
import org.springframework.stereotype.Component;

/**
 * @author ：KINGCMAIOA开发平台组
 * @version: V3.1.0
 * @copyright 高玥贸易有限公司
 * @date ：2022/4/26 15:58
 */
@Component
public class FilePathUtil {
    
    private static final ConfigValueUtil CONFIG_VALUE_UTIL = SpringContext.getBean(ConfigValueUtil.class);
    
    private FilePathUtil() {
    }
    
    /**
     * 通过fileType获取文件夹名称
     *
     * @param fileType 文件类型
     * @return
     */
    public static String getFilePath(String fileType) {
        String filePath = fileType;
        //判断是那种类型得到相应的文件夹
        switch (fileType.toLowerCase()) {
            //用户头像存储路径
            case FileTypeConstant.USERAVATAR:
                filePath = CONFIG_VALUE_UTIL.getUserAvatarFilePath();
                break;
            //邮件文件存储路径
            case FileTypeConstant.MAIL:
                filePath = CONFIG_VALUE_UTIL.getEmailFilePath();
                break;
            //前端附件文件目录
            case FileTypeConstant.ANNEX:
                filePath = CONFIG_VALUE_UTIL.getWebAnnexFilePath();
                break;
            case FileTypeConstant.ANNEXPIC:
                filePath = CONFIG_VALUE_UTIL.getWebAnnexFilePath();
                break;
            //IM聊天图片+语音存储路径
            case FileTypeConstant.IM:
                filePath = CONFIG_VALUE_UTIL.getImContentFilePath();
                break;
            //临时文件存储路径
            case FileTypeConstant.WORKFLOW:
                filePath = CONFIG_VALUE_UTIL.getSystemFilePath();
                break;
            //文档管理存储路径
            case FileTypeConstant.DOCUMENT:
                filePath = CONFIG_VALUE_UTIL.getDocumentFilePath();
                break;
            //数据库备份文件路径
            case FileTypeConstant.DATABACKUP:
                filePath = CONFIG_VALUE_UTIL.getDataBackupFilePath();
                break;
            //临时文件存储路径
            case FileTypeConstant.TEMPORARY:
                filePath = CONFIG_VALUE_UTIL.getTemporaryFilePath();
                break;
            //允许上传文件类型
            case FileTypeConstant.ALLOWUPLOADFILETYPE:
                filePath = CONFIG_VALUE_UTIL.getAllowUploadFileType();
                break;
            //文件在线预览存储pdf
            case FileTypeConstant.DOCUMENTPREVIEWPATH:
                filePath = CONFIG_VALUE_UTIL.getDocumentPreviewPath();
                break;
            //文件模板存储路径
            case FileTypeConstant.TEMPLATEFILE:
                filePath = CONFIG_VALUE_UTIL.getTemplateFilePath();
                break;
            //前端文件目录
            case FileTypeConstant.SERVICEDIRECTORY:
                filePath = CONFIG_VALUE_UTIL.getServiceDirectoryPath();
                break;
            // 文档预览
            case FileTypeConstant.DOCUMENTPREVIEW:
                filePath = CONFIG_VALUE_UTIL.getDocumentPreviewPath();
                break;
            //导出
            case FileTypeConstant.EXPORT:
                filePath = CONFIG_VALUE_UTIL.getTemporaryFilePath();
                break;
            // 大屏相关图片
            case FileTypeConstant.BIVISUALPATH:
                filePath = CONFIG_VALUE_UTIL.getBiVisualPath();
                break;
            case FileTypeConstant.CODETEMP:
                filePath = CONFIG_VALUE_UTIL.getCodeTempPath();
                break;
            case FileTypeConstant.TEMPLATECODEPATHV3:
                filePath = CONFIG_VALUE_UTIL.getTemplateCodePathVue3();
                break;
            case FileTypeConstant.FILEZIPDOWNTEMPPATH:
                filePath = CONFIG_VALUE_UTIL.getZipPackagePath();
                break;
            case FileTypeConstant.AIFILE:
                filePath = CONFIG_VALUE_UTIL.getAiFilePath();
                break;
            case FileTypeConstant.PROJECTLOGO:
                filePath = CONFIG_VALUE_UTIL.getProjectLogoFilePath();
                break;
            case FileTypeConstant.AVATAR:
                filePath = CONFIG_VALUE_UTIL.getAvatarFilePath();
                break;
            case FileTypeConstant.AIMODELICON:
                filePath = CONFIG_VALUE_UTIL.getAiModelIconFilePath();
                break;
            case FileTypeConstant.DATABASEICON:
                filePath = CONFIG_VALUE_UTIL.getDatabaseIconFilePath();
                break;
            case FileTypeConstant.SIGNATURE:
                filePath = CONFIG_VALUE_UTIL.getSignaturePath();
                break;
            default:
                break;
        }
        return filePath;
    }
}
