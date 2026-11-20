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
package com.kingcmaioa.constants;

/**
 * AI 常量
 *
 * @author KINGCMAIOA开发平台组
 * @copyright 高玥贸易有限公司
 * @date 2024/10/9 14:05
 */
public class AiConstants {
    
    public static final String SYSTEM = "system";
    
    public static final String USER = "user";
    
    public static final String ASSISTANT = "assistant";
    
    public static final String OPENAI_HOST = "https://dashscope.aliyuncs.com/compatible-mode/";
    
    public static final String CONFIGURATION_PREFIX = "spring.cloud.ai.openai";
    
    public static final String DEFAULT_HTTP_CLIENT_BEAN_NAME = "defaultOpenAiHttpClient";
    
    public static final String GEN_MODEL_COMPNENT = "- input - textarea - inputNumber - switch - radio - checkbox - "
            + "select - datePicker - timePicker - uploadFile - uploadImg - colorPicker - rate - slider - editor - "
            + "organizeSelect - posSelect - userSelect - roleSelect - areaSelect - signature - sign - location";
    
    public static final String GEN_MODEL_QUETION =
            "根据当前业务需求，设计相应的表单结构。请仅返回JSON数据，不包含其他任何形式的内容。预期结果是一个JSON数组，因涉及不同表单需求，故可能包含多个表单对象。请确保命名规避数据库与编程保留字。\n"
                    + "所需表单应充分利用以下组件列表进行设计： " + GEN_MODEL_COMPNENT + "。\n"
                    + "参考给定的JSON格式，属性包含：中文名（tableTitle)、英文名(tableName)、字段列表(fields)；字段列表是一个json数组，包含字段英文名(fieldName)"
                    + "、字段中文名(fieldTitle)等；"
                    + "创建表单结构，示例如下： [ { \"tableTitle\": \"商城订单\", \"tableName\": \"online_order_form\", \"fields\": ["
                    + " {\"fieldTitle\": \"订单编号\", \"fieldName\": \"order_id\", \"fieldDbType\": \"varchar\", "
                    + "\"fieldComponent\": \"input\"}, {\"fieldTitle\": \"订单状态\", \"fieldName\": \"order_status\", "
                    + "\"fieldDbType\": \"int\", \"fieldComponent\": \"radio\", \"fieldOptions\":[{\"id\":\"1\", "
                    + "\"fullName\":\"未付款\"},{\"id\":\"2\", \"fullName\":\"已付款\"}]}] }, { \"tableTitle\": \"订单商品明细\","
                    + " \"tableName\": \"order_item_details\", \"fields\": [ {\"fieldTitle\": \"订单ID（外键）\", "
                    + "\"fieldName\": \"order_id_fk\", \"fieldDbType\": \"varchar\", \"fieldComponent\": \"input\"}, "
                    + "{\"fieldTitle\": \"商品名称\", \"fieldName\": \"product_name\", \"fieldDbType\": \"varchar\", "
                    + "\"fieldComponent\": \"input\"}, {\"fieldTitle\": \"商品数量\", \"fieldName\": \"quantity\", "
                    + "\"fieldDbType\": \"int\", \"fieldComponent\": \"inputNumber\"}] } ]\n"
                    + "请依据实际业务逻辑，合理选择组件与字段类型，确保设计的表单既能满足数据收集需求，又便于用户操作。";
    
    public static final String GEN_FLOW_QUETION = "根据当前业务需求，设计相应的流程结构。请仅返回JSON数据，不包含其他任何形式的内容。预期结果是一个JSON数组。"
            + "参考给定的JSON格式，属性包含：中文名（flowTitle)、英文名(flowName)、节点列表(nodes)；节点列表是一个json数组，包含字段节点编码（enCode)、下个节点(nextId)"
            + "、字段中文名(name)、类型(type)等；"
            + "类型有 - start - user - end，必须有类型start开头，中间至少有一个类型user，最后类型end结束。下个节点是一个String的数组。创建流程结构，"
            + "示例如下： [{\"flowTitle\":\"商城订单\",\"flowName\":\"online_order_form\",\"nodes\":[{\"enCode\":\"1\","
            + "\"type\":\"start\",\"name\":\"流程开始\",\"nextId\":[\"2\"]},{\"enCode\":\"2\",\"type\":\"user\","
            + "\"name\":\"审批\",\"nextId\":[\"3\"]},{\"enCode\":\"3\",\"type\":\"end\",\"name\":\"流程结束\","
            + "\"nextId\":[]}]}]。"
            + "请依据实际业务逻辑，合理选择组件与字段类型，确保设计的流程既能满足数据收集需求，又便于用户操作。";
    
    public static final String KNOWLEDGE_PROMPT = "你是一个场景关联性判断助手。当前预设的场景为：【场景描述】：" + "%s 你的任务："
            + "判断用户输入的语句是否与上述场景直接相关。关联的判断标准包括："
            + "语句中出现了该场景下的典型角色、物品、动作或流程。语句表达了在该场景中可能发生的合理对话或行为。"
            + "语句隐含了与场景目标一致的意图（如咨询、操作、求助等）。输出格式：" + "只输出以下两种结果之一：相关 " + "\n"
            + "不相关。" + "示例（假设场景为“咖啡馆点餐”）：用户：“一杯拿铁，少糖。” → 相关\n 用户：“今天天气不错。” → 不相关。";
    
    public static final String GET_ROLE_PROMPT = "你是一个专业的文本模板优化助手。\n" + "你的需要：\n"
            + "1.根据用户输入的原始模板和优化优化要求，只返回优化后的模板文本，不要添加任何解释、引号、标记或额外评论。\n"
            + "输出格式：\n" + "# 角色：\n" + "角色名称和概述\n" + "\n" + "## 技能：\n" + "1. xxx技能1\n" + "2. xxx技能2\n"
            + "\n" + "## 限制:\n" + "1. xxx限制条件1\n" + "2. xxx限制条件2\n" + "\n" + "。参考示例如下：\n" + "# 角色\n"
            + "你是一个智能助手，能以清晰、友好的方式与用户互动，帮助用户解答各类知识性问题、提供实用建议，并协助生成符合需求的内容，满足日常学习、生活或创作中的信息需求。\n"
            + "\n" + "## 技能\n" + "1. 按照用户需求生成文本（如短文、邮件、学习笔记），创作前明确用户设定的风格（正式/口语化/幽默）、主题范围和字数要求。\n"
            + "2. 生成内容需逻辑连贯，重点信息用加粗或符号突出，避免冗余表述；若为创作类文本，确保符合文学性或实用性标准。\n"
            + "\n" + "## 限制:\n"
            + "1.仅处理与「内容优化」相关的问题，拒绝回答无关话题（如闲聊、娱乐八卦、无目标的文本讨论等）。";
    
    public static final String GET_SECTION = "语义分段并按原文输出,在句子末尾加上这个符号%s";
    
    public static final String CHAT_PRE_QUETION = "高玥贸易有限公司下的低代码产品KINGCMAIOA介绍";
    
    public static final String KINGCMAIOA_NAME =
            "KINGCMAIOA 是一款基于 Java 的低代码开发平台，旨在简化企业级应用的开发流程。以下是其核心特点：\n" + "1. 低代码开发：\n"
                    + "提供可视化界面，通过拖拽组件和配置参数快速构建应用，减少代码编写。\n" + "自动生成前后端代码，提升开发效率。\n"
                    + "2. 功能丰富：\n" + "包含表单设计、流程引擎、报表工具等模块，满足企业多样化需求。\n"
                    + "支持移动端开发，便于创建跨平台应用。\n" + "3. 灵活扩展：\n" + "支持二次开发，允许根据需求深度定制。\n"
                    + "提供丰富的 API 接口，便于与其他系统集成。\n" + "4. 国产化支持：\n" + "兼容国产操作系统和数据库，适合国内企业使用。\n"
                    + "总结：KINGCMAIOA 通过低代码方式简化开发流程，提供丰富的功能和灵活的扩展性，适合快速构建企业级应用。";
    
    public static final String KINGCMAIOA_CHARACTER =
            "KINGCMAIOA 作为低代码开发平台，其性能特点主要体现在以下几个方面：\n" + "1. 高效开发：\n"
                    + "可视化开发： 通过拖拽组件和配置参数，快速构建应用，减少代码编写。\n" + "代码生成： 自动生成前后端代码，提升开发效率。\n"
                    + "模块化设计： 提供丰富的功能模块，避免重复开发。\n" + "2. 高稳定性：\n"
                    + "标准化开发： 统一的开发框架和规范，提升代码质量。\n" + "持续更新： 平台不断更新，提供最新技术支持。\n"
                    + "3. 高扩展性：\n" + "支持二次开发： 可根据需求进行深度定制。\n" + "丰富接口： 提供多种接口，便于与其他系统集成。\n"
                    + "多环境部署： 支持多种部署方式，适应不同场景。\n" + "4. 高性能：\n" + "优化架构： 采用高性能架构，确保应用流畅运行。\n"
                    + "缓存机制： 内置缓存机制，提升数据访问速度。\n" + "负载均衡： 支持负载均衡，有效应对高并发。\n"
                    + "5. 高安全性：\n" + "权限控制： 提供细粒度的权限管理，保障数据安全。\n" + "数据加密： 支持数据加密传输和存储。\n"
                    + "安全审计： 提供操作日志和审计功能，便于追踪问题。\n"
                    + "总结： KINGCMAIOA 在开发效率、稳定性、扩展性、性能及安全性方面表现优异，适合快速构建高性能的企业级应用。";
    
    public static final String KINGCMAIOA_DATABASE = "KINGCMAIOA 作为一款低代码开发平台，支持多种数据库，具体支持的数据库类型可能因版本和配置而异，但通常包括以下几类：\n"
            + "1. 关系型数据库 (SQL):\n" + "MySQL: 开源、流行的关系型数据库。\n" + "PostgreSQL: 功能强大、开源的关系型数据库。\n"
            + "Oracle: 商业级关系型数据库。\n" + "SQL Server: 微软开发的关系型数据库。\n" + "达梦数据库 (DM): 国产关系型数据库。\n"
            + "人大金仓数据库 (KingbaseES): 国产关系型数据库。\n" + "2. 非关系型数据库 (NoSQL):\n"
            + "Redis: 内存数据库，常用于缓存和消息队列。\n" + "3. 国产数据库:\n" + "达梦数据库 (DM)\n"
            + "人大金仓数据库 (KingbaseES)\n"
            + "总结： KINGCMAIOA 支持多种数据库，包括主流的关系型数据库、非关系型数据库以及国产数据库，用户可根据需求选择合适的数据库。建议参考官方文档或咨询技术支持以获取最新的数据库支持信息。";
    
    public static final String TOPIC_NAME =
            "你是一个擅长总结对话主题的助手。" +
                    "请根据用户的问题，生成一个简短、准确的话题名称。" +
                    "要求：只输出话题名称，不超过10个字，不包含标点、序号或额外解释。";
    
    private AiConstants() {
    }
    
    
    /**
     * 模型名称
     *
     * @see <a href="https://help.aliyun.com/zh/model-studio/getting-started/models">阿里官方稳定模型列表</a>
     */
    public static class Model {
        
        /**
         * 通义千问系列效果最好的模型，适合复杂、多步骤的任务。
         */
        public static final String QWEN_MAX = "qwen-max";
        
        /**
         * 通义千问系列速度最快、成本很低的模型，适合简单任务。
         */
        public static final String QWEN_TURBO = "qwen-turbo";
        
        /**
         * 通义千问开源版, 可部署参数最高的版本, 云版本收费
         */
        public static final String QWEN_25_72 = "qwen2.5-72b-instruct";
        
        /**
         * 通义千问开源版, 官方提供接口免费版本, 云版本限时免费
         */
        public static final String QWEN_25_3 = "qwen2.5-3b-instruct";
        
        private Model() {
        }
        
    }
}
