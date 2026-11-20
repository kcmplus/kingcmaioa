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
package com.kingcmaioa.model.ai.agent;

import cn.hutool.core.collection.CollUtil;
import com.alibaba.cloud.ai.graph.agent.Builder;
import com.alibaba.cloud.ai.graph.agent.ReactAgent;
import com.alibaba.cloud.ai.graph.agent.hook.Hook;
import com.alibaba.cloud.ai.graph.agent.hook.skills.SkillsAgentHook;
import com.alibaba.cloud.ai.graph.skills.registry.SkillRegistry;
import com.alibaba.cloud.ai.graph.skills.registry.classpath.ClasspathSkillRegistry;
import com.kingcmaioa.constant.AiSuplierConst;
import com.kingcmaioa.interceptor.MyStreamingModelInterceptor;
import com.kingcmaioa.model.ai.AiModel;
import com.kingcmaioa.model.ai.chat.ChatMessage;
import com.kingcmaioa.model.ai.chat.ChatModelBuilder;
import com.kingcmaioa.skills.MsgSkillsRegistry;
import com.kingcmaioa.tool.MsgToolCallback;
import com.kingcmaioa.util.StringUtil;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.tool.ToolCallback;

import java.util.ArrayList;
import java.util.List;

public class AgentBuilder {
    
    private static final String SKILLS = "skills";
    
    private static final ClasspathSkillRegistry SKILLS_REGISTRY = ClasspathSkillRegistry.builder()
            .classpathPath(SKILLS)
            .build();
    
    public static ReactAgent build(String id, AiModel aiModel, ChatMessage chatMessage) {
        processSuplier(aiModel);
        List<ToolCallback> toolCallbacks = chatMessage.getToolCallbacks();
        List<ToolCallback> callList = new ArrayList<>();
        if (CollUtil.isNotEmpty(toolCallbacks)) {
            for (ToolCallback toolCallback : toolCallbacks) {
                callList.add(new MsgToolCallback(toolCallback));
            }
        }
        
        List<String> skillNameList = chatMessage.getSkillNameList();
        List<Hook> hookList = new ArrayList<>();
        if (CollUtil.isNotEmpty(skillNameList)) {
            SkillRegistry registry = new MsgSkillsRegistry(id, SKILLS_REGISTRY, skillNameList);
            if (CollUtil.isNotEmpty(registry.listAll())) {
                hookList.add(SkillsAgentHook.builder().skillRegistry(registry).build());
            }
        }
        ChatModel model = ChatModelBuilder.build(aiModel);
        Builder builder = ReactAgent.builder()
                .name("agent")
                .streamingInterceptors(new MyStreamingModelInterceptor())
                .model(model);
        if (CollUtil.isNotEmpty(callList)) {
            builder.tools(callList);
        }
        if (CollUtil.isNotEmpty(hookList)) {
            builder.hooks(hookList);
        }
        return builder.build();
    }
    
    public static void processSuplier(AiModel aiModel) {
        if (StringUtil.isEmpty(aiModel.getSuplierName())) {
            String baseUrl = aiModel.getBaseUrl();
            if (baseUrl.toLowerCase().contains(AiSuplierConst.URL_ALIYUN)) {
                aiModel.setSuplierName(AiSuplierConst.NAME_ALIYUN);
            } else if (baseUrl.toLowerCase().contains(AiSuplierConst.URL_DEEPSEEK)) {
                aiModel.setSuplierName(AiSuplierConst.NAME_DEEPSEEK);
            } else if (baseUrl.toLowerCase().contains(AiSuplierConst.URL_VOLCES)) {
                aiModel.setSuplierName(AiSuplierConst.NAME_VOLCES);
            } else if (baseUrl.toLowerCase().contains(AiSuplierConst.URL_TENCENT)) {
                aiModel.setSuplierName(AiSuplierConst.NAME_TENCENT);
            } else if (baseUrl.toLowerCase().contains(AiSuplierConst.URL_ZHIPU)) {
                aiModel.setSuplierName(AiSuplierConst.NAME_ZHIPU);
            } else {
                aiModel.setSuplierName(AiSuplierConst.NAME_DEFAULT);
            }
        }
    }
    
}
