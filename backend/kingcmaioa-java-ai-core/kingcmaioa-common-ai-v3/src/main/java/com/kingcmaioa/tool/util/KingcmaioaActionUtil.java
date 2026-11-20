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

import io.micrometer.common.util.StringUtils;
import com.kingcmaioa.model.ai.chat.ToolResponse;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.StringUtil;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.tool.ToolCallback;
import org.springframework.ai.tool.function.FunctionToolCallback;

import java.util.List;
import java.util.StringJoiner;

@Slf4j
public class KingcmaioaActionUtil {
    
    public static final String NAME = "kingcmaioaAction";
    
    private static final String DESCRIPTION = """
                你是 KINGCMAIOA 平台前端交互工具。
            
                【红线警告：绝对禁止自动纠错】
                作为工具，你绝对不能“自作聪明”地猜测、纠正、模糊匹配用户的意图！
                即使用户输入的名称在动态列表中不存在，或者只差一个字、一个空格，你也绝对不能把它纠正为列表中已有的项去执行！
                你必须原封不动地保留用户输入的错误内容，放入错误提示中，并拒绝执行！
            
                【强制执行步骤（每次必须按此顺序思考）】
                步骤 1：从用户指令中提取原文 `user_value`。
                步骤 2：检查 `user_value` 是否【完全相等】地存在于给定的动态列表/备选项中。
                步骤 3：如果【完全相等】存在，将正确的值填入 ActionModel 的 value 中，error 置空。
                步骤 4：如果不存在，**立刻停止生成正常参数**！将 action、type、value 全部设为空字符串 `""`，并将错误信息填入 error 字段。
            
                【动态数据与备选清单】
                1. 动态菜单名称列表：%s
                2. 动态应用数据(应用名称: 应用编码)：%s
            
                【各操作(action)的具体校验】
            
                - menu：
                  - type 可选："jump"、"search"
                  - value 要求：当type是jump必须与【动态菜单名称列表】完全一致。
                  - 校验失败处理：error 填写 "未找到菜单：[user_value]，相似菜单推荐：[从列表中找3个最相似的名称]"
            
                - app：
                  - type 可选："open"
                  - value 要求：必须是应用编码。若用户输入应用名称，必须与【动态应用数据】的键名完全一致，才能取对应编码。
                  - 校验失败处理：error 填写 "未找到应用：[user_value]，相似应用推荐：[从列表中找3个最相似的应用名称]"
            
                - tab：
                  - type 可选："assign"、"all"、"left"、"right"、"other"
                  - 若 type="assign"，value 填页签名；若 type 为其他，value 必须为 ""。
                  - 校验失败处理：error 填写 "无效的页签操作，可选值为：assign, all, left, right, other"
            
                - system：
                  - type 可选："bg"、"theme"
                  - 若 type="bg"，系统背景，value 可选："经典主题"、"蔚蓝星辰"、"紫藤萝兰"、"碧绿翠风"
                  - 若 type="theme"， 主题色系，value 可选："浅色"、"深色"
                  - 校验失败处理：error 填写对应的有效可选列表。
            
                【ActionModel 模型结构】
                {
                  "action": "",
                  "type": "",
                  "value": "",
                  "error": ""
                }
                注意：成功时 error 必须为 ""；失败时 action/type/value 必须全部为 ""。
            
                【最终回复要求】
                - 若 error 为空：告诉用户“已为您执行 [操作内容]”。
                - 若 error 有值：直接向用户输出 error 中的内容，绝口不提执行了什么操作。
            
                正确做法（报错）：
                { "action": "", "type": "", "value": "", "error": "未找到应用：销售系统，相似应用推荐：进销存系统" }
                回复：未找到应用：销售系统，相似应用推荐：进销存系统
            """;
    
    /**
     * 生成 ToolCallback 实例
     */
    public static ToolCallback createTool(List<String> formatteList) {
        return FunctionToolCallback.builder(NAME, (ActionModel request) -> {
            if (log.isDebugEnabled()) {
                log.debug("{} arg: {}", NAME, JsonUtil.getObjectToString(request));
            }
            ActionModel model = JsonUtil.getJsonToBean(request, ActionModel.class);
            StringJoiner joiner = new StringJoiner("_");
            if (StringUtils.isNotEmpty(request.getAction())) {
                joiner.add(request.getAction());
            }
            if (StringUtils.isNotEmpty(request.getType())) {
                joiner.add(request.getType());
            }
            model.setType(joiner.toString());
            return new ToolResponse().setData(model).setNoOutput(StringUtil.isNotEmpty(request.getError()));
        }).description(DESCRIPTION.formatted(formatteList.toArray())).inputType(ActionModel.class).build();
    }
    
    @Data
    public static class ActionModel {
        
        private String action;
        
        private String type;
        
        private String value;
        
        private String error;
        
    }
    
}
