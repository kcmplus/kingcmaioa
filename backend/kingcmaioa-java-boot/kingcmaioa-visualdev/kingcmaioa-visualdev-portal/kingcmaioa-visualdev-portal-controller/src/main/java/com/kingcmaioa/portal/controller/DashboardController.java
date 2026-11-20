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
package com.kingcmaioa.portal.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.base.vo.ListVO;
import com.kingcmaioa.message.model.NoticeModel;
import com.kingcmaioa.message.model.message.NoticeVO;
import com.kingcmaioa.message.service.NoticeService;
import com.kingcmaioa.portal.model.EmailVO;
import com.kingcmaioa.service.EmailReceiveService;
import com.kingcmaioa.util.JsonUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * 主页控制器
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2023/09/27
 */
@Tag(name = "主页控制器", description = "Home")
@RestController
@RequiredArgsConstructor
@RequestMapping("api/visualdev/Dashboard")
public class DashboardController {
    
    private final EmailReceiveService emailReceiveService;
    
    private final NoticeService noticeService;
    
    /**
     * 获取通知公告
     *
     */
    @Operation(summary = "获取通知公告")
    @PostMapping("/Notice")
    public ActionResult<ListVO<NoticeVO>> getNotice(@RequestBody NoticeModel noticeModel) {
        List<NoticeVO> list = JsonUtil.getJsonToList(noticeService.getNoticeList(noticeModel.getTypeList()),
                NoticeVO.class);
        ListVO<NoticeVO> voList = new ListVO<>();
        voList.setList(list);
        return ActionResult.success(voList);
    }
    
    /**
     * 获取未读邮件
     *
     */
    @Operation(summary = "获取未读邮件")
    @GetMapping("/Email")
    public ActionResult<ListVO<EmailVO>> getEmail() {
        List<EmailVO> list = JsonUtil.getJsonToList(emailReceiveService.getDashboardReceiveList(), EmailVO.class);
        ListVO<EmailVO> voList = new ListVO<>();
        voList.setList(list);
        return ActionResult.success(voList);
    }
    
}
