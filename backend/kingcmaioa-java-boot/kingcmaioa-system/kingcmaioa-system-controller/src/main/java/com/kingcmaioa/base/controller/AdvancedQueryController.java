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

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.base.UserInfo;
import com.kingcmaioa.base.entity.AdvancedQueryEntity;
import com.kingcmaioa.base.model.advancedquery.AdvancedQueryListVO;
import com.kingcmaioa.base.model.advancedquery.AdvancedQuerySchemeForm;
import com.kingcmaioa.base.service.AdvancedQueryService;
import com.kingcmaioa.base.vo.ListVO;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.exception.DataException;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.UserProvider;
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
 * 高级查询方案管理
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.4.2
 * @copyright 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @date 2024/5/30
 */
@Tag(name = "高级查询方案管理", description = "AdvancedQuery")
@RestController
@RequestMapping("/api/system/AdvancedQuery")
@RequiredArgsConstructor
public class AdvancedQueryController extends SuperController<AdvancedQueryService, AdvancedQueryEntity> {
    
    private final AdvancedQueryService queryService;
    
    /**
     * 新建
     *
     * @param advancedQuerySchemeForm 实体对象
     */
    @Operation(summary = "新建方案")
    @Parameter(name = "advancedQuerySchemeForm", description = "实体对象", required = true)
    @PostMapping
    public ActionResult<Object> create(@RequestBody @Valid AdvancedQuerySchemeForm advancedQuerySchemeForm) {
        AdvancedQueryEntity entity = JsonUtil.getJsonToBean(advancedQuerySchemeForm, AdvancedQueryEntity.class);
        queryService.create(entity);
        return ActionResult.success(MsgCode.SU001.get());
    }
    
    /**
     * 修改方案
     *
     * @param id                      主键
     * @param advancedQuerySchemeForm 实体对象
     */
    @Operation(summary = "修改方案")
    @Parameter(name = "id", description = "主键", required = true)
    @Parameter(name = "advancedQuerySchemeForm", description = "实体对象", required = true)
    @PutMapping("/{id}")
    public ActionResult<Object> update(@PathVariable("id") String id,
            @RequestBody @Valid AdvancedQuerySchemeForm advancedQuerySchemeForm) {
        AdvancedQueryEntity entity = JsonUtil.getJsonToBean(advancedQuerySchemeForm, AdvancedQueryEntity.class);
        entity.setId(id);
        queryService.updateById(entity);
        return ActionResult.success(MsgCode.SU004.get());
    }
    
    /**
     * 删除
     *
     * @param id 主键值
     * @return ignore
     */
    @Operation(summary = "删除方案")
    @Parameter(name = "id", description = "主键", required = true)
    @DeleteMapping("/{id}")
    public ActionResult<Object> delete(@PathVariable("id") String id) {
        UserInfo userInfo = UserProvider.getUser();
        AdvancedQueryEntity entity = queryService.getInfo(id, userInfo.getUserId());
        if (entity != null) {
            queryService.removeById(entity);
            return ActionResult.success(MsgCode.SU003.get());
        }
        return ActionResult.fail(MsgCode.FA003.get());
    }
    
    /**
     * 列表
     *
     * @param moduleId 功能主键
     * @return ignore
     */
    @Operation(summary = "方案列表")
    @Parameter(name = "moduleId", description = "功能主键", required = true)
    @GetMapping("/{moduleId}/List")
    public ActionResult<ListVO<AdvancedQueryListVO>> list(@PathVariable("moduleId") String moduleId) {
        UserInfo userInfo = UserProvider.getUser();
        List<AdvancedQueryEntity> data = queryService.getList(moduleId, userInfo);
        List<AdvancedQueryListVO> list = JsonUtil.getJsonToList(data, AdvancedQueryListVO.class);
        ListVO<AdvancedQueryListVO> vo = new ListVO<>();
        vo.setList(list);
        return ActionResult.success(vo);
    }
    
    /**
     * 信息
     *
     * @param id 主键值
     * @return ignore
     * @throws DataException ignore
     */
    @Operation(summary = "获取方案信息")
    @Parameter(name = "id", description = "主键值", required = true)
    @GetMapping("/{id}")
    public ActionResult<AdvancedQuerySchemeForm> info(@PathVariable("id") String id) throws DataException {
        UserInfo userInfo = UserProvider.getUser();
        AdvancedQueryEntity entity = queryService.getInfo(id, userInfo.getUserId());
        AdvancedQuerySchemeForm vo = JsonUtil.getJsonToBeanEx(entity, AdvancedQuerySchemeForm.class);
        return ActionResult.success(vo);
    }
    
}
