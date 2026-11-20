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

import com.kingcmaioa.base.service.SuperService;
import com.kingcmaioa.entity.AIDocumentEntity;
import com.kingcmaioa.model.document.AIDocumentInfoVO;
import com.kingcmaioa.model.document.TextModel;
import com.kingcmaioa.model.knowledge.KnowledgePage;

import java.util.List;

/**
 * 知识文档
 *
 */
public interface AIDocumentService extends SuperService<AIDocumentEntity> {
    
    /**
     * 列表
     */
    List<AIDocumentEntity> getList(KnowledgePage page);
    
    /**
     * 新增
     */
    void create(AIDocumentEntity entity);
    
    /**
     * 详情
     */
    AIDocumentInfoVO getInfo(String id);
    
    /**
     * 更新
     */
    void update(String id, AIDocumentEntity entity);
    
    /**
     * 分段
     */
    List<TextModel> section(AIDocumentInfoVO form);
    
    /**
     * 学习
     */
    void study(AIDocumentInfoVO form);
    
    /**
     * 删除
     */
    void delete(String id);
    
    /**
     * 获取内容
     */
    String getText(String id);
    
}
