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
import com.kingcmaioa.base.model.businesscategory.ReceiveVo;
import com.kingcmaioa.base.vo.ListVO;
import com.kingcmaioa.message.model.receive.ReceiveModel;
import com.kingcmaioa.message.service.MsgReceiveService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Tag(name = "接收配置", description = "Receive")
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/message/Receive")
public class MsgReceiveController {
    
    private final MsgReceiveService msgReceiveService;
    
    @Operation(summary = "接收配置列表")
    @GetMapping
    public ActionResult<Object> receive(@RequestParam("topCategory") String topCategory,
            @RequestParam("subCategory") String subCategory, @RequestParam("type") Integer type) {
        List<ReceiveVo> list = msgReceiveService.getReceiveList(topCategory, subCategory, type);
        ListVO<ReceiveVo> listVO = new ListVO<>();
        listVO.setList(list);
        return ActionResult.success(listVO);
    }
    
    @Operation(summary = "接收配置保存")
    @PostMapping
    public ActionResult<Object> save(@RequestBody ReceiveModel model) {
        msgReceiveService.saveByIds(model);
        return ActionResult.success("保存成功");
    }
    
}
