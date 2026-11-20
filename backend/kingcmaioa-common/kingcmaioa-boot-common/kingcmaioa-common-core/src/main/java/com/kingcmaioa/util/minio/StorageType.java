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
package com.kingcmaioa.util.minio;

import lombok.Data;

/**
 * 文件储存类型常量类
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司（https://www.kcm123.com）
 * @date 2024-04-06
 */
@Data
public class StorageType {
    
    /**
     * 本地存储
     */
    public static final String STORAGE = "local";
    
    /**
     * Minio存储
     */
    public static final String MINIO = "minio";
    
    /**
     * AliOSS存储
     */
    public static final String ALI_OSS = "aliyun-oss";
    
    /**
     * 七牛云
     */
    public static final String QINIU = "qiniu-kodo";
    
    /**
     * 腾讯云
     */
    public static final String TENCENT = "tencent-cos";
    
    private StorageType() {
    }
    
}
