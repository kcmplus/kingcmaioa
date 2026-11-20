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
package com.kingcmaioa.tool;

import com.kingcmaioa.enums.McpEnum;
import com.kingcmaioa.util.Constants;
import org.springframework.ai.tool.ToolCallback;
import org.springframework.ai.tool.definition.ToolDefinition;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

public class McpUtil {
    
    public static List<ToolModel> getToolList(McpJsonModel jsonModel) {
        return getToolList(jsonModel, false);
    }
    
    public static List<ToolModel> getToolList(McpJsonModel jsonModel, boolean isSync) {
        List<ToolCallback> toolCallbacks = toolCallbacks(jsonModel, isSync);
        List<ToolModel> toolList = new ArrayList<>();
        for (ToolCallback toolCallback : toolCallbacks) {
            ToolDefinition toolDefinition = toolCallback.getToolDefinition();
            ToolModel model = new ToolModel();
            model.setFullName(toolDefinition.name());
            model.setDescription(toolDefinition.description());
            model.setToolJson(toolDefinition.inputSchema());
            toolList.add(model);
        }
        return toolList;
    }
    
    public static List<ToolCallback> getToolCallback(McpJsonModel jsonModel) {
        List<ToolCallback> list = new ArrayList<>();
        try {
            list.addAll(toolCallbacks(jsonModel, false));
        } catch (Exception e) {
            e.getStackTrace();
        }
        return list;
    }
    
    private static List<ToolCallback> toolCallbacks(McpJsonModel jsonModel, boolean isSync) {
        Integer mcpType = jsonModel.getMcpType();
        boolean isHttp = Objects.equals(McpEnum.HTTP.getType(), mcpType);
        boolean isSse = Objects.equals(McpEnum.SSE.getType(), mcpType);
        List<ToolCallback> toolCallbacks = new ArrayList<>();
        if (isHttp || isSse) {
            Map<String, String> headers = new HashMap<>();
            for (JsonModel json : jsonModel.getHeaders()) {
                headers.put(json.getId(), json.getFullName());
            }
            String url = jsonModel.getUrl();
            if (!jsonModel.getUrl().startsWith("http")) {
                url = jsonModel.getApiDomain() + jsonModel.getUrl();
                headers.put(Constants.AUTHORIZATION, jsonModel.getAppSecret());
            }
            if (isHttp) {
                toolCallbacks.addAll(ToolMcpUtil.mcpServerHttp(url, headers, isSync));
            } else {
                toolCallbacks.addAll(ToolMcpUtil.mcpServerSse(url, headers, isSync));
            }
        } else {
            String command = jsonModel.getCommand();
            List<String> args = jsonModel.getArgs().stream().map(JsonModel::getFullName).collect(Collectors.toList());
            Map<String, String> env = new HashMap<>();
            for (JsonModel json : jsonModel.getEnv()) {
                env.put(json.getId(), json.getFullName());
            }
            toolCallbacks.addAll(ToolMcpUtil.mcpServerStdio(command, args, env, isSync));
        }
        return toolCallbacks;
    }
}
