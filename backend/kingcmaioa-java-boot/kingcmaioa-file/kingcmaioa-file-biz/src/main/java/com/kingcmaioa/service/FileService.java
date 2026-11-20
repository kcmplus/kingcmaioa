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
package com.kingcmaioa.service;

import com.kingcmaioa.model.Chunk;
import com.kingcmaioa.model.ChunkRes;
import com.kingcmaioa.model.MergeChunkDto;
import com.kingcmaioa.model.PreviewParams;
import com.kingcmaioa.model.UploaderVO;
import org.springframework.web.multipart.MultipartFile;

public interface FileService {
    
    /**
     * 获取上传分类文件夹名称
     *
     */
    String getPath(String type);
    
    /**
     * 获取本地仓储路径
     *
     */
    String getLocalBasePath();
    
    /**
     * 上传文件
     *
     */
    UploaderVO uploadFile(MergeChunkDto mergeChunkDto, MultipartFile file);
    
    /**
     * 分片上传检查
     */
    ChunkRes checkChunk(Chunk chunk);
    
    /**
     * 上传分片文件
     *
     */
    ChunkRes uploadChunk(Chunk chunk, MultipartFile file);
    
    /**
     * 合并分片文件
     */
    UploaderVO mergeChunk(MergeChunkDto mergeChunkDto);
    
    /**
     * 下载文件
     *
     */
    void downloadFile(String encryption, String downName);
    
    /**
     * 文件是否存在
     *
     * @param path 文件夹路径
     */
    boolean fileExists(String path, String fileName);
    
    /**
     * 获取文件预览地址
     *
     */
    String previewFile(PreviewParams previewParams);
    
    /**
     * 输出文件流
     *
     * @param type     图片分类
     * @param fileName 文件名
     */
    void flushFile(String type, String fileName, String securityKey, boolean redirect);
    
}
