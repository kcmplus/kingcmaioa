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
import com.kingcmaioa.entity.ToolEntity;
import com.kingcmaioa.model.tool.ToolIdsModel;
import com.kingcmaioa.model.tool.ToolInfo;
import com.kingcmaioa.model.tool.ToolListVO;
import com.kingcmaioa.service.ToolService;
import com.kingcmaioa.util.JsonUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * 工具
 *
 */
@Tag(name = "工具", description = "Tool")
@RestController
@RequestMapping("/api/ai/Tool")
@RequiredArgsConstructor
public class ToolController extends SuperController<ToolService, ToolEntity> {
    
    private final ToolService toolService;
    
    /**
     * 列表
     *
     * @param page 模型
     */
    @GetMapping
    @Operation(summary = "列表")
    public ActionResult<ListVO<ToolListVO>> list(Page page) {
        List<ToolEntity> list = toolService.getList(page);
        List<ToolListVO> listVO = JsonUtil.getJsonToList(list, ToolListVO.class);
        ListVO<ToolListVO> vo = new ListVO<>();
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
    public ActionResult<ListVO<ToolListVO>> getListByIds(@RequestBody ToolIdsModel model) {
        List<ToolEntity> list = toolService.getIdList(model.getIds());
        ListVO<ToolListVO> listVO = new ListVO<>();
        listVO.setList(JsonUtil.getJsonToList(list, ToolListVO.class));
        return ActionResult.success(listVO);
    }
    
    /**
     * 信息
     *
     * @param id 主键
     */
    @GetMapping("/{id}")
    @Operation(summary = "信息")
    @Parameter(name = "id", description = "主键", required = true)
    public ActionResult<ToolInfo> info(@PathVariable("id") String id) {
        ToolEntity entity = toolService.getInfo(id);
        ToolInfo info = JsonUtil.getJsonToBean(entity, ToolInfo.class);
        return ActionResult.success(info);
    }
    
}
