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
package com.kingcmaioa.message.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.hutool.core.collection.CollUtil;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.base.UserInfo;
import com.kingcmaioa.base.controller.SuperController;
import com.kingcmaioa.base.entity.BusinessCategoryEntity;
import com.kingcmaioa.base.entity.DictionaryDataEntity;
import com.kingcmaioa.base.service.BusinessCategoryService;
import com.kingcmaioa.base.service.DictionaryDataService;
import com.kingcmaioa.base.service.SysconfigService;
import com.kingcmaioa.base.vo.ListVO;
import com.kingcmaioa.base.vo.PageListVO;
import com.kingcmaioa.base.vo.PaginationVO;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.exception.DataException;
import com.kingcmaioa.message.entity.MessageEntity;
import com.kingcmaioa.message.entity.NoticeEntity;
import com.kingcmaioa.message.enums.BusinessCategoryEnum;
import com.kingcmaioa.message.model.NoticePagination;
import com.kingcmaioa.message.model.message.MessageInfoVO;
import com.kingcmaioa.message.model.message.MessageNoticeVO;
import com.kingcmaioa.message.model.message.MessageRecordForm;
import com.kingcmaioa.message.model.message.NoticeCrForm;
import com.kingcmaioa.message.model.message.NoticeInfoVO;
import com.kingcmaioa.message.model.message.NoticeUpForm;
import com.kingcmaioa.message.model.message.PaginationMessage;
import com.kingcmaioa.message.model.message.ReplyUserVo;
import com.kingcmaioa.message.model.receive.SendTimeModel;
import com.kingcmaioa.message.service.NoticeService;
import com.kingcmaioa.message.util.SendFlowMsgUtil;
import com.kingcmaioa.model.SocialsSysConfig;
import com.kingcmaioa.permission.entity.UserEntity;
import com.kingcmaioa.permission.service.UserService;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.UserProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * 系统公告
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2023/09/27
 */
@Tag(name = "系统公告", description = "Message")
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/message")
public class NoticeController extends SuperController<NoticeService, NoticeEntity> {
    
    private final NoticeService noticeService;
    
    private final SendFlowMsgUtil sendFlowMsgUtil;
    
    private final UserService userApi;
    
    private final DictionaryDataService dictionaryDataApi;
    
    private final SysconfigService sysconfigService;
    
    private final BusinessCategoryService businessCategoryService;
    
    /**
     * 列表（通知公告）
     */
    @Operation(summary = "获取系统公告列表（带分页）")
    @SaCheckPermission("msgCenter.notice")
    @PostMapping("/Notice/List")
    public ActionResult<PageListVO<MessageNoticeVO>> noticeList(@RequestBody NoticePagination pagination) {
        noticeService.updateEnabledMark();
        List<NoticeEntity> list = noticeService.getNoticeList(pagination);
        List<UserEntity> userList = userApi.getUserName(
                list.stream().map(NoticeEntity::getCreatorUserId).collect(Collectors.toList()));
        PaginationVO paginationVO = JsonUtil.getJsonToBean(pagination, PaginationVO.class);
        List<DictionaryDataEntity> noticeType = dictionaryDataApi.getListByTypeDataCode("NoticeType");
        List<MessageNoticeVO> voList = new ArrayList<>();
        // 判断是否过期
        list.forEach(t -> {
            MessageNoticeVO vo = JsonUtil.getJsonToBean(t, MessageNoticeVO.class);
            // 处理是否过期
            if (t.getExpirationTime() != null && t.getEnabledMark() == 1
                    && t.getExpirationTime().getTime() < System.currentTimeMillis()) {
                vo.setEnabledMark(2);
            }
            DictionaryDataEntity dictionaryDataEntity = noticeType.stream()
                    .filter(notice -> notice.getEnCode().equals(t.getCategory()))
                    .findFirst()
                    .orElse(new DictionaryDataEntity());
            vo.setCategory(dictionaryDataEntity.getFullName());
            // 转换创建人、发布人
            UserEntity user = userList.stream()
                    .filter(ul -> ul.getId().equals(t.getCreatorUserId()))
                    .findFirst()
                    .orElse(null);
            vo.setCreatorUser(user != null ? user.getRealName() + "/" + user.getAccount() : "");
            if (t.getEnabledMark() != null && t.getEnabledMark() != 0) {
                UserEntity entity = userApi.getInfo(t.getLastModifyUserId());
                vo.setLastModifyUserId(entity != null ? entity.getRealName() + "/" + entity.getAccount() : "");
                vo.setReleaseTime(t.getLastModifyTime() != null ? t.getLastModifyTime().getTime() : null);
                vo.setReleaseUser(vo.getLastModifyUserId());
            }
            voList.add(vo);
        });
        MessageEntity m = new MessageEntity();
        m.setCreatorTime(new Date());
        return ActionResult.page(voList, paginationVO);
    }
    
    /**
     * 添加系统公告
     *
     * @param noticeCrForm 实体对象
     */
    @Operation(summary = "添加系统公告")
    @Parameter(name = "noticeCrForm", description = "新建系统公告模型", required = true)
    @SaCheckPermission("msgCenter.notice")
    @PostMapping("/Notice")
    public ActionResult<Object> create(@RequestBody @Valid NoticeCrForm noticeCrForm) {
        NoticeEntity entity = JsonUtil.getJsonToBean(noticeCrForm, NoticeEntity.class);
        if (entity.getReplyType() == null) {
            entity.setReplyType(0);
        }
        if (StringUtil.isNotEmpty(entity.getBodyText()) && (entity.getBodyText().contains("&lt;")
                || entity.getBodyText().contains("&amp;lt;"))) {
            return ActionResult.fail(MsgCode.MSERR112.get());
        }
        noticeService.create(entity);
        return ActionResult.success(MsgCode.SU001.get());
    }
    
    /**
     * 修改系统公告
     *
     * @param id            主键值
     * @param messageUpForm 实体对象
     */
    @Operation(summary = "修改系统公告")
    @Parameter(name = "id", description = "主键", required = true)
    @Parameter(name = "messageUpForm", description = "修改系统公告模型", required = true)
    @SaCheckPermission("msgCenter.notice")
    @PutMapping("/Notice/{id}")
    public ActionResult<Object> update(@PathVariable("id") String id, @RequestBody @Valid NoticeUpForm messageUpForm) {
        NoticeEntity entity = JsonUtil.getJsonToBean(messageUpForm, NoticeEntity.class);
        if (entity != null && StringUtil.isNotEmpty(entity.getBodyText()) && (entity.getBodyText().contains("&lt;")
                || entity.getBodyText().contains("&amp;lt;"))) {
            return ActionResult.fail(MsgCode.MSERR112.get());
        }
        boolean flag = noticeService.update(id, entity);
        return flag ? ActionResult.success(MsgCode.SU004.get()) : ActionResult.fail(MsgCode.FA002.get());
    }
    
    /**
     * 信息
     *
     * @param id 主键值
     */
    @Operation(summary = "获取/查看系统公告信息")
    @Parameter(name = "id", description = "主键", required = true)
    @SaCheckPermission("msgCenter.notice")
    @GetMapping("/Notice/{id}")
    public ActionResult<NoticeInfoVO> info(@PathVariable("id") String id) throws DataException {
        NoticeEntity entity = noticeService.getInfo(id);
        NoticeInfoVO vo = null;
        if (entity != null) {
            UserEntity info = userApi.getInfo(entity.getCreatorUserId());
            entity.setCreatorUserId(info != null ? info.getRealName() + "/" + info.getAccount() : "");
            vo = JsonUtil.getJsonToBeanEx(entity, NoticeInfoVO.class);
            vo.setReleaseUser(entity.getCreatorUserId());
            vo.setReleaseTime(entity.getLastModifyTime() != null ? entity.getLastModifyTime().getTime() : null);
            UserEntity userEntity = userApi.getInfo(entity.getLastModifyUserId());
            if (userEntity != null && StringUtil.isNotEmpty(userEntity.getId())) {
                String realName = userEntity.getRealName();
                String account = userEntity.getAccount();
                if (StringUtil.isNotEmpty(realName)) {
                    vo.setReleaseUser(realName + "/" + account);
                }
            }
        }
        //回执
        List<ReplyUserVo> replyUserList = noticeService.getReplyUserList(entity.getId(), "");
        if (CollUtil.isNotEmpty(replyUserList)) {
            vo.setIsReply(true);
        }
        return ActionResult.success(vo);
    }
    
    /**
     * 删除
     *
     * @param id 主键值
     */
    @Operation(summary = "删除系统公告")
    @Parameter(name = "id", description = "主键", required = true)
    @SaCheckPermission("msgCenter.notice")
    @DeleteMapping("/Notice/{id}")
    public ActionResult<Object> delete(@PathVariable("id") String id) {
        NoticeEntity entity = noticeService.getInfo(id);
        if (entity != null) {
            noticeService.delete(entity);
            return ActionResult.success(MsgCode.SU003.get());
        }
        return ActionResult.fail(MsgCode.FA003.get());
    }
    
    /**
     * 发布公告
     *
     * @param id 主键值
     */
    @Operation(summary = "发布系统公告")
    @Parameter(name = "id", description = "主键", required = true)
    @SaCheckPermission("msgCenter.notice")
    @PutMapping("/Notice/{id}/Actions/Release")
    public ActionResult<Object> release(@PathVariable("id") String id, @RequestBody SendTimeModel model) {
        NoticeEntity entity = noticeService.getInfo(id);
        if (entity != null) {
            List<String> userIds = null;
            if (StringUtil.isNotEmpty(entity.getToUserIds())) {
                userIds = Arrays.asList(entity.getToUserIds().split(","));
            } else {
                userIds = userApi.getListId();
            }
            List<String> userIdList = userApi.getUserIdList(userIds);
            if (null != model.getSendTime()) {
                Long sendTime = model.getSendTime();
                Date date = new Date(sendTime);
                boolean b = sendFlowMsgUtil.sentScheduleNotice(userIdList, entity, date);
                if (b) {
                    return ActionResult.success(MsgCode.SU011.get());
                }
                
            } else {
                if (sendFlowMsgUtil.sentNotice(userIdList, entity)) {
                    return ActionResult.success(MsgCode.SU011.get());
                }
            }
            
        }
        return ActionResult.fail(MsgCode.FA011.get());
    }
    //=======================================站内消息、消息中心=================================================
    
    /**
     * 获取消息中心列表
     */
    @Operation(summary = "列表（通知公告/系统消息/私信消息）")
    @GetMapping
    public ActionResult<PageListVO<MessageInfoVO>> messageList(PaginationMessage pagination) {
        List<MessageInfoVO> listVO = new ArrayList<>();
        List<MessageEntity> list = noticeService.getMessageList3(pagination);
        List<UserEntity> userList = userApi.getUserName(
                list.stream().map(MessageEntity::getCreatorUserId).collect(Collectors.toList()));
        List<BusinessCategoryEntity> businessCategoryEntities = businessCategoryService.getListByEncodeList(
                Arrays.stream(BusinessCategoryEnum.values())
                        .map(BusinessCategoryEnum::getEnCode)
                        .distinct()
                        .collect(Collectors.toList()));
        list.forEach(t -> {
            MessageInfoVO vo = JsonUtil.getJsonToBean(t, MessageInfoVO.class);
            for (BusinessCategoryEntity businessCategoryEntity : businessCategoryEntities) {
                if (t.getCategory().contains(businessCategoryEntity.getId())) {
                    String enCode = businessCategoryEntity.getEnCode();
                    vo.setEnCode(enCode);
                    break;
                }
            }
            UserEntity user = userList.stream()
                    .filter(ul -> ul.getId().equals(t.getCreatorUserId()))
                    .findFirst()
                    .orElse(null);
            if (user != null) {
                vo.setReleaseTime(t.getCreatorTime() != null ? t.getCreatorTime().getTime() : null);
                UserEntity entity = userApi.getInfo(t.getCreatorUserId());
                vo.setReleaseUser(entity != null ? entity.getRealName() + "/" + entity.getAccount() : "");
                vo.setCreatorUser(entity != null ? entity.getRealName() + "/" + entity.getAccount() : "");
            }
            listVO.add(vo);
        });
        PaginationVO paginationVO = JsonUtil.getJsonToBean(pagination, PaginationVO.class);
        return ActionResult.page(listVO, paginationVO);
    }
    
    @Operation(summary = "手动回执")
    @PostMapping("/Reply/{id}")
    public ActionResult<Object> reply(@PathVariable String id) {
        noticeService.reply(id);
        return ActionResult.success(MsgCode.SU005.get());
    }
    
    @Operation(summary = "回执用户列表")
    @GetMapping("/Notice/{id}/ReplyUserList")
    public ActionResult<Object> replyUserList(String keyword, @PathVariable String id) {
        List<ReplyUserVo> replyUserList = noticeService.getReplyUserList(id, keyword);
        ListVO<ReplyUserVo> listVO = new ListVO<>();
        listVO.setList(replyUserList);
        return ActionResult.success(listVO);
    }
    
    /**
     * 读取消息
     *
     * @param id 主键值
     */
    @Operation(summary = "读取消息")
    @Parameter(name = "id", description = "主键值", required = true)
    @GetMapping("/ReadInfo/{id}")
    public ActionResult<NoticeInfoVO> readInfo(@PathVariable("id") String id) throws DataException {
        MessageEntity receive = noticeService.messageRead(id);
        NoticeInfoVO vo = JsonUtil.getJsonToBean(receive, NoticeInfoVO.class);
        UserEntity user = userApi.getInfo(receive.getCreatorUserId());
        if (receive.getType() != null && Objects.equals(receive.getType(), 1)) {
            receive.setCreatorUserId(user != null ? user.getRealName() + "/" + user.getAccount() : "");
            receive.setBodyText(receive.getBodyText());
            try {
                NoticeEntity jsonToBean = JsonUtil.getJsonToBean(receive.getBodyText(), NoticeEntity.class);
                if (jsonToBean != null) {
                    vo.setCategory(jsonToBean.getCategory());
                    vo.setCoverImage(jsonToBean.getCoverImage());
                    vo.setExcerpt(jsonToBean.getExcerpt());
                    SocialsSysConfig sysConfig = sysconfigService.getSysConfig();
                    
                    vo.setExpirationTime(
                            jsonToBean.getExpirationTime() != null ? jsonToBean.getExpirationTime().getTime() : null);
                    vo.setFiles(jsonToBean.getFiles());
                    vo.setBodyText(jsonToBean.getBodyText());
                    if (jsonToBean.getId() != null) {
                        NoticeEntity info = noticeService.getInfo(jsonToBean.getId());
                        if (info != null) {
                            vo.setCategory(info.getCategory());
                            vo.setCoverImage(info.getCoverImage());
                            vo.setExcerpt(info.getExcerpt());
                            vo.setExpirationTime(
                                    info.getExpirationTime() != null ? info.getExpirationTime().getTime() : null);
                            vo.setFiles(info.getFiles());
                            vo.setBodyText(info.getBodyText());
                            if (sysConfig.getSiteMessageReadReceipt() != null
                                    && sysConfig.getSiteMessageReadReceipt() == 1 && info.getReplyType() != 0) {
                                vo.setReplyStatus(receive.getIsRead() == 2 ? 2 : 1);
                            }
                        }
                    }
                }
            } catch (Exception e) {
                vo.setBodyText(receive.getBodyText());
            }
            
        }
        vo.setReleaseTime(receive.getCreatorTime() != null ? receive.getCreatorTime().getTime() : null);
        vo.setReleaseUser(user != null ? user.getRealName() + "/" + user.getAccount() : "");
        return ActionResult.success(vo);
    }
    
    /**
     * 全部已读
     *
     * @param pagination 分页模型
     */
    @Operation(summary = "全部已读")
    @Parameter(name = "pagination", description = "分页模型", required = true)
    @PostMapping("/Actions/ReadAll")
    public ActionResult<Object> allRead(@RequestBody PaginationMessage pagination) {
        pagination.setPageSize(-1);
        List<MessageEntity> list = noticeService.getMessageList3(pagination);
        if (list != null && !list.isEmpty()) {
            List<String> idList = list.stream().map(MessageEntity::getId).collect(Collectors.toList());
            if (StringUtil.isNotEmpty(pagination.getIds())) {
                List<String> filterIds = Arrays.asList(pagination.getIds().split(","));
                idList = idList.stream().filter(filterIds::contains).collect(Collectors.toList());
            }
            noticeService.messageRead(idList);
            return ActionResult.success(MsgCode.SU005.get());
        } else {
            return ActionResult.fail(MsgCode.MSERR113.get());
        }
    }
    
    /**
     * app端获取未读数据
     */
    @Operation(summary = "app端获取未读数据")
    @GetMapping("/getUnReadMsgNum")
    public ActionResult<Object> getUnReadMsgNum() {
        Map<String, String> map = new HashMap<>();
        UserInfo userInfo = UserProvider.getUser();
        List<Integer> total = new ArrayList<>();
        List<String> msgList = Arrays.stream(BusinessCategoryEnum.values())
                .map(BusinessCategoryEnum::getEnCode)
                .distinct()
                .collect(Collectors.toList());
        for (String s : msgList) {
            int count = noticeService.getUnreadCount(userInfo.getUserId(), s);
            map.put(s, count + "");
            total.add(count);
        }
        int totalNum = total.stream().mapToInt(Integer::intValue).sum();
        map.put("unReadNum", totalNum + "");
        return ActionResult.success(map);
    }
    
    /**
     * 删除记录
     *
     * @param recordForm 已读模型
     */
    @Operation(summary = "删除消息")
    @Parameter(name = "recordForm", description = "已读模型", required = true)
    @DeleteMapping("/Record")
    public ActionResult<Object> deleteRecord(@RequestBody MessageRecordForm recordForm) {
        String[] id = recordForm.getIds().split(",");
        List<String> list = Arrays.asList(id);
        noticeService.deleteRecord(list);
        return ActionResult.success(MsgCode.SU003.get());
    }
}
