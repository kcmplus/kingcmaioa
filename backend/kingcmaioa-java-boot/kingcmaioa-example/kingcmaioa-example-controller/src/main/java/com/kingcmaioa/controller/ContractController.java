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
import com.kingcmaioa.base.Pagination;
import com.kingcmaioa.base.controller.SuperController;
import com.kingcmaioa.base.vo.PageListVO;
import com.kingcmaioa.base.vo.PaginationVO;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.entity.ContractEntity;
import com.kingcmaioa.model.ContractForm;
import com.kingcmaioa.model.ContractInfoVO;
import com.kingcmaioa.model.ContractListVO;
import com.kingcmaioa.service.ContractService;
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
 * Contract 版本： V3.0.0 版权： 高玥贸易有限公司(<a href="https://www.kcm123.com">...</a>) 作者： KINGCMAIOA开发平台组 日期： 2020-12-31
 */
@RestController
@Tag(name = "示例接口", description = "Contract")
@RequestMapping("/Contract")
@RequiredArgsConstructor
public class ContractController extends SuperController<ContractService, ContractEntity> {
    
    /**
     * 获取列表
     *
     * @param pagination 分页模型
     */
    @Operation(summary = "获取列表")
    @GetMapping("/List")
    public ActionResult<PageListVO<ContractListVO>> list(Pagination pagination) {
        List<ContractEntity> entity = getBaseService().getlist(pagination);
        List<ContractListVO> listVo = JsonUtil.getJsonToList(
                JsonUtil.getObjectToStringDateFormat(entity, "yyyy-MM-dd HH:mm:ss"), ContractListVO.class);
        PaginationVO vo = JsonUtil.getJsonToBean(pagination, PaginationVO.class);
        return ActionResult.page(listVo, vo);
    }
    
    /**
     * 获取详情
     *
     * @param id 主键
     */
    @Operation(summary = "获取详情")
    @GetMapping("/{id}")
    @Parameter(name = "id", description = "主键", required = true)
    public ActionResult<ContractInfoVO> info(@PathVariable("id") String id) {
        ContractEntity entity = getBaseService().getInfo(id);
        ContractInfoVO vo = JsonUtil.getJsonToBean(entity, ContractInfoVO.class);
        return ActionResult.success(vo);
    }
    
    /**
     * 新建
     *
     * @param contractForm 新建模型
     */
    @Operation(summary = "新建")
    @PostMapping
    @Parameter(name = "contractForm", description = "示例模型", required = true)
    public ActionResult<Object> create(@RequestBody @Valid ContractForm contractForm) {
        ContractEntity entity = JsonUtil.getJsonToBean(contractForm, ContractEntity.class);
        getBaseService().create(entity);
        return ActionResult.success(MsgCode.SU002.get());
    }
    
    /**
     * @param id           主键
     * @param contractForm 修改模型
     */
    @Operation(summary = "修改")
    @PutMapping("/{id}")
    @Parameter(name = "contractForm", description = "示例模型", required = true)
    @Parameter(name = "id", description = "主键", required = true)
    public ActionResult<Object> update(@PathVariable("id") String id, @RequestBody @Valid ContractForm contractForm) {
        ContractEntity entity = JsonUtil.getJsonToBean(contractForm, ContractEntity.class);
        entity.setId(id);
        getBaseService().update(entity);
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
    public ActionResult<Object> delete(@PathVariable("id") String id) {
        ContractEntity entity = getBaseService().getInfo(id);
        getBaseService().delete(entity);
        return ActionResult.success(MsgCode.SU003.get());
    }
    
}
