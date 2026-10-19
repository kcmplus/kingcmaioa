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
package com.kingcmaioa.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.base.Page;
import com.kingcmaioa.base.controller.SuperController;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.entity.AgentEntity;
import com.kingcmaioa.entity.ChatEntity;
import com.kingcmaioa.entity.ChatHistoryEntity;
import com.kingcmaioa.enums.MsgEnum;
import com.kingcmaioa.exception.DataException;
import com.kingcmaioa.model.ChatParam;
import com.kingcmaioa.model.SaveModel;
import com.kingcmaioa.model.SseModel;
import com.kingcmaioa.model.chat.ChatForm;
import com.kingcmaioa.model.chat.ChatHistoryListVO;
import com.kingcmaioa.model.chat.ChatListVO;
import com.kingcmaioa.model.chat.ChatTranslateVO;
import com.kingcmaioa.service.AgentService;
import com.kingcmaioa.service.ChatHistoryService;
import com.kingcmaioa.service.ChatService;
import com.kingcmaioa.util.AiLimitUtil;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.RandomUtil;
import com.kingcmaioa.util.SseUtil;
import com.kingcmaioa.util.UserProvider;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import java.util.List;

@Slf4j
@Tag(name = "对话", description = "AgentChart")
@RestController
@RequestMapping("/api/ai/Chat")
@RequiredArgsConstructor
public class ChatController extends SuperController<ChatService, ChatEntity> {
    
    private final ChatService chatService;
    
    private final AgentService agentService;
    
    private final ChatHistoryService chatHistoryService;
    
    /**
     * 新增
     *
     * @param form 模型
     */
    @PostMapping("/history/create")
    @Operation(summary = "新增")
    @Parameter(name = "form", description = "模型", required = true)
    public ActionResult<String> create(@RequestBody ChatForm form) {
        ChatEntity entity = JsonUtil.getJsonToBean(form, ChatEntity.class);
        entity.setId(RandomUtil.uuId());
        chatService.create(entity);
        return ActionResult.success(MsgCode.SU001.get(), entity.getId());
    }
    
    /**
     * 更新
     *
     * @param form 模型
     */
    @PutMapping("/history/update/{id}")
    @Operation(summary = "更新")
    @Parameter(name = "form", description = "模型", required = true)
    public ActionResult<String> update(@RequestBody ChatForm form, @PathVariable("id") String id) {
        ChatEntity entity = JsonUtil.getJsonToBean(form, ChatEntity.class);
        chatService.update(id, entity);
        return ActionResult.success(MsgCode.SU004.get());
    }
    
    /**
     * 会话删除
     *
     * @param id 主键
     */
    @Operation(summary = "会话删除")
    @DeleteMapping("/history/delete/{id}")
    @Parameter(name = "id", description = "主键", required = true)
    public ActionResult<String> delete(@PathVariable("id") String id) {
        chatService.delete(id);
        return ActionResult.success(MsgCode.SU003.get());
    }
    
    /**
     * 会话记录
     *
     */
    @GetMapping("/history/get/{id}")
    @Operation(summary = "会话记录")
    @Parameter(name = "id", description = "主键", required = true)
    public ActionResult<List<ChatHistoryListVO>> getHistory(@PathVariable("id") String id) {
        List<ChatHistoryEntity> historyList = chatHistoryService.getList(id);
        List<ChatHistoryListVO> list = JsonUtil.getJsonToList(historyList, ChatHistoryListVO.class);
        return ActionResult.success(list);
        
    }
    
    /**
     * 会话列表
     *
     */
    @GetMapping("/history/list")
    @Operation(summary = "会话列表")
    public ActionResult<List<ChatListVO>> historyList(Page page) {
        List<ChatEntity> chatList = chatService.historyList(page);
        List<ChatListVO> list = JsonUtil.getJsonToList(chatList, ChatListVO.class);
        return ActionResult.success(list);
    }
    
    /**
     * 保存历史记录
     *
     */
    @Operation(summary = "保存历史记录")
    @PostMapping("/history/save")
    @Parameter(name = "model", description = "模型", required = true)
    public ActionResult<String> saveHistory(@RequestBody SaveModel model) {
        chatService.saveHistory(model);
        return ActionResult.success(MsgCode.SU003.get());
    }
    
    /**
     * 删除全部会话
     *
     */
    @Operation(summary = "删除全部会话")
    @DeleteMapping("/history/cleanAll")
    public ActionResult<String> clean() {
        chatService.deleteAll();
        return ActionResult.success(MsgCode.SU003.get());
    }
    
    /**
     * 优化提示词
     *
     */
    @PostMapping("/Optimize")
    @Operation(summary = "优化提示词")
    @Parameter(name = "param", description = "模型", required = true)
    public ActionResult<Object> optimize(@RequestBody ChatParam param) {
        if (!AiLimitUtil.tryAcquire(UserProvider.getLoginId())) {
            throw new DataException(MsgCode.SYS182.get());
        }
        Object content = chatService.optimize(param);
        return ActionResult.success(content);
    }
    
    /**
     * 聊天
     *
     */
    @PostMapping("/Send")
    @Operation(summary = "聊天")
    @Parameter(name = "param", description = "模型", required = true)
    public SseEmitter send(@RequestBody ChatParam param) {
        if (!AiLimitUtil.tryAcquire(UserProvider.getLoginId())) {
            throw new DataException(MsgCode.SYS182.get());
        }
        boolean isServe = StringUtils.isNotEmpty(param.getAgentId());
        param.setIsServe(isServe);
        if (isServe) {
            AgentEntity entity = agentService.getInfo(param.getAgentId());
            if (entity != null) {
                param.setVersionId(entity.getVersionId());
            }
        }
        param.setId(RandomUtil.uuId());
        if (StringUtils.isEmpty(param.getChatId())) {
            param.setChatId(RandomUtil.uuId());
        }
        SseEmitter emitter = SseUtil.start(param.getId());
        try {
            SseModel sseModel = new SseModel();
            sseModel.setId(param.getId());
            sseModel.setChatId(param.getChatId());
            sseModel.setContent(MsgEnum.THINKING.getMessage());
            sseModel.setMsgType(MsgEnum.THINKING.getType());
            SseUtil.sendMsg(param.getId(), JsonUtil.getObjectToString(sseModel));
        } catch (Exception e) {
            log.error("聊天发送消息异常:{}", e.getMessage());
            e.getStackTrace();
        }
        chatService.send(param);
        return emitter;
    }
    
    /**
     * 关闭
     *
     */
    @GetMapping("/Close/{id}")
    @Operation(summary = "关闭聊天")
    public ActionResult<String> close(@PathVariable("id") String id) {
        SseUtil.closeStream(id);
        return ActionResult.success(MsgCode.SU005.get());
    }
    
    /**
     * 翻译
     *
     */
    @PostMapping("/Translate")
    @Operation(summary = "翻译")
    @Parameter(name = "page", description = "翻译", required = true)
    public ActionResult<ChatTranslateVO> translate(@RequestBody Page page) {
        ChatTranslateVO vo = chatService.translate(page);
        return ActionResult.success(vo);
    }
}
