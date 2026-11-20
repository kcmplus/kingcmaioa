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

import com.alibaba.fastjson2.annotation.JSONField;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

import java.io.Serializable;

@Data
public class DocumentUploader implements Serializable {
    
    @Schema(description = "父级id")
    private String parentId;
    
    @JSONField(serialize = false)
    @Schema(description = "文件")
    private MultipartFile file;
    
    @Schema(description = "文件")
    private String fileName;
    
    @Schema(description = "流程任务id")
    private String taskId;
    
    public DocumentUploader(MultipartFile file, String parentId, String taskId) {
        this.file = file;
        this.parentId = parentId;
        this.taskId = taskId;
    }
    
    public DocumentUploader(MultipartFile file, String parentId) {
        this.file = file;
        this.parentId = parentId;
    }
    
    public DocumentUploader() {
    }
    
}
