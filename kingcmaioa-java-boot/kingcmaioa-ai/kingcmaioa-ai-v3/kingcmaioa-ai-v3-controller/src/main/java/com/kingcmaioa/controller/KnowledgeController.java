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
import com.kingcmaioa.entity.KnowledgeEntity;
import com.kingcmaioa.exception.DataException;
import com.kingcmaioa.model.knowledge.KnowledgeForm;
import com.kingcmaioa.model.knowledge.KnowledgeIdsModel;
import com.kingcmaioa.model.knowledge.KnowledgeInfo;
import com.kingcmaioa.model.knowledge.KnowledgeListVO;
import com.kingcmaioa.model.knowledge.KnowledgeRecall;
import com.kingcmaioa.model.knowledge.KnowledgeSelectorVO;
import com.kingcmaioa.model.knowledge.RecallListVO;
import com.kingcmaioa.permission.entity.UserEntity;
import com.kingcmaioa.permission.service.UserService;
import com.kingcmaioa.service.AgentService;
import com.kingcmaioa.service.KnowledgeService;
import com.kingcmaioa.util.AiLimitUtil;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.RandomUtil;
import com.kingcmaioa.util.UserProvider;
import lombok.RequiredArgsConstructor;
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
import java.util.stream.Collectors;

/**
 * 知识库信息
 *
 */
@Tag(name = "知识库信息", description = "Knowledge")
@RestController
@RequestMapping("/api/ai/Knowledge")
@RequiredArgsConstructor
public class KnowledgeController extends SuperController<KnowledgeService, KnowledgeEntity> {
    
    private final UserService userService;
    
    private final AgentService agentService;
    
    private final KnowledgeService knowledgeService;
    
    /**
     * 列表
     *
     * @param page 模型
     */
    @GetMapping
    @Operation(summary = "列表")
    public ActionResult<ListVO<KnowledgeListVO>> list(Page page) {
        List<KnowledgeEntity> list = knowledgeService.getList(page);
        List<String> createUserId = list.stream().map(KnowledgeEntity::getCreatorUserId).collect(Collectors.toList());
        List<String> lastUserId = list.stream()
                .map(KnowledgeEntity::getLastModifyUserId)
                .filter(StringUtils::isNotEmpty)
                .collect(Collectors.toList());
        List<String> userId = new ArrayList<>();
        userId.addAll(createUserId);
        userId.addAll(lastUserId);
        List<UserEntity> userList = userService.getListByUserIds(userId);
        List<KnowledgeListVO> listVO = new ArrayList<>();
        for (KnowledgeEntity entity : list) {
            KnowledgeListVO vo = JsonUtil.getJsonToBean(entity, KnowledgeListVO.class);
            UserEntity createUser = userList.stream()
                    .filter(e -> e.getId().equals(vo.getCreatorUserId()))
                    .findFirst()
                    .orElse(null);
            vo.setCreatorUserId(createUser != null ? createUser.getRealName() + "/" + createUser.getAccount() : "");
            UserEntity lastUser = userList.stream()
                    .filter(e -> e.getId().equals(vo.getCreatorUserId()))
                    .findFirst()
                    .orElse(null);
            vo.setLastModifyUserId(lastUser != null ? lastUser.getRealName() + "/" + lastUser.getAccount() : "");
            vo.setWayJson(null);
            listVO.add(vo);
        }
        ListVO<KnowledgeListVO> vo = new ListVO<>();
        vo.setList(listVO);
        return ActionResult.success(vo);
    }
    
    /**
     * 列表
     *
     * @param model 主键
     */
    @Operation(summary = "列表")
    @PostMapping("/getListByIds")
    @Parameter(name = "model", description = "对象", required = true)
    public ActionResult<ListVO<KnowledgeListVO>> getListByIds(@RequestBody KnowledgeIdsModel model) {
        List<KnowledgeEntity> list = knowledgeService.getList(model.getIds());
        List<String> userId = list.stream().map(KnowledgeEntity::getCreatorUserId).collect(Collectors.toList());
        List<UserEntity> userList = userService.getListByUserIds(userId);
        List<KnowledgeListVO> listVO = new ArrayList<>();
        for (KnowledgeEntity entity : list) {
            KnowledgeListVO vo = JsonUtil.getJsonToBean(entity, KnowledgeListVO.class);
            UserEntity createUser = userList.stream()
                    .filter(e -> e.getId().equals(vo.getCreatorUserId()))
                    .findFirst()
                    .orElse(null);
            vo.setCreatorUserId(createUser != null ? createUser.getRealName() + "/" + createUser.getAccount() : "");
            vo.setWayJson(null);
            listVO.add(vo);
        }
        ListVO<KnowledgeListVO> vo = new ListVO<>();
        vo.setList(listVO);
        return ActionResult.success(vo);
    }
    
    /**
     * 关联智能体
     *
     */
    @Operation(summary = "关联智能体")
    @GetMapping("/Relation/{id}")
    public ActionResult<List<KnowledgeListVO>> getRelationList(@PathVariable("id") String id) {
        List<AgentEntity> agentList = agentService.getRelationList(id);
        List<String> userId = agentList.stream().map(AgentEntity::getCreatorUserId).collect(Collectors.toList());
        List<UserEntity> userList = userService.getListByUserIds(userId);
        List<KnowledgeListVO> list = new ArrayList<>();
        for (AgentEntity entity : agentList) {
            KnowledgeListVO vo = JsonUtil.getJsonToBean(entity, KnowledgeListVO.class);
            userList.stream()
                    .filter(e -> e.getId().equals(entity.getCreatorUserId()))
                    .findFirst()
                    .ifPresent(createUser -> vo.setCreatorUserId(
                            createUser.getRealName() + "/" + createUser.getAccount()));
            list.add(vo);
        }
        return ActionResult.success(list);
    }
    
    /**
     * 新增
     *
     * @param form 模型
     */
    @PostMapping
    @Operation(summary = "新增")
    @Parameter(name = "form", description = "模型", required = true)
    public ActionResult<String> create(@RequestBody KnowledgeForm form) {
        KnowledgeEntity entity = JsonUtil.getJsonToBean(form, KnowledgeEntity.class);
        entity.setId(RandomUtil.uuId());
        if (knowledgeService.isExistByFullName(form.getFullName(), null)) {
            return ActionResult.fail("知识库" + MsgCode.EXIST001.get());
        }
        knowledgeService.create(entity);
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
    public ActionResult<String> update(@RequestBody KnowledgeForm form, @PathVariable("id") String id) {
        KnowledgeEntity entity = JsonUtil.getJsonToBean(form, KnowledgeEntity.class);
        if (knowledgeService.isExistByFullName(form.getFullName(), id)) {
            return ActionResult.fail("知识库" + MsgCode.EXIST001.get());
        }
        knowledgeService.update(id, entity);
        return ActionResult.success(MsgCode.SU004.get());
    }
    
    /**
     * 信息
     *
     * @param id 主键
     */
    @GetMapping("/{id}")
    @Operation(summary = "信息")
    @Parameter(name = "id", description = "主键", required = true)
    public ActionResult<KnowledgeInfo> info(@PathVariable("id") String id) {
        KnowledgeEntity entity = knowledgeService.getInfo(id);
        KnowledgeInfo info = JsonUtil.getJsonToBean(entity, KnowledgeInfo.class);
        return ActionResult.success(info);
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
        knowledgeService.delete(id);
        return ActionResult.success(MsgCode.SU003.get());
    }
    
    /**
     * 下拉框
     *
     */
    @Operation(summary = "下拉框")
    @GetMapping("/Selector")
    public ActionResult<ListVO<KnowledgeSelectorVO>> selector(Page page) {
        List<KnowledgeSelectorVO> selector = knowledgeService.selector(page);
        ListVO<KnowledgeSelectorVO> vo = new ListVO<>();
        vo.setList(selector);
        return ActionResult.success(vo);
    }
    
    /**
     * 召回测试
     *
     * @param id 主键
     */
    @Operation(summary = "召回测试")
    @PostMapping("/{id}/Test")
    @Parameter(name = "id", description = "主键", required = true)
    public ActionResult<ListVO<RecallListVO>> recall(@PathVariable("id") String id,
            @RequestBody KnowledgeRecall recall) {
        recall.setId(id);
        if (!AiLimitUtil.tryAcquire(UserProvider.getLoginId())) {
            throw new DataException(MsgCode.SYS182.get());
        }
        List<RecallListVO> list = knowledgeService.recall(recall);
        ListVO<RecallListVO> listVO = new ListVO<>();
        listVO.setList(list);
        return ActionResult.success(listVO);
    }
    
}
