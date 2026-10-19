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

import cn.hutool.core.util.ObjectUtil;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.base.controller.SuperController;
import com.kingcmaioa.base.vo.ListVO;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.entity.AIDocumentEntity;
import com.kingcmaioa.entity.KnowledgeEntity;
import com.kingcmaioa.enums.TypeEnum;
import com.kingcmaioa.exception.DataException;
import com.kingcmaioa.model.document.AIDocumentForm;
import com.kingcmaioa.model.document.AIDocumentInfoVO;
import com.kingcmaioa.model.document.AIDocumentListVO;
import com.kingcmaioa.model.document.DocumentFileModel;
import com.kingcmaioa.model.document.TextModel;
import com.kingcmaioa.model.knowledge.KnowledgePage;
import com.kingcmaioa.service.AIDocumentService;
import com.kingcmaioa.service.KnowledgeService;
import com.kingcmaioa.util.AiLimitUtil;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.RandomUtil;
import com.kingcmaioa.util.UserProvider;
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

/**
 * 知识文档
 *
 */
@Slf4j
@Tag(name = "知识文档", description = "Document")
@RestController
@RequestMapping("/api/ai/Document")
@RequiredArgsConstructor
public class AIDocumentController extends SuperController<AIDocumentService, AIDocumentEntity> {
    
    private final AIDocumentService aiDocumentService;
    
    private final KnowledgeService knowledgeService;
    
    /**
     * 列表
     *
     * @param page 模型
     */
    @GetMapping
    @Operation(summary = "列表")
    public ActionResult<ListVO<AIDocumentListVO>> list(KnowledgePage page) {
        List<AIDocumentEntity> list = aiDocumentService.getList(page);
        List<AIDocumentListVO> listVO = new ArrayList<>();
        for (AIDocumentEntity entity : list) {
            AIDocumentListVO vo = JsonUtil.getJsonToBean(entity, AIDocumentListVO.class);
            vo.setWayJson(null);
            listVO.add(vo);
        }
        ListVO<AIDocumentListVO> vo = new ListVO<>();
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
    public ActionResult<AIDocumentInfoVO> info(@PathVariable("id") String id) {
        AIDocumentInfoVO vo = aiDocumentService.getInfo(id);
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
    public ActionResult<String> create(@RequestBody AIDocumentForm form) {
        KnowledgeEntity info = knowledgeService.getInfo(form.getKnowledgeId());
        if (info == null) {
            return ActionResult.fail(MsgCode.FA001.get());
        }
        if (Objects.equals(TypeEnum.COMMON.getCode(), form.getType())) {
            List<DocumentFileModel> fileList = form.getFileList();
            for (DocumentFileModel object : fileList) {
                AIDocumentEntity entity = JsonUtil.getJsonToBean(form, AIDocumentEntity.class);
                entity.setFullName(object.getName());
                entity.setFilePath(object.getFileId());
                entity.setFileSize(object.getFileSize());
                entity.setWay(info.getWay());
                entity.setWayJson(info.getWayJson());
                aiDocumentService.create(entity);
            }
            return ActionResult.success(MsgCode.SU001.get());
        }
        AIDocumentEntity entity = JsonUtil.getJsonToBean(form, AIDocumentEntity.class);
        entity.setId(RandomUtil.uuId());
        entity.setWay(info.getWay());
        entity.setWayJson(info.getWayJson());
        aiDocumentService.create(entity);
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
    public ActionResult<String> update(@RequestBody AIDocumentForm form, @PathVariable("id") String id) {
        AIDocumentEntity entity = new AIDocumentEntity();
        entity.setFullName(form.getFullName());
        aiDocumentService.update(id, entity);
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
        aiDocumentService.delete(id);
        return ActionResult.success(MsgCode.SU003.get());
    }
    
    /**
     * 学习
     *
     * @param id 主键
     */
    @Operation(summary = "学习")
    @PostMapping("/{id}/study")
    @Parameter(name = "id", description = "主键", required = true)
    public ActionResult<String> study(@PathVariable("id") String id, @RequestBody AIDocumentInfoVO form) {
        form.setId(id);
        if (!AiLimitUtil.tryAcquire(UserProvider.getLoginId())) {
            throw new DataException(MsgCode.SYS182.get());
        }
        try {
            aiDocumentService.study(form);
            return ActionResult.success(MsgCode.SU005.get());
        } catch (Exception e) {
            AIDocumentEntity aiDocument = aiDocumentService.getById(form.getId());
            aiDocument.setState(2);
            aiDocumentService.update(id, aiDocument);
            log.error("学习失败: {}", e.getMessage());
            return ActionResult.fail("学习失败");
        }
    }
    
    /**
     * 分段
     *
     * @param id 主键
     */
    @Operation(summary = "分段")
    @PostMapping("/{id}/section")
    @Parameter(name = "id", description = "主键", required = true)
    public ActionResult<ListVO<TextModel>> section(@PathVariable("id") String id, @RequestBody AIDocumentInfoVO form) {
        if (StringUtils.isEmpty(form.getText())) {
            return ActionResult.fail("请先获取内容");
        }
        form.setId(id);
        List<TextModel> section = aiDocumentService.section(form);
        ListVO<TextModel> listVO = new ListVO<>();
        listVO.setList(section);
        return ActionResult.success("分段成功", listVO);
    }
    
    /**
     * 获取内容
     *
     */
    @Operation(summary = "获取内容")
    @GetMapping("/{id}/getText")
    @Parameter(name = "id", description = "主键", required = true)
    public ActionResult<String> getText(@PathVariable("id") String id) {
        String text = aiDocumentService.getText(id);
        if (ObjectUtil.isEmpty(text)) {
            return ActionResult.fail("获取url内容失败");
        }
        return ActionResult.success("获取url内容成功", text);
    }
    
}
