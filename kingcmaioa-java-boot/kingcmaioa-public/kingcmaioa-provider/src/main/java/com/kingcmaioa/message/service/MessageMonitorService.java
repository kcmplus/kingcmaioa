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
package com.kingcmaioa.message.service;

import com.kingcmaioa.base.service.SuperService;
import com.kingcmaioa.message.entity.MessageMonitorEntity;
import com.kingcmaioa.message.model.messagemonitor.MessageMonitorPagination;
import com.kingcmaioa.message.model.messagemonitor.MsgAuditVo;
import com.kingcmaioa.message.model.messagemonitor.MsgRecordVo;
import com.kingcmaioa.message.model.messagemonitor.RecordPagination;

import java.util.List;

/**
 * 消息监控 版本： V3.2.0 版权： 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>） 作者： KINGCMAIOA开发平台组 日期： 2022-08-22
 */
public interface MessageMonitorService extends SuperService<MessageMonitorEntity> {
    
    List<MessageMonitorEntity> getList(MessageMonitorPagination messageMonitorPagination);
    
    List<MessageMonitorEntity> getTypeList(MessageMonitorPagination messageMonitorPagination, String dataType);
    
    MessageMonitorEntity getInfo(String id);
    
    void delete(MessageMonitorEntity entity);
    
    /**
     * 删除
     *
     */
    boolean delete(String[] ids);
    
    void create(MessageMonitorEntity entity);
    
    boolean update(String id, MessageMonitorEntity entity);
    
    String userSelectValues(String ids);
    
    void emptyMonitor();
    
    List<MsgRecordVo> getRecordList(String id, RecordPagination pagination);
    
    MsgAuditVo getDataByDay(Integer day);
}
