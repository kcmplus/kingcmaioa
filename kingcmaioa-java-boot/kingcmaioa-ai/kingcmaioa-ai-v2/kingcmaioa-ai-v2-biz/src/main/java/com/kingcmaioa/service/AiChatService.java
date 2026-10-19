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
import com.kingcmaioa.entity.AiChatEntity;
import com.kingcmaioa.model.AiChatVo;
import com.kingcmaioa.model.AiForm;
import com.kingcmaioa.model.AiHisVo;
import com.kingcmaioa.model.chat.SseModel;

import java.util.List;

/**
 * ai会话服务
 *
 * @author KINGCMAIOA开发平台组
 * @version v5.2.0
 * @copyright 高玥贸易有限公司
 * @date 2024/12/2 10:10:10
 */
public interface AiChatService extends SuperService<AiChatEntity> {
    
    /**
     * ai对话发送
     *
     */
    String send(String keyword);
    
    /**
     * ai对话发送
     *
     */
    void send(SseModel sseModel);
    
    /**
     * ai会话列表
     */
    List<AiChatVo> historyList(Page page);
    
    /**
     * ai会话记录
     */
    List<AiHisVo> historyGet(String id);
    
    /**
     * 会话记录保存
     */
    String historySave(AiForm form);
    
    /**
     * 会话记录保存
     */
    void update(String id, AiChatEntity entity);
    
    /**
     * 删除ai会话记录
     *
     */
    void delete(String id);
    
    void deleteAll();
}
