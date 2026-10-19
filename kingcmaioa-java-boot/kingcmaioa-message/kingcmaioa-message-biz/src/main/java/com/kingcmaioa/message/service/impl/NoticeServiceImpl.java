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

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import com.baomidou.dynamic.datasource.annotation.DSTransactional;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.kingcmaioa.base.Pagination;
import com.kingcmaioa.base.UserInfo;
import com.kingcmaioa.base.entity.BusinessCategoryEntity;
import com.kingcmaioa.base.entity.DictionaryDataEntity;
import com.kingcmaioa.base.mapper.DictionaryDataMapper;
import com.kingcmaioa.base.service.BusinessCategoryService;
import com.kingcmaioa.base.service.SuperServiceImpl;
import com.kingcmaioa.base.service.SysconfigService;
import com.kingcmaioa.message.entity.MessageEntity;
import com.kingcmaioa.message.entity.MessageMonitorEntity;
import com.kingcmaioa.message.entity.MessageRecordEntity;
import com.kingcmaioa.message.entity.NoticeEntity;
import com.kingcmaioa.message.enums.BusinessCategoryEnum;
import com.kingcmaioa.message.mapper.MessageMapper;
import com.kingcmaioa.message.mapper.MessageMonitorMapper;
import com.kingcmaioa.message.mapper.MessageRecordMapper;
import com.kingcmaioa.message.mapper.NoticeMapper;
import com.kingcmaioa.message.model.NoticePagination;
import com.kingcmaioa.message.model.message.MessageInfoVO;
import com.kingcmaioa.message.model.message.NoticeVO;
import com.kingcmaioa.message.model.message.PaginationMessage;
import com.kingcmaioa.message.model.message.ReplyUserVo;
import com.kingcmaioa.message.service.NoticeService;
import com.kingcmaioa.message.util.OnlineUserProvider;
import com.kingcmaioa.message.util.PushMessageUtil;
import com.kingcmaioa.message.util.SiteMsgOutChannelMirror;
import com.kingcmaioa.model.SocialsSysConfig;
import com.kingcmaioa.permission.entity.UserEntity;
import com.kingcmaioa.permission.service.UserService;
import com.kingcmaioa.util.DateUtil;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.RandomUtil;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.UserProvider;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * 消息实例
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2023/09/27
 */
@Service
@Slf4j
@RequiredArgsConstructor
public class NoticeServiceImpl extends SuperServiceImpl<NoticeMapper, NoticeEntity> implements NoticeService {
    
    private final UserService userApi;
    
    private final DictionaryDataMapper dictionaryDataMapper;
    
    private final MessageMapper messagereceiveMapper;
    
    private final MessageMonitorMapper messageMonitorMapper;
    
    private final MessageMapper messageMapper;
    
    private final SysconfigService sysconfigService;
    
    private final BusinessCategoryService businessCategoryService;
    
    private final MessageRecordMapper messageRecordMapper;

    private final SiteMsgOutChannelMirror siteMsgOutChannelMirror;
    
    @Override
    public List<NoticeEntity> getNoticeList(NoticePagination pagination) {
        return this.baseMapper.getNoticeList(pagination);
    }
    
    @Override
    public List<NoticeVO> getNoticeList(List<String> list) {
        List<NoticeEntity> dashboardNoticeList = this.getDashboardNoticeList(list);
        List<UserEntity> userList = userApi.getUserName(
                dashboardNoticeList.stream().map(NoticeEntity::getCreatorUserId).collect(Collectors.toList()));
        List<DictionaryDataEntity> noticeType = dictionaryDataMapper.getListByTypeDataCode("NoticeType");
        dashboardNoticeList.forEach(t -> {
            // 转换创建人、发布人
            UserEntity user = userList.stream()
                    .filter(ul -> ul.getId().equals(t.getCreatorUserId()))
                    .findFirst()
                    .orElse(null);
            t.setCreatorUserId(user != null ? user.getRealName() + "/" + user.getAccount() : "");
            if (t.getEnabledMark() != null && t.getEnabledMark() != 0) {
                UserEntity entity = userApi.getInfo(t.getLastModifyUserId());
                t.setLastModifyUserId(entity != null ? entity.getRealName() + "/" + entity.getAccount() : "");
            }
            DictionaryDataEntity dictionaryDataEntity = noticeType.stream()
                    .filter(notice -> notice.getEnCode().equals(t.getCategory()))
                    .findFirst()
                    .orElse(new DictionaryDataEntity());
            t.setCategory(dictionaryDataEntity.getFullName());
        });
        List<NoticeVO> jsonToList = new ArrayList<>();
        dashboardNoticeList.forEach(t -> {
            NoticeVO vo = JsonUtil.getJsonToBean(t, NoticeVO.class);
            vo.setReleaseTime(t.getLastModifyTime() != null ? t.getLastModifyTime().getTime() : null);
            vo.setReleaseUser(t.getLastModifyUserId());
            vo.setCreatorUser(t.getCreatorUserId());
            jsonToList.add(vo);
        });
        return jsonToList;
    }
    
    @Override
    public List<NoticeEntity> getDashboardNoticeList(List<String> typeList) {
        List<NoticeEntity> list = new ArrayList<>(16);
        // 判断哪些消息是自己接收的
        QueryWrapper<MessageEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(MessageEntity::getUserId, UserProvider.getUser().getUserId());
        queryWrapper.lambda().eq(MessageEntity::getType, 1);
        List<MessageEntity> receiveEntities = messagereceiveMapper.selectList(queryWrapper);
        for (MessageEntity messageEntity : receiveEntities) {
            // 得到message
            try {
                NoticeEntity entity = JsonUtil.getJsonToBean(messageEntity.getBodyText(), NoticeEntity.class);
                if (entity != null) {
                    if (StringUtil.isNotEmpty(entity.getId())) {
                        NoticeEntity noticeEntity = this.getInfo(entity.getId());
                        if (noticeEntity != null && (
                                typeList != null && !typeList.isEmpty() && typeList.contains(noticeEntity.getCategory())
                                        || typeList == null || typeList.isEmpty()) && Objects.equals(
                                noticeEntity.getEnabledMark(), 1) && (entity.getExpirationTime() == null
                                || entity.getExpirationTime().getTime() > System.currentTimeMillis())) {
                            noticeEntity.setId(messageEntity.getId());
                            list.add(noticeEntity);
                        }
                    } else {
                        entity.setId(messageEntity.getId());
                        list.add(entity);
                    }
                }
            } catch (Exception e) {
                NoticeEntity noticeEntity = JsonUtil.getJsonToBean(messageEntity, NoticeEntity.class);
                list.add(noticeEntity);
            }
        }
        if (CollUtil.isNotEmpty(list)) {
            list = list.stream()
                    .sorted(Comparator.comparing(NoticeEntity::getLastModifyTime,
                            Comparator.nullsFirst(Comparator.naturalOrder())).reversed())
                    .limit(50)
                    .collect(Collectors.toList());
        }
        return list;
    }
    
    @Override
    public List<MessageEntity> getMessageList3(PaginationMessage pagination) {
        return messagereceiveMapper.getMessageColumnList(pagination);
    }
    
    @Override
    public List<MessageEntity> getMessageList(Pagination pagination) {
        PaginationMessage paginationMessage = BeanUtil.copyProperties(pagination, PaginationMessage.class);
        return this.getMessageList3(paginationMessage);
    }
    
    @Override
    public NoticeEntity getInfo(String id) {
        return this.baseMapper.getInfo(id);
    }
    
    @Override
    public NoticeEntity getInfoDefault(int type) {
        return this.baseMapper.getInfoDefault(type);
    }
    
    @Override
    @DSTransactional
    public void delete(NoticeEntity entity) {
        entity.setEnabledMark(-1);
        this.updateById(entity);
        this.removeById(entity.getId());
    }
    
    @Override
    public void create(NoticeEntity entity) {
        this.baseMapper.create(entity);
    }
    
    @Override
    public boolean update(String id, NoticeEntity entity) {
        return this.baseMapper.update(id, entity);
    }
    
    @Override
    public MessageEntity messageRead(String messageId) {
        
        String userId = UserProvider.getUser().getUserId();
        QueryWrapper<MessageEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(MessageEntity::getUserId, userId).eq(MessageEntity::getId, messageId);
        MessageEntity entity = messageMapper.selectOne(queryWrapper);
        int newIsRead = 1;
        if (entity != null && entity.getIsRead() != 2) {
            if (entity.getType() == 1 && entity.getIsRead() == 0) {
                //系统设置
                SocialsSysConfig socialsConfig = sysconfigService.getSysConfig();
                Integer siteMessageReadReceipt = socialsConfig.getSiteMessageReadReceipt();
                if (null != siteMessageReadReceipt && siteMessageReadReceipt == 1) {
                    String bodyText = entity.getBodyText();
                    // 仅公告类 bodyText 为 {"id":"..."}；业务待办等纯文本不可按 JSON 解析
                    if (StringUtil.isNotEmpty(bodyText) && bodyText.trim().startsWith("{")) {
                        try {
                            Map<String, Object> map = JsonUtil.stringToMap(bodyText);
                            Object idObj = map == null ? null : map.get("id");
                            if (idObj != null) {
                                NoticeEntity info = baseMapper.getInfo(String.valueOf(idObj));
                                if (info != null && info.getReplyType() == 1) {
                                    newIsRead = 2;
                                }
                            }
                        } catch (Exception ignore) {
                            // 非公告 JSON 正文：忽略已读回执扩展逻辑，按普通已读处理
                        }
                    }
                }
                
            }
            
            entity.setIsRead(newIsRead);
            entity.setReadTime(new Date());
            messageMapper.updateById(entity);
        }
        return entity;
        
    }
    
    @Override
    @DSTransactional
    public void messageRead(List<String> idList) {
        messagereceiveMapper.messageRead(idList);
    }
    
    @Override
    @DSTransactional
    public void deleteRecord(List<String> messageIds) {
        messagereceiveMapper.deleteRecord(messageIds);
    }
    
    @Override
    public int getUnreadCount(String userId, String enCode) {
        BusinessCategoryEntity businessCategoryEntity = businessCategoryService.getInfoByEnCode(enCode);
        return messageMapper.getUnReadNum(userId, businessCategoryEntity.getId());
    }
    
    @Override
    @DSTransactional
    public void sentMessage(List<String> toUserIds, String title, String bodyText) {
        messagereceiveMapper.sentMessage(toUserIds, title, bodyText);
    }
    
    @Override
    @DSTransactional
    public void sentMessage(List<String> toUserIds, String title, String bodyText, UserInfo userInfo,
            String messageType, Integer type, String category) {
        //消息监控写入
        MessageMonitorEntity monitorEntity = new MessageMonitorEntity();
        monitorEntity.setId(RandomUtil.uuId());
        monitorEntity.setTitle(title);
        monitorEntity.setStatus(0);
        monitorEntity.setMessageType(messageType);
        monitorEntity.setSendType(0);
        monitorEntity.setCategory(category);
        monitorEntity.setSendTime(DateUtil.getNowDate());
        monitorEntity.setCreatorTime(DateUtil.getNowDate());
        if (userInfo != null) {
            monitorEntity.setCreatorUserId(userInfo.getUserId());
        }
        messageMonitorMapper.insert(monitorEntity);
        MessageEntity messageEntity = new MessageEntity();
        messageEntity.setTitle(title);
        messageEntity.setType(type);
        messageEntity.setFlowType(1);
        messageEntity.setMonitorId(monitorEntity.getId());
        messageEntity.setBodyText(bodyText);
        messageEntity.setCategory(category);
        messageEntity.setIsRead(0);
        messageEntity.setCreatorTime(DateUtil.getNowDate());
        if (userInfo != null) {
            messageEntity.setCreatorUserId(userInfo.getUserId());
        }
        //记录
        MessageRecordEntity messageRecordEntity = new MessageRecordEntity();
        messageRecordEntity.setMonitorId(monitorEntity.getId());
        messageRecordEntity.setSendTime(new Date());
        messageRecordEntity.setStatus(0);
        Map<String, MessageEntity> map = new HashMap<>();
        for (String item : toUserIds) {
            MessageEntity messageEntitys = new MessageEntity();
            BeanUtils.copyProperties(messageEntity, messageEntitys);
            messageEntitys.setId(RandomUtil.uuId());
            messageEntitys.setMonitorId(monitorEntity.getId());
            messageEntitys.setUserId(item);
            messagereceiveMapper.insert(messageEntitys);
            MessageRecordEntity recordEntity = new MessageRecordEntity();
            BeanUtils.copyProperties(messageRecordEntity, recordEntity);
            recordEntity.setId(RandomUtil.uuId());
            recordEntity.setReceiveUser(item);
            messageRecordMapper.insert(recordEntity);
            map.put(messageEntitys.getUserId(), messageEntitys);
            
        }
        PushMessageUtil.pushMessage(map, userInfo, type);
        siteMsgOutChannelMirror.mirrorAsync(toUserIds, title, bodyText);
    }
    
    @Override
    public void logoutWebsocketByToken(String token, String userId) {
        if (StringUtil.isNotEmpty(token)) {
            OnlineUserProvider.removeWebSocketByToken(token.split(","));
        } else {
            OnlineUserProvider.removeWebSocketByUser(userId);
        }
    }
    
    @Override
    public Boolean updateEnabledMark() {
        return this.baseMapper.updateEnabledMark();
    }
    
    @Override
    public List<MessageInfoVO> getUserMessageList() {
        List<MessageInfoVO> listVO = new ArrayList<>();
        PaginationMessage pagination = new PaginationMessage();
        pagination.setPageSize(5);
        pagination.setUserId(UserProvider.getUser().getUserId());
        List<MessageEntity> list = this.getMessageList3(pagination);
        List<UserEntity> userList = userApi.getUserName(
                list.stream().map(MessageEntity::getCreatorUserId).collect(Collectors.toList()));
        List<DictionaryDataEntity> msgSourceTypeList = dictionaryDataMapper.getListByTypeDataCode("msgSourceType");
        
        List<BusinessCategoryEntity> bcList = businessCategoryService.getListByEncodeList(
                Arrays.stream(BusinessCategoryEnum.values())
                        .map(BusinessCategoryEnum::getEnCode)
                        .distinct()
                        .collect(Collectors.toList()));
        list.forEach(t -> {
            MessageInfoVO vo = JsonUtil.getJsonToBean(t, MessageInfoVO.class);
            UserEntity user = userList.stream()
                    .filter(ul -> ul.getId().equals(t.getCreatorUserId()))
                    .findFirst()
                    .orElse(null);
            if (user != null) {
                vo.setReleaseTime(t.getCreatorTime() != null ? t.getCreatorTime().getTime() : null);
                vo.setReleaseUser(user.getRealName() + "/" + user.getAccount());
                vo.setCreatorUser(user.getRealName() + "/" + user.getAccount());
            }
            if (t.getType() != null) {
                msgSourceTypeList.stream()
                        .filter(m -> t.getType().toString().equals(m.getEnCode()))
                        .findFirst()
                        .ifPresent(n -> vo.setTypeName(n.getFullName()));
            }
            BusinessCategoryEntity bEntity = bcList.stream()
                    .filter(m -> t.getCategory().contains(m.getId()))
                    .findFirst()
                    .orElse(null);
            if (bEntity != null) {
                vo.setEnCode(bEntity.getEnCode());
                vo.setTypeName(bEntity.getFullName());
            }
            listVO.add(vo);
        });
        return listVO;
    }
    
    @Override
    public void reply(String id) {
        MessageEntity messageEntity = messageMapper.getInfo(id);
        messageEntity.setIsRead(2);
        messageMapper.updateById(messageEntity);
        
    }
    
    @Override
    public List<ReplyUserVo> getReplyUserList(String id, String keyword) {
        LambdaQueryWrapper<MessageEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.like(MessageEntity::getBodyText, id);
        wrapper.eq(MessageEntity::getIsRead, 2);
        List<MessageEntity> messageEntities = messageMapper.selectList(wrapper);
        List<UserEntity> userEntities = new ArrayList<>();
        if (CollUtil.isNotEmpty(messageEntities)) {
            List<String> collect = messageEntities.stream().map(MessageEntity::getUserId).collect(Collectors.toList());
            userEntities = userApi.getUserList(collect);
        }
        
        return userEntities.stream().map(t -> {
            ReplyUserVo replyUserVo = new ReplyUserVo();
            replyUserVo.setId(t.getId());
            replyUserVo.setReplyUser(t.getRealName() + "/" + t.getAccount());
            replyUserVo.setHeadIcon(t.getHeadIcon());
            List<MessageEntity> collect = messageEntities.stream()
                    .filter(m -> m.getUserId().equals(t.getId()))
                    .collect(Collectors.toList());
            if (CollUtil.isNotEmpty(collect)) {
                replyUserVo.setReplyTime(collect.get(0).getReadTime() != null ? collect.get(0).getReadTime() : null);
            }
            
            replyUserVo.setIsRead(true);
            return replyUserVo;
        }).filter(t -> {
            if (StringUtils.isNotEmpty(keyword)) {
                return t.getReplyUser().contains(keyword);
            }
            return true;
        }).collect(Collectors.toList());
    }
    
    @Override
    public List<NoticeEntity> getBySendId(String sendId) {
        return this.baseMapper.getBySendId(sendId);
    }
}
