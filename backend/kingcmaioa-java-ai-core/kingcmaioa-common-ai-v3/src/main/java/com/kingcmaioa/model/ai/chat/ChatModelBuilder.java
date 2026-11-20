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
package com.kingcmaioa.model.ai.chat;

import com.alibaba.cloud.ai.dashscope.api.DashScopeApi;
import com.alibaba.cloud.ai.dashscope.chat.DashScopeChatModel;
import com.alibaba.cloud.ai.dashscope.chat.DashScopeChatOptions;
import com.alibaba.cloud.ai.dashscope.spec.DashScopeApiSpec;
import io.micrometer.observation.ObservationRegistry;
import com.kingcmaioa.constant.AiSuplierConst;
import com.kingcmaioa.model.ai.AiModel;
import com.kingcmaioa.model.ai.agent.AgentBuilder;
import com.kingcmaioa.model.ai.api.ApiBuilder;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.deepseek.DeepSeekChatModel;
import org.springframework.ai.deepseek.DeepSeekChatOptions;
import org.springframework.ai.deepseek.api.DeepSeekApi;
import org.springframework.ai.model.tool.DefaultToolCallingManager;
import org.springframework.ai.model.tool.ToolCallingChatOptions;
import org.springframework.ai.model.tool.ToolCallingManager;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.ai.openai.OpenAiChatOptions;
import org.springframework.ai.openai.api.OpenAiApi;
import org.springframework.ai.zhipuai.ZhiPuAiChatModel;
import org.springframework.ai.zhipuai.ZhiPuAiChatOptions;
import org.springframework.ai.zhipuai.api.ZhiPuAiApi;
import org.springframework.retry.policy.NeverRetryPolicy;
import org.springframework.retry.support.RetryTemplate;

public class ChatModelBuilder {
    
    private static final RetryTemplate RETRY_TEMPLATE = RetryTemplate.builder()
            .customPolicy(new NeverRetryPolicy())
            .build();
    
    private static final ObservationRegistry OBSERVATION_REGISTRY = ObservationRegistry.NOOP;
    
    private static final DefaultToolCallingManager DEFAULT_TOOL_CALLING_MANAGER = ToolCallingManager.builder().build();
    
    public static <T extends ChatModel> T build(AiModel aiModel) {
        AgentBuilder.processSuplier(aiModel);
        switch (aiModel.getSuplierName()) {
            case AiSuplierConst.NAME_ALIYUN:
                DashScopeApi dashScopeApi = ApiBuilder.build(aiModel);
                DashScopeChatOptions dashScopeChatOptions = buildChatOpions(aiModel);
                return (T) new DashScopeChatModel(dashScopeApi, dashScopeChatOptions, DEFAULT_TOOL_CALLING_MANAGER,
                        RETRY_TEMPLATE, OBSERVATION_REGISTRY);
            case AiSuplierConst.NAME_DEEPSEEK:
                DeepSeekApi deepSeekApi = ApiBuilder.build(aiModel);
                DeepSeekChatOptions deepSeekChatOptions = buildChatOpions(aiModel);
                return (T) new DeepSeekChatModel(deepSeekApi, deepSeekChatOptions, DEFAULT_TOOL_CALLING_MANAGER,
                        RETRY_TEMPLATE, OBSERVATION_REGISTRY);
            case AiSuplierConst.NAME_ZHIPU:
                ZhiPuAiApi zhiPuAiApi = ApiBuilder.build(aiModel);
                ZhiPuAiChatOptions zhiPuAiChatOptions = buildChatOpions(aiModel);
                return (T) new ZhiPuAiChatModel(zhiPuAiApi, zhiPuAiChatOptions, DEFAULT_TOOL_CALLING_MANAGER,
                        RETRY_TEMPLATE, OBSERVATION_REGISTRY);
            default:
                OpenAiApi openAiApi = ApiBuilder.build(aiModel);
                OpenAiChatOptions openAiChatOptions = buildChatOpions(aiModel);
                return (T) new OpenAiChatModel(openAiApi, openAiChatOptions, DEFAULT_TOOL_CALLING_MANAGER,
                        RETRY_TEMPLATE, OBSERVATION_REGISTRY);
            
        }
    }
    
    public static <T extends ToolCallingChatOptions> T buildChatOpions(AiModel aiModel) {
        switch (aiModel.getSuplierName()) {
            case AiSuplierConst.NAME_ALIYUN:
                DashScopeChatOptions dashScopeChatOptions = DashScopeChatOptions.builder()
                        .model(aiModel.getModel())
                        .build();
                if (aiModel.getMaxToken() != null) {
                    dashScopeChatOptions.setMaxTokens(aiModel.getMaxToken());
                }
                if (aiModel.getTemperature() != null) {
                    dashScopeChatOptions.setTemperature(aiModel.getTemperature());
                }
                if (aiModel.getTopP() != null) {
                    dashScopeChatOptions.setTopP(aiModel.getTopP());
                }
                if (aiModel.getEnableSearch() != null) {
                    dashScopeChatOptions.setEnableSearch(aiModel.getEnableSearch());
                    dashScopeChatOptions.setSearchOptions(DashScopeApiSpec.SearchOptions.builder()
                            .forcedSearch(aiModel.getEnableSearch())
                            .enableSource(aiModel.getEnableSearch())
                            .build());
                }
                if (aiModel.getMultiModel() != null) {
                    dashScopeChatOptions.setMultiModel(aiModel.getMultiModel());
                }
                return (T) dashScopeChatOptions;
            case AiSuplierConst.NAME_DEEPSEEK:
                DeepSeekChatOptions deepSeekChatOptions = DeepSeekChatOptions.builder()
                        .model(aiModel.getModel())
                        .build();
                if (aiModel.getMaxToken() != null) {
                    deepSeekChatOptions.setMaxTokens(aiModel.getMaxToken());
                }
                if (aiModel.getTemperature() != null) {
                    deepSeekChatOptions.setTemperature(aiModel.getTemperature());
                }
                if (aiModel.getTopP() != null) {
                    deepSeekChatOptions.setTopP(aiModel.getTopP());
                }
                return (T) deepSeekChatOptions;
            case AiSuplierConst.NAME_ZHIPU:
                ZhiPuAiChatOptions zhiPuAiChatOptions = ZhiPuAiChatOptions.builder()
                        .model(aiModel.getModel())
                        .build();
                if (aiModel.getMaxToken() != null) {
                    zhiPuAiChatOptions.setMaxTokens(aiModel.getMaxToken());
                }
                if (aiModel.getTemperature() != null) {
                    zhiPuAiChatOptions.setTemperature(aiModel.getTemperature());
                }
                if (aiModel.getTopP() != null) {
                    zhiPuAiChatOptions.setTopP(aiModel.getTopP());
                }
                return (T) zhiPuAiChatOptions;
            default:
                OpenAiChatOptions openAiChatOptions = OpenAiChatOptions.builder().model(aiModel.getModel()).build();
                if (aiModel.getMaxToken() != null) {
                    openAiChatOptions.setMaxTokens(aiModel.getMaxToken());
                }
                if (aiModel.getTemperature() != null) {
                    openAiChatOptions.setTemperature(aiModel.getTemperature());
                }
                if (aiModel.getTopP() != null) {
                    openAiChatOptions.setTopP(aiModel.getTopP());
                }
                return (T) openAiChatOptions;
        }
    }
}
