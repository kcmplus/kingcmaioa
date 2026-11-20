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
package com.kingcmaioa.flowable.model.task;

import lombok.Data;

import java.util.ArrayList;
import java.util.List;

/**
 * 归档模型
 *
 * @author KINGCMAIOAKINGCMAIOA开发组
 * @version 5.0.x
 * @since 2024/5/28 14:16
 */
@Data
public class FileModel {
    
    /**
     * 归档文件夹名称
     */
    public static final String FOLDER_NAME = "流程归档";
    
    /**
     * 归档路径
     */
    private String parentId;
    
    /**
     * 文件名称
     */
    private String filename;
    
    /**
     * 创建人
     */
    private String userId;
    
    /**
     * 分享人
     */
    private List<String> userList = new ArrayList<>();
}
