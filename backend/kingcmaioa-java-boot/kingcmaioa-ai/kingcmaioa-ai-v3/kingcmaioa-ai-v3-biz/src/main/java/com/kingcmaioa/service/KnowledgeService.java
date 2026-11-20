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

import com.kingcmaioa.base.Page;
import com.kingcmaioa.base.service.SuperService;
import com.kingcmaioa.entity.KnowledgeEntity;
import com.kingcmaioa.model.knowledge.KnowledgeListVO;
import com.kingcmaioa.model.knowledge.KnowledgeRecall;
import com.kingcmaioa.model.knowledge.KnowledgeSelectorVO;
import com.kingcmaioa.model.knowledge.RecallListVO;

import java.util.List;

/**
 * 知识库信息
 *
 */
public interface KnowledgeService extends SuperService<KnowledgeEntity> {
    
    /**
     * 列表
     */
    List<KnowledgeEntity> getList(Page page);
    
    /**
     * 列表
     */
    List<KnowledgeEntity> getList(List<String> idList);
    
    /**
     * 详情
     */
    KnowledgeEntity getInfo(String id);
    
    /**
     * 新增
     */
    void create(KnowledgeEntity entity);
    
    /**
     * 更新
     */
    void update(String id, KnowledgeEntity entity);
    
    /**
     * 验证名称
     *
     * @param id 对象主键
     */
    boolean isExistByFullName(String fullName, String id);
    
    /**
     * 删除
     */
    void delete(String id);
    
    /**
     * 下拉
     */
    List<KnowledgeSelectorVO> selector(Page page);
    
    /**
     * 关联智能体
     */
    List<KnowledgeListVO> list(String id);
    
    /**
     * 召回测试
     */
    List<RecallListVO> recall(KnowledgeRecall recall);
}
