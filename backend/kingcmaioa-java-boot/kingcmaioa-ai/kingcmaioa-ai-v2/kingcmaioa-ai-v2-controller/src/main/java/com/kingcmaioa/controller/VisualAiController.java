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
import com.kingcmaioa.base.Pagination;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.model.ai.AiModel;
import com.kingcmaioa.model.ai.SendAiMessage;
import com.kingcmaioa.model.ai.VisualAiModel;
import com.kingcmaioa.util.AiLimitUtil;
import com.kingcmaioa.util.AiUtil;
import com.kingcmaioa.util.UserProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 在线开发ai模块
 *
 * @author KINGCMAIOA开发平台组
 * @version v5.2.0
 * @copyright 高玥贸易有限公司
 * @date 2024/12/2 9:57:13
 */
@Tag(name = "在线开发ai模块", description = "ai")
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/ai/visualdev")
public class VisualAiController {
    
    @Operation(summary = "ai生成表单")
    @Parameter(name = "keyword", description = "需求描述")
    @PostMapping
    public ActionResult<VisualAiModel> form(@RequestBody Pagination pagination) {
        AiModel model = AiUtil.getAiModel();
        if (!AiLimitUtil.tryAcquire(UserProvider.getLoginId())) {
            return ActionResult.fail(MsgCode.SYS182.get());
        }
        VisualAiModel visualAiModel = SendAiMessage.generatorModelVO(pagination.getKeyword(), model);
        return ActionResult.success(visualAiModel);
    }
}
