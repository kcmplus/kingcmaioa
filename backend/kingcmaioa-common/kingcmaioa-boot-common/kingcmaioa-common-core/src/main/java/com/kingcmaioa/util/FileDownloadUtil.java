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

import cn.hutool.core.net.URLEncodeUtil;
import jakarta.servlet.http.HttpServletResponse;
import com.kingcmaioa.constant.GlobalConst;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.http.MediaTypeFactory;
import org.springframework.util.StreamUtils;

import java.io.IOException;
import java.io.InputStream;

@Slf4j
public class FileDownloadUtil {
    
    private FileDownloadUtil() {
    }
    
    /**
     * 下载文件
     *
     * @param fileName 订单信息.pdf
     */
    public static void outFile(InputStream inputStream, String fileName) {
        HttpServletResponse response = ServletUtil.getResponse();
        //设置文件写出头部
        setDownloadHeader(response, fileName);
        //写出文件
        try {
            StreamUtils.copy(inputStream, response.getOutputStream());
        } catch (IOException e) {
            log.error("写出文件失败, {}, {}, {}", fileName, e.getMessage());
        }
    }
    
    /**
     * 下载文件
     *
     * @param bytes
     * @param fileName 订单信息.pdf
     */
    public static void outFile(byte[] bytes, String fileName) {
        HttpServletResponse response = ServletUtil.getResponse();
        //设置文件写出头部
        setDownloadHeader(response, fileName);
        //设置文件大小
        response.setContentLength(bytes.length);
        //写出文件
        try {
            StreamUtils.copy(bytes, response.getOutputStream());
        } catch (IOException e) {
            log.error("写出文件失败, {}, {}, {}", fileName, e.getMessage());
        }
    }
    
    /**
     * 显示文件
     */
    public static void flushFile(InputStream inputStream, String fileName) {
        HttpServletResponse response = ServletUtil.getResponse();
        setFlushHeader(response, fileName);
        //写出文件
        try {
            StreamUtils.copy(inputStream, response.getOutputStream());
        } catch (IOException e) {
            log.error("写出图片失败, {}, {}", fileName, e.getMessage());
        }
    }
    
    /**
     * 显示文件
     */
    public static void flushFile(byte[] bytes, String fileName) {
        if (bytes == null || bytes.length == 0) {
            return;
        }
        HttpServletResponse response = ServletUtil.getResponse();
        setFlushHeader(response, fileName);
        //设置文件大小
        response.setContentLength(bytes.length);
        //写出文件
        try {
            StreamUtils.copy(bytes, response.getOutputStream());
        } catch (IOException e) {
            log.error("写出图片失败, {}, {}", fileName, e.getMessage());
        }
    }
    
    /**
     * 下载文件
     *
     * @param fileName 订单信息.pdf
     */
    public static void setDownloadHeader(HttpServletResponse response, String fileName) {
        //设置文件类型
        setFlushHeader(response, fileName);
        response.setHeader("Content-Disposition",
                "attachment;filename=" + URLEncodeUtil.encode(fileName, GlobalConst.DEFAULT_CHARSET));
    }
    
    /**
     * 下载文件
     *
     * @param fileName 订单信息.pdf
     */
    public static void setFlushHeader(HttpServletResponse response, String fileName) {
        //设置文件类型
        if (fileName != null && MediaTypeFactory.getMediaType(fileName).isPresent()) {
            MediaType mediaType = MediaTypeFactory.getMediaType(fileName).orElse(MediaType.ALL);
            response.setContentType(mediaType.toString());
            // 图片允许浏览器缓存，降低重复打开列表/详情时的出口带宽占用
            if (mediaType.getType() != null && "image".equalsIgnoreCase(mediaType.getType())) {
                response.setHeader("Cache-Control", "private, max-age=86400");
            }
        }
        response.setCharacterEncoding("UTF-8");
    }
    
}
