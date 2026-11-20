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
package com.kingcmaioa.base.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.dev33.satoken.config.SaTokenConfig;
import cn.hutool.core.util.ObjectUtil;
import com.alibaba.fastjson2.JSON;
import com.google.common.collect.Lists;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.base.model.cachemanage.CacheManageInfoVO;
import com.kingcmaioa.base.model.cachemanage.CacheManageListVO;
import com.kingcmaioa.base.model.cachemanage.PaginationCacheManage;
import com.kingcmaioa.base.vo.PageListVO;
import com.kingcmaioa.base.vo.PaginationVO;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.util.DateUtil;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.RedisUtil;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.UserProvider;
import com.kingcmaioa.util.XSSEscape;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * 缓存管理
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2023/09/27
 */
@Slf4j
@Tag(name = "缓存管理", description = "CacheManage")
@RestController
@RequestMapping("/api/system/CacheManage")
@RequiredArgsConstructor
public class CacheManageController {
    
    private final RedisUtil redisUtil;
    
    private final SaTokenConfig tokenConfig;
    
    /**
     * 获取缓存列表
     *
     * @param page 分页参数
     * @return ignore
     */
    @Operation(summary = "获取缓存列表")
    @SaCheckPermission("sysService.cache")
    @GetMapping
    public ActionResult<PageListVO<CacheManageListVO>> getList(PaginationCacheManage page) {
        String tenantId = UserProvider.getUser().getTenantId();
        List<CacheManageListVO> list = new ArrayList<>();
        String findKey = StringUtil.isEmpty(tenantId) ? "*" : "*" + tenantId + "*";
        Set<String> data = redisUtil.findKeysContaining(findKey);
        for (String key : data) {
            if (key.startsWith(tokenConfig.getTokenName())) {
                continue;
            }
            try {
                if (!StringUtil.isEmpty(tenantId) && key.contains(tenantId)) {
                    CacheManageListVO model = new CacheManageListVO();
                    model.setName(key);
                    model.setOverdueTime(
                            new Date((DateUtil.getTime(new Date()) + redisUtil.getExpire(key)) * 1000).getTime());
                    model.setCacheSize((int) redisUtil.getSize(key));
                    list.add(model);
                } else if (StringUtil.isEmpty(tenantId)) {
                    CacheManageListVO model = new CacheManageListVO();
                    model.setName(key);
                    model.setOverdueTime(
                            new Date((DateUtil.getTime(new Date()) + redisUtil.getExpire(key)) * 1000).getTime());
                    model.setCacheSize((int) redisUtil.getSize(key));
                    list.add(model);
                }
            } catch (Exception e) {
                log.error(e.getMessage());
            }
        }
        list = list.stream()
                .sorted(Comparator.comparing(CacheManageListVO::getOverdueTime))
                .collect(Collectors.toList());
        if (StringUtil.isNotEmpty(page.getKeyword())) {
            list = list.stream().filter(t -> t.getName().contains(page.getKeyword())).collect(Collectors.toList());
        }
        if (ObjectUtil.isNotNull(page.getOverdueStartTime()) && ObjectUtil.isNotNull(page.getOverdueEndTime())) {
            list = list.stream()
                    .filter(t -> t.getOverdueTime() >= page.getOverdueStartTime()
                            && t.getOverdueTime() <= page.getOverdueEndTime())
                    .collect(Collectors.toList());
        }
        
        PaginationVO paginationVO = JsonUtil.getJsonToBean(page, PaginationVO.class);
        paginationVO.setTotal(list.size());
        //假分页
        if (CollectionUtils.isNotEmpty(list)) {
            List<List<CacheManageListVO>> partition = Lists.partition(list, (int) page.getPageSize());
            int i = (int) page.getCurrentPage() - 1;
            list = partition.size() > i ? partition.get(i) : Collections.emptyList();
        }
        return ActionResult.page(list, paginationVO);
    }
    
    /**
     * 获取缓存信息
     *
     * @param name 主键值
     * @return ignore
     */
    @Operation(summary = "获取缓存信息")
    @Parameter(name = "name", description = "主键值", required = true)
    @SaCheckPermission("sysService.cache")
    @GetMapping("/{name}")
    public ActionResult<CacheManageInfoVO> info(@PathVariable("name") String name) {
        name = XSSEscape.escape(name);
        Object value = redisUtil.getValue(name);
        CacheManageInfoVO vo = new CacheManageInfoVO();
        vo.setName(name);
        vo.setValue(JSON.toJSONString(value));
        return ActionResult.success(vo);
    }
    
    /**
     * 清空所有缓存
     *
     * @return ignore
     */
    @Operation(summary = "清空所有缓存")
    @SaCheckPermission("sysService.cache")
    @PostMapping("/Actions/ClearAll")
    public ActionResult<Object> clearAll() {
        String tenantId = UserProvider.getUser().getTenantId();
        String findKey = StringUtil.isEmpty(tenantId) ? "*" : "*" + tenantId + "*";
        Set<String> data = redisUtil.findKeysContaining(findKey);
        Set<String> removeCache = new HashSet<>();
        for (String key : data) {
            if (!key.startsWith(tokenConfig.getTokenName())) {
                removeCache.add(key);
            }
        }
        redisUtil.del(removeCache);
        return ActionResult.success(MsgCode.SYS004.get());
    }
    
    /**
     * 清空单个缓存
     *
     * @param name 主键值
     * @return ignore
     */
    @Operation(summary = "清空单个缓存")
    @Parameter(name = "name", description = "主键值", required = true)
    @SaCheckPermission("sysService.cache")
    @DeleteMapping("/{name}")
    public ActionResult<Object> clear(@PathVariable("name") String name) {
        redisUtil.del(name);
        return ActionResult.success(MsgCode.SYS004.get());
    }
}
