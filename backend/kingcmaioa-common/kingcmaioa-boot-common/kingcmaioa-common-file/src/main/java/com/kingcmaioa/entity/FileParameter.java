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
package com.kingcmaioa.entity;

import lombok.Data;
import lombok.experimental.Accessors;

@Data
@Accessors(chain = true)
public class FileParameter {
    
    /**
     * 下载的远端路径/上传路径
     */
    private String remotePath;
    
    /**
     * 下载的远端文件名/上传的远端文件名
     */
    private String remoteFileName;
    
    /**
     * 下载到本地的路径
     */
    private String locaFilelPath;
    
    /**
     * 下载的本地文件名/上传源文件名
     */
    private String localFileName;
    
    /**
     * 是否生成缩略图
     */
    private boolean thumbnail;
    
    /**
     * 平台文件类型
     *
     * @see com.kingcmaioa.constant.FileTypeConstant
     */
    private String platformFileType;
    
    /**
     * 递归列出文件夹下的所有文件 列出文件列表时使用
     */
    private boolean recursive;
    
    /**
     * 是否从本地下载
     */
    private boolean orgin;
    
    public FileParameter() {
    }
    
    public FileParameter(String remotePath, String remoteFileName) {
        this.remotePath = remotePath;
        this.remoteFileName = remoteFileName;
    }
}
