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

import com.google.common.collect.ImmutableList;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.base.vo.ListVO;
import com.kingcmaioa.model.json.AiModel;
import com.kingcmaioa.model.json.AiSelectVO;
import com.kingcmaioa.util.JsonUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

/**
 * 配置
 *
 */
@Slf4j
@Tag(name = "配置", description = "Serve")
@RestController
@RequestMapping("/api/ai/Serve")
@RequiredArgsConstructor
public class ChatJsonController {
    
    /**
     * 下拉
     *
     */
    @Operation(summary = "下拉")
    @GetMapping("/Selector")
    public ActionResult<ListVO<AiSelectVO>> selector() {
        AiModel aiModel = new AiModel();
        List<AiModel> openQuestion = new ArrayList<>();
        List<String> questionList = ImmutableList.of("KINGCMAIOA是什么", "KINGCMAIOA的性能特点", "KINGCMAIOA支持哪些数据库");
        for (String question : questionList) {
            AiModel model = new AiModel();
            model.setQuestion(question);
            openQuestion.add(model);
        }
        
        aiModel.setOpenQuestion(openQuestion);
        aiModel.setOpenScript("你好");
        AiSelectVO selectVO = new AiSelectVO();
        selectVO.setChartJson(JsonUtil.getObjectToString(aiModel));
        ListVO<AiSelectVO> vo = new ListVO<>();
        vo.setList(ImmutableList.of(selectVO));
        return ActionResult.success(vo);
    }
    
}
