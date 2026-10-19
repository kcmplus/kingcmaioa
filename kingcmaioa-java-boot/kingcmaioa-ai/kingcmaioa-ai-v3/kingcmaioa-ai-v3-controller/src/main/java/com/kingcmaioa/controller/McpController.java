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
import com.kingcmaioa.entity.McpEntity;
import com.kingcmaioa.model.mcp.McpForm;
import com.kingcmaioa.model.mcp.McpIdsModel;
import com.kingcmaioa.model.mcp.McpInfo;
import com.kingcmaioa.model.mcp.McpListVO;
import com.kingcmaioa.model.mcp.McpPage;
import com.kingcmaioa.model.mcp.McpSelectorVO;
import com.kingcmaioa.service.McpService;
import com.kingcmaioa.util.JsonUtil;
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
 * mcp
 *
 */
@Tag(name = "mcp", description = "Mcp")
@RestController
@RequestMapping("/api/ai/Mcp")
@RequiredArgsConstructor
public class McpController extends SuperController<McpService, McpEntity> {
    
    private final McpService mcpService;
    
    /**
     * 列表
     *
     * @param page 模型
     */
    @GetMapping
    @Operation(summary = "列表")
    public ActionResult<ListVO<McpListVO>> list(McpPage page) {
        List<McpEntity> list = mcpService.getList(page);
        List<McpListVO> listVO = JsonUtil.getJsonToList(list, McpListVO.class);
        ListVO<McpListVO> vo = new ListVO<>();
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
    public ActionResult<ListVO<McpListVO>> getListByIds(@RequestBody McpIdsModel model) {
        List<McpEntity> list = mcpService.getList(model.getIds());
        ListVO<McpListVO> listVO = new ListVO<>();
        listVO.setList(JsonUtil.getJsonToList(list, McpListVO.class));
        return ActionResult.success(listVO);
    }
    
    /**
     * 新增
     *
     * @param form 模型
     */
    @PostMapping
    @Operation(summary = "新增")
    @Parameter(name = "form", description = "模型", required = true)
    public ActionResult<String> create(@RequestBody McpForm form) {
        mcpService.create(form);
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
    public ActionResult<String> update(@RequestBody McpForm form, @PathVariable("id") String id) {
        mcpService.update(id, form);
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
        mcpService.delete(id);
        return ActionResult.success(MsgCode.SU003.get());
    }
    
    /**
     * 同步
     *
     */
    @GetMapping("/Sync/{id}")
    @Operation(summary = "同步")
    public ActionResult<String> sync(@PathVariable("id") String id) {
        mcpService.sync(id);
        return ActionResult.success(MsgCode.VS007.get());
    }
    
    /**
     * 下拉
     *
     */
    @GetMapping("/Selector")
    @Operation(summary = "下拉")
    public ActionResult<ListVO<McpSelectorVO>> selector(McpPage page) {
        page.setState(1);
        List<McpSelectorVO> list = mcpService.selector(page);
        ListVO<McpSelectorVO> vo = new ListVO<>();
        vo.setList(list);
        return ActionResult.success(vo);
    }
    
    /**
     * 信息
     *
     * @param id 主键
     */
    @GetMapping("/{id}")
    @Operation(summary = "信息")
    @Parameter(name = "id", description = "主键", required = true)
    public ActionResult<McpInfo> info(@PathVariable("id") String id) {
        McpInfo info = mcpService.getInfo(id);
        return ActionResult.success(info);
    }
    
}
