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
package com.kingcmaioa.model.document;

import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
public class AIDocumentForm {
    
    /**
     * 名称
     */
    private String fullName;
    
    /**
     * 在线url
     */
    private String url;
    
    /**
     * 类型 0.本地 1.在线 2.自定义
     */
    private Integer type;
    
    /**
     * 文档状态
     */
    private Integer state = 0;
    
    /**
     * 知识库主键
     */
    private String knowledgeId;
    
    /**
     * 本地上传的数组
     */
    private List<DocumentFileModel> fileList = new ArrayList<>();
    
    /**
     * 分段设置
     */
    private Integer way;
    
    /**
     * 分段json
     */
    private String wayJson;
}
