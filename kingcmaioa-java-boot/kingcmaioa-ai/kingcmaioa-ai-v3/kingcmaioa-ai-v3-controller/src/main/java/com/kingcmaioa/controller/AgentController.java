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
import jakarta.validation.Valid;
import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.base.Page;
import com.kingcmaioa.base.controller.SuperController;
import com.kingcmaioa.base.vo.ListVO;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.entity.AgentEntity;
import com.kingcmaioa.entity.AgentVersionEntity;
import com.kingcmaioa.model.agent.AgentForm;
import com.kingcmaioa.model.agent.AgentInfoVO;
import com.kingcmaioa.model.agent.AgentListVO;
import com.kingcmaioa.model.agent.AgentSelectVO;
import com.kingcmaioa.model.agent.AgentVersionInfoVO;
import com.kingcmaioa.permission.entity.UserEntity;
import com.kingcmaioa.permission.service.UserService;
import com.kingcmaioa.service.AgentService;
import com.kingcmaioa.service.AgentVersionService;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.RandomUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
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
 * 智能体
 *
 */
@Slf4j
@Tag(name = "智能体", description = "Agent")
@RestController
@RequestMapping("/api/ai/Agent")
@RequiredArgsConstructor
public class AgentController extends SuperController<AgentService, AgentEntity> {
    
    private final UserService userService;
    
    private final AgentService agentService;
    
    private final AgentVersionService agentVersionService;
    
    /**
     * 列表
     *
     * @param page 模型
     */
    @GetMapping
    @Operation(summary = "列表")
    public ActionResult<ListVO<AgentListVO>> list(Page page) {
        List<AgentEntity> list = agentService.getList(page);
        List<String> userId = list.stream().map(AgentEntity::getCreatorUserId).collect(Collectors.toList());
        List<UserEntity> userList = userService.getListByUserIds(userId);
        List<AgentListVO> listVO = new ArrayList<>();
        for (AgentEntity entity : list) {
            AgentListVO vo = JsonUtil.getJsonToBean(entity, AgentListVO.class);
            UserEntity createUser = userList.stream()
                    .filter(e -> e.getId().equals(vo.getCreatorUserId()))
                    .findFirst()
                    .orElse(null);
            vo.setCreatorUserId(createUser != null ? createUser.getRealName() + "/" + createUser.getAccount() : "");
            listVO.add(vo);
        }
        ListVO<AgentListVO> vo = new ListVO<>();
        vo.setList(listVO);
        return ActionResult.success(vo);
    }
    
    /**
     * 列表
     *
     */
    @Operation(summary = "列表")
    @GetMapping("/Selector")
    public ActionResult<ListVO<AgentSelectVO>> selector() {
        List<AgentEntity> list = agentService.selector();
        ListVO<AgentSelectVO> listVO = new ListVO<>();
        listVO.setList(JsonUtil.getJsonToList(list, AgentSelectVO.class));
        return ActionResult.success(listVO);
    }
    
    /**
     * 详情
     *
     * @param id 主键
     */
    @Operation(summary = "详情")
    @GetMapping("/{id}")
    @Parameter(name = "id", description = "主键", required = true)
    public ActionResult<AgentInfoVO> info(@PathVariable("id") String id) {
        AgentEntity entity = agentService.getInfo(id);
        AgentInfoVO vo = JsonUtil.getJsonToBean(entity, AgentInfoVO.class);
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
    public ActionResult<String> create(@RequestBody AgentForm form) {
        AgentEntity entity = JsonUtil.getJsonToBean(form, AgentEntity.class);
        entity.setId(RandomUtil.uuId());
        agentService.create(entity);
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
    public ActionResult<String> update(@RequestBody AgentForm form, @PathVariable("id") String id) {
        AgentEntity entity = JsonUtil.getJsonToBean(form, AgentEntity.class);
        agentService.update(id, entity);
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
        agentService.delete(id);
        return ActionResult.success(MsgCode.SU003.get());
    }
    
    /**
     * 复制
     *
     * @param id 主键
     */
    @Operation(summary = "复制")
    @PostMapping("/{id}/Actions/Copy")
    @Parameter(name = "id", description = "主键", required = true)
    public ActionResult<String> copy(@PathVariable("id") String id) {
        agentService.copy(id);
        return ActionResult.success(MsgCode.SU007.get());
    }
    
    /*============版本增删改==============*/
    @Operation(summary = "版本详情")
    @Parameter(name = "versionId", description = "版本id")
    @GetMapping("/Info/{versionId}")
    public ActionResult<AgentVersionInfoVO> versionInfo(@PathVariable String versionId) {
        AgentVersionInfoVO info = agentVersionService.getVersionInfo(versionId);
        return ActionResult.success(info);
    }
    
    @Operation(summary = "版本新增")
    @Parameter(name = "versionId", description = "版本id")
    @PostMapping("/Info/{versionId}")
    public ActionResult<String> copyVersion(@PathVariable String versionId) {
        AgentVersionEntity entity = agentVersionService.getInfo(versionId);
        entity.setId(RandomUtil.uuId());
        agentVersionService.copy(entity);
        return ActionResult.success(MsgCode.SU005.get(), entity.getId());
    }
    
    @Operation(summary = "版本删除")
    @Parameter(name = "versionId", description = "版本id")
    @DeleteMapping("/Info/{versionId}")
    public ActionResult<String> deleteVersion(@PathVariable String versionId) {
        AgentVersionEntity byId = agentVersionService.getById(versionId);
        if (byId != null) {
            List<AgentVersionEntity> list = agentVersionService.getList(byId.getAgentId());
            if (list.size() == 1) {
                return ActionResult.fail(MsgCode.SYS043.get());
            }
            if (Objects.equals(byId.getState(), 1)) {
                return ActionResult.fail(MsgCode.SYS044.get());
            }
            if (Objects.equals(byId.getState(), 2)) {
                return ActionResult.fail(MsgCode.SYS045.get());
            }
            agentVersionService.removeById(versionId);
        }
        return ActionResult.success(MsgCode.SU003.get());
    }
    
    @Operation(summary = "版本列表")
    @Parameter(name = "id", description = "版本列表")
    @GetMapping("/Version/{id}")
    public ActionResult<List<AgentSelectVO>> versionList(@PathVariable String id) {
        List<AgentVersionEntity> list = agentVersionService.getList(id);
        List<AgentSelectVO> listVO = new ArrayList<>();
        for (AgentVersionEntity jsonEntity : list) {
            AgentSelectVO vo = JsonUtil.getJsonToBean(jsonEntity, AgentSelectVO.class);
            vo.setFullName("智能体版本V" + vo.getVersion());
            listVO.add(vo);
        }
        return ActionResult.success(listVO);
    }
    
    /**
     * 保存或发布
     *
     */
    @Operation(summary = "保存或发布")
    @PostMapping("/Save")
    public ActionResult<String> save(@RequestBody @Valid AgentVersionInfoVO form) {
        agentVersionService.save(form);
        return ActionResult.success(MsgCode.SU004.get());
    }
    
}
