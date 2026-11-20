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

import com.kingcmaioa.base.vo.DownloadVO;
import com.kingcmaioa.constant.DbSensitiveConstant;
import com.kingcmaioa.constant.GlobalConst;
import com.kingcmaioa.entity.FileParameter;
import lombok.extern.slf4j.Slf4j;
import org.dromara.x.file.storage.core.FileInfo;
import org.springframework.stereotype.Component;

import java.util.Date;

/**
 * 数据接口文件导入导出
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司（https://www.kcm123.com）
 * @date 2024-06-04
 */
@Component
@Slf4j
public class DataFileExport implements FileExport {
    
    @Override
    public DownloadVO exportFile(Object clazz, String filePath, String fileName, String tableName) {
        fileName = containsSensitive(fileName);
        //model拼凑成Json字符串
        String json = JsonUtil.getObjectToString(clazz);
        if (json == null) {
            json = "";
        }
        //写入到文件中
        /** 2.写入到文件中 */
        fileName += "_" + DateUtil.dateFormatByPattern(new Date(), "yyyyMMddHHmmss") + "." + tableName;
        //是否需要上产到存储空间
        FileInfo fileInfo = FileUploadUtils.uploadFile(new FileParameter(filePath, fileName),
                json.getBytes(GlobalConst.DEFAULT_CHARSET));
        //生成下载下载文件路径
        return DownloadVO.builder()
                .name(fileInfo.getFilename())
                .url(UploaderUtil.uploaderFile(fileInfo.getFilename() + "#" + "export") + "&name=" + fileName)
                .build();
    }
    
    /**
     * 替换敏感字
     *
     * @param fileName
     * @return
     */
    private String containsSensitive(String fileName) {
        if (StringUtil.isNotEmpty(fileName)) {
            String[] split = DbSensitiveConstant.FILE_SENSITIVE.split(",");
            for (String str : split) {
                fileName = fileName.replaceAll(str, "");
            }
        }
        return fileName;
    }
    
}
