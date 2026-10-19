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
import com.kingcmaioa.base.controller.SuperController;
import com.kingcmaioa.base.vo.ListVO;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.entity.PromptEntity;
import com.kingcmaioa.model.prompt.PromptForm;
import com.kingcmaioa.model.prompt.PromptInfo;
import com.kingcmaioa.model.prompt.PromptListVO;
import com.kingcmaioa.model.prompt.PromptPage;
import com.kingcmaioa.service.PromptService;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.RandomUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * 提示词库
 *
 */
@Tag(name = "提示词库", description = "Prompt")
@RestController
@RequestMapping("/api/ai/Prompt")
@RequiredArgsConstructor
public class PromptController extends SuperController<PromptService, PromptEntity> {
    
    private final PromptService promptService;
    
    /**
     * 列表
     *
     * @param page 模型
     */
    @GetMapping
    @Operation(summary = "列表")
    public ActionResult<ListVO<PromptListVO>> list(PromptPage page) {
        List<PromptEntity> list = promptService.getList(page);
        List<PromptListVO> listVO = JsonUtil.getJsonToList(list, PromptListVO.class);
        ListVO<PromptListVO> vo = new ListVO<>();
        vo.setList(listVO);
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
    public ActionResult<String> create(@RequestBody PromptForm form) {
        PromptEntity entity = JsonUtil.getJsonToBean(form, PromptEntity.class);
        entity.setId(RandomUtil.uuId());
        promptService.create(entity);
        return ActionResult.success(MsgCode.SU001.get());
    }
    
    /**
     * 更新
     *
     * @param form 模型
     */
    @PutMapping("/{id}")
    @Operation(summary = "更新")
    @Parameter(name = "form", description = "模型", required = true)
    public ActionResult<String> update(@RequestBody PromptForm form, @PathVariable("id") String id) {
        PromptEntity entity = JsonUtil.getJsonToBean(form, PromptEntity.class);
        promptService.update(id, entity);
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
    public ActionResult<PromptInfo> info(@PathVariable("id") String id) {
        PromptEntity entity = promptService.getInfo(id);
        PromptInfo info = JsonUtil.getJsonToBean(entity, PromptInfo.class);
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
        promptService.delete(id);
        return ActionResult.success(MsgCode.SU003.get());
    }
    
}
