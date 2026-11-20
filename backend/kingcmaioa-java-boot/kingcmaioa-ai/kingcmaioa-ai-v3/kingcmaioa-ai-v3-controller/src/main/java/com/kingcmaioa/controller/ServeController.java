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
package com.kingcmaioa.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.base.Page;
import com.kingcmaioa.base.controller.SuperController;
import com.kingcmaioa.base.vo.ListVO;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.entity.AgentEntity;
import com.kingcmaioa.entity.AgentVersionEntity;
import com.kingcmaioa.entity.ServeEntity;
import com.kingcmaioa.model.serve.ServeForm;
import com.kingcmaioa.model.serve.ServeInfo;
import com.kingcmaioa.model.serve.ServeListVO;
import com.kingcmaioa.model.serve.ServeSelectVO;
import com.kingcmaioa.service.AgentService;
import com.kingcmaioa.service.AgentVersionService;
import com.kingcmaioa.service.ServeService;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.RandomUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * 智能服务
 *
 */
@Slf4j
@Tag(name = "智能服务", description = "Serve")
@RestController
@RequestMapping("/api/ai/Serve")
@RequiredArgsConstructor
public class ServeController extends SuperController<ServeService, ServeEntity> {
    
    private final AgentService agentService;
    
    private final ServeService serveService;
    
    private final AgentVersionService agentVersionService;
    
    /**
     * 列表
     *
     * @param page 模型
     */
    @GetMapping
    @Operation(summary = "列表")
    public ActionResult<ListVO<ServeListVO>> list(Page page) {
        List<ServeEntity> list = serveService.getList(page);
        List<String> agentId = list.stream()
                .map(ServeEntity::getAgentId)
                .filter(StringUtils::isNotEmpty)
                .collect(Collectors.toList());
        List<AgentEntity> agentList = agentService.getList(agentId);
        List<ServeListVO> listVO = new ArrayList<>();
        for (ServeEntity entity : list) {
            ServeListVO vo = JsonUtil.getJsonToBean(entity, ServeListVO.class);
            AgentEntity agent = agentList.stream()
                    .filter(e -> e.getId().equals(vo.getAgentId()))
                    .findFirst()
                    .orElse(null);
            vo.setAgentName(agent != null ? agent.getFullName() : "");
            listVO.add(vo);
        }
        ListVO<ServeListVO> vo = new ListVO<>();
        vo.setList(listVO);
        return ActionResult.success(vo);
    }
    
    /**
     * 详情
     *
     * @param id 主键
     */
    @Operation(summary = "详情")
    @GetMapping("/{id}")
    @Parameter(name = "id", description = "主键", required = true)
    public ActionResult<ServeInfo> info(@PathVariable("id") String id) {
        ServeEntity entity = serveService.getInfo(id);
        ServeInfo vo = JsonUtil.getJsonToBean(entity, ServeInfo.class);
        return ActionResult.success(vo);
    }
    
    /**
     * 新增
     *
     * @param form 模型
     */
    @PostMapping
    @Operation(summary = "新增")
    @Parameter(name = "form", description = "模型", required = true)
    public ActionResult<String> create(@RequestBody ServeForm form) {
        ServeEntity entity = JsonUtil.getJsonToBean(form, ServeEntity.class);
        entity.setId(RandomUtil.uuId());
        entity.setType(1);
        if (serveService.isExistByEnCode(form.getEnCode(), null)) {
            return ActionResult.fail(MsgCode.EXIST002.get());
        }
        serveService.create(entity);
        return ActionResult.success(MsgCode.SU001.get(), entity.getId());
    }
    
    /**
     * 更新
     *
     * @param form 模型
     */
    @PutMapping("/{id}")
    @Operation(summary = "更新")
    @Parameter(name = "form", description = "模型", required = true)
    public ActionResult<String> update(@RequestBody ServeForm form, @PathVariable("id") String id) {
        ServeEntity entity = JsonUtil.getJsonToBean(form, ServeEntity.class);
        if (serveService.isExistByEnCode(form.getEnCode(), id)) {
            return ActionResult.fail(MsgCode.EXIST002.get());
        }
        serveService.update(id, entity);
        return ActionResult.success(MsgCode.SU004.get());
    }
    
    /**
     * 删除
     *
     * @param id 主键
     */
    @Operation(summary = "删除")
    @DeleteMapping("/{id}")
    @Parameter(name = "id", description = "主键", required = true)
    public ActionResult<String> delete(@PathVariable("id") String id) {
        serveService.delete(id);
        return ActionResult.success(MsgCode.SU003.get());
    }
    
    /**
     * 列表
     *
     */
    @Operation(summary = "列表")
    @GetMapping("/Selector")
    public ActionResult<ListVO<ServeSelectVO>> selector() {
        List<ServeEntity> list = serveService.selector();
        List<String> agentIdList = list.stream()
                .map(ServeEntity::getAgentId)
                .filter(StringUtils::isNotEmpty)
                .collect(Collectors.toList());
        List<AgentEntity> agentList = agentService.getList(agentIdList);
        List<String> versionIdList = agentList.stream()
                .map(AgentEntity::getVersionId)
                .filter(StringUtils::isNotEmpty)
                .collect(Collectors.toList());
        List<AgentVersionEntity> versionList = agentVersionService.getList(versionIdList);
        List<ServeSelectVO> serveList = new ArrayList<>();
        for (ServeEntity entity : list) {
            ServeSelectVO vo = JsonUtil.getJsonToBean(entity, ServeSelectVO.class);
            versionList.stream()
                    .filter(e -> Objects.equals(e.getAgentId(), vo.getAgentId()))
                    .findFirst()
                    .ifPresent(e -> vo.setChartJson(e.getChartJson()));
            serveList.add(vo);
        }
        ListVO<ServeSelectVO> listVO = new ListVO<>();
        listVO.setList(serveList);
        return ActionResult.success(listVO);
    }
    
}
