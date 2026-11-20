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
package com.kingcmaioa.util;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import com.alibaba.cloud.ai.graph.agent.ReactAgent;
import com.alibaba.cloud.ai.graph.exception.GraphRunnerException;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.model.ai.AiModel;
import com.kingcmaioa.model.ai.agent.AgentBuilder;
import com.kingcmaioa.model.ai.chat.ChatMessage;
import com.kingcmaioa.model.ai.chat.ChatResponse;
import com.kingcmaioa.model.ai.chat.search.SearchInfo;
import com.kingcmaioa.model.ai.chat.search.SearchItem;
import com.kingcmaioa.model.ai.chat.search.SearchResult;
import com.kingcmaioa.tool.ToolCallsModel;
import com.kingcmaioa.tool.ToolModel;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.messages.AssistantMessage;
import org.springframework.ai.chat.messages.Message;
import org.springframework.ai.chat.messages.ToolResponseMessage;
import reactor.core.publisher.Flux;

import java.util.List;
import java.util.Objects;

@Slf4j
public class SendChatMessage {
    
    public static String sendMessage(AiModel aiModel, ChatMessage chatMessage) throws GraphRunnerException {
        ChatResponse response = sendMessageList(aiModel, chatMessage);
        return response.getAnswer();
    }
    
    public static ChatResponse sendMessageList(AiModel aiModel, ChatMessage chatMessage) throws GraphRunnerException {
        List<Message> chatMessageList = chatMessage.getMessageList();
        if (CollUtil.isEmpty(chatMessageList)) {
            return new ChatResponse();
        }
        
        String id = RandomUtil.uuId();
        ReactAgent agent = AgentBuilder.build(id, aiModel, chatMessage);
        
        Flux<Message> flux = agent.streamMessages(chatMessageList);
        
        StringBuilder reasoning = new StringBuilder();
        StringBuilder answer = new StringBuilder();
        
        ChatResponse resultResponse = new ChatResponse();
        
        List<Message> list = flux.collectList().block();
        if (list != null) {
            for (Message msg : list) {
                if (msg instanceof AssistantMessage am) {
                    SearchResult searchResult = JsonUtil.getJsonToBean(am.getMetadata(), SearchResult.class);
                    
                    // 搜索引用
                    SearchInfo searchInfo = searchResult.getSearch_info();
                    if (searchInfo != null) {
                        List<SearchItem> itemList = searchInfo.getSearch_results();
                        if (CollUtil.isNotEmpty(itemList)) {
                            resultResponse.getSearchList().addAll(itemList);
                        }
                    }
                    
                    // 思考内容
                    if (ObjectUtil.isNotEmpty(searchResult.getReasoningContent())) {
                        reasoning.append(searchResult.getReasoningContent());
                    }
                    
                    // 工具调用
                    if (CollUtil.isNotEmpty(am.getToolCalls())) {
                        am.getToolCalls().forEach(tc -> {
                            String toolName = tc.name();
                            if ("read_skill".equals(toolName)) {
                                toolName = JsonUtil.getJsonToBean(tc.arguments(), ToolCallsModel.class).getSkill_name();
                            }
                            ToolModel toolModel = new ToolModel();
                            toolModel.setId(tc.id());
                            toolModel.setFullName(toolName);
                            toolModel.setRequest(tc.arguments());
                            resultResponse.getToolList().add(toolModel);
                        });
                    } else {
                        // 回答内容
                        String text = am.getText();
                        if (ObjectUtil.isNotEmpty(text)) {
                            answer.append(text);
                        }
                    }
                } else if (msg instanceof ToolResponseMessage tm) {
                    for (ToolResponseMessage.ToolResponse toolResponse : tm.getResponses()) {
                        for (ToolModel toolModel : resultResponse.getToolList()) {
                            if (Objects.equals(toolModel.getId(), toolResponse.id())) {
                                toolModel.setResponse(toolResponse.responseData());
                            }
                        }
                    }
                }
            }
        }
        resultResponse.setAnswer(answer.toString());
        resultResponse.setReasoning(reasoning.toString());
        return resultResponse;
    }
    
    public static void sendMessageListAsync(AiModel aiModel, ChatMessage chatMessage) throws GraphRunnerException {
        List<Message> chatMessageList = chatMessage.getMessageList();
        if (CollUtil.isEmpty(chatMessageList)) {
            throw new IllegalArgumentException(MsgCode.SYS191.get());
        }
        
        String id = RandomUtil.uuId();
        ReactAgent agent = AgentBuilder.build(id, aiModel, chatMessage);
        
        Flux<Message> flux = agent.streamMessages(chatMessageList);
        
        StringBuilder reasoning = new StringBuilder();
        StringBuilder answer = new StringBuilder();
        boolean hasStop = chatMessage.getStopConsumer() != null;
        ChatResponse resultResponse = new ChatResponse();
        flux.subscribe(msg -> {
            if (chatMessage.getMessageConsumer() != null) {
                if (!Objects.equals("STOP", msg.getMetadata().get("finishReason"))) {
                    try {
                        chatMessage.getMessageConsumer().accept(msg);
                    } catch (Exception e) {
                        log.error("AI消息回调处理异常：{}", e.getMessage());
                    }
                }
            }
            if (hasStop) {
                if (msg instanceof AssistantMessage am) {
                    SearchResult searchResult = JsonUtil.getJsonToBean(am.getMetadata(), SearchResult.class);
                    
                    // 搜索引用
                    SearchInfo searchInfo = searchResult.getSearch_info();
                    if (searchInfo != null) {
                        List<SearchItem> itemList = searchInfo.getSearch_results();
                        if (CollUtil.isNotEmpty(itemList)) {
                            resultResponse.getSearchList().addAll(itemList);
                        }
                    }
                    
                    // 思考内容
                    if (ObjectUtil.isNotEmpty(searchResult.getReasoningContent())) {
                        reasoning.append(searchResult.getReasoningContent());
                    }
                    
                    // 工具调用
                    if (CollUtil.isNotEmpty(am.getToolCalls())) {
                        am.getToolCalls().forEach(tc -> {
                            String toolName = tc.name();
                            if ("read_skill".equals(toolName)) {
                                toolName = JsonUtil.getJsonToBean(tc.arguments(), ToolCallsModel.class).getSkill_name();
                            }
                            ToolModel toolModel = new ToolModel();
                            toolModel.setId(tc.id());
                            toolModel.setFullName(toolName);
                            toolModel.setRequest(tc.arguments());
                            resultResponse.getToolList().add(toolModel);
                        });
                    } else {
                        // 回答内容
                        String text = am.getText();
                        if (ObjectUtil.isNotEmpty(text)) {
                            answer.append(text);
                        }
                    }
                    
                    if ("STOP".equals(searchResult.getFinishReason())) {
                        resultResponse.setAnswer(answer.toString());
                        resultResponse.setReasoning(reasoning.toString());
                        chatMessage.getStopConsumer().accept(resultResponse);
                    }
                } else if (msg instanceof ToolResponseMessage tm) {
                    for (ToolResponseMessage.ToolResponse toolResponse : tm.getResponses()) {
                        for (ToolModel toolModel : resultResponse.getToolList()) {
                            if (Objects.equals(toolModel.getId(), toolResponse.id())) {
                                toolModel.setResponse(toolResponse.responseData());
                            }
                        }
                    }
                }
            }
        }, (err) -> {
            if (chatMessage.getErrorConsumer() != null) {
                try {
                    chatMessage.getErrorConsumer().accept(err);
                } catch (Exception e) {
                    log.error("AI消息回调错误处理异常：{}", e.getMessage());
                }
            }
        });
    }
    
}
