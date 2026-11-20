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
package com.kingcmaioa.model.ai;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.http.HttpRequest;
import cn.hutool.http.HttpResponse;
import cn.hutool.http.Method;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.constants.AiConstants;
import com.kingcmaioa.exception.DataException;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.flow.AiFlowUtil;
import com.kingcmaioa.util.form.AiFormUtil;
import lombok.Cleanup;

import java.util.ArrayList;
import java.util.List;

public class SendAiMessage {
    
    private SendAiMessage() {
    }
    
    public static String sendMessage(List<Message> messageList, AiModel aiModel) {
        AiSendModel sendModel = new AiSendModel();
        sendModel.setMessages(messageList);
        return sendMessage(sendModel, aiModel);
    }
    
    public static String sendMessage(AiSendModel sendModel, AiModel aiModel) {
        if (aiModel == null) {
            throw new DataException(MsgCode.SYS180.get());
        }
        String baseUrl = aiModel.getBaseUrl();
        String credential = aiModel.getCredential();
        String model = aiModel.getModel();
        sendModel.setModel(model);
        if (StringUtil.isEmpty(baseUrl) || StringUtil.isEmpty(credential) || StringUtil.isEmpty(model)) {
            throw new DataException(MsgCode.SYS185.get());
        }
        AiReceiveModel receiveModel = null;
        try {
            String json = aiHttp(baseUrl, sendModel, credential);
            receiveModel = JsonUtil.getJsonToBean(json, AiReceiveModel.class);
        } catch (Exception e) {
            e.getStackTrace();
        }
        if (receiveModel == null) {
            throw new DataException(MsgCode.SYS187.get());
        }
        
        if (CollUtil.isEmpty(receiveModel.getChoices())) {
            throw new DataException(MsgCode.SYS187.get());
        }
        List<String> list = new ArrayList<>();
        for (Choice choice : receiveModel.getChoices()) {
            if (choice.getMessage() != null && choice.getMessage().getContent() != null) {
                list.add(choice.getMessage().getContent());
            }
        }
        
        return String.join("", list);
    }
    
    public static VisualAiModel generatorModelVO(String prompt, AiModel aiModel) {
        if (aiModel == null) {
            throw new DataException(MsgCode.SYS180.get());
        }
        String baseUrl = aiModel.getBaseUrl();
        String credential = aiModel.getCredential();
        String model = aiModel.getModel();
        if (StringUtil.isEmpty(baseUrl) || StringUtil.isEmpty(credential) || StringUtil.isEmpty(model)) {
            throw new DataException(MsgCode.SYS185.get());
        }
        List<Message> messageList = new ArrayList<>();
        Message sysMessage = new Message();
        sysMessage.setRole(AiConstants.SYSTEM);
        sysMessage.setContent(AiConstants.GEN_MODEL_QUETION);
        messageList.add(sysMessage);
        
        String userTemplate = "当前业务需求是:";
        Message userMessage = new Message();
        userMessage.setRole(AiConstants.USER);
        userMessage.setContent(userTemplate + prompt);
        messageList.add(userMessage);
        
        AiSendModel sendModel = new AiSendModel();
        sendModel.setModel(model);
        sendModel.setMessages(messageList);
        
        String json = aiHttp(baseUrl, sendModel, credential);
        AiReceiveModel receiveModel = JsonUtil.getJsonToBean(json, AiReceiveModel.class);
        if (CollUtil.isEmpty(receiveModel.getChoices())) {
            throw new DataException(MsgCode.SYS187.get());
        }
        VisualAiModel visualAiModel = new VisualAiModel();
        try {
            String result = receiveModel.getChoices().get(0).getMessage().getContent();
            visualAiModel = AiFormUtil.formUtil(result, null, false);
        } catch (Exception e) {
            e.getStackTrace();
        }
        return visualAiModel;
    }
    
    public static FlowAiModel getFlowXml(String prompt, AiModel aiModel) {
        if (aiModel == null) {
            throw new DataException(MsgCode.SYS180.get());
        }
        String baseUrl = aiModel.getBaseUrl();
        String credential = aiModel.getCredential();
        String model = aiModel.getModel();
        if (StringUtil.isEmpty(baseUrl) || StringUtil.isEmpty(credential) || StringUtil.isEmpty(model)) {
            throw new DataException(MsgCode.SYS185.get());
        }
        List<Message> messageList = new ArrayList<>();
        Message sysMessage = new Message();
        sysMessage.setRole(AiConstants.SYSTEM);
        sysMessage.setContent(AiConstants.GEN_FLOW_QUETION);
        messageList.add(sysMessage);
        
        String userTemplate = "当前业务需求是:" + prompt;
        Message userMessage = new Message();
        userMessage.setRole(AiConstants.USER);
        userMessage.setContent(userTemplate);
        messageList.add(userMessage);
        
        AiSendModel sendModel = new AiSendModel();
        sendModel.setModel(model);
        sendModel.setMessages(messageList);
        
        String json = aiHttp(baseUrl, sendModel, credential);
        AiReceiveModel receiveModel = JsonUtil.getJsonToBean(json, AiReceiveModel.class);
        if (CollUtil.isEmpty(receiveModel.getChoices())) {
            throw new DataException(MsgCode.SYS187.get());
        }
        FlowAiModel flowAiModel = new FlowAiModel();
        try {
            String result = receiveModel.getChoices().get(0).getMessage().getContent();
            flowAiModel = AiFlowUtil.getFlowXml(result, null, false);
        } catch (Exception e) {
            e.getStackTrace();
        }
        return flowAiModel;
    }
    
    private static String aiHttp(String baseUrl, AiSendModel body, String credential) {
        HttpRequest request = HttpRequest.of(baseUrl).method(Method.POST);
        request.body(JsonUtil.getObjectToString(body));
        String key = "Bearer " + credential;
        
        request.header("Authorization", key);
        request.setConnectionTimeout(5000);
        request.setReadTimeout(60000);
        try {
            @Cleanup HttpResponse response = request.execute();
            return response.body();
        } catch (Exception e) {
            throw new DataException(MsgCode.SYS187.get());
        }
    }
    
}
