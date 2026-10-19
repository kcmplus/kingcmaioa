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

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.kingcmaioa.base.entity.SuperExtendEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 知识文档
 *
 */
@EqualsAndHashCode(callSuper = true)
@Data
@TableName("base_ai_document")
public class AIDocumentEntity extends SuperExtendEntity.SuperExtendDEEntity<String> {
    
    /**
     * 知识库主键
     */
    @TableField("F_KNOWLEDGE_ID")
    private String knowledgeId;
    
    /**
     * 名称
     */
    @TableField("F_FULL_NAME")
    private String fullName;
    
    /**
     * 大小
     */
    @TableField("F_FILE_SIZE")
    private String fileSize;
    
    /**
     * 文件路径
     */
    @TableField("F_FILE_PATH")
    private String filePath;
    
    /**
     * 网页连接
     */
    @TableField("F_URL")
    private String url;
    
    /**
     * 分段数量
     */
    @TableField("F_NUM")
    private Integer num;
    
    /**
     * 分段方式 0.普通 1.语义 2.AI
     */
    @TableField("F_WAY")
    private Integer way;
    
    /**
     * json
     */
    @TableField("F_WAY_JSON")
    private String wayJson;
    
    /**
     * 类型 0.本地 1.在线 2.自定义
     */
    @TableField("F_TYPE")
    private Integer type;
    
    /**
     * 状态
     */
    @TableField("F_STATE")
    private Integer state;
    
}

