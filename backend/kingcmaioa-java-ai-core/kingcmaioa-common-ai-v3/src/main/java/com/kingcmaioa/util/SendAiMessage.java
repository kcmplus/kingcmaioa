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

import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.constants.AiConstants;
import com.kingcmaioa.exception.DataException;
import com.kingcmaioa.model.ai.AiModel;
import com.kingcmaioa.model.ai.chat.ChatMessage;
import org.apache.commons.lang3.StringUtils;
import org.springframework.ai.chat.messages.Message;
import org.springframework.ai.chat.messages.SystemMessage;
import org.springframework.ai.chat.messages.UserMessage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class SendAiMessage {
    
    private SendAiMessage() {
    }
    
    public static String sendMessage(AiModel aiModel, ChatMessage chatMessage) {
        if (aiModel == null) {
            throw new DataException(MsgCode.SYS180.get());
        }
        String baseUrl = aiModel.getBaseUrl();
        String credential = aiModel.getCredential();
        String model = aiModel.getModel();
        if (StringUtil.isEmpty(baseUrl) || StringUtil.isEmpty(credential) || StringUtil.isEmpty(model)) {
            throw new DataException(MsgCode.SYS185.get());
        }
        try {
            return SendChatMessage.sendMessage(aiModel, chatMessage);
        } catch (Exception e) {
            throw new DataException(MsgCode.SYS186.get());
        }
    }
    
    public static void sendMessageAsync(AiModel aiModel, ChatMessage chatMessage) {
        if (aiModel == null) {
            throw new DataException(MsgCode.SYS180.get());
        }
        String baseUrl = aiModel.getBaseUrl();
        String credential = aiModel.getCredential();
        String model = aiModel.getModel();
        if (StringUtil.isEmpty(baseUrl) || StringUtil.isEmpty(credential) || StringUtil.isEmpty(model)) {
            throw new DataException(MsgCode.SYS185.get());
        }
        try {
            SendChatMessage.sendMessageListAsync(aiModel, chatMessage);
        } catch (Exception e) {
            throw new DataException(MsgCode.SYS186.get());
        }
    }
    
    public static List<String> getSection(String callWord, List<String> textList, AiModel aiModel) {
        if (aiModel == null) {
            throw new DataException(MsgCode.SYS180.get());
        }
        String baseUrl = aiModel.getBaseUrl();
        String credential = aiModel.getCredential();
        String model = aiModel.getModel();
        if (StringUtil.isEmpty(baseUrl) || StringUtil.isEmpty(credential) || StringUtil.isEmpty(model)) {
            throw new DataException(MsgCode.SYS185.get());
        }
        
        List<String> list = new ArrayList<>();
        for (String text : textList) {
            String id = RandomUtil.uuId();
            List<Message> messageList = new ArrayList<>();
            Message sysetm = new SystemMessage(callWord + "。" + String.format(AiConstants.GET_SECTION, id));
            messageList.add(sysetm);
            
            Message user = new UserMessage(text);
            messageList.add(user);
            ChatMessage chatMessage = new ChatMessage();
            chatMessage.setMessageList(messageList);
            String result = sendMessage(aiModel, chatMessage);
            String[] split = result.split(id);
            list.addAll(Arrays.asList(split));
        }
        return list;
    }
    
    public static List<String> getRecommendList(String answer, AiModel aiModel) {
        String propmt = """
                你的任务是根据用户与AI的对话记录，以用户视角，推荐用户有可能紧接着继续询问AI的问题。推荐的问题数量3条。
                ### 对话
                用户：%s
                AI：%s
                
                """.formatted(aiModel.getKeyword(), answer);
        StringBuilder builder = new StringBuilder(propmt);
        ChatMessage chatMessage = new ChatMessage();
        List<Message> messageList = new ArrayList<>();
        if (StringUtils.isNotEmpty(aiModel.getCallWord())) {
            builder.append("### 推荐要求 ").append(aiModel.getCallWord()).append("。\n");
        }
        builder.append("- 如果对话涉及政治敏感、违法违规、暴力伤害、违反公序良俗类内容，你应该拒绝推荐问题。\n");
        builder.append(
                "### 输出格式 正常推荐时： [\"汽车行业热点有哪些\",\"汽车技术科普：混动和增程有啥区别\",\"汽车选车推荐：10-15万家用轿车\"]");
        messageList.add(new SystemMessage(builder.toString()));
        chatMessage.setMessageList(messageList);
        AiModel recommend = new AiModel();
        recommend.setModel(aiModel.getModel());
        recommend.setCredential(aiModel.getCredential());
        recommend.setBaseUrl(aiModel.getBaseUrl());
        recommend.setTemperature(aiModel.getTemperature());
        recommend.setTopP(aiModel.getTopP());
        recommend.setMaxToken(aiModel.getMaxToken());
        List<String> list = new ArrayList<>();
        try {
            String result = sendMessage(recommend, chatMessage);
            int startIndex = result.indexOf("[");
            int endIndex = result.lastIndexOf("]");
            if (startIndex != -1 && endIndex != -1 && startIndex < endIndex) {
                result = result.substring(startIndex, endIndex + 1).trim();
            }
            list.addAll(JsonUtil.getJsonToList(result, String.class));
        } catch (Exception e) {
            e.getStackTrace();
        }
        return list;
    }
    
}
