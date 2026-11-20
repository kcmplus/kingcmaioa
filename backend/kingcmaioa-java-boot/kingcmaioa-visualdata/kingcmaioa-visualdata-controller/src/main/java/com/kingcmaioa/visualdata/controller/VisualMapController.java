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
import com.kingcmaioa.visualdata.entity.VisualMapEntity;
import com.kingcmaioa.visualdata.model.visual.VisualPaginationModel;
import com.kingcmaioa.visualdata.model.visualmap.VisualMapCrForm;
import com.kingcmaioa.visualdata.model.visualmap.VisualMapInfoVO;
import com.kingcmaioa.visualdata.model.visualmap.VisualMapListVO;
import com.kingcmaioa.visualdata.model.visualmap.VisualMapUpForm;
import com.kingcmaioa.visualdata.service.VisualMapService;
import lombok.RequiredArgsConstructor;
import org.springframework.util.Assert;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * 大屏地图
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024年6月15日
 */
@RestController
@Tag(name = "大屏地图", description = "map")
@RequestMapping("/api/blade-visual/map")
@RequiredArgsConstructor
public class VisualMapController extends SuperController<VisualMapService, VisualMapEntity> {
    
    private final VisualMapService mapService;
    
    /**
     * 分页
     *
     * @param pagination 分页模型
     */
    @Operation(summary = "分页")
    @GetMapping("/lazy-list")
    public ActionResult<List<VisualMapListVO>> list(VisualPaginationModel pagination) {
        List<VisualMapEntity> data = mapService.getListWithColnums(pagination, VisualMapEntity::getId,
                VisualMapEntity::getName, VisualMapEntity::getCode, VisualMapEntity::getParentCode,
                VisualMapEntity::getParentId, VisualMapEntity::getAncestors, VisualMapEntity::getMapLevel);
        List<VisualMapListVO> list = JsonUtil.getJsonToList(data, VisualMapListVO.class);
        VisualMapEntity parent = getBaseService().getInfo(pagination.getParentId());
        list.forEach(m -> {
            m.setHasChildren(getBaseService().hasChild(m.getId()));
            if (parent != null) {
                m.setParentName(parent.getName());
            }
        });
        return ActionResult.success(MsgCode.SU005.get(), list);
    }
    
    /**
     * 详情
     *
     * @param id 主键
     */
    @Operation(summary = "详情")
    @GetMapping("/detail")
    public ActionResult<VisualMapInfoVO> info(@RequestParam("id") String id) {
        VisualMapEntity entity = mapService.getInfo(id);
        VisualMapInfoVO vo = JsonUtil.getJsonToBean(entity, VisualMapInfoVO.class);
        return ActionResult.success(vo);
    }
    
    /**
     * 新增
     *
     * @param mapCrForm 地图模型
     */
    @Operation(summary = "新增")
    @PostMapping("/save")
    @Parameter(name = "mapCrForm", description = "地图模型", required = true)
    @SaCheckPermission("onlineDev.dataScreen")
    public ActionResult<Object> create(@RequestBody VisualMapCrForm mapCrForm) {
        VisualMapEntity entity = JsonUtil.getJsonToBean(mapCrForm, VisualMapEntity.class);
        mapService.create(entity);
        return ActionResult.success(MsgCode.SU001.get());
    }
    
    /**
     * 修改
     *
     * @param mapUpForm 地图模型
     */
    @Operation(summary = "修改")
    @PostMapping("/update")
    @Parameter(name = "mapUpForm", description = "地图模型", required = true)
    @SaCheckPermission("onlineDev.dataScreen")
    public ActionResult<Object> update(@RequestBody VisualMapUpForm mapUpForm) {
        VisualMapEntity entity = JsonUtil.getJsonToBean(mapUpForm, VisualMapEntity.class);
        boolean flag = mapService.update(mapUpForm.getId(), entity);
        if (!flag) {
            return ActionResult.fail(MsgCode.FA001.get());
        }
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
    public ActionResult<Object> delete(@RequestParam("ids") String ids) {
        VisualMapEntity entity = mapService.getInfo(ids);
        if (entity != null) {
            mapService.delete(entity);
            return ActionResult.success(MsgCode.SU003.get());
        }
        return ActionResult.fail(MsgCode.FA003.get());
    }
    
    /**
     * 数据详情
     *
     * @param id 主键
     */
    @Operation(summary = "数据详情")
    @GetMapping("/data")
    @Parameter(name = "id", description = "主键", required = true)
    public String dataInfo(@RequestParam("id") String id) {
        VisualMapEntity entity = mapService.getInfo(id);
        Assert.notNull(entity, MsgCode.FA001::get);
        return entity.getData();
    }
    
}
