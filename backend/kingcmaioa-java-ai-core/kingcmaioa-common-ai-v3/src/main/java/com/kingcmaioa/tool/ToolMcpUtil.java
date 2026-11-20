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

import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.common.collect.ImmutableList;
import io.modelcontextprotocol.client.McpClient;
import io.modelcontextprotocol.client.McpSyncClient;
import io.modelcontextprotocol.client.transport.HttpClientSseClientTransport;
import io.modelcontextprotocol.client.transport.HttpClientStreamableHttpTransport;
import io.modelcontextprotocol.client.transport.ServerParameters;
import io.modelcontextprotocol.client.transport.StdioClientTransport;
import io.modelcontextprotocol.json.jackson.JacksonMcpJsonMapper;
import io.modelcontextprotocol.spec.McpClientTransport;
import io.modelcontextprotocol.spec.McpSchema;
import com.kingcmaioa.exception.DataException;
import org.apache.commons.lang3.StringUtils;
import org.springframework.ai.mcp.SyncMcpToolCallback;
import org.springframework.ai.tool.ToolCallback;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class ToolMcpUtil {
    
    private static final Map<String, McpSyncClient> HTTP_SSE_CLIENTS = new ConcurrentHashMap<>();
    
    private static final Map<String, McpSyncClient> STDIO_CLIENTS = new ConcurrentHashMap<>();
    
    private static McpSyncClient getOrCreateHttpSseClient(String baseUri, String endpoint, Map<String, String> headers,
            boolean isHttp) {
        String key = getHttpSse(baseUri, endpoint, headers, isHttp);
        return HTTP_SSE_CLIENTS.computeIfAbsent(key, k -> {
            try {
                McpClientTransport transport;
                if (isHttp) {
                    HttpClientStreamableHttpTransport.Builder builder = HttpClientStreamableHttpTransport.builder(
                            baseUri);
                    if (headers != null) {
                        builder.customizeRequest(request -> headers.forEach(request::header));
                    }
                    if (StringUtils.isNotEmpty(endpoint)) {
                        builder.endpoint(endpoint);
                    }
                    transport = builder.build();
                } else {
                    HttpClientSseClientTransport.Builder builder = HttpClientSseClientTransport.builder(baseUri);
                    if (headers != null) {
                        builder.customizeRequest(request -> headers.forEach(request::header));
                    }
                    if (StringUtils.isNotEmpty(endpoint)) {
                        builder.sseEndpoint(endpoint);
                    }
                    transport = builder.build();
                }
                McpSyncClient client = getMcpSyncClient(transport);
                client.initialize();
                return client;
            } catch (Exception e) {
                String typeMsg = isHttp ? "HTTP" : "SSE";
                throw new DataException(typeMsg + "的连接失败");
            }
        });
    }
    
    private static McpSyncClient getOrCreateStdioClient(String command, List<String> args, Map<String, String> env) {
        String key = getStdio(command, args, env);
        return STDIO_CLIENTS.computeIfAbsent(key, k -> {
            try {
                ServerParameters params = ServerParameters.builder(command).args(args).env(env).build();
                JacksonMcpJsonMapper jsonMapper = new JacksonMcpJsonMapper(new ObjectMapper());
                StdioClientTransport transport = new StdioClientTransport(params, jsonMapper);
                McpSyncClient client = getMcpSyncClient(transport);
                client.initialize();
                return client;
            } catch (Exception e) {
                throw new DataException("STDIO的连接失败");
            }
        });
    }
    
    private static McpSyncClient getMcpSyncClient(McpClientTransport transport) {
        return McpClient.sync(transport)
                .requestTimeout(Duration.ofSeconds(10))
                .initializationTimeout(Duration.ofSeconds(10))
                .build();
    }
    
    private static List<ToolCallback> buildToolCallbacks(McpSyncClient client) {
        List<McpSchema.Tool> tools = client.listTools().tools();
        return tools.stream()
                .map(tool -> SyncMcpToolCallback.builder().mcpClient(client).tool(tool).build())
                .collect(Collectors.toList());
    }
    
    public static List<ToolCallback> mcpServerHttp(String url, Map<String, String> headers, boolean isSync) {
        List<String> list = mcpUrlList(url);
        String baseUri = list.get(0);
        String endpoint = list.get(1);
        return mcpServerHttp(baseUri, endpoint, headers, isSync);
    }
    
    public static List<ToolCallback> mcpServerHttp(String baseUri, String endpoint, Map<String, String> headers,
            boolean isSync) {
        if (isSync) {
            String key = getHttpSse(baseUri, endpoint, headers, true);
            HTTP_SSE_CLIENTS.remove(key);
        }
        McpSyncClient client = getOrCreateHttpSseClient(baseUri, endpoint, headers, true);
        return buildToolCallbacks(client);
    }
    
    public static List<ToolCallback> mcpServerSse(String url, Map<String, String> headers, boolean isSync) {
        List<String> list = mcpUrlList(url);
        String baseUri = list.get(0);
        String endpoint = list.get(1);
        return mcpServerSse(baseUri, endpoint, headers, isSync);
    }
    
    public static List<ToolCallback> mcpServerSse(String baseUri, String endpoint, Map<String, String> headers,
            boolean isSync) {
        if (isSync) {
            String key = getHttpSse(baseUri, endpoint, headers, false);
            HTTP_SSE_CLIENTS.remove(key);
        }
        McpSyncClient client = getOrCreateHttpSseClient(baseUri, endpoint, headers, false);
        return buildToolCallbacks(client);
    }
    
    public static List<ToolCallback> mcpServerStdio(String stdio, Map<String, String> env, boolean isSync) {
        String[] tokens = stdio.split("\\s+");
        String command = tokens[0];
        String[] argsArray = Arrays.copyOfRange(tokens, 1, tokens.length);
        return mcpServerStdio(command, Arrays.asList(argsArray), env, isSync);
    }
    
    public static List<ToolCallback> mcpServerStdio(String command, List<String> args, Map<String, String> env,
            boolean isSync) {
        if (isSync) {
            String key = getStdio(command, args, env);
            STDIO_CLIENTS.remove(key);
        }
        McpSyncClient client = getOrCreateStdioClient(command, args, env);
        return buildToolCallbacks(client);
    }
    
    private static List<String> mcpUrlList(String url) {
        String regex = "(https?://[^/\\s]+)(/[^\\s]*)?";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(url);
        String baseUri = url;
        String endpoint = "";
        while (matcher.find()) {
            String base = matcher.group(1);
            if (StringUtils.isNotEmpty(base)) {
                baseUri = base;
            }
            String point = matcher.group(2);
            if (StringUtils.isNotEmpty(point)) {
                endpoint = point;
            }
        }
        return ImmutableList.of(baseUri, endpoint);
    }
    
    private static String getStdio(String command, List<String> args, Map<String, String> env) {
        String str = env == null ? "" : env.entrySet()
                .stream()
                .sorted(Map.Entry.comparingByKey())
                .map(e -> e.getKey() + "=" + e.getValue())
                .collect(Collectors.joining("&"));
        return command + "|" + String.join(" ", args) + "|" + str;
    }
    
    private static String getHttpSse(String baseUri, String endpoint, Map<String, String> headers, boolean isHttp) {
        String str = headers == null ? "" : headers.entrySet()
                .stream()
                .sorted(Map.Entry.comparingByKey())
                .map(e -> e.getKey() + "=" + e.getValue())
                .collect(Collectors.joining("&"));
        return baseUri + "|" + endpoint + "|" + isHttp + "|" + str;
    }
    
}
