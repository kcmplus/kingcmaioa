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
package com.kingcmaioa.onlinedev.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.base.entity.SuperEntity;
import com.kingcmaioa.base.vo.PageListVO;
import com.kingcmaioa.base.vo.PaginationVO;
import com.kingcmaioa.onlinedev.entity.VisualLogEntity;
import com.kingcmaioa.onlinedev.model.log.VisualLogPage;
import com.kingcmaioa.onlinedev.model.log.VisualLogVo;
import com.kingcmaioa.onlinedev.service.VisualLogService;
import com.kingcmaioa.permission.entity.UserEntity;
import com.kingcmaioa.permission.service.UserService;
import com.kingcmaioa.util.DateUtil;
import com.kingcmaioa.util.JsonUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Tag(name = "在线开发数据日志", description = "OnlineLog")
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/visualdev/OnlineLog")
public class VisualLogController {
    
    private final VisualLogService visualLogService;
    
    private final UserService userService;
    
    @Operation(summary = "列表")
    @GetMapping
    public ActionResult<PageListVO<VisualLogVo>> list(VisualLogPage page) {
        List<VisualLogEntity> list = visualLogService.getList(page);
        List<String> userId = list.stream().map(SuperEntity::getCreatorUserId).collect(Collectors.toList());
        List<UserEntity> userList = userService.getUserName(userId);
        List<VisualLogVo> listVo = new ArrayList<>();
        for (VisualLogEntity entity : list) {
            VisualLogVo vo = JsonUtil.getJsonToBean(entity, VisualLogVo.class);
            UserEntity userEntity = userList.stream()
                    .filter(t -> vo.getCreatorUserId().equals(t.getId()))
                    .findFirst()
                    .orElse(null);
            if (userEntity != null) {
                vo.setCreatorUserName(userEntity.getRealName());
                vo.setHeadIcon(userEntity.getHeadIcon());
            }
            vo.setCreatorTime(DateUtil.dateToString(entity.getCreatorTime(), "yyyy-MM-dd HH:mm"));
            listVo.add(vo);
        }
        PaginationVO paginationVO = JsonUtil.getJsonToBean(page, PaginationVO.class);
        return ActionResult.page(listVo, paginationVO);
    }
}
