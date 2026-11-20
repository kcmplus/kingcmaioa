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

import com.lowagie.text.pdf.PdfReader;
import lombok.Cleanup;
import lombok.extern.slf4j.Slf4j;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;

/**
 * PDF工具
 *
 * @author KINGCMAIOA开发平台组
 * @version V5.2.0
 * @copyright 高玥贸易有限公司
 * @date 2025/1/14 15:00
 */
@Slf4j
public class PdfUtil {
    
    private PdfUtil() {
    }
    
    /**
     * 校验pdf文件是否包含js脚本
     **/
    public static boolean containsJavaScript(File file) {
        try {
            return containsJavaScript(Files.readAllBytes(file.toPath()));
        } catch (IOException e) {
            e.getStackTrace();
        }
        return false;
    }
    
    /**
     * 校验pdf文件是否包含js脚本
     **/
    public static boolean containsJavaScript(byte[] filebyte) {
        try {
            @Cleanup PdfReader reader = new PdfReader(filebyte);
            String javaScript = reader.getJavaScript();
            if (StringUtil.isNotEmpty(javaScript)) {
                return true;
            }
        } catch (Exception e) {
            log.error("PDF文档解析失败: {}", e.getMessage());
        }
        return false;
    }
    
    /**
     * 校验pdf文件是否包含js脚本
     **/
    public static boolean containsJavaScript(InputStream inputStream) {
        try {
            @Cleanup PdfReader reader = new PdfReader(inputStream);
            String javaScript = reader.getJavaScript();
            if (StringUtil.isNotEmpty(javaScript)) {
                return true;
            }
        } catch (Exception e) {
            log.error("PDF文档解析失败: {}", e.getMessage());
        }
        return false;
    }
    
}
