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
import com.kingcmaioa.base.entity.SignatureEntity;
import com.kingcmaioa.base.model.signature.PaginationSignature;
import com.kingcmaioa.base.model.signature.SignatureCrForm;
import com.kingcmaioa.base.model.signature.SignatureInfoVO;
import com.kingcmaioa.base.model.signature.SignatureListByIdsModel;
import com.kingcmaioa.base.model.signature.SignatureListVO;
import com.kingcmaioa.base.model.signature.SignatureSelectorListVO;
import com.kingcmaioa.base.model.signature.SignatureUpForm;
import com.kingcmaioa.base.service.SignatureService;
import com.kingcmaioa.base.vo.ListVO;
import com.kingcmaioa.base.vo.PageListVO;
import com.kingcmaioa.base.vo.PaginationVO;
import com.kingcmaioa.constant.MsgCode;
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
 * 电子签章
 *
 * @author KINGCMAIOA开发平台组
 * @copyright 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 */
@Tag(name = "电子签章", description = "Signature")
@RestController
@RequestMapping("/api/system/Signature")
@RequiredArgsConstructor
public class SignatureController extends SuperController<SignatureService, SignatureEntity> {
    
    private final SignatureService signatureService;
    
    /**
     * 获取电子签章列表
     *
     * @param signaturePage 分页模型
     */
    @Operation(summary = "获取电子签章列表")
    @GetMapping
    public ActionResult<PageListVO<SignatureListVO>> list(PaginationSignature signaturePage) {
        List<SignatureListVO> list = signatureService.getList(signaturePage);
        PaginationVO paginationVO = JsonUtil.getJsonToBean(signaturePage, PaginationVO.class);
        return ActionResult.page(list, paginationVO);
    }
    
    /**
     * 获取电子签章下拉框
     *
     */
    @Operation(summary = "获取电子签章下拉框")
    @GetMapping("/Selector")
    public ActionResult<ListVO<SignatureSelectorListVO>> selector() {
        List<SignatureEntity> list = signatureService.getList();
        List<SignatureSelectorListVO> listVOS = JsonUtil.getJsonToList(list, SignatureSelectorListVO.class);
        ListVO<SignatureSelectorListVO> vo = new ListVO<>();
        vo.setList(listVOS);
        return ActionResult.success(vo);
    }
    
    /**
     * 通过主键id集合获取有权限的电子签章列表
     *
     */
    @Operation(summary = "通过主键id集合获取有权限的电子签章列表")
    @PostMapping("/ListByIds")
    public ActionResult<ListVO<SignatureSelectorListVO>> listByIds(@RequestBody SignatureListByIdsModel model) {
        List<SignatureSelectorListVO> list = signatureService.getListByIds(model);
        ListVO<SignatureSelectorListVO> vo = new ListVO<>();
        vo.setList(list);
        return ActionResult.success(vo);
    }
    
    /**
     * 获取电子签章信息
     *
     * @param id 主键
     */
    @Operation(summary = "获取电子签章信息")
    @GetMapping("/{id}")
    @Parameter(name = "id", description = "主键", required = true)
    public ActionResult<SignatureInfoVO> info(@PathVariable("id") String id) {
        SignatureInfoVO vo = signatureService.getInfo(id);
        if (vo == null) {
            return ActionResult.fail(MsgCode.FA001.get());
        }
        return ActionResult.success(vo);
    }
    
    /**
     * 新建电子签章
     *
     * @param signatureCrForm model
     */
    @Operation(summary = "新建电子签章")
    @PostMapping
    @Parameter(name = "signatureCrForm", description = "新建电子签章模型", required = true)
    public ActionResult<Object> create(@RequestBody @Valid SignatureCrForm signatureCrForm) {
        SignatureEntity entity = JsonUtil.getJsonToBean(signatureCrForm, SignatureEntity.class);
        if (signatureService.isExistByFullName(entity.getFullName(), entity.getId())) {
            return ActionResult.fail(MsgCode.EXIST001.get());
        }
        if (signatureService.isExistByEnCode(entity.getEnCode(), entity.getId())) {
            return ActionResult.fail(MsgCode.EXIST002.get());
        }
        signatureService.create(entity, signatureCrForm.getUserIds());
        return ActionResult.success(MsgCode.SU001.get());
    }
    
    /**
     * 更新电子签章
     *
     * @param id              主键
     * @param signatureUpForm 日程模型
     */
    @Operation(summary = "更新电子签章")
    @PutMapping("/{id}")
    @Parameter(name = "id", description = "主键", required = true)
    @Parameter(name = "signatureUpForm", description = "更新电子签章模型", required = true)
    public ActionResult<Object> update(@PathVariable("id") String id,
            @RequestBody @Valid SignatureUpForm signatureUpForm) {
        SignatureEntity entity = signatureService.getInfoById(id);
        if (entity == null) {
            return ActionResult.fail(MsgCode.FA002.get());
        }
        if (signatureService.isExistByFullName(signatureUpForm.getFullName(), id)) {
            return ActionResult.fail(MsgCode.EXIST001.get());
        }
        if (signatureService.isExistByEnCode(signatureUpForm.getEnCode(), id)) {
            return ActionResult.fail(MsgCode.EXIST002.get());
        }
        signatureService.update(id, signatureUpForm);
        return ActionResult.success(MsgCode.SU004.get());
    }
    
    /**
     * 删除电子签章
     *
     * @param id 主键
     */
    @Operation(summary = "删除电子签章")
    @DeleteMapping("/{id}")
    @Parameter(name = "id", description = "主键", required = true)
    public ActionResult<Object> delete(@PathVariable("id") String id) {
        SignatureEntity entity = signatureService.getInfoById(id);
        if (entity == null) {
            return ActionResult.fail(MsgCode.FA003.get());
        }
        signatureService.delete(id);
        return ActionResult.success(MsgCode.SU003.get());
    }
    
}
