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
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.entity.AiChatEntity;
import com.kingcmaioa.model.AiChatVo;
import com.kingcmaioa.model.AiForm;
import com.kingcmaioa.model.AiHisVo;
import com.kingcmaioa.model.AiParam;
import com.kingcmaioa.model.chat.MsgEnum;
import com.kingcmaioa.model.chat.SseModel;
import com.kingcmaioa.model.chat.SseUtil;
import com.kingcmaioa.service.AiChatService;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.RandomUtil;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.ThreadPoolExecutorUtil;
import com.kingcmaioa.util.UserProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import java.util.ArrayList;
import java.util.List;

@Tag(name = "对话", description = "Chat")
@RestController
@RequestMapping("/api/ai/Chat")
@RequiredArgsConstructor(onConstructor_ = {@Autowired})
public class AiChatController {
    
    private final AiChatService aiChatService;
    
    //ai助手接口
    @Operation(summary = "发送对话")
    @Parameter(name = "param", description = "对话内容参数")
    @PostMapping("/Send")
    public SseEmitter send(@RequestBody AiParam param) {
        AiForm form = new AiForm();
        if (StringUtil.isNotEmpty(param.getChatId())) {
            form.setId(param.getChatId());
        } else {
            form.setId(param.getChatId());
        }
        form.setFullName("新对话");
        List<AiHisVo> userList = new ArrayList<>();
        AiHisVo user = new AiHisVo();
        user.setType(1);
        user.setContent(param.getKeyword());
        userList.add(user);
        form.setData(userList);
        String chatId = aiChatService.historySave(form);
        
        String id = RandomUtil.uuId();
        SseEmitter emitter = SseUtil.start(id);
        SseModel sseModel = new SseModel();
        sseModel.setChatId(chatId);
        sseModel.setId(id);
        try {
            sseModel.setMsgType(MsgEnum.THINKING.getType());
            sseModel.setContent(MsgEnum.THINKING.getMessage());
            emitter.send(SseEmitter.event().data(JsonUtil.getObjectToString(sseModel)));
        } catch (Exception e) {
            e.getStackTrace();
        }
        sseModel.setKeyword(param.getKeyword());
        sseModel.setToken(UserProvider.getToken());
        SseUtil.setUserMessages(id, sseModel);
        
        ThreadPoolExecutorUtil.getExecutor().execute(() -> aiChatService.send(sseModel));
        return emitter;
    }
    
    /**
     * 更新
     *
     * @param form 模型
     */
    @PutMapping("/history/update/{id}")
    @Operation(summary = "更新")
    @Parameter(name = "form", description = "模型", required = true)
    public ActionResult<String> update(@RequestBody AiForm form, @PathVariable("id") String id) {
        AiChatEntity entity = JsonUtil.getJsonToBean(form, AiChatEntity.class);
        aiChatService.update(id, entity);
        return ActionResult.success(MsgCode.SU004.get());
    }
    
    @Operation(summary = "ai会话列表")
    @GetMapping("/history/list")
    public ActionResult<Object> historyList(Page page) {
        List<AiChatVo> listVo = aiChatService.historyList(page);
        return ActionResult.success(listVo);
    }
    
    @Operation(summary = "ai会话记录")
    @Parameter(name = "id", description = "会话id")
    @GetMapping("/history/get/{id}")
    public ActionResult<Object> historyGet(@PathVariable("id") String id) {
        List<AiHisVo> listVo = aiChatService.historyGet(id);
        return ActionResult.success(listVo);
    }
    
    @Operation(summary = "保存历史记录")
    @Parameter(name = "form", description = "会话信息表单")
    @PostMapping("/history/save")
    public ActionResult<Object> historySave(@RequestBody AiForm form) {
        String chatId = aiChatService.historySave(form);
        return ActionResult.success(MsgCode.SU002.get(), chatId);
    }
    
    @Operation(summary = "删除ai会话")
    @Parameter(name = "form", description = "删除ai会话")
    @DeleteMapping("/history/delete/{id}")
    public ActionResult<Object> historyDelete(@PathVariable("id") String id) {
        AiChatEntity byId = aiChatService.getById(id);
        if (byId != null) {
            aiChatService.delete(id);
            return ActionResult.success(MsgCode.SU003.get());
        }
        return ActionResult.fail(MsgCode.FA003.get());
    }
    
    /**
     * 删除全部会话
     *
     */
    @Operation(summary = "删除全部会话")
    @DeleteMapping("/history/cleanAll")
    public ActionResult<String> clean() {
        aiChatService.deleteAll();
        return ActionResult.success(MsgCode.SU003.get());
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
    
}
