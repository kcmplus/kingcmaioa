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

import lombok.Cleanup;
import net.lingala.zip4j.ZipFile;
import net.lingala.zip4j.exception.ZipException;
import net.lingala.zip4j.model.ZipParameters;
import net.lingala.zip4j.model.enums.CompressionLevel;
import net.lingala.zip4j.model.enums.CompressionMethod;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;

public class ZipUtil {
    
    private ZipUtil() {
    }
    
    /**
     * 压缩文件
     *
     * @param zipFilePath zip文件
     * @param filePath    文件路径
     * @param newFileName 在zip中的文件名称
     * @throws ZipException
     */
    public static void fileAddToZip(String zipFilePath, String filePath, String newFileName) throws IOException {
        ZipParameters zipParameters = new ZipParameters();
        //设置压缩方法
        zipParameters.setCompressionMethod(CompressionMethod.DEFLATE);
        //设置压缩级别
        zipParameters.setCompressionLevel(CompressionLevel.NORMAL);
        zipParameters.setFileNameInZip(newFileName);
        @Cleanup ZipFile zipFile = new ZipFile(new File(zipFilePath));
        zipFile.addFile(filePath, zipParameters);
    }
    
    /**
     * 压缩文件
     *
     * @param zipFilePath zip文件
     * @param inputStream 文件输入流
     * @param newFileName 在zip中的文件名称
     * @throws ZipException
     */
    public static void fileAddToZip(String zipFilePath, InputStream inputStream, String newFileName)
            throws IOException {
        ZipParameters zipParameters = new ZipParameters();
        //设置压缩方法
        zipParameters.setCompressionMethod(CompressionMethod.DEFLATE);
        //设置压缩级别
        zipParameters.setCompressionLevel(CompressionLevel.NORMAL);
        zipParameters.setFileNameInZip(newFileName);
        @Cleanup ZipFile zipFile = new ZipFile(new File(zipFilePath));
        zipFile.addStream(inputStream, zipParameters);
    }
    
}
