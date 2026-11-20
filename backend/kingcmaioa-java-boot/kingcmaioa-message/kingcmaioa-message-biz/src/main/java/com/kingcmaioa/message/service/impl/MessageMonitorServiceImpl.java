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
package com.kingcmaioa.message.service.impl;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.dynamic.datasource.annotation.DSTransactional;
import com.kingcmaioa.base.entity.BusinessCategoryEntity;
import com.kingcmaioa.base.entity.DictionaryDataEntity;
import com.kingcmaioa.base.mapper.BusinessCategoryMapper;
import com.kingcmaioa.base.service.DictionaryDataService;
import com.kingcmaioa.base.service.SuperServiceImpl;
import com.kingcmaioa.constant.KeyConst;
import com.kingcmaioa.message.entity.MessageMonitorEntity;
import com.kingcmaioa.message.entity.MessageRecordEntity;
import com.kingcmaioa.message.enums.BusinessCategoryEnum;
import com.kingcmaioa.message.mapper.MessageMonitorMapper;
import com.kingcmaioa.message.mapper.MessageRecordMapper;
import com.kingcmaioa.message.model.messagemonitor.MessageMonitorPagination;
import com.kingcmaioa.message.model.messagemonitor.MessageTypeModel;
import com.kingcmaioa.message.model.messagemonitor.MsgAuditVo;
import com.kingcmaioa.message.model.messagemonitor.MsgRecordVo;
import com.kingcmaioa.message.model.messagemonitor.MsgTypeInfo;
import com.kingcmaioa.message.model.messagemonitor.NoticeVo;
import com.kingcmaioa.message.model.messagemonitor.RecordPagination;
import com.kingcmaioa.message.service.MessageMonitorService;
import com.kingcmaioa.permission.entity.UserEntity;
import com.kingcmaioa.permission.service.UserService;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.StringUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * 消息监控 版本： V3.2.0 版权： 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>） 作者： KINGCMAIOA开发平台组 日期： 2022-08-22
 */
@Service
@RequiredArgsConstructor
public class MessageMonitorServiceImpl extends SuperServiceImpl<MessageMonitorMapper, MessageMonitorEntity>
        implements MessageMonitorService {
    
    private final UserService userService;
    
    private final MessageRecordMapper messageRecordMapper;
    
    private final MessageMonitorMapper messageMonitorMapper;
    
    private final BusinessCategoryMapper businessCategoryMapper;
    
    private final DictionaryDataService dictionaryDataApi;
    
    @Override
    public List<MessageMonitorEntity> getList(MessageMonitorPagination messageMonitorPagination) {
        return this.baseMapper.getList(messageMonitorPagination);
    }
    
    @Override
    public List<MessageMonitorEntity> getTypeList(MessageMonitorPagination messageMonitorPagination, String dataType) {
        return this.baseMapper.getTypeList(messageMonitorPagination, dataType);
    }
    
    @Override
    public MessageMonitorEntity getInfo(String id) {
        return this.baseMapper.getInfo(id);
    }
    
    @Override
    public void create(MessageMonitorEntity entity) {
        this.save(entity);
    }
    
    @Override
    public boolean update(String id, MessageMonitorEntity entity) {
        entity.setId(id);
        return this.updateById(entity);
    }
    
    @Override
    public void delete(MessageMonitorEntity entity) {
        if (entity != null) {
            this.removeById(entity.getId());
        }
    }
    
    @Override
    @DSTransactional
    public boolean delete(String[] ids) {
        this.baseMapper.delete(ids);
        return true;
    }
    
    @Override
    public void emptyMonitor() {
        this.baseMapper.emptyMonitor();
    }
    
    @Override
    public List<MsgRecordVo> getRecordList(String id, RecordPagination pagination) {
        List<MessageRecordEntity> list = messageRecordMapper.getRecordListByMonitorId(id, pagination);
        return list.stream().map(t -> JsonUtil.getJsonToBean(t, MsgRecordVo.class)).collect(Collectors.toList());
    }
    
    @Override
    public MsgAuditVo getDataByDay(Integer day) {
        MsgAuditVo msgAuditVo = new MsgAuditVo();
        List<MessageMonitorEntity> msgList = messageMonitorMapper.getListByTime(day);
        MsgTypeInfo msgTypeInfo = getDateList(msgList, day);
        long successTime = msgList.stream().filter(t -> Objects.equals(0, t.getStatus())).count();
        long failTime = msgList.stream().filter(t -> Objects.equals(1, t.getStatus())).count();
        long sending = msgList.stream().filter(t -> Objects.equals(2, t.getStatus())).count();
        
        // 公告消息列表
        BusinessCategoryEntity byEncode = businessCategoryMapper.getByEncode(BusinessCategoryEnum.NOTICE.getEnCode());
        List<MessageMonitorEntity> noticeList = msgList.stream()
                .filter(t -> StringUtil.isNotEmpty(t.getCategory()))
                .filter(t -> t.getCategory().contains(byEncode.getId()))
                .collect(Collectors.toList());
        NoticeVo noticeVo = new NoticeVo();
        noticeVo.setSendSuccess(noticeList.stream().filter(t -> Objects.equals(0, t.getStatus())).count());
        noticeVo.setSendFail(noticeList.stream().filter(t -> Objects.equals(1, t.getStatus())).count());
        noticeVo.setSending(noticeList.stream().filter(t -> Objects.equals(2, t.getStatus())).count());
        msgAuditVo.setNoticeInfo(noticeVo);
        msgAuditVo.setSendSuccess(successTime);
        msgAuditVo.setMsgSuccessRate((double) successTime / (msgList.size()) * 100);
        msgAuditVo.setSendFail(failTime);
        msgAuditVo.setSending(sending);
        msgAuditVo.setMsgTypeInfo(msgTypeInfo);
        return msgAuditVo;
    }
    
    /**
     * 用户id转名称(多选)
     */
    @Override
    public String userSelectValues(String ids) {
        if (StringUtil.isEmpty(ids)) {
            return ids;
        }
        if (ids.contains("[")) {
            List<String> nameList = new ArrayList<>();
            List<String> jsonToList = JsonUtil.getJsonToList(ids, String.class);
            for (String userId : jsonToList) {
                UserEntity info = userService.getInfo(userId);
                nameList.add(Objects.nonNull(info) ? info.getRealName() + "/" + info.getAccount() : userId);
            }
            return String.join(";", nameList);
        } else {
            List<String> userInfoList = new ArrayList<>();
            String[] idList = ids.split(",");
            for (String id : idList) {
                UserEntity userEntity = userService.getInfo(id);
                if (ObjectUtil.isNotEmpty(userEntity)) {
                    String info = userEntity.getRealName() + "/" + userEntity.getAccount();
                    userInfoList.add(info);
                }
            }
            return String.join("-", userInfoList);
        }
    }
    
    private MsgTypeInfo getDateList(List<MessageMonitorEntity> msgList, Integer day) {
        MsgTypeInfo msgTypeInfo = new MsgTypeInfo();
        List<String> xAxis = new ArrayList<>();
        LocalDateTime now = LocalDateTime.now();
        String yyyyMMdd = "yyyyMMdd";
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(yyyyMMdd);
        List<MessageTypeModel> modelList = new ArrayList<>();
        for (int i = day - 1; i >= 0; i--) {
            String startDate = now.minusDays(i).format(formatter);
            xAxis.add(startDate);
        }
        List<DictionaryDataEntity> msgSendTypeList = dictionaryDataApi.getListByTypeDataCode(KeyConst.MSG_SEND_TYPE);
        for (DictionaryDataEntity item : msgSendTypeList) {
            MessageTypeModel messageTypeModel = new MessageTypeModel();
            messageTypeModel.setName(item.getFullName());
            //查询各个日期的数据
            List<Long> daliyList = new ArrayList<>();
            for (String xDate : xAxis) {
                daliyList.add(msgList.stream()
                        .filter(t -> t.getSendTime() != null)
                        .filter(t -> item.getEnCode().equals(t.getMessageType()))
                        .filter(t -> xDate.equals(DateUtil.format(t.getSendTime(), yyyyMMdd)))
                        .count());
            }
            messageTypeModel.setData(daliyList);
            modelList.add(messageTypeModel);
        }
        msgTypeInfo.setDateList(xAxis);
        msgTypeInfo.setMsgTypeList(modelList);
        return msgTypeInfo;
    }
}
