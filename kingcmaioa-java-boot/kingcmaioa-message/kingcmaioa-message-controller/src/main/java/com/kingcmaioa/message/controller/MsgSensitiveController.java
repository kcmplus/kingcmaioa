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
package com.kingcmaioa.message.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.base.vo.PageListVO;
import com.kingcmaioa.base.vo.PaginationVO;
import com.kingcmaioa.message.model.msgsensitive.MsgSensitiveCrModel;
import com.kingcmaioa.message.model.msgsensitive.MsgSensitiveVo;
import com.kingcmaioa.message.model.msgsensitive.PaginationSensitive;
import com.kingcmaioa.message.service.MsgSensitiveService;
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

@Tag(name = "消息安全", description = "Sensitive")
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/message/Sensitive")
public class MsgSensitiveController {
    
    private final MsgSensitiveService msgSensitiveService;
    
    @Operation(summary = "消息安全列表")
    @GetMapping
    public ActionResult<PageListVO<MsgSensitiveVo>> list(PaginationSensitive pagination) {
        List<MsgSensitiveVo> list = msgSensitiveService.getList(pagination);
        PaginationVO paginationVO = JsonUtil.getJsonToBean(pagination, PaginationVO.class);
        return ActionResult.page(list, paginationVO);
    }
    
    @Operation(summary = "新增")
    @PostMapping
    public ActionResult<Object> add(@RequestBody MsgSensitiveCrModel model) {
        msgSensitiveService.add(model);
        return ActionResult.success("操作成功");
    }
    
    @Operation(summary = "详情")
    @GetMapping("/{id}")
    public ActionResult<Object> info(@PathVariable String id) {
        MsgSensitiveVo vo = msgSensitiveService.getInfo(id);
        return ActionResult.success(vo);
    }
    
    @Operation(summary = "删除")
    @DeleteMapping("/{id}")
    public ActionResult<Object> delete(@PathVariable String id) {
        msgSensitiveService.deleteById(id);
        return ActionResult.success();
    }
    
    @Operation(summary = "更新")
    @PutMapping("/{id}")
    public ActionResult<Object> update(@RequestBody MsgSensitiveCrModel model, @PathVariable String id) {
        msgSensitiveService.updateByModel(model);
        return ActionResult.success("操作成功");
    }
}
