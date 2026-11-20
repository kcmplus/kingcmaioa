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
package com.xxl.job.admin.controller;

import com.xxl.job.admin.controller.annotation.PermissionLimit;
import com.xxl.job.admin.core.conf.XxlJobAdminConfig;
import com.kingcmaioa.scheduletask.service.HandlerNameService;
import com.xxl.job.core.biz.AdminBiz;
import com.xxl.job.core.biz.model.HandleCallbackParam;
import com.xxl.job.core.biz.model.RegistryParam;
import com.xxl.job.core.biz.model.ReturnT;
import com.xxl.job.core.util.GsonTool;
import com.xxl.job.core.util.XxlJobRemotingUtil;
import com.kingcmaioa.scheduletask.entity.HandlerNameEntity;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import com.xxl.job.core.biz.model.RegistryHandlerName;

import java.util.List;
import java.util.Objects;

/**
 * Created by xuxueli on 17/5/10.
 */
@Controller
@RequestMapping("/api")
public class JobApiController {

    @Resource
    private AdminBiz adminBiz;
    @Autowired
    private HandlerNameService handlerNameService;

    /**
     * api
     *
     * @param uri
     * @param data
     * @return
     */
    @RequestMapping("/{uri}")
    @ResponseBody
    @PermissionLimit(limit=false)
    public ReturnT<String> api(HttpServletRequest request, @PathVariable("uri") String uri, @RequestBody(required = false) String data) {

        // valid
        if (!"POST".equalsIgnoreCase(request.getMethod())) {
            return new ReturnT<String>(ReturnT.FAIL_CODE, "invalid request, HttpMethod not support.");
        }
        if (uri==null || uri.trim().length()==0) {
            return new ReturnT<String>(ReturnT.FAIL_CODE, "invalid request, uri-mapping empty.");
        }
        if (XxlJobAdminConfig.getAdminConfig().getAccessToken()!=null
                && XxlJobAdminConfig.getAdminConfig().getAccessToken().trim().length()>0
                && !XxlJobAdminConfig.getAdminConfig().getAccessToken().equals(request.getHeader(XxlJobRemotingUtil.XXL_JOB_ACCESS_TOKEN))) {
            return new ReturnT<String>(ReturnT.FAIL_CODE, "The access token is wrong.");
        }

        // services mapping
        if ("callback".equals(uri)) {
            List<HandleCallbackParam> callbackParamList = GsonTool.fromJson(data, List.class, HandleCallbackParam.class);
            return adminBiz.callback(callbackParamList);
        } else if ("registry".equals(uri)) {
            RegistryParam registryParam = GsonTool.fromJson(data, RegistryParam.class);
            return adminBiz.registry(registryParam);
        } else if ("registryRemove".equals(uri)) {
            RegistryParam registryParam = GsonTool.fromJson(data, RegistryParam.class);
            return adminBiz.registryRemove(registryParam);
        } else {
            return new ReturnT<String>(ReturnT.FAIL_CODE, "invalid request, uri-mapping("+ uri +") not found.");
        }

    }

    /**
     * api
     *
     * @param data
     * @return
     */
    @RequestMapping("/{uri}/handlerName")
    @ResponseBody
    @PermissionLimit(limit=false)
    public ReturnT<String> registryHandler(@PathVariable("uri") String uri, @RequestBody(required = false) String data) {
        RegistryHandlerName handlerName = GsonTool.fromJson(data, RegistryHandlerName.class);
        if (handlerName != null) {
            for (String hand : handlerName.getHandlerList()) {
                HandlerNameEntity entity = new HandlerNameEntity();
                entity.setHandlerName(hand);
                // 检查重复任务处理器
                List<HandlerNameEntity> handlerNameEntities = handlerNameService.queryList(entity);
                if(handlerNameEntities.size() > 1 || (!handlerNameEntities.isEmpty() && !Objects.equals(handlerName.getExecutorName(), handlerNameEntities.get(0).getExecutor()))){
                    return new ReturnT<>(ReturnT.FAIL_CODE, "任务处理器名称@XxlJob('" + hand
                            + "') 在不同组之间存在重复, 请到数据库base_handlername表中删除全部同名处理器数据, 或者修改当前注册的任务处理器名称");
                }
                entity.setExecutor(handlerName.getExecutorName());
                if ("remove".equals(uri)) {
                    handlerNameService.delete(entity);
                } else if(handlerNameEntities.isEmpty()){
                    handlerNameService.create(entity);
                }
            }
        }
        return new ReturnT<>(ReturnT.SUCCESS_CODE, "处理成功");
    }

}
