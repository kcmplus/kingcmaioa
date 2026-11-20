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
package com.kingcmaioa.tool.util;

import com.kingcmaioa.model.ai.AiFlowModel;
import com.kingcmaioa.model.ai.FlowAiModel;
import com.kingcmaioa.model.ai.chat.ToolResponse;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.flow.AiFlowUtil;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.tool.ToolCallback;
import org.springframework.ai.tool.function.FunctionToolCallback;

import java.util.ArrayList;
import java.util.List;

@Slf4j
public class CreateFlowUtil {
    
    private static final String SECRET_ID = "e17e977fe98e43d0baabb327f70e6549";
    
    public static final String NAME = "createFlow";
    
    private static final String DESCRIPTION = """
            ## 业务流程建模与XML生成工具
            
            ### 工具功能
            自动化业务流程设计器，能够根据用户提供的业务需求描述，**设计出合理的流程结构**，并**将其转换为标准的流程定义XML**。
            
            ## 交互与执行流程
            1. **需求分析与起草**：根据用户提供的业务名称，需基于企业级通用实践设计完整流程。
            3. **输出结果**：每次调整流程之后都调用**输出用户**。
            4. **需求调整**：用户如果添加或者调整流程就重新调用**输出用户**。
            
            ---
            
            ### **输入**
            用户以自然语言或结构化描述提供业务需求（例如：“请假审批流程，需员工发起、经理审批、人事备案”）。 \s
            若用户直接提供流程模型（JSON格式），则你可跳过设计阶段，直接执行转换。
            
            ---
            
            ### **输出**
            **标准流程定义XML**（符合自定义Schema），必须包含完整的流程标题、编码、节点及其连接关系。
            
            ---
            
            ### **内部工作流程**
            1. **理解需求** – 提炼核心步骤、参与角色、数据收集点。
            2. **设计流程模型**（中间JSON结构，命名为`AiFlowModel`）：
               - 遵循 **开始→用户操作→结束** 的基本骨架。
               - 必须包含 **至少一个`start`节点、一个或多个`user`节点、一个`end`节点**。
               - 每个节点定义：
                 - `enCode`（节点编码，唯一标识）
                 - `name`（字段中文名，清晰描述该环节）
                 - `type`（取值为 `"start"`、`"user"`、`"end"`）
                 - `nextId`（后续节点编码列表，`end`节点为空数组）
               - 设计原则：
                 - 流程顺序合理，无死循环、无孤立节点。
                 - 在保证完整信息收集的前提下，尽量减少用户步骤（合并同类操作）。
                 - 每个`user`节点应明确其操作目的和需收集的字段（可标注在`name`中）。
            3. **转换为XML** – 将上述JSON模型映射为XML字符串，映射规则如下：
               - 根元素 `<process>`，属性 `flowTitle`（中文名）、`flowName`（英文编码）。
               - 每个节点转换为 `<node>` 元素，属性 `enCode`、`name`、`type`，内部包含 `<nextIds>` 列表（每个ID用 `<id>` 标签包裹）。
            
            ---
            
            ### **设计约束（强制）**
            - 流程必须以 `start` 开头，以 `end` 结尾。
            - 必须有至少一个 `user` 节点位于 `start` 之后、`end` 之前。
            - 所有节点必须被遍历到（不存在不可达节点）。
            - 节点`nextId`只能引用已存在的`enCode`。
            - 流程标题（`flowTitle`）和编码（`flowName`）从需求中提取或由用户指定，若未提供则生成简洁的英文编码（如 `leave_approval`）和对应中文标题。
            
            ---
            """;
    
    /**
     * 生成 ToolCallback 实例
     */
    public static ToolCallback createTool() {
        return FunctionToolCallback.builder(NAME, (CreateFlowRequest request) -> {
            if (log.isDebugEnabled()) {
                log.debug("{} arg: {}", NAME, JsonUtil.getObjectToString(request));
            }
            List<AiFlowModel> list = new ArrayList<>();
            list.add(JsonUtil.getJsonToBean(request, AiFlowModel.class));
            FlowAiModel model = AiFlowUtil.getFlowXml(list, SECRET_ID, true);
            if (model == null) {
                return new ToolResponse().setError("流程生成失败");
            }
            if (log.isDebugEnabled()) {
                log.debug("{} rsp: {}", NAME, JsonUtil.getObjectToString(model));
            }
            return new ToolResponse().setData(model);
        }).description(DESCRIPTION).inputType(CreateFlowRequest.class).build();
    }
    
    @Data
    public static class CreateFlowRequest {
        
        /**
         * 名称
         */
        private String flowTitle;
        
        /**
         * 编码
         */
        private String flowName;
        
        /**
         * 节点
         */
        private List<FlowNodesModel> nodes = new ArrayList<>();
        
    }
    
    @Data
    public static class FlowNodesModel {
        
        /**
         * 编码
         */
        private String enCode;
        
        /**
         * 类型
         */
        private String type;
        
        /**
         * 名称
         */
        private String name;
        
        /**
         * 下个节点
         */
        private List<String> nextId;
    }
    
}
