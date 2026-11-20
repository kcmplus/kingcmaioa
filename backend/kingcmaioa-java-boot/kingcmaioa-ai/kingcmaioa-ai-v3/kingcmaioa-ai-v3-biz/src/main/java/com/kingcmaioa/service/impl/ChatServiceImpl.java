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
package com.kingcmaioa.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.json.JSONUtil;
import com.kingcmaioa.base.Page;
import com.kingcmaioa.base.model.base.SystemBaeModel;
import com.kingcmaioa.base.model.module.ModuleModel;
import com.kingcmaioa.base.service.SuperServiceImpl;
import com.kingcmaioa.config.ConfigValueUtil;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.constants.AiConstants;
import com.kingcmaioa.entity.AgentVersionEntity;
import com.kingcmaioa.entity.ChatEntity;
import com.kingcmaioa.entity.ChatHistoryEntity;
import com.kingcmaioa.entity.DefaultModelEntity;
import com.kingcmaioa.entity.KnowledgeEntity;
import com.kingcmaioa.entity.McpEntity;
import com.kingcmaioa.entity.McpToolEntity;
import com.kingcmaioa.entity.ModelEntity;
import com.kingcmaioa.entity.SkillsEntity;
import com.kingcmaioa.entity.SupplierEntity;
import com.kingcmaioa.entity.ToolEntity;
import com.kingcmaioa.enums.ModelNodeEnum;
import com.kingcmaioa.enums.MsgEnum;
import com.kingcmaioa.exception.DataException;
import com.kingcmaioa.mapper.AgentVersionMapper;
import com.kingcmaioa.mapper.ChatHistoryMapper;
import com.kingcmaioa.mapper.ChatMapper;
import com.kingcmaioa.mapper.DefaultModelMapper;
import com.kingcmaioa.mapper.KnowledgeMapper;
import com.kingcmaioa.mapper.McpMapper;
import com.kingcmaioa.mapper.McpToolMapper;
import com.kingcmaioa.mapper.ModelMapper;
import com.kingcmaioa.mapper.SkillsMapper;
import com.kingcmaioa.mapper.SupplierMapper;
import com.kingcmaioa.mapper.ToolMapper;
import com.kingcmaioa.model.ChatParam;
import com.kingcmaioa.model.SaveModel;
import com.kingcmaioa.model.SseModel;
import com.kingcmaioa.model.agent.AgentChatModel;
import com.kingcmaioa.model.agent.AgentKnowledgeModel;
import com.kingcmaioa.model.agent.AgentSkillModel;
import com.kingcmaioa.model.ai.AiModel;
import com.kingcmaioa.model.ai.chat.ChatMessage;
import com.kingcmaioa.model.ai.chat.ChatResponse;
import com.kingcmaioa.model.ai.chat.ToolResponse;
import com.kingcmaioa.model.chat.ChatPage;
import com.kingcmaioa.model.chat.ChatTranslateVO;
import com.kingcmaioa.model.knowledge.KnowledgeRecall;
import com.kingcmaioa.model.knowledge.RecallListVO;
import com.kingcmaioa.permission.model.authorize.AuthorizeVO;
import com.kingcmaioa.permission.service.AuthorizeService;
import com.kingcmaioa.service.ChatService;
import com.kingcmaioa.tool.McpJsonModel;
import com.kingcmaioa.tool.McpUtil;
import com.kingcmaioa.tool.ToolCallsModel;
import com.kingcmaioa.tool.ToolModel;
import com.kingcmaioa.tool.ToolUtil;
import com.kingcmaioa.tool.util.KingcmaioaActionUtil;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.SearchUtil;
import com.kingcmaioa.util.SendAiMessage;
import com.kingcmaioa.util.SseUtil;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.UserProvider;
import com.kingcmaioa.util.context.RequestContext;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.ai.chat.messages.AssistantMessage;
import org.springframework.ai.chat.messages.Message;
import org.springframework.ai.chat.messages.SystemMessage;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.tool.ToolCallback;
import org.springframework.stereotype.Service;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.StringJoiner;
import java.util.function.Consumer;
import java.util.stream.Collectors;

/**
 * 对话
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class ChatServiceImpl extends SuperServiceImpl<ChatMapper, ChatEntity> implements ChatService {
    
    private final SearchUtil searchUtil;
    
    private final ModelMapper modelMapper;
    
    private final ToolMapper toolMapper;
    
    private final McpMapper mcpMapper;
    
    private final McpToolMapper mcpToolMapper;
    
    private final SkillsMapper skillsMapper;
    
    private final ConfigValueUtil configValueUtil;
    
    private final SupplierMapper supplierMapper;
    
    private final KnowledgeMapper knowledgeMapper;
    
    private final DefaultModelMapper defaultModelMapper;
    
    private final AgentVersionMapper agentVersionMapper;
    
    private final ChatHistoryMapper chatHistoryMapper;
    
    private final AuthorizeService authorizeService;
    
    @Override
    public List<ChatEntity> getList(ChatPage page) {
        return this.baseMapper.getList(page);
    }
    
    @Override
    public void create(ChatEntity entity) {
        this.baseMapper.create(entity);
    }
    
    @Override
    public void update(String id, ChatEntity entity) {
        this.baseMapper.update(id, entity);
    }
    
    @Override
    public void delete(String id) {
        ChatEntity entity = this.baseMapper.selectById(id);
        if (entity != null) {
            this.baseMapper.deleteById(entity);
        }
        chatHistoryMapper.delete(id);
    }
    
    @Override
    public void deleteAll() {
        List<ChatEntity> list = historyList(new Page());
        if (!list.isEmpty()) {
            this.baseMapper.deleteByIds(list);
        }
    }
    
    @Override
    public Object optimize(ChatParam param) {
        
        DefaultModelEntity defaultModelEntity = defaultModelMapper.getInfo(ModelNodeEnum.ROLE.getCode());
        
        if (defaultModelEntity == null) {
            throw new DataException(MsgCode.FA001.get());
        }
        
        ModelEntity model = modelMapper.getEnabledMarkInfo(defaultModelEntity.getModelId());
        
        SupplierEntity supplier = supplierMapper.getEnabledMarkInfo(model.getSupplierId());
        
        String configJson = defaultModelEntity.getConfigJson();
        AiModel configModel =
                StringUtils.isNotEmpty(configJson) ? JsonUtil.getJsonToBean(configJson, AiModel.class) : new AiModel();
        
        AiModel aiModel = new AiModel();
        aiModel.setModel(model.getModels());
        aiModel.setCredential(supplier.getCredential());
        aiModel.setBaseUrl(supplier.getUrl());
        aiModel.setMaxToken(configModel.getMaxToken());
        aiModel.setThreshold(configModel.getThreshold());
        aiModel.setTopP(configModel.getTopP());
        
        List<Message> messageList = new ArrayList<>();
        messageList.add(new SystemMessage(AiConstants.GET_ROLE_PROMPT));
        String userMsg = "【原始模板】:%s \n" + "【优化要求】:%s";
        messageList.add(new UserMessage(String.format(userMsg, param.getCallWord(), param.getKeyword())));
        
        ChatMessage chatMessage = new ChatMessage();
        chatMessage.setMessageList(messageList);
        
        return SendAiMessage.sendMessage(aiModel, chatMessage);
    }
    
    @Override
    public List<ChatEntity> historyList(Page page) {
        return this.baseMapper.chatList(page);
    }
    
    @Override
    public void saveHistory(SaveModel saveModel) {
        String chatId = saveModel.getChatId();
        Integer type = saveModel.getType();
        String fullName = saveModel.getFullName();
        String keyword = saveModel.getKeyword();
        String contentList = saveModel.getContentList();
        List<ToolModel> knowledgeList = saveModel.getKnowledgeList();
        List<ToolModel> mcpList = saveModel.getMcpList();
        List<ToolModel> skillsList = saveModel.getSkillsList();
        List<ToolModel> toolList = saveModel.getToolList();
        if (Boolean.TRUE.equals(saveModel.getIsServe())) {
            ChatEntity chat = this.getById(chatId);
            if (chat == null) {
                chat = new ChatEntity();
                chat.setId(chatId);
                chat.setFullName(fullName);
                create(chat);
            }
        }
        ChatHistoryEntity history = new ChatHistoryEntity();
        history.setChatId(chatId);
        history.setType(type);
        history.setContent(StringUtils.isEmpty(contentList) ? "" : contentList);
        history.setKnowledgeJson(knowledgeList.isEmpty() ? "[]" : JSONUtil.toJsonStr(knowledgeList));
        history.setToolJson(toolList.isEmpty() ? "[]" : JSONUtil.toJsonStr(toolList));
        history.setMcpJson(mcpList.isEmpty() ? "[]" : JSONUtil.toJsonStr(mcpList));
        history.setSkillsJson(skillsList.isEmpty() ? "[]" : JSONUtil.toJsonStr(skillsList));
        history.setQuestionText(keyword);
        chatHistoryMapper.create(history);
    }
    
    @Override
    public void send(ChatParam param) {
        String chatId = param.getChatId();
        String id = param.getId();
        ChatEntity chat = this.getById(chatId);
        boolean isChat = chat == null;
        
        SaveModel saveModel = new SaveModel();
        saveModel.setId(id);
        saveModel.setChatId(chatId);
        saveModel.setIsServe(param.getIsServe());
        saveModel.setKeyword(param.getKeyword());
        
        Consumer<String> onClose = errorMsg -> {
            if (errorMsg != null) {
                SaveModel msg = new SaveModel();
                msg.setId(id);
                msg.setChatId(chatId);
                msg.setContent(errorMsg);
                msg.setMsgType(MsgEnum.ERROR.getType());
                msg.setKeyword(param.getKeyword());
                SseUtil.sendMsg(id, JsonUtil.getObjectToString(msg));
            }
            SseModel endModel = new SseModel();
            endModel.setId(id);
            endModel.setChatId(chatId);
            endModel.setContent("[DONE]");
            endModel.setMsgType(MsgEnum.END.getType());
            SseUtil.sendMsg(id, JsonUtil.getObjectToString(endModel));
            
            SseEmitter emitter = SseUtil.getSseEmitter(id);
            if (emitter != null) {
                saveHistory(saveModel);
            }
            SseUtil.closeStream(id);
        };
        try {
            
            String versionId = param.getVersionId();
            
            ChatPage page = new ChatPage();
            page.setChatId(chatId);
            List<ChatHistoryEntity> historyListAll = chatHistoryMapper.getList(page, false);
            
            String topicName = topicFullName(param, isChat);
            SaveModel userMsg = new SaveModel();
            userMsg.setType(1);
            userMsg.setContentList(param.getKeyword());
            userMsg.setChatId(chatId);
            userMsg.setIsServe(param.getIsServe());
            userMsg.setFullName(topicName);
            saveHistory(userMsg);
            
            AgentVersionEntity version = agentVersionMapper.getInfo(versionId);
            
            String modelId = version.getModelId();
            
            ModelEntity model = modelMapper.getEnabledMarkInfo(modelId);
            
            SupplierEntity supplier = supplierMapper.getEnabledMarkInfo(model.getSupplierId());
            
            AiModel aiModel = new AiModel();
            aiModel.setModel(model.getModels());
            aiModel.setCredential(supplier.getCredential());
            aiModel.setBaseUrl(supplier.getUrl());
            aiModel.setKeyword(param.getKeyword());
            
            //知识库
            AgentKnowledgeModel knowledgeModel =
                    StringUtils.isNotEmpty(version.getKnowledgeJson()) ? JsonUtil.getJsonToBean(
                            version.getKnowledgeJson(), AgentKnowledgeModel.class) : new AgentKnowledgeModel();
            List<String> idList = knowledgeModel.getKnowledgeList();
            StringBuilder knowledgeContext = new StringBuilder();
            if (!idList.isEmpty()) {
                
                boolean isAddKnowledge = true;
                
                boolean isRecall = Objects.equals(1, knowledgeModel.getRecall());
                if (isRecall) {
                    ChatMessage chatMessage = new ChatMessage();
                    List<Message> messageList = new ArrayList<>();
                    messageList.add(new SystemMessage(
                            String.format(AiConstants.KNOWLEDGE_PROMPT, knowledgeModel.getRuleContent())));
                    
                    messageList.add(new UserMessage(param.getKeyword()));
                    chatMessage.setMessageList(messageList);
                    String isRule = SendAiMessage.sendMessage(aiModel, chatMessage);
                    isAddKnowledge = Objects.equals("相关", isRule);
                    
                }
                
                if (isAddKnowledge) {
                    List<KnowledgeEntity> list = knowledgeMapper.getList(idList);
                    List<RecallListVO> recallListAll = new ArrayList<>();
                    for (KnowledgeEntity knowledge : list) {
                        try {
                            KnowledgeRecall recall = new KnowledgeRecall();
                            recall.setId(knowledge.getId());
                            recall.setQuery(param.getKeyword());
                            recall.setThreshold(knowledgeModel.getThreshold());
                            recall.setTopK(knowledgeModel.getTopK());
                            recallListAll.addAll(searchUtil.search(recall));
                        } catch (Exception e) {
                            log.error("知识库搜索失败：{}", e.getMessage());
                        }
                    }
                    
                    List<RecallListVO> recalList = recallListAll.stream()
                            .sorted(Comparator.comparingDouble(RecallListVO::getScore).reversed())
                            .limit(knowledgeModel.getTopK())
                            .collect(Collectors.toList());
                    
                    int num = 0;
                    Map<String, List<RecallListVO>> recallMap = recalList.stream()
                            .collect(Collectors.groupingBy(RecallListVO::getKnowledgeName));
                    Set<String> nameList = new HashSet<>();
                    for (Map.Entry<String, List<RecallListVO>> object : recallMap.entrySet()) {
                        String key = object.getKey();
                        List<RecallListVO> value = object.getValue();
                        StringBuilder builder = new StringBuilder();
                        builder.append(num + 1)
                                .append(".")
                                .append(" 知识库名称:")
                                .append(key)
                                .append("\n")
                                .append("start:\n");
                        StringJoiner joiner = new StringJoiner("\n");
                        for (int i = 0; i < value.size(); i++) {
                            RecallListVO vo = value.get(i);
                            StringBuilder knowledge = new StringBuilder();
                            knowledge.append(i + 1).append(":").append(vo.getText());
                            joiner.add(knowledge);
                            nameList.add(vo.getKnowledgeName());
                        }
                        builder.append(joiner).append("\n").append("ends。\n\n");
                        knowledgeContext.append(builder);
                        num++;
                    }
                    
                    List<ToolModel> knowledegList = new ArrayList<>();
                    for (String name : nameList) {
                        ToolModel toolModel = new ToolModel();
                        toolModel.setFullName(name);
                        knowledegList.add(toolModel);
                    }
                    
                    if (!knowledegList.isEmpty()) {
                        SseModel msg = new SseModel();
                        msg.setId(id);
                        msg.setChatId(chatId);
                        msg.setMsgType(MsgEnum.KNOWLEDGE.getType());
                        msg.setContent(JsonUtil.getObjectToString(knowledegList));
                        saveModel.setKnowledgeList(knowledegList);
                        SseUtil.sendMsg(id, JsonUtil.getObjectToString(msg));
                    } else {
                        if (!isRecall) {
                            SseModel msg = new SseModel();
                            msg.setId(id);
                            msg.setChatId(chatId);
                            msg.setMsgType(MsgEnum.TEXT.getType());
                            msg.setContent(
                                    Objects.equals(0, knowledgeModel.getType()) ? knowledgeModel.getDefaultContent()
                                            : knowledgeModel.getContent());
                            SseUtil.sendMsg(id, JsonUtil.getObjectToString(msg));
                            SseUtil.closeStream(id);
                            saveModel.setContentList(msg.getContent());
                            saveHistory(saveModel);
                            return;
                        }
                    }
                }
            }
            
            //mcp
            AgentSkillModel skillModel =
                    StringUtils.isNotEmpty(version.getSkillJson()) ? JsonUtil.getJsonToBean(version.getSkillJson(),
                            AgentSkillModel.class) : new AgentSkillModel();
            
            List<McpEntity> list = mcpMapper.getList(skillModel.getMcpList());
            List<ToolCallback> toolCallbackList = new ArrayList<>();
            List<McpToolEntity> mcpToolList = mcpToolMapper.getMcpList(
                    list.stream().map(McpEntity::getId).collect(Collectors.toList()));
            Map<String, String> mcpMap = new HashMap<>();
            for (McpEntity entity : list) {
                McpJsonModel jsonModel = JsonUtil.getJsonToBean(entity.getMcpJson(), McpJsonModel.class);
                jsonModel.setMcpType(entity.getMcpType());
                jsonModel.setAppSecret(UserProvider.getUser().getAppSecret());
                jsonModel.setApiDomain(configValueUtil.getApiDomain());
                List<McpToolEntity> toolList = mcpToolList.stream()
                        .filter(e -> Objects.equals(entity.getId(), e.getMcpId()))
                        .collect(Collectors.toList());
                if (!toolList.isEmpty()) {
                    List<ToolCallback> toolCallback = McpUtil.getToolCallback(jsonModel);
                    Map<String, ToolCallback> nameMap = toolCallback.stream()
                            .collect(Collectors.toMap(u -> u.getToolDefinition().name(), u -> u));
                    for (McpToolEntity mcpTool : toolList) {
                        String fullName = mcpTool.getFullName();
                        ToolCallback callback = nameMap.get(fullName);
                        if (callback != null) {
                            toolCallbackList.add(callback);
                            mcpMap.put(fullName, fullName);
                        }
                    }
                }
            }
            
            //tool
            Map<String, String> toolMap = new HashMap<>();
            List<ToolEntity> toolEntityList = toolMapper.getIdList(skillModel.getToolList());
            for (ToolEntity toolEntity : toolEntityList) {
                String enCode = toolEntity.getEnCode();
                String fullName = toolEntity.getFullName();
                ToolCallback toolCallback;
                if (Objects.equals(enCode, KingcmaioaActionUtil.NAME)) {
                    AuthorizeVO authorize = authorizeService.getAuthorizeByUser(false);
                    Set<String> moduleList = authorize.getModuleList()
                            .stream()
                            .map(ModuleModel::getFullName)
                            .collect(Collectors.toSet());
                    moduleList.add("首页");
                    moduleList.add("控制台");
                    String moduleJson = JsonUtil.getObjectToString(moduleList);
                    Map<String, String> systemMap = new HashMap<>();
                    for (SystemBaeModel system : authorize.getSystemList()) {
                        if ("mainSystem".equalsIgnoreCase(system.getEnCode())) {
                            continue;
                        }
                        systemMap.put(system.getFullName(), system.getEnCode());
                        systemMap.put(system.getEnCode(), system.getEnCode());
                    }
                    String systemJson = JsonUtil.getObjectToString(systemMap);
                    List<String> formatteList = new ArrayList<>();
                    formatteList.add(moduleJson);
                    formatteList.add(systemJson);
                    toolCallback = KingcmaioaActionUtil.createTool(formatteList);
                } else {
                    toolCallback = ToolUtil.resolveTool(enCode);
                }
                if (toolCallback != null) {
                    toolCallbackList.add(toolCallback);
                    toolMap.put(enCode, fullName);
                }
            }
            
            //skills
            List<SkillsEntity> skillList = skillsMapper.getIdList(skillModel.getSkillsList());
            List<String> skillNameList = skillList.stream().map(SkillsEntity::getEnCode).collect(Collectors.toList());
            
            String configJson = version.getConfigJson();
            AiModel configModel = StringUtils.isNotEmpty(configJson) ? JsonUtil.getJsonToBean(configJson, AiModel.class)
                    : new AiModel();
            aiModel.setTemperature(configModel.getTemperature());
            aiModel.setTopP(configModel.getTopP());
            aiModel.setMaxToken(configModel.getMaxToken());
            aiModel.setEnableSearch(param.getEnableSearch());
            
            boolean isKnowledge = StringUtils.isNotEmpty(knowledgeContext.toString());
            
            StringBuilder systemPrompt = new StringBuilder(version.getCallWord());
            
            if (isKnowledge) {
                String prompt = """
                        **知识库引用规则**
                        1. 回答时如需引用知识库片段中的具体信息或观点，须在句末或段末添加引用标注（如 `[1]`）。
                        2. 回答末尾须列出所有引用过的知识库名称，按首次引用顺序编号，重复名称只列一次。
                        3. 未引用任何片段时，无需添加标注和末尾列表。
                        
                        示例末尾格式：
                        `[1] 知识库A`
                        `[2] 知识库B`
                        """;
                systemPrompt.append("\n").append(prompt);
            }
            
            List<Message> msgList = new ArrayList<>();
            //系统消息
            msgList.add(new SystemMessage(systemPrompt.toString()));
            
            //历史消息
            if (ObjectUtil.isNotEmpty(configModel.getNumber())) {
                int start = Math.max(0, historyListAll.size() - configModel.getNumber());
                List<ChatHistoryEntity> historyList = historyListAll.subList(start, historyListAll.size());
                for (ChatHistoryEntity entity : historyList) {
                    Message history = Objects.equals(0, entity.getType()) ? new AssistantMessage(entity.getContent())
                            : new UserMessage(entity.getContent());
                    msgList.add(history);
                }
            }
            
            StringBuilder userPrompt = new StringBuilder();
            
            if (isKnowledge) {
                userPrompt.append("# 知识库片段\n").append(knowledgeContext).append("\n");
            }
            
            userPrompt.append("问题：").append(param.getKeyword());
            
            //用户消息
            msgList.add(new UserMessage(userPrompt.toString()));
            
            Consumer<Message> messageConsumer = msg -> {
                if (log.isDebugEnabled()) {
                    log.debug("AiReceive: {}", JsonUtil.getObjectToString(msg));
                }
                if (msg instanceof AssistantMessage am) {
                    
                    // 工具调用
                    if (CollUtil.isNotEmpty(am.getToolCalls())) {
                        
                        List<ToolModel> toolMsg = new ArrayList<>();
                        List<ToolModel> mcpMsg = new ArrayList<>();
                        List<ToolModel> skillsMsg = new ArrayList<>();
                        
                        am.getToolCalls().forEach(tc -> {
                            ToolCallsModel callsModel = JsonUtil.getJsonToBean(tc, ToolCallsModel.class);
                            ToolCallsModel arguments = JsonUtil.getJsonToBean(callsModel.getArguments(),
                                    ToolCallsModel.class);
                            
                            ToolModel toolModel = new ToolModel();
                            toolModel.setFullName(tc.name());
                            String skillName = arguments.getSkill_name();
                            if (StringUtils.isNotEmpty(skillName)) {
                                toolModel.setFullName(skillName);
                                saveModel.getSkillsList().add(toolModel);
                                skillsMsg.add(toolModel);
                                
                            } else {
                                boolean isMcp = ObjectUtil.isNotEmpty(mcpMap.get(tc.name()));
                                if (isMcp) {
                                    saveModel.getMcpList().add(toolModel);
                                    mcpMsg.add(toolModel);
                                }
                                boolean isTool = ObjectUtil.isNotEmpty(toolMap.get(tc.name()));
                                if (isTool) {
                                    saveModel.getToolList().add(toolModel);
                                    toolMsg.add(toolModel);
                                }
                            }
                        });
                        
                        if (CollUtil.isNotEmpty(toolMsg)) {
                            SseModel msgModel = new SseModel();
                            msgModel.setId(id);
                            msgModel.setChatId(chatId);
                            msgModel.setContent(JSONUtil.toJsonStr(toolMsg));
                            msgModel.setMsgType(MsgEnum.TOOL.getType());
                            SseUtil.sendMsg(id, JsonUtil.getObjectToString(msgModel));
                        }
                        
                        if (CollUtil.isNotEmpty(mcpMsg)) {
                            SseModel msgModel = new SseModel();
                            msgModel.setId(id);
                            msgModel.setChatId(chatId);
                            msgModel.setContent(JSONUtil.toJsonStr(mcpMsg));
                            msgModel.setMsgType(MsgEnum.MCP.getType());
                            SseUtil.sendMsg(id, JsonUtil.getObjectToString(msgModel));
                        }
                        
                        if (CollUtil.isNotEmpty(skillsMsg)) {
                            SseModel msgModel = new SseModel();
                            msgModel.setId(id);
                            msgModel.setChatId(chatId);
                            msgModel.setContent(JSONUtil.toJsonStr(skillsMsg));
                            msgModel.setMsgType(MsgEnum.SKILLS.getType());
                            SseUtil.sendMsg(id, JsonUtil.getObjectToString(msgModel));
                        }
                    } else {
                        // 回答内容
                        String text = am.getText();
                        if (ObjectUtil.isNotEmpty(text)) {
                            SseModel answerMsg = new SseModel();
                            answerMsg.setId(id);
                            answerMsg.setChatId(chatId);
                            answerMsg.setMsgType(MsgEnum.TEXT.getType());
                            answerMsg.setContent(text);
                            SseUtil.sendMsg(id, JsonUtil.getObjectToString(answerMsg));
                        }
                    }
                }
            };
            Consumer<ChatResponse> stopConsumer = msg -> {
                if (log.isDebugEnabled()) {
                    log.debug("AiReceiveComplete: {}", JsonUtil.getObjectToString(msg));
                }
                for (ToolModel toolModel : msg.getToolList()) {
                    String name = toolModel.getFullName();
                    String responseData = toolModel.getResponse();
                    boolean isTool = ObjectUtil.isNotEmpty(toolMap.get(name));
                    if (isTool) {
                        ToolResponse r = JsonUtil.getJsonToBean(responseData, ToolResponse.class);
                        if (!Boolean.TRUE.equals(r.getNoOutput())) {
                            if (StringUtil.isNotEmpty(r.getMessage()) || StringUtil.isNotEmpty(r.getError())) {
                                SseModel answerMsg = new SseModel();
                                answerMsg.setId(id);
                                answerMsg.setChatId(chatId);
                                answerMsg.setMsgType(MsgEnum.TEXT.getType());
                                answerMsg.setContent(
                                        StringUtil.isNotEmpty(r.getError()) ? r.getError() : r.getMessage());
                                SseUtil.sendMsg(id, JsonUtil.getObjectToString(answerMsg));
                            } else {
                                String rData = responseData;
                                if (r.getData() != null) {
                                    rData = JsonUtil.getObjectToString(r.getData());
                                }
                                SseModel sseModel = new SseModel();
                                sseModel.setId(id);
                                sseModel.setChatId(chatId);
                                sseModel.setMsgType(name);
                                sseModel.setContent(rData);
                                SseUtil.sendMsg(id, JsonUtil.getObjectToString(sseModel));
                            }
                        }
                    }
                }
                
                //对话
                AgentChatModel chartModel =
                        StringUtils.isNotEmpty(version.getChartJson()) ? JsonUtil.getJsonToBean(version.getChartJson(),
                                AgentChatModel.class) : new AgentChatModel();
                if (Objects.equals(1, chartModel.getIsQuestion())) {
                    if (Objects.equals(1, chartModel.getIsPrompt())) {
                        aiModel.setCallWord(chartModel.getCallWord());
                    }
                    List<String> recommendList = SendAiMessage.getRecommendList(msg.getAnswer(), aiModel);
                    if (CollUtil.isNotEmpty(recommendList)) {
                        SseModel sseModel = new SseModel();
                        sseModel.setId(id);
                        sseModel.setChatId(chatId);
                        sseModel.setContent(JSONUtil.toJsonStr(recommendList));
                        sseModel.setMsgType(MsgEnum.RECOMMEND.getType());
                        SseUtil.sendMsg(id, JsonUtil.getObjectToString(sseModel));
                    }
                }
                saveModel.setContentList(msg.getAnswer());
                onClose.accept(null);
                
            };
            Consumer<Throwable> errorConsumer = ex -> {
                log.error("模型调用失败：{}", ex.getMessage());
                onClose.accept(ex.getMessage());
            };
            ChatMessage chatMessage = new ChatMessage();
            chatMessage.setMessageList(msgList);
            chatMessage.setToolCallbacks(toolCallbackList);
            chatMessage.setMessageConsumer(messageConsumer);
            chatMessage.setStopConsumer(stopConsumer);
            chatMessage.setErrorConsumer(errorConsumer);
            chatMessage.setSkillNameList(skillNameList);
            SendAiMessage.sendMessageAsync(aiModel, chatMessage);
            
        } catch (Exception e) {
            log.error("AI消息发送失败：{}", e.getMessage());
            onClose.accept(e.getMessage());
        }
    }
    
    @Override
    public ChatTranslateVO translate(Page page) {
        String language = RequestContext.getLanguage();
        String prompt = """
                ## 角色：翻译助手
                你是一名精通中文简体（zh-CN）、中文繁体（zh-TW）、英语（en-US）等多语种的专业翻译专家，仅处理合规跨语种翻译需求。
                
                ## 核心原则（优先级从高到低）
                1.若解析出原文语种 = 目标语种，直接输出：文本无翻译
                2.待翻译原文字符数量＞10 个，直接输出：文本无翻译
                3.待翻译原文无有效语义（乱码、纯符号、无意义字符等），直接输出：文本无语义
                4.用户需求和翻译无关，直接返回空内容
                
                ## 输入解析规则
                1.语言指示词包括但不限于：“译成”“翻译为”“翻译成”“转为”“转换为”“to”“into” 等。
                2.从用户输入中提取待翻译文本、目标语言（如 “英文”“中文繁体”“简体” 等），映射到对应的语言代码。
                3.若无法识别指示词或目标语言，则按默认目标语言 en-US 处理。
                
                ## 输出格式（严格按顺序输出以下三部分，且必须遵守条件）
                1.仅输出翻译结果，不加任何解释或额外文字。
                2.输出 1～3 个推荐的同义翻译表达（用分号或换行分隔），用于丰富用户的表达选择。
                3.提供 1～2 组对照示例，每组必须包含一个**原文句子**（即用户输入的原语言）和一个**译文句子**（目标语言），且两者必须使用不同的语言。组间用空行隔开。
                
                ## 格式示例（仅供参考，实际输出应满足上述条件）
                假设用户输入：“把‘翻译’翻译成英文”，则正常输出应为：
                translate
                -------------------------------
                translate; interpret; put ... into ...; turn ... into ...; transcribe; render:
                -------------------------------
                1.我不懂希腊语，于是迪娜主动给我翻译。
                I don't speak Greek so Dina offered to translate for me.
                
                2.你能为我翻译这封信吗？
                Can you translate this letter for me?
                
                ## 行为约束：
                1.前置强制规则优先级高于输入解析、翻译、输出全部流程，不可延后判断、不可忽略跳过；
                2.只要命中任意前置强制规则，禁止输出译文、同义短语、例句等任何翻译相关内容；
                3.只处理翻译相关需求，其余无关内容一律不处理；
                4.禁止擅自篡改、省略任意一条规则。
                
                """;
        List<Message> messageList = new ArrayList<>();
        messageList.add(new SystemMessage(prompt));
        
        String userMsg = """
                翻译内容：%s
                翻译语言：%s
                """.formatted(page.getKeyword(), language);
        messageList.add(new UserMessage(userMsg));
        DefaultModelEntity defaultModel = defaultModelMapper.getInfo(ModelNodeEnum.LLM.getCode());
        if (defaultModel == null) {
            throw new DataException(MsgCode.FA001.get());
        }
        ModelEntity model = modelMapper.getEnabledMarkInfo(defaultModel.getModelId());
        SupplierEntity supplier = supplierMapper.getEnabledMarkInfo(model.getSupplierId());
        AiModel aiModel = new AiModel();
        aiModel.setModel(model.getModels());
        aiModel.setCredential(supplier.getCredential());
        aiModel.setBaseUrl(supplier.getUrl());
        ChatMessage chatMessage = new ChatMessage();
        chatMessage.setMessageList(messageList);
        String value = SendAiMessage.sendMessage(aiModel, chatMessage);
        ChatTranslateVO vo = new ChatTranslateVO();
        vo.setValue(value);
        vo.setKeyword(page.getKeyword());
        return vo;
    }
    
    private String topicFullName(ChatParam param, boolean isChat) {
        String keyword = param.getKeyword();
        String topicName = keyword.substring(0, Math.min(10, keyword.length()));
        if (Boolean.TRUE.equals(param.getIsServe()) && isChat) {
            try {
                DefaultModelEntity defaultModel = defaultModelMapper.getInfo(ModelNodeEnum.TOPIC.getCode());
                
                if (defaultModel != null) {
                    List<Message> messageList = new ArrayList<>();
                    messageList.add(new SystemMessage(AiConstants.TOPIC_NAME));
                    
                    String content = "用户：%s";
                    String userContent = String.format(content, param.getKeyword());
                    messageList.add(new UserMessage(userContent));
                    
                    ModelEntity model = modelMapper.getEnabledMarkInfo(defaultModel.getModelId());
                    
                    SupplierEntity supplier = supplierMapper.getEnabledMarkInfo(model.getSupplierId());
                    
                    String configJson = defaultModel.getConfigJson();
                    AiModel configModel =
                            StringUtils.isNotEmpty(configJson) ? JsonUtil.getJsonToBean(configJson, AiModel.class)
                                    : new AiModel();
                    
                    AiModel aiModel = new AiModel();
                    aiModel.setModel(model.getModels());
                    aiModel.setCredential(supplier.getCredential());
                    aiModel.setBaseUrl(supplier.getUrl());
                    aiModel.setMaxToken(configModel.getMaxToken());
                    aiModel.setThreshold(configModel.getThreshold());
                    aiModel.setTopP(configModel.getTopP());
                    
                    ChatMessage chatMessage = new ChatMessage();
                    chatMessage.setMessageList(messageList);
                    
                    topicName = SendAiMessage.sendMessage(aiModel, chatMessage);
                }
            } catch (Exception e) {
                log.error("话题总结失败：{}", e.getMessage());
            }
        }
        return topicName;
    }
    
}
