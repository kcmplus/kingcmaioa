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
package com.kingcmaioa.flowable.controller;

import cn.hutool.core.util.ObjectUtil;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.config.ConfigValueUtil;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.database.util.TenantDataSourceUtil;
import com.kingcmaioa.exception.WorkFlowException;
import com.kingcmaioa.flowable.entity.TemplateJsonEntity;
import com.kingcmaioa.flowable.enums.TemplateJsonStatueEnum;
import com.kingcmaioa.flowable.model.trigger.TriggerWebHookInfoVo;
import com.kingcmaioa.flowable.service.TemplateJsonService;
import com.kingcmaioa.flowable.util.OperatorUtil;
import com.kingcmaioa.util.NoDataSourceBind;
import com.kingcmaioa.util.RedisUtil;
import com.kingcmaioa.util.ServletUtil;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.UserProvider;
import lombok.RequiredArgsConstructor;
import org.apache.commons.codec.binary.Base64;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/**
 * 类的描述
 *
 * @author KINGCMAIOAKINGCMAIOA开发组
 * @version 5.0.x
 * @since 2024/9/21 15:39
 */
@Tag(name = "webhook触发", description = "WebHook")
@RestController
@RequestMapping("/api/workflow/Hooks")
@RequiredArgsConstructor
public class TriggerWebHookController {
    
    private static final String WEBHOOK_RED_KEY = "webhook_trigger";
    
    private static final long DEFAULT_CACHE_TIME = 300;
    
    private final RedisUtil redisUtil;
    
    private final OperatorUtil operatorUtil;
    
    private final ConfigValueUtil configValueUtil;
    
    private final TemplateJsonService templateJsonService;
    
    @Operation(summary = "数据接收接口")
    @Parameter(name = "id", description = "base64转码id", required = true)
    @Parameter(name = "tenantId", description = "租户id")
    @PostMapping("/{id}")
    @NoDataSourceBind
    public ActionResult<String> webhookTrigger(@PathVariable("id") String id,
            @RequestParam(value = "tenantId", required = false) String tenantId, @RequestBody Map<String, Object> body)
            throws WorkFlowException {
        String idReal = new String(Base64.decodeBase64(id.getBytes(StandardCharsets.UTF_8)));
        if (configValueUtil.isMultiTenancy() && StringUtil.isNotEmpty(tenantId)) {
            //切换成租户库
            try {
                TenantDataSourceUtil.switchTenant(tenantId);
            } catch (Exception e) {
                return ActionResult.fail(MsgCode.LOG105.get());
            }
        }
        try {
            operatorUtil.handleWebhookTrigger(idReal, tenantId, body);
        } catch (WorkFlowException e) {
            e.getStackTrace();
            throw e;
        }
        return ActionResult.success();
    }
    
    @Operation(summary = "获取webhookUrl")
    @Parameter(name = "id", description = "主键", required = true)
    @GetMapping("/getUrl")
    public ActionResult<TriggerWebHookInfoVo> getWebhookUrl(@RequestParam("id") String id) {
        String enCodeBase64 = new String(Base64.encodeBase64(id.getBytes(StandardCharsets.UTF_8)));
        String randomStr = UUID.randomUUID().toString().substring(0, 5);
        TriggerWebHookInfoVo vo = new TriggerWebHookInfoVo();
        vo.setEnCodeStr(enCodeBase64);
        vo.setRandomStr(randomStr);
        vo.setWebhookUrl("/api/workflow/Hooks/" + enCodeBase64);
        vo.setRequestUrl("/api/workflow/Hooks/" + enCodeBase64 + "/params/" + randomStr);
        return ActionResult.success(vo);
    }
    
    @Operation(summary = "通过get接口获取参数")
    @Parameter(name = "id", description = "base64转码id", required = true)
    @Parameter(name = "randomStr", description = "获取webhookUrl提供的随机字符", required = true)
    @GetMapping("/{id}/params/{randomStr}")
    @NoDataSourceBind
    public ActionResult<String> getWebhookParams(@PathVariable("id") String id,
            @PathVariable("randomStr") String randomStr) throws WorkFlowException {
        insertRedis(id, randomStr, new HashMap<>());
        return ActionResult.success();
    }
    
    @Operation(summary = "通过post接口获取参数")
    @Parameter(name = "id", description = "base64转码id", required = true)
    @Parameter(name = "randomStr", description = "获取webhookUrl提供的随机字符", required = true)
    @PostMapping("/{id}/params/{randomStr}")
    @NoDataSourceBind
    public ActionResult<String> postWebhookParams(@PathVariable("id") String id,
            @PathVariable("randomStr") String randomStr, @RequestBody Map<String, Object> obj)
            throws WorkFlowException {
        insertRedis(id, randomStr, new HashMap<>(obj));
        return ActionResult.success();
    }
    
    /**
     * 助手id查询信息，写入缓存
     *
     */
    private void insertRedis(String id, String randomStr, Map<String, Object> resultMap) throws WorkFlowException {
        String idReal = new String(Base64.decodeBase64(id.getBytes(StandardCharsets.UTF_8)));
        String key1 = WEBHOOK_RED_KEY + "_" + idReal + "_" + randomStr;
        if (!redisUtil.hasKey(key1)) {
            throw new WorkFlowException(MsgCode.VS016.get());
        }
        String tenantId = redisUtil.get(key1);
        
        if (configValueUtil.isMultiTenancy() && StringUtil.isNotEmpty(tenantId)) {
            //切换成租户库
            try {
                TenantDataSourceUtil.switchTenant(tenantId);
            } catch (Exception e) {
                throw new WorkFlowException(MsgCode.LOG105.get());
            }
        }
        TemplateJsonEntity jsonEntity = templateJsonService.getById(idReal);
        if (!ObjectUtil.equals(jsonEntity.getState(), TemplateJsonStatueEnum.START.getCode())) {
            throw new WorkFlowException("版本未启用");
        }
        Map<String, Object> parameterMap = new HashMap<>(ServletUtil.getRequest().getParameterMap());
        for (String key : parameterMap.keySet()) {
            String[] parameterValues = ServletUtil.getRequest().getParameterValues(key);
            if (parameterValues.length == 1) {
                parameterMap.put(key, parameterValues[0]);
            } else {
                parameterMap.put(key, parameterValues);
            }
        }
        resultMap.putAll(parameterMap);
        if (!resultMap.isEmpty()) {
            redisUtil.hmSet(WEBHOOK_RED_KEY + "_" + randomStr, resultMap, DEFAULT_CACHE_TIME);
            redisUtil.del(key1);
        }
    }
    
    @Operation(summary = "请求参数添加触发接口")
    @Parameter(name = "id", description = "base64转码id", required = true)
    @Parameter(name = "randomStr", description = "获取webhookUrl提供的随机字符", required = true)
    @GetMapping("/{id}/start/{randomStr}")
    public ActionResult<String> start(@PathVariable("id") String id, @PathVariable("randomStr") String randomStr) {
        redisUtil.del(WEBHOOK_RED_KEY + "_" + randomStr);
        redisUtil.set(WEBHOOK_RED_KEY + "_" + id + "_" + randomStr, UserProvider.getUser().getTenantId(),
                DEFAULT_CACHE_TIME);
        return ActionResult.success();
    }
    
    @Operation(summary = "获取缓存的接口参数")
    @Parameter(name = "randomStr", description = "获取webhookUrl提供的随机字符", required = true)
    @GetMapping("/getParams/{randomStr}")
    public ActionResult<List<Map<String, Object>>> getRedisParams(@PathVariable("randomStr") String randomStr) {
        Map<String, Object> mapRedis = new HashMap<>();
        String key = WEBHOOK_RED_KEY + "_" + randomStr;
        if (redisUtil.hasKey(key)) {
            mapRedis = redisUtil.hmGet(key);
        }
        List<Map<String, Object>> list = new ArrayList<>();
        
        for (Map.Entry<String, Object> object : mapRedis.entrySet()) {
            String id = object.getKey();
            Object fullName = object.getValue();
            Map<String, Object> map = new HashMap<>();
            map.put("id", id);
            map.put("fullName", fullName);
            list.add(map);
        }
        return ActionResult.success(list);
    }
    
}
