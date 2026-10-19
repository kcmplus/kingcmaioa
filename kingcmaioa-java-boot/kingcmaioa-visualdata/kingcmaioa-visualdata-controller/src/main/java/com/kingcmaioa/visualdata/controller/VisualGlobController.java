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
package com.kingcmaioa.visualdata.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.base.controller.SuperController;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.visualdata.entity.VisualGlobEntity;
import com.kingcmaioa.visualdata.model.VisualPageVO;
import com.kingcmaioa.visualdata.model.visual.VisualPaginationModel;
import com.kingcmaioa.visualdata.model.visualglob.VisualGlobCrForm;
import com.kingcmaioa.visualdata.model.visualglob.VisualGlobInfoVO;
import com.kingcmaioa.visualdata.model.visualglob.VisualGlobListVO;
import com.kingcmaioa.visualdata.model.visualglob.VisualGlobUpForm;
import com.kingcmaioa.visualdata.service.VisualGlobService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * 全局变量
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.5.0
 * @copyright 高玥贸易有限公司
 * @date 2023年7月7日
 */
@RestController
@Tag(name = "全局变量", description = "glob")
@RequestMapping("/api/blade-visual/visual-global")
@RequiredArgsConstructor
public class VisualGlobController extends SuperController<VisualGlobService, VisualGlobEntity> {
    
    private final VisualGlobService gloService;
    
    /**
     * 分页
     *
     * @param pagination 分页模型
     */
    @Operation(summary = "分页")
    @GetMapping("/list")
    public ActionResult<VisualPageVO<VisualGlobListVO>> list(VisualPaginationModel pagination) {
        List<VisualGlobEntity> data = gloService.getList(pagination);
        List<VisualGlobListVO> list = JsonUtil.getJsonToList(data, VisualGlobListVO.class);
        VisualPageVO<VisualGlobListVO> paginationVO = JsonUtil.getJsonToBean(pagination, VisualPageVO.class);
        paginationVO.setRecords(list);
        return ActionResult.success(paginationVO);
    }
    
    /**
     * 详情
     *
     * @param id 主键
     */
    @Operation(summary = "详情")
    @GetMapping("/detail")
    @Parameter(name = "id", description = "主键", required = true)
    @SaCheckPermission("onlineDev.dataScreen")
    public ActionResult<VisualGlobInfoVO> info(@RequestParam("id") String id) {
        VisualGlobEntity entity = gloService.getInfo(id);
        VisualGlobInfoVO vo = JsonUtil.getJsonToBean(entity, VisualGlobInfoVO.class);
        return ActionResult.success(vo);
    }
    
    /**
     * 新增
     *
     * @param recordCrForm 数据模型
     */
    @Operation(summary = "新增")
    @PostMapping("/save")
    @Parameter(name = "recordCrForm", description = "数据模型", required = true)
    @SaCheckPermission("onlineDev.dataScreen")
    public ActionResult<Object> create(@RequestBody VisualGlobCrForm recordCrForm) {
        VisualGlobEntity entity = JsonUtil.getJsonToBean(recordCrForm, VisualGlobEntity.class);
        gloService.create(entity);
        return ActionResult.success(MsgCode.SU001.get());
    }
    
    /**
     * 修改
     *
     * @param recordUpForm 数据模型
     */
    @Operation(summary = "修改")
    @PostMapping("/update")
    @Parameter(name = "recordUpForm", description = "数据模型", required = true)
    @SaCheckPermission("onlineDev.dataScreen")
    public ActionResult<Object> update(@RequestBody VisualGlobUpForm recordUpForm) {
        VisualGlobEntity entity = JsonUtil.getJsonToBean(recordUpForm, VisualGlobEntity.class);
        gloService.update(entity.getId(), entity);
        return ActionResult.success(MsgCode.SU004.get());
    }
    
    /**
     * 删除
     *
     * @param ids 主键
     */
    @Operation(summary = "删除")
    @PostMapping("/remove")
    @Parameter(name = "ids", description = "主键", required = true)
    @SaCheckPermission("onlineDev.dataScreen")
    public ActionResult<Object> delete(String ids) {
        VisualGlobEntity entity = gloService.getInfo(ids);
        if (entity != null) {
            gloService.delete(entity);
            return ActionResult.success(MsgCode.SU003.get());
        }
        return ActionResult.fail(MsgCode.FA003.get());
    }
    
}
