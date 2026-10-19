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

import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.hutool.core.bean.BeanUtil;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.base.PaginationTime;
import com.kingcmaioa.base.UserInfo;
import com.kingcmaioa.base.entity.PrintLogEntity;
import com.kingcmaioa.base.model.printlog.PrintLogInfo;
import com.kingcmaioa.base.model.vo.PrintLogVO;
import com.kingcmaioa.base.service.PrintLogService;
import com.kingcmaioa.base.vo.PageListVO;
import com.kingcmaioa.base.vo.PaginationVO;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.permission.service.UserService;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.RandomUtil;
import com.kingcmaioa.util.UserProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Date;
import java.util.List;

@Tag(name = "打印模板日志", description = "PrintLogController")
@RestController
@RequestMapping("/api/system/printLog")
@RequiredArgsConstructor
public class PrintLogController {
    
    private final PrintLogService printLogService;
    
    private final UserService userService;
    
    /**
     * 获取列表
     *
     * @param page 分页模型
     */
    @Operation(summary = "获取列表")
    @Parameter(name = "id", description = "打印模板ID", required = true)
    @SaCheckPermission("system.printDev")
    @GetMapping("/{id}")
    public ActionResult<PageListVO<PrintLogVO>> list(@PathVariable("id") String printId, PaginationTime page) {
        List<PrintLogVO> list = printLogService.list(printId, page);
        PaginationVO paginationVO = JsonUtil.getJsonToBean(page, PaginationVO.class);
        return ActionResult.page(list, paginationVO);
    }
    
    /**
     * 保存信息
     *
     * @param info 实体对象
     */
    @Operation(summary = "保存信息")
    @Parameter(name = "info", description = "实体对象", required = true)
    @SaCheckPermission("system.printDev")
    @PostMapping("save")
    public ActionResult<Object> save(@RequestBody @Validated PrintLogInfo info) {
        PrintLogEntity printLogEntity = BeanUtil.copyProperties(info, PrintLogEntity.class);
        UserInfo userInfo = UserProvider.getUser();
        
        printLogEntity.setId(RandomUtil.uuId());
        printLogEntity.setCreatorTime(new Date());
        printLogEntity.setCreatorUserId(userInfo.getUserId());
        printLogService.save(printLogEntity);
        return ActionResult.success(MsgCode.SU002);
    }
    
}
