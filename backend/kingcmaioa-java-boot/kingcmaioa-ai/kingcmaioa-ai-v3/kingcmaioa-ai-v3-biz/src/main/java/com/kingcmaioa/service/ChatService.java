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
import com.kingcmaioa.entity.ChatEntity;
import com.kingcmaioa.model.ChatParam;
import com.kingcmaioa.model.SaveModel;
import com.kingcmaioa.model.chat.ChatPage;
import com.kingcmaioa.model.chat.ChatTranslateVO;

import java.util.List;

/**
 * 对话
 *
 */
public interface ChatService extends SuperService<ChatEntity> {
    
    /**
     * 列表
     */
    List<ChatEntity> getList(ChatPage page);
    
    /**
     * 新增
     */
    void create(ChatEntity entity);
    
    /**
     * 更新
     */
    void update(String id, ChatEntity entity);
    
    /**
     * 删除
     */
    void delete(String id);
    
    /**
     * 清空会话
     */
    void deleteAll();
    
    /**
     * 优化提示词
     */
    Object optimize(ChatParam param);
    
    /**
     * 会话列表
     */
    List<ChatEntity> historyList(Page page);
    
    /**
     * 保存历史记录
     */
    void saveHistory(SaveModel saveModel);
    
    /**
     * 消息
     */
    void send(ChatParam param);
    
    /**
     * 翻译
     */
    ChatTranslateVO translate(Page page);
    
}
