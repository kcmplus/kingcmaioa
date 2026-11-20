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
import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import com.baomidou.dynamic.datasource.annotation.DSTransactional;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.base.UserInfo;
import com.kingcmaioa.base.controller.SuperController;
import com.kingcmaioa.base.entity.BusinessCategoryEntity;
import com.kingcmaioa.base.model.systemconfig.SysConfigModel;
import com.kingcmaioa.base.service.BusinessCategoryService;
import com.kingcmaioa.base.service.SystemConfigApi;
import com.kingcmaioa.base.vo.PageListVO;
import com.kingcmaioa.base.vo.PaginationVO;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.exception.DataException;
import com.kingcmaioa.message.entity.MessageEntity;
import com.kingcmaioa.message.entity.MessageMonitorEntity;
import com.kingcmaioa.message.entity.MessageTemplateConfigEntity;
import com.kingcmaioa.message.enums.MessageTypeEnum;
import com.kingcmaioa.message.model.message.SendModel;
import com.kingcmaioa.message.model.messagemonitor.MessageMonitorForm;
import com.kingcmaioa.message.model.messagemonitor.MessageMonitorInfoVO;
import com.kingcmaioa.message.model.messagemonitor.MessageMonitorPagination;
import com.kingcmaioa.message.model.messagemonitor.MonitorVo;
import com.kingcmaioa.message.model.messagemonitor.MsgAuditVo;
import com.kingcmaioa.message.model.messagemonitor.MsgDelForm;
import com.kingcmaioa.message.model.messagemonitor.MsgReadModel;
import com.kingcmaioa.message.model.messagemonitor.MsgRecordVo;
import com.kingcmaioa.message.model.messagemonitor.RecordPagination;
import com.kingcmaioa.message.service.MessageMonitorService;
import com.kingcmaioa.message.service.MessageService;
import com.kingcmaioa.message.util.PersonalSwitchUtil;
import com.kingcmaioa.message.util.SentMessageUtil;
import com.kingcmaioa.permission.entity.UserEntity;
import com.kingcmaioa.permission.service.UserService;
import com.kingcmaioa.util.DateUtil;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.RandomUtil;
import com.kingcmaioa.util.UserProvider;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * 消息监控
 *
 * @版本： V3.2.0
 * @版权： 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @作者： KINGCMAIOA开发平台组
 * @日期： 2022-08-22
 */
@Slf4j
@RestController
@RequiredArgsConstructor
@Tag(name = "消息记录", description = "message")
@RequestMapping("/api/message/Monitor")
public class MessageMonitorController extends SuperController<MessageMonitorService, MessageMonitorEntity> {
    
    private final MessageMonitorService monitorService;
    
    private final UserService userService;
    
    private final BusinessCategoryService businessCategoryService;
    
    private final MessageService messageService;
    
    private final SentMessageUtil sentMessageUtil;
    
    private final SystemConfigApi systemConfigApi;
    
    private final PersonalSwitchUtil switchUtil;
    
    /**
     * 系统监控
     *
     * @return ignore
     */
    @Operation(summary = "消息记录列表")
    @GetMapping
    public ActionResult<Object> list(MessageMonitorPagination pagination) {
        List<MessageMonitorEntity> list = monitorService.getList(pagination);
        List<MonitorVo> messageMonitorInfoVOS = list.stream().map(t -> {
            MonitorVo monitorInfoVO = JsonUtil.getJsonToBean(t, MonitorVo.class);
            if (StringUtils.isNotEmpty(t.getMessageType())) {
                String messageType = t.getMessageType();
                MessageTypeEnum byCode = MessageTypeEnum.getByCode(messageType);
                monitorInfoVO.setMessageType(byCode.getMessage());
            }
            
            //业务类别
            String category = t.getCategory();
            if (StringUtils.isNotEmpty(category) && category.contains("[")) {
                List<String> jsonToBean = JsonUtil.getJsonToList(category, String.class);
                List<BusinessCategoryEntity> entities = businessCategoryService.getListByIds(jsonToBean);
                monitorInfoVO.setCategory(entities.stream()
                        .filter(Objects::nonNull)
                        .map(BusinessCategoryEntity::getFullName)
                        .collect(Collectors.joining("-")));
            }
            
            //发送人
            String creatorUserId = t.getCreatorUserId();
            UserEntity info = userService.getInfo(creatorUserId);
            if (BeanUtil.isNotEmpty(info)) {
                monitorInfoVO.setSendUser(info.getRealName() + "/" + info.getAccount());
            }
            
            return monitorInfoVO;
        }).collect(Collectors.toList());
        PageListVO<MonitorVo> vo = new PageListVO<>();
        vo.setList(messageMonitorInfoVOS);
        PaginationVO page = JsonUtil.getJsonToBean(pagination, PaginationVO.class);
        vo.setPagination(page);
        return ActionResult.success(vo);
    }
    
    @Operation(summary = "消息审计")
    @GetMapping("/Info")
    public ActionResult<Object> auditInfo(@RequestParam Integer day) {
        if (day == null || day < 1) {
            return ActionResult.success();
        }
        
        MsgAuditVo vo = monitorService.getDataByDay(day);
        return ActionResult.success(vo);
    }
    
    /**
     * 创建
     *
     * @param messageMonitorForm 消息监控模型
     * @return ignore
     */
    @Operation(summary = ("创建"))
    @PostMapping
    @Parameter(name = "messageMonitorForm", description = "消息监控模型", required = true)
    @SaCheckPermission("msgCenter.msgRecord")
    @DSTransactional
    public ActionResult<Object> create(@RequestBody @Valid MessageMonitorForm messageMonitorForm) throws DataException {
        String mainId = RandomUtil.uuId();
        UserInfo userInfo = UserProvider.getUser();
        MessageMonitorEntity entity = JsonUtil.getJsonToBean(messageMonitorForm, MessageMonitorEntity.class);
        entity.setCreatorTime(DateUtil.getNowDate());
        entity.setCreatorUserId(userInfo.getUserId());
        entity.setId(mainId);
        monitorService.save(entity);
        
        return ActionResult.success(MsgCode.SU001.get());
    }
    
    /**
     * 批量删除
     *
     * @param msgDelForm 消息删除模型
     * @return ignore
     */
    @Operation(summary = ("批量删除"))
    @DeleteMapping("/batchRemove")
    @Parameter(name = "msgDelForm", description = "消息删除模型", required = true)
    @SaCheckPermission("msgCenter.msgRecord")
    @DSTransactional
    public ActionResult<Object> batchRemove(@RequestBody MsgDelForm msgDelForm) {
        boolean flag = monitorService.delete(msgDelForm.getIds());
        return flag ? ActionResult.success(MsgCode.SU003.get()) : ActionResult.fail(MsgCode.FA003.get());
    }
    
    /**
     * 一键清空消息监控记录
     */
    @Operation(summary = "一键清空消息监控记录")
    @SaCheckPermission("msgCenter.msgRecord")
    @DeleteMapping("/empty")
    public ActionResult<Object> deleteHandelLog() {
        monitorService.emptyMonitor();
        return ActionResult.success(MsgCode.SU005.get());
    }
    
    /**
     * 信息
     *
     * @param id 主键
     * @return ignore
     */
    @Operation(summary = "信息")
    @Parameter(name = "id", description = "主键", required = true)
    @SaCheckPermission("msgCenter.msgRecord")
    @GetMapping("/{id}")
    public ActionResult<MessageMonitorInfoVO> info(@PathVariable("id") String id) {
        MessageMonitorEntity entity = monitorService.getInfo(id);
        MessageMonitorInfoVO vo = JsonUtil.getJsonToBean(entity, MessageMonitorInfoVO.class);
        
        return ActionResult.success(vo);
    }
    
    /**
     * 表单信息(详情页)
     *
     * @param id 主键
     * @return ignore
     */
    @Operation(summary = "消息记录详情")
    @Parameter(name = "id", description = "主键", required = true)
    @SaCheckPermission("msgCenter.msgRecord")
    @GetMapping("/detail/{id}")
    public ActionResult<MonitorVo> detailInfo(@PathVariable("id") String id) {
        MessageMonitorEntity entity = monitorService.getInfo(id);
        
        MonitorVo vo = JsonUtil.getJsonToBean(entity, MonitorVo.class);
        String messageType = entity.getMessageType();
        MessageTypeEnum byCode = MessageTypeEnum.getByCode(messageType);
        vo.setMessageType(byCode.getMessage());
        
        //业务类别
        String category = entity.getCategory();
        List<String> jsonToBean = JsonUtil.getJsonToList(category, String.class);
        List<BusinessCategoryEntity> entities = businessCategoryService.getListByIds(jsonToBean);
        vo.setCategory(entities.stream()
                .filter(Objects::nonNull)
                .map(BusinessCategoryEntity::getFullName)
                .collect(Collectors.joining("-")));
        
        //发送人
        String creatorUserId = entity.getCreatorUserId();
        UserEntity info = userService.getInfo(creatorUserId);
        vo.setSendUser(info.getRealName() + "/" + info.getAccount());
        
        //阅读情况
        SysConfigModel configModel = systemConfigApi.list().getData();
        // 开启已读回执
        if (Objects.equals(configModel.getSiteMessageReadReceipt(), 1)) {
            List<MessageEntity> messageEntities = messageService.getListByMonitorId(id);
            if (CollUtil.isNotEmpty(messageEntities)) {
                MsgReadModel msgReadModel = new MsgReadModel();
                List<String> readList = new ArrayList<>();
                List<String> unReadList = new ArrayList<>();
                for (MessageEntity messageEntity : messageEntities) {
                    Integer isRead = messageEntity.getIsRead();
                    String userId = messageEntity.getUserId();
                    UserEntity userEntity = userService.getInfo(userId);
                    if (userEntity != null) {
                        if (isRead != null && (isRead == 1 || isRead == 2)) {
                            readList.add(userEntity.getRealName() + "/" + userEntity.getAccount());
                        } else if (isRead != null && isRead == 0) {
                            unReadList.add(userEntity.getRealName() + "/" + userEntity.getAccount());
                        }
                    }
                }
                msgReadModel.setReadList(readList);
                msgReadModel.setUnReadList(unReadList);
                vo.setReadInfo(msgReadModel);
            }
        }
        return ActionResult.success(vo);
    }
    
    @Operation(summary = "发送记录")
    @Parameter(name = "id", description = "主键", required = true)
    @SaCheckPermission("msgCenter.msgRecord")
    @GetMapping("/{id}/RecordList")
    public ActionResult<PageListVO<MsgRecordVo>> recordList(@PathVariable String id, RecordPagination pagination) {
        List<MsgRecordVo> recordList = monitorService.getRecordList(id, pagination);
        recordList = recordList.stream().peek(t -> {
            String receiveUser = t.getReceiveUser();
            if (StringUtils.isNotBlank(receiveUser)) {
                UserEntity info = userService.getInfo(receiveUser);
                if (info != null) {
                    t.setReceiveUser(info.getRealName() + "/" + info.getAccount());
                }
            }
        }).collect(Collectors.toList());
        PageListVO<MsgRecordVo> vo = new PageListVO<>();
        vo.setList(recordList);
        PaginationVO page = JsonUtil.getJsonToBean(pagination, PaginationVO.class);
        vo.setPagination(page);
        return ActionResult.success(vo);
    }
    
    /**
     * 删除
     *
     * @param id 主键
     * @return ignore
     */
    @DeleteMapping("/{id}")
    @Parameter(name = "id", description = "主键", required = true)
    @SaCheckPermission("msgCenter.msgRecord")
    @DSTransactional
    public ActionResult<Object> delete(@PathVariable("id") String id) {
        MessageMonitorEntity entity = monitorService.getInfo(id);
        if (entity != null) {
            monitorService.delete(entity);
            
        }
        return ActionResult.success(MsgCode.SU003.get());
    }
    
    @PostMapping("/{id}/Retry")
    @Parameter(name = "id", description = "主键", required = true)
    public ActionResult<Object> retry(@PathVariable("id") String id) {
        MessageMonitorEntity entity = monitorService.getInfo(id);
        if (entity != null && StringUtils.isNotEmpty(entity.getRetryJson())) {
            String retryJson = entity.getRetryJson();
            SendModel model = JsonUtil.getJsonToBean(retryJson, SendModel.class);
            List<String> toUserIdsList = model.getToUserIdsList();
            MessageTypeEnum byCode = MessageTypeEnum.getByCode(entity.getMessageType());
            
            MessageTemplateConfigEntity messageTemplateConfigEntity = new MessageTemplateConfigEntity();
            messageTemplateConfigEntity.setTitle(model.getTitle());
            messageTemplateConfigEntity.setMessageType(entity.getMessageType());
            messageTemplateConfigEntity.setCategory(entity.getCategory());
            //获取全局开关
            Map<String, Boolean> globalSwitch = switchUtil.getGlobalSwitch(entity.getCategory());
            if (Boolean.FALSE.equals(globalSwitch.get(entity.getMessageType()))) {
                return ActionResult.fail(MsgCode.FA007.get());
            }
            
            //获取个人开关
            Map<String, Map<String, Boolean>> personSwitch = switchUtil.getPersonSwitch(entity.getCategory(),
                    toUserIdsList);
            // 个人开关过滤用户
            toUserIdsList = sentMessageUtil.getFilterToUserIdsList(toUserIdsList, personSwitch,
                    entity.getMessageType());
            // 全局开关，取到开关未开启，跳过创建
            if (CollUtil.isEmpty(toUserIdsList)) {
                return ActionResult.success(MsgCode.SU005.get());
            }
            //消息监控写入
            MessageMonitorEntity monitorEntity = sentMessageUtil.createMonitor(Integer.parseInt(model.getSendType()),
                    model.getTitle(), model.getUserInfo(), messageTemplateConfigEntity, model.getParameterMap());
            model.setMonitorId(monitorEntity.getId());
            switch (Objects.requireNonNull(byCode)) {
                case MAIL_MESSAGE:
                    sentMessageUtil.sendMail(model);
                    break;
                case SMS_MESSAGE:
                    sentMessageUtil.sendSms(model);
                    break;
                case DING_MESSAGE:
                    sentMessageUtil.sendDingTalk(model);
                    break;
                case QY_MESSAGE:
                    sentMessageUtil.sendQyWebChat(model);
                    break;
                case WEB_HOOK_MESSAGE:
                    sentMessageUtil.sendWebHook(model);
                    break;
                case WECHAT_MESSAGE:
                    sentMessageUtil.sendWXGzhChat(model);
                    break;
                case FEISHU_MESSAGE:
                    sentMessageUtil.sendLark(model);
                    break;
                default:
                    break;
            }
        }
        return ActionResult.success(MsgCode.SU005.get());
    }
    
}
